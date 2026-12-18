// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u09 implements pm9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;
    public final /* synthetic */ Object d;

    public /* synthetic */ u09(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override // pm9
    public final void d(int i, View view) {
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                z09 z09Var = (z09) obj;
                if (view instanceof n09) {
                    n09 n09Var = (n09) view;
                    PremiumPreviewFragment.D0(i2, n09Var.f.a);
                    z09Var.t(new m09(eVar, (int) n09Var.f.a, false));
                    break;
                }
                break;
            default:
                fda fdaVar = (fda) obj;
                ArrayList arrayList = fdaVar.r;
                mca mcaVar = fdaVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!ztc.h(i2).p()) {
                        new m09(eVar, 24, true).show();
                        break;
                    } else {
                        long j = ((cda) arrayList.get(i)).a.h;
                        if (fdaVar.f(fdaVar.h == j ? null : ((cda) arrayList.get(i)).a)) {
                            int i3 = 0;
                            while (i3 < mcaVar.getChildCount()) {
                                if (mcaVar.getChildAt(i3) == view) {
                                    if (i3 <= 1) {
                                        mcaVar.C0(-cm.M(i3 == 0 ? 90.0f : 50.0f), 0, null);
                                    } else if (i3 >= mcaVar.getChildCount() - 2) {
                                        mcaVar.C0(cm.M(i3 == mcaVar.getChildCount() - 1 ? 80.0f : 50.0f), 0, null);
                                    }
                                }
                                i3++;
                            }
                            mcaVar.P(new l72((byte) 3));
                            if (fdaVar.h != j) {
                                fdaVar.h = j;
                                ((eda) view).a(true, true);
                                break;
                            } else {
                                fdaVar.h = 0L;
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
