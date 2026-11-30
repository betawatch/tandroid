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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mm4 extends FrameLayout implements hq7 {
    public ra9 E;
    public ArrayList F;
    public int G;
    public st a;
    public jn2 b;
    public pta c;
    public pta d;
    public SharedPreferences e;
    public boolean f;
    public boolean h;
    public boolean n;
    public hm4 r;
    public boolean s;
    public int w;
    public LinearLayout x;
    public TextView y;

    public static float a(DisplayMetrics displayMetrics, float f) {
        return xxe.a(f, hl.M(16.0f), displayMetrics.widthPixels - hl.M(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return xxe.a(f, hl.M(16.0f), displayMetrics.heightPixels - hl.M(72.0f));
    }

    private List<em4> getBuiltInDebugItems() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new em4("Theme"));
        arrayList.add(new em4("Draw action bar shadow", new wm3((byte) 7)));
        arrayList.add(new em4("Show blur settings", new hm4(this, (byte) 0)));
        arrayList.add(new em4(xd6.M0(2131751604, null)));
        arrayList.add(new em4(xd6.M0(qia.F0 ? 2131751595 : 2131751587, null), new hm4(this, (byte) 1)));
        arrayList.add(new em4(xrb.I.o() ? "Switch to day theme" : "Switch to dark theme", new wm3((byte) 8)));
        arrayList.add(new em4(xd6.M0(2131751570, null), new hm4(this, (byte) 2)));
        return arrayList;
    }

    public final void c(final boolean z) {
        st stVar = this.a;
        ArrayList arrayList = this.F;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                zm5 N = ((LaunchActivity) getContext()).N();
                if (N instanceof fm4) {
                    arrayList.addAll(((fm4) N).D());
                }
                ActionBarLayout actionBarLayout = ((LaunchActivity) getContext()).r0;
                if (actionBarLayout != null) {
                    arrayList.addAll(actionBarLayout.D());
                }
                ActionBarLayout actionBarLayout2 = ((LaunchActivity) getContext()).q0;
                if (actionBarLayout2 != null) {
                    arrayList.addAll(actionBarLayout2.D());
                }
            }
            arrayList.addAll(getBuiltInDebugItems());
            this.E.getAdapter().f();
        }
        final Window window = ((Activity) getContext()).getWindow();
        if (z) {
            this.w = window.getStatusBarColor();
        }
        final float translationX = stVar.getTranslationX();
        final float translationY = stVar.getTranslationY();
        pta ptaVar = new pta(new yl4(z ? 0.0f : 1000.0f));
        qta j = dp1.j(1000.0f, 900.0f, 1.0f);
        j.i = z ? 1000.0f : 0.0f;
        ptaVar.m = j;
        ptaVar.b(new et3() { // from class: im4
            @Override // et3
            public final void a(pta ptaVar2, float f, float f2) {
                float f3 = f / 1000.0f;
                mm4 mm4Var = mm4.this;
                LinearLayout linearLayout = mm4Var.x;
                linearLayout.setAlpha(f3);
                float M = hl.M(8.0f);
                float f4 = translationX;
                linearLayout.setTranslationX(hl.S1(f4 - M, 0.0f, f3));
                float M2 = hl.M(8.0f);
                float f5 = translationY;
                linearLayout.setTranslationY(hl.S1(f5 - M2, 0.0f, f3));
                st stVar2 = mm4Var.a;
                linearLayout.setPivotX(stVar2.getTranslationX() + hl.M(28.0f));
                linearLayout.setPivotY(stVar2.getTranslationY() + hl.M(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(hl.S1(stVar2.getWidth() / linearLayout.getWidth(), 1.0f, f3));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(hl.S1(stVar2.getHeight() / linearLayout.getHeight(), 1.0f, f3));
                }
                stVar2.setTranslationX(hl.S1(f4, (mm4Var.getWidth() / 2.0f) - hl.M(28.0f), f3));
                stVar2.setTranslationY(hl.S1(f5, (mm4Var.getHeight() / 2.0f) - hl.M(28.0f), f3));
                stVar2.setAlpha(1.0f - f3);
                window.setStatusBarColor(fn2.f(f3, mm4Var.w, 2046820352));
                mm4Var.invalidate();
            }
        });
        ptaVar.a(new dt3() { // from class: jm4
            @Override // dt3
            public final void a(pta ptaVar2, boolean z2, float f, float f2) {
                mm4 mm4Var = mm4.this;
                st stVar2 = mm4Var.a;
                stVar2.setTranslationX(translationX);
                stVar2.setTranslationY(translationY);
                if (z) {
                    return;
                }
                mm4Var.x.setVisibility(8);
            }
        });
        ptaVar.h();
    }

    public final void d() {
        hf0 h0 = xrb.h0(hl.M(56.0f), xrb.w0(null, xrb.P9, false), xrb.w0(null, xrb.Q9, false));
        Drawable mutate = getResources().getDrawable(R.drawable.floating_shadow).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        jn2 jn2Var = new jn2(mutate, h0, 0, 0);
        int M = hl.M(56.0f);
        int M2 = hl.M(56.0f);
        jn2Var.e = M;
        jn2Var.f = M2;
        this.b = jn2Var;
        Drawable drawable = getResources().getDrawable(R.drawable.popup_fixed_alert3);
        vsb.x(this, drawable, xrb.h5, null, mode);
        this.x.setBackground(drawable);
        vsb.X(this.y, xrb.j5, null);
        invalidate();
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.q4) {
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
        st stVar = this.a;
        stVar.setTranslationX((f == -1.0f || f >= ((float) displayMetrics.widthPixels) / 2.0f) ? a(displayMetrics, 2.1474836E9f) : a(displayMetrics, -2.1474836E9f));
        stVar.setTranslationY(f2 == -1.0f ? b(displayMetrics, 2.1474836E9f) : b(displayMetrics, f2));
        pta ptaVar = new pta(stVar, pta.o, stVar.getTranslationX());
        qta qtaVar = new qta(stVar.getTranslationX());
        qtaVar.b(650.0f);
        qtaVar.a(0.75f);
        ptaVar.m = qtaVar;
        this.c = ptaVar;
        pta ptaVar2 = new pta(stVar, pta.p, stVar.getTranslationY());
        qta qtaVar2 = new qta(stVar.getTranslationY());
        qtaVar2.b(650.0f);
        qtaVar2.a(0.75f);
        ptaVar2.m = qtaVar2;
        this.d = ptaVar2;
        lq7.e().b(this, lq7.q4);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.c.d();
        this.d.d();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        st stVar = this.a;
        stVar.setTranslationX(a(displayMetrics, stVar.getTranslationX() >= ((float) displayMetrics.widthPixels) / 2.0f ? 2.1474836E9f : -2.1474836E9f));
        stVar.setTranslationY(b(displayMetrics, stVar.getTranslationY()));
        this.c.m.i = stVar.getTranslationX();
        this.d.m.i = stVar.getTranslationY();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.d();
        this.d.d();
        lq7.e().n(this, lq7.q4);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        st stVar = this.a;
        canvas.translate(stVar.getTranslationX(), stVar.getTranslationY());
        canvas.scale(stVar.getScaleX(), stVar.getScaleY(), stVar.getPivotX(), stVar.getPivotY());
        this.b.setAlpha((int) (stVar.getAlpha() * 255.0f));
        this.b.setBounds(stVar.getLeft(), stVar.getTop(), stVar.getRight(), stVar.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
