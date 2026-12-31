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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
        yjf yjfVar;
        tp9 W2;
        wp9 q;
        iqb O0;
        s8d s8dVar;
        TLRPC.EncryptedChat encryptedChat;
        boolean z;
        byte b = this.a;
        String str = "";
        kmc kmcVar = null;
        r6 = null;
        flc flcVar = null;
        kmcVar = null;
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
                mbVar.y0();
                break;
            case 1:
                View.OnClickListener onClickListener = ((dv1) obj).b[b4];
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    break;
                }
                break;
            case 2:
                e61 e61Var = ((wz1) obj).h;
                if (e61Var != null) {
                    e61Var.h(b4);
                    break;
                }
                break;
            case 3:
                a16 a16Var = (a16) obj;
                a16Var.U.dismiss();
                int i = a16Var.g0;
                if (i >= 0) {
                    e71 e71Var = a16Var.h0;
                    int[] iArr = e71Var.c;
                    if (!e71Var.b) {
                        e71Var.b = true;
                        for (int i2 = 0; i2 < 4; i2++) {
                            iArr[i2] = oia.q().getInt(loa.k(i2, "keep_media_type_"), e71.b(i2));
                        }
                    }
                    iArr[i] = b4;
                    oia.q().edit().putInt("keep_media_type_" + i, b4).apply();
                    x06 x06Var = a16Var.i0;
                    if (x06Var != null) {
                        x06Var.a(b4);
                        break;
                    }
                } else {
                    x06 x06Var2 = a16Var.i0;
                    if (x06Var2 != null) {
                        x06Var2.a(b4);
                        break;
                    }
                }
                break;
            case 4:
                x68 x68Var = (x68) obj;
                e68 e68Var = x68Var.H1;
                x68Var.W0 = b4;
                if (b4 == 1) {
                    x68Var.m0 = x68Var.k0;
                } else if (b4 == 4) {
                    x68Var.m0 = x68Var.l0;
                } else if (b4 == 2) {
                    x68Var.m0 = x68Var.i0;
                } else if (b4 == 3) {
                    x68Var.m0 = x68Var.j0;
                } else {
                    x68Var.m0 = x68Var.h0;
                }
                m2a m2aVar = (m2a) view.getTag();
                PhotoViewer.q0().U1(null, x68Var, null);
                if (b4 == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(x68Var.n1);
                    PhotoViewer.q0().k1(arrayList, 0, e68Var);
                    break;
                } else if (b4 == 2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(x68Var.p1);
                    PhotoViewer.q0().k1(arrayList2, 0, e68Var);
                    break;
                } else if (b4 == 3) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(x68Var.q1);
                    PhotoViewer.q0().k1(arrayList3, 0, e68Var);
                    break;
                } else if (b4 == 0) {
                    PhotoViewer q0 = PhotoViewer.q0();
                    ArrayList arrayList4 = x68Var.m1;
                    q0.k1(arrayList4, arrayList4.indexOf(m2aVar), e68Var);
                    break;
                } else {
                    PhotoViewer q02 = PhotoViewer.q0();
                    ArrayList arrayList5 = x68Var.o1;
                    q02.k1(arrayList5, arrayList5.indexOf(m2aVar), e68Var);
                    break;
                }
            case 5:
                qr8 qr8Var = ((or8) obj).b;
                if (qr8Var.r && (yjfVar = qr8Var.f) != null) {
                    yjfVar.a(Integer.valueOf(b4));
                    break;
                }
                break;
            case 6:
                final b82 b82Var = (b82) ((tm9) obj).a.b;
                wue wueVar = b82Var.c;
                om9 om9Var = b82Var.N;
                hm0 V2 = om9Var.V2();
                byte b5 = 7;
                if (b4 != 1) {
                    if (b4 != 2) {
                        if (b4 != 4) {
                            if (b4 != 7) {
                                if (b4 == 9) {
                                    om9Var.y3();
                                    break;
                                }
                            } else {
                                if (V2 != null) {
                                    wjc wjcVar = V2.b;
                                    if (wjcVar instanceof flc) {
                                        flcVar = (flc) wjcVar;
                                    }
                                }
                                Context context = b82Var.getContext();
                                if (flcVar != null && !TextUtils.isEmpty(flcVar.source)) {
                                    str = flcVar.source;
                                }
                                b82.o0(context, str, new mw1(b82Var, flcVar, b5), wueVar);
                                break;
                            }
                        } else {
                            tp9 tp9Var = om9Var.t4;
                            if (tp9Var == null && (W2 = om9Var.W2()) != null && W2.getModel() != null) {
                                View findFocus = om9Var.findFocus();
                                if ((findFocus instanceof gk9) && (q = W2.q((gk9) findFocus)) != null) {
                                    kmcVar = q.b;
                                }
                                if (kmcVar != null) {
                                    om9Var.k2(W2);
                                    if (W2.L.add(kmcVar)) {
                                        W2.w.invalidate();
                                        W2.v();
                                    }
                                    tp9Var = W2;
                                }
                            }
                            if (tp9Var != null && tp9Var.getModel() != null && !tp9Var.L.isEmpty()) {
                                om9Var.Q4(tp9Var);
                                break;
                            } else {
                                om9Var.W1(cq9.t(2, 2));
                                break;
                            }
                        }
                    } else {
                        wx5 wx5Var = b82Var.W;
                        if (wx5Var != null) {
                            wx5Var.v();
                        }
                        final wx5 I = wx5.I(b82Var, wueVar, view);
                        I.h0 = true;
                        I.i(V2 == null || !V2.b(), R.drawable.field_carret_empty, null, rf6.M0(2131753952, null), new o72(b82Var, V2, r12 ? (byte) 1 : (byte) 0));
                        I.i((V2 == null || !V2.b() || V2.a() || V2.c()) ? false : true, R.drawable.iv_list, null, rf6.M0(2131753959, null), new o72(b82Var, V2, b3));
                        I.i(V2 != null && V2.b() && !V2.a() && V2.c(), R.drawable.iv_ordered_list, null, rf6.M0(2131753956, null), new o72(b82Var, V2, (byte) 3));
                        I.i(V2 != null && V2.b() && V2.a() && !V2.c(), R.drawable.iv_todo, null, rf6.M0(2131753954, null), new o72(b82Var, V2, b2));
                        I.i(V2 != null && (V2.b instanceof mkc), R.drawable.iv_details, null, rf6.M0(2131753940, null), new v72(om9Var, r12 ? (byte) 1 : (byte) 0));
                        boolean q2 = om9Var.q2();
                        boolean t2 = om9Var.t2();
                        if (q2 || t2) {
                            I.k();
                            if (q2) {
                                String M0 = rf6.M0(2131753966, null);
                                final boolean z4 = z2 ? 1 : 0;
                                I.b(R.drawable.iv_list_tab, M0, new Runnable() { // from class: w72
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b6 = z4;
                                        wx5 wx5Var2 = I;
                                        b82 b82Var2 = b82Var;
                                        switch (b6) {
                                            case 0:
                                                b82Var2.N.w3(false);
                                                wx5Var2.v();
                                                break;
                                            default:
                                                b82Var2.N.w3(true);
                                                wx5Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            if (t2) {
                                String M02 = rf6.M0(2131753951, null);
                                final byte b6 = r12 ? (byte) 1 : (byte) 0;
                                I.b(R.drawable.iv_list_untab, M02, new Runnable() { // from class: w72
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b62 = b6;
                                        wx5 wx5Var2 = I;
                                        b82 b82Var2 = b82Var;
                                        switch (b62) {
                                            case 0:
                                                b82Var2.N.w3(false);
                                                wx5Var2.v();
                                                break;
                                            default:
                                                b82Var2.N.w3(true);
                                                wx5Var2.v();
                                                break;
                                        }
                                    }
                                }, false);
                            }
                        }
                        I.l0 = true;
                        I.c0();
                        b82Var.W = I;
                        break;
                    }
                } else {
                    int i3 = b82Var.M;
                    wx5 wx5Var2 = b82Var.W;
                    if (wx5Var2 != null) {
                        wx5Var2.v();
                    }
                    wx5 J = wx5.J(b82Var, wueVar, view, true);
                    J.h0 = true;
                    wx5 M = J.M();
                    boolean z5 = (gg7.w1(i3).I4() || zhf.h(i3).p()) ? false : true;
                    M.b(R.drawable.ic_ab_back, rf6.M0(2131753710, null), new po1(J, r12 ? (byte) 1 : (byte) 0), false);
                    M.k();
                    b82Var.d0(M, V2, new wkc(), R.drawable.iv_h1, rf6.M0(2131753983, null), oia.S0 + 2, J);
                    b82Var.d0(M, V2, new xkc(), R.drawable.iv_h2, rf6.M0(2131753982, null), oia.S0 + 1, J);
                    b82Var.d0(M, V2, new ykc(), R.drawable.iv_h3, rf6.M0(2131753981, null), oia.S0, J);
                    b82Var.d0(M, V2, new zkc(), R.drawable.iv_h4, rf6.M0(2131753980, null), oia.S0 - 1, J);
                    b82Var.d0(M, V2, new alc(), R.drawable.iv_h5, rf6.M0(2131753979, null), oia.S0 - 2, J);
                    b82Var.d0(M, V2, new blc(), R.drawable.iv_h6, rf6.M0(2131753978, null), oia.S0 - 3, J);
                    boolean z6 = V2 != null && om9.H3(V2.b);
                    xk9 xk9Var = new xk9(b82Var.getContext(), R.drawable.iv_h1);
                    xk9Var.a(z5);
                    byte b7 = 5;
                    J.i(z6, 0, xk9Var, rf6.M0(2131753984, null), new y20(J, M, b7));
                    J.i(V2 != null && (V2.b instanceof ilc), R.drawable.iv_text, null, rf6.M0(2131753941, null), new o72(b82Var, V2, b7));
                    J.i(V2 != null && (V2.b instanceof dkc), R.drawable.iv_quote, null, rf6.M0(2131753949, null), new o72(b82Var, V2, (byte) 6));
                    boolean z7 = V2 != null && (V2.b instanceof mlc);
                    xk9 xk9Var2 = new xk9(b82Var.getContext(), R.drawable.iv_pullquote);
                    xk9Var2.a(z5);
                    J.i(z7, 0, xk9Var2, rf6.M0(2131753950, null), new o72(b82Var, V2, b5));
                    J.i(V2 != null && (V2.b instanceof llc), R.drawable.iv_code, null, rf6.M0(2131754008, null), new o72(b82Var, V2, (byte) 8));
                    boolean z8 = V2 != null && (V2.b instanceof tkc);
                    xk9 xk9Var3 = new xk9(b82Var.getContext(), R.drawable.iv_footer);
                    xk9Var3.a(z5);
                    J.i(z8, 0, xk9Var3, rf6.M0(2131753985, null), new o72(b82Var, V2, (byte) 9));
                    J.c0();
                    b82Var.W = J;
                    break;
                }
                break;
            default:
                final tla tlaVar = (tla) obj;
                rja rjaVar = tlaVar.N;
                gla glaVar = tlaVar.K;
                wue wueVar2 = tlaVar.u1;
                long j = tlaVar.c1;
                SparseArray[] sparseArrayArr = tlaVar.S0;
                e eVar = tlaVar.k1;
                if (b4 == 101) {
                    byte b8 = 13;
                    if (!tla.n0(tlaVar.getSelectedTab()) && tlaVar.getSelectedTab() != 13) {
                        if (tlaVar.getSelectedTab() == 11) {
                            ArrayList arrayList6 = eVar.getMessagesController().J1().j;
                            final ArrayList arrayList7 = new ArrayList();
                            for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                                long j2 = ((ox9) arrayList6.get(i4)).a;
                                if (glaVar.x.contains(Long.valueOf(j2))) {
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
                                    iqb O02 = eVar.getMessagesController().O0(Long.valueOf(-longValue));
                                    z = z9;
                                    if (O02 != null) {
                                        str = O02.title;
                                        z = z9;
                                    }
                                } else if (longValue >= 0) {
                                    s8d b22 = eVar.getMessagesController().b2(l);
                                    z = z9;
                                    if (b22 != null) {
                                        if (iif.u(b22)) {
                                            str = rf6.M0(2131754205, null);
                                            z = z9;
                                        } else {
                                            str = iif.r(b22);
                                            z = z9;
                                        }
                                    }
                                }
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar2, tlaVar.getContext());
                            String a0 = arrayList7.size() == 1 ? rf6.a0(null, null, z ? 2131752004 : 2131752000, str) : rf6.G(arrayList7.size(), "ClearHistoryTitleMultiple", new Object[0]);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = a0;
                            bfVar.X = arrayList7.size() == 1 ? rf6.a0(null, null, z ? 2131752005 : 2131752006, str) : rf6.G(arrayList7.size(), "ClearHistoryMessageMultiple", new Object[0]);
                            String M03 = rf6.M0(2131745852, null);
                            final byte b9 = r12 ? (byte) 1 : (byte) 0;
                            alertDialog$Builder.j(M03, new te() { // from class: ija
                                @Override // te
                                public final void q(bf bfVar2, int i5) {
                                    byte b10 = b9;
                                    ArrayList arrayList8 = arrayList7;
                                    tla tlaVar2 = tlaVar;
                                    switch (b10) {
                                        case 0:
                                            e eVar2 = tlaVar2.k1;
                                            eVar2.getMessagesController().S1().r(arrayList8, tlaVar2.c1);
                                            j41.b0(eVar2).Q(R.raw.ic_delete, 36, rf6.G(arrayList8.size(), "StoriesDeleted", new Object[0])).j();
                                            tlaVar2.E(false);
                                            break;
                                        default:
                                            for (int i6 = 0; i6 < arrayList8.size(); i6++) {
                                                tlaVar2.k1.getMessagesController().h0(((Long) arrayList8.get(i6)).longValue(), 0, null);
                                            }
                                            tlaVar2.E(true);
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                            eVar.showDialog(bfVar);
                            TextView textView = (TextView) bfVar.d(-1);
                            if (textView != null) {
                                bwe.X(textView, ave.k7, null);
                                break;
                            }
                        } else {
                            if (nth.B(j)) {
                                encryptedChat = eVar.getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L)));
                                s8dVar = null;
                                O0 = null;
                            } else if (nth.D(j)) {
                                s8dVar = eVar.getMessagesController().b2(Long.valueOf(j));
                                O0 = null;
                                encryptedChat = null;
                            } else {
                                O0 = eVar.getMessagesController().O0(Long.valueOf(-j));
                                s8dVar = null;
                                encryptedChat = null;
                            }
                            sk.y(eVar, s8dVar, O0, encryptedChat, null, tlaVar.V0, null, tlaVar.S0, null, 0, 0, null, new xia(tlaVar, (byte) 14), null, tlaVar.u1);
                            break;
                        }
                    } else if (sparseArrayArr[0] != null) {
                        if (tlaVar.p0() && rjaVar != null && rjaVar.getCurrentList() != null) {
                            f8b currentList = rjaVar.getCurrentList();
                            ArrayList arrayList8 = new ArrayList();
                            for (int i5 = 0; i5 < sparseArrayArr[0].size(); i5++) {
                                e0d e0dVar = ((z77) sparseArrayArr[0].valueAt(i5)).l;
                                if (e0dVar != null) {
                                    arrayList8.add(e0dVar.media);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, wueVar2, tlaVar.getContext());
                                String M04 = rf6.M0(arrayList8.size() > 1 ? 2131751483 : 2131751487, null);
                                bf bfVar2 = alertDialog$Builder2.a;
                                bfVar2.V = M04;
                                bfVar2.X = rf6.G(arrayList8.size(), "DeleteBotPreviewsSubtitle", new Object[0]);
                                alertDialog$Builder2.j(rf6.M0(2131751521, null), new da8(tlaVar, currentList, arrayList8, b8));
                                alertDialog$Builder2.g(rf6.M0(2131752532, null), new qba((byte) 8));
                                bfVar2.show();
                                bfVar2.i();
                                break;
                            }
                        } else {
                            final ArrayList arrayList9 = new ArrayList();
                            for (int i6 = 0; i6 < sparseArrayArr[0].size(); i6++) {
                                e0d e0dVar2 = ((z77) sparseArrayArr[0].valueAt(i6)).l;
                                if (e0dVar2 != null) {
                                    arrayList9.add(e0dVar2);
                                }
                            }
                            if (!arrayList9.isEmpty()) {
                                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, wueVar2, tlaVar.getContext());
                                String M05 = rf6.M0(arrayList9.size() > 1 ? 2131751412 : 2131751410, null);
                                bf bfVar3 = alertDialog$Builder3.a;
                                bfVar3.V = M05;
                                bfVar3.X = rf6.G(arrayList9.size(), "DeleteStoriesSubtitle", new Object[0]);
                                String M06 = rf6.M0(2131751521, null);
                                final boolean z10 = z3 ? 1 : 0;
                                alertDialog$Builder3.j(M06, new te() { // from class: ija
                                    @Override // te
                                    public final void q(bf bfVar22, int i52) {
                                        byte b10 = z10;
                                        ArrayList arrayList82 = arrayList9;
                                        tla tlaVar2 = tlaVar;
                                        switch (b10) {
                                            case 0:
                                                e eVar2 = tlaVar2.k1;
                                                eVar2.getMessagesController().S1().r(arrayList82, tlaVar2.c1);
                                                j41.b0(eVar2).Q(R.raw.ic_delete, 36, rf6.G(arrayList82.size(), "StoriesDeleted", new Object[0])).j();
                                                tlaVar2.E(false);
                                                break;
                                            default:
                                                for (int i62 = 0; i62 < arrayList82.size(); i62++) {
                                                    tlaVar2.k1.getMessagesController().h0(((Long) arrayList82.get(i62)).longValue(), 0, null);
                                                }
                                                tlaVar2.E(true);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder3.g(rf6.M0(2131752532, null), new qba((byte) 9));
                                bfVar3.show();
                                bfVar3.i();
                                break;
                            }
                        }
                    }
                } else if (b4 == 100) {
                    if (tlaVar.X0 != null) {
                        gg7 messagesController = eVar.getMessagesController();
                        t8d t8dVar = tlaVar.X0;
                        messagesController.getClass();
                        if (gg7.S2(t8dVar)) {
                            wj5 wj5Var = tlaVar.t1;
                            if (wj5Var != null) {
                                wj5Var.v(rf6.M0(2131750452, null));
                                tlaVar.t1.A(view, true);
                                break;
                            }
                        }
                    }
                    if (tlaVar.W0 != null) {
                        iqb O03 = eVar.getMessagesController().O0(Long.valueOf(tlaVar.W0.id));
                        if (eVar.getMessagesController().q2(O03)) {
                            wj5 wj5Var2 = tlaVar.t1;
                            if (wj5Var2 != null) {
                                wj5Var2.v((!gd2.T(O03) || O03.megagroup) ? rf6.M0(2131750453, null) : rf6.M0(2131750454, null));
                                tlaVar.t1.A(view, true);
                                break;
                            }
                        }
                    }
                    if (tlaVar.h0()) {
                        wj5 wj5Var3 = tlaVar.t1;
                        if (wj5Var3 != null) {
                            wj5Var3.v(rf6.M0(2131750455, "ForwardsRestrictedInfoBot"));
                            tlaVar.t1.A(view, true);
                            break;
                        }
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("onlySelect", true);
                        bundle.putBoolean("canSelectTopics", true);
                        bundle.putInt("dialogsType", 3);
                        jl3 jl3Var = new jl3(bundle);
                        jl3Var.H2 = new yia(tlaVar);
                        eVar.presentFragment(jl3Var);
                        break;
                    }
                } else if (b4 == 102) {
                    if (sparseArrayArr[1].size() + sparseArrayArr[0].size() == 1) {
                        z77 z77Var = (z77) sparseArrayArr[sparseArrayArr[0].size() == 1 ? (char) 0 : (char) 1].valueAt(0);
                        Bundle bundle2 = new Bundle();
                        long E0 = z77.E0(z77Var.k);
                        if (nth.B(E0)) {
                            bundle2.putInt("enc_id", (int) (E0 & 4294967295L));
                        } else if (nth.D(E0)) {
                            bundle2.putLong("user_id", E0);
                        } else {
                            iqb O04 = eVar.getMessagesController().O0(Long.valueOf(-E0));
                            if (O04 != null && O04.migrated_to != null) {
                                bundle2.putLong("migrated_to", E0);
                                E0 = -O04.migrated_to.channel_id;
                            }
                            bundle2.putLong("chat_id", -E0);
                        }
                        bundle2.putInt("message_id", z77Var.j1());
                        bundle2.putBoolean("need_remove_previous_same_chat_activity", false);
                        wu1 wu1Var = new wu1(bundle2);
                        wu1Var.k8 = z77Var.j1();
                        long j3 = tlaVar.d;
                        if (j3 != 0) {
                            xq4.a(wu1Var, vi7.a(E0, j3));
                            bundle2.putInt("message_id", z77Var.j1());
                        }
                        eVar.presentFragment(wu1Var, false);
                        break;
                    }
                } else if (b4 == 103 || b4 == 104) {
                    if (tlaVar.getClosestTab() != 8) {
                        px9 J1 = eVar.getMessagesController().J1();
                        ArrayList arrayList10 = J1.j;
                        ArrayList arrayList11 = new ArrayList();
                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                            long j4 = ((ox9) arrayList10.get(i7)).a;
                            if (glaVar.x.contains(Long.valueOf(j4))) {
                                arrayList11.add(Long.valueOf(j4));
                            }
                        }
                        if (J1.m(arrayList11, b4 == 103, true)) {
                            int i8 = 0;
                            while (true) {
                                wka[] wkaVarArr = tlaVar.b0;
                                if (i8 < wkaVarArr.length) {
                                    wka wkaVar = wkaVarArr[i8];
                                    if (wkaVar.y == 11) {
                                        wkaVar.s.g1(0, 0);
                                    } else {
                                        i8++;
                                    }
                                }
                            }
                        } else {
                            eVar.showDialog(new z76(33, eVar.getCurrentAccount(), null, tlaVar.getContext(), eVar));
                        }
                        tlaVar.E(true);
                        break;
                    } else {
                        lka lkaVar = tlaVar.S;
                        if (lkaVar != null && lkaVar.s != null) {
                            ArrayList arrayList12 = new ArrayList();
                            for (int i9 = 0; i9 < sparseArrayArr[0].size(); i9++) {
                                arrayList12.add(Integer.valueOf(((z77) sparseArrayArr[0].valueAt(i9)).j1()));
                            }
                            tlaVar.h1(arrayList12, b4 == 103);
                            tlaVar.E(false);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
