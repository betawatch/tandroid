// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class hp4 extends FrameLayout implements tw7 {
    public bi9 E;
    public ArrayList F;
    public int G;
    public k9a a;
    public jp2 b;
    public l1b c;
    public l1b d;
    public SharedPreferences e;
    public boolean f;
    public boolean h;
    public boolean n;
    public cp4 r;
    public boolean s;
    public int w;
    public LinearLayout x;
    public TextView y;

    public static float a(DisplayMetrics displayMetrics, float f) {
        return u7f.a(f, bm.M(16.0f), displayMetrics.widthPixels - bm.M(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return u7f.a(f, bm.M(16.0f), displayMetrics.heightPixels - bm.M(72.0f));
    }

    private List<zo4> getBuiltInDebugItems() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zo4("Theme"));
        arrayList.add(new zo4("Draw action bar shadow", new fp3((byte) 6)));
        arrayList.add(new zo4(wi6.M0(2131751603, null)));
        arrayList.add(new zo4(wi6.M0(hqa.G0 ? 2131751594 : 2131751586, null), new cp4(this, (byte) 0)));
        arrayList.add(new zo4(p0c.I.o() ? "Switch to day theme" : "Switch to dark theme", new fp3((byte) 7)));
        arrayList.add(new zo4(wi6.M0(2131751569, null), new cp4(this, (byte) 1)));
        return arrayList;
    }

    public final void c(final boolean z) {
        k9a k9aVar = this.a;
        ArrayList arrayList = this.F;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                tr5 O = ((LaunchActivity) getContext()).O();
                if (O instanceof ap4) {
                    arrayList.addAll(((ap4) O).E());
                }
                ActionBarLayout actionBarLayout = ((LaunchActivity) getContext()).r0;
                if (actionBarLayout != null) {
                    arrayList.addAll(actionBarLayout.E());
                }
                ActionBarLayout actionBarLayout2 = ((LaunchActivity) getContext()).q0;
                if (actionBarLayout2 != null) {
                    arrayList.addAll(actionBarLayout2.E());
                }
            }
            arrayList.addAll(getBuiltInDebugItems());
            this.E.getAdapter().f();
        }
        final Window window = ((Activity) getContext()).getWindow();
        if (z) {
            this.w = window.getStatusBarColor();
        }
        final float translationX = k9aVar.getTranslationX();
        final float translationY = k9aVar.getTranslationY();
        l1b l1bVar = new l1b(new to4(z ? 0.0f : 1000.0f));
        m1b n = xr1.n(1000.0f, 900.0f, 1.0f);
        n.i = z ? 1000.0f : 0.0f;
        l1bVar.m = n;
        l1bVar.b(new sv3() { // from class: dp4
            @Override // sv3
            public final void a(l1b l1bVar2, float f, float f2) {
                float f3 = f / 1000.0f;
                hp4 hp4Var = hp4.this;
                LinearLayout linearLayout = hp4Var.x;
                linearLayout.setAlpha(f3);
                float M = bm.M(8.0f);
                float f4 = translationX;
                linearLayout.setTranslationX(bm.V1(f4 - M, 0.0f, f3));
                float M2 = bm.M(8.0f);
                float f5 = translationY;
                linearLayout.setTranslationY(bm.V1(f5 - M2, 0.0f, f3));
                k9a k9aVar2 = hp4Var.a;
                linearLayout.setPivotX(k9aVar2.getTranslationX() + bm.M(28.0f));
                linearLayout.setPivotY(k9aVar2.getTranslationY() + bm.M(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(bm.V1(k9aVar2.getWidth() / linearLayout.getWidth(), 1.0f, f3));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(bm.V1(k9aVar2.getHeight() / linearLayout.getHeight(), 1.0f, f3));
                }
                k9aVar2.setTranslationX(bm.V1(f4, (hp4Var.getWidth() / 2.0f) - bm.M(28.0f), f3));
                k9aVar2.setTranslationY(bm.V1(f5, (hp4Var.getHeight() / 2.0f) - bm.M(28.0f), f3));
                k9aVar2.setAlpha(1.0f - f3);
                window.setStatusBarColor(fp2.f(f3, hp4Var.w, 2046820352));
                hp4Var.invalidate();
            }
        });
        l1bVar.a(new rv3() { // from class: ep4
            @Override // rv3
            public final void a(l1b l1bVar2, boolean z2, float f, float f2) {
                hp4 hp4Var = hp4.this;
                k9a k9aVar2 = hp4Var.a;
                k9aVar2.setTranslationX(translationX);
                k9aVar2.setTranslationY(translationY);
                if (z) {
                    return;
                }
                hp4Var.x.setVisibility(8);
            }
        });
        l1bVar.h();
    }

    public final void d() {
        tx9 g0 = p0c.g0(bm.M(56.0f), p0c.v0(null, p0c.J9, false), p0c.v0(null, p0c.K9, false));
        Drawable mutate = getResources().getDrawable(R.drawable.floating_shadow).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        jp2 jp2Var = new jp2(mutate, g0, 0, 0);
        int M = bm.M(56.0f);
        int M2 = bm.M(56.0f);
        jp2Var.e = M;
        jp2Var.f = M2;
        this.b = jp2Var;
        Drawable drawable = getResources().getDrawable(R.drawable.popup_fixed_alert3);
        r1c.x(this, drawable, p0c.b5, null, mode);
        this.x.setBackground(drawable);
        r1c.X(this.y, p0c.d5, null);
        invalidate();
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.v4) {
            d();
            this.E.getAdapter().f();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        LinearLayout linearLayout = this.x;
        if (view == linearLayout) {
            canvas.drawColor(Color.argb((int) (linearLayout.getAlpha() * 122.0f), 0, 0, 0));
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        SharedPreferences sharedPreferences = this.e;
        float f = sharedPreferences.getFloat("x", -1.0f);
        float f2 = sharedPreferences.getFloat("y", -1.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        k9a k9aVar = this.a;
        k9aVar.setTranslationX((f == -1.0f || f >= ((float) displayMetrics.widthPixels) / 2.0f) ? a(displayMetrics, 2.1474836E9f) : a(displayMetrics, -2.1474836E9f));
        k9aVar.setTranslationY(f2 == -1.0f ? b(displayMetrics, 2.1474836E9f) : b(displayMetrics, f2));
        l1b l1bVar = new l1b(k9aVar, l1b.o, k9aVar.getTranslationX());
        m1b m1bVar = new m1b(k9aVar.getTranslationX());
        m1bVar.b(650.0f);
        m1bVar.a(0.75f);
        l1bVar.m = m1bVar;
        this.c = l1bVar;
        l1b l1bVar2 = new l1b(k9aVar, l1b.p, k9aVar.getTranslationY());
        m1b m1bVar2 = new m1b(k9aVar.getTranslationY());
        m1bVar2.b(650.0f);
        m1bVar2.a(0.75f);
        l1bVar2.m = m1bVar2;
        this.d = l1bVar2;
        xw7.e().b(this, xw7.v4);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.c.d();
        this.d.d();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        k9a k9aVar = this.a;
        k9aVar.setTranslationX(a(displayMetrics, k9aVar.getTranslationX() >= ((float) displayMetrics.widthPixels) / 2.0f ? 2.1474836E9f : -2.1474836E9f));
        k9aVar.setTranslationY(b(displayMetrics, k9aVar.getTranslationY()));
        this.c.m.i = k9aVar.getTranslationX();
        this.d.m.i = k9aVar.getTranslationY();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.d();
        this.d.d();
        xw7.e().n(this, xw7.v4);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        k9a k9aVar = this.a;
        canvas.translate(k9aVar.getTranslationX(), k9aVar.getTranslationY());
        canvas.scale(k9aVar.getScaleX(), k9aVar.getScaleY(), k9aVar.getPivotX(), k9aVar.getPivotY());
        this.b.setAlpha((int) (k9aVar.getAlpha() * 255.0f));
        this.b.setBounds(k9aVar.getLeft(), k9aVar.getTop(), k9aVar.getRight(), k9aVar.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
