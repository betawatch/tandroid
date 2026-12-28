// default package

import android.graphics.Bitmap;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kqf implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kqf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                lqf lqfVar = (lqf) obj3;
                c cVar = (c) obj2;
                String str = (String) obj;
                lqfVar.d.setLoading(false);
                if (str != null) {
                    u41.b0(lqfVar).f0(str, false);
                    break;
                } else {
                    lqfVar.finishFragment();
                    cVar.Z();
                    break;
                }
            case 1:
                sqf sqfVar = (sqf) obj3;
                e eVar = (e) obj2;
                String str2 = (String) obj;
                if (str2 != null) {
                    u41.b0(sqfVar).f0(str2, false);
                    break;
                } else {
                    sqfVar.finishFragment();
                    if (eVar instanceof cof) {
                        nm.i3(new q09(eVar, (byte) 10), 300L);
                        break;
                    }
                }
                break;
            case 2:
                wrf wrfVar = (wrf) obj3;
                String str3 = (String) obj;
                wrfVar.getClass();
                ((d8f) obj2).a(str3);
                if (str3 == null && !wrfVar.r) {
                    if (wrfVar.getParentLayout() != null) {
                        for (e eVar2 : wrfVar.getParentLayout().getFragmentStack()) {
                            if (eVar2 instanceof cof) {
                                ((cof) eVar2).h1();
                            }
                        }
                    }
                    wrfVar.finishFragment();
                    break;
                }
                break;
            case 3:
                ((e61) obj3).m0((ssc) obj2, (d8f) obj);
                break;
            case 4:
                yuf yufVar = (yuf) obj3;
                f21 f21Var = (f21) obj;
                ((bn5[]) obj2)[0].finishFragment();
                gu guVar = yufVar.f;
                if (guVar != null) {
                    yufVar.finishFragment();
                    guVar.a(f21Var);
                    break;
                } else {
                    e21.u(yufVar.getParentActivity(), f21Var.c);
                    break;
                }
            default:
                jvf jvfVar = (jvf) obj3;
                jvfVar.getClass();
                nm.h3(new ocf(jvfVar, (ivf) obj2, (Bitmap) obj, (byte) 22));
                break;
        }
    }
}
