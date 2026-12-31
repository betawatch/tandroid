// default package

import android.os.Build;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lz extends oag {
    public final /* synthetic */ tz g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz(tz tzVar, qz qzVar) {
        super(qzVar);
        this.g = tzVar;
    }

    @Override // oag
    public final void b(bbg bbgVar) {
        if ((bbgVar.a.c() & 8) != 0) {
            tz tzVar = this.g;
            tzVar.X = false;
            tzVar.b.removeCallbacks(tzVar.Y);
        }
        super.b(bbgVar);
    }

    @Override // oag
    public final void c(bbg bbgVar) {
        tz tzVar = this.g;
        jz jzVar = tzVar.Y;
        qz qzVar = tzVar.b;
        if (Build.VERSION.SDK_INT < 30 || (bbgVar.a.c() & 8) == 0) {
            return;
        }
        tzVar.X = true;
        qzVar.removeCallbacks(jzVar);
        qzVar.postDelayed(jzVar, 150L);
    }

    @Override // oag
    public final xc9 e(bbg bbgVar, xc9 xc9Var) {
        if ((bbgVar.a.c() & 8) != 0) {
            tz tzVar = this.g;
            tzVar.X = false;
            tzVar.b.removeCallbacks(tzVar.Y);
        }
        super.e(bbgVar, xc9Var);
        return xc9Var;
    }
}
