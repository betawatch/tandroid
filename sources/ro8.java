// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ro8 implements fa9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ro8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override // fa9
    public final void d(int i, View view) {
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                wo8 wo8Var = (wo8) obj;
                if (view instanceof jo8) {
                    jo8 jo8Var = (jo8) view;
                    PremiumPreviewFragment.u0(i2, jo8Var.f.a);
                    wo8Var.t(new io8(eVar, (int) jo8Var.f.a, false));
                    break;
                }
                break;
            default:
                g0a g0aVar = (g0a) obj;
                ArrayList arrayList = g0aVar.r;
                yz9 yz9Var = g0aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!wec.h(i2).p()) {
                        new io8(eVar, 24, true).show();
                        break;
                    } else {
                        long j = ((d0a) arrayList.get(i)).a.h;
                        if (g0aVar.f(g0aVar.h == j ? null : ((d0a) arrayList.get(i)).a)) {
                            int i3 = 0;
                            while (i3 < yz9Var.getChildCount()) {
                                if (yz9Var.getChildAt(i3) == view) {
                                    if (i3 <= 1) {
                                        yz9Var.z0(-hl.M(i3 == 0 ? 90.0f : 50.0f), 0, null);
                                    } else if (i3 >= yz9Var.getChildCount() - 2) {
                                        yz9Var.z0(hl.M(i3 == yz9Var.getChildCount() - 1 ? 80.0f : 50.0f), 0, null);
                                    }
                                }
                                i3++;
                            }
                            yz9Var.N(new y42((byte) 3));
                            if (g0aVar.h != j) {
                                g0aVar.h = j;
                                ((f0a) view).a(true, true);
                                break;
                            } else {
                                g0aVar.h = 0L;
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
