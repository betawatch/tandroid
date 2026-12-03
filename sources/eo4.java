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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class eo4 extends FrameLayout implements as7 {
    public mc9 E;
    public ArrayList F;
    public int G;
    public eu a;
    public po2 b;
    public nva c;
    public nva d;
    public SharedPreferences e;
    public boolean f;
    public boolean h;
    public boolean n;
    public yn4 r;
    public boolean s;
    public int w;
    public LinearLayout x;
    public TextView y;

    public static float a(DisplayMetrics displayMetrics, float f) {
        return zze.a(f, ol.M(16.0f), displayMetrics.widthPixels - ol.M(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return zze.a(f, ol.M(16.0f), displayMetrics.heightPixels - ol.M(72.0f));
    }

    private List<vn4> getBuiltInDebugItems() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new vn4("Theme"));
        arrayList.add(new vn4("Draw action bar shadow", new go3((byte) 7)));
        arrayList.add(new vn4("Show blur settings", new yn4(this, (byte) 0)));
        arrayList.add(new vn4(pf6.M0(2131751604, null)));
        arrayList.add(new vn4(pf6.M0(mka.E0 ? 2131751595 : 2131751587, null), new yn4(this, (byte) 1)));
        arrayList.add(new vn4(xtb.I.o() ? "Switch to day theme" : "Switch to dark theme", new go3((byte) 8)));
        arrayList.add(new vn4(pf6.M0(2131751570, null), new yn4(this, (byte) 2)));
        return arrayList;
    }

    public final void c(final boolean z) {
        eu euVar = this.a;
        ArrayList arrayList = this.F;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                ro5 N = ((LaunchActivity) getContext()).N();
                if (N instanceof wn4) {
                    arrayList.addAll(((wn4) N).E());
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
        final float translationX = euVar.getTranslationX();
        final float translationY = euVar.getTranslationY();
        nva nvaVar = new nva(new pn4(z ? 0.0f : 1000.0f));
        ova j = cq1.j(1000.0f, 900.0f, 1.0f);
        j.i = z ? 1000.0f : 0.0f;
        nvaVar.m = j;
        nvaVar.b(new su3() { // from class: zn4
            @Override // su3
            public final void a(nva nvaVar2, float f, float f2) {
                float f3 = f / 1000.0f;
                eo4 eo4Var = eo4.this;
                LinearLayout linearLayout = eo4Var.x;
                linearLayout.setAlpha(f3);
                float M = ol.M(8.0f);
                float f4 = translationX;
                linearLayout.setTranslationX(ol.S1(f4 - M, 0.0f, f3));
                float M2 = ol.M(8.0f);
                float f5 = translationY;
                linearLayout.setTranslationY(ol.S1(f5 - M2, 0.0f, f3));
                eu euVar2 = eo4Var.a;
                linearLayout.setPivotX(euVar2.getTranslationX() + ol.M(28.0f));
                linearLayout.setPivotY(euVar2.getTranslationY() + ol.M(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(ol.S1(euVar2.getWidth() / linearLayout.getWidth(), 1.0f, f3));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(ol.S1(euVar2.getHeight() / linearLayout.getHeight(), 1.0f, f3));
                }
                euVar2.setTranslationX(ol.S1(f4, (eo4Var.getWidth() / 2.0f) - ol.M(28.0f), f3));
                euVar2.setTranslationY(ol.S1(f5, (eo4Var.getHeight() / 2.0f) - ol.M(28.0f), f3));
                euVar2.setAlpha(1.0f - f3);
                window.setStatusBarColor(lo2.f(f3, eo4Var.w, 2046820352));
                eo4Var.invalidate();
            }
        });
        nvaVar.a(new ru3() { // from class: ao4
            @Override // ru3
            public final void a(nva nvaVar2, boolean z2, float f, float f2) {
                eo4 eo4Var = eo4.this;
                eu euVar2 = eo4Var.a;
                euVar2.setTranslationX(translationX);
                euVar2.setTranslationY(translationY);
                if (z) {
                    return;
                }
                eo4Var.x.setVisibility(8);
            }
        });
        nvaVar.h();
    }

    public final void d() {
        eg0 h0 = xtb.h0(ol.M(56.0f), xtb.w0(null, xtb.P9, false), xtb.w0(null, xtb.Q9, false));
        Drawable mutate = getResources().getDrawable(R.drawable.floating_shadow).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        po2 po2Var = new po2(mutate, h0, 0, 0);
        int M = ol.M(56.0f);
        int M2 = ol.M(56.0f);
        po2Var.e = M;
        po2Var.f = M2;
        this.b = po2Var;
        Drawable drawable = getResources().getDrawable(R.drawable.popup_fixed_alert3);
        vub.x(this, drawable, xtb.h5, null, mode);
        this.x.setBackground(drawable);
        vub.X(this.y, xtb.j5, null);
        invalidate();
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.q4) {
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
        eu euVar = this.a;
        euVar.setTranslationX((f == -1.0f || f >= ((float) displayMetrics.widthPixels) / 2.0f) ? a(displayMetrics, 2.1474836E9f) : a(displayMetrics, -2.1474836E9f));
        euVar.setTranslationY(f2 == -1.0f ? b(displayMetrics, 2.1474836E9f) : b(displayMetrics, f2));
        nva nvaVar = new nva(euVar, nva.o, euVar.getTranslationX());
        ova ovaVar = new ova(euVar.getTranslationX());
        ovaVar.b(650.0f);
        ovaVar.a(0.75f);
        nvaVar.m = ovaVar;
        this.c = nvaVar;
        nva nvaVar2 = new nva(euVar, nva.p, euVar.getTranslationY());
        ova ovaVar2 = new ova(euVar.getTranslationY());
        ovaVar2.b(650.0f);
        ovaVar2.a(0.75f);
        nvaVar2.m = ovaVar2;
        this.d = nvaVar2;
        es7.e().b(this, es7.q4);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.c.d();
        this.d.d();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        eu euVar = this.a;
        euVar.setTranslationX(a(displayMetrics, euVar.getTranslationX() >= ((float) displayMetrics.widthPixels) / 2.0f ? 2.1474836E9f : -2.1474836E9f));
        euVar.setTranslationY(b(displayMetrics, euVar.getTranslationY()));
        this.c.m.i = euVar.getTranslationX();
        this.d.m.i = euVar.getTranslationY();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.d();
        this.d.d();
        es7.e().n(this, es7.q4);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        eu euVar = this.a;
        canvas.translate(euVar.getTranslationX(), euVar.getTranslationY());
        canvas.scale(euVar.getScaleX(), euVar.getScaleY(), euVar.getPivotX(), euVar.getPivotY());
        this.b.setAlpha((int) (euVar.getAlpha() * 255.0f));
        this.b.setBounds(euVar.getLeft(), euVar.getTop(), euVar.getRight(), euVar.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
