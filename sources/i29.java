// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i29 implements io9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;
    public final /* synthetic */ Object d;

    public /* synthetic */ i29(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override // io9
    public final void d(int i, View view) {
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                n29 n29Var = (n29) obj;
                if (view instanceof a29) {
                    a29 a29Var = (a29) view;
                    PremiumPreviewFragment.D0(i2, a29Var.f.a);
                    n29Var.t(new z19(eVar, (int) a29Var.f.a, false));
                    break;
                }
                break;
            default:
                uea ueaVar = (uea) obj;
                ArrayList arrayList = ueaVar.r;
                bea beaVar = ueaVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!hwc.h(i2).p()) {
                        new z19(eVar, 24, true).show();
                        break;
                    } else {
                        long j = ((rea) arrayList.get(i)).a.h;
                        if (ueaVar.f(ueaVar.h == j ? null : ((rea) arrayList.get(i)).a)) {
                            int i3 = 0;
                            while (i3 < beaVar.getChildCount()) {
                                if (beaVar.getChildAt(i3) == view) {
                                    if (i3 <= 1) {
                                        beaVar.C0(-cn.M(i3 == 0 ? 90.0f : 50.0f), 0, null);
                                    } else if (i3 >= beaVar.getChildCount() - 2) {
                                        beaVar.C0(cn.M(i3 == beaVar.getChildCount() - 1 ? 80.0f : 50.0f), 0, null);
                                    }
                                }
                                i3++;
                            }
                            beaVar.P(new i82((byte) 3));
                            if (ueaVar.h != j) {
                                ueaVar.h = j;
                                ((tea) view).a(true, true);
                                break;
                            } else {
                                ueaVar.h = 0L;
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
