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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qca extends zf9 {
    public final ArrayList c = new ArrayList();
    public final /* synthetic */ uca d;

    public qca(uca ucaVar) {
        this.d = ucaVar;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return bh9Var.f == 1;
    }

    public final void E() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        uca ucaVar = this.d;
        tca tcaVar = ucaVar.F;
        int i = 0;
        if (ucaVar.R) {
            arrayList.add(new nca(0));
            arrayList.add(new nca(6));
        } else {
            arrayList.add(new nca(0));
            if (tcaVar != null) {
                ica icaVar = tcaVar.s;
                boolean z = tcaVar.j;
                if (tcaVar.b() <= 0 && (z || (!tcaVar.e && !tcaVar.m))) {
                    if (!TextUtils.isEmpty(icaVar.c)) {
                        arrayList.add(new nca(7));
                    } else if (z) {
                        arrayList.add(new nca(5));
                    } else if (tcaVar.a <= 0) {
                        arrayList.add(new nca(5));
                    } else if (icaVar.b) {
                        arrayList.add(new nca(8));
                    } else {
                        arrayList.add(new nca(10));
                    }
                }
            }
            if (tcaVar != null) {
                ArrayList arrayList2 = tcaVar.g;
                ArrayList arrayList3 = tcaVar.i;
                if (tcaVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new nca((TL_stories.StoryReaction) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new nca((TL_stories.StoryView) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (tcaVar != null) {
                if (tcaVar.e || tcaVar.m) {
                    if (tcaVar.b() <= 0) {
                        arrayList.add(new nca(6));
                    } else {
                        arrayList.add(new nca(4));
                    }
                } else if (tcaVar.k) {
                    arrayList.add(new nca(11));
                } else {
                    ica icaVar2 = tcaVar.s;
                    if (tcaVar.b() < tcaVar.a && TextUtils.isEmpty(icaVar2.c) && !icaVar2.b) {
                        arrayList.add(new nca(12));
                    }
                }
            }
        }
        arrayList.add(new nca(9));
        f();
    }

    @Override // fg9
    public final int b() {
        return this.c.size();
    }

    @Override // fg9
    public final int d(int i) {
        return ((nca) this.c.get(i)).a;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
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
        if (bh9Var.f != 1 || i < 0) {
            return;
        }
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            nca ncaVar = (nca) arrayList.get(i);
            cc9 cc9Var = (cc9) bh9Var.a;
            TL_stories.StoryView storyView = ncaVar.b;
            TL_stories.StoryReaction storyReaction = ncaVar.c;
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
            long n = ri3.n(peer);
            uca ucaVar = this.d;
            int i2 = ucaVar.w;
            if (n >= 0) {
                user = ij7.s1(i2).X1(Long.valueOf(n));
                j = n;
                chat = null;
            } else {
                TLRPC.Chat M0 = ij7.s1(i2).M0(Long.valueOf(-n));
                j = n;
                chat = M0;
                user = null;
            }
            boolean remove = ucaVar.G.p.remove(Long.valueOf(j));
            if (storyView == null) {
                TLRPC.Reaction reaction = null;
                TLRPC.User user2 = user;
                if (storyReaction != null) {
                    if (storyReaction instanceof TL_stories.TL_storyReaction) {
                        TL_stories.TL_storyReaction tL_storyReaction = (TL_stories.TL_storyReaction) storyReaction;
                        TLRPC.Reaction reaction2 = tL_storyReaction.reaction;
                        boolean z2 = (reaction2 == null || (str = ud9.d(reaction2).f) == null || !str.equals("❤")) ? false : true;
                        if (!z2) {
                            reaction = tL_storyReaction.reaction;
                        }
                        cc9Var.c(user2, chat, reaction, z2, tL_storyReaction.date, null, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                        cc9Var.c(user2, chat, null, false, 0L, ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, false, true, remove);
                    } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                        long j3 = storyReaction.message != null ? r5.date : 0L;
                        ada adaVar = ucaVar.E;
                        cc9Var.c(user2, chat, null, false, j3, adaVar == null ? null : adaVar.a, true, true, remove);
                    }
                    byte b2 = i < arrayList.size() - 1 ? ((nca) arrayList.get(i + 1)).a : (byte) -1;
                    cc9Var.a = b2 == 1 || b2 == 11 || b2 == 12;
                    cc9Var.a(false, 1.0f);
                    return;
                }
                return;
            }
            TLRPC.Reaction reaction3 = storyView.reaction;
            if (reaction3 == null || (str2 = ud9.d(reaction3).f) == null || !str2.equals("❤")) {
                j2 = 0;
                z = false;
            } else {
                j2 = 0;
                z = true;
            }
            if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                f = 1.0f;
                b = 11;
                cc9Var.c(user, null, null, z, 0L, storyView.story, false, true, remove);
            } else {
                f = 1.0f;
                b = 11;
                TLRPC.Reaction reaction4 = null;
                TLRPC.User user3 = user;
                if (storyView instanceof TL_stories.TL_storyViewPublicForward) {
                    long j4 = storyView.message != null ? r8.date : j2;
                    ada adaVar2 = ucaVar.E;
                    cc9Var.c(user3, null, null, z, j4, adaVar2 == null ? null : adaVar2.a, true, true, remove);
                } else {
                    if (!z) {
                        reaction4 = storyView.reaction;
                    }
                    cc9Var.c(user3, null, reaction4, z, storyView.date, null, false, true, remove);
                }
            }
            byte b3 = i < arrayList.size() + (-1) ? ((nca) arrayList.get(i + 1)).a : (byte) -1;
            cc9Var.a = b3 == 1 || b3 == b || b3 == 12;
            cc9Var.a(false, ucaVar.b(storyView) ? f : 0.5f);
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        uca ucaVar = this.d;
        int i2 = ucaVar.w;
        s83 s83Var = ucaVar.s;
        byte b = 1;
        byte b2 = 0;
        switch (i) {
            case 0:
                view = new oca(this, ucaVar.getContext(), b2);
                break;
            case 1:
                dc7 dc7Var = cc9.I;
                view = new pca(i2, s83Var, this, ucaVar.getContext());
                break;
            case 2:
            case 9:
            default:
                view = new oca(this, ucaVar.getContext(), b);
                break;
            case 3:
                view = new vn4(ucaVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                oo4 oo4Var = new oo4(ucaVar.getContext(), s83Var);
                oo4Var.setIsSingleCell(true);
                oo4Var.setViewType(28);
                oo4Var.x = false;
                view = oo4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                u42 u42Var = new u42(ucaVar.G.j ? 12 : (i == 10 || i == 7 || i == 8 || i == 5) ? 1 : 0, s83Var, this, ucaVar.getContext());
                hza hzaVar = u42Var.d;
                if (i == 7) {
                    hzaVar.setVisibility(8);
                    u42Var.setSubtitle(fi6.M0(2131747813, null));
                } else if (i == 8) {
                    hzaVar.setVisibility(8);
                    u42Var.setSubtitle(fi6.M0(2131747868, null));
                } else if (i == 10) {
                    hzaVar.setVisibility(0);
                    hzaVar.setText(fi6.M0(2131745196, null));
                    u42Var.setSubtitle(fi6.M0(2131745198, null));
                } else if (ucaVar.G.j) {
                    hzaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) bm.V2(fi6.M0(2131750830, null)));
                    boolean N3 = ij7.s1(i2).N3();
                    dd6 dd6Var = u42Var.e;
                    if (!N3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) bm.Q2(fi6.M0(2131750829, null), -1, 0, new fv9(ucaVar, (byte) 27), null));
                        String M0 = fi6.M0(2131748728, null);
                        fv9 fv9Var = new fv9(ucaVar, (byte) 27);
                        ((LinearLayout.LayoutParams) dd6Var.getLayoutParams()).topMargin = bm.M(12.0f);
                        TextView textView = new TextView(u42Var.getContext());
                        textView.setText(M0);
                        int i3 = vxb.Bi;
                        rxb rxbVar = u42Var.n;
                        xyb.X(textView, i3, rxbVar);
                        textView.setPadding(bm.M(45.0f), bm.M(12.0f), bm.M(45.0f), bm.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(bm.o());
                        textView.setTextSize(1, 15.0f);
                        e09 e09Var = new e09(u42Var.getContext(), (byte) 13);
                        e09Var.setOnClickListener(new jra(fv9Var, (byte) 13));
                        int M = bm.M(8.0f);
                        int i4 = vxb.xi;
                        int u0 = vxb.u0(i4, rxbVar);
                        int o = hp2.o(vxb.u0(i3, rxbVar), 30);
                        tv9 g0 = vxb.g0(M, M, M, M, u0, o, o);
                        tyb M2 = xyb.M(i4);
                        tyb g = xyb.g(i3, 30);
                        e09Var.setBackground(g0);
                        xyb.j(e09Var, g0, M2, g, rxbVar);
                        h9f.b(e09Var, 0.05f, 1.5f);
                        e09Var.addView(textView);
                        jyb jybVar = u42Var.a;
                        jybVar.setClipChildren(false);
                        jybVar.addView(e09Var, x2f.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    dd6Var.setText(spannableStringBuilder);
                } else {
                    hzaVar.setVisibility(0);
                    if (ucaVar.G.f) {
                        hzaVar.setText(fi6.M0(2131747821, null));
                        u42Var.setSubtitle(fi6.M0(2131747819, null));
                    } else {
                        hzaVar.setText(fi6.M0(2131747778, null));
                        u42Var.setSubtitle(fi6.M0(2131747777, null));
                    }
                }
                u42Var.e(false, false);
                view = u42Var;
                break;
            case 6:
                oo4 oo4Var2 = new oo4(ucaVar.getContext(), s83Var);
                oo4Var2.setIsSingleCell(true);
                oo4Var2.setIgnoreHeightCheck(true);
                oo4Var2.setItemsCount(20);
                oo4Var2.setViewType(28);
                oo4Var2.x = false;
                view = oo4Var2;
                break;
            case 11:
            case 12:
                dd6 dd6Var2 = new dd6(ucaVar.getContext(), null);
                dd6Var2.setTextSize(1, 13.0f);
                xyb.X(dd6Var2, vxb.s6, s83Var);
                xyb.G(dd6Var2, vxb.D6, s83Var);
                int M3 = bm.M(16.0f);
                int M4 = bm.M(21.0f);
                dd6Var2.setPadding(M4, M3, M4, M3);
                dd6Var2.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                dd6Var2.setGravity(17);
                dd6Var2.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    dd6Var2.setText(bm.Q2(fi6.M0(2131744003, null), -1, 0, new fv9(this, (byte) 26), null));
                } else {
                    dd6Var2.setText(fi6.M0(2131745197, null));
                }
                dd6Var2.setLayoutParams(new ng9(-1, -2));
                view = dd6Var2;
                break;
        }
        return new kf9(view);
    }
}
