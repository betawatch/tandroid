// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cu8 implements uf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cu8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override // uf9
    public final void c(int i, View view) {
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                hu8 hu8Var = (hu8) obj;
                if (view instanceof vt8) {
                    vt8 vt8Var = (vt8) view;
                    PremiumPreviewFragment.w0(i2, vt8Var.f.a);
                    hu8Var.t(new ut8(eVar, (int) vt8Var.f.a, false));
                    break;
                }
                break;
            default:
                o5a o5aVar = (o5a) obj;
                ArrayList arrayList = o5aVar.r;
                zc9 zc9Var = o5aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!ilc.h(i2).p()) {
                        new ut8(eVar, 24, true).show();
                        break;
                    } else {
                        long j = ((l5a) arrayList.get(i)).a.h;
                        if (o5aVar.f(o5aVar.h == j ? null : ((l5a) arrayList.get(i)).a)) {
                            int i3 = 0;
                            while (i3 < zc9Var.getChildCount()) {
                                if (zc9Var.getChildAt(i3) == view) {
                                    if (i3 <= 1) {
                                        zc9Var.B0(-bm.M(i3 == 0 ? 90.0f : 50.0f), 0, null);
                                    } else if (i3 >= zc9Var.getChildCount() - 2) {
                                        zc9Var.B0(bm.M(i3 == zc9Var.getChildCount() - 1 ? 80.0f : 50.0f), 0, null);
                                    }
                                }
                                i3++;
                            }
                            zc9Var.O(new j62((byte) 3));
                            if (o5aVar.h != j) {
                                o5aVar.h = j;
                                ((n5a) view).a(true, true);
                                break;
                            } else {
                                o5aVar.h = 0L;
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
