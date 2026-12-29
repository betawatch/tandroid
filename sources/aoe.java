// default package

import android.graphics.Point;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class aoe extends uug {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ax7 b;

    public /* synthetic */ aoe(ax7 ax7Var, byte b) {
        this.a = b;
        this.b = ax7Var;
    }

    @Override // uug
    public final void a() {
        switch (this.a) {
            case 1:
                ((jlf) this.b).w.invalidate();
                break;
        }
    }

    @Override // uug
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                Point point = nm.q;
                if ((point.x <= point.y) == (i <= i2)) {
                    ((ooe) this.b).C0.invalidate();
                    break;
                }
                break;
        }
    }
}
