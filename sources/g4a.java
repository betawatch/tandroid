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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class g4a extends sr3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public float R = 1.0f;
    public final boolean S = oa6.e(8200);
    public final OvershootInterpolator T = new OvershootInterpolator(3.0f);
    public final /* synthetic */ h4a U;

    public g4a(h4a h4aVar) {
        this.U = h4aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c3  */
    @Override // sr3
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
                this.R = (xxe.a((-((view.getY() - this.U.getHeight()) + this.U.getPaddingBottom())) / view.getHeight(), 0.0f, 1.0f) * 0.75f) + 0.25f;
            }
        }
        h4a h4aVar = this.U;
        boolean z2 = true;
        boolean z3 = h4aVar.m3.a0 == 13 || this.R < 1.0f || h4aVar.d0() || this.P.size() <= 4 || !this.S || this.U.m3.g() || (i3 = this.U.m3.a0) == 4 || i3 == 6;
        if (!z3) {
            if (this.U.m3.R1 > 0) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                f5a f5aVar = this.U.m3;
                if (elapsedRealtime - f5aVar.R1 < f5aVar.e()) {
                    z = true;
                    for (int i4 = 0; i4 < this.P.size(); i4++) {
                        o4a o4aVar = (o4a) this.P.get(i4);
                        if (o4aVar.O != 0.0f || o4aVar.T != 0.0f || o4aVar.J != null || o4aVar.getTranslationX() != 0.0f || o4aVar.getTranslationY() != 0.0f || o4aVar.getAlpha() != 1.0f) {
                            break;
                        }
                        if (z) {
                            int i5 = o4aVar.c;
                            f5a f5aVar2 = this.U.m3;
                            if (i5 > f5aVar2.P1 && i5 < f5aVar2.Q1) {
                                break;
                            }
                        }
                        if (o4aVar.R) {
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
        float f2 = uk5.b ? 1.0f : f;
        if (!z2 && !uk5.e) {
            super.a(canvas, j, i, i2, f2);
            return;
        }
        i(System.currentTimeMillis());
        d(canvas, f2);
        k();
    }

    @Override // sr3
    public final void b(Canvas canvas, Bitmap bitmap, Paint paint) {
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
    }

    @Override // sr3
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                return;
            }
            o4a o4aVar = (o4a) arrayList.get(i);
            if (!o4aVar.b) {
                if (o4aVar.a) {
                    o4aVar.F.setBounds(o4aVar.G);
                    o4aVar.F.draw(canvas);
                } else {
                    ImageReceiver imageReceiver = o4aVar.r;
                    if (imageReceiver != null) {
                        imageReceiver.h(canvas, o4aVar.f[this.L]);
                    }
                }
            }
            i++;
        }
    }

    @Override // sr3
    public final void d(Canvas canvas, float f) {
        Drawable drawable;
        int i;
        f5a f5aVar = this.U.m3;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            int i2 = 0;
            float f2 = f;
            int i3 = 0;
            while (i3 < this.P.size()) {
                o4a o4aVar = (o4a) this.P.get(i3);
                if (!o4aVar.b) {
                    float scaleX = o4aVar.getScaleX();
                    int i4 = f5aVar.a0;
                    if (i4 == 13) {
                        scaleX *= 0.87f;
                    }
                    float f3 = o4aVar.O;
                    if (f3 != 0.0f || (o4aVar.T > 0.0f && i4 != 3 && i4 != 4)) {
                        scaleX *= ((1.0f - Math.max((i4 == 3 || i4 == 4) ? 1.0f : o4aVar.T * 0.7f, f3)) * 0.2f) + 0.8f;
                    }
                    int i5 = (f5aVar.R1 <= 0 || SystemClock.elapsedRealtime() - f5aVar.R1 >= f5aVar.e()) ? i2 : 1;
                    if (i5 == 0 || f5aVar.P1 < 0 || f5aVar.Q1 < 0 || f5aVar.R1 <= 0) {
                        f2 *= o4aVar.getAlpha();
                    } else {
                        int S = RecyclerView.S(o4aVar);
                        int i6 = f5aVar.P1;
                        int i7 = S - i6;
                        int i8 = f5aVar.Q1 - i6;
                        if (i7 >= 0 && i7 < i8) {
                            float a = xxe.a((SystemClock.elapsedRealtime() - f5aVar.R1) / f5aVar.d(), 0.0f, 1.0f);
                            float f4 = i7;
                            float f5 = i8;
                            float f6 = f5 / 4.0f;
                            float s = hl.s(a, f4, f5, f6);
                            scaleX *= (this.T.getInterpolation(hl.s(a, f4, f5, f6)) * 0.5f) + 0.5f;
                            f2 = s;
                        }
                    }
                    Rect rect = hl.Q;
                    rect.set(o4aVar.getPaddingLeft() + ((int) o4aVar.getX()), o4aVar.getPaddingTop(), (o4aVar.getWidth() + ((int) o4aVar.getX())) - o4aVar.getPaddingRight(), o4aVar.getHeight() - o4aVar.getPaddingBottom());
                    if (!f5aVar.y1 && i5 == 0) {
                        rect.offset(i2, (int) o4aVar.getTranslationY());
                    }
                    if (o4aVar.a) {
                        drawable = f5aVar.getPremiumStar();
                        int i9 = f5aVar.a0;
                        if (i9 == 5 || i9 == 10 || i9 == 9 || i9 == 7) {
                            rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                        }
                        drawable.setBounds(rect);
                        drawable.setAlpha(lq7.d4);
                    } else if (o4aVar.s || o4aVar.R) {
                        ImageReceiver imageReceiver = o4aVar.h;
                        if (imageReceiver != null) {
                            imageReceiver.j0(rect);
                        }
                        drawable = null;
                    } else if ((o4aVar.e != null || f5aVar.a0 == 13) && !o4aVar.b && (drawable = o4aVar.F) != null) {
                        drawable.setAlpha(lq7.d4);
                        drawable.setBounds(rect);
                    }
                    PorterDuffColorFilter porterDuffColorFilter = f5aVar.l1;
                    if (porterDuffColorFilter != null) {
                        Drawable drawable2 = o4aVar.F;
                        if (drawable2 instanceof wl) {
                            drawable2.setColorFilter(porterDuffColorFilter);
                        }
                    }
                    float f7 = this.R;
                    o4aVar.P = f7;
                    o4aVar.Q = i3;
                    if (scaleX != 1.0f || f7 < 1.0f) {
                        canvas.save();
                        float f8 = o4aVar.T;
                        if (f8 > 1.0f && (i = f5aVar.a0) != 3 && i != 4 && i != 6) {
                            float S1 = hl.S1(1.0f, 0.85f, f8);
                            canvas.scale(S1, S1, rect.centerX(), rect.centerY());
                        }
                        int i10 = f5aVar.a0;
                        if (i10 == 6 || i10 == 13 || i10 == 14) {
                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                        } else {
                            o4aVar.getHeight();
                            float f9 = this.R;
                            if (f9 < 1.0f) {
                                canvas.scale(1.0f, f9, 0.0f, 0.0f);
                                canvas.skew((1.0f - this.R) * (1.0f - ((i3 * 2.0f) / this.P.size())), 0.0f);
                            }
                        }
                        m(canvas, drawable, o4aVar, f2);
                        canvas.restore();
                    } else {
                        m(canvas, drawable, o4aVar, f2);
                    }
                }
                i3++;
                i2 = 0;
            }
            canvas.restore();
        }
    }

    @Override // sr3
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                this.U.m3.i0.invalidate();
                return;
            }
            op5 op5Var = ((o4a) arrayList.get(i)).f[this.L];
            if (op5Var != null) {
                op5Var.c();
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
    @Override // sr3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(long j) {
        int i;
        int i2;
        float f;
        int i3;
        op5[] op5VarArr;
        float alpha;
        ImageReceiver imageReceiver;
        Rect rect;
        int i4;
        Drawable premiumStar;
        f5a f5aVar = this.U.m3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.P.size()) {
            o4a o4aVar = (o4a) this.P.get(i6);
            boolean z = o4aVar.b;
            op5[] op5VarArr2 = o4aVar.f;
            if (!z) {
                if (o4aVar.a) {
                    premiumStar = f5aVar.getPremiumStar();
                    int i7 = f5aVar.a0;
                    float f2 = (i7 == 5 || i7 == 10 || i7 == 9 || i7 == 7) ? 1.3f : 1.0f;
                    float f3 = o4aVar.O;
                    if (f3 != 0.0f || o4aVar.T > 0.0f) {
                        f2 *= ((1.0f - Math.max(o4aVar.T * 0.8f, f3)) * 0.2f) + 0.8f;
                    }
                    if (premiumStar != null) {
                        premiumStar.setAlpha(lq7.d4);
                        int width = (o4aVar.getWidth() - o4aVar.getPaddingLeft()) - o4aVar.getPaddingRight();
                        int height = (o4aVar.getHeight() - o4aVar.getPaddingTop()) - o4aVar.getPaddingBottom();
                        Rect rect2 = hl.Q;
                        float f4 = width / 2.0f;
                        float f5 = height / 2.0f;
                        rect2.set((int) ((o4aVar.getWidth() / 2.0f) - ((o4aVar.getScaleX() * f4) * f2)), (int) ((o4aVar.getHeight() / 2.0f) - ((o4aVar.getScaleY() * f5) * f2)), (int) ((o4aVar.getScaleX() * f4 * f2) + (o4aVar.getWidth() / 2.0f)), (int) ((o4aVar.getScaleY() * f5 * f2) + (o4aVar.getHeight() / 2.0f)));
                        rect2.offset(o4aVar.getLeft() - this.O, i5);
                        Rect rect3 = o4aVar.G;
                        if (rect3 == null) {
                            rect3 = new Rect();
                            o4aVar.G = rect3;
                        }
                        rect3.set(rect2);
                        o4aVar.setDrawable(premiumStar);
                        arrayList.add(o4aVar);
                    }
                } else {
                    if (f5aVar.R1 <= 0) {
                        f = 4.0f;
                    } else if (SystemClock.elapsedRealtime() - f5aVar.R1 >= f5aVar.e()) {
                        f = 4.0f;
                    } else if (f5aVar.P1 < 0 || f5aVar.Q1 < 0 || f5aVar.R1 <= 0) {
                        i3 = i6;
                        f = 4.0f;
                        op5VarArr = op5VarArr2;
                        alpha = o4aVar.getAlpha() * 1.0f;
                        if (!o4aVar.s || o4aVar.R) {
                            imageReceiver = o4aVar.h;
                            imageReceiver.setAlpha(alpha);
                        } else {
                            if (o4aVar.e != null) {
                                Drawable drawable = o4aVar.F;
                                wl wlVar = drawable instanceof wl ? (wl) drawable : null;
                                if (wlVar != null && (imageReceiver = wlVar.k) != null) {
                                    wlVar.setAlpha((int) (alpha * 255.0f));
                                    o4aVar.setDrawable(wlVar);
                                    o4aVar.F.setColorFilter(f5aVar.l1);
                                }
                            }
                            i2 = i3;
                            i = 0;
                            i6 = i2 + 1;
                            i5 = i;
                        }
                        imageReceiver.S((f5aVar.M1 || (f5aVar.N1 && o4aVar.M)) ? false : true);
                        if (o4aVar.M) {
                            imageReceiver.q0(hl.M(f));
                        } else {
                            imageReceiver.q0(0);
                        }
                        int i8 = this.L;
                        op5 Q = imageReceiver.Q(op5VarArr[i8], i8);
                        op5VarArr[i8] = Q;
                        Q.c = j;
                        o4aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                            o4aVar.r.y().Q(j);
                        }
                        if (o4aVar.r.m() != null) {
                            o4aVar.r.m().D(j);
                        }
                        o4aVar.getWidth();
                        o4aVar.getPaddingLeft();
                        o4aVar.getPaddingRight();
                        o4aVar.getHeight();
                        o4aVar.getPaddingTop();
                        o4aVar.getPaddingBottom();
                        rect = hl.Q;
                        rect.set(o4aVar.getPaddingLeft(), o4aVar.getPaddingTop(), o4aVar.getWidth() - o4aVar.getPaddingRight(), o4aVar.getHeight() - o4aVar.getPaddingBottom());
                        if (o4aVar.M && (i4 = f5aVar.a0) != 3 && i4 != 4) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((o4aVar.getLeft() + ((int) o4aVar.getTranslationX())) - this.O, 0);
                        op5VarArr[i8].d(rect);
                        o4aVar.P = 1.0f;
                        i2 = i3;
                        o4aVar.Q = i2;
                        arrayList.add(o4aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    } else {
                        int S = RecyclerView.S(o4aVar);
                        int i9 = f5aVar.P1;
                        int i10 = S - i9;
                        int i11 = f5aVar.Q1 - i9;
                        if (i10 < 0 || i10 >= i11) {
                            i3 = i6;
                            f = 4.0f;
                            op5VarArr = op5VarArr2;
                            alpha = 1.0f;
                        } else {
                            f = 4.0f;
                            op5VarArr = op5VarArr2;
                            i3 = i6;
                            float a = xxe.a((SystemClock.elapsedRealtime() - f5aVar.R1) / f5aVar.d(), 0.0f, 1.0f);
                            float f6 = i10;
                            float f7 = i11;
                            float f8 = f7 / 4.0f;
                            float s = hl.s(a, f6, f7, f8);
                            this.T.getInterpolation(hl.s(a, f6, f7, f8));
                            alpha = s * 1.0f;
                        }
                        if (o4aVar.s) {
                        }
                        imageReceiver = o4aVar.h;
                        imageReceiver.setAlpha(alpha);
                        imageReceiver.S((f5aVar.M1 || (f5aVar.N1 && o4aVar.M)) ? false : true);
                        if (o4aVar.M) {
                        }
                        int i82 = this.L;
                        op5 Q2 = imageReceiver.Q(op5VarArr[i82], i82);
                        op5VarArr[i82] = Q2;
                        Q2.c = j;
                        o4aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                        }
                        if (o4aVar.r.m() != null) {
                        }
                        o4aVar.getWidth();
                        o4aVar.getPaddingLeft();
                        o4aVar.getPaddingRight();
                        o4aVar.getHeight();
                        o4aVar.getPaddingTop();
                        o4aVar.getPaddingBottom();
                        rect = hl.Q;
                        rect.set(o4aVar.getPaddingLeft(), o4aVar.getPaddingTop(), o4aVar.getWidth() - o4aVar.getPaddingRight(), o4aVar.getHeight() - o4aVar.getPaddingBottom());
                        if (o4aVar.M) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((o4aVar.getLeft() + ((int) o4aVar.getTranslationX())) - this.O, 0);
                        op5VarArr[i82].d(rect);
                        o4aVar.P = 1.0f;
                        i2 = i3;
                        o4aVar.Q = i2;
                        arrayList.add(o4aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    }
                    i3 = i6;
                    op5VarArr = op5VarArr2;
                    alpha = o4aVar.getAlpha() * 1.0f;
                    if (o4aVar.s) {
                    }
                    imageReceiver = o4aVar.h;
                    imageReceiver.setAlpha(alpha);
                    imageReceiver.S((f5aVar.M1 || (f5aVar.N1 && o4aVar.M)) ? false : true);
                    if (o4aVar.M) {
                    }
                    int i822 = this.L;
                    op5 Q22 = imageReceiver.Q(op5VarArr[i822], i822);
                    op5VarArr[i822] = Q22;
                    Q22.c = j;
                    o4aVar.r = imageReceiver;
                    if (imageReceiver.y() != null) {
                    }
                    if (o4aVar.r.m() != null) {
                    }
                    o4aVar.getWidth();
                    o4aVar.getPaddingLeft();
                    o4aVar.getPaddingRight();
                    o4aVar.getHeight();
                    o4aVar.getPaddingTop();
                    o4aVar.getPaddingBottom();
                    rect = hl.Q;
                    rect.set(o4aVar.getPaddingLeft(), o4aVar.getPaddingTop(), o4aVar.getWidth() - o4aVar.getPaddingRight(), o4aVar.getHeight() - o4aVar.getPaddingBottom());
                    if (o4aVar.M) {
                    }
                    i = 0;
                    rect.offset((o4aVar.getLeft() + ((int) o4aVar.getTranslationX())) - this.O, 0);
                    op5VarArr[i822].d(rect);
                    o4aVar.P = 1.0f;
                    i2 = i3;
                    o4aVar.Q = i2;
                    arrayList.add(o4aVar);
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

    public final void m(Canvas canvas, Drawable drawable, o4a o4aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.U.m3.l1);
        } else if ((o4aVar.s || o4aVar.R) && o4aVar.h != null) {
            canvas.save();
            ImageReceiver imageReceiver = o4aVar.h;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), o4aVar.h.x());
            o4aVar.h.setAlpha(f);
            o4aVar.h.h(canvas, null);
            canvas.restore();
        }
    }
}
