// default package

import android.content.Context;
import android.os.SystemClock;
import java.io.File;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class it0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ it0(bf bfVar, Context context, int i, long j, fod fodVar, File[] fileArr, ave aveVar, dv0 dv0Var, p pVar) {
        this.d = bfVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = fodVar;
        this.h = fileArr;
        this.n = aveVar;
        this.r = dv0Var;
        this.s = pVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0054  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String h;
        b85 b85Var;
        kxc kxcVar;
        byte b = this.a;
        Object obj = this.s;
        Object obj2 = this.r;
        Object obj3 = this.h;
        Object obj4 = this.n;
        Object obj5 = this.e;
        TLObject tLObject = this.f;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                ((bf) obj6).dismiss();
                new pt0((Context) obj5, this.c, this.b, (fod) tLObject, ((File[]) obj3)[0], null, (ave) obj4, (dv0) obj2, (p) obj).show();
                break;
            case 1:
                e85 e85Var = (e85) obj6;
                kvd kvdVar = (kvd) obj5;
                x1d x1dVar = (x1d) tLObject;
                z55 z55Var = (z55) obj3;
                String str = (String) obj4;
                byte[] bArr = (byte[]) obj2;
                de2 de2Var = (de2) obj;
                e85Var.getClass();
                try {
                } catch (Exception e) {
                    e = e;
                }
                try {
                    JSONObject f = e85.f(z55Var, kvdVar.session, str, bArr, x1dVar.body, e85Var.f.getCurrentTime());
                    z55Var = z55Var;
                    h = null;
                    b85Var = new b85(kvdVar, x1dVar, f, str, bArr);
                } catch (Exception e2) {
                    e = e2;
                    z55Var = z55Var;
                    h = e85.h("decode request", e);
                    b85Var = null;
                    pm.h3(new mg(e85Var, b85Var, de2Var, h, this.b, this.c, z55Var, (byte) 1));
                    return;
                }
                pm.h3(new mg(e85Var, b85Var, de2Var, h, this.b, this.c, z55Var, (byte) 1));
            case 2:
                l5 l5Var = (l5) obj3;
                lx5 lx5Var = (lx5) obj4;
                Context context = (Context) obj5;
                e eVar = (e) obj2;
                ylc ylcVar = (ylc) obj;
                try {
                    ((bf) obj6).dismiss();
                } catch (Exception e3) {
                    xc4.g(e3, true);
                }
                if (tLObject != null) {
                    nsd nsdVar = (nsd) tLObject;
                    if (nsdVar.peers.size() != 1) {
                        mx5.B1 = nsdVar.peers;
                        long j = this.b;
                        mx5.D1 = j;
                        mx5.C1 = SystemClock.elapsedRealtime();
                        int i = l5Var.a;
                        mx5.E1 = i;
                        rd7.w1(i).h4(nsdVar.chats, false);
                        rd7.w1(l5Var.a).o4(nsdVar.users, false);
                        mx5.B0(context, j, nsdVar.peers, eVar, this.c, ylcVar, lx5Var);
                        break;
                    } else {
                        lx5Var.a(rd7.w1(l5Var.a).n1(n57.G1(nsdVar.peers.get(0))), false, false, false);
                        break;
                    }
                }
                break;
            default:
                Context context2 = (Context) obj5;
                ave aveVar = (ave) obj4;
                d41 d41Var = (d41) obj3;
                Boolean bool = (Boolean) obj2;
                kw7 kw7Var = (kw7) obj;
                ((xjf) obj6).a(Boolean.FALSE);
                boolean z = tLObject instanceof csd;
                int i2 = this.c;
                if (z) {
                    csd csdVar = (csd) tLObject;
                    rd7.w1(i2).o4(csdVar.users, false);
                    rd7.w1(i2).h4(csdVar.chats, false);
                    cwc cwcVar = csdVar.gift;
                    if (cwcVar instanceof kxc) {
                        kxcVar = (kxc) cwcVar;
                        if (kxcVar == null) {
                            nva.v(i2, false).b0(kxcVar);
                            zd9.u0(i2, kxcVar);
                            if (!ww7.p(kxcVar)) {
                                ww7.u(context2, aveVar, md6.M0(ww7.f(bool, 2131749512, 2131749511, 2131749511), null), bool);
                                break;
                            } else {
                                long j2 = vci.c(kxcVar, xk.b).b;
                                if (j2 > 0) {
                                    long j3 = this.b;
                                    if (j2 != j3) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context2);
                                        String M0 = md6.M0(2131749477, null);
                                        bf bfVar = alertDialog$Builder.a;
                                        bfVar.V = M0;
                                        bfVar.X = pm.X2(md6.a0(null, null, 2131749478, ww7.j(kxcVar), ww7.k(j3), ww7.k(j2)));
                                        alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                        alertDialog$Builder.j(md6.a0(null, null, 2131749479, ww7.k(j2)), new fi6(kw7Var, kxcVar, (byte) 15));
                                        alertDialog$Builder.o();
                                        break;
                                    }
                                }
                                ww7.w(context2, i2, aveVar, d41Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                                break;
                            }
                        } else {
                            ww7.w(context2, i2, aveVar, d41Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                            break;
                        }
                    }
                }
                kxcVar = null;
                if (kxcVar == null) {
                }
        }
    }

    public /* synthetic */ it0(bf bfVar, TLObject tLObject, l5 l5Var, lx5 lx5Var, long j, Context context, e eVar, int i, ylc ylcVar) {
        this.d = bfVar;
        this.f = tLObject;
        this.h = l5Var;
        this.n = lx5Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = ylcVar;
    }

    public /* synthetic */ it0(e85 e85Var, kvd kvdVar, x1d x1dVar, z55 z55Var, String str, byte[] bArr, de2 de2Var, long j, int i) {
        this.d = e85Var;
        this.e = kvdVar;
        this.f = x1dVar;
        this.h = z55Var;
        this.n = str;
        this.r = bArr;
        this.s = de2Var;
        this.b = j;
        this.c = i;
    }

    public /* synthetic */ it0(xjf xjfVar, TLObject tLObject, int i, Context context, ave aveVar, d41 d41Var, Boolean bool, long j, kw7 kw7Var) {
        this.d = xjfVar;
        this.f = tLObject;
        this.c = i;
        this.e = context;
        this.n = aveVar;
        this.h = d41Var;
        this.r = bool;
        this.b = j;
        this.s = kw7Var;
    }
}
