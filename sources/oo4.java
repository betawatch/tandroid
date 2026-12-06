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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class oo4 extends FrameLayout implements ut7 {
    public ce9 E;
    public ArrayList F;
    public int G;
    public ku a;
    public uo2 b;
    public jxa c;
    public jxa d;
    public SharedPreferences e;
    public boolean f;
    public boolean h;
    public boolean n;
    public jo4 r;
    public boolean s;
    public int w;
    public LinearLayout x;
    public TextView y;

    public static float a(DisplayMetrics displayMetrics, float f) {
        return t1f.a(f, ul.M(16.0f), displayMetrics.widthPixels - ul.M(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return t1f.a(f, ul.M(16.0f), displayMetrics.heightPixels - ul.M(72.0f));
    }

    private List<go4> getBuiltInDebugItems() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new go4("Theme"));
        arrayList.add(new go4("Draw action bar shadow", new no3((byte) 7)));
        arrayList.add(new go4(fg6.M0(2131751605, null)));
        arrayList.add(new go4(fg6.M0(fma.E0 ? 2131751596 : 2131751588, null), new jo4(this, (byte) 0)));
        arrayList.add(new go4(svb.I.o() ? "Switch to day theme" : "Switch to dark theme", new no3((byte) 8)));
        arrayList.add(new go4(fg6.M0(2131751571, null), new jo4(this, (byte) 1)));
        return arrayList;
    }

    public final void c(final boolean z) {
        ku kuVar = this.a;
        ArrayList arrayList = this.F;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                fp5 N = ((LaunchActivity) getContext()).N();
                if (N instanceof ho4) {
                    arrayList.addAll(((ho4) N).E());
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
        final float translationX = kuVar.getTranslationX();
        final float translationY = kuVar.getTranslationY();
        jxa jxaVar = new jxa(new ao4(z ? 0.0f : 1000.0f));
        kxa l = iq1.l(1000.0f, 900.0f, 1.0f);
        l.i = z ? 1000.0f : 0.0f;
        jxaVar.m = l;
        jxaVar.b(new yu3() { // from class: ko4
            @Override // yu3
            public final void a(jxa jxaVar2, float f, float f2) {
                float f3 = f / 1000.0f;
                oo4 oo4Var = oo4.this;
                LinearLayout linearLayout = oo4Var.x;
                linearLayout.setAlpha(f3);
                float M = ul.M(8.0f);
                float f4 = translationX;
                linearLayout.setTranslationX(ul.T1(f4 - M, 0.0f, f3));
                float M2 = ul.M(8.0f);
                float f5 = translationY;
                linearLayout.setTranslationY(ul.T1(f5 - M2, 0.0f, f3));
                ku kuVar2 = oo4Var.a;
                linearLayout.setPivotX(kuVar2.getTranslationX() + ul.M(28.0f));
                linearLayout.setPivotY(kuVar2.getTranslationY() + ul.M(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(ul.T1(kuVar2.getWidth() / linearLayout.getWidth(), 1.0f, f3));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(ul.T1(kuVar2.getHeight() / linearLayout.getHeight(), 1.0f, f3));
                }
                kuVar2.setTranslationX(ul.T1(f4, (oo4Var.getWidth() / 2.0f) - ul.M(28.0f), f3));
                kuVar2.setTranslationY(ul.T1(f5, (oo4Var.getHeight() / 2.0f) - ul.M(28.0f), f3));
                kuVar2.setAlpha(1.0f - f3);
                window.setStatusBarColor(qo2.f(f3, oo4Var.w, 2046820352));
                oo4Var.invalidate();
            }
        });
        jxaVar.a(new xu3() { // from class: lo4
            @Override // xu3
            public final void a(jxa jxaVar2, boolean z2, float f, float f2) {
                oo4 oo4Var = oo4.this;
                ku kuVar2 = oo4Var.a;
                kuVar2.setTranslationX(translationX);
                kuVar2.setTranslationY(translationY);
                if (z) {
                    return;
                }
                oo4Var.x.setVisibility(8);
            }
        });
        jxaVar.h();
    }

    public final void d() {
        kg0 h0 = svb.h0(ul.M(56.0f), svb.x0(null, svb.P9, false), svb.x0(null, svb.Q9, false));
        Drawable mutate = getResources().getDrawable(R.drawable.floating_shadow).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        uo2 uo2Var = new uo2(mutate, h0, 0, 0);
        int M = ul.M(56.0f);
        int M2 = ul.M(56.0f);
        uo2Var.e = M;
        uo2Var.f = M2;
        this.b = uo2Var;
        Drawable drawable = getResources().getDrawable(R.drawable.popup_fixed_alert3);
        qwb.x(this, drawable, svb.h5, null, mode);
        this.x.setBackground(drawable);
        qwb.X(this.y, svb.j5, null);
        invalidate();
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.s4) {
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
        ku kuVar = this.a;
        kuVar.setTranslationX((f == -1.0f || f >= ((float) displayMetrics.widthPixels) / 2.0f) ? a(displayMetrics, 2.1474836E9f) : a(displayMetrics, -2.1474836E9f));
        kuVar.setTranslationY(f2 == -1.0f ? b(displayMetrics, 2.1474836E9f) : b(displayMetrics, f2));
        jxa jxaVar = new jxa(kuVar, jxa.o, kuVar.getTranslationX());
        kxa kxaVar = new kxa(kuVar.getTranslationX());
        kxaVar.b(650.0f);
        kxaVar.a(0.75f);
        jxaVar.m = kxaVar;
        this.c = jxaVar;
        jxa jxaVar2 = new jxa(kuVar, jxa.p, kuVar.getTranslationY());
        kxa kxaVar2 = new kxa(kuVar.getTranslationY());
        kxaVar2.b(650.0f);
        kxaVar2.a(0.75f);
        jxaVar2.m = kxaVar2;
        this.d = jxaVar2;
        yt7.e().b(this, yt7.s4);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.c.d();
        this.d.d();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        ku kuVar = this.a;
        kuVar.setTranslationX(a(displayMetrics, kuVar.getTranslationX() >= ((float) displayMetrics.widthPixels) / 2.0f ? 2.1474836E9f : -2.1474836E9f));
        kuVar.setTranslationY(b(displayMetrics, kuVar.getTranslationY()));
        this.c.m.i = kuVar.getTranslationX();
        this.d.m.i = kuVar.getTranslationY();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.d();
        this.d.d();
        yt7.e().n(this, yt7.s4);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        ku kuVar = this.a;
        canvas.translate(kuVar.getTranslationX(), kuVar.getTranslationY());
        canvas.scale(kuVar.getScaleX(), kuVar.getScaleY(), kuVar.getPivotX(), kuVar.getPivotY());
        this.b.setAlpha((int) (kuVar.getAlpha() * 255.0f));
        this.b.setBounds(kuVar.getLeft(), kuVar.getTop(), kuVar.getRight(), kuVar.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
