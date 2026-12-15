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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class tca extends cg9 {
    public final ArrayList c = new ArrayList();
    public final /* synthetic */ xca d;

    public tca(xca xcaVar) {
        this.d = xcaVar;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return eh9Var.f == 1;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        xca xcaVar = this.d;
        wca wcaVar = xcaVar.F;
        int i = 0;
        if (xcaVar.R) {
            arrayList.add(new qca(0));
            arrayList.add(new qca(6));
        } else {
            arrayList.add(new qca(0));
            if (wcaVar != null) {
                lca lcaVar = wcaVar.s;
                boolean z = wcaVar.j;
                if (wcaVar.b() <= 0 && (z || (!wcaVar.e && !wcaVar.m))) {
                    if (!TextUtils.isEmpty(lcaVar.c)) {
                        arrayList.add(new qca(7));
                    } else if (z) {
                        arrayList.add(new qca(5));
                    } else if (wcaVar.a <= 0) {
                        arrayList.add(new qca(5));
                    } else if (lcaVar.b) {
                        arrayList.add(new qca(8));
                    } else {
                        arrayList.add(new qca(10));
                    }
                }
            }
            if (wcaVar != null) {
                ArrayList arrayList2 = wcaVar.g;
                ArrayList arrayList3 = wcaVar.i;
                if (wcaVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new qca((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new qca((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (wcaVar != null) {
                if (wcaVar.e || wcaVar.m) {
                    if (wcaVar.b() <= 0) {
                        arrayList.add(new qca(6));
                    } else {
                        arrayList.add(new qca(4));
                    }
                } else if (wcaVar.k) {
                    arrayList.add(new qca(11));
                } else {
                    lca lcaVar2 = wcaVar.s;
                    if (wcaVar.b() < wcaVar.a && TextUtils.isEmpty(lcaVar2.c) && !lcaVar2.b) {
                        arrayList.add(new qca(12));
                    }
                }
            }
        }
        arrayList.add(new qca(9));
        f();
    }

    @Override // ig9
    public final int b() {
        return this.c.size();
    }

    @Override // ig9
    public final int d(int i) {
        return ((qca) this.c.get(i)).a;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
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
        if (eh9Var.f != 1 || i < 0) {
            return;
        }
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            qca qcaVar = (qca) arrayList.get(i);
            fc9 fc9Var = (fc9) eh9Var.a;
            TL_stories.StoryView storyView = qcaVar.b;
            TL_stories.StoryReaction storyReaction = qcaVar.c;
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
            long n = si3.n(peer);
            xca xcaVar = this.d;
            int i2 = xcaVar.w;
            if (n >= 0) {
                user = lj7.s1(i2).X1(Long.valueOf(n));
                j = n;
                chat = null;
            } else {
                TLRPC.Chat M0 = lj7.s1(i2).M0(Long.valueOf(-n));
                j = n;
                chat = M0;
                user = null;
            }
            boolean remove = xcaVar.G.p.remove(Long.valueOf(j));
            if (storyView == null) {
                TLRPC.Reaction reaction = null;
                TLRPC.User user2 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction2 = tL_storyReaction.reaction;
                        boolean z2 = (reaction2 == null || (str = xd9.d(reaction2).f) == null || !str.equals("❤")) ? false : true;
                        if (!z2) {
                            reaction = tL_storyReaction.reaction;
                        }
                        fc9Var.c(user2, chat, reaction, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        fc9Var.c(user2, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        long j3 = storyReaction.message != null ? r5.date : 0L;
                        dda ddaVar = xcaVar.E;
                        fc9Var.c(user2, chat, null, false, j3, ddaVar == null ? null : ddaVar.a, true, true, remove);
                    }
                    byte b2 = i < arrayList.size() - 1 ? ((qca) arrayList.get(i + 1)).a : (byte) -1;
                    fc9Var.a = b2 == 1 || b2 == 11 || b2 == 12;
                    fc9Var.a(false, 1.0f);
                    return;
                }
                return;
            }
            TLRPC.Reaction reaction3 = storyView.reaction;
            if (reaction3 == null || (str2 = xd9.d(reaction3).f) == null || !str2.equals("❤")) {
                j2 = 0;
                z = false;
            } else {
                j2 = 0;
                z = true;
            }
            if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                f = 1.0f;
                b = 11;
                fc9Var.c(user, null, null, z, 0L, storyView.story, false, true, remove);
            } else {
                f = 1.0f;
                b = 11;
                TLRPC.Reaction reaction4 = null;
                TLRPC.User user3 = user;
                if (storyView instanceof TL_stories.TL_storyViewPublicForward) {
                    long j4 = storyView.message != null ? r8.date : j2;
                    dda ddaVar2 = xcaVar.E;
                    fc9Var.c(user3, null, null, z, j4, ddaVar2 == null ? null : ddaVar2.a, true, true, remove);
                } else {
                    if (!z) {
                        reaction4 = storyView.reaction;
                    }
                    fc9Var.c(user3, null, reaction4, z, storyView.date, null, false, true, remove);
                }
            }
            byte b3 = i < arrayList.size() + (-1) ? ((qca) arrayList.get(i + 1)).a : (byte) -1;
            fc9Var.a = b3 == 1 || b3 == b || b3 == 12;
            fc9Var.a(false, xcaVar.b(storyView) ? f : 0.5f);
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        xca xcaVar = this.d;
        int i2 = xcaVar.w;
        s83 s83Var = xcaVar.s;
        byte b = 1;
        byte b2 = 0;
        switch (i) {
            case 0:
                view = new rca(this, xcaVar.getContext(), b2);
                break;
            case 1:
                hc7 hc7Var = fc9.I;
                view = new sca(i2, s83Var, this, xcaVar.getContext());
                break;
            case 2:
            case 9:
            default:
                view = new rca(this, xcaVar.getContext(), b);
                break;
            case 3:
                view = new xn4(xcaVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                qo4 qo4Var = new qo4(xcaVar.getContext(), s83Var);
                qo4Var.setIsSingleCell(true);
                qo4Var.setViewType(28);
                qo4Var.x = false;
                view = qo4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                u42 u42Var = new u42(xcaVar.G.j ? 12 : (i == 10 || i == 7 || i == 8 || i == 5) ? 1 : 0, s83Var, this, xcaVar.getContext());
                kza kzaVar = u42Var.d;
                if (i == 7) {
                    kzaVar.setVisibility(8);
                    u42Var.setSubtitle(hi6.M0(2131747813, null));
                } else if (i == 8) {
                    kzaVar.setVisibility(8);
                    u42Var.setSubtitle(hi6.M0(2131747868, null));
                } else if (i == 10) {
                    kzaVar.setVisibility(0);
                    kzaVar.setText(hi6.M0(2131745196, null));
                    u42Var.setSubtitle(hi6.M0(2131745198, null));
                } else if (xcaVar.G.j) {
                    kzaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) bm.V2(hi6.M0(2131750830, null)));
                    boolean N3 = lj7.s1(i2).N3();
                    fd6 fd6Var = u42Var.e;
                    if (!N3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) bm.Q2(hi6.M0(2131750829, null), -1, 0, new iv9(xcaVar, (byte) 27), null));
                        String M0 = hi6.M0(2131748728, null);
                        iv9 iv9Var = new iv9(xcaVar, (byte) 27);
                        ((LinearLayout.LayoutParams) fd6Var.getLayoutParams()).topMargin = bm.M(12.0f);
                        TextView textView = new TextView(u42Var.getContext());
                        textView.setText(M0);
                        int i3 = cyb.Bi;
                        yxb yxbVar = u42Var.n;
                        ezb.X(textView, i3, yxbVar);
                        textView.setPadding(bm.M(45.0f), bm.M(12.0f), bm.M(45.0f), bm.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(bm.o());
                        textView.setTextSize(1, 15.0f);
                        j09 j09Var = new j09(u42Var.getContext(), (byte) 13);
                        j09Var.setOnClickListener(new mra(iv9Var, (byte) 13));
                        int M = bm.M(8.0f);
                        int i4 = cyb.xi;
                        int u0 = cyb.u0(i4, yxbVar);
                        int o = hp2.o(cyb.u0(i3, yxbVar), 30);
                        wv9 g0 = cyb.g0(M, M, M, M, u0, o, o);
                        azb M2 = ezb.M(i4);
                        azb g = ezb.g(i3, 30);
                        j09Var.setBackground(g0);
                        ezb.j(j09Var, g0, M2, g, yxbVar);
                        r9f.b(j09Var, 0.05f, 1.5f);
                        j09Var.addView(textView);
                        qyb qybVar = u42Var.a;
                        qybVar.setClipChildren(false);
                        qybVar.addView(j09Var, h3f.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    fd6Var.setText(spannableStringBuilder);
                } else {
                    kzaVar.setVisibility(0);
                    if (xcaVar.G.f) {
                        kzaVar.setText(hi6.M0(2131747821, null));
                        u42Var.setSubtitle(hi6.M0(2131747819, null));
                    } else {
                        kzaVar.setText(hi6.M0(2131747778, null));
                        u42Var.setSubtitle(hi6.M0(2131747777, null));
                    }
                }
                u42Var.e(false, false);
                view = u42Var;
                break;
            case 6:
                qo4 qo4Var2 = new qo4(xcaVar.getContext(), s83Var);
                qo4Var2.setIsSingleCell(true);
                qo4Var2.setIgnoreHeightCheck(true);
                qo4Var2.setItemsCount(20);
                qo4Var2.setViewType(28);
                qo4Var2.x = false;
                view = qo4Var2;
                break;
            case 11:
            case 12:
                fd6 fd6Var2 = new fd6(xcaVar.getContext(), null);
                fd6Var2.setTextSize(1, 13.0f);
                ezb.X(fd6Var2, cyb.s6, s83Var);
                ezb.G(fd6Var2, cyb.D6, s83Var);
                int M3 = bm.M(16.0f);
                int M4 = bm.M(21.0f);
                fd6Var2.setPadding(M4, M3, M4, M3);
                fd6Var2.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                fd6Var2.setGravity(17);
                fd6Var2.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    fd6Var2.setText(bm.Q2(hi6.M0(2131744003, null), -1, 0, new iv9(this, (byte) 26), null));
                } else {
                    fd6Var2.setText(hi6.M0(2131745197, null));
                }
                fd6Var2.setLayoutParams(new qg9(-1, -2));
                view = fd6Var2;
                break;
        }
        return new nf9(view);
    }
}
