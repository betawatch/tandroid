// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class p0a extends FrameLayout {
    public float a;
    public final boolean b;
    public final boolean c;
    public boolean d;
    public int e;
    public final tl4 f;
    public final hsa h;
    public final pm n;
    public final /* synthetic */ SecretMediaViewer r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0a(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.r = secretMediaViewer;
        this.a = 1.0f;
        this.b = true;
        this.c = true;
        tl4 tl4Var = new tl4(0.0f);
        this.f = tl4Var;
        hsa hsaVar = new hsa(tl4Var);
        hsaVar.m = dp1.j(0.0f, 750.0f, 1.0f);
        hsaVar.b(new h10(this, (byte) 16));
        this.h = hsaVar;
        this.n = new pm("progress", (byte) 15);
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a = 0.0f;
        this.e = 0;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        SecretMediaViewer secretMediaViewer = this.r;
        secretMediaViewer.P.h(false, secretMediaViewer.E != null ? r1.S() / secretMediaViewer.E.U() : 0.0f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Locale locale;
        String format;
        this.d = true;
        SecretMediaViewer secretMediaViewer = this.r;
        ((FrameLayout.LayoutParams) secretMediaViewer.R.getLayoutParams()).rightMargin = gl.M(12.0f);
        this.d = false;
        super.onMeasure(i, i2);
        ae8 ae8Var = secretMediaViewer.E;
        long j = 0;
        if (ae8Var != null) {
            long U = ae8Var.U();
            if (U != -9223372036854775807L) {
                j = U;
            }
        }
        long j2 = j / 1000;
        long j3 = j2 / 60;
        if (j3 > 60) {
            locale = Locale.ROOT;
            format = String.format(locale, "%02d:%02d:%02d", Long.valueOf(j3 / 60), Long.valueOf(j3 % 60), Long.valueOf(j2 % 60));
        } else {
            locale = Locale.ROOT;
            format = String.format(locale, "%02d:%02d", Long.valueOf(j3), Long.valueOf(j2 % 60));
        }
        int ceil = (int) Math.ceil(secretMediaViewer.R.getPaint().measureText(String.format(locale, "%1$s / %1$s", format)));
        hsa hsaVar = this.h;
        hsaVar.d();
        int i3 = this.e;
        tl4 tl4Var = this.f;
        if (i3 != 0) {
            float f = ceil;
            if (tl4Var.a != f) {
                hsaVar.m.i = f;
                hsaVar.h();
                this.e = ceil;
            }
        }
        jic jicVar = secretMediaViewer.P;
        int x = uv6.x(16.0f, getMeasuredWidth(), ceil);
        int measuredHeight = getMeasuredHeight();
        jicVar.h = x;
        jicVar.i = measuredHeight;
        View view = jicVar.v;
        if (view != null) {
            view.invalidate();
        }
        tl4Var.a = ceil;
        this.e = ceil;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.a < 1.0f) {
            return false;
        }
        SecretMediaViewer secretMediaViewer = this.r;
        if (secretMediaViewer.P.e(motionEvent.getX() - gl.M(2.0f), motionEvent.getY(), motionEvent.getAction())) {
            getParent().requestDisallowInterceptTouchEvent(true);
            secretMediaViewer.Q.invalidate();
        }
        return true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.d) {
            return;
        }
        super.requestLayout();
    }
}
