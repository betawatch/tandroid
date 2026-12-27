// default package

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lb(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        qhe qheVar;
        c3a W2;
        f3a q;
        TLRPC.Chat O0;
        TLRPC.User user;
        TLRPC.EncryptedChat encryptedChat;
        boolean z;
        byte b = this.a;
        String str = "";
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        byte b2 = 4;
        byte b3 = 2;
        boolean z2 = false;
        boolean z3 = false;
        byte b4 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                mb mbVar = (mb) obj;
                if (b4 == 0) {
                    mbVar.X1 = !mbVar.X1;
                } else if (b4 == 1) {
                    mbVar.Y1 = !mbVar.Y1;
                } else if (b4 == 2) {
                    mbVar.Z1 = !mbVar.Z1;
                }
                mbVar.R1.O(true);
                mbVar.z0();
                break;
            case 1:
                View.OnClickListener onClickListener = ((yx1) obj).b[b4];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 2:
                t71 t71Var = ((u22) obj).h;
                if (t71Var != null) {
                    t71Var.d(b4);
                    break;
                }
                break;
            case 3:
                ha6 ha6Var = (ha6) obj;
                ha6Var.U.dismiss();
                int i = ha6Var.g0;
                if (i >= 0) {
                    t81 t81Var = ha6Var.h0;
                    int[] iArr = t81Var.c;
                    if (!t81Var.b) {
                        t81Var.b = true;
                        for (int i2 = 0; i2 < 4; i2++) {
                            iArr[i2] = pxa.q().getInt(ayb.i(i2, "keep_media_type_"), t81.b(i2));
                        }
                    }
                    iArr[i] = b4;
                    pxa.q().edit().putInt("keep_media_type_" + i, b4).apply();
                    ea6 ea6Var = ha6Var.i0;
                    if (ea6Var != null) {
                        ea6Var.a(b4);
                        break;
                    }
                } else {
                    ea6 ea6Var2 = ha6Var.i0;
                    if (ea6Var2 != null) {
                        ea6Var2.a(b4);
                        break;
                    }
                }
                break;
            case 4:
                rh8 rh8Var = (rh8) obj;
                ug8 ug8Var = rh8Var.H1;
                rh8Var.W0 = b4;
                if (b4 == 1) {
                    rh8Var.m0 = rh8Var.k0;
                } else if (b4 == 4) {
                    rh8Var.m0 = rh8Var.l0;
                } else if (b4 == 2) {
                    rh8Var.m0 = rh8Var.i0;
                } else if (b4 == 3) {
                    rh8Var.m0 = rh8Var.j0;
                } else {
                    rh8Var.m0 = rh8Var.h0;
                }
                mga mgaVar = (mga) view.getTag();
                PhotoViewer.s0().U1(null, rh8Var, null);
                if (b4 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(rh8Var.n1);
                    PhotoViewer.s0().k1(arrayList, 0, ug8Var);
                    break;
                } else if (b4 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(rh8Var.p1);
                    PhotoViewer.s0().k1(arrayList2, 0, ug8Var);
                    break;
                } else if (b4 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(rh8Var.q1);
                    PhotoViewer.s0().k1(arrayList3, 0, ug8Var);
                    break;
                } else if (b4 == 0) {
                    PhotoViewer s0 = PhotoViewer.s0();
                    ArrayList arrayList4 = rh8Var.m1;
                    s0.k1(arrayList4, arrayList4.indexOf(mgaVar), ug8Var);
                    break;
                } else {
                    PhotoViewer s02 = PhotoViewer.s0();
                    ArrayList arrayList5 = rh8Var.o1;
                    s02.k1(arrayList5, arrayList5.indexOf(mgaVar), ug8Var);
                    break;
                }
            case 5:
                j39 j39Var = ((h39) obj).b;
                if (j39Var.r && (qheVar = j39Var.f) != null) {
                    qheVar.a(Integer.valueOf(b4));
                    break;
                }
                break;
            case 6:
                final ib2 ib2Var = (ib2) ((zz9) obj).a.a;
                krd krdVar = ib2Var.c;
                uz9 uz9Var = ib2Var.N;
                jn0 V2 = uz9Var.V2();
                byte b5 = 7;
                if (b4 != 1) {
                    if (b4 != 2) {
                        if (b4 != 4) {
                            if (b4 != 7) {
                                if (b4 == 9) {
                                    uz9Var.y3();
                                    break;
                                }
                            } else {
                                if (V2 != null) {
                                    TL_iv.PageBlock pageBlock = V2.b;
                                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                                    }
                                }
                                Context context = ib2Var.getContext();
                                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                    str = pageblockmath.source;
                                }
                                ib2.p0(context, str, new pw1(ib2Var, pageblockmath, (byte) 8), krdVar);
                                break;
                            }
                        } else {
                            c3a c3aVar = uz9Var.t4;
                            if (c3aVar == null && (W2 = uz9Var.W2()) != null && W2.getModel() != null) {
                                View findFocus = uz9Var.findFocus();
                                if ((findFocus instanceof ix9) && (q = W2.q((ix9) findFocus)) != null) {
                                    pagetablecell = q.b;
                                }
                                if (pagetablecell != null) {
                                    uz9Var.k2(W2);
                                    if (W2.L.add(pagetablecell)) {
                                        W2.w.invalidate();
                                        W2.v();
                                    }
                                    c3aVar = W2;
                                }
                            }
                            if (c3aVar != null && c3aVar.getModel() != null && !c3aVar.L.isEmpty()) {
                                uz9Var.Q4(c3aVar);
                                break;
                            } else {
                                uz9Var.W1(p3a.t(2, 2));
                                break;
                            }
                        }
                    } else {
                        y66 y66Var = ib2Var.W;
                        if (y66Var != null) {
                            y66Var.v();
                        }
                        final y66 I = y66.I(ib2Var, krdVar, view);
                        I.h0 = true;
                        I.i(V2 == null || !V2.b(), R.drawable.field_carret_empty, null, qo6.M0(2131753952, null), new ua2(ib2Var, V2, r12 ? (byte) 1 : (byte) 0));
                        I.i((V2 == null || !V2.b() || V2.a() || V2.c()) ? false : true, R.drawable.iv_list, null, qo6.M0(2131753959, null), new ua2(ib2Var, V2, b3));
                        I.i(V2 != null && V2.b() && !V2.a() && V2.c(), R.drawable.iv_ordered_list, null, qo6.M0(2131753956, null), new ua2(ib2Var, V2, (byte) 3));
                        I.i(V2 != null && V2.b() && V2.a() && !V2.c(), R.drawable.iv_todo, null, qo6.M0(2131753954, null), new ua2(ib2Var, V2, b2));
                        I.i(V2 != null && (V2.b instanceof TL_iv.pageBlockDetails), R.drawable.iv_details, null, qo6.M0(2131753940, null), new bb2(uz9Var, r12 ? (byte) 1 : (byte) 0));
                        boolean q2 = uz9Var.q2();
                        boolean t2 = uz9Var.t2();
                        if (q2 || t2) {
                            I.k();
                            if (q2) {
                                String M0 = qo6.M0(2131753966, null);
                                final boolean z4 = z2 ? 1 : 0;
                                I.b(R.drawable.iv_list_tab, M0, new Runnable() { // from class: cb2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = z4;
                                        y66 y66Var2 = I;
                                        ib2 ib2Var2 = ib2Var;
                                        switch (b6) {
                                            case 0:
                                                ib2Var2.N.w3(false);
                                                y66Var2.v();
                                                break;
                                            default:
                                                ib2Var2.N.w3(true);
                                                y66Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (t2) {
                                String M02 = qo6.M0(2131753951, null);
                                final byte b6 = r12 ? (byte) 1 : (byte) 0;
                                I.b(R.drawable.iv_list_untab, M02, new Runnable() { // from class: cb2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b6;
                                        y66 y66Var2 = I;
                                        ib2 ib2Var2 = ib2Var;
                                        switch (b62) {
                                            case 0:
                                                ib2Var2.N.w3(false);
                                                y66Var2.v();
                                                break;
                                            default:
                                                ib2Var2.N.w3(true);
                                                y66Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        I.l0 = true;
                        I.c0();
                        ib2Var.W = I;
                        break;
                    }
                } else {
                    int i3 = ib2Var.M;
                    y66 y66Var2 = ib2Var.W;
                    if (y66Var2 != null) {
                        y66Var2.v();
                    }
                    y66 J = y66.J(ib2Var, krdVar, view, true);
                    J.h0 = true;
                    y66 M = J.M();
                    boolean z5 = (kq7.w1(i3).K4() || mfe.h(i3).p()) ? false : true;
                    M.b(R.drawable.ic_ab_back, qo6.M0(2131753710, null), new sq1(J, r12 ? (byte) 1 : (byte) 0), false);
                    M.k();
                    ib2Var.d0(M, V2, new TL_iv.pageBlockHeading1(), R.drawable.iv_h1, qo6.M0(2131753983, null), pxa.S0 + 2, J);
                    ib2Var.d0(M, V2, new TL_iv.pageBlockHeading2(), R.drawable.iv_h2, qo6.M0(2131753982, null), pxa.S0 + 1, J);
                    ib2Var.d0(M, V2, new TL_iv.pageBlockHeading3(), R.drawable.iv_h3, qo6.M0(2131753981, null), pxa.S0, J);
                    ib2Var.d0(M, V2, new TL_iv.pageBlockHeading4(), R.drawable.iv_h4, qo6.M0(2131753980, null), pxa.S0 - 1, J);
                    ib2Var.d0(M, V2, new TL_iv.pageBlockHeading5(), R.drawable.iv_h5, qo6.M0(2131753979, null), pxa.S0 - 2, J);
                    ib2Var.d0(M, V2, new TL_iv.pageBlockHeading6(), R.drawable.iv_h6, qo6.M0(2131753978, null), pxa.S0 - 3, J);
                    boolean z6 = V2 != null && uz9.H3(V2.b);
                    cy9 cy9Var = new cy9(ib2Var.getContext(), R.drawable.iv_h1);
                    cy9Var.a(z5);
                    byte b7 = 5;
                    J.i(z6, 0, cy9Var, qo6.M0(2131753984, null), new s30(J, M, b7));
                    J.i(V2 != null && (V2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text, null, qo6.M0(2131753941, null), new ua2(ib2Var, V2, b7));
                    J.i(V2 != null && (V2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, qo6.M0(2131753949, null), new ua2(ib2Var, V2, (byte) 6));
                    boolean z7 = V2 != null && (V2.b instanceof TL_iv.pageBlockPullquote);
                    cy9 cy9Var2 = new cy9(ib2Var.getContext(), R.drawable.iv_pullquote);
                    cy9Var2.a(z5);
                    J.i(z7, 0, cy9Var2, qo6.M0(2131753950, null), new ua2(ib2Var, V2, b5));
                    J.i(V2 != null && (V2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, qo6.M0(2131754008, null), new ua2(ib2Var, V2, (byte) 8));
                    boolean z8 = V2 != null && (V2.b instanceof TL_iv.pageBlockFooter);
                    cy9 cy9Var3 = new cy9(ib2Var.getContext(), R.drawable.iv_footer);
                    cy9Var3.a(z5);
                    J.i(z8, 0, cy9Var3, qo6.M0(2131753985, null), new ua2(ib2Var, V2, (byte) 9));
                    J.c0();
                    ib2Var.W = J;
                    break;
                }
                break;
            default:
                final s1b s1bVar = (s1b) obj;
                tya tyaVar = s1bVar.N;
                d1b d1bVar = s1bVar.K;
                krd krdVar2 = s1bVar.u1;
                long j = s1bVar.c1;
                SparseArray[] sparseArrayArr = s1bVar.S0;
                e eVar = s1bVar.k1;
                if (b4 == 101) {
                    byte b8 = 13;
                    if (!s1b.m0(s1bVar.getSelectedTab()) && s1bVar.getSelectedTab() != 13) {
                        if (s1bVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().J1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                                long j2 = ((hba) arrayList6.get(i4)).a;
                                if (d1bVar.x.contains(Long.valueOf(j2))) {
                                    arrayList7.add(Long.valueOf(j2));
                                }
                            }
                            if (arrayList7.isEmpty()) {
                                z = false;
                            } else {
                                Long l = (Long) arrayList7.get(0);
                                long longValue = l.longValue();
                                boolean z9 = longValue == eVar.getUserConfig().e();
                                z = z9;
                                if (longValue < 0) {
                                    TLRPC.Chat O02 = eVar.getMessagesController().O0(Long.valueOf(-longValue));
                                    z = z9;
                                    if (O02 != null) {
                                        str = O02.title;
                                        z = z9;
                                    }
                                } else if (longValue >= 0) {
                                    TLRPC.User b22 = eVar.getMessagesController().b2(l);
                                    z = z9;
                                    if (b22 != null) {
                                        if (zfe.u(b22)) {
                                            str = qo6.M0(2131754205, null);
                                            z = z9;
                                        } else {
                                            str = zfe.r(b22);
                                            z = z9;
                                        }
                                    }
                                }
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar2, s1bVar.getContext());
                            String a0 = arrayList7.size() == 1 ? qo6.a0(null, null, z ? 2131752004 : 2131752000, str) : qo6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = a0;
                            dfVar.X = arrayList7.size() == 1 ? qo6.a0(null, null, z ? 2131752005 : 2131752006, str) : qo6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            String M03 = qo6.M0(2131745885, null);
                            final byte b9 = r12 ? (byte) 1 : (byte) 0;
                            alertDialog$Builder.j(M03, new ve() { // from class: jya
                                @Override // ve
                                public final void o(df dfVar2, int i5) {
                                    byte b10 = b9;
                                    ArrayList arrayList8 = arrayList7;
                                    s1b s1bVar2 = s1bVar;
                                    switch (b10) {
                                        case 0:
                                            e eVar2 = s1bVar2.k1;
                                            eVar2.getMessagesController().S1().r(arrayList8, s1bVar2.c1);
                                            x51.b0(eVar2).Q(R.raw.ic_delete, 36, qo6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            s1bVar2.E(false);
                                            break;
                                        default:
                                            for (int i6 = 0; i6 < arrayList8.size(); i6++) {
                                                s1bVar2.k1.getMessagesController().h0(((Long) arrayList8.get(i6)).longValue(), 0, null);
                                            }
                                            s1bVar2.E(true);
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                            eVar.showDialog(dfVar);
                            TextView textView = (TextView) dfVar.d(-1);
                            if (textView != null) {
                                qsd.X(textView, ord.k7, null);
                                break;
                            }
                        } else {
                            if (dm3.B(j)) {
                                encryptedChat = eVar.getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L)));
                                user = null;
                                O0 = null;
                            } else if (dm3.D(j)) {
                                user = eVar.getMessagesController().b2(Long.valueOf(j));
                                O0 = null;
                                encryptedChat = null;
                            } else {
                                O0 = eVar.getMessagesController().O0(Long.valueOf(-j));
                                user = null;
                                encryptedChat = null;
                            }
                            dl.y(eVar, user, O0, encryptedChat, null, s1bVar.V0, null, s1bVar.S0, null, 0, 0, null, new yxa(s1bVar, (byte) 14), null, s1bVar.u1);
                            break;
                        }
                    } else if (sparseArrayArr[0] != null) {
                        if (s1bVar.o0() && tyaVar != null && tyaVar.getCurrentList() != null) {
                            zob currentList = tyaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i5 = 0; i5 < sparseArrayArr[0].size(); i5++) {
                                TL_stories.StoryItem storyItem = ((vh7) sparseArrayArr[0].valueAt(i5)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, krdVar2, s1bVar.getContext());
                                String M04 = qo6.M0(arrayList8.size() > 1 ? 2131751483 : 2131751487, null);
                                df dfVar2 = alertDialog$Builder2.a;
                                dfVar2.V = M04;
                                dfVar2.X = qo6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(qo6.M0(2131751521, null), new fl8(s1bVar, currentList, arrayList8, b8));
                                alertDialog$Builder2.g(qo6.M0(2131752532, null), new oga((byte) 9));
                                dfVar2.show();
                                dfVar2.i();
                                break;
                            }
                        } else {
                            final ArrayList arrayList9 = new ArrayList();
                            for (int i6 = 0; i6 < sparseArrayArr[0].size(); i6++) {
                                TL_stories.StoryItem storyItem2 = ((vh7) sparseArrayArr[0].valueAt(i6)).l;
                                if (storyItem2 != null) {
                                    arrayList9.add(storyItem2);
                                }
                            }
                            if (!arrayList9.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, krdVar2, s1bVar.getContext());
                                String M05 = qo6.M0(arrayList9.size() > 1 ? 2131751412 : 2131751410, null);
                                df dfVar3 = alertDialog$Builder3.a;
                                dfVar3.V = M05;
                                dfVar3.X = qo6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                                String M06 = qo6.M0(2131751521, null);
                                final boolean z10 = z3 ? 1 : 0;
                                alertDialog$Builder3.j(M06, new ve() { // from class: jya
                                    @Override // ve
                                    public final void o(df dfVar22, int i52) {
                                        byte b10 = z10;
                                        ArrayList arrayList82 = arrayList9;
                                        s1b s1bVar2 = s1bVar;
                                        switch (b10) {
                                            case 0:
                                                e eVar2 = s1bVar2.k1;
                                                eVar2.getMessagesController().S1().r(arrayList82, s1bVar2.c1);
                                                x51.b0(eVar2).Q(R.raw.ic_delete, 36, qo6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                                s1bVar2.E(false);
                                                break;
                                            default:
                                                for (int i62 = 0; i62 < arrayList82.size(); i62++) {
                                                    s1bVar2.k1.getMessagesController().h0(((Long) arrayList82.get(i62)).longValue(), 0, null);
                                                }
                                                s1bVar2.E(true);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder3.g(qo6.M0(2131752532, null), new oga((byte) 10));
                                dfVar3.show();
                                dfVar3.i();
                                break;
                            }
                        }
                    }
                } else if (b4 == 100) {
                    if (s1bVar.X0 != null) {
                        kq7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = s1bVar.X0;
                        messagesController.getClass();
                        if (kq7.U2(userFull)) {
                            ns5 ns5Var = s1bVar.t1;
                            if (ns5Var != null) {
                                ns5Var.v(qo6.M0(2131750452, null));
                                s1bVar.t1.A(view, true);
                                break;
                            }
                        }
                    }
                    if (s1bVar.W0 != null) {
                        TLRPC.Chat O03 = eVar.getMessagesController().O0(Long.valueOf(s1bVar.W0.id));
                        if (eVar.getMessagesController().q2(O03)) {
                            ns5 ns5Var2 = s1bVar.t1;
                            if (ns5Var2 != null) {
                                ns5Var2.v((!yg2.T(O03) || O03.megagroup) ? qo6.M0(2131750453, null) : qo6.M0(2131750454, null));
                                s1bVar.t1.A(view, true);
                                break;
                            }
                        }
                    }
                    if (s1bVar.g0()) {
                        ns5 ns5Var3 = s1bVar.t1;
                        if (ns5Var3 != null) {
                            ns5Var3.v(qo6.M0(2131750455, "ForwardsRestrictedInfoBot"));
                            s1bVar.t1.A(view, true);
                            break;
                        }
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("onlySelect", true);
                        bundle.putBoolean("canSelectTopics", true);
                        bundle.putInt("dialogsType", 3);
                        zp3 zp3Var = new zp3(bundle);
                        zp3Var.H2 = new zxa(s1bVar);
                        eVar.presentFragment(zp3Var);
                        break;
                    }
                } else if (b4 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        vh7 vh7Var = (vh7) sparseArrayArr[sparseArrayArr[0].size() == 1 ? (char) 0 : (char) 1].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long E0 = vh7.E0(vh7Var.k);
                        if (dm3.B(E0)) {
                            bundle2.putInt("enc_id", (int) (E0 & 4294967295L));
                        } else if (dm3.D(E0)) {
                            bundle2.putLong("user_id", E0);
                        } else {
                            TLRPC.Chat O04 = eVar.getMessagesController().O0(Long.valueOf(-E0));
                            if (O04 != null && O04.migrated_to != null) {
                                bundle2.putLong("migrated_to", E0);
                                E0 = -O04.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -E0);
                        }
                        bundle2.putInt("message_id", vh7Var.i1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        rx1 rx1Var = new rx1(bundle2);
                        rx1Var.k8 = vh7Var.i1();
                        long j3 = s1bVar.d;
                        if (j3 != 0) {
                            jx4.a(rx1Var, zs7.a(E0, j3));
                            bundle2.putInt("message_id", vh7Var.i1());
                        }
                        eVar.presentFragment(rx1Var, false);
                        break;
                    }
                } else if (b4 == 103 || b4 == 104) {
                    if (s1bVar.getClosestTab() != 8) {
                        iba J1 = eVar.getMessagesController().J1();
                        ArrayList arrayList10 = J1.j;
                        ArrayList arrayList11 = new ArrayList();
                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                            long j4 = ((hba) arrayList10.get(i7)).a;
                            if (d1bVar.x.contains(Long.valueOf(j4))) {
                                arrayList11.add(Long.valueOf(j4));
                            }
                        }
                        if (J1.m(arrayList11, b4 == 103, true)) {
                            int i8 = 0;
                            while (true) {
                                o0b[] o0bVarArr = s1bVar.b0;
                                if (i8 < o0bVarArr.length) {
                                    o0b o0bVar = o0bVarArr[i8];
                                    if (o0bVar.y == 11) {
                                        o0bVar.s.g1(0, 0);
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                        } else {
                            eVar.showDialog(new kh6(33, eVar.getCurrentAccount(), null, s1bVar.getContext(), eVar));
                        }
                        s1bVar.E(true);
                        break;
                    } else {
                        c0b c0bVar = s1bVar.S;
                        if (c0bVar != null && c0bVar.s != null) {
                            ArrayList arrayList12 = new ArrayList();
                            for (int i9 = 0; i9 < sparseArrayArr[0].size(); i9++) {
                                arrayList12.add(Integer.valueOf(((vh7) sparseArrayArr[0].valueAt(i9)).i1()));
                            }
                            s1bVar.g1(arrayList12, b4 == 103);
                            s1bVar.E(false);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
