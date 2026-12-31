// default package

import android.graphics.Point;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class axe extends p2h {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ss7 b;

    public /* synthetic */ axe(ss7 ss7Var, byte b) {
        this.a = b;
        this.b = ss7Var;
    }

    @Override // p2h
    public final void a() {
        switch (this.a) {
            case 1:
                ((mtf) this.b).w.invalidate();
                break;
        }
    }

    @Override // p2h
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                Point point = pm.q;
                if ((point.x <= point.y) == (i <= i2)) {
                    ((kxe) this.b).C0.invalidate();
                    break;
                }
                break;
        }
    }
}
