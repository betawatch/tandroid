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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class s7a extends mt3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public float R = 1.0f;
    public final boolean S = wc6.e(8200);
    public final OvershootInterpolator T = new OvershootInterpolator(3.0f);
    public final /* synthetic */ t7a U;

    public s7a(t7a t7aVar) {
        this.U = t7aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c3  */
    @Override // mt3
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
                this.R = (t1f.a((-((view.getY() - this.U.getHeight()) + this.U.getPaddingBottom())) / view.getHeight(), 0.0f, 1.0f) * 0.75f) + 0.25f;
            }
        }
        t7a t7aVar = this.U;
        boolean z2 = true;
        boolean z3 = t7aVar.n3.a0 == 13 || this.R < 1.0f || t7aVar.d0() || this.P.size() <= 4 || !this.S || this.U.n3.g() || (i3 = this.U.n3.a0) == 4 || i3 == 6;
        if (!z3) {
            if (this.U.n3.R1 > 0) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                r8a r8aVar = this.U.n3;
                if (elapsedRealtime - r8aVar.R1 < r8aVar.e()) {
                    z = true;
                    for (int i4 = 0; i4 < this.P.size(); i4++) {
                        a8a a8aVar = (a8a) this.P.get(i4);
                        if (a8aVar.O != 0.0f || a8aVar.T != 0.0f || a8aVar.J != null || a8aVar.getTranslationX() != 0.0f || a8aVar.getTranslationY() != 0.0f || a8aVar.getAlpha() != 1.0f) {
                            break;
                        }
                        if (z) {
                            int i5 = a8aVar.c;
                            r8a r8aVar2 = this.U.n3;
                            if (i5 > r8aVar2.P1 && i5 < r8aVar2.Q1) {
                                break;
                            }
                        }
                        if (a8aVar.R) {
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
        float f2 = an5.b ? 1.0f : f;
        if (!z2 && !an5.e) {
            super.a(canvas, j, i, i2, f2);
            return;
        }
        i(System.currentTimeMillis());
        d(canvas, f2);
        k();
    }

    @Override // mt3
    public final void b(Canvas canvas, Bitmap bitmap, Paint paint) {
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
    }

    @Override // mt3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            a8a a8aVar = (a8a) arrayList.get(i);
            if (!a8aVar.b) {
                if (a8aVar.a) {
                    a8aVar.F.setBounds(a8aVar.G);
                    a8aVar.F.draw(canvas);
                } else {
                    ImageReceiver imageReceiver = a8aVar.r;
                    if (imageReceiver != null) {
                        imageReceiver.h(canvas, a8aVar.f[this.L]);
                    }
                }
            }
            i++;
        }
    }

    @Override // mt3
    public final void d(Canvas canvas, float f) {
        Drawable drawable;
        int i;
        r8a r8aVar = this.U.n3;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            int i2 = 0;
            float f2 = f;
            int i3 = 0;
            while (i3 < this.P.size()) {
                a8a a8aVar = (a8a) this.P.get(i3);
                if (!a8aVar.b) {
                    float scaleX = a8aVar.getScaleX();
                    int i4 = r8aVar.a0;
                    if (i4 == 13) {
                        scaleX *= 0.87f;
                    }
                    float f3 = a8aVar.O;
                    if (f3 != 0.0f || (a8aVar.T > 0.0f && i4 != 3 && i4 != 4)) {
                        scaleX *= ((1.0f - Math.max((i4 == 3 || i4 == 4) ? 1.0f : a8aVar.T * 0.7f, f3)) * 0.2f) + 0.8f;
                    }
                    int i5 = (r8aVar.R1 <= 0 || SystemClock.elapsedRealtime() - r8aVar.R1 >= r8aVar.e()) ? i2 : 1;
                    if (i5 == 0 || r8aVar.P1 < 0 || r8aVar.Q1 < 0 || r8aVar.R1 <= 0) {
                        f2 *= a8aVar.getAlpha();
                    } else {
                        int S = RecyclerView.S(a8aVar);
                        int i6 = r8aVar.P1;
                        int i7 = S - i6;
                        int i8 = r8aVar.Q1 - i6;
                        if (i7 >= 0 && i7 < i8) {
                            float a = t1f.a((SystemClock.elapsedRealtime() - r8aVar.R1) / r8aVar.d(), 0.0f, 1.0f);
                            float f4 = i7;
                            float f5 = i8;
                            float f6 = f5 / 4.0f;
                            float s = ul.s(a, f4, f5, f6);
                            scaleX *= (this.T.getInterpolation(ul.s(a, f4, f5, f6)) * 0.5f) + 0.5f;
                            f2 = s;
                        }
                    }
                    Rect rect = ul.Q;
                    rect.set(a8aVar.getPaddingLeft() + ((int) a8aVar.getX()), a8aVar.getPaddingTop(), (a8aVar.getWidth() + ((int) a8aVar.getX())) - a8aVar.getPaddingRight(), a8aVar.getHeight() - a8aVar.getPaddingBottom());
                    if (!r8aVar.y1 && i5 == 0) {
                        rect.offset(i2, (int) a8aVar.getTranslationY());
                    }
                    if (a8aVar.a) {
                        drawable = r8aVar.getPremiumStar();
                        int i9 = r8aVar.a0;
                        if (i9 == 5 || i9 == 10 || i9 == 9 || i9 == 7) {
                            rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                        }
                        drawable.setBounds(rect);
                        drawable.setAlpha(yt7.d4);
                    } else if (a8aVar.s || a8aVar.R) {
                        ImageReceiver imageReceiver = a8aVar.h;
                        if (imageReceiver != null) {
                            imageReceiver.j0(rect);
                        }
                        drawable = null;
                    } else if ((a8aVar.e != null || r8aVar.a0 == 13) && !a8aVar.b && (drawable = a8aVar.F) != null) {
                        drawable.setAlpha(yt7.d4);
                        drawable.setBounds(rect);
                    }
                    PorterDuffColorFilter porterDuffColorFilter = r8aVar.l1;
                    if (porterDuffColorFilter != null) {
                        Drawable drawable2 = a8aVar.F;
                        if (drawable2 instanceof jm) {
                            drawable2.setColorFilter(porterDuffColorFilter);
                        }
                    }
                    float f7 = this.R;
                    a8aVar.P = f7;
                    a8aVar.Q = i3;
                    if (scaleX != 1.0f || f7 < 1.0f) {
                        canvas.save();
                        float f8 = a8aVar.T;
                        if (f8 > 1.0f && (i = r8aVar.a0) != 3 && i != 4 && i != 6) {
                            float T1 = ul.T1(1.0f, 0.85f, f8);
                            canvas.scale(T1, T1, rect.centerX(), rect.centerY());
                        }
                        int i10 = r8aVar.a0;
                        if (i10 == 6 || i10 == 13 || i10 == 14) {
                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                        } else {
                            a8aVar.getHeight();
                            float f9 = this.R;
                            if (f9 < 1.0f) {
                                canvas.scale(1.0f, f9, 0.0f, 0.0f);
                                canvas.skew((1.0f - this.R) * (1.0f - ((i3 * 2.0f) / this.P.size())), 0.0f);
                            }
                        }
                        m(canvas, drawable, a8aVar, f2);
                        canvas.restore();
                    } else {
                        m(canvas, drawable, a8aVar, f2);
                    }
                }
                i3++;
                i2 = 0;
            }
            canvas.restore();
        }
    }

    @Override // mt3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.U.n3.i0.invalidate();
                return;
            }
            ur5 ur5Var = ((a8a) arrayList.get(i)).f[this.L];
            if (ur5Var != null) {
                ur5Var.c();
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
    @Override // mt3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(long j) {
        int i;
        int i2;
        float f;
        int i3;
        ur5[] ur5VarArr;
        float alpha;
        ImageReceiver imageReceiver;
        Rect rect;
        int i4;
        Drawable premiumStar;
        r8a r8aVar = this.U.n3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.P.size()) {
            a8a a8aVar = (a8a) this.P.get(i6);
            boolean z = a8aVar.b;
            ur5[] ur5VarArr2 = a8aVar.f;
            if (!z) {
                if (a8aVar.a) {
                    premiumStar = r8aVar.getPremiumStar();
                    int i7 = r8aVar.a0;
                    float f2 = (i7 == 5 || i7 == 10 || i7 == 9 || i7 == 7) ? 1.3f : 1.0f;
                    float f3 = a8aVar.O;
                    if (f3 != 0.0f || a8aVar.T > 0.0f) {
                        f2 *= ((1.0f - Math.max(a8aVar.T * 0.8f, f3)) * 0.2f) + 0.8f;
                    }
                    if (premiumStar != null) {
                        premiumStar.setAlpha(yt7.d4);
                        int width = (a8aVar.getWidth() - a8aVar.getPaddingLeft()) - a8aVar.getPaddingRight();
                        int height = (a8aVar.getHeight() - a8aVar.getPaddingTop()) - a8aVar.getPaddingBottom();
                        Rect rect2 = ul.Q;
                        float f4 = width / 2.0f;
                        float f5 = height / 2.0f;
                        rect2.set((int) ((a8aVar.getWidth() / 2.0f) - ((a8aVar.getScaleX() * f4) * f2)), (int) ((a8aVar.getHeight() / 2.0f) - ((a8aVar.getScaleY() * f5) * f2)), (int) ((a8aVar.getScaleX() * f4 * f2) + (a8aVar.getWidth() / 2.0f)), (int) ((a8aVar.getScaleY() * f5 * f2) + (a8aVar.getHeight() / 2.0f)));
                        rect2.offset(a8aVar.getLeft() - this.O, i5);
                        Rect rect3 = a8aVar.G;
                        if (rect3 == null) {
                            rect3 = new Rect();
                            a8aVar.G = rect3;
                        }
                        rect3.set(rect2);
                        a8aVar.setDrawable(premiumStar);
                        arrayList.add(a8aVar);
                    }
                } else {
                    if (r8aVar.R1 <= 0) {
                        f = 4.0f;
                    } else if (SystemClock.elapsedRealtime() - r8aVar.R1 >= r8aVar.e()) {
                        f = 4.0f;
                    } else if (r8aVar.P1 < 0 || r8aVar.Q1 < 0 || r8aVar.R1 <= 0) {
                        i3 = i6;
                        f = 4.0f;
                        ur5VarArr = ur5VarArr2;
                        alpha = a8aVar.getAlpha() * 1.0f;
                        if (!a8aVar.s || a8aVar.R) {
                            imageReceiver = a8aVar.h;
                            imageReceiver.setAlpha(alpha);
                        } else {
                            if (a8aVar.e != null) {
                                Drawable drawable = a8aVar.F;
                                jm jmVar = drawable instanceof jm ? (jm) drawable : null;
                                if (jmVar != null && (imageReceiver = jmVar.k) != null) {
                                    jmVar.setAlpha((int) (alpha * 255.0f));
                                    a8aVar.setDrawable(jmVar);
                                    a8aVar.F.setColorFilter(r8aVar.l1);
                                }
                            }
                            i2 = i3;
                            i = 0;
                            i6 = i2 + 1;
                            i5 = i;
                        }
                        imageReceiver.S((r8aVar.M1 || (r8aVar.N1 && a8aVar.M)) ? false : true);
                        if (a8aVar.M) {
                            imageReceiver.q0(ul.M(f));
                        } else {
                            imageReceiver.q0(0);
                        }
                        int i8 = this.L;
                        ur5 Q = imageReceiver.Q(ur5VarArr[i8], i8);
                        ur5VarArr[i8] = Q;
                        Q.c = j;
                        a8aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                            a8aVar.r.y().R(j);
                        }
                        if (a8aVar.r.m() != null) {
                            a8aVar.r.m().D(j);
                        }
                        a8aVar.getWidth();
                        a8aVar.getPaddingLeft();
                        a8aVar.getPaddingRight();
                        a8aVar.getHeight();
                        a8aVar.getPaddingTop();
                        a8aVar.getPaddingBottom();
                        rect = ul.Q;
                        rect.set(a8aVar.getPaddingLeft(), a8aVar.getPaddingTop(), a8aVar.getWidth() - a8aVar.getPaddingRight(), a8aVar.getHeight() - a8aVar.getPaddingBottom());
                        if (a8aVar.M && (i4 = r8aVar.a0) != 3 && i4 != 4) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((a8aVar.getLeft() + ((int) a8aVar.getTranslationX())) - this.O, 0);
                        ur5VarArr[i8].d(rect);
                        a8aVar.P = 1.0f;
                        i2 = i3;
                        a8aVar.Q = i2;
                        arrayList.add(a8aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    } else {
                        int S = RecyclerView.S(a8aVar);
                        int i9 = r8aVar.P1;
                        int i10 = S - i9;
                        int i11 = r8aVar.Q1 - i9;
                        if (i10 < 0 || i10 >= i11) {
                            i3 = i6;
                            f = 4.0f;
                            ur5VarArr = ur5VarArr2;
                            alpha = 1.0f;
                        } else {
                            f = 4.0f;
                            ur5VarArr = ur5VarArr2;
                            i3 = i6;
                            float a = t1f.a((SystemClock.elapsedRealtime() - r8aVar.R1) / r8aVar.d(), 0.0f, 1.0f);
                            float f6 = i10;
                            float f7 = i11;
                            float f8 = f7 / 4.0f;
                            float s = ul.s(a, f6, f7, f8);
                            this.T.getInterpolation(ul.s(a, f6, f7, f8));
                            alpha = s * 1.0f;
                        }
                        if (a8aVar.s) {
                        }
                        imageReceiver = a8aVar.h;
                        imageReceiver.setAlpha(alpha);
                        imageReceiver.S((r8aVar.M1 || (r8aVar.N1 && a8aVar.M)) ? false : true);
                        if (a8aVar.M) {
                        }
                        int i82 = this.L;
                        ur5 Q2 = imageReceiver.Q(ur5VarArr[i82], i82);
                        ur5VarArr[i82] = Q2;
                        Q2.c = j;
                        a8aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                        }
                        if (a8aVar.r.m() != null) {
                        }
                        a8aVar.getWidth();
                        a8aVar.getPaddingLeft();
                        a8aVar.getPaddingRight();
                        a8aVar.getHeight();
                        a8aVar.getPaddingTop();
                        a8aVar.getPaddingBottom();
                        rect = ul.Q;
                        rect.set(a8aVar.getPaddingLeft(), a8aVar.getPaddingTop(), a8aVar.getWidth() - a8aVar.getPaddingRight(), a8aVar.getHeight() - a8aVar.getPaddingBottom());
                        if (a8aVar.M) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((a8aVar.getLeft() + ((int) a8aVar.getTranslationX())) - this.O, 0);
                        ur5VarArr[i82].d(rect);
                        a8aVar.P = 1.0f;
                        i2 = i3;
                        a8aVar.Q = i2;
                        arrayList.add(a8aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    }
                    i3 = i6;
                    ur5VarArr = ur5VarArr2;
                    alpha = a8aVar.getAlpha() * 1.0f;
                    if (a8aVar.s) {
                    }
                    imageReceiver = a8aVar.h;
                    imageReceiver.setAlpha(alpha);
                    imageReceiver.S((r8aVar.M1 || (r8aVar.N1 && a8aVar.M)) ? false : true);
                    if (a8aVar.M) {
                    }
                    int i822 = this.L;
                    ur5 Q22 = imageReceiver.Q(ur5VarArr[i822], i822);
                    ur5VarArr[i822] = Q22;
                    Q22.c = j;
                    a8aVar.r = imageReceiver;
                    if (imageReceiver.y() != null) {
                    }
                    if (a8aVar.r.m() != null) {
                    }
                    a8aVar.getWidth();
                    a8aVar.getPaddingLeft();
                    a8aVar.getPaddingRight();
                    a8aVar.getHeight();
                    a8aVar.getPaddingTop();
                    a8aVar.getPaddingBottom();
                    rect = ul.Q;
                    rect.set(a8aVar.getPaddingLeft(), a8aVar.getPaddingTop(), a8aVar.getWidth() - a8aVar.getPaddingRight(), a8aVar.getHeight() - a8aVar.getPaddingBottom());
                    if (a8aVar.M) {
                    }
                    i = 0;
                    rect.offset((a8aVar.getLeft() + ((int) a8aVar.getTranslationX())) - this.O, 0);
                    ur5VarArr[i822].d(rect);
                    a8aVar.P = 1.0f;
                    i2 = i3;
                    a8aVar.Q = i2;
                    arrayList.add(a8aVar);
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

    public final void m(Canvas canvas, Drawable drawable, a8a a8aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.U.n3.l1);
        } else if ((a8aVar.s || a8aVar.R) && a8aVar.h != null) {
            canvas.save();
            ImageReceiver imageReceiver = a8aVar.h;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), a8aVar.h.x());
            a8aVar.h.setAlpha(f);
            a8aVar.h.h(canvas, null);
            canvas.restore();
        }
    }
}
