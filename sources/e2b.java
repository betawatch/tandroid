// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class e2b extends FrameLayout implements kp7 {
    public final scc a;
    public final wqb b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final d2b h;
    public l5c n;
    public String r;

    public e2b(Context context, boolean z, long j, int i, int i2, int i3, wqb wqbVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = wqbVar;
        this.h = new d2b(i2, i, j, z);
        byte b = 28;
        scc sccVar = new scc(context, i2, i3, true, new tl8(this, b), new eha(this, (byte) 13), null, wqbVar);
        this.a = sccVar;
        addView(sccVar, dve.c(-1.0f, -1));
        sccVar.setOnScrollListener(new ur7(this, b));
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.A3;
        scc sccVar = this.a;
        if (i == i3) {
            sccVar.g3.O(true);
            if (sccVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < sccVar.getChildCount(); i4++) {
                    if (!(sccVar.getChildAt(i4) instanceof xl4)) {
                    }
                }
                return;
            }
            this.h.run();
            return;
        }
        if (i == op7.E3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                sccVar.g3.O(true);
            }
        } else {
            if (i != op7.d4 || this.n == null || TextUtils.equals(this.r, c.C(this.c).x())) {
                return;
            }
            sccVar.g3.O(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        long j = this.f;
        int i = this.c;
        if (j != 0) {
            op7.f(i).b(this, op7.E3);
        } else {
            op7.f(i).b(this, op7.A3);
            if (this.e) {
                op7.f(i).b(this, op7.d4);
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
            op7.f(i).n(this, op7.E3);
            return;
        }
        op7.f(i).n(this, op7.A3);
        if (this.e) {
            op7.f(i).n(this, op7.d4);
        }
    }
}
