// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class g1d implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j1d b;
    public final /* synthetic */ p11 c;

    public /* synthetic */ g1d(j1d j1dVar, p11 p11Var, byte b) {
        this.a = b;
        this.b = j1dVar;
        this.c = p11Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        p11 p11Var = this.c;
        j1d j1dVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                p11Var.c(false);
                if (str == null) {
                    fp5 parentLayout = j1dVar.getParentLayout();
                    if (parentLayout != null) {
                        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            e eVar = (e) obj2;
                            if ((eVar instanceof m2d) || (eVar instanceof q1d) || (eVar instanceof b3d) || (eVar instanceof j1d)) {
                                ((ActionBarLayout) parentLayout).c0(eVar, false);
                            }
                        }
                        j1dVar.finishFragment();
                        break;
                    } else {
                        j1dVar.finishFragment();
                        break;
                    }
                } else {
                    h41.b0(j1dVar).f0(str, false);
                    break;
                }
                break;
            default:
                p11Var.c(false);
                fp5 parentLayout2 = j1dVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof m2d) || (eVar2 instanceof q1d) || (eVar2 instanceof b3d)) {
                            ((ActionBarLayout) parentLayout2).c0(eVar2, false);
                        }
                    }
                }
                if (str == null) {
                    z31 I = h41.b0(j1dVar).I(R.raw.contact_check, fg6.M0(2131742784, null), fg6.M0(2131742782, null));
                    I.j = 5000;
                    I.j();
                    break;
                } else {
                    h41.b0(j1dVar).f0(str, false);
                    break;
                }
        }
    }
}
