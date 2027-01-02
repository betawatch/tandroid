// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mp0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mp0(op0 op0Var, dpc dpcVar, long j, e eVar) {
        this.a = (byte) 0;
        this.c = op0Var;
        this.d = dpcVar;
        this.b = j;
        this.e = eVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        hp0 hp0Var;
        String str;
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                op0 op0Var = (op0) obj3;
                dpc dpcVar = (dpc) obj2;
                e eVar = (e) obj;
                ArrayList arrayList = op0Var.Y1;
                ArrayList arrayList2 = op0Var.W1;
                jlb jlbVar = op0Var.V1;
                ArrayList arrayList3 = op0Var.X1;
                ArrayList arrayList4 = op0Var.Z1;
                p8 p8Var = op0Var.k2;
                if (!p8Var.a.U) {
                    if (!op0Var.Z0()) {
                        int i = op0Var.b2;
                        int i2 = dp0.w;
                        if (i != 3) {
                            byte b2 = 4;
                            byte b3 = 2;
                            if (op0Var.c2 != 1) {
                                ArrayList c = cp0.c(op0Var.V0(), arrayList4);
                                int i3 = 0;
                                while (i3 < c.size()) {
                                    zoc zocVar = (zoc) c.get(i3);
                                    if (zocVar.months == op0Var.f2) {
                                        if (cp0.j()) {
                                            List list = op0Var.S1;
                                            Context context = op0Var.getContext();
                                            ave aveVar = op0Var.K0;
                                            hp0 hp0Var2 = new hp0(op0Var, (byte) 3);
                                            if (zocVar.store_product == null) {
                                                ArrayList arrayList5 = new ArrayList();
                                                int size = arrayList4.size();
                                                int i4 = 0;
                                                while (i4 < size) {
                                                    Object obj4 = arrayList4.get(i4);
                                                    i4++;
                                                    zoc zocVar2 = (zoc) obj4;
                                                    if (zocVar2.months == zocVar.months && zocVar2.store_product != null && list.contains(Integer.valueOf(zocVar2.users))) {
                                                        arrayList5.add(zocVar2);
                                                    }
                                                }
                                                zoc zocVar3 = (zoc) arrayList5.get(0);
                                                int size2 = arrayList5.size();
                                                int i5 = 0;
                                                while (i5 < size2) {
                                                    Object obj5 = arrayList5.get(i5);
                                                    i5++;
                                                    zoc zocVar4 = (zoc) obj5;
                                                    int i6 = zocVar.users;
                                                    int i7 = zocVar4.users;
                                                    if (i6 > i7 && i7 > zocVar3.users) {
                                                        zocVar3 = zocVar4;
                                                    }
                                                }
                                                String G = md6.G(zocVar3.months, "GiftMonths", new Object[0]);
                                                int i8 = zocVar.users;
                                                int i9 = zocVar3.users;
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
                                                String M0 = md6.M0(2131753257, "BoostingReduceQuantity");
                                                bf bfVar = alertDialog$Builder.a;
                                                bfVar.V = M0;
                                                bfVar.X = pm.X2(md6.G(i8, "BoostingReduceQuantityTextPlural", G, Integer.valueOf(i9)));
                                                alertDialog$Builder.j(md6.M0(2131745872, "Reduce"), new n(hp0Var2, zocVar3, (byte) 20));
                                                alertDialog$Builder.g(md6.M0(2131752532, "Cancel"), new d7a((byte) 7));
                                                alertDialog$Builder.o();
                                                break;
                                            }
                                        }
                                        int i10 = op0Var.d2;
                                        int i11 = x18.w;
                                        boolean z = i10 == 1;
                                        int n = cp0.n(op0Var.g2);
                                        p8Var.b(true);
                                        boolean z2 = op0Var.r2;
                                        boolean z3 = op0Var.q2;
                                        String str2 = op0Var.p2;
                                        hp0 hp0Var3 = new hp0(op0Var, b2);
                                        hp0 hp0Var4 = new hp0(op0Var, (byte) 5);
                                        boolean j = cp0.j();
                                        int i12 = yhf.w0;
                                        if (!j) {
                                            rd7 w1 = rd7.w1(i12);
                                            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(yhf.w0);
                                            whe wheVar = new whe();
                                            r0c r0cVar = new r0c();
                                            v5c v5cVar = new v5c();
                                            v5cVar.only_new_subscribers = z;
                                            v5cVar.winners_are_visible = z2;
                                            v5cVar.until_date = n;
                                            v5cVar.flags |= 6;
                                            if (z3) {
                                                v5cVar.prize_description = str2;
                                            }
                                            v5cVar.random_id = System.currentTimeMillis();
                                            v5cVar.additional_peers = new ArrayList<>();
                                            int size3 = arrayList2.size();
                                            int i13 = 0;
                                            while (i13 < size3) {
                                                Object obj6 = arrayList2.get(i13);
                                                i13++;
                                                TLObject tLObject = (TLObject) obj6;
                                                if (tLObject instanceof jlb) {
                                                    hp0Var = hp0Var3;
                                                    v5cVar.additional_peers.add(w1.n1(-((jlb) tLObject).id));
                                                } else {
                                                    hp0Var = hp0Var3;
                                                }
                                                hp0Var3 = hp0Var;
                                            }
                                            hp0 hp0Var5 = hp0Var3;
                                            v5cVar.boost_peer = w1.n1(-jlbVar.id);
                                            v5cVar.boost_peer = w1.n1(-jlbVar.id);
                                            v5cVar.currency = zocVar.currency;
                                            v5cVar.amount = zocVar.amount;
                                            int size4 = arrayList.size();
                                            int i14 = 0;
                                            while (i14 < size4) {
                                                Object obj7 = arrayList.get(i14);
                                                i14++;
                                                v5cVar.countries_iso2.add(((ujd) ((TLObject) obj7)).iso2);
                                            }
                                            r0cVar.purpose = v5cVar;
                                            r0cVar.option = zocVar;
                                            JSONObject u = xx0.u(eVar.getResourceProvider(), false);
                                            if (u != null) {
                                                vpb vpbVar = new vpb();
                                                wheVar.theme_params = vpbVar;
                                                vpbVar.data = u.toString();
                                            }
                                            wheVar.invoice = r0cVar;
                                            connectionsManager.sendRequest(wheVar, new wo0((Object) hp0Var4, (Object) w1, (Object) r0cVar, (Object) eVar, (Object) hp0Var5, (byte) 0));
                                            break;
                                        } else {
                                            rd7 w12 = rd7.w1(i12);
                                            ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(yhf.w0);
                                            v5c v5cVar2 = new v5c();
                                            v5cVar2.only_new_subscribers = z;
                                            v5cVar2.winners_are_visible = z2;
                                            v5cVar2.until_date = n;
                                            v5cVar2.flags |= 6;
                                            if (z3) {
                                                v5cVar2.prize_description = str2;
                                            }
                                            v5cVar2.random_id = System.currentTimeMillis();
                                            v5cVar2.additional_peers = new ArrayList<>();
                                            int size5 = arrayList2.size();
                                            int i15 = 0;
                                            while (i15 < size5) {
                                                Object obj8 = arrayList2.get(i15);
                                                i15++;
                                                TLObject tLObject2 = (TLObject) obj8;
                                                if (tLObject2 instanceof jlb) {
                                                    v5cVar2.additional_peers.add(w12.n1(-((jlb) tLObject2).id));
                                                }
                                            }
                                            v5cVar2.boost_peer = w12.n1(-jlbVar.id);
                                            int size6 = arrayList.size();
                                            int i16 = 0;
                                            while (i16 < size6) {
                                                Object obj9 = arrayList.get(i16);
                                                i16++;
                                                v5cVar2.countries_iso2.add(((ujd) ((TLObject) obj9)).iso2);
                                            }
                                            k5 k5Var = new k5();
                                            k5Var.b = "inapp";
                                            k5Var.a = zocVar.store_product;
                                            vj0.h().o(Arrays.asList(k5Var.a()), new vi((Object) v5cVar2, (Object) zocVar, (Object) connectionsManager2, (Object) hp0Var4, (Object) hp0Var3, (Object) eVar, (byte) 2));
                                            break;
                                        }
                                    } else {
                                        i3++;
                                        b2 = b2;
                                    }
                                }
                                break;
                            } else {
                                ArrayList c2 = cp0.c(arrayList3.size(), arrayList4);
                                int i17 = 0;
                                while (i17 < c2.size()) {
                                    zoc zocVar5 = (zoc) c2.get(i17);
                                    if (zocVar5.months == op0Var.f2 && arrayList3.size() > 0) {
                                        if (cp0.j()) {
                                            Context context2 = op0Var.getContext();
                                            ave aveVar2 = op0Var.K0;
                                            if (zocVar5.store_product == null) {
                                                ArrayList arrayList6 = new ArrayList();
                                                int size7 = arrayList4.size();
                                                int i18 = 0;
                                                while (i18 < size7) {
                                                    Object obj10 = arrayList4.get(i18);
                                                    i18++;
                                                    zoc zocVar6 = (zoc) obj10;
                                                    if (zocVar6.months == zocVar5.months && zocVar6.store_product != null) {
                                                        arrayList6.add(Integer.valueOf(zocVar6.users));
                                                    }
                                                }
                                                String join = TextUtils.join(", ", arrayList6);
                                                int i19 = zocVar5.users;
                                                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, aveVar2, context2);
                                                String M02 = md6.M0(2131753257, "BoostingReduceQuantity");
                                                bf bfVar2 = alertDialog$Builder2.a;
                                                bfVar2.V = M02;
                                                bfVar2.X = pm.X2(md6.G(i19, "BoostingReduceUsersTextPlural", join));
                                                alertDialog$Builder2.j(md6.M0(2131747363, "OK"), new d7a((byte) 7));
                                                alertDialog$Builder2.o();
                                                break;
                                            }
                                        }
                                        p8Var.b(true);
                                        cp0.m(arrayList3, zocVar5, op0Var.V1, null, eVar, new hp0(op0Var, (byte) 1), new hp0(op0Var, b3));
                                        break;
                                    } else {
                                        i17++;
                                        b3 = 2;
                                    }
                                }
                                break;
                            }
                        } else {
                            Activity X = pm.X(op0Var.getContext());
                            if (X == null) {
                                X = LaunchActivity.N1;
                            }
                            if (X != null && !X.isFinishing()) {
                                eyc X0 = op0Var.X0(op0Var.j2);
                                int V0 = op0Var.V0();
                                if (X0 != null) {
                                    p8Var.a.setLoading(true);
                                    int i20 = op0Var.d2;
                                    int i21 = x18.w;
                                    boolean z4 = i20 == 1;
                                    nva v = nva.v(op0Var.a, false);
                                    int n2 = cp0.n(op0Var.g2);
                                    boolean z5 = op0Var.r2;
                                    boolean z6 = op0Var.q2;
                                    String str3 = op0Var.p2;
                                    de2 de2Var = new de2(op0Var, X0, (byte) 4);
                                    int i22 = v.a;
                                    if (!rd7.w1(i22).n5()) {
                                        e R = LaunchActivity.R();
                                        if (R != null && R.getContext() != null) {
                                            nva.d0(R.getContext(), R.getResourceProvider());
                                            break;
                                        } else {
                                            nva.d0(X, null);
                                            break;
                                        }
                                    } else {
                                        y5c y5cVar = new y5c();
                                        y5cVar.only_new_subscribers = z4;
                                        y5cVar.winners_are_visible = z5;
                                        y5cVar.stars = X0.stars;
                                        rd7.w1(i22);
                                        y5cVar.boost_peer = rd7.o1(jlbVar);
                                        if (arrayList2 != null && !arrayList2.isEmpty()) {
                                            y5cVar.flags |= 2;
                                            int size8 = arrayList2.size();
                                            int i23 = 0;
                                            while (i23 < size8) {
                                                Object obj11 = arrayList2.get(i23);
                                                i23++;
                                                Activity activity = X;
                                                ArrayList<r2c> arrayList7 = y5cVar.additional_peers;
                                                rd7.w1(i22);
                                                arrayList7.add(rd7.r1((TLObject) obj11));
                                                X = activity;
                                            }
                                        }
                                        Activity activity2 = X;
                                        int size9 = arrayList.size();
                                        int i24 = 0;
                                        while (i24 < size9) {
                                            Object obj12 = arrayList.get(i24);
                                            i24++;
                                            y5cVar.countries_iso2.add(((ujd) ((TLObject) obj12)).iso2);
                                        }
                                        if (!y5cVar.countries_iso2.isEmpty()) {
                                            y5cVar.flags |= 4;
                                        }
                                        if (z6) {
                                            y5cVar.prize_description = str3;
                                        }
                                        u6a.B(i22);
                                        y5cVar.random_id = u6a.D();
                                        y5cVar.until_date = n2;
                                        y5cVar.currency = X0.currency;
                                        y5cVar.amount = X0.amount;
                                        y5cVar.users = V0;
                                        if (!i21.b() && vj0.h().j() && (str = X0.store_product) != null) {
                                            k5 k5Var2 = new k5();
                                            k5Var2.b = "inapp";
                                            k5Var2.a = str;
                                            vj0.h().o(Arrays.asList(k5Var2.a()), new zu((Object) v, (Object) de2Var, (Object) y5cVar, (Object) activity2, (byte) 24));
                                            break;
                                        } else {
                                            b1c b1cVar = new b1c();
                                            b1cVar.purpose = y5cVar;
                                            whe wheVar2 = new whe();
                                            JSONObject u2 = xx0.u(nva.F(), false);
                                            if (u2 != null) {
                                                vpb vpbVar2 = new vpb();
                                                wheVar2.theme_params = vpbVar2;
                                                vpbVar2.data = u2.toString();
                                            }
                                            wheVar2.invoice = b1cVar;
                                            ConnectionsManager.getInstance(i22).sendRequest(wheVar2, new k58((Object) v, (Object) de2Var, (Object) b1cVar, (byte) 22));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        fpc fpcVar = dpcVar instanceof fpc ? (fpc) dpcVar : null;
                        qw4 qw4Var = new qw4((Object) op0Var, (TLObject) dpcVar, (TLObject) fpcVar, this.b, fpcVar != null ? fpcVar.stars : 0L, (byte) 2);
                        e R2 = LaunchActivity.R();
                        if (R2 != null) {
                            AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, R2.getResourceProvider(), R2.getContext());
                            String M03 = md6.M0(2131753146, null);
                            bf bfVar3 = alertDialog$Builder3.a;
                            bfVar3.V = M03;
                            bfVar3.X = pm.X2(md6.M0(2131753147, null));
                            alertDialog$Builder3.j(md6.M0(2131744323, null), new tf0(qw4Var, (byte) 8));
                            alertDialog$Builder3.g(md6.M0(2131752532, null), new gn0((byte) 3));
                            alertDialog$Builder3.o();
                            break;
                        }
                    }
                }
                break;
            case 1:
                d13 d13Var = (d13) obj3;
                e61 e61Var = (e61) obj;
                AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, d13Var.K0, (Context) obj2);
                String M04 = md6.M0(2131748434, null);
                bf bfVar4 = alertDialog$Builder4.a;
                bfVar4.V = M04;
                bfVar4.X = md6.M0(2131748435, null);
                alertDialog$Builder4.j(md6.M0(2131745552, null), new tt0((Object) d13Var, (Object) e61Var, this.b, (byte) 2));
                alertDialog$Builder4.g(md6.M0(2131752532, null), null);
                alertDialog$Builder4.c(-1);
                alertDialog$Builder4.o();
                break;
            default:
                dk3 dk3Var = (dk3) obj3;
                dk3Var.finishPreviewFragment();
                pm.i3(new qa7((Object) dk3Var, obj2, obj, this.b, (byte) 7), 100L);
                break;
        }
    }

    public /* synthetic */ mp0(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }
}
