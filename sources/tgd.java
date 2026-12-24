// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tgd implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wgd b;
    public final /* synthetic */ l31 c;

    public /* synthetic */ tgd(wgd wgdVar, l31 l31Var, byte b) {
        this.a = b;
        this.b = wgdVar;
        this.c = l31Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        l31 l31Var = this.c;
        wgd wgdVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                l31Var.c(false);
                if (str == null) {
                    hx5 parentLayout = wgdVar.getParentLayout();
                    if (parentLayout != null) {
                        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            e eVar = (e) obj2;
                            if ((eVar instanceof cid) || (eVar instanceof ehd) || (eVar instanceof pid) || (eVar instanceof wgd)) {
                                ((ActionBarLayout) parentLayout).c0(eVar, false);
                            }
                        }
                        wgdVar.finishFragment();
                        break;
                    } else {
                        wgdVar.finishFragment();
                        break;
                    }
                } else {
                    d61.b0(wgdVar).f0(str, false);
                    break;
                }
                break;
            default:
                l31Var.c(false);
                hx5 parentLayout2 = wgdVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof cid) || (eVar2 instanceof ehd) || (eVar2 instanceof pid)) {
                            ((ActionBarLayout) parentLayout2).c0(eVar2, false);
                        }
                    }
                }
                if (str == null) {
                    w51 I = d61.b0(wgdVar).I(R.raw.contact_check, xo6.M0(2131742632, null), xo6.M0(2131742630, null));
                    I.j = 5000;
                    I.j();
                    break;
                } else {
                    d61.b0(wgdVar).f0(str, false);
                    break;
                }
        }
    }
}
