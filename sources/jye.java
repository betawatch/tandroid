// default package

import android.graphics.Bitmap;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jye implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jye(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                kye kyeVar = (kye) obj3;
                c cVar = (c) obj2;
                String str = (String) obj;
                kyeVar.d.setLoading(false);
                if (str != null) {
                    w51.b0(kyeVar).f0(str, false);
                    break;
                } else {
                    kyeVar.finishFragment();
                    cVar.Z();
                    break;
                }
            case 1:
                rye ryeVar = (rye) obj3;
                e eVar = (e) obj2;
                String str2 = (String) obj;
                if (str2 != null) {
                    w51.b0(ryeVar).f0(str2, false);
                    break;
                } else {
                    ryeVar.finishFragment();
                    if (eVar instanceof bwe) {
                        an.i3(new l89(eVar, (byte) 10), 300L);
                        break;
                    }
                }
                break;
            case 2:
                vze vzeVar = (vze) obj3;
                String str3 = (String) obj;
                vzeVar.getClass();
                ((ege) obj2).a(str3);
                if (str3 == null && !vzeVar.r) {
                    if (vzeVar.getParentLayout() != null) {
                        for (e eVar2 : vzeVar.getParentLayout().getFragmentStack()) {
                            if (eVar2 instanceof bwe) {
                                ((bwe) eVar2).h1();
                            }
                        }
                    }
                    vzeVar.finishFragment();
                    break;
                }
                break;
            case 3:
                ((l0f) obj3).l0((TL_wallet.tonConnectSession) obj2, (ege) obj);
                break;
            case 4:
                a3f a3fVar = (a3f) obj3;
                g31 g31Var = (g31) obj;
                ((os5[]) obj2)[0].finishFragment();
                uu uuVar = a3fVar.f;
                if (uuVar != null) {
                    a3fVar.finishFragment();
                    uuVar.a(g31Var);
                    break;
                } else {
                    f31.u(a3fVar.getParentActivity(), g31Var.c);
                    break;
                }
            default:
                k3f k3fVar = (k3f) obj3;
                k3fVar.getClass();
                an.h3(new nke(k3fVar, (j3f) obj2, (Bitmap) obj, (byte) 22));
                break;
        }
    }
}
