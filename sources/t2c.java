// default package

import android.graphics.Point;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class t2c extends z6e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tw7 b;

    public /* synthetic */ t2c(tw7 tw7Var, byte b) {
        this.a = b;
        this.b = tw7Var;
    }

    @Override // z6e
    public final void a() {
        switch (this.a) {
            case 1:
                ((hyc) this.b).w.invalidate();
                break;
        }
    }

    @Override // z6e
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                Point point = bm.q;
                if ((point.x <= point.y) == (i <= i2)) {
                    ((k3c) this.b).z0.invalidate();
                    break;
                }
                break;
        }
    }
}
