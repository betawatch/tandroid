// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp3 implements nbf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fp3(ip3 ip3Var, boolean[] zArr, long j, gp3 gp3Var) {
        this.c = ip3Var;
        this.d = zArr;
        this.b = j;
        this.e = gp3Var;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        byte b = this.a;
        byte b2 = 2;
        long j = this.b;
        Object obj3 = this.e;
        Object obj4 = this.c;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj5;
                gp3 gp3Var = (gp3) obj3;
                sdd sddVar = (sdd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((ip3) obj4).b = -1;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (sddVar != null && (tL_textWithEntities = sddVar.result_text) != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        nm.i3(new ah3(gp3Var, sddVar, (byte) 14), Math.max(0L, 900 - (System.currentTimeMillis() - j)));
                        break;
                    } else {
                        gp3Var.d(tL_error, null);
                        break;
                    }
                }
                break;
            case 1:
                zz6 zz6Var = (zz6) obj4;
                h4c h4cVar = (h4c) obj5;
                h4c h4cVar2 = (h4c) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    ug4.d("aicompose.setChatStyle failed: " + tL_error2.text);
                    zz6Var.l();
                    if (zz6.k((h4c) zz6Var.u1.f(j), h4cVar)) {
                        zz6Var.H1(j, h4cVar2);
                        break;
                    }
                }
                break;
            case 2:
                v4b v4bVar = (v4b) obj4;
                ze zeVar = (ze) obj5;
                a45 a45Var = (a45) obj3;
                lid lidVar = (lid) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (lidVar != null) {
                    pz5 pz5Var = new pz5(v4bVar, new boolean[1], zeVar, a45Var, this.b, lidVar);
                    o1b o1bVar = new o1b(new Runnable[]{c.F(v4bVar.a).l(lidVar, new fh7(o1bVar, pz5Var, (byte) 13))}, pz5Var, b2);
                    nm.i3(o1bVar, 5000L);
                    break;
                } else {
                    zeVar.dismiss();
                    new v41(a45Var.c, v4bVar.K0).g0(tL_error3, false);
                    break;
                }
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                sh7 sh7Var = (sh7) obj4;
                f2g f2gVar = (f2g) obj3;
                hdd hddVar = (hdd) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    nm.r(sh7Var);
                    if (hddVar == null) {
                        String str = tL_error4 != null ? tL_error4.text : "";
                        if ("WIDGET_RESPONSE_TIMEOUT".equals(str)) {
                            b2 = 1;
                        } else if (str == null || !str.startsWith("FLOOD_WAIT")) {
                            b2 = 3;
                        }
                        f2gVar.b(b2, null, j);
                        break;
                    } else {
                        f2gVar.b(0, z1g.C(hddVar.result), j);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ fp3(zz6 zz6Var, long j, h4c h4cVar, h4c h4cVar2) {
        this.c = zz6Var;
        this.b = j;
        this.d = h4cVar;
        this.e = h4cVar2;
    }

    public /* synthetic */ fp3(v4b v4bVar, ze zeVar, a45 a45Var, long j) {
        this.c = v4bVar;
        this.d = zeVar;
        this.e = a45Var;
        this.b = j;
    }

    public /* synthetic */ fp3(boolean[] zArr, sh7 sh7Var, f2g f2gVar, long j) {
        this.d = zArr;
        this.c = sh7Var;
        this.e = f2gVar;
        this.b = j;
    }
}
