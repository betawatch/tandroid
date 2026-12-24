package org.telegram.ui.Cells;

import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import java.io.File;
import java.io.FileInputStream;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_getWallPaper;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
class ThemesHorizontalListCell$InnerThemeView extends FrameLayout {
    public static final /* synthetic */ int f0 = 0;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public boolean O;
    public ObjectAnimator P;
    public float Q;
    public final ArgbEvaluator R;
    public Drawable S;
    public final Paint T;
    public BitmapShader U;
    public boolean V;
    public final Matrix W;
    public final RadioButton a;
    public Drawable a0;
    public k8c b;
    public int b0;
    public final RectF c;
    public long c0;
    public final Paint d;
    public boolean d0;
    public Drawable e;
    public final /* synthetic */ f e0;
    public final TextPaint f;
    public final Drawable h;
    public final Drawable n;
    public boolean r;
    public boolean s;
    public float w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThemesHorizontalListCell$InnerThemeView(f fVar, Context context) {
        super(context);
        this.e0 = fVar;
        this.c = new RectF();
        this.d = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        this.R = new ArgbEvaluator();
        this.T = new Paint(3);
        this.W = new Matrix();
        setWillNotDraw(false);
        this.h = context.getResources().getDrawable(R.drawable.minibubble_in).mutate();
        this.n = y50.e(context, R.drawable.minibubble_out);
        textPaint.setTextSize(cn.M(13.0f));
        RadioButton radioButton = new RadioButton(context);
        this.a = radioButton;
        radioButton.setSize(cn.M(20.0f));
        addView(radioButton, mgf.d(22, 22.0f, 51, 27.0f, 75.0f, 0.0f, 0.0f));
    }

