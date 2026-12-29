// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jv8 implements qg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jv8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override // qg9
    public final void f(int i, View view) {
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                pv8 pv8Var = (pv8) obj;
                if (view instanceof ev8) {
                    ev8 ev8Var = (ev8) view;
                    PremiumPreviewFragment.D0(i2, ev8Var.f.a);
                    pv8Var.t(new dv8(eVar, (int) ev8Var.f.a, false));
                    break;
                }
                break;
            default:
                m6a m6aVar = (m6a) obj;
                ArrayList arrayList = m6aVar.r;
                le8 le8Var = m6aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!t9f.h(i2).p()) {
                        new dv8(eVar, 24, true).show();
                        break;
                    } else {
                        long j = ((j6a) arrayList.get(i)).a.h;
                        if (m6aVar.f(m6aVar.h == j ? null : ((j6a) arrayList.get(i)).a)) {
                            int i3 = 0;
                            while (i3 < le8Var.getChildCount()) {
                                if (le8Var.getChildAt(i3) == view) {
                                    if (i3 <= 1) {
                                        le8Var.C0(-nm.M(i3 == 0 ? 90.0f : 50.0f), 0, null);
                                    } else if (i3 >= le8Var.getChildCount() - 2) {
                                        le8Var.C0(nm.M(i3 == le8Var.getChildCount() - 1 ? 80.0f : 50.0f), 0, null);
                                    }
                                }
                                i3++;
                            }
                            le8Var.P(new c62((byte) 3));
                            if (m6aVar.h != j) {
                                m6aVar.h = j;
                                ((l6a) view).a(true, true);
                                break;
                            } else {
                                m6aVar.h = 0L;
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
