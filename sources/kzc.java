// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class kzc implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nzc b;
    public final /* synthetic */ j11 c;

    public /* synthetic */ kzc(nzc nzcVar, j11 j11Var, byte b) {
        this.a = b;
        this.b = nzcVar;
        this.c = j11Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        j11 j11Var = this.c;
        nzc nzcVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                j11Var.c(false);
                if (str == null) {
                    ro5 parentLayout = nzcVar.getParentLayout();
                    if (parentLayout != null) {
                        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            e eVar = (e) obj2;
                            if ((eVar instanceof s0d) || (eVar instanceof vzc) || (eVar instanceof f1d) || (eVar instanceof nzc)) {
                                ((ActionBarLayout) parentLayout).c0(eVar, false);
                            }
                        }
                        nzcVar.finishFragment();
                        break;
                    } else {
                        nzcVar.finishFragment();
                        break;
                    }
                } else {
                    b41.b0(nzcVar).f0(str, false);
                    break;
                }
                break;
            default:
                j11Var.c(false);
                ro5 parentLayout2 = nzcVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof s0d) || (eVar2 instanceof vzc) || (eVar2 instanceof f1d)) {
                            ((ActionBarLayout) parentLayout2).c0(eVar2, false);
                        }
                    }
                }
                if (str == null) {
                    t31 I = b41.b0(nzcVar).I(R.raw.contact_check, pf6.M0(2131742828, null), pf6.M0(2131742826, null));
                    I.j = 5000;
                    I.j();
                    break;
                } else {
                    b41.b0(nzcVar).f0(str, false);
                    break;
                }
        }
    }
}
