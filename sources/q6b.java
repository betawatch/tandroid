// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class q6b extends FrameLayout implements nt7 {
    public final fhc a;
    public final hvb b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final n6b h;
    public w9c n;
    public String r;

    public q6b(Context context, boolean z, long j, int i, int i2, int i3, hvb hvbVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = hvbVar;
        this.h = new n6b(i2, i, j, z);
        byte b = 0;
        fhc fhcVar = new fhc(context, i2, i3, true, new o6b(this, b), new eqa(this, (byte) 10), null, hvbVar);
        this.a = fhcVar;
        addView(fhcVar, j0f.c(-1.0f, -1));
        fhcVar.setOnScrollListener(new p6b(this, b));
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rt7.C3;
        fhc fhcVar = this.a;
        if (i == i3) {
            fhcVar.g3.O(true);
            if (fhcVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < fhcVar.getChildCount(); i4++) {
                    if (!(fhcVar.getChildAt(i4) instanceof vn4)) {
                    }
                }
                return;
            }
            this.h.run();
            return;
        }
        if (i == rt7.G3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                fhcVar.g3.O(true);
            }
        } else {
            if (i != rt7.e4 || this.n == null || TextUtils.equals(this.r, c.D(this.c).y())) {
                return;
            }
            fhcVar.g3.O(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        long j = this.f;
        int i = this.c;
        if (j != 0) {
            rt7.f(i).b(this, rt7.G3);
        } else {
            rt7.f(i).b(this, rt7.C3);
            if (this.e) {
                rt7.f(i).b(this, rt7.e4);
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
            rt7.f(i).n(this, rt7.G3);
            return;
        }
        rt7.f(i).n(this, rt7.C3);
        if (this.e) {
            rt7.f(i).n(this, rt7.e4);
        }
    }
}
