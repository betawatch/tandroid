// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class on8 implements o79 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;
    public final /* synthetic */ Object d;

    public /* synthetic */ on8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override // o79
    public final void f(int i, View view) {
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                sn8 sn8Var = (sn8) obj;
                if (view instanceof hn8) {
                    hn8 hn8Var = (hn8) view;
                    PremiumPreviewFragment.D0(i2, hn8Var.f.a);
                    sn8Var.t(new gn8(eVar, (int) hn8Var.f.a, false));
                    break;
                }
                break;
            default:
                dw9 dw9Var = (dw9) obj;
                ArrayList arrayList = dw9Var.r;
                b78 b78Var = dw9Var.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!yhf.h(i2).p()) {
                        new gn8(eVar, 24, true).show();
                        break;
                    } else {
                        long j = ((aw9) arrayList.get(i)).a.h;
                        if (dw9Var.f(dw9Var.h == j ? null : ((aw9) arrayList.get(i)).a)) {
                            int i3 = 0;
                            while (i3 < b78Var.getChildCount()) {
                                if (b78Var.getChildAt(i3) == view) {
                                    if (i3 <= 1) {
                                        b78Var.C0(-pm.M(i3 == 0 ? 90.0f : 50.0f), 0, null);
                                    } else if (i3 >= b78Var.getChildCount() - 2) {
                                        b78Var.C0(pm.M(i3 == b78Var.getChildCount() - 1 ? 80.0f : 50.0f), 0, null);
                                    }
                                }
                                i3++;
                            }
                            b78Var.P(new l42((byte) 2));
                            if (dw9Var.h != j) {
                                dw9Var.h = j;
                                ((cw9) view).a(true, true);
                                break;
                            } else {
                                dw9Var.h = 0L;
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
