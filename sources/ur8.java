// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ur8 implements hd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ur8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override // hd9
    public final void c(int i, View view) {
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                zr8 zr8Var = (zr8) obj;
                if (view instanceof nr8) {
                    nr8 nr8Var = (nr8) view;
                    PremiumPreviewFragment.v0(i2, nr8Var.f.a);
                    zr8Var.t(new mr8(eVar, (int) nr8Var.f.a, false));
                    break;
                }
                break;
            default:
                g3a g3aVar = (g3a) obj;
                ArrayList arrayList = g3aVar.r;
                y2a y2aVar = g3aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!nic.h(i2).p()) {
                        new mr8(eVar, 24, true).show();
                        break;
                    } else {
                        long j = ((d3a) arrayList.get(i)).a.h;
                        if (g3aVar.f(g3aVar.h == j ? null : ((d3a) arrayList.get(i)).a)) {
                            int i3 = 0;
                            while (i3 < y2aVar.getChildCount()) {
                                if (y2aVar.getChildAt(i3) == view) {
                                    if (i3 <= 1) {
                                        y2aVar.A0(-pl.M(i3 == 0 ? 90.0f : 50.0f), 0, null);
                                    } else if (i3 >= y2aVar.getChildCount() - 2) {
                                        y2aVar.A0(pl.M(i3 == y2aVar.getChildCount() - 1 ? 80.0f : 50.0f), 0, null);
                                    }
                                }
                                i3++;
                            }
                            y2aVar.N(new d62((byte) 3));
                            if (g3aVar.h != j) {
                                g3aVar.h = j;
                                ((f3a) view).a(true, true);
                                break;
                            } else {
                                g3aVar.h = 0L;
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
