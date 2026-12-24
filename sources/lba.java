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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class lba extends bi9 {
    public final SparseArray f3;
    public final ArrayList g3;
    public final kba h3;
    public boolean i3;
    public final LongSparseArray j3;
    public final /* synthetic */ jca k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lba(jca jcaVar, Context context) {
        super(context, null);
        this.k3 = jcaVar;
        this.f3 = new SparseArray();
        this.g3 = new ArrayList();
        this.h3 = new kba(this);
        this.j3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(bm.M(4.0f));
        r1c.l(this, 20, p0c.c6, this.o2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (((qm) r1).c() != false) goto L10;
     */
    @Override // bi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean O0(View view, float f, float f2) {
        if (view instanceof sba) {
            sba sbaVar = (sba) view;
            if (!sbaVar.a) {
                Drawable drawable = sbaVar.E;
                if (drawable instanceof qm) {
                }
            }
            setSelectorDrawableColor(fp2.p(this.k3.g1, 30));
            return true;
        }
        r1c.l(this, 20, p0c.c6, this.o2);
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
    @Override // bi9, android.view.ViewGroup, android.view.View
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
        this.i3 = false;
        int saveCount = canvas.getSaveCount();
        int i8 = this.k3.a0;
        int i9 = 14;
        if (i8 != 6 && i8 != 14 && i8 != 13 && !this.F1.isEmpty()) {
            this.C1.setBounds(this.F1);
            canvas.save();
            dw2 dw2Var = this.n2;
            if (dw2Var != null) {
                dw2Var.accept(canvas);
            }
            this.C1.draw(canvas);
            canvas.restore();
        }
        int i10 = 0;
        while (true) {
            int size = this.f3.size();
            sparseArray = this.f3;
            if (i10 >= size) {
                break;
            }
            ArrayList arrayList = (ArrayList) sparseArray.valueAt(i10);
            arrayList.clear();
            this.g3.add(arrayList);
            i10++;
        }
        sparseArray.clear();
        long j = 0;
        if (this.k3.R1 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            jca jcaVar = this.k3;
            if (elapsedRealtime - jcaVar.R1 < jcaVar.e()) {
                jca jcaVar2 = this.k3;
                if (jcaVar2.O1 != null && jcaVar2.P1 >= 0) {
                    z = true;
                    float f7 = 0.0f;
                    float f8 = 1.0f;
                    if (this.j3 != null) {
                        int i11 = 0;
                        boolean z3 = false;
                        while (i11 < getChildCount()) {
                            View childAt = getChildAt(i11);
                            long j2 = j;
                            if (childAt instanceof sba) {
                                sba sbaVar = (sba) childAt;
                                if (sbaVar.isPressed()) {
                                    float f9 = sbaVar.M;
                                    if (f9 != f8 && sbaVar.U.a0 != i9) {
                                        sbaVar.M = Utilities.i(f9 + 0.16f, f8, f7);
                                        sbaVar.invalidate();
                                    }
                                }
                                int i12 = sbaVar.c;
                                int y = this.k3.y1 ? (int) childAt.getY() : childAt.getTop();
                                ArrayList arrayList2 = (ArrayList) this.f3.get(y);
                                canvas.save();
                                canvas.translate(sbaVar.getX(), sbaVar.getY());
                                if (sbaVar.w != null) {
                                    qbb collectionParticles = this.k3.getCollectionParticles();
                                    collectionParticles.f(i7, i7, sbaVar.getWidth(), sbaVar.getHeight());
                                    if (!z3) {
                                        collectionParticles.d();
                                        z3 = true;
                                    }
                                    canvas.save();
                                    float f10 = i12 % 6 == 2 ? -1.0f : f8;
                                    f6 = f7;
                                    canvas.scale(f10, f10, sbaVar.getWidth() / 2.0f, sbaVar.getHeight() / 2.0f);
                                    canvas.rotate((i12 % 4) * 90, sbaVar.getWidth() / 2.0f, sbaVar.getHeight() / 2.0f);
                                    collectionParticles.a(canvas, sbaVar.w.intValue());
                                    canvas.restore();
                                } else {
                                    f6 = f7;
                                }
                                jca jcaVar3 = sbaVar.U;
                                boolean z4 = sbaVar.K;
                                if ((z4 || sbaVar.L || sbaVar.R > f6) && !sbaVar.b) {
                                    if (z4 || sbaVar.L) {
                                        float f11 = sbaVar.Q;
                                        if (f11 < f8) {
                                            sbaVar.Q = ((1000.0f / bm.r) / 240.0f) + f11;
                                            invalidate();
                                        }
                                    }
                                    if (!sbaVar.K && !sbaVar.L) {
                                        float f12 = sbaVar.Q;
                                        if (f12 > f6) {
                                            sbaVar.Q = f12 - ((1000.0f / bm.r) / 240.0f);
                                            invalidate();
                                        }
                                    }
                                    sbaVar.R = Utilities.i(sbaVar.K ? a73.h.getInterpolation(sbaVar.Q) : f8 - a73.h.getInterpolation(f8 - sbaVar.Q), f8, f6);
                                    int M = bm.M(jcaVar3.a0 == 6 ? 1.5f : f8);
                                    int M2 = bm.M(jcaVar3.a0 == 6 ? 6.0f : 4.0f);
                                    RectF rectF = bm.P;
                                    rectF.set(0.0f, 0.0f, sbaVar.getMeasuredWidth(), sbaVar.getMeasuredHeight());
                                    float f13 = M;
                                    rectF.inset(f13, f13);
                                    if (!sbaVar.a) {
                                        Drawable drawable2 = sbaVar.E;
                                        if (!(drawable2 instanceof qm) || !((qm) drawable2).c()) {
                                            paint = jcaVar3.M;
                                            int alpha2 = paint.getAlpha();
                                            paint.setAlpha((int) (sbaVar.getAlpha() * alpha2 * sbaVar.R));
                                            float f14 = M2;
                                            canvas.drawRoundRect(rectF, f14, f14, paint);
                                            paint.setAlpha(alpha2);
                                        }
                                    }
                                    paint = jcaVar3.N;
                                    int alpha22 = paint.getAlpha();
                                    paint.setAlpha((int) (sbaVar.getAlpha() * alpha22 * sbaVar.R));
                                    float f142 = M2;
                                    canvas.drawRoundRect(rectF, f142, f142, paint);
                                    paint.setAlpha(alpha22);
                                }
                                canvas.restore();
                                if (sbaVar.getBackground() != null) {
                                    sbaVar.getBackground().setBounds((int) sbaVar.getX(), (int) sbaVar.getY(), sbaVar.getWidth() + ((int) sbaVar.getX()), sbaVar.getHeight() + ((int) sbaVar.getY()));
                                    sbaVar.getBackground().setAlpha((int) (sbaVar.getAlpha() * 255.0f));
                                    sbaVar.getBackground().draw(canvas);
                                    sbaVar.getBackground().setAlpha(xw7.d4);
                                }
                                if (arrayList2 == null) {
                                    arrayList2 = !this.g3.isEmpty() ? (ArrayList) ho4.l(1, this.g3) : new ArrayList();
                                    this.f3.put(y, arrayList2);
                                }
                                arrayList2.add(sbaVar);
                                rba rbaVar = sbaVar.I;
                                if (rbaVar != null && rbaVar.getVisibility() == 0 && sbaVar.I.getImageReceiver() == null && (imageReceiver2 = sbaVar.n) != null) {
                                    sbaVar.I.setImageReceiver(imageReceiver2);
                                }
                            }
                            boolean z5 = z3;
                            if (z && childAt != null && RecyclerView.U(childAt) == this.k3.P1 - 1) {
                                f4 = 1.0f;
                                float interpolation = a73.g.getInterpolation(t7f.a((SystemClock.elapsedRealtime() - this.k3.R1) / 200.0f, 0.0f, 1.0f));
                                if (interpolation < 1.0f) {
                                    float f15 = 1.0f - interpolation;
                                    i6 = i11;
                                    f5 = 0.0f;
                                    canvas.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (f15 * 255.0f), 31);
                                    canvas.translate(childAt.getLeft(), childAt.getTop() + 0.0f);
                                    float f16 = (f15 * 0.5f) + 0.5f;
                                    canvas.scale(f16, f16, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                                    this.k3.O1.draw(canvas);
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
                    int i13 = xw7.d4;
                    float f18 = f7;
                    i = 0;
                    while (i < this.f3.size()) {
                        ArrayList arrayList3 = (ArrayList) this.f3.valueAt(i);
                        sba sbaVar2 = (sba) arrayList3.get(0);
                        this.h3.b = arrayList3;
                        canvas.save();
                        canvas.translate(sbaVar2.getLeft(), sbaVar2.getY());
                        this.h3.a = sbaVar2.getLeft();
                        int measuredWidth = getMeasuredWidth() - (sbaVar2.getLeft() << 1);
                        int measuredHeight = sbaVar2.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            kba kbaVar = this.h3;
                            float alpha3 = getAlpha();
                            ArrayList arrayList4 = kbaVar.b;
                            if (arrayList4 != null) {
                                kbaVar.c = f17;
                                if (!arrayList4.isEmpty()) {
                                    View view = (View) kbaVar.b.get(0);
                                    if (view.getY() > (kbaVar.e.getHeight() - kbaVar.e.getPaddingBottom()) - view.getHeight()) {
                                        kbaVar.c = (t7f.a((-((view.getY() - kbaVar.e.getHeight()) + kbaVar.e.getPaddingBottom())) / view.getHeight(), f18, f17) * 0.75f) + 0.25f;
                                    }
                                }
                                if (op5.b) {
                                    alpha3 = f17;
                                }
                                long currentTimeMillis = System.currentTimeMillis();
                                lba lbaVar = kbaVar.e;
                                int i14 = 0;
                                while (i14 < kbaVar.b.size()) {
                                    sba sbaVar3 = (sba) kbaVar.b.get(i14);
                                    if (!sbaVar3.b) {
                                        boolean z6 = sbaVar3.a;
                                        jca jcaVar4 = lbaVar.k3;
                                        if (z6) {
                                            premiumStar = jcaVar4.getPremiumStar();
                                            if (premiumStar != null) {
                                                premiumStar.setAlpha(i13);
                                                sbaVar3.setDrawable(premiumStar);
                                            }
                                        } else {
                                            i5 = i14;
                                            if (jcaVar4.R1 > j3) {
                                                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                                jca jcaVar5 = lbaVar.k3;
                                                if (elapsedRealtime2 - jcaVar5.R1 < jcaVar5.e()) {
                                                    jca jcaVar6 = lbaVar.k3;
                                                    if (jcaVar6.P1 >= 0 && jcaVar6.Q1 >= 0 && jcaVar6.R1 > j3) {
                                                        int U = RecyclerView.U(sbaVar3);
                                                        jca jcaVar7 = lbaVar.k3;
                                                        int i15 = jcaVar7.P1;
                                                        int i16 = U - i15;
                                                        int i17 = jcaVar7.Q1 - i15;
                                                        if (i16 < 0 || i16 >= i17) {
                                                            alpha = 1.0f;
                                                        } else {
                                                            float f19 = i17;
                                                            alpha = bm.s(t7f.a((SystemClock.elapsedRealtime() - lbaVar.k3.R1) / jcaVar7.d(), 0.0f, 1.0f), i16, f19, f19 / 4.0f) * 1.0f;
                                                        }
                                                        if (!sbaVar3.r || sbaVar3.P) {
                                                            imageReceiver = sbaVar3.f;
                                                            imageReceiver.setAlpha(alpha);
                                                        } else {
                                                            if (sbaVar3.e != null) {
                                                                Drawable drawable3 = sbaVar3.E;
                                                                qm qmVar = drawable3 instanceof qm ? (qm) drawable3 : null;
                                                                if (qmVar != null && (imageReceiver = qmVar.k) != null) {
                                                                    qmVar.setAlpha((int) (alpha * 255.0f));
                                                                    sbaVar3.setDrawable(qmVar);
                                                                    sbaVar3.E.setColorFilter(lbaVar.k3.l1);
                                                                }
                                                            }
                                                            i14 = i5 + 1;
                                                            i13 = xw7.d4;
                                                        }
                                                        jca jcaVar8 = lbaVar.k3;
                                                        imageReceiver.Q((jcaVar8.M1 || (jcaVar8.N1 && sbaVar3.K)) ? false : true);
                                                        if (sbaVar3.K) {
                                                            imageReceiver.o0(0);
                                                        } else {
                                                            imageReceiver.o0(bm.M(4.0f));
                                                        }
                                                        sbaVar3.n = imageReceiver;
                                                        if (imageReceiver.x() != null) {
                                                            sbaVar3.n.x().R(currentTimeMillis);
                                                        }
                                                        if (sbaVar3.n.l() == null) {
                                                            sbaVar3.n.l().D(currentTimeMillis);
                                                        }
                                                        i14 = i5 + 1;
                                                        i13 = xw7.d4;
                                                    }
                                                }
                                            }
                                            alpha = sbaVar3.getAlpha() * 1.0f;
                                            if (sbaVar3.r) {
                                            }
                                            imageReceiver = sbaVar3.f;
                                            imageReceiver.setAlpha(alpha);
                                            jca jcaVar82 = lbaVar.k3;
                                            imageReceiver.Q((jcaVar82.M1 || (jcaVar82.N1 && sbaVar3.K)) ? false : true);
                                            if (sbaVar3.K) {
                                            }
                                            sbaVar3.n = imageReceiver;
                                            if (imageReceiver.x() != null) {
                                            }
                                            if (sbaVar3.n.l() == null) {
                                            }
                                            i14 = i5 + 1;
                                            i13 = xw7.d4;
                                        }
                                    }
                                    i5 = i14;
                                    i14 = i5 + 1;
                                    i13 = xw7.d4;
                                }
                                lba lbaVar2 = kbaVar.e;
                                if (kbaVar.b != null) {
                                    canvas.save();
                                    canvas.translate(-kbaVar.a, 0.0f);
                                    float f20 = alpha3;
                                    for (int i18 = 0; i18 < kbaVar.b.size(); i18++) {
                                        sba sbaVar4 = (sba) kbaVar.b.get(i18);
                                        if (!sbaVar4.b) {
                                            float scaleX = sbaVar4.getScaleX();
                                            int i19 = lbaVar2.k3.a0;
                                            if (i19 == 13) {
                                                scaleX *= 0.87f;
                                            }
                                            float f21 = sbaVar4.M;
                                            if (f21 != 0.0f || (sbaVar4.R > 0.0f && i19 != 3 && i19 != 4)) {
                                                scaleX *= ((1.0f - Math.max((i19 == 3 || i19 == 4) ? 1.0f : 0.7f * sbaVar4.R, f21)) * 0.2f) + 0.8f;
                                            }
                                            if (lbaVar2.k3.R1 > j3) {
                                                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                                                jca jcaVar9 = lbaVar2.k3;
                                                if (elapsedRealtime3 - jcaVar9.R1 < jcaVar9.e()) {
                                                    z2 = true;
                                                    if (z2) {
                                                        jca jcaVar10 = lbaVar2.k3;
                                                        if (jcaVar10.P1 >= 0 && jcaVar10.Q1 >= 0 && jcaVar10.R1 > j3) {
                                                            int U2 = RecyclerView.U(sbaVar4);
                                                            jca jcaVar11 = lbaVar2.k3;
                                                            int i20 = jcaVar11.P1;
                                                            int i21 = U2 - i20;
                                                            int i22 = jcaVar11.Q1 - i20;
                                                            if (i21 >= 0 && i21 < i22) {
                                                                float a = t7f.a((SystemClock.elapsedRealtime() - lbaVar2.k3.R1) / jcaVar11.d(), 0.0f, 1.0f);
                                                                float f22 = i21;
                                                                float f23 = i22;
                                                                float f24 = f23 / 4.0f;
                                                                float s = bm.s(a, f22, f23, f24);
                                                                scaleX *= (kbaVar.d.getInterpolation(bm.s(a, f22, f23, f24)) * 0.5f) + 0.5f;
                                                                f20 = s;
                                                            }
                                                            rect = bm.Q;
                                                            rect.set(sbaVar4.getPaddingLeft() + ((int) sbaVar4.getX()), sbaVar4.getPaddingTop(), (sbaVar4.getWidth() + ((int) sbaVar4.getX())) - sbaVar4.getPaddingRight(), sbaVar4.getHeight() - sbaVar4.getPaddingBottom());
                                                            if (!lbaVar2.k3.y1 && !z2) {
                                                                rect.offset(0, (int) sbaVar4.getTranslationY());
                                                            }
                                                            if (sbaVar4.a) {
                                                                drawable = lbaVar2.k3.getPremiumStar();
                                                                int i23 = lbaVar2.k3.a0;
                                                                if (i23 == 5 || i23 == 10 || i23 == 9 || i23 == 7) {
                                                                    rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                                                                }
                                                                drawable.setBounds(rect);
                                                                drawable.setAlpha(xw7.d4);
                                                            } else if (sbaVar4.r || sbaVar4.P) {
                                                                ImageReceiver imageReceiver3 = sbaVar4.f;
                                                                if (imageReceiver3 != null) {
                                                                    imageReceiver3.h0(rect);
                                                                }
                                                                drawable = null;
                                                            } else if ((sbaVar4.e != null || lbaVar2.k3.a0 == 13) && !sbaVar4.b && (drawable = sbaVar4.E) != null) {
                                                                drawable.setAlpha(xw7.d4);
                                                                drawable.setBounds(rect);
                                                            }
                                                            porterDuffColorFilter = lbaVar2.k3.l1;
                                                            if (porterDuffColorFilter != null) {
                                                                Drawable drawable4 = sbaVar4.E;
                                                                if (drawable4 instanceof qm) {
                                                                    drawable4.setColorFilter(porterDuffColorFilter);
                                                                }
                                                            }
                                                            float f25 = kbaVar.c;
                                                            sbaVar4.N = f25;
                                                            sbaVar4.O = i18;
                                                            if (scaleX == 1.0f || f25 < 1.0f) {
                                                                canvas.save();
                                                                f3 = sbaVar4.R;
                                                                if (f3 > 1.0f && (i4 = lbaVar2.k3.a0) != 3 && i4 != 4 && i4 != 6) {
                                                                    float V1 = bm.V1(1.0f, 0.85f, f3);
                                                                    canvas.scale(V1, V1, rect.centerX(), rect.centerY());
                                                                }
                                                                i3 = lbaVar2.k3.a0;
                                                                if (i3 != 6 || i3 == 13 || i3 == 14) {
                                                                    canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                                                } else {
                                                                    sbaVar4.getHeight();
                                                                    float f26 = kbaVar.c;
                                                                    if (f26 < 1.0f) {
                                                                        canvas.scale(1.0f, f26, 0.0f, 0.0f);
                                                                        canvas.skew((1.0f - kbaVar.c) * (1.0f - ((i18 * 2.0f) / kbaVar.b.size())), 0.0f);
                                                                    }
                                                                }
                                                                kbaVar.a(canvas, drawable, sbaVar4, f20);
                                                                canvas.restore();
                                                            } else {
                                                                kbaVar.a(canvas, drawable, sbaVar4, f20);
                                                            }
                                                        }
                                                    }
                                                    f20 *= sbaVar4.getAlpha();
                                                    rect = bm.Q;
                                                    rect.set(sbaVar4.getPaddingLeft() + ((int) sbaVar4.getX()), sbaVar4.getPaddingTop(), (sbaVar4.getWidth() + ((int) sbaVar4.getX())) - sbaVar4.getPaddingRight(), sbaVar4.getHeight() - sbaVar4.getPaddingBottom());
                                                    if (!lbaVar2.k3.y1) {
                                                        rect.offset(0, (int) sbaVar4.getTranslationY());
                                                    }
                                                    if (sbaVar4.a) {
                                                    }
                                                    porterDuffColorFilter = lbaVar2.k3.l1;
                                                    if (porterDuffColorFilter != null) {
                                                    }
                                                    float f252 = kbaVar.c;
                                                    sbaVar4.N = f252;
                                                    sbaVar4.O = i18;
                                                    if (scaleX == 1.0f) {
                                                    }
                                                    canvas.save();
                                                    f3 = sbaVar4.R;
                                                    if (f3 > 1.0f) {
                                                        float V12 = bm.V1(1.0f, 0.85f, f3);
                                                        canvas.scale(V12, V12, rect.centerX(), rect.centerY());
                                                    }
                                                    i3 = lbaVar2.k3.a0;
                                                    if (i3 != 6) {
                                                    }
                                                    canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                                    kbaVar.a(canvas, drawable, sbaVar4, f20);
                                                    canvas.restore();
                                                }
                                            }
                                            z2 = false;
                                            if (z2) {
                                            }
                                            f20 *= sbaVar4.getAlpha();
                                            rect = bm.Q;
                                            rect.set(sbaVar4.getPaddingLeft() + ((int) sbaVar4.getX()), sbaVar4.getPaddingTop(), (sbaVar4.getWidth() + ((int) sbaVar4.getX())) - sbaVar4.getPaddingRight(), sbaVar4.getHeight() - sbaVar4.getPaddingBottom());
                                            if (!lbaVar2.k3.y1) {
                                            }
                                            if (sbaVar4.a) {
                                            }
                                            porterDuffColorFilter = lbaVar2.k3.l1;
                                            if (porterDuffColorFilter != null) {
                                            }
                                            float f2522 = kbaVar.c;
                                            sbaVar4.N = f2522;
                                            sbaVar4.O = i18;
                                            if (scaleX == 1.0f) {
                                            }
                                            canvas.save();
                                            f3 = sbaVar4.R;
                                            if (f3 > 1.0f) {
                                            }
                                            i3 = lbaVar2.k3.a0;
                                            if (i3 != 6) {
                                            }
                                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                            kbaVar.a(canvas, drawable, sbaVar4, f20);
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
                                i13 = xw7.d4;
                            }
                        }
                        f = f17;
                        f2 = f18;
                        canvas.restore();
                        i++;
                        f18 = f2;
                        f17 = f;
                        i13 = xw7.d4;
                    }
                    this.h3.b = null;
                    for (i2 = 0; i2 < getChildCount(); i2++) {
                        View childAt2 = getChildAt(i2);
                        if (childAt2 instanceof sba) {
                            sba sbaVar5 = (sba) childAt2;
                            rba rbaVar2 = sbaVar5.I;
                            if (rbaVar2 != null && rbaVar2.getVisibility() == 0) {
                                canvas.save();
                                canvas.translate((int) ((sbaVar5.getX() + sbaVar5.getMeasuredWidth()) - sbaVar5.I.getMeasuredWidth()), (int) ((sbaVar5.getY() + sbaVar5.getMeasuredHeight()) - sbaVar5.I.getMeasuredHeight()));
                                Drawable drawable5 = sbaVar5.E;
                                ImageReceiver imageReceiver4 = drawable5 instanceof qm ? ((qm) drawable5).k : sbaVar5.f;
                                rba rbaVar3 = sbaVar5.I;
                                if (!rbaVar3.h) {
                                    rbaVar3.setImageReceiver(imageReceiver4);
                                }
                                sbaVar5.I.draw(canvas);
                                canvas.restore();
                            }
                            if (sbaVar5.J != null) {
                                canvas.save();
                                int M3 = bm.M(17.0f);
                                float f27 = M3;
                                canvas.translate((int) ((sbaVar5.getX() + sbaVar5.getMeasuredWidth()) - f27), (int) ((sbaVar5.getY() + sbaVar5.getMeasuredHeight()) - f27));
                                sbaVar5.J.setBounds(0, 0, M3, M3);
                                sbaVar5.J.draw(canvas);
                                canvas.restore();
                            }
                        } else if (childAt2 != null && childAt2 != this.k3.O1) {
                            canvas.save();
                            canvas.translate((int) childAt2.getX(), (int) childAt2.getY());
                            childAt2.draw(canvas);
                            canvas.restore();
                        }
                    }
                    canvas.restoreToCount(saveCount);
                    runnable = op5.c;
                    if (runnable == null) {
                        runnable.run();
                        op5.c = null;
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        float f72 = 0.0f;
        float f82 = 1.0f;
        if (this.j3 != null) {
        }
        float f172 = f82;
        long j32 = j;
        int i132 = xw7.d4;
        float f182 = f72;
        i = 0;
        while (i < this.f3.size()) {
        }
        this.h3.b = null;
        while (i2 < getChildCount()) {
        }
        canvas.restoreToCount(saveCount);
        runnable = op5.c;
        if (runnable == null) {
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        if (op5.b(this) || this.i3) {
            return;
        }
        this.i3 = true;
        super.invalidate();
    }

    @Override // bi9
    public final void n1() {
        if (op5.b(this)) {
            return;
        }
        super.n1();
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jca jcaVar = this.k3;
        if (this == jcaVar.i0) {
            jcaVar.W0.H();
        }
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jca jcaVar = this.k3;
        if (this == jcaVar.i0) {
            jcaVar.W0.J();
        }
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (op5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
