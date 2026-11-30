// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class le2 implements wsb {
    public boolean a = false;
    public final /* synthetic */ ye2 b;

    public le2(ye2 ye2Var) {
        this.b = ye2Var;
    }

    @Override // wsb
    public final void a(float f) {
        ArrayList arrayList;
        ye2 ye2Var = this.b;
        we2 we2Var = ye2Var.q1;
        if (f == 0.0f && !this.a) {
            if (we2Var != null && (arrayList = we2Var.d) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((xe2) obj).c = ye2Var.G1 ? 1 : 0;
                }
            }
            if (!ye2Var.I1) {
                for (int i2 = 0; i2 < we2Var.b(); i2++) {
                    ((xe2) we2Var.d.get(i2)).getClass();
                }
            }
            this.a = true;
        }
        p59 p59Var = ye2Var.y1;
        int i3 = xrb.Fi;
        int v0 = xrb.v0(i3, ye2Var.J0);
        ye2Var.d2 = v0;
        p59Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
        ye2Var.y0(xrb.v0(xrb.a7, ye2Var.J0));
        if (ye2Var.I1) {
            for (int i4 = 0; i4 < we2Var.b(); i4++) {
                ((xe2) we2Var.d.get(i4)).getClass();
            }
        }
        if (f == 1.0f && this.a) {
            ye2Var.I1 = false;
            this.a = false;
        }
        ye2Var.U0();
        st stVar = ye2Var.S1;
        if (stVar != null) {
            int M = hl.M(0.0f);
            int v02 = xrb.v0(xrb.d6, ye2Var.J0);
            int o = fn2.o(xrb.v0(i3, ye2Var.J0), 76);
            stVar.setBackground(xrb.i0(M, M, M, M, v02, o, o));
        }
        in inVar = ye2Var.T1;
        if (inVar != null) {
            inVar.setTextColor(xrb.v0(i3, ye2Var.J0));
        }
        int v03 = xrb.v0(xrb.h5, ye2Var.J0);
        ye2Var.e2 = v03;
        ye2Var.t0(v03);
    }

    @Override // wsb
    public final void b() {
        this.b.I0();
    }
}
