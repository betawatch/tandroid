// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class c19 extends FrameLayout {
    public boolean a;
    public boolean b;
    public final Paint c;
    public final /* synthetic */ PremiumPreviewFragment d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c19(PremiumPreviewFragment premiumPreviewFragment, Context context) {
        super(context);
        this.d = premiumPreviewFragment;
        this.c = new Paint(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        ?? r11;
        Canvas canvas2;
        aw5 aw5Var;
        aw5 aw5Var2;
        a aVar5;
        a aVar6;
        a aVar7;
        PremiumPreviewFragment premiumPreviewFragment = this.d;
        boolean z = premiumPreviewFragment.l0;
        p09 p09Var = premiumPreviewFragment.q0;
        if (Build.VERSION.SDK_INT >= 31 && premiumPreviewFragment.A0 != null) {
            premiumPreviewFragment.u0();
        }
        if (!premiumPreviewFragment.d0) {
            boolean z2 = premiumPreviewFragment.e0;
            float f = premiumPreviewFragment.f0;
            if (z2) {
                float f2 = f + 0.016f;
                premiumPreviewFragment.f0 = f2;
                if (f2 > 3.0f) {
                    premiumPreviewFragment.e0 = false;
                }
            } else {
                float f3 = f - 0.016f;
                premiumPreviewFragment.f0 = f3;
                if (f3 < 1.0f) {
                    premiumPreviewFragment.e0 = true;
                }
            }
        }
        View m = premiumPreviewFragment.a.getLayoutManager() != null ? premiumPreviewFragment.a.getLayoutManager().m(0) : null;
        premiumPreviewFragment.g0 = m == null ? 0 : m.getBottom();
        aVar = ((e) premiumPreviewFragment).actionBar;
        int M = cm.M(16.0f) + aVar.getBottom();
        float f4 = 1.0f - ((premiumPreviewFragment.g0 - M) / (premiumPreviewFragment.c0 - M));
        premiumPreviewFragment.j0 = f4;
        premiumPreviewFragment.j0 = Utilities.i(f4, 1.0f, 0.0f);
        aVar2 = ((e) premiumPreviewFragment).actionBar;
        int M2 = cm.M(16.0f) + aVar2.getBottom();
        int i = premiumPreviewFragment.g0;
        if (i < M2) {
            premiumPreviewFragment.g0 = M2;
            i = M2;
        }
        float f5 = premiumPreviewFragment.u0;
        premiumPreviewFragment.u0 = 0.0f;
        if (i < cm.M(30.0f) + M2) {
            premiumPreviewFragment.u0 = ((cm.M(30.0f) + M2) - premiumPreviewFragment.g0) / cm.M(30.0f);
        }
        if (premiumPreviewFragment.a0) {
            premiumPreviewFragment.u0 = 1.0f;
            premiumPreviewFragment.j0 = 1.0f;
        }
        if (f5 != premiumPreviewFragment.u0) {
            premiumPreviewFragment.a.invalidate();
        }
        int i2 = premiumPreviewFragment.g0;
        aVar3 = ((e) premiumPreviewFragment).actionBar;
        float M3 = cm.M(24.0f) + cm.M(premiumPreviewFragment.Y.e.getVisibility() == 0 ? 24.0f : 16.0f) + (i2 - ((premiumPreviewFragment.Y.getMeasuredHeight() + aVar3.getMeasuredHeight()) - premiumPreviewFragment.b0));
        aVar4 = ((e) premiumPreviewFragment).actionBar;
        float max = Math.max((((((aVar4.getMeasuredHeight() - premiumPreviewFragment.b0) - premiumPreviewFragment.Y.a.getMeasuredHeight()) / 2.0f) + premiumPreviewFragment.b0) - premiumPreviewFragment.Y.getTop()) - premiumPreviewFragment.Y.a.getTop(), M3);
        float M4 = ((-max) / 4.0f) + cm.M(16.0f);
        premiumPreviewFragment.Y.setTranslationY(max);
        premiumPreviewFragment.Y.d.setTranslationY(M4 + cm.M(premiumPreviewFragment.k0 ? 9.0f : 16.0f));
        float f6 = premiumPreviewFragment.j0;
        float z3 = nk4.z(1.0f, f6, 0.4f, 0.6f);
        float f7 = 1.0f - (f6 > 0.5f ? (f6 - 0.5f) / 0.5f : 0.0f);
        premiumPreviewFragment.Y.d.setScaleX(z3);
        premiumPreviewFragment.Y.d.setScaleY(z3);
        premiumPreviewFragment.Y.d.setAlpha(f7);
        premiumPreviewFragment.Y.b.setAlpha(f7);
        premiumPreviewFragment.Y.e.setAlpha(f7);
        premiumPreviewFragment.Z.setAlpha(1.0f - premiumPreviewFragment.j0);
        premiumPreviewFragment.Z.setTranslationY(premiumPreviewFragment.Y.c.getY() + premiumPreviewFragment.Y.getY() + ((-(r1.getMeasuredHeight() - premiumPreviewFragment.Y.d.getMeasuredWidth())) / 2.0f));
        float M5 = cm.M(72.0f) - premiumPreviewFragment.Y.a.getLeft();
        float f8 = premiumPreviewFragment.j0;
        premiumPreviewFragment.Y.a.setTranslationX((1.0f - i83.h.getInterpolation(1.0f - (f8 > 0.3f ? (f8 - 0.3f) / 0.7f : 0.0f))) * M5);
        i19 i19Var = premiumPreviewFragment.Y;
        i19Var.d.b.s = (((getMeasuredWidth() * 0.1f) * premiumPreviewFragment.f0) + (premiumPreviewFragment.Y.c.getX() + i19Var.getX())) / getMeasuredWidth();
        i19 i19Var2 = premiumPreviewFragment.Y;
        i19Var2.d.b.t = (premiumPreviewFragment.Y.c.getY() + i19Var2.getY()) / getMeasuredHeight();
        if (!premiumPreviewFragment.d0) {
            invalidate();
            premiumPreviewFragment.O.invalidate();
            premiumPreviewFragment.N.invalidate();
        }
        p09Var.d(0, (-getMeasuredWidth()) * 0.1f * premiumPreviewFragment.f0, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (z) {
            int i3 = j6c.U6;
            int themedColor = premiumPreviewFragment.getThemedColor(i3);
            Paint paint = this.c;
            paint.setColor(themedColor);
            boolean z4 = false;
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
            if (premiumPreviewFragment.u0 > 0.0f) {
                aVar6 = ((e) premiumPreviewFragment).actionBar;
                if (aVar6 != null) {
                    paint.setColor(lq2.f(premiumPreviewFragment.u0, premiumPreviewFragment.getThemedColor(i3), premiumPreviewFragment.getThemedColor(j6c.X5)));
                    float measuredWidth = getMeasuredWidth();
                    aVar7 = ((e) premiumPreviewFragment).actionBar;
                    float height = aVar7.getHeight();
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, measuredWidth, height, paint);
                    r11 = z4;
                }
            }
            canvas2 = canvas;
            r11 = z4;
        } else {
            r11 = 0;
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), p09Var.f);
        }
        super.dispatchDraw(canvas);
        if (premiumPreviewFragment.N.getVisibility() != 0) {
            premiumPreviewFragment.z0.b(premiumPreviewFragment.s0.d, r11);
            premiumPreviewFragment.z0.setBounds(r11, getHeight() - premiumPreviewFragment.s0.d, getWidth(), getHeight());
            premiumPreviewFragment.z0.draw(canvas2);
        }
        aw5Var = ((e) premiumPreviewFragment).parentLayout;
        if (aw5Var == null || !z) {
            return;
        }
        aw5Var2 = ((e) premiumPreviewFragment).parentLayout;
        int i4 = (int) (premiumPreviewFragment.u0 * 255.0f);
        aVar5 = ((e) premiumPreviewFragment).actionBar;
        ((ActionBarLayout) aw5Var2).n(canvas2, i4, aVar5.getBottom());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        PremiumPreviewFragment premiumPreviewFragment = this.d;
        float x = premiumPreviewFragment.Y.c.getX() + premiumPreviewFragment.Y.getX();
        float y = premiumPreviewFragment.Y.c.getY() + premiumPreviewFragment.Y.getY();
        RectF rectF = cm.P;
        rectF.set(x, y, (premiumPreviewFragment.Y.d == null ? 0 : r4.getMeasuredWidth()) + x, (premiumPreviewFragment.Y.d == null ? 0 : r6.getMeasuredHeight()) + y);
        if ((rectF.contains(motionEvent.getX(), motionEvent.getY()) || this.a) && !premiumPreviewFragment.a.M1) {
            motionEvent.offsetLocation(-x, -y);
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                this.a = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.a = false;
            }
            premiumPreviewFragment.Y.d.dispatchTouchEvent(motionEvent);
            return true;
        }
        float x2 = premiumPreviewFragment.Y.e.getX() + premiumPreviewFragment.Y.getX();
        float y2 = premiumPreviewFragment.Y.e.getY() + premiumPreviewFragment.Y.getY();
        rectF.set(x2, y2, premiumPreviewFragment.Y.e.getWidth() + x2, premiumPreviewFragment.Y.e.getHeight() + y2);
        if (premiumPreviewFragment.u0 < 1.0f && ((rectF.contains(motionEvent.getX(), motionEvent.getY()) || this.b) && !premiumPreviewFragment.a.M1)) {
            motionEvent.offsetLocation(-x2, -y2);
            if (motionEvent.getAction() == 0) {
                this.b = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.b = false;
            }
            premiumPreviewFragment.Y.e.dispatchTouchEvent(motionEvent);
            if (this.b) {
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        PremiumPreviewFragment premiumPreviewFragment = this.d;
        premiumPreviewFragment.Y.d.b.u = r2.getMeasuredWidth() / getMeasuredWidth();
        premiumPreviewFragment.Y.d.b.v = r2.getMeasuredHeight() / getMeasuredHeight();
        i19 i19Var = premiumPreviewFragment.Y;
        i19Var.d.b.s = (premiumPreviewFragment.Y.d.getX() + i19Var.getX()) / getMeasuredWidth();
        i19 i19Var2 = premiumPreviewFragment.Y;
        i19Var2.d.b.t = (premiumPreviewFragment.Y.d.getY() + i19Var2.getY()) / getMeasuredHeight();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        boolean z = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        PremiumPreviewFragment premiumPreviewFragment = this.d;
        premiumPreviewFragment.a0 = z;
        premiumPreviewFragment.b0 = cm.m;
        premiumPreviewFragment.Y.measure(i, 0);
        premiumPreviewFragment.Z.getLayoutParams().height = premiumPreviewFragment.Y.getMeasuredHeight();
        FrameLayout frameLayout = premiumPreviewFragment.N;
        if (frameLayout != null && frameLayout.getVisibility() != 8) {
            i3 = cm.M(68.0f);
        }
        il4 il4Var = premiumPreviewFragment.T;
        il4Var.M = (premiumPreviewFragment.b0 + i3) - cm.M(16.0f);
        il4Var.o1();
        premiumPreviewFragment.T.S = i3;
        super.onMeasure(i, i2);
        if (((getMeasuredWidth() + getMeasuredHeight()) << 16) != 0) {
            premiumPreviewFragment.F0();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        PremiumPreviewFragment premiumPreviewFragment = this.d;
        ArrayList arrayList = premiumPreviewFragment.c;
        ArrayList arrayList2 = premiumPreviewFragment.b;
        int i5 = 0;
        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
            premiumPreviewFragment.P.a((j19) arrayList2.get(i6), false);
            premiumPreviewFragment.P.measure(View.MeasureSpec.makeMeasureSpec(i, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31));
            ((j19) arrayList2.get(i6)).e = i5;
            i5 += premiumPreviewFragment.P.getMeasuredHeight();
        }
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            premiumPreviewFragment.P.a((j19) arrayList.get(i7), false);
            premiumPreviewFragment.P.measure(View.MeasureSpec.makeMeasureSpec(i, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31));
            ((j19) arrayList.get(i7)).e = i5;
            i5 += premiumPreviewFragment.P.getMeasuredHeight();
        }
        premiumPreviewFragment.R = i5;
    }
}
