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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
    public i6c b;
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
        this.n = y40.e(context, R.drawable.minibubble_out);
        textPaint.setTextSize(cm.M(13.0f));
        RadioButton radioButton = new RadioButton(context);
        this.a = radioButton;
        radioButton.setSize(cm.M(20.0f));
        addView(radioButton, zdf.d(22, 22.0f, 51, 27.0f, 75.0f, 0.0f, 0.0f));
    }

    public final void a() {
        i6c i6cVar = this.b;
        int i = (i6cVar.W && i6cVar.c0 == j6c.n) ? -1 : i6cVar.U;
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
        i6c i6cVar2 = this.b;
        if (i6cVar2.Q != 0) {
            if (i6cVar2.R != 0) {
                int m2 = this.b.m();
                i6c i6cVar3 = this.b;
                rt7 rt7Var = new rt7(false, m2, i6cVar3.Q, i6cVar3.R, i6cVar3.S);
                rt7Var.U = cm.M(6.0f);
                rt7Var.i();
                this.S = rt7Var;
                dArr = cm.c3(Color.red(this.b.m()), Color.green(this.b.m()), Color.blue(this.b.m()));
            } else {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{this.b.m(), this.b.Q});
                gradientDrawable.setCornerRadius(cm.M(6.0f));
                this.S = gradientDrawable;
                dArr = cm.c3(Color.red(this.b.m()), Color.green(this.b.m()), Color.blue(this.b.m()));
            }
        } else if (i6cVar2.T > 0 || i6cVar2.c != null) {
            float M = cm.M(76.0f);
            float M2 = cm.M(97.0f);
            i6c i6cVar4 = this.b;
            Bitmap g1 = cm.g1(M, M2, i6cVar4.c, i6cVar4.b, i6cVar4.T);
            if (g1 != null) {
                this.S = new BitmapDrawable(g1);
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(g1, tileMode, tileMode);
                this.U = bitmapShader;
                this.T.setShader(bitmapShader);
                int[] q = cm.q(this.S);
                dArr = cm.c3(Color.red(q[0]), Color.green(q[0]), Color.blue(q[0]));
            }
        } else if (i6cVar2.m() != 0) {
            dArr = cm.c3(Color.red(this.b.m()), Color.green(this.b.m()), Color.blue(this.b.m()));
        }
        if (dArr == null || dArr[1] > 0.10000000149011612d || dArr[2] < 0.9599999785423279d) {
            this.V = false;
        } else {
            this.V = true;
        }
        if (this.b.m() == 0 && this.b.X && this.S == null) {
            rt7 O = j6c.O(100, v18.d3);
            this.S = O;
            O.U = cm.M(6.0f);
            O.i();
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
        HashMap hashMap = this.e0.m3;
        i6c i6cVar = this.b;
        if (i6cVar == null || i6cVar.b == null) {
            return false;
        }
        boolean z = true;
        try {
            FileInputStream fileInputStream = new FileInputStream(new File(this.b.b));
            int i = 0;
            boolean z2 = false;
            while (true) {
                try {
                    int read = fileInputStream.read(f.u3);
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
                        byte[] bArr = f.u3;
                        if (bArr[i3] == 10) {
                            int i5 = i3 - i4;
                            int i6 = i5 + 1;
                            String str = new String(bArr, i4, i5, "UTF-8");
                            if (str.startsWith("WLS=")) {
                                String substring = str.substring(4);
                                Uri parse = Uri.parse(substring);
                                this.b.e = parse.getQueryParameter("slug");
                                this.b.c = pgd.d(substring).getAbsolutePath();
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
                                            if (queryParameter2.length() >= 13 && cm.T1(queryParameter2.charAt(6))) {
                                                this.b.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                            }
                                            if (queryParameter2.length() >= 20 && cm.T1(queryParameter2.charAt(13))) {
                                                this.b.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                            }
                                            if (queryParameter2.length() == 27 && cm.T1(queryParameter2.charAt(20))) {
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
                                    i6c i6cVar2 = this.b;
                                    if (i6cVar2.H == 0) {
                                        i6cVar2.H = 50;
                                    }
                                }
                            } else {
                                if (str.startsWith("WPS")) {
                                    this.b.T = i6 + i2;
                                    z2 = true;
                                    break;
                                }
                                int indexOf = str.indexOf(61);
                                if (indexOf != -1 && ((d = gnf.d(str.substring(0, indexOf))) == j6c.la || d == j6c.lb || d == j6c.ye || d == j6c.ze || d == j6c.Ae || d == j6c.Be)) {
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
                                    if (d == j6c.la) {
                                        this.b.U = intValue;
                                    } else if (d == j6c.lb) {
                                        this.b.V = intValue;
                                    } else if (d == j6c.ye) {
                                        this.b.P = intValue;
                                    } else if (d == j6c.ze) {
                                        this.b.Q = intValue;
                                    } else if (d == j6c.Ae) {
                                        this.b.R = intValue;
                                    } else if (d == j6c.Be) {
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
            pj4.g(th, true);
        }
        i6c i6cVar3 = this.b;
        if (i6cVar3.c == null || i6cVar3.f || new File(this.b.c).exists()) {
            this.b.X = true;
            return true;
        }
        if (hashMap.containsKey(this.b)) {
            return false;
        }
        i6c i6cVar4 = this.b;
        hashMap.put(i6cVar4, i6cVar4.e);
        TL_account.getWallPaper getwallpaper = new TL_account.getWallPaper();
        TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
        i6c i6cVar5 = this.b;
        tL_inputWallPaperSlug.slug = i6cVar5.e;
        getwallpaper.wallpaper = tL_inputWallPaperSlug;
        ConnectionsManager.getInstance(i6cVar5.I).sendRequest(getwallpaper, new RequestDelegate() { // from class: org.telegram.ui.Cells.c
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                int i8 = ThemesHorizontalListCell$InnerThemeView.f0;
                final ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView = ThemesHorizontalListCell$InnerThemeView.this;
                cm.f3(new Runnable() { // from class: org.telegram.ui.Cells.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        ThemesHorizontalListCell$InnerThemeView themesHorizontalListCell$InnerThemeView2 = ThemesHorizontalListCell$InnerThemeView.this;
                        HashMap hashMap2 = themesHorizontalListCell$InnerThemeView2.e0.l3;
                        TLObject tLObject2 = tLObject;
                        if (!(tLObject2 instanceof TLRPC.TL_wallPaper)) {
                            themesHorizontalListCell$InnerThemeView2.b.f = true;
                            return;
                        }
                        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject2;
                        String s = kj4.s(null, wallPaper.document);
                        if (hashMap2.containsKey(s)) {
                            return;
                        }
                        hashMap2.put(s, themesHorizontalListCell$InnerThemeView2.b);
                        kj4.H(themesHorizontalListCell$InnerThemeView2.b.I).Z(wallPaper.document, wallPaper, 1, 1);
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
        h6c i4 = this.b.i(false);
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
        i6c i6cVar = this.b;
        this.x = j6c.y(i6cVar, i3, (i6cVar.W && i6cVar.c0 == j6c.n) ? -1 : i6cVar.U);
        i6c i6cVar2 = this.b;
        this.y = j6c.y(i6cVar2, i2, i6cVar2.n());
        i6c i6cVar3 = this.b;
        this.H = j6c.y(i6cVar3, i, i6cVar3.m());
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
        this.a.a(this.b == (fVar.r3 == 1 ? j6c.J : j6c.A0()), false);
        i6c i6cVar = this.b;
        if (i6cVar == null || (tL_theme = i6cVar.J) == null || i6cVar.Y) {
            return;
        }
        if (fVar.l3.containsKey(kj4.s(null, tL_theme.document)) || fVar.m3.containsKey(this.b)) {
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
        int M = this.s ? cm.M(22.0f) : 0;
        int M2 = cm.M(11.0f);
        float f3 = M;
        float f4 = M2;
        float M3 = cm.M(76.0f) + M;
        float M4 = cm.M(97.0f) + M2;
        RectF rectF = this.c;
        rectF.set(f3, f4, M3, M4);
        String l = this.b.l();
        if (l.toLowerCase().endsWith(".attheme")) {
            l = l.substring(0, l.lastIndexOf(46));
        }
        float measuredWidth = (getMeasuredWidth() - cm.M(this.s ? 10.0f : 15.0f)) - (this.r ? cm.M(7.0f) : 0);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        TextPaint textPaint = this.f;
        String charSequence = TextUtils.ellipsize(l, textPaint, measuredWidth, truncateAt).toString();
        int ceil = (int) Math.ceil(textPaint.measureText(charSequence));
        textPaint.setColor(j6c.v0(null, j6c.A6, false));
        canvas.drawText(charSequence, ((cm.M(76.0f) - ceil) / 2) + M, cm.M(131.0f), textPaint);
        i6c i6cVar = this.b;
        TLRPC.TL_theme tL_theme = i6cVar.J;
        Paint paint = this.d;
        RadioButton radioButton = this.a;
        if (tL_theme == null || (tL_theme.document != null && i6cVar.Y)) {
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
                canvas.drawRoundRect(rectF, cm.M(f), cm.M(f), paint);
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
                canvas.drawRoundRect(rectF, cm.M(f), cm.M(f), this.T);
            } else {
                drawable3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.S.draw(canvas);
            }
            radioButton.b(1728053247, -1);
            i6c i6cVar2 = this.b;
            if (i6cVar2.b0 != 0) {
                if ("Day".equals(i6cVar2.a) || "Arctic Blue".equals(this.b.a)) {
                    radioButton.b(-5000269, b(this.N, this.I));
                    j6c.V1.setColor(733001146);
                    canvas.drawRoundRect(rectF, cm.M(f), cm.M(f), j6c.V1);
                }
            } else if (this.V) {
                radioButton.b(-5000269, i6cVar2.n());
                j6c.V1.setColor(733001146);
                canvas.drawRoundRect(rectF, cm.M(f), cm.M(f), j6c.V1);
            }
            drawable2.setBounds(cm.M(f) + M, cm.M(22.0f), cm.M(49.0f) + M, cm.M(36.0f));
            drawable2.draw(canvas);
            drawable.setBounds(cm.M(27.0f) + M, cm.M(41.0f), cm.M(70.0f) + M, cm.M(55.0f));
            drawable.draw(canvas);
            if (this.e != null && this.e0.r3 == 0) {
                int M5 = ((int) rectF.right) - cm.M(16.0f);
                int M6 = cm.M(f) + ((int) rectF.top);
                Drawable drawable4 = this.e;
                drawable4.setBounds(M5, M6, drawable4.getIntrinsicWidth() + M5, this.e.getIntrinsicHeight() + M6);
                this.e.draw(canvas);
            }
        } else {
            f = 6.0f;
            f2 = 1.0f;
        }
        i6c i6cVar3 = this.b;
        TLRPC.TL_theme tL_theme2 = i6cVar3.J;
        if (tL_theme2 != null) {
            if (tL_theme2.document == null) {
                radioButton.setAlpha(0.0f);
                j6c.V1.setColor(733001146);
                canvas.drawRoundRect(rectF, cm.M(f), cm.M(f), j6c.V1);
                if (this.a0 != null) {
                    int v0 = j6c.v0(null, j6c.y6, false);
                    if (this.b0 != v0) {
                        Drawable drawable5 = this.a0;
                        this.b0 = v0;
                        j6c.A1(v0, drawable5);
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
        paint.setColor(j6c.v0(null, j6c.U6, false));
        paint.setAlpha((int) (this.w * 255.0f));
        canvas.drawRoundRect(rectF, cm.M(f), cm.M(f), paint);
        if (this.a0 != null) {
            int v02 = j6c.v0(null, j6c.y6, false);
            if (this.b0 != v02) {
                Drawable drawable7 = this.a0;
                this.b0 = v02;
                j6c.A1(v02, drawable7);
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
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, on6.M0(2131754834, null)));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cm.M((this.r ? 22 : 15) + 76 + (this.s ? 22 : 0)), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(148.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        i6c i6cVar;
        if (this.e != null && (i6cVar = this.b) != null && (i6cVar.J == null || i6cVar.Y)) {
            f fVar = this.e0;
            if (fVar.r3 == 0) {
                int action = motionEvent.getAction();
                if (action == 0 || action == 1) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    RectF rectF = this.c;
                    if (x > rectF.centerX() && y < rectF.centerY() - cm.M(10.0f)) {
                        if (action == 0) {
                            this.d0 = true;
                        } else {
                            try {
                                performHapticFeedback(3);
                            } catch (Exception unused) {
                            }
                            fVar.J1(this.b);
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
