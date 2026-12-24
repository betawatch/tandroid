// default package

import android.graphics.Bitmap;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class scd implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ scd(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ied iedVar = (ied) obj3;
                c cVar = (c) obj2;
                String str = (String) obj;
                iedVar.N0.setLoading(false);
                if ("NO_LOCAL_BACKUP".equalsIgnoreCase(str)) {
                    pgd pgdVar = new pgd();
                    pgdVar.s = cVar.G();
                    iedVar.presentFragment(pgdVar);
                    break;
                } else if (str != null) {
                    d61.b0(iedVar).f0(str, false);
                    break;
                } else {
                    iedVar.presentFragment(new cid());
                    break;
                }
            case 1:
                pgd pgdVar2 = (pgd) obj3;
                c cVar2 = (c) obj2;
                String str2 = (String) obj;
                pgdVar2.d.setLoading(false);
                if (str2 != null) {
                    d61.b0(pgdVar2).f0(str2, false);
                    break;
                } else {
                    pgdVar2.finishFragment();
                    cVar2.Z();
                    break;
                }
            case 2:
                wgd wgdVar = (wgd) obj3;
                e eVar = (e) obj2;
                String str3 = (String) obj;
                if (str3 != null) {
                    d61.b0(wgdVar).f0(str3, false);
                    break;
                } else {
                    wgdVar.finishFragment();
                    if (eVar instanceof ied) {
                        cn.h3(new o99(eVar, (byte) 10), 300L);
                        break;
                    }
                }
                break;
            case 3:
                cid cidVar = (cid) obj3;
                String str4 = (String) obj;
                cidVar.getClass();
                ((kyc) obj2).a(str4);
                if (str4 == null && !cidVar.r) {
                    if (cidVar.getParentLayout() != null) {
                        for (e eVar2 : cidVar.getParentLayout().getFragmentStack()) {
                            if (eVar2 instanceof ied) {
                                ((ied) eVar2).e1();
                            }
                        }
                    }
                    cidVar.finishFragment();
                    break;
                }
                break;
            case 4:
                ((sid) obj3).k0((TL_wallet.tonConnectSession) obj2, (kyc) obj);
                break;
            case 5:
                jld jldVar = (jld) obj3;
                n31 n31Var = (n31) obj;
                ((zs5[]) obj2)[0].finishFragment();
                wu wuVar = jldVar.f;
                if (wuVar != null) {
                    jldVar.finishFragment();
                    wuVar.a(n31Var);
                    break;
                } else {
                    m31.u(jldVar.getParentActivity(), n31Var.c);
                    break;
                }
            default:
                sld sldVar = (sld) obj3;
                sldVar.getClass();
                cn.g3(new d0d(sldVar, (rld) obj2, (Bitmap) obj, (byte) 25));
                break;
        }
    }
}
