// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class c2g implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f2g b;
    public final /* synthetic */ o11 c;

    public /* synthetic */ c2g(f2g f2gVar, o11 o11Var, byte b) {
        this.a = b;
        this.b = f2gVar;
        this.c = o11Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        o11 o11Var = this.c;
        f2g f2gVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                o11Var.c(false);
                if (str == null) {
                    hm5 parentLayout = f2gVar.getParentLayout();
                    if (parentLayout != null) {
                        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            e eVar = (e) obj2;
                            if ((eVar instanceof j3g) || (eVar instanceof n2g) || (eVar instanceof u3g) || (eVar instanceof f2g)) {
                                ((ActionBarLayout) parentLayout).c0(eVar, false);
                            }
                        }
                        f2gVar.finishFragment();
                        break;
                    } else {
                        f2gVar.finishFragment();
                        break;
                    }
                } else {
                    d41.b0(f2gVar).g0(str, false);
                    break;
                }
                break;
            default:
                o11Var.c(false);
                hm5 parentLayout2 = f2gVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof j3g) || (eVar2 instanceof n2g) || (eVar2 instanceof u3g)) {
                            ((ActionBarLayout) parentLayout2).c0(eVar2, false);
                        }
                    }
                }
                if (str == null) {
                    w31 I = d41.b0(f2gVar).I(R.raw.contact_check, md6.M0(2131742536, null), md6.M0(2131742534, null));
                    I.j = 5000;
                    I.j();
                    break;
                } else {
                    d41.b0(f2gVar).g0(str, false);
                    break;
                }
        }
    }
}
