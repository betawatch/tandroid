// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class q7b extends FrameLayout implements nu7 {
    public final whc a;
    public final ewb b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final o7b h;
    public qac n;
    public String r;

    public q7b(Context context, boolean z, long j, int i, int i2, int i3, ewb ewbVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = ewbVar;
        this.h = new o7b(i2, i, j, z);
        whc whcVar = new whc(context, i2, i3, true, new p7b(this, (byte) 0), new una(this, (byte) 12), null, ewbVar);
        this.a = whcVar;
        addView(whcVar, b1f.c(-1.0f, -1));
        whcVar.setOnScrollListener(new y6b(this, (byte) 1));
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ru7.C3;
        whc whcVar = this.a;
        if (i == i3) {
            whcVar.h3.O(true);
            if (whcVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < whcVar.getChildCount(); i4++) {
                    if (!(whcVar.getChildAt(i4) instanceof ao4)) {
                    }
                }
                return;
            }
            this.h.run();
            return;
        }
        if (i == ru7.G3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                whcVar.h3.O(true);
            }
        } else {
            if (i != ru7.e4 || this.n == null || TextUtils.equals(this.r, c.D(this.c).y())) {
                return;
            }
            whcVar.h3.O(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        long j = this.f;
        int i = this.c;
        if (j != 0) {
            ru7.f(i).b(this, ru7.G3);
        } else {
            ru7.f(i).b(this, ru7.C3);
            if (this.e) {
                ru7.f(i).b(this, ru7.e4);
            }
        }
        this.a.h3.O(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        long j = this.f;
        int i = this.c;
        if (j != 0) {
            ru7.f(i).n(this, ru7.G3);
            return;
        }
        ru7.f(i).n(this, ru7.C3);
        if (this.e) {
            ru7.f(i).n(this, ru7.e4);
        }
    }
}
