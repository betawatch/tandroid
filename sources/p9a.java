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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class p9a extends fu3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public float R = 1.0f;
    public final boolean S = bf6.e(8200);
    public final OvershootInterpolator T = new OvershootInterpolator(3.0f);
    public final /* synthetic */ q9a U;

    public p9a(q9a q9aVar) {
        this.U = q9aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c3  */
    @Override // fu3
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
                this.R = (q4f.a((-((view.getY() - this.U.getHeight()) + this.U.getPaddingBottom())) / view.getHeight(), 0.0f, 1.0f) * 0.75f) + 0.25f;
            }
        }
        q9a q9aVar = this.U;
        boolean z2 = true;
        boolean z3 = q9aVar.n3.a0 == 13 || this.R < 1.0f || q9aVar.e0() || this.P.size() <= 4 || !this.S || this.U.n3.g() || (i3 = this.U.n3.a0) == 4 || i3 == 6;
        if (!z3) {
            if (this.U.n3.R1 > 0) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                paa paaVar = this.U.n3;
                if (elapsedRealtime - paaVar.R1 < paaVar.e()) {
                    z = true;
                    for (int i4 = 0; i4 < this.P.size(); i4++) {
                        x9a x9aVar = (x9a) this.P.get(i4);
                        if (x9aVar.O != 0.0f || x9aVar.T != 0.0f || x9aVar.J != null || x9aVar.getTranslationX() != 0.0f || x9aVar.getTranslationY() != 0.0f || x9aVar.getAlpha() != 1.0f) {
                            break;
                        }
                        if (z) {
                            int i5 = x9aVar.c;
                            paa paaVar2 = this.U.n3;
                            if (i5 > paaVar2.P1 && i5 < paaVar2.Q1) {
                                break;
                            }
                        }
                        if (x9aVar.R) {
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
        float f2 = dp5.b ? 1.0f : f;
        if (!z2 && !dp5.e) {
            super.a(canvas, j, i, i2, f2);
            return;
        }
        i(System.currentTimeMillis());
        d(canvas, f2);
        k();
    }

    @Override // fu3
    public final void b(Canvas canvas, Bitmap bitmap, Paint paint) {
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
    }

    @Override // fu3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            x9a x9aVar = (x9a) arrayList.get(i);
            if (!x9aVar.b) {
                if (x9aVar.a) {
                    x9aVar.F.setBounds(x9aVar.G);
                    x9aVar.F.draw(canvas);
                } else {
                    ImageReceiver imageReceiver = x9aVar.r;
                    if (imageReceiver != null) {
                        imageReceiver.h(canvas, x9aVar.f[this.L]);
                    }
                }
            }
            i++;
        }
    }

    @Override // fu3
    public final void d(Canvas canvas, float f) {
        Drawable drawable;
        int i;
        paa paaVar = this.U.n3;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            int i2 = 0;
            float f2 = f;
            int i3 = 0;
            while (i3 < this.P.size()) {
                x9a x9aVar = (x9a) this.P.get(i3);
                if (!x9aVar.b) {
                    float scaleX = x9aVar.getScaleX();
                    int i4 = paaVar.a0;
                    if (i4 == 13) {
                        scaleX *= 0.87f;
                    }
                    float f3 = x9aVar.O;
                    if (f3 != 0.0f || (x9aVar.T > 0.0f && i4 != 3 && i4 != 4)) {
                        scaleX *= ((1.0f - Math.max((i4 == 3 || i4 == 4) ? 1.0f : x9aVar.T * 0.7f, f3)) * 0.2f) + 0.8f;
                    }
                    int i5 = (paaVar.R1 <= 0 || SystemClock.elapsedRealtime() - paaVar.R1 >= paaVar.e()) ? i2 : 1;
                    if (i5 == 0 || paaVar.P1 < 0 || paaVar.Q1 < 0 || paaVar.R1 <= 0) {
                        f2 *= x9aVar.getAlpha();
                    } else {
                        int T = RecyclerView.T(x9aVar);
                        int i6 = paaVar.P1;
                        int i7 = T - i6;
                        int i8 = paaVar.Q1 - i6;
                        if (i7 >= 0 && i7 < i8) {
                            float a = q4f.a((SystemClock.elapsedRealtime() - paaVar.R1) / paaVar.d(), 0.0f, 1.0f);
                            float f4 = i7;
                            float f5 = i8;
                            float f6 = f5 / 4.0f;
                            float s = bm.s(a, f4, f5, f6);
                            scaleX *= (this.T.getInterpolation(bm.s(a, f4, f5, f6)) * 0.5f) + 0.5f;
                            f2 = s;
                        }
                    }
                    Rect rect = bm.Q;
                    rect.set(x9aVar.getPaddingLeft() + ((int) x9aVar.getX()), x9aVar.getPaddingTop(), (x9aVar.getWidth() + ((int) x9aVar.getX())) - x9aVar.getPaddingRight(), x9aVar.getHeight() - x9aVar.getPaddingBottom());
                    if (!paaVar.y1 && i5 == 0) {
                        rect.offset(i2, (int) x9aVar.getTranslationY());
                    }
                    if (x9aVar.a) {
                        drawable = paaVar.getPremiumStar();
                        int i9 = paaVar.a0;
                        if (i9 == 5 || i9 == 10 || i9 == 9 || i9 == 7) {
                            rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                        }
                        drawable.setBounds(rect);
                        drawable.setAlpha(uv7.d4);
                    } else if (x9aVar.s || x9aVar.R) {
                        ImageReceiver imageReceiver = x9aVar.h;
                        if (imageReceiver != null) {
                            imageReceiver.j0(rect);
                        }
                        drawable = null;
                    } else if ((x9aVar.e != null || paaVar.a0 == 13) && !x9aVar.b && (drawable = x9aVar.F) != null) {
                        drawable.setAlpha(uv7.d4);
                        drawable.setBounds(rect);
                    }
                    PorterDuffColorFilter porterDuffColorFilter = paaVar.l1;
                    if (porterDuffColorFilter != null) {
                        Drawable drawable2 = x9aVar.F;
                        if (drawable2 instanceof qm) {
                            drawable2.setColorFilter(porterDuffColorFilter);
                        }
                    }
                    float f7 = this.R;
                    x9aVar.P = f7;
                    x9aVar.Q = i3;
                    if (scaleX != 1.0f || f7 < 1.0f) {
                        canvas.save();
                        float f8 = x9aVar.T;
                        if (f8 > 1.0f && (i = paaVar.a0) != 3 && i != 4 && i != 6) {
                            float U1 = bm.U1(1.0f, 0.85f, f8);
                            canvas.scale(U1, U1, rect.centerX(), rect.centerY());
                        }
                        int i10 = paaVar.a0;
                        if (i10 == 6 || i10 == 13 || i10 == 14) {
                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                        } else {
                            x9aVar.getHeight();
                            float f9 = this.R;
                            if (f9 < 1.0f) {
                                canvas.scale(1.0f, f9, 0.0f, 0.0f);
                                canvas.skew((1.0f - this.R) * (1.0f - ((i3 * 2.0f) / this.P.size())), 0.0f);
                            }
                        }
                        m(canvas, drawable, x9aVar, f2);
                        canvas.restore();
                    } else {
                        m(canvas, drawable, x9aVar, f2);
                    }
                }
                i3++;
                i2 = 0;
            }
            canvas.restore();
        }
    }

    @Override // fu3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.U.n3.i0.invalidate();
                return;
            }
            xt5 xt5Var = ((x9a) arrayList.get(i)).f[this.L];
            if (xt5Var != null) {
                xt5Var.c();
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
    @Override // fu3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(long j) {
        int i;
        int i2;
        float f;
        int i3;
        xt5[] xt5VarArr;
        float alpha;
        ImageReceiver imageReceiver;
        Rect rect;
        int i4;
        Drawable premiumStar;
        paa paaVar = this.U.n3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.P.size()) {
            x9a x9aVar = (x9a) this.P.get(i6);
            boolean z = x9aVar.b;
            xt5[] xt5VarArr2 = x9aVar.f;
            if (!z) {
                if (x9aVar.a) {
                    premiumStar = paaVar.getPremiumStar();
                    int i7 = paaVar.a0;
                    float f2 = (i7 == 5 || i7 == 10 || i7 == 9 || i7 == 7) ? 1.3f : 1.0f;
                    float f3 = x9aVar.O;
                    if (f3 != 0.0f || x9aVar.T > 0.0f) {
                        f2 *= ((1.0f - Math.max(x9aVar.T * 0.8f, f3)) * 0.2f) + 0.8f;
                    }
                    if (premiumStar != null) {
                        premiumStar.setAlpha(uv7.d4);
                        int width = (x9aVar.getWidth() - x9aVar.getPaddingLeft()) - x9aVar.getPaddingRight();
                        int height = (x9aVar.getHeight() - x9aVar.getPaddingTop()) - x9aVar.getPaddingBottom();
                        Rect rect2 = bm.Q;
                        float f4 = width / 2.0f;
                        float f5 = height / 2.0f;
                        rect2.set((int) ((x9aVar.getWidth() / 2.0f) - ((x9aVar.getScaleX() * f4) * f2)), (int) ((x9aVar.getHeight() / 2.0f) - ((x9aVar.getScaleY() * f5) * f2)), (int) ((x9aVar.getScaleX() * f4 * f2) + (x9aVar.getWidth() / 2.0f)), (int) ((x9aVar.getScaleY() * f5 * f2) + (x9aVar.getHeight() / 2.0f)));
                        rect2.offset(x9aVar.getLeft() - this.O, i5);
                        Rect rect3 = x9aVar.G;
                        if (rect3 == null) {
                            rect3 = new Rect();
                            x9aVar.G = rect3;
                        }
                        rect3.set(rect2);
                        x9aVar.setDrawable(premiumStar);
                        arrayList.add(x9aVar);
                    }
                } else {
                    if (paaVar.R1 <= 0) {
                        f = 4.0f;
                    } else if (SystemClock.elapsedRealtime() - paaVar.R1 >= paaVar.e()) {
                        f = 4.0f;
                    } else if (paaVar.P1 < 0 || paaVar.Q1 < 0 || paaVar.R1 <= 0) {
                        i3 = i6;
                        f = 4.0f;
                        xt5VarArr = xt5VarArr2;
                        alpha = x9aVar.getAlpha() * 1.0f;
                        if (!x9aVar.s || x9aVar.R) {
                            imageReceiver = x9aVar.h;
                            imageReceiver.setAlpha(alpha);
                        } else {
                            if (x9aVar.e != null) {
                                Drawable drawable = x9aVar.F;
                                qm qmVar = drawable instanceof qm ? (qm) drawable : null;
                                if (qmVar != null && (imageReceiver = qmVar.k) != null) {
                                    qmVar.setAlpha((int) (alpha * 255.0f));
                                    x9aVar.setDrawable(qmVar);
                                    x9aVar.F.setColorFilter(paaVar.l1);
                                }
                            }
                            i2 = i3;
                            i = 0;
                            i6 = i2 + 1;
                            i5 = i;
                        }
                        imageReceiver.S((paaVar.M1 || (paaVar.N1 && x9aVar.M)) ? false : true);
                        if (x9aVar.M) {
                            imageReceiver.q0(bm.M(f));
                        } else {
                            imageReceiver.q0(0);
                        }
                        int i8 = this.L;
                        xt5 Q = imageReceiver.Q(xt5VarArr[i8], i8);
                        xt5VarArr[i8] = Q;
                        Q.c = j;
                        x9aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                            x9aVar.r.y().R(j);
                        }
                        if (x9aVar.r.m() != null) {
                            x9aVar.r.m().D(j);
                        }
                        x9aVar.getWidth();
                        x9aVar.getPaddingLeft();
                        x9aVar.getPaddingRight();
                        x9aVar.getHeight();
                        x9aVar.getPaddingTop();
                        x9aVar.getPaddingBottom();
                        rect = bm.Q;
                        rect.set(x9aVar.getPaddingLeft(), x9aVar.getPaddingTop(), x9aVar.getWidth() - x9aVar.getPaddingRight(), x9aVar.getHeight() - x9aVar.getPaddingBottom());
                        if (x9aVar.M && (i4 = paaVar.a0) != 3 && i4 != 4) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((x9aVar.getLeft() + ((int) x9aVar.getTranslationX())) - this.O, 0);
                        xt5VarArr[i8].d(rect);
                        x9aVar.P = 1.0f;
                        i2 = i3;
                        x9aVar.Q = i2;
                        arrayList.add(x9aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    } else {
                        int T = RecyclerView.T(x9aVar);
                        int i9 = paaVar.P1;
                        int i10 = T - i9;
                        int i11 = paaVar.Q1 - i9;
                        if (i10 < 0 || i10 >= i11) {
                            i3 = i6;
                            f = 4.0f;
                            xt5VarArr = xt5VarArr2;
                            alpha = 1.0f;
                        } else {
                            f = 4.0f;
                            xt5VarArr = xt5VarArr2;
                            i3 = i6;
                            float a = q4f.a((SystemClock.elapsedRealtime() - paaVar.R1) / paaVar.d(), 0.0f, 1.0f);
                            float f6 = i10;
                            float f7 = i11;
                            float f8 = f7 / 4.0f;
                            float s = bm.s(a, f6, f7, f8);
                            this.T.getInterpolation(bm.s(a, f6, f7, f8));
                            alpha = s * 1.0f;
                        }
                        if (x9aVar.s) {
                        }
                        imageReceiver = x9aVar.h;
                        imageReceiver.setAlpha(alpha);
                        imageReceiver.S((paaVar.M1 || (paaVar.N1 && x9aVar.M)) ? false : true);
                        if (x9aVar.M) {
                        }
                        int i82 = this.L;
                        xt5 Q2 = imageReceiver.Q(xt5VarArr[i82], i82);
                        xt5VarArr[i82] = Q2;
                        Q2.c = j;
                        x9aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                        }
                        if (x9aVar.r.m() != null) {
                        }
                        x9aVar.getWidth();
                        x9aVar.getPaddingLeft();
                        x9aVar.getPaddingRight();
                        x9aVar.getHeight();
                        x9aVar.getPaddingTop();
                        x9aVar.getPaddingBottom();
                        rect = bm.Q;
                        rect.set(x9aVar.getPaddingLeft(), x9aVar.getPaddingTop(), x9aVar.getWidth() - x9aVar.getPaddingRight(), x9aVar.getHeight() - x9aVar.getPaddingBottom());
                        if (x9aVar.M) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((x9aVar.getLeft() + ((int) x9aVar.getTranslationX())) - this.O, 0);
                        xt5VarArr[i82].d(rect);
                        x9aVar.P = 1.0f;
                        i2 = i3;
                        x9aVar.Q = i2;
                        arrayList.add(x9aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    }
                    i3 = i6;
                    xt5VarArr = xt5VarArr2;
                    alpha = x9aVar.getAlpha() * 1.0f;
                    if (x9aVar.s) {
                    }
                    imageReceiver = x9aVar.h;
                    imageReceiver.setAlpha(alpha);
                    imageReceiver.S((paaVar.M1 || (paaVar.N1 && x9aVar.M)) ? false : true);
                    if (x9aVar.M) {
                    }
                    int i822 = this.L;
                    xt5 Q22 = imageReceiver.Q(xt5VarArr[i822], i822);
                    xt5VarArr[i822] = Q22;
                    Q22.c = j;
                    x9aVar.r = imageReceiver;
                    if (imageReceiver.y() != null) {
                    }
                    if (x9aVar.r.m() != null) {
                    }
                    x9aVar.getWidth();
                    x9aVar.getPaddingLeft();
                    x9aVar.getPaddingRight();
                    x9aVar.getHeight();
                    x9aVar.getPaddingTop();
                    x9aVar.getPaddingBottom();
                    rect = bm.Q;
                    rect.set(x9aVar.getPaddingLeft(), x9aVar.getPaddingTop(), x9aVar.getWidth() - x9aVar.getPaddingRight(), x9aVar.getHeight() - x9aVar.getPaddingBottom());
                    if (x9aVar.M) {
                    }
                    i = 0;
                    rect.offset((x9aVar.getLeft() + ((int) x9aVar.getTranslationX())) - this.O, 0);
                    xt5VarArr[i822].d(rect);
                    x9aVar.P = 1.0f;
                    i2 = i3;
                    x9aVar.Q = i2;
                    arrayList.add(x9aVar);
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

    public final void m(Canvas canvas, Drawable drawable, x9a x9aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.U.n3.l1);
        } else if ((x9aVar.s || x9aVar.R) && x9aVar.h != null) {
            canvas.save();
            ImageReceiver imageReceiver = x9aVar.h;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), x9aVar.h.x());
            x9aVar.h.setAlpha(f);
            x9aVar.h.h(canvas, null);
            canvas.restore();
        }
    }
}
