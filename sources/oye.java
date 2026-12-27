// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oye implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rye b;
    public final /* synthetic */ e31 c;

    public /* synthetic */ oye(rye ryeVar, e31 e31Var, byte b) {
        this.a = b;
        this.b = ryeVar;
        this.c = e31Var;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        e31 e31Var = this.c;
        rye ryeVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                e31Var.c(false);
                if (str == null) {
                    ww5 parentLayout = ryeVar.getParentLayout();
                    if (parentLayout != null) {
                        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            e eVar = (e) obj2;
                            if ((eVar instanceof vze) || (eVar instanceof yye) || (eVar instanceof i0f) || (eVar instanceof rye)) {
                                ((ActionBarLayout) parentLayout).c0(eVar, false);
                            }
                        }
                        ryeVar.finishFragment();
                        break;
                    } else {
                        ryeVar.finishFragment();
                        break;
                    }
                } else {
                    w51.b0(ryeVar).f0(str, false);
                    break;
                }
                break;
            default:
                e31Var.c(false);
                ww5 parentLayout2 = ryeVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof vze) || (eVar2 instanceof yye) || (eVar2 instanceof i0f)) {
                            ((ActionBarLayout) parentLayout2).c0(eVar2, false);
                        }
                    }
                }
                if (str == null) {
                    p51 I = w51.b0(ryeVar).I(R.raw.contact_check, oo6.M0(2131742635, null), oo6.M0(2131742633, null));
                    I.j = 5000;
                    I.j();
                    break;
                } else {
                    w51.b0(ryeVar).f0(str, false);
                    break;
                }
        }
    }
}
