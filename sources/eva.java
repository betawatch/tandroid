// default package

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.style.ForegroundColorSpan;
import android.view.Choreographer;
import android.view.View;
import android.widget.TextView;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class eva extends Drawable {
    public static final short A;
    public static final byte B;
    public static final float[] C;
    public static final float[][] D;
    private static final Path E;
    public static Paint F;
    public static WeakHashMap G;
    public final Paint[] a;
    public final float[] b;
    public final Stack c;
    public int d;
    public final float[] e;
    public final int[] f;
    public RectF g;
    public final ArrayList h;
    public View i;
    public long j;
    public float k;
    public float l;
    public float m;
    public float n;
    public boolean o;
    public boolean p;
    public Runnable q;
    public ValueAnimator r;
    public int s;
    public TimeInterpolator t;
    public boolean u;
    public PorterDuffColorFilter v;
    public int w;
    public int x;
    public boolean y;
    public final RectF z;

    static {
        short s = lka.o() != 2 ? (short) 100 : (short) 150;
        A = s;
        B = lka.o() != 2 ? (byte) 10 : (byte) 30;
        C = new float[]{0.3f, 0.6f, 1.0f};
        D = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 3, s * 5);
        E = new Path();
    }

    public eva() {
        float[] fArr = C;
        this.a = new Paint[fArr.length];
        this.b = new float[fArr.length];
        this.c = new Stack();
        this.e = new float[14];
        this.f = new int[fArr.length];
        this.h = new ArrayList();
        this.n = -1.0f;
        this.s = ds7.d4;
        this.t = new ac1((byte) 1);
        this.z = new RectF();
        for (int i = 0; i < fArr.length; i++) {
            this.a[i] = new Paint();
            Paint[] paintArr = this.a;
            if (i == 0) {
                paintArr[i].setStrokeWidth(ol.M(1.4f));
                this.a[i].setStyle(Paint.Style.STROKE);
                this.a[i].setStrokeCap(Paint.Cap.ROUND);
            } else {
                paintArr[i].setStrokeWidth(ol.M(1.2f));
                this.a[i].setStyle(Paint.Style.STROKE);
                this.a[i].setStrokeCap(Paint.Cap.ROUND);
            }
            this.b[i] = this.a[i].getStrokeWidth() * 0.5f;
        }
        lka.o();
        i(0);
    }

    public static void a(View view, Layout layout, int i, int i2, Spanned spanned, Stack stack, ArrayList arrayList, ArrayList arrayList2) {
        int i3;
        int i4;
        if (layout != null) {
            psb[] psbVarArr = (psb[]) spanned.getSpans(0, layout.getText().length(), psb.class);
            for (int i5 = 0; i5 < Math.min(100, psbVarArr.length); i5++) {
                if (psbVarArr[i5].b()) {
                    int spanStart = spanned.getSpanStart(psbVarArr[i5]);
                    int spanEnd = spanned.getSpanEnd(psbVarArr[i5]);
                    if (i == -1 && i2 == -1) {
                        int lineForOffset = layout.getLineForOffset(spanEnd);
                        int i6 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        int i7 = TLObject.FLAG_31;
                        for (int lineForOffset2 = layout.getLineForOffset(spanStart); lineForOffset2 <= lineForOffset; lineForOffset2++) {
                            i6 = Math.min(i6, (int) layout.getLineLeft(lineForOffset2));
                            i7 = Math.max(i7, (int) layout.getLineRight(lineForOffset2));
                        }
                        i3 = i6;
                        i4 = i7;
                    } else {
                        i3 = i;
                        i4 = i2;
                    }
                    layout.getSelectionPath(spanStart, spanEnd, new zua(view, layout, stack, arrayList, i3, i4, arrayList2));
                }
            }
            if (!(view instanceof TextView) || stack == null) {
                return;
            }
            stack.clear();
        }
    }

    public static void b(View view, Layout layout, int i, int i2, Stack stack, ArrayList arrayList) {
        if (layout.getText() instanceof Spanned) {
            a(view, layout, i, i2, (Spanned) layout.getText(), stack, arrayList, null);
        }
    }

    public static void c(View view, Layout layout, Stack stack, ArrayList arrayList) {
        if (layout.getText() instanceof Spanned) {
            a(view, layout, -1, -1, (Spanned) layout.getText(), stack, arrayList, null);
        }
    }

    public static void d(Canvas canvas, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        E.rewind();
        for (int i = 0; i < arrayList.size(); i++) {
            Rect bounds = ((eva) arrayList.get(i)).getBounds();
            E.addRect(bounds.left, bounds.top, bounds.right, bounds.bottom, Path.Direction.CW);
        }
        canvas.clipPath(E, Region.Op.DIFFERENCE);
    }

    public static void g(Canvas canvas, Layout layout) {
        if (!(canvas instanceof msa)) {
            layout.draw(canvas);
            return;
        }
        int alpha = layout.getPaint().getAlpha();
        layout.getPaint().setAlpha((int) (alpha * 0.4f));
        WeakHashMap weakHashMap = G;
        if (weakHashMap == null) {
            weakHashMap = new WeakHashMap();
            G = weakHashMap;
        }
        ArrayList arrayList = (ArrayList) weakHashMap.get(layout);
        if (arrayList == null) {
            arrayList = new ArrayList();
            int lineCount = layout.getLineCount();
            for (int i = 0; i < lineCount; i++) {
                arrayList.add(new RectF(layout.getLineLeft(i), layout.getLineTop(i), layout.getLineRight(i), layout.getLineBottom(i)));
            }
            G.put(layout, arrayList);
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            canvas.drawRect((RectF) arrayList.get(i2), layout.getPaint());
        }
        layout.getPaint().setAlpha(alpha);
    }

    public static void h(View view, boolean z, int i, int i2, AtomicReference atomicReference, int i3, Layout layout, List list, Canvas canvas, boolean z2) {
        StaticLayout staticLayout;
        AtomicReference atomicReference2;
        psb[] psbVarArr;
        int i4;
        if (list == null || list.isEmpty()) {
            g(canvas, layout);
            return;
        }
        Layout layout2 = (Layout) atomicReference.get();
        int i5 = 0;
        if (layout2 == null || !layout.getText().toString().equals(layout2.getText().toString()) || layout.getWidth() != layout2.getWidth() || layout.getHeight() != layout2.getHeight()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(layout.getText());
            if (layout.getText() instanceof Spanned) {
                Spanned spanned = (Spanned) layout.getText();
                psb[] psbVarArr2 = (psb[]) spanned.getSpans(0, spanned.length(), psb.class);
                int i6 = 0;
                while (i6 < Math.min(100, psbVarArr2.length)) {
                    psb psbVar = psbVarArr2[i6];
                    if (psbVar.b()) {
                        int spanStart = spanned.getSpanStart(psbVar);
                        int spanEnd = spanned.getSpanEnd(psbVar);
                        px3[] px3VarArr = (px3[]) spanned.getSpans(spanStart, spanEnd, px3.class);
                        int length = px3VarArr.length;
                        while (true) {
                            psbVarArr = psbVarArr2;
                            if (i5 >= length) {
                                break;
                            }
                            px3 px3Var = px3VarArr[i5];
                            spannableStringBuilder.setSpan(new ji2(px3Var, (byte) 3), spanned.getSpanStart(px3Var), spanned.getSpanEnd(px3Var), spanned.getSpanFlags(psbVar));
                            spannableStringBuilder.removeSpan(px3Var);
                            i5++;
                            psbVarArr2 = psbVarArr;
                            i6 = i6;
                            length = length;
                            px3VarArr = px3VarArr;
                        }
                        i4 = i6;
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(0), spanStart, spanEnd, spanned.getSpanFlags(psbVar));
                        spannableStringBuilder.removeSpan(psbVar);
                    } else {
                        psbVarArr = psbVarArr2;
                        i4 = i6;
                    }
                    i6 = i4 + 1;
                    psbVarArr2 = psbVarArr;
                    i5 = 0;
                }
            }
            if (i3 == 1) {
                staticLayout = new StaticLayout(spannableStringBuilder, layout.getPaint(), layout.getWidth(), Layout.Alignment.ALIGN_CENTER, 1.0f, ol.M(1.66f), false);
            } else if (Build.VERSION.SDK_INT >= 24) {
                layout2 = StaticLayout.Builder.obtain(spannableStringBuilder, 0, spannableStringBuilder.length(), layout.getPaint(), layout.getWidth()).setBreakStrategy(1).setHyphenationFrequency(0).setAlignment(layout.getAlignment()).setLineSpacing(layout.getSpacingAdd(), layout.getSpacingMultiplier()).build();
                atomicReference2 = atomicReference;
                atomicReference2.set(layout2);
            } else {
                staticLayout = new StaticLayout(spannableStringBuilder, layout.getPaint(), layout.getWidth(), layout.getAlignment(), layout.getSpacingMultiplier(), layout.getSpacingAdd(), false);
            }
            atomicReference2 = atomicReference;
            layout2 = staticLayout;
            atomicReference2.set(layout2);
        }
        if (list.isEmpty()) {
            g(canvas, layout);
        } else {
            canvas.save();
            canvas.translate(0.0f, i2);
            layout2.draw(canvas);
            canvas.restore();
        }
        if (list.isEmpty()) {
            return;
        }
        E.rewind();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Rect bounds = ((eva) it.next()).getBounds();
            E.addRect(bounds.left, bounds.top, bounds.right, bounds.bottom, Path.Direction.CW);
        }
        int i7 = 0;
        if (!list.isEmpty() && ((eva) list.get(0)).n != -1.0f) {
            canvas.save();
            Path path = E;
            canvas.clipPath(path);
            path.rewind();
            if (!list.isEmpty()) {
                ((eva) list.get(0)).e(path);
            }
            canvas.clipPath(path);
            canvas.translate(0.0f, -view.getPaddingTop());
            g(canvas, layout);
            canvas.restore();
            i7 = 0;
        }
        boolean z3 = ((eva) list.get(i7)).n != -1.0f;
        if (z3) {
            int measuredWidth = view.getMeasuredWidth();
            if (z2 && (view.getParent() instanceof View)) {
                measuredWidth = ((View) view.getParent()).getMeasuredWidth();
            }
            canvas.saveLayer(0.0f, 0.0f, measuredWidth, view.getMeasuredHeight(), null, 31);
        } else {
            canvas.save();
        }
        canvas.translate(0.0f, -view.getPaddingTop());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            eva evaVar = (eva) it2.next();
            evaVar.u = z;
            if (evaVar.i != view) {
                evaVar.i = view;
            }
            boolean z4 = evaVar.p;
            evaVar.p = false;
            if (z4) {
                evaVar.i(lo2.f(Math.max(0.0f, evaVar.n), i, (i3 == 1 ? layout.getPaint() : wtb.o2).getColor()));
            } else {
                evaVar.i(i);
            }
            evaVar.draw(canvas);
        }
        if (z3) {
            Path path2 = E;
            path2.rewind();
            ((eva) list.get(0)).e(path2);
            if (F == null) {
                Paint paint = new Paint(1);
                F = paint;
                paint.setColor(-16777216);
                F.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            canvas.drawPath(path2, F);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            return;
        }
        gva gvaVar = gva.q;
        if (gvaVar == null) {
            gvaVar = new gva();
            gva.q = gvaVar;
        }
        int i2 = gvaVar.k;
        dm4[] dm4VarArr = gvaVar.c;
        if (dm4VarArr[0] == null) {
            dm4VarArr[0] = new dm4(i2);
            gvaVar.g = new Paint();
            gvaVar.i = new ArrayList(100);
            float f = i2;
            int i3 = (int) (f / 10.0f);
            int M = (int) ((f / ol.M(200.0f)) * 60.0f);
            int i4 = 0;
            while (true) {
                if (i4 >= 10) {
                    break;
                }
                int i5 = 0;
                for (int i6 = 10; i5 < i6; i6 = 10) {
                    eva evaVar = new eva();
                    evaVar.x = i2;
                    int i7 = i3 * i4;
                    int i8 = i3 * i5;
                    evaVar.setBounds(i7, i8 - ol.M(5.0f), ol.M(3.0f) + i7 + i3, ol.M(5.0f) + i8 + i3);
                    int min = Math.min(A * 5, M);
                    evaVar.d = min;
                    while (true) {
                        Stack stack = evaVar.c;
                        if (evaVar.h.size() + stack.size() < min) {
                            stack.push(new ava());
                        }
                    }
                    evaVar.i(-1);
                    gvaVar.i.add(evaVar);
                    i5++;
                }
                i4++;
            }
            i = 128;
            gvaVar.a(new Canvas((Bitmap) dm4VarArr[0].b), new Rect(0, 0, i2, i2));
            gvaVar.g.setShader((BitmapShader) dm4VarArr[0].c);
            gvaVar.h = System.currentTimeMillis();
        } else {
            i = 128;
            if (gvaVar.p && !fc6.e(128)) {
                gvaVar.d = 0;
                gvaVar.a(new Canvas((Bitmap) dm4VarArr[0].b), new Rect(0, 0, i2, i2));
                gvaVar.g.setShader((BitmapShader) dm4VarArr[0].c);
                gvaVar.h = System.currentTimeMillis();
                gvaVar.p = false;
            }
        }
        Paint paint = gvaVar.g;
        paint.setColorFilter(this.v);
        canvas.drawRect(bounds, paint);
        if (fc6.e(i)) {
            yi2 d = yi2.d();
            yi2.c();
            d.c.add(this);
            gva gvaVar2 = gva.q;
            if (gvaVar2 == null) {
                gvaVar2 = new gva();
                gva.q = gvaVar2;
            }
            int i9 = bounds.left;
            int i10 = gvaVar2.k;
            int i11 = ((i9 % i10) + i10) % i10;
            int i12 = ((bounds.top % i10) + i10) % i10;
            int min2 = Math.min(bounds.width(), i10) + i11;
            int min3 = Math.min(bounds.height(), i10) + i12;
            Rect rect = gvaVar2.m;
            rect.union(i11, i12, Math.min(min2, i10), Math.min(min3, i10));
            if (min2 > i10) {
                rect.union(0, i12, min2 - i10, Math.min(min3, i10));
            }
            if (min3 > i10) {
                rect.union(i11, 0, Math.min(min2, i10), min3 - i10);
            }
            if (min2 > i10 && min3 > i10) {
                rect.union(0, 0, min2 - i10, min3 - i10);
            }
            if (gvaVar2.l || rect.isEmpty()) {
                return;
            }
            gvaVar2.l = true;
            Choreographer.getInstance().postFrameCallback(gvaVar2.n);
        }
    }

    public final void e(Path path) {
        path.addCircle(this.k, this.l, yze.a(this.n, 0.0f, 1.0f) * this.m, Path.Direction.CW);
    }

    public final boolean f() {
        return this.m > 0.0f && this.n > 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    public final void i(int i) {
        if (this.w == i) {
            return;
        }
        int i2 = 0;
        while (true) {
            float[] fArr = C;
            if (i2 >= fArr.length) {
                this.v = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
                this.w = i;
                return;
            } else {
                this.a[i2].setColor(lo2.o(i, (int) (this.s * fArr[i2])));
                i2++;
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        View view = this.i;
        if (view != null) {
            if (view.getParent() != null && this.u) {
                ((View) view.getParent()).invalidate();
            } else if (view instanceof gg0) {
                ((gg0) view).p();
            } else {
                view.invalidate();
            }
        }
    }

    public final void j(float f, float f2, float f3) {
        RectF rectF = this.g;
        if (rectF == null) {
            rectF = new RectF();
            this.g = rectF;
        }
        if (rectF.left == 0.0f && rectF.right == f2 && rectF.top == f && rectF.bottom == f3) {
            return;
        }
        rectF.left = 0.0f;
        rectF.top = f;
        rectF.right = f2;
        rectF.bottom = f3;
        invalidateSelf();
    }

    public final void k(float f, float f2, float f3, boolean z) {
        this.k = f;
        this.l = f2;
        this.m = f3;
        this.n = z ? 1.0f : 0.0f;
        this.o = z;
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int alpha = this.o ? ds7.d4 : this.a[C.length - 1].getAlpha();
        ValueAnimator duration = ValueAnimator.ofFloat(this.n, z ? 0.0f : 1.0f).setDuration((long) yze.a(this.m * 0.3f, 250.0f, 550.0f));
        this.r = duration;
        duration.setInterpolator(this.t);
        this.r.addUpdateListener(new ay0(this, alpha, (byte) 4));
        this.r.addListener(new qb9((Object) this, (byte) 19));
        this.r.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        RectF rectF = this.z;
        rectF.set(rect);
        rectF.inset(0.0f, ol.M(2.5f));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.s = i;
        int i2 = 0;
        while (true) {
            float[] fArr = C;
            if (i2 >= fArr.length) {
                return;
            }
            this.a[i2].setAlpha((int) (fArr[i2] * i));
            i2++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ava avaVar = (ava) it.next();
            if (!getBounds().contains((int) avaVar.a, (int) avaVar.b)) {
                it.remove();
            }
            Stack stack = this.c;
            if (stack.size() < this.d) {
                stack.push(avaVar);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        for (Paint paint : this.a) {
            paint.setColorFilter(colorFilter);
        }
    }
}
