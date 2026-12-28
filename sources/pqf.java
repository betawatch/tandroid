// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pqf implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sqf b;
    public final /* synthetic */ d21 c;

    public /* synthetic */ pqf(sqf sqfVar, d21 d21Var, byte b) {
        this.a = b;
        this.b = sqfVar;
        this.c = d21Var;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        d21 d21Var = this.c;
        sqf sqfVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                d21Var.c(false);
                if (str == null) {
                    jr5 parentLayout = sqfVar.getParentLayout();
                    if (parentLayout != null) {
                        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            e eVar = (e) obj2;
                            if ((eVar instanceof wrf) || (eVar instanceof zqf) || (eVar instanceof jsf) || (eVar instanceof sqf)) {
                                ((ActionBarLayout) parentLayout).c0(eVar, false);
                            }
                        }
                        sqfVar.finishFragment();
                        break;
                    } else {
                        sqfVar.finishFragment();
                        break;
                    }
                } else {
                    u41.b0(sqfVar).f0(str, false);
                    break;
                }
                break;
            default:
                d21Var.c(false);
                jr5 parentLayout2 = sqfVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof wrf) || (eVar2 instanceof zqf) || (eVar2 instanceof jsf)) {
                            ((ActionBarLayout) parentLayout2).c0(eVar2, false);
                        }
                    }
                }
                if (str == null) {
                    n41 I = u41.b0(sqfVar).I(R.raw.contact_check, ki6.M0(2131742635, null), ki6.M0(2131742633, null));
                    I.j = 5000;
                    I.j();
                    break;
                } else {
                    u41.b0(sqfVar).f0(str, false);
                    break;
                }
        }
    }
}
