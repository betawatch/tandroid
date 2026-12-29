// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class i9b extends FrameLayout implements ax7 {
    public final l8f a;
    public final ule b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final g9b h;
    public q0f n;
    public String r;

    public i9b(Context context, boolean z, long j, int i, int i2, int i3, ule uleVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = uleVar;
        this.h = new g9b(i2, i, j, z);
        l8f l8fVar = new l8f(context, i2, i3, true, new h9b(this, (byte) 0), new w6a(this, (byte) 19), null, uleVar);
        this.a = l8fVar;
        addView(l8fVar, euh.c(-1.0f, -1));
        l8fVar.setOnScrollListener(new aua(this, (byte) 5));
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.F3;
        l8f l8fVar = this.a;
        if (i == i3) {
            l8fVar.j3.O(true);
            if (l8fVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < l8fVar.getChildCount(); i4++) {
                    if (!(l8fVar.getChildAt(i4) instanceof lp4)) {
                    }
                }
                return;
            }
            this.h.run();
            return;
        }
        if (i == ex7.J3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                l8fVar.j3.O(true);
            }
        } else {
            if (i != ex7.i4 || this.n == null || TextUtils.equals(this.r, c.F(this.c).A())) {
                return;
            }
            l8fVar.j3.O(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        long j = this.f;
        int i = this.c;
        if (j != 0) {
            ex7.f(i).b(this, ex7.J3);
        } else {
            ex7.f(i).b(this, ex7.F3);
            if (this.e) {
                ex7.f(i).b(this, ex7.i4);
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
            ex7.f(i).n(this, ex7.J3);
            return;
        }
        ex7.f(i).n(this, ex7.F3);
        if (this.e) {
            ex7.f(i).n(this, ex7.i4);
        }
    }
}
