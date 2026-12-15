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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        zmc zmcVar;
        tu9 U2;
        wu9 q;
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
                b46 b46Var = (b46) obj;
                b46Var.R.dismiss();
                int i = b46Var.d0;
                if (i >= 0) {
                    i71 i71Var = b46Var.e0;
                    int[] iArr = i71Var.c;
                    if (!i71Var.b) {
                        i71Var.b = true;
                        for (int i2 = 0; i2 < 4; i2++) {
                            iArr[i2] = hoa.q().getInt(qs9.j(i2, "keep_media_type_"), i71.b(i2));
                        }
                    }
                    iArr[i] = b3;
                    hoa.q().edit().putInt("keep_media_type_" + i, b3).apply();
                    y36 y36Var = b46Var.f0;
                    if (y36Var != null) {
                        y36Var.a(b3);
                        break;
                    }
                } else {
                    y36 y36Var2 = b46Var.f0;
                    if (y36Var2 != null) {
                        y36Var2.a(b3);
                        break;
                    }
                }
                break;
            case 4:
                s98 s98Var = (s98) obj;
                u88 u88Var = s98Var.E1;
                s98Var.T0 = b3;
                if (b3 == 1) {
                    s98Var.j0 = s98Var.h0;
                } else if (b3 == 4) {
                    s98Var.j0 = s98Var.i0;
                } else if (b3 == 2) {
                    s98Var.j0 = s98Var.f0;
                } else if (b3 == 3) {
                    s98Var.j0 = s98Var.g0;
                } else {
                    s98Var.j0 = s98Var.e0;
                }
                l7a l7aVar = (l7a) view.getTag();
                PhotoViewer.r0().T1(null, s98Var, null);
                if (b3 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(s98Var.k1);
                    PhotoViewer.r0().j1(arrayList, 0, u88Var);
                    break;
                } else if (b3 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(s98Var.m1);
                    PhotoViewer.r0().j1(arrayList2, 0, u88Var);
                    break;
                } else if (b3 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(s98Var.n1);
                    PhotoViewer.r0().j1(arrayList3, 0, u88Var);
                    break;
                } else if (b3 == 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    ArrayList arrayList4 = s98Var.j1;
                    r0.j1(arrayList4, arrayList4.indexOf(l7aVar), u88Var);
                    break;
                } else {
                    PhotoViewer r02 = PhotoViewer.r0();
                    ArrayList arrayList5 = s98Var.l1;
                    r02.j1(arrayList5, arrayList5.indexOf(l7aVar), u88Var);
                    break;
                }
            case 5:
                fv8 fv8Var = ((dv8) obj).b;
                if (fv8Var.r && (zmcVar = fv8Var.f) != null) {
                    zmcVar.a(Integer.valueOf(b3));
                    break;
                }
                break;
            case 6:
                final q92 q92Var = ((pr9) obj).a.a;
                ayb aybVar = q92Var.c;
                kr9 kr9Var = q92Var.K;
                wl0 T2 = kr9Var.T2();
                byte b4 = 9;
                byte b5 = 7;
                if (b3 != 1) {
                    if (b3 != 2) {
                        if (b3 != 4) {
                            if (b3 != 7) {
                                if (b3 == 9) {
                                    kr9Var.w3();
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
                                q92.p0(context, str, new ux1(q92Var, pageblockmath, b5), aybVar);
                                break;
                            }
                        } else {
                            tu9 tu9Var = kr9Var.r4;
                            if (tu9Var == null && (U2 = kr9Var.U2()) != null && U2.getModel() != null) {
                                View findFocus = kr9Var.findFocus();
                                if ((findFocus instanceof zo9) && (q = U2.q((zo9) findFocus)) != null) {
                                    pagetablecell = q.b;
                                }
                                if (pagetablecell != null) {
                                    kr9Var.i2(U2);
                                    if (U2.I.add(pagetablecell)) {
                                        U2.w.invalidate();
                                        U2.v();
                                    }
                                    tu9Var = U2;
                                }
                            }
                            if (tu9Var != null && tu9Var.getModel() != null && !tu9Var.I.isEmpty()) {
                                kr9Var.O4(tu9Var);
                                break;
                            } else {
                                kr9Var.U1(gv9.t(2, 2));
                                break;
                            }
                        }
                    } else {
                        t06 t06Var = q92Var.T;
                        if (t06Var != null) {
                            t06Var.v();
                        }
                        final t06 I = t06.I(q92Var, aybVar, view);
                        I.h0 = true;
                        I.i(T2 == null || !T2.b(), R.drawable.field_carret_empty, null, ii6.M0(2131753984, null), new b92(q92Var, T2, r12 ? (byte) 1 : (byte) 0));
                        I.i((T2 == null || !T2.b() || T2.a() || T2.c()) ? false : true, R.drawable.iv_list, null, ii6.M0(2131753991, null), new b92(q92Var, T2, b2));
                        I.i(T2 != null && T2.b() && !T2.a() && T2.c(), R.drawable.iv_ordered_list, null, ii6.M0(2131753988, null), new b92(q92Var, T2, (byte) 3));
                        I.i(T2 != null && T2.b() && T2.a() && !T2.c(), R.drawable.iv_todo, null, ii6.M0(2131753986, null), new b92(q92Var, T2, (byte) 4));
                        I.i(T2 != null && (T2.b instanceof TL_iv.pageBlockDetails), R.drawable.iv_details, null, ii6.M0(2131753972, null), new i92(kr9Var, r12 ? (byte) 1 : (byte) 0));
                        boolean o2 = kr9Var.o2();
                        boolean r2 = kr9Var.r2();
                        if (o2 || r2) {
                            I.k();
                            if (o2) {
                                String M02 = ii6.M0(2131753998, null);
                                final boolean z4 = z2 ? 1 : 0;
                                I.b(R.drawable.iv_list_tab, M02, new Runnable() { // from class: j92
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = z4;
                                        t06 t06Var2 = I;
                                        q92 q92Var2 = q92Var;
                                        switch (b6) {
                                            case 0:
                                                q92Var2.K.u3(false);
                                                t06Var2.v();
                                                break;
                                            default:
                                                q92Var2.K.u3(true);
                                                t06Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (r2) {
                                String M03 = ii6.M0(2131753983, null);
                                final byte b6 = r12 ? (byte) 1 : (byte) 0;
                                I.b(R.drawable.iv_list_untab, M03, new Runnable() { // from class: j92
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b6;
                                        t06 t06Var2 = I;
                                        q92 q92Var2 = q92Var;
                                        switch (b62) {
                                            case 0:
                                                q92Var2.K.u3(false);
                                                t06Var2.v();
                                                break;
                                            default:
                                                q92Var2.K.u3(true);
                                                t06Var2.v();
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
                    t06 t06Var2 = q92Var.T;
                    if (t06Var2 != null) {
                        t06Var2.v();
                    }
                    t06 J = t06.J(q92Var, aybVar, view, true);
                    J.h0 = true;
                    t06 M = J.M();
                    boolean z5 = (mj7.s1(i3).E4() || glc.h(i3).p()) ? false : true;
                    M.b(R.drawable.ic_ab_back, ii6.M0(2131753742, null), new uo1(J, r12 ? (byte) 1 : (byte) 0), false);
                    M.k();
                    q92Var.e0(M, T2, new TL_iv.pageBlockHeading1(), R.drawable.iv_h1, ii6.M0(2131754015, null), hoa.S0 + 2, J);
                    q92Var.e0(M, T2, new TL_iv.pageBlockHeading2(), R.drawable.iv_h2, ii6.M0(2131754014, null), hoa.S0 + 1, J);
                    q92Var.e0(M, T2, new TL_iv.pageBlockHeading3(), R.drawable.iv_h3, ii6.M0(2131754013, null), hoa.S0, J);
                    q92Var.e0(M, T2, new TL_iv.pageBlockHeading4(), R.drawable.iv_h4, ii6.M0(2131754012, null), hoa.S0 - 1, J);
                    q92Var.e0(M, T2, new TL_iv.pageBlockHeading5(), R.drawable.iv_h5, ii6.M0(2131754011, null), hoa.S0 - 2, J);
                    q92Var.e0(M, T2, new TL_iv.pageBlockHeading6(), R.drawable.iv_h6, ii6.M0(2131754010, null), hoa.S0 - 3, J);
                    boolean z6 = T2 != null && kr9.F3(T2.b);
                    sp9 sp9Var = new sp9(q92Var.getContext(), R.drawable.iv_h1);
                    sp9Var.a(z5);
                    J.i(z6, 0, sp9Var, ii6.M0(2131754016, null), new j20(J, M, (byte) 5));
                    J.i(T2 != null && (T2.b instanceof TL_iv.pageBlockParagraph), R.drawable.iv_text, null, ii6.M0(2131753973, null), new b92(q92Var, T2, (byte) 5));
                    J.i(T2 != null && (T2.b instanceof TL_iv.pageBlockBlockquote), R.drawable.iv_quote, null, ii6.M0(2131753981, null), new b92(q92Var, T2, (byte) 6));
                    boolean z7 = T2 != null && (T2.b instanceof TL_iv.pageBlockPullquote);
                    sp9 sp9Var2 = new sp9(q92Var.getContext(), R.drawable.iv_pullquote);
                    sp9Var2.a(z5);
                    J.i(z7, 0, sp9Var2, ii6.M0(2131753982, null), new b92(q92Var, T2, b5));
                    J.i(T2 != null && (T2.b instanceof TL_iv.pageBlockPreformatted), R.drawable.iv_code, null, ii6.M0(2131754040, null), new b92(q92Var, T2, (byte) 8));
                    boolean z8 = T2 != null && (T2.b instanceof TL_iv.pageBlockFooter);
                    sp9 sp9Var3 = new sp9(q92Var.getContext(), R.drawable.iv_footer);
                    sp9Var3.a(z5);
                    J.i(z8, 0, sp9Var3, ii6.M0(2131754017, null), new b92(q92Var, T2, b4));
                    J.c0();
                    q92Var.T = J;
                    break;
                }
                break;
            default:
                final rsa rsaVar = (rsa) obj;
                lpa lpaVar = rsaVar.a0;
                csa csaVar = rsaVar.U;
                ayb aybVar2 = rsaVar.I1;
                long j = rsaVar.m1;
                SparseArray[] sparseArrayArr = rsaVar.c1;
                e eVar = rsaVar.y1;
                if (b3 == 101) {
                    byte b7 = 13;
                    if (!rsa.m0(rsaVar.getSelectedTab()) && rsaVar.getSelectedTab() != 13) {
                        if (rsaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().F1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                                long j2 = ((k2a) arrayList6.get(i4)).a;
                                if (csaVar.x.contains(Long.valueOf(j2))) {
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
                                        if (tlc.u(X1)) {
                                            str = ii6.M0(2131754237, null);
                                            z = z9;
                                        } else {
                                            str = tlc.r(X1);
                                            z = z9;
                                        }
                                    }
                                }
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar2, rsaVar.getContext());
                            String a0 = arrayList7.size() == 1 ? ii6.a0(null, null, z ? 2131752040 : 2131752036, str) : ii6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = a0;
                            deVar.U = arrayList7.size() == 1 ? ii6.a0(null, null, z ? 2131752041 : 2131752042, str) : ii6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            String M05 = ii6.M0(2131745963, null);
                            final byte b8 = r12 ? (byte) 1 : (byte) 0;
                            alertDialog$Builder.j(M05, new vd() { // from class: bpa
                                @Override // vd
                                public final void o(de deVar2, int i5) {
                                    byte b9 = b8;
                                    ArrayList arrayList8 = arrayList7;
                                    rsa rsaVar2 = rsaVar;
                                    switch (b9) {
                                        case 0:
                                            e eVar2 = rsaVar2.y1;
                                            eVar2.getMessagesController().O1().r(arrayList8, rsaVar2.m1);
                                            m41.b0(eVar2).Q(R.raw.ic_delete, 36, ii6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            rsaVar2.F(false);
                                            break;
                                        default:
                                            for (int i6 = 0; i6 < arrayList8.size(); i6++) {
                                                rsaVar2.y1.getMessagesController().g0(((Long) arrayList8.get(i6)).longValue(), 0, null);
                                            }
                                            rsaVar2.F(true);
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                            eVar.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                gzb.X(textView, eyb.k7, null);
                                break;
                            }
                        } else {
                            if (si3.B(j)) {
                                encryptedChat = eVar.getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                                user = null;
                                M0 = null;
                            } else if (si3.D(j)) {
                                user = eVar.getMessagesController().X1(Long.valueOf(j));
                                M0 = null;
                                encryptedChat = null;
                            } else {
                                M0 = eVar.getMessagesController().M0(Long.valueOf(-j));
                                user = null;
                                encryptedChat = null;
                            }
                            dk.y(eVar, user, M0, encryptedChat, null, rsaVar.f1, null, rsaVar.c1, null, 0, 0, null, new poa(rsaVar, (byte) 15), null, rsaVar.I1);
                            break;
                        }
                    } else if (sparseArrayArr[0] != null) {
                        if (rsaVar.o0() && lpaVar != null && lpaVar.getCurrentList() != null) {
                            pfb currentList = lpaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i5 = 0; i5 < sparseArrayArr[0].size(); i5++) {
                                TL_stories.StoryItem storyItem = ((bb7) sparseArrayArr[0].valueAt(i5)).l;
                                if (storyItem != null) {
                                    arrayList8.add(storyItem.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, aybVar2, rsaVar.getContext());
                                String M06 = ii6.M0(arrayList8.size() > 1 ? 2131751519 : 2131751523, null);
                                de deVar2 = alertDialog$Builder2.a;
                                deVar2.S = M06;
                                deVar2.U = ii6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(ii6.M0(2131751557, null), new fd8(rsaVar, currentList, arrayList8, b7));
                                alertDialog$Builder2.g(ii6.M0(2131752564, null), new kja((byte) 4));
                                deVar2.show();
                                deVar2.i();
                                break;
                            }
                        } else {
                            final ArrayList arrayList9 = new ArrayList();
                            for (int i6 = 0; i6 < sparseArrayArr[0].size(); i6++) {
                                TL_stories.StoryItem storyItem2 = ((bb7) sparseArrayArr[0].valueAt(i6)).l;
                                if (storyItem2 != null) {
                                    arrayList9.add(storyItem2);
                                }
                            }
                            if (!arrayList9.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, aybVar2, rsaVar.getContext());
                                String M07 = ii6.M0(arrayList9.size() > 1 ? 2131751448 : 2131751446, null);
                                de deVar3 = alertDialog$Builder3.a;
                                deVar3.S = M07;
                                deVar3.U = ii6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                                String M08 = ii6.M0(2131751557, null);
                                final boolean z10 = z3 ? 1 : 0;
                                alertDialog$Builder3.j(M08, new vd() { // from class: bpa
                                    @Override // vd
                                    public final void o(de deVar22, int i52) {
                                        byte b9 = z10;
                                        ArrayList arrayList82 = arrayList9;
                                        rsa rsaVar2 = rsaVar;
                                        switch (b9) {
                                            case 0:
                                                e eVar2 = rsaVar2.y1;
                                                eVar2.getMessagesController().O1().r(arrayList82, rsaVar2.m1);
                                                m41.b0(eVar2).Q(R.raw.ic_delete, 36, ii6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                                rsaVar2.F(false);
                                                break;
                                            default:
                                                for (int i62 = 0; i62 < arrayList82.size(); i62++) {
                                                    rsaVar2.y1.getMessagesController().g0(((Long) arrayList82.get(i62)).longValue(), 0, null);
                                                }
                                                rsaVar2.F(true);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder3.g(ii6.M0(2131752564, null), new kja((byte) 5));
                                deVar3.show();
                                deVar3.i();
                                break;
                            }
                        }
                    }
                } else if (b3 == 100) {
                    if (rsaVar.h1 != null) {
                        mj7 messagesController = eVar.getMessagesController();
                        TLRPC.UserFull userFull = rsaVar.h1;
                        messagesController.getClass();
                        if (mj7.Q2(userFull)) {
                            vm5 vm5Var = rsaVar.H1;
                            if (vm5Var != null) {
                                vm5Var.u(ii6.M0(2131750488, null));
                                rsaVar.H1.y(view, true);
                                break;
                            }
                        }
                    }
                    if (rsaVar.g1 != null) {
                        TLRPC.Chat M09 = eVar.getMessagesController().M0(Long.valueOf(rsaVar.g1.id));
                        if (eVar.getMessagesController().m2(M09)) {
                            vm5 vm5Var2 = rsaVar.H1;
                            if (vm5Var2 != null) {
                                vm5Var2.u((!bf2.T(M09) || M09.megagroup) ? ii6.M0(2131750489, null) : ii6.M0(2131750490, null));
                                rsaVar.H1.y(view, true);
                                break;
                            }
                        }
                    }
                    if (rsaVar.g0()) {
                        vm5 vm5Var3 = rsaVar.H1;
                        if (vm5Var3 != null) {
                            vm5Var3.u(ii6.M0(2131750491, "ForwardsRestrictedInfoBot"));
                            rsaVar.H1.y(view, true);
                            break;
                        }
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("onlySelect", true);
                        bundle.putBoolean("canSelectTopics", true);
                        bundle.putInt("dialogsType", 3);
                        om3 om3Var = new om3(bundle);
                        om3Var.E2 = new roa(rsaVar);
                        eVar.presentFragment(om3Var);
                        break;
                    }
                } else if (b3 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        bb7 bb7Var = (bb7) sparseArrayArr[sparseArrayArr[0].size() == 1 ? (char) 0 : (char) 1].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long B0 = bb7.B0(bb7Var.k);
                        if (si3.B(B0)) {
                            bundle2.putInt("enc_id", (int) (B0 & 4294967295L));
                        } else if (si3.D(B0)) {
                            bundle2.putLong("user_id", B0);
                        } else {
                            TLRPC.Chat M010 = eVar.getMessagesController().M0(Long.valueOf(-B0));
                            if (M010 != null && M010.migrated_to != null) {
                                bundle2.putLong("migrated_to", B0);
                                B0 = -M010.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -B0);
                        }
                        bundle2.putInt("message_id", bb7Var.f1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        gw1 gw1Var = new gw1(bundle2);
                        gw1Var.e8 = bb7Var.f1();
                        long j3 = rsaVar.G;
                        if (j3 != 0) {
                            ps4.a(gw1Var, zl7.a(B0, j3));
                            bundle2.putInt("message_id", bb7Var.f1());
                        }
                        eVar.presentFragment(gw1Var, false);
                        break;
                    }
                } else if (b3 == 103 || b3 == 104) {
                    if (rsaVar.getClosestTab() != 8) {
                        l2a F1 = eVar.getMessagesController().F1();
                        ArrayList arrayList10 = F1.j;
                        ArrayList arrayList11 = new ArrayList();
                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                            long j4 = ((k2a) arrayList10.get(i7)).a;
                            if (csaVar.x.contains(Long.valueOf(j4))) {
                                arrayList11.add(Long.valueOf(j4));
                            }
                        }
                        if (F1.m(arrayList11, b3 == 103, true)) {
                            int i8 = 0;
                            while (true) {
                                lra[] lraVarArr = rsaVar.n0;
                                if (i8 < lraVarArr.length) {
                                    lra lraVar = lraVarArr[i8];
                                    if (lraVar.F == 11) {
                                        lraVar.x.g1(0, 0);
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                        } else {
                            eVar.showDialog(new cb6(33, eVar.getCurrentAccount(), null, rsaVar.getContext(), eVar));
                        }
                        rsaVar.F(true);
                        break;
                    } else {
                        zqa zqaVar = rsaVar.f0;
                        if (zqaVar != null && zqaVar.s != null) {
                            ArrayList arrayList12 = new ArrayList();
                            for (int i9 = 0; i9 < sparseArrayArr[0].size(); i9++) {
                                arrayList12.add(Integer.valueOf(((bb7) sparseArrayArr[0].valueAt(i9)).f1()));
                            }
                            rsaVar.e1(arrayList12, b3 == 103);
                            rsaVar.F(false);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
