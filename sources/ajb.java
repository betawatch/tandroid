// default package

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ajb extends FrameLayout implements f38 {
    public final yuc a;
    public final h8c b;
    public final int c;
    public final int d;
    public final boolean e;
    public final long f;
    public final yib h;
    public hnc n;
    public String r;

    public ajb(Context context, boolean z, long j, int i, int i2, int i3, h8c h8cVar) {
        super(context);
        this.d = i;
        this.e = z;
        this.c = i2;
        this.f = j;
        this.b = h8cVar;
        this.h = new yib(i2, i, j, z);
        yuc yucVar = new yuc(context, i2, i3, true, new zib(this, (byte) 0), new wka(this, (byte) 17), null, h8cVar);
        this.a = yucVar;
        addView(yucVar, mgf.c(-1.0f, -1));
        yucVar.setOnScrollListener(new ucb(this, (byte) 2));
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.F3;
        yuc yucVar = this.a;
        if (i == i3) {
            yucVar.j3.O(true);
            if (yucVar.canScrollVertically(1)) {
                for (int i4 = 0; i4 < yucVar.getChildCount(); i4++) {
                    if (!(yucVar.getChildAt(i4) instanceof pt4)) {
                    }
                }
                return;
            }
            this.h.run();
            return;
        }
        if (i == j38.J3) {
            if (((Long) objArr[0]).longValue() == this.f) {
                yucVar.j3.O(true);
            }
        } else {
            if (i != j38.i4 || this.n == null || TextUtils.equals(this.r, c.F(this.c).A())) {
                return;
            }
            yucVar.j3.O(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        long j = this.f;
        int i = this.c;
        if (j != 0) {
            j38.f(i).b(this, j38.J3);
        } else {
            j38.f(i).b(this, j38.F3);
            if (this.e) {
                j38.f(i).b(this, j38.i4);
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
            j38.f(i).n(this, j38.J3);
            return;
        }
        j38.f(i).n(this, j38.F3);
        if (this.e) {
            j38.f(i).n(this, j38.i4);
        }
    }
}
