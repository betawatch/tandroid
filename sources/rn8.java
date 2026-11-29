// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn8 implements i99 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rn8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override // i99
    public final void d(int i, View view) {
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                wn8 wn8Var = (wn8) obj;
                if (view instanceof kn8) {
                    kn8 kn8Var = (kn8) view;
                    PremiumPreviewFragment.v0(i2, kn8Var.f.a);
                    wn8Var.t(new jn8(eVar, (int) kn8Var.f.a, false));
                    break;
                }
                break;
            default:
                iz9 iz9Var = (iz9) obj;
                ArrayList arrayList = iz9Var.r;
                az9 az9Var = iz9Var.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!aec.h(i2).p()) {
                        new jn8(eVar, 24, true).show();
                        break;
                    } else {
                        long j = ((fz9) arrayList.get(i)).a.h;
                        if (iz9Var.f(iz9Var.h == j ? null : ((fz9) arrayList.get(i)).a)) {
                            int i3 = 0;
                            while (i3 < az9Var.getChildCount()) {
                                if (az9Var.getChildAt(i3) == view) {
                                    if (i3 <= 1) {
                                        az9Var.y0(-hm.L(i3 == 0 ? 90.0f : 50.0f), 0, null);
                                    } else if (i3 >= az9Var.getChildCount() - 2) {
                                        az9Var.y0(hm.L(i3 == az9Var.getChildCount() - 1 ? 80.0f : 50.0f), 0, null);
                                    }
                                }
                                i3++;
                            }
                            az9Var.N(new u52((byte) 3));
                            if (iz9Var.h != j) {
                                iz9Var.h = j;
                                ((hz9) view).a(true, true);
                                break;
                            } else {
                                iz9Var.h = 0L;
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
