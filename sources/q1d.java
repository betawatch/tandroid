// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class q1d implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t1d b;
    public final /* synthetic */ u11 c;

    public /* synthetic */ q1d(t1d t1dVar, u11 u11Var, byte b) {
        this.a = b;
        this.b = t1dVar;
        this.c = u11Var;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        u11 u11Var = this.c;
        t1d t1dVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                u11Var.c(false);
                if (str == null) {
                    iq5 parentLayout = t1dVar.getParentLayout();
                    if (parentLayout != null) {
                        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            e eVar = (e) obj2;
                            if ((eVar instanceof x2d) || (eVar instanceof a2d) || (eVar instanceof m3d) || (eVar instanceof t1d)) {
                                ((ActionBarLayout) parentLayout).b0(eVar, false);
                            }
                        }
                        t1dVar.finishFragment();
                        break;
                    } else {
                        t1dVar.finishFragment();
                        break;
                    }
                } else {
                    m41.b0(t1dVar).f0(str, false);
                    break;
                }
                break;
            default:
                u11Var.c(false);
                iq5 parentLayout2 = t1dVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof x2d) || (eVar2 instanceof a2d) || (eVar2 instanceof m3d)) {
                            ((ActionBarLayout) parentLayout2).b0(eVar2, false);
                        }
                    }
                }
                if (str == null) {
                    e41 I = m41.b0(t1dVar).I(R.raw.contact_check, jh6.M0(2131742761, null), jh6.M0(2131742759, null));
                    I.j = 5000;
                    I.j();
                    break;
                } else {
                    m41.b0(t1dVar).f0(str, false);
                    break;
                }
        }
    }
}
