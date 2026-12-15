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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class jp4 extends FrameLayout implements qv7 {
    public gg9 E;
    public ArrayList F;
    public int G;
    public p7a a;
    public lp2 b;
    public pza c;
    public pza d;
    public SharedPreferences e;
    public boolean f;
    public boolean h;
    public boolean n;
    public ep4 r;
    public boolean s;
    public int w;
    public LinearLayout x;
    public TextView y;

    public static float a(DisplayMetrics displayMetrics, float f) {
        return q4f.a(f, bm.M(16.0f), displayMetrics.widthPixels - bm.M(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return q4f.a(f, bm.M(16.0f), displayMetrics.heightPixels - bm.M(72.0f));
    }

    private List<bp4> getBuiltInDebugItems() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new bp4("Theme"));
        arrayList.add(new bp4("Draw action bar shadow", new fp3((byte) 6)));
        arrayList.add(new bp4(ki6.M0(2131751606, null)));
        arrayList.add(new bp4(ki6.M0(joa.F0 ? 2131751597 : 2131751589, null), new ep4(this, (byte) 0)));
        arrayList.add(new bp4(gyb.I.o() ? "Switch to day theme" : "Switch to dark theme", new fp3((byte) 7)));
        arrayList.add(new bp4(ki6.M0(2131751572, null), new ep4(this, (byte) 1)));
        return arrayList;
    }

    public final void c(final boolean z) {
        p7a p7aVar = this.a;
        ArrayList arrayList = this.F;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                ir5 N = ((LaunchActivity) getContext()).N();
                if (N instanceof cp4) {
                    arrayList.addAll(((cp4) N).F());
                }
                ActionBarLayout actionBarLayout = ((LaunchActivity) getContext()).r0;
                if (actionBarLayout != null) {
                    arrayList.addAll(actionBarLayout.F());
                }
                ActionBarLayout actionBarLayout2 = ((LaunchActivity) getContext()).q0;
                if (actionBarLayout2 != null) {
                    arrayList.addAll(actionBarLayout2.F());
                }
            }
            arrayList.addAll(getBuiltInDebugItems());
            this.E.getAdapter().f();
        }
        final Window window = ((Activity) getContext()).getWindow();
        if (z) {
            this.w = window.getStatusBarColor();
        }
        final float translationX = p7aVar.getTranslationX();
        final float translationY = p7aVar.getTranslationY();
        pza pzaVar = new pza(new vo4(z ? 0.0f : 1000.0f));
        qza n = ds1.n(1000.0f, 900.0f, 1.0f);
        n.i = z ? 1000.0f : 0.0f;
        pzaVar.m = n;
        pzaVar.b(new rv3() { // from class: fp4
            @Override // rv3
            public final void a(pza pzaVar2, float f, float f2) {
                float f3 = f / 1000.0f;
                jp4 jp4Var = jp4.this;
                LinearLayout linearLayout = jp4Var.x;
                linearLayout.setAlpha(f3);
                float M = bm.M(8.0f);
                float f4 = translationX;
                linearLayout.setTranslationX(bm.U1(f4 - M, 0.0f, f3));
                float M2 = bm.M(8.0f);
                float f5 = translationY;
                linearLayout.setTranslationY(bm.U1(f5 - M2, 0.0f, f3));
                p7a p7aVar2 = jp4Var.a;
                linearLayout.setPivotX(p7aVar2.getTranslationX() + bm.M(28.0f));
                linearLayout.setPivotY(p7aVar2.getTranslationY() + bm.M(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(bm.U1(p7aVar2.getWidth() / linearLayout.getWidth(), 1.0f, f3));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(bm.U1(p7aVar2.getHeight() / linearLayout.getHeight(), 1.0f, f3));
                }
                p7aVar2.setTranslationX(bm.U1(f4, (jp4Var.getWidth() / 2.0f) - bm.M(28.0f), f3));
                p7aVar2.setTranslationY(bm.U1(f5, (jp4Var.getHeight() / 2.0f) - bm.M(28.0f), f3));
                p7aVar2.setAlpha(1.0f - f3);
                window.setStatusBarColor(hp2.f(f3, jp4Var.w, 2046820352));
                jp4Var.invalidate();
            }
        });
        pzaVar.a(new qv3() { // from class: gp4
            @Override // qv3
            public final void a(pza pzaVar2, boolean z2, float f, float f2) {
                jp4 jp4Var = jp4.this;
                p7a p7aVar2 = jp4Var.a;
                p7aVar2.setTranslationX(translationX);
                p7aVar2.setTranslationY(translationY);
                if (z) {
                    return;
                }
                jp4Var.x.setVisibility(8);
            }
        });
        pzaVar.h();
    }

    public final void d() {
        zv9 f0 = gyb.f0(bm.M(56.0f), gyb.v0(null, gyb.J9, false), gyb.v0(null, gyb.K9, false));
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
        izb.x(this, drawable, gyb.b5, null, mode);
        this.x.setBackground(drawable);
        izb.X(this.y, gyb.d5, null);
        invalidate();
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.s4) {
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
        p7a p7aVar = this.a;
        p7aVar.setTranslationX((f == -1.0f || f >= ((float) displayMetrics.widthPixels) / 2.0f) ? a(displayMetrics, 2.1474836E9f) : a(displayMetrics, -2.1474836E9f));
        p7aVar.setTranslationY(f2 == -1.0f ? b(displayMetrics, 2.1474836E9f) : b(displayMetrics, f2));
        pza pzaVar = new pza(p7aVar, pza.o, p7aVar.getTranslationX());
        qza qzaVar = new qza(p7aVar.getTranslationX());
        qzaVar.b(650.0f);
        qzaVar.a(0.75f);
        pzaVar.m = qzaVar;
        this.c = pzaVar;
        pza pzaVar2 = new pza(p7aVar, pza.p, p7aVar.getTranslationY());
        qza qzaVar2 = new qza(p7aVar.getTranslationY());
        qzaVar2.b(650.0f);
        qzaVar2.a(0.75f);
        pzaVar2.m = qzaVar2;
        this.d = pzaVar2;
        uv7.e().b(this, uv7.s4);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.c.d();
        this.d.d();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        p7a p7aVar = this.a;
        p7aVar.setTranslationX(a(displayMetrics, p7aVar.getTranslationX() >= ((float) displayMetrics.widthPixels) / 2.0f ? 2.1474836E9f : -2.1474836E9f));
        p7aVar.setTranslationY(b(displayMetrics, p7aVar.getTranslationY()));
        this.c.m.i = p7aVar.getTranslationX();
        this.d.m.i = p7aVar.getTranslationY();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.d();
        this.d.d();
        uv7.e().n(this, uv7.s4);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        p7a p7aVar = this.a;
        canvas.translate(p7aVar.getTranslationX(), p7aVar.getTranslationY());
        canvas.scale(p7aVar.getScaleX(), p7aVar.getScaleY(), p7aVar.getPivotX(), p7aVar.getPivotY());
        this.b.setAlpha((int) (p7aVar.getAlpha() * 255.0f));
        this.b.setBounds(p7aVar.getLeft(), p7aVar.getTop(), p7aVar.getRight(), p7aVar.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
