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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        qmc qmcVar;
        pu9 U2;
        su9 q;
        TLRPC.Chat M0;
        TLRPC.User user;
        TLRPC.EncryptedChat encryptedChat;
        boolean z;
        byte b = this.a;
        String str = "";
        TL_iv.pageTableCell pagetablecell = null;
        r6 = null;
        TL_iv.pageBlockMath pageblockmath = null;
        pagetablecell = null;
        byte b2 = 2;
        boolean z2 = false;
        boolean z3 = false;
        byte b3 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                mb mbVar = (mb) obj;
                if (b3 == 0) {
                    mbVar.U1 = !mbVar.U1;
                } else if (b3 == 1) {
                    mbVar.V1 = !mbVar.V1;
                } else if (b3 == 2) {
                    mbVar.W1 = !mbVar.W1;
                }
                mbVar.O1.O(true);
                mbVar.y0();
                break;
            case 1:
                View.OnClickListener onClickListener = ((nw1) obj).b[b3];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 2:
                i61 i61Var = ((c12) obj).h;
                if (i61Var != null) {
                    i61Var.g(b3);
                    break;
                }
                break;
            case 3:
                y36 y36Var = (y36) obj;
                y36Var.R.dismiss();
                int i = y36Var.d0;
                if (i >= 0) {
                    i71 i71Var = y36Var.e0;
                    int[] iArr = i71Var.c;
                    if (!i71Var.b) {
                        i71Var.b = true;
                        for (int i2 = 0; i2 < 4; i2++) {
                            iArr[i2] = doa.q().getInt(ms9.j(i2, "keep_media_type_"), i71.b(i2));
                        }
                    }
                    iArr[i] = b3;
                    doa.q().edit().putInt("keep_media_type_" + i, b3).apply();
                    v36 v36Var = y36Var.f0;
                    if (v36Var != null) {
                        v36Var.a(b3);
                        break;
                    }
                } else {
                    v36 v36Var2 = y36Var.f0;
                    if (v36Var2 != null) {
                        v36Var2.a(b3);
                        break;
                    }
                }
                break;
            case 4:
                o98 o98Var = (o98) obj;
                q88 q88Var = o98Var.E1;
                o98Var.T0 = b3;
                if (b3 == 1) {
                    o98Var.j0 = o98Var.h0;
                } else if (b3 == 4) {
                    o98Var.j0 = o98Var.i0;
                } else if (b3 == 2) {
                    o98Var.j0 = o98Var.f0;
                } else if (b3 == 3) {
                    o98Var.j0 = o98Var.g0;
                } else {
                    o98Var.j0 = o98Var.e0;
                }
                h7a h7aVar = (h7a) view.getTag();
                PhotoViewer.r0().T1(null, o98Var, null);
                if (b3 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(o98Var.k1);
                    PhotoViewer.r0().j1(arrayList, 0, q88Var);
                    break;
                } else if (b3 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(o98Var.m1);
                    PhotoViewer.r0().j1(arrayList2, 0, q88Var);
                    break;
                } else if (b3 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(o98Var.n1);
                    PhotoViewer.r0().j1(arrayList3, 0, q88Var);
                    break;
                } else if (b3 == 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    ArrayList arrayList4 = o98Var.j1;
                    r0.j1(arrayList4, arrayList4.indexOf(h7aVar), q88Var);
                    break;
                } else {
                    PhotoViewer r02 = PhotoViewer.r0();
                    ArrayList arrayList5 = o98Var.l1;
                    r02.j1(arrayList5, arrayList5.indexOf(h7aVar), q88Var);
                    break;
                }
            case 5:
                bv8 bv8Var = ((zu8) obj).b;
                if (bv8Var.r && (qmcVar = bv8Var.f) != null) {
                    qmcVar.a(Integer.valueOf(b3));
                    break;
                }
                break;
            case 6:
                final q92 q92Var = ((lr9) obj).a.a;
                rxb rxbVar = q92Var.c;
                gr9 gr9Var = q92Var.K;
                wl0 T2 = gr9Var.T2();
                byte b4 = 9;
                byte b5 = 7;
                if (b3 != 1) {
                    if (b3 != 2) {
                        if (b3 != 4) {
                            if (b3 != 7) {
                                if (b3 == 9) {
                                    gr9Var.w3();
                                    break;
                                }
                            } else {
                                if (T2 != null) {
                                    TL_iv.PageBlock pageBlock = T2.b;
                                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                                        pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                                    }
                                }
                                Context context = q92Var.getContext();
                                if (pageblockmath != null && !TextUtils.isEmpty(pageblockmath.source)) {
                                    str = pageblockmath.source;
                                }
                                q92.p0(context, str, new tx1(q92Var, pageblockmath, b5), rxbVar);
                                break;
                            }
                        } else {
                            pu9 pu9Var = gr9Var.r4;
                            if (pu9Var == null && (U2 = gr9Var.U2()) != null && U2.getModel() != null) {
                                View findFocus = gr9Var.findFocus();
                                if ((findFocus instanceof vo9) && (q = U2.q((vo9) findFocus)) != null) {
                                    pagetablecell = q.b;
                                }
                                if (pagetablecell != null) {
                                    gr9Var.i2(U2);
                                    if (U2.I.add(pagetablecell)) {
                                        U2.w.invalidate();
                                        U2.v();
                                    }
                                    pu9Var = U2;
                                }
                            }
                            if (pu9Var != null && pu9Var.getModel() != null && !pu9Var.I.isEmpty()) {
                                gr9Var.O4(pu9Var);
                                break;
                            } else {
                                gr9Var.U1(cv9.t(2, 2));
                                break;
                            }
                        }
                    } else {
                        q06 q06Var = q92Var.T;
                        if (q06Var != null) {
                            q06Var.v();
                        }
                        final q06 I = q06.I(q92Var, rxbVar, view);
                        I.h0 = true;
                        I.i(T2 == null || !T2.b(), R.drawable.field_carret_empty, null, fi6.M0(2131753984, null), new b92(q92Var, T2, r12 ? (byte) 1 : (byte) 0));
                        I.i((T2 == null || !T2.b() || T2.a() || T2.c()) ? false : true, R.drawable.iv_list, null, fi6.M0(2131753991, null), new b92(q92Var, T2, b2));
                        I.i(T2 != null && T2.b() && !T2.a() && T2.c(), R.drawable.iv_ordered_list, null, fi6.M0(2131753988, null), new b92(q92Var, T2, (byte) 3));
                        I.i(T2 != null && T2.b() && T2.a() && !T2.c(), R.drawable.iv_todo, null, fi6.M0(2131753986, null), new b92(q92Var, T2, (byte) 4));
                        I.i(T2 != null && (T2.b instanceof TL_iv.pageBlockDetails), R.drawable.iv_details, null, fi6.M0(2131753972, null), new i92(gr9Var, r12 ? (byte) 1 : (byte) 0));
                        boolean o2 = gr9Var.o2();
                        boolean r2 = gr9Var.r2();
                        if (o2 || r2) {
                            I.k();
                            if (o2) {
                                String M02 = fi6.M0(2131753998, null);
                                final boolean z4 = z2 ? 1 : 0;
                                I.b(R.drawable.iv_list_tab, M02, new Runnable() { // from class: j92
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = z4;
                                        q06 q06Var2 = I;
                                        q92 q92Var2 = q92Var;
                                        switch (b6) {
                                            case 0:
                                                q92Var2.K.u3(false);
                                                q06Var2.v();
                                                break;
                                            default:
                                                q92Var2.K.u3(true);
                                                q06Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (r2) {
                                String M03 = fi6.M0(2131753983, null);
                                final byte b6 = r12 ? (byte) 1 : (byte) 0;
                                I.b(R.drawable.iv_list_untab, M03, new Runnable() { // from class: j92
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b6;
                                        q06 q06Var2 = I;
                                        q92 q92Var2 = q92Var;
                                        switch (b62) {
                                            case 0:
                                                q92Var2.K.u3(false);
                                                q06Var2.v();
                                                break;
                                            default:
                                                q92Var2.K.u3(true);
                                                q06Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        I.l0 = true;
                        I.c0();
                        q92Var.T = I;
                        break;
                    }
                } else {
                    int i3 = q92Var.J;
                    q06 q06Var2 = q92Var.T;
                    if (q06Var2 != null) {
                        q06Var2.v();
                    }
                    q06 J = q06.J(q92Var, rxbVar, view, true);
                    J.h0 = true;
                    q06 M = J.M();
                    boolean z5 = (ij7.s1(i3).E4() || wkc.h(i3).p()) ? false : true;
                    M.b(R.drawable.ic_ab_back, fi6.M0(2131753742, null), new uo1(J, r12 ? (byte) 1 : (byte) 0), false);
                    M.k();
                    q92Var.e0(M, T2, new TL_iv.pageBlockHeading1(), R.drawable.iv_h1, fi6.M0(2131754015, null), doa.S0 + 2, J);
                    q92Var.e0(M, T2, new TL_iv.pageBlockHeading2(), R.drawable.iv_h2, fi6.M0(2131754014, null), doa.S0 + 1, J);
                    q92Var.e0(M, T2, new TL_iv.pageBlockHeading3(), R.drawable.iv_h3, fi6.M0(2131754013, null), doa.S0, J);
                    q92Var.e0(M, T2, new TL_iv.pageBlockHeading4(), R.drawable.iv_h4, fi6.M0(2131754012, null), doa.S0 - 1, J);
                    q92Var.e0(M, T2, new TL_iv.pageBlockHeading5(), R.drawable.iv_h5, fi6.M0(2131754011, null), doa.S0 - 2, J);
                    q92Var.e0(M, T2, new TL_iv.pageBlockHeading6(), R.drawable.iv_h6, fi6.M0(2131754010, null), doa.S0 - 3, J);
                    boolean z6 = T2 != null && gr9.F3(T2.b);
                    np9 np9Var = new np9(q92Var.getContext(), R.drawable.iv_h1);
                    np9Var.a(z5);
                    J.i(z6, 0, np9Var, fi6.M0(2131754016, null), new j20(J, M, (byte) 5));
                    J.i(T2 != null && (T2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text, null, fi6.M0(2131753973, null), new b92(q92Var, T2, (byte) 5));
                    J.i(T2 != null && (T2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, fi6.M0(2131753981, null), new b92(q92Var, T2, (byte) 6));
                    boolean z7 = T2 != null && (T2.b instanceof TL_iv.pageBlockPullquote);
                    np9 np9Var2 = new np9(q92Var.getContext(), R.drawable.iv_pullquote);
                    np9Var2.a(z5);
                    J.i(z7, 0, np9Var2, fi6.M0(2131753982, null), new b92(q92Var, T2, b5));
                    J.i(T2 != null && (T2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, fi6.M0(2131754040, null), new b92(q92Var, T2, (byte) 8));
                    boolean z8 = T2 != null && (T2.b instanceof TL_iv.pageBlockFooter);
                    np9 np9Var3 = new np9(q92Var.getContext(), R.drawable.iv_footer);
                    np9Var3.a(z5);
                    J.i(z8, 0, np9Var3, fi6.M0(2131754017, null), new b92(q92Var, T2, b4));
                    J.c0();
                    q92Var.T = J;
                    break;
                }
                break;
            default:
                final nsa nsaVar = (nsa) obj;
                hpa hpaVar = nsaVar.a0;
                yra yraVar = nsaVar.U;
                rxb rxbVar2 = nsaVar.I1;
                long j = nsaVar.m1;
                SparseArray[] sparseArrayArr = nsaVar.c1;
                e eVar = nsaVar.y1;
                if (b3 == 101) {
                    byte b7 = 13;
                    if (!nsa.m0(nsaVar.getSelectedTab()) && nsaVar.getSelectedTab() != 13) {
                        if (nsaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().F1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                                long j2 = ((g2a) arrayList6.get(i4)).a;
                                if (yraVar.x.contains(Long.valueOf(j2))) {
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
                                    TLRPC.Chat M04 = eVar.getMessagesController().M0(Long.valueOf(-longValue));
                                    z = z9;
                                    if (M04 != null) {
                                        str = M04.title;
                                        z = z9;
                                    }
                                } else if (longValue >= 0) {
                                    TLRPC.User X1 = eVar.getMessagesController().X1(l);
                                    z = z9;
                                    if (X1 != null) {
                                        if (klc.u(X1)) {
                                            str = fi6.M0(2131754237, null);
                                            z = z9;
                                        } else {
                                            str = klc.r(X1);
                                            z = z9;
                                        }
                                    }
                                }
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar2, nsaVar.getContext());
                            String a0 = arrayList7.size() == 1 ? fi6.a0(null, null, z ? 2131752040 : 2131752036, str) : fi6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = a0;
                            deVar.U = arrayList7.size() == 1 ? fi6.a0(null, null, z ? 2131752041 : 2131752042, str) : fi6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            String M05 = fi6.M0(2131745963, null);
                            final byte b8 = r12 ? (byte) 1 : (byte) 0;
                            alertDialog$Builder.j(M05, new vd() { // from class: xoa
                                @Override // vd
                                public final void o(de deVar2, int i5) {
                                    byte b9 = b8;
                                    ArrayList arrayList8 = arrayList7;
                                    nsa nsaVar2 = nsaVar;
                                    switch (b9) {
                                        case 0:
                                            e eVar2 = nsaVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList8, nsaVar2.m1);
                                            m41.b0(eVar2).Q(R.raw.ic_delete, 36, fi6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            nsaVar2.F(false);
                                            break;
                                        default:
                                            for (int i6 = 0; i6 < arrayList8.size(); i6++) {
                                                nsaVar2.y1.getMessagesController().g0(((Long) arrayList8.get(i6)).longValue(), 0, null);
                                            }
                                            nsaVar2.F(true);
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                            eVar.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                xyb.X(textView, vxb.k7, null);
                                break;
                            }
                        } else {
                            if (ri3.B(j)) {
                                encryptedChat = eVar.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                                user = null;
                                M0 = null;
                            } else if (ri3.D(j)) {
                                user = eVar.getMessagesController().X1(Long.valueOf(j));
                                M0 = null;
                                encryptedChat = null;
                            } else {
                                M0 = eVar.getMessagesController().M0(Long.valueOf(-j));
                                user = null;
                                encryptedChat = null;
                            }
                            dk.y(eVar, user, M0, encryptedChat, null, nsaVar.f1, null, nsaVar.c1, null, 0, 0, null, new loa(nsaVar, (byte) 15), null, nsaVar.I1);
                            break;
                        }
                    } else if (sparseArrayArr[0] != null) {
                        if (nsaVar.o0() && hpaVar != null && hpaVar.getCurrentList() != null) {
                            lfb currentList = hpaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i5 = 0; i5 < sparseArrayArr[0].size(); i5++) {
                                TL_stories.StoryItem storyItem = ((xa7) sparseArrayArr[0].valueAt(i5)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, rxbVar2, nsaVar.getContext());
                                String M06 = fi6.M0(arrayList8.size() > 1 ? 2131751519 : 2131751523, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M06;
                                deVar2.U = fi6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(fi6.M0(2131751557, null), new bd8(nsaVar, currentList, arrayList8, b7));
                                alertDialog$Builder2.g(fi6.M0(2131752564, null), new gja((byte) 4));
                                deVar2.show();
                                deVar2.i();
                                break;
                            }
                        } else {
                            final ArrayList arrayList9 = new ArrayList();
                            for (int i6 = 0; i6 < sparseArrayArr[0].size(); i6++) {
                                TL_stories.StoryItem storyItem2 = ((xa7) sparseArrayArr[0].valueAt(i6)).l;
                                if (storyItem2 != null) {
                                    arrayList9.add(storyItem2);
                                }
                            }
                            if (!arrayList9.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, rxbVar2, nsaVar.getContext());
                                String M07 = fi6.M0(arrayList9.size() > 1 ? 2131751448 : 2131751446, null);
                                de deVar3 = alertDialog$Builder3.a;
                                deVar3.S = M07;
                                deVar3.U = fi6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                                String M08 = fi6.M0(2131751557, null);
                                final boolean z10 = z3 ? 1 : 0;
                                alertDialog$Builder3.j(M08, new vd() { // from class: xoa
                                    @Override // vd
                                    public final void o(de deVar22, int i52) {
                                        byte b9 = z10;
                                        ArrayList arrayList82 = arrayList9;
                                        nsa nsaVar2 = nsaVar;
                                        switch (b9) {
                                            case 0:
                                                e eVar2 = nsaVar2.y1;
                                                eVar2.getMessagesController().O1().r(arrayList82, nsaVar2.m1);
                                                m41.b0(eVar2).Q(R.raw.ic_delete, 36, fi6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                                nsaVar2.F(false);
                                                break;
                                            default:
                                                for (int i62 = 0; i62 < arrayList82.size(); i62++) {
                                                    nsaVar2.y1.getMessagesController().g0(((Long) arrayList82.get(i62)).longValue(), 0, null);
                                                }
                                                nsaVar2.F(true);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder3.g(fi6.M0(2131752564, null), new gja((byte) 5));
                                deVar3.show();
                                deVar3.i();
                                break;
                            }
                        }
                    }
                } else if (b3 == 100) {
                    if (nsaVar.h1 != null) {
                        ij7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = nsaVar.h1;
                        messagesController.getClass();
                        if (ij7.Q2(userFull)) {
                            sm5 sm5Var = nsaVar.H1;
                            if (sm5Var != null) {
                                sm5Var.u(fi6.M0(2131750488, null));
                                nsaVar.H1.y(view, true);
                                break;
                            }
                        }
                    }
                    if (nsaVar.g1 != null) {
                        TLRPC.Chat M09 = eVar.getMessagesController().M0(Long.valueOf(nsaVar.g1.id));
                        if (eVar.getMessagesController().m2(M09)) {
                            sm5 sm5Var2 = nsaVar.H1;
                            if (sm5Var2 != null) {
                                sm5Var2.u((!bf2.T(M09) || M09.megagroup) ? fi6.M0(2131750489, null) : fi6.M0(2131750490, null));
                                nsaVar.H1.y(view, true);
                                break;
                            }
                        }
                    }
                    if (nsaVar.g0()) {
                        sm5 sm5Var3 = nsaVar.H1;
                        if (sm5Var3 != null) {
                            sm5Var3.u(fi6.M0(2131750491, "ForwardsRestrictedInfoBot"));
                            nsaVar.H1.y(view, true);
                            break;
                        }
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("onlySelect", true);
                        bundle.putBoolean("canSelectTopics", true);
                        bundle.putInt("dialogsType", 3);
                        nm3 nm3Var = new nm3(bundle);
                        nm3Var.E2 = new noa(nsaVar);
                        eVar.presentFragment(nm3Var);
                        break;
                    }
                } else if (b3 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        xa7 xa7Var = (xa7) sparseArrayArr[sparseArrayArr[0].size() == 1 ? (char) 0 : (char) 1].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long B0 = xa7.B0(xa7Var.k);
                        if (ri3.B(B0)) {
                            bundle2.putInt("enc_id", (int) (B0 & 4294967295L));
                        } else if (ri3.D(B0)) {
                            bundle2.putLong("user_id", B0);
                        } else {
                            TLRPC.Chat M010 = eVar.getMessagesController().M0(Long.valueOf(-B0));
                            if (M010 != null && M010.migrated_to != null) {
                                bundle2.putLong("migrated_to", B0);
                                B0 = -M010.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -B0);
                        }
                        bundle2.putInt("message_id", xa7Var.f1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        gw1 gw1Var = new gw1(bundle2);
                        gw1Var.e8 = xa7Var.f1();
                        long j3 = nsaVar.G;
                        if (j3 != 0) {
                            ms4.a(gw1Var, vl7.a(B0, j3));
                            bundle2.putInt("message_id", xa7Var.f1());
                        }
                        eVar.presentFragment(gw1Var, false);
                        break;
                    }
                } else if (b3 == 103 || b3 == 104) {
                    if (nsaVar.getClosestTab() != 8) {
                        h2a F1 = eVar.getMessagesController().F1();
                        ArrayList arrayList10 = F1.j;
                        ArrayList arrayList11 = new ArrayList();
                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                            long j4 = ((g2a) arrayList10.get(i7)).a;
                            if (yraVar.x.contains(Long.valueOf(j4))) {
                                arrayList11.add(Long.valueOf(j4));
                            }
                        }
                        if (F1.m(arrayList11, b3 == 103, true)) {
                            int i8 = 0;
                            while (true) {
                                gra[] graVarArr = nsaVar.n0;
                                if (i8 < graVarArr.length) {
                                    gra graVar = graVarArr[i8];
                                    if (graVar.F == 11) {
                                        graVar.x.g1(0, 0);
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                        } else {
                            eVar.showDialog(new za6(33, eVar.getCurrentAccount(), null, nsaVar.getContext(), eVar));
                        }
                        nsaVar.F(true);
                        break;
                    } else {
                        vqa vqaVar = nsaVar.f0;
                        if (vqaVar != null && vqaVar.s != null) {
                            ArrayList arrayList12 = new ArrayList();
                            for (int i9 = 0; i9 < sparseArrayArr[0].size(); i9++) {
                                arrayList12.add(Integer.valueOf(((xa7) sparseArrayArr[0].valueAt(i9)).f1()));
                            }
                            nsaVar.e1(arrayList12, b3 == 103);
                            nsaVar.F(false);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
