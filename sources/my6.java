// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.BubbleActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class my6 extends FrameLayout {
    public boolean H;
    public float I;
    public float J;
    public boolean K;
    public float L;
    public final ArrayList M;
    public final Rect N;
    public final int a;
    public final zbe b;
    public final jv3 c;
    public final x07 d;
    public final ar9 e;
    public final Bitmap f;
    public final int h;
    public final boolean n;
    public final FrameLayout r;
    public final TextView s;
    public final TextView w;
    public final vc8 x;
    public w4b y;

    public my6(Context context, int i, Bitmap bitmap, Bitmap bitmap2, int i2, x07 x07Var) {
        super(context);
        as8 as8Var = (as8) this;
        jc5 jc5Var = new jc5(as8Var, (byte) 7);
        this.M = new ArrayList();
        this.N = new Rect();
        this.a = i;
        this.n = context instanceof BubbleActivity;
        zbe zbeVar = new zbe();
        this.b = zbeVar;
        zbeVar.a = new jgg();
        jv3 jv3Var = new jv3("MaskPaint", true);
        this.c = jv3Var;
        this.d = x07Var;
        this.f = bitmap;
        this.h = i2;
        cd8 cd8Var = new cd8(getPaintingSize(), bitmap2, i2, null);
        cd8Var.G = true;
        ar9 ar9Var = new ar9(context, cd8Var, bitmap, null, null);
        this.e = ar9Var;
        ar9Var.setAlpha(0.0f);
        ar9Var.setDelegate(new gk3(as8Var, (byte) 22));
        ar9Var.setUndoStore(zbeVar);
        ar9Var.setQueue(jv3Var);
        ar9Var.setVisibility(4);
        ar9Var.setBrush(new m31());
        ar9Var.setBrushSize(jc5Var.get());
        ar9Var.setColor(-65536);
        addView(ar9Var, hyg.e(-1, -1, 51));
        vc8 vc8Var = new vc8(context);
        this.x = vc8Var;
        vc8Var.b(0.05f, 1.0f);
        vc8Var.setBrushWeight(jc5Var.get());
        vc8Var.setRenderView(ar9Var);
        vc8Var.setValueOverride(jc5Var);
        vc8Var.setTranslationX(-an.M(18.0f));
        vc8Var.setAlpha(0.0f);
        addView(vc8Var, hyg.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(8);
        addView(frameLayout, hyg.e(-1, 44, 80));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(an.o());
        textView.setBackground(fqd.d0(fqd.q1(0.15f, -1), 3, -1));
        textView.setPadding(an.M(28.0f), 0, an.M(28.0f), 0);
        textView.setText(oo6.M0(2131752532, null).toUpperCase());
        textView.setTextColor(-1);
        textView.setGravity(17);
        TextView m = g09.m(frameLayout, textView, hyg.d(-2, 44.0f, 3, -8.0f, 0.0f, 0.0f, 0.0f), context);
        this.w = m;
        rw2.t(m, 1, 15.0f);
        int i3 = fqd.ig;
        f3a d0 = fqd.d0(fqd.q1(0.15f, fqd.v0(null, i3, false)), 3, -1);
        drd K = hrd.K(0.15f, i3);
        m.setBackground(d0);
        hrd.j(m, d0, null, K, null);
        m.setPadding(an.M(28.0f), 0, an.M(28.0f), 0);
        m.setText(oo6.M0(2131745508, null).toUpperCase());
        hrd.X(m, i3, null);
        m.setGravity(17);
        frameLayout.addView(m, hyg.d(-2, 44.0f, 5, 0.0f, 0.0f, -8.0f, 0.0f));
    }

    private w4b getPaintingSize() {
        w4b w4bVar = this.y;
        if (w4bVar != null) {
            return w4bVar;
        }
        Bitmap bitmap = this.f;
        w4b w4bVar2 = new w4b(bitmap.getWidth(), bitmap.getHeight());
        w4bVar2.a = 1280.0f;
        float floor = (float) Math.floor((1280.0f * r0) / r1);
        w4bVar2.b = floor;
        if (floor > 1280.0f) {
            w4bVar2.b = 1280.0f;
            w4bVar2.a = (float) Math.floor((1280.0f * r1) / r0);
        }
        this.y = w4bVar2;
        return w4bVar2;
    }

    public final void a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        ar9 ar9Var = this.e;
        float translationX = ((x - ar9Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / ar9Var.getScaleX();
        float y = ((motionEvent.getY() - ar9Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) / ar9Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-ar9Var.getRotation());
        double d2 = y;
        float measuredWidth = (ar9Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (ar9Var.getMeasuredHeight() / 2.0f) + ((float) g09.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        ar9Var.e(obtain);
        obtain.recycle();
    }

    public final void b(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7;
        float f8;
        this.I = f2;
        float f9 = 0.0f + f3;
        this.J = f9;
        ar9 ar9Var = this.e;
        x07 x07Var = this.d;
        if (x07Var != null) {
            float f10 = x07Var.c * 1.0f;
            int measuredWidth = ar9Var.getMeasuredWidth();
            int measuredHeight = ar9Var.getMeasuredHeight();
            if (measuredWidth == 0 || measuredHeight == 0) {
                return;
            }
            int i = x07Var.k;
            if (i == 90 || i == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            float max = Math.max(f5 / ((int) (x07Var.e * r5)), f6 / ((int) (x07Var.f * r6)));
            f7 = f10 * max;
            float C = uwb.C(x07Var.a, measuredWidth, f, max);
            float f11 = x07Var.c;
            f2 += C * f11;
            f9 += x07Var.b * measuredHeight * f * max * f11;
            f8 = x07Var.d + i + f4;
        } else {
            f7 = this.L * 1.0f;
            f8 = f4;
        }
        float f12 = f * f7;
        float f13 = Float.isNaN(f12) ? 1.0f : f12;
        ar9Var.setScaleX(f13);
        ar9Var.setScaleY(f13);
        ar9Var.setTranslationX(f2);
        ar9Var.setTranslationY(f9);
        ar9Var.setRotation(f8);
        ar9Var.invalidate();
        invalidate();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x07 x07Var;
        if (view == this.e && (x07Var = this.d) != null) {
            canvas.save();
            r1 = this.n ? 0 : an.m;
            int currentActionBarHeight = a.getCurrentActionBarHeight() + r1;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i = x07Var.k;
            if (i == 90 || i == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * x07Var.e)) / x07Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * x07Var.f)) / x07Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.I;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - an.M(48.0f))) - scaleY) / 2.0f) + an.M(8.0f) + r1 + this.J;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            r1 = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (r1 != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public int getAdditionalBottom() {
        return 0;
    }

    public int getAdditionalTop() {
        return 0;
    }

    public Bitmap getBitmap() {
        Bitmap c = this.e.c(false, false);
        int i = this.h;
        if (i == 0) {
            return c;
        }
        int width = c.getWidth();
        int height = c.getHeight();
        if ((i / 90) % 2 != 0) {
            width = c.getHeight();
            height = c.getWidth();
        }
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.translate(width / 2.0f, height / 2.0f);
        canvas.rotate(-i);
        RectF rectF = an.P;
        rectF.set((-c.getWidth()) / 2.0f, (-c.getHeight()) / 2.0f, c.getWidth() / 2.0f, c.getHeight() / 2.0f);
        canvas.drawBitmap(c, (Rect) null, rectF, new Paint(3));
        c.recycle();
        return createBitmap;
    }

    public ar9 getRenderView() {
        return this.e;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (!this.n) {
            Typeface typeface = an.a;
        }
        ar9 ar9Var = this.e;
        int ceil = (int) Math.ceil((i5 - ar9Var.getMeasuredWidth()) / 2.0f);
        int measuredHeight = (i6 - ar9Var.getMeasuredHeight()) / 2;
        ar9Var.layout(ceil, measuredHeight, ar9Var.getMeasuredWidth() + ceil, ar9Var.getMeasuredHeight() + measuredHeight);
        FrameLayout frameLayout = this.r;
        frameLayout.layout(0, i6 - frameLayout.getMeasuredHeight(), frameLayout.getMeasuredWidth(), i6);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        float f2;
        this.K = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = an.q.y;
        Bitmap bitmap = this.f;
        if (bitmap != null) {
            f2 = bitmap.getWidth();
            f = bitmap.getHeight();
        } else {
            f = size2;
            f2 = size;
        }
        float f3 = size;
        float floor = (float) Math.floor((f3 * f) / f2);
        float f4 = i3;
        if (floor > f4) {
            f3 = (float) Math.floor((f2 * f4) / f);
            floor = f4;
        }
        this.e.measure(View.MeasureSpec.makeMeasureSpec((int) f3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) floor, TLObject.FLAG_30));
        this.L = 1.0f;
        measureChild(this.x, i, i2);
        measureChild(this.r, i, i2);
        this.K = false;
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.M;
            arrayList.clear();
            Rect rect = this.N;
            arrayList.add(rect);
            int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
            rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, an.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
            setSystemGestureExclusionRects(arrayList);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.K) {
            return;
        }
        super.requestLayout();
    }

    public void setEraser(boolean z) {
        if (this.H == z) {
            return;
        }
        this.H = z;
        this.e.setBrush(z ? new k31() : new m31());
    }
}
