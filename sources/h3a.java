// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class h3a extends ns3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public float R = 1.0f;
    public final boolean S = ga6.e(8200);
    public final OvershootInterpolator T = new OvershootInterpolator(3.0f);
    public final /* synthetic */ i3a U;

    public h3a(i3a i3aVar) {
        this.U = i3aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c3  */
    @Override // ns3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        boolean z;
        int i3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        this.R = 1.0f;
        if (!arrayList.isEmpty()) {
            View view = (View) this.P.get(0);
            if (view.getY() > (this.U.getHeight() - this.U.getPaddingBottom()) - view.getHeight()) {
                this.R = (owe.a((-((view.getY() - this.U.getHeight()) + this.U.getPaddingBottom())) / view.getHeight(), 0.0f, 1.0f) * 0.75f) + 0.25f;
            }
        }
        i3a i3aVar = this.U;
        boolean z2 = true;
        boolean z3 = i3aVar.m3.a0 == 13 || this.R < 1.0f || i3aVar.d0() || this.P.size() <= 4 || !this.S || this.U.m3.g() || (i3 = this.U.m3.a0) == 4 || i3 == 6;
        if (!z3) {
            if (this.U.m3.R1 > 0) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                g4a g4aVar = this.U.m3;
                if (elapsedRealtime - g4aVar.R1 < g4aVar.e()) {
                    z = true;
                    for (int i4 = 0; i4 < this.P.size(); i4++) {
                        p3a p3aVar = (p3a) this.P.get(i4);
                        if (p3aVar.O != 0.0f || p3aVar.T != 0.0f || p3aVar.J != null || p3aVar.getTranslationX() != 0.0f || p3aVar.getTranslationY() != 0.0f || p3aVar.getAlpha() != 1.0f) {
                            break;
                        }
                        if (z) {
                            int i5 = p3aVar.c;
                            g4a g4aVar2 = this.U.m3;
                            if (i5 > g4aVar2.P1 && i5 < g4aVar2.Q1) {
                                break;
                            }
                        }
                        if (p3aVar.R) {
                            break;
                        }
                    }
                }
            }
            z = false;
            while (i4 < this.P.size()) {
            }
        }
        z2 = z3;
        float f2 = lk5.b ? 1.0f : f;
        if (!z2 && !lk5.e) {
            super.a(canvas, j, i, i2, f2);
            return;
        }
        i(System.currentTimeMillis());
        d(canvas, f2);
        k();
    }

    @Override // ns3
    public final void b(Canvas canvas, Bitmap bitmap, Paint paint) {
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
    }

    @Override // ns3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            p3a p3aVar = (p3a) arrayList.get(i);
            if (!p3aVar.b) {
                if (p3aVar.a) {
                    p3aVar.F.setBounds(p3aVar.G);
                    p3aVar.F.draw(canvas);
                } else {
                    ImageReceiver imageReceiver = p3aVar.r;
                    if (imageReceiver != null) {
                        imageReceiver.h(canvas, p3aVar.f[this.L]);
                    }
                }
            }
            i++;
        }
    }

    @Override // ns3
    public final void d(Canvas canvas, float f) {
        Drawable drawable;
        int i;
        g4a g4aVar = this.U.m3;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            int i2 = 0;
            float f2 = f;
            int i3 = 0;
            while (i3 < this.P.size()) {
                p3a p3aVar = (p3a) this.P.get(i3);
                if (!p3aVar.b) {
                    float scaleX = p3aVar.getScaleX();
                    int i4 = g4aVar.a0;
                    if (i4 == 13) {
                        scaleX *= 0.87f;
                    }
                    float f3 = p3aVar.O;
                    if (f3 != 0.0f || (p3aVar.T > 0.0f && i4 != 3 && i4 != 4)) {
                        scaleX *= ((1.0f - Math.max((i4 == 3 || i4 == 4) ? 1.0f : p3aVar.T * 0.7f, f3)) * 0.2f) + 0.8f;
                    }
                    int i5 = (g4aVar.R1 <= 0 || SystemClock.elapsedRealtime() - g4aVar.R1 >= g4aVar.e()) ? i2 : 1;
                    if (i5 == 0 || g4aVar.P1 < 0 || g4aVar.Q1 < 0 || g4aVar.R1 <= 0) {
                        f2 *= p3aVar.getAlpha();
                    } else {
                        int S = RecyclerView.S(p3aVar);
                        int i6 = g4aVar.P1;
                        int i7 = S - i6;
                        int i8 = g4aVar.Q1 - i6;
                        if (i7 >= 0 && i7 < i8) {
                            float a = owe.a((SystemClock.elapsedRealtime() - g4aVar.R1) / g4aVar.d(), 0.0f, 1.0f);
                            float f4 = i7;
                            float f5 = i8;
                            float f6 = f5 / 4.0f;
                            float s = hm.s(a, f4, f5, f6);
                            scaleX *= (this.T.getInterpolation(hm.s(a, f4, f5, f6)) * 0.5f) + 0.5f;
                            f2 = s;
                        }
                    }
                    Rect rect = hm.Q;
                    rect.set(p3aVar.getPaddingLeft() + ((int) p3aVar.getX()), p3aVar.getPaddingTop(), (p3aVar.getWidth() + ((int) p3aVar.getX())) - p3aVar.getPaddingRight(), p3aVar.getHeight() - p3aVar.getPaddingBottom());
                    if (!g4aVar.y1 && i5 == 0) {
                        rect.offset(i2, (int) p3aVar.getTranslationY());
                    }
                    if (p3aVar.a) {
                        drawable = g4aVar.getPremiumStar();
                        int i9 = g4aVar.a0;
                        if (i9 == 5 || i9 == 10 || i9 == 9 || i9 == 7) {
                            rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                        }
                        drawable.setBounds(rect);
                        drawable.setAlpha(op7.d4);
                    } else if (p3aVar.s || p3aVar.R) {
                        ImageReceiver imageReceiver = p3aVar.h;
                        if (imageReceiver != null) {
                            imageReceiver.j0(rect);
                        }
                        drawable = null;
                    } else if ((p3aVar.e != null || g4aVar.a0 == 13) && !p3aVar.b && (drawable = p3aVar.F) != null) {
                        drawable.setAlpha(op7.d4);
                        drawable.setBounds(rect);
                    }
                    PorterDuffColorFilter porterDuffColorFilter = g4aVar.l1;
                    if (porterDuffColorFilter != null) {
                        Drawable drawable2 = p3aVar.F;
                        if (drawable2 instanceof wm) {
                            drawable2.setColorFilter(porterDuffColorFilter);
                        }
                    }
                    float f7 = this.R;
                    p3aVar.P = f7;
                    p3aVar.Q = i3;
                    if (scaleX != 1.0f || f7 < 1.0f) {
                        canvas.save();
                        float f8 = p3aVar.T;
                        if (f8 > 1.0f && (i = g4aVar.a0) != 3 && i != 4 && i != 6) {
                            float R1 = hm.R1(1.0f, 0.85f, f8);
                            canvas.scale(R1, R1, rect.centerX(), rect.centerY());
                        }
                        int i10 = g4aVar.a0;
                        if (i10 == 6 || i10 == 13 || i10 == 14) {
                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                        } else {
                            p3aVar.getHeight();
                            float f9 = this.R;
                            if (f9 < 1.0f) {
                                canvas.scale(1.0f, f9, 0.0f, 0.0f);
                                canvas.skew((1.0f - this.R) * (1.0f - ((i3 * 2.0f) / this.P.size())), 0.0f);
                            }
                        }
                        m(canvas, drawable, p3aVar, f2);
                        canvas.restore();
                    } else {
                        m(canvas, drawable, p3aVar, f2);
                    }
                }
                i3++;
                i2 = 0;
            }
            canvas.restore();
        }
    }

    @Override // ns3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.U.m3.i0.invalidate();
                return;
            }
            gp5 gp5Var = ((p3a) arrayList.get(i)).f[this.L];
            if (gp5Var != null) {
                gp5Var.c();
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01c9  */
    @Override // ns3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(long j) {
        int i;
        int i2;
        float f;
        int i3;
        gp5[] gp5VarArr;
        float alpha;
        ImageReceiver imageReceiver;
        Rect rect;
        int i4;
        Drawable premiumStar;
        g4a g4aVar = this.U.m3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.P.size()) {
            p3a p3aVar = (p3a) this.P.get(i6);
            boolean z = p3aVar.b;
            gp5[] gp5VarArr2 = p3aVar.f;
            if (!z) {
                if (p3aVar.a) {
                    premiumStar = g4aVar.getPremiumStar();
                    int i7 = g4aVar.a0;
                    float f2 = (i7 == 5 || i7 == 10 || i7 == 9 || i7 == 7) ? 1.3f : 1.0f;
                    float f3 = p3aVar.O;
                    if (f3 != 0.0f || p3aVar.T > 0.0f) {
                        f2 *= ((1.0f - Math.max(p3aVar.T * 0.8f, f3)) * 0.2f) + 0.8f;
                    }
                    if (premiumStar != null) {
                        premiumStar.setAlpha(op7.d4);
                        int width = (p3aVar.getWidth() - p3aVar.getPaddingLeft()) - p3aVar.getPaddingRight();
                        int height = (p3aVar.getHeight() - p3aVar.getPaddingTop()) - p3aVar.getPaddingBottom();
                        Rect rect2 = hm.Q;
                        float f4 = width / 2.0f;
                        float f5 = height / 2.0f;
                        rect2.set((int) ((p3aVar.getWidth() / 2.0f) - ((p3aVar.getScaleX() * f4) * f2)), (int) ((p3aVar.getHeight() / 2.0f) - ((p3aVar.getScaleY() * f5) * f2)), (int) ((p3aVar.getScaleX() * f4 * f2) + (p3aVar.getWidth() / 2.0f)), (int) ((p3aVar.getScaleY() * f5 * f2) + (p3aVar.getHeight() / 2.0f)));
                        rect2.offset(p3aVar.getLeft() - this.O, i5);
                        Rect rect3 = p3aVar.G;
                        if (rect3 == null) {
                            rect3 = new Rect();
                            p3aVar.G = rect3;
                        }
                        rect3.set(rect2);
                        p3aVar.setDrawable(premiumStar);
                        arrayList.add(p3aVar);
                    }
                } else {
                    if (g4aVar.R1 <= 0) {
                        f = 4.0f;
                    } else if (SystemClock.elapsedRealtime() - g4aVar.R1 >= g4aVar.e()) {
                        f = 4.0f;
                    } else if (g4aVar.P1 < 0 || g4aVar.Q1 < 0 || g4aVar.R1 <= 0) {
                        i3 = i6;
                        f = 4.0f;
                        gp5VarArr = gp5VarArr2;
                        alpha = p3aVar.getAlpha() * 1.0f;
                        if (!p3aVar.s || p3aVar.R) {
                            imageReceiver = p3aVar.h;
                            imageReceiver.setAlpha(alpha);
                        } else {
                            if (p3aVar.e != null) {
                                Drawable drawable = p3aVar.F;
                                wm wmVar = drawable instanceof wm ? (wm) drawable : null;
                                if (wmVar != null && (imageReceiver = wmVar.k) != null) {
                                    wmVar.setAlpha((int) (alpha * 255.0f));
                                    p3aVar.setDrawable(wmVar);
                                    p3aVar.F.setColorFilter(g4aVar.l1);
                                }
                            }
                            i2 = i3;
                            i = 0;
                            i6 = i2 + 1;
                            i5 = i;
                        }
                        imageReceiver.S((g4aVar.M1 || (g4aVar.N1 && p3aVar.M)) ? false : true);
                        if (p3aVar.M) {
                            imageReceiver.q0(hm.L(f));
                        } else {
                            imageReceiver.q0(0);
                        }
                        int i8 = this.L;
                        gp5 Q = imageReceiver.Q(gp5VarArr[i8], i8);
                        gp5VarArr[i8] = Q;
                        Q.c = j;
                        p3aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                            p3aVar.r.y().Q(j);
                        }
                        if (p3aVar.r.m() != null) {
                            p3aVar.r.m().D(j);
                        }
                        p3aVar.getWidth();
                        p3aVar.getPaddingLeft();
                        p3aVar.getPaddingRight();
                        p3aVar.getHeight();
                        p3aVar.getPaddingTop();
                        p3aVar.getPaddingBottom();
                        rect = hm.Q;
                        rect.set(p3aVar.getPaddingLeft(), p3aVar.getPaddingTop(), p3aVar.getWidth() - p3aVar.getPaddingRight(), p3aVar.getHeight() - p3aVar.getPaddingBottom());
                        if (p3aVar.M && (i4 = g4aVar.a0) != 3 && i4 != 4) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((p3aVar.getLeft() + ((int) p3aVar.getTranslationX())) - this.O, 0);
                        gp5VarArr[i8].d(rect);
                        p3aVar.P = 1.0f;
                        i2 = i3;
                        p3aVar.Q = i2;
                        arrayList.add(p3aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    } else {
                        int S = RecyclerView.S(p3aVar);
                        int i9 = g4aVar.P1;
                        int i10 = S - i9;
                        int i11 = g4aVar.Q1 - i9;
                        if (i10 < 0 || i10 >= i11) {
                            i3 = i6;
                            f = 4.0f;
                            gp5VarArr = gp5VarArr2;
                            alpha = 1.0f;
                        } else {
                            f = 4.0f;
                            gp5VarArr = gp5VarArr2;
                            i3 = i6;
                            float a = owe.a((SystemClock.elapsedRealtime() - g4aVar.R1) / g4aVar.d(), 0.0f, 1.0f);
                            float f6 = i10;
                            float f7 = i11;
                            float f8 = f7 / 4.0f;
                            float s = hm.s(a, f6, f7, f8);
                            this.T.getInterpolation(hm.s(a, f6, f7, f8));
                            alpha = s * 1.0f;
                        }
                        if (p3aVar.s) {
                        }
                        imageReceiver = p3aVar.h;
                        imageReceiver.setAlpha(alpha);
                        imageReceiver.S((g4aVar.M1 || (g4aVar.N1 && p3aVar.M)) ? false : true);
                        if (p3aVar.M) {
                        }
                        int i82 = this.L;
                        gp5 Q2 = imageReceiver.Q(gp5VarArr[i82], i82);
                        gp5VarArr[i82] = Q2;
                        Q2.c = j;
                        p3aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                        }
                        if (p3aVar.r.m() != null) {
                        }
                        p3aVar.getWidth();
                        p3aVar.getPaddingLeft();
                        p3aVar.getPaddingRight();
                        p3aVar.getHeight();
                        p3aVar.getPaddingTop();
                        p3aVar.getPaddingBottom();
                        rect = hm.Q;
                        rect.set(p3aVar.getPaddingLeft(), p3aVar.getPaddingTop(), p3aVar.getWidth() - p3aVar.getPaddingRight(), p3aVar.getHeight() - p3aVar.getPaddingBottom());
                        if (p3aVar.M) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((p3aVar.getLeft() + ((int) p3aVar.getTranslationX())) - this.O, 0);
                        gp5VarArr[i82].d(rect);
                        p3aVar.P = 1.0f;
                        i2 = i3;
                        p3aVar.Q = i2;
                        arrayList.add(p3aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    }
                    i3 = i6;
                    gp5VarArr = gp5VarArr2;
                    alpha = p3aVar.getAlpha() * 1.0f;
                    if (p3aVar.s) {
                    }
                    imageReceiver = p3aVar.h;
                    imageReceiver.setAlpha(alpha);
                    imageReceiver.S((g4aVar.M1 || (g4aVar.N1 && p3aVar.M)) ? false : true);
                    if (p3aVar.M) {
                    }
                    int i822 = this.L;
                    gp5 Q22 = imageReceiver.Q(gp5VarArr[i822], i822);
                    gp5VarArr[i822] = Q22;
                    Q22.c = j;
                    p3aVar.r = imageReceiver;
                    if (imageReceiver.y() != null) {
                    }
                    if (p3aVar.r.m() != null) {
                    }
                    p3aVar.getWidth();
                    p3aVar.getPaddingLeft();
                    p3aVar.getPaddingRight();
                    p3aVar.getHeight();
                    p3aVar.getPaddingTop();
                    p3aVar.getPaddingBottom();
                    rect = hm.Q;
                    rect.set(p3aVar.getPaddingLeft(), p3aVar.getPaddingTop(), p3aVar.getWidth() - p3aVar.getPaddingRight(), p3aVar.getHeight() - p3aVar.getPaddingBottom());
                    if (p3aVar.M) {
                    }
                    i = 0;
                    rect.offset((p3aVar.getLeft() + ((int) p3aVar.getTranslationX())) - this.O, 0);
                    gp5VarArr[i822].d(rect);
                    p3aVar.P = 1.0f;
                    i2 = i3;
                    p3aVar.Q = i2;
                    arrayList.add(p3aVar);
                    i6 = i2 + 1;
                    i5 = i;
                }
            }
            i = i5;
            i2 = i6;
            i6 = i2 + 1;
            i5 = i;
        }
    }

    public final void m(Canvas canvas, Drawable drawable, p3a p3aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.U.m3.l1);
        } else if ((p3aVar.s || p3aVar.R) && p3aVar.h != null) {
            canvas.save();
            ImageReceiver imageReceiver = p3aVar.h;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), p3aVar.h.x());
            p3aVar.h.setAlpha(f);
            p3aVar.h.h(canvas, null);
            canvas.restore();
        }
    }
}
