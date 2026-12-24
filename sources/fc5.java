// default package

import android.os.Bundle;
import java.io.Serializable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fc5 implements vd, aqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gc5 b;

    public /* synthetic */ fc5(gc5 gc5Var, byte b) {
        this.a = b;
        this.b = gc5Var;
    }

    @Override // aqc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ykc ykcVar = (ykc) obj;
        gc5 gc5Var = this.b;
        if (gc5Var.c.h(ykcVar)) {
            return;
        }
        int i = ykcVar.d;
        if (i == 2 || ykcVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", gc5Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            gc5Var.presentFragment(new zv1(bundle));
            return;
        }
        if (i == 1) {
            gc5Var.r = !gc5Var.r;
            gc5Var.b.g3.O(true);
            gc5Var.Z(true);
        } else {
            if (i == 3) {
                a61 a61Var = gc5Var.c;
                gc5Var.s = true;
                a61Var.h = true;
                gc5Var.b.g3.O(true);
                gc5Var.Z(true);
                return;
            }
            if (i == 4) {
                a61 a61Var2 = gc5Var.c;
                gc5Var.s = false;
                a61Var2.h = false;
                gc5Var.b.g3.O(true);
                gc5Var.Z(true);
            }
        }
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        gc5 gc5Var = this.b;
        switch (b) {
            case 0:
                gc5Var.c0();
                break;
            default:
                gc5Var.finishFragment();
                break;
        }
    }
}
