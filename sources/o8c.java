// default package

import android.graphics.Point;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class o8c extends nee {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r18 b;

    public /* synthetic */ o8c(r18 r18Var, byte b) {
        this.a = b;
        this.b = r18Var;
    }

    @Override // nee
    public final void a() {
        switch (this.a) {
            case 1:
                ((i5d) this.b).w.invalidate();
                break;
        }
    }

    @Override // nee
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                Point point = cm.q;
                if ((point.x <= point.y) == (i <= i2)) {
                    ((f9c) this.b).C0.invalidate();
                    break;
                }
                break;
        }
    }
}
