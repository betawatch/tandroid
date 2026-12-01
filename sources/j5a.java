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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class j5a extends ms3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public float R = 1.0f;
    public final boolean S = mb6.e(8200);
    public final OvershootInterpolator T = new OvershootInterpolator(3.0f);
    public final /* synthetic */ k5a U;

    public j5a(k5a k5aVar) {
        this.U = k5aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c3  */
    @Override // ms3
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
                this.R = (bze.a((-((view.getY() - this.U.getHeight()) + this.U.getPaddingBottom())) / view.getHeight(), 0.0f, 1.0f) * 0.75f) + 0.25f;
            }
        }
        k5a k5aVar = this.U;
        boolean z2 = true;
        boolean z3 = k5aVar.m3.a0 == 13 || this.R < 1.0f || k5aVar.d0() || this.P.size() <= 4 || !this.S || this.U.m3.g() || (i3 = this.U.m3.a0) == 4 || i3 == 6;
        if (!z3) {
            if (this.U.m3.R1 > 0) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                i6a i6aVar = this.U.m3;
                if (elapsedRealtime - i6aVar.R1 < i6aVar.e()) {
                    z = true;
                    for (int i4 = 0; i4 < this.P.size(); i4++) {
                        r5a r5aVar = (r5a) this.P.get(i4);
                        if (r5aVar.O != 0.0f || r5aVar.T != 0.0f || r5aVar.J != null || r5aVar.getTranslationX() != 0.0f || r5aVar.getTranslationY() != 0.0f || r5aVar.getAlpha() != 1.0f) {
                            break;
                        }
                        if (z) {
                            int i5 = r5aVar.c;
                            i6a i6aVar2 = this.U.m3;
                            if (i5 > i6aVar2.P1 && i5 < i6aVar2.Q1) {
                                break;
                            }
                        }
                        if (r5aVar.R) {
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
        float f2 = rl5.b ? 1.0f : f;
        if (!z2 && !rl5.e) {
            super.a(canvas, j, i, i2, f2);
            return;
        }
        i(System.currentTimeMillis());
        d(canvas, f2);
        k();
    }

    @Override // ms3
    public final void b(Canvas canvas, Bitmap bitmap, Paint paint) {
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
    }

    @Override // ms3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            r5a r5aVar = (r5a) arrayList.get(i);
            if (!r5aVar.b) {
                if (r5aVar.a) {
                    r5aVar.F.setBounds(r5aVar.G);
                    r5aVar.F.draw(canvas);
                } else {
                    ImageReceiver imageReceiver = r5aVar.r;
                    if (imageReceiver != null) {
                        imageReceiver.h(canvas, r5aVar.f[this.L]);
                    }
                }
            }
            i++;
        }
    }

    @Override // ms3
    public final void d(Canvas canvas, float f) {
        Drawable drawable;
        int i;
        i6a i6aVar = this.U.m3;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            int i2 = 0;
            float f2 = f;
            int i3 = 0;
            while (i3 < this.P.size()) {
                r5a r5aVar = (r5a) this.P.get(i3);
                if (!r5aVar.b) {
                    float scaleX = r5aVar.getScaleX();
                    int i4 = i6aVar.a0;
                    if (i4 == 13) {
                        scaleX *= 0.87f;
                    }
                    float f3 = r5aVar.O;
                    if (f3 != 0.0f || (r5aVar.T > 0.0f && i4 != 3 && i4 != 4)) {
                        scaleX *= ((1.0f - Math.max((i4 == 3 || i4 == 4) ? 1.0f : r5aVar.T * 0.7f, f3)) * 0.2f) + 0.8f;
                    }
                    int i5 = (i6aVar.R1 <= 0 || SystemClock.elapsedRealtime() - i6aVar.R1 >= i6aVar.e()) ? i2 : 1;
                    if (i5 == 0 || i6aVar.P1 < 0 || i6aVar.Q1 < 0 || i6aVar.R1 <= 0) {
                        f2 *= r5aVar.getAlpha();
                    } else {
                        int S = RecyclerView.S(r5aVar);
                        int i6 = i6aVar.P1;
                        int i7 = S - i6;
                        int i8 = i6aVar.Q1 - i6;
                        if (i7 >= 0 && i7 < i8) {
                            float a = bze.a((SystemClock.elapsedRealtime() - i6aVar.R1) / i6aVar.d(), 0.0f, 1.0f);
                            float f4 = i7;
                            float f5 = i8;
                            float f6 = f5 / 4.0f;
                            float s = gl.s(a, f4, f5, f6);
                            scaleX *= (this.T.getInterpolation(gl.s(a, f4, f5, f6)) * 0.5f) + 0.5f;
                            f2 = s;
                        }
                    }
                    Rect rect = gl.Q;
                    rect.set(r5aVar.getPaddingLeft() + ((int) r5aVar.getX()), r5aVar.getPaddingTop(), (r5aVar.getWidth() + ((int) r5aVar.getX())) - r5aVar.getPaddingRight(), r5aVar.getHeight() - r5aVar.getPaddingBottom());
                    if (!i6aVar.y1 && i5 == 0) {
                        rect.offset(i2, (int) r5aVar.getTranslationY());
                    }
                    if (r5aVar.a) {
                        drawable = i6aVar.getPremiumStar();
                        int i9 = i6aVar.a0;
                        if (i9 == 5 || i9 == 10 || i9 == 9 || i9 == 7) {
                            rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                        }
                        drawable.setBounds(rect);
                        drawable.setAlpha(or7.d4);
                    } else if (r5aVar.s || r5aVar.R) {
                        ImageReceiver imageReceiver = r5aVar.h;
                        if (imageReceiver != null) {
                            imageReceiver.j0(rect);
                        }
                        drawable = null;
                    } else if ((r5aVar.e != null || i6aVar.a0 == 13) && !r5aVar.b && (drawable = r5aVar.F) != null) {
                        drawable.setAlpha(or7.d4);
                        drawable.setBounds(rect);
                    }
                    PorterDuffColorFilter porterDuffColorFilter = i6aVar.l1;
                    if (porterDuffColorFilter != null) {
                        Drawable drawable2 = r5aVar.F;
                        if (drawable2 instanceof vl) {
                            drawable2.setColorFilter(porterDuffColorFilter);
                        }
                    }
                    float f7 = this.R;
                    r5aVar.P = f7;
                    r5aVar.Q = i3;
                    if (scaleX != 1.0f || f7 < 1.0f) {
                        canvas.save();
                        float f8 = r5aVar.T;
                        if (f8 > 1.0f && (i = i6aVar.a0) != 3 && i != 4 && i != 6) {
                            float S1 = gl.S1(1.0f, 0.85f, f8);
                            canvas.scale(S1, S1, rect.centerX(), rect.centerY());
                        }
                        int i10 = i6aVar.a0;
                        if (i10 == 6 || i10 == 13 || i10 == 14) {
                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                        } else {
                            r5aVar.getHeight();
                            float f9 = this.R;
                            if (f9 < 1.0f) {
                                canvas.scale(1.0f, f9, 0.0f, 0.0f);
                                canvas.skew((1.0f - this.R) * (1.0f - ((i3 * 2.0f) / this.P.size())), 0.0f);
                            }
                        }
                        m(canvas, drawable, r5aVar, f2);
                        canvas.restore();
                    } else {
                        m(canvas, drawable, r5aVar, f2);
                    }
                }
                i3++;
                i2 = 0;
            }
            canvas.restore();
        }
    }

    @Override // ms3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.U.m3.i0.invalidate();
                return;
            }
            kq5 kq5Var = ((r5a) arrayList.get(i)).f[this.L];
            if (kq5Var != null) {
                kq5Var.c();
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
    @Override // ms3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(long j) {
        int i;
        int i2;
        float f;
        int i3;
        kq5[] kq5VarArr;
        float alpha;
        ImageReceiver imageReceiver;
        Rect rect;
        int i4;
        Drawable premiumStar;
        i6a i6aVar = this.U.m3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.P.size()) {
            r5a r5aVar = (r5a) this.P.get(i6);
            boolean z = r5aVar.b;
            kq5[] kq5VarArr2 = r5aVar.f;
            if (!z) {
                if (r5aVar.a) {
                    premiumStar = i6aVar.getPremiumStar();
                    int i7 = i6aVar.a0;
                    float f2 = (i7 == 5 || i7 == 10 || i7 == 9 || i7 == 7) ? 1.3f : 1.0f;
                    float f3 = r5aVar.O;
                    if (f3 != 0.0f || r5aVar.T > 0.0f) {
                        f2 *= ((1.0f - Math.max(r5aVar.T * 0.8f, f3)) * 0.2f) + 0.8f;
                    }
                    if (premiumStar != null) {
                        premiumStar.setAlpha(or7.d4);
                        int width = (r5aVar.getWidth() - r5aVar.getPaddingLeft()) - r5aVar.getPaddingRight();
                        int height = (r5aVar.getHeight() - r5aVar.getPaddingTop()) - r5aVar.getPaddingBottom();
                        Rect rect2 = gl.Q;
                        float f4 = width / 2.0f;
                        float f5 = height / 2.0f;
                        rect2.set((int) ((r5aVar.getWidth() / 2.0f) - ((r5aVar.getScaleX() * f4) * f2)), (int) ((r5aVar.getHeight() / 2.0f) - ((r5aVar.getScaleY() * f5) * f2)), (int) ((r5aVar.getScaleX() * f4 * f2) + (r5aVar.getWidth() / 2.0f)), (int) ((r5aVar.getScaleY() * f5 * f2) + (r5aVar.getHeight() / 2.0f)));
                        rect2.offset(r5aVar.getLeft() - this.O, i5);
                        Rect rect3 = r5aVar.G;
                        if (rect3 == null) {
                            rect3 = new Rect();
                            r5aVar.G = rect3;
                        }
                        rect3.set(rect2);
                        r5aVar.setDrawable(premiumStar);
                        arrayList.add(r5aVar);
                    }
                } else {
                    if (i6aVar.R1 <= 0) {
                        f = 4.0f;
                    } else if (SystemClock.elapsedRealtime() - i6aVar.R1 >= i6aVar.e()) {
                        f = 4.0f;
                    } else if (i6aVar.P1 < 0 || i6aVar.Q1 < 0 || i6aVar.R1 <= 0) {
                        i3 = i6;
                        f = 4.0f;
                        kq5VarArr = kq5VarArr2;
                        alpha = r5aVar.getAlpha() * 1.0f;
                        if (!r5aVar.s || r5aVar.R) {
                            imageReceiver = r5aVar.h;
                            imageReceiver.setAlpha(alpha);
                        } else {
                            if (r5aVar.e != null) {
                                Drawable drawable = r5aVar.F;
                                vl vlVar = drawable instanceof vl ? (vl) drawable : null;
                                if (vlVar != null && (imageReceiver = vlVar.k) != null) {
                                    vlVar.setAlpha((int) (alpha * 255.0f));
                                    r5aVar.setDrawable(vlVar);
                                    r5aVar.F.setColorFilter(i6aVar.l1);
                                }
                            }
                            i2 = i3;
                            i = 0;
                            i6 = i2 + 1;
                            i5 = i;
                        }
                        imageReceiver.S((i6aVar.M1 || (i6aVar.N1 && r5aVar.M)) ? false : true);
                        if (r5aVar.M) {
                            imageReceiver.q0(gl.M(f));
                        } else {
                            imageReceiver.q0(0);
                        }
                        int i8 = this.L;
                        kq5 Q = imageReceiver.Q(kq5VarArr[i8], i8);
                        kq5VarArr[i8] = Q;
                        Q.c = j;
                        r5aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                            r5aVar.r.y().Q(j);
                        }
                        if (r5aVar.r.m() != null) {
                            r5aVar.r.m().D(j);
                        }
                        r5aVar.getWidth();
                        r5aVar.getPaddingLeft();
                        r5aVar.getPaddingRight();
                        r5aVar.getHeight();
                        r5aVar.getPaddingTop();
                        r5aVar.getPaddingBottom();
                        rect = gl.Q;
                        rect.set(r5aVar.getPaddingLeft(), r5aVar.getPaddingTop(), r5aVar.getWidth() - r5aVar.getPaddingRight(), r5aVar.getHeight() - r5aVar.getPaddingBottom());
                        if (r5aVar.M && (i4 = i6aVar.a0) != 3 && i4 != 4) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((r5aVar.getLeft() + ((int) r5aVar.getTranslationX())) - this.O, 0);
                        kq5VarArr[i8].d(rect);
                        r5aVar.P = 1.0f;
                        i2 = i3;
                        r5aVar.Q = i2;
                        arrayList.add(r5aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    } else {
                        int S = RecyclerView.S(r5aVar);
                        int i9 = i6aVar.P1;
                        int i10 = S - i9;
                        int i11 = i6aVar.Q1 - i9;
                        if (i10 < 0 || i10 >= i11) {
                            i3 = i6;
                            f = 4.0f;
                            kq5VarArr = kq5VarArr2;
                            alpha = 1.0f;
                        } else {
                            f = 4.0f;
                            kq5VarArr = kq5VarArr2;
                            i3 = i6;
                            float a = bze.a((SystemClock.elapsedRealtime() - i6aVar.R1) / i6aVar.d(), 0.0f, 1.0f);
                            float f6 = i10;
                            float f7 = i11;
                            float f8 = f7 / 4.0f;
                            float s = gl.s(a, f6, f7, f8);
                            this.T.getInterpolation(gl.s(a, f6, f7, f8));
                            alpha = s * 1.0f;
                        }
                        if (r5aVar.s) {
                        }
                        imageReceiver = r5aVar.h;
                        imageReceiver.setAlpha(alpha);
                        imageReceiver.S((i6aVar.M1 || (i6aVar.N1 && r5aVar.M)) ? false : true);
                        if (r5aVar.M) {
                        }
                        int i82 = this.L;
                        kq5 Q2 = imageReceiver.Q(kq5VarArr[i82], i82);
                        kq5VarArr[i82] = Q2;
                        Q2.c = j;
                        r5aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                        }
                        if (r5aVar.r.m() != null) {
                        }
                        r5aVar.getWidth();
                        r5aVar.getPaddingLeft();
                        r5aVar.getPaddingRight();
                        r5aVar.getHeight();
                        r5aVar.getPaddingTop();
                        r5aVar.getPaddingBottom();
                        rect = gl.Q;
                        rect.set(r5aVar.getPaddingLeft(), r5aVar.getPaddingTop(), r5aVar.getWidth() - r5aVar.getPaddingRight(), r5aVar.getHeight() - r5aVar.getPaddingBottom());
                        if (r5aVar.M) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((r5aVar.getLeft() + ((int) r5aVar.getTranslationX())) - this.O, 0);
                        kq5VarArr[i82].d(rect);
                        r5aVar.P = 1.0f;
                        i2 = i3;
                        r5aVar.Q = i2;
                        arrayList.add(r5aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    }
                    i3 = i6;
                    kq5VarArr = kq5VarArr2;
                    alpha = r5aVar.getAlpha() * 1.0f;
                    if (r5aVar.s) {
                    }
                    imageReceiver = r5aVar.h;
                    imageReceiver.setAlpha(alpha);
                    imageReceiver.S((i6aVar.M1 || (i6aVar.N1 && r5aVar.M)) ? false : true);
                    if (r5aVar.M) {
                    }
                    int i822 = this.L;
                    kq5 Q22 = imageReceiver.Q(kq5VarArr[i822], i822);
                    kq5VarArr[i822] = Q22;
                    Q22.c = j;
                    r5aVar.r = imageReceiver;
                    if (imageReceiver.y() != null) {
                    }
                    if (r5aVar.r.m() != null) {
                    }
                    r5aVar.getWidth();
                    r5aVar.getPaddingLeft();
                    r5aVar.getPaddingRight();
                    r5aVar.getHeight();
                    r5aVar.getPaddingTop();
                    r5aVar.getPaddingBottom();
                    rect = gl.Q;
                    rect.set(r5aVar.getPaddingLeft(), r5aVar.getPaddingTop(), r5aVar.getWidth() - r5aVar.getPaddingRight(), r5aVar.getHeight() - r5aVar.getPaddingBottom());
                    if (r5aVar.M) {
                    }
                    i = 0;
                    rect.offset((r5aVar.getLeft() + ((int) r5aVar.getTranslationX())) - this.O, 0);
                    kq5VarArr[i822].d(rect);
                    r5aVar.P = 1.0f;
                    i2 = i3;
                    r5aVar.Q = i2;
                    arrayList.add(r5aVar);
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

    public final void m(Canvas canvas, Drawable drawable, r5a r5aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.U.m3.l1);
        } else if ((r5aVar.s || r5aVar.R) && r5aVar.h != null) {
            canvas.save();
            ImageReceiver imageReceiver = r5aVar.h;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), r5aVar.h.x());
            r5aVar.h.setAlpha(f);
            r5aVar.h.h(canvas, null);
            canvas.restore();
        }
    }
}
