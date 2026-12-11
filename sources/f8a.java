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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class f8a extends ot3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public float R = 1.0f;
    public final boolean S = ae6.e(8200);
    public final OvershootInterpolator T = new OvershootInterpolator(3.0f);
    public final /* synthetic */ g8a U;

    public f8a(g8a g8aVar) {
        this.U = g8aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c3  */
    @Override // ot3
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
                this.R = (i2f.a((-((view.getY() - this.U.getHeight()) + this.U.getPaddingBottom())) / view.getHeight(), 0.0f, 1.0f) * 0.75f) + 0.25f;
            }
        }
        g8a g8aVar = this.U;
        boolean z2 = true;
        boolean z3 = g8aVar.n3.a0 == 13 || this.R < 1.0f || g8aVar.d0() || this.P.size() <= 4 || !this.S || this.U.n3.g() || (i3 = this.U.n3.a0) == 4 || i3 == 6;
        if (!z3) {
            if (this.U.n3.R1 > 0) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                e9a e9aVar = this.U.n3;
                if (elapsedRealtime - e9aVar.R1 < e9aVar.e()) {
                    z = true;
                    for (int i4 = 0; i4 < this.P.size(); i4++) {
                        n8a n8aVar = (n8a) this.P.get(i4);
                        if (n8aVar.O != 0.0f || n8aVar.T != 0.0f || n8aVar.J != null || n8aVar.getTranslationX() != 0.0f || n8aVar.getTranslationY() != 0.0f || n8aVar.getAlpha() != 1.0f) {
                            break;
                        }
                        if (z) {
                            int i5 = n8aVar.c;
                            e9a e9aVar2 = this.U.n3;
                            if (i5 > e9aVar2.P1 && i5 < e9aVar2.Q1) {
                                break;
                            }
                        }
                        if (n8aVar.R) {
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
        float f2 = do5.b ? 1.0f : f;
        if (!z2 && !do5.e) {
            super.a(canvas, j, i, i2, f2);
            return;
        }
        i(System.currentTimeMillis());
        d(canvas, f2);
        k();
    }

    @Override // ot3
    public final void b(Canvas canvas, Bitmap bitmap, Paint paint) {
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
    }

    @Override // ot3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            n8a n8aVar = (n8a) arrayList.get(i);
            if (!n8aVar.b) {
                if (n8aVar.a) {
                    n8aVar.F.setBounds(n8aVar.G);
                    n8aVar.F.draw(canvas);
                } else {
                    ImageReceiver imageReceiver = n8aVar.r;
                    if (imageReceiver != null) {
                        imageReceiver.h(canvas, n8aVar.f[this.L]);
                    }
                }
            }
            i++;
        }
    }

    @Override // ot3
    public final void d(Canvas canvas, float f) {
        Drawable drawable;
        int i;
        e9a e9aVar = this.U.n3;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            int i2 = 0;
            float f2 = f;
            int i3 = 0;
            while (i3 < this.P.size()) {
                n8a n8aVar = (n8a) this.P.get(i3);
                if (!n8aVar.b) {
                    float scaleX = n8aVar.getScaleX();
                    int i4 = e9aVar.a0;
                    if (i4 == 13) {
                        scaleX *= 0.87f;
                    }
                    float f3 = n8aVar.O;
                    if (f3 != 0.0f || (n8aVar.T > 0.0f && i4 != 3 && i4 != 4)) {
                        scaleX *= ((1.0f - Math.max((i4 == 3 || i4 == 4) ? 1.0f : n8aVar.T * 0.7f, f3)) * 0.2f) + 0.8f;
                    }
                    int i5 = (e9aVar.R1 <= 0 || SystemClock.elapsedRealtime() - e9aVar.R1 >= e9aVar.e()) ? i2 : 1;
                    if (i5 == 0 || e9aVar.P1 < 0 || e9aVar.Q1 < 0 || e9aVar.R1 <= 0) {
                        f2 *= n8aVar.getAlpha();
                    } else {
                        int S = RecyclerView.S(n8aVar);
                        int i6 = e9aVar.P1;
                        int i7 = S - i6;
                        int i8 = e9aVar.Q1 - i6;
                        if (i7 >= 0 && i7 < i8) {
                            float a = i2f.a((SystemClock.elapsedRealtime() - e9aVar.R1) / e9aVar.d(), 0.0f, 1.0f);
                            float f4 = i7;
                            float f5 = i8;
                            float f6 = f5 / 4.0f;
                            float s = am.s(a, f4, f5, f6);
                            scaleX *= (this.T.getInterpolation(am.s(a, f4, f5, f6)) * 0.5f) + 0.5f;
                            f2 = s;
                        }
                    }
                    Rect rect = am.Q;
                    rect.set(n8aVar.getPaddingLeft() + ((int) n8aVar.getX()), n8aVar.getPaddingTop(), (n8aVar.getWidth() + ((int) n8aVar.getX())) - n8aVar.getPaddingRight(), n8aVar.getHeight() - n8aVar.getPaddingBottom());
                    if (!e9aVar.y1 && i5 == 0) {
                        rect.offset(i2, (int) n8aVar.getTranslationY());
                    }
                    if (n8aVar.a) {
                        drawable = e9aVar.getPremiumStar();
                        int i9 = e9aVar.a0;
                        if (i9 == 5 || i9 == 10 || i9 == 9 || i9 == 7) {
                            rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                        }
                        drawable.setBounds(rect);
                        drawable.setAlpha(ru7.d4);
                    } else if (n8aVar.s || n8aVar.R) {
                        ImageReceiver imageReceiver = n8aVar.h;
                        if (imageReceiver != null) {
                            imageReceiver.j0(rect);
                        }
                        drawable = null;
                    } else if ((n8aVar.e != null || e9aVar.a0 == 13) && !n8aVar.b && (drawable = n8aVar.F) != null) {
                        drawable.setAlpha(ru7.d4);
                        drawable.setBounds(rect);
                    }
                    PorterDuffColorFilter porterDuffColorFilter = e9aVar.l1;
                    if (porterDuffColorFilter != null) {
                        Drawable drawable2 = n8aVar.F;
                        if (drawable2 instanceof pm) {
                            drawable2.setColorFilter(porterDuffColorFilter);
                        }
                    }
                    float f7 = this.R;
                    n8aVar.P = f7;
                    n8aVar.Q = i3;
                    if (scaleX != 1.0f || f7 < 1.0f) {
                        canvas.save();
                        float f8 = n8aVar.T;
                        if (f8 > 1.0f && (i = e9aVar.a0) != 3 && i != 4 && i != 6) {
                            float U1 = am.U1(1.0f, 0.85f, f8);
                            canvas.scale(U1, U1, rect.centerX(), rect.centerY());
                        }
                        int i10 = e9aVar.a0;
                        if (i10 == 6 || i10 == 13 || i10 == 14) {
                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                        } else {
                            n8aVar.getHeight();
                            float f9 = this.R;
                            if (f9 < 1.0f) {
                                canvas.scale(1.0f, f9, 0.0f, 0.0f);
                                canvas.skew((1.0f - this.R) * (1.0f - ((i3 * 2.0f) / this.P.size())), 0.0f);
                            }
                        }
                        m(canvas, drawable, n8aVar, f2);
                        canvas.restore();
                    } else {
                        m(canvas, drawable, n8aVar, f2);
                    }
                }
                i3++;
                i2 = 0;
            }
            canvas.restore();
        }
    }

    @Override // ot3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.U.n3.i0.invalidate();
                return;
            }
            xs5 xs5Var = ((n8a) arrayList.get(i)).f[this.L];
            if (xs5Var != null) {
                xs5Var.c();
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
    @Override // ot3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(long j) {
        int i;
        int i2;
        float f;
        int i3;
        xs5[] xs5VarArr;
        float alpha;
        ImageReceiver imageReceiver;
        Rect rect;
        int i4;
        Drawable premiumStar;
        e9a e9aVar = this.U.n3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.P.size()) {
            n8a n8aVar = (n8a) this.P.get(i6);
            boolean z = n8aVar.b;
            xs5[] xs5VarArr2 = n8aVar.f;
            if (!z) {
                if (n8aVar.a) {
                    premiumStar = e9aVar.getPremiumStar();
                    int i7 = e9aVar.a0;
                    float f2 = (i7 == 5 || i7 == 10 || i7 == 9 || i7 == 7) ? 1.3f : 1.0f;
                    float f3 = n8aVar.O;
                    if (f3 != 0.0f || n8aVar.T > 0.0f) {
                        f2 *= ((1.0f - Math.max(n8aVar.T * 0.8f, f3)) * 0.2f) + 0.8f;
                    }
                    if (premiumStar != null) {
                        premiumStar.setAlpha(ru7.d4);
                        int width = (n8aVar.getWidth() - n8aVar.getPaddingLeft()) - n8aVar.getPaddingRight();
                        int height = (n8aVar.getHeight() - n8aVar.getPaddingTop()) - n8aVar.getPaddingBottom();
                        Rect rect2 = am.Q;
                        float f4 = width / 2.0f;
                        float f5 = height / 2.0f;
                        rect2.set((int) ((n8aVar.getWidth() / 2.0f) - ((n8aVar.getScaleX() * f4) * f2)), (int) ((n8aVar.getHeight() / 2.0f) - ((n8aVar.getScaleY() * f5) * f2)), (int) ((n8aVar.getScaleX() * f4 * f2) + (n8aVar.getWidth() / 2.0f)), (int) ((n8aVar.getScaleY() * f5 * f2) + (n8aVar.getHeight() / 2.0f)));
                        rect2.offset(n8aVar.getLeft() - this.O, i5);
                        Rect rect3 = n8aVar.G;
                        if (rect3 == null) {
                            rect3 = new Rect();
                            n8aVar.G = rect3;
                        }
                        rect3.set(rect2);
                        n8aVar.setDrawable(premiumStar);
                        arrayList.add(n8aVar);
                    }
                } else {
                    if (e9aVar.R1 <= 0) {
                        f = 4.0f;
                    } else if (SystemClock.elapsedRealtime() - e9aVar.R1 >= e9aVar.e()) {
                        f = 4.0f;
                    } else if (e9aVar.P1 < 0 || e9aVar.Q1 < 0 || e9aVar.R1 <= 0) {
                        i3 = i6;
                        f = 4.0f;
                        xs5VarArr = xs5VarArr2;
                        alpha = n8aVar.getAlpha() * 1.0f;
                        if (!n8aVar.s || n8aVar.R) {
                            imageReceiver = n8aVar.h;
                            imageReceiver.setAlpha(alpha);
                        } else {
                            if (n8aVar.e != null) {
                                Drawable drawable = n8aVar.F;
                                pm pmVar = drawable instanceof pm ? (pm) drawable : null;
                                if (pmVar != null && (imageReceiver = pmVar.k) != null) {
                                    pmVar.setAlpha((int) (alpha * 255.0f));
                                    n8aVar.setDrawable(pmVar);
                                    n8aVar.F.setColorFilter(e9aVar.l1);
                                }
                            }
                            i2 = i3;
                            i = 0;
                            i6 = i2 + 1;
                            i5 = i;
                        }
                        imageReceiver.S((e9aVar.M1 || (e9aVar.N1 && n8aVar.M)) ? false : true);
                        if (n8aVar.M) {
                            imageReceiver.q0(am.M(f));
                        } else {
                            imageReceiver.q0(0);
                        }
                        int i8 = this.L;
                        xs5 Q = imageReceiver.Q(xs5VarArr[i8], i8);
                        xs5VarArr[i8] = Q;
                        Q.c = j;
                        n8aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                            n8aVar.r.y().R(j);
                        }
                        if (n8aVar.r.m() != null) {
                            n8aVar.r.m().D(j);
                        }
                        n8aVar.getWidth();
                        n8aVar.getPaddingLeft();
                        n8aVar.getPaddingRight();
                        n8aVar.getHeight();
                        n8aVar.getPaddingTop();
                        n8aVar.getPaddingBottom();
                        rect = am.Q;
                        rect.set(n8aVar.getPaddingLeft(), n8aVar.getPaddingTop(), n8aVar.getWidth() - n8aVar.getPaddingRight(), n8aVar.getHeight() - n8aVar.getPaddingBottom());
                        if (n8aVar.M && (i4 = e9aVar.a0) != 3 && i4 != 4) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((n8aVar.getLeft() + ((int) n8aVar.getTranslationX())) - this.O, 0);
                        xs5VarArr[i8].d(rect);
                        n8aVar.P = 1.0f;
                        i2 = i3;
                        n8aVar.Q = i2;
                        arrayList.add(n8aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    } else {
                        int S = RecyclerView.S(n8aVar);
                        int i9 = e9aVar.P1;
                        int i10 = S - i9;
                        int i11 = e9aVar.Q1 - i9;
                        if (i10 < 0 || i10 >= i11) {
                            i3 = i6;
                            f = 4.0f;
                            xs5VarArr = xs5VarArr2;
                            alpha = 1.0f;
                        } else {
                            f = 4.0f;
                            xs5VarArr = xs5VarArr2;
                            i3 = i6;
                            float a = i2f.a((SystemClock.elapsedRealtime() - e9aVar.R1) / e9aVar.d(), 0.0f, 1.0f);
                            float f6 = i10;
                            float f7 = i11;
                            float f8 = f7 / 4.0f;
                            float s = am.s(a, f6, f7, f8);
                            this.T.getInterpolation(am.s(a, f6, f7, f8));
                            alpha = s * 1.0f;
                        }
                        if (n8aVar.s) {
                        }
                        imageReceiver = n8aVar.h;
                        imageReceiver.setAlpha(alpha);
                        imageReceiver.S((e9aVar.M1 || (e9aVar.N1 && n8aVar.M)) ? false : true);
                        if (n8aVar.M) {
                        }
                        int i82 = this.L;
                        xs5 Q2 = imageReceiver.Q(xs5VarArr[i82], i82);
                        xs5VarArr[i82] = Q2;
                        Q2.c = j;
                        n8aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                        }
                        if (n8aVar.r.m() != null) {
                        }
                        n8aVar.getWidth();
                        n8aVar.getPaddingLeft();
                        n8aVar.getPaddingRight();
                        n8aVar.getHeight();
                        n8aVar.getPaddingTop();
                        n8aVar.getPaddingBottom();
                        rect = am.Q;
                        rect.set(n8aVar.getPaddingLeft(), n8aVar.getPaddingTop(), n8aVar.getWidth() - n8aVar.getPaddingRight(), n8aVar.getHeight() - n8aVar.getPaddingBottom());
                        if (n8aVar.M) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((n8aVar.getLeft() + ((int) n8aVar.getTranslationX())) - this.O, 0);
                        xs5VarArr[i82].d(rect);
                        n8aVar.P = 1.0f;
                        i2 = i3;
                        n8aVar.Q = i2;
                        arrayList.add(n8aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    }
                    i3 = i6;
                    xs5VarArr = xs5VarArr2;
                    alpha = n8aVar.getAlpha() * 1.0f;
                    if (n8aVar.s) {
                    }
                    imageReceiver = n8aVar.h;
                    imageReceiver.setAlpha(alpha);
                    imageReceiver.S((e9aVar.M1 || (e9aVar.N1 && n8aVar.M)) ? false : true);
                    if (n8aVar.M) {
                    }
                    int i822 = this.L;
                    xs5 Q22 = imageReceiver.Q(xs5VarArr[i822], i822);
                    xs5VarArr[i822] = Q22;
                    Q22.c = j;
                    n8aVar.r = imageReceiver;
                    if (imageReceiver.y() != null) {
                    }
                    if (n8aVar.r.m() != null) {
                    }
                    n8aVar.getWidth();
                    n8aVar.getPaddingLeft();
                    n8aVar.getPaddingRight();
                    n8aVar.getHeight();
                    n8aVar.getPaddingTop();
                    n8aVar.getPaddingBottom();
                    rect = am.Q;
                    rect.set(n8aVar.getPaddingLeft(), n8aVar.getPaddingTop(), n8aVar.getWidth() - n8aVar.getPaddingRight(), n8aVar.getHeight() - n8aVar.getPaddingBottom());
                    if (n8aVar.M) {
                    }
                    i = 0;
                    rect.offset((n8aVar.getLeft() + ((int) n8aVar.getTranslationX())) - this.O, 0);
                    xs5VarArr[i822].d(rect);
                    n8aVar.P = 1.0f;
                    i2 = i3;
                    n8aVar.Q = i2;
                    arrayList.add(n8aVar);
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

    public final void m(Canvas canvas, Drawable drawable, n8a n8aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.U.n3.l1);
        } else if ((n8aVar.s || n8aVar.R) && n8aVar.h != null) {
            canvas.save();
            ImageReceiver imageReceiver = n8aVar.h;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), n8aVar.h.x());
            n8aVar.h.setAlpha(f);
            n8aVar.h.h(canvas, null);
            canvas.restore();
        }
    }
}
