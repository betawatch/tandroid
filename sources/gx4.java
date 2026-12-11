// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gx4 extends FrameLayout {
    public static int e0;
    public float E;
    public float F;
    public StaticLayout G;
    public float H;
    public float I;
    public final FrameLayout J;
    public final bb K;
    public final float L;
    public final boolean M;
    public dx4 N;
    public dx4 O;
    public String P;
    public final wk4 Q;
    public dr3 R;
    public String S;
    public Object T;
    public qi4 U;
    public boolean V;
    public boolean W;
    public Bitmap a;
    private final Path a0;
    public final Paint b;
    public final float[] b0;
    public final Paint c;
    public final Paint c0;
    public final Paint d;
    public LinearGradient e;
    public final Matrix f;
    public final Matrix h;
    public final Paint n;
    public final TextPaint r;
    public final TextPaint s;
    public final Drawable w;
    public boolean x;
    public StaticLayout y;
    public static final ArrayList d0 = new ArrayList();
    public static final HashMap f0 = new HashMap();
    public static final fx4 g0 = new fx4(45, (byte) 0);

    public gx4(Context context, e83 e83Var, float f, boolean z) {
        super(context);
        this.b = new Paint(3);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new Paint(1);
        this.f = new Matrix();
        this.h = new Matrix();
        Paint paint2 = new Paint(1);
        this.n = paint2;
        TextPaint textPaint = new TextPaint(1);
        this.r = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.s = textPaint2;
        this.Q = new wk4(this, (byte) 11);
        this.a0 = new Path();
        this.b0 = new float[8];
        this.c0 = new Paint(1);
        this.L = f;
        this.M = z;
        paint.setColor(285212671);
        paint2.setColor(1275068416);
        textPaint.setTypeface(am.o());
        textPaint.setTextSize(am.O(12.66f));
        textPaint.setColor(-1);
        textPaint2.setTextSize(am.M(11.33f));
        textPaint2.setColor(-1);
        this.w = context.getResources().getDrawable(R.drawable.play_mini_video).mutate();
        bb bbVar = new bb(this, context, e83Var);
        this.K = bbVar;
        if (z) {
            bbVar.setDrawBackgroundAsArc(7);
        } else {
            bbVar.setDrawBackgroundAsArc(6);
        }
        bbVar.b(jwb.W9, jwb.X9, jwb.V9);
        CheckBoxBase checkBoxBase = bbVar.getCheckBoxBase();
        int i = jwb.G6;
        if (checkBoxBase.u != i) {
            checkBoxBase.u = i;
            checkBoxBase.b();
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.J = frameLayout;
        frameLayout.addView(bbVar, b1f.e(26, 26, 17));
        addView(frameLayout, b1f.d(36, 36.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setVisibility(0);
        frameLayout.setImportantForAccessibility(2);
        bbVar.setImportantForAccessibility(2);
        setWillNotDraw(false);
    }

    public static void d(String str) {
        if (str != null) {
            HashMap hashMap = f0;
            Integer num = (Integer) hashMap.get(str);
            if (num != null) {
                int intValue = num.intValue() - 1;
                Integer valueOf = Integer.valueOf(intValue);
                if (intValue <= 0) {
                    hashMap.remove(str);
                } else {
                    hashMap.put(str, valueOf);
                }
            }
        }
    }

    public final dr3 a() {
        dr3 dr3Var = this.R;
        if (dr3Var != null) {
            return dr3Var;
        }
        ArrayList arrayList = d0;
        if (arrayList.size() < 4) {
            dr3 dr3Var2 = new dr3("gallery_load_" + arrayList.size(), true);
            this.R = dr3Var2;
            arrayList.add(dr3Var2);
        } else {
            int i = e0 + 1;
            e0 = i;
            if (i >= arrayList.size()) {
                e0 = 0;
            }
            this.R = (dr3) arrayList.get(e0);
        }
        return this.R;
    }

    public final void b(Object obj) {
        String str;
        Bitmap bitmap;
        if (obj == null) {
            d(this.S);
            this.S = null;
            this.a = null;
            invalidate();
            return;
        }
        boolean z = obj instanceof vt6;
        if (z) {
            vt6 vt6Var = (vt6) obj;
            str = vt6Var.c;
            if (str == null) {
                str = (!vt6Var.b || vt6Var.d()) ? vt6Var.I : String.valueOf(vt6Var.C);
            }
        } else if (obj instanceof kgb) {
            str = "d" + ((kgb) obj).b;
        } else {
            str = null;
        }
        if (TextUtils.equals(str, this.S)) {
            return;
        }
        String str2 = this.S;
        if (str2 != null) {
            this.a = null;
            d(str2);
            invalidate();
        }
        this.S = str;
        Paint paint = this.d;
        paint.setShader(null);
        this.e = null;
        if (z) {
            vt6 vt6Var2 = (vt6) obj;
            if (vt6Var2.T != 0 && vt6Var2.U != 0) {
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{vt6Var2.T, vt6Var2.U}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.e = linearGradient;
                paint.setShader(linearGradient);
                h();
            }
        }
        if (str == null) {
            bitmap = null;
        } else {
            bitmap = (Bitmap) g0.get(str);
            if (bitmap != null) {
                HashMap hashMap = f0;
                Integer num = (Integer) hashMap.get(str);
                hashMap.put(str, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            }
        }
        this.a = bitmap;
        if (bitmap != null) {
            invalidate();
            return;
        }
        if (this.U != null) {
            a().cancelRunnable(this.U);
            this.U = null;
        }
        dr3 a = a();
        qi4 qi4Var = new qi4((Object) this, obj, (Object) str, (byte) 5);
        this.U = qi4Var;
        a.postRunnable(qi4Var);
    }

    public final Bitmap c(vt6 vt6Var, BitmapFactory.Options options) {
        if (vt6Var == null) {
            return null;
        }
        int i = vt6Var.C;
        String str = vt6Var.c;
        return str != null ? BitmapFactory.decodeFile(str, options) : (!vt6Var.b || vt6Var.d()) ? MediaStore.Images.Thumbnails.getThumbnail(getContext().getContentResolver(), i, 1, options) : MediaStore.Video.Thumbnails.getThumbnail(getContext().getContentResolver(), i, 1, options);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        boolean z2 = true;
        if (this.V || this.W) {
            canvas.save();
            this.a0.rewind();
            RectF rectF = am.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            float M = this.V ? am.M(6.0f) : 0.0f;
            float[] fArr = this.b0;
            fArr[1] = M;
            fArr[0] = M;
            float M2 = this.W ? am.M(6.0f) : 0.0f;
            fArr[3] = M2;
            fArr[2] = M2;
            this.a0.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.clipPath(this.a0);
            z = true;
        } else {
            z = false;
        }
        float progress = this.K.getProgress() * am.M(12.66f);
        if (progress > 0.0f) {
            if (!z) {
                canvas.save();
            }
            float width = (getWidth() - (progress * 2.0f)) / getWidth();
            Paint paint = this.c0;
            paint.setColor(218103807);
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            canvas.scale(width, width, getWidth() / 2.0f, getHeight() / 2.0f);
            canvas.clipRect(0, 0, getWidth(), getHeight());
        } else {
            z2 = z;
        }
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.c);
        if (this.e != null) {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.d);
        } else {
            canvas2 = canvas;
        }
        Bitmap bitmap = this.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            canvas2.drawBitmap(this.a, this.f, this.b);
        }
        StaticLayout staticLayout = this.G;
        Paint paint2 = this.n;
        if (staticLayout != null) {
            RectF rectF2 = am.P;
            rectF2.set(am.M(4.0f), am.M(4.0f), am.M(10.0f) + this.H + am.M(6.0f), am.M(2.0f) + this.G.getHeight() + am.M(5.0f));
            canvas2.drawRoundRect(rectF2, am.M(10.0f), am.M(10.0f), paint2);
            canvas2.save();
            canvas2.translate((rectF2.left + am.M(6.0f)) - this.I, rectF2.top + am.M(1.33f));
            this.G.draw(canvas2);
            canvas2.restore();
        }
        if (this.y != null) {
            RectF rectF3 = am.P;
            rectF3.set(am.M(4.0f), ((getHeight() - am.M(4.0f)) - this.y.getHeight()) - am.M(2.0f), am.M(4.0f) + (this.x ? am.M(16.0f) : am.M(4.0f)) + this.E + am.M(5.0f), getHeight() - am.M(4.0f));
            canvas2.drawRoundRect(rectF3, am.M(10.0f), am.M(10.0f), paint2);
            if (this.x) {
                int M3 = (int) (rectF3.left + am.M(6.0f));
                int centerY = (int) (rectF3.centerY() - (am.M(8.0f) / 2));
                int M4 = (int) (rectF3.left + am.M(13.0f));
                int centerY2 = (int) (rectF3.centerY() + (am.M(8.0f) / 2));
                Drawable drawable = this.w;
                drawable.setBounds(M3, centerY, M4, centerY2);
                drawable.draw(canvas2);
            }
            canvas2.save();
            canvas2.translate((rectF3.left + (this.x ? am.M(16.0f) : am.M(5.0f))) - this.F, rectF3.top + am.M(1.0f));
            this.y.draw(canvas2);
            canvas2.restore();
        }
        if (z2) {
            canvas2.restore();
        }
        super.draw(canvas);
    }

    public final void e(int i, kgb kgbVar) {
        this.T = kgbVar;
        if (i > 0) {
            this.G = null;
            g(jh6.G(i, "StoryDrafts", new Object[0]));
            this.x = false;
            this.P = jh6.G(i, "StoryDrafts", new Object[0]);
        } else {
            if (kgbVar != null && kgbVar.c) {
                StaticLayout staticLayout = new StaticLayout(jh6.N0("StoryDraft"), this.s, getMeasuredWidth() > 0 ? getMeasuredWidth() : am.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.G = staticLayout;
                this.H = staticLayout.getLineCount() > 0 ? this.G.getLineWidth(0) : 0.0f;
                this.I = this.G.getLineCount() > 0 ? this.G.getLineLeft(0) : 0.0f;
            } else {
                this.G = null;
            }
            g((kgbVar == null || !kgbVar.K) ? null : am.h0((int) Math.max(0.0f, ((kgbVar.a0 - kgbVar.Z) * kgbVar.h0) / 1000.0f), false, false));
            if (kgbVar == null || !kgbVar.K) {
                this.P = jh6.M0(2131744255, null);
            } else {
                this.P = jh6.M0(2131744255, null) + ", " + jh6.z((int) Math.max(0.0f, ((kgbVar.a0 - kgbVar.Z) * kgbVar.h0) / 1000.0f));
            }
        }
        b(kgbVar);
    }

    public final void f(int i, boolean z, boolean z2) {
        if (this.M) {
            z = true;
        }
        bb bbVar = this.K;
        FrameLayout frameLayout = this.J;
        if (z2) {
            frameLayout.setVisibility(0);
            zr8.t(bbVar.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).withEndAction(new cjc((byte) 21, this, z)), r63.h, 320L);
        } else {
            frameLayout.setVisibility(z ? 0 : 8);
        }
        if (i < 0) {
            bbVar.a(false, z2);
        } else {
            bbVar.a(true, z2);
            bbVar.setNum(i);
        }
    }

    public final void g(String str) {
        if (TextUtils.isEmpty(str)) {
            this.y = null;
        } else {
            StaticLayout staticLayout = new StaticLayout(str, this.r, getMeasuredWidth() > 0 ? getMeasuredWidth() : am.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.y = staticLayout;
            this.E = staticLayout.getLineCount() > 0 ? this.y.getLineWidth(0) : 0.0f;
            this.F = this.y.getLineCount() > 0 ? this.y.getLineLeft(0) : 0.0f;
        }
        this.x = true;
    }

    public final void h() {
        Bitmap bitmap;
        if (getMeasuredWidth() > 0 && getMeasuredHeight() > 0 && (bitmap = this.a) != null) {
            float max = ((float) bitmap.getHeight()) / ((float) this.a.getWidth()) > this.L - 0.1f ? Math.max(getMeasuredWidth() / this.a.getWidth(), getMeasuredHeight() / this.a.getHeight()) : getMeasuredWidth() / this.a.getWidth();
            Matrix matrix = this.f;
            matrix.reset();
            matrix.postScale(max, max);
            matrix.postTranslate(j10.c(max, this.a.getWidth(), getMeasuredWidth(), 2.0f), j10.c(max, this.a.getHeight(), getMeasuredHeight(), 2.0f));
        }
        if (getMeasuredHeight() > 0) {
            Matrix matrix2 = this.h;
            matrix2.reset();
            matrix2.postScale(1.0f, getMeasuredHeight());
            LinearGradient linearGradient = this.e;
            if (linearGradient != null) {
                linearGradient.setLocalMatrix(matrix2);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        am.r(this.Q);
        Object obj = this.T;
        if (obj != null) {
            b(obj);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        am.g3(this.Q, 250L);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        FrameLayout frameLayout = this.J;
        if (frameLayout == null || frameLayout.getVisibility() != 0) {
            accessibilityNodeInfo.setClassName("android.widget.ImageView");
        } else {
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            accessibilityNodeInfo.setCheckable(true);
            bb bbVar = this.K;
            accessibilityNodeInfo.setChecked(bbVar != null && bbVar.a.q);
        }
        accessibilityNodeInfo.setClickable(true);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.addAction(16);
        if (this.O != null) {
            accessibilityNodeInfo.setLongClickable(true);
            accessibilityNodeInfo.addAction(32);
        }
        String str = this.P;
        if (str != null) {
            accessibilityNodeInfo.setContentDescription(str);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (size * this.L), TLObject.FLAG_30));
        h();
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        dx4 dx4Var;
        dx4 dx4Var2;
        if (i == 16 && (dx4Var2 = this.N) != null) {
            dx4Var2.run();
            return true;
        }
        if (i != 32 || (dx4Var = this.O) == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        dx4Var.run();
        return true;
    }
}
