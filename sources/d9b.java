// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class d9b extends FrameLayout implements kv7 {
    public final pjc a;
    public final rxb b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final b9b h;
    public jcc n;
    public String r;

    public d9b(Context context, boolean z, long j, int i, int i2, int i3, rxb rxbVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = rxbVar;
        this.h = new b9b(i2, i, j, z);
        pjc pjcVar = new pjc(context, i2, i3, true, new c9b(this, (byte) 0), new jpa(this, (byte) 11), null, rxbVar);
        this.a = pjcVar;
        addView(pjcVar, x2f.c(-1.0f, -1));
        pjcVar.setOnScrollListener(new k8b(this, (byte) 1));
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ov7.C3;
        pjc pjcVar = this.a;
        if (i == i3) {
            pjcVar.h3.O(true);
            if (pjcVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < pjcVar.getChildCount(); i4++) {
                    if (!(pjcVar.getChildAt(i4) instanceof oo4)) {
                    }
                }
                return;
            }
            this.h.run();
            return;
        }
        if (i == ov7.G3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                pjcVar.h3.O(true);
            }
        } else {
            if (i != ov7.e4 || this.n == null || TextUtils.equals(this.r, c.D(this.c).y())) {
                return;
            }
            pjcVar.h3.O(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        long j = this.f;
        int i = this.c;
        if (j != 0) {
            ov7.f(i).b(this, ov7.G3);
        } else {
            ov7.f(i).b(this, ov7.C3);
            if (this.e) {
                ov7.f(i).b(this, ov7.e4);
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
            ov7.f(i).n(this, ov7.G3);
            return;
        }
        ov7.f(i).n(this, ov7.C3);
        if (this.e) {
            ov7.f(i).n(this, ov7.e4);
        }
    }
}
