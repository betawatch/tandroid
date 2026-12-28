// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class p7b extends FrameLayout implements uv7 {
    public final t4f a;
    public final wie b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final n7b h;
    public nxe n;
    public String r;

    public p7b(Context context, boolean z, long j, int i, int i2, int i3, wie wieVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = wieVar;
        this.h = new n7b(i2, i, j, z);
        t4f t4fVar = new t4f(context, i2, i3, true, new o7b(this, (byte) 0), new saa(this, (byte) 16), null, wieVar);
        this.a = t4fVar;
        addView(t4fVar, nqh.c(-1.0f, -1));
        t4fVar.setOnScrollListener(new hsa(this, (byte) 5));
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.F3;
        t4f t4fVar = this.a;
        if (i == i3) {
            t4fVar.j3.O(true);
            if (t4fVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < t4fVar.getChildCount(); i4++) {
                    if (!(t4fVar.getChildAt(i4) instanceof kp4)) {
                    }
                }
                return;
            }
            this.h.run();
            return;
        }
        if (i == yv7.J3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                t4fVar.j3.O(true);
            }
        } else {
            if (i != yv7.i4 || this.n == null || TextUtils.equals(this.r, c.F(this.c).A())) {
                return;
            }
            t4fVar.j3.O(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        long j = this.f;
        int i = this.c;
        if (j != 0) {
            yv7.f(i).b(this, yv7.J3);
        } else {
            yv7.f(i).b(this, yv7.F3);
            if (this.e) {
                yv7.f(i).b(this, yv7.i4);
            }
        }
        this.a.j3.O(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        long j = this.f;
        int i = this.c;
        if (j != 0) {
            yv7.f(i).n(this, yv7.J3);
            return;
        }
        yv7.f(i).n(this, yv7.F3);
        if (this.e) {
            yv7.f(i).n(this, yv7.i4);
        }
    }
}
