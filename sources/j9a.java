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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class j9a extends cu3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public float R = 1.0f;
    public final boolean S = we6.e(8200);
    public final OvershootInterpolator T = new OvershootInterpolator(3.0f);
    public final /* synthetic */ k9a U;

    public j9a(k9a k9aVar) {
        this.U = k9aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c3  */
    @Override // cu3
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
                this.R = (c4f.a((-((view.getY() - this.U.getHeight()) + this.U.getPaddingBottom())) / view.getHeight(), 0.0f, 1.0f) * 0.75f) + 0.25f;
            }
        }
        k9a k9aVar = this.U;
        boolean z2 = true;
        boolean z3 = k9aVar.n3.a0 == 13 || this.R < 1.0f || k9aVar.e0() || this.P.size() <= 4 || !this.S || this.U.n3.g() || (i3 = this.U.n3.a0) == 4 || i3 == 6;
        if (!z3) {
            if (this.U.n3.R1 > 0) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                jaa jaaVar = this.U.n3;
                if (elapsedRealtime - jaaVar.R1 < jaaVar.e()) {
                    z = true;
                    for (int i4 = 0; i4 < this.P.size(); i4++) {
                        r9a r9aVar = (r9a) this.P.get(i4);
                        if (r9aVar.O != 0.0f || r9aVar.T != 0.0f || r9aVar.J != null || r9aVar.getTranslationX() != 0.0f || r9aVar.getTranslationY() != 0.0f || r9aVar.getAlpha() != 1.0f) {
                            break;
                        }
                        if (z) {
                            int i5 = r9aVar.c;
                            jaa jaaVar2 = this.U.n3;
                            if (i5 > jaaVar2.P1 && i5 < jaaVar2.Q1) {
                                break;
                            }
                        }
                        if (r9aVar.R) {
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
        float f2 = yo5.b ? 1.0f : f;
        if (!z2 && !yo5.e) {
            super.a(canvas, j, i, i2, f2);
            return;
        }
        i(System.currentTimeMillis());
        d(canvas, f2);
        k();
    }

    @Override // cu3
    public final void b(Canvas canvas, Bitmap bitmap, Paint paint) {
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
    }

    @Override // cu3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            r9a r9aVar = (r9a) arrayList.get(i);
            if (!r9aVar.b) {
                if (r9aVar.a) {
                    r9aVar.F.setBounds(r9aVar.G);
                    r9aVar.F.draw(canvas);
                } else {
                    ImageReceiver imageReceiver = r9aVar.r;
                    if (imageReceiver != null) {
                        imageReceiver.h(canvas, r9aVar.f[this.L]);
                    }
                }
            }
            i++;
        }
    }

    @Override // cu3
    public final void d(Canvas canvas, float f) {
        Drawable drawable;
        int i;
        jaa jaaVar = this.U.n3;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            int i2 = 0;
            float f2 = f;
            int i3 = 0;
            while (i3 < this.P.size()) {
                r9a r9aVar = (r9a) this.P.get(i3);
                if (!r9aVar.b) {
                    float scaleX = r9aVar.getScaleX();
                    int i4 = jaaVar.a0;
                    if (i4 == 13) {
                        scaleX *= 0.87f;
                    }
                    float f3 = r9aVar.O;
                    if (f3 != 0.0f || (r9aVar.T > 0.0f && i4 != 3 && i4 != 4)) {
                        scaleX *= ((1.0f - Math.max((i4 == 3 || i4 == 4) ? 1.0f : r9aVar.T * 0.7f, f3)) * 0.2f) + 0.8f;
                    }
                    int i5 = (jaaVar.R1 <= 0 || SystemClock.elapsedRealtime() - jaaVar.R1 >= jaaVar.e()) ? i2 : 1;
                    if (i5 == 0 || jaaVar.P1 < 0 || jaaVar.Q1 < 0 || jaaVar.R1 <= 0) {
                        f2 *= r9aVar.getAlpha();
                    } else {
                        int T = RecyclerView.T(r9aVar);
                        int i6 = jaaVar.P1;
                        int i7 = T - i6;
                        int i8 = jaaVar.Q1 - i6;
                        if (i7 >= 0 && i7 < i8) {
                            float a = c4f.a((SystemClock.elapsedRealtime() - jaaVar.R1) / jaaVar.d(), 0.0f, 1.0f);
                            float f4 = i7;
                            float f5 = i8;
                            float f6 = f5 / 4.0f;
                            float s = bm.s(a, f4, f5, f6);
                            scaleX *= (this.T.getInterpolation(bm.s(a, f4, f5, f6)) * 0.5f) + 0.5f;
                            f2 = s;
                        }
                    }
                    Rect rect = bm.Q;
                    rect.set(r9aVar.getPaddingLeft() + ((int) r9aVar.getX()), r9aVar.getPaddingTop(), (r9aVar.getWidth() + ((int) r9aVar.getX())) - r9aVar.getPaddingRight(), r9aVar.getHeight() - r9aVar.getPaddingBottom());
                    if (!jaaVar.y1 && i5 == 0) {
                        rect.offset(i2, (int) r9aVar.getTranslationY());
                    }
                    if (r9aVar.a) {
                        drawable = jaaVar.getPremiumStar();
                        int i9 = jaaVar.a0;
                        if (i9 == 5 || i9 == 10 || i9 == 9 || i9 == 7) {
                            rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                        }
                        drawable.setBounds(rect);
                        drawable.setAlpha(ov7.d4);
                    } else if (r9aVar.s || r9aVar.R) {
                        ImageReceiver imageReceiver = r9aVar.h;
                        if (imageReceiver != null) {
                            imageReceiver.j0(rect);
                        }
                        drawable = null;
                    } else if ((r9aVar.e != null || jaaVar.a0 == 13) && !r9aVar.b && (drawable = r9aVar.F) != null) {
                        drawable.setAlpha(ov7.d4);
                        drawable.setBounds(rect);
                    }
                    PorterDuffColorFilter porterDuffColorFilter = jaaVar.l1;
                    if (porterDuffColorFilter != null) {
                        Drawable drawable2 = r9aVar.F;
                        if (drawable2 instanceof qm) {
                            drawable2.setColorFilter(porterDuffColorFilter);
                        }
                    }
                    float f7 = this.R;
                    r9aVar.P = f7;
                    r9aVar.Q = i3;
                    if (scaleX != 1.0f || f7 < 1.0f) {
                        canvas.save();
                        float f8 = r9aVar.T;
                        if (f8 > 1.0f && (i = jaaVar.a0) != 3 && i != 4 && i != 6) {
                            float U1 = bm.U1(1.0f, 0.85f, f8);
                            canvas.scale(U1, U1, rect.centerX(), rect.centerY());
                        }
                        int i10 = jaaVar.a0;
                        if (i10 == 6 || i10 == 13 || i10 == 14) {
                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                        } else {
                            r9aVar.getHeight();
                            float f9 = this.R;
                            if (f9 < 1.0f) {
                                canvas.scale(1.0f, f9, 0.0f, 0.0f);
                                canvas.skew((1.0f - this.R) * (1.0f - ((i3 * 2.0f) / this.P.size())), 0.0f);
                            }
                        }
                        m(canvas, drawable, r9aVar, f2);
                        canvas.restore();
                    } else {
                        m(canvas, drawable, r9aVar, f2);
                    }
                }
                i3++;
                i2 = 0;
            }
            canvas.restore();
        }
    }

    @Override // cu3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.U.n3.i0.invalidate();
                return;
            }
            st5 st5Var = ((r9a) arrayList.get(i)).f[this.L];
            if (st5Var != null) {
                st5Var.c();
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
    @Override // cu3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(long j) {
        int i;
        int i2;
        float f;
        int i3;
        st5[] st5VarArr;
        float alpha;
        ImageReceiver imageReceiver;
        Rect rect;
        int i4;
        Drawable premiumStar;
        jaa jaaVar = this.U.n3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.P.size()) {
            r9a r9aVar = (r9a) this.P.get(i6);
            boolean z = r9aVar.b;
            st5[] st5VarArr2 = r9aVar.f;
            if (!z) {
                if (r9aVar.a) {
                    premiumStar = jaaVar.getPremiumStar();
                    int i7 = jaaVar.a0;
                    float f2 = (i7 == 5 || i7 == 10 || i7 == 9 || i7 == 7) ? 1.3f : 1.0f;
                    float f3 = r9aVar.O;
                    if (f3 != 0.0f || r9aVar.T > 0.0f) {
                        f2 *= ((1.0f - Math.max(r9aVar.T * 0.8f, f3)) * 0.2f) + 0.8f;
                    }
                    if (premiumStar != null) {
                        premiumStar.setAlpha(ov7.d4);
                        int width = (r9aVar.getWidth() - r9aVar.getPaddingLeft()) - r9aVar.getPaddingRight();
                        int height = (r9aVar.getHeight() - r9aVar.getPaddingTop()) - r9aVar.getPaddingBottom();
                        Rect rect2 = bm.Q;
                        float f4 = width / 2.0f;
                        float f5 = height / 2.0f;
                        rect2.set((int) ((r9aVar.getWidth() / 2.0f) - ((r9aVar.getScaleX() * f4) * f2)), (int) ((r9aVar.getHeight() / 2.0f) - ((r9aVar.getScaleY() * f5) * f2)), (int) ((r9aVar.getScaleX() * f4 * f2) + (r9aVar.getWidth() / 2.0f)), (int) ((r9aVar.getScaleY() * f5 * f2) + (r9aVar.getHeight() / 2.0f)));
                        rect2.offset(r9aVar.getLeft() - this.O, i5);
                        Rect rect3 = r9aVar.G;
                        if (rect3 == null) {
                            rect3 = new Rect();
                            r9aVar.G = rect3;
                        }
                        rect3.set(rect2);
                        r9aVar.setDrawable(premiumStar);
                        arrayList.add(r9aVar);
                    }
                } else {
                    if (jaaVar.R1 <= 0) {
                        f = 4.0f;
                    } else if (SystemClock.elapsedRealtime() - jaaVar.R1 >= jaaVar.e()) {
                        f = 4.0f;
                    } else if (jaaVar.P1 < 0 || jaaVar.Q1 < 0 || jaaVar.R1 <= 0) {
                        i3 = i6;
                        f = 4.0f;
                        st5VarArr = st5VarArr2;
                        alpha = r9aVar.getAlpha() * 1.0f;
                        if (!r9aVar.s || r9aVar.R) {
                            imageReceiver = r9aVar.h;
                            imageReceiver.setAlpha(alpha);
                        } else {
                            if (r9aVar.e != null) {
                                Drawable drawable = r9aVar.F;
                                qm qmVar = drawable instanceof qm ? (qm) drawable : null;
                                if (qmVar != null && (imageReceiver = qmVar.k) != null) {
                                    qmVar.setAlpha((int) (alpha * 255.0f));
                                    r9aVar.setDrawable(qmVar);
                                    r9aVar.F.setColorFilter(jaaVar.l1);
                                }
                            }
                            i2 = i3;
                            i = 0;
                            i6 = i2 + 1;
                            i5 = i;
                        }
                        imageReceiver.S((jaaVar.M1 || (jaaVar.N1 && r9aVar.M)) ? false : true);
                        if (r9aVar.M) {
                            imageReceiver.q0(bm.M(f));
                        } else {
                            imageReceiver.q0(0);
                        }
                        int i8 = this.L;
                        st5 Q = imageReceiver.Q(st5VarArr[i8], i8);
                        st5VarArr[i8] = Q;
                        Q.c = j;
                        r9aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                            r9aVar.r.y().R(j);
                        }
                        if (r9aVar.r.m() != null) {
                            r9aVar.r.m().D(j);
                        }
                        r9aVar.getWidth();
                        r9aVar.getPaddingLeft();
                        r9aVar.getPaddingRight();
                        r9aVar.getHeight();
                        r9aVar.getPaddingTop();
                        r9aVar.getPaddingBottom();
                        rect = bm.Q;
                        rect.set(r9aVar.getPaddingLeft(), r9aVar.getPaddingTop(), r9aVar.getWidth() - r9aVar.getPaddingRight(), r9aVar.getHeight() - r9aVar.getPaddingBottom());
                        if (r9aVar.M && (i4 = jaaVar.a0) != 3 && i4 != 4) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((r9aVar.getLeft() + ((int) r9aVar.getTranslationX())) - this.O, 0);
                        st5VarArr[i8].d(rect);
                        r9aVar.P = 1.0f;
                        i2 = i3;
                        r9aVar.Q = i2;
                        arrayList.add(r9aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    } else {
                        int T = RecyclerView.T(r9aVar);
                        int i9 = jaaVar.P1;
                        int i10 = T - i9;
                        int i11 = jaaVar.Q1 - i9;
                        if (i10 < 0 || i10 >= i11) {
                            i3 = i6;
                            f = 4.0f;
                            st5VarArr = st5VarArr2;
                            alpha = 1.0f;
                        } else {
                            f = 4.0f;
                            st5VarArr = st5VarArr2;
                            i3 = i6;
                            float a = c4f.a((SystemClock.elapsedRealtime() - jaaVar.R1) / jaaVar.d(), 0.0f, 1.0f);
                            float f6 = i10;
                            float f7 = i11;
                            float f8 = f7 / 4.0f;
                            float s = bm.s(a, f6, f7, f8);
                            this.T.getInterpolation(bm.s(a, f6, f7, f8));
                            alpha = s * 1.0f;
                        }
                        if (r9aVar.s) {
                        }
                        imageReceiver = r9aVar.h;
                        imageReceiver.setAlpha(alpha);
                        imageReceiver.S((jaaVar.M1 || (jaaVar.N1 && r9aVar.M)) ? false : true);
                        if (r9aVar.M) {
                        }
                        int i82 = this.L;
                        st5 Q2 = imageReceiver.Q(st5VarArr[i82], i82);
                        st5VarArr[i82] = Q2;
                        Q2.c = j;
                        r9aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                        }
                        if (r9aVar.r.m() != null) {
                        }
                        r9aVar.getWidth();
                        r9aVar.getPaddingLeft();
                        r9aVar.getPaddingRight();
                        r9aVar.getHeight();
                        r9aVar.getPaddingTop();
                        r9aVar.getPaddingBottom();
                        rect = bm.Q;
                        rect.set(r9aVar.getPaddingLeft(), r9aVar.getPaddingTop(), r9aVar.getWidth() - r9aVar.getPaddingRight(), r9aVar.getHeight() - r9aVar.getPaddingBottom());
                        if (r9aVar.M) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((r9aVar.getLeft() + ((int) r9aVar.getTranslationX())) - this.O, 0);
                        st5VarArr[i82].d(rect);
                        r9aVar.P = 1.0f;
                        i2 = i3;
                        r9aVar.Q = i2;
                        arrayList.add(r9aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    }
                    i3 = i6;
                    st5VarArr = st5VarArr2;
                    alpha = r9aVar.getAlpha() * 1.0f;
                    if (r9aVar.s) {
                    }
                    imageReceiver = r9aVar.h;
                    imageReceiver.setAlpha(alpha);
                    imageReceiver.S((jaaVar.M1 || (jaaVar.N1 && r9aVar.M)) ? false : true);
                    if (r9aVar.M) {
                    }
                    int i822 = this.L;
                    st5 Q22 = imageReceiver.Q(st5VarArr[i822], i822);
                    st5VarArr[i822] = Q22;
                    Q22.c = j;
                    r9aVar.r = imageReceiver;
                    if (imageReceiver.y() != null) {
                    }
                    if (r9aVar.r.m() != null) {
                    }
                    r9aVar.getWidth();
                    r9aVar.getPaddingLeft();
                    r9aVar.getPaddingRight();
                    r9aVar.getHeight();
                    r9aVar.getPaddingTop();
                    r9aVar.getPaddingBottom();
                    rect = bm.Q;
                    rect.set(r9aVar.getPaddingLeft(), r9aVar.getPaddingTop(), r9aVar.getWidth() - r9aVar.getPaddingRight(), r9aVar.getHeight() - r9aVar.getPaddingBottom());
                    if (r9aVar.M) {
                    }
                    i = 0;
                    rect.offset((r9aVar.getLeft() + ((int) r9aVar.getTranslationX())) - this.O, 0);
                    st5VarArr[i822].d(rect);
                    r9aVar.P = 1.0f;
                    i2 = i3;
                    r9aVar.Q = i2;
                    arrayList.add(r9aVar);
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

    public final void m(Canvas canvas, Drawable drawable, r9a r9aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.U.n3.l1);
        } else if ((r9aVar.s || r9aVar.R) && r9aVar.h != null) {
            canvas.save();
            ImageReceiver imageReceiver = r9aVar.h;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), r9aVar.h.x());
            r9aVar.h.setAlpha(f);
            r9aVar.h.h(canvas, null);
            canvas.restore();
        }
    }
}
