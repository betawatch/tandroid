// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kq8 implements zb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;
    public final /* synthetic */ Object d;

    public /* synthetic */ kq8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override // zb9
    public final void c(int i, View view) {
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                pq8 pq8Var = (pq8) obj;
                if (view instanceof dq8) {
                    dq8 dq8Var = (dq8) view;
                    PremiumPreviewFragment.v0(i2, dq8Var.f.a);
                    pq8Var.t(new cq8(eVar, (int) dq8Var.f.a, false));
                    break;
                }
                break;
            default:
                z1a z1aVar = (z1a) obj;
                ArrayList arrayList = z1aVar.r;
                r1a r1aVar = z1aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!xgc.h(i2).p()) {
                        new cq8(eVar, 24, true).show();
                        break;
                    } else {
                        long j = ((w1a) arrayList.get(i)).a.h;
                        if (z1aVar.f(z1aVar.h == j ? null : ((w1a) arrayList.get(i)).a)) {
                            int i3 = 0;
                            while (i3 < r1aVar.getChildCount()) {
                                if (r1aVar.getChildAt(i3) == view) {
                                    if (i3 <= 1) {
                                        r1aVar.A0(-ol.M(i3 == 0 ? 90.0f : 50.0f), 0, null);
                                    } else if (i3 >= r1aVar.getChildCount() - 2) {
                                        r1aVar.A0(ol.M(i3 == r1aVar.getChildCount() - 1 ? 80.0f : 50.0f), 0, null);
                                    }
                                }
                                i3++;
                            }
                            r1aVar.N(new d62((byte) 3));
                            if (z1aVar.h != j) {
                                z1aVar.h = j;
                                ((y1a) view).a(true, true);
                                break;
                            } else {
                                z1aVar.h = 0L;
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
