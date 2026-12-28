// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.Locale;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tl8 extends FrameLayout {
    public float a;
    public boolean b;
    public boolean c;
    public boolean d;
    public int e;
    public int f;
    public int h;
    public final op4 n;
    public final xxa r;
    public final /* synthetic */ PhotoViewer s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tl8(Context context, PhotoViewer photoViewer) {
        super(context);
        this.s = photoViewer;
        this.a = 1.0f;
        this.c = true;
        op4 op4Var = new op4(0.0f);
        this.n = op4Var;
        xxa xxaVar = new xxa(op4Var);
        xxaVar.m = mq1.k(0.0f, 750.0f, 1.0f);
        xxaVar.b(new j30(this, (byte) 12));
        this.r = xxaVar;
        setWillNotDraw(false);
    }

    public final void a(float f) {
        PhotoViewer photoViewer = this.s;
        photoViewer.r3.setAlpha(f);
        photoViewer.s3.setAlpha(f);
        if (!this.b) {
            if (this.c) {
                setTranslationY((1.0f - f) * nm.O(24.0f));
            }
            photoViewer.u3.setAlpha(f);
            return;
        }
        photoViewer.r3.setPivotX(r3.getWidth());
        photoViewer.r3.setPivotY(r3.getHeight());
        float f2 = 1.0f - f;
        float f3 = 1.0f - (0.1f * f2);
        photoViewer.r3.setScaleX(f3);
        photoViewer.r3.setScaleY(f3);
        lcf lcfVar = photoViewer.t3;
        if (lcfVar.y != f2) {
            lcfVar.y = f2;
            lcfVar.v.invalidate();
        }
    }

    public final void b(float f) {
        if (this.a != f) {
            this.a = f;
            a(f);
        }
    }

    public final void c(boolean z) {
        if (this.b != z) {
            this.b = z;
            PhotoViewer photoViewer = this.s;
            if (z) {
                setTranslationY(0.0f);
                photoViewer.u3.setAlpha(1.0f);
            } else {
                photoViewer.r3.setScaleX(1.0f);
                photoViewer.r3.setScaleY(1.0f);
                lcf lcfVar = photoViewer.t3;
                if (lcfVar.y != 0.0f) {
                    lcfVar.y = 0.0f;
                    lcfVar.v.invalidate();
                }
            }
            a(this.a);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n.a = 0.0f;
        this.h = 0;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        PhotoViewer photoViewer = this.s;
        float S = photoViewer.J2 != null ? r1.S() / photoViewer.J2.U() : 0.0f;
        if (photoViewer.Z2) {
            photoViewer.t3.h(false, S);
        }
        photoViewer.c8.setProgress(S);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        Locale locale;
        String format;
        this.d = true;
        PhotoViewer photoViewer = this.s;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) photoViewer.r3.getLayoutParams();
        int i4 = this.e;
        int i5 = this.f;
        ImageView imageView = photoViewer.s3;
        if (i4 > i5) {
            if (imageView.getVisibility() != 0) {
                photoViewer.s3.setVisibility(0);
            }
            i3 = nm.M(48.0f);
            layoutParams.rightMargin = nm.M(47.0f);
        } else {
            if (imageView.getVisibility() != 4) {
                photoViewer.s3.setVisibility(4);
            }
            layoutParams.rightMargin = nm.M(12.0f);
            i3 = 0;
        }
        this.d = false;
        super.onMeasure(i, i2);
        ccf ccfVar = photoViewer.J2;
        long j = 0;
        if (ccfVar != null) {
            long U = ccfVar.U();
            if (U != -9223372036854775807L) {
                j = U;
            }
        } else {
            xk8 xk8Var = photoViewer.j0;
            if (xk8Var != null && xk8Var.y) {
                j = xk8Var.getVideoDuration();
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
        int ceil = (int) Math.ceil(photoViewer.r3.getPaint().measureText(String.format(locale, "%1$s / %1$s", format)));
        xxa xxaVar = this.r;
        xxaVar.d();
        int i6 = this.h;
        op4 op4Var = this.n;
        if (i6 != 0) {
            float f = ceil;
            if (op4Var.a != f) {
                xxaVar.m.i = f;
                xxaVar.h();
                this.h = ceil;
            }
        }
        lcf lcfVar = photoViewer.t3;
        int measuredWidth = ((getMeasuredWidth() - nm.M(16.0f)) - ceil) - i3;
        int measuredHeight = getMeasuredHeight();
        lcfVar.h = measuredWidth;
        lcfVar.i = measuredHeight;
        View view = lcfVar.v;
        if (view != null) {
            view.invalidate();
        }
        op4Var.a = ceil;
        this.h = ceil;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.a < 1.0f) {
            return false;
        }
        PhotoViewer photoViewer = this.s;
        if (photoViewer.t3.e(motionEvent.getX() - nm.M(2.0f), motionEvent.getY(), motionEvent.getAction())) {
            getParent().requestDisallowInterceptTouchEvent(true);
            photoViewer.u3.invalidate();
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
