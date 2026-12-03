// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class b5b extends FrameLayout implements zr7 {
    public final pfc a;
    public final rtb b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final a5b h;
    public h8c n;
    public String r;

    public b5b(Context context, boolean z, long j, int i, int i2, int i3, rtb rtbVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = rtbVar;
        this.h = new a5b(i2, i, j, z);
        byte b = 29;
        pfc pfcVar = new pfc(context, i2, i3, true, new qn8(this, b), new woa(this, (byte) 10), null, rtbVar);
        this.a = pfcVar;
        addView(pfcVar, sye.c(-1.0f, -1));
        pfcVar.setOnScrollListener(new lu7(this, b));
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ds7.A3;
        pfc pfcVar = this.a;
        if (i == i3) {
            pfcVar.g3.O(true);
            if (pfcVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < pfcVar.getChildCount(); i4++) {
                    if (!(pfcVar.getChildAt(i4) instanceof kn4)) {
                    }
                }
                return;
            }
            this.h.run();
            return;
        }
        if (i == ds7.E3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                pfcVar.g3.O(true);
            }
        } else {
            if (i != ds7.c4 || this.n == null || TextUtils.equals(this.r, c.D(this.c).y())) {
                return;
            }
            pfcVar.g3.O(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        long j = this.f;
        int i = this.c;
        if (j != 0) {
            ds7.f(i).b(this, ds7.E3);
        } else {
            ds7.f(i).b(this, ds7.A3);
            if (this.e) {
                ds7.f(i).b(this, ds7.c4);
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
            ds7.f(i).n(this, ds7.E3);
            return;
        }
        ds7.f(i).n(this, ds7.A3);
        if (this.e) {
            ds7.f(i).n(this, ds7.c4);
        }
    }
}
