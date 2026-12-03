// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jzc implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mzc b;
    public final /* synthetic */ j11 c;

    public /* synthetic */ jzc(mzc mzcVar, j11 j11Var, byte b) {
        this.a = b;
        this.b = mzcVar;
        this.c = j11Var;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        j11 j11Var = this.c;
        mzc mzcVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                j11Var.c(false);
                if (str == null) {
                    qo5 parentLayout = mzcVar.getParentLayout();
                    if (parentLayout != null) {
                        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            e eVar = (e) obj2;
                            if ((eVar instanceof r0d) || (eVar instanceof uzc) || (eVar instanceof e1d) || (eVar instanceof mzc)) {
                                ((ActionBarLayout) parentLayout).c0(eVar, false);
                            }
                        }
                        mzcVar.finishFragment();
                        break;
                    } else {
                        mzcVar.finishFragment();
                        break;
                    }
                } else {
                    b41.b0(mzcVar).f0(str, false);
                    break;
                }
                break;
            default:
                j11Var.c(false);
                qo5 parentLayout2 = mzcVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof r0d) || (eVar2 instanceof uzc) || (eVar2 instanceof e1d)) {
                            ((ActionBarLayout) parentLayout2).c0(eVar2, false);
                        }
                    }
                }
                if (str == null) {
                    t31 I = b41.b0(mzcVar).I(R.raw.contact_check, of6.M0(2131742828, null), of6.M0(2131742826, null));
                    I.j = 5000;
                    I.j();
                    break;
                } else {
                    b41.b0(mzcVar).f0(str, false);
                    break;
                }
        }
    }
}
