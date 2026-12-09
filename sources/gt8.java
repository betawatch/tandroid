// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gt8 implements ve9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gt8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override // ve9
    public final void d(int i, View view) {
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                lt8 lt8Var = (lt8) obj;
                if (view instanceof zs8) {
                    zs8 zs8Var = (zs8) view;
                    PremiumPreviewFragment.v0(i2, zs8Var.f.a);
                    lt8Var.u(new ys8(eVar, (int) zs8Var.f.a, false));
                    break;
                }
                break;
            default:
                m4a m4aVar = (m4a) obj;
                ArrayList arrayList = m4aVar.r;
                t3a t3aVar = m4aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!njc.h(i2).p()) {
                        new ys8(eVar, 24, true).show();
                        break;
                    } else {
                        long j = ((j4a) arrayList.get(i)).a.h;
                        if (m4aVar.f(m4aVar.h == j ? null : ((j4a) arrayList.get(i)).a)) {
                            int i3 = 0;
                            while (i3 < t3aVar.getChildCount()) {
                                if (t3aVar.getChildAt(i3) == view) {
                                    if (i3 <= 1) {
                                        t3aVar.A0(-bm.M(i3 == 0 ? 90.0f : 50.0f), 0, null);
                                    } else if (i3 >= t3aVar.getChildCount() - 2) {
                                        t3aVar.A0(bm.M(i3 == t3aVar.getChildCount() - 1 ? 80.0f : 50.0f), 0, null);
                                    }
                                }
                                i3++;
                            }
                            t3aVar.N(new m62((byte) 3));
                            if (m4aVar.h != j) {
                                m4aVar.h = j;
                                ((l4a) view).a(true, true);
                                break;
                            } else {
                                m4aVar.h = 0L;
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
