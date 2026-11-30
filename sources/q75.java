// default package

import android.os.Bundle;
import java.io.Serializable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q75 implements fd, lgc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r75 b;

    public /* synthetic */ q75(r75 r75Var, byte b) {
        this.a = b;
        this.b = r75Var;
    }

    @Override // lgc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        acc accVar = (acc) obj;
        r75 r75Var = this.b;
        if (r75Var.c.h(accVar)) {
            return;
        }
        int i = accVar.d;
        if (i == 2 || accVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", r75Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            r75Var.presentFragment(new cv1(bundle));
            return;
        }
        if (i == 1) {
            r75Var.r = !r75Var.r;
            r75Var.b.g3.O(true);
            r75Var.Y(true);
        } else {
            if (i == 3) {
                v41 v41Var = r75Var.c;
                r75Var.s = true;
                v41Var.h = true;
                r75Var.b.g3.O(true);
                r75Var.Y(true);
                return;
            }
            if (i == 4) {
                v41 v41Var2 = r75Var.c;
                r75Var.s = false;
                v41Var2.h = false;
                r75Var.b.g3.O(true);
                r75Var.Y(true);
            }
        }
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        r75 r75Var = this.b;
        switch (b) {
            case 0:
                r75Var.b0();
                break;
            default:
                r75Var.finishFragment();
                break;
        }
    }
}
