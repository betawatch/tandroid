// default package

import android.os.Build;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class g00 extends fod {
    public final /* synthetic */ o00 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g00(o00 o00Var, l00 l00Var) {
        super(l00Var);
        this.g = o00Var;
    }

    @Override // fod
    public final void b(tod todVar) {
        if ((todVar.a.c() & 8) != 0) {
            o00 o00Var = this.g;
            o00Var.X = false;
            o00Var.b.removeCallbacks(o00Var.Y);
        }
        super.b(todVar);
    }

    @Override // fod
    public final void c(tod todVar) {
        o00 o00Var = this.g;
        e00 e00Var = o00Var.Y;
        l00 l00Var = o00Var.b;
        if (Build.VERSION.SDK_INT < 30 || (todVar.a.c() & 8) == 0) {
            return;
        }
        o00Var.X = true;
        l00Var.removeCallbacks(e00Var);
        l00Var.postDelayed(e00Var, 150L);
    }

    @Override // fod
    public final f5b e(tod todVar, f5b f5bVar) {
        if ((todVar.a.c() & 8) != 0) {
            o00 o00Var = this.g;
            o00Var.X = false;
            o00Var.b.removeCallbacks(o00Var.Y);
        }
        super.e(todVar, f5bVar);
        return f5bVar;
    }
}
