// default package

import android.text.TextUtils;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hm3 implements qjf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ hm3(ut6 ut6Var, long j, pxb pxbVar, pxb pxbVar2) {
        this.c = ut6Var;
        this.b = j;
        this.d = pxbVar;
        this.e = pxbVar2;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        h1d h1dVar;
        byte b = this.a;
        long j = this.b;
        Object obj3 = this.e;
        Object obj4 = this.c;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj5;
                im3 im3Var = (im3) obj3;
                dmd dmdVar = (dmd) obj;
                bvb bvbVar = (bvb) obj2;
                ((a29) obj4).c = -1;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (dmdVar != null && (h1dVar = dmdVar.result_text) != null && !TextUtils.isEmpty(h1dVar.text)) {
                        pm.i3(new fe3(im3Var, dmdVar, (byte) 14), Math.max(0L, 900 - (System.currentTimeMillis() - j)));
                        break;
                    } else {
                        im3Var.f(bvbVar, null);
                        break;
                    }
                }
                break;
            case 1:
                ut6 ut6Var = (ut6) obj4;
                pxb pxbVar = (pxb) obj5;
                pxb pxbVar2 = (pxb) obj3;
                bvb bvbVar2 = (bvb) obj2;
                if (bvbVar2 != null) {
                    xc4.d("aicompose.setChatStyle failed: " + bvbVar2.text);
                    ut6Var.l();
                    if (ut6.k((pxb) ut6Var.u1.f(j), pxbVar)) {
                        ut6Var.H1(j, pxbVar2);
                        break;
                    }
                }
                break;
            case 2:
                bta btaVar = (bta) obj4;
                bf bfVar = (bf) obj5;
                mz4 mz4Var = (mz4) obj3;
                ird irdVar = (ird) obj;
                bvb bvbVar3 = (bvb) obj2;
                if (irdVar != null) {
                    cu5 cu5Var = new cu5(btaVar, new boolean[1], bfVar, mz4Var, this.b, irdVar);
                    npa npaVar = new npa((Object) new Runnable[]{c.F(btaVar.a).l(irdVar, new pa7(npaVar, cu5Var, (byte) 13))}, (Object) cu5Var, (byte) 4);
                    pm.i3(npaVar, 5000L);
                    break;
                } else {
                    bfVar.dismiss();
                    new d41(mz4Var.c, btaVar.K0).f0(bvbVar3, false);
                    break;
                }
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                sa7 sa7Var = (sa7) obj4;
                r9g r9gVar = (r9g) obj3;
                sld sldVar = (sld) obj;
                bvb bvbVar4 = (bvb) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    pm.r(sa7Var);
                    if (sldVar == null) {
                        String str = bvbVar4 != null ? bvbVar4.text : "";
                        r9gVar.b("WIDGET_RESPONSE_TIMEOUT".equals(str) ? 1 : (str == null || !str.startsWith("FLOOD_WAIT")) ? 3 : 2, null, j);
                        break;
                    } else {
                        r9gVar.b(0, l9g.C(sldVar.result), j);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ hm3(a29 a29Var, boolean[] zArr, long j, im3 im3Var) {
        this.c = a29Var;
        this.d = zArr;
        this.b = j;
        this.e = im3Var;
    }

    public /* synthetic */ hm3(bta btaVar, bf bfVar, mz4 mz4Var, long j) {
        this.c = btaVar;
        this.d = bfVar;
        this.e = mz4Var;
        this.b = j;
    }

    public /* synthetic */ hm3(boolean[] zArr, sa7 sa7Var, r9g r9gVar, long j) {
        this.d = zArr;
        this.c = sa7Var;
        this.e = r9gVar;
        this.b = j;
    }
}
