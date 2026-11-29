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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pr8 extends View {
    public final HashSet E;
    public byte F;
    public boolean G;
    public boolean H;
    public mr8 I;
    public mr8 J;
    public mr8 K;
    public final float L;
    public final float M;
    public final float N;
    public int O;
    public boolean P;
    public RadialGradient Q;
    public final Matrix R;
    public int S;
    public PorterDuffColorFilter T;
    public mr8 U;
    public float V;
    public float W;
    public final ArrayList a;
    public long a0;
    public final Paint b;
    public w4 b0;
    public final Paint c;
    public float d;
    public boolean e;
    public float f;
    public lm0 h;
    public final ArrayList n;
    public int r;
    public int s;
    public final int w;
    public float x;
    public or8 y;

    public pr8(Context context, int i) {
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
        this.E = new HashSet();
        this.F = (byte) 6;
        this.I = null;
        this.O = 0;
        this.R = new Matrix();
        this.U = null;
        paint.setColor(-16777216);
        paint.setAlpha(40);
        this.L = hm.N(14.0f);
        float N = hm.N(12.0f);
        this.M = N;
        float N2 = hm.N(8.0f);
        this.N = N2;
        this.w = (int) ((i - N) - N2);
        setBackgroundColor(0);
        setImportantForAccessibility(1);
    }

    private float getItemWidth() {
        int measuredWidth = getMeasuredWidth();
        float f = this.L;
        return ((measuredWidth - ((f / 2.0f) * (r5 - 1))) - (f * 2.0f)) / this.s;
    }

    public static mr8 i(int i, ArrayList arrayList) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            mr8 mr8Var = (mr8) arrayList.get(i2);
            if (!mr8Var.o && mr8Var.a == i) {
                return mr8Var;
            }
        }
        return null;
    }

    public final void a() {
        mr8 mr8Var = new mr8(this, nr8.J);
        mr8Var.a = (byte) 14;
        this.a.add(mr8Var);
    }

    public final void b() {
        mr8 mr8Var = new mr8(this, nr8.K);
        mr8Var.a = (byte) 16;
        this.a.add(mr8Var);
    }

    public final void c() {
        mr8 mr8Var = new mr8(this, nr8.L);
        mr8Var.a = (byte) 17;
        this.a.add(mr8Var);
    }

    public final void d() {
        if (this.G) {
            return;
        }
        if (this.F == 6) {
            this.s = this.a.size();
            invalidate();
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = this.E;
        boolean z = hashSet.contains(7) && !hashSet.contains(9);
        byte b = this.F;
        if (b == 0) {
            m(0, arrayList);
            m(1, arrayList);
            m(5, arrayList);
            m(6, arrayList);
            n(3, 6, arrayList);
        } else if (b == 1) {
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
        } else if (b == 2) {
            m(0, arrayList);
            m(1, arrayList);
            m(4, arrayList);
            arrayList.add(j(13));
        } else if (b == 3 || b == 4) {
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
        } else if (b == 5) {
            m(0, arrayList);
            m(1, arrayList);
        }
        hm.c3(new h78(this, arrayList, (byte) 29));
    }

    public final void e() {
        this.G = true;
    }

    public final boolean f() {
        byte b = this.F;
        return b == 1 || b == 3;
    }

    public final void g() {
        int i = this.O;
        if (i != 0) {
            if (!this.P) {
                this.b.setColor(i);
                return;
            }
            int measuredWidth = getMeasuredWidth();
            if (measuredWidth <= 0) {
                return;
            }
            float f = this.L;
            float max = ((measuredWidth - ((f / 2.0f) * Math.max(0, this.s - 1))) - (f * 2.0f)) / Math.max(1, this.s);
            RadialGradient radialGradient = new RadialGradient(max / 2.0f, this.w / 2.0f, this.P ? max * 0.65f : 1.0f, brb.p1(0.8f, this.O), this.O, Shader.TileMode.CLAMP);
            this.Q = radialGradient;
            this.c.setShader(radialGradient);
        }
    }

    @Override // android.view.View
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        w4 w4Var = this.b0;
        if (w4Var != null) {
            return w4Var;
        }
        w4 w4Var2 = new w4(this);
        this.b0 = w4Var2;
        return w4Var2;
    }

    public float getRoundRadius() {
        return hm.L(16.0f);
    }

    public final void h(Canvas canvas, Drawable drawable, float f) {
        if (drawable == null) {
            return;
        }
        drawable.setColorFilter(this.T);
        drawable.setAlpha((int) (f * 255.0f));
        drawable.draw(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final mr8 j(int i) {
        mr8 i2 = i(i, this.a);
        if (i2 != null) {
            if (i == 1) {
                p(i2, false);
            }
            return i2;
        }
        switch (i) {
            case 0:
                i2 = new mr8(this, nr8.d);
                break;
            case 1:
                i2 = new mr8(this);
                p(i2, false);
                break;
            case 2:
                i2 = new mr8(this, nr8.h);
                break;
            case 3:
                i2 = new mr8(this, nr8.n);
                i2.t = true;
                i2.x = (short) 200;
                break;
            case 4:
                i2 = new mr8(this, nr8.r);
                break;
            case 5:
                i2 = new mr8(this, nr8.s);
                this.I = i2;
                i2.t = true;
                i2.x = (short) 500;
                break;
            case 6:
                i2 = new mr8(this, nr8.w);
                i2.t = true;
                i2.x = (short) 500;
                break;
            case 7:
                i2 = new mr8(this, nr8.x);
                i2.t = true;
                i2.v = (short) 300;
                break;
            case 8:
                i2 = new mr8(this, nr8.y);
                i2.t = true;
                i2.x = (short) 500;
                break;
            case 9:
                i2 = new mr8(this, nr8.E);
                i2.t = true;
                i2.u = R.raw.profile_leave;
                i2.x = (short) 300;
                break;
            case 10:
                i2 = new mr8(this, nr8.F);
                i2.t = true;
                i2.u = R.raw.profile_voicechat;
                i2.x = (short) 500;
                break;
            case 11:
                i2 = new mr8(this, nr8.G);
                i2.t = true;
                i2.u = R.raw.profile_voicechat;
                i2.x = (short) 500;
                break;
            case 12:
                i2 = new mr8(this, nr8.H);
                break;
            case 13:
                i2 = new mr8(this, nr8.I);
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
        return this.E.contains(5) && this.I != null;
    }

    public final void l() {
        int i = this.r;
        while (true) {
            ArrayList arrayList = this.n;
            if (i >= arrayList.size()) {
                return;
            }
            jm0 jm0Var = (jm0) arrayList.get(i);
            if (!jm0Var.getBounds().isEmpty()) {
                jm0Var.setBounds(0, 0, 0, 0);
            }
            i++;
        }
    }

    public final void m(int i, ArrayList arrayList) {
        if (this.E.contains(Integer.valueOf(i))) {
            arrayList.add(j(i));
        }
    }

    public final void n(int i, int i2, ArrayList arrayList) {
        Integer valueOf = Integer.valueOf(i);
        HashSet hashSet = this.E;
        if (!hashSet.contains(valueOf) || hashSet.contains(Integer.valueOf(i2))) {
            return;
        }
        arrayList.add(j(i));
    }

    public final void o(int i, boolean z) {
        HashSet hashSet = this.E;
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
        mr8 mr8Var;
        float f9;
        boolean z;
        byte b;
        mr8 mr8Var2;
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
        float f11 = this.x - this.M;
        float f12 = this.N;
        float max = Math.max(0.0f, f11 - f12);
        if (max <= 0.0f) {
            l();
            return;
        }
        float f13 = this.L;
        float f14 = f13 / 2.0f;
        float itemWidth = getItemWidth();
        float roundRadius = getRoundRadius();
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        mr8 mr8Var3 = null;
        int i2 = 0;
        float f15 = 2.0f;
        mr8 mr8Var4 = null;
        while (i2 < size) {
            mr8 mr8Var5 = (mr8) arrayList.get(i2);
            boolean z2 = mr8Var5.p;
            RectF rectF = mr8Var5.d;
            if (z2) {
                f5 = max;
                f6 = f12;
                f7 = f14;
                f8 = itemWidth;
            } else {
                if (!mr8Var5.o) {
                    rectF.set(f13, f12, f13 + itemWidth, f12 + max);
                    f13 += itemWidth + f14;
                    if (mr8Var3 == null) {
                        mr8Var3 = mr8Var5;
                    }
                    mr8Var4 = mr8Var5;
                }
                mn mnVar = mr8Var5.e;
                f5 = max;
                RectF rectF2 = mr8Var5.c;
                f6 = f12;
                pr8 pr8Var = mr8Var5.y;
                float f16 = f13;
                RectF rectF3 = mr8Var5.g;
                f7 = f14;
                RectF rectF4 = mr8Var5.f;
                f8 = itemWidth;
                if (mr8Var5.o) {
                    mr8Var5.a();
                } else {
                    boolean z3 = pr8Var.e;
                    float f17 = pr8Var.L;
                    if (z3) {
                        mr8Var5.n = false;
                        rectF2.set(rectF);
                        rectF3.set(rectF);
                        rectF4.set(rectF);
                        mnVar.e(true, 1.0f);
                    } else {
                        boolean z4 = true;
                        if (rectF4.isEmpty()) {
                            mr8Var5.n = true;
                            rectF4.set(rectF);
                            rectF3.set(rectF);
                            boolean z5 = rectF.left - 1.0f <= f17;
                            boolean z6 = rectF.right + 1.0f >= ((float) pr8Var.getMeasuredWidth()) - f17;
                            if (z5 && z6) {
                                mr8Var = mr8Var3;
                            } else {
                                z = z6;
                                mr8 mr8Var6 = pr8Var.J;
                                if (mr8Var6 != null) {
                                    mr8Var = mr8Var3;
                                } else {
                                    mr8Var = mr8Var3;
                                }
                                mr8 mr8Var7 = pr8Var.K;
                                if (mr8Var7 != null) {
                                }
                                b = mr8Var5.a;
                                if (((b != 5 && b != 6) || pr8Var.F != 0) && ((b != 3 && b != 2) || pr8Var.F != 1)) {
                                    if (!z5 && (mr8Var2 = pr8Var.J) != null && !mr8Var2.o) {
                                        z = true;
                                        z5 = false;
                                    } else if (z) {
                                        mr8 mr8Var8 = pr8Var.K;
                                        if (mr8Var8 != null) {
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
                                    mnVar.e(true, 0.0f);
                                }
                                z = false;
                                z5 = true;
                                if (!z5) {
                                }
                                f9 = 0.0f;
                                z4 = true;
                                mnVar.e(true, 0.0f);
                            }
                            z = false;
                            z5 = false;
                            b = mr8Var5.a;
                            if (b != 5) {
                                if (!z5) {
                                }
                                if (z) {
                                }
                                if (!z5) {
                                }
                                f9 = 0.0f;
                                z4 = true;
                                mnVar.e(true, 0.0f);
                            }
                            if (!z5) {
                            }
                            if (z) {
                            }
                            if (!z5) {
                            }
                            f9 = 0.0f;
                            z4 = true;
                            mnVar.e(true, 0.0f);
                        } else {
                            mr8Var = mr8Var3;
                            f9 = 0.0f;
                        }
                        if (!rectF.equals(rectF4)) {
                            rectF3.set(rectF2);
                            rectF4.set(rectF);
                            mnVar.e(z4, f9);
                        }
                        mr8Var5.a();
                        rectF2.set(rectF);
                        f13 = f16;
                        mr8Var3 = mr8Var;
                    }
                }
                mr8Var = mr8Var3;
                f13 = f16;
                mr8Var3 = mr8Var;
            }
            i2++;
            max = f5;
            f12 = f6;
            f14 = f7;
            itemWidth = f8;
        }
        this.J = mr8Var3;
        this.K = mr8Var4;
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
            mr8 mr8Var9 = (mr8) arrayList.get(i3);
            boolean z7 = mr8Var9.p;
            v51 v51Var = mr8Var9.b;
            RectF rectF5 = mr8Var9.d;
            if (z7) {
                f4 = l2;
            } else {
                RectF rectF6 = hm.P;
                rectF6.set(rectF5);
                rectF6.inset((1.0f - v51Var.a(0.04f)) * (rectF5.width() / 2.0f), (1.0f - v51Var.a(0.04f)) * (rectF5.height() / 2.0f));
                if (this.h != null) {
                    float b2 = mr8Var9.b() * l2;
                    int i4 = this.r;
                    ArrayList arrayList2 = this.n;
                    if (i4 == arrayList2.size()) {
                        jm0 c = this.h.c(this, fv8.o, false);
                        c.s(roundRadius);
                        arrayList2.add(c);
                    }
                    int i5 = this.r;
                    this.r = i5 + 1;
                    jm0 jm0Var = (jm0) arrayList2.get(i5);
                    f4 = l2;
                    jm0Var.setBounds((int) rectF6.left, (int) rectF6.top, (int) Math.ceil(rectF6.right), (int) Math.ceil(rectF6.bottom));
                    jm0Var.setAlpha((int) (b2 * 255.0f));
                    jm0Var.draw(canvas);
                } else {
                    f4 = l2;
                    Paint paint = this.b;
                    int alpha = paint.getAlpha();
                    paint.setAlpha((int) (((int) (mr8Var9.b() * f4 * alpha)) * (this.Q != null ? 0.1f : 1.0f)));
                    paint.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                    canvas.drawRoundRect(rectF6, roundRadius, roundRadius, paint);
                    if (this.Q != null) {
                        Paint paint2 = this.c;
                        int alpha2 = paint2.getAlpha();
                        paint2.setAlpha((int) (mr8Var9.b() * f4 * alpha2));
                        float f19 = rectF6.left;
                        float f20 = rectF6.top;
                        i = i3;
                        Matrix matrix = this.R;
                        matrix.setTranslate(f19, f20);
                        this.Q.setLocalMatrix(matrix);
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
                mr8 mr8Var10 = (mr8) arrayList.get(i6);
                if (mr8Var10 != null) {
                    Rect rect = mr8Var10.h;
                    RectF rectF7 = mr8Var10.d;
                    if (!mr8Var10.p) {
                        float a = hm.B(this.O) > 0.72f ? owe.a((this.d - 0.75f) / 0.25f, 0.0f, 1.0f) : 1.0f;
                        int f21 = co2.f(a, -16777216, -1);
                        if (this.T == null || this.S != f21) {
                            this.S = f21;
                            this.T = new PorterDuffColorFilter(f21, PorterDuff.Mode.SRC_IN);
                        }
                        canvas.save();
                        float b3 = mr8Var10.b() * l3;
                        float centerX2 = rectF7.centerX();
                        float f22 = a;
                        float centerY = rectF7.centerY();
                        float a2 = mr8Var10.b.a(f) * l;
                        canvas.scale(a2, a2, centerX2, centerY);
                        canvas.clipRect(rectF7);
                        float centerX3 = rectF7.centerX();
                        rectF7.centerY();
                        float L = hm.L(24.0f);
                        float f23 = 0.5f * L;
                        mr8Var10.l.o(rectF7.width() - hm.L(f15));
                        mr8Var10.m = mr8Var10.l.b.getLineCount() >= 3 ? 0.75f : mr8Var10.l.b.getLineCount() >= 2 ? 0.85f : 1.0f;
                        float max2 = Math.max(0.0f, hm.N(1.33f) + b10.c(mr8Var10.l.h(), mr8Var10.m, f18, 3.0f));
                        rect.set((int) (centerX3 - f23), (int) max2, (int) (centerX3 + f23), (int) (max2 + L));
                        q49 q49Var = mr8Var10.k;
                        if (q49Var != null) {
                            q49Var.setBounds(rect);
                        }
                        Drawable drawable = mr8Var10.i;
                        if (drawable != null) {
                            drawable.setBounds(rect);
                        }
                        Drawable drawable2 = mr8Var10.j;
                        if (drawable2 != null) {
                            drawable2.setBounds(rect);
                        }
                        float h = ((rect.bottom + rect.top) - ((mr8Var10.l.h() * mr8Var10.m) / f15)) - hm.L(4.66f);
                        canvas.save();
                        float f24 = mr8Var10.m;
                        f2 = f18;
                        float f25 = f15;
                        canvas.scale(f24, f24, centerX2, ow6.d(mr8Var10.l.h(), mr8Var10.m, f25, h));
                        qnb qnbVar = mr8Var10.l;
                        qnbVar.c(centerX2 - (qnbVar.j() / f25), h, b3, f21, canvas);
                        canvas.restore();
                        float f26 = mr8Var10.q;
                        if (f26 != 1.0f) {
                            canvas.scale(f26, f26, rect.centerX(), rect.centerY());
                        }
                        float f27 = (1.0f - f22) * b3;
                        float f28 = f22 * b3;
                        q49 q49Var2 = mr8Var10.k;
                        if (q49Var2 == null) {
                            h(canvas, mr8Var10.j, f27);
                            h(canvas, mr8Var10.i, f28);
                        } else if (mr8Var10.a == 1) {
                            h(canvas, mr8Var10.j, f27);
                            h(canvas, mr8Var10.k, f28);
                        } else {
                            h(canvas, q49Var2, b3);
                        }
                        canvas.restore();
                        if (mr8Var10.x > 0) {
                            f3 = l;
                            if (System.currentTimeMillis() > mr8Var10.x + mr8Var10.w) {
                                mr8Var10.s = false;
                            }
                        } else {
                            f3 = l;
                        }
                        boolean z8 = mr8Var10.s;
                        uc6 uc6Var = mr8Var10.r;
                        if (z8) {
                            if (uc6Var == null) {
                                uc6 uc6Var2 = new uc6();
                                mr8Var10.r = uc6Var2;
                                uc6Var2.setCallback(this);
                                mr8Var10.r.g(brb.p1(0.1f, -1), brb.p1(0.3f, -1), brb.p1(0.35f, -1), brb.p1(0.8f, -1));
                                uc6 uc6Var3 = mr8Var10.r;
                                uc6Var3.D = true;
                                uc6Var3.x.setStrokeWidth(hm.N(1.25f));
                            } else if (uc6Var.c() || mr8Var10.r.d()) {
                                uc6 uc6Var4 = mr8Var10.r;
                                uc6Var4.b = -1L;
                                uc6Var4.c = -1L;
                            }
                        } else if (uc6Var != null && !uc6Var.d() && !mr8Var10.r.c()) {
                            mr8Var10.r.a();
                        }
                        uc6 uc6Var5 = mr8Var10.r;
                        if (uc6Var5 != null) {
                            uc6Var5.e(rectF7);
                            mr8Var10.r.h(getRoundRadius());
                            mr8Var10.r.setAlpha((int) (b3 * 255.0f));
                            mr8Var10.r.draw(canvas);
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
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.makeMeasureSpec((int) (this.w + this.N + this.M), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        mr8 mr8Var;
        byte b = 0;
        if (this.x >= hm.L(8.0f)) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int action = motionEvent.getAction();
            if (action == 0) {
                this.U = null;
                ArrayList arrayList = this.a;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    mr8 mr8Var2 = (mr8) arrayList.get(i);
                    if (!mr8Var2.o && mr8Var2.d.contains(x, y)) {
                        this.U = mr8Var2;
                        this.V = x;
                        this.W = y;
                        this.a0 = System.currentTimeMillis();
                        this.U.b.c(true);
                        break;
                    }
                    i++;
                }
            } else if (action == 2) {
                if (this.U != null && (Math.abs(x - this.V) > 20.0f || Math.abs(y - this.W) > 20.0f)) {
                    this.U.b.c(false);
                    this.U = null;
                }
            } else if ((action == 1 || action == 3) && (mr8Var = this.U) != null) {
                mr8Var.b.c(false);
                if (action == 1 && this.U.d.contains(x, y)) {
                    if (System.currentTimeMillis() - this.a0 > 250) {
                        try {
                            performHapticFeedback(0, 1);
                        } catch (Exception unused) {
                        }
                    }
                    mr8 mr8Var3 = this.U;
                    if (mr8Var3.t && !mr8Var3.s) {
                        mr8Var3.s = true;
                        invalidate();
                    }
                    mr8 mr8Var4 = this.U;
                    int i2 = mr8Var4.u;
                    if (i2 != 0) {
                        mr8Var4.d(i2, 0, 0);
                    }
                    this.U.w = System.currentTimeMillis();
                    mr8 mr8Var5 = this.U;
                    or8 or8Var = this.y;
                    if (or8Var != null) {
                        short s = mr8Var5.v;
                        if (s == 0) {
                            byte b2 = mr8Var5.a;
                            RectF rectF = mr8Var5.d;
                            float f = rectF.left;
                            float f2 = rectF.top;
                            ProfileActivity profileActivity = ((qr8) or8Var).b;
                            RectF rectF2 = ProfileActivity.e7;
                            profileActivity.w2(f, f2, b2);
                        } else {
                            postDelayed(new lr8(this, mr8Var5, b), s);
                        }
                    }
                }
                this.U = null;
                return true;
            }
            if (this.U != null) {
                return true;
            }
        }
        return false;
    }

    public final void p(mr8 mr8Var, boolean z) {
        boolean z2 = this.H;
        if (!z) {
            nr8 nr8Var = z2 ? nr8.e : nr8.f;
            mr8Var.d(0, nr8Var.b, nr8Var.c);
            mr8Var.c(nd6.M0(nr8Var.a, null));
        } else if (z2) {
            mr8Var.c(nd6.M0(2131746382, null));
            mr8Var.d(R.raw.profile_unmuting, R.drawable.filled_profile_mute_24, R.drawable.outline_profile_mute_24);
        } else {
            mr8Var.c(nd6.M0(2131746381, null));
            mr8Var.d(R.raw.profile_muting, R.drawable.filled_profile_unmute_24, R.drawable.outline_profile_unmute_24);
        }
    }

    public void setGlassFactory(lm0 lm0Var) {
        this.h = lm0Var;
        this.n.clear();
        this.r = 0;
        invalidate();
    }

    public void setNotifications(boolean z) {
        boolean z2 = this.H != z;
        this.H = z;
        mr8 i = i(1, this.a);
        if (i != null) {
            p(i, z2);
            invalidate();
        } else {
            this.E.add(1);
            d();
        }
    }

    public void setOnActionClickListener(or8 or8Var) {
        this.y = or8Var;
    }

    public void setParentExpanded(float f) {
        if (this.d != f) {
            this.d = f;
            invalidate();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || (drawable instanceof uc6);
    }
}
