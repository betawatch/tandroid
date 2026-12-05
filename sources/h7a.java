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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class h7a extends it3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public float R = 1.0f;
    public final boolean S = rc6.e(8200);
    public final OvershootInterpolator T = new OvershootInterpolator(3.0f);
    public final /* synthetic */ i7a U;

    public h7a(i7a i7aVar) {
        this.U = i7aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c3  */
    @Override // it3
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
                this.R = (p1f.a((-((view.getY() - this.U.getHeight()) + this.U.getPaddingBottom())) / view.getHeight(), 0.0f, 1.0f) * 0.75f) + 0.25f;
            }
        }
        i7a i7aVar = this.U;
        boolean z2 = true;
        boolean z3 = i7aVar.m3.a0 == 13 || this.R < 1.0f || i7aVar.d0() || this.P.size() <= 4 || !this.S || this.U.m3.g() || (i3 = this.U.m3.a0) == 4 || i3 == 6;
        if (!z3) {
            if (this.U.m3.R1 > 0) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                g8a g8aVar = this.U.m3;
                if (elapsedRealtime - g8aVar.R1 < g8aVar.e()) {
                    z = true;
                    for (int i4 = 0; i4 < this.P.size(); i4++) {
                        p7a p7aVar = (p7a) this.P.get(i4);
                        if (p7aVar.O != 0.0f || p7aVar.T != 0.0f || p7aVar.J != null || p7aVar.getTranslationX() != 0.0f || p7aVar.getTranslationY() != 0.0f || p7aVar.getAlpha() != 1.0f) {
                            break;
                        }
                        if (z) {
                            int i5 = p7aVar.c;
                            g8a g8aVar2 = this.U.m3;
                            if (i5 > g8aVar2.P1 && i5 < g8aVar2.Q1) {
                                break;
                            }
                        }
                        if (p7aVar.R) {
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
        float f2 = um5.b ? 1.0f : f;
        if (!z2 && !um5.e) {
            super.a(canvas, j, i, i2, f2);
            return;
        }
        i(System.currentTimeMillis());
        d(canvas, f2);
        k();
    }

    @Override // it3
    public final void b(Canvas canvas, Bitmap bitmap, Paint paint) {
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
    }

    @Override // it3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            p7a p7aVar = (p7a) arrayList.get(i);
            if (!p7aVar.b) {
                if (p7aVar.a) {
                    p7aVar.F.setBounds(p7aVar.G);
                    p7aVar.F.draw(canvas);
                } else {
                    ImageReceiver imageReceiver = p7aVar.r;
                    if (imageReceiver != null) {
                        imageReceiver.h(canvas, p7aVar.f[this.L]);
                    }
                }
            }
            i++;
        }
    }

    @Override // it3
    public final void d(Canvas canvas, float f) {
        Drawable drawable;
        int i;
        g8a g8aVar = this.U.m3;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            int i2 = 0;
            float f2 = f;
            int i3 = 0;
            while (i3 < this.P.size()) {
                p7a p7aVar = (p7a) this.P.get(i3);
                if (!p7aVar.b) {
                    float scaleX = p7aVar.getScaleX();
                    int i4 = g8aVar.a0;
                    if (i4 == 13) {
                        scaleX *= 0.87f;
                    }
                    float f3 = p7aVar.O;
                    if (f3 != 0.0f || (p7aVar.T > 0.0f && i4 != 3 && i4 != 4)) {
                        scaleX *= ((1.0f - Math.max((i4 == 3 || i4 == 4) ? 1.0f : p7aVar.T * 0.7f, f3)) * 0.2f) + 0.8f;
                    }
                    int i5 = (g8aVar.R1 <= 0 || SystemClock.elapsedRealtime() - g8aVar.R1 >= g8aVar.e()) ? i2 : 1;
                    if (i5 == 0 || g8aVar.P1 < 0 || g8aVar.Q1 < 0 || g8aVar.R1 <= 0) {
                        f2 *= p7aVar.getAlpha();
                    } else {
                        int S = RecyclerView.S(p7aVar);
                        int i6 = g8aVar.P1;
                        int i7 = S - i6;
                        int i8 = g8aVar.Q1 - i6;
                        if (i7 >= 0 && i7 < i8) {
                            float a = p1f.a((SystemClock.elapsedRealtime() - g8aVar.R1) / g8aVar.d(), 0.0f, 1.0f);
                            float f4 = i7;
                            float f5 = i8;
                            float f6 = f5 / 4.0f;
                            float s = pl.s(a, f4, f5, f6);
                            scaleX *= (this.T.getInterpolation(pl.s(a, f4, f5, f6)) * 0.5f) + 0.5f;
                            f2 = s;
                        }
                    }
                    Rect rect = pl.Q;
                    rect.set(p7aVar.getPaddingLeft() + ((int) p7aVar.getX()), p7aVar.getPaddingTop(), (p7aVar.getWidth() + ((int) p7aVar.getX())) - p7aVar.getPaddingRight(), p7aVar.getHeight() - p7aVar.getPaddingBottom());
                    if (!g8aVar.y1 && i5 == 0) {
                        rect.offset(i2, (int) p7aVar.getTranslationY());
                    }
                    if (p7aVar.a) {
                        drawable = g8aVar.getPremiumStar();
                        int i9 = g8aVar.a0;
                        if (i9 == 5 || i9 == 10 || i9 == 9 || i9 == 7) {
                            rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                        }
                        drawable.setBounds(rect);
                        drawable.setAlpha(rt7.d4);
                    } else if (p7aVar.s || p7aVar.R) {
                        ImageReceiver imageReceiver = p7aVar.h;
                        if (imageReceiver != null) {
                            imageReceiver.j0(rect);
                        }
                        drawable = null;
                    } else if ((p7aVar.e != null || g8aVar.a0 == 13) && !p7aVar.b && (drawable = p7aVar.F) != null) {
                        drawable.setAlpha(rt7.d4);
                        drawable.setBounds(rect);
                    }
                    PorterDuffColorFilter porterDuffColorFilter = g8aVar.l1;
                    if (porterDuffColorFilter != null) {
                        Drawable drawable2 = p7aVar.F;
                        if (drawable2 instanceof em) {
                            drawable2.setColorFilter(porterDuffColorFilter);
                        }
                    }
                    float f7 = this.R;
                    p7aVar.P = f7;
                    p7aVar.Q = i3;
                    if (scaleX != 1.0f || f7 < 1.0f) {
                        canvas.save();
                        float f8 = p7aVar.T;
                        if (f8 > 1.0f && (i = g8aVar.a0) != 3 && i != 4 && i != 6) {
                            float T1 = pl.T1(1.0f, 0.85f, f8);
                            canvas.scale(T1, T1, rect.centerX(), rect.centerY());
                        }
                        int i10 = g8aVar.a0;
                        if (i10 == 6 || i10 == 13 || i10 == 14) {
                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                        } else {
                            p7aVar.getHeight();
                            float f9 = this.R;
                            if (f9 < 1.0f) {
                                canvas.scale(1.0f, f9, 0.0f, 0.0f);
                                canvas.skew((1.0f - this.R) * (1.0f - ((i3 * 2.0f) / this.P.size())), 0.0f);
                            }
                        }
                        m(canvas, drawable, p7aVar, f2);
                        canvas.restore();
                    } else {
                        m(canvas, drawable, p7aVar, f2);
                    }
                }
                i3++;
                i2 = 0;
            }
            canvas.restore();
        }
    }

    @Override // it3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.U.m3.i0.invalidate();
                return;
            }
            nr5 nr5Var = ((p7a) arrayList.get(i)).f[this.L];
            if (nr5Var != null) {
                nr5Var.c();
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
    @Override // it3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(long j) {
        int i;
        int i2;
        float f;
        int i3;
        nr5[] nr5VarArr;
        float alpha;
        ImageReceiver imageReceiver;
        Rect rect;
        int i4;
        Drawable premiumStar;
        g8a g8aVar = this.U.m3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.P.size()) {
            p7a p7aVar = (p7a) this.P.get(i6);
            boolean z = p7aVar.b;
            nr5[] nr5VarArr2 = p7aVar.f;
            if (!z) {
                if (p7aVar.a) {
                    premiumStar = g8aVar.getPremiumStar();
                    int i7 = g8aVar.a0;
                    float f2 = (i7 == 5 || i7 == 10 || i7 == 9 || i7 == 7) ? 1.3f : 1.0f;
                    float f3 = p7aVar.O;
                    if (f3 != 0.0f || p7aVar.T > 0.0f) {
                        f2 *= ((1.0f - Math.max(p7aVar.T * 0.8f, f3)) * 0.2f) + 0.8f;
                    }
                    if (premiumStar != null) {
                        premiumStar.setAlpha(rt7.d4);
                        int width = (p7aVar.getWidth() - p7aVar.getPaddingLeft()) - p7aVar.getPaddingRight();
                        int height = (p7aVar.getHeight() - p7aVar.getPaddingTop()) - p7aVar.getPaddingBottom();
                        Rect rect2 = pl.Q;
                        float f4 = width / 2.0f;
                        float f5 = height / 2.0f;
                        rect2.set((int) ((p7aVar.getWidth() / 2.0f) - ((p7aVar.getScaleX() * f4) * f2)), (int) ((p7aVar.getHeight() / 2.0f) - ((p7aVar.getScaleY() * f5) * f2)), (int) ((p7aVar.getScaleX() * f4 * f2) + (p7aVar.getWidth() / 2.0f)), (int) ((p7aVar.getScaleY() * f5 * f2) + (p7aVar.getHeight() / 2.0f)));
                        rect2.offset(p7aVar.getLeft() - this.O, i5);
                        Rect rect3 = p7aVar.G;
                        if (rect3 == null) {
                            rect3 = new Rect();
                            p7aVar.G = rect3;
                        }
                        rect3.set(rect2);
                        p7aVar.setDrawable(premiumStar);
                        arrayList.add(p7aVar);
                    }
                } else {
                    if (g8aVar.R1 <= 0) {
                        f = 4.0f;
                    } else if (SystemClock.elapsedRealtime() - g8aVar.R1 >= g8aVar.e()) {
                        f = 4.0f;
                    } else if (g8aVar.P1 < 0 || g8aVar.Q1 < 0 || g8aVar.R1 <= 0) {
                        i3 = i6;
                        f = 4.0f;
                        nr5VarArr = nr5VarArr2;
                        alpha = p7aVar.getAlpha() * 1.0f;
                        if (!p7aVar.s || p7aVar.R) {
                            imageReceiver = p7aVar.h;
                            imageReceiver.setAlpha(alpha);
                        } else {
                            if (p7aVar.e != null) {
                                Drawable drawable = p7aVar.F;
                                em emVar = drawable instanceof em ? (em) drawable : null;
                                if (emVar != null && (imageReceiver = emVar.k) != null) {
                                    emVar.setAlpha((int) (alpha * 255.0f));
                                    p7aVar.setDrawable(emVar);
                                    p7aVar.F.setColorFilter(g8aVar.l1);
                                }
                            }
                            i2 = i3;
                            i = 0;
                            i6 = i2 + 1;
                            i5 = i;
                        }
                        imageReceiver.S((g8aVar.M1 || (g8aVar.N1 && p7aVar.M)) ? false : true);
                        if (p7aVar.M) {
                            imageReceiver.q0(pl.M(f));
                        } else {
                            imageReceiver.q0(0);
                        }
                        int i8 = this.L;
                        nr5 Q = imageReceiver.Q(nr5VarArr[i8], i8);
                        nr5VarArr[i8] = Q;
                        Q.c = j;
                        p7aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                            p7aVar.r.y().R(j);
                        }
                        if (p7aVar.r.m() != null) {
                            p7aVar.r.m().D(j);
                        }
                        p7aVar.getWidth();
                        p7aVar.getPaddingLeft();
                        p7aVar.getPaddingRight();
                        p7aVar.getHeight();
                        p7aVar.getPaddingTop();
                        p7aVar.getPaddingBottom();
                        rect = pl.Q;
                        rect.set(p7aVar.getPaddingLeft(), p7aVar.getPaddingTop(), p7aVar.getWidth() - p7aVar.getPaddingRight(), p7aVar.getHeight() - p7aVar.getPaddingBottom());
                        if (p7aVar.M && (i4 = g8aVar.a0) != 3 && i4 != 4) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((p7aVar.getLeft() + ((int) p7aVar.getTranslationX())) - this.O, 0);
                        nr5VarArr[i8].d(rect);
                        p7aVar.P = 1.0f;
                        i2 = i3;
                        p7aVar.Q = i2;
                        arrayList.add(p7aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    } else {
                        int S = RecyclerView.S(p7aVar);
                        int i9 = g8aVar.P1;
                        int i10 = S - i9;
                        int i11 = g8aVar.Q1 - i9;
                        if (i10 < 0 || i10 >= i11) {
                            i3 = i6;
                            f = 4.0f;
                            nr5VarArr = nr5VarArr2;
                            alpha = 1.0f;
                        } else {
                            f = 4.0f;
                            nr5VarArr = nr5VarArr2;
                            i3 = i6;
                            float a = p1f.a((SystemClock.elapsedRealtime() - g8aVar.R1) / g8aVar.d(), 0.0f, 1.0f);
                            float f6 = i10;
                            float f7 = i11;
                            float f8 = f7 / 4.0f;
                            float s = pl.s(a, f6, f7, f8);
                            this.T.getInterpolation(pl.s(a, f6, f7, f8));
                            alpha = s * 1.0f;
                        }
                        if (p7aVar.s) {
                        }
                        imageReceiver = p7aVar.h;
                        imageReceiver.setAlpha(alpha);
                        imageReceiver.S((g8aVar.M1 || (g8aVar.N1 && p7aVar.M)) ? false : true);
                        if (p7aVar.M) {
                        }
                        int i82 = this.L;
                        nr5 Q2 = imageReceiver.Q(nr5VarArr[i82], i82);
                        nr5VarArr[i82] = Q2;
                        Q2.c = j;
                        p7aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                        }
                        if (p7aVar.r.m() != null) {
                        }
                        p7aVar.getWidth();
                        p7aVar.getPaddingLeft();
                        p7aVar.getPaddingRight();
                        p7aVar.getHeight();
                        p7aVar.getPaddingTop();
                        p7aVar.getPaddingBottom();
                        rect = pl.Q;
                        rect.set(p7aVar.getPaddingLeft(), p7aVar.getPaddingTop(), p7aVar.getWidth() - p7aVar.getPaddingRight(), p7aVar.getHeight() - p7aVar.getPaddingBottom());
                        if (p7aVar.M) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((p7aVar.getLeft() + ((int) p7aVar.getTranslationX())) - this.O, 0);
                        nr5VarArr[i82].d(rect);
                        p7aVar.P = 1.0f;
                        i2 = i3;
                        p7aVar.Q = i2;
                        arrayList.add(p7aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    }
                    i3 = i6;
                    nr5VarArr = nr5VarArr2;
                    alpha = p7aVar.getAlpha() * 1.0f;
                    if (p7aVar.s) {
                    }
                    imageReceiver = p7aVar.h;
                    imageReceiver.setAlpha(alpha);
                    imageReceiver.S((g8aVar.M1 || (g8aVar.N1 && p7aVar.M)) ? false : true);
                    if (p7aVar.M) {
                    }
                    int i822 = this.L;
                    nr5 Q22 = imageReceiver.Q(nr5VarArr[i822], i822);
                    nr5VarArr[i822] = Q22;
                    Q22.c = j;
                    p7aVar.r = imageReceiver;
                    if (imageReceiver.y() != null) {
                    }
                    if (p7aVar.r.m() != null) {
                    }
                    p7aVar.getWidth();
                    p7aVar.getPaddingLeft();
                    p7aVar.getPaddingRight();
                    p7aVar.getHeight();
                    p7aVar.getPaddingTop();
                    p7aVar.getPaddingBottom();
                    rect = pl.Q;
                    rect.set(p7aVar.getPaddingLeft(), p7aVar.getPaddingTop(), p7aVar.getWidth() - p7aVar.getPaddingRight(), p7aVar.getHeight() - p7aVar.getPaddingBottom());
                    if (p7aVar.M) {
                    }
                    i = 0;
                    rect.offset((p7aVar.getLeft() + ((int) p7aVar.getTranslationX())) - this.O, 0);
                    nr5VarArr[i822].d(rect);
                    p7aVar.P = 1.0f;
                    i2 = i3;
                    p7aVar.Q = i2;
                    arrayList.add(p7aVar);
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

    public final void m(Canvas canvas, Drawable drawable, p7a p7aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.U.m3.l1);
        } else if ((p7aVar.s || p7aVar.R) && p7aVar.h != null) {
            canvas.save();
            ImageReceiver imageReceiver = p7aVar.h;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), p7aVar.h.x());
            p7aVar.h.setAlpha(f);
            p7aVar.h.h(canvas, null);
            canvas.restore();
        }
    }
}
