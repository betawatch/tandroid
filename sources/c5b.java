// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class c5b extends FrameLayout implements as7 {
    public final qfc a;
    public final stb b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final b5b h;
    public i8c n;
    public String r;

    public c5b(Context context, boolean z, long j, int i, int i2, int i3, stb stbVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = stbVar;
        this.h = new b5b(i2, i, j, z);
        byte b = 29;
        qfc qfcVar = new qfc(context, i2, i3, true, new rn8(this, b), new xoa(this, (byte) 10), null, stbVar);
        this.a = qfcVar;
        addView(qfcVar, tye.c(-1.0f, -1));
        qfcVar.setOnScrollListener(new mu7(this, b));
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.A3;
        qfc qfcVar = this.a;
        if (i == i3) {
            qfcVar.g3.O(true);
            if (qfcVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < qfcVar.getChildCount(); i4++) {
                    if (!(qfcVar.getChildAt(i4) instanceof ln4)) {
                    }
                }
                return;
            }
            this.h.run();
            return;
        }
        if (i == es7.E3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                qfcVar.g3.O(true);
            }
        } else {
            if (i != es7.c4 || this.n == null || TextUtils.equals(this.r, c.D(this.c).y())) {
                return;
            }
            qfcVar.g3.O(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        long j = this.f;
        int i = this.c;
        if (j != 0) {
            es7.f(i).b(this, es7.E3);
        } else {
            es7.f(i).b(this, es7.A3);
            if (this.e) {
                es7.f(i).b(this, es7.c4);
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
            es7.f(i).n(this, es7.E3);
            return;
        }
        es7.f(i).n(this, es7.A3);
        if (this.e) {
            es7.f(i).n(this, es7.c4);
        }
    }
}
