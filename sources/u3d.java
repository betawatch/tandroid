// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u3d implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x3d b;
    public final /* synthetic */ u11 c;

    public /* synthetic */ u3d(x3d x3dVar, u11 u11Var, byte b) {
        this.a = b;
        this.b = x3dVar;
        this.c = u11Var;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        u11 u11Var = this.c;
        x3d x3dVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                u11Var.c(false);
                if (str == null) {
                    fr5 parentLayout = x3dVar.getParentLayout();
                    if (parentLayout != null) {
                        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            e eVar = (e) obj2;
                            if ((eVar instanceof b5d) || (eVar instanceof e4d) || (eVar instanceof p5d) || (eVar instanceof x3d)) {
                                ((ActionBarLayout) parentLayout).b0(eVar, false);
                            }
                        }
                        x3dVar.finishFragment();
                        break;
                    } else {
                        x3dVar.finishFragment();
                        break;
                    }
                } else {
                    m41.b0(x3dVar).f0(str, false);
                    break;
                }
                break;
            default:
                u11Var.c(false);
                fr5 parentLayout2 = x3dVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof b5d) || (eVar2 instanceof e4d) || (eVar2 instanceof p5d)) {
                            ((ActionBarLayout) parentLayout2).b0(eVar2, false);
                        }
                    }
                }
                if (str == null) {
                    e41 I = m41.b0(x3dVar).I(R.raw.contact_check, hi6.M0(2131742744, null), hi6.M0(2131742742, null));
                    I.j = 5000;
                    I.j();
                    break;
                } else {
                    m41.b0(x3dVar).f0(str, false);
                    break;
                }
        }
    }
}
