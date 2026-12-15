// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class h9b extends FrameLayout implements ov7 {
    public final yjc a;
    public final ayb b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final f9b h;
    public scc n;
    public String r;

    public h9b(Context context, boolean z, long j, int i, int i2, int i3, ayb aybVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = aybVar;
        this.h = new f9b(i2, i, j, z);
        yjc yjcVar = new yjc(context, i2, i3, true, new g9b(this, (byte) 0), new npa(this, (byte) 11), null, aybVar);
        this.a = yjcVar;
        addView(yjcVar, j3f.c(-1.0f, -1));
        yjcVar.setOnScrollListener(new o8b(this, (byte) 1));
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = sv7.C3;
        yjc yjcVar = this.a;
        if (i == i3) {
            yjcVar.h3.O(true);
            if (yjcVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < yjcVar.getChildCount(); i4++) {
                    if (!(yjcVar.getChildAt(i4) instanceof ro4)) {
                    }
                }
                return;
            }
            this.h.run();
            return;
        }
        if (i == sv7.G3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                yjcVar.h3.O(true);
            }
        } else {
            if (i != sv7.e4 || this.n == null || TextUtils.equals(this.r, c.D(this.c).y())) {
                return;
            }
            yjcVar.h3.O(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        long j = this.f;
        int i = this.c;
        if (j != 0) {
            sv7.f(i).b(this, sv7.G3);
        } else {
            sv7.f(i).b(this, sv7.C3);
            if (this.e) {
                sv7.f(i).b(this, sv7.e4);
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
            sv7.f(i).n(this, sv7.G3);
            return;
        }
        sv7.f(i).n(this, sv7.C3);
        if (this.e) {
            sv7.f(i).n(this, sv7.e4);
        }
    }
}
