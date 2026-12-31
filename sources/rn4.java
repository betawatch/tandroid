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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rn4 extends FrameLayout implements ss7 {
    public rb9 H;
    public ArrayList I;
    public int J;
    public o2a a;
    public in2 b;
    public ata c;
    public ata d;
    public SharedPreferences e;
    public boolean f;
    public boolean h;
    public boolean n;
    public mn4 r;
    public boolean s;
    public int w;
    public LinearLayout x;
    public TextView y;

    public static float a(DisplayMetrics displayMetrics, float f) {
        return o3i.a(f, pm.M(16.0f), displayMetrics.widthPixels - pm.M(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return o3i.a(f, pm.M(16.0f), displayMetrics.heightPixels - pm.M(72.0f));
    }

    private List<jn4> getBuiltInDebugItems() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jn4("Theme"));
        arrayList.add(new jn4("Draw action bar shadow", new hp3((byte) 5)));
        arrayList.add(new jn4(rf6.M0(2131751570, null)));
        arrayList.add(new jn4(rf6.M0(oia.F0 ? 2131751561 : 2131751553, null), new mn4(this, (byte) 0)));
        arrayList.add(new jn4(ave.I.o() ? "Switch to day theme" : "Switch to dark theme", new hp3((byte) 6)));
        arrayList.add(new jn4(rf6.M0(2131751536, null), new mn4(this, (byte) 1)));
        return arrayList;
    }

    public final void c(final boolean z) {
        o2a o2aVar = this.a;
        ArrayList arrayList = this.I;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                fo5 O = ((LaunchActivity) getContext()).O();
                if (O instanceof kn4) {
                    arrayList.addAll(((kn4) O).I());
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
        final float translationX = o2aVar.getTranslationX();
        final float translationY = o2aVar.getTranslationY();
        ata ataVar = new ata(new dn4(z ? 0.0f : 1000.0f));
        bta k = vp1.k(1000.0f, 900.0f, 1.0f);
        k.i = z ? 1000.0f : 0.0f;
        ataVar.m = k;
        ataVar.b(new qu3() { // from class: nn4
            @Override // qu3
            public final void a(ata ataVar2, float f, float f2) {
                float f3 = f / 1000.0f;
                rn4 rn4Var = rn4.this;
                LinearLayout linearLayout = rn4Var.x;
                linearLayout.setAlpha(f3);
                float M = pm.M(8.0f);
                float f4 = translationX;
                linearLayout.setTranslationX(pm.V1(f4 - M, 0.0f, f3));
                float M2 = pm.M(8.0f);
                float f5 = translationY;
                linearLayout.setTranslationY(pm.V1(f5 - M2, 0.0f, f3));
                o2a o2aVar2 = rn4Var.a;
                linearLayout.setPivotX(o2aVar2.getTranslationX() + pm.M(28.0f));
                linearLayout.setPivotY(o2aVar2.getTranslationY() + pm.M(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(pm.V1(o2aVar2.getWidth() / linearLayout.getWidth(), 1.0f, f3));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(pm.V1(o2aVar2.getHeight() / linearLayout.getHeight(), 1.0f, f3));
                }
                o2aVar2.setTranslationX(pm.V1(f4, (rn4Var.getWidth() / 2.0f) - pm.M(28.0f), f3));
                o2aVar2.setTranslationY(pm.V1(f5, (rn4Var.getHeight() / 2.0f) - pm.M(28.0f), f3));
                o2aVar2.setAlpha(1.0f - f3);
                window.setStatusBarColor(en2.f(f3, rn4Var.w, 2046820352));
                rn4Var.invalidate();
            }
        });
        ataVar.a(new pu3() { // from class: on4
            @Override // pu3
            public final void a(ata ataVar2, boolean z2, float f, float f2) {
                rn4 rn4Var = rn4.this;
                o2a o2aVar2 = rn4Var.a;
                o2aVar2.setTranslationX(translationX);
                o2aVar2.setTranslationY(translationY);
                if (z) {
                    return;
                }
                rn4Var.x.setVisibility(8);
            }
        });
        ataVar.h();
    }

    public final void d() {
        rq9 g0 = ave.g0(pm.M(56.0f), ave.v0(null, ave.J9, false), ave.v0(null, ave.K9, false));
        Drawable mutate = getResources().getDrawable(R.drawable.floating_shadow).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        in2 in2Var = new in2(mutate, g0, 0, 0);
        int M = pm.M(56.0f);
        int M2 = pm.M(56.0f);
        in2Var.e = M;
        in2Var.f = M2;
        this.b = in2Var;
        Drawable drawable = getResources().getDrawable(R.drawable.popup_fixed_alert3);
        bwe.x(this, drawable, ave.b5, null, mode);
        this.x.setBackground(drawable);
        bwe.X(this.y, ave.d5, null);
        invalidate();
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.w4) {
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
        o2a o2aVar = this.a;
        o2aVar.setTranslationX((f == -1.0f || f >= ((float) displayMetrics.widthPixels) / 2.0f) ? a(displayMetrics, 2.1474836E9f) : a(displayMetrics, -2.1474836E9f));
        o2aVar.setTranslationY(f2 == -1.0f ? b(displayMetrics, 2.1474836E9f) : b(displayMetrics, f2));
        ata ataVar = new ata(o2aVar, ata.o, o2aVar.getTranslationX());
        bta btaVar = new bta(o2aVar.getTranslationX());
        btaVar.b(650.0f);
        btaVar.a(0.75f);
        ataVar.m = btaVar;
        this.c = ataVar;
        ata ataVar2 = new ata(o2aVar, ata.p, o2aVar.getTranslationY());
        bta btaVar2 = new bta(o2aVar.getTranslationY());
        btaVar2.b(650.0f);
        btaVar2.a(0.75f);
        ataVar2.m = btaVar2;
        this.d = ataVar2;
        ws7.e().b(this, ws7.w4);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.c.d();
        this.d.d();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        o2a o2aVar = this.a;
        o2aVar.setTranslationX(a(displayMetrics, o2aVar.getTranslationX() >= ((float) displayMetrics.widthPixels) / 2.0f ? 2.1474836E9f : -2.1474836E9f));
        o2aVar.setTranslationY(b(displayMetrics, o2aVar.getTranslationY()));
        this.c.m.i = o2aVar.getTranslationX();
        this.d.m.i = o2aVar.getTranslationY();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.d();
        this.d.d();
        ws7.e().n(this, ws7.w4);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        o2a o2aVar = this.a;
        canvas.translate(o2aVar.getTranslationX(), o2aVar.getTranslationY());
        canvas.scale(o2aVar.getScaleX(), o2aVar.getScaleY(), o2aVar.getPivotX(), o2aVar.getPivotY());
        this.b.setAlpha((int) (o2aVar.getAlpha() * 255.0f));
        this.b.setBounds(o2aVar.getLeft(), o2aVar.getTop(), o2aVar.getRight(), o2aVar.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
