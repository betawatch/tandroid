// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t91 extends v81 {
    public final /* synthetic */ u91 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t91(u91 u91Var, Context context) {
        super(context, 11, v81.d0, 0, v81.e0);
        this.i0 = u91Var;
    }

    @Override // v81
    public final void c(int i, boolean z) {
        w91 w91Var = (w91) this.i0.f;
        if (!z) {
            w91Var.b.u1();
            return;
        }
        int i2 = -1;
        if (i == 8) {
            i = -1;
        }
        int i3 = 0;
        while (true) {
            if (i3 < w91Var.j0.size()) {
                r91 r91Var = (r91) w91Var.j0.get(i3);
                if (r91Var != null && r91Var.a == 11 && r91Var.f == i) {
                    i2 = i3;
                    break;
                }
                i3++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            w91Var.b.l1(new uf(i2, (byte) 3), 0, true);
        } else {
            w91Var.b.u1();
        }
    }
}
