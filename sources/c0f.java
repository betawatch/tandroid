// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c0f implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f0f b;
    public final /* synthetic */ f31 c;

    public /* synthetic */ c0f(f0f f0fVar, f31 f31Var, byte b) {
        this.a = b;
        this.b = f0fVar;
        this.c = f31Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        f31 f31Var = this.c;
        f0f f0fVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                f31Var.c(false);
                if (str == null) {
                    yw5 parentLayout = f0fVar.getParentLayout();
                    if (parentLayout != null) {
                        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            e eVar = (e) obj2;
                            if ((eVar instanceof k1f) || (eVar instanceof m0f) || (eVar instanceof x1f) || (eVar instanceof f0f)) {
                                ((ActionBarLayout) parentLayout).c0(eVar, false);
                            }
                        }
                        f0fVar.finishFragment();
                        break;
                    } else {
                        f0fVar.finishFragment();
                        break;
                    }
                } else {
                    x51.b0(f0fVar).f0(str, false);
                    break;
                }
                break;
            default:
                f31Var.c(false);
                yw5 parentLayout2 = f0fVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof k1f) || (eVar2 instanceof m0f) || (eVar2 instanceof x1f)) {
                            ((ActionBarLayout) parentLayout2).c0(eVar2, false);
                        }
                    }
                }
                if (str == null) {
                    q51 I = x51.b0(f0fVar).I(R.raw.contact_check, qo6.M0(2131742635, null), qo6.M0(2131742633, null));
                    I.j = 5000;
                    I.j();
                    break;
                } else {
                    x51.b0(f0fVar).f0(str, false);
                    break;
                }
        }
    }
}
