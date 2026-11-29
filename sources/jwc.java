// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jwc implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mwc b;
    public final /* synthetic */ l11 c;

    public /* synthetic */ jwc(mwc mwcVar, l11 l11Var, byte b) {
        this.a = b;
        this.b = mwcVar;
        this.c = l11Var;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        l11 l11Var = this.c;
        mwc mwcVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                l11Var.c(false);
                if (str == null) {
                    qm5 parentLayout = mwcVar.getParentLayout();
                    if (parentLayout != null) {
                        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            e eVar = (e) obj2;
                            if ((eVar instanceof rxc) || (eVar instanceof vwc) || (eVar instanceof yxc) || (eVar instanceof mwc)) {
                                ((ActionBarLayout) parentLayout).c0(eVar, false);
                            }
                        }
                        mwcVar.finishFragment();
                        break;
                    } else {
                        mwcVar.finishFragment();
                        break;
                    }
                } else {
                    d41.b0(mwcVar).f0(str, false);
                    break;
                }
                break;
            default:
                l11Var.c(false);
                qm5 parentLayout2 = mwcVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof rxc) || (eVar2 instanceof vwc) || (eVar2 instanceof yxc)) {
                            ((ActionBarLayout) parentLayout2).c0(eVar2, false);
                        }
                    }
                }
                if (str == null) {
                    v31 I = d41.b0(mwcVar).I(R.raw.contact_check, nd6.M0(2131742810, null), nd6.M0(2131742808, null));
                    I.j = 5000;
                    I.j();
                    break;
                } else {
                    d41.b0(mwcVar).f0(str, false);
                    break;
                }
        }
    }
}
