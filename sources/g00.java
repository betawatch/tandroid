// default package

import android.os.Build;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class g00 extends ppd {
    public final /* synthetic */ o00 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g00(o00 o00Var, l00 l00Var) {
        super(l00Var);
        this.g = o00Var;
    }

    @Override // ppd
    public final void b(cqd cqdVar) {
        if ((cqdVar.a.c() & 8) != 0) {
            o00 o00Var = this.g;
            o00Var.X = false;
            o00Var.b.removeCallbacks(o00Var.Y);
        }
        super.b(cqdVar);
    }

    @Override // ppd
    public final void c(cqd cqdVar) {
        o00 o00Var = this.g;
        e00 e00Var = o00Var.Y;
        l00 l00Var = o00Var.b;
        if (Build.VERSION.SDK_INT < 30 || (cqdVar.a.c() & 8) == 0) {
            return;
        }
        o00Var.X = true;
        l00Var.removeCallbacks(e00Var);
        l00Var.postDelayed(e00Var, 150L);
    }

    @Override // ppd
    public final e6b e(cqd cqdVar, e6b e6bVar) {
        if ((cqdVar.a.c() & 8) != 0) {
            o00 o00Var = this.g;
            o00Var.X = false;
            o00Var.b.removeCallbacks(o00Var.Y);
        }
        super.e(cqdVar, e6bVar);
        return e6bVar;
    }
}
