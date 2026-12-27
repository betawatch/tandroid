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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class lz9 extends gv9 implements ypd, god, qv9 {
    public static final /* synthetic */ int Q = 0;
    public final ImageReceiver H;
    public final Drawable I;
    public final View J;
    public jz9 K;
    public int L;
    public String M;
    public Drawable N;
    public int O;
    public final pv9 P;
    public final int n;
    public final bqd r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    public final TextPaint y;

    public lz9(int i, bqd bqdVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.y = textPaint;
        this.n = i;
        this.r = bqdVar;
        setWillNotDraw(false);
        textPaint.setTextSize(an.M(15.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        this.H = new ImageReceiver(this);
        this.I = getContext().getResources().getDrawable(R.drawable.msg_map).mutate();
        f(an.M(16.0f), an.M(6.0f), an.M(16.0f), an.M(4.0f));
        View view = new View(context);
        this.J = view;
        view.setOnClickListener(new py8(this, (byte) 16));
        addView(view, hyg.e(-1, -2, 51));
        pv9 pv9Var = new pv9(context, bqdVar, new d79(this, (byte) 8));
        this.P = pv9Var;
        addView(pv9Var.a, hyg.e(-2, -2, 51));
        updateColors();
    }

    private TL_iv.pageBlockMap getMap() {
        jn0 jn0Var = this.a;
        if (jn0Var == null) {
            return null;
        }
        TL_iv.PageBlock pageBlock = jn0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockMap) {
            return (TL_iv.pageBlockMap) pageBlock;
        }
        return null;
    }

    @Override // qv9
    public final boolean a(int i, int i2) {
        return this.P.f(i, i2);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.af));
        hashSet.add(Integer.valueOf(fqd.re));
        hashSet.add(Integer.valueOf(fqd.fg));
        hashSet.add(Integer.valueOf(fqd.A6));
    }

    @Override // qv9
    public final void b() {
        this.P.i();
    }

    @Override // gv9
    public final int d() {
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.P.c(canvas);
    }

    @Override // god
    public final void g(ArrayList arrayList) {
        this.P.e(arrayList);
    }

    @Override // qv9
    public jw9 getCaptionEditText() {
        return this.P.a;
    }

    @Override // qv9
    public jn0 getRow() {
        return this.a;
    }

    public final void h(jn0 jn0Var, jz9 jz9Var) {
        this.a = jn0Var;
        this.K = jz9Var;
        c(jn0Var);
        this.M = null;
        this.P.b();
        j();
        requestLayout();
        invalidate();
    }

    public final void j() {
        TL_iv.pageBlockMap map = getMap();
        ImageReceiver imageReceiver = this.H;
        if (map == null || !(map.geo instanceof TLRPC.TL_geoPoint)) {
            imageReceiver.f0(null);
            this.M = null;
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int i = this.O;
        if (measuredWidth <= 0 || i <= 0) {
            return;
        }
        float f = an.p;
        int i2 = (int) (measuredWidth / f);
        int i3 = (int) (i / f);
        String str = map.geo.lat + "_" + map.geo._long + "_" + i2 + "x" + i3;
        if (str.equals(this.M)) {
            return;
        }
        this.M = str;
        int i4 = wp7.w1(this.n).k3;
        this.L = i4;
        if (i4 == 2) {
            imageReceiver.c0(mz5.p(b3f.b(map.geo, i2, i3, 15, Math.min(2, (int) Math.ceil(an.p)))), null, null, null, null, 0);
            return;
        }
        TLRPC.GeoPoint geoPoint = map.geo;
        imageReceiver.d0(an.f0(this.n, geoPoint.lat, geoPoint._long, i2, i3, true, 15, -1), null, null, null, 0L);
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
        hod textSelectionHelper;
        if (getMap() != null) {
            ImageReceiver imageReceiver = this.H;
            canvas2 = canvas;
            canvas2.drawRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w(), this.s);
            int q = (int) imageReceiver.q();
            int r = (int) imageReceiver.r();
            Drawable drawable = this.I;
            if (drawable != null) {
                int z = wr1.z(2, q, drawable);
                int y = wr1.y(2, r, drawable);
                drawable.setBounds(z, y, drawable.getIntrinsicWidth() + z, drawable.getIntrinsicHeight() + y);
                drawable.draw(canvas2);
            }
            TL_iv.pageBlockMap map = getMap();
            if (map != null && (map.geo instanceof TLRPC.TL_geoPoint)) {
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
        jz9 jz9Var = this.K;
        if (jz9Var == null || (textSelectionHelper = ((qy9) jz9Var).a.getTextSelectionHelper()) == null || !textSelectionHelper.w() || !(getParent() instanceof RecyclerView)) {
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
        this.H.h0(paddingLeft, getPaddingTop(), max, this.O);
        this.J.layout(paddingLeft, getPaddingTop(), max + paddingLeft, getPaddingTop() + this.O);
        this.P.g(paddingLeft, paddingRight, i5, getPaddingTop() + this.O);
        j();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int max = Math.max(0, (size - paddingLeft) - paddingRight);
        TL_iv.pageBlockMap map = getMap();
        if (map == null || map.w <= 0 || map.h <= 0) {
            this.O = (an.M(200.0f) - getPaddingTop()) - getPaddingBottom();
        } else {
            this.O = Math.max(Math.min((int) (((max - an.M(32.0f)) * map.h) / map.w), an.M(420.0f)), an.M(120.0f));
        }
        int h = this.P.h(paddingLeft, paddingRight, size);
        this.J.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.O, TLObject.FLAG_30));
        setMeasuredDimension(size, getPaddingBottom() + getPaddingTop() + this.O + h);
    }

    @Override // ypd
    public final void updateColors() {
        int i = fqd.af;
        bqd bqdVar = this.r;
        this.s.setColor(fqd.u0(i, bqdVar));
        this.w.setColor(fqd.u0(fqd.re, bqdVar));
        this.x.setColor(fqd.u0(fqd.fg, bqdVar));
        int i2 = fqd.A6;
        this.y.setColor(fqd.q1(0.5f, fqd.u0(i2, bqdVar)));
        this.I.setColorFilter(new PorterDuffColorFilter(fqd.q1(0.5f, fqd.u0(i2, bqdVar)), PorterDuff.Mode.SRC_IN));
        pv9 pv9Var = this.P;
        if (pv9Var != null) {
            pv9Var.a();
        }
    }
}
