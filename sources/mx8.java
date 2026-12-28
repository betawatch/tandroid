// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mx8 extends View {
    public final HashSet H;
    public byte I;
    public boolean J;
    public boolean K;
    public jx8 L;
    public jx8 M;
    public jx8 N;
    public final float O;
    public final float P;
    public final float Q;
    public int R;
    public boolean S;
    public RadialGradient T;
    public final Matrix U;
    public int V;
    public PorterDuffColorFilter W;
    public final ArrayList a;
    public jx8 a0;
    public final Paint b;
    public float b0;
    public final Paint c;
    public float c0;
    public float d;
    public long d0;
    public boolean e;
    public w4 e0;
    public float f;
    public kn0 h;
    public final ArrayList n;
    public int r;
    public int s;
    public final int w;
    public float x;
    public lx8 y;

    public mx8(Context context, int i) {
        super(context);
        this.a = new ArrayList();
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint();
        this.e = true;
        this.f = -1.0f;
        this.n = new ArrayList();
        this.s = 0;
        this.x = 0.0f;
        this.y = null;
        this.H = new HashSet();
        this.I = (byte) 6;
        this.L = null;
        this.R = 0;
        this.U = new Matrix();
        this.a0 = null;
        paint.setColor(-16777216);
        paint.setAlpha(40);
        this.O = nm.O(14.0f);
        float O = nm.O(12.0f);
        this.P = O;
        float O2 = nm.O(8.0f);
        this.Q = O2;
        this.w = (int) ((i - O) - O2);
        setBackgroundColor(0);
        setImportantForAccessibility(1);
    }

    private float getItemWidth() {
        int measuredWidth = getMeasuredWidth();
        float f = this.O;
        return ((measuredWidth - ((f / 2.0f) * (r5 - 1))) - (f * 2.0f)) / this.s;
    }

    public static jx8 i(int i, ArrayList arrayList) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            jx8 jx8Var = (jx8) arrayList.get(i2);
            if (!jx8Var.o && jx8Var.a == i) {
                return jx8Var;
            }
        }
        return null;
    }

    public final void a() {
        jx8 jx8Var = new jx8(this, kx8.M);
        jx8Var.a = (byte) 14;
        this.a.add(jx8Var);
    }

    public final void b() {
        jx8 jx8Var = new jx8(this, kx8.N);
        jx8Var.a = (byte) 16;
        this.a.add(jx8Var);
    }

    public final void c() {
        jx8 jx8Var = new jx8(this, kx8.O);
        jx8Var.a = (byte) 17;
        this.a.add(jx8Var);
    }

    public final void d() {
        if (this.J) {
            return;
        }
        if (this.I == 6) {
            this.s = this.a.size();
            invalidate();
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = this.H;
        byte b = 1;
        boolean z = hashSet.contains(7) && !hashSet.contains(9);
        byte b2 = this.I;
        if (b2 == 0) {
            m(0, arrayList);
            m(1, arrayList);
            m(5, arrayList);
            m(6, arrayList);
            n(3, 6, arrayList);
        } else if (b2 == 1) {
            if (z) {
                m(7, arrayList);
            } else {
                m(10, arrayList);
                n(11, 10, arrayList);
            }
            m(1, arrayList);
            if (!z) {
                m(2, arrayList);
                if (hashSet.contains(3) && !hashSet.contains(2) && !hashSet.contains(12)) {
                    arrayList.add(j(3));
                }
            }
            n(4, 12, arrayList);
            if (z) {
                arrayList.add(j(8));
            } else {
                m(12, arrayList);
                n(9, 12, arrayList);
            }
        } else if (b2 == 2) {
            m(0, arrayList);
            m(1, arrayList);
            m(4, arrayList);
            arrayList.add(j(13));
        } else if (b2 == 3 || b2 == 4) {
            if (z) {
                m(7, arrayList);
            } else {
                m(0, arrayList);
            }
            m(1, arrayList);
            if (z) {
                arrayList.add(j(8));
            } else {
                m(10, arrayList);
                n(11, 10, arrayList);
                m(12, arrayList);
                m(9, arrayList);
            }
        } else if (b2 == 5) {
            m(0, arrayList);
            m(1, arrayList);
        }
        nm.h3(new fw8(this, arrayList, b));
    }

    public final void e() {
        this.J = true;
    }

    public final boolean f() {
        byte b = this.I;
        return b == 1 || b == 3;
    }

    public final void g() {
        int i = this.R;
        if (i != 0) {
            if (!this.S) {
                this.b.setColor(i);
                return;
            }
            int measuredWidth = getMeasuredWidth();
            if (measuredWidth <= 0) {
                return;
            }
            float f = this.O;
            float max = ((measuredWidth - ((f / 2.0f) * Math.max(0, this.s - 1))) - (f * 2.0f)) / Math.max(1, this.s);
            RadialGradient radialGradient = new RadialGradient(max / 2.0f, this.w / 2.0f, this.S ? max * 0.65f : 1.0f, aje.q1(0.8f, this.R), this.R, Shader.TileMode.CLAMP);
            this.T = radialGradient;
            this.c.setShader(radialGradient);
        }
    }

    @Override // android.view.View
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        w4 w4Var = this.e0;
        if (w4Var != null) {
            return w4Var;
        }
        w4 w4Var2 = new w4(this);
        this.e0 = w4Var2;
        return w4Var2;
    }

    public float getRoundRadius() {
        return nm.M(16.0f);
    }

    public final void h(Canvas canvas, Drawable drawable, float f) {
        if (drawable == null) {
            return;
        }
        drawable.setColorFilter(this.W);
        drawable.setAlpha((int) (f * 255.0f));
        drawable.draw(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final jx8 j(int i) {
        jx8 i2 = i(i, this.a);
        if (i2 != null) {
            if (i == 1) {
                p(i2, false);
            }
            return i2;
        }
        switch (i) {
            case 0:
                i2 = new jx8(this, kx8.d);
                break;
            case 1:
                i2 = new jx8(this);
                p(i2, false);
                break;
            case 2:
                i2 = new jx8(this, kx8.h);
                break;
            case 3:
                i2 = new jx8(this, kx8.n);
                i2.t = true;
                i2.x = (short) 200;
                break;
            case 4:
                i2 = new jx8(this, kx8.r);
                break;
            case 5:
                i2 = new jx8(this, kx8.s);
                this.L = i2;
                i2.t = true;
                i2.x = (short) 500;
                break;
            case 6:
                i2 = new jx8(this, kx8.w);
                i2.t = true;
                i2.x = (short) 500;
                break;
            case 7:
                i2 = new jx8(this, kx8.x);
                i2.t = true;
                i2.v = (short) 300;
                break;
            case 8:
                i2 = new jx8(this, kx8.y);
                i2.t = true;
                i2.x = (short) 500;
                break;
            case 9:
                i2 = new jx8(this, kx8.H);
                i2.t = true;
                i2.u = R.raw.profile_leave;
                i2.x = (short) 300;
                break;
            case 10:
                i2 = new jx8(this, kx8.I);
                i2.t = true;
                i2.u = R.raw.profile_voicechat;
                i2.x = (short) 500;
                break;
            case 11:
                i2 = new jx8(this, kx8.J);
                i2.t = true;
                i2.u = R.raw.profile_voicechat;
                i2.x = (short) 500;
                break;
            case 12:
                i2 = new jx8(this, kx8.K);
                break;
            case 13:
                i2 = new jx8(this, kx8.L);
                i2.t = true;
                i2.x = (short) 300;
                break;
        }
        if (i2 != null) {
            i2.a = i;
        }
        return i2;
    }

    public final boolean k() {
        return this.H.contains(5) && this.L != null;
    }

    public final void l() {
        int i = this.r;
        while (true) {
            ArrayList arrayList = this.n;
            if (i >= arrayList.size()) {
                return;
            }
            in0 in0Var = (in0) arrayList.get(i);
            if (!in0Var.getBounds().isEmpty()) {
                in0Var.setBounds(0, 0, 0, 0);
            }
            i++;
        }
    }

    public final void m(int i, ArrayList arrayList) {
        if (this.H.contains(Integer.valueOf(i))) {
            arrayList.add(j(i));
        }
    }

    public final void n(int i, int i2, ArrayList arrayList) {
        Integer valueOf = Integer.valueOf(i);
        HashSet hashSet = this.H;
        if (!hashSet.contains(valueOf) || hashSet.contains(Integer.valueOf(i2))) {
            return;
        }
        arrayList.add(j(i));
    }

    public final void o(int i, boolean z) {
        HashSet hashSet = this.H;
        if (z ? hashSet.add(Integer.valueOf(i)) : hashSet.remove(Integer.valueOf(i))) {
            d();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x013e, code lost:
    
        if (r2.o == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00fd, code lost:
    
        if (r5.a != r8.a) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x010a, code lost:
    
        if (r5.a == r8.a) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0138  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        float f8;
        jx8 jx8Var;
        float f9;
        boolean z;
        byte b;
        jx8 jx8Var2;
        this.r = 0;
        float f10 = this.f;
        if (f10 >= 0.0f) {
            float y = f10 - getY();
            if (y <= 0.0f) {
                l();
                return;
            }
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), y);
        }
        float f11 = this.x - this.P;
        float f12 = this.Q;
        float max = Math.max(0.0f, f11 - f12);
        if (max <= 0.0f) {
            l();
            return;
        }
        float f13 = this.O;
        float f14 = f13 / 2.0f;
        float itemWidth = getItemWidth();
        float roundRadius = getRoundRadius();
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        jx8 jx8Var3 = null;
        int i2 = 0;
        float f15 = 2.0f;
        jx8 jx8Var4 = null;
        while (i2 < size) {
            jx8 jx8Var5 = (jx8) arrayList.get(i2);
            boolean z2 = jx8Var5.p;
            RectF rectF = jx8Var5.d;
            if (z2) {
                f5 = max;
                f6 = f12;
                f7 = f14;
                f8 = itemWidth;
            } else {
                if (!jx8Var5.o) {
                    rectF.set(f13, f12, f13 + itemWidth, f12 + max);
                    f13 += itemWidth + f14;
                    if (jx8Var3 == null) {
                        jx8Var3 = jx8Var5;
                    }
                    jx8Var4 = jx8Var5;
                }
                sn snVar = jx8Var5.e;
                f5 = max;
                RectF rectF2 = jx8Var5.c;
                f6 = f12;
                mx8 mx8Var = jx8Var5.y;
                float f16 = f13;
                RectF rectF3 = jx8Var5.g;
                f7 = f14;
                RectF rectF4 = jx8Var5.f;
                f8 = itemWidth;
                if (jx8Var5.o) {
                    jx8Var5.a();
                } else {
                    boolean z3 = mx8Var.e;
                    float f17 = mx8Var.O;
                    if (z3) {
                        jx8Var5.n = false;
                        rectF2.set(rectF);
                        rectF3.set(rectF);
                        rectF4.set(rectF);
                        snVar.f(true, 1.0f);
                    } else {
                        boolean z4 = true;
                        if (rectF4.isEmpty()) {
                            jx8Var5.n = true;
                            rectF4.set(rectF);
                            rectF3.set(rectF);
                            boolean z5 = rectF.left - 1.0f <= f17;
                            boolean z6 = rectF.right + 1.0f >= ((float) mx8Var.getMeasuredWidth()) - f17;
                            if (z5 && z6) {
                                jx8Var = jx8Var3;
                            } else {
                                z = z6;
                                jx8 jx8Var6 = mx8Var.M;
                                if (jx8Var6 != null) {
                                    jx8Var = jx8Var3;
                                } else {
                                    jx8Var = jx8Var3;
                                }
                                jx8 jx8Var7 = mx8Var.N;
                                if (jx8Var7 != null) {
                                }
                                b = jx8Var5.a;
                                if (((b != 5 && b != 6) || mx8Var.I != 0) && ((b != 3 && b != 2) || mx8Var.I != 1)) {
                                    if (!z5 && (jx8Var2 = mx8Var.M) != null && !jx8Var2.o) {
                                        z = true;
                                        z5 = false;
                                    } else if (z) {
                                        jx8 jx8Var8 = mx8Var.N;
                                        if (jx8Var8 != null) {
                                        }
                                    }
                                    if (!z5) {
                                        rectF3.left = rectF3.right;
                                    } else if (z) {
                                        rectF3.right = rectF3.left;
                                    } else {
                                        float centerX = rectF4.centerX();
                                        rectF3.right = centerX;
                                        rectF3.left = centerX;
                                    }
                                    f9 = 0.0f;
                                    z4 = true;
                                    snVar.f(true, 0.0f);
                                }
                                z = false;
                                z5 = true;
                                if (!z5) {
                                }
                                f9 = 0.0f;
                                z4 = true;
                                snVar.f(true, 0.0f);
                            }
                            z = false;
                            z5 = false;
                            b = jx8Var5.a;
                            if (b != 5) {
                                if (!z5) {
                                }
                                if (z) {
                                }
                                if (!z5) {
                                }
                                f9 = 0.0f;
                                z4 = true;
                                snVar.f(true, 0.0f);
                            }
                            if (!z5) {
                            }
                            if (z) {
                            }
                            if (!z5) {
                            }
                            f9 = 0.0f;
                            z4 = true;
                            snVar.f(true, 0.0f);
                        } else {
                            jx8Var = jx8Var3;
                            f9 = 0.0f;
                        }
                        if (!rectF.equals(rectF4)) {
                            rectF3.set(rectF2);
                            rectF4.set(rectF);
                            snVar.f(z4, f9);
                        }
                        jx8Var5.a();
                        rectF2.set(rectF);
                        f13 = f16;
                        jx8Var3 = jx8Var;
                    }
                }
                jx8Var = jx8Var3;
                f13 = f16;
                jx8Var3 = jx8Var;
            }
            i2++;
            max = f5;
            f12 = f6;
            f14 = f7;
            itemWidth = f8;
        }
        this.M = jx8Var3;
        this.N = jx8Var4;
        float f18 = this.w;
        float l = Utilities.l(max / f18);
        float l2 = Utilities.l((l - 0.2f) / 0.8f);
        if (l2 <= 0.0f) {
            l();
            return;
        }
        int i3 = 0;
        while (true) {
            f = 0.04f;
            if (i3 >= size) {
                break;
            }
            jx8 jx8Var9 = (jx8) arrayList.get(i3);
            boolean z7 = jx8Var9.p;
            l61 l61Var = jx8Var9.b;
            RectF rectF5 = jx8Var9.d;
            if (z7) {
                f4 = l2;
            } else {
                RectF rectF6 = nm.P;
                rectF6.set(rectF5);
                rectF6.inset((1.0f - l61Var.a(0.04f)) * (rectF5.width() / 2.0f), (1.0f - l61Var.a(0.04f)) * (rectF5.height() / 2.0f));
                if (this.h != null) {
                    float b2 = jx8Var9.b() * l2;
                    int i4 = this.r;
                    ArrayList arrayList2 = this.n;
                    if (i4 == arrayList2.size()) {
                        in0 c = this.h.c(this, d19.p, false);
                        c.s(roundRadius);
                        arrayList2.add(c);
                    }
                    int i5 = this.r;
                    this.r = i5 + 1;
                    in0 in0Var = (in0) arrayList2.get(i5);
                    f4 = l2;
                    in0Var.setBounds((int) rectF6.left, (int) rectF6.top, (int) Math.ceil(rectF6.right), (int) Math.ceil(rectF6.bottom));
                    in0Var.setAlpha((int) (b2 * 255.0f));
                    in0Var.draw(canvas);
                } else {
                    f4 = l2;
                    Paint paint = this.b;
                    int alpha = paint.getAlpha();
                    paint.setAlpha((int) (((int) (jx8Var9.b() * f4 * alpha)) * (this.T != null ? 0.1f : 1.0f)));
                    paint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                    canvas.drawRoundRect(rectF6, roundRadius, roundRadius, paint);
                    if (this.T != null) {
                        Paint paint2 = this.c;
                        int alpha2 = paint2.getAlpha();
                        paint2.setAlpha((int) (jx8Var9.b() * f4 * alpha2));
                        float f19 = rectF6.left;
                        float f20 = rectF6.top;
                        i = i3;
                        Matrix matrix = this.U;
                        matrix.setTranslate(f19, f20);
                        this.T.setLocalMatrix(matrix);
                        canvas.drawRoundRect(rectF6, roundRadius, roundRadius, paint2);
                        paint2.setAlpha(alpha2);
                    } else {
                        i = i3;
                    }
                    paint.setAlpha(alpha);
                    i3 = i + 1;
                    l2 = f4;
                }
            }
            i = i3;
            i3 = i + 1;
            l2 = f4;
        }
        l();
        float l3 = Utilities.l((l - 0.4f) / 0.6f);
        if (l3 > 0.0f) {
            int i6 = 0;
            while (i6 < size) {
                jx8 jx8Var10 = (jx8) arrayList.get(i6);
                if (jx8Var10 != null) {
                    Rect rect = jx8Var10.h;
                    RectF rectF7 = jx8Var10.d;
                    if (!jx8Var10.p) {
                        float a = nm.B(this.R) > 0.72f ? trh.a((this.d - 0.75f) / 0.25f, 0.0f, 1.0f) : 1.0f;
                        int f21 = ro2.f(a, -16777216, -1);
                        if (this.W == null || this.V != f21) {
                            this.V = f21;
                            this.W = new PorterDuffColorFilter(f21, PorterDuff.Mode.SRC_IN);
                        }
                        canvas.save();
                        float b3 = jx8Var10.b() * l3;
                        float centerX2 = rectF7.centerX();
                        float f22 = a;
                        float centerY = rectF7.centerY();
                        float a2 = jx8Var10.b.a(f) * l;
                        canvas.scale(a2, a2, centerX2, centerY);
                        canvas.clipRect(rectF7);
                        float centerX3 = rectF7.centerX();
                        rectF7.centerY();
                        float M = nm.M(24.0f);
                        float f23 = 0.5f * M;
                        jx8Var10.l.o(rectF7.width() - nm.M(f15));
                        jx8Var10.m = jx8Var10.l.b.getLineCount() >= 3 ? 0.75f : jx8Var10.l.b.getLineCount() >= 2 ? 0.85f : 1.0f;
                        float max2 = Math.max(0.0f, nm.O(1.33f) + h50.c(jx8Var10.l.h(), jx8Var10.m, f18, 3.0f));
                        rect.set((int) (centerX3 - f23), (int) max2, (int) (centerX3 + f23), (int) (max2 + M));
                        pa9 pa9Var = jx8Var10.k;
                        if (pa9Var != null) {
                            pa9Var.setBounds(rect);
                        }
                        Drawable drawable = jx8Var10.i;
                        if (drawable != null) {
                            drawable.setBounds(rect);
                        }
                        Drawable drawable2 = jx8Var10.j;
                        if (drawable2 != null) {
                            drawable2.setBounds(rect);
                        }
                        float h = ((rect.bottom + rect.top) - ((jx8Var10.l.h() * jx8Var10.m) / f15)) - nm.M(4.66f);
                        canvas.save();
                        float f24 = jx8Var10.m;
                        f2 = f18;
                        float f25 = f15;
                        canvas.scale(f24, f24, centerX2, ss6.d(jx8Var10.l.h(), jx8Var10.m, f25, h));
                        qfe qfeVar = jx8Var10.l;
                        qfeVar.c(centerX2 - (qfeVar.j() / f25), h, b3, f21, canvas);
                        canvas.restore();
                        float f26 = jx8Var10.q;
                        if (f26 != 1.0f) {
                            canvas.scale(f26, f26, rect.centerX(), rect.centerY());
                        }
                        float f27 = (1.0f - f22) * b3;
                        float f28 = f22 * b3;
                        pa9 pa9Var2 = jx8Var10.k;
                        if (pa9Var2 == null) {
                            h(canvas, jx8Var10.j, f27);
                            h(canvas, jx8Var10.i, f28);
                        } else if (jx8Var10.a == 1) {
                            h(canvas, jx8Var10.j, f27);
                            h(canvas, jx8Var10.k, f28);
                        } else {
                            h(canvas, pa9Var2, b3);
                        }
                        canvas.restore();
                        if (jx8Var10.x > 0) {
                            f3 = l;
                            if (System.currentTimeMillis() > jx8Var10.x + jx8Var10.w) {
                                jx8Var10.s = false;
                            }
                        } else {
                            f3 = l;
                        }
                        boolean z8 = jx8Var10.s;
                        qh6 qh6Var = jx8Var10.r;
                        if (z8) {
                            if (qh6Var == null) {
                                qh6 qh6Var2 = new qh6();
                                jx8Var10.r = qh6Var2;
                                qh6Var2.setCallback(this);
                                jx8Var10.r.h(aje.q1(0.1f, -1), aje.q1(0.3f, -1), aje.q1(0.35f, -1), aje.q1(0.8f, -1));
                                qh6 qh6Var3 = jx8Var10.r;
                                qh6Var3.D = true;
                                qh6Var3.x.setStrokeWidth(nm.O(1.25f));
                            } else if (qh6Var.c() || jx8Var10.r.d()) {
                                qh6 qh6Var4 = jx8Var10.r;
                                qh6Var4.b = -1L;
                                qh6Var4.c = -1L;
                            }
                        } else if (qh6Var != null && !qh6Var.d() && !jx8Var10.r.c()) {
                            jx8Var10.r.a();
                        }
                        qh6 qh6Var5 = jx8Var10.r;
                        if (qh6Var5 != null) {
                            qh6Var5.f(rectF7);
                            jx8Var10.r.i(getRoundRadius());
                            jx8Var10.r.setAlpha((int) (b3 * 255.0f));
                            jx8Var10.r.draw(canvas);
                        }
                        i6++;
                        l = f3;
                        f18 = f2;
                        f = 0.04f;
                        f15 = 2.0f;
                    }
                }
                f2 = f18;
                f3 = l;
                i6++;
                l = f3;
                f18 = f2;
                f = 0.04f;
                f15 = 2.0f;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.makeMeasureSpec((int) (this.w + this.Q + this.P), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        jx8 jx8Var;
        if (this.x >= nm.M(8.0f)) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int action = motionEvent.getAction();
            if (action == 0) {
                this.a0 = null;
                ArrayList arrayList = this.a;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    jx8 jx8Var2 = (jx8) arrayList.get(i);
                    if (!jx8Var2.o && jx8Var2.d.contains(x, y)) {
                        this.a0 = jx8Var2;
                        this.b0 = x;
                        this.c0 = y;
                        this.d0 = System.currentTimeMillis();
                        this.a0.b.c(true);
                        break;
                    }
                    i++;
                }
            } else {
                byte b = 2;
                if (action == 2) {
                    if (this.a0 != null && (Math.abs(x - this.b0) > 20.0f || Math.abs(y - this.c0) > 20.0f)) {
                        this.a0.b.c(false);
                        this.a0 = null;
                    }
                } else if ((action == 1 || action == 3) && (jx8Var = this.a0) != null) {
                    jx8Var.b.c(false);
                    if (action == 1 && this.a0.d.contains(x, y)) {
                        if (System.currentTimeMillis() - this.d0 > 250) {
                            try {
                                performHapticFeedback(0, 1);
                            } catch (Exception unused) {
                            }
                        }
                        jx8 jx8Var3 = this.a0;
                        if (jx8Var3.t && !jx8Var3.s) {
                            jx8Var3.s = true;
                            invalidate();
                        }
                        jx8 jx8Var4 = this.a0;
                        int i2 = jx8Var4.u;
                        if (i2 != 0) {
                            jx8Var4.d(i2, 0, 0);
                        }
                        this.a0.w = System.currentTimeMillis();
                        jx8 jx8Var5 = this.a0;
                        lx8 lx8Var = this.y;
                        if (lx8Var != null) {
                            short s = jx8Var5.v;
                            if (s == 0) {
                                byte b2 = jx8Var5.a;
                                RectF rectF = jx8Var5.d;
                                float f = rectF.left;
                                float f2 = rectF.top;
                                ProfileActivity profileActivity = ((nx8) lx8Var).b;
                                RectF rectF2 = ProfileActivity.o7;
                                profileActivity.Q2(f, f2, b2);
                            } else {
                                postDelayed(new fw8(this, jx8Var5, b), s);
                            }
                        }
                    }
                    this.a0 = null;
                    return true;
                }
            }
            if (this.a0 != null) {
                return true;
            }
        }
        return false;
    }

    public final void p(jx8 jx8Var, boolean z) {
        boolean z2 = this.K;
        if (!z) {
            kx8 kx8Var = z2 ? kx8.e : kx8.f;
            jx8Var.d(0, kx8Var.b, kx8Var.c);
            jx8Var.c(ki6.M0(kx8Var.a, null));
        } else if (z2) {
            jx8Var.c(ki6.M0(2131746251, null));
            jx8Var.d(R.raw.profile_unmuting, R.drawable.filled_profile_mute_24, R.drawable.outline_profile_mute_24);
        } else {
            jx8Var.c(ki6.M0(2131746250, null));
            jx8Var.d(R.raw.profile_muting, R.drawable.filled_profile_unmute_24, R.drawable.outline_profile_unmute_24);
        }
    }

    public void setGlassFactory(kn0 kn0Var) {
        this.h = kn0Var;
        this.n.clear();
        this.r = 0;
        invalidate();
    }

    public void setNotifications(boolean z) {
        boolean z2 = this.K != z;
        this.K = z;
        jx8 i = i(1, this.a);
        if (i != null) {
            p(i, z2);
            invalidate();
        } else {
            this.H.add(1);
            d();
        }
    }

    public void setOnActionClickListener(lx8 lx8Var) {
        this.y = lx8Var;
    }

    public void setParentExpanded(float f) {
        if (this.d != f) {
            this.d = f;
            invalidate();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || (drawable instanceof qh6);
    }
}
