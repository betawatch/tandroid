// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class mba extends xe9 {
    public final ArrayList c = new ArrayList();
    public final /* synthetic */ qba d;

    public mba(qba qbaVar) {
        this.d = qbaVar;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return zf9Var.f == 1;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        qba qbaVar = this.d;
        pba pbaVar = qbaVar.F;
        int i = 0;
        if (qbaVar.R) {
            arrayList.add(new jba(0));
            arrayList.add(new jba(6));
        } else {
            arrayList.add(new jba(0));
            if (pbaVar != null) {
                eba ebaVar = pbaVar.s;
                boolean z = pbaVar.j;
                if (pbaVar.b() <= 0 && (z || (!pbaVar.e && !pbaVar.m))) {
                    if (!TextUtils.isEmpty(ebaVar.c)) {
                        arrayList.add(new jba(7));
                    } else if (z) {
                        arrayList.add(new jba(5));
                    } else if (pbaVar.a <= 0) {
                        arrayList.add(new jba(5));
                    } else if (ebaVar.b) {
                        arrayList.add(new jba(8));
                    } else {
                        arrayList.add(new jba(10));
                    }
                }
            }
            if (pbaVar != null) {
                ArrayList arrayList2 = pbaVar.g;
                ArrayList arrayList3 = pbaVar.i;
                if (pbaVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new jba((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new jba((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (pbaVar != null) {
                if (pbaVar.e || pbaVar.m) {
                    if (pbaVar.b() <= 0) {
                        arrayList.add(new jba(6));
                    } else {
                        arrayList.add(new jba(4));
                    }
                } else if (pbaVar.k) {
                    arrayList.add(new jba(11));
                } else {
                    eba ebaVar2 = pbaVar.s;
                    if (pbaVar.b() < pbaVar.a && TextUtils.isEmpty(ebaVar2.c) && !ebaVar2.b) {
                        arrayList.add(new jba(12));
                    }
                }
            }
        }
        arrayList.add(new jba(9));
        f();
    }

    @Override // df9
    public final int b() {
        return this.c.size();
    }

    @Override // df9
    public final int d(int i) {
        return ((jba) this.c.get(i)).a;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        TLRPC.Peer peer;
        TLRPC.Message message;
        long j;
        TLRPC.Chat chat;
        TLRPC.User user;
        String str;
        long j2;
        boolean z;
        float f;
        byte b;
        String str2;
        TLRPC.Message message2;
        if (zf9Var.f != 1 || i < 0) {
            return;
        }
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            jba jbaVar = (jba) arrayList.get(i);
            bb9 bb9Var = (bb9) zf9Var.a;
            TL_stories.StoryView storyView = jbaVar.b;
            TL_stories.StoryReaction storyReaction = jbaVar.c;
            if (storyView != null) {
                if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                    peer = storyView.peer_id;
                } else if (!(storyView instanceof TL_stories.TL_storyViewPublicForward) || (message2 = storyView.message) == null) {
                    peer = new TLRPC.TL_peerUser();
                    peer.user_id = storyView.user_id;
                } else {
                    peer = message2.peer_id;
                }
            } else if (storyReaction != null) {
                peer = storyReaction.peer_id;
                if ((storyReaction instanceof TL_stories.TL_storyReactionPublicForward) && (message = storyReaction.message) != null) {
                    peer = message.peer_id;
                }
            } else {
                peer = null;
            }
            long n = fi3.n(peer);
            qba qbaVar = this.d;
            int i2 = qbaVar.w;
            if (n >= 0) {
                user = li7.s1(i2).X1(Long.valueOf(n));
                j = n;
                chat = null;
            } else {
                TLRPC.Chat M0 = li7.s1(i2).M0(Long.valueOf(-n));
                j = n;
                chat = M0;
                user = null;
            }
            boolean remove = qbaVar.G.p.remove(Long.valueOf(j));
            if (storyView == null) {
                TLRPC.Reaction reaction = null;
                TLRPC.User user2 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction2 = tL_storyReaction.reaction;
                        boolean z2 = (reaction2 == null || (str = sc9.d(reaction2).f) == null || !str.equals("❤")) ? false : true;
                        if (!z2) {
                            reaction = tL_storyReaction.reaction;
                        }
                        bb9Var.c(user2, chat, reaction, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        bb9Var.c(user2, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        long j3 = storyReaction.message != null ? r5.date : 0L;
                        wba wbaVar = qbaVar.E;
                        bb9Var.c(user2, chat, null, false, j3, wbaVar == null ? null : wbaVar.a, true, true, remove);
                    }
                    byte b2 = i < arrayList.size() - 1 ? ((jba) arrayList.get(i + 1)).a : (byte) -1;
                    bb9Var.a = b2 == 1 || b2 == 11 || b2 == 12;
                    bb9Var.a(false, 1.0f);
                    return;
                }
                return;
            }
            TLRPC.Reaction reaction3 = storyView.reaction;
            if (reaction3 == null || (str2 = sc9.d(reaction3).f) == null || !str2.equals("❤")) {
                j2 = 0;
                z = false;
            } else {
                j2 = 0;
                z = true;
            }
            if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                f = 1.0f;
                b = 11;
                bb9Var.c(user, null, null, z, 0L, storyView.story, false, true, remove);
            } else {
                f = 1.0f;
                b = 11;
                TLRPC.Reaction reaction4 = null;
                TLRPC.User user3 = user;
                if (storyView instanceof TL_stories.TL_storyViewPublicForward) {
                    long j4 = storyView.message != null ? r8.date : j2;
                    wba wbaVar2 = qbaVar.E;
                    bb9Var.c(user3, null, null, z, j4, wbaVar2 == null ? null : wbaVar2.a, true, true, remove);
                } else {
                    if (!z) {
                        reaction4 = storyView.reaction;
                    }
                    bb9Var.c(user3, null, reaction4, z, storyView.date, null, false, true, remove);
                }
            }
            byte b3 = i < arrayList.size() + (-1) ? ((jba) arrayList.get(i + 1)).a : (byte) -1;
            bb9Var.a = b3 == 1 || b3 == b || b3 == 12;
            bb9Var.a(false, qbaVar.b(storyView) ? f : 0.5f);
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        qba qbaVar = this.d;
        int i2 = qbaVar.w;
        e83 e83Var = qbaVar.s;
        byte b = 1;
        byte b2 = 0;
        switch (i) {
            case 0:
                view = new kba(this, qbaVar.getContext(), b2);
                break;
            case 1:
                jb7 jb7Var = bb9.I;
                view = new lba(i2, e83Var, this, qbaVar.getContext());
                break;
            case 2:
            case 9:
            default:
                view = new kba(this, qbaVar.getContext(), b);
                break;
            case 3:
                view = new hn4(qbaVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                ao4 ao4Var = new ao4(qbaVar.getContext(), e83Var);
                ao4Var.setIsSingleCell(true);
                ao4Var.setViewType(28);
                ao4Var.x = false;
                view = ao4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                u42 u42Var = new u42(qbaVar.G.j ? 12 : (i == 10 || i == 7 || i == 8 || i == 5) ? 1 : 0, e83Var, this, qbaVar.getContext());
                xxa xxaVar = u42Var.d;
                if (i == 7) {
                    xxaVar.setVisibility(8);
                    u42Var.setSubtitle(jh6.M0(2131747829, null));
                } else if (i == 8) {
                    xxaVar.setVisibility(8);
                    u42Var.setSubtitle(jh6.M0(2131747884, null));
                } else if (i == 10) {
                    xxaVar.setVisibility(0);
                    xxaVar.setText(jh6.M0(2131745212, null));
                    u42Var.setSubtitle(jh6.M0(2131745214, null));
                } else if (qbaVar.G.j) {
                    xxaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) am.V2(jh6.M0(2131750830, null)));
                    boolean N3 = li7.s1(i2).N3();
                    hc6 hc6Var = u42Var.e;
                    if (!N3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) am.Q2(jh6.M0(2131750829, null), -1, 0, new mw9(qbaVar, (byte) 24), null));
                        String M0 = jh6.M0(2131748737, null);
                        mw9 mw9Var = new mw9(qbaVar, (byte) 24);
                        ((LinearLayout.LayoutParams) hc6Var.getLayoutParams()).topMargin = am.M(12.0f);
                        TextView textView = new TextView(u42Var.getContext());
                        textView.setText(M0);
                        int i3 = jwb.Hi;
                        ewb ewbVar = u42Var.n;
                        hxb.X(textView, i3, ewbVar);
                        textView.setPadding(am.M(45.0f), am.M(12.0f), am.M(45.0f), am.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(am.o());
                        textView.setTextSize(1, 15.0f);
                        dz8 dz8Var = new dz8(u42Var.getContext(), (byte) 13);
                        dz8Var.setOnClickListener(new opa(mw9Var, (byte) 14));
                        int M = am.M(8.0f);
                        int i4 = jwb.Di;
                        int w0 = jwb.w0(i4, ewbVar);
                        int o = vo2.o(jwb.w0(i3, ewbVar), 30);
                        pg0 i0 = jwb.i0(M, M, M, M, w0, o, o);
                        dxb M2 = hxb.M(i4);
                        dxb g = hxb.g(i3, 30);
                        dz8Var.setBackground(i0);
                        hxb.j(dz8Var, i0, M2, g, ewbVar);
                        n7f.b(dz8Var, 0.05f, 1.5f);
                        dz8Var.addView(textView);
                        xwb xwbVar = u42Var.a;
                        xwbVar.setClipChildren(false);
                        xwbVar.addView(dz8Var, b1f.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    hc6Var.setText(spannableStringBuilder);
                } else {
                    xxaVar.setVisibility(0);
                    if (qbaVar.G.f) {
                        xxaVar.setText(jh6.M0(2131747837, null));
                        u42Var.setSubtitle(jh6.M0(2131747835, null));
                    } else {
                        xxaVar.setText(jh6.M0(2131747794, null));
                        u42Var.setSubtitle(jh6.M0(2131747793, null));
                    }
                }
                u42Var.e(false, false);
                view = u42Var;
                break;
            case 6:
                ao4 ao4Var2 = new ao4(qbaVar.getContext(), e83Var);
                ao4Var2.setIsSingleCell(true);
                ao4Var2.setIgnoreHeightCheck(true);
                ao4Var2.setItemsCount(20);
                ao4Var2.setViewType(28);
                ao4Var2.x = false;
                view = ao4Var2;
                break;
            case 11:
            case 12:
                hc6 hc6Var2 = new hc6(qbaVar.getContext(), null);
                hc6Var2.setTextSize(1, 13.0f);
                hxb.X(hc6Var2, jwb.y6, e83Var);
                hxb.G(hc6Var2, jwb.J6, e83Var);
                int M3 = am.M(16.0f);
                int M4 = am.M(21.0f);
                hc6Var2.setPadding(M4, M3, M4, M3);
                hc6Var2.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                hc6Var2.setGravity(17);
                hc6Var2.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    hc6Var2.setText(am.Q2(jh6.M0(2131744019, null), -1, 0, new mw9(this, (byte) 23), null));
                } else {
                    hc6Var2.setText(jh6.M0(2131745213, null));
                }
                hc6Var2.setLayoutParams(new lf9(-1, -2));
                view = hc6Var2;
                break;
        }
        return new ie9(view);
    }
}
