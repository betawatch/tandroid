// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oyc implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ryc b;
    public final /* synthetic */ x01 c;

    public /* synthetic */ oyc(ryc rycVar, x01 x01Var, byte b) {
        this.a = b;
        this.b = rycVar;
        this.c = x01Var;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        x01 x01Var = this.c;
        ryc rycVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                x01Var.c(false);
                if (str == null) {
                    xn5 parentLayout = rycVar.getParentLayout();
                    if (parentLayout != null) {
                        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            e eVar = (e) obj2;
                            if ((eVar instanceof vzc) || (eVar instanceof yyc) || (eVar instanceof j0d) || (eVar instanceof ryc)) {
                                ((ActionBarLayout) parentLayout).c0(eVar, false);
                            }
                        }
                        rycVar.finishFragment();
                        break;
                    } else {
                        rycVar.finishFragment();
                        break;
                    }
                } else {
                    p31.b0(rycVar).f0(str, false);
                    break;
                }
                break;
            default:
                x01Var.c(false);
                xn5 parentLayout2 = rycVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof vzc) || (eVar2 instanceof yyc) || (eVar2 instanceof j0d)) {
                            ((ActionBarLayout) parentLayout2).c0(eVar2, false);
                        }
                    }
                }
                if (str == null) {
                    h31 I = p31.b0(rycVar).I(R.raw.contact_check, ve6.M0(2131742834, null), ve6.M0(2131742832, null));
                    I.j = 5000;
                    I.j();
                    break;
                } else {
                    p31.b0(rycVar).f0(str, false);
                    break;
                }
        }
    }
}
