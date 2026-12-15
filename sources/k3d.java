// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k3d implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n3d b;
    public final /* synthetic */ u11 c;

    public /* synthetic */ k3d(n3d n3dVar, u11 u11Var, byte b) {
        this.a = b;
        this.b = n3dVar;
        this.c = u11Var;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        u11 u11Var = this.c;
        n3d n3dVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                u11Var.c(false);
                if (str == null) {
                    dr5 parentLayout = n3dVar.getParentLayout();
                    if (parentLayout != null) {
                        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            e eVar = (e) obj2;
                            if ((eVar instanceof r4d) || (eVar instanceof u3d) || (eVar instanceof f5d) || (eVar instanceof n3d)) {
                                ((ActionBarLayout) parentLayout).b0(eVar, false);
                            }
                        }
                        n3dVar.finishFragment();
                        break;
                    } else {
                        n3dVar.finishFragment();
                        break;
                    }
                } else {
                    m41.b0(n3dVar).f0(str, false);
                    break;
                }
                break;
            default:
                u11Var.c(false);
                dr5 parentLayout2 = n3dVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof r4d) || (eVar2 instanceof u3d) || (eVar2 instanceof f5d)) {
                            ((ActionBarLayout) parentLayout2).b0(eVar2, false);
                        }
                    }
                }
                if (str == null) {
                    e41 I = m41.b0(n3dVar).I(R.raw.contact_check, fi6.M0(2131742744, null), fi6.M0(2131742742, null));
                    I.j = 5000;
                    I.j();
                    break;
                } else {
                    m41.b0(n3dVar).f0(str, false);
                    break;
                }
        }
    }
}
