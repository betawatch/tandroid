// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class mfd implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pfd b;
    public final /* synthetic */ j31 c;

    public /* synthetic */ mfd(pfd pfdVar, j31 j31Var, byte b) {
        this.a = b;
        this.b = pfdVar;
        this.c = j31Var;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        j31 j31Var = this.c;
        pfd pfdVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                j31Var.c(false);
                if (str == null) {
                    dx5 parentLayout = pfdVar.getParentLayout();
                    if (parentLayout != null) {
                        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            e eVar = (e) obj2;
                            if ((eVar instanceof tgd) || (eVar instanceof wfd) || (eVar instanceof ghd) || (eVar instanceof pfd)) {
                                ((ActionBarLayout) parentLayout).c0(eVar, false);
                            }
                        }
                        pfdVar.finishFragment();
                        break;
                    } else {
                        pfdVar.finishFragment();
                        break;
                    }
                } else {
                    b61.b0(pfdVar).f0(str, false);
                    break;
                }
                break;
            default:
                j31Var.c(false);
                dx5 parentLayout2 = pfdVar.getParentLayout();
                if (parentLayout2 != null) {
                    ArrayList arrayList2 = new ArrayList(parentLayout2.getFragmentStack());
                    int size2 = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj3 = arrayList2.get(i2);
                        i2++;
                        e eVar2 = (e) obj3;
                        if ((eVar2 instanceof tgd) || (eVar2 instanceof wfd) || (eVar2 instanceof ghd)) {
                            ((ActionBarLayout) parentLayout2).c0(eVar2, false);
                        }
                    }
                }
                if (str == null) {
                    u51 I = b61.b0(pfdVar).I(R.raw.contact_check, uo6.M0(2131742635, null), uo6.M0(2131742633, null));
                    I.j = 5000;
                    I.j();
                    break;
                } else {
                    b61.b0(pfdVar).f0(str, false);
                    break;
                }
        }
    }
}
