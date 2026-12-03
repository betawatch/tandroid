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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class pw4 extends FrameLayout {
    public static int e0;
    public float E;
    public float F;
    public StaticLayout G;
    public float H;
    public float I;
    public final FrameLayout J;
    public final za K;
    public final float L;
    public final boolean M;
    public mw4 N;
    public mw4 O;
    public String P;
    public final vl4 Q;
    public wq3 R;
    public String S;
    public Object T;
    public ph4 U;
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
    public static final ow4 g0 = new ow4(45, (byte) 0);

    public pw4(Context context, x73 x73Var, float f, boolean z) {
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
        this.Q = new vl4(this, (byte) 10);
        this.a0 = new Path();
        this.b0 = new float[8];
        this.c0 = new Paint(1);
        this.L = f;
        this.M = z;
        paint.setColor(285212671);
        paint2.setColor(1275068416);
        textPaint.setTypeface(pl.o());
        textPaint.setTextSize(pl.O(12.66f));
        textPaint.setColor(-1);
        textPaint2.setTextSize(pl.M(11.33f));
        textPaint2.setColor(-1);
        this.w = context.getResources().getDrawable(R.drawable.play_mini_video).mutate();
        za zaVar = new za(this, context, x73Var);
        this.K = zaVar;
        if (z) {
            zaVar.setDrawBackgroundAsArc(7);
        } else {
            zaVar.setDrawBackgroundAsArc(6);
        }
        zaVar.b(wtb.W9, wtb.X9, wtb.V9);
        CheckBoxBase checkBoxBase = zaVar.getCheckBoxBase();
        int i = wtb.G6;
        if (checkBoxBase.u != i) {
            checkBoxBase.u = i;
            checkBoxBase.b();
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.J = frameLayout;
        frameLayout.addView(zaVar, sye.e(26, 26, 17));
        addView(frameLayout, sye.d(36, 36.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setVisibility(0);
        frameLayout.setImportantForAccessibility(2);
        zaVar.setImportantForAccessibility(2);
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

    public final wq3 a() {
        wq3 wq3Var = this.R;
        if (wq3Var != null) {
            return wq3Var;
        }
        ArrayList arrayList = d0;
        if (arrayList.size() < 4) {
            wq3 wq3Var2 = new wq3("gallery_load_" + arrayList.size(), true);
            this.R = wq3Var2;
            arrayList.add(wq3Var2);
        } else {
            int i = e0 + 1;
            e0 = i;
            if (i >= arrayList.size()) {
                e0 = 0;
            }
            this.R = (wq3) arrayList.get(e0);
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
        boolean z = obj instanceof ms6;
        if (z) {
            ms6 ms6Var = (ms6) obj;
            str = ms6Var.c;
            if (str == null) {
                str = (!ms6Var.b || ms6Var.d()) ? ms6Var.I : String.valueOf(ms6Var.C);
            }
        } else if (obj instanceof wdb) {
            str = "d" + ((wdb) obj).b;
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
            ms6 ms6Var2 = (ms6) obj;
            if (ms6Var2.T != 0 && ms6Var2.U != 0) {
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{ms6Var2.T, ms6Var2.U}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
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
        wq3 a = a();
        ph4 ph4Var = new ph4((Object) this, obj, (Object) str, (byte) 6);
        this.U = ph4Var;
        a.postRunnable(ph4Var);
    }

    public final Bitmap c(ms6 ms6Var, BitmapFactory.Options options) {
        if (ms6Var == null) {
            return null;
        }
        int i = ms6Var.C;
        String str = ms6Var.c;
        return str != null ? BitmapFactory.decodeFile(str, options) : (!ms6Var.b || ms6Var.d()) ? MediaStore.Images.Thumbnails.getThumbnail(getContext().getContentResolver(), i, 1, options) : MediaStore.Video.Thumbnails.getThumbnail(getContext().getContentResolver(), i, 1, options);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        boolean z2 = true;
        if (this.V || this.W) {
            canvas.save();
            this.a0.rewind();
            RectF rectF = pl.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            float M = this.V ? pl.M(6.0f) : 0.0f;
            float[] fArr = this.b0;
            fArr[1] = M;
            fArr[0] = M;
            float M2 = this.W ? pl.M(6.0f) : 0.0f;
            fArr[3] = M2;
            fArr[2] = M2;
            this.a0.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.clipPath(this.a0);
            z = true;
        } else {
            z = false;
        }
        float progress = this.K.getProgress() * pl.M(12.66f);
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
            RectF rectF2 = pl.P;
            rectF2.set(pl.M(4.0f), pl.M(4.0f), pl.M(10.0f) + this.H + pl.M(6.0f), pl.M(2.0f) + this.G.getHeight() + pl.M(5.0f));
            canvas2.drawRoundRect(rectF2, pl.M(10.0f), pl.M(10.0f), paint2);
            canvas2.save();
            canvas2.translate((rectF2.left + pl.M(6.0f)) - this.I, rectF2.top + pl.M(1.33f));
            this.G.draw(canvas2);
            canvas2.restore();
        }
        if (this.y != null) {
            RectF rectF3 = pl.P;
            rectF3.set(pl.M(4.0f), ((getHeight() - pl.M(4.0f)) - this.y.getHeight()) - pl.M(2.0f), pl.M(4.0f) + (this.x ? pl.M(16.0f) : pl.M(4.0f)) + this.E + pl.M(5.0f), getHeight() - pl.M(4.0f));
            canvas2.drawRoundRect(rectF3, pl.M(10.0f), pl.M(10.0f), paint2);
            if (this.x) {
                int M3 = (int) (rectF3.left + pl.M(6.0f));
                int centerY = (int) (rectF3.centerY() - (pl.M(8.0f) / 2));
                int M4 = (int) (rectF3.left + pl.M(13.0f));
                int centerY2 = (int) (rectF3.centerY() + (pl.M(8.0f) / 2));
                Drawable drawable = this.w;
                drawable.setBounds(M3, centerY, M4, centerY2);
                drawable.draw(canvas2);
            }
            canvas2.save();
            canvas2.translate((rectF3.left + (this.x ? pl.M(16.0f) : pl.M(5.0f))) - this.F, rectF3.top + pl.M(1.0f));
            this.y.draw(canvas2);
            canvas2.restore();
        }
        if (z2) {
            canvas2.restore();
        }
        super.draw(canvas);
    }

    public final void e(int i, wdb wdbVar) {
        this.T = wdbVar;
        if (i > 0) {
            this.G = null;
            g(qf6.G(i, "StoryDrafts", new Object[0]));
            this.x = false;
            this.P = qf6.G(i, "StoryDrafts", new Object[0]);
        } else {
            if (wdbVar != null && wdbVar.c) {
                StaticLayout staticLayout = new StaticLayout(qf6.N0("StoryDraft"), this.s, getMeasuredWidth() > 0 ? getMeasuredWidth() : pl.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.G = staticLayout;
                this.H = staticLayout.getLineCount() > 0 ? this.G.getLineWidth(0) : 0.0f;
                this.I = this.G.getLineCount() > 0 ? this.G.getLineLeft(0) : 0.0f;
            } else {
                this.G = null;
            }
            g((wdbVar == null || !wdbVar.K) ? null : pl.h0((int) Math.max(0.0f, ((wdbVar.a0 - wdbVar.Z) * wdbVar.h0) / 1000.0f), false, false));
            if (wdbVar == null || !wdbVar.K) {
                this.P = qf6.M0(2131744320, null);
            } else {
                this.P = qf6.M0(2131744320, null) + ", " + qf6.z((int) Math.max(0.0f, ((wdbVar.a0 - wdbVar.Z) * wdbVar.h0) / 1000.0f));
            }
        }
        b(wdbVar);
    }

    public final void f(int i, boolean z, boolean z2) {
        if (this.M) {
            z = true;
        }
        za zaVar = this.K;
        FrameLayout frameLayout = this.J;
        if (z2) {
            frameLayout.setVisibility(0);
            op8.t(zaVar.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.7f).scaleY(z ? 1.0f : 0.7f).withEndAction(new xgc((byte) 21, this, z)), k63.h, 320L);
        } else {
            frameLayout.setVisibility(z ? 0 : 8);
        }
        if (i < 0) {
            zaVar.a(false, z2);
        } else {
            zaVar.a(true, z2);
            zaVar.setNum(i);
        }
    }

    public final void g(String str) {
        if (TextUtils.isEmpty(str)) {
            this.y = null;
        } else {
            StaticLayout staticLayout = new StaticLayout(str, this.r, getMeasuredWidth() > 0 ? getMeasuredWidth() : pl.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
            matrix.postTranslate(a10.c(max, this.a.getWidth(), getMeasuredWidth(), 2.0f), a10.c(max, this.a.getHeight(), getMeasuredHeight(), 2.0f));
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
        pl.r(this.Q);
        Object obj = this.T;
        if (obj != null) {
            b(obj);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pl.f3(this.Q, 250L);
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
            za zaVar = this.K;
            accessibilityNodeInfo.setChecked(zaVar != null && zaVar.a.q);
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
        mw4 mw4Var;
        mw4 mw4Var2;
        if (i == 16 && (mw4Var2 = this.N) != null) {
            mw4Var2.run();
            return true;
        }
        if (i != 32 || (mw4Var = this.O) == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        mw4Var.run();
        return true;
    }
}
