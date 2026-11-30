// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kxc implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nxc b;
    public final /* synthetic */ m01 c;

    public /* synthetic */ kxc(nxc nxcVar, m01 m01Var, byte b) {
        this.a = b;
        this.b = nxcVar;
        this.c = m01Var;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        m01 m01Var = this.c;
        nxc nxcVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                m01Var.c(false);
                if (str == null) {
                    zm5 parentLayout = nxcVar.getParentLayout();
                    if (parentLayout != null) {
                        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            e eVar = (e) obj2;
                            if ((eVar instanceof syc) || (eVar instanceof uxc) || (eVar instanceof gzc) || (eVar instanceof nxc)) {
                                ((ActionBarLayout) parentLayout).c0(eVar, false);
                            }
                        }
                        nxcVar.finishFragment();
                        break;
                    } else {
                        nxcVar.finishFragment();
                        break;
                    }
                } else {
                    e31.b0(nxcVar).f0(str, false);
                    break;
                }
                break;
            default:
                m01Var.c(false);
                zm5 parentLayout2 = nxcVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof syc) || (eVar2 instanceof uxc) || (eVar2 instanceof gzc)) {
                            ((ActionBarLayout) parentLayout2).c0(eVar2, false);
                        }
                    }
                }
                if (str == null) {
                    w21 I = e31.b0(nxcVar).I(R.raw.contact_check, xd6.M0(2131742834, null), xd6.M0(2131742832, null));
                    I.j = 5000;
                    I.j();
                    break;
                } else {
                    e31.b0(nxcVar).f0(str, false);
                    break;
                }
        }
    }
}
