// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rx9 extends FrameLayout {
    public float a;
    public final boolean b;
    public final boolean c;
    public boolean d;
    public int e;
    public final jl4 f;
    public final eoa h;
    public final eo n;
    public final /* synthetic */ SecretMediaViewer r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rx9(SecretMediaViewer secretMediaViewer, Activity activity) {
        super(activity);
        this.r = secretMediaViewer;
        this.a = 1.0f;
        this.b = true;
        this.c = true;
        jl4 jl4Var = new jl4(0.0f);
        this.f = jl4Var;
        eoa eoaVar = new eoa(jl4Var);
        eoaVar.m = op1.k(0.0f, 750.0f, 1.0f);
        eoaVar.b(new d30(this, (byte) 15));
        this.h = eoaVar;
        this.n = new eo("progress", (byte) 16);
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
        secretMediaViewer.S.h(false, secretMediaViewer.H != null ? r1.S() / secretMediaViewer.H.U() : 0.0f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Locale locale;
        String format;
        this.d = true;
        SecretMediaViewer secretMediaViewer = this.r;
        ((FrameLayout.LayoutParams) secretMediaViewer.U.getLayoutParams()).rightMargin = pm.M(12.0f);
        this.d = false;
        super.onMeasure(i, i2);
        ne8 ne8Var = secretMediaViewer.H;
        long j = 0;
        if (ne8Var != null) {
            long U = ne8Var.U();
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
        int ceil = (int) Math.ceil(secretMediaViewer.U.getPaint().measureText(String.format(locale, "%1$s / %1$s", format)));
        eoa eoaVar = this.h;
        eoaVar.d();
        int i3 = this.e;
        jl4 jl4Var = this.f;
        if (i3 != 0) {
            float f = ceil;
            if (jl4Var.a != f) {
                eoaVar.m.i = f;
                eoaVar.h();
                this.e = ceil;
            }
        }
        jof jofVar = secretMediaViewer.S;
        int B = tm6.B(16.0f, getMeasuredWidth(), ceil);
        int measuredHeight = getMeasuredHeight();
        jofVar.h = B;
        jofVar.i = measuredHeight;
        View view = jofVar.v;
        if (view != null) {
            view.invalidate();
        }
        jl4Var.a = ceil;
        this.e = ceil;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.a < 1.0f) {
            return false;
        }
        SecretMediaViewer secretMediaViewer = this.r;
        if (secretMediaViewer.S.e(motionEvent.getX() - pm.M(2.0f), motionEvent.getY(), motionEvent.getAction())) {
            getParent().requestDisallowInterceptTouchEvent(true);
            secretMediaViewer.T.invalidate();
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
