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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class i5a extends ns3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public float R = 1.0f;
    public final boolean S = mb6.e(8200);
    public final OvershootInterpolator T = new OvershootInterpolator(3.0f);
    public final /* synthetic */ j5a U;

    public i5a(j5a j5aVar) {
        this.U = j5aVar;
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
                this.R = (aze.a((-((view.getY() - this.U.getHeight()) + this.U.getPaddingBottom())) / view.getHeight(), 0.0f, 1.0f) * 0.75f) + 0.25f;
            }
        }
        j5a j5aVar = this.U;
        boolean z2 = true;
        boolean z3 = j5aVar.m3.a0 == 13 || this.R < 1.0f || j5aVar.d0() || this.P.size() <= 4 || !this.S || this.U.m3.g() || (i3 = this.U.m3.a0) == 4 || i3 == 6;
        if (!z3) {
            if (this.U.m3.R1 > 0) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                h6a h6aVar = this.U.m3;
                if (elapsedRealtime - h6aVar.R1 < h6aVar.e()) {
                    z = true;
                    for (int i4 = 0; i4 < this.P.size(); i4++) {
                        q5a q5aVar = (q5a) this.P.get(i4);
                        if (q5aVar.O != 0.0f || q5aVar.T != 0.0f || q5aVar.J != null || q5aVar.getTranslationX() != 0.0f || q5aVar.getTranslationY() != 0.0f || q5aVar.getAlpha() != 1.0f) {
                            break;
                        }
                        if (z) {
                            int i5 = q5aVar.c;
                            h6a h6aVar2 = this.U.m3;
                            if (i5 > h6aVar2.P1 && i5 < h6aVar2.Q1) {
                                break;
                            }
                        }
                        if (q5aVar.R) {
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
        float f2 = sl5.b ? 1.0f : f;
        if (!z2 && !sl5.e) {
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
            q5a q5aVar = (q5a) arrayList.get(i);
            if (!q5aVar.b) {
                if (q5aVar.a) {
                    q5aVar.F.setBounds(q5aVar.G);
                    q5aVar.F.draw(canvas);
                } else {
                    ImageReceiver imageReceiver = q5aVar.r;
                    if (imageReceiver != null) {
                        imageReceiver.h(canvas, q5aVar.f[this.L]);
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
        h6a h6aVar = this.U.m3;
        if (this.P != null) {
            canvas.save();
            canvas.translate(-this.O, 0.0f);
            int i2 = 0;
            float f2 = f;
            int i3 = 0;
            while (i3 < this.P.size()) {
                q5a q5aVar = (q5a) this.P.get(i3);
                if (!q5aVar.b) {
                    float scaleX = q5aVar.getScaleX();
                    int i4 = h6aVar.a0;
                    if (i4 == 13) {
                        scaleX *= 0.87f;
                    }
                    float f3 = q5aVar.O;
                    if (f3 != 0.0f || (q5aVar.T > 0.0f && i4 != 3 && i4 != 4)) {
                        scaleX *= ((1.0f - Math.max((i4 == 3 || i4 == 4) ? 1.0f : q5aVar.T * 0.7f, f3)) * 0.2f) + 0.8f;
                    }
                    int i5 = (h6aVar.R1 <= 0 || SystemClock.elapsedRealtime() - h6aVar.R1 >= h6aVar.e()) ? i2 : 1;
                    if (i5 == 0 || h6aVar.P1 < 0 || h6aVar.Q1 < 0 || h6aVar.R1 <= 0) {
                        f2 *= q5aVar.getAlpha();
                    } else {
                        int S = RecyclerView.S(q5aVar);
                        int i6 = h6aVar.P1;
                        int i7 = S - i6;
                        int i8 = h6aVar.Q1 - i6;
                        if (i7 >= 0 && i7 < i8) {
                            float a = aze.a((SystemClock.elapsedRealtime() - h6aVar.R1) / h6aVar.d(), 0.0f, 1.0f);
                            float f4 = i7;
                            float f5 = i8;
                            float f6 = f5 / 4.0f;
                            float s = gl.s(a, f4, f5, f6);
                            scaleX *= (this.T.getInterpolation(gl.s(a, f4, f5, f6)) * 0.5f) + 0.5f;
                            f2 = s;
                        }
                    }
                    Rect rect = gl.Q;
                    rect.set(q5aVar.getPaddingLeft() + ((int) q5aVar.getX()), q5aVar.getPaddingTop(), (q5aVar.getWidth() + ((int) q5aVar.getX())) - q5aVar.getPaddingRight(), q5aVar.getHeight() - q5aVar.getPaddingBottom());
                    if (!h6aVar.y1 && i5 == 0) {
                        rect.offset(i2, (int) q5aVar.getTranslationY());
                    }
                    if (q5aVar.a) {
                        drawable = h6aVar.getPremiumStar();
                        int i9 = h6aVar.a0;
                        if (i9 == 5 || i9 == 10 || i9 == 9 || i9 == 7) {
                            rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                        }
                        drawable.setBounds(rect);
                        drawable.setAlpha(nr7.d4);
                    } else if (q5aVar.s || q5aVar.R) {
                        ImageReceiver imageReceiver = q5aVar.h;
                        if (imageReceiver != null) {
                            imageReceiver.j0(rect);
                        }
                        drawable = null;
                    } else if ((q5aVar.e != null || h6aVar.a0 == 13) && !q5aVar.b && (drawable = q5aVar.F) != null) {
                        drawable.setAlpha(nr7.d4);
                        drawable.setBounds(rect);
                    }
                    PorterDuffColorFilter porterDuffColorFilter = h6aVar.l1;
                    if (porterDuffColorFilter != null) {
                        Drawable drawable2 = q5aVar.F;
                        if (drawable2 instanceof vl) {
                            drawable2.setColorFilter(porterDuffColorFilter);
                        }
                    }
                    float f7 = this.R;
                    q5aVar.P = f7;
                    q5aVar.Q = i3;
                    if (scaleX != 1.0f || f7 < 1.0f) {
                        canvas.save();
                        float f8 = q5aVar.T;
                        if (f8 > 1.0f && (i = h6aVar.a0) != 3 && i != 4 && i != 6) {
                            float S1 = gl.S1(1.0f, 0.85f, f8);
                            canvas.scale(S1, S1, rect.centerX(), rect.centerY());
                        }
                        int i10 = h6aVar.a0;
                        if (i10 == 6 || i10 == 13 || i10 == 14) {
                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                        } else {
                            q5aVar.getHeight();
                            float f9 = this.R;
                            if (f9 < 1.0f) {
                                canvas.scale(1.0f, f9, 0.0f, 0.0f);
                                canvas.skew((1.0f - this.R) * (1.0f - ((i3 * 2.0f) / this.P.size())), 0.0f);
                            }
                        }
                        m(canvas, drawable, q5aVar, f2);
                        canvas.restore();
                    } else {
                        m(canvas, drawable, q5aVar, f2);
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
            lq5 lq5Var = ((q5a) arrayList.get(i)).f[this.L];
            if (lq5Var != null) {
                lq5Var.c();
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
        lq5[] lq5VarArr;
        float alpha;
        ImageReceiver imageReceiver;
        Rect rect;
        int i4;
        Drawable premiumStar;
        h6a h6aVar = this.U.m3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.P.size()) {
            q5a q5aVar = (q5a) this.P.get(i6);
            boolean z = q5aVar.b;
            lq5[] lq5VarArr2 = q5aVar.f;
            if (!z) {
                if (q5aVar.a) {
                    premiumStar = h6aVar.getPremiumStar();
                    int i7 = h6aVar.a0;
                    float f2 = (i7 == 5 || i7 == 10 || i7 == 9 || i7 == 7) ? 1.3f : 1.0f;
                    float f3 = q5aVar.O;
                    if (f3 != 0.0f || q5aVar.T > 0.0f) {
                        f2 *= ((1.0f - Math.max(q5aVar.T * 0.8f, f3)) * 0.2f) + 0.8f;
                    }
                    if (premiumStar != null) {
                        premiumStar.setAlpha(nr7.d4);
                        int width = (q5aVar.getWidth() - q5aVar.getPaddingLeft()) - q5aVar.getPaddingRight();
                        int height = (q5aVar.getHeight() - q5aVar.getPaddingTop()) - q5aVar.getPaddingBottom();
                        Rect rect2 = gl.Q;
                        float f4 = width / 2.0f;
                        float f5 = height / 2.0f;
                        rect2.set((int) ((q5aVar.getWidth() / 2.0f) - ((q5aVar.getScaleX() * f4) * f2)), (int) ((q5aVar.getHeight() / 2.0f) - ((q5aVar.getScaleY() * f5) * f2)), (int) ((q5aVar.getScaleX() * f4 * f2) + (q5aVar.getWidth() / 2.0f)), (int) ((q5aVar.getScaleY() * f5 * f2) + (q5aVar.getHeight() / 2.0f)));
                        rect2.offset(q5aVar.getLeft() - this.O, i5);
                        Rect rect3 = q5aVar.G;
                        if (rect3 == null) {
                            rect3 = new Rect();
                            q5aVar.G = rect3;
                        }
                        rect3.set(rect2);
                        q5aVar.setDrawable(premiumStar);
                        arrayList.add(q5aVar);
                    }
                } else {
                    if (h6aVar.R1 <= 0) {
                        f = 4.0f;
                    } else if (SystemClock.elapsedRealtime() - h6aVar.R1 >= h6aVar.e()) {
                        f = 4.0f;
                    } else if (h6aVar.P1 < 0 || h6aVar.Q1 < 0 || h6aVar.R1 <= 0) {
                        i3 = i6;
                        f = 4.0f;
                        lq5VarArr = lq5VarArr2;
                        alpha = q5aVar.getAlpha() * 1.0f;
                        if (!q5aVar.s || q5aVar.R) {
                            imageReceiver = q5aVar.h;
                            imageReceiver.setAlpha(alpha);
                        } else {
                            if (q5aVar.e != null) {
                                Drawable drawable = q5aVar.F;
                                vl vlVar = drawable instanceof vl ? (vl) drawable : null;
                                if (vlVar != null && (imageReceiver = vlVar.k) != null) {
                                    vlVar.setAlpha((int) (alpha * 255.0f));
                                    q5aVar.setDrawable(vlVar);
                                    q5aVar.F.setColorFilter(h6aVar.l1);
                                }
                            }
                            i2 = i3;
                            i = 0;
                            i6 = i2 + 1;
                            i5 = i;
                        }
                        imageReceiver.S((h6aVar.M1 || (h6aVar.N1 && q5aVar.M)) ? false : true);
                        if (q5aVar.M) {
                            imageReceiver.q0(gl.M(f));
                        } else {
                            imageReceiver.q0(0);
                        }
                        int i8 = this.L;
                        lq5 Q = imageReceiver.Q(lq5VarArr[i8], i8);
                        lq5VarArr[i8] = Q;
                        Q.c = j;
                        q5aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                            q5aVar.r.y().Q(j);
                        }
                        if (q5aVar.r.m() != null) {
                            q5aVar.r.m().D(j);
                        }
                        q5aVar.getWidth();
                        q5aVar.getPaddingLeft();
                        q5aVar.getPaddingRight();
                        q5aVar.getHeight();
                        q5aVar.getPaddingTop();
                        q5aVar.getPaddingBottom();
                        rect = gl.Q;
                        rect.set(q5aVar.getPaddingLeft(), q5aVar.getPaddingTop(), q5aVar.getWidth() - q5aVar.getPaddingRight(), q5aVar.getHeight() - q5aVar.getPaddingBottom());
                        if (q5aVar.M && (i4 = h6aVar.a0) != 3 && i4 != 4) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((q5aVar.getLeft() + ((int) q5aVar.getTranslationX())) - this.O, 0);
                        lq5VarArr[i8].d(rect);
                        q5aVar.P = 1.0f;
                        i2 = i3;
                        q5aVar.Q = i2;
                        arrayList.add(q5aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    } else {
                        int S = RecyclerView.S(q5aVar);
                        int i9 = h6aVar.P1;
                        int i10 = S - i9;
                        int i11 = h6aVar.Q1 - i9;
                        if (i10 < 0 || i10 >= i11) {
                            i3 = i6;
                            f = 4.0f;
                            lq5VarArr = lq5VarArr2;
                            alpha = 1.0f;
                        } else {
                            f = 4.0f;
                            lq5VarArr = lq5VarArr2;
                            i3 = i6;
                            float a = aze.a((SystemClock.elapsedRealtime() - h6aVar.R1) / h6aVar.d(), 0.0f, 1.0f);
                            float f6 = i10;
                            float f7 = i11;
                            float f8 = f7 / 4.0f;
                            float s = gl.s(a, f6, f7, f8);
                            this.T.getInterpolation(gl.s(a, f6, f7, f8));
                            alpha = s * 1.0f;
                        }
                        if (q5aVar.s) {
                        }
                        imageReceiver = q5aVar.h;
                        imageReceiver.setAlpha(alpha);
                        imageReceiver.S((h6aVar.M1 || (h6aVar.N1 && q5aVar.M)) ? false : true);
                        if (q5aVar.M) {
                        }
                        int i82 = this.L;
                        lq5 Q2 = imageReceiver.Q(lq5VarArr[i82], i82);
                        lq5VarArr[i82] = Q2;
                        Q2.c = j;
                        q5aVar.r = imageReceiver;
                        if (imageReceiver.y() != null) {
                        }
                        if (q5aVar.r.m() != null) {
                        }
                        q5aVar.getWidth();
                        q5aVar.getPaddingLeft();
                        q5aVar.getPaddingRight();
                        q5aVar.getHeight();
                        q5aVar.getPaddingTop();
                        q5aVar.getPaddingBottom();
                        rect = gl.Q;
                        rect.set(q5aVar.getPaddingLeft(), q5aVar.getPaddingTop(), q5aVar.getWidth() - q5aVar.getPaddingRight(), q5aVar.getHeight() - q5aVar.getPaddingBottom());
                        if (q5aVar.M) {
                            rect.set(Math.round(rect.centerX() - ((rect.width() / 2.0f) * 0.86f)), Math.round(rect.centerY() - ((rect.height() / 2.0f) * 0.86f)), Math.round(((rect.width() / 2.0f) * 0.86f) + rect.centerX()), Math.round(((rect.height() / 2.0f) * 0.86f) + rect.centerY()));
                        }
                        i = 0;
                        rect.offset((q5aVar.getLeft() + ((int) q5aVar.getTranslationX())) - this.O, 0);
                        lq5VarArr[i82].d(rect);
                        q5aVar.P = 1.0f;
                        i2 = i3;
                        q5aVar.Q = i2;
                        arrayList.add(q5aVar);
                        i6 = i2 + 1;
                        i5 = i;
                    }
                    i3 = i6;
                    lq5VarArr = lq5VarArr2;
                    alpha = q5aVar.getAlpha() * 1.0f;
                    if (q5aVar.s) {
                    }
                    imageReceiver = q5aVar.h;
                    imageReceiver.setAlpha(alpha);
                    imageReceiver.S((h6aVar.M1 || (h6aVar.N1 && q5aVar.M)) ? false : true);
                    if (q5aVar.M) {
                    }
                    int i822 = this.L;
                    lq5 Q22 = imageReceiver.Q(lq5VarArr[i822], i822);
                    lq5VarArr[i822] = Q22;
                    Q22.c = j;
                    q5aVar.r = imageReceiver;
                    if (imageReceiver.y() != null) {
                    }
                    if (q5aVar.r.m() != null) {
                    }
                    q5aVar.getWidth();
                    q5aVar.getPaddingLeft();
                    q5aVar.getPaddingRight();
                    q5aVar.getHeight();
                    q5aVar.getPaddingTop();
                    q5aVar.getPaddingBottom();
                    rect = gl.Q;
                    rect.set(q5aVar.getPaddingLeft(), q5aVar.getPaddingTop(), q5aVar.getWidth() - q5aVar.getPaddingRight(), q5aVar.getHeight() - q5aVar.getPaddingBottom());
                    if (q5aVar.M) {
                    }
                    i = 0;
                    rect.offset((q5aVar.getLeft() + ((int) q5aVar.getTranslationX())) - this.O, 0);
                    lq5VarArr[i822].d(rect);
                    q5aVar.P = 1.0f;
                    i2 = i3;
                    q5aVar.Q = i2;
                    arrayList.add(q5aVar);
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

    public final void m(Canvas canvas, Drawable drawable, q5a q5aVar, float f) {
        if (drawable != null) {
            drawable.setAlpha((int) (f * 255.0f));
            drawable.draw(canvas);
            drawable.setColorFilter(this.U.m3.l1);
        } else if ((q5aVar.s || q5aVar.R) && q5aVar.h != null) {
            canvas.save();
            ImageReceiver imageReceiver = q5aVar.h;
            canvas.clipRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), q5aVar.h.x());
            q5aVar.h.setAlpha(f);
            q5aVar.h.h(canvas, null);
            canvas.restore();
        }
    }
}
