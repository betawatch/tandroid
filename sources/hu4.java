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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hu4 extends FrameLayout implements f38 {
    public uo9 H;
    public ArrayList I;
    public int J;
    public wga a;
    public sr2 b;
    public g9b c;
    public g9b d;
    public SharedPreferences e;
    public boolean f;
    public boolean h;
    public boolean n;
    public cu4 r;
    public boolean s;
    public int w;
    public LinearLayout x;
    public TextView y;

    public static float a(DisplayMetrics displayMetrics, float f) {
        return qhf.a(f, cn.M(16.0f), displayMetrics.widthPixels - cn.M(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return qhf.a(f, cn.M(16.0f), displayMetrics.heightPixels - cn.M(72.0f));
    }

    private List<zt4> getBuiltInDebugItems() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zt4("Theme"));
        arrayList.add(new zt4("Draw action bar shadow", new xs3((byte) 6)));
        arrayList.add(new zt4(xo6.M0(2131751570, null)));
        arrayList.add(new zt4(xo6.M0(yxa.F0 ? 2131751561 : 2131751553, null), new cu4(this, (byte) 0)));
        arrayList.add(new zt4(l8c.I.o() ? "Switch to day theme" : "Switch to dark theme", new xs3((byte) 7)));
        arrayList.add(new zt4(xo6.M0(2131751536, null), new cu4(this, (byte) 1)));
        return arrayList;
    }

    public final void c(final boolean z) {
        wga wgaVar = this.a;
        ArrayList arrayList = this.I;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                hx5 O = ((LaunchActivity) getContext()).O();
                if (O instanceof au4) {
                    arrayList.addAll(((au4) O).I());
                }
                ActionBarLayout actionBarLayout = ((LaunchActivity) getContext()).u0;
                if (actionBarLayout != null) {
                    arrayList.addAll(actionBarLayout.I());
                }
                ActionBarLayout actionBarLayout2 = ((LaunchActivity) getContext()).t0;
                if (actionBarLayout2 != null) {
                    arrayList.addAll(actionBarLayout2.I());
                }
            }
            arrayList.addAll(getBuiltInDebugItems());
            this.H.getAdapter().f();
        }
        final Window window = ((Activity) getContext()).getWindow();
        if (z) {
            this.w = window.getStatusBarColor();
        }
        final float translationX = wgaVar.getTranslationX();
        final float translationY = wgaVar.getTranslationY();
        g9b g9bVar = new g9b(new tt4(z ? 0.0f : 1000.0f));
        h9b k = ds1.k(1000.0f, 900.0f, 1.0f);
        k.i = z ? 1000.0f : 0.0f;
        g9bVar.m = k;
        g9bVar.b(new mz3() { // from class: du4
            @Override // mz3
            public final void a(g9b g9bVar2, float f, float f2) {
                float f3 = f / 1000.0f;
                hu4 hu4Var = hu4.this;
                LinearLayout linearLayout = hu4Var.x;
                linearLayout.setAlpha(f3);
                float M = cn.M(8.0f);
                float f4 = translationX;
                linearLayout.setTranslationX(cn.V1(f4 - M, 0.0f, f3));
                float M2 = cn.M(8.0f);
                float f5 = translationY;
                linearLayout.setTranslationY(cn.V1(f5 - M2, 0.0f, f3));
                wga wgaVar2 = hu4Var.a;
                linearLayout.setPivotX(wgaVar2.getTranslationX() + cn.M(28.0f));
                linearLayout.setPivotY(wgaVar2.getTranslationY() + cn.M(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(cn.V1(wgaVar2.getWidth() / linearLayout.getWidth(), 1.0f, f3));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(cn.V1(wgaVar2.getHeight() / linearLayout.getHeight(), 1.0f, f3));
                }
                wgaVar2.setTranslationX(cn.V1(f4, (hu4Var.getWidth() / 2.0f) - cn.M(28.0f), f3));
                wgaVar2.setTranslationY(cn.V1(f5, (hu4Var.getHeight() / 2.0f) - cn.M(28.0f), f3));
                wgaVar2.setAlpha(1.0f - f3);
                window.setStatusBarColor(or2.f(f3, hu4Var.w, 2046820352));
                hu4Var.invalidate();
            }
        });
        g9bVar.a(new lz3() { // from class: eu4
            @Override // lz3
            public final void a(g9b g9bVar2, boolean z2, float f, float f2) {
                hu4 hu4Var = hu4.this;
                wga wgaVar2 = hu4Var.a;
                wgaVar2.setTranslationX(translationX);
                wgaVar2.setTranslationY(translationY);
                if (z) {
                    return;
                }
                hu4Var.x.setVisibility(8);
            }
        });
        g9bVar.h();
    }

    public final void d() {
        l4a g0 = l8c.g0(cn.M(56.0f), l8c.v0(null, l8c.J9, false), l8c.v0(null, l8c.K9, false));
        Drawable mutate = getResources().getDrawable(R.drawable.floating_shadow).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        sr2 sr2Var = new sr2(mutate, g0, 0, 0);
        int M = cn.M(56.0f);
        int M2 = cn.M(56.0f);
        sr2Var.e = M;
        sr2Var.f = M2;
        this.b = sr2Var;
        Drawable drawable = getResources().getDrawable(R.drawable.popup_fixed_alert3);
        n9c.x(this, drawable, l8c.b5, null, mode);
        this.x.setBackground(drawable);
        n9c.X(this.y, l8c.d5, null);
        invalidate();
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.w4) {
            d();
            this.H.getAdapter().f();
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
        wga wgaVar = this.a;
        wgaVar.setTranslationX((f == -1.0f || f >= ((float) displayMetrics.widthPixels) / 2.0f) ? a(displayMetrics, 2.1474836E9f) : a(displayMetrics, -2.1474836E9f));
        wgaVar.setTranslationY(f2 == -1.0f ? b(displayMetrics, 2.1474836E9f) : b(displayMetrics, f2));
        g9b g9bVar = new g9b(wgaVar, g9b.o, wgaVar.getTranslationX());
        h9b h9bVar = new h9b(wgaVar.getTranslationX());
        h9bVar.b(650.0f);
        h9bVar.a(0.75f);
        g9bVar.m = h9bVar;
        this.c = g9bVar;
        g9b g9bVar2 = new g9b(wgaVar, g9b.p, wgaVar.getTranslationY());
        h9b h9bVar2 = new h9b(wgaVar.getTranslationY());
        h9bVar2.b(650.0f);
        h9bVar2.a(0.75f);
        g9bVar2.m = h9bVar2;
        this.d = g9bVar2;
        j38.e().b(this, j38.w4);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.c.d();
        this.d.d();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        wga wgaVar = this.a;
        wgaVar.setTranslationX(a(displayMetrics, wgaVar.getTranslationX() >= ((float) displayMetrics.widthPixels) / 2.0f ? 2.1474836E9f : -2.1474836E9f));
        wgaVar.setTranslationY(b(displayMetrics, wgaVar.getTranslationY()));
        this.c.m.i = wgaVar.getTranslationX();
        this.d.m.i = wgaVar.getTranslationY();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.d();
        this.d.d();
        j38.e().n(this, j38.w4);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        wga wgaVar = this.a;
        canvas.translate(wgaVar.getTranslationX(), wgaVar.getTranslationY());
        canvas.scale(wgaVar.getScaleX(), wgaVar.getScaleY(), wgaVar.getPivotX(), wgaVar.getPivotY());
        this.b.setAlpha((int) (wgaVar.getAlpha() * 255.0f));
        this.b.setBounds(wgaVar.getLeft(), wgaVar.getTop(), wgaVar.getRight(), wgaVar.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
