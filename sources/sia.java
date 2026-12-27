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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class sia extends oo9 {
    public final SparseArray i3;
    public final ArrayList j3;
    public final ria k3;
    public boolean l3;
    public final LongSparseArray m3;
    public final /* synthetic */ pja n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sia(pja pjaVar, Context context) {
        super(context, null);
        this.n3 = pjaVar;
        this.i3 = new SparseArray();
        this.j3 = new ArrayList();
        this.k3 = new ria(this);
        this.m3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(an.M(4.0f));
        qsd.l(this, 20, ord.c6, this.r2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (((pn) r1).c() != false) goto L10;
     */
    @Override // oo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean O0(View view, float f, float f2) {
        if (view instanceof zia) {
            zia ziaVar = (zia) view;
            if (!ziaVar.a) {
                Drawable drawable = ziaVar.H;
                if (drawable instanceof pn) {
                }
            }
            setSelectorDrawableColor(gr2.p(this.n3.j1, 30));
            return true;
        }
        qsd.l(this, 20, ord.c6, this.r2);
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
    @Override // oo9, android.view.ViewGroup, android.view.View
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
            gy2 gy2Var = this.q2;
            if (gy2Var != null) {
                gy2Var.accept(canvas);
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
            pja pjaVar = this.n3;
            if (elapsedRealtime - pjaVar.U1 < pjaVar.e()) {
                pja pjaVar2 = this.n3;
                if (pjaVar2.R1 != null && pjaVar2.S1 >= 0) {
                    z = true;
                    float f7 = 0.0f;
                    float f8 = 1.0f;
                    if (this.m3 != null) {
                        int i11 = 0;
                        boolean z3 = false;
                        while (i11 < getChildCount()) {
                            View childAt = getChildAt(i11);
                            long j2 = j;
                            if (childAt instanceof zia) {
                                zia ziaVar = (zia) childAt;
                                if (ziaVar.isPressed()) {
                                    float f9 = ziaVar.P;
                                    if (f9 != f8 && ziaVar.a0.d0 != i9) {
                                        ziaVar.P = Utilities.i(f9 + 0.16f, f8, f7);
                                        ziaVar.invalidate();
                                    }
                                }
                                int i12 = ziaVar.c;
                                int y = this.n3.B1 ? (int) childAt.getY() : childAt.getTop();
                                ArrayList arrayList2 = (ArrayList) this.i3.get(y);
                                canvas.save();
                                canvas.translate(ziaVar.getX(), ziaVar.getY());
                                if (ziaVar.w != null) {
                                    hjb collectionParticles = this.n3.getCollectionParticles();
                                    collectionParticles.f(i7, i7, ziaVar.getWidth(), ziaVar.getHeight());
                                    if (!z3) {
                                        collectionParticles.d();
                                        z3 = true;
                                    }
                                    canvas.save();
                                    float f10 = i12 % 6 == 2 ? -1.0f : f8;
                                    f6 = f7;
                                    canvas.scale(f10, f10, ziaVar.getWidth() / 2.0f, ziaVar.getHeight() / 2.0f);
                                    canvas.rotate((i12 % 4) * 90, ziaVar.getWidth() / 2.0f, ziaVar.getHeight() / 2.0f);
                                    collectionParticles.a(canvas, ziaVar.w.intValue());
                                    canvas.restore();
                                } else {
                                    f6 = f7;
                                }
                                pja pjaVar3 = ziaVar.a0;
                                boolean z4 = ziaVar.N;
                                if ((z4 || ziaVar.O || ziaVar.U > f6) && !ziaVar.b) {
                                    if (z4 || ziaVar.O) {
                                        float f11 = ziaVar.T;
                                        if (f11 < f8) {
                                            ziaVar.T = ((1000.0f / an.r) / 240.0f) + f11;
                                            invalidate();
                                        }
                                    }
                                    if (!ziaVar.N && !ziaVar.O) {
                                        float f12 = ziaVar.T;
                                        if (f12 > f6) {
                                            ziaVar.T = f12 - ((1000.0f / an.r) / 240.0f);
                                            invalidate();
                                        }
                                    }
                                    ziaVar.U = Utilities.i(ziaVar.N ? d93.h.getInterpolation(ziaVar.T) : f8 - d93.h.getInterpolation(f8 - ziaVar.T), f8, f6);
                                    int M = an.M(pjaVar3.d0 == 6 ? 1.5f : f8);
                                    int M2 = an.M(pjaVar3.d0 == 6 ? 6.0f : 4.0f);
                                    RectF rectF = an.P;
                                    rectF.set(0.0f, 0.0f, ziaVar.getMeasuredWidth(), ziaVar.getMeasuredHeight());
                                    float f13 = M;
                                    rectF.inset(f13, f13);
                                    if (!ziaVar.a) {
                                        Drawable drawable2 = ziaVar.H;
                                        if (!(drawable2 instanceof pn) || !((pn) drawable2).c()) {
                                            paint = pjaVar3.P;
                                            int alpha2 = paint.getAlpha();
                                            paint.setAlpha((int) (ziaVar.getAlpha() * alpha2 * ziaVar.U));
                                            float f14 = M2;
                                            canvas.drawRoundRect(rectF, f14, f14, paint);
                                            paint.setAlpha(alpha2);
                                        }
                                    }
                                    paint = pjaVar3.Q;
                                    int alpha22 = paint.getAlpha();
                                    paint.setAlpha((int) (ziaVar.getAlpha() * alpha22 * ziaVar.U));
                                    float f142 = M2;
                                    canvas.drawRoundRect(rectF, f142, f142, paint);
                                    paint.setAlpha(alpha22);
                                }
                                canvas.restore();
                                if (ziaVar.getBackground() != null) {
                                    ziaVar.getBackground().setBounds((int) ziaVar.getX(), (int) ziaVar.getY(), ziaVar.getWidth() + ((int) ziaVar.getX()), ziaVar.getHeight() + ((int) ziaVar.getY()));
                                    ziaVar.getBackground().setAlpha((int) (ziaVar.getAlpha() * 255.0f));
                                    ziaVar.getBackground().draw(canvas);
                                    ziaVar.getBackground().setAlpha(e38.d4);
                                }
                                if (arrayList2 == null) {
                                    arrayList2 = !this.j3.isEmpty() ? (ArrayList) kl4.n(1, this.j3) : new ArrayList();
                                    this.i3.put(y, arrayList2);
                                }
                                arrayList2.add(ziaVar);
                                yia yiaVar = ziaVar.L;
                                if (yiaVar != null && yiaVar.getVisibility() == 0 && ziaVar.L.getImageReceiver() == null && (imageReceiver2 = ziaVar.n) != null) {
                                    ziaVar.L.setImageReceiver(imageReceiver2);
                                }
                            }
                            boolean z5 = z3;
                            if (z && childAt != null && RecyclerView.U(childAt) == this.n3.S1 - 1) {
                                f4 = 1.0f;
                                float interpolation = d93.g.getInterpolation(x0h.a((SystemClock.elapsedRealtime() - this.n3.U1) / 200.0f, 0.0f, 1.0f));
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
                    int i13 = e38.d4;
                    float f18 = f7;
                    i = 0;
                    while (i < this.i3.size()) {
                        ArrayList arrayList3 = (ArrayList) this.i3.valueAt(i);
                        zia ziaVar2 = (zia) arrayList3.get(0);
                        this.k3.b = arrayList3;
                        canvas.save();
                        canvas.translate(ziaVar2.getLeft(), ziaVar2.getY());
                        this.k3.a = ziaVar2.getLeft();
                        int measuredWidth = getMeasuredWidth() - (ziaVar2.getLeft() << 1);
                        int measuredHeight = ziaVar2.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            ria riaVar = this.k3;
                            float alpha3 = getAlpha();
                            ArrayList arrayList4 = riaVar.b;
                            if (arrayList4 != null) {
                                riaVar.c = f17;
                                if (!arrayList4.isEmpty()) {
                                    View view = (View) riaVar.b.get(0);
                                    if (view.getY() > (riaVar.e.getHeight() - riaVar.e.getPaddingBottom()) - view.getHeight()) {
                                        riaVar.c = (x0h.a((-((view.getY() - riaVar.e.getHeight()) + riaVar.e.getPaddingBottom())) / view.getHeight(), f18, f17) * 0.75f) + 0.25f;
                                    }
                                }
                                if (tu5.b) {
                                    alpha3 = f17;
                                }
                                long currentTimeMillis = System.currentTimeMillis();
                                sia siaVar = riaVar.e;
                                int i14 = 0;
                                while (i14 < riaVar.b.size()) {
                                    zia ziaVar3 = (zia) riaVar.b.get(i14);
                                    if (!ziaVar3.b) {
                                        boolean z6 = ziaVar3.a;
                                        pja pjaVar4 = siaVar.n3;
                                        if (z6) {
                                            premiumStar = pjaVar4.getPremiumStar();
                                            if (premiumStar != null) {
                                                premiumStar.setAlpha(i13);
                                                ziaVar3.setDrawable(premiumStar);
                                            }
                                        } else {
                                            i5 = i14;
                                            if (pjaVar4.U1 > j3) {
                                                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                                pja pjaVar5 = siaVar.n3;
                                                if (elapsedRealtime2 - pjaVar5.U1 < pjaVar5.e()) {
                                                    pja pjaVar6 = siaVar.n3;
                                                    if (pjaVar6.S1 >= 0 && pjaVar6.T1 >= 0 && pjaVar6.U1 > j3) {
                                                        int U = RecyclerView.U(ziaVar3);
                                                        pja pjaVar7 = siaVar.n3;
                                                        int i15 = pjaVar7.S1;
                                                        int i16 = U - i15;
                                                        int i17 = pjaVar7.T1 - i15;
                                                        if (i16 < 0 || i16 >= i17) {
                                                            alpha = 1.0f;
                                                        } else {
                                                            float f19 = i17;
                                                            alpha = an.s(x0h.a((SystemClock.elapsedRealtime() - siaVar.n3.U1) / pjaVar7.d(), 0.0f, 1.0f), i16, f19, f19 / 4.0f) * 1.0f;
                                                        }
                                                        if (!ziaVar3.r || ziaVar3.S) {
                                                            imageReceiver = ziaVar3.f;
                                                            imageReceiver.setAlpha(alpha);
                                                        } else {
                                                            if (ziaVar3.e != null) {
                                                                Drawable drawable3 = ziaVar3.H;
                                                                pn pnVar = drawable3 instanceof pn ? (pn) drawable3 : null;
                                                                if (pnVar != null && (imageReceiver = pnVar.k) != null) {
                                                                    pnVar.setAlpha((int) (alpha * 255.0f));
                                                                    ziaVar3.setDrawable(pnVar);
                                                                    ziaVar3.H.setColorFilter(siaVar.n3.o1);
                                                                }
                                                            }
                                                            i14 = i5 + 1;
                                                            i13 = e38.d4;
                                                        }
                                                        pja pjaVar8 = siaVar.n3;
                                                        imageReceiver.Q((pjaVar8.P1 || (pjaVar8.Q1 && ziaVar3.N)) ? false : true);
                                                        if (ziaVar3.N) {
                                                            imageReceiver.p0(0);
                                                        } else {
                                                            imageReceiver.p0(an.M(4.0f));
                                                        }
                                                        ziaVar3.n = imageReceiver;
                                                        if (imageReceiver.x() != null) {
                                                            ziaVar3.n.x().R(currentTimeMillis);
                                                        }
                                                        if (ziaVar3.n.l() == null) {
                                                            ziaVar3.n.l().D(currentTimeMillis);
                                                        }
                                                        i14 = i5 + 1;
                                                        i13 = e38.d4;
                                                    }
                                                }
                                            }
                                            alpha = ziaVar3.getAlpha() * 1.0f;
                                            if (ziaVar3.r) {
                                            }
                                            imageReceiver = ziaVar3.f;
                                            imageReceiver.setAlpha(alpha);
                                            pja pjaVar82 = siaVar.n3;
                                            imageReceiver.Q((pjaVar82.P1 || (pjaVar82.Q1 && ziaVar3.N)) ? false : true);
                                            if (ziaVar3.N) {
                                            }
                                            ziaVar3.n = imageReceiver;
                                            if (imageReceiver.x() != null) {
                                            }
                                            if (ziaVar3.n.l() == null) {
                                            }
                                            i14 = i5 + 1;
                                            i13 = e38.d4;
                                        }
                                    }
                                    i5 = i14;
                                    i14 = i5 + 1;
                                    i13 = e38.d4;
                                }
                                sia siaVar2 = riaVar.e;
                                if (riaVar.b != null) {
                                    canvas.save();
                                    canvas.translate(-riaVar.a, 0.0f);
                                    float f20 = alpha3;
                                    for (int i18 = 0; i18 < riaVar.b.size(); i18++) {
                                        zia ziaVar4 = (zia) riaVar.b.get(i18);
                                        if (!ziaVar4.b) {
                                            float scaleX = ziaVar4.getScaleX();
                                            int i19 = siaVar2.n3.d0;
                                            if (i19 == 13) {
                                                scaleX *= 0.87f;
                                            }
                                            float f21 = ziaVar4.P;
                                            if (f21 != 0.0f || (ziaVar4.U > 0.0f && i19 != 3 && i19 != 4)) {
                                                scaleX *= ((1.0f - Math.max((i19 == 3 || i19 == 4) ? 1.0f : 0.7f * ziaVar4.U, f21)) * 0.2f) + 0.8f;
                                            }
                                            if (siaVar2.n3.U1 > j3) {
                                                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                                                pja pjaVar9 = siaVar2.n3;
                                                if (elapsedRealtime3 - pjaVar9.U1 < pjaVar9.e()) {
                                                    z2 = true;
                                                    if (z2) {
                                                        pja pjaVar10 = siaVar2.n3;
                                                        if (pjaVar10.S1 >= 0 && pjaVar10.T1 >= 0 && pjaVar10.U1 > j3) {
                                                            int U2 = RecyclerView.U(ziaVar4);
                                                            pja pjaVar11 = siaVar2.n3;
                                                            int i20 = pjaVar11.S1;
                                                            int i21 = U2 - i20;
                                                            int i22 = pjaVar11.T1 - i20;
                                                            if (i21 >= 0 && i21 < i22) {
                                                                float a = x0h.a((SystemClock.elapsedRealtime() - siaVar2.n3.U1) / pjaVar11.d(), 0.0f, 1.0f);
                                                                float f22 = i21;
                                                                float f23 = i22;
                                                                float f24 = f23 / 4.0f;
                                                                float s = an.s(a, f22, f23, f24);
                                                                scaleX *= (riaVar.d.getInterpolation(an.s(a, f22, f23, f24)) * 0.5f) + 0.5f;
                                                                f20 = s;
                                                            }
                                                            rect = an.Q;
                                                            rect.set(ziaVar4.getPaddingLeft() + ((int) ziaVar4.getX()), ziaVar4.getPaddingTop(), (ziaVar4.getWidth() + ((int) ziaVar4.getX())) - ziaVar4.getPaddingRight(), ziaVar4.getHeight() - ziaVar4.getPaddingBottom());
                                                            if (!siaVar2.n3.B1 && !z2) {
                                                                rect.offset(0, (int) ziaVar4.getTranslationY());
                                                            }
                                                            if (ziaVar4.a) {
                                                                drawable = siaVar2.n3.getPremiumStar();
                                                                int i23 = siaVar2.n3.d0;
                                                                if (i23 == 5 || i23 == 10 || i23 == 9 || i23 == 7) {
                                                                    rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                                                                }
                                                                drawable.setBounds(rect);
                                                                drawable.setAlpha(e38.d4);
                                                            } else if (ziaVar4.r || ziaVar4.S) {
                                                                ImageReceiver imageReceiver3 = ziaVar4.f;
                                                                if (imageReceiver3 != null) {
                                                                    imageReceiver3.i0(rect);
                                                                }
                                                                drawable = null;
                                                            } else if ((ziaVar4.e != null || siaVar2.n3.d0 == 13) && !ziaVar4.b && (drawable = ziaVar4.H) != null) {
                                                                drawable.setAlpha(e38.d4);
                                                                drawable.setBounds(rect);
                                                            }
                                                            porterDuffColorFilter = siaVar2.n3.o1;
                                                            if (porterDuffColorFilter != null) {
                                                                Drawable drawable4 = ziaVar4.H;
                                                                if (drawable4 instanceof pn) {
                                                                    drawable4.setColorFilter(porterDuffColorFilter);
                                                                }
                                                            }
                                                            float f25 = riaVar.c;
                                                            ziaVar4.Q = f25;
                                                            ziaVar4.R = i18;
                                                            if (scaleX == 1.0f || f25 < 1.0f) {
                                                                canvas.save();
                                                                f3 = ziaVar4.U;
                                                                if (f3 > 1.0f && (i4 = siaVar2.n3.d0) != 3 && i4 != 4 && i4 != 6) {
                                                                    float V1 = an.V1(1.0f, 0.85f, f3);
                                                                    canvas.scale(V1, V1, rect.centerX(), rect.centerY());
                                                                }
                                                                i3 = siaVar2.n3.d0;
                                                                if (i3 != 6 || i3 == 13 || i3 == 14) {
                                                                    canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                                                } else {
                                                                    ziaVar4.getHeight();
                                                                    float f26 = riaVar.c;
                                                                    if (f26 < 1.0f) {
                                                                        canvas.scale(1.0f, f26, 0.0f, 0.0f);
                                                                        canvas.skew((1.0f - riaVar.c) * (1.0f - ((i18 * 2.0f) / riaVar.b.size())), 0.0f);
                                                                    }
                                                                }
                                                                riaVar.a(canvas, drawable, ziaVar4, f20);
                                                                canvas.restore();
                                                            } else {
                                                                riaVar.a(canvas, drawable, ziaVar4, f20);
                                                            }
                                                        }
                                                    }
                                                    f20 *= ziaVar4.getAlpha();
                                                    rect = an.Q;
                                                    rect.set(ziaVar4.getPaddingLeft() + ((int) ziaVar4.getX()), ziaVar4.getPaddingTop(), (ziaVar4.getWidth() + ((int) ziaVar4.getX())) - ziaVar4.getPaddingRight(), ziaVar4.getHeight() - ziaVar4.getPaddingBottom());
                                                    if (!siaVar2.n3.B1) {
                                                        rect.offset(0, (int) ziaVar4.getTranslationY());
                                                    }
                                                    if (ziaVar4.a) {
                                                    }
                                                    porterDuffColorFilter = siaVar2.n3.o1;
                                                    if (porterDuffColorFilter != null) {
                                                    }
                                                    float f252 = riaVar.c;
                                                    ziaVar4.Q = f252;
                                                    ziaVar4.R = i18;
                                                    if (scaleX == 1.0f) {
                                                    }
                                                    canvas.save();
                                                    f3 = ziaVar4.U;
                                                    if (f3 > 1.0f) {
                                                        float V12 = an.V1(1.0f, 0.85f, f3);
                                                        canvas.scale(V12, V12, rect.centerX(), rect.centerY());
                                                    }
                                                    i3 = siaVar2.n3.d0;
                                                    if (i3 != 6) {
                                                    }
                                                    canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                                    riaVar.a(canvas, drawable, ziaVar4, f20);
                                                    canvas.restore();
                                                }
                                            }
                                            z2 = false;
                                            if (z2) {
                                            }
                                            f20 *= ziaVar4.getAlpha();
                                            rect = an.Q;
                                            rect.set(ziaVar4.getPaddingLeft() + ((int) ziaVar4.getX()), ziaVar4.getPaddingTop(), (ziaVar4.getWidth() + ((int) ziaVar4.getX())) - ziaVar4.getPaddingRight(), ziaVar4.getHeight() - ziaVar4.getPaddingBottom());
                                            if (!siaVar2.n3.B1) {
                                            }
                                            if (ziaVar4.a) {
                                            }
                                            porterDuffColorFilter = siaVar2.n3.o1;
                                            if (porterDuffColorFilter != null) {
                                            }
                                            float f2522 = riaVar.c;
                                            ziaVar4.Q = f2522;
                                            ziaVar4.R = i18;
                                            if (scaleX == 1.0f) {
                                            }
                                            canvas.save();
                                            f3 = ziaVar4.U;
                                            if (f3 > 1.0f) {
                                            }
                                            i3 = siaVar2.n3.d0;
                                            if (i3 != 6) {
                                            }
                                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                            riaVar.a(canvas, drawable, ziaVar4, f20);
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
                                i13 = e38.d4;
                            }
                        }
                        f = f17;
                        f2 = f18;
                        canvas.restore();
                        i++;
                        f18 = f2;
                        f17 = f;
                        i13 = e38.d4;
                    }
                    this.k3.b = null;
                    for (i2 = 0; i2 < getChildCount(); i2++) {
                        View childAt2 = getChildAt(i2);
                        if (childAt2 instanceof zia) {
                            zia ziaVar5 = (zia) childAt2;
                            yia yiaVar2 = ziaVar5.L;
                            if (yiaVar2 != null && yiaVar2.getVisibility() == 0) {
                                canvas.save();
                                canvas.translate((int) ((ziaVar5.getX() + ziaVar5.getMeasuredWidth()) - ziaVar5.L.getMeasuredWidth()), (int) ((ziaVar5.getY() + ziaVar5.getMeasuredHeight()) - ziaVar5.L.getMeasuredHeight()));
                                Drawable drawable5 = ziaVar5.H;
                                ImageReceiver imageReceiver4 = drawable5 instanceof pn ? ((pn) drawable5).k : ziaVar5.f;
                                yia yiaVar3 = ziaVar5.L;
                                if (!yiaVar3.h) {
                                    yiaVar3.setImageReceiver(imageReceiver4);
                                }
                                ziaVar5.L.draw(canvas);
                                canvas.restore();
                            }
                            if (ziaVar5.M != null) {
                                canvas.save();
                                int M3 = an.M(17.0f);
                                float f27 = M3;
                                canvas.translate((int) ((ziaVar5.getX() + ziaVar5.getMeasuredWidth()) - f27), (int) ((ziaVar5.getY() + ziaVar5.getMeasuredHeight()) - f27));
                                ziaVar5.M.setBounds(0, 0, M3, M3);
                                ziaVar5.M.draw(canvas);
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
                    runnable = tu5.c;
                    if (runnable == null) {
                        runnable.run();
                        tu5.c = null;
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
        int i132 = e38.d4;
        float f182 = f72;
        i = 0;
        while (i < this.i3.size()) {
        }
        this.k3.b = null;
        while (i2 < getChildCount()) {
        }
        canvas.restoreToCount(saveCount);
        runnable = tu5.c;
        if (runnable == null) {
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        if (tu5.b(this) || this.l3) {
            return;
        }
        this.l3 = true;
        super.invalidate();
    }

    @Override // oo9
    public final void n1() {
        if (tu5.b(this)) {
            return;
        }
        super.n1();
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pja pjaVar = this.n3;
        if (this == pjaVar.l0) {
            pjaVar.Z0.H();
        }
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pja pjaVar = this.n3;
        if (this == pjaVar.l0) {
            pjaVar.Z0.J();
        }
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (tu5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
