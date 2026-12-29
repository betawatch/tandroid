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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class dq4 extends FrameLayout implements ax7 {
    public ch9 H;
    public ArrayList I;
    public int J;
    public p8a a;
    public wo2 b;
    public sza c;
    public sza d;
    public SharedPreferences e;
    public boolean f;
    public boolean h;
    public boolean n;
    public yp4 r;
    public boolean s;
    public int w;
    public LinearLayout x;
    public TextView y;

    public static float a(DisplayMetrics displayMetrics, float f) {
        return mvh.a(f, nm.M(16.0f), displayMetrics.widthPixels - nm.M(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return mvh.a(f, nm.M(16.0f), displayMetrics.heightPixels - nm.M(72.0f));
    }

    private List<vp4> getBuiltInDebugItems() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new vp4("Theme"));
        arrayList.add(new vp4("Draw action bar shadow", new xq3((byte) 5)));
        arrayList.add(new vp4(fj6.M0(2131751570, null)));
        arrayList.add(new vp4(fj6.M0(apa.F0 ? 2131751561 : 2131751553, null), new yp4(this, (byte) 0)));
        arrayList.add(new vp4(yle.I.o() ? "Switch to day theme" : "Switch to dark theme", new xq3((byte) 6)));
        arrayList.add(new vp4(fj6.M0(2131751536, null), new yp4(this, (byte) 1)));
        return arrayList;
    }

    public final void c(final boolean z) {
        p8a p8aVar = this.a;
        ArrayList arrayList = this.I;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                lr5 O = ((LaunchActivity) getContext()).O();
                if (O instanceof wp4) {
                    arrayList.addAll(((wp4) O).J());
                }
                ActionBarLayout actionBarLayout = ((LaunchActivity) getContext()).u0;
                if (actionBarLayout != null) {
                    arrayList.addAll(actionBarLayout.J());
                }
                ActionBarLayout actionBarLayout2 = ((LaunchActivity) getContext()).t0;
                if (actionBarLayout2 != null) {
                    arrayList.addAll(actionBarLayout2.J());
                }
            }
            arrayList.addAll(getBuiltInDebugItems());
            this.H.getAdapter().f();
        }
        final Window window = ((Activity) getContext()).getWindow();
        if (z) {
            this.w = window.getStatusBarColor();
        }
        final float translationX = p8aVar.getTranslationX();
        final float translationY = p8aVar.getTranslationY();
        sza szaVar = new sza(new pp4(z ? 0.0f : 1000.0f));
        tza k = oq1.k(1000.0f, 900.0f, 1.0f);
        k.i = z ? 1000.0f : 0.0f;
        szaVar.m = k;
        szaVar.b(new gw3() { // from class: zp4
            @Override // gw3
            public final void a(sza szaVar2, float f, float f2) {
                float f3 = f / 1000.0f;
                dq4 dq4Var = dq4.this;
                LinearLayout linearLayout = dq4Var.x;
                linearLayout.setAlpha(f3);
                float M = nm.M(8.0f);
                float f4 = translationX;
                linearLayout.setTranslationX(nm.V1(f4 - M, 0.0f, f3));
                float M2 = nm.M(8.0f);
                float f5 = translationY;
                linearLayout.setTranslationY(nm.V1(f5 - M2, 0.0f, f3));
                p8a p8aVar2 = dq4Var.a;
                linearLayout.setPivotX(p8aVar2.getTranslationX() + nm.M(28.0f));
                linearLayout.setPivotY(p8aVar2.getTranslationY() + nm.M(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(nm.V1(p8aVar2.getWidth() / linearLayout.getWidth(), 1.0f, f3));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(nm.V1(p8aVar2.getHeight() / linearLayout.getHeight(), 1.0f, f3));
                }
                p8aVar2.setTranslationX(nm.V1(f4, (dq4Var.getWidth() / 2.0f) - nm.M(28.0f), f3));
                p8aVar2.setTranslationY(nm.V1(f5, (dq4Var.getHeight() / 2.0f) - nm.M(28.0f), f3));
                p8aVar2.setAlpha(1.0f - f3);
                window.setStatusBarColor(so2.f(f3, dq4Var.w, 2046820352));
                dq4Var.invalidate();
            }
        });
        szaVar.a(new fw3() { // from class: aq4
            @Override // fw3
            public final void a(sza szaVar2, boolean z2, float f, float f2) {
                dq4 dq4Var = dq4.this;
                p8a p8aVar2 = dq4Var.a;
                p8aVar2.setTranslationX(translationX);
                p8aVar2.setTranslationY(translationY);
                if (z) {
                    return;
                }
                dq4Var.x.setVisibility(8);
            }
        });
        szaVar.h();
    }

    public final void d() {
        qw9 g0 = yle.g0(nm.M(56.0f), yle.v0(null, yle.J9, false), yle.v0(null, yle.K9, false));
        Drawable mutate = getResources().getDrawable(R.drawable.floating_shadow).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        wo2 wo2Var = new wo2(mutate, g0, 0, 0);
        int M = nm.M(56.0f);
        int M2 = nm.M(56.0f);
        wo2Var.e = M;
        wo2Var.f = M2;
        this.b = wo2Var;
        Drawable drawable = getResources().getDrawable(R.drawable.popup_fixed_alert3);
        ane.x(this, drawable, yle.b5, null, mode);
        this.x.setBackground(drawable);
        ane.X(this.y, yle.d5, null);
        invalidate();
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.w4) {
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
        p8a p8aVar = this.a;
        p8aVar.setTranslationX((f == -1.0f || f >= ((float) displayMetrics.widthPixels) / 2.0f) ? a(displayMetrics, 2.1474836E9f) : a(displayMetrics, -2.1474836E9f));
        p8aVar.setTranslationY(f2 == -1.0f ? b(displayMetrics, 2.1474836E9f) : b(displayMetrics, f2));
        sza szaVar = new sza(p8aVar, sza.o, p8aVar.getTranslationX());
        tza tzaVar = new tza(p8aVar.getTranslationX());
        tzaVar.b(650.0f);
        tzaVar.a(0.75f);
        szaVar.m = tzaVar;
        this.c = szaVar;
        sza szaVar2 = new sza(p8aVar, sza.p, p8aVar.getTranslationY());
        tza tzaVar2 = new tza(p8aVar.getTranslationY());
        tzaVar2.b(650.0f);
        tzaVar2.a(0.75f);
        szaVar2.m = tzaVar2;
        this.d = szaVar2;
        ex7.e().b(this, ex7.w4);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.c.d();
        this.d.d();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        p8a p8aVar = this.a;
        p8aVar.setTranslationX(a(displayMetrics, p8aVar.getTranslationX() >= ((float) displayMetrics.widthPixels) / 2.0f ? 2.1474836E9f : -2.1474836E9f));
        p8aVar.setTranslationY(b(displayMetrics, p8aVar.getTranslationY()));
        this.c.m.i = p8aVar.getTranslationX();
        this.d.m.i = p8aVar.getTranslationY();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.d();
        this.d.d();
        ex7.e().n(this, ex7.w4);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        p8a p8aVar = this.a;
        canvas.translate(p8aVar.getTranslationX(), p8aVar.getTranslationY());
        canvas.scale(p8aVar.getScaleX(), p8aVar.getScaleY(), p8aVar.getPivotX(), p8aVar.getPivotY());
        this.b.setAlpha((int) (p8aVar.getAlpha() * 255.0f));
        this.b.setBounds(p8aVar.getLeft(), p8aVar.getTop(), p8aVar.getRight(), p8aVar.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
