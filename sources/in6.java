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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class in6 extends FrameLayout {
    public boolean H;
    public float I;
    public float J;
    public boolean K;
    public float L;
    public final ArrayList M;
    public final Rect N;
    public final int a;
    public final yff b;
    public final lp3 c;
    public final op6 d;
    public final jb9 e;
    public final Bitmap f;
    public final int h;
    public final boolean n;
    public final FrameLayout r;
    public final TextView s;
    public final TextView w;
    public final t08 x;
    public ala y;

    public in6(Context context, int i, Bitmap bitmap, Bitmap bitmap2, int i2, op6 op6Var) {
        super(context);
        te8 te8Var = (te8) this;
        ya3 ya3Var = new ya3(te8Var, (byte) 24);
        this.M = new ArrayList();
        this.N = new Rect();
        this.a = i;
        this.n = context instanceof BubbleActivity;
        yff yffVar = new yff();
        this.b = yffVar;
        yffVar.a = new cri((byte) 22);
        lp3 lp3Var = new lp3("MaskPaint", true);
        this.c = lp3Var;
        this.d = op6Var;
        this.f = bitmap;
        this.h = i2;
        a18 a18Var = new a18(getPaintingSize(), bitmap2, i2, null);
        a18Var.G = true;
        jb9 jb9Var = new jb9(context, a18Var, bitmap, null, null);
        this.e = jb9Var;
        jb9Var.setAlpha(0.0f);
        jb9Var.setDelegate(new o53(te8Var, (byte) 28));
        jb9Var.setUndoStore(yffVar);
        jb9Var.setQueue(lp3Var);
        jb9Var.setVisibility(4);
        jb9Var.setBrush(new v11());
        jb9Var.setBrushSize(ya3Var.get());
        jb9Var.setColor(-65536);
        addView(jb9Var, f2i.e(-1, -1, 51));
        t08 t08Var = new t08(context);
        this.x = t08Var;
        t08Var.b(0.05f, 1.0f);
        t08Var.setBrushWeight(ya3Var.get());
        t08Var.setRenderView(jb9Var);
        t08Var.setValueOverride(ya3Var);
        t08Var.setTranslationX(-pm.M(18.0f));
        t08Var.setAlpha(0.0f);
        addView(t08Var, f2i.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(8);
        addView(frameLayout, f2i.e(-1, 44, 80));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(pm.o());
        textView.setBackground(eve.d0(eve.q1(0.15f, -1), 3, -1));
        textView.setPadding(pm.M(28.0f), 0, pm.M(28.0f), 0);
        textView.setText(md6.M0(2131752532, null).toUpperCase());
        textView.setTextColor(-1);
        textView.setGravity(17);
        TextView m = qm8.m(frameLayout, textView, f2i.d(-2, 44.0f, 3, -8.0f, 0.0f, 0.0f, 0.0f), context);
        this.w = m;
        sr2.s(m, 1, 15.0f);
        int i3 = eve.ig;
        km9 d0 = eve.d0(eve.q1(0.15f, eve.v0(null, i3, false)), 3, -1);
        bwe K = fwe.K(0.15f, i3);
        m.setBackground(d0);
        fwe.j(m, d0, null, K, null);
        m.setPadding(pm.M(28.0f), 0, pm.M(28.0f), 0);
        m.setText(md6.M0(2131745475, null).toUpperCase());
        fwe.X(m, i3, null);
        m.setGravity(17);
        frameLayout.addView(m, f2i.d(-2, 44.0f, 5, 0.0f, 0.0f, -8.0f, 0.0f));
    }

    private ala getPaintingSize() {
        ala alaVar = this.y;
        if (alaVar != null) {
            return alaVar;
        }
        Bitmap bitmap = this.f;
        ala alaVar2 = new ala(bitmap.getWidth(), bitmap.getHeight());
        alaVar2.a = 1280.0f;
        float floor = (float) Math.floor((1280.0f * r0) / r1);
        alaVar2.b = floor;
        if (floor > 1280.0f) {
            alaVar2.b = 1280.0f;
            alaVar2.a = (float) Math.floor((1280.0f * r1) / r0);
        }
        this.y = alaVar2;
        return alaVar2;
    }

    public final void a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        jb9 jb9Var = this.e;
        float translationX = ((x - jb9Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / jb9Var.getScaleX();
        float y = ((motionEvent.getY() - jb9Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) / jb9Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-jb9Var.getRotation());
        double d2 = y;
        float measuredWidth = (jb9Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (jb9Var.getMeasuredHeight() / 2.0f) + ((float) qm8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        jb9Var.e(obtain);
        obtain.recycle();
    }

    public final void b(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7;
        float f8;
        this.I = f2;
        float f9 = 0.0f + f3;
        this.J = f9;
        jb9 jb9Var = this.e;
        op6 op6Var = this.d;
        if (op6Var != null) {
            float f10 = op6Var.c * 1.0f;
            int measuredWidth = jb9Var.getMeasuredWidth();
            int measuredHeight = jb9Var.getMeasuredHeight();
            if (measuredWidth == 0 || measuredHeight == 0) {
                return;
            }
            int i = op6Var.k;
            if (i == 90 || i == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            float max = Math.max(f5 / ((int) (op6Var.e * r5)), f6 / ((int) (op6Var.f * r6)));
            f7 = f10 * max;
            float B = dja.B(op6Var.a, measuredWidth, f, max);
            float f11 = op6Var.c;
            f2 += B * f11;
            f9 += op6Var.b * measuredHeight * f * max * f11;
            f8 = op6Var.d + i + f4;
        } else {
            f7 = this.L * 1.0f;
            f8 = f4;
        }
        float f12 = f * f7;
        float f13 = Float.isNaN(f12) ? 1.0f : f12;
        jb9Var.setScaleX(f13);
        jb9Var.setScaleY(f13);
        jb9Var.setTranslationX(f2);
        jb9Var.setTranslationY(f9);
        jb9Var.setRotation(f8);
        jb9Var.invalidate();
        invalidate();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        op6 op6Var;
        if (view == this.e && (op6Var = this.d) != null) {
            canvas.save();
            r1 = this.n ? 0 : pm.m;
            int currentActionBarHeight = a.getCurrentActionBarHeight() + r1;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i = op6Var.k;
            if (i == 90 || i == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * op6Var.e)) / op6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * op6Var.f)) / op6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.I;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - pm.M(48.0f))) - scaleY) / 2.0f) + pm.M(8.0f) + r1 + this.J;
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
        RectF rectF = pm.P;
        rectF.set((-c.getWidth()) / 2.0f, (-c.getHeight()) / 2.0f, c.getWidth() / 2.0f, c.getHeight() / 2.0f);
        canvas.drawBitmap(c, (Rect) null, rectF, new Paint(3));
        c.recycle();
        return createBitmap;
    }

    public jb9 getRenderView() {
        return this.e;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (!this.n) {
            Typeface typeface = pm.a;
        }
        jb9 jb9Var = this.e;
        int ceil = (int) Math.ceil((i5 - jb9Var.getMeasuredWidth()) / 2.0f);
        int measuredHeight = (i6 - jb9Var.getMeasuredHeight()) / 2;
        jb9Var.layout(ceil, measuredHeight, jb9Var.getMeasuredWidth() + ceil, jb9Var.getMeasuredHeight() + measuredHeight);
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
        int i3 = pm.q.y;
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
            rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, pm.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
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
        this.e.setBrush(z ? new t11() : new v11());
    }
}
