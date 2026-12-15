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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gp4 extends FrameLayout implements kv7 {
    public ag9 E;
    public ArrayList F;
    public int G;
    public j7a a;
    public lp2 b;
    public jza c;
    public jza d;
    public SharedPreferences e;
    public boolean f;
    public boolean h;
    public boolean n;
    public bp4 r;
    public boolean s;
    public int w;
    public LinearLayout x;
    public TextView y;

    public static float a(DisplayMetrics displayMetrics, float f) {
        return c4f.a(f, bm.M(16.0f), displayMetrics.widthPixels - bm.M(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return c4f.a(f, bm.M(16.0f), displayMetrics.heightPixels - bm.M(72.0f));
    }

    private List<yo4> getBuiltInDebugItems() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new yo4("Theme"));
        arrayList.add(new yo4("Draw action bar shadow", new cp3((byte) 6)));
        arrayList.add(new yo4(fi6.M0(2131751606, null)));
        arrayList.add(new yo4(fi6.M0(doa.F0 ? 2131751597 : 2131751589, null), new bp4(this, (byte) 0)));
        arrayList.add(new yo4(vxb.I.o() ? "Switch to day theme" : "Switch to dark theme", new cp3((byte) 7)));
        arrayList.add(new yo4(fi6.M0(2131751572, null), new bp4(this, (byte) 1)));
        return arrayList;
    }

    public final void c(final boolean z) {
        j7a j7aVar = this.a;
        ArrayList arrayList = this.F;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                dr5 N = ((LaunchActivity) getContext()).N();
                if (N instanceof zo4) {
                    arrayList.addAll(((zo4) N).E());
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
        final float translationX = j7aVar.getTranslationX();
        final float translationY = j7aVar.getTranslationY();
        jza jzaVar = new jza(new so4(z ? 0.0f : 1000.0f));
        kza n = ds1.n(1000.0f, 900.0f, 1.0f);
        n.i = z ? 1000.0f : 0.0f;
        jzaVar.m = n;
        jzaVar.b(new ov3() { // from class: cp4
            @Override // ov3
            public final void a(jza jzaVar2, float f, float f2) {
                float f3 = f / 1000.0f;
                gp4 gp4Var = gp4.this;
                LinearLayout linearLayout = gp4Var.x;
                linearLayout.setAlpha(f3);
                float M = bm.M(8.0f);
                float f4 = translationX;
                linearLayout.setTranslationX(bm.U1(f4 - M, 0.0f, f3));
                float M2 = bm.M(8.0f);
                float f5 = translationY;
                linearLayout.setTranslationY(bm.U1(f5 - M2, 0.0f, f3));
                j7a j7aVar2 = gp4Var.a;
                linearLayout.setPivotX(j7aVar2.getTranslationX() + bm.M(28.0f));
                linearLayout.setPivotY(j7aVar2.getTranslationY() + bm.M(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(bm.U1(j7aVar2.getWidth() / linearLayout.getWidth(), 1.0f, f3));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(bm.U1(j7aVar2.getHeight() / linearLayout.getHeight(), 1.0f, f3));
                }
                j7aVar2.setTranslationX(bm.U1(f4, (gp4Var.getWidth() / 2.0f) - bm.M(28.0f), f3));
                j7aVar2.setTranslationY(bm.U1(f5, (gp4Var.getHeight() / 2.0f) - bm.M(28.0f), f3));
                j7aVar2.setAlpha(1.0f - f3);
                window.setStatusBarColor(hp2.f(f3, gp4Var.w, 2046820352));
                gp4Var.invalidate();
            }
        });
        jzaVar.a(new nv3() { // from class: dp4
            @Override // nv3
            public final void a(jza jzaVar2, boolean z2, float f, float f2) {
                gp4 gp4Var = gp4.this;
                j7a j7aVar2 = gp4Var.a;
                j7aVar2.setTranslationX(translationX);
                j7aVar2.setTranslationY(translationY);
                if (z) {
                    return;
                }
                gp4Var.x.setVisibility(8);
            }
        });
        jzaVar.h();
    }

    public final void d() {
        tv9 f0 = vxb.f0(bm.M(56.0f), vxb.v0(null, vxb.J9, false), vxb.v0(null, vxb.K9, false));
        Drawable mutate = getResources().getDrawable(R.drawable.floating_shadow).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        lp2 lp2Var = new lp2(mutate, f0, 0, 0);
        int M = bm.M(56.0f);
        int M2 = bm.M(56.0f);
        lp2Var.e = M;
        lp2Var.f = M2;
        this.b = lp2Var;
        Drawable drawable = getResources().getDrawable(R.drawable.popup_fixed_alert3);
        xyb.x(this, drawable, vxb.b5, null, mode);
        this.x.setBackground(drawable);
        xyb.X(this.y, vxb.d5, null);
        invalidate();
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.s4) {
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
        j7a j7aVar = this.a;
        j7aVar.setTranslationX((f == -1.0f || f >= ((float) displayMetrics.widthPixels) / 2.0f) ? a(displayMetrics, 2.1474836E9f) : a(displayMetrics, -2.1474836E9f));
        j7aVar.setTranslationY(f2 == -1.0f ? b(displayMetrics, 2.1474836E9f) : b(displayMetrics, f2));
        jza jzaVar = new jza(j7aVar, jza.o, j7aVar.getTranslationX());
        kza kzaVar = new kza(j7aVar.getTranslationX());
        kzaVar.b(650.0f);
        kzaVar.a(0.75f);
        jzaVar.m = kzaVar;
        this.c = jzaVar;
        jza jzaVar2 = new jza(j7aVar, jza.p, j7aVar.getTranslationY());
        kza kzaVar2 = new kza(j7aVar.getTranslationY());
        kzaVar2.b(650.0f);
        kzaVar2.a(0.75f);
        jzaVar2.m = kzaVar2;
        this.d = jzaVar2;
        ov7.e().b(this, ov7.s4);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.c.d();
        this.d.d();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        j7a j7aVar = this.a;
        j7aVar.setTranslationX(a(displayMetrics, j7aVar.getTranslationX() >= ((float) displayMetrics.widthPixels) / 2.0f ? 2.1474836E9f : -2.1474836E9f));
        j7aVar.setTranslationY(b(displayMetrics, j7aVar.getTranslationY()));
        this.c.m.i = j7aVar.getTranslationX();
        this.d.m.i = j7aVar.getTranslationY();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.d();
        this.d.d();
        ov7.e().n(this, ov7.s4);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        j7a j7aVar = this.a;
        canvas.translate(j7aVar.getTranslationX(), j7aVar.getTranslationY());
        canvas.scale(j7aVar.getScaleX(), j7aVar.getScaleY(), j7aVar.getPivotX(), j7aVar.getPivotY());
        this.b.setAlpha((int) (j7aVar.getAlpha() * 255.0f));
        this.b.setBounds(j7aVar.getLeft(), j7aVar.getTop(), j7aVar.getRight(), j7aVar.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
