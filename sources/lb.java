// default package

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
        xjf xjfVar;
        nl9 W2;
        ql9 q;
        jlb O0;
        w8d w8dVar;
        eub eubVar;
        boolean z;
        byte b = this.a;
        String str = "";
        dlc dlcVar = null;
        r6 = null;
        xjc xjcVar = null;
        dlcVar = null;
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
                View.OnClickListener onClickListener = ((ru1) obj).b[b4];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 2:
                y51 y51Var = ((jz1) obj).h;
                if (y51Var != null) {
                    y51Var.i(b4);
                    break;
                }
                break;
            case 3:
                yy5 yy5Var = (yy5) obj;
                yy5Var.U.dismiss();
                int i = yy5Var.g0;
                if (i >= 0) {
                    y61 y61Var = yy5Var.h0;
                    int[] iArr = y61Var.c;
                    if (!y61Var.b) {
                        y61Var.b = true;
                        for (int i2 = 0; i2 < 4; i2++) {
                            iArr[i2] = yda.q().getInt(dja.j(i2, "keep_media_type_"), y61.b(i2));
                        }
                    }
                    iArr[i] = b4;
                    yda.q().edit().putInt("keep_media_type_" + i, b4).apply();
                    vy5 vy5Var = yy5Var.i0;
                    if (vy5Var != null) {
                        vy5Var.a(b4);
                        break;
                    }
                } else {
                    vy5 vy5Var2 = yy5Var.i0;
                    if (vy5Var2 != null) {
                        vy5Var2.a(b4);
                        break;
                    }
                }
                break;
            case 4:
                i48 i48Var = (i48) obj;
                o38 o38Var = i48Var.H1;
                i48Var.W0 = b4;
                if (b4 == 1) {
                    i48Var.m0 = i48Var.k0;
                } else if (b4 == 4) {
                    i48Var.m0 = i48Var.l0;
                } else if (b4 == 2) {
                    i48Var.m0 = i48Var.i0;
                } else if (b4 == 3) {
                    i48Var.m0 = i48Var.j0;
                } else {
                    i48Var.m0 = i48Var.h0;
                }
                cy9 cy9Var = (cy9) view.getTag();
                PhotoViewer.s0().U1(null, i48Var, null);
                if (b4 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(i48Var.n1);
                    PhotoViewer.s0().k1(arrayList, 0, o38Var);
                    break;
                } else if (b4 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(i48Var.p1);
                    PhotoViewer.s0().k1(arrayList2, 0, o38Var);
                    break;
                } else if (b4 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(i48Var.q1);
                    PhotoViewer.s0().k1(arrayList3, 0, o38Var);
                    break;
                } else if (b4 == 0) {
                    PhotoViewer s0 = PhotoViewer.s0();
                    ArrayList arrayList4 = i48Var.m1;
                    s0.k1(arrayList4, arrayList4.indexOf(cy9Var), o38Var);
                    break;
                } else {
                    PhotoViewer s02 = PhotoViewer.s0();
                    ArrayList arrayList5 = i48Var.o1;
                    s02.k1(arrayList5, arrayList5.indexOf(cy9Var), o38Var);
                    break;
                }
            case 5:
                no8 no8Var = ((lo8) obj).b;
                if (no8Var.r && (xjfVar = no8Var.f) != null) {
                    xjfVar.a(Integer.valueOf(b4));
                    break;
                }
                break;
            case 6:
                final k72 k72Var = (k72) ((si9) obj).a.a;
                ave aveVar = k72Var.c;
                ni9 ni9Var = k72Var.N;
                em0 V2 = ni9Var.V2();
                byte b5 = 7;
                if (b4 != 1) {
                    if (b4 != 2) {
                        if (b4 != 4) {
                            if (b4 != 7) {
                                if (b4 == 9) {
                                    ni9Var.y3();
                                    break;
                                }
                            } else {
                                if (V2 != null) {
                                    oic oicVar = V2.b;
                                    if (oicVar instanceof xjc) {
                                        xjcVar = (xjc) oicVar;
                                    }
                                }
                                Context context = k72Var.getContext();
                                if (xjcVar != null && !TextUtils.isEmpty(xjcVar.source)) {
                                    str = xjcVar.source;
                                }
                                k72.p0(context, str, new aw1(k72Var, xjcVar, b5), aveVar);
                                break;
                            }
                        } else {
                            nl9 nl9Var = ni9Var.t4;
                            if (nl9Var == null && (W2 = ni9Var.W2()) != null && W2.getModel() != null) {
                                View findFocus = ni9Var.findFocus();
                                if ((findFocus instanceof kg9) && (q = W2.q((kg9) findFocus)) != null) {
                                    dlcVar = q.b;
                                }
                                if (dlcVar != null) {
                                    ni9Var.k2(W2);
                                    if (W2.L.add(dlcVar)) {
                                        W2.w.invalidate();
                                        W2.v();
                                    }
                                    nl9Var = W2;
                                }
                            }
                            if (nl9Var != null && nl9Var.getModel() != null && !nl9Var.L.isEmpty()) {
                                ni9Var.Q4(nl9Var);
                                break;
                            } else {
                                ni9Var.W1(wl9.t(2, 2));
                                break;
                            }
                        }
                    } else {
                        uv5 uv5Var = k72Var.W;
                        if (uv5Var != null) {
                            uv5Var.v();
                        }
                        final uv5 I = uv5.I(k72Var, aveVar, view);
                        I.h0 = true;
                        I.i(V2 == null || !V2.b(), R.drawable.field_carret_empty, null, md6.M0(2131753952, null), new y62(k72Var, V2, r12 ? (byte) 1 : (byte) 0));
                        I.i((V2 == null || !V2.b() || V2.a() || V2.c()) ? false : true, R.drawable.iv_list, null, md6.M0(2131753959, null), new y62(k72Var, V2, b3));
                        I.i(V2 != null && V2.b() && !V2.a() && V2.c(), R.drawable.iv_ordered_list, null, md6.M0(2131753956, null), new y62(k72Var, V2, (byte) 3));
                        I.i(V2 != null && V2.b() && V2.a() && !V2.c(), R.drawable.iv_todo, null, md6.M0(2131753954, null), new y62(k72Var, V2, b2));
                        I.i(V2 != null && (V2.b instanceof ejc), R.drawable.iv_details, null, md6.M0(2131753940, null), new f72(ni9Var, r12 ? (byte) 1 : (byte) 0));
                        boolean q2 = ni9Var.q2();
                        boolean t2 = ni9Var.t2();
                        if (q2 || t2) {
                            I.k();
                            if (q2) {
                                String M0 = md6.M0(2131753966, null);
                                final boolean z4 = z2 ? 1 : 0;
                                I.b(R.drawable.iv_list_tab, M0, new Runnable() { // from class: g72
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = z4;
                                        uv5 uv5Var2 = I;
                                        k72 k72Var2 = k72Var;
                                        switch (b6) {
                                            case 0:
                                                k72Var2.N.w3(false);
                                                uv5Var2.v();
                                                break;
                                            default:
                                                k72Var2.N.w3(true);
                                                uv5Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (t2) {
                                String M02 = md6.M0(2131753951, null);
                                final byte b6 = r12 ? (byte) 1 : (byte) 0;
                                I.b(R.drawable.iv_list_untab, M02, new Runnable() { // from class: g72
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b6;
                                        uv5 uv5Var2 = I;
                                        k72 k72Var2 = k72Var;
                                        switch (b62) {
                                            case 0:
                                                k72Var2.N.w3(false);
                                                uv5Var2.v();
                                                break;
                                            default:
                                                k72Var2.N.w3(true);
                                                uv5Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        I.l0 = true;
                        I.c0();
                        k72Var.W = I;
                        break;
                    }
                } else {
                    int i3 = k72Var.M;
                    uv5 uv5Var2 = k72Var.W;
                    if (uv5Var2 != null) {
                        uv5Var2.v();
                    }
                    uv5 J = uv5.J(k72Var, aveVar, view, true);
                    J.h0 = true;
                    uv5 M = J.M();
                    boolean z5 = (rd7.w1(i3).I4() || yhf.h(i3).p()) ? false : true;
                    M.b(R.drawable.ic_ab_back, md6.M0(2131753710, null), new io1(J, r12 ? (byte) 1 : (byte) 0), false);
                    M.k();
                    k72Var.d0(M, V2, new ojc(), R.drawable.iv_h1, md6.M0(2131753983, null), yda.S0 + 2, J);
                    k72Var.d0(M, V2, new pjc(), R.drawable.iv_h2, md6.M0(2131753982, null), yda.S0 + 1, J);
                    k72Var.d0(M, V2, new qjc(), R.drawable.iv_h3, md6.M0(2131753981, null), yda.S0, J);
                    k72Var.d0(M, V2, new rjc(), R.drawable.iv_h4, md6.M0(2131753980, null), yda.S0 - 1, J);
                    k72Var.d0(M, V2, new sjc(), R.drawable.iv_h5, md6.M0(2131753979, null), yda.S0 - 2, J);
                    k72Var.d0(M, V2, new tjc(), R.drawable.iv_h6, md6.M0(2131753978, null), yda.S0 - 3, J);
                    boolean z6 = V2 != null && ni9.H3(V2.b);
                    ah9 ah9Var = new ah9(k72Var.getContext(), R.drawable.iv_h1);
                    ah9Var.a(z5);
                    byte b7 = 5;
                    J.i(z6, 0, ah9Var, md6.M0(2131753984, null), new x20(J, M, b7));
                    J.i(V2 != null && (V2.b instanceof akc), R.drawable.iv_text, null, md6.M0(2131753941, null), new y62(k72Var, V2, b7));
                    J.i(V2 != null && (V2.b instanceof vic), R.drawable.iv_quote, null, md6.M0(2131753949, null), new y62(k72Var, V2, (byte) 6));
                    boolean z7 = V2 != null && (V2.b instanceof ekc);
                    ah9 ah9Var2 = new ah9(k72Var.getContext(), R.drawable.iv_pullquote);
                    ah9Var2.a(z5);
                    J.i(z7, 0, ah9Var2, md6.M0(2131753950, null), new y62(k72Var, V2, b5));
                    J.i(V2 != null && (V2.b instanceof dkc), R.drawable.iv_code, null, md6.M0(2131754008, null), new y62(k72Var, V2, (byte) 8));
                    boolean z8 = V2 != null && (V2.b instanceof ljc);
                    ah9 ah9Var3 = new ah9(k72Var.getContext(), R.drawable.iv_footer);
                    ah9Var3.a(z5);
                    J.i(z8, 0, ah9Var3, md6.M0(2131753985, null), new y62(k72Var, V2, (byte) 9));
                    J.c0();
                    k72Var.W = J;
                    break;
                }
                break;
            default:
                final yga ygaVar = (yga) obj;
                bfa bfaVar = ygaVar.N;
                mga mgaVar = ygaVar.K;
                ave aveVar2 = ygaVar.u1;
                long j = ygaVar.c1;
                SparseArray[] sparseArrayArr = ygaVar.S0;
                e eVar = ygaVar.k1;
                if (b4 == 101) {
                    byte b8 = 13;
                    if (!yga.n0(ygaVar.getSelectedTab()) && ygaVar.getSelectedTab() != 13) {
                        if (ygaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().J1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                                long j2 = ((gt9) arrayList6.get(i4)).a;
                                if (mgaVar.x.contains(Long.valueOf(j2))) {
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
                                    jlb O02 = eVar.getMessagesController().O0(Long.valueOf(-longValue));
                                    z = z9;
                                    if (O02 != null) {
                                        str = O02.title;
                                        z = z9;
                                    }
                                } else if (longValue >= 0) {
                                    w8d b22 = eVar.getMessagesController().b2(l);
                                    z = z9;
                                    if (b22 != null) {
                                        if (hif.u(b22)) {
                                            str = md6.M0(2131754205, null);
                                            z = z9;
                                        } else {
                                            str = hif.r(b22);
                                            z = z9;
                                        }
                                    }
                                }
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar2, ygaVar.getContext());
                            String a0 = arrayList7.size() == 1 ? md6.a0(null, null, z ? 2131752004 : 2131752000, str) : md6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = a0;
                            bfVar.X = arrayList7.size() == 1 ? md6.a0(null, null, z ? 2131752005 : 2131752006, str) : md6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            String M03 = md6.M0(2131745852, null);
                            final byte b9 = r12 ? (byte) 1 : (byte) 0;
                            alertDialog$Builder.j(M03, new te() { // from class: sea
                                @Override // te
                                public final void r(bf bfVar2, int i5) {
                                    byte b10 = b9;
                                    ArrayList arrayList8 = arrayList7;
                                    yga ygaVar2 = ygaVar;
                                    switch (b10) {
                                        case 0:
                                            e eVar2 = ygaVar2.k1;
                                            eVar2.getMessagesController().S1().r(arrayList8, ygaVar2.c1);
                                            d41.b0(eVar2).Q(R.raw.ic_delete, 36, md6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            ygaVar2.E(false);
                                            break;
                                        default:
                                            for (int i6 = 0; i6 < arrayList8.size(); i6++) {
                                                ygaVar2.k1.getMessagesController().h0(((Long) arrayList8.get(i6)).longValue(), 0, null);
                                            }
                                            ygaVar2.E(true);
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder.g(md6.M0(2131752532, null), null);
                            eVar.showDialog(bfVar);
                            TextView textView = (TextView) bfVar.d(-1);
                            if (textView != null) {
                                fwe.X(textView, eve.k7, null);
                                break;
                            }
                        } else {
                            if (pth.B(j)) {
                                eubVar = eVar.getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L)));
                                w8dVar = null;
                                O0 = null;
                            } else if (pth.D(j)) {
                                w8dVar = eVar.getMessagesController().b2(Long.valueOf(j));
                                O0 = null;
                                eubVar = null;
                            } else {
                                O0 = eVar.getMessagesController().O0(Long.valueOf(-j));
                                w8dVar = null;
                                eubVar = null;
                            }
                            sk.y(eVar, w8dVar, O0, eubVar, null, ygaVar.V0, null, ygaVar.S0, null, 0, 0, null, new hea(ygaVar, (byte) 14), null, ygaVar.u1);
                            break;
                        }
                    } else if (sparseArrayArr[0] != null) {
                        if (ygaVar.p0() && bfaVar != null && bfaVar.getCurrentList() != null) {
                            a3b currentList = bfaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i5 = 0; i5 < sparseArrayArr[0].size(); i5++) {
                                i0d i0dVar = ((n57) sparseArrayArr[0].valueAt(i5)).l;
                                if (i0dVar != null) {
                                    arrayList8.add(kdi.a(i0dVar));
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, aveVar2, ygaVar.getContext());
                                String M04 = md6.M0(arrayList8.size() > 1 ? 2131751483 : 2131751487, null);
                                bf bfVar2 = alertDialog$Builder2.a;
                                bfVar2.V = M04;
                                bfVar2.X = md6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(md6.M0(2131751521, null), new k78(ygaVar, currentList, arrayList8, b8));
                                alertDialog$Builder2.g(md6.M0(2131752532, null), new d7a((byte) 8));
                                bfVar2.show();
                                bfVar2.i();
                                break;
                            }
                        } else {
                            final ArrayList arrayList9 = new ArrayList();
                            for (int i6 = 0; i6 < sparseArrayArr[0].size(); i6++) {
                                i0d i0dVar2 = ((n57) sparseArrayArr[0].valueAt(i6)).l;
                                if (i0dVar2 != null) {
                                    arrayList9.add(i0dVar2);
                                }
                            }
                            if (!arrayList9.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, aveVar2, ygaVar.getContext());
                                String M05 = md6.M0(arrayList9.size() > 1 ? 2131751412 : 2131751410, null);
                                bf bfVar3 = alertDialog$Builder3.a;
                                bfVar3.V = M05;
                                bfVar3.X = md6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                                String M06 = md6.M0(2131751521, null);
                                final boolean z10 = z3 ? 1 : 0;
                                alertDialog$Builder3.j(M06, new te() { // from class: sea
                                    @Override // te
                                    public final void r(bf bfVar22, int i52) {
                                        byte b10 = z10;
                                        ArrayList arrayList82 = arrayList9;
                                        yga ygaVar2 = ygaVar;
                                        switch (b10) {
                                            case 0:
                                                e eVar2 = ygaVar2.k1;
                                                eVar2.getMessagesController().S1().r(arrayList82, ygaVar2.c1);
                                                d41.b0(eVar2).Q(R.raw.ic_delete, 36, md6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                                ygaVar2.E(false);
                                                break;
                                            default:
                                                for (int i62 = 0; i62 < arrayList82.size(); i62++) {
                                                    ygaVar2.k1.getMessagesController().h0(((Long) arrayList82.get(i62)).longValue(), 0, null);
                                                }
                                                ygaVar2.E(true);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder3.g(md6.M0(2131752532, null), new d7a((byte) 9));
                                bfVar3.show();
                                bfVar3.i();
                                break;
                            }
                        }
                    }
                } else if (b4 == 100) {
                    if (ygaVar.X0 != null) {
                        rd7 messagesController = eVar.getMessagesController();
                        x8d x8dVar = ygaVar.X0;
                        messagesController.getClass();
                        if (rd7.S2(x8dVar)) {
                            yh5 yh5Var = ygaVar.t1;
                            if (yh5Var != null) {
                                yh5Var.v(md6.M0(2131750452, null));
                                ygaVar.t1.A(view, true);
                                break;
                            }
                        }
                    }
                    if (ygaVar.W0 != null) {
                        jlb O03 = eVar.getMessagesController().O0(Long.valueOf(ygaVar.W0.id));
                        if (eVar.getMessagesController().q2(O03)) {
                            yh5 yh5Var2 = ygaVar.t1;
                            if (yh5Var2 != null) {
                                yh5Var2.v((!lc2.T(O03) || O03.megagroup) ? md6.M0(2131750453, null) : md6.M0(2131750454, null));
                                ygaVar.t1.A(view, true);
                                break;
                            }
                        }
                    }
                    if (ygaVar.h0()) {
                        yh5 yh5Var3 = ygaVar.t1;
                        if (yh5Var3 != null) {
                            yh5Var3.v(md6.M0(2131750455, "ForwardsRestrictedInfoBot"));
                            ygaVar.t1.A(view, true);
                            break;
                        }
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("onlySelect", true);
                        bundle.putBoolean("canSelectTopics", true);
                        bundle.putInt("dialogsType", 3);
                        dk3 dk3Var = new dk3(bundle);
                        dk3Var.H2 = new iea(ygaVar);
                        eVar.presentFragment(dk3Var);
                        break;
                    }
                } else if (b4 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        n57 n57Var = (n57) sparseArrayArr[sparseArrayArr[0].size() == 1 ? (char) 0 : (char) 1].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long E0 = n57.E0(n57Var.k);
                        if (pth.B(E0)) {
                            bundle2.putInt("enc_id", (int) (E0 & 4294967295L));
                        } else if (pth.D(E0)) {
                            bundle2.putLong("user_id", E0);
                        } else {
                            jlb O04 = eVar.getMessagesController().O0(Long.valueOf(-E0));
                            if (O04 != null && O04.migrated_to != null) {
                                bundle2.putLong("migrated_to", E0);
                                E0 = -O04.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -E0);
                        }
                        bundle2.putInt("message_id", n57Var.j1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        ku1 ku1Var = new ku1(bundle2);
                        ku1Var.k8 = n57Var.j1();
                        long j3 = ygaVar.d;
                        if (j3 != 0) {
                            dp4.a(ku1Var, gg7.a(E0, j3));
                            bundle2.putInt("message_id", n57Var.j1());
                        }
                        eVar.presentFragment(ku1Var, false);
                        break;
                    }
                } else if (b4 == 103 || b4 == 104) {
                    if (ygaVar.getClosestTab() != 8) {
                        ht9 J1 = eVar.getMessagesController().J1();
                        ArrayList arrayList10 = J1.j;
                        ArrayList arrayList11 = new ArrayList();
                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                            long j4 = ((gt9) arrayList10.get(i7)).a;
                            if (mgaVar.x.contains(Long.valueOf(j4))) {
                                arrayList11.add(Long.valueOf(j4));
                            }
                        }
                        if (J1.m(arrayList11, b4 == 103, true)) {
                            int i8 = 0;
                            while (true) {
                                ega[] egaVarArr = ygaVar.b0;
                                if (i8 < egaVarArr.length) {
                                    ega egaVar = egaVarArr[i8];
                                    if (egaVar.y == 11) {
                                        egaVar.s.g1(0, 0);
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                        } else {
                            eVar.showDialog(new u56(33, eVar.getCurrentAccount(), null, ygaVar.getContext(), eVar));
                        }
                        ygaVar.E(true);
                        break;
                    } else {
                        vfa vfaVar = ygaVar.S;
                        if (vfaVar != null && vfaVar.s != null) {
                            ArrayList arrayList12 = new ArrayList();
                            for (int i9 = 0; i9 < sparseArrayArr[0].size(); i9++) {
                                arrayList12.add(Integer.valueOf(((n57) sparseArrayArr[0].valueAt(i9)).j1()));
                            }
                            ygaVar.h1(arrayList12, b4 == 103);
                            ygaVar.E(false);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
