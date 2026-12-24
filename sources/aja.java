// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class aja extends uo9 {
    public final SparseArray i3;
    public final ArrayList j3;
    public final zia k3;
    public boolean l3;
    public final LongSparseArray m3;
    public final /* synthetic */ xja n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aja(xja xjaVar, Context context) {
        super(context, null);
        this.n3 = xjaVar;
        this.i3 = new SparseArray();
        this.j3 = new ArrayList();
        this.k3 = new zia(this);
        this.m3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(cn.M(4.0f));
        n9c.l(this, 20, l8c.c6, this.r2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (((rn) r1).c() != false) goto L10;
     */
    @Override // uo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean O0(View view, float f, float f2) {
        if (view instanceof hja) {
            hja hjaVar = (hja) view;
            if (!hjaVar.a) {
                Drawable drawable = hjaVar.H;
                if (drawable instanceof rn) {
                }
            }
            setSelectorDrawableColor(or2.p(this.n3.j1, 30));
            return true;
        }
        n9c.l(this, 20, l8c.c6, this.r2);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0506 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x061e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0697  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x06e6  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0756  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x081b  */
    /* JADX WARN: Removed duplicated region for block: B:373:? A[RETURN, SYNTHETIC] */
    @Override // uo9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        boolean z;
        int i;
        int i2;
        Runnable runnable;
        float f;
        float f2;
        boolean z2;
        Rect rect;
        Drawable drawable;
        PorterDuffColorFilter porterDuffColorFilter;
        float f3;
        int i3;
        int i4;
        int i5;
        float alpha;
        ImageReceiver imageReceiver;
        Drawable premiumStar;
        int i6;
        float f4;
        float f5;
        float f6;
        Paint paint;
        ImageReceiver imageReceiver2;
        if (getVisibility() != 0) {
            return;
        }
        int i7 = 0;
        this.l3 = false;
        int saveCount = canvas.getSaveCount();
        int i8 = this.n3.d0;
        int i9 = 14;
        if (i8 != 6 && i8 != 14 && i8 != 13 && !this.I1.isEmpty()) {
            this.F1.setBounds(this.I1);
            canvas.save();
            oy2 oy2Var = this.q2;
            if (oy2Var != null) {
                oy2Var.accept(canvas);
            }
            this.F1.draw(canvas);
            canvas.restore();
        }
        int i10 = 0;
        while (true) {
            int size = this.i3.size();
            sparseArray = this.i3;
            if (i10 >= size) {
                break;
            }
            ArrayList arrayList = (ArrayList) sparseArray.valueAt(i10);
            arrayList.clear();
            this.j3.add(arrayList);
            i10++;
        }
        sparseArray.clear();
        long j = 0;
        if (this.n3.U1 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            xja xjaVar = this.n3;
            if (elapsedRealtime - xjaVar.U1 < xjaVar.e()) {
                xja xjaVar2 = this.n3;
                if (xjaVar2.R1 != null && xjaVar2.S1 >= 0) {
                    z = true;
                    float f7 = 0.0f;
                    float f8 = 1.0f;
                    if (this.m3 != null) {
                        int i11 = 0;
                        boolean z3 = false;
                        while (i11 < getChildCount()) {
                            View childAt = getChildAt(i11);
                            long j2 = j;
                            if (childAt instanceof hja) {
                                hja hjaVar = (hja) childAt;
                                if (hjaVar.isPressed()) {
                                    float f9 = hjaVar.P;
                                    if (f9 != f8 && hjaVar.a0.d0 != i9) {
                                        hjaVar.P = Utilities.i(f9 + 0.16f, f8, f7);
                                        hjaVar.invalidate();
                                    }
                                }
                                int i12 = hjaVar.c;
                                int y = this.n3.B1 ? (int) childAt.getY() : childAt.getTop();
                                ArrayList arrayList2 = (ArrayList) this.i3.get(y);
                                canvas.save();
                                canvas.translate(hjaVar.getX(), hjaVar.getY());
                                if (hjaVar.w != null) {
                                    ojb collectionParticles = this.n3.getCollectionParticles();
                                    collectionParticles.f(i7, i7, hjaVar.getWidth(), hjaVar.getHeight());
                                    if (!z3) {
                                        collectionParticles.d();
                                        z3 = true;
                                    }
                                    canvas.save();
                                    float f10 = i12 % 6 == 2 ? -1.0f : f8;
                                    f6 = f7;
                                    canvas.scale(f10, f10, hjaVar.getWidth() / 2.0f, hjaVar.getHeight() / 2.0f);
                                    canvas.rotate((i12 % 4) * 90, hjaVar.getWidth() / 2.0f, hjaVar.getHeight() / 2.0f);
                                    collectionParticles.a(canvas, hjaVar.w.intValue());
                                    canvas.restore();
                                } else {
                                    f6 = f7;
                                }
                                xja xjaVar3 = hjaVar.a0;
                                boolean z4 = hjaVar.N;
                                if ((z4 || hjaVar.O || hjaVar.U > f6) && !hjaVar.b) {
                                    if (z4 || hjaVar.O) {
                                        float f11 = hjaVar.T;
                                        if (f11 < f8) {
                                            hjaVar.T = ((1000.0f / cn.r) / 240.0f) + f11;
                                            invalidate();
                                        }
                                    }
                                    if (!hjaVar.N && !hjaVar.O) {
                                        float f12 = hjaVar.T;
                                        if (f12 > f6) {
                                            hjaVar.T = f12 - ((1000.0f / cn.r) / 240.0f);
                                            invalidate();
                                        }
                                    }
                                    hjaVar.U = Utilities.i(hjaVar.N ? m93.h.getInterpolation(hjaVar.T) : f8 - m93.h.getInterpolation(f8 - hjaVar.T), f8, f6);
                                    int M = cn.M(xjaVar3.d0 == 6 ? 1.5f : f8);
                                    int M2 = cn.M(xjaVar3.d0 == 6 ? 6.0f : 4.0f);
                                    RectF rectF = cn.P;
                                    rectF.set(0.0f, 0.0f, hjaVar.getMeasuredWidth(), hjaVar.getMeasuredHeight());
                                    float f13 = M;
                                    rectF.inset(f13, f13);
                                    if (!hjaVar.a) {
                                        Drawable drawable2 = hjaVar.H;
                                        if (!(drawable2 instanceof rn) || !((rn) drawable2).c()) {
                                            paint = xjaVar3.P;
                                            int alpha2 = paint.getAlpha();
                                            paint.setAlpha((int) (hjaVar.getAlpha() * alpha2 * hjaVar.U));
                                            float f14 = M2;
                                            canvas.drawRoundRect(rectF, f14, f14, paint);
                                            paint.setAlpha(alpha2);
                                        }
                                    }
                                    paint = xjaVar3.Q;
                                    int alpha22 = paint.getAlpha();
                                    paint.setAlpha((int) (hjaVar.getAlpha() * alpha22 * hjaVar.U));
                                    float f142 = M2;
                                    canvas.drawRoundRect(rectF, f142, f142, paint);
                                    paint.setAlpha(alpha22);
                                }
                                canvas.restore();
                                if (hjaVar.getBackground() != null) {
                                    hjaVar.getBackground().setBounds((int) hjaVar.getX(), (int) hjaVar.getY(), hjaVar.getWidth() + ((int) hjaVar.getX()), hjaVar.getHeight() + ((int) hjaVar.getY()));
                                    hjaVar.getBackground().setAlpha((int) (hjaVar.getAlpha() * 255.0f));
                                    hjaVar.getBackground().draw(canvas);
                                    hjaVar.getBackground().setAlpha(j38.d4);
                                }
                                if (arrayList2 == null) {
                                    arrayList2 = !this.j3.isEmpty() ? (ArrayList) rl4.n(1, this.j3) : new ArrayList();
                                    this.i3.put(y, arrayList2);
                                }
                                arrayList2.add(hjaVar);
                                gja gjaVar = hjaVar.L;
                                if (gjaVar != null && gjaVar.getVisibility() == 0 && hjaVar.L.getImageReceiver() == null && (imageReceiver2 = hjaVar.n) != null) {
                                    hjaVar.L.setImageReceiver(imageReceiver2);
                                }
                            }
                            boolean z5 = z3;
                            if (z && childAt != null && RecyclerView.U(childAt) == this.n3.S1 - 1) {
                                f4 = 1.0f;
                                float interpolation = m93.g.getInterpolation(qhf.a((SystemClock.elapsedRealtime() - this.n3.U1) / 200.0f, 0.0f, 1.0f));
                                if (interpolation < 1.0f) {
                                    float f15 = 1.0f - interpolation;
                                    i6 = i11;
                                    f5 = 0.0f;
                                    canvas.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (f15 * 255.0f), 31);
                                    canvas.translate(childAt.getLeft(), childAt.getTop() + 0.0f);
                                    float f16 = (f15 * 0.5f) + 0.5f;
                                    canvas.scale(f16, f16, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                                    this.n3.R1.draw(canvas);
                                    canvas.restore();
                                } else {
                                    i6 = i11;
                                    f5 = 0.0f;
                                }
                            } else {
                                i6 = i11;
                                f4 = 1.0f;
                                f5 = 0.0f;
                            }
                            i11 = i6 + 1;
                            z3 = z5;
                            f8 = f4;
                            f7 = f5;
                            j = j2;
                            i7 = 0;
                            i9 = 14;
                        }
                    }
                    float f17 = f8;
                    long j3 = j;
                    int i13 = j38.d4;
                    float f18 = f7;
                    i = 0;
                    while (i < this.i3.size()) {
                        ArrayList arrayList3 = (ArrayList) this.i3.valueAt(i);
                        hja hjaVar2 = (hja) arrayList3.get(0);
                        this.k3.b = arrayList3;
                        canvas.save();
                        canvas.translate(hjaVar2.getLeft(), hjaVar2.getY());
                        this.k3.a = hjaVar2.getLeft();
                        int measuredWidth = getMeasuredWidth() - (hjaVar2.getLeft() << 1);
                        int measuredHeight = hjaVar2.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            zia ziaVar = this.k3;
                            float alpha3 = getAlpha();
                            ArrayList arrayList4 = ziaVar.b;
                            if (arrayList4 != null) {
                                ziaVar.c = f17;
                                if (!arrayList4.isEmpty()) {
                                    View view = (View) ziaVar.b.get(0);
                                    if (view.getY() > (ziaVar.e.getHeight() - ziaVar.e.getPaddingBottom()) - view.getHeight()) {
                                        ziaVar.c = (qhf.a((-((view.getY() - ziaVar.e.getHeight()) + ziaVar.e.getPaddingBottom())) / view.getHeight(), f18, f17) * 0.75f) + 0.25f;
                                    }
                                }
                                if (cv5.b) {
                                    alpha3 = f17;
                                }
                                long currentTimeMillis = System.currentTimeMillis();
                                aja ajaVar = ziaVar.e;
                                int i14 = 0;
                                while (i14 < ziaVar.b.size()) {
                                    hja hjaVar3 = (hja) ziaVar.b.get(i14);
                                    if (!hjaVar3.b) {
                                        boolean z6 = hjaVar3.a;
                                        xja xjaVar4 = ajaVar.n3;
                                        if (z6) {
                                            premiumStar = xjaVar4.getPremiumStar();
                                            if (premiumStar != null) {
                                                premiumStar.setAlpha(i13);
                                                hjaVar3.setDrawable(premiumStar);
                                            }
                                        } else {
                                            i5 = i14;
                                            if (xjaVar4.U1 > j3) {
                                                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                                xja xjaVar5 = ajaVar.n3;
                                                if (elapsedRealtime2 - xjaVar5.U1 < xjaVar5.e()) {
                                                    xja xjaVar6 = ajaVar.n3;
                                                    if (xjaVar6.S1 >= 0 && xjaVar6.T1 >= 0 && xjaVar6.U1 > j3) {
                                                        int U = RecyclerView.U(hjaVar3);
                                                        xja xjaVar7 = ajaVar.n3;
                                                        int i15 = xjaVar7.S1;
                                                        int i16 = U - i15;
                                                        int i17 = xjaVar7.T1 - i15;
                                                        if (i16 < 0 || i16 >= i17) {
                                                            alpha = 1.0f;
                                                        } else {
                                                            float f19 = i17;
                                                            alpha = cn.s(qhf.a((SystemClock.elapsedRealtime() - ajaVar.n3.U1) / xjaVar7.d(), 0.0f, 1.0f), i16, f19, f19 / 4.0f) * 1.0f;
                                                        }
                                                        if (!hjaVar3.r || hjaVar3.S) {
                                                            imageReceiver = hjaVar3.f;
                                                            imageReceiver.setAlpha(alpha);
                                                        } else {
                                                            if (hjaVar3.e != null) {
                                                                Drawable drawable3 = hjaVar3.H;
                                                                rn rnVar = drawable3 instanceof rn ? (rn) drawable3 : null;
                                                                if (rnVar != null && (imageReceiver = rnVar.k) != null) {
                                                                    rnVar.setAlpha((int) (alpha * 255.0f));
                                                                    hjaVar3.setDrawable(rnVar);
                                                                    hjaVar3.H.setColorFilter(ajaVar.n3.o1);
                                                                }
                                                            }
                                                            i14 = i5 + 1;
                                                            i13 = j38.d4;
                                                        }
                                                        xja xjaVar8 = ajaVar.n3;
                                                        imageReceiver.Q((xjaVar8.P1 || (xjaVar8.Q1 && hjaVar3.N)) ? false : true);
                                                        if (hjaVar3.N) {
                                                            imageReceiver.p0(0);
                                                        } else {
                                                            imageReceiver.p0(cn.M(4.0f));
                                                        }
                                                        hjaVar3.n = imageReceiver;
                                                        if (imageReceiver.x() != null) {
                                                            hjaVar3.n.x().R(currentTimeMillis);
                                                        }
                                                        if (hjaVar3.n.l() == null) {
                                                            hjaVar3.n.l().D(currentTimeMillis);
                                                        }
                                                        i14 = i5 + 1;
                                                        i13 = j38.d4;
                                                    }
                                                }
                                            }
                                            alpha = hjaVar3.getAlpha() * 1.0f;
                                            if (hjaVar3.r) {
                                            }
                                            imageReceiver = hjaVar3.f;
                                            imageReceiver.setAlpha(alpha);
                                            xja xjaVar82 = ajaVar.n3;
                                            imageReceiver.Q((xjaVar82.P1 || (xjaVar82.Q1 && hjaVar3.N)) ? false : true);
                                            if (hjaVar3.N) {
                                            }
                                            hjaVar3.n = imageReceiver;
                                            if (imageReceiver.x() != null) {
                                            }
                                            if (hjaVar3.n.l() == null) {
                                            }
                                            i14 = i5 + 1;
                                            i13 = j38.d4;
                                        }
                                    }
                                    i5 = i14;
                                    i14 = i5 + 1;
                                    i13 = j38.d4;
                                }
                                aja ajaVar2 = ziaVar.e;
                                if (ziaVar.b != null) {
                                    canvas.save();
                                    canvas.translate(-ziaVar.a, 0.0f);
                                    float f20 = alpha3;
                                    for (int i18 = 0; i18 < ziaVar.b.size(); i18++) {
                                        hja hjaVar4 = (hja) ziaVar.b.get(i18);
                                        if (!hjaVar4.b) {
                                            float scaleX = hjaVar4.getScaleX();
                                            int i19 = ajaVar2.n3.d0;
                                            if (i19 == 13) {
                                                scaleX *= 0.87f;
                                            }
                                            float f21 = hjaVar4.P;
                                            if (f21 != 0.0f || (hjaVar4.U > 0.0f && i19 != 3 && i19 != 4)) {
                                                scaleX *= ((1.0f - Math.max((i19 == 3 || i19 == 4) ? 1.0f : 0.7f * hjaVar4.U, f21)) * 0.2f) + 0.8f;
                                            }
                                            if (ajaVar2.n3.U1 > j3) {
                                                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                                                xja xjaVar9 = ajaVar2.n3;
                                                if (elapsedRealtime3 - xjaVar9.U1 < xjaVar9.e()) {
                                                    z2 = true;
                                                    if (z2) {
                                                        xja xjaVar10 = ajaVar2.n3;
                                                        if (xjaVar10.S1 >= 0 && xjaVar10.T1 >= 0 && xjaVar10.U1 > j3) {
                                                            int U2 = RecyclerView.U(hjaVar4);
                                                            xja xjaVar11 = ajaVar2.n3;
                                                            int i20 = xjaVar11.S1;
                                                            int i21 = U2 - i20;
                                                            int i22 = xjaVar11.T1 - i20;
                                                            if (i21 >= 0 && i21 < i22) {
                                                                float a = qhf.a((SystemClock.elapsedRealtime() - ajaVar2.n3.U1) / xjaVar11.d(), 0.0f, 1.0f);
                                                                float f22 = i21;
                                                                float f23 = i22;
                                                                float f24 = f23 / 4.0f;
                                                                float s = cn.s(a, f22, f23, f24);
                                                                scaleX *= (ziaVar.d.getInterpolation(cn.s(a, f22, f23, f24)) * 0.5f) + 0.5f;
                                                                f20 = s;
                                                            }
                                                            rect = cn.Q;
                                                            rect.set(hjaVar4.getPaddingLeft() + ((int) hjaVar4.getX()), hjaVar4.getPaddingTop(), (hjaVar4.getWidth() + ((int) hjaVar4.getX())) - hjaVar4.getPaddingRight(), hjaVar4.getHeight() - hjaVar4.getPaddingBottom());
                                                            if (!ajaVar2.n3.B1 && !z2) {
                                                                rect.offset(0, (int) hjaVar4.getTranslationY());
                                                            }
                                                            if (hjaVar4.a) {
                                                                drawable = ajaVar2.n3.getPremiumStar();
                                                                int i23 = ajaVar2.n3.d0;
                                                                if (i23 == 5 || i23 == 10 || i23 == 9 || i23 == 7) {
                                                                    rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                                                                }
                                                                drawable.setBounds(rect);
                                                                drawable.setAlpha(j38.d4);
                                                            } else if (hjaVar4.r || hjaVar4.S) {
                                                                ImageReceiver imageReceiver3 = hjaVar4.f;
                                                                if (imageReceiver3 != null) {
                                                                    imageReceiver3.i0(rect);
                                                                }
                                                                drawable = null;
                                                            } else if ((hjaVar4.e != null || ajaVar2.n3.d0 == 13) && !hjaVar4.b && (drawable = hjaVar4.H) != null) {
                                                                drawable.setAlpha(j38.d4);
                                                                drawable.setBounds(rect);
                                                            }
                                                            porterDuffColorFilter = ajaVar2.n3.o1;
                                                            if (porterDuffColorFilter != null) {
                                                                Drawable drawable4 = hjaVar4.H;
                                                                if (drawable4 instanceof rn) {
                                                                    drawable4.setColorFilter(porterDuffColorFilter);
                                                                }
                                                            }
                                                            float f25 = ziaVar.c;
                                                            hjaVar4.Q = f25;
                                                            hjaVar4.R = i18;
                                                            if (scaleX == 1.0f || f25 < 1.0f) {
                                                                canvas.save();
                                                                f3 = hjaVar4.U;
                                                                if (f3 > 1.0f && (i4 = ajaVar2.n3.d0) != 3 && i4 != 4 && i4 != 6) {
                                                                    float V1 = cn.V1(1.0f, 0.85f, f3);
                                                                    canvas.scale(V1, V1, rect.centerX(), rect.centerY());
                                                                }
                                                                i3 = ajaVar2.n3.d0;
                                                                if (i3 != 6 || i3 == 13 || i3 == 14) {
                                                                    canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                                                } else {
                                                                    hjaVar4.getHeight();
                                                                    float f26 = ziaVar.c;
                                                                    if (f26 < 1.0f) {
                                                                        canvas.scale(1.0f, f26, 0.0f, 0.0f);
                                                                        canvas.skew((1.0f - ziaVar.c) * (1.0f - ((i18 * 2.0f) / ziaVar.b.size())), 0.0f);
                                                                    }
                                                                }
                                                                ziaVar.a(canvas, drawable, hjaVar4, f20);
                                                                canvas.restore();
                                                            } else {
                                                                ziaVar.a(canvas, drawable, hjaVar4, f20);
                                                            }
                                                        }
                                                    }
                                                    f20 *= hjaVar4.getAlpha();
                                                    rect = cn.Q;
                                                    rect.set(hjaVar4.getPaddingLeft() + ((int) hjaVar4.getX()), hjaVar4.getPaddingTop(), (hjaVar4.getWidth() + ((int) hjaVar4.getX())) - hjaVar4.getPaddingRight(), hjaVar4.getHeight() - hjaVar4.getPaddingBottom());
                                                    if (!ajaVar2.n3.B1) {
                                                        rect.offset(0, (int) hjaVar4.getTranslationY());
                                                    }
                                                    if (hjaVar4.a) {
                                                    }
                                                    porterDuffColorFilter = ajaVar2.n3.o1;
                                                    if (porterDuffColorFilter != null) {
                                                    }
                                                    float f252 = ziaVar.c;
                                                    hjaVar4.Q = f252;
                                                    hjaVar4.R = i18;
                                                    if (scaleX == 1.0f) {
                                                    }
                                                    canvas.save();
                                                    f3 = hjaVar4.U;
                                                    if (f3 > 1.0f) {
                                                        float V12 = cn.V1(1.0f, 0.85f, f3);
                                                        canvas.scale(V12, V12, rect.centerX(), rect.centerY());
                                                    }
                                                    i3 = ajaVar2.n3.d0;
                                                    if (i3 != 6) {
                                                    }
                                                    canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                                    ziaVar.a(canvas, drawable, hjaVar4, f20);
                                                    canvas.restore();
                                                }
                                            }
                                            z2 = false;
                                            if (z2) {
                                            }
                                            f20 *= hjaVar4.getAlpha();
                                            rect = cn.Q;
                                            rect.set(hjaVar4.getPaddingLeft() + ((int) hjaVar4.getX()), hjaVar4.getPaddingTop(), (hjaVar4.getWidth() + ((int) hjaVar4.getX())) - hjaVar4.getPaddingRight(), hjaVar4.getHeight() - hjaVar4.getPaddingBottom());
                                            if (!ajaVar2.n3.B1) {
                                            }
                                            if (hjaVar4.a) {
                                            }
                                            porterDuffColorFilter = ajaVar2.n3.o1;
                                            if (porterDuffColorFilter != null) {
                                            }
                                            float f2522 = ziaVar.c;
                                            hjaVar4.Q = f2522;
                                            hjaVar4.R = i18;
                                            if (scaleX == 1.0f) {
                                            }
                                            canvas.save();
                                            f3 = hjaVar4.U;
                                            if (f3 > 1.0f) {
                                            }
                                            i3 = ajaVar2.n3.d0;
                                            if (i3 != 6) {
                                            }
                                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                            ziaVar.a(canvas, drawable, hjaVar4, f20);
                                            canvas.restore();
                                        }
                                    }
                                    f2 = 0.0f;
                                    f = 1.0f;
                                    canvas.restore();
                                } else {
                                    f2 = 0.0f;
                                    f = 1.0f;
                                }
                                canvas.restore();
                                i++;
                                f18 = f2;
                                f17 = f;
                                i13 = j38.d4;
                            }
                        }
                        f = f17;
                        f2 = f18;
                        canvas.restore();
                        i++;
                        f18 = f2;
                        f17 = f;
                        i13 = j38.d4;
                    }
                    this.k3.b = null;
                    for (i2 = 0; i2 < getChildCount(); i2++) {
                        View childAt2 = getChildAt(i2);
                        if (childAt2 instanceof hja) {
                            hja hjaVar5 = (hja) childAt2;
                            gja gjaVar2 = hjaVar5.L;
                            if (gjaVar2 != null && gjaVar2.getVisibility() == 0) {
                                canvas.save();
                                canvas.translate((int) ((hjaVar5.getX() + hjaVar5.getMeasuredWidth()) - hjaVar5.L.getMeasuredWidth()), (int) ((hjaVar5.getY() + hjaVar5.getMeasuredHeight()) - hjaVar5.L.getMeasuredHeight()));
                                Drawable drawable5 = hjaVar5.H;
                                ImageReceiver imageReceiver4 = drawable5 instanceof rn ? ((rn) drawable5).k : hjaVar5.f;
                                gja gjaVar3 = hjaVar5.L;
                                if (!gjaVar3.h) {
                                    gjaVar3.setImageReceiver(imageReceiver4);
                                }
                                hjaVar5.L.draw(canvas);
                                canvas.restore();
                            }
                            if (hjaVar5.M != null) {
                                canvas.save();
                                int M3 = cn.M(17.0f);
                                float f27 = M3;
                                canvas.translate((int) ((hjaVar5.getX() + hjaVar5.getMeasuredWidth()) - f27), (int) ((hjaVar5.getY() + hjaVar5.getMeasuredHeight()) - f27));
                                hjaVar5.M.setBounds(0, 0, M3, M3);
                                hjaVar5.M.draw(canvas);
                                canvas.restore();
                            }
                        } else if (childAt2 != null && childAt2 != this.n3.R1) {
                            canvas.save();
                            canvas.translate((int) childAt2.getX(), (int) childAt2.getY());
                            childAt2.draw(canvas);
                            canvas.restore();
                        }
                    }
                    canvas.restoreToCount(saveCount);
                    runnable = cv5.c;
                    if (runnable == null) {
                        runnable.run();
                        cv5.c = null;
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        float f72 = 0.0f;
        float f82 = 1.0f;
        if (this.m3 != null) {
        }
        float f172 = f82;
        long j32 = j;
        int i132 = j38.d4;
        float f182 = f72;
        i = 0;
        while (i < this.i3.size()) {
        }
        this.k3.b = null;
        while (i2 < getChildCount()) {
        }
        canvas.restoreToCount(saveCount);
        runnable = cv5.c;
        if (runnable == null) {
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        if (cv5.b(this) || this.l3) {
            return;
        }
        this.l3 = true;
        super.invalidate();
    }

    @Override // uo9
    public final void n1() {
        if (cv5.b(this)) {
            return;
        }
        super.n1();
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xja xjaVar = this.n3;
        if (this == xjaVar.l0) {
            xjaVar.Z0.H();
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xja xjaVar = this.n3;
        if (this == xjaVar.l0) {
            xjaVar.Z0.J();
        }
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (cv5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
