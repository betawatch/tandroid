// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class oq8 implements fb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oq8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override // fb9
    public final void f(int i, View view) {
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                sq8 sq8Var = (sq8) obj;
                if (view instanceof hq8) {
                    hq8 hq8Var = (hq8) view;
                    PremiumPreviewFragment.C0(i2, hq8Var.f.a);
                    sq8Var.t(new gq8(eVar, (int) hq8Var.f.a, false));
                    break;
                }
                break;
            default:
                n0a n0aVar = (n0a) obj;
                ArrayList arrayList = n0aVar.r;
                u98 u98Var = n0aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!zhf.h(i2).p()) {
                        new gq8(eVar, 24, true).show();
                        break;
                    } else {
                        long j = ((k0a) arrayList.get(i)).a.h;
                        if (n0aVar.f(n0aVar.h == j ? null : ((k0a) arrayList.get(i)).a)) {
                            int i3 = 0;
                            while (i3 < u98Var.getChildCount()) {
                                if (u98Var.getChildAt(i3) == view) {
                                    if (i3 <= 1) {
                                        u98Var.C0(-pm.M(i3 == 0 ? 90.0f : 50.0f), 0, null);
                                    } else if (i3 >= u98Var.getChildCount() - 2) {
                                        u98Var.C0(pm.M(i3 == u98Var.getChildCount() - 1 ? 80.0f : 50.0f), 0, null);
                                    }
                                }
                                i3++;
                            }
                            u98Var.P(new y42((byte) 2));
                            if (n0aVar.h != j) {
                                n0aVar.h = j;
                                ((m0a) view).a(true, true);
                                break;
                            } else {
                                n0aVar.h = 0L;
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
