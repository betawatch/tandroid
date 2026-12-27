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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class sha extends pn9 {
    public final SparseArray i3;
    public final ArrayList j3;
    public final rha k3;
    public boolean l3;
    public final LongSparseArray m3;
    public final /* synthetic */ pia n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sha(pia piaVar, Context context) {
        super(context, null);
        this.n3 = piaVar;
        this.i3 = new SparseArray();
        this.j3 = new ArrayList();
        this.k3 = new rha(this);
        this.m3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(an.M(4.0f));
        hrd.l(this, 20, fqd.c6, this.r2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (((pn) r1).c() != false) goto L10;
     */
    @Override // pn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean O0(View view, float f, float f2) {
        if (view instanceof zha) {
            zha zhaVar = (zha) view;
            if (!zhaVar.a) {
                Drawable drawable = zhaVar.H;
                if (drawable instanceof pn) {
                }
            }
            setSelectorDrawableColor(fr2.p(this.n3.j1, 30));
            return true;
        }
        hrd.l(this, 20, fqd.c6, this.r2);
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
    @Override // pn9, android.view.ViewGroup, android.view.View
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
            fy2 fy2Var = this.q2;
            if (fy2Var != null) {
                fy2Var.accept(canvas);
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
            pia piaVar = this.n3;
            if (elapsedRealtime - piaVar.U1 < piaVar.e()) {
                pia piaVar2 = this.n3;
                if (piaVar2.R1 != null && piaVar2.S1 >= 0) {
                    z = true;
                    float f7 = 0.0f;
                    float f8 = 1.0f;
                    if (this.m3 != null) {
                        int i11 = 0;
                        boolean z3 = false;
                        while (i11 < getChildCount()) {
                            View childAt = getChildAt(i11);
                            long j2 = j;
                            if (childAt instanceof zha) {
                                zha zhaVar = (zha) childAt;
                                if (zhaVar.isPressed()) {
                                    float f9 = zhaVar.P;
                                    if (f9 != f8 && zhaVar.a0.d0 != i9) {
                                        zhaVar.P = Utilities.i(f9 + 0.16f, f8, f7);
                                        zhaVar.invalidate();
                                    }
                                }
                                int i12 = zhaVar.c;
                                int y = this.n3.B1 ? (int) childAt.getY() : childAt.getTop();
                                ArrayList arrayList2 = (ArrayList) this.i3.get(y);
                                canvas.save();
                                canvas.translate(zhaVar.getX(), zhaVar.getY());
                                if (zhaVar.w != null) {
                                    iib collectionParticles = this.n3.getCollectionParticles();
                                    collectionParticles.f(i7, i7, zhaVar.getWidth(), zhaVar.getHeight());
                                    if (!z3) {
                                        collectionParticles.d();
                                        z3 = true;
                                    }
                                    canvas.save();
                                    float f10 = i12 % 6 == 2 ? -1.0f : f8;
                                    f6 = f7;
                                    canvas.scale(f10, f10, zhaVar.getWidth() / 2.0f, zhaVar.getHeight() / 2.0f);
                                    canvas.rotate((i12 % 4) * 90, zhaVar.getWidth() / 2.0f, zhaVar.getHeight() / 2.0f);
                                    collectionParticles.a(canvas, zhaVar.w.intValue());
                                    canvas.restore();
                                } else {
                                    f6 = f7;
                                }
                                pia piaVar3 = zhaVar.a0;
                                boolean z4 = zhaVar.N;
                                if ((z4 || zhaVar.O || zhaVar.U > f6) && !zhaVar.b) {
                                    if (z4 || zhaVar.O) {
                                        float f11 = zhaVar.T;
                                        if (f11 < f8) {
                                            zhaVar.T = ((1000.0f / an.r) / 240.0f) + f11;
                                            invalidate();
                                        }
                                    }
                                    if (!zhaVar.N && !zhaVar.O) {
                                        float f12 = zhaVar.T;
                                        if (f12 > f6) {
                                            zhaVar.T = f12 - ((1000.0f / an.r) / 240.0f);
                                            invalidate();
                                        }
                                    }
                                    zhaVar.U = Utilities.i(zhaVar.N ? c93.h.getInterpolation(zhaVar.T) : f8 - c93.h.getInterpolation(f8 - zhaVar.T), f8, f6);
                                    int M = an.M(piaVar3.d0 == 6 ? 1.5f : f8);
                                    int M2 = an.M(piaVar3.d0 == 6 ? 6.0f : 4.0f);
                                    RectF rectF = an.P;
                                    rectF.set(0.0f, 0.0f, zhaVar.getMeasuredWidth(), zhaVar.getMeasuredHeight());
                                    float f13 = M;
                                    rectF.inset(f13, f13);
                                    if (!zhaVar.a) {
                                        Drawable drawable2 = zhaVar.H;
                                        if (!(drawable2 instanceof pn) || !((pn) drawable2).c()) {
                                            paint = piaVar3.P;
                                            int alpha2 = paint.getAlpha();
                                            paint.setAlpha((int) (zhaVar.getAlpha() * alpha2 * zhaVar.U));
                                            float f14 = M2;
                                            canvas.drawRoundRect(rectF, f14, f14, paint);
                                            paint.setAlpha(alpha2);
                                        }
                                    }
                                    paint = piaVar3.Q;
                                    int alpha22 = paint.getAlpha();
                                    paint.setAlpha((int) (zhaVar.getAlpha() * alpha22 * zhaVar.U));
                                    float f142 = M2;
                                    canvas.drawRoundRect(rectF, f142, f142, paint);
                                    paint.setAlpha(alpha22);
                                }
                                canvas.restore();
                                if (zhaVar.getBackground() != null) {
                                    zhaVar.getBackground().setBounds((int) zhaVar.getX(), (int) zhaVar.getY(), zhaVar.getWidth() + ((int) zhaVar.getX()), zhaVar.getHeight() + ((int) zhaVar.getY()));
                                    zhaVar.getBackground().setAlpha((int) (zhaVar.getAlpha() * 255.0f));
                                    zhaVar.getBackground().draw(canvas);
                                    zhaVar.getBackground().setAlpha(q28.d4);
                                }
                                if (arrayList2 == null) {
                                    arrayList2 = !this.j3.isEmpty() ? (ArrayList) jl4.n(1, this.j3) : new ArrayList();
                                    this.i3.put(y, arrayList2);
                                }
                                arrayList2.add(zhaVar);
                                yha yhaVar = zhaVar.L;
                                if (yhaVar != null && yhaVar.getVisibility() == 0 && zhaVar.L.getImageReceiver() == null && (imageReceiver2 = zhaVar.n) != null) {
                                    zhaVar.L.setImageReceiver(imageReceiver2);
                                }
                            }
                            boolean z5 = z3;
                            if (z && childAt != null && RecyclerView.U(childAt) == this.n3.S1 - 1) {
                                f4 = 1.0f;
                                float interpolation = c93.g.getInterpolation(lzg.a((SystemClock.elapsedRealtime() - this.n3.U1) / 200.0f, 0.0f, 1.0f));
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
                    int i13 = q28.d4;
                    float f18 = f7;
                    i = 0;
                    while (i < this.i3.size()) {
                        ArrayList arrayList3 = (ArrayList) this.i3.valueAt(i);
                        zha zhaVar2 = (zha) arrayList3.get(0);
                        this.k3.b = arrayList3;
                        canvas.save();
                        canvas.translate(zhaVar2.getLeft(), zhaVar2.getY());
                        this.k3.a = zhaVar2.getLeft();
                        int measuredWidth = getMeasuredWidth() - (zhaVar2.getLeft() << 1);
                        int measuredHeight = zhaVar2.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            rha rhaVar = this.k3;
                            float alpha3 = getAlpha();
                            ArrayList arrayList4 = rhaVar.b;
                            if (arrayList4 != null) {
                                rhaVar.c = f17;
                                if (!arrayList4.isEmpty()) {
                                    View view = (View) rhaVar.b.get(0);
                                    if (view.getY() > (rhaVar.e.getHeight() - rhaVar.e.getPaddingBottom()) - view.getHeight()) {
                                        rhaVar.c = (lzg.a((-((view.getY() - rhaVar.e.getHeight()) + rhaVar.e.getPaddingBottom())) / view.getHeight(), f18, f17) * 0.75f) + 0.25f;
                                    }
                                }
                                if (ru5.b) {
                                    alpha3 = f17;
                                }
                                long currentTimeMillis = System.currentTimeMillis();
                                sha shaVar = rhaVar.e;
                                int i14 = 0;
                                while (i14 < rhaVar.b.size()) {
                                    zha zhaVar3 = (zha) rhaVar.b.get(i14);
                                    if (!zhaVar3.b) {
                                        boolean z6 = zhaVar3.a;
                                        pia piaVar4 = shaVar.n3;
                                        if (z6) {
                                            premiumStar = piaVar4.getPremiumStar();
                                            if (premiumStar != null) {
                                                premiumStar.setAlpha(i13);
                                                zhaVar3.setDrawable(premiumStar);
                                            }
                                        } else {
                                            i5 = i14;
                                            if (piaVar4.U1 > j3) {
                                                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                                pia piaVar5 = shaVar.n3;
                                                if (elapsedRealtime2 - piaVar5.U1 < piaVar5.e()) {
                                                    pia piaVar6 = shaVar.n3;
                                                    if (piaVar6.S1 >= 0 && piaVar6.T1 >= 0 && piaVar6.U1 > j3) {
                                                        int U = RecyclerView.U(zhaVar3);
                                                        pia piaVar7 = shaVar.n3;
                                                        int i15 = piaVar7.S1;
                                                        int i16 = U - i15;
                                                        int i17 = piaVar7.T1 - i15;
                                                        if (i16 < 0 || i16 >= i17) {
                                                            alpha = 1.0f;
                                                        } else {
                                                            float f19 = i17;
                                                            alpha = an.s(lzg.a((SystemClock.elapsedRealtime() - shaVar.n3.U1) / piaVar7.d(), 0.0f, 1.0f), i16, f19, f19 / 4.0f) * 1.0f;
                                                        }
                                                        if (!zhaVar3.r || zhaVar3.S) {
                                                            imageReceiver = zhaVar3.f;
                                                            imageReceiver.setAlpha(alpha);
                                                        } else {
                                                            if (zhaVar3.e != null) {
                                                                Drawable drawable3 = zhaVar3.H;
                                                                pn pnVar = drawable3 instanceof pn ? (pn) drawable3 : null;
                                                                if (pnVar != null && (imageReceiver = pnVar.k) != null) {
                                                                    pnVar.setAlpha((int) (alpha * 255.0f));
                                                                    zhaVar3.setDrawable(pnVar);
                                                                    zhaVar3.H.setColorFilter(shaVar.n3.o1);
                                                                }
                                                            }
                                                            i14 = i5 + 1;
                                                            i13 = q28.d4;
                                                        }
                                                        pia piaVar8 = shaVar.n3;
                                                        imageReceiver.Q((piaVar8.P1 || (piaVar8.Q1 && zhaVar3.N)) ? false : true);
                                                        if (zhaVar3.N) {
                                                            imageReceiver.p0(0);
                                                        } else {
                                                            imageReceiver.p0(an.M(4.0f));
                                                        }
                                                        zhaVar3.n = imageReceiver;
                                                        if (imageReceiver.x() != null) {
                                                            zhaVar3.n.x().R(currentTimeMillis);
                                                        }
                                                        if (zhaVar3.n.l() == null) {
                                                            zhaVar3.n.l().D(currentTimeMillis);
                                                        }
                                                        i14 = i5 + 1;
                                                        i13 = q28.d4;
                                                    }
                                                }
                                            }
                                            alpha = zhaVar3.getAlpha() * 1.0f;
                                            if (zhaVar3.r) {
                                            }
                                            imageReceiver = zhaVar3.f;
                                            imageReceiver.setAlpha(alpha);
                                            pia piaVar82 = shaVar.n3;
                                            imageReceiver.Q((piaVar82.P1 || (piaVar82.Q1 && zhaVar3.N)) ? false : true);
                                            if (zhaVar3.N) {
                                            }
                                            zhaVar3.n = imageReceiver;
                                            if (imageReceiver.x() != null) {
                                            }
                                            if (zhaVar3.n.l() == null) {
                                            }
                                            i14 = i5 + 1;
                                            i13 = q28.d4;
                                        }
                                    }
                                    i5 = i14;
                                    i14 = i5 + 1;
                                    i13 = q28.d4;
                                }
                                sha shaVar2 = rhaVar.e;
                                if (rhaVar.b != null) {
                                    canvas.save();
                                    canvas.translate(-rhaVar.a, 0.0f);
                                    float f20 = alpha3;
                                    for (int i18 = 0; i18 < rhaVar.b.size(); i18++) {
                                        zha zhaVar4 = (zha) rhaVar.b.get(i18);
                                        if (!zhaVar4.b) {
                                            float scaleX = zhaVar4.getScaleX();
                                            int i19 = shaVar2.n3.d0;
                                            if (i19 == 13) {
                                                scaleX *= 0.87f;
                                            }
                                            float f21 = zhaVar4.P;
                                            if (f21 != 0.0f || (zhaVar4.U > 0.0f && i19 != 3 && i19 != 4)) {
                                                scaleX *= ((1.0f - Math.max((i19 == 3 || i19 == 4) ? 1.0f : 0.7f * zhaVar4.U, f21)) * 0.2f) + 0.8f;
                                            }
                                            if (shaVar2.n3.U1 > j3) {
                                                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                                                pia piaVar9 = shaVar2.n3;
                                                if (elapsedRealtime3 - piaVar9.U1 < piaVar9.e()) {
                                                    z2 = true;
                                                    if (z2) {
                                                        pia piaVar10 = shaVar2.n3;
                                                        if (piaVar10.S1 >= 0 && piaVar10.T1 >= 0 && piaVar10.U1 > j3) {
                                                            int U2 = RecyclerView.U(zhaVar4);
                                                            pia piaVar11 = shaVar2.n3;
                                                            int i20 = piaVar11.S1;
                                                            int i21 = U2 - i20;
                                                            int i22 = piaVar11.T1 - i20;
                                                            if (i21 >= 0 && i21 < i22) {
                                                                float a = lzg.a((SystemClock.elapsedRealtime() - shaVar2.n3.U1) / piaVar11.d(), 0.0f, 1.0f);
                                                                float f22 = i21;
                                                                float f23 = i22;
                                                                float f24 = f23 / 4.0f;
                                                                float s = an.s(a, f22, f23, f24);
                                                                scaleX *= (rhaVar.d.getInterpolation(an.s(a, f22, f23, f24)) * 0.5f) + 0.5f;
                                                                f20 = s;
                                                            }
                                                            rect = an.Q;
                                                            rect.set(zhaVar4.getPaddingLeft() + ((int) zhaVar4.getX()), zhaVar4.getPaddingTop(), (zhaVar4.getWidth() + ((int) zhaVar4.getX())) - zhaVar4.getPaddingRight(), zhaVar4.getHeight() - zhaVar4.getPaddingBottom());
                                                            if (!shaVar2.n3.B1 && !z2) {
                                                                rect.offset(0, (int) zhaVar4.getTranslationY());
                                                            }
                                                            if (zhaVar4.a) {
                                                                drawable = shaVar2.n3.getPremiumStar();
                                                                int i23 = shaVar2.n3.d0;
                                                                if (i23 == 5 || i23 == 10 || i23 == 9 || i23 == 7) {
                                                                    rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                                                                }
                                                                drawable.setBounds(rect);
                                                                drawable.setAlpha(q28.d4);
                                                            } else if (zhaVar4.r || zhaVar4.S) {
                                                                ImageReceiver imageReceiver3 = zhaVar4.f;
                                                                if (imageReceiver3 != null) {
                                                                    imageReceiver3.i0(rect);
                                                                }
                                                                drawable = null;
                                                            } else if ((zhaVar4.e != null || shaVar2.n3.d0 == 13) && !zhaVar4.b && (drawable = zhaVar4.H) != null) {
                                                                drawable.setAlpha(q28.d4);
                                                                drawable.setBounds(rect);
                                                            }
                                                            porterDuffColorFilter = shaVar2.n3.o1;
                                                            if (porterDuffColorFilter != null) {
                                                                Drawable drawable4 = zhaVar4.H;
                                                                if (drawable4 instanceof pn) {
                                                                    drawable4.setColorFilter(porterDuffColorFilter);
                                                                }
                                                            }
                                                            float f25 = rhaVar.c;
                                                            zhaVar4.Q = f25;
                                                            zhaVar4.R = i18;
                                                            if (scaleX == 1.0f || f25 < 1.0f) {
                                                                canvas.save();
                                                                f3 = zhaVar4.U;
                                                                if (f3 > 1.0f && (i4 = shaVar2.n3.d0) != 3 && i4 != 4 && i4 != 6) {
                                                                    float V1 = an.V1(1.0f, 0.85f, f3);
                                                                    canvas.scale(V1, V1, rect.centerX(), rect.centerY());
                                                                }
                                                                i3 = shaVar2.n3.d0;
                                                                if (i3 != 6 || i3 == 13 || i3 == 14) {
                                                                    canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                                                } else {
                                                                    zhaVar4.getHeight();
                                                                    float f26 = rhaVar.c;
                                                                    if (f26 < 1.0f) {
                                                                        canvas.scale(1.0f, f26, 0.0f, 0.0f);
                                                                        canvas.skew((1.0f - rhaVar.c) * (1.0f - ((i18 * 2.0f) / rhaVar.b.size())), 0.0f);
                                                                    }
                                                                }
                                                                rhaVar.a(canvas, drawable, zhaVar4, f20);
                                                                canvas.restore();
                                                            } else {
                                                                rhaVar.a(canvas, drawable, zhaVar4, f20);
                                                            }
                                                        }
                                                    }
                                                    f20 *= zhaVar4.getAlpha();
                                                    rect = an.Q;
                                                    rect.set(zhaVar4.getPaddingLeft() + ((int) zhaVar4.getX()), zhaVar4.getPaddingTop(), (zhaVar4.getWidth() + ((int) zhaVar4.getX())) - zhaVar4.getPaddingRight(), zhaVar4.getHeight() - zhaVar4.getPaddingBottom());
                                                    if (!shaVar2.n3.B1) {
                                                        rect.offset(0, (int) zhaVar4.getTranslationY());
                                                    }
                                                    if (zhaVar4.a) {
                                                    }
                                                    porterDuffColorFilter = shaVar2.n3.o1;
                                                    if (porterDuffColorFilter != null) {
                                                    }
                                                    float f252 = rhaVar.c;
                                                    zhaVar4.Q = f252;
                                                    zhaVar4.R = i18;
                                                    if (scaleX == 1.0f) {
                                                    }
                                                    canvas.save();
                                                    f3 = zhaVar4.U;
                                                    if (f3 > 1.0f) {
                                                        float V12 = an.V1(1.0f, 0.85f, f3);
                                                        canvas.scale(V12, V12, rect.centerX(), rect.centerY());
                                                    }
                                                    i3 = shaVar2.n3.d0;
                                                    if (i3 != 6) {
                                                    }
                                                    canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                                    rhaVar.a(canvas, drawable, zhaVar4, f20);
                                                    canvas.restore();
                                                }
                                            }
                                            z2 = false;
                                            if (z2) {
                                            }
                                            f20 *= zhaVar4.getAlpha();
                                            rect = an.Q;
                                            rect.set(zhaVar4.getPaddingLeft() + ((int) zhaVar4.getX()), zhaVar4.getPaddingTop(), (zhaVar4.getWidth() + ((int) zhaVar4.getX())) - zhaVar4.getPaddingRight(), zhaVar4.getHeight() - zhaVar4.getPaddingBottom());
                                            if (!shaVar2.n3.B1) {
                                            }
                                            if (zhaVar4.a) {
                                            }
                                            porterDuffColorFilter = shaVar2.n3.o1;
                                            if (porterDuffColorFilter != null) {
                                            }
                                            float f2522 = rhaVar.c;
                                            zhaVar4.Q = f2522;
                                            zhaVar4.R = i18;
                                            if (scaleX == 1.0f) {
                                            }
                                            canvas.save();
                                            f3 = zhaVar4.U;
                                            if (f3 > 1.0f) {
                                            }
                                            i3 = shaVar2.n3.d0;
                                            if (i3 != 6) {
                                            }
                                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                            rhaVar.a(canvas, drawable, zhaVar4, f20);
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
                                i13 = q28.d4;
                            }
                        }
                        f = f17;
                        f2 = f18;
                        canvas.restore();
                        i++;
                        f18 = f2;
                        f17 = f;
                        i13 = q28.d4;
                    }
                    this.k3.b = null;
                    for (i2 = 0; i2 < getChildCount(); i2++) {
                        View childAt2 = getChildAt(i2);
                        if (childAt2 instanceof zha) {
                            zha zhaVar5 = (zha) childAt2;
                            yha yhaVar2 = zhaVar5.L;
                            if (yhaVar2 != null && yhaVar2.getVisibility() == 0) {
                                canvas.save();
                                canvas.translate((int) ((zhaVar5.getX() + zhaVar5.getMeasuredWidth()) - zhaVar5.L.getMeasuredWidth()), (int) ((zhaVar5.getY() + zhaVar5.getMeasuredHeight()) - zhaVar5.L.getMeasuredHeight()));
                                Drawable drawable5 = zhaVar5.H;
                                ImageReceiver imageReceiver4 = drawable5 instanceof pn ? ((pn) drawable5).k : zhaVar5.f;
                                yha yhaVar3 = zhaVar5.L;
                                if (!yhaVar3.h) {
                                    yhaVar3.setImageReceiver(imageReceiver4);
                                }
                                zhaVar5.L.draw(canvas);
                                canvas.restore();
                            }
                            if (zhaVar5.M != null) {
                                canvas.save();
                                int M3 = an.M(17.0f);
                                float f27 = M3;
                                canvas.translate((int) ((zhaVar5.getX() + zhaVar5.getMeasuredWidth()) - f27), (int) ((zhaVar5.getY() + zhaVar5.getMeasuredHeight()) - f27));
                                zhaVar5.M.setBounds(0, 0, M3, M3);
                                zhaVar5.M.draw(canvas);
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
                    runnable = ru5.c;
                    if (runnable == null) {
                        runnable.run();
                        ru5.c = null;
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
        int i132 = q28.d4;
        float f182 = f72;
        i = 0;
        while (i < this.i3.size()) {
        }
        this.k3.b = null;
        while (i2 < getChildCount()) {
        }
        canvas.restoreToCount(saveCount);
        runnable = ru5.c;
        if (runnable == null) {
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        if (ru5.b(this) || this.l3) {
            return;
        }
        this.l3 = true;
        super.invalidate();
    }

    @Override // pn9
    public final void n1() {
        if (ru5.b(this)) {
            return;
        }
        super.n1();
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pia piaVar = this.n3;
        if (this == piaVar.l0) {
            piaVar.Z0.H();
        }
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pia piaVar = this.n3;
        if (this == piaVar.l0) {
            piaVar.Z0.J();
        }
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (ru5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
