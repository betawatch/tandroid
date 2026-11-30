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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class ptb extends FrameLayout implements ap7, hqb {
    public ValueAnimator E;
    public TextPaint F;
    public StaticLayout G;
    public we2 H;
    public final de0 I;
    public final int J;
    public ibb K;
    public final byte L;
    public int M;
    public float N;
    public m82 O;
    public boolean P;
    public final ImageReceiver Q;
    public rb0 R;
    public final y47 S;
    public final y47 T;
    public TLRPC.WallPaper U;
    public long V;
    public int W;
    public final float a;
    public boolean a0;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public otb f;
    public otb h;
    public float n;
    public final Paint r;
    public final Paint s;
    public final RectF w;
    private final Path x;
    public final kqb y;

    /* JADX WARN: Multi-variable type inference failed */
    public ptb(int i, int i2, kqb kqbVar, Context context) {
        super(context);
        this.a = gl.M(8.0f);
        this.b = gl.M(6.0f);
        this.c = gl.M(4.0f);
        this.d = gl.M(21.0f);
        this.e = gl.M(41.0f);
        this.f = new otb(this);
        this.n = 1.0f;
        Paint paint = new Paint(1);
        this.r = paint;
        this.s = new Paint(1);
        this.w = new RectF();
        this.x = new Path();
        this.S = new y47(0, true, false, null);
        this.T = new y47(0, false, false, null);
        this.L = i2;
        this.J = i;
        this.y = kqbVar;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.Q = imageReceiver;
        imageReceiver.q0(gl.M(8.0f));
        nrb.h(pqb.i5, kqbVar, this);
        de0 de0Var = new de0(context);
        this.I = de0Var;
        de0Var.getImageReceiver().B0 = true;
        de0Var.getImageReceiver().v0 = false;
        de0Var.getImageReceiver().M(0);
        if (i2 == 0 || i2 == 3 || i2 == 2) {
            addView(de0Var, que.d(28, 28.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
        } else {
            addView(de0Var, que.d(36, 36.0f, 81, 0.0f, 0.0f, 0.0f, 12.0f));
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
        TextPaint textPaint = new TextPaint(ep7.M1);
        this.F = textPaint;
        textPaint.setColor(pqb.v0(pqb.Of, this.y));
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
        StaticLayout d = c3b.d(c, textPaint2, true, M, 3);
        this.G = d;
        return d;
    }

    public String c() {
        return sc6.M0(2131752174, null);
    }

    public int d() {
        return 14;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.l4) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        otb otbVar;
        otb otbVar2;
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
        if (this.n != 1.0f && (otbVar2 = this.h) != null) {
            otbVar2.b(canvas, 1.0f);
        }
        float f = this.n;
        if (f != 0.0f) {
            this.f.b(canvas, f);
        }
        if (this.n != 1.0f && (otbVar = this.h) != null) {
            otbVar.a(canvas, 1.0f);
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
            ibb ibbVar = new ibb(this, (byte) 24);
            this.K = ibbVar;
            gl.e3(ibbVar, 2500L);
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
    public final void g(we2 we2Var, long j, boolean z) {
        long j2;
        otb otbVar;
        we2 we2Var2;
        long h;
        TLRPC.TL_theme tL_theme;
        TLRPC.Document document;
        nz3 nz3Var;
        gm5 gm5Var;
        we2 we2Var3;
        Drawable pi7Var;
        we2 we2Var4;
        int i;
        int i2;
        int i3;
        int i4;
        pi7 pi7Var2;
        nz3 nz3Var2;
        m82 m82Var;
        m82 m82Var2;
        boolean z2 = this.H != we2Var;
        int i5 = this.W;
        int i6 = we2Var.c;
        boolean z3 = i5 != i6;
        this.W = i6;
        this.H = we2Var;
        TLRPC.Document e = we2Var.a.e();
        nz3 nz3Var3 = we2Var.a;
        if (nz3Var3.d instanceof TLRPC.TL_chatThemeUniqueGift) {
            Long l = (Long) jf2.e(nz3Var3.g).r.get(((TLRPC.TL_chatThemeUniqueGift) nz3Var3.d).gift.slug);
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
                        this.R = new rb0((kqb) null);
                    }
                    TLObject b2 = ce7.s1(this.J).b2(this.V);
                    this.R.o(b2);
                    this.Q.U(b2, this.R, null);
                } else {
                    this.Q.f();
                }
                if (z2) {
                    ibb ibbVar = this.K;
                    if (ibbVar != null) {
                        gl.r(ibbVar);
                        this.K = null;
                    }
                    this.I.animate().cancel();
                    this.I.setScaleX(1.0f);
                    this.I.setScaleY(1.0f);
                }
                if (z2) {
                    Drawable f = e != null ? vp3.f(e, pqb.c7, 0.2f, null) : null;
                    if (f == null) {
                        yv3.k(we2Var.a.e);
                        f = yv3.g(we2Var.a.e);
                    }
                    this.I.n(io5.b(e), "50_50", f, null);
                    we2Var.a.getClass();
                    TLRPC.WallPaper wallPaper = this.U;
                    boolean z4 = this.P;
                    if (wallPaper != null) {
                        if (z4 && (m82Var2 = this.O) != null) {
                            m82Var2.g(this);
                        }
                        m82 m82Var3 = new m82(wallPaper, false, true);
                        this.O = m82Var3;
                        m82Var3.b = this;
                        pi7 pi7Var3 = m82Var3.f;
                        if (pi7Var3 != null) {
                            pi7Var3.p(this);
                        }
                        if (this.P) {
                            this.O.f(this);
                        }
                    } else {
                        if (z4 && (m82Var = this.O) != null) {
                            m82Var.g(this);
                        }
                        this.O = null;
                    }
                }
                this.I.setVisibility((we2Var.a.l() || this.U == null) ? 0 : 8);
                if (!z2 || z3) {
                    if (z) {
                        this.n = 1.0f;
                    } else {
                        this.n = 0.0f;
                        this.h = this.f;
                        this.f = new otb(this);
                        invalidate();
                    }
                    otbVar = this.f;
                    we2Var2 = this.H;
                    if (we2Var2 != null && (nz3Var = we2Var2.a) != null) {
                        mz3 mz3Var = (mz3) nz3Var.f.get(we2Var2.c);
                        int i7 = mz3Var.h;
                        if (this.V != 0) {
                            i7 = mz3Var.k;
                        }
                        Paint paint = otbVar.c;
                        Paint paint2 = otbVar.a;
                        Paint paint3 = otbVar.b;
                        paint.setColor(i7);
                        paint3.setColor(mz3Var.i);
                        int v0 = !this.H.a.l() ? pqb.v0(pqb.Fi, this.y) : mz3Var.j;
                        int alpha = paint2.getAlpha();
                        paint2.setColor(v0);
                        paint2.setAlpha(alpha);
                        we2 we2Var5 = this.H;
                        gm5Var = (gm5) we2Var5.a.f.get(we2Var5.c);
                        if (gm5Var != null) {
                            mz3 mz3Var2 = (mz3) gm5Var;
                            if (mz3Var2.a() != 0) {
                                we2 we2Var6 = this.H;
                                int i8 = ((mz3) we2Var6.a.f.get(we2Var6.c)).d;
                                ArrayList<Integer> arrayList = mz3Var2.b(i8).message_colors;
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
                                paint3.setAlpha(ep7.d4);
                                we2Var4 = this.H;
                                if (we2Var4 != null) {
                                    if (i8 >= 0) {
                                        TLRPC.WallPaperSettings wallPaperSettings = mz3Var2.b(i8).wallpaper.settings;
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
                                        pi7Var2 = new pi7(i, i2, i3, i4, true, false);
                                        this.M = pi7Var2.f();
                                    } else {
                                        pi7 pi7Var4 = new pi7(i, i, i, i, true, false);
                                        this.M = -16777216;
                                        pi7Var2 = pi7Var4;
                                    }
                                    we2Var4 = this.H;
                                    we2Var4.b = pi7Var2;
                                }
                                otbVar.d = we2Var4.b;
                                invalidate();
                            }
                        }
                        we2 we2Var7 = this.H;
                        mz3 mz3Var3 = (mz3) we2Var7.a.f.get(we2Var7.c);
                        we2Var3 = this.H;
                        if (we2Var3 != null) {
                            we2Var4 = we2Var3;
                        } else {
                            int i13 = mz3Var3.k;
                            int i14 = mz3Var3.l;
                            int i15 = mz3Var3.m;
                            int i16 = mz3Var3.n;
                            if (mz3Var3.a.i(false) != null) {
                                if (i14 != 0) {
                                    pi7 pi7Var5 = new pi7(i13, i14, i15, i16, true, false);
                                    this.M = pi7Var5.f();
                                    pi7Var = pi7Var5;
                                } else {
                                    Drawable pi7Var6 = new pi7(i13, i13, i13, i13, true, false);
                                    this.M = -16777216;
                                    pi7Var = pi7Var6;
                                }
                            } else if (i13 != 0) {
                                pi7Var = i14 != 0 ? new pi7(i13, i14, i15, i16, true, false) : new ColorDrawable(i13);
                            } else {
                                oqb oqbVar = mz3Var3.a;
                                if (oqbVar == null || (oqbVar.Q <= 0 && oqbVar.c == null)) {
                                    nz3 nz3Var4 = this.H.a;
                                    if (nz3Var4 == null || !nz3Var4.l()) {
                                        pi7Var = new pi7(-2368069, -9722489, -2762611, -7817084, true, false);
                                    }
                                    pi7Var = null;
                                } else {
                                    float M2 = gl.M(112.0f);
                                    float M3 = gl.M(134.0f);
                                    oqb oqbVar2 = mz3Var3.a;
                                    Bitmap e1 = gl.e1(M2, M3, oqbVar2.c, oqbVar2.b, oqbVar2.Q);
                                    if (e1 != null) {
                                        BitmapDrawable bitmapDrawable = new BitmapDrawable(e1);
                                        bitmapDrawable.setFilterBitmap(true);
                                        pi7Var = bitmapDrawable;
                                    }
                                    pi7Var = null;
                                }
                            }
                            we2Var4 = this.H;
                            we2Var4.b = pi7Var;
                        }
                        otbVar.d = we2Var4.b;
                        invalidate();
                    }
                    h = we2Var.a.h(this.W);
                    nz3 nz3Var5 = we2Var.a;
                    int i17 = this.W;
                    if (h == 0) {
                        TLRPC.WallPaper j3 = nz3Var5.j(i17);
                        if (j3 != null) {
                            we2Var.a.p(this.W, new ef(this, h, we2Var, j3.settings.intensity));
                        }
                    } else {
                        SparseArray sparseArray = nz3Var5.i(i17).b0;
                        nqb nqbVar = sparseArray != null ? (nqb) sparseArray.get(((mz3) we2Var.a.f.get(this.W)).e) : null;
                        if (nqbVar != null && (tL_theme = nqbVar.r) != null && tL_theme.settings.size() > 0) {
                            TLRPC.WallPaper wallPaper2 = nqbVar.r.settings.get(0).wallpaper;
                            if (wallPaper2 != null && (document = wallPaper2.document) != null) {
                                io5 c = io5.c(tc4.x(document.thumbs, ep7.E1, false, null, false), document);
                                ImageReceiver imageReceiver = new ImageReceiver(null);
                                imageReceiver.A1 = false;
                                imageReceiver.d0(c, "120_140", null, null, null, 1);
                                imageReceiver.h1 = new n68((Object) this, (Object) we2Var, (Object) wallPaper2, (byte) 18);
                                ho5.z().I(imageReceiver, null);
                            }
                        } else if (nqbVar != null && nqbVar.r == null) {
                            int i18 = (int) (nqbVar.p * 100.0f);
                            Drawable drawable = we2Var.b;
                            if (drawable instanceof pi7) {
                                pi7 pi7Var7 = (pi7) drawable;
                                pi7Var7.r(i18, pi7Var7.u);
                            }
                            jf2.s.c(new i59((Object) this, (Object) we2Var, i18, (byte) 25));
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
                nz3Var2 = this.H.a;
                if (nz3Var2 != null || nz3Var2.l()) {
                    setContentDescription(sc6.M0(2131752174, null));
                }
                srb srbVar = this.H.a.c;
                if (srbVar != null && (str = srbVar.b) == null) {
                    str = srbVar.a;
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
        this.I.setVisibility((we2Var.a.l() || this.U == null) ? 0 : 8);
        if (!z2) {
        }
        if (z) {
        }
        otbVar = this.f;
        we2Var2 = this.H;
        if (we2Var2 != null) {
            mz3 mz3Var4 = (mz3) nz3Var.f.get(we2Var2.c);
            int i72 = mz3Var4.h;
            if (this.V != 0) {
            }
            Paint paint4 = otbVar.c;
            Paint paint22 = otbVar.a;
            Paint paint32 = otbVar.b;
            paint4.setColor(i72);
            paint32.setColor(mz3Var4.i);
            if (!this.H.a.l()) {
            }
            int alpha2 = paint22.getAlpha();
            paint22.setColor(v0);
            paint22.setAlpha(alpha2);
            we2 we2Var52 = this.H;
            gm5Var = (gm5) we2Var52.a.f.get(we2Var52.c);
            if (gm5Var != null) {
            }
            we2 we2Var72 = this.H;
            mz3 mz3Var32 = (mz3) we2Var72.a.f.get(we2Var72.c);
            we2Var3 = this.H;
            if (we2Var3 != null) {
            }
            otbVar.d = we2Var4.b;
            invalidate();
        }
        h = we2Var.a.h(this.W);
        nz3 nz3Var52 = we2Var.a;
        int i172 = this.W;
        if (h == 0) {
        }
        if (!z) {
        }
        nz3Var2 = this.H.a;
        if (nz3Var2 != null) {
        }
        setContentDescription(sc6.M0(2131752174, null));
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
            ofFloat.addUpdateListener(new hoa(this, (byte) 25));
            this.E.addListener(new t3a((byte) 7, this, z));
            this.E.setDuration(250L);
            this.E.start();
        }
        this.a0 = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7.e().b(this, ep7.l4);
        this.P = true;
        m82 m82Var = this.O;
        if (m82Var != null) {
            m82Var.f(this);
        }
        this.Q.I();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.e().n(this, ep7.l4);
        this.P = false;
        m82 m82Var = this.O;
        if (m82Var != null) {
            m82Var.g(this);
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
        de0 de0Var = this.I;
        de0Var.setPivotY(de0Var.getMeasuredHeight());
        de0Var.setPivotX(de0Var.getMeasuredWidth() / 2.0f);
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
        int i2 = pqb.i5;
        kqb kqbVar = this.y;
        this.s.setColor(pqb.v0(i2, kqbVar));
        TextPaint textPaint = this.F;
        if (textPaint != null) {
            textPaint.setColor(pqb.v0(pqb.Of, kqbVar));
        }
        invalidate();
    }

    public void setFallbackWallpaper(TLRPC.WallPaper wallPaper) {
        if (this.U != wallPaper) {
            this.U = wallPaper;
            we2 we2Var = this.H;
            if (we2Var != null) {
                this.H = null;
                g(we2Var, 0L, false);
            }
        }
    }

    @Override // hqb
    public final void updateColors() {
        kqb kqbVar = this.y;
        try {
            this.s.setColor(pqb.v0(pqb.i5, kqbVar));
            TextPaint textPaint = this.F;
            if (textPaint != null) {
                textPaint.setColor(pqb.v0(pqb.Of, kqbVar));
            }
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
