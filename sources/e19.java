// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e19 implements dn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e19(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override // dn9
    public final void e(int i, View view) {
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                j19 j19Var = (j19) obj;
                if (view instanceof x09) {
                    x09 x09Var = (x09) view;
                    PremiumPreviewFragment.D0(i2, x09Var.f.a);
                    j19Var.t(new w09(eVar, (int) x09Var.f.a, false));
                    break;
                }
                break;
            default:
                nda ndaVar = (nda) obj;
                ArrayList arrayList = ndaVar.r;
                uca ucaVar = ndaVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!aee.h(i2).p()) {
                        new w09(eVar, 24, true).show();
                        break;
                    } else {
                        long j = ((kda) arrayList.get(i)).a.h;
                        if (ndaVar.f(ndaVar.h == j ? null : ((kda) arrayList.get(i)).a)) {
                            int i3 = 0;
                            while (i3 < ucaVar.getChildCount()) {
                                if (ucaVar.getChildAt(i3) == view) {
                                    if (i3 <= 1) {
                                        ucaVar.C0(-an.M(i3 == 0 ? 90.0f : 50.0f), 0, null);
                                    } else if (i3 >= ucaVar.getChildCount() - 2) {
                                        ucaVar.C0(an.M(i3 == ucaVar.getChildCount() - 1 ? 80.0f : 50.0f), 0, null);
                                    }
                                }
                                i3++;
                            }
                            ucaVar.P(new a82((byte) 3));
                            if (ndaVar.h != j) {
                                ndaVar.h = j;
                                ((mda) view).a(true, true);
                                break;
                            } else {
                                ndaVar.h = 0L;
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
