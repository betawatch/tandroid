// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class e3b extends FrameLayout implements hq7 {
    public final odc a;
    public final trb b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final d3b h;
    public i6c n;
    public String r;

    public e3b(Context context, boolean z, long j, int i, int i2, int i3, trb trbVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = trbVar;
        this.h = new d3b(i2, i, j, z);
        odc odcVar = new odc(context, i2, i3, true, new wl8(this, (byte) 29), new bna(this, (byte) 10), null, trbVar);
        this.a = odcVar;
        addView(odcVar, rwe.c(-1.0f, -1));
        odcVar.setOnScrollListener(new jc8(this, (byte) 28));
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = lq7.A3;
        odc odcVar = this.a;
        if (i == i3) {
            odcVar.g3.O(true);
            if (odcVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < odcVar.getChildCount(); i4++) {
                    if (!(odcVar.getChildAt(i4) instanceof ul4)) {
                    }
                }
                return;
            }
            this.h.run();
            return;
        }
        if (i == lq7.E3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                odcVar.g3.O(true);
            }
        } else {
            if (i != lq7.c4 || this.n == null || TextUtils.equals(this.r, c.D(this.c).y())) {
                return;
            }
            odcVar.g3.O(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        long j = this.f;
        int i = this.c;
        if (j != 0) {
            lq7.f(i).b(this, lq7.E3);
        } else {
            lq7.f(i).b(this, lq7.A3);
            if (this.e) {
                lq7.f(i).b(this, lq7.c4);
            }
        }
        this.a.g3.O(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        long j = this.f;
        int i = this.c;
        if (j != 0) {
            lq7.f(i).n(this, lq7.E3);
            return;
        }
        lq7.f(i).n(this, lq7.A3);
        if (this.e) {
            lq7.f(i).n(this, lq7.c4);
        }
    }
}
