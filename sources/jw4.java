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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jw4 extends FrameLayout {
    public static int h0;
    public float H;
    public float I;
    public StaticLayout J;
    public float K;
    public float L;
    public final FrameLayout M;
    public final cb N;
    public final float O;
    public final boolean P;
    public gw4 Q;
    public gw4 R;
    public String S;
    public final lj4 T;
    public uq3 U;
    public String V;
    public Object W;
    public Bitmap a;
    public ih4 a0;
    public final Paint b;
    public boolean b0;
    public final Paint c;
    public boolean c0;
    public final Paint d;
    private final Path d0;
    public LinearGradient e;
    public final float[] e0;
    public final Matrix f;
    public final Paint f0;
    public final Matrix h;
    public final Paint n;
    public final TextPaint r;
    public final TextPaint s;
    public final Drawable w;
    public boolean x;
    public StaticLayout y;
    public static final ArrayList g0 = new ArrayList();
    public static final HashMap i0 = new HashMap();
    public static final iw4 j0 = new iw4(45, (byte) 0);

    public jw4(Context context, j63 j63Var, float f, boolean z) {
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
        this.T = new lj4(this, (byte) 15);
        this.d0 = new Path();
        this.e0 = new float[8];
        this.f0 = new Paint(1);
        this.O = f;
        this.P = z;
        paint.setColor(285212671);
        paint2.setColor(1275068416);
        textPaint.setTypeface(pm.o());
        textPaint.setTextSize(pm.O(12.66f));
        textPaint.setColor(-1);
        textPaint2.setTextSize(pm.M(11.33f));
        textPaint2.setColor(-1);
        this.w = context.getResources().getDrawable(R.drawable.play_mini_video).mutate();
        cb cbVar = new cb(this, context, j63Var);
        this.N = cbVar;
        if (z) {
            cbVar.setDrawBackgroundAsArc(7);
        } else {
            cbVar.setDrawBackgroundAsArc(6);
        }
        cbVar.b(ave.Q9, ave.R9, ave.P9);
        CheckBoxBase checkBoxBase = cbVar.getCheckBoxBase();
        int i = ave.A6;
        if (checkBoxBase.u != i) {
            checkBoxBase.u = i;
            checkBoxBase.b();
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.M = frameLayout;
        frameLayout.addView(cbVar, g2i.e(26, 26, 17));
        addView(frameLayout, g2i.d(36, 36.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setVisibility(0);
        frameLayout.setImportantForAccessibility(2);
        cbVar.setImportantForAccessibility(2);
        setWillNotDraw(false);
    }

    public static void d(String str) {
        if (str != null) {
            HashMap hashMap = i0;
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

    public final uq3 a() {
        uq3 uq3Var = this.U;
        if (uq3Var != null) {
            return uq3Var;
        }
        ArrayList arrayList = g0;
        if (arrayList.size() < 4) {
            uq3 uq3Var2 = new uq3("gallery_load_" + arrayList.size(), true);
            this.U = uq3Var2;
            arrayList.add(uq3Var2);
        } else {
            int i = h0 + 1;
            h0 = i;
            if (i >= arrayList.size()) {
                h0 = 0;
            }
            this.U = (uq3) arrayList.get(h0);
        }
        return this.U;
    }

    public final void b(Object obj) {
        String str;
        Bitmap bitmap;
        if (obj == null) {
            d(this.V);
            this.V = null;
            this.a = null;
            invalidate();
            return;
        }
        boolean z = obj instanceof ds6;
        if (z) {
            ds6 ds6Var = (ds6) obj;
            str = ds6Var.c;
            if (str == null) {
                str = (!ds6Var.b || ds6Var.d()) ? ds6Var.I : String.valueOf(ds6Var.C);
            }
        } else if (obj instanceof bbb) {
            str = "d" + ((bbb) obj).b;
        } else {
            str = null;
        }
        if (TextUtils.equals(str, this.V)) {
            return;
        }
        String str2 = this.V;
        if (str2 != null) {
            this.a = null;
            d(str2);
            invalidate();
        }
        this.V = str;
        Paint paint = this.d;
        paint.setShader(null);
        this.e = null;
        if (z) {
            ds6 ds6Var2 = (ds6) obj;
            if (ds6Var2.T != 0 && ds6Var2.U != 0) {
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{ds6Var2.T, ds6Var2.U}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.e = linearGradient;
                paint.setShader(linearGradient);
                h();
            }
        }
        if (str == null) {
            bitmap = null;
        } else {
            bitmap = (Bitmap) j0.get(str);
            if (bitmap != null) {
                HashMap hashMap = i0;
                Integer num = (Integer) hashMap.get(str);
                hashMap.put(str, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            }
        }
        this.a = bitmap;
        if (bitmap != null) {
            invalidate();
            return;
        }
        if (this.a0 != null) {
            a().cancelRunnable(this.a0);
            this.a0 = null;
        }
        uq3 a = a();
        ih4 ih4Var = new ih4((Object) this, obj, (Object) str, (byte) 7);
        this.a0 = ih4Var;
        a.postRunnable(ih4Var);
    }

    public final Bitmap c(ds6 ds6Var, BitmapFactory.Options options) {
        if (ds6Var == null) {
            return null;
        }
        int i = ds6Var.C;
        String str = ds6Var.c;
        return str != null ? BitmapFactory.decodeFile(str, options) : (!ds6Var.b || ds6Var.d()) ? MediaStore.Images.Thumbnails.getThumbnail(getContext().getContentResolver(), i, 1, options) : MediaStore.Video.Thumbnails.getThumbnail(getContext().getContentResolver(), i, 1, options);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        boolean z2 = true;
        if (this.b0 || this.c0) {
            canvas.save();
            this.d0.rewind();
            RectF rectF = pm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            float M = this.b0 ? pm.M(6.0f) : 0.0f;
            float[] fArr = this.e0;
            fArr[1] = M;
            fArr[0] = M;
            float M2 = this.c0 ? pm.M(6.0f) : 0.0f;
            fArr[3] = M2;
            fArr[2] = M2;
            this.d0.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.clipPath(this.d0);
            z = true;
        } else {
            z = false;
        }
        float progress = this.N.getProgress() * pm.M(12.66f);
        if (progress > 0.0f) {
            if (!z) {
                canvas.save();
            }
            float width = (getWidth() - (progress * 2.0f)) / getWidth();
            Paint paint = this.f0;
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
        StaticLayout staticLayout = this.J;
        Paint paint2 = this.n;
        if (staticLayout != null) {
            RectF rectF2 = pm.P;
            rectF2.set(pm.M(4.0f), pm.M(4.0f), pm.M(10.0f) + this.K + pm.M(6.0f), pm.M(2.0f) + this.J.getHeight() + pm.M(5.0f));
            canvas2.drawRoundRect(rectF2, pm.M(10.0f), pm.M(10.0f), paint2);
            canvas2.save();
            canvas2.translate((rectF2.left + pm.M(6.0f)) - this.L, rectF2.top + pm.M(1.33f));
            this.J.draw(canvas2);
            canvas2.restore();
        }
        if (this.y != null) {
            RectF rectF3 = pm.P;
            rectF3.set(pm.M(4.0f), ((getHeight() - pm.M(4.0f)) - this.y.getHeight()) - pm.M(2.0f), pm.M(4.0f) + (this.x ? pm.M(16.0f) : pm.M(4.0f)) + this.H + pm.M(5.0f), getHeight() - pm.M(4.0f));
            canvas2.drawRoundRect(rectF3, pm.M(10.0f), pm.M(10.0f), paint2);
            if (this.x) {
                int M3 = (int) (rectF3.left + pm.M(6.0f));
                int centerY = (int) (rectF3.centerY() - (pm.M(8.0f) / 2));
                int M4 = (int) (rectF3.left + pm.M(13.0f));
                int centerY2 = (int) (rectF3.centerY() + (pm.M(8.0f) / 2));
                Drawable drawable = this.w;
                drawable.setBounds(M3, centerY, M4, centerY2);
                drawable.draw(canvas2);
            }
            canvas2.save();
            canvas2.translate((rectF3.left + (this.x ? pm.M(16.0f) : pm.M(5.0f))) - this.I, rectF3.top + pm.M(1.0f));
            this.y.draw(canvas2);
            canvas2.restore();
        }
        if (z2) {
            canvas2.restore();
        }
        super.draw(canvas);
    }

    public final void e(int i, bbb bbbVar) {
        this.W = bbbVar;
        if (i > 0) {
            this.J = null;
            g(rf6.G(i, "StoryDrafts", new Object[0]));
            this.x = false;
            this.S = rf6.G(i, "StoryDrafts", new Object[0]);
        } else {
            if (bbbVar != null && bbbVar.c) {
                StaticLayout staticLayout = new StaticLayout(rf6.N0("StoryDraft"), this.s, getMeasuredWidth() > 0 ? getMeasuredWidth() : pm.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.J = staticLayout;
                this.K = staticLayout.getLineCount() > 0 ? this.J.getLineWidth(0) : 0.0f;
                this.L = this.J.getLineCount() > 0 ? this.J.getLineLeft(0) : 0.0f;
            } else {
                this.J = null;
            }
            g((bbbVar == null || !bbbVar.K) ? null : pm.h0((int) Math.max(0.0f, ((bbbVar.a0 - bbbVar.Z) * bbbVar.h0) / 1000.0f), false, false));
            if (bbbVar == null || !bbbVar.K) {
                this.S = rf6.M0(2131744096, null);
            } else {
                this.S = rf6.M0(2131744096, null) + ", " + rf6.z((int) Math.max(0.0f, ((bbbVar.a0 - bbbVar.Z) * bbbVar.h0) / 1000.0f));
            }
        }
        b(bbbVar);
    }

    public final void f(int i, boolean z, boolean z2) {
        if (this.P) {
            z = true;
        }
        cb cbVar = this.N;
        FrameLayout frameLayout = this.M;
        if (z2) {
            frameLayout.setVisibility(0);
            qp8.u(cbVar.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).withEndAction(new yhf(this, z, (byte) 21)), t43.h, 320L);
        } else {
            frameLayout.setVisibility(z ? 0 : 8);
        }
        if (i < 0) {
            cbVar.a(false, z2);
        } else {
            cbVar.a(true, z2);
            cbVar.setNum(i);
        }
    }

    public final void g(String str) {
        if (TextUtils.isEmpty(str)) {
            this.y = null;
        } else {
            StaticLayout staticLayout = new StaticLayout(str, this.r, getMeasuredWidth() > 0 ? getMeasuredWidth() : pm.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.y = staticLayout;
            this.H = staticLayout.getLineCount() > 0 ? this.y.getLineWidth(0) : 0.0f;
            this.I = this.y.getLineCount() > 0 ? this.y.getLineLeft(0) : 0.0f;
        }
        this.x = true;
    }

    public final void h() {
        Bitmap bitmap;
        if (getMeasuredWidth() > 0 && getMeasuredHeight() > 0 && (bitmap = this.a) != null) {
            float max = ((float) bitmap.getHeight()) / ((float) this.a.getWidth()) > this.O - 0.1f ? Math.max(getMeasuredWidth() / this.a.getWidth(), getMeasuredHeight() / this.a.getHeight()) : getMeasuredWidth() / this.a.getWidth();
            Matrix matrix = this.f;
            matrix.reset();
            matrix.postScale(max, max);
            matrix.postTranslate(c50.c(max, this.a.getWidth(), getMeasuredWidth(), 2.0f), c50.c(max, this.a.getHeight(), getMeasuredHeight(), 2.0f));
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
        pm.r(this.T);
        Object obj = this.W;
        if (obj != null) {
            b(obj);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pm.i3(this.T, 250L);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        FrameLayout frameLayout = this.M;
        if (frameLayout == null || frameLayout.getVisibility() != 0) {
            accessibilityNodeInfo.setClassName("android.widget.ImageView");
        } else {
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            accessibilityNodeInfo.setCheckable(true);
            cb cbVar = this.N;
            accessibilityNodeInfo.setChecked(cbVar != null && cbVar.a.q);
        }
        accessibilityNodeInfo.setClickable(true);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.addAction(16);
        if (this.R != null) {
            accessibilityNodeInfo.setLongClickable(true);
            accessibilityNodeInfo.addAction(32);
        }
        String str = this.S;
        if (str != null) {
            accessibilityNodeInfo.setContentDescription(str);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (size * this.O), TLObject.FLAG_30));
        h();
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        gw4 gw4Var;
        gw4 gw4Var2;
        if (i == 16 && (gw4Var2 = this.Q) != null) {
            gw4Var2.run();
            return true;
        }
        if (i != 32 || (gw4Var = this.R) == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        gw4Var.run();
        return true;
    }
}
