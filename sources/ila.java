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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ila extends tn9 {
    public final ArrayList c = new ArrayList();
    public final /* synthetic */ mla d;

    public ila(mla mlaVar) {
        this.d = mlaVar;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return vo9Var.f == 1;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        mla mlaVar = this.d;
        lla llaVar = mlaVar.I;
        int i = 0;
        if (mlaVar.U) {
            arrayList.add(new fla(0));
            arrayList.add(new fla(6));
        } else {
            arrayList.add(new fla(0));
            if (llaVar != null) {
                ala alaVar = llaVar.s;
                boolean z = llaVar.j;
                if (llaVar.b() <= 0 && (z || (!llaVar.e && !llaVar.m))) {
                    if (!TextUtils.isEmpty(alaVar.c)) {
                        arrayList.add(new fla(7));
                    } else if (z) {
                        arrayList.add(new fla(5));
                    } else if (llaVar.a <= 0) {
                        arrayList.add(new fla(5));
                    } else if (alaVar.b) {
                        arrayList.add(new fla(8));
                    } else {
                        arrayList.add(new fla(10));
                    }
                }
            }
            if (llaVar != null) {
                ArrayList arrayList2 = llaVar.g;
                ArrayList arrayList3 = llaVar.i;
                if (llaVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new fla((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new fla((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (llaVar != null) {
                if (llaVar.e || llaVar.m) {
                    if (llaVar.b() <= 0) {
                        arrayList.add(new fla(6));
                    } else {
                        arrayList.add(new fla(4));
                    }
                } else if (llaVar.k) {
                    arrayList.add(new fla(11));
                } else {
                    ala alaVar2 = llaVar.s;
                    if (llaVar.b() < llaVar.a && TextUtils.isEmpty(alaVar2.c) && !alaVar2.b) {
                        arrayList.add(new fla(12));
                    }
                }
            }
        }
        arrayList.add(new fla(9));
        f();
    }

    @Override // zn9
    public final int b() {
        return this.c.size();
    }

    @Override // zn9
    public final int d(int i) {
        return ((fla) this.c.get(i)).a;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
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
        if (vo9Var.f != 1 || i < 0) {
            return;
        }
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            fla flaVar = (fla) arrayList.get(i);
            yj9 yj9Var = (yj9) vo9Var.a;
            TL_stories.StoryView storyView = flaVar.b;
            TL_stories.StoryReaction storyReaction = flaVar.c;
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
            long n = im3.n(peer);
            mla mlaVar = this.d;
            int i2 = mlaVar.w;
            if (n >= 0) {
                user = cq7.w1(i2).b2(Long.valueOf(n));
                j = n;
                chat = null;
            } else {
                TLRPC.Chat O0 = cq7.w1(i2).O0(Long.valueOf(-n));
                j = n;
                chat = O0;
                user = null;
            }
            boolean remove = mlaVar.J.p.remove(Long.valueOf(j));
            if (storyView == null) {
                TLRPC.Reaction reaction = null;
                TLRPC.User user2 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction2 = tL_storyReaction.reaction;
                        boolean z2 = (reaction2 == null || (str = pl9.d(reaction2).f) == null || !str.equals("❤")) ? false : true;
                        if (!z2) {
                            reaction = tL_storyReaction.reaction;
                        }
                        yj9Var.c(user2, chat, reaction, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        yj9Var.c(user2, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        long j3 = storyReaction.message != null ? r5.date : 0L;
                        sla slaVar = mlaVar.H;
                        yj9Var.c(user2, chat, null, false, j3, slaVar == null ? null : slaVar.a, true, true, remove);
                    }
                    byte b2 = i < arrayList.size() - 1 ? ((fla) arrayList.get(i + 1)).a : (byte) -1;
                    yj9Var.a = b2 == 1 || b2 == 11 || b2 == 12;
                    yj9Var.a(false, 1.0f);
                    return;
                }
                return;
            }
            TLRPC.Reaction reaction3 = storyView.reaction;
            if (reaction3 == null || (str2 = pl9.d(reaction3).f) == null || !str2.equals("❤")) {
                j2 = 0;
                z = false;
            } else {
                j2 = 0;
                z = true;
            }
            if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                f = 1.0f;
                b = 11;
                yj9Var.c(user, null, null, z, 0L, storyView.story, false, true, remove);
            } else {
                f = 1.0f;
                b = 11;
                TLRPC.Reaction reaction4 = null;
                TLRPC.User user3 = user;
                if (storyView instanceof TL_stories.TL_storyViewPublicForward) {
                    long j4 = storyView.message != null ? r8.date : j2;
                    sla slaVar2 = mlaVar.H;
                    yj9Var.c(user3, null, null, z, j4, slaVar2 == null ? null : slaVar2.a, true, true, remove);
                } else {
                    if (!z) {
                        reaction4 = storyView.reaction;
                    }
                    yj9Var.c(user3, null, reaction4, z, storyView.date, null, false, true, remove);
                }
            }
            byte b3 = i < arrayList.size() + (-1) ? ((fla) arrayList.get(i + 1)).a : (byte) -1;
            yj9Var.a = b3 == 1 || b3 == b || b3 == 12;
            yj9Var.a(false, mlaVar.b(storyView) ? f : 0.5f);
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        mla mlaVar = this.d;
        int i2 = mlaVar.w;
        ab3 ab3Var = mlaVar.s;
        byte b = 17;
        byte b2 = 1;
        byte b3 = 0;
        switch (i) {
            case 0:
                view = new gla(this, mlaVar.getContext(), b3);
                break;
            case 1:
                wi7 wi7Var = yj9.L;
                view = new hla(i2, ab3Var, this, mlaVar.getContext());
                break;
            case 2:
            case 9:
            default:
                view = new gla(this, mlaVar.getContext(), b2);
                break;
            case 3:
                view = new us4(mlaVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                nt4 nt4Var = new nt4(mlaVar.getContext(), ab3Var);
                nt4Var.setIsSingleCell(true);
                nt4Var.setViewType(28);
                nt4Var.x = false;
                view = nt4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                r62 r62Var = new r62(mlaVar.J.j ? 12 : (i == 10 || i == 7 || i == 8 || i == 5) ? 1 : 0, ab3Var, this, mlaVar.getContext());
                f8b f8bVar = r62Var.d;
                if (i == 7) {
                    f8bVar.setVisibility(8);
                    r62Var.setSubtitle(uo6.M0(2131747736, null));
                } else if (i == 8) {
                    f8bVar.setVisibility(8);
                    r62Var.setSubtitle(uo6.M0(2131747791, null));
                } else if (i == 10) {
                    f8bVar.setVisibility(0);
                    f8bVar.setText(uo6.M0(2131745118, null));
                    r62Var.setSubtitle(uo6.M0(2131745120, null));
                } else if (mlaVar.J.j) {
                    f8bVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) cn.W2(uo6.M0(2131750794, null)));
                    boolean S3 = cq7.w1(i2).S3();
                    tj6 tj6Var = r62Var.e;
                    if (!S3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) cn.R2(uo6.M0(2131750793, null), -1, 0, new kia(mlaVar, (byte) 5), null));
                        String M0 = uo6.M0(2131748649, null);
                        kia kiaVar = new kia(mlaVar, (byte) 5);
                        ((LinearLayout.LayoutParams) tj6Var.getLayoutParams()).topMargin = cn.M(12.0f);
                        TextView textView = new TextView(r62Var.getContext());
                        textView.setText(M0);
                        int i3 = d7c.Bi;
                        z6c z6cVar = r62Var.n;
                        f8c.X(textView, i3, z6cVar);
                        textView.setPadding(cn.M(45.0f), cn.M(12.0f), cn.M(45.0f), cn.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(cn.o());
                        textView.setTextSize(1, 15.0f);
                        s79 s79Var = new s79(r62Var.getContext(), (byte) 12);
                        s79Var.setOnClickListener(new usa(kiaVar, b));
                        int M = cn.M(8.0f);
                        int i4 = d7c.xi;
                        int u0 = d7c.u0(i4, z6cVar);
                        int p = mr2.p(d7c.u0(i3, z6cVar), 30);
                        k3a h0 = d7c.h0(M, M, M, M, u0, p, p);
                        b8c M2 = f8c.M(i4);
                        b8c g = f8c.g(i3, 30);
                        s79Var.setBackground(h0);
                        f8c.j(s79Var, h0, M2, g, z6cVar);
                        slf.b(s79Var, 0.05f, 1.5f);
                        s79Var.addView(textView);
                        r7c r7cVar = r62Var.a;
                        r7cVar.setClipChildren(false);
                        r7cVar.addView(s79Var, eff.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    tj6Var.setText(spannableStringBuilder);
                } else {
                    f8bVar.setVisibility(0);
                    if (mlaVar.J.f) {
                        f8bVar.setText(uo6.M0(2131747744, null));
                        r62Var.setSubtitle(uo6.M0(2131747742, null));
                    } else {
                        f8bVar.setText(uo6.M0(2131747701, null));
                        r62Var.setSubtitle(uo6.M0(2131747700, null));
                    }
                }
                r62Var.e(false, false);
                view = r62Var;
                break;
            case 6:
                nt4 nt4Var2 = new nt4(mlaVar.getContext(), ab3Var);
                nt4Var2.setIsSingleCell(true);
                nt4Var2.setIgnoreHeightCheck(true);
                nt4Var2.setItemsCount(20);
                nt4Var2.setViewType(28);
                nt4Var2.x = false;
                view = nt4Var2;
                break;
            case 11:
            case 12:
                tj6 tj6Var2 = new tj6(mlaVar.getContext(), null);
                tj6Var2.setTextSize(1, 13.0f);
                f8c.X(tj6Var2, d7c.s6, ab3Var);
                f8c.G(tj6Var2, d7c.D6, ab3Var);
                int M3 = cn.M(16.0f);
                int M4 = cn.M(21.0f);
                tj6Var2.setPadding(M4, M3, M4, M3);
                tj6Var2.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                tj6Var2.setGravity(17);
                tj6Var2.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    tj6Var2.setText(cn.R2(uo6.M0(2131743896, null), -1, 0, new kia(this, (byte) 4), null));
                } else {
                    tj6Var2.setText(uo6.M0(2131745119, null));
                }
                tj6Var2.setLayoutParams(new ho9(-1, -2));
                view = tj6Var2;
                break;
        }
        return new en9(view);
    }
}
