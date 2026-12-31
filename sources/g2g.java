// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class g2g implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j2g b;
    public final /* synthetic */ t11 c;

    public /* synthetic */ g2g(j2g j2gVar, t11 t11Var, byte b) {
        this.a = b;
        this.b = j2gVar;
        this.c = t11Var;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        t11 t11Var = this.c;
        j2g j2gVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                t11Var.c(false);
                if (str == null) {
                    fo5 parentLayout = j2gVar.getParentLayout();
                    if (parentLayout != null) {
                        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            e eVar = (e) obj2;
                            if ((eVar instanceof m3g) || (eVar instanceof q2g) || (eVar instanceof x3g) || (eVar instanceof j2g)) {
                                ((ActionBarLayout) parentLayout).c0(eVar, false);
                            }
                        }
                        j2gVar.finishFragment();
                        break;
                    } else {
                        j2gVar.finishFragment();
                        break;
                    }
                } else {
                    j41.b0(j2gVar).g0(str, false);
                    break;
                }
                break;
            default:
                t11Var.c(false);
                fo5 parentLayout2 = j2gVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof m3g) || (eVar2 instanceof q2g) || (eVar2 instanceof x3g)) {
                            ((ActionBarLayout) parentLayout2).c0(eVar2, false);
                        }
                    }
                }
                if (str == null) {
                    c41 I = j41.b0(j2gVar).I(R.raw.contact_check, rf6.M0(2131742598, null), rf6.M0(2131742596, null));
                    I.j = 5000;
                    I.j();
                    break;
                } else {
                    j41.b0(j2gVar).g0(str, false);
                    break;
                }
        }
    }
}