    public final void a() {
        k8c k8cVar = this.b;
        int i = (k8cVar.W && k8cVar.c0 == l8c.n) ? -1 : k8cVar.U;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.h.setColorFilter(new PorterDuffColorFilter(i, mode));
        this.n.setColorFilter(new PorterDuffColorFilter(this.b.n(), mode));
        double[] dArr = null;
        if (this.b.b == null) {
            d(false);
            this.e = null;
        } else {
            this.e = getResources().getDrawable(R.drawable.preview_dots).mutate();
            int m = this.b.m();
            this.H = m;
            this.M = m;
        }
        this.U = null;
        this.S = null;
        k8c k8cVar2 = this.b;
        if (k8cVar2.Q != 0) {
            if (k8cVar2.R != 0) {
                int m2 = this.b.m();
                k8c k8cVar3 = this.b;
                dv7 dv7Var = new dv7(false, m2, k8cVar3.Q, k8cVar3.R, k8cVar3.S);
                dv7Var.U = cn.M(6.0f);
                dv7Var.i();
                this.S = dv7Var;
                dArr = cn.d3(Color.red(this.b.m()), Color.green(this.b.m()), Color.blue(this.b.m()));
            } else {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{this.b.m(), this.b.Q});
                gradientDrawable.setCornerRadius(cn.M(6.0f));
                this.S = gradientDrawable;
                dArr = cn.d3(Color.red(this.b.m()), Color.green(this.b.m()), Color.blue(this.b.m()));
            }
        } else if (k8cVar2.T > 0 || k8cVar2.c != null) {
            float M = cn.M(76.0f);
            float M2 = cn.M(97.0f);
            k8c k8cVar4 = this.b;
            Bitmap h1 = cn.h1(M, M2, k8cVar4.c, k8cVar4.b, k8cVar4.T);
            if (h1 != null) {
                this.S = new BitmapDrawable(h1);
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(h1, tileMode, tileMode);
                this.U = bitmapShader;
                this.T.setShader(bitmapShader);
                int[] q = cn.q(this.S);
                dArr = cn.d3(Color.red(q[0]), Color.green(q[0]), Color.blue(q[0]));
            }
        } else if (k8cVar2.m() != 0) {
            dArr = cn.d3(Color.red(this.b.m()), Color.green(this.b.m()), Color.blue(this.b.m()));
        }
        if (dArr == null || dArr[1] > 0.10000000149011612d || dArr[2] < 0.9599999785423279d) {
            this.V = false;
        } else {
            this.V = true;
        }
        if (this.b.m() == 0 && this.b.X && this.S == null) {
            dv7 P = l8c.P(100, j38.d3);
            this.S = P;
            P.U = cn.M(6.0f);
            P.i();
        }
        invalidate();
    }

    public final int b(int i, int i2) {
        float f = this.Q;
        if (f == 1.0f) {
            return i2;
        }
        return ((Integer) this.R.evaluate(f, Integer.valueOf(i), Integer.valueOf(i2))).intValue();
    }

    public final boolean c() {
        int d;
        int intValue;
        String[] split;
        HashMap hashMap = this.e0.l3;
        k8c k8cVar = this.b;
        if (k8cVar == null || k8cVar.b == null) {
            return false;
        }
        boolean z = true;
        try {
            FileInputStream fileInputStream = new FileInputStream(new File(this.b.b));
            int i = 0;
            boolean z2 = false;
            while (true) {
                try {
                    int read = fileInputStream.read(f.t3);
                    if (read == -1) {
                        break;
                    }
                    int i2 = i;
                    int i3 = 0;
                    int i4 = 0;
                    while (true) {
                        if (i3 >= read) {
                            break;
                        }
                        byte[] bArr = f.t3;
                        if (bArr[i3] == 10) {
                            int i5 = i3 - i4;
                            int i6 = i5 + 1;
                            String str = new String(bArr, i4, i5, "UTF-8");
                            if (str.startsWith("WLS=")) {
                                String substring = str.substring(4);
                                Uri parse = Uri.parse(substring);
                                this.b.e = parse.getQueryParameter("slug");
                                this.b.c = ejd.d(substring).getAbsolutePath();
                                String queryParameter = parse.getQueryParameter("mode");
                                if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                                    int i7 = 0;
                                    while (true) {
                                        if (i7 >= split.length) {
                                            break;
                                        }
                                        if ("blur".equals(split[i7])) {
                                            this.b.h = z;
                                            break;
                                        }
                                        i7++;
                                    }
                                }
                                if (!TextUtils.isEmpty(parse.getQueryParameter("pattern"))) {
                                    try {
                                        String queryParameter2 = parse.getQueryParameter("bg_color");
                                        if (!TextUtils.isEmpty(queryParameter2)) {
                                            this.b.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                            if (queryParameter2.length() >= 13 && cn.U1(queryParameter2.charAt(6))) {
                                                this.b.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                            }
                                            if (queryParameter2.length() >= 20 && cn.U1(queryParameter2.charAt(13))) {
                                                this.b.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                            }
                                            if (queryParameter2.length() == 27 && cn.U1(queryParameter2.charAt(20))) {
                                                this.b.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                            }
                                        }
                                    } catch (Exception unused) {
                                    }
                                    try {
                                        String queryParameter3 = parse.getQueryParameter("rotation");
                                        if (!TextUtils.isEmpty(queryParameter3)) {
                                            this.b.y = Utilities.z(queryParameter3).intValue();
                                        }
                                    } catch (Exception unused2) {
                                    }
                                    String queryParameter4 = parse.getQueryParameter("intensity");
                                    if (!TextUtils.isEmpty(queryParameter4)) {
                                        this.b.H = Utilities.z(queryParameter4).intValue();
                                    }
                                    k8c k8cVar2 = this.b;
                                    if (k8cVar2.H == 0) {
                                        k8cVar2.H = 50;
                                    }
                                }
                            } else {
                                if (str.startsWith("WPS")) {
                                    this.b.T = i6 + i2;
                                    z2 = true;
                                    break;
                                }
                                int indexOf = str.indexOf(61);
                                if (indexOf != -1 && ((d = tpf.d(str.substring(0, indexOf))) == l8c.la || d == l8c.lb || d == l8c.ye || d == l8c.ze || d == l8c.Ae || d == l8c.Be)) {
                                    String substring2 = str.substring(indexOf + 1);
                                    if (substring2.length() <= 0 || substring2.charAt(0) != '#') {
                                        intValue = Utilities.z(substring2).intValue();
                                    } else {
                                        try {
                                            intValue = Color.parseColor(substring2);
                                        } catch (Exception unused3) {
                                            intValue = Utilities.z(substring2).intValue();
                                        }
                                    }
                                    if (d == l8c.la) {
                                        this.b.U = intValue;
                                    } else if (d == l8c.lb) {
                                        this.b.V = intValue;
                                    } else if (d == l8c.ye) {
                                        this.b.P = intValue;
                                    } else if (d == l8c.ze) {
                                        this.b.Q = intValue;
                                    } else if (d == l8c.Ae) {
                                        this.b.R = intValue;
                                    } else if (d == l8c.Be) {
                                        this.b.S = intValue;
                                    }
                                }
                            }
                            i4 += i6;
                            i2 += i6;
                        }
                        i3++;
                        z = true;
                    }
                    if (z2 || i == i2) {
                        break;
                    }
                    fileInputStream.getChannel().position(i2);
                    i = i2;
                    z = true;
                } finally {
                }
            }
            fileInputStream.close();
        } catch (Throwable th) {
            tk4.g(th, true);
        }
        k8c k8cVar3 = this.b;
        if (k8cVar3.c == null || k8cVar3.f || new File(this.b.c).exists()) {
            this.b.X = true;
            return true;
        }
        if (hashMap.containsKey(this.b)) {
            return false;
        }
        k8c k8cVar4 = this.b;
        hashMap.put(k8cVar4, k8cVar4.e);
        TLMethod_account_getWallPaper tLMethod_account_getWallPaper = new TLMethod_account_getWallPaper();
        TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
        k8c k8cVar5 = this.b;
        tL_inputWallPaperSlug.slug = k8cVar5.e;
        tLMethod_account_getWallPaper.wallpaper = tL_inputWallPaperSlug;
        ConnectionsManager.getInstance(k8cVar5.I).sendRequest(tLMethod_account_getWallPaper, new RequestDelegate() { // from class: org.telegram.ui.Cells.c
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                int i8 = ThemesHorizontalListCell$InnerThemeView.f0;
                final ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = ThemesHorizontalListCell$InnerThemeView.this;
                cn.g3(new Runnable() { // from class: org.telegram.ui.Cells.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView2 = ThemesHorizontalListCell$InnerThemeView.this;
                        HashMap hashMap2 = themesHorizontalListCell$InnerThemeView2.e0.k3;
                        TLObject tLObject2 = tLObject;
                        if (!(tLObject2 instanceof TLRPC.TL_wallPaper)) {
                            themesHorizontalListCell$InnerThemeView2.b.f = true;
                            return;
                        }
                        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject2;
                        String t = ok4.t(null, wallPaper.document);
                        if (hashMap2.containsKey(t)) {
                            return;
                        }
                        hashMap2.put(t, themesHorizontalListCell$InnerThemeView2.b);
                        ok4.I(themesHorizontalListCell$InnerThemeView2.b.I).a0(wallPaper.document, wallPaper, 1, 1);
                    }
                });
            }
        });
        return false;
    }

    public final void d(boolean z) {
        int i;
        int i2;
        this.K = this.x;
        this.L = this.y;
        this.M = this.H;
        this.N = this.I;
        int i3 = 0;
        j8c i4 = this.b.i(false);
        if (i4 != null) {
            i3 = i4.c;
            i2 = i4.e;
            if (i2 == 0) {
                i2 = i3;
            }
            i = (int) i4.j;
            if (i == 0) {
                i = i3;
            }
        } else {
            i = 0;
            i2 = 0;
        }
        k8c k8cVar = this.b;
        this.x = l8c.y(k8cVar, i3, (k8cVar.W && k8cVar.c0 == l8c.n) ? -1 : k8cVar.U);
        k8c k8cVar2 = this.b;
        this.y = l8c.y(k8cVar2, i2, k8cVar2.n());
        k8c k8cVar3 = this.b;
        this.H = l8c.y(k8cVar3, i, k8cVar3.m());
        this.I = this.y;
        this.J = this.b.c0;
        ObjectAnimator objectAnimator = this.P;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        if (!z) {
            setAccentState(1.0f);
            return;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "accentState", 0.0f, 1.0f);
        this.P = ofFloat;
        ofFloat.setDuration(200L);
        this.P.start();
    }

    public float getAccentState() {
        return this.Q;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        TLRPC.TL_theme tL_theme;
        super.onAttachedToWindow();
        f fVar = this.e0;
        this.a.a(this.b == (fVar.q3 == 1 ? l8c.J : l8c.B0()), false);
        k8c k8cVar = this.b;
        if (k8cVar == null || (tL_theme = k8cVar.J) == null || k8cVar.Y) {
            return;
        }
        if (fVar.k3.containsKey(ok4.t(null, tL_theme.document)) || fVar.l3.containsKey(this.b)) {
            return;
        }
        this.b.Y = true;
        this.w = 0.0f;
        c();
        a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x02df, code lost:
    
        if (r2.Y != false) goto L70;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        if (this.J != this.b.c0) {
            d(true);
        }
        int M = this.s ? cn.M(22.0f) : 0;
        int M2 = cn.M(11.0f);
        float f3 = M;
        float f4 = M2;
        float M3 = cn.M(76.0f) + M;
        float M4 = cn.M(97.0f) + M2;
        RectF rectF = this.c;
        rectF.set(f3, f4, M3, M4);
        String l = this.b.l();
        if (l.toLowerCase().endsWith(".attheme")) {
            l = l.substring(0, l.lastIndexOf(46));
        }
        float measuredWidth = (getMeasuredWidth() - cn.M(this.s ? 10.0f : 15.0f)) - (this.r ? cn.M(7.0f) : 0);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        TextPaint textPaint = this.f;
        String charSequence = TextUtils.ellipsize(l, textPaint, measuredWidth, truncateAt).toString();
        int ceil = (int) Math.ceil(textPaint.measureText(charSequence));
        textPaint.setColor(l8c.v0(null, l8c.A6, false));
        canvas.drawText(charSequence, ((cn.M(76.0f) - ceil) / 2) + M, cn.M(131.0f), textPaint);
        k8c k8cVar = this.b;
        TLRPC.TL_theme tL_theme = k8cVar.J;
        Paint paint = this.d;
        RadioButton radioButton = this.a;
        if (tL_theme == null || (tL_theme.document != null && k8cVar.Y)) {
            paint.setColor(b(this.M, this.H));
            boolean z = this.O;
            Drawable drawable = this.n;
            Drawable drawable2 = this.h;
            if (z) {
                f = 6.0f;
                f2 = 1.0f;
                int b = b(this.K, this.x);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                drawable2.setColorFilter(new PorterDuffColorFilter(b, mode));
                drawable.setColorFilter(new PorterDuffColorFilter(b(this.L, this.y), mode));
                this.O = false;
            } else {
                f = 6.0f;
                f2 = 1.0f;
            }
            Drawable drawable3 = this.S;
            if (drawable3 == null) {
                canvas.drawRoundRect(rectF, cn.M(f), cn.M(f), paint);
            } else if (this.U != null) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable3;
                float width = bitmapDrawable.getBitmap().getWidth();
                float height = bitmapDrawable.getBitmap().getHeight();
                float width2 = width / rectF.width();
                float height2 = height / rectF.height();
                Matrix matrix = this.W;
                matrix.reset();
                float min = f2 / Math.min(width2, height2);
                float f5 = width / height2;
                if (f5 > rectF.width()) {
                    matrix.setTranslate(f3 - ((f5 - rectF.width()) / 2.0f), f4);
                } else {
                    matrix.setTranslate(f3, f4 - (((height / width2) - rectF.height()) / 2.0f));
                }
                matrix.preScale(min, min);
                this.U.setLocalMatrix(matrix);
                canvas.drawRoundRect(rectF, cn.M(f), cn.M(f), this.T);
            } else {
                drawable3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.S.draw(canvas);
            }
            radioButton.b(1728053247, -1);
            k8c k8cVar2 = this.b;
            if (k8cVar2.b0 != 0) {
                if ("Day".equals(k8cVar2.a) || "Arctic Blue".equals(this.b.a)) {
                    radioButton.b(-5000269, b(this.N, this.I));
                    l8c.V1.setColor(733001146);
                    canvas.drawRoundRect(rectF, cn.M(f), cn.M(f), l8c.V1);
                }
            } else if (this.V) {
                radioButton.b(-5000269, k8cVar2.n());
                l8c.V1.setColor(733001146);
                canvas.drawRoundRect(rectF, cn.M(f), cn.M(f), l8c.V1);
            }
            drawable2.setBounds(cn.M(f) + M, cn.M(22.0f), cn.M(49.0f) + M, cn.M(36.0f));
            drawable2.draw(canvas);
            drawable.setBounds(cn.M(27.0f) + M, cn.M(41.0f), cn.M(70.0f) + M, cn.M(55.0f));
            drawable.draw(canvas);
            if (this.e != null && this.e0.q3 == 0) {
                int M5 = ((int) rectF.right) - cn.M(16.0f);
                int M6 = cn.M(f) + ((int) rectF.top);
                Drawable drawable4 = this.e;
                drawable4.setBounds(M5, M6, drawable4.getIntrinsicWidth() + M5, this.e.getIntrinsicHeight() + M6);
                this.e.draw(canvas);
            }
        } else {
            f = 6.0f;
            f2 = 1.0f;
        }
        k8c k8cVar3 = this.b;
        TLRPC.TL_theme tL_theme2 = k8cVar3.J;
        if (tL_theme2 != null) {
            if (tL_theme2.document == null) {
                radioButton.setAlpha(0.0f);
                l8c.V1.setColor(733001146);
                canvas.drawRoundRect(rectF, cn.M(f), cn.M(f), l8c.V1);
                if (this.a0 != null) {
                    int v0 = l8c.v0(null, l8c.y6, false);
                    if (this.b0 != v0) {
                        Drawable drawable5 = this.a0;
                        this.b0 = v0;
                        l8c.B1(v0, drawable5);
                    }
                    int centerX = (int) (rectF.centerX() - (this.a0.getIntrinsicWidth() / 2));
                    int centerY = (int) (rectF.centerY() - (this.a0.getIntrinsicHeight() / 2));
                    Drawable drawable6 = this.a0;
                    drawable6.setBounds(centerX, centerY, drawable6.getIntrinsicWidth() + centerX, this.a0.getIntrinsicHeight() + centerY);
                    this.a0.draw(canvas);
                    return;
                }
                return;
            }
        }
        if (this.w <= 0.0f) {
            if (radioButton.getAlpha() != f2) {
                radioButton.setAlpha(f2);
                return;
            }
            return;
        }
        radioButton.setAlpha(f2 - this.w);
        paint.setColor(l8c.v0(null, l8c.U6, false));
        paint.setAlpha((int) (this.w * 255.0f));
        canvas.drawRoundRect(rectF, cn.M(f), cn.M(f), paint);
        if (this.a0 != null) {
            int v02 = l8c.v0(null, l8c.y6, false);
            if (this.b0 != v02) {
                Drawable drawable7 = this.a0;
                this.b0 = v02;
                l8c.B1(v02, drawable7);
            }
            int centerX2 = (int) (rectF.centerX() - (this.a0.getIntrinsicWidth() / 2));
            int centerY2 = (int) (rectF.centerY() - (this.a0.getIntrinsicHeight() / 2));
            this.a0.setAlpha((int) (this.w * 255.0f));
            Drawable drawable8 = this.a0;
            drawable8.setBounds(centerX2, centerY2, drawable8.getIntrinsicWidth() + centerX2, this.a0.getIntrinsicHeight() + centerY2);
            this.a0.draw(canvas);
        }
        if (this.b.Y) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long min2 = Math.min(17L, elapsedRealtime - this.c0);
            this.c0 = elapsedRealtime;
            float f6 = this.w - (min2 / 180.0f);
            this.w = f6;
            if (f6 < 0.0f) {
                this.w = 0.0f;
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String l = this.b.l();
        if (l.toLowerCase().endsWith(".attheme")) {
            l = l.substring(0, l.lastIndexOf(46));
        }
        accessibilityNodeInfo.setText(l);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        accessibilityNodeInfo.setChecked(this.a.f);
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, xo6.M0(2131754834, null)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M((this.r ? 22 : 15) + 76 + (this.s ? 22 : 0)), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(148.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        k8c k8cVar;
        if (this.e != null && (k8cVar = this.b) != null && (k8cVar.J == null || k8cVar.Y)) {
            f fVar = this.e0;
            if (fVar.q3 == 0) {
                int action = motionEvent.getAction();
                if (action == 0 || action == 1) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    RectF rectF = this.c;
                    if (x > rectF.centerX() && y < rectF.centerY() - cn.M(10.0f)) {
                        if (action == 0) {
                            this.d0 = true;
                        } else {
                            try {
                                performHapticFeedback(3);
                            } catch (Exception unused) {
                            }
                            fVar.K1(this.b);
                        }
                    }
                    if (action == 1) {
                        this.d0 = false;
                    }
                }
                return this.d0;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAccentState(float f) {
        this.Q = f;
        this.O = true;
        invalidate();
    }
}
