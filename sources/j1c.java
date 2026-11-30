// default package

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j1c implements rz1, od7, it7, c99 {
    public final /* synthetic */ k2c a;

    public /* synthetic */ j1c(k2c k2cVar) {
        this.a = k2cVar;
    }

    @Override // it7
    public final i5d S(View view, i5d i5dVar) {
        int i = i5dVar.a.f(519).d;
        k2c k2cVar = this.a;
        k2cVar.h1 = i;
        f2c f2cVar = k2cVar.s0;
        if (f2cVar != null) {
            f2cVar.setPadding(0, 0, 0, i);
        }
        l0c l0cVar = k2cVar.n;
        if (l0cVar != null) {
            ((TextView) l0cVar.d).setTranslationY((-k2cVar.h1) - k2cVar.g1);
        }
        k2cVar.h.setTranslationY(((-k2cVar.Y0) - k2cVar.h1) - k2cVar.g1);
        k2cVar.B0();
        return i5d.b;
    }

    @Override // od7
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.J0(tL_error);
    }

    @Override // c99
    public final boolean d(float f, float f2, int i, View view) {
        return this.a.I0(view, f);
    }

    @Override // rz1
    public final void g(boolean z, boolean z2) {
        k2c k2cVar = this.a;
        k2cVar.V0.j(k2cVar.S0.b(), z, z2);
    }

    @Override // c99
    public final void f() {
    }

    @Override // c99
    public final void h(float f) {
    }
}
