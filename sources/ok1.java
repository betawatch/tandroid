// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ok1 {
    public boolean A;
    public float B;
    public VelocityTracker C;
    public final n0a D;
    public nk1 E;
    public lk1 F;
    public final md2 a;
    public int b;
    public long c;
    public u87 d;
    public long e;
    public StaticLayout g;
    public float h;
    public float i;
    public int j;
    public float n;
    public float o;
    public we6 r;
    public final um t;
    public nqb u;
    public final u51 x;
    public boolean z;
    public final TextPaint f = new TextPaint(1);
    public final Paint k = new Paint(1);
    private final Path l = new Path();
    public int m = pl.M(66.0f);
    public final ArrayList p = new ArrayList();
    private final Path q = new Path();
    public final RectF v = new RectF();
    public final RectF w = new RectF();
    public final Paint y = new Paint(1);
    public boolean s = true;

    public ok1(md2 md2Var) {
        this.a = md2Var;
        this.D = new n0a(md2Var.getContext(), null);
        this.x = new u51(md2Var);
        this.t = new um(350L, md2Var, k63.h);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(MotionEvent motionEvent) {
        ArrayList arrayList;
        nk1 nk1Var;
        VelocityTracker velocityTracker;
        boolean z;
        VelocityTracker velocityTracker2;
        lk1 lk1Var;
        byte b = 0;
        if (this.d != null) {
            int action = motionEvent.getAction();
            RectF rectF = this.v;
            float M = (rectF.left + pl.M(7.0f)) - this.n;
            int i = 0;
            while (true) {
                arrayList = this.p;
                if (i >= arrayList.size()) {
                    nk1Var = null;
                    break;
                }
                nk1Var = (nk1) arrayList.get(i);
                if (motionEvent.getX() >= M && motionEvent.getX() <= this.m + M && motionEvent.getY() >= rectF.bottom - pl.M(99.0f) && motionEvent.getY() < rectF.bottom) {
                    break;
                }
                M += pl.M(9.0f) + this.m;
                i++;
            }
            boolean contains = this.w.contains(motionEvent.getX(), motionEvent.getY());
            n0a n0aVar = this.D;
            u51 u51Var = this.x;
            md2 md2Var = this.a;
            if (action == 0) {
                n0aVar.a();
                if (!this.s) {
                    float x = motionEvent.getX();
                    this.B = x;
                    if (rectF.contains(x, motionEvent.getY())) {
                        z = true;
                        this.z = z;
                        if (z && md2Var.getParent() != null) {
                            md2Var.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        this.A = false;
                        velocityTracker2 = this.C;
                        if (velocityTracker2 != null) {
                            velocityTracker2.recycle();
                            this.C = null;
                        }
                        this.C = VelocityTracker.obtain();
                        if (nk1Var != null) {
                            nk1Var.n.c(true);
                        }
                        if (contains) {
                            u51Var.c(true);
                        }
                        lk1Var = this.F;
                        if (lk1Var != null) {
                            pl.r(lk1Var);
                            this.F = null;
                        }
                        this.E = nk1Var;
                        if (nk1Var != null) {
                            lk1 lk1Var2 = new lk1(this, nk1Var, b);
                            this.F = lk1Var2;
                            pl.f3(lk1Var2, ViewConfiguration.getLongPressTimeout());
                        }
                        return this.z;
                    }
                }
                z = false;
                this.z = z;
                if (z) {
                    md2Var.getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.A = false;
                velocityTracker2 = this.C;
                if (velocityTracker2 != null) {
                }
                this.C = VelocityTracker.obtain();
                if (nk1Var != null) {
                }
                if (contains) {
                }
                lk1Var = this.F;
                if (lk1Var != null) {
                }
                this.E = nk1Var;
                if (nk1Var != null) {
                }
                return this.z;
            }
            if (action == 2) {
                VelocityTracker velocityTracker3 = this.C;
                if (velocityTracker3 != null) {
                    velocityTracker3.addMovement(motionEvent);
                }
                if ((this.z && Math.abs(motionEvent.getX() - this.B) >= pl.e) || this.A) {
                    lk1 lk1Var3 = this.F;
                    if (lk1Var3 != null) {
                        pl.r(lk1Var3);
                        this.F = null;
                    }
                    this.A = true;
                    this.n = Utilities.i(this.n + (this.B - motionEvent.getX()), this.o - (rectF.width() - pl.M(14.0f)), 0.0f);
                    md2Var.r2();
                    this.B = motionEvent.getX();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        ((nk1) arrayList.get(i2)).n.c(false);
                    }
                    return true;
                }
            } else if (action == 1 || action == 3) {
                lk1 lk1Var4 = this.F;
                if (lk1Var4 != null) {
                    pl.r(lk1Var4);
                    this.F = null;
                }
                VelocityTracker velocityTracker4 = this.C;
                if (velocityTracker4 != null) {
                    velocityTracker4.addMovement(motionEvent);
                }
                boolean z2 = this.A;
                this.A = false;
                if (action == 1) {
                    if (z2 || nk1Var == null || !nk1Var.n.i) {
                        if (z2 && (velocityTracker = this.C) != null) {
                            velocityTracker.computeCurrentVelocity(500);
                            n0aVar.c((int) this.n, 0, (int) (-this.C.getXVelocity()), 0, -2147483647, ConnectionsManager.DEFAULT_DATACENTER_ID, 0, 0);
                        } else if (u51Var.i && md2Var.getDelegate() != null) {
                            md2Var.getDelegate().N1(md2Var);
                        }
                    } else if (!nk1Var.g) {
                        TLObject tLObject = nk1Var.o;
                        if (md2Var.getDelegate() != null) {
                            md2Var.getDelegate().F1(md2Var, tLObject, false);
                        }
                    } else if (md2Var.getDelegate() != null) {
                        md2Var.getDelegate().k2();
                    }
                }
                u51Var.c(false);
                this.z = false;
                VelocityTracker velocityTracker5 = this.C;
                if (velocityTracker5 != null) {
                    velocityTracker5.recycle();
                    this.C = null;
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ((nk1) arrayList.get(i3)).n.c(false);
                }
                return z2;
            }
        }
        return false;
    }

    public final void b() {
        n0a n0aVar = this.D;
        if (n0aVar.b()) {
            float f = n0aVar.j;
            this.n = f;
            this.n = Utilities.i(f, this.o - (this.v.width() - pl.M(14.0f)), 0.0f);
            this.a.r2();
        }
    }

    public final void c(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        Canvas canvas2;
        float f6;
        ArrayList arrayList;
        float f7;
        float f8;
        RectF rectF;
        float f9;
        int i;
        int i2;
        float f10;
        int i3;
        int i4;
        boolean z;
        float f11;
        boolean z2;
        float[] fArr;
        float f12;
        md2 md2Var = this.a;
        td2 td2Var = md2Var.yb;
        if (this.d != null) {
            b();
            float f13 = 0.0f;
            if (this.g != null) {
                canvas.save();
                float width = (md2Var.getWidth() - this.g.getWidth()) / 2.0f;
                RectF rectF2 = pl.P;
                rectF2.set((this.h + width) - pl.M(8.66f), pl.M(4.0f), this.i + width + pl.M(8.66f), pl.M(10.66f) + this.j);
                md2Var.w1(canvas, rectF2, pl.M(11.0f));
                canvas.translate(width, pl.M(7.33f));
                this.f.setColor(wtb.v0(wtb.Zc, md2Var.gc));
                this.g.draw(canvas);
                canvas.restore();
                f = pl.M(10.66f) + this.j + 0.0f;
            } else {
                f = 0.0f;
            }
            float i5 = Utilities.i(((td2Var.M2 ? d() ? td2Var.L1 : 1.0f - td2Var.L1 : d() ? 1.0f : 0.0f) - 0.3f) / 0.7f, 1.0f, 0.0f);
            if (i5 > 0.0f) {
                int width2 = md2Var.getWidth() - pl.M(18.0f);
                this.m = (int) (width2 > pl.M(441.0f) ? pl.M(66.0f) : Math.max((width2 / 4.5f) - pl.M(9.0f), pl.M(66.0f)));
                ArrayList arrayList2 = this.p;
                int i6 = 1;
                this.o = ((arrayList2.size() - 1) * pl.M(9.0f)) + (arrayList2.size() * r4);
                int min = (int) Math.min(width2, this.m * 6.5f);
                RectF rectF3 = this.v;
                rectF3.set((md2Var.getWidth() - min) / 2.0f, pl.M(10.0f) + f, (md2Var.getWidth() + min) / 2.0f, f + pl.M(138.0f));
                this.n = Utilities.i(this.n, this.o - (rectF3.width() - pl.M(14.0f)), 0.0f);
                if (Math.abs(i5 - (-1.0f)) < 0.001f) {
                    f5 = 2.0f;
                    f4 = 9.0f;
                    f2 = 6.0f;
                    f3 = 8.0f;
                } else {
                    float M = pl.M(16.66f) * 2.0f;
                    float f14 = rectF3.bottom;
                    f2 = 6.0f;
                    this.l.rewind();
                    RectF rectF4 = pl.P;
                    f3 = 8.0f;
                    float f15 = rectF3.left;
                    f4 = 9.0f;
                    float f16 = rectF3.top;
                    f5 = 2.0f;
                    rectF4.set(f15, f16, f15 + M, f16 + M);
                    this.l.arcTo(rectF4, -90.0f, -90.0f);
                    float f17 = rectF3.left;
                    float f18 = f14 - M;
                    rectF4.set(f17, f18, f17 + M, f14);
                    this.l.arcTo(rectF4, -180.0f, -90.0f);
                    float f19 = rectF3.right;
                    rectF4.set(f19 - M, f18, f19, f14);
                    this.l.arcTo(rectF4, -270.0f, -90.0f);
                    float f20 = rectF3.right;
                    float f21 = rectF3.top;
                    rectF4.set(f20 - M, f21, f20, M + f21);
                    this.l.arcTo(rectF4, 0.0f, -90.0f);
                    this.l.lineTo(rectF3.centerX() + pl.M(8.0f), rectF3.top);
                    this.l.lineTo(rectF3.centerX(), rectF3.top - pl.M(6.0f));
                    this.l.lineTo(rectF3.centerX() - pl.M(8.0f), rectF3.top);
                    this.l.close();
                }
                canvas.save();
                float f22 = (i5 * 0.6f) + 0.4f;
                canvas.scale(f22, f22, rectF3.centerX(), rectF3.top - pl.M(f2));
                int v0 = wtb.v0(wtb.ra, md2Var.gc);
                Paint paint = this.k;
                paint.setColor(v0);
                paint.setAlpha((int) (i5 * 255.0f));
                paint.setShadowLayer(pl.O(1.0f), 0.0f, pl.O(0.33f), mo2.o(-16777216, (int) (27.0f * i5)));
                canvas.drawPath(this.l, paint);
                canvas.clipPath(this.l);
                nqb nqbVar = this.u;
                if (nqbVar != null) {
                    f6 = 20.0f;
                    arrayList = arrayList2;
                    nqbVar.c(rectF3.left + pl.M(17.0f), rectF3.top + pl.M(20.0f), i5, wtb.v0(wtb.G6, md2Var.gc), canvas);
                    canvas2 = canvas;
                } else {
                    canvas2 = canvas;
                    f6 = 20.0f;
                    arrayList = arrayList2;
                }
                float d = this.t.d(this.s);
                float M2 = (rectF3.left + pl.M(7.0f)) - this.n;
                float M3 = pl.M(f4) + this.m;
                int floor = (int) Math.floor(((rectF3.left - min) - M2) / M3);
                int ceil = (int) Math.ceil((rectF3.right - M2) / M3);
                boolean z3 = false;
                if (d < 1.0f) {
                    int max = Math.max(0, floor);
                    float f23 = 0.1f;
                    while (max < Math.min(ceil + 1, arrayList.size())) {
                        nk1 nk1Var = (nk1) arrayList.get(max);
                        canvas2.save();
                        float f24 = f13;
                        canvas2.translate((max * M3) + M2, rectF3.bottom - pl.M(99.0f));
                        int i7 = this.m;
                        float f25 = (1.0f - d) * i5;
                        pc0[] pc0VarArr = nk1Var.b;
                        boolean z4 = nk1Var.g;
                        boolean z5 = z3;
                        Drawable drawable = nk1Var.h;
                        int i8 = i6;
                        ImageReceiver[] imageReceiverArr = nk1Var.c;
                        float f26 = M3;
                        md2 md2Var2 = nk1Var.a;
                        int i9 = floor;
                        u51 u51Var = nk1Var.n;
                        int i10 = ceil;
                        nqb nqbVar2 = nk1Var.k;
                        int i11 = max;
                        Paint paint2 = nk1Var.j;
                        canvas2.save();
                        float a = u51Var.a(0.075f);
                        float f27 = i7;
                        float f28 = f27 / f5;
                        canvas2.scale(a, a, f28, pl.M(99.0f) / f5);
                        Paint paint3 = nk1Var.i;
                        paint3.setStrokeWidth(pl.M(2.66f));
                        paint3.setColor(wtb.v0(wtb.ra, md2Var2.gc));
                        int length = imageReceiverArr.length - 1;
                        while (length >= 0) {
                            int i12 = length;
                            float length2 = (f28 - (((imageReceiverArr.length - 1) * pl.M(7.0f)) / f5)) + (pl.M(7.0f) * i12);
                            float M4 = (pl.M(54.0f) / f5) + pl.M(10.0f);
                            ArrayList arrayList3 = arrayList;
                            RectF rectF5 = rectF3;
                            if (imageReceiverArr.length > i8) {
                                canvas2.drawCircle(length2, M4, pl.M(54.0f) / f5, paint3);
                            }
                            imageReceiverArr[i12].i0(length2 - (pl.M(54.0f) / f5), M4 - (pl.M(54.0f) / f5), pl.M(54.0f), pl.M(54.0f));
                            imageReceiverArr[i12].setAlpha(f25);
                            imageReceiverArr[i12].h(canvas2, null);
                            length = i12 - 1;
                            arrayList = arrayList3;
                            rectF3 = rectF5;
                            md2Var = md2Var;
                            i8 = 1;
                        }
                        md2 md2Var3 = md2Var;
                        ArrayList arrayList4 = arrayList;
                        RectF rectF6 = rectF3;
                        if (nqbVar2 != null) {
                            nqbVar2.p = i7 - pl.M(32.0f);
                            float j = nqbVar2.j() + pl.M(drawable != null ? 17.0f : f3);
                            float M5 = pl.M(1.0f) + pl.M(54.0f) + pl.M(10.0f);
                            f9 = 32.0f;
                            i = 2;
                            pl.P.set((f27 - j) / f5, M5 - pl.M(14.33f), (f27 + j) / f5, M5);
                            if (!nk1Var.m) {
                                if (z4) {
                                    paint2.setColor(wtb.v(wtb.v0(wtb.ra, md2Var2.gc), wtb.p1(0.85f, wtb.v0(wtb.y6, md2Var2.gc))));
                                    nk1Var.m = true;
                                } else {
                                    Drawable drawable2 = imageReceiverArr[z5 ? 1 : 0].n0;
                                    if (drawable2 instanceof BitmapDrawable) {
                                        Bitmap bitmap = ((BitmapDrawable) drawable2).getBitmap();
                                        try {
                                            int pixel = bitmap.getPixel(bitmap.getWidth() / 2, bitmap.getHeight() - 2);
                                            fArr = new float[3];
                                            mo2.c(Color.red(pixel), Color.green(pixel), Color.blue(pixel), fArr);
                                            f12 = fArr[1];
                                        } catch (Exception e) {
                                            z2 = true;
                                            ve4.g(e, true);
                                        }
                                        if (f12 > 0.05f && f12 < 0.95f) {
                                            float f29 = fArr[2];
                                            if (f29 > 0.02f && f29 < 0.98f) {
                                                fArr[1] = 0.25f;
                                                fArr[2] = wtb.I.o() ? 0.35f : 0.65f;
                                                paint2.setColor(mo2.a(fArr));
                                                z2 = true;
                                                nk1Var.m = z2;
                                            }
                                        }
                                        fArr[1] = f24;
                                        fArr[2] = wtb.I.o() ? 0.38f : 0.7f;
                                        paint2.setColor(mo2.a(fArr));
                                        z2 = true;
                                        nk1Var.m = z2;
                                    } else if (!nk1Var.l) {
                                        try {
                                            int b = pc0VarArr[z5 ? 1 : 0].b();
                                            pc0 pc0Var = pc0VarArr[z5 ? 1 : 0];
                                            boolean z6 = pc0Var.g;
                                            int i13 = pc0Var.e;
                                            if (z6) {
                                                f11 = 0.95f;
                                                utb i14 = wtb.I.i(z5);
                                                i13 = wtb.B(wtb.I, i14 != null ? i14.c : 0, i13);
                                            } else {
                                                f11 = 0.95f;
                                            }
                                            int f30 = mo2.f(0.5f, b, i13);
                                            float[] fArr2 = new float[3];
                                            mo2.c(Color.red(f30), Color.green(f30), Color.blue(f30), fArr2);
                                            float f31 = fArr2[1];
                                            if (f31 <= 0.05f || f31 >= f11) {
                                                fArr2[2] = Utilities.i(fArr2[2] - f23, 0.6f, 0.3f);
                                            } else {
                                                fArr2[1] = Utilities.i(f31 - 0.06f, 0.4f, f24);
                                                fArr2[2] = Utilities.i(fArr2[2] - 0.08f, 0.5f, 0.2f);
                                            }
                                            paint2.setColor(mo2.a(fArr2));
                                            z = true;
                                        } catch (Exception e2) {
                                            z = true;
                                            ve4.g(e2, true);
                                        }
                                        nk1Var.l = z;
                                    }
                                }
                            }
                            RectF rectF7 = pl.P;
                            canvas2.drawRoundRect(rectF7, pl.M(f3), pl.M(f3), paint2);
                            rectF7.inset((-pl.M(1.0f)) / f5, (-pl.M(1.0f)) / f5);
                            paint3.setStrokeWidth(pl.M(1.0f));
                            canvas2.drawRoundRect(rectF7, pl.M(f3), pl.M(f3), paint3);
                        } else {
                            f9 = 32.0f;
                            i = 2;
                        }
                        canvas2.restore();
                        int i15 = this.m;
                        TextPaint textPaint = nk1Var.d;
                        canvas2.save();
                        float a2 = u51Var.a(0.075f);
                        float f32 = i15;
                        canvas2.scale(a2, a2, f32 / f5, pl.M(99.0f) / f5);
                        StaticLayout staticLayout = nk1Var.f;
                        if (staticLayout == null || staticLayout.getWidth() != i15) {
                            CharSequence charSequence = nk1Var.e;
                            nk1Var.f = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i15).setMaxLines(i).setEllipsize(TextUtils.TruncateAt.END).setBreakStrategy(0).setAlignment(Layout.Alignment.ALIGN_CENTER).build();
                        }
                        if (nk1Var.f != null) {
                            canvas2.save();
                            canvas2.translate((i15 - nk1Var.f.getWidth()) / f5, pl.M(66.33f));
                            i2 = 1;
                            if (imageReceiverArr.length <= 1) {
                                textPaint.setColor(wtb.v0(wtb.Vc, md2Var2.gc));
                            } else {
                                textPaint.setColor(wtb.v0(wtb.y6, md2Var2.gc));
                            }
                            textPaint.setAlpha((int) (textPaint.getAlpha() * f25));
                            nk1Var.f.draw(canvas2);
                            canvas2.restore();
                        } else {
                            i2 = 1;
                        }
                        if (nqbVar2 != null) {
                            nqbVar2.p = i15 - pl.M(f9);
                            float j2 = (f32 - (nqbVar2.j() + pl.M(drawable != null ? 17.0f : f3))) / f5;
                            float M6 = pl.M(54.0f) + pl.M(4.165f);
                            if (drawable != null) {
                                drawable.setBounds((int) ((z4 ? nqbVar2.j() + pl.M(1.33f) : 0.0f) + j2 + pl.M(3.0f)), (int) ep9.w(drawable.getIntrinsicHeight(), f5, 0.625f, M6), (int) ((drawable.getIntrinsicWidth() * 0.625f) + (z4 ? nqbVar2.j() + pl.M(1.33f) : 0.0f) + j2 + pl.M(3.0f)), (int) a10.B(drawable.getIntrinsicHeight(), 2.0f, 0.625f, M6));
                                drawable.draw(canvas2);
                            }
                            nqb nqbVar3 = nk1Var.k;
                            float M7 = pl.M(!z4 ? 12.66f : 4.0f) + j2;
                            Canvas canvas3 = canvas2;
                            f10 = f23;
                            i3 = i9;
                            i4 = i10;
                            nqbVar3.c(M7, M6, f25, -1, canvas3);
                            canvas2 = canvas3;
                        } else {
                            f10 = f23;
                            i3 = i9;
                            i4 = i10;
                        }
                        canvas2.restore();
                        canvas2.restore();
                        max = i11 + 1;
                        floor = i3;
                        ceil = i4;
                        f23 = f10;
                        i6 = i2;
                        M3 = f26;
                        arrayList = arrayList4;
                        rectF3 = rectF6;
                        md2Var = md2Var3;
                        f13 = 0.0f;
                        z3 = false;
                        f5 = 2.0f;
                    }
                    f7 = f23;
                    f8 = 0.02f;
                } else {
                    f7 = 0.1f;
                    f8 = 0.02f;
                }
                float f33 = M3;
                int i16 = ceil;
                md2 md2Var4 = md2Var;
                RectF rectF8 = rectF3;
                int i17 = floor;
                if (d > 0.0f) {
                    this.q.rewind();
                    for (int max2 = Math.max(0, i17); max2 < i16; max2++) {
                        Path path = this.q;
                        float f34 = (max2 * f33) + M2;
                        float f35 = this.m;
                        Path.Direction direction = Path.Direction.CW;
                        path.addCircle((f35 / 2.0f) + f34, (pl.M(54.0f) / 2.0f) + pl.M(10.0f), pl.M(54.0f) / 2.0f, direction);
                        float f36 = f35 * 0.4f;
                        RectF rectF9 = pl.P;
                        rectF9.set(dq1.z(f35, f36, 2.0f, f34), pl.M(69.0f), en4.e(f35, f36, 2.0f, f34), pl.M(79.0f));
                        path.addRoundRect(rectF9, pl.M(3.0f), pl.M(3.0f), direction);
                        float f37 = f35 * 0.35f;
                        rectF9.set(dq1.z(f35, f37, 2.0f, f34), pl.M(83.0f), en4.e(f35, f37, 2.0f, f34), pl.M(91.0f));
                        path.addRoundRect(rectF9, pl.M(2.5f), pl.M(2.5f), direction);
                    }
                    if (this.r == null) {
                        we6 we6Var = new we6();
                        this.r = we6Var;
                        we6Var.l(this.q);
                        this.r.D = false;
                    }
                    int v02 = wtb.v0(wtb.G6, md2Var4.gc);
                    this.r.g(wtb.p1(0.05f, v02), wtb.p1(0.15f, v02), wtb.p1(f7, v02), wtb.p1(0.3f, v02));
                    we6 we6Var2 = this.r;
                    we6Var2.t = 1.5f;
                    we6Var2.setAlpha((int) (d * 255.0f));
                    canvas2.save();
                    rectF = rectF8;
                    canvas2.translate(0.0f, rectF.bottom - pl.M(99.0f));
                    this.r.draw(canvas2);
                    canvas2.restore();
                } else {
                    rectF = rectF8;
                }
                float a3 = this.x.a(f8);
                float M8 = rectF.right - pl.M(f6);
                float M9 = rectF.top + pl.M(f6);
                canvas2.save();
                canvas2.scale(a3, a3, M8, M9);
                float M10 = pl.M(1.33f);
                Paint paint4 = this.y;
                paint4.setStrokeWidth(M10);
                canvas2.drawLine(M8 - pl.M(4.0f), M9 - pl.M(4.0f), M8 + pl.M(4.0f), M9 + pl.M(4.0f), paint4);
                canvas.drawLine(M8 - pl.M(4.0f), M9 + pl.M(4.0f), M8 + pl.M(4.0f), M9 - pl.M(4.0f), paint4);
                this.w.set(M8 - pl.M(12.0f), M9 - pl.M(12.0f), M8 + pl.M(12.0f), M9 + pl.M(12.0f));
                canvas.restore();
                canvas.restore();
            }
        }
    }

    public final boolean d() {
        return this.d.i1 && this.p.size() > 0;
    }

    public final void e(u87 u87Var) {
        ArrayList arrayList;
        int i;
        int i2;
        this.b = u87Var.K1;
        this.d = u87Var;
        this.c = u87.B0(u87Var.k);
        ah7.s1(this.b).M0(Long.valueOf(-this.c));
        this.e = -this.c;
        Typeface o = pl.o();
        TextPaint textPaint = this.f;
        textPaint.setTypeface(o);
        textPaint.setTextSize(pl.M(14.0f));
        int i3 = wtb.Zc;
        md2 md2Var = this.a;
        textPaint.setColor(wtb.v0(i3, md2Var.gc));
        this.g = new StaticLayout(qf6.M0(2131752355, null), textPaint, this.d.m1(), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        this.h = r0.getWidth();
        this.i = 0.0f;
        for (int i4 = 0; i4 < this.g.getLineCount(); i4++) {
            this.h = Math.min(this.h, this.g.getLineLeft(i4));
            this.i = Math.max(this.i, this.g.getLineRight(i4));
        }
        this.j = this.g.getHeight();
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.y;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setColor(wtb.v0(wtb.W5, md2Var.gc));
        md2Var.v0 = pl.M(14.66f) + this.j;
        int i5 = 0;
        while (true) {
            arrayList = this.p;
            if (i5 >= arrayList.size()) {
                break;
            }
            nk1 nk1Var = (nk1) arrayList.get(i5);
            int i6 = 0;
            while (true) {
                ImageReceiver[] imageReceiverArr = nk1Var.c;
                if (i6 < imageReceiverArr.length) {
                    imageReceiverArr[i6].K();
                    i6++;
                }
            }
            i5++;
        }
        arrayList.clear();
        cg7 L0 = ah7.s1(this.b).L0(this.c);
        ArrayList arrayList2 = L0 != null ? new ArrayList(L0.b) : new ArrayList();
        int i7 = 0;
        while (i7 < arrayList2.size()) {
            TLObject tLObject = (TLObject) arrayList2.get(i7);
            if ((tLObject instanceof TLRPC.Chat) && !oe2.r0((TLRPC.Chat) tLObject)) {
                arrayList2.remove(i7);
                i7--;
            }
            i7++;
        }
        boolean z = arrayList2.isEmpty() || (!ygc.h(this.b).p() && arrayList2.size() == 1);
        this.s = z;
        if (!z) {
            int size = arrayList2.size();
            if (!ygc.h(this.b).p() && L0.c > 0) {
                size = Math.min(size - 1, ah7.s1(this.b).n4.a2.f());
            }
            int min = Math.min(size, 10);
            for (int i8 = 0; i8 < min; i8++) {
                arrayList.add(new nk1(md2Var, (TLObject) arrayList2.get(i8)));
            }
            if (min < arrayList2.size()) {
                arrayList.add(new nk1(md2Var, new TLObject[]{(min < 0 || min >= arrayList2.size()) ? null : (TLObject) arrayList2.get(min), (min < 0 || (i2 = min + 1) >= arrayList2.size()) ? null : (TLObject) arrayList2.get(i2), (min < 0 || (i = min + 2) >= arrayList2.size()) ? null : (TLObject) arrayList2.get(i)}, (arrayList2.size() + L0.c) - min));
            }
        }
        if (this.u == null) {
            nqb nqbVar = new nqb(qf6.M0(this.c > 0 ? 2131745032 : 2131745030, null), 14.0f, pl.o());
            nqbVar.o = true;
            this.u = nqbVar;
        }
        if (d()) {
            md2Var.v0 = pl.M(144.0f) + md2Var.v0;
            this.k.setColor(wtb.v0(wtb.ra, md2Var.gc));
        }
        float size2 = ((arrayList.size() - 1) * pl.M(9.0f)) + (arrayList.size() * this.m);
        this.o = size2;
        this.n = Utilities.i(this.n, size2, 0.0f);
    }
}
