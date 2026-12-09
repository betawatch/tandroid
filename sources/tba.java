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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class tba extends gf9 {
    public final ArrayList c = new ArrayList();
    public final /* synthetic */ xba d;

    public tba(xba xbaVar) {
        this.d = xbaVar;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return ig9Var.f == 1;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        xba xbaVar = this.d;
        wba wbaVar = xbaVar.F;
        int i = 0;
        if (xbaVar.R) {
            arrayList.add(new qba(0));
            arrayList.add(new qba(6));
        } else {
            arrayList.add(new qba(0));
            if (wbaVar != null) {
                lba lbaVar = wbaVar.s;
                boolean z = wbaVar.j;
                if (wbaVar.b() <= 0 && (z || (!wbaVar.e && !wbaVar.m))) {
                    if (!TextUtils.isEmpty(lbaVar.c)) {
                        arrayList.add(new qba(7));
                    } else if (z) {
                        arrayList.add(new qba(5));
                    } else if (wbaVar.a <= 0) {
                        arrayList.add(new qba(5));
                    } else if (lbaVar.b) {
                        arrayList.add(new qba(8));
                    } else {
                        arrayList.add(new qba(10));
                    }
                }
            }
            if (wbaVar != null) {
                ArrayList arrayList2 = wbaVar.g;
                ArrayList arrayList3 = wbaVar.i;
                if (wbaVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new qba((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new qba((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (wbaVar != null) {
                if (wbaVar.e || wbaVar.m) {
                    if (wbaVar.b() <= 0) {
                        arrayList.add(new qba(6));
                    } else {
                        arrayList.add(new qba(4));
                    }
                } else if (wbaVar.k) {
                    arrayList.add(new qba(11));
                } else {
                    lba lbaVar2 = wbaVar.s;
                    if (wbaVar.b() < wbaVar.a && TextUtils.isEmpty(lbaVar2.c) && !lbaVar2.b) {
                        arrayList.add(new qba(12));
                    }
                }
            }
        }
        arrayList.add(new qba(9));
        f();
    }

    @Override // mf9
    public final int b() {
        return this.c.size();
    }

    @Override // mf9
    public final int d(int i) {
        return ((qba) this.c.get(i)).a;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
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
        if (ig9Var.f != 1 || i < 0) {
            return;
        }
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            qba qbaVar = (qba) arrayList.get(i);
            kb9 kb9Var = (kb9) ig9Var.a;
            TL_stories.StoryView storyView = qbaVar.b;
            TL_stories.StoryReaction storyReaction = qbaVar.c;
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
            long n = gi3.n(peer);
            xba xbaVar = this.d;
            int i2 = xbaVar.w;
            if (n >= 0) {
                user = xi7.s1(i2).X1(Long.valueOf(n));
                j = n;
                chat = null;
            } else {
                TLRPC.Chat M0 = xi7.s1(i2).M0(Long.valueOf(-n));
                j = n;
                chat = M0;
                user = null;
            }
            boolean remove = xbaVar.G.p.remove(Long.valueOf(j));
            if (storyView == null) {
                TLRPC.Reaction reaction = null;
                TLRPC.User user2 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction2 = tL_storyReaction.reaction;
                        boolean z2 = (reaction2 == null || (str = bd9.d(reaction2).f) == null || !str.equals("❤")) ? false : true;
                        if (!z2) {
                            reaction = tL_storyReaction.reaction;
                        }
                        kb9Var.c(user2, chat, reaction, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        kb9Var.c(user2, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        long j3 = storyReaction.message != null ? r5.date : 0L;
                        dca dcaVar = xbaVar.E;
                        kb9Var.c(user2, chat, null, false, j3, dcaVar == null ? null : dcaVar.a, true, true, remove);
                    }
                    byte b2 = i < arrayList.size() - 1 ? ((qba) arrayList.get(i + 1)).a : (byte) -1;
                    kb9Var.a = b2 == 1 || b2 == 11 || b2 == 12;
                    kb9Var.a(false, 1.0f);
                    return;
                }
                return;
            }
            TLRPC.Reaction reaction3 = storyView.reaction;
            if (reaction3 == null || (str2 = bd9.d(reaction3).f) == null || !str2.equals("❤")) {
                j2 = 0;
                z = false;
            } else {
                j2 = 0;
                z = true;
            }
            if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                f = 1.0f;
                b = 11;
                kb9Var.c(user, null, null, z, 0L, storyView.story, false, true, remove);
            } else {
                f = 1.0f;
                b = 11;
                TLRPC.Reaction reaction4 = null;
                TLRPC.User user3 = user;
                if (storyView instanceof TL_stories.TL_storyViewPublicForward) {
                    long j4 = storyView.message != null ? r8.date : j2;
                    dca dcaVar2 = xbaVar.E;
                    kb9Var.c(user3, null, null, z, j4, dcaVar2 == null ? null : dcaVar2.a, true, true, remove);
                } else {
                    if (!z) {
                        reaction4 = storyView.reaction;
                    }
                    kb9Var.c(user3, null, reaction4, z, storyView.date, null, false, true, remove);
                }
            }
            byte b3 = i < arrayList.size() + (-1) ? ((qba) arrayList.get(i + 1)).a : (byte) -1;
            kb9Var.a = b3 == 1 || b3 == b || b3 == 12;
            kb9Var.a(false, xbaVar.b(storyView) ? f : 0.5f);
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        xba xbaVar = this.d;
        int i2 = xbaVar.w;
        g83 g83Var = xbaVar.s;
        byte b = 1;
        byte b2 = 0;
        switch (i) {
            case 0:
                view = new rba(this, xbaVar.getContext(), b2);
                break;
            case 1:
                vb7 vb7Var = kb9.I;
                view = new sba(i2, g83Var, this, xbaVar.getContext());
                break;
            case 2:
            case 9:
            default:
                view = new rba(this, xbaVar.getContext(), b);
                break;
            case 3:
                view = new in4(xbaVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                bo4 bo4Var = new bo4(xbaVar.getContext(), g83Var);
                bo4Var.setIsSingleCell(true);
                bo4Var.setViewType(28);
                bo4Var.x = false;
                view = bo4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                y42 y42Var = new y42(xbaVar.G.j ? 12 : (i == 10 || i == 7 || i == 8 || i == 5) ? 1 : 0, g83Var, this, xbaVar.getContext());
                dya dyaVar = y42Var.d;
                if (i == 7) {
                    dyaVar.setVisibility(8);
                    y42Var.setSubtitle(kh6.M0(2131747837, null));
                } else if (i == 8) {
                    dyaVar.setVisibility(8);
                    y42Var.setSubtitle(kh6.M0(2131747892, null));
                } else if (i == 10) {
                    dyaVar.setVisibility(0);
                    dyaVar.setText(kh6.M0(2131745226, null));
                    y42Var.setSubtitle(kh6.M0(2131745228, null));
                } else if (xbaVar.G.j) {
                    dyaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) bm.V2(kh6.M0(2131750829, null)));
                    boolean N3 = xi7.s1(i2).N3();
                    ic6 ic6Var = y42Var.e;
                    if (!N3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) bm.Q2(kh6.M0(2131750828, null), -1, 0, new ku9(xbaVar, (byte) 26), null));
                        String M0 = kh6.M0(2131748745, null);
                        ku9 ku9Var = new ku9(xbaVar, (byte) 26);
                        ((LinearLayout.LayoutParams) ic6Var.getLayoutParams()).topMargin = bm.M(12.0f);
                        TextView textView = new TextView(y42Var.getContext());
                        textView.setText(M0);
                        int i3 = nwb.Hi;
                        iwb iwbVar = y42Var.n;
                        lxb.X(textView, i3, iwbVar);
                        textView.setPadding(bm.M(45.0f), bm.M(12.0f), bm.M(45.0f), bm.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(bm.o());
                        textView.setTextSize(1, 15.0f);
                        mz8 mz8Var = new mz8(y42Var.getContext(), (byte) 13);
                        mz8Var.setOnClickListener(new lra(ku9Var, (byte) 12));
                        int M = bm.M(8.0f);
                        int i4 = nwb.Di;
                        int w0 = nwb.w0(i4, iwbVar);
                        int o = vo2.o(nwb.w0(i3, iwbVar), 30);
                        pg0 i0 = nwb.i0(M, M, M, M, w0, o, o);
                        hxb M2 = lxb.M(i4);
                        hxb g = lxb.g(i3, 30);
                        mz8Var.setBackground(i0);
                        lxb.j(mz8Var, i0, M2, g, iwbVar);
                        w7f.b(mz8Var, 0.05f, 1.5f);
                        mz8Var.addView(textView);
                        bxb bxbVar = y42Var.a;
                        bxbVar.setClipChildren(false);
                        bxbVar.addView(mz8Var, k1f.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    ic6Var.setText(spannableStringBuilder);
                } else {
                    dyaVar.setVisibility(0);
                    if (xbaVar.G.f) {
                        dyaVar.setText(kh6.M0(2131747845, null));
                        y42Var.setSubtitle(kh6.M0(2131747843, null));
                    } else {
                        dyaVar.setText(kh6.M0(2131747802, null));
                        y42Var.setSubtitle(kh6.M0(2131747801, null));
                    }
                }
                y42Var.e(false, false);
                view = y42Var;
                break;
            case 6:
                bo4 bo4Var2 = new bo4(xbaVar.getContext(), g83Var);
                bo4Var2.setIsSingleCell(true);
                bo4Var2.setIgnoreHeightCheck(true);
                bo4Var2.setItemsCount(20);
                bo4Var2.setViewType(28);
                bo4Var2.x = false;
                view = bo4Var2;
                break;
            case 11:
            case 12:
                ic6 ic6Var2 = new ic6(xbaVar.getContext(), null);
                ic6Var2.setTextSize(1, 13.0f);
                lxb.X(ic6Var2, nwb.y6, g83Var);
                lxb.G(ic6Var2, nwb.J6, g83Var);
                int M3 = bm.M(16.0f);
                int M4 = bm.M(21.0f);
                ic6Var2.setPadding(M4, M3, M4, M3);
                ic6Var2.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                ic6Var2.setGravity(17);
                ic6Var2.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    ic6Var2.setText(bm.Q2(kh6.M0(2131744033, null), -1, 0, new ku9(this, (byte) 25), null));
                } else {
                    ic6Var2.setText(kh6.M0(2131745227, null));
                }
                ic6Var2.setLayoutParams(new uf9(-1, -2));
                view = ic6Var2;
                break;
        }
        return new re9(view);
    }
}
