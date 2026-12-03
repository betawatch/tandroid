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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class fo4 extends FrameLayout implements as7 {
    public mc9 E;
    public ArrayList F;
    public int G;
    public fu a;
    public qo2 b;
    public nva c;
    public nva d;
    public SharedPreferences e;
    public boolean f;
    public boolean h;
    public boolean n;
    public zn4 r;
    public boolean s;
    public int w;
    public LinearLayout x;
    public TextView y;

    public static float a(DisplayMetrics displayMetrics, float f) {
        return yze.a(f, pl.M(16.0f), displayMetrics.widthPixels - pl.M(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return yze.a(f, pl.M(16.0f), displayMetrics.heightPixels - pl.M(72.0f));
    }

    private List<wn4> getBuiltInDebugItems() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wn4("Theme"));
        arrayList.add(new wn4("Draw action bar shadow", new ho3((byte) 7)));
        arrayList.add(new wn4("Show blur settings", new zn4(this, (byte) 0)));
        arrayList.add(new wn4(qf6.M0(2131751604, null)));
        arrayList.add(new wn4(qf6.M0(mka.E0 ? 2131751595 : 2131751587, null), new zn4(this, (byte) 1)));
        arrayList.add(new wn4(wtb.I.o() ? "Switch to day theme" : "Switch to dark theme", new ho3((byte) 8)));
        arrayList.add(new wn4(qf6.M0(2131751570, null), new zn4(this, (byte) 2)));
        return arrayList;
    }

    public final void c(final boolean z) {
        fu fuVar = this.a;
        ArrayList arrayList = this.F;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                so5 N = ((LaunchActivity) getContext()).N();
                if (N instanceof xn4) {
                    arrayList.addAll(((xn4) N).E());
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
        final float translationX = fuVar.getTranslationX();
        final float translationY = fuVar.getTranslationY();
        nva nvaVar = new nva(new qn4(z ? 0.0f : 1000.0f));
        ova k = dq1.k(1000.0f, 900.0f, 1.0f);
        k.i = z ? 1000.0f : 0.0f;
        nvaVar.m = k;
        nvaVar.b(new tu3() { // from class: ao4
            @Override // tu3
            public final void a(nva nvaVar2, float f, float f2) {
                float f3 = f / 1000.0f;
                fo4 fo4Var = fo4.this;
                LinearLayout linearLayout = fo4Var.x;
                linearLayout.setAlpha(f3);
                float M = pl.M(8.0f);
                float f4 = translationX;
                linearLayout.setTranslationX(pl.T1(f4 - M, 0.0f, f3));
                float M2 = pl.M(8.0f);
                float f5 = translationY;
                linearLayout.setTranslationY(pl.T1(f5 - M2, 0.0f, f3));
                fu fuVar2 = fo4Var.a;
                linearLayout.setPivotX(fuVar2.getTranslationX() + pl.M(28.0f));
                linearLayout.setPivotY(fuVar2.getTranslationY() + pl.M(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(pl.T1(fuVar2.getWidth() / linearLayout.getWidth(), 1.0f, f3));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(pl.T1(fuVar2.getHeight() / linearLayout.getHeight(), 1.0f, f3));
                }
                fuVar2.setTranslationX(pl.T1(f4, (fo4Var.getWidth() / 2.0f) - pl.M(28.0f), f3));
                fuVar2.setTranslationY(pl.T1(f5, (fo4Var.getHeight() / 2.0f) - pl.M(28.0f), f3));
                fuVar2.setAlpha(1.0f - f3);
                window.setStatusBarColor(mo2.f(f3, fo4Var.w, 2046820352));
                fo4Var.invalidate();
            }
        });
        nvaVar.a(new su3() { // from class: bo4
            @Override // su3
            public final void a(nva nvaVar2, boolean z2, float f, float f2) {
                fo4 fo4Var = fo4.this;
                fu fuVar2 = fo4Var.a;
                fuVar2.setTranslationX(translationX);
                fuVar2.setTranslationY(translationY);
                if (z) {
                    return;
                }
                fo4Var.x.setVisibility(8);
            }
        });
        nvaVar.h();
    }

    public final void d() {
        fg0 h0 = wtb.h0(pl.M(56.0f), wtb.w0(null, wtb.P9, false), wtb.w0(null, wtb.Q9, false));
        Drawable mutate = getResources().getDrawable(R.drawable.floating_shadow).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        qo2 qo2Var = new qo2(mutate, h0, 0, 0);
        int M = pl.M(56.0f);
        int M2 = pl.M(56.0f);
        qo2Var.e = M;
        qo2Var.f = M2;
        this.b = qo2Var;
        Drawable drawable = getResources().getDrawable(R.drawable.popup_fixed_alert3);
        uub.x(this, drawable, wtb.h5, null, mode);
        this.x.setBackground(drawable);
        uub.X(this.y, wtb.j5, null);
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
        fu fuVar = this.a;
        fuVar.setTranslationX((f == -1.0f || f >= ((float) displayMetrics.widthPixels) / 2.0f) ? a(displayMetrics, 2.1474836E9f) : a(displayMetrics, -2.1474836E9f));
        fuVar.setTranslationY(f2 == -1.0f ? b(displayMetrics, 2.1474836E9f) : b(displayMetrics, f2));
        nva nvaVar = new nva(fuVar, nva.o, fuVar.getTranslationX());
        ova ovaVar = new ova(fuVar.getTranslationX());
        ovaVar.b(650.0f);
        ovaVar.a(0.75f);
        nvaVar.m = ovaVar;
        this.c = nvaVar;
        nva nvaVar2 = new nva(fuVar, nva.p, fuVar.getTranslationY());
        ova ovaVar2 = new ova(fuVar.getTranslationY());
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
        fu fuVar = this.a;
        fuVar.setTranslationX(a(displayMetrics, fuVar.getTranslationX() >= ((float) displayMetrics.widthPixels) / 2.0f ? 2.1474836E9f : -2.1474836E9f));
        fuVar.setTranslationY(b(displayMetrics, fuVar.getTranslationY()));
        this.c.m.i = fuVar.getTranslationX();
        this.d.m.i = fuVar.getTranslationY();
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
        fu fuVar = this.a;
        canvas.translate(fuVar.getTranslationX(), fuVar.getTranslationY());
        canvas.scale(fuVar.getScaleX(), fuVar.getScaleY(), fuVar.getPivotX(), fuVar.getPivotY());
        this.b.setAlpha((int) (fuVar.getAlpha() * 255.0f));
        this.b.setBounds(fuVar.getLeft(), fuVar.getTop(), fuVar.getRight(), fuVar.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
