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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bt4 extends FrameLayout implements r18 {
    public bn9 H;
    public ArrayList I;
    public int J;
    public gfa a;
    public pq2 b;
    public j7b c;
    public j7b d;
    public SharedPreferences e;
    public boolean f;
    public boolean h;
    public boolean n;
    public ws4 r;
    public boolean s;
    public int w;
    public LinearLayout x;
    public TextView y;

    public static float a(DisplayMetrics displayMetrics, float f) {
        return dff.a(f, cm.M(16.0f), displayMetrics.widthPixels - cm.M(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return dff.a(f, cm.M(16.0f), displayMetrics.heightPixels - cm.M(72.0f));
    }

    private List<ts4> getBuiltInDebugItems() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ts4("Theme"));
        arrayList.add(new ts4("Draw action bar shadow", new ur3((byte) 6)));
        arrayList.add(new ts4(on6.M0(2131751606, null)));
        arrayList.add(new ts4(on6.M0(hwa.F0 ? 2131751597 : 2131751589, null), new ws4(this, (byte) 0)));
        arrayList.add(new ts4(j6c.I.o() ? "Switch to day theme" : "Switch to dark theme", new ur3((byte) 7)));
        arrayList.add(new ts4(on6.M0(2131751572, null), new ws4(this, (byte) 1)));
        return arrayList;
    }

    public final void c(final boolean z) {
        gfa gfaVar = this.a;
        ArrayList arrayList = this.I;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                aw5 N = ((LaunchActivity) getContext()).N();
                if (N instanceof us4) {
                    arrayList.addAll(((us4) N).H());
                }
                ActionBarLayout actionBarLayout = ((LaunchActivity) getContext()).u0;
                if (actionBarLayout != null) {
                    arrayList.addAll(actionBarLayout.H());
                }
                ActionBarLayout actionBarLayout2 = ((LaunchActivity) getContext()).t0;
                if (actionBarLayout2 != null) {
                    arrayList.addAll(actionBarLayout2.H());
                }
            }
            arrayList.addAll(getBuiltInDebugItems());
            this.H.getAdapter().f();
        }
        final Window window = ((Activity) getContext()).getWindow();
        if (z) {
            this.w = window.getStatusBarColor();
        }
        final float translationX = gfaVar.getTranslationX();
        final float translationY = gfaVar.getTranslationY();
        j7b j7bVar = new j7b(new ns4(z ? 0.0f : 1000.0f));
        k7b k = fr1.k(1000.0f, 900.0f, 1.0f);
        k.i = z ? 1000.0f : 0.0f;
        j7bVar.m = k;
        j7bVar.b(new ey3() { // from class: xs4
            @Override // ey3
            public final void a(j7b j7bVar2, float f, float f2) {
                float f3 = f / 1000.0f;
                bt4 bt4Var = bt4.this;
                LinearLayout linearLayout = bt4Var.x;
                linearLayout.setAlpha(f3);
                float M = cm.M(8.0f);
                float f4 = translationX;
                linearLayout.setTranslationX(cm.U1(f4 - M, 0.0f, f3));
                float M2 = cm.M(8.0f);
                float f5 = translationY;
                linearLayout.setTranslationY(cm.U1(f5 - M2, 0.0f, f3));
                gfa gfaVar2 = bt4Var.a;
                linearLayout.setPivotX(gfaVar2.getTranslationX() + cm.M(28.0f));
                linearLayout.setPivotY(gfaVar2.getTranslationY() + cm.M(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(cm.U1(gfaVar2.getWidth() / linearLayout.getWidth(), 1.0f, f3));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(cm.U1(gfaVar2.getHeight() / linearLayout.getHeight(), 1.0f, f3));
                }
                gfaVar2.setTranslationX(cm.U1(f4, (bt4Var.getWidth() / 2.0f) - cm.M(28.0f), f3));
                gfaVar2.setTranslationY(cm.U1(f5, (bt4Var.getHeight() / 2.0f) - cm.M(28.0f), f3));
                gfaVar2.setAlpha(1.0f - f3);
                window.setStatusBarColor(lq2.f(f3, bt4Var.w, 2046820352));
                bt4Var.invalidate();
            }
        });
        j7bVar.a(new dy3() { // from class: ys4
            @Override // dy3
            public final void a(j7b j7bVar2, boolean z2, float f, float f2) {
                bt4 bt4Var = bt4.this;
                gfa gfaVar2 = bt4Var.a;
                gfaVar2.setTranslationX(translationX);
                gfaVar2.setTranslationY(translationY);
                if (z) {
                    return;
                }
                bt4Var.x.setVisibility(8);
            }
        });
        j7bVar.h();
    }

    public final void d() {
        w2a f0 = j6c.f0(cm.M(56.0f), j6c.v0(null, j6c.J9, false), j6c.v0(null, j6c.K9, false));
        Drawable mutate = getResources().getDrawable(R.drawable.floating_shadow).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        pq2 pq2Var = new pq2(mutate, f0, 0, 0);
        int M = cm.M(56.0f);
        int M2 = cm.M(56.0f);
        pq2Var.e = M;
        pq2Var.f = M2;
        this.b = pq2Var;
        Drawable drawable = getResources().getDrawable(R.drawable.popup_fixed_alert3);
        m7c.x(this, drawable, j6c.b5, null, mode);
        this.x.setBackground(drawable);
        m7c.X(this.y, j6c.d5, null);
        invalidate();
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.s4) {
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
        gfa gfaVar = this.a;
        gfaVar.setTranslationX((f == -1.0f || f >= ((float) displayMetrics.widthPixels) / 2.0f) ? a(displayMetrics, 2.1474836E9f) : a(displayMetrics, -2.1474836E9f));
        gfaVar.setTranslationY(f2 == -1.0f ? b(displayMetrics, 2.1474836E9f) : b(displayMetrics, f2));
        j7b j7bVar = new j7b(gfaVar, j7b.o, gfaVar.getTranslationX());
        k7b k7bVar = new k7b(gfaVar.getTranslationX());
        k7bVar.b(650.0f);
        k7bVar.a(0.75f);
        j7bVar.m = k7bVar;
        this.c = j7bVar;
        j7b j7bVar2 = new j7b(gfaVar, j7b.p, gfaVar.getTranslationY());
        k7b k7bVar2 = new k7b(gfaVar.getTranslationY());
        k7bVar2.b(650.0f);
        k7bVar2.a(0.75f);
        j7bVar2.m = k7bVar2;
        this.d = j7bVar2;
        v18.e().b(this, v18.s4);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.c.d();
        this.d.d();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        gfa gfaVar = this.a;
        gfaVar.setTranslationX(a(displayMetrics, gfaVar.getTranslationX() >= ((float) displayMetrics.widthPixels) / 2.0f ? 2.1474836E9f : -2.1474836E9f));
        gfaVar.setTranslationY(b(displayMetrics, gfaVar.getTranslationY()));
        this.c.m.i = gfaVar.getTranslationX();
        this.d.m.i = gfaVar.getTranslationY();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.d();
        this.d.d();
        v18.e().n(this, v18.s4);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        gfa gfaVar = this.a;
        canvas.translate(gfaVar.getTranslationX(), gfaVar.getTranslationY());
        canvas.scale(gfaVar.getScaleX(), gfaVar.getScaleY(), gfaVar.getPivotX(), gfaVar.getPivotY());
        this.b.setAlpha((int) (gfaVar.getAlpha() * 255.0f));
        this.b.setBounds(gfaVar.getLeft(), gfaVar.getTop(), gfaVar.getRight(), gfaVar.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
