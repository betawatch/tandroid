// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class i19 implements in9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;
    public final /* synthetic */ Object d;

    public /* synthetic */ i19(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override // in9
    public final void d(int i, View view) {
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                n19 n19Var = (n19) obj;
                if (view instanceof b19) {
                    b19 b19Var = (b19) view;
                    PremiumPreviewFragment.D0(i2, b19Var.f.a);
                    n19Var.t(new a19(eVar, (int) b19Var.f.a, false));
                    break;
                }
                break;
            default:
                uda udaVar = (uda) obj;
                ArrayList arrayList = udaVar.r;
                bda bdaVar = udaVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!yuc.h(i2).p()) {
                        new a19(eVar, 24, true).show();
                        break;
                    } else {
                        long j = ((rda) arrayList.get(i)).a.h;
                        if (udaVar.f(udaVar.h == j ? null : ((rda) arrayList.get(i)).a)) {
                            int i3 = 0;
                            while (i3 < bdaVar.getChildCount()) {
                                if (bdaVar.getChildAt(i3) == view) {
                                    if (i3 <= 1) {
                                        bdaVar.C0(-cn.M(i3 == 0 ? 90.0f : 50.0f), 0, null);
                                    } else if (i3 >= bdaVar.getChildCount() - 2) {
                                        bdaVar.C0(cn.M(i3 == bdaVar.getChildCount() - 1 ? 80.0f : 50.0f), 0, null);
                                    }
                                }
                                i3++;
                            }
                            bdaVar.P(new g82((byte) 3));
                            if (udaVar.h != j) {
                                udaVar.h = j;
                                ((tda) view).a(true, true);
                                break;
                            } else {
                                udaVar.h = 0L;
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
