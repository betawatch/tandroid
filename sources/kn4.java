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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class kn4 extends FrameLayout implements jr7 {
    public tb9 E;
    public ArrayList F;
    public int G;
    public rt a;
    public co2 b;
    public tua c;
    public tua d;
    public SharedPreferences e;
    public boolean f;
    public boolean h;
    public boolean n;
    public fn4 r;
    public boolean s;
    public int w;
    public LinearLayout x;
    public TextView y;

    public static float a(DisplayMetrics displayMetrics, float f) {
        return aze.a(f, gl.M(16.0f), displayMetrics.widthPixels - gl.M(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return aze.a(f, gl.M(16.0f), displayMetrics.heightPixels - gl.M(72.0f));
    }

    private List<cn4> getBuiltInDebugItems() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cn4("Theme"));
        arrayList.add(new cn4("Draw action bar shadow", new pn3((byte) 7)));
        arrayList.add(new cn4("Show blur settings", new fn4(this, (byte) 0)));
        arrayList.add(new cn4(ve6.M0(2131751604, null)));
        arrayList.add(new cn4(ve6.M0(vja.F0 ? 2131751595 : 2131751587, null), new fn4(this, (byte) 1)));
        arrayList.add(new cn4(ctb.I.o() ? "Switch to day theme" : "Switch to dark theme", new pn3((byte) 8)));
        arrayList.add(new cn4(ve6.M0(2131751570, null), new fn4(this, (byte) 2)));
        return arrayList;
    }

    public final void c(final boolean z) {
        rt rtVar = this.a;
        ArrayList arrayList = this.F;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                xn5 N = ((LaunchActivity) getContext()).N();
                if (N instanceof dn4) {
                    arrayList.addAll(((dn4) N).E());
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
        final float translationX = rtVar.getTranslationX();
        final float translationY = rtVar.getTranslationY();
        tua tuaVar = new tua(new wm4(z ? 0.0f : 1000.0f));
        uua j = pp1.j(1000.0f, 900.0f, 1.0f);
        j.i = z ? 1000.0f : 0.0f;
        tuaVar.m = j;
        tuaVar.b(new zt3() { // from class: gn4
            @Override // zt3
            public final void a(tua tuaVar2, float f, float f2) {
                float f3 = f / 1000.0f;
                kn4 kn4Var = kn4.this;
                LinearLayout linearLayout = kn4Var.x;
                linearLayout.setAlpha(f3);
                float M = gl.M(8.0f);
                float f4 = translationX;
                linearLayout.setTranslationX(gl.S1(f4 - M, 0.0f, f3));
                float M2 = gl.M(8.0f);
                float f5 = translationY;
                linearLayout.setTranslationY(gl.S1(f5 - M2, 0.0f, f3));
                rt rtVar2 = kn4Var.a;
                linearLayout.setPivotX(rtVar2.getTranslationX() + gl.M(28.0f));
                linearLayout.setPivotY(rtVar2.getTranslationY() + gl.M(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(gl.S1(rtVar2.getWidth() / linearLayout.getWidth(), 1.0f, f3));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(gl.S1(rtVar2.getHeight() / linearLayout.getHeight(), 1.0f, f3));
                }
                rtVar2.setTranslationX(gl.S1(f4, (kn4Var.getWidth() / 2.0f) - gl.M(28.0f), f3));
                rtVar2.setTranslationY(gl.S1(f5, (kn4Var.getHeight() / 2.0f) - gl.M(28.0f), f3));
                rtVar2.setAlpha(1.0f - f3);
                window.setStatusBarColor(yn2.f(f3, kn4Var.w, 2046820352));
                kn4Var.invalidate();
            }
        });
        tuaVar.a(new yt3() { // from class: hn4
            @Override // yt3
            public final void a(tua tuaVar2, boolean z2, float f, float f2) {
                kn4 kn4Var = kn4.this;
                rt rtVar2 = kn4Var.a;
                rtVar2.setTranslationX(translationX);
                rtVar2.setTranslationY(translationY);
                if (z) {
                    return;
                }
                kn4Var.x.setVisibility(8);
            }
        });
        tuaVar.h();
    }

    public final void d() {
        rf0 h0 = ctb.h0(gl.M(56.0f), ctb.w0(null, ctb.P9, false), ctb.w0(null, ctb.Q9, false));
        Drawable mutate = getResources().getDrawable(R.drawable.floating_shadow).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        co2 co2Var = new co2(mutate, h0, 0, 0);
        int M = gl.M(56.0f);
        int M2 = gl.M(56.0f);
        co2Var.e = M;
        co2Var.f = M2;
        this.b = co2Var;
        Drawable drawable = getResources().getDrawable(R.drawable.popup_fixed_alert3);
        aub.x(this, drawable, ctb.h5, null, mode);
        this.x.setBackground(drawable);
        aub.X(this.y, ctb.j5, null);
        invalidate();
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.q4) {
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
        rt rtVar = this.a;
        rtVar.setTranslationX((f == -1.0f || f >= ((float) displayMetrics.widthPixels) / 2.0f) ? a(displayMetrics, 2.1474836E9f) : a(displayMetrics, -2.1474836E9f));
        rtVar.setTranslationY(f2 == -1.0f ? b(displayMetrics, 2.1474836E9f) : b(displayMetrics, f2));
        tua tuaVar = new tua(rtVar, tua.o, rtVar.getTranslationX());
        uua uuaVar = new uua(rtVar.getTranslationX());
        uuaVar.b(650.0f);
        uuaVar.a(0.75f);
        tuaVar.m = uuaVar;
        this.c = tuaVar;
        tua tuaVar2 = new tua(rtVar, tua.p, rtVar.getTranslationY());
        uua uuaVar2 = new uua(rtVar.getTranslationY());
        uuaVar2.b(650.0f);
        uuaVar2.a(0.75f);
        tuaVar2.m = uuaVar2;
        this.d = tuaVar2;
        nr7.e().b(this, nr7.q4);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.c.d();
        this.d.d();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        rt rtVar = this.a;
        rtVar.setTranslationX(a(displayMetrics, rtVar.getTranslationX() >= ((float) displayMetrics.widthPixels) / 2.0f ? 2.1474836E9f : -2.1474836E9f));
        rtVar.setTranslationY(b(displayMetrics, rtVar.getTranslationY()));
        this.c.m.i = rtVar.getTranslationX();
        this.d.m.i = rtVar.getTranslationY();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.d();
        this.d.d();
        nr7.e().n(this, nr7.q4);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        rt rtVar = this.a;
        canvas.translate(rtVar.getTranslationX(), rtVar.getTranslationY());
        canvas.scale(rtVar.getScaleX(), rtVar.getScaleY(), rtVar.getPivotX(), rtVar.getPivotY());
        this.b.setAlpha((int) (rtVar.getAlpha() * 255.0f));
        this.b.setBounds(rtVar.getLeft(), rtVar.getTop(), rtVar.getRight(), rtVar.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
