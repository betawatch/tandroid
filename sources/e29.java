// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e29 implements co9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e29(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override // co9
    public final void e(int i, View view) {
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                j29 j29Var = (j29) obj;
                if (view instanceof x19) {
                    x19 x19Var = (x19) view;
                    PremiumPreviewFragment.D0(i2, x19Var.f.a);
                    j29Var.t(new w19(eVar, (int) x19Var.f.a, false));
                    break;
                }
                break;
            default:
                mea meaVar = (mea) obj;
                ArrayList arrayList = meaVar.r;
                tda tdaVar = meaVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!mfe.h(i2).p()) {
                        new w19(eVar, 24, true).show();
                        break;
                    } else {
                        long j = ((jea) arrayList.get(i)).a.h;
                        if (meaVar.f(meaVar.h == j ? null : ((jea) arrayList.get(i)).a)) {
                            int i3 = 0;
                            while (i3 < tdaVar.getChildCount()) {
                                if (tdaVar.getChildAt(i3) == view) {
                                    if (i3 <= 1) {
                                        tdaVar.C0(-an.M(i3 == 0 ? 90.0f : 50.0f), 0, null);
                                    } else if (i3 >= tdaVar.getChildCount() - 2) {
                                        tdaVar.C0(an.M(i3 == tdaVar.getChildCount() - 1 ? 80.0f : 50.0f), 0, null);
                                    }
                                }
                                i3++;
                            }
                            tdaVar.P(new b82((byte) 3));
                            if (meaVar.h != j) {
                                meaVar.h = j;
                                ((lea) view).a(true, true);
                                break;
                            } else {
                                meaVar.h = 0L;
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
