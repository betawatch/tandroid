// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class i4b extends FrameLayout implements jr7 {
    public final tec a;
    public final ysb b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final h4b h;
    public n7c n;
    public String r;

    public i4b(Context context, boolean z, long j, int i, int i2, int i3, ysb ysbVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = ysbVar;
        this.h = new h4b(i2, i, j, z);
        byte b = 29;
        tec tecVar = new tec(context, i2, i3, true, new bn8(this, b), new cla(this, (byte) 11), null, ysbVar);
        this.a = tecVar;
        addView(tecVar, uxe.c(-1.0f, -1));
        tecVar.setOnScrollListener(new vt7(this, b));
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = nr7.A3;
        tec tecVar = this.a;
        if (i == i3) {
            tecVar.g3.O(true);
            if (tecVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < tecVar.getChildCount(); i4++) {
                    if (!(tecVar.getChildAt(i4) instanceof sm4)) {
                    }
                }
                return;
            }
            this.h.run();
            return;
        }
        if (i == nr7.E3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                tecVar.g3.O(true);
            }
        } else {
            if (i != nr7.c4 || this.n == null || TextUtils.equals(this.r, c.D(this.c).y())) {
                return;
            }
            tecVar.g3.O(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        long j = this.f;
        int i = this.c;
        if (j != 0) {
            nr7.f(i).b(this, nr7.E3);
        } else {
            nr7.f(i).b(this, nr7.A3);
            if (this.e) {
                nr7.f(i).b(this, nr7.c4);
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
            nr7.f(i).n(this, nr7.E3);
            return;
        }
        nr7.f(i).n(this, nr7.A3);
        if (this.e) {
            nr7.f(i).n(this, nr7.c4);
        }
    }
}
