// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class cwb extends FrameLayout implements jr7, vsb {
    public ValueAnimator E;
    public TextPaint F;
    public StaticLayout G;
    public qf2 H;
    public final ne0 I;
    public final int J;
    public ubb K;
    public final byte L;
    public int M;
    public float N;
    public h92 O;
    public boolean P;
    public final ImageReceiver Q;
    public bc0 R;
    public final z67 S;
    public final z67 T;
    public TLRPC.WallPaper U;
    public long V;
    public int W;
    public final float a;
    public boolean a0;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public bwb f;
    public bwb h;
    public float n;
    public final Paint r;
    public final Paint s;
    public final RectF w;
    private final Path x;
    public final ysb y;

    /* JADX WARN: Multi-variable type inference failed */
    public cwb(int i, int i2, ysb ysbVar, Context context) {
        super(context);
        this.a = gl.M(8.0f);
        this.b = gl.M(6.0f);
        this.c = gl.M(4.0f);
        this.d = gl.M(21.0f);
        this.e = gl.M(41.0f);
        this.f = new bwb(this);
        this.n = 1.0f;
        Paint paint = new Paint(1);
        this.r = paint;
        this.s = new Paint(1);
        this.w = new RectF();
        this.x = new Path();
        this.S = new z67(0, true, false, null);
        this.T = new z67(0, false, false, null);
        this.L = i2;
        this.J = i;
        this.y = ysbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.Q = imageReceiver;
        imageReceiver.q0(gl.M(8.0f));
        aub.h(ctb.i5, ysbVar, this);
        ne0 ne0Var = new ne0(context);
        this.I = ne0Var;
        ne0Var.getImageReceiver().B0 = true;
        ne0Var.getImageReceiver().v0 = false;
        ne0Var.getImageReceiver().M(0);
        if (i2 == 0 || i2 == 3 || i2 == 2) {
            addView(ne0Var, uxe.d(28, 28.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        } else {
            addView(ne0Var, uxe.d(36, 36.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        }
        paint.setStrokeWidth(gl.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(551805923);
    }

    public static Bitmap f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        float max = Math.max(gl.M(120.0f) / bitmap.getWidth(), gl.M(140.0f) / bitmap.getHeight());
        if (bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0 || Math.abs(max - 1.0f) < 0.0125f) {
            return bitmap;
        }
        int width = (int) (bitmap.getWidth() * max);
        int height = (int) (bitmap.getHeight() * max);
        return (height <= 0 || width <= 0) ? bitmap : Bitmap.createScaledBitmap(bitmap, width, height, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public StaticLayout getNoThemeStaticLayout() {
        StaticLayout staticLayout = this.G;
        if (staticLayout != null) {
            return staticLayout;
        }
        TextPaint textPaint = new TextPaint(nr7.M1);
        this.F = textPaint;
        textPaint.setColor(ctb.v0(ctb.Of, this.y));
        this.F.setTextSize(gl.M(d()));
        this.F.setTypeface(gl.o());
        int M = gl.M(52.0f);
        byte b = this.L;
        if (b == 3 || b == 4) {
            M = gl.M(77.0f);
        }
        String c = c();
        TextPaint textPaint2 = this.F;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        StaticLayout d = m5b.d(c, textPaint2, true, M, 3);
        this.G = d;
        return d;
    }

    public String c() {
        return ve6.M0(2131752174, null);
    }

    public int d() {
        return 14;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.l4) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        bwb bwbVar;
        bwb bwbVar2;
        if (this.H == null) {
            super.dispatchDraw(canvas);
            return;
        }
        if (this.O != null) {
            canvas.save();
            canvas.clipPath(this.x);
            this.O.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.O.draw(canvas);
            canvas.restore();
        }
        if (this.n != 1.0f && (bwbVar2 = this.h) != null) {
            bwbVar2.b(canvas, 1.0f);
        }
        float f = this.n;
        if (f != 0.0f) {
            this.f.b(canvas, f);
        }
        if (this.n != 1.0f && (bwbVar = this.h) != null) {
            bwbVar.a(canvas, 1.0f);
        }
        float f2 = this.n;
        if (f2 != 0.0f) {
            this.f.a(canvas, f2);
        }
        float f3 = this.n;
        if (f3 != 1.0f) {
            float f4 = f3 + 0.10666667f;
            this.n = f4;
            if (f4 >= 1.0f) {
                this.n = 1.0f;
            }
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        if (this.I.getImageReceiver().y() != null) {
            gl.r(this.K);
            this.I.setVisibility(0);
            if (!this.I.getImageReceiver().y().l0) {
                this.I.getImageReceiver().y().I(0, true, false);
                this.I.getImageReceiver().y().start();
            }
            this.I.animate().scaleX(2.0f).scaleY(2.0f).setDuration(300L).setInterpolator(gl.H).start();
            ubb ubbVar = new ubb(this, (byte) 27);
            this.K = ubbVar;
            gl.e3(ubbVar, 2500L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x018f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(qf2 qf2Var, long j, boolean z) {
        long j2;
        bwb bwbVar;
        qf2 qf2Var2;
        long h;
        TLRPC.TL_theme tL_theme;
        TLRPC.Document document;
        n04 n04Var;
        io5 io5Var;
        qf2 qf2Var3;
        Drawable tk7Var;
        qf2 qf2Var4;
        int i;
        int i2;
        int i3;
        int i4;
        tk7 tk7Var2;
        n04 n04Var2;
        h92 h92Var;
        h92 h92Var2;
        boolean z2 = this.H != qf2Var;
        int i5 = this.W;
        int i6 = qf2Var.c;
        boolean z3 = i5 != i6;
        this.W = i6;
        this.H = qf2Var;
        TLRPC.Document e = qf2Var.a.e();
        n04 n04Var3 = qf2Var.a;
        if (n04Var3.d instanceof TLRPC.TL_chatThemeUniqueGift) {
            Long l = (Long) dg2.e(n04Var3.g).r.get(((TLRPC.TL_chatThemeUniqueGift) n04Var3.d).gift.slug);
            if (l != null) {
                j2 = l.longValue();
                this.V = j2;
                if (j == j2) {
                    this.V = 0L;
                    j2 = 0;
                }
                String str = null;
                if (j2 == 0) {
                    if (this.R == null) {
                        this.R = new bc0((ysb) null);
                    }
                    TLObject b2 = fg7.s1(this.J).b2(this.V);
                    this.R.o(b2);
                    this.Q.U(b2, this.R, null);
                } else {
                    this.Q.f();
                }
                if (z2) {
                    ubb ubbVar = this.K;
                    if (ubbVar != null) {
                        gl.r(ubbVar);
                        this.K = null;
                    }
                    this.I.animate().cancel();
                    this.I.setScaleX(1.0f);
                    this.I.setScaleY(1.0f);
                }
                if (z2) {
                    Drawable f = e != null ? sq3.f(e, ctb.c7, 0.2f, null) : null;
                    if (f == null) {
                        zw3.k(qf2Var.a.e);
                        f = zw3.g(qf2Var.a.e);
                    }
                    this.I.n(jq5.b(e), "50_50", f, null);
                    qf2Var.a.getClass();
                    TLRPC.WallPaper wallPaper = this.U;
                    boolean z4 = this.P;
                    if (wallPaper != null) {
                        if (z4 && (h92Var2 = this.O) != null) {
                            h92Var2.g(this);
                        }
                        h92 h92Var3 = new h92(wallPaper, false, true);
                        this.O = h92Var3;
                        h92Var3.b = this;
                        tk7 tk7Var3 = h92Var3.f;
                        if (tk7Var3 != null) {
                            tk7Var3.p(this);
                        }
                        if (this.P) {
                            this.O.f(this);
                        }
                    } else {
                        if (z4 && (h92Var = this.O) != null) {
                            h92Var.g(this);
                        }
                        this.O = null;
                    }
                }
                this.I.setVisibility((qf2Var.a.l() || this.U == null) ? 0 : 8);
                if (!z2 || z3) {
                    if (z) {
                        this.n = 1.0f;
                    } else {
                        this.n = 0.0f;
                        this.h = this.f;
                        this.f = new bwb(this);
                        invalidate();
                    }
                    bwbVar = this.f;
                    qf2Var2 = this.H;
                    if (qf2Var2 != null && (n04Var = qf2Var2.a) != null) {
                        m04 m04Var = (m04) n04Var.f.get(qf2Var2.c);
                        int i7 = m04Var.h;
                        if (this.V != 0) {
                            i7 = m04Var.k;
                        }
                        Paint paint = bwbVar.c;
                        Paint paint2 = bwbVar.a;
                        Paint paint3 = bwbVar.b;
                        paint.setColor(i7);
                        paint3.setColor(m04Var.i);
                        int v0 = !this.H.a.l() ? ctb.v0(ctb.Fi, this.y) : m04Var.j;
                        int alpha = paint2.getAlpha();
                        paint2.setColor(v0);
                        paint2.setAlpha(alpha);
                        qf2 qf2Var5 = this.H;
                        io5Var = (io5) qf2Var5.a.f.get(qf2Var5.c);
                        if (io5Var != null) {
                            m04 m04Var2 = (m04) io5Var;
                            if (m04Var2.a() != 0) {
                                qf2 qf2Var6 = this.H;
                                int i8 = ((m04) qf2Var6.a.f.get(qf2Var6.c)).d;
                                ArrayList<Integer> arrayList = m04Var2.b(i8).message_colors;
                                if (arrayList.size() > 1) {
                                    int[] iArr = new int[arrayList.size()];
                                    for (int i9 = 0; i9 != arrayList.size(); i9++) {
                                        iArr[i9] = arrayList.get(i9).intValue() | (-16777216);
                                    }
                                    float M = this.c + gl.M(8.0f);
                                    paint3.setShader(new LinearGradient(0.0f, M, 0.0f, M + this.d, iArr, (float[]) null, Shader.TileMode.CLAMP));
                                } else {
                                    paint3.setShader(null);
                                }
                                paint3.setAlpha(nr7.d4);
                                qf2Var4 = this.H;
                                if (qf2Var4 != null) {
                                    if (i8 >= 0) {
                                        TLRPC.WallPaperSettings wallPaperSettings = m04Var2.b(i8).wallpaper.settings;
                                        int i10 = wallPaperSettings.background_color;
                                        int i11 = wallPaperSettings.second_background_color;
                                        int i12 = wallPaperSettings.third_background_color;
                                        i4 = wallPaperSettings.fourth_background_color;
                                        i = i10;
                                        i2 = i11;
                                        i3 = i12;
                                    } else {
                                        i = 0;
                                        i2 = 0;
                                        i3 = 0;
                                        i4 = 0;
                                    }
                                    if (i2 != 0) {
                                        tk7Var2 = new tk7(i, i2, i3, i4, true, false);
                                        this.M = tk7Var2.f();
                                    } else {
                                        tk7 tk7Var4 = new tk7(i, i, i, i, true, false);
                                        this.M = -16777216;
                                        tk7Var2 = tk7Var4;
                                    }
                                    qf2Var4 = this.H;
                                    qf2Var4.b = tk7Var2;
                                }
                                bwbVar.d = qf2Var4.b;
                                invalidate();
                            }
                        }
                        qf2 qf2Var7 = this.H;
                        m04 m04Var3 = (m04) qf2Var7.a.f.get(qf2Var7.c);
                        qf2Var3 = this.H;
                        if (qf2Var3 != null) {
                            qf2Var4 = qf2Var3;
                        } else {
                            int i13 = m04Var3.k;
                            int i14 = m04Var3.l;
                            int i15 = m04Var3.m;
                            int i16 = m04Var3.n;
                            if (m04Var3.a.i(false) != null) {
                                if (i14 != 0) {
                                    tk7 tk7Var5 = new tk7(i13, i14, i15, i16, true, false);
                                    this.M = tk7Var5.f();
                                    tk7Var = tk7Var5;
                                } else {
                                    Drawable tk7Var6 = new tk7(i13, i13, i13, i13, true, false);
                                    this.M = -16777216;
                                    tk7Var = tk7Var6;
                                }
                            } else if (i13 != 0) {
                                tk7Var = i14 != 0 ? new tk7(i13, i14, i15, i16, true, false) : new ColorDrawable(i13);
                            } else {
                                btb btbVar = m04Var3.a;
                                if (btbVar == null || (btbVar.Q <= 0 && btbVar.c == null)) {
                                    n04 n04Var4 = this.H.a;
                                    if (n04Var4 == null || !n04Var4.l()) {
                                        tk7Var = new tk7(-2368069, -9722489, -2762611, -7817084, true, false);
                                    }
                                    tk7Var = null;
                                } else {
                                    float M2 = gl.M(112.0f);
                                    float M3 = gl.M(134.0f);
                                    btb btbVar2 = m04Var3.a;
                                    Bitmap e1 = gl.e1(M2, M3, btbVar2.c, btbVar2.b, btbVar2.Q);
                                    if (e1 != null) {
                                        BitmapDrawable bitmapDrawable = new BitmapDrawable(e1);
                                        bitmapDrawable.setFilterBitmap(true);
                                        tk7Var = bitmapDrawable;
                                    }
                                    tk7Var = null;
                                }
                            }
                            qf2Var4 = this.H;
                            qf2Var4.b = tk7Var;
                        }
                        bwbVar.d = qf2Var4.b;
                        invalidate();
                    }
                    h = qf2Var.a.h(this.W);
                    n04 n04Var5 = qf2Var.a;
                    int i17 = this.W;
                    if (h == 0) {
                        TLRPC.WallPaper j3 = n04Var5.j(i17);
                        if (j3 != null) {
                            qf2Var.a.p(this.W, new ef(this, h, qf2Var, j3.settings.intensity));
                        }
                    } else {
                        SparseArray sparseArray = n04Var5.i(i17).b0;
                        atb atbVar = sparseArray != null ? (atb) sparseArray.get(((m04) qf2Var.a.f.get(this.W)).e) : null;
                        if (atbVar != null && (tL_theme = atbVar.r) != null && tL_theme.settings.size() > 0) {
                            TLRPC.WallPaper wallPaper2 = atbVar.r.settings.get(0).wallpaper;
                            if (wallPaper2 != null && (document = wallPaper2.document) != null) {
                                jq5 c = jq5.c(vd4.x(document.thumbs, nr7.E1, false, null, false), document);
                                ImageReceiver imageReceiver = new ImageReceiver(null);
                                imageReceiver.A1 = false;
                                imageReceiver.d0(c, "120_140", null, null, null, 1);
                                imageReceiver.h1 = new x88((Object) this, (Object) qf2Var, (Object) wallPaper2, (byte) 18);
                                iq5.z().I(imageReceiver, null);
                            }
                        } else if (atbVar != null && atbVar.r == null) {
                            int i18 = (int) (atbVar.p * 100.0f);
                            Drawable drawable = qf2Var.b;
                            if (drawable instanceof tk7) {
                                tk7 tk7Var7 = (tk7) drawable;
                                tk7Var7.r(i18, tk7Var7.u);
                            }
                            dg2.s.c(new q79((Object) this, (Object) qf2Var, i18, (byte) 25));
                        }
                    }
                }
                if (!z) {
                    this.I.animate().cancel();
                    this.I.setScaleX(1.0f);
                    this.I.setScaleY(1.0f);
                    gl.r(this.K);
                    if (this.I.getImageReceiver().y() != null) {
                        this.I.getImageReceiver().y().stop();
                        this.I.getImageReceiver().y().I(0, false, false);
                    }
                }
                n04Var2 = this.H.a;
                if (n04Var2 != null || n04Var2.l()) {
                    setContentDescription(ve6.M0(2131752174, null));
                }
                fub fubVar = this.H.a.c;
                if (fubVar != null && (str = fubVar.b) == null) {
                    str = fubVar.a;
                }
                setContentDescription(str);
                return;
            }
        }
        j2 = 0;
        this.V = j2;
        if (j == j2) {
        }
        String str2 = null;
        if (j2 == 0) {
        }
        if (z2) {
        }
        if (z2) {
        }
        this.I.setVisibility((qf2Var.a.l() || this.U == null) ? 0 : 8);
        if (!z2) {
        }
        if (z) {
        }
        bwbVar = this.f;
        qf2Var2 = this.H;
        if (qf2Var2 != null) {
            m04 m04Var4 = (m04) n04Var.f.get(qf2Var2.c);
            int i72 = m04Var4.h;
            if (this.V != 0) {
            }
            Paint paint4 = bwbVar.c;
            Paint paint22 = bwbVar.a;
            Paint paint32 = bwbVar.b;
            paint4.setColor(i72);
            paint32.setColor(m04Var4.i);
            if (!this.H.a.l()) {
            }
            int alpha2 = paint22.getAlpha();
            paint22.setColor(v0);
            paint22.setAlpha(alpha2);
            qf2 qf2Var52 = this.H;
            io5Var = (io5) qf2Var52.a.f.get(qf2Var52.c);
            if (io5Var != null) {
            }
            qf2 qf2Var72 = this.H;
            m04 m04Var32 = (m04) qf2Var72.a.f.get(qf2Var72.c);
            qf2Var3 = this.H;
            if (qf2Var3 != null) {
            }
            bwbVar.d = qf2Var4.b;
            invalidate();
        }
        h = qf2Var.a.h(this.W);
        n04 n04Var52 = qf2Var.a;
        int i172 = this.W;
        if (h == 0) {
        }
        if (!z) {
        }
        n04Var2 = this.H.a;
        if (n04Var2 != null) {
        }
        setContentDescription(ve6.M0(2131752174, null));
    }

    public final void h(boolean z, boolean z2) {
        if (!z2) {
            ValueAnimator valueAnimator = this.E;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.a0 = z;
            this.N = z ? 1.0f : 0.0f;
            invalidate();
            return;
        }
        if (this.a0 != z) {
            float f = this.N;
            ValueAnimator valueAnimator2 = this.E;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
            this.E = ofFloat;
            ofFloat.addUpdateListener(new mia(this, (byte) 29));
            this.E.addListener(new c6a((byte) 7, this, z));
            this.E.setDuration(250L);
            this.E.start();
        }
        this.a0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nr7.e().b(this, nr7.l4);
        this.P = true;
        h92 h92Var = this.O;
        if (h92Var != null) {
            h92Var.f(this);
        }
        this.Q.I();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.e().n(this, nr7.l4);
        this.P = false;
        h92 h92Var = this.O;
        if (h92Var != null) {
            h92Var.g(this);
        }
        this.Q.K();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setSelected(this.a0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.L;
        if (b == 1 || b == 4) {
            int size = View.MeasureSpec.getSize(i);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (size * 1.2f), TLObject.FLAG_30));
        } else {
            int M = gl.M(b == 0 ? 77.0f : 83.0f);
            int size2 = View.MeasureSpec.getSize(i2);
            if (size2 == 0) {
                size2 = (int) (M * 1.35f);
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        ne0 ne0Var = this.I;
        ne0Var.setPivotY(ne0Var.getMeasuredHeight());
        ne0Var.setPivotX(ne0Var.getMeasuredWidth() / 2.0f);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        float f = this.c;
        RectF rectF = this.w;
        rectF.set(f, f, i - f, i2 - f);
        this.x.reset();
        Path path = this.x;
        float f2 = this.b;
        path.addRoundRect(rectF, f2, f2, Path.Direction.CW);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        int i2 = ctb.i5;
        ysb ysbVar = this.y;
        this.s.setColor(ctb.v0(i2, ysbVar));
        TextPaint textPaint = this.F;
        if (textPaint != null) {
            textPaint.setColor(ctb.v0(ctb.Of, ysbVar));
        }
        invalidate();
    }

    public void setFallbackWallpaper(TLRPC.WallPaper wallPaper) {
        if (this.U != wallPaper) {
            this.U = wallPaper;
            qf2 qf2Var = this.H;
            if (qf2Var != null) {
                this.H = null;
                g(qf2Var, 0L, false);
            }
        }
    }

    @Override // vsb
    public final void updateColors() {
        ysb ysbVar = this.y;
        try {
            this.s.setColor(ctb.v0(ctb.i5, ysbVar));
            TextPaint textPaint = this.F;
            if (textPaint != null) {
                textPaint.setColor(ctb.v0(ctb.Of, ysbVar));
            }
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
