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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public class ewb extends FrameLayout implements kr7, xsb {
    public ValueAnimator E;
    public TextPaint F;
    public StaticLayout G;
    public qf2 H;
    public final ne0 I;
    public final int J;
    public pbb K;
    public final byte L;
    public int M;
    public float N;
    public h92 O;
    public boolean P;
    public final ImageReceiver Q;
    public bc0 R;
    public final y67 S;
    public final y67 T;
    public TLRPC.WallPaper U;
    public long V;
    public int W;
    public final float a;
    public boolean a0;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public dwb f;
    public dwb h;
    public float n;
    public final Paint r;
    public final Paint s;
    public final RectF w;
    private final Path x;
    public final atb y;

    /* JADX WARN: Multi-variable type inference failed */
    public ewb(int i, int i2, atb atbVar, Context context) {
        super(context);
        this.a = gl.M(8.0f);
        this.b = gl.M(6.0f);
        this.c = gl.M(4.0f);
        this.d = gl.M(21.0f);
        this.e = gl.M(41.0f);
        this.f = new dwb(this);
        this.n = 1.0f;
        Paint paint = new Paint(1);
        this.r = paint;
        this.s = new Paint(1);
        this.w = new RectF();
        this.x = new Path();
        this.S = new y67(0, true, false, null);
        this.T = new y67(0, false, false, null);
        this.L = i2;
        this.J = i;
        this.y = atbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.Q = imageReceiver;
        imageReceiver.q0(gl.M(8.0f));
        cub.h(etb.i5, atbVar, this);
        ne0 ne0Var = new ne0(context);
        this.I = ne0Var;
        ne0Var.getImageReceiver().B0 = true;
        ne0Var.getImageReceiver().v0 = false;
        ne0Var.getImageReceiver().M(0);
        if (i2 == 0 || i2 == 3 || i2 == 2) {
            addView(ne0Var, vxe.d(28, 28.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        } else {
            addView(ne0Var, vxe.d(36, 36.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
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
        TextPaint textPaint = new TextPaint(or7.M1);
        this.F = textPaint;
        textPaint.setColor(etb.v0(etb.Of, this.y));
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
        StaticLayout d = n5b.d(c, textPaint2, true, M, 3);
        this.G = d;
        return d;
    }

    public String c() {
        return ue6.M0(2131752174, null);
    }

    public int d() {
        return 14;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.l4) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        dwb dwbVar;
        dwb dwbVar2;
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
        if (this.n != 1.0f && (dwbVar2 = this.h) != null) {
            dwbVar2.b(canvas, 1.0f);
        }
        float f = this.n;
        if (f != 0.0f) {
            this.f.b(canvas, f);
        }
        if (this.n != 1.0f && (dwbVar = this.h) != null) {
            dwbVar.a(canvas, 1.0f);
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
            pbb pbbVar = new pbb(this, (byte) 29);
            this.K = pbbVar;
            gl.e3(pbbVar, 2500L);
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
        dwb dwbVar;
        qf2 qf2Var2;
        long h;
        TLRPC.TL_theme tL_theme;
        TLRPC.Document document;
        m04 m04Var;
        ho5 ho5Var;
        qf2 qf2Var3;
        Drawable tk7Var;
        qf2 qf2Var4;
        int i;
        int i2;
        int i3;
        int i4;
        tk7 tk7Var2;
        m04 m04Var2;
        h92 h92Var;
        h92 h92Var2;
        boolean z2 = this.H != qf2Var;
        int i5 = this.W;
        int i6 = qf2Var.c;
        boolean z3 = i5 != i6;
        this.W = i6;
        this.H = qf2Var;
        TLRPC.Document e = qf2Var.a.e();
        m04 m04Var3 = qf2Var.a;
        if (m04Var3.d instanceof TLRPC.TL_chatThemeUniqueGift) {
            Long l = (Long) dg2.e(m04Var3.g).r.get(((TLRPC.TL_chatThemeUniqueGift) m04Var3.d).gift.slug);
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
                        this.R = new bc0((atb) null);
                    }
                    TLObject b2 = fg7.s1(this.J).b2(this.V);
                    this.R.o(b2);
                    this.Q.U(b2, this.R, null);
                } else {
                    this.Q.f();
                }
                if (z2) {
                    pbb pbbVar = this.K;
                    if (pbbVar != null) {
                        gl.r(pbbVar);
                        this.K = null;
                    }
                    this.I.animate().cancel();
                    this.I.setScaleX(1.0f);
                    this.I.setScaleY(1.0f);
                }
                if (z2) {
                    Drawable f = e != null ? rq3.f(e, etb.c7, 0.2f, null) : null;
                    if (f == null) {
                        yw3.k(qf2Var.a.e);
                        f = yw3.g(qf2Var.a.e);
                    }
                    this.I.n(iq5.b(e), "50_50", f, null);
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
                        this.f = new dwb(this);
                        invalidate();
                    }
                    dwbVar = this.f;
                    qf2Var2 = this.H;
                    if (qf2Var2 != null && (m04Var = qf2Var2.a) != null) {
                        l04 l04Var = (l04) m04Var.f.get(qf2Var2.c);
                        int i7 = l04Var.h;
                        if (this.V != 0) {
                            i7 = l04Var.k;
                        }
                        Paint paint = dwbVar.c;
                        Paint paint2 = dwbVar.a;
                        Paint paint3 = dwbVar.b;
                        paint.setColor(i7);
                        paint3.setColor(l04Var.i);
                        int v0 = !this.H.a.l() ? etb.v0(etb.Fi, this.y) : l04Var.j;
                        int alpha = paint2.getAlpha();
                        paint2.setColor(v0);
                        paint2.setAlpha(alpha);
                        qf2 qf2Var5 = this.H;
                        ho5Var = (ho5) qf2Var5.a.f.get(qf2Var5.c);
                        if (ho5Var != null) {
                            l04 l04Var2 = (l04) ho5Var;
                            if (l04Var2.a() != 0) {
                                qf2 qf2Var6 = this.H;
                                int i8 = ((l04) qf2Var6.a.f.get(qf2Var6.c)).d;
                                ArrayList<Integer> arrayList = l04Var2.b(i8).message_colors;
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
                                paint3.setAlpha(or7.d4);
                                qf2Var4 = this.H;
                                if (qf2Var4 != null) {
                                    if (i8 >= 0) {
                                        TLRPC.WallPaperSettings wallPaperSettings = l04Var2.b(i8).wallpaper.settings;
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
                                dwbVar.d = qf2Var4.b;
                                invalidate();
                            }
                        }
                        qf2 qf2Var7 = this.H;
                        l04 l04Var3 = (l04) qf2Var7.a.f.get(qf2Var7.c);
                        qf2Var3 = this.H;
                        if (qf2Var3 != null) {
                            qf2Var4 = qf2Var3;
                        } else {
                            int i13 = l04Var3.k;
                            int i14 = l04Var3.l;
                            int i15 = l04Var3.m;
                            int i16 = l04Var3.n;
                            if (l04Var3.a.i(false) != null) {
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
                                dtb dtbVar = l04Var3.a;
                                if (dtbVar == null || (dtbVar.Q <= 0 && dtbVar.c == null)) {
                                    m04 m04Var4 = this.H.a;
                                    if (m04Var4 == null || !m04Var4.l()) {
                                        tk7Var = new tk7(-2368069, -9722489, -2762611, -7817084, true, false);
                                    }
                                    tk7Var = null;
                                } else {
                                    float M2 = gl.M(112.0f);
                                    float M3 = gl.M(134.0f);
                                    dtb dtbVar2 = l04Var3.a;
                                    Bitmap e1 = gl.e1(M2, M3, dtbVar2.c, dtbVar2.b, dtbVar2.Q);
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
                        dwbVar.d = qf2Var4.b;
                        invalidate();
                    }
                    h = qf2Var.a.h(this.W);
                    m04 m04Var5 = qf2Var.a;
                    int i17 = this.W;
                    if (h == 0) {
                        TLRPC.WallPaper j3 = m04Var5.j(i17);
                        if (j3 != null) {
                            qf2Var.a.p(this.W, new ef(this, h, qf2Var, j3.settings.intensity));
                        }
                    } else {
                        SparseArray sparseArray = m04Var5.i(i17).b0;
                        ctb ctbVar = sparseArray != null ? (ctb) sparseArray.get(((l04) qf2Var.a.f.get(this.W)).e) : null;
                        if (ctbVar != null && (tL_theme = ctbVar.r) != null && tL_theme.settings.size() > 0) {
                            TLRPC.WallPaper wallPaper2 = ctbVar.r.settings.get(0).wallpaper;
                            if (wallPaper2 != null && (document = wallPaper2.document) != null) {
                                iq5 c = iq5.c(ud4.x(document.thumbs, or7.E1, false, null, false), document);
                                ImageReceiver imageReceiver = new ImageReceiver(null);
                                imageReceiver.A1 = false;
                                imageReceiver.d0(c, "120_140", null, null, null, 1);
                                imageReceiver.h1 = new y88((Object) this, (Object) qf2Var, (Object) wallPaper2, (byte) 18);
                                hq5.z().I(imageReceiver, null);
                            }
                        } else if (ctbVar != null && ctbVar.r == null) {
                            int i18 = (int) (ctbVar.p * 100.0f);
                            Drawable drawable = qf2Var.b;
                            if (drawable instanceof tk7) {
                                tk7 tk7Var7 = (tk7) drawable;
                                tk7Var7.r(i18, tk7Var7.u);
                            }
                            dg2.s.c(new z39((Object) this, (Object) qf2Var, i18, (byte) 26));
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
                m04Var2 = this.H.a;
                if (m04Var2 != null || m04Var2.l()) {
                    setContentDescription(ue6.M0(2131752174, null));
                }
                hub hubVar = this.H.a.c;
                if (hubVar != null && (str = hubVar.b) == null) {
                    str = hubVar.a;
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
        dwbVar = this.f;
        qf2Var2 = this.H;
        if (qf2Var2 != null) {
            l04 l04Var4 = (l04) m04Var.f.get(qf2Var2.c);
            int i72 = l04Var4.h;
            if (this.V != 0) {
            }
            Paint paint4 = dwbVar.c;
            Paint paint22 = dwbVar.a;
            Paint paint32 = dwbVar.b;
            paint4.setColor(i72);
            paint32.setColor(l04Var4.i);
            if (!this.H.a.l()) {
            }
            int alpha2 = paint22.getAlpha();
            paint22.setColor(v0);
            paint22.setAlpha(alpha2);
            qf2 qf2Var52 = this.H;
            ho5Var = (ho5) qf2Var52.a.f.get(qf2Var52.c);
            if (ho5Var != null) {
            }
            qf2 qf2Var72 = this.H;
            l04 l04Var32 = (l04) qf2Var72.a.f.get(qf2Var72.c);
            qf2Var3 = this.H;
            if (qf2Var3 != null) {
            }
            dwbVar.d = qf2Var4.b;
            invalidate();
        }
        h = qf2Var.a.h(this.W);
        m04 m04Var52 = qf2Var.a;
        int i172 = this.W;
        if (h == 0) {
        }
        if (!z) {
        }
        m04Var2 = this.H.a;
        if (m04Var2 != null) {
        }
        setContentDescription(ue6.M0(2131752174, null));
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
            ofFloat.addUpdateListener(new nia(this, (byte) 29));
            this.E.addListener(new d6a((byte) 7, this, z));
            this.E.setDuration(250L);
            this.E.start();
        }
        this.a0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        or7.e().b(this, or7.l4);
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
        or7.e().n(this, or7.l4);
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
        int i2 = etb.i5;
        atb atbVar = this.y;
        this.s.setColor(etb.v0(i2, atbVar));
        TextPaint textPaint = this.F;
        if (textPaint != null) {
            textPaint.setColor(etb.v0(etb.Of, atbVar));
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

    @Override // xsb
    public final void updateColors() {
        atb atbVar = this.y;
        try {
            this.s.setColor(etb.v0(etb.i5, atbVar));
            TextPaint textPaint = this.F;
            if (textPaint != null) {
                textPaint.setColor(etb.v0(etb.Of, atbVar));
            }
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
