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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
        kyc kycVar;
        j3a V2;
        m3a q;
        TLRPC.Chat N0;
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
                View.OnClickListener onClickListener = ((fy1) obj).b[b4];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 2:
                z71 z71Var = ((b32) obj).h;
                if (z71Var != null) {
                    z71Var.e(b4);
                    break;
                }
                break;
            case 3:
                pa6 pa6Var = (pa6) obj;
                pa6Var.U.dismiss();
                int i = pa6Var.g0;
                if (i >= 0) {
                    z81 z81Var = pa6Var.h0;
                    int[] iArr = z81Var.c;
                    if (!z81Var.b) {
                        z81Var.b = true;
                        for (int i2 = 0; i2 < 4; i2++) {
                            iArr[i2] = yxa.q().getInt(dg9.m(i2, "keep_media_type_"), z81.b(i2));
                        }
                    }
                    iArr[i] = b4;
                    yxa.q().edit().putInt("keep_media_type_" + i, b4).apply();
                    ma6 ma6Var = pa6Var.i0;
                    if (ma6Var != null) {
                        ma6Var.a(b4);
                        break;
                    }
                } else {
                    ma6 ma6Var2 = pa6Var.i0;
                    if (ma6Var2 != null) {
                        ma6Var2.a(b4);
                        break;
                    }
                }
                break;
            case 4:
                wh8 wh8Var = (wh8) obj;
                zg8 zg8Var = wh8Var.H1;
                wh8Var.W0 = b4;
                if (b4 == 1) {
                    wh8Var.m0 = wh8Var.k0;
                } else if (b4 == 4) {
                    wh8Var.m0 = wh8Var.l0;
                } else if (b4 == 2) {
                    wh8Var.m0 = wh8Var.i0;
                } else if (b4 == 3) {
                    wh8Var.m0 = wh8Var.j0;
                } else {
                    wh8Var.m0 = wh8Var.h0;
                }
                tga tgaVar = (tga) view.getTag();
                PhotoViewer.r0().U1(null, wh8Var, null);
                if (b4 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(wh8Var.n1);
                    PhotoViewer.r0().k1(arrayList, 0, zg8Var);
                    break;
                } else if (b4 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(wh8Var.p1);
                    PhotoViewer.r0().k1(arrayList2, 0, zg8Var);
                    break;
                } else if (b4 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(wh8Var.q1);
                    PhotoViewer.r0().k1(arrayList3, 0, zg8Var);
                    break;
                } else if (b4 == 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    ArrayList arrayList4 = wh8Var.m1;
                    r0.k1(arrayList4, arrayList4.indexOf(tgaVar), zg8Var);
                    break;
                } else {
                    PhotoViewer r02 = PhotoViewer.r0();
                    ArrayList arrayList5 = wh8Var.o1;
                    r02.k1(arrayList5, arrayList5.indexOf(tgaVar), zg8Var);
                    break;
                }
            case 5:
                n39 n39Var = ((l39) obj).b;
                if (n39Var.r && (kycVar = n39Var.f) != null) {
                    kycVar.a(Integer.valueOf(b4));
                    break;
                }
                break;
            case 6:
                final qb2 qb2Var = ((g0a) obj).a.a;
                h8c h8cVar = qb2Var.c;
                b0a b0aVar = qb2Var.N;
                nn0 U2 = b0aVar.U2();
                byte b5 = 7;
                if (b4 != 1) {
                    if (b4 != 2) {
                        if (b4 != 4) {
                            if (b4 != 7) {
                                if (b4 == 9) {
                                    b0aVar.x3();
                                    break;
                                }
                            } else {
                                if (U2 != null) {
                                    TL_iv.PageBlock pageBlock = U2.b;
                                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                                    }
                                }
                                Context context = qb2Var.getContext();
                                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                    str = pageblockmath.source;
                                }
                                qb2.o0(context, str, new ww1(qb2Var, pageblockmath, (byte) 8), h8cVar);
                                break;
                            }
                        } else {
                            j3a j3aVar = b0aVar.t4;
                            if (j3aVar == null && (V2 = b0aVar.V2()) != null && V2.getModel() != null) {
                                View findFocus = b0aVar.findFocus();
                                if ((findFocus instanceof px9) && (q = V2.q((px9) findFocus)) != null) {
                                    pagetablecell = q.b;
                                }
                                if (pagetablecell != null) {
                                    b0aVar.j2(V2);
                                    if (V2.L.add(pagetablecell)) {
                                        V2.w.invalidate();
                                        V2.v();
                                    }
                                    j3aVar = V2;
                                }
                            }
                            if (j3aVar != null && j3aVar.getModel() != null && !j3aVar.L.isEmpty()) {
                                b0aVar.P4(j3aVar);
                                break;
                            } else {
                                b0aVar.V1(w3a.t(2, 2));
                                break;
                            }
                        }
                    } else {
                        g76 g76Var = qb2Var.W;
                        if (g76Var != null) {
                            g76Var.v();
                        }
                        final g76 I = g76.I(qb2Var, h8cVar, view);
                        I.h0 = true;
                        I.i(U2 == null || !U2.b(), R.drawable.field_carret_empty, null, xo6.M0(2131753952, null), new bb2(qb2Var, U2, r12 ? (byte) 1 : (byte) 0));
                        I.i((U2 == null || !U2.b() || U2.a() || U2.c()) ? false : true, R.drawable.iv_list, null, xo6.M0(2131753959, null), new bb2(qb2Var, U2, b3));
                        I.i(U2 != null && U2.b() && !U2.a() && U2.c(), R.drawable.iv_ordered_list, null, xo6.M0(2131753956, null), new bb2(qb2Var, U2, (byte) 3));
                        I.i(U2 != null && U2.b() && U2.a() && !U2.c(), R.drawable.iv_todo, null, xo6.M0(2131753954, null), new bb2(qb2Var, U2, b2));
                        I.i(U2 != null && (U2.b instanceof TL_iv.pageBlockDetails), R.drawable.iv_details, null, xo6.M0(2131753940, null), new ib2(b0aVar, r12 ? (byte) 1 : (byte) 0));
                        boolean p2 = b0aVar.p2();
                        boolean s2 = b0aVar.s2();
                        if (p2 || s2) {
                            I.k();
                            if (p2) {
                                String M0 = xo6.M0(2131753966, null);
                                final boolean z4 = z2 ? 1 : 0;
                                I.b(R.drawable.iv_list_tab, M0, new Runnable() { // from class: jb2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = z4;
                                        g76 g76Var2 = I;
                                        qb2 qb2Var2 = qb2Var;
                                        switch (b6) {
                                            case 0:
                                                qb2Var2.N.v3(false);
                                                g76Var2.v();
                                                break;
                                            default:
                                                qb2Var2.N.v3(true);
                                                g76Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (s2) {
                                String M02 = xo6.M0(2131753951, null);
                                final byte b6 = r12 ? (byte) 1 : (byte) 0;
                                I.b(R.drawable.iv_list_untab, M02, new Runnable() { // from class: jb2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b6;
                                        g76 g76Var2 = I;
                                        qb2 qb2Var2 = qb2Var;
                                        switch (b62) {
                                            case 0:
                                                qb2Var2.N.v3(false);
                                                g76Var2.v();
                                                break;
                                            default:
                                                qb2Var2.N.v3(true);
                                                g76Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        I.l0 = true;
                        I.c0();
                        qb2Var.W = I;
                        break;
                    }
                } else {
                    int i3 = qb2Var.M;
                    g76 g76Var2 = qb2Var.W;
                    if (g76Var2 != null) {
                        g76Var2.v();
                    }
                    g76 J = g76.J(qb2Var, h8cVar, view, true);
                    J.h0 = true;
                    g76 M = J.M();
                    boolean z5 = (pq7.v1(i3).I4() || hwc.h(i3).p()) ? false : true;
                    M.b(R.drawable.ic_ab_back, xo6.M0(2131753710, null), new yq1(J, r12 ? (byte) 1 : (byte) 0), false);
                    M.k();
                    qb2Var.d0(M, U2, new TL_iv.pageBlockHeading1(), R.drawable.iv_h1, xo6.M0(2131753983, null), yxa.S0 + 2, J);
                    qb2Var.d0(M, U2, new TL_iv.pageBlockHeading2(), R.drawable.iv_h2, xo6.M0(2131753982, null), yxa.S0 + 1, J);
                    qb2Var.d0(M, U2, new TL_iv.pageBlockHeading3(), R.drawable.iv_h3, xo6.M0(2131753981, null), yxa.S0, J);
                    qb2Var.d0(M, U2, new TL_iv.pageBlockHeading4(), R.drawable.iv_h4, xo6.M0(2131753980, null), yxa.S0 - 1, J);
                    qb2Var.d0(M, U2, new TL_iv.pageBlockHeading5(), R.drawable.iv_h5, xo6.M0(2131753979, null), yxa.S0 - 2, J);
                    qb2Var.d0(M, U2, new TL_iv.pageBlockHeading6(), R.drawable.iv_h6, xo6.M0(2131753978, null), yxa.S0 - 3, J);
                    boolean z6 = U2 != null && b0a.G3(U2.b);
                    jy9 jy9Var = new jy9(qb2Var.getContext(), R.drawable.iv_h1);
                    jy9Var.a(z5);
                    byte b7 = 5;
                    J.i(z6, 0, jy9Var, xo6.M0(2131753984, null), new u30(J, M, b7));
                    J.i(U2 != null && (U2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text, null, xo6.M0(2131753941, null), new bb2(qb2Var, U2, b7));
                    J.i(U2 != null && (U2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, xo6.M0(2131753949, null), new bb2(qb2Var, U2, (byte) 6));
                    boolean z7 = U2 != null && (U2.b instanceof TL_iv.pageBlockPullquote);
                    jy9 jy9Var2 = new jy9(qb2Var.getContext(), R.drawable.iv_pullquote);
                    jy9Var2.a(z5);
                    J.i(z7, 0, jy9Var2, xo6.M0(2131753950, null), new bb2(qb2Var, U2, b5));
                    J.i(U2 != null && (U2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, xo6.M0(2131754008, null), new bb2(qb2Var, U2, (byte) 8));
                    boolean z8 = U2 != null && (U2.b instanceof TL_iv.pageBlockFooter);
                    jy9 jy9Var3 = new jy9(qb2Var.getContext(), R.drawable.iv_footer);
                    jy9Var3.a(z5);
                    J.i(z8, 0, jy9Var3, xo6.M0(2131753985, null), new bb2(qb2Var, U2, (byte) 9));
                    J.c0();
                    qb2Var.W = J;
                    break;
                }
                break;
            default:
                final a2b a2bVar = (a2b) obj;
                cza czaVar = a2bVar.N;
                l1b l1bVar = a2bVar.K;
                h8c h8cVar2 = a2bVar.u1;
                long j = a2bVar.c1;
                SparseArray[] sparseArrayArr = a2bVar.S0;
                e eVar = a2bVar.k1;
                if (b4 == 101) {
                    byte b8 = 13;
                    if (!a2b.m0(a2bVar.getSelectedTab()) && a2bVar.getSelectedTab() != 13) {
                        if (a2bVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().I1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                                long j2 = ((pba) arrayList6.get(i4)).a;
                                if (l1bVar.x.contains(Long.valueOf(j2))) {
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
                                    TLRPC.Chat N02 = eVar.getMessagesController().N0(Long.valueOf(-longValue));
                                    z = z9;
                                    if (N02 != null) {
                                        str = N02.title;
                                        z = z9;
                                    }
                                } else if (longValue >= 0) {
                                    TLRPC.User a2 = eVar.getMessagesController().a2(l);
                                    z = z9;
                                    if (a2 != null) {
                                        if (uwc.u(a2)) {
                                            str = xo6.M0(2131754205, null);
                                            z = z9;
                                        } else {
                                            str = uwc.r(a2);
                                            z = z9;
                                        }
                                    }
                                }
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar2, a2bVar.getContext());
                            String a0 = arrayList7.size() == 1 ? xo6.a0(null, null, z ? 2131752004 : 2131752000, str) : xo6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = a0;
                            efVar.X = arrayList7.size() == 1 ? xo6.a0(null, null, z ? 2131752005 : 2131752006, str) : xo6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            String M03 = xo6.M0(2131745882, null);
                            final byte b9 = r12 ? (byte) 1 : (byte) 0;
                            alertDialog$Builder.j(M03, new we() { // from class: sya
                                @Override // we
                                public final void y(ef efVar2, int i5) {
                                    byte b10 = b9;
                                    ArrayList arrayList8 = arrayList7;
                                    a2b a2bVar2 = a2bVar;
                                    switch (b10) {
                                        case 0:
                                            e eVar2 = a2bVar2.k1;
                                            eVar2.getMessagesController().R1().r(arrayList8, a2bVar2.c1);
                                            d61.b0(eVar2).Q(R.raw.ic_delete, 36, xo6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            a2bVar2.E(false);
                                            break;
                                        default:
                                            for (int i6 = 0; i6 < arrayList8.size(); i6++) {
                                                a2bVar2.k1.getMessagesController().g0(((Long) arrayList8.get(i6)).longValue(), 0, null);
                                            }
                                            a2bVar2.E(true);
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                            eVar.showDialog(efVar);
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                n9c.X(textView, l8c.k7, null);
                                break;
                            }
                        } else {
                            if (km3.B(j)) {
                                encryptedChat = eVar.getMessagesController().b1(Integer.valueOf((int) (j & 4294967295L)));
                                user = null;
                                N0 = null;
                            } else if (km3.D(j)) {
                                user = eVar.getMessagesController().a2(Long.valueOf(j));
                                N0 = null;
                                encryptedChat = null;
                            } else {
                                N0 = eVar.getMessagesController().N0(Long.valueOf(-j));
                                user = null;
                                encryptedChat = null;
                            }
                            el.y(eVar, user, N0, encryptedChat, null, a2bVar.V0, null, a2bVar.S0, null, 0, 0, null, new hya(a2bVar, (byte) 14), null, a2bVar.u1);
                            break;
                        }
                    } else if (sparseArrayArr[0] != null) {
                        if (a2bVar.o0() && czaVar != null && czaVar.getCurrentList() != null) {
                            gpb currentList = czaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i5 = 0; i5 < sparseArrayArr[0].size(); i5++) {
                                TL_stories.StoryItem storyItem = ((fi7) sparseArrayArr[0].valueAt(i5)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, h8cVar2, a2bVar.getContext());
                                String M04 = xo6.M0(arrayList8.size() > 1 ? 2131751483 : 2131751487, null);
                                ef efVar2 = alertDialog$Builder2.a;
                                efVar2.V = M04;
                                efVar2.X = xo6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(xo6.M0(2131751521, null), new kl8(a2bVar, currentList, arrayList8, b8));
                                alertDialog$Builder2.g(xo6.M0(2131752532, null), new vga((byte) 9));
                                efVar2.show();
                                efVar2.i();
                                break;
                            }
                        } else {
                            final ArrayList arrayList9 = new ArrayList();
                            for (int i6 = 0; i6 < sparseArrayArr[0].size(); i6++) {
                                TL_stories.StoryItem storyItem2 = ((fi7) sparseArrayArr[0].valueAt(i6)).l;
                                if (storyItem2 != null) {
                                    arrayList9.add(storyItem2);
                                }
                            }
                            if (!arrayList9.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, h8cVar2, a2bVar.getContext());
                                String M05 = xo6.M0(arrayList9.size() > 1 ? 2131751412 : 2131751410, null);
                                ef efVar3 = alertDialog$Builder3.a;
                                efVar3.V = M05;
                                efVar3.X = xo6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                                String M06 = xo6.M0(2131751521, null);
                                final boolean z10 = z3 ? 1 : 0;
                                alertDialog$Builder3.j(M06, new we() { // from class: sya
                                    @Override // we
                                    public final void y(ef efVar22, int i52) {
                                        byte b10 = z10;
                                        ArrayList arrayList82 = arrayList9;
                                        a2b a2bVar2 = a2bVar;
                                        switch (b10) {
                                            case 0:
                                                e eVar2 = a2bVar2.k1;
                                                eVar2.getMessagesController().R1().r(arrayList82, a2bVar2.c1);
                                                d61.b0(eVar2).Q(R.raw.ic_delete, 36, xo6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                                a2bVar2.E(false);
                                                break;
                                            default:
                                                for (int i62 = 0; i62 < arrayList82.size(); i62++) {
                                                    a2bVar2.k1.getMessagesController().g0(((Long) arrayList82.get(i62)).longValue(), 0, null);
                                                }
                                                a2bVar2.E(true);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder3.g(xo6.M0(2131752532, null), new vga((byte) 10));
                                efVar3.show();
                                efVar3.i();
                                break;
                            }
                        }
                    }
                } else if (b4 == 100) {
                    if (a2bVar.X0 != null) {
                        pq7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = a2bVar.X0;
                        messagesController.getClass();
                        if (pq7.T2(userFull)) {
                            ws5 ws5Var = a2bVar.t1;
                            if (ws5Var != null) {
                                ws5Var.v(xo6.M0(2131750452, null));
                                a2bVar.t1.A(view, true);
                                break;
                            }
                        }
                    }
                    if (a2bVar.W0 != null) {
                        TLRPC.Chat N03 = eVar.getMessagesController().N0(Long.valueOf(a2bVar.W0.id));
                        if (eVar.getMessagesController().p2(N03)) {
                            ws5 ws5Var2 = a2bVar.t1;
                            if (ws5Var2 != null) {
                                ws5Var2.v((!hh2.T(N03) || N03.megagroup) ? xo6.M0(2131750453, null) : xo6.M0(2131750454, null));
                                a2bVar.t1.A(view, true);
                                break;
                            }
                        }
                    }
                    if (a2bVar.g0()) {
                        ws5 ws5Var3 = a2bVar.t1;
                        if (ws5Var3 != null) {
                            ws5Var3.v(xo6.M0(2131750455, "ForwardsRestrictedInfoBot"));
                            a2bVar.t1.A(view, true);
                            break;
                        }
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("onlySelect", true);
                        bundle.putBoolean("canSelectTopics", true);
                        bundle.putInt("dialogsType", 3);
                        gq3 gq3Var = new gq3(bundle);
                        gq3Var.H2 = new iya(a2bVar);
                        eVar.presentFragment(gq3Var);
                        break;
                    }
                } else if (b4 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        fi7 fi7Var = (fi7) sparseArrayArr[sparseArrayArr[0].size() == 1 ? (char) 0 : (char) 1].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long E0 = fi7.E0(fi7Var.k);
                        if (km3.B(E0)) {
                            bundle2.putInt("enc_id", (int) (E0 & 4294967295L));
                        } else if (km3.D(E0)) {
                            bundle2.putLong("user_id", E0);
                        } else {
                            TLRPC.Chat N04 = eVar.getMessagesController().N0(Long.valueOf(-E0));
                            if (N04 != null && N04.migrated_to != null) {
                                bundle2.putLong("migrated_to", E0);
                                E0 = -N04.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -E0);
                        }
                        bundle2.putInt("message_id", fi7Var.i1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        yx1 yx1Var = new yx1(bundle2);
                        yx1Var.j8 = fi7Var.i1();
                        long j3 = a2bVar.d;
                        if (j3 != 0) {
                            px4.a(yx1Var, dt7.a(E0, j3));
                            bundle2.putInt("message_id", fi7Var.i1());
                        }
                        eVar.presentFragment(yx1Var, false);
                        break;
                    }
                } else if (b4 == 103 || b4 == 104) {
                    if (a2bVar.getClosestTab() != 8) {
                        qba I1 = eVar.getMessagesController().I1();
                        ArrayList arrayList10 = I1.j;
                        ArrayList arrayList11 = new ArrayList();
                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                            long j4 = ((pba) arrayList10.get(i7)).a;
                            if (l1bVar.x.contains(Long.valueOf(j4))) {
                                arrayList11.add(Long.valueOf(j4));
                            }
                        }
                        if (I1.m(arrayList11, b4 == 103, true)) {
                            int i8 = 0;
                            while (true) {
                                w0b[] w0bVarArr = a2bVar.b0;
                                if (i8 < w0bVarArr.length) {
                                    w0b w0bVar = w0bVarArr[i8];
                                    if (w0bVar.y == 11) {
                                        w0bVar.s.g1(0, 0);
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                        } else {
                            eVar.showDialog(new rh6(33, eVar.getCurrentAccount(), null, a2bVar.getContext(), eVar));
                        }
                        a2bVar.E(true);
                        break;
                    } else {
                        k0b k0bVar = a2bVar.S;
                        if (k0bVar != null && k0bVar.s != null) {
                            ArrayList arrayList12 = new ArrayList();
                            for (int i9 = 0; i9 < sparseArrayArr[0].size(); i9++) {
                                arrayList12.add(Integer.valueOf(((fi7) sparseArrayArr[0].valueAt(i9)).i1()));
                            }
                            a2bVar.g1(arrayList12, b4 == 103);
                            a2bVar.E(false);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
