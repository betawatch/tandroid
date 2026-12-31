// default package

import android.content.Context;
import android.os.SystemClock;
import java.io.File;
import org.json.JSONObject;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class lt0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ lt0(bf bfVar, Context context, int i, long j, aod aodVar, File[] fileArr, wue wueVar, hv0 hv0Var, p pVar) {
        this.d = bfVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = aodVar;
        this.h = fileArr;
        this.n = wueVar;
        this.r = hv0Var;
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
        x95 x95Var;
        nxc nxcVar;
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
                new st0((Context) obj5, this.c, this.b, (aod) tLObject, ((File[]) obj3)[0], null, (wue) obj4, (hv0) obj2, (p) obj).show();
                break;
            case 1:
                aa5 aa5Var = (aa5) obj6;
                fvd fvdVar = (fvd) obj5;
                t1d t1dVar = (t1d) tLObject;
                v75 v75Var = (v75) obj3;
                String str = (String) obj4;
                byte[] bArr = (byte[]) obj2;
                ye2 ye2Var = (ye2) obj;
                aa5Var.getClass();
                try {
                } catch (Exception e) {
                    e = e;
                }
                try {
                    JSONObject f = aa5.f(v75Var, fvdVar.session, str, bArr, t1dVar.body, aa5Var.f.getCurrentTime());
                    v75Var = v75Var;
                    h = null;
                    x95Var = new x95(fvdVar, t1dVar, f, str, bArr);
                } catch (Exception e2) {
                    e = e2;
                    v75Var = v75Var;
                    h = aa5.h("decode request", e);
                    x95Var = null;
                    pm.h3(new jg(aa5Var, x95Var, ye2Var, h, this.b, this.c, v75Var, (byte) 1));
                    return;
                }
                pm.h3(new jg(aa5Var, x95Var, ye2Var, h, this.b, this.c, v75Var, (byte) 1));
            case 2:
                l5 l5Var = (l5) obj3;
                nz5 nz5Var = (nz5) obj4;
                Context context = (Context) obj5;
                e eVar = (e) obj2;
                bnc bncVar = (bnc) obj;
                try {
                    ((bf) obj6).dismiss();
                } catch (Exception e3) {
                    qe4.g(e3, true);
                }
                if (tLObject != null) {
                    hsd hsdVar = (hsd) tLObject;
                    if (hsdVar.peers.size() != 1) {
                        oz5.B1 = hsdVar.peers;
                        long j = this.b;
                        oz5.D1 = j;
                        oz5.C1 = SystemClock.elapsedRealtime();
                        int i = l5Var.a;
                        oz5.E1 = i;
                        gg7.w1(i).h4(hsdVar.chats, false);
                        gg7.w1(l5Var.a).o4(hsdVar.users, false);
                        oz5.A0(context, j, hsdVar.peers, eVar, this.c, bncVar, nz5Var);
                        break;
                    } else {
                        nz5Var.a(gg7.w1(l5Var.a).n1(z77.G1(hsdVar.peers.get(0))), false, false, false);
                        break;
                    }
                }
                break;
            default:
                Context context2 = (Context) obj5;
                wue wueVar = (wue) obj4;
                j41 j41Var = (j41) obj3;
                Boolean bool = (Boolean) obj2;
                cz7 cz7Var = (cz7) obj;
                ((yjf) obj6).a(Boolean.FALSE);
                boolean z = tLObject instanceof xrd;
                int i2 = this.c;
                if (z) {
                    xrd xrdVar = (xrd) tLObject;
                    gg7.w1(i2).o4(xrdVar.users, false);
                    gg7.w1(i2).h4(xrdVar.chats, false);
                    fwc fwcVar = xrdVar.gift;
                    if (fwcVar instanceof nxc) {
                        nxcVar = (nxc) fwcVar;
                        if (nxcVar == null) {
                            l0b.v(i2, false).b0(nxcVar);
                            uh9.t0(i2, nxcVar);
                            if (!mz7.p(nxcVar)) {
                                mz7.u(context2, wueVar, rf6.M0(mz7.f(bool, 2131749512, 2131749511, 2131749511), null), bool);
                                break;
                            } else {
                                long j2 = roe.c(nxcVar, xk.b).b;
                                if (j2 > 0) {
                                    long j3 = this.b;
                                    if (j2 != j3) {
                                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context2);
                                        String M0 = rf6.M0(2131749477, null);
                                        bf bfVar = alertDialog$Builder.a;
                                        bfVar.V = M0;
                                        bfVar.X = pm.X2(rf6.a0(null, null, 2131749478, mz7.j(nxcVar), mz7.k(j3), mz7.k(j2)));
                                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                        alertDialog$Builder.j(rf6.a0(null, null, 2131749479, mz7.k(j2)), new jk6(cz7Var, nxcVar, (byte) 15));
                                        alertDialog$Builder.o();
                                        break;
                                    }
                                }
                                mz7.w(context2, i2, wueVar, j41Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                                break;
                            }
                        } else {
                            mz7.w(context2, i2, wueVar, j41Var, "STARGIFT_ONCHAIN_PRICE_CHANGED", bool);
                            break;
                        }
                    }
                }
                nxcVar = null;
                if (nxcVar == null) {
                }
        }
    }

    public /* synthetic */ lt0(bf bfVar, TLObject tLObject, l5 l5Var, nz5 nz5Var, long j, Context context, e eVar, int i, bnc bncVar) {
        this.d = bfVar;
        this.f = tLObject;
        this.h = l5Var;
        this.n = nz5Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = bncVar;
    }

    public /* synthetic */ lt0(aa5 aa5Var, fvd fvdVar, t1d t1dVar, v75 v75Var, String str, byte[] bArr, ye2 ye2Var, long j, int i) {
        this.d = aa5Var;
        this.e = fvdVar;
        this.f = t1dVar;
        this.h = v75Var;
        this.n = str;
        this.r = bArr;
        this.s = ye2Var;
        this.b = j;
        this.c = i;
    }

    public /* synthetic */ lt0(yjf yjfVar, TLObject tLObject, int i, Context context, wue wueVar, j41 j41Var, Boolean bool, long j, cz7 cz7Var) {
        this.d = yjfVar;
        this.f = tLObject;
        this.c = i;
        this.e = context;
        this.n = wueVar;
        this.h = j41Var;
        this.r = bool;
        this.b = j;
        this.s = cz7Var;
    }
}
