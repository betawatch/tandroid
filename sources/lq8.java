// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lq8 implements ac9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lq8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override // ac9
    public final void c(int i, View view) {
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                qq8 qq8Var = (qq8) obj;
                if (view instanceof eq8) {
                    eq8 eq8Var = (eq8) view;
                    PremiumPreviewFragment.v0(i2, eq8Var.f.a);
                    qq8Var.t(new dq8(eVar, (int) eq8Var.f.a, false));
                    break;
                }
                break;
            default:
                a2a a2aVar = (a2a) obj;
                ArrayList arrayList = a2aVar.r;
                s1a s1aVar = a2aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!ygc.h(i2).p()) {
                        new dq8(eVar, 24, true).show();
                        break;
                    } else {
                        long j = ((x1a) arrayList.get(i)).a.h;
                        if (a2aVar.f(a2aVar.h == j ? null : ((x1a) arrayList.get(i)).a)) {
                            int i3 = 0;
                            while (i3 < s1aVar.getChildCount()) {
                                if (s1aVar.getChildAt(i3) == view) {
                                    if (i3 <= 1) {
                                        s1aVar.A0(-pl.M(i3 == 0 ? 90.0f : 50.0f), 0, null);
                                    } else if (i3 >= s1aVar.getChildCount() - 2) {
                                        s1aVar.A0(pl.M(i3 == s1aVar.getChildCount() - 1 ? 80.0f : 50.0f), 0, null);
                                    }
                                }
                                i3++;
                            }
                            s1aVar.N(new e62((byte) 3));
                            if (a2aVar.h != j) {
                                a2aVar.h = j;
                                ((z1a) view).a(true, true);
                                break;
                            } else {
                                a2aVar.h = 0L;
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
