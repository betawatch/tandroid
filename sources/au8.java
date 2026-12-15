// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class au8 implements sf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;
    public final /* synthetic */ Object d;

    public /* synthetic */ au8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override // sf9
    public final void c(int i, View view) {
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                fu8 fu8Var = (fu8) obj;
                if (view instanceof tt8) {
                    tt8 tt8Var = (tt8) view;
                    PremiumPreviewFragment.w0(i2, tt8Var.f.a);
                    fu8Var.t(new st8(eVar, (int) tt8Var.f.a, false));
                    break;
                }
                break;
            default:
                m5a m5aVar = (m5a) obj;
                ArrayList arrayList = m5aVar.r;
                xc9 xc9Var = m5aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!glc.h(i2).p()) {
                        new st8(eVar, 24, true).show();
                        break;
                    } else {
                        long j = ((j5a) arrayList.get(i)).a.h;
                        if (m5aVar.f(m5aVar.h == j ? null : ((j5a) arrayList.get(i)).a)) {
                            int i3 = 0;
                            while (i3 < xc9Var.getChildCount()) {
                                if (xc9Var.getChildAt(i3) == view) {
                                    if (i3 <= 1) {
                                        xc9Var.B0(-bm.M(i3 == 0 ? 90.0f : 50.0f), 0, null);
                                    } else if (i3 >= xc9Var.getChildCount() - 2) {
                                        xc9Var.B0(bm.M(i3 == xc9Var.getChildCount() - 1 ? 80.0f : 50.0f), 0, null);
                                    }
                                }
                                i3++;
                            }
                            xc9Var.O(new j62((byte) 3));
                            if (m5aVar.h != j) {
                                m5aVar.h = j;
                                ((l5a) view).a(true, true);
                                break;
                            } else {
                                m5aVar.h = 0L;
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
