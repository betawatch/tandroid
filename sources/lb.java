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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
        cxc cxcVar;
        i2a W2;
        l2a q;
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
                View.OnClickListener onClickListener = ((dy1) obj).b[b4];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 2:
                x71 x71Var = ((z22) obj).h;
                if (x71Var != null) {
                    x71Var.h(b4);
                    break;
                }
                break;
            case 3:
                ma6 ma6Var = (ma6) obj;
                ma6Var.U.dismiss();
                int i = ma6Var.g0;
                if (i >= 0) {
                    x81 x81Var = ma6Var.h0;
                    int[] iArr = x81Var.c;
                    if (!x81Var.b) {
                        x81Var.b = true;
                        for (int i2 = 0; i2 < 4; i2++) {
                            iArr[i2] = xwa.q().getInt(bxb.i(i2, "keep_media_type_"), x81.b(i2));
                        }
                    }
                    iArr[i] = b4;
                    xwa.q().edit().putInt("keep_media_type_" + i, b4).apply();
                    ja6 ja6Var = ma6Var.i0;
                    if (ja6Var != null) {
                        ja6Var.a(b4);
                        break;
                    }
                } else {
                    ja6 ja6Var2 = ma6Var.i0;
                    if (ja6Var2 != null) {
                        ja6Var2.a(b4);
                        break;
                    }
                }
                break;
            case 4:
                wg8 wg8Var = (wg8) obj;
                zf8 zf8Var = wg8Var.H1;
                wg8Var.W0 = b4;
                if (b4 == 1) {
                    wg8Var.m0 = wg8Var.k0;
                } else if (b4 == 4) {
                    wg8Var.m0 = wg8Var.l0;
                } else if (b4 == 2) {
                    wg8Var.m0 = wg8Var.i0;
                } else if (b4 == 3) {
                    wg8Var.m0 = wg8Var.j0;
                } else {
                    wg8Var.m0 = wg8Var.h0;
                }
                ufa ufaVar = (ufa) view.getTag();
                PhotoViewer.r0().U1(null, wg8Var, null);
                if (b4 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(wg8Var.n1);
                    PhotoViewer.r0().k1(arrayList, 0, zf8Var);
                    break;
                } else if (b4 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(wg8Var.p1);
                    PhotoViewer.r0().k1(arrayList2, 0, zf8Var);
                    break;
                } else if (b4 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(wg8Var.q1);
                    PhotoViewer.r0().k1(arrayList3, 0, zf8Var);
                    break;
                } else if (b4 == 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    ArrayList arrayList4 = wg8Var.m1;
                    r0.k1(arrayList4, arrayList4.indexOf(ufaVar), zf8Var);
                    break;
                } else {
                    PhotoViewer r02 = PhotoViewer.r0();
                    ArrayList arrayList5 = wg8Var.o1;
                    r02.k1(arrayList5, arrayList5.indexOf(ufaVar), zf8Var);
                    break;
                }
            case 5:
                n29 n29Var = ((l29) obj).b;
                if (n29Var.r && (cxcVar = n29Var.f) != null) {
                    cxcVar.a(Integer.valueOf(b4));
                    break;
                }
                break;
            case 6:
                final ob2 ob2Var = ((fz9) obj).a.a;
                z6c z6cVar = ob2Var.c;
                az9 az9Var = ob2Var.N;
                mn0 V2 = az9Var.V2();
                byte b5 = 7;
                if (b4 != 1) {
                    if (b4 != 2) {
                        if (b4 != 4) {
                            if (b4 != 7) {
                                if (b4 == 9) {
                                    az9Var.y3();
                                    break;
                                }
                            } else {
                                if (V2 != null) {
                                    TL_iv.PageBlock pageBlock = V2.b;
                                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                                    }
                                }
                                Context context = ob2Var.getContext();
                                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                    str = pageblockmath.source;
                                }
                                ob2.o0(context, str, new uw1(ob2Var, pageblockmath, (byte) 8), z6cVar);
                                break;
                            }
                        } else {
                            i2a i2aVar = az9Var.t4;
                            if (i2aVar == null && (W2 = az9Var.W2()) != null && W2.getModel() != null) {
                                View findFocus = az9Var.findFocus();
                                if ((findFocus instanceof pw9) && (q = W2.q((pw9) findFocus)) != null) {
                                    pagetablecell = q.b;
                                }
                                if (pagetablecell != null) {
                                    az9Var.k2(W2);
                                    if (W2.L.add(pagetablecell)) {
                                        W2.w.invalidate();
                                        W2.v();
                                    }
                                    i2aVar = W2;
                                }
                            }
                            if (i2aVar != null && i2aVar.getModel() != null && !i2aVar.L.isEmpty()) {
                                az9Var.Q4(i2aVar);
                                break;
                            } else {
                                az9Var.W1(v2a.t(2, 2));
                                break;
                            }
                        }
                    } else {
                        d76 d76Var = ob2Var.W;
                        if (d76Var != null) {
                            d76Var.v();
                        }
                        final d76 I = d76.I(ob2Var, z6cVar, view);
                        I.h0 = true;
                        I.i(V2 == null || !V2.b(), R.drawable.field_carret_empty, null, uo6.M0(2131753952, null), new za2(ob2Var, V2, r12 ? (byte) 1 : (byte) 0));
                        I.i((V2 == null || !V2.b() || V2.a() || V2.c()) ? false : true, R.drawable.iv_list, null, uo6.M0(2131753959, null), new za2(ob2Var, V2, b3));
                        I.i(V2 != null && V2.b() && !V2.a() && V2.c(), R.drawable.iv_ordered_list, null, uo6.M0(2131753956, null), new za2(ob2Var, V2, (byte) 3));
                        I.i(V2 != null && V2.b() && V2.a() && !V2.c(), R.drawable.iv_todo, null, uo6.M0(2131753954, null), new za2(ob2Var, V2, b2));
                        I.i(V2 != null && (V2.b instanceof TL_iv.pageBlockDetails), R.drawable.iv_details, null, uo6.M0(2131753940, null), new gb2(az9Var, r12 ? (byte) 1 : (byte) 0));
                        boolean q2 = az9Var.q2();
                        boolean t2 = az9Var.t2();
                        if (q2 || t2) {
                            I.k();
                            if (q2) {
                                String M0 = uo6.M0(2131753966, null);
                                final boolean z4 = z2 ? 1 : 0;
                                I.b(R.drawable.iv_list_tab, M0, new Runnable() { // from class: hb2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = z4;
                                        d76 d76Var2 = I;
                                        ob2 ob2Var2 = ob2Var;
                                        switch (b6) {
                                            case 0:
                                                ob2Var2.N.w3(false);
                                                d76Var2.v();
                                                break;
                                            default:
                                                ob2Var2.N.w3(true);
                                                d76Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (t2) {
                                String M02 = uo6.M0(2131753951, null);
                                final byte b6 = r12 ? (byte) 1 : (byte) 0;
                                I.b(R.drawable.iv_list_untab, M02, new Runnable() { // from class: hb2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b6;
                                        d76 d76Var2 = I;
                                        ob2 ob2Var2 = ob2Var;
                                        switch (b62) {
                                            case 0:
                                                ob2Var2.N.w3(false);
                                                d76Var2.v();
                                                break;
                                            default:
                                                ob2Var2.N.w3(true);
                                                d76Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        I.l0 = true;
                        I.c0();
                        ob2Var.W = I;
                        break;
                    }
                } else {
                    int i3 = ob2Var.M;
                    d76 d76Var2 = ob2Var.W;
                    if (d76Var2 != null) {
                        d76Var2.v();
                    }
                    d76 J = d76.J(ob2Var, z6cVar, view, true);
                    J.h0 = true;
                    d76 M = J.M();
                    boolean z5 = (cq7.w1(i3).J4() || yuc.h(i3).p()) ? false : true;
                    M.b(R.drawable.ic_ab_back, uo6.M0(2131753710, null), new wq1(J, r12 ? (byte) 1 : (byte) 0), false);
                    M.k();
                    ob2Var.d0(M, V2, new TL_iv.pageBlockHeading1(), R.drawable.iv_h1, uo6.M0(2131753983, null), xwa.S0 + 2, J);
                    ob2Var.d0(M, V2, new TL_iv.pageBlockHeading2(), R.drawable.iv_h2, uo6.M0(2131753982, null), xwa.S0 + 1, J);
                    ob2Var.d0(M, V2, new TL_iv.pageBlockHeading3(), R.drawable.iv_h3, uo6.M0(2131753981, null), xwa.S0, J);
                    ob2Var.d0(M, V2, new TL_iv.pageBlockHeading4(), R.drawable.iv_h4, uo6.M0(2131753980, null), xwa.S0 - 1, J);
                    ob2Var.d0(M, V2, new TL_iv.pageBlockHeading5(), R.drawable.iv_h5, uo6.M0(2131753979, null), xwa.S0 - 2, J);
                    ob2Var.d0(M, V2, new TL_iv.pageBlockHeading6(), R.drawable.iv_h6, uo6.M0(2131753978, null), xwa.S0 - 3, J);
                    boolean z6 = V2 != null && az9.H3(V2.b);
                    ix9 ix9Var = new ix9(ob2Var.getContext(), R.drawable.iv_h1);
                    ix9Var.a(z5);
                    byte b7 = 5;
                    J.i(z6, 0, ix9Var, uo6.M0(2131753984, null), new u30(J, M, b7));
                    J.i(V2 != null && (V2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text, null, uo6.M0(2131753941, null), new za2(ob2Var, V2, b7));
                    J.i(V2 != null && (V2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, uo6.M0(2131753949, null), new za2(ob2Var, V2, (byte) 6));
                    boolean z7 = V2 != null && (V2.b instanceof TL_iv.pageBlockPullquote);
                    ix9 ix9Var2 = new ix9(ob2Var.getContext(), R.drawable.iv_pullquote);
                    ix9Var2.a(z5);
                    J.i(z7, 0, ix9Var2, uo6.M0(2131753950, null), new za2(ob2Var, V2, b5));
                    J.i(V2 != null && (V2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, uo6.M0(2131754008, null), new za2(ob2Var, V2, (byte) 8));
                    boolean z8 = V2 != null && (V2.b instanceof TL_iv.pageBlockFooter);
                    ix9 ix9Var3 = new ix9(ob2Var.getContext(), R.drawable.iv_footer);
                    ix9Var3.a(z5);
                    J.i(z8, 0, ix9Var3, uo6.M0(2131753985, null), new za2(ob2Var, V2, (byte) 9));
                    J.c0();
                    ob2Var.W = J;
                    break;
                }
                break;
            default:
                final a1b a1bVar = (a1b) obj;
                cya cyaVar = a1bVar.N;
                l0b l0bVar = a1bVar.K;
                z6c z6cVar2 = a1bVar.u1;
                long j = a1bVar.c1;
                SparseArray[] sparseArrayArr = a1bVar.S0;
                e eVar = a1bVar.k1;
                if (b4 == 101) {
                    byte b8 = 13;
                    if (!a1b.m0(a1bVar.getSelectedTab()) && a1bVar.getSelectedTab() != 13) {
                        if (a1bVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().J1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                                long j2 = ((paa) arrayList6.get(i4)).a;
                                if (l0bVar.x.contains(Long.valueOf(j2))) {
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
                                        if (lvc.u(b22)) {
                                            str = uo6.M0(2131754205, null);
                                            z = z9;
                                        } else {
                                            str = lvc.r(b22);
                                            z = z9;
                                        }
                                    }
                                }
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar2, a1bVar.getContext());
                            String a0 = arrayList7.size() == 1 ? uo6.a0(null, null, z ? 2131752004 : 2131752000, str) : uo6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = a0;
                            efVar.X = arrayList7.size() == 1 ? uo6.a0(null, null, z ? 2131752005 : 2131752006, str) : uo6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            String M03 = uo6.M0(2131745885, null);
                            final byte b9 = r12 ? (byte) 1 : (byte) 0;
                            alertDialog$Builder.j(M03, new we() { // from class: sxa
                                @Override // we
                                public final void y(ef efVar2, int i5) {
                                    byte b10 = b9;
                                    ArrayList arrayList8 = arrayList7;
                                    a1b a1bVar2 = a1bVar;
                                    switch (b10) {
                                        case 0:
                                            e eVar2 = a1bVar2.k1;
                                            eVar2.getMessagesController().S1().r(arrayList8, a1bVar2.c1);
                                            b61.b0(eVar2).Q(R.raw.ic_delete, 36, uo6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            a1bVar2.E(false);
                                            break;
                                        default:
                                            for (int i6 = 0; i6 < arrayList8.size(); i6++) {
                                                a1bVar2.k1.getMessagesController().h0(((Long) arrayList8.get(i6)).longValue(), 0, null);
                                            }
                                            a1bVar2.E(true);
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                            eVar.showDialog(efVar);
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                f8c.X(textView, d7c.k7, null);
                                break;
                            }
                        } else {
                            if (im3.B(j)) {
                                encryptedChat = eVar.getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L)));
                                user = null;
                                O0 = null;
                            } else if (im3.D(j)) {
                                user = eVar.getMessagesController().b2(Long.valueOf(j));
                                O0 = null;
                                encryptedChat = null;
                            } else {
                                O0 = eVar.getMessagesController().O0(Long.valueOf(-j));
                                user = null;
                                encryptedChat = null;
                            }
                            el.y(eVar, user, O0, encryptedChat, null, a1bVar.V0, null, a1bVar.S0, null, 0, 0, null, new gxa(a1bVar, (byte) 14), null, a1bVar.u1);
                            break;
                        }
                    } else if (sparseArrayArr[0] != null) {
                        if (a1bVar.o0() && cyaVar != null && cyaVar.getCurrentList() != null) {
                            hob currentList = cyaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i5 = 0; i5 < sparseArrayArr[0].size(); i5++) {
                                TL_stories.StoryItem storyItem = ((qh7) sparseArrayArr[0].valueAt(i5)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, z6cVar2, a1bVar.getContext());
                                String M04 = uo6.M0(arrayList8.size() > 1 ? 2131751483 : 2131751487, null);
                                ef efVar2 = alertDialog$Builder2.a;
                                efVar2.V = M04;
                                efVar2.X = uo6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(uo6.M0(2131751521, null), new jk8(a1bVar, currentList, arrayList8, b8));
                                alertDialog$Builder2.g(uo6.M0(2131752532, null), new wfa((byte) 9));
                                efVar2.show();
                                efVar2.i();
                                break;
                            }
                        } else {
                            final ArrayList arrayList9 = new ArrayList();
                            for (int i6 = 0; i6 < sparseArrayArr[0].size(); i6++) {
                                TL_stories.StoryItem storyItem2 = ((qh7) sparseArrayArr[0].valueAt(i6)).l;
                                if (storyItem2 != null) {
                                    arrayList9.add(storyItem2);
                                }
                            }
                            if (!arrayList9.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, z6cVar2, a1bVar.getContext());
                                String M05 = uo6.M0(arrayList9.size() > 1 ? 2131751412 : 2131751410, null);
                                ef efVar3 = alertDialog$Builder3.a;
                                efVar3.V = M05;
                                efVar3.X = uo6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                                String M06 = uo6.M0(2131751521, null);
                                final boolean z10 = z3 ? 1 : 0;
                                alertDialog$Builder3.j(M06, new we() { // from class: sxa
                                    @Override // we
                                    public final void y(ef efVar22, int i52) {
                                        byte b10 = z10;
                                        ArrayList arrayList82 = arrayList9;
                                        a1b a1bVar2 = a1bVar;
                                        switch (b10) {
                                            case 0:
                                                e eVar2 = a1bVar2.k1;
                                                eVar2.getMessagesController().S1().r(arrayList82, a1bVar2.c1);
                                                b61.b0(eVar2).Q(R.raw.ic_delete, 36, uo6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                                a1bVar2.E(false);
                                                break;
                                            default:
                                                for (int i62 = 0; i62 < arrayList82.size(); i62++) {
                                                    a1bVar2.k1.getMessagesController().h0(((Long) arrayList82.get(i62)).longValue(), 0, null);
                                                }
                                                a1bVar2.E(true);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder3.g(uo6.M0(2131752532, null), new wfa((byte) 10));
                                efVar3.show();
                                efVar3.i();
                                break;
                            }
                        }
                    }
                } else if (b4 == 100) {
                    if (a1bVar.X0 != null) {
                        cq7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = a1bVar.X0;
                        messagesController.getClass();
                        if (cq7.U2(userFull)) {
                            ss5 ss5Var = a1bVar.t1;
                            if (ss5Var != null) {
                                ss5Var.v(uo6.M0(2131750452, null));
                                a1bVar.t1.A(view, true);
                                break;
                            }
                        }
                    }
                    if (a1bVar.W0 != null) {
                        TLRPC.Chat O03 = eVar.getMessagesController().O0(Long.valueOf(a1bVar.W0.id));
                        if (eVar.getMessagesController().q2(O03)) {
                            ss5 ss5Var2 = a1bVar.t1;
                            if (ss5Var2 != null) {
                                ss5Var2.v((!fh2.T(O03) || O03.megagroup) ? uo6.M0(2131750453, null) : uo6.M0(2131750454, null));
                                a1bVar.t1.A(view, true);
                                break;
                            }
                        }
                    }
                    if (a1bVar.g0()) {
                        ss5 ss5Var3 = a1bVar.t1;
                        if (ss5Var3 != null) {
                            ss5Var3.v(uo6.M0(2131750455, "ForwardsRestrictedInfoBot"));
                            a1bVar.t1.A(view, true);
                            break;
                        }
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("onlySelect", true);
                        bundle.putBoolean("canSelectTopics", true);
                        bundle.putInt("dialogsType", 3);
                        eq3 eq3Var = new eq3(bundle);
                        eq3Var.H2 = new hxa(a1bVar);
                        eVar.presentFragment(eq3Var);
                        break;
                    }
                } else if (b4 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        qh7 qh7Var = (qh7) sparseArrayArr[sparseArrayArr[0].size() == 1 ? (char) 0 : (char) 1].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long E0 = qh7.E0(qh7Var.k);
                        if (im3.B(E0)) {
                            bundle2.putInt("enc_id", (int) (E0 & 4294967295L));
                        } else if (im3.D(E0)) {
                            bundle2.putLong("user_id", E0);
                        } else {
                            TLRPC.Chat O04 = eVar.getMessagesController().O0(Long.valueOf(-E0));
                            if (O04 != null && O04.migrated_to != null) {
                                bundle2.putLong("migrated_to", E0);
                                E0 = -O04.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -E0);
                        }
                        bundle2.putInt("message_id", qh7Var.i1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        wx1 wx1Var = new wx1(bundle2);
                        wx1Var.j8 = qh7Var.i1();
                        long j3 = a1bVar.d;
                        if (j3 != 0) {
                            nx4.a(wx1Var, ps7.a(E0, j3));
                            bundle2.putInt("message_id", qh7Var.i1());
                        }
                        eVar.presentFragment(wx1Var, false);
                        break;
                    }
                } else if (b4 == 103 || b4 == 104) {
                    if (a1bVar.getClosestTab() != 8) {
                        qaa J1 = eVar.getMessagesController().J1();
                        ArrayList arrayList10 = J1.j;
                        ArrayList arrayList11 = new ArrayList();
                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                            long j4 = ((paa) arrayList10.get(i7)).a;
                            if (l0bVar.x.contains(Long.valueOf(j4))) {
                                arrayList11.add(Long.valueOf(j4));
                            }
                        }
                        if (J1.m(arrayList11, b4 == 103, true)) {
                            int i8 = 0;
                            while (true) {
                                wza[] wzaVarArr = a1bVar.b0;
                                if (i8 < wzaVarArr.length) {
                                    wza wzaVar = wzaVarArr[i8];
                                    if (wzaVar.y == 11) {
                                        wzaVar.s.g1(0, 0);
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                        } else {
                            eVar.showDialog(new ph6(33, eVar.getCurrentAccount(), null, a1bVar.getContext(), eVar));
                        }
                        a1bVar.E(true);
                        break;
                    } else {
                        kza kzaVar = a1bVar.S;
                        if (kzaVar != null && kzaVar.s != null) {
                            ArrayList arrayList12 = new ArrayList();
                            for (int i9 = 0; i9 < sparseArrayArr[0].size(); i9++) {
                                arrayList12.add(Integer.valueOf(((qh7) sparseArrayArr[0].valueAt(i9)).i1()));
                            }
                            a1bVar.g1(arrayList12, b4 == 103);
                            a1bVar.E(false);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
