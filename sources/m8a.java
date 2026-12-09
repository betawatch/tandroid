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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class m8a extends qt3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public float R = 1.0f;
    public final boolean S = be6.e(8200);
    public final OvershootInterpolator T = new OvershootInterpolator(3.0f);
    public final /* synthetic */ n8a U;

    public m8a(n8a n8aVar) {
        this.U = n8aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c3  */
    @Override // qt3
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
                this.R = (r2f.a((-((view.getY() - this.U.getHeight()) + this.U.getPaddingBottom())) / view.getHeight(), 0.0f, 1.0f) * 0.75f) + 0.25f;
            }
        }
        n8a n8aVar = this.U;
        boolean z2 = true;
        boolean z3 = n8aVar.n3.a0 == 13 || this.R < 1.0f || n8aVar.d0() || this.P.size() <= 4 || !this.S || this.U.n3.g() || (i3 = this.U.n3.a0) == 4 || i3 == 6;
        if (!z3) {
            if (this.U.n3.R1 > 0) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                m9a m9aVar = this.U.n3;
                if (elapsedRealtime - m9aVar.R1 < m9aVar.e()) {
                    z = true;
                    for (int i4 = 0; i4 < this.P.size(); i4++) {
                        u8a u8aVar = (u8a) this.P.get(i4);
                        if (u8aVar.O != 0.0f || u8aVar.T != 0.0f || u8aVar.J != null || u8aVar.getTranslationX() != 0.0f || u8aVar.getTranslationY() != 0.0f || u8aVar.getAlpha() != 1.0f) {
                            break;
                        }
                        if (z) {
                            int i5 = u8aVar.c;
                            m9a m9aVar2 = this.U.n3;
                            if (i5 > m9aVar2.P1 && i5 < m9aVar2.Q1) {
                                break;
                            }
                        }
                        if (u8aVar.R) {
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
        float f2 = eo5.b ? 1.0f : f;
        if (!z2 && !eo5.e) {
            super.a(canvas, j, i, i2, f2);
            return;
        }
        i(System.currentTimeMillis());
        d(canvas, f2);
        k();
    }

    @Override // qt3
    public final void b(Canvas canvas, Bitmap bitmap, Paint paint) {
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
    }

    @Override // qt3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            u8a u8aVar = (u8a) arrayList.get(i);
            if (!u8aVar.b) {
                if (u8aVar.a) {
                    u8aVar.F.setBounds(u8aVar.G);
                    u8aVar.F.draw(canvas);
                } else {
                    ImageReceiver imageReceiver = u8aVar.r;
                    if (imageReceiver != null) {
                        imageReceiver.h(canvas, u8aVar.f[this.L]);
                    }
                }
            }
            i++;
        }
    }

    @Override // qt3
    public final void d(Canvas canvas, float f) {
        Drawable drawable;
        int i;
        m9a m9aVar = this.U.n3;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            int i2 = 0;
            float f2 = f;
            int i3 = 0;
            while (i3 < this.P.size()) {
                u8a u8aVar = (u8a) this.P.get(i3);
                if (!u8aVar.b) {
                    float scaleX = u8aVar.getScaleX();
                    int i4 = m9aVar.a0;
                    if (i4 == 13) {
                        scaleX *= 0.87f;
                    }
                    float f3 = u8aVar.O;
                    if (f3 != 0.0f || (u8aVar.T > 0.0f && i4 != 3 && i4 != 4)) {
                        scaleX *= ((1.0f - Math.max((i4 == 3 || i4 == 4) ? 1.0f : u8aVar.T * 0.7f, f3)) * 0.2f) + 0.8f;
                    }
                    int i5 = (m9aVar.R1 <= 0 || SystemClock.elapsedRealtime() - m9aVar.R1 >= m9aVar.e()) ? i2 : 1;
                    if (i5 == 0 || m9aVar.P1 < 0 || m9aVar.Q1 < 0 || m9aVar.R1 <= 0) {
                        f2 *= u8aVar.getAlpha();
                    } else {
                        int S = RecyclerView.S(u8aVar);
                        int i6 = m9aVar.P1;
                        int i7 = S - i6;
                        int i8 = m9aVar.Q1 - i6;
                        if (i7 >= 0 && i7 < i8) {
                            float a = r2f.a((SystemClock.elapsedRealtime() - m9aVar.R1) / m9aVar.d(), 0.0f, 1.0f);
                            float f4 = i7;
                            float f5 = i8;
                            float f6 = f5 / 4.0f;
                            float s = bm.s(a, f4, f5, f6);
                            scaleX *= (this.T.getInterpolation(bm.s(a, f4, f5, f6)) * 0.5f) + 0.5f;
                            f2 = s;
                        }
                    }
                    Rect rect = bm.Q;
                    rect.set(u8aVar.getPaddingLeft() + ((int) u8aVar.getX()), u8aVar.getPaddingTop(), (u8aVar.getWidth() + ((int) u8aVar.getX())) - u8aVar.getPaddingRight(), u8aVar.getHeight() - u8aVar.getPaddingBottom());
                    if (!m9aVar.y1 && i5 == 0) {
                        rect.offset(i2, (int) u8aVar.getTranslationY());
                    }
                    if (u8aVar.a) {
                        drawable = m9aVar.getPremiumStar();
                        int i9 = m9aVar.a0;
                        if (i9 == 5 || i9 == 10 || i9 == 9 || i9 == 7) {
                            rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                        }
                        drawable.setBounds(rect);
                        drawable.setAlpha(dv7.d4);
                    } else if (u8aVar.s || u8aVar.R) {
                        ImageReceiver imageReceiver = u8aVar.h;
                        if (imageReceiver != null) {
                            imageReceiver.j0(rect);
                        }
                        drawable = null;
                    } else if ((u8aVar.e != null || m9aVar.a0 == 13) && !u8aVar.b && (drawable = u8aVar.F) != null) {
                        drawable.setAlpha(dv7.d4);
                        drawable.setBounds(rect);
                    }
                    PorterDuffColorFilter porterDuffColorFilter = m9aVar.l1;
                    if (porterDuffColorFilter != null) {
                        Drawable drawable2 = u8aVar.F;
                        if (drawable2 instanceof qm) {
                            drawable2.setColorFilter(porterDuffColorFilter);
                        }
                    }
                    float f7 = this.R;
                    u8aVar.P = f7;
                    u8aVar.Q = i3;
                    if (scaleX != 1.0f || f7 < 1.0f) {
                        canvas.save();
                        float f8 = u8aVar.T;
                        if (f8 > 1.0f && (i = m9aVar.a0) != 3 && i != 4 && i != 6) {
                            float U1 = bm.U1(1.0f, 0.85f, f8);
                            canvas.scale(U1, U1, rect.centerX(), rect.centerY());
                        }
                        int i10 = m9aVar.a0;
                        if (i10 == 6 || i10 == 13 || i10 == 14) {
                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                        } else {
                            u8aVar.getHeight();
                            float f9 = this.R;
                            if (f9 < 1.0f) {
                                canvas.scale(1.0f, f9, 0.0f, 0.0f);
                                canvas.skew((1.0f - this.R) * (1.0f - ((i3 * 2.0f) / this.P.size())), 0.0f);
                            }
                        }
                        m(canvas, drawable, u8aVar, f2);
                        canvas.restore();
                    } else {
                        m(canvas, drawable, u8aVar, f2);
                    }
                }
                i3++;
                i2 = 0;
            }
            canvas.restore();
        }
    }

    @Override // qt3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.U.n3.i0.invalidate();
                return;
            }
            ys5 ys5Var = ((u8a) arrayList.get(i)).f[this.L];
            if (ys5Var != null) {
                ys5Var.c();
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
    @Override // qt3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(long j) {
        int i;
        int i2;
        float f;
        int i3;
        ys5[] ys5VarArr;
        float alpha;
        ImageReceiver imageReceiver;
        Rect rect;
        int i4;
        Drawable premiumStar;
        m9a m9aVar = this.U.n3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.P.size()) {
            u8a u8aVar = (u8a) this.P.get(i6);
            boolean z = u8aVar.b;
            ys5[] ys5VarArr2 = u8aVar.f;
            if (!z) {
                if (u8aVar.a) {
                    premiumStar = m9aVar.getPremiumStar();
                    int i7 = m9aVar.a0;
                    float f2 = (i7 == 5 || i7 == 10 || i7 == 9 || i7 == 7) ? 1.3f : 1.0f;
                    float f3 = u8aVar.O;
                    if (f3 != 0.0f || u8aVar.T > 0.0f) {
                        f2 *= ((1.0f - Math.max(u8aVar.T * 0.8f, f3)) * 0.2f) + 0.8f;
                    }
                    if (premiumStar != null) {
                        premiumStar.setAlpha(dv7.d4);
                        int width = (u8aVar.getWidth() - u8aVar.getPaddingLeft()) - u8aVar.getPaddingRight();
                        int height = (u8aVar.getHeight() - u8aVar.getPaddingTop()) - u8aVar.getPaddingBottom();
                        Rect rect2 = bm.Q;
                        float f4 = width / 2.0f;
                        float f5 = height / 2.0f;
                        rect2.set((int) ((u8aVar.getWidth() / 2.0f) - ((u8aVar.getScaleX() * f4) * f2)), (int) ((u8aVar.getHeight() / 2.0f) - ((u8aVar.getScaleY() * f5) * f2)), (int) ((u8aVar.getScaleX() * f4 * f2) + (u8aVar.getWidth() / 2.0f)), (int) ((u8aVar.getScaleY() * f5 * f2) + (u8aVar.getHeight() / 2.0f)));
                        rect2.offset(u8aVar.getLeft() - this.O, i5);
                        Rect rect3 = u8aVar.G;
                        if (rect3 == null) {
                            rect3 = new Rect();
                            u8aVar.G = rect3;
                        }
                        rect3.set(rect2);
                        u8aVar.setDrawable(premiumStar);
                        arrayList.add(u8aVar);
                    }
                } else {
                    if (m9aVar.R1 <= 0) {
                        f = 4.0f;
                    } else if (SystemClock.elapsedRealtime() - m9aVar.R1 >= m9aVar.e()) {
                        f = 4.0f;
                    } else if (m9aVar.P1 < 0 || m9aVar.Q1 < 0 || m9aVar.R1 <= 0) {
                        i3 = i6;
                        f = 4.0f;
                        ys5VarArr = ys5VarArr2;
                        alpha = u8aVar.getAlpha() * 1.0f;
                        if (!u8aVar.s || u8aVar.R) {
                            imageReceiver = u8aVar.h;
                            imageReceiver.setAlpha(alpha);
                        } else {
                            if (u8aVar.e != null) {
                                Drawable drawable = u8aVar.F;
                                qm qmVar = drawable instanceof qm ? (qm) drawable : null;
                                if (qmVar != null && (imageReceiver = qmVar.k) != null) {
                                    qmVar.setAlpha((int) (alpha * 255.0f));
                                    u8aVar.setDrawable(qmVar);
                                    u8aVar.F.setColorFilter(m9aVar.l1);
                                }
                            }
                            i2 = i3;
                            i = 0;
                            i6 = i2 + 1;
                            i5 = i;
                        }
                        imageReceiver.S((m9aVar.M1 || (m9aVar.N1 && u8aVar.M)) ? false : true);
                        if (u8aVar.M) {
                            imageReceiver.q0(bm.M(f));
                        } else {
                            imageReceiver.q0(0);
                        }
                        int i8 = this.L;
                        ys5 Q = imageReceiver.Q(ys5VarArr[i8], i8);
                        ys5VarArr[i8] = Q;
                        Q.c = j;
                        u8aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                            u8aVar.r.y().R(j);
                        }
                        if (u8aVar.r.m() != null) {
                            u8aVar.r.m().D(j);
                        }
                        u8aVar.getWidth();
                        u8aVar.getPaddingLeft();
                        u8aVar.getPaddingRight();
                        u8aVar.getHeight();
                        u8aVar.getPaddingTop();
                        u8aVar.getPaddingBottom();
                        rect = bm.Q;
                        rect.set(u8aVar.getPaddingLeft(), u8aVar.getPaddingTop(), u8aVar.getWidth() - u8aVar.getPaddingRight(), u8aVar.getHeight() - u8aVar.getPaddingBottom());
                        if (u8aVar.M && (i4 = m9aVar.a0) != 3 && i4 != 4) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((u8aVar.getLeft() + ((int) u8aVar.getTranslationX())) - this.O, 0);
                        ys5VarArr[i8].d(rect);
                        u8aVar.P = 1.0f;
                        i2 = i3;
                        u8aVar.Q = i2;
                        arrayList.add(u8aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    } else {
                        int S = RecyclerView.S(u8aVar);
                        int i9 = m9aVar.P1;
                        int i10 = S - i9;
                        int i11 = m9aVar.Q1 - i9;
                        if (i10 < 0 || i10 >= i11) {
                            i3 = i6;
                            f = 4.0f;
                            ys5VarArr = ys5VarArr2;
                            alpha = 1.0f;
                        } else {
                            f = 4.0f;
                            ys5VarArr = ys5VarArr2;
                            i3 = i6;
                            float a = r2f.a((SystemClock.elapsedRealtime() - m9aVar.R1) / m9aVar.d(), 0.0f, 1.0f);
                            float f6 = i10;
                            float f7 = i11;
                            float f8 = f7 / 4.0f;
                            float s = bm.s(a, f6, f7, f8);
                            this.T.getInterpolation(bm.s(a, f6, f7, f8));
                            alpha = s * 1.0f;
                        }
                        if (u8aVar.s) {
                        }
                        imageReceiver = u8aVar.h;
                        imageReceiver.setAlpha(alpha);
                        imageReceiver.S((m9aVar.M1 || (m9aVar.N1 && u8aVar.M)) ? false : true);
                        if (u8aVar.M) {
                        }
                        int i82 = this.L;
                        ys5 Q2 = imageReceiver.Q(ys5VarArr[i82], i82);
                        ys5VarArr[i82] = Q2;
                        Q2.c = j;
                        u8aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                        }
                        if (u8aVar.r.m() != null) {
                        }
                        u8aVar.getWidth();
                        u8aVar.getPaddingLeft();
                        u8aVar.getPaddingRight();
                        u8aVar.getHeight();
                        u8aVar.getPaddingTop();
                        u8aVar.getPaddingBottom();
                        rect = bm.Q;
                        rect.set(u8aVar.getPaddingLeft(), u8aVar.getPaddingTop(), u8aVar.getWidth() - u8aVar.getPaddingRight(), u8aVar.getHeight() - u8aVar.getPaddingBottom());
                        if (u8aVar.M) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((u8aVar.getLeft() + ((int) u8aVar.getTranslationX())) - this.O, 0);
                        ys5VarArr[i82].d(rect);
                        u8aVar.P = 1.0f;
                        i2 = i3;
                        u8aVar.Q = i2;
                        arrayList.add(u8aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    }
                    i3 = i6;
                    ys5VarArr = ys5VarArr2;
                    alpha = u8aVar.getAlpha() * 1.0f;
                    if (u8aVar.s) {
                    }
                    imageReceiver = u8aVar.h;
                    imageReceiver.setAlpha(alpha);
                    imageReceiver.S((m9aVar.M1 || (m9aVar.N1 && u8aVar.M)) ? false : true);
                    if (u8aVar.M) {
                    }
                    int i822 = this.L;
                    ys5 Q22 = imageReceiver.Q(ys5VarArr[i822], i822);
                    ys5VarArr[i822] = Q22;
                    Q22.c = j;
                    u8aVar.r = imageReceiver;
                    if (imageReceiver.y() != null) {
                    }
                    if (u8aVar.r.m() != null) {
                    }
                    u8aVar.getWidth();
                    u8aVar.getPaddingLeft();
                    u8aVar.getPaddingRight();
                    u8aVar.getHeight();
                    u8aVar.getPaddingTop();
                    u8aVar.getPaddingBottom();
                    rect = bm.Q;
                    rect.set(u8aVar.getPaddingLeft(), u8aVar.getPaddingTop(), u8aVar.getWidth() - u8aVar.getPaddingRight(), u8aVar.getHeight() - u8aVar.getPaddingBottom());
                    if (u8aVar.M) {
                    }
                    i = 0;
                    rect.offset((u8aVar.getLeft() + ((int) u8aVar.getTranslationX())) - this.O, 0);
                    ys5VarArr[i822].d(rect);
                    u8aVar.P = 1.0f;
                    i2 = i3;
                    u8aVar.Q = i2;
                    arrayList.add(u8aVar);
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

    public final void m(Canvas canvas, Drawable drawable, u8a u8aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.U.n3.l1);
        } else if ((u8aVar.s || u8aVar.R) && u8aVar.h != null) {
            canvas.save();
            ImageReceiver imageReceiver = u8aVar.h;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), u8aVar.h.x());
            u8aVar.h.setAlpha(f);
            u8aVar.h.h(canvas, null);
            canvas.restore();
        }
    }
}
