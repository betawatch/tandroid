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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
        ege egeVar;
        d2a W2;
        g2a q;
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
                View.OnClickListener onClickListener = ((xx1) obj).b[b4];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 2:
                s71 s71Var = ((t22) obj).h;
                if (s71Var != null) {
                    s71Var.d(b4);
                    break;
                }
                break;
            case 3:
                fa6 fa6Var = (fa6) obj;
                fa6Var.U.dismiss();
                int i = fa6Var.g0;
                if (i >= 0) {
                    s81 s81Var = fa6Var.h0;
                    int[] iArr = s81Var.c;
                    if (!s81Var.b) {
                        s81Var.b = true;
                        for (int i2 = 0; i2 < 4; i2++) {
                            iArr[i2] = pwa.q().getInt(uwb.i(i2, "keep_media_type_"), s81.b(i2));
                        }
                    }
                    iArr[i] = b4;
                    pwa.q().edit().putInt("keep_media_type_" + i, b4).apply();
                    ca6 ca6Var = fa6Var.i0;
                    if (ca6Var != null) {
                        ca6Var.a(b4);
                        break;
                    }
                } else {
                    ca6 ca6Var2 = fa6Var.i0;
                    if (ca6Var2 != null) {
                        ca6Var2.a(b4);
                        break;
                    }
                }
                break;
            case 4:
                rg8 rg8Var = (rg8) obj;
                uf8 uf8Var = rg8Var.H1;
                rg8Var.W0 = b4;
                if (b4 == 1) {
                    rg8Var.m0 = rg8Var.k0;
                } else if (b4 == 4) {
                    rg8Var.m0 = rg8Var.l0;
                } else if (b4 == 2) {
                    rg8Var.m0 = rg8Var.i0;
                } else if (b4 == 3) {
                    rg8Var.m0 = rg8Var.j0;
                } else {
                    rg8Var.m0 = rg8Var.h0;
                }
                nfa nfaVar = (nfa) view.getTag();
                PhotoViewer.s0().U1(null, rg8Var, null);
                if (b4 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(rg8Var.n1);
                    PhotoViewer.s0().k1(arrayList, 0, uf8Var);
                    break;
                } else if (b4 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(rg8Var.p1);
                    PhotoViewer.s0().k1(arrayList2, 0, uf8Var);
                    break;
                } else if (b4 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(rg8Var.q1);
                    PhotoViewer.s0().k1(arrayList3, 0, uf8Var);
                    break;
                } else if (b4 == 0) {
                    PhotoViewer s0 = PhotoViewer.s0();
                    ArrayList arrayList4 = rg8Var.m1;
                    s0.k1(arrayList4, arrayList4.indexOf(nfaVar), uf8Var);
                    break;
                } else {
                    PhotoViewer s02 = PhotoViewer.s0();
                    ArrayList arrayList5 = rg8Var.o1;
                    s02.k1(arrayList5, arrayList5.indexOf(nfaVar), uf8Var);
                    break;
                }
            case 5:
                j29 j29Var = ((h29) obj).b;
                if (j29Var.r && (egeVar = j29Var.f) != null) {
                    egeVar.a(Integer.valueOf(b4));
                    break;
                }
                break;
            case 6:
                final hb2 hb2Var = (hb2) ((zy9) obj).a.a;
                bqd bqdVar = hb2Var.c;
                uy9 uy9Var = hb2Var.N;
                jn0 V2 = uy9Var.V2();
                byte b5 = 7;
                if (b4 != 1) {
                    if (b4 != 2) {
                        if (b4 != 4) {
                            if (b4 != 7) {
                                if (b4 == 9) {
                                    uy9Var.y3();
                                    break;
                                }
                            } else {
                                if (V2 != null) {
                                    TL_iv.PageBlock pageBlock = V2.b;
                                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                                    }
                                }
                                Context context = hb2Var.getContext();
                                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                    str = pageblockmath.source;
                                }
                                hb2.p0(context, str, new ow1(hb2Var, pageblockmath, (byte) 8), bqdVar);
                                break;
                            }
                        } else {
                            d2a d2aVar = uy9Var.t4;
                            if (d2aVar == null && (W2 = uy9Var.W2()) != null && W2.getModel() != null) {
                                View findFocus = uy9Var.findFocus();
                                if ((findFocus instanceof jw9) && (q = W2.q((jw9) findFocus)) != null) {
                                    pagetablecell = q.b;
                                }
                                if (pagetablecell != null) {
                                    uy9Var.k2(W2);
                                    if (W2.L.add(pagetablecell)) {
                                        W2.w.invalidate();
                                        W2.v();
                                    }
                                    d2aVar = W2;
                                }
                            }
                            if (d2aVar != null && d2aVar.getModel() != null && !d2aVar.L.isEmpty()) {
                                uy9Var.Q4(d2aVar);
                                break;
                            } else {
                                uy9Var.W1(q2a.t(2, 2));
                                break;
                            }
                        }
                    } else {
                        w66 w66Var = hb2Var.W;
                        if (w66Var != null) {
                            w66Var.v();
                        }
                        final w66 I = w66.I(hb2Var, bqdVar, view);
                        I.h0 = true;
                        I.i(V2 == null || !V2.b(), R.drawable.field_carret_empty, null, oo6.M0(2131753952, null), new ta2(hb2Var, V2, r12 ? (byte) 1 : (byte) 0));
                        I.i((V2 == null || !V2.b() || V2.a() || V2.c()) ? false : true, R.drawable.iv_list, null, oo6.M0(2131753959, null), new ta2(hb2Var, V2, b3));
                        I.i(V2 != null && V2.b() && !V2.a() && V2.c(), R.drawable.iv_ordered_list, null, oo6.M0(2131753956, null), new ta2(hb2Var, V2, (byte) 3));
                        I.i(V2 != null && V2.b() && V2.a() && !V2.c(), R.drawable.iv_todo, null, oo6.M0(2131753954, null), new ta2(hb2Var, V2, b2));
                        I.i(V2 != null && (V2.b instanceof TL_iv.pageBlockDetails), R.drawable.iv_details, null, oo6.M0(2131753940, null), new ab2(uy9Var, r12 ? (byte) 1 : (byte) 0));
                        boolean q2 = uy9Var.q2();
                        boolean t2 = uy9Var.t2();
                        if (q2 || t2) {
                            I.k();
                            if (q2) {
                                String M0 = oo6.M0(2131753966, null);
                                final boolean z4 = z2 ? 1 : 0;
                                I.b(R.drawable.iv_list_tab, M0, new Runnable() { // from class: bb2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = z4;
                                        w66 w66Var2 = I;
                                        hb2 hb2Var2 = hb2Var;
                                        switch (b6) {
                                            case 0:
                                                hb2Var2.N.w3(false);
                                                w66Var2.v();
                                                break;
                                            default:
                                                hb2Var2.N.w3(true);
                                                w66Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (t2) {
                                String M02 = oo6.M0(2131753951, null);
                                final byte b6 = r12 ? (byte) 1 : (byte) 0;
                                I.b(R.drawable.iv_list_untab, M02, new Runnable() { // from class: bb2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b6;
                                        w66 w66Var2 = I;
                                        hb2 hb2Var2 = hb2Var;
                                        switch (b62) {
                                            case 0:
                                                hb2Var2.N.w3(false);
                                                w66Var2.v();
                                                break;
                                            default:
                                                hb2Var2.N.w3(true);
                                                w66Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        I.l0 = true;
                        I.c0();
                        hb2Var.W = I;
                        break;
                    }
                } else {
                    int i3 = hb2Var.M;
                    w66 w66Var2 = hb2Var.W;
                    if (w66Var2 != null) {
                        w66Var2.v();
                    }
                    w66 J = w66.J(hb2Var, bqdVar, view, true);
                    J.h0 = true;
                    w66 M = J.M();
                    boolean z5 = (wp7.w1(i3).K4() || aee.h(i3).p()) ? false : true;
                    M.b(R.drawable.ic_ab_back, oo6.M0(2131753710, null), new rq1(J, r12 ? (byte) 1 : (byte) 0), false);
                    M.k();
                    hb2Var.d0(M, V2, new TL_iv.pageBlockHeading1(), R.drawable.iv_h1, oo6.M0(2131753983, null), pwa.S0 + 2, J);
                    hb2Var.d0(M, V2, new TL_iv.pageBlockHeading2(), R.drawable.iv_h2, oo6.M0(2131753982, null), pwa.S0 + 1, J);
                    hb2Var.d0(M, V2, new TL_iv.pageBlockHeading3(), R.drawable.iv_h3, oo6.M0(2131753981, null), pwa.S0, J);
                    hb2Var.d0(M, V2, new TL_iv.pageBlockHeading4(), R.drawable.iv_h4, oo6.M0(2131753980, null), pwa.S0 - 1, J);
                    hb2Var.d0(M, V2, new TL_iv.pageBlockHeading5(), R.drawable.iv_h5, oo6.M0(2131753979, null), pwa.S0 - 2, J);
                    hb2Var.d0(M, V2, new TL_iv.pageBlockHeading6(), R.drawable.iv_h6, oo6.M0(2131753978, null), pwa.S0 - 3, J);
                    boolean z6 = V2 != null && uy9.H3(V2.b);
                    dx9 dx9Var = new dx9(hb2Var.getContext(), R.drawable.iv_h1);
                    dx9Var.a(z5);
                    byte b7 = 5;
                    J.i(z6, 0, dx9Var, oo6.M0(2131753984, null), new s30(J, M, b7));
                    J.i(V2 != null && (V2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text, null, oo6.M0(2131753941, null), new ta2(hb2Var, V2, b7));
                    J.i(V2 != null && (V2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, oo6.M0(2131753949, null), new ta2(hb2Var, V2, (byte) 6));
                    boolean z7 = V2 != null && (V2.b instanceof TL_iv.pageBlockPullquote);
                    dx9 dx9Var2 = new dx9(hb2Var.getContext(), R.drawable.iv_pullquote);
                    dx9Var2.a(z5);
                    J.i(z7, 0, dx9Var2, oo6.M0(2131753950, null), new ta2(hb2Var, V2, b5));
                    J.i(V2 != null && (V2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, oo6.M0(2131754008, null), new ta2(hb2Var, V2, (byte) 8));
                    boolean z8 = V2 != null && (V2.b instanceof TL_iv.pageBlockFooter);
                    dx9 dx9Var3 = new dx9(hb2Var.getContext(), R.drawable.iv_footer);
                    dx9Var3.a(z5);
                    J.i(z8, 0, dx9Var3, oo6.M0(2131753985, null), new ta2(hb2Var, V2, (byte) 9));
                    J.c0();
                    hb2Var.W = J;
                    break;
                }
                break;
            default:
                final t0b t0bVar = (t0b) obj;
                uxa uxaVar = t0bVar.N;
                e0b e0bVar = t0bVar.K;
                bqd bqdVar2 = t0bVar.u1;
                long j = t0bVar.c1;
                SparseArray[] sparseArrayArr = t0bVar.S0;
                e eVar = t0bVar.k1;
                if (b4 == 101) {
                    byte b8 = 13;
                    if (!t0b.m0(t0bVar.getSelectedTab()) && t0bVar.getSelectedTab() != 13) {
                        if (t0bVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().J1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                                long j2 = ((iaa) arrayList6.get(i4)).a;
                                if (e0bVar.x.contains(Long.valueOf(j2))) {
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
                                        if (nee.u(b22)) {
                                            str = oo6.M0(2131754205, null);
                                            z = z9;
                                        } else {
                                            str = nee.r(b22);
                                            z = z9;
                                        }
                                    }
                                }
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar2, t0bVar.getContext());
                            String a0 = arrayList7.size() == 1 ? oo6.a0(null, null, z ? 2131752004 : 2131752000, str) : oo6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = a0;
                            dfVar.X = arrayList7.size() == 1 ? oo6.a0(null, null, z ? 2131752005 : 2131752006, str) : oo6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            String M03 = oo6.M0(2131745885, null);
                            final byte b9 = r12 ? (byte) 1 : (byte) 0;
                            alertDialog$Builder.j(M03, new ve() { // from class: kxa
                                @Override // ve
                                public final void o(df dfVar2, int i5) {
                                    byte b10 = b9;
                                    ArrayList arrayList8 = arrayList7;
                                    t0b t0bVar2 = t0bVar;
                                    switch (b10) {
                                        case 0:
                                            e eVar2 = t0bVar2.k1;
                                            eVar2.getMessagesController().S1().r(arrayList8, t0bVar2.c1);
                                            w51.b0(eVar2).Q(R.raw.ic_delete, 36, oo6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            t0bVar2.E(false);
                                            break;
                                        default:
                                            for (int i6 = 0; i6 < arrayList8.size(); i6++) {
                                                t0bVar2.k1.getMessagesController().h0(((Long) arrayList8.get(i6)).longValue(), 0, null);
                                            }
                                            t0bVar2.E(true);
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                            eVar.showDialog(dfVar);
                            TextView textView = (TextView) dfVar.d(-1);
                            if (textView != null) {
                                hrd.X(textView, fqd.k7, null);
                                break;
                            }
                        } else {
                            if (cm3.B(j)) {
                                encryptedChat = eVar.getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L)));
                                user = null;
                                O0 = null;
                            } else if (cm3.D(j)) {
                                user = eVar.getMessagesController().b2(Long.valueOf(j));
                                O0 = null;
                                encryptedChat = null;
                            } else {
                                O0 = eVar.getMessagesController().O0(Long.valueOf(-j));
                                user = null;
                                encryptedChat = null;
                            }
                            dl.y(eVar, user, O0, encryptedChat, null, t0bVar.V0, null, t0bVar.S0, null, 0, 0, null, new ywa(t0bVar, (byte) 14), null, t0bVar.u1);
                            break;
                        }
                    } else if (sparseArrayArr[0] != null) {
                        if (t0bVar.o0() && uxaVar != null && uxaVar.getCurrentList() != null) {
                            aob currentList = uxaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i5 = 0; i5 < sparseArrayArr[0].size(); i5++) {
                                TL_stories.StoryItem storyItem = ((hh7) sparseArrayArr[0].valueAt(i5)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, bqdVar2, t0bVar.getContext());
                                String M04 = oo6.M0(arrayList8.size() > 1 ? 2131751483 : 2131751487, null);
                                df dfVar2 = alertDialog$Builder2.a;
                                dfVar2.V = M04;
                                dfVar2.X = oo6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(oo6.M0(2131751521, null), new ek8(t0bVar, currentList, arrayList8, b8));
                                alertDialog$Builder2.g(oo6.M0(2131752532, null), new pfa((byte) 9));
                                dfVar2.show();
                                dfVar2.i();
                                break;
                            }
                        } else {
                            final ArrayList arrayList9 = new ArrayList();
                            for (int i6 = 0; i6 < sparseArrayArr[0].size(); i6++) {
                                TL_stories.StoryItem storyItem2 = ((hh7) sparseArrayArr[0].valueAt(i6)).l;
                                if (storyItem2 != null) {
                                    arrayList9.add(storyItem2);
                                }
                            }
                            if (!arrayList9.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, bqdVar2, t0bVar.getContext());
                                String M05 = oo6.M0(arrayList9.size() > 1 ? 2131751412 : 2131751410, null);
                                df dfVar3 = alertDialog$Builder3.a;
                                dfVar3.V = M05;
                                dfVar3.X = oo6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                                String M06 = oo6.M0(2131751521, null);
                                final boolean z10 = z3 ? 1 : 0;
                                alertDialog$Builder3.j(M06, new ve() { // from class: kxa
                                    @Override // ve
                                    public final void o(df dfVar22, int i52) {
                                        byte b10 = z10;
                                        ArrayList arrayList82 = arrayList9;
                                        t0b t0bVar2 = t0bVar;
                                        switch (b10) {
                                            case 0:
                                                e eVar2 = t0bVar2.k1;
                                                eVar2.getMessagesController().S1().r(arrayList82, t0bVar2.c1);
                                                w51.b0(eVar2).Q(R.raw.ic_delete, 36, oo6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                                t0bVar2.E(false);
                                                break;
                                            default:
                                                for (int i62 = 0; i62 < arrayList82.size(); i62++) {
                                                    t0bVar2.k1.getMessagesController().h0(((Long) arrayList82.get(i62)).longValue(), 0, null);
                                                }
                                                t0bVar2.E(true);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder3.g(oo6.M0(2131752532, null), new pfa((byte) 10));
                                dfVar3.show();
                                dfVar3.i();
                                break;
                            }
                        }
                    }
                } else if (b4 == 100) {
                    if (t0bVar.X0 != null) {
                        wp7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = t0bVar.X0;
                        messagesController.getClass();
                        if (wp7.U2(userFull)) {
                            ls5 ls5Var = t0bVar.t1;
                            if (ls5Var != null) {
                                ls5Var.v(oo6.M0(2131750452, null));
                                t0bVar.t1.A(view, true);
                                break;
                            }
                        }
                    }
                    if (t0bVar.W0 != null) {
                        TLRPC.Chat O03 = eVar.getMessagesController().O0(Long.valueOf(t0bVar.W0.id));
                        if (eVar.getMessagesController().q2(O03)) {
                            ls5 ls5Var2 = t0bVar.t1;
                            if (ls5Var2 != null) {
                                ls5Var2.v((!xg2.T(O03) || O03.megagroup) ? oo6.M0(2131750453, null) : oo6.M0(2131750454, null));
                                t0bVar.t1.A(view, true);
                                break;
                            }
                        }
                    }
                    if (t0bVar.g0()) {
                        ls5 ls5Var3 = t0bVar.t1;
                        if (ls5Var3 != null) {
                            ls5Var3.v(oo6.M0(2131750455, "ForwardsRestrictedInfoBot"));
                            t0bVar.t1.A(view, true);
                            break;
                        }
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("onlySelect", true);
                        bundle.putBoolean("canSelectTopics", true);
                        bundle.putInt("dialogsType", 3);
                        yp3 yp3Var = new yp3(bundle);
                        yp3Var.H2 = new zwa(t0bVar);
                        eVar.presentFragment(yp3Var);
                        break;
                    }
                } else if (b4 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        hh7 hh7Var = (hh7) sparseArrayArr[sparseArrayArr[0].size() == 1 ? (char) 0 : (char) 1].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long E0 = hh7.E0(hh7Var.k);
                        if (cm3.B(E0)) {
                            bundle2.putInt("enc_id", (int) (E0 & 4294967295L));
                        } else if (cm3.D(E0)) {
                            bundle2.putLong("user_id", E0);
                        } else {
                            TLRPC.Chat O04 = eVar.getMessagesController().O0(Long.valueOf(-E0));
                            if (O04 != null && O04.migrated_to != null) {
                                bundle2.putLong("migrated_to", E0);
                                E0 = -O04.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -E0);
                        }
                        bundle2.putInt("message_id", hh7Var.i1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        qx1 qx1Var = new qx1(bundle2);
                        qx1Var.k8 = hh7Var.i1();
                        long j3 = t0bVar.d;
                        if (j3 != 0) {
                            ix4.a(qx1Var, ls7.a(E0, j3));
                            bundle2.putInt("message_id", hh7Var.i1());
                        }
                        eVar.presentFragment(qx1Var, false);
                        break;
                    }
                } else if (b4 == 103 || b4 == 104) {
                    if (t0bVar.getClosestTab() != 8) {
                        jaa J1 = eVar.getMessagesController().J1();
                        ArrayList arrayList10 = J1.j;
                        ArrayList arrayList11 = new ArrayList();
                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                            long j4 = ((iaa) arrayList10.get(i7)).a;
                            if (e0bVar.x.contains(Long.valueOf(j4))) {
                                arrayList11.add(Long.valueOf(j4));
                            }
                        }
                        if (J1.m(arrayList11, b4 == 103, true)) {
                            int i8 = 0;
                            while (true) {
                                pza[] pzaVarArr = t0bVar.b0;
                                if (i8 < pzaVarArr.length) {
                                    pza pzaVar = pzaVarArr[i8];
                                    if (pzaVar.y == 11) {
                                        pzaVar.s.g1(0, 0);
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                        } else {
                            eVar.showDialog(new ih6(33, eVar.getCurrentAccount(), null, t0bVar.getContext(), eVar));
                        }
                        t0bVar.E(true);
                        break;
                    } else {
                        dza dzaVar = t0bVar.S;
                        if (dzaVar != null && dzaVar.s != null) {
                            ArrayList arrayList12 = new ArrayList();
                            for (int i9 = 0; i9 < sparseArrayArr[0].size(); i9++) {
                                arrayList12.add(Integer.valueOf(((hh7) sparseArrayArr[0].valueAt(i9)).i1()));
                            }
                            t0bVar.g1(arrayList12, b4 == 103);
                            t0bVar.E(false);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
