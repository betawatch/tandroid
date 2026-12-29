// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class iuf implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ luf b;
    public final /* synthetic */ e21 c;

    public /* synthetic */ iuf(luf lufVar, e21 e21Var, byte b) {
        this.a = b;
        this.b = lufVar;
        this.c = e21Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        e21 e21Var = this.c;
        luf lufVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                e21Var.c(false);
                if (str == null) {
                    lr5 parentLayout = lufVar.getParentLayout();
                    if (parentLayout != null) {
                        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            e eVar = (e) obj2;
                            if ((eVar instanceof pvf) || (eVar instanceof suf) || (eVar instanceof dwf) || (eVar instanceof luf)) {
                                ((ActionBarLayout) parentLayout).c0(eVar, false);
                            }
                        }
                        lufVar.finishFragment();
                        break;
                    } else {
                        lufVar.finishFragment();
                        break;
                    }
                } else {
                    v41.b0(lufVar).f0(str, false);
                    break;
                }
                break;
            default:
                e21Var.c(false);
                lr5 parentLayout2 = lufVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof pvf) || (eVar2 instanceof suf) || (eVar2 instanceof dwf)) {
                            ((ActionBarLayout) parentLayout2).c0(eVar2, false);
                        }
                    }
                }
                if (str == null) {
                    o41 I = v41.b0(lufVar).I(R.raw.contact_check, fj6.M0(2131742600, null), fj6.M0(2131742598, null));
                    I.j = 5000;
                    I.j();
                    break;
                } else {
                    v41.b0(lufVar).f0(str, false);
                    break;
                }
        }
    }
}
