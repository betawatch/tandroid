// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rt8 implements ye9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rt8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override // ye9
    public final void f(int i, View view) {
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                xt8 xt8Var = (xt8) obj;
                if (view instanceof mt8) {
                    mt8 mt8Var = (mt8) view;
                    PremiumPreviewFragment.D0(i2, mt8Var.f.a);
                    xt8Var.t(new lt8(eVar, (int) mt8Var.f.a, false));
                    break;
                }
                break;
            default:
                r4a r4aVar = (r4a) obj;
                ArrayList arrayList = r4aVar.r;
                sc8 sc8Var = r4aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!b6f.h(i2).p()) {
                        new lt8(eVar, 24, true).show();
                        break;
                    } else {
                        long j = ((o4a) arrayList.get(i)).a.h;
                        if (r4aVar.f(r4aVar.h == j ? null : ((o4a) arrayList.get(i)).a)) {
                            int i3 = 0;
                            while (i3 < sc8Var.getChildCount()) {
                                if (sc8Var.getChildAt(i3) == view) {
                                    if (i3 <= 1) {
                                        sc8Var.C0(-nm.M(i3 == 0 ? 90.0f : 50.0f), 0, null);
                                    } else if (i3 >= sc8Var.getChildCount() - 2) {
                                        sc8Var.C0(nm.M(i3 == sc8Var.getChildCount() - 1 ? 80.0f : 50.0f), 0, null);
                                    }
                                }
                                i3++;
                            }
                            sc8Var.P(new b62((byte) 3));
                            if (r4aVar.h != j) {
                                r4aVar.h = j;
                                ((q4a) view).a(true, true);
                                break;
                            } else {
                                r4aVar.h = 0L;
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
