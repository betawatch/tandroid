// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j03 implements kt4, lw7 {
    public final /* synthetic */ o03 a;

    public /* synthetic */ j03(o03 o03Var) {
        this.a = o03Var;
    }

    @Override // kt4
    public final void a(int i) {
        int min = Math.min(i, ol.M(144.0f));
        if (i > 0) {
            min -= ol.M(8.0f);
        }
        o03 o03Var = this.a;
        if (o03Var.c2 != min) {
            o03Var.c2 = min;
            o03Var.O1.a(min);
            o03Var.Y1.postOnAnimation(new be2(o03Var, (byte) 20));
        }
    }

    @Override // lw7
    public final e9d p0(View view, e9d e9dVar) {
        WindowInsets g = e9dVar.g();
        o03 o03Var = this.a;
        o03Var.m0(g);
        o03Var.P1.a(e9dVar.a.f(8).d > 0, true);
        return e9d.b;
    }
}
