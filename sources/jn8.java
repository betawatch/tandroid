// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn8 implements z89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jn8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override // z89
    public final void e(int i, View view) {
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                on8 on8Var = (on8) obj;
                if (view instanceof bn8) {
                    bn8 bn8Var = (bn8) view;
                    PremiumPreviewFragment.t0(i2, bn8Var.f.a);
                    on8Var.u(new an8(eVar, (int) bn8Var.f.a, false));
                    break;
                }
                break;
            default:
                zy9 zy9Var = (zy9) obj;
                ArrayList arrayList = zy9Var.r;
                ry9 ry9Var = zy9Var.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!pdc.h(i2).p()) {
                        new an8(eVar, 24, true).show();
                        break;
                    } else {
                        long j = ((wy9) arrayList.get(i)).a.h;
                        if (zy9Var.f(zy9Var.h == j ? null : ((wy9) arrayList.get(i)).a)) {
                            int i3 = 0;
                            while (i3 < ry9Var.getChildCount()) {
                                if (ry9Var.getChildAt(i3) == view) {
                                    if (i3 <= 1) {
                                        ry9Var.z0(-gl.M(i3 == 0 ? 90.0f : 50.0f), 0, null);
                                    } else if (i3 >= ry9Var.getChildCount() - 2) {
                                        ry9Var.z0(gl.M(i3 == ry9Var.getChildCount() - 1 ? 80.0f : 50.0f), 0, null);
                                    }
                                }
                                i3++;
                            }
                            ry9Var.N(new y42((byte) 3));
                            if (zy9Var.h != j) {
                                zy9Var.h = j;
                                ((yy9) view).a(true, true);
                                break;
                            } else {
                                zy9Var.h = 0L;
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
