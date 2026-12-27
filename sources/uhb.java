// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class uhb extends FrameLayout implements m28 {
    public final qce a;
    public final bqd b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final shb h;
    public z4e n;
    public String r;

    public uhb(Context context, boolean z, long j, int i, int i2, int i3, bqd bqdVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = bqdVar;
        this.h = new shb(i2, i, j, z);
        qce qceVar = new qce(context, i2, i3, true, new thb(this, (byte) 0), new vja(this, (byte) 16), null, bqdVar);
        this.a = qceVar;
        addView(qceVar, hyg.c(-1.0f, -1));
        qceVar.setOnScrollListener(new obb(this, (byte) 2));
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = q28.F3;
        qce qceVar = this.a;
        if (i == i3) {
            qceVar.j3.O(true);
            if (qceVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < qceVar.getChildCount(); i4++) {
                    if (!(qceVar.getChildAt(i4) instanceof ht4)) {
                    }
                }
                return;
            }
            this.h.run();
            return;
        }
        if (i == q28.J3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                qceVar.j3.O(true);
            }
        } else {
            if (i != q28.i4 || this.n == null || TextUtils.equals(this.r, c.F(this.c).A())) {
                return;
            }
            qceVar.j3.O(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        long j = this.f;
        int i = this.c;
        if (j != 0) {
            q28.f(i).b(this, q28.J3);
        } else {
            q28.f(i).b(this, q28.F3);
            if (this.e) {
                q28.f(i).b(this, q28.i4);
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
            q28.f(i).n(this, q28.J3);
            return;
        }
        q28.f(i).n(this, q28.F3);
        if (this.e) {
            q28.f(i).n(this, q28.i4);
        }
    }
}
