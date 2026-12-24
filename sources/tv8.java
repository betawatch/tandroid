// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tv8 implements ph9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tv8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override // ph9
    public final void e(int i, View view) {
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                yv8 yv8Var = (yv8) obj;
                if (view instanceof mv8) {
                    mv8 mv8Var = (mv8) view;
                    PremiumPreviewFragment.w0(i2, mv8Var.f.a);
                    yv8Var.t(new lv8(eVar, (int) mv8Var.f.a, false));
                    break;
                }
                break;
            default:
                k7a k7aVar = (k7a) obj;
                ArrayList arrayList = k7aVar.r;
                r6a r6aVar = k7aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!znc.h(i2).p()) {
                        new lv8(eVar, 24, true).show();
                        break;
                    } else {
                        long j = ((h7a) arrayList.get(i)).a.h;
                        if (k7aVar.f(k7aVar.h == j ? null : ((h7a) arrayList.get(i)).a)) {
                            int i3 = 0;
                            while (i3 < r6aVar.getChildCount()) {
                                if (r6aVar.getChildAt(i3) == view) {
                                    if (i3 <= 1) {
                                        r6aVar.C0(-bm.M(i3 == 0 ? 90.0f : 50.0f), 0, null);
                                    } else if (i3 >= r6aVar.getChildCount() - 2) {
                                        r6aVar.C0(bm.M(i3 == r6aVar.getChildCount() - 1 ? 80.0f : 50.0f), 0, null);
                                    }
                                }
                                i3++;
                            }
                            r6aVar.P(new d62((byte) 3));
                            if (k7aVar.h != j) {
                                k7aVar.h = j;
                                ((j7a) view).a(true, true);
                                break;
                            } else {
                                k7aVar.h = 0L;
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
