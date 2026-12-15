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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class m9a extends eu3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public float R = 1.0f;
    public final boolean S = ye6.e(8200);
    public final OvershootInterpolator T = new OvershootInterpolator(3.0f);
    public final /* synthetic */ n9a U;

    public m9a(n9a n9aVar) {
        this.U = n9aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c3  */
    @Override // eu3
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
                this.R = (m4f.a((-((view.getY() - this.U.getHeight()) + this.U.getPaddingBottom())) / view.getHeight(), 0.0f, 1.0f) * 0.75f) + 0.25f;
            }
        }
        n9a n9aVar = this.U;
        boolean z2 = true;
        boolean z3 = n9aVar.n3.a0 == 13 || this.R < 1.0f || n9aVar.e0() || this.P.size() <= 4 || !this.S || this.U.n3.g() || (i3 = this.U.n3.a0) == 4 || i3 == 6;
        if (!z3) {
            if (this.U.n3.R1 > 0) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                maa maaVar = this.U.n3;
                if (elapsedRealtime - maaVar.R1 < maaVar.e()) {
                    z = true;
                    for (int i4 = 0; i4 < this.P.size(); i4++) {
                        u9a u9aVar = (u9a) this.P.get(i4);
                        if (u9aVar.O != 0.0f || u9aVar.T != 0.0f || u9aVar.J != null || u9aVar.getTranslationX() != 0.0f || u9aVar.getTranslationY() != 0.0f || u9aVar.getAlpha() != 1.0f) {
                            break;
                        }
                        if (z) {
                            int i5 = u9aVar.c;
                            maa maaVar2 = this.U.n3;
                            if (i5 > maaVar2.P1 && i5 < maaVar2.Q1) {
                                break;
                            }
                        }
                        if (u9aVar.R) {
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
        float f2 = ap5.b ? 1.0f : f;
        if (!z2 && !ap5.e) {
            super.a(canvas, j, i, i2, f2);
            return;
        }
        i(System.currentTimeMillis());
        d(canvas, f2);
        k();
    }

    @Override // eu3
    public final void b(Canvas canvas, Bitmap bitmap, Paint paint) {
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
    }

    @Override // eu3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            u9a u9aVar = (u9a) arrayList.get(i);
            if (!u9aVar.b) {
                if (u9aVar.a) {
                    u9aVar.F.setBounds(u9aVar.G);
                    u9aVar.F.draw(canvas);
                } else {
                    ImageReceiver imageReceiver = u9aVar.r;
                    if (imageReceiver != null) {
                        imageReceiver.h(canvas, u9aVar.f[this.L]);
                    }
                }
            }
            i++;
        }
    }

    @Override // eu3
    public final void d(Canvas canvas, float f) {
        Drawable drawable;
        int i;
        maa maaVar = this.U.n3;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            int i2 = 0;
            float f2 = f;
            int i3 = 0;
            while (i3 < this.P.size()) {
                u9a u9aVar = (u9a) this.P.get(i3);
                if (!u9aVar.b) {
                    float scaleX = u9aVar.getScaleX();
                    int i4 = maaVar.a0;
                    if (i4 == 13) {
                        scaleX *= 0.87f;
                    }
                    float f3 = u9aVar.O;
                    if (f3 != 0.0f || (u9aVar.T > 0.0f && i4 != 3 && i4 != 4)) {
                        scaleX *= ((1.0f - Math.max((i4 == 3 || i4 == 4) ? 1.0f : u9aVar.T * 0.7f, f3)) * 0.2f) + 0.8f;
                    }
                    int i5 = (maaVar.R1 <= 0 || SystemClock.elapsedRealtime() - maaVar.R1 >= maaVar.e()) ? i2 : 1;
                    if (i5 == 0 || maaVar.P1 < 0 || maaVar.Q1 < 0 || maaVar.R1 <= 0) {
                        f2 *= u9aVar.getAlpha();
                    } else {
                        int T = RecyclerView.T(u9aVar);
                        int i6 = maaVar.P1;
                        int i7 = T - i6;
                        int i8 = maaVar.Q1 - i6;
                        if (i7 >= 0 && i7 < i8) {
                            float a = m4f.a((SystemClock.elapsedRealtime() - maaVar.R1) / maaVar.d(), 0.0f, 1.0f);
                            float f4 = i7;
                            float f5 = i8;
                            float f6 = f5 / 4.0f;
                            float s = bm.s(a, f4, f5, f6);
                            scaleX *= (this.T.getInterpolation(bm.s(a, f4, f5, f6)) * 0.5f) + 0.5f;
                            f2 = s;
                        }
                    }
                    Rect rect = bm.Q;
                    rect.set(u9aVar.getPaddingLeft() + ((int) u9aVar.getX()), u9aVar.getPaddingTop(), (u9aVar.getWidth() + ((int) u9aVar.getX())) - u9aVar.getPaddingRight(), u9aVar.getHeight() - u9aVar.getPaddingBottom());
                    if (!maaVar.y1 && i5 == 0) {
                        rect.offset(i2, (int) u9aVar.getTranslationY());
                    }
                    if (u9aVar.a) {
                        drawable = maaVar.getPremiumStar();
                        int i9 = maaVar.a0;
                        if (i9 == 5 || i9 == 10 || i9 == 9 || i9 == 7) {
                            rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                        }
                        drawable.setBounds(rect);
                        drawable.setAlpha(rv7.d4);
                    } else if (u9aVar.s || u9aVar.R) {
                        ImageReceiver imageReceiver = u9aVar.h;
                        if (imageReceiver != null) {
                            imageReceiver.j0(rect);
                        }
                        drawable = null;
                    } else if ((u9aVar.e != null || maaVar.a0 == 13) && !u9aVar.b && (drawable = u9aVar.F) != null) {
                        drawable.setAlpha(rv7.d4);
                        drawable.setBounds(rect);
                    }
                    PorterDuffColorFilter porterDuffColorFilter = maaVar.l1;
                    if (porterDuffColorFilter != null) {
                        Drawable drawable2 = u9aVar.F;
                        if (drawable2 instanceof qm) {
                            drawable2.setColorFilter(porterDuffColorFilter);
                        }
                    }
                    float f7 = this.R;
                    u9aVar.P = f7;
                    u9aVar.Q = i3;
                    if (scaleX != 1.0f || f7 < 1.0f) {
                        canvas.save();
                        float f8 = u9aVar.T;
                        if (f8 > 1.0f && (i = maaVar.a0) != 3 && i != 4 && i != 6) {
                            float U1 = bm.U1(1.0f, 0.85f, f8);
                            canvas.scale(U1, U1, rect.centerX(), rect.centerY());
                        }
                        int i10 = maaVar.a0;
                        if (i10 == 6 || i10 == 13 || i10 == 14) {
                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                        } else {
                            u9aVar.getHeight();
                            float f9 = this.R;
                            if (f9 < 1.0f) {
                                canvas.scale(1.0f, f9, 0.0f, 0.0f);
                                canvas.skew((1.0f - this.R) * (1.0f - ((i3 * 2.0f) / this.P.size())), 0.0f);
                            }
                        }
                        m(canvas, drawable, u9aVar, f2);
                        canvas.restore();
                    } else {
                        m(canvas, drawable, u9aVar, f2);
                    }
                }
                i3++;
                i2 = 0;
            }
            canvas.restore();
        }
    }

    @Override // eu3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.U.n3.i0.invalidate();
                return;
            }
            ut5 ut5Var = ((u9a) arrayList.get(i)).f[this.L];
            if (ut5Var != null) {
                ut5Var.c();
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
    @Override // eu3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(long j) {
        int i;
        int i2;
        float f;
        int i3;
        ut5[] ut5VarArr;
        float alpha;
        ImageReceiver imageReceiver;
        Rect rect;
        int i4;
        Drawable premiumStar;
        maa maaVar = this.U.n3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.P.size()) {
            u9a u9aVar = (u9a) this.P.get(i6);
            boolean z = u9aVar.b;
            ut5[] ut5VarArr2 = u9aVar.f;
            if (!z) {
                if (u9aVar.a) {
                    premiumStar = maaVar.getPremiumStar();
                    int i7 = maaVar.a0;
                    float f2 = (i7 == 5 || i7 == 10 || i7 == 9 || i7 == 7) ? 1.3f : 1.0f;
                    float f3 = u9aVar.O;
                    if (f3 != 0.0f || u9aVar.T > 0.0f) {
                        f2 *= ((1.0f - Math.max(u9aVar.T * 0.8f, f3)) * 0.2f) + 0.8f;
                    }
                    if (premiumStar != null) {
                        premiumStar.setAlpha(rv7.d4);
                        int width = (u9aVar.getWidth() - u9aVar.getPaddingLeft()) - u9aVar.getPaddingRight();
                        int height = (u9aVar.getHeight() - u9aVar.getPaddingTop()) - u9aVar.getPaddingBottom();
                        Rect rect2 = bm.Q;
                        float f4 = width / 2.0f;
                        float f5 = height / 2.0f;
                        rect2.set((int) ((u9aVar.getWidth() / 2.0f) - ((u9aVar.getScaleX() * f4) * f2)), (int) ((u9aVar.getHeight() / 2.0f) - ((u9aVar.getScaleY() * f5) * f2)), (int) ((u9aVar.getScaleX() * f4 * f2) + (u9aVar.getWidth() / 2.0f)), (int) ((u9aVar.getScaleY() * f5 * f2) + (u9aVar.getHeight() / 2.0f)));
                        rect2.offset(u9aVar.getLeft() - this.O, i5);
                        Rect rect3 = u9aVar.G;
                        if (rect3 == null) {
                            rect3 = new Rect();
                            u9aVar.G = rect3;
                        }
                        rect3.set(rect2);
                        u9aVar.setDrawable(premiumStar);
                        arrayList.add(u9aVar);
                    }
                } else {
                    if (maaVar.R1 <= 0) {
                        f = 4.0f;
                    } else if (SystemClock.elapsedRealtime() - maaVar.R1 >= maaVar.e()) {
                        f = 4.0f;
                    } else if (maaVar.P1 < 0 || maaVar.Q1 < 0 || maaVar.R1 <= 0) {
                        i3 = i6;
                        f = 4.0f;
                        ut5VarArr = ut5VarArr2;
                        alpha = u9aVar.getAlpha() * 1.0f;
                        if (!u9aVar.s || u9aVar.R) {
                            imageReceiver = u9aVar.h;
                            imageReceiver.setAlpha(alpha);
                        } else {
                            if (u9aVar.e != null) {
                                Drawable drawable = u9aVar.F;
                                qm qmVar = drawable instanceof qm ? (qm) drawable : null;
                                if (qmVar != null && (imageReceiver = qmVar.k) != null) {
                                    qmVar.setAlpha((int) (alpha * 255.0f));
                                    u9aVar.setDrawable(qmVar);
                                    u9aVar.F.setColorFilter(maaVar.l1);
                                }
                            }
                            i2 = i3;
                            i = 0;
                            i6 = i2 + 1;
                            i5 = i;
                        }
                        imageReceiver.S((maaVar.M1 || (maaVar.N1 && u9aVar.M)) ? false : true);
                        if (u9aVar.M) {
                            imageReceiver.q0(bm.M(f));
                        } else {
                            imageReceiver.q0(0);
                        }
                        int i8 = this.L;
                        ut5 Q = imageReceiver.Q(ut5VarArr[i8], i8);
                        ut5VarArr[i8] = Q;
                        Q.c = j;
                        u9aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                            u9aVar.r.y().R(j);
                        }
                        if (u9aVar.r.m() != null) {
                            u9aVar.r.m().D(j);
                        }
                        u9aVar.getWidth();
                        u9aVar.getPaddingLeft();
                        u9aVar.getPaddingRight();
                        u9aVar.getHeight();
                        u9aVar.getPaddingTop();
                        u9aVar.getPaddingBottom();
                        rect = bm.Q;
                        rect.set(u9aVar.getPaddingLeft(), u9aVar.getPaddingTop(), u9aVar.getWidth() - u9aVar.getPaddingRight(), u9aVar.getHeight() - u9aVar.getPaddingBottom());
                        if (u9aVar.M && (i4 = maaVar.a0) != 3 && i4 != 4) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((u9aVar.getLeft() + ((int) u9aVar.getTranslationX())) - this.O, 0);
                        ut5VarArr[i8].d(rect);
                        u9aVar.P = 1.0f;
                        i2 = i3;
                        u9aVar.Q = i2;
                        arrayList.add(u9aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    } else {
                        int T = RecyclerView.T(u9aVar);
                        int i9 = maaVar.P1;
                        int i10 = T - i9;
                        int i11 = maaVar.Q1 - i9;
                        if (i10 < 0 || i10 >= i11) {
                            i3 = i6;
                            f = 4.0f;
                            ut5VarArr = ut5VarArr2;
                            alpha = 1.0f;
                        } else {
                            f = 4.0f;
                            ut5VarArr = ut5VarArr2;
                            i3 = i6;
                            float a = m4f.a((SystemClock.elapsedRealtime() - maaVar.R1) / maaVar.d(), 0.0f, 1.0f);
                            float f6 = i10;
                            float f7 = i11;
                            float f8 = f7 / 4.0f;
                            float s = bm.s(a, f6, f7, f8);
                            this.T.getInterpolation(bm.s(a, f6, f7, f8));
                            alpha = s * 1.0f;
                        }
                        if (u9aVar.s) {
                        }
                        imageReceiver = u9aVar.h;
                        imageReceiver.setAlpha(alpha);
                        imageReceiver.S((maaVar.M1 || (maaVar.N1 && u9aVar.M)) ? false : true);
                        if (u9aVar.M) {
                        }
                        int i82 = this.L;
                        ut5 Q2 = imageReceiver.Q(ut5VarArr[i82], i82);
                        ut5VarArr[i82] = Q2;
                        Q2.c = j;
                        u9aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                        }
                        if (u9aVar.r.m() != null) {
                        }
                        u9aVar.getWidth();
                        u9aVar.getPaddingLeft();
                        u9aVar.getPaddingRight();
                        u9aVar.getHeight();
                        u9aVar.getPaddingTop();
                        u9aVar.getPaddingBottom();
                        rect = bm.Q;
                        rect.set(u9aVar.getPaddingLeft(), u9aVar.getPaddingTop(), u9aVar.getWidth() - u9aVar.getPaddingRight(), u9aVar.getHeight() - u9aVar.getPaddingBottom());
                        if (u9aVar.M) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((u9aVar.getLeft() + ((int) u9aVar.getTranslationX())) - this.O, 0);
                        ut5VarArr[i82].d(rect);
                        u9aVar.P = 1.0f;
                        i2 = i3;
                        u9aVar.Q = i2;
                        arrayList.add(u9aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    }
                    i3 = i6;
                    ut5VarArr = ut5VarArr2;
                    alpha = u9aVar.getAlpha() * 1.0f;
                    if (u9aVar.s) {
                    }
                    imageReceiver = u9aVar.h;
                    imageReceiver.setAlpha(alpha);
                    imageReceiver.S((maaVar.M1 || (maaVar.N1 && u9aVar.M)) ? false : true);
                    if (u9aVar.M) {
                    }
                    int i822 = this.L;
                    ut5 Q22 = imageReceiver.Q(ut5VarArr[i822], i822);
                    ut5VarArr[i822] = Q22;
                    Q22.c = j;
                    u9aVar.r = imageReceiver;
                    if (imageReceiver.y() != null) {
                    }
                    if (u9aVar.r.m() != null) {
                    }
                    u9aVar.getWidth();
                    u9aVar.getPaddingLeft();
                    u9aVar.getPaddingRight();
                    u9aVar.getHeight();
                    u9aVar.getPaddingTop();
                    u9aVar.getPaddingBottom();
                    rect = bm.Q;
                    rect.set(u9aVar.getPaddingLeft(), u9aVar.getPaddingTop(), u9aVar.getWidth() - u9aVar.getPaddingRight(), u9aVar.getHeight() - u9aVar.getPaddingBottom());
                    if (u9aVar.M) {
                    }
                    i = 0;
                    rect.offset((u9aVar.getLeft() + ((int) u9aVar.getTranslationX())) - this.O, 0);
                    ut5VarArr[i822].d(rect);
                    u9aVar.P = 1.0f;
                    i2 = i3;
                    u9aVar.Q = i2;
                    arrayList.add(u9aVar);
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

    public final void m(Canvas canvas, Drawable drawable, u9a u9aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.U.n3.l1);
        } else if ((u9aVar.s || u9aVar.R) && u9aVar.h != null) {
            canvas.save();
            ImageReceiver imageReceiver = u9aVar.h;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), u9aVar.h.x());
            u9aVar.h.setAlpha(f);
            u9aVar.h.h(canvas, null);
            canvas.restore();
        }
    }
}
