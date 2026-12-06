// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class bs8 implements qd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bs8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override // qd9
    public final void d(int i, View view) {
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                gs8 gs8Var = (gs8) obj;
                if (view instanceof ur8) {
                    ur8 ur8Var = (ur8) view;
                    PremiumPreviewFragment.v0(i2, ur8Var.f.a);
                    gs8Var.u(new tr8(eVar, (int) ur8Var.f.a, false));
                    break;
                }
                break;
            default:
                r3a r3aVar = (r3a) obj;
                ArrayList arrayList = r3aVar.r;
                j3a j3aVar = r3aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!uic.h(i2).p()) {
                        new tr8(eVar, 24, true).show();
                        break;
                    } else {
                        long j = ((o3a) arrayList.get(i)).a.h;
                        if (r3aVar.f(r3aVar.h == j ? null : ((o3a) arrayList.get(i)).a)) {
                            int i3 = 0;
                            while (i3 < j3aVar.getChildCount()) {
                                if (j3aVar.getChildAt(i3) == view) {
                                    if (i3 <= 1) {
                                        j3aVar.A0(-ul.M(i3 == 0 ? 90.0f : 50.0f), 0, null);
                                    } else if (i3 >= j3aVar.getChildCount() - 2) {
                                        j3aVar.A0(ul.M(i3 == j3aVar.getChildCount() - 1 ? 80.0f : 50.0f), 0, null);
                                    }
                                }
                                i3++;
                            }
                            j3aVar.N(new i62((byte) 3));
                            if (r3aVar.h != j) {
                                r3aVar.h = j;
                                ((q3a) view).a(true, true);
                                break;
                            } else {
                                r3aVar.h = 0L;
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
