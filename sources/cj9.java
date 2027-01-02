// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class cj9 extends lf9 implements xue, ete, tf9 {
    public static final /* synthetic */ int Q = 0;
    public final ImageReceiver H;
    public final Drawable I;
    public final View J;
    public aj9 K;
    public int L;
    public String M;
    public Drawable N;
    public int O;
    public final mi4 P;
    public final int n;
    public final ave r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    public final TextPaint y;

    public cj9(int i, ave aveVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.y = textPaint;
        this.n = i;
        this.r = aveVar;
        setWillNotDraw(false);
        textPaint.setTextSize(pm.M(15.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        this.H = new ImageReceiver(this);
        this.I = getContext().getResources().getDrawable(R.drawable.msg_map).mutate();
        g(pm.M(16.0f), pm.M(6.0f), pm.M(16.0f), pm.M(4.0f));
        View view = new View(context);
        this.J = view;
        view.setOnClickListener(new cl8(this, (byte) 16));
        addView(view, f2i.e(-1, -2, 51));
        mi4 mi4Var = new mi4(context, aveVar, new mq6((Object) this, (byte) 20));
        this.P = mi4Var;
        addView((kg9) mi4Var.c, f2i.e(-2, -2, 51));
        updateColors();
    }

    private wjc getMap() {
        em0 em0Var = this.a;
        if (em0Var == null) {
            return null;
        }
        oic oicVar = em0Var.b;
        if (oicVar instanceof wjc) {
            return (wjc) oicVar;
        }
        return null;
    }

    @Override // tf9
    public final boolean a(int i, int i2) {
        return this.P.Q(i, i2);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.af));
        hashSet.add(Integer.valueOf(eve.re));
        hashSet.add(Integer.valueOf(eve.fg));
        hashSet.add(Integer.valueOf(eve.A6));
    }

    @Override // tf9
    public final void b() {
        this.P.c0();
    }

    @Override // lf9
    public final int d() {
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.P.w(canvas);
    }

    @Override // tf9
    public kg9 getCaptionEditText() {
        return (kg9) this.P.c;
    }

    @Override // tf9
    public em0 getRow() {
        return this.a;
    }

    public final void h(em0 em0Var, aj9 aj9Var) {
        this.a = em0Var;
        this.K = aj9Var;
        c(em0Var);
        this.M = null;
        this.P.e();
        j();
        requestLayout();
        invalidate();
    }

    @Override // ete
    public final void i(ArrayList arrayList) {
        this.P.B(arrayList);
    }

    public final void j() {
        wjc map = getMap();
        ImageReceiver imageReceiver = this.H;
        if (map == null || !(map.geo instanceof fwb)) {
            imageReceiver.e0(null);
            this.M = null;
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int i = this.O;
        if (measuredWidth <= 0 || i <= 0) {
            return;
        }
        float f = pm.p;
        int i2 = (int) (measuredWidth / f);
        int i3 = (int) (i / f);
        String str = map.geo.lat + "_" + map.geo._long + "_" + i2 + "x" + i3;
        if (str.equals(this.M)) {
            return;
        }
        this.M = str;
        int i4 = rd7.w1(this.n).k3;
        this.L = i4;
        if (i4 == 2) {
            imageReceiver.b0(vo5.p(k6g.b(map.geo, i2, i3, 15, Math.min(2, (int) Math.ceil(pm.p)))), null, null, null, null, 0);
            return;
        }
        dwb dwbVar = map.geo;
        imageReceiver.c0(pm.f0(this.n, dwbVar.lat, dwbVar._long, i2, i3, true, 15, -1), null, null, null, 0L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.H.H();
        this.M = null;
        j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.H.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        fte textSelectionHelper;
        if (getMap() != null) {
            ImageReceiver imageReceiver = this.H;
            canvas2 = canvas;
            canvas2.drawRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w(), this.s);
            int q = (int) imageReceiver.q();
            int r = (int) imageReceiver.r();
            Drawable drawable = this.I;
            if (drawable != null) {
                int z = op1.z(2, q, drawable);
                int y = op1.y(2, r, drawable);
                drawable.setBounds(z, y, drawable.getIntrinsicWidth() + z, drawable.getIntrinsicHeight() + y);
                drawable.draw(canvas2);
            }
            wjc map = getMap();
            if (map != null && (map.geo instanceof fwb)) {
                imageReceiver.g(canvas2);
                if (this.L == 2 && imageReceiver.D()) {
                    Drawable drawable2 = this.N;
                    if (drawable2 == null) {
                        drawable2 = getContext().getResources().getDrawable(R.drawable.map_pin).mutate();
                        this.N = drawable2;
                    }
                    int intrinsicWidth = (int) (drawable2.getIntrinsicWidth() * 0.8f);
                    int intrinsicHeight = (int) (this.N.getIntrinsicHeight() * 0.8f);
                    int q2 = (int) (imageReceiver.q() - (intrinsicWidth / 2.0f));
                    int r2 = (int) (imageReceiver.r() - intrinsicHeight);
                    this.N.setAlpha((int) (imageReceiver.l1 * 255.0f));
                    this.N.setBounds(q2, r2, intrinsicWidth + q2, intrinsicHeight + r2);
                    this.N.draw(canvas2);
                }
            }
        } else {
            canvas2 = canvas;
        }
        aj9 aj9Var = this.K;
        if (aj9Var == null || (textSelectionHelper = ((li9) aj9Var).a.getTextSelectionHelper()) == null || !textSelectionHelper.w() || !(getParent() instanceof RecyclerView)) {
            return;
        }
        ((RecyclerView) getParent()).getClass();
        int U = RecyclerView.U(this);
        if (U < 0 || U <= textSelectionHelper.p0 || U > textSelectionHelper.s0) {
            return;
        }
        canvas2.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getPaddingTop() + this.O, this.x);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i5 = i3 - i;
        int max = Math.max(0, (i5 - paddingLeft) - paddingRight);
        this.H.g0(paddingLeft, getPaddingTop(), max, this.O);
        this.J.layout(paddingLeft, getPaddingTop(), max + paddingLeft, getPaddingTop() + this.O);
        this.P.R(paddingLeft, paddingRight, i5, getPaddingTop() + this.O);
        j();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int max = Math.max(0, (size - paddingLeft) - paddingRight);
        wjc map = getMap();
        if (map == null || map.w <= 0 || map.h <= 0) {
            this.O = (pm.M(200.0f) - getPaddingTop()) - getPaddingBottom();
        } else {
            this.O = Math.max(Math.min((int) (((max - pm.M(32.0f)) * map.h) / map.w), pm.M(420.0f)), pm.M(120.0f));
        }
        int T = this.P.T(paddingLeft, paddingRight, size);
        this.J.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.O, TLObject.FLAG_30));
        setMeasuredDimension(size, getPaddingBottom() + getPaddingTop() + this.O + T);
    }

    @Override // xue
    public final void updateColors() {
        int i = eve.af;
        ave aveVar = this.r;
        this.s.setColor(eve.u0(i, aveVar));
        this.w.setColor(eve.u0(eve.re, aveVar));
        this.x.setColor(eve.u0(eve.fg, aveVar));
        int i2 = eve.A6;
        this.y.setColor(eve.q1(0.5f, eve.u0(i2, aveVar)));
        this.I.setColorFilter(new PorterDuffColorFilter(eve.q1(0.5f, eve.u0(i2, aveVar)), PorterDuff.Mode.SRC_IN));
        mi4 mi4Var = this.P;
        if (mi4Var != null) {
            mi4Var.d();
        }
    }
}
