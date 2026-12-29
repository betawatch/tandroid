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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class taa extends ch9 {
    public final SparseArray i3;
    public final ArrayList j3;
    public final saa k3;
    public boolean l3;
    public final LongSparseArray m3;
    public final /* synthetic */ qba n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public taa(qba qbaVar, Context context) {
        super(context, null);
        this.n3 = qbaVar;
        this.i3 = new SparseArray();
        this.j3 = new ArrayList();
        this.k3 = new saa(this);
        this.m3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(nm.M(4.0f));
        ane.l(this, 20, yle.c6, this.r2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (((cn) r1).c() != false) goto L10;
     */
    @Override // ch9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean O0(View view, float f, float f2) {
        if (view instanceof aba) {
            aba abaVar = (aba) view;
            if (!abaVar.a) {
                Drawable drawable = abaVar.H;
                if (drawable instanceof cn) {
                }
            }
            setSelectorDrawableColor(so2.p(this.n3.j1, 30));
            return true;
        }
        ane.l(this, 20, yle.c6, this.r2);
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
    @Override // ch9, android.view.ViewGroup, android.view.View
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
            pv2 pv2Var = this.q2;
            if (pv2Var != null) {
                pv2Var.accept(canvas);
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
            qba qbaVar = this.n3;
            if (elapsedRealtime - qbaVar.U1 < qbaVar.e()) {
                qba qbaVar2 = this.n3;
                if (qbaVar2.R1 != null && qbaVar2.S1 >= 0) {
                    z = true;
                    float f7 = 0.0f;
                    float f8 = 1.0f;
                    if (this.m3 != null) {
                        int i11 = 0;
                        boolean z3 = false;
                        while (i11 < getChildCount()) {
                            View childAt = getChildAt(i11);
                            long j2 = j;
                            if (childAt instanceof aba) {
                                aba abaVar = (aba) childAt;
                                if (abaVar.isPressed()) {
                                    float f9 = abaVar.P;
                                    if (f9 != f8 && abaVar.a0.d0 != i9) {
                                        abaVar.P = Utilities.i(f9 + 0.16f, f8, f7);
                                        abaVar.invalidate();
                                    }
                                }
                                int i12 = abaVar.c;
                                int y = this.n3.B1 ? (int) childAt.getY() : childAt.getTop();
                                ArrayList arrayList2 = (ArrayList) this.i3.get(y);
                                canvas.save();
                                canvas.translate(abaVar.getX(), abaVar.getY());
                                if (abaVar.w != null) {
                                    w9b collectionParticles = this.n3.getCollectionParticles();
                                    collectionParticles.f(i7, i7, abaVar.getWidth(), abaVar.getHeight());
                                    if (!z3) {
                                        collectionParticles.d();
                                        z3 = true;
                                    }
                                    canvas.save();
                                    float f10 = i12 % 6 == 2 ? -1.0f : f8;
                                    f6 = f7;
                                    canvas.scale(f10, f10, abaVar.getWidth() / 2.0f, abaVar.getHeight() / 2.0f);
                                    canvas.rotate((i12 % 4) * 90, abaVar.getWidth() / 2.0f, abaVar.getHeight() / 2.0f);
                                    collectionParticles.a(canvas, abaVar.w.intValue());
                                    canvas.restore();
                                } else {
                                    f6 = f7;
                                }
                                qba qbaVar3 = abaVar.a0;
                                boolean z4 = abaVar.N;
                                if ((z4 || abaVar.O || abaVar.U > f6) && !abaVar.b) {
                                    if (z4 || abaVar.O) {
                                        float f11 = abaVar.T;
                                        if (f11 < f8) {
                                            abaVar.T = ((1000.0f / nm.r) / 240.0f) + f11;
                                            invalidate();
                                        }
                                    }
                                    if (!abaVar.N && !abaVar.O) {
                                        float f12 = abaVar.T;
                                        if (f12 > f6) {
                                            abaVar.T = f12 - ((1000.0f / nm.r) / 240.0f);
                                            invalidate();
                                        }
                                    }
                                    abaVar.U = Utilities.i(abaVar.N ? i63.h.getInterpolation(abaVar.T) : f8 - i63.h.getInterpolation(f8 - abaVar.T), f8, f6);
                                    int M = nm.M(qbaVar3.d0 == 6 ? 1.5f : f8);
                                    int M2 = nm.M(qbaVar3.d0 == 6 ? 6.0f : 4.0f);
                                    RectF rectF = nm.P;
                                    rectF.set(0.0f, 0.0f, abaVar.getMeasuredWidth(), abaVar.getMeasuredHeight());
                                    float f13 = M;
                                    rectF.inset(f13, f13);
                                    if (!abaVar.a) {
                                        Drawable drawable2 = abaVar.H;
                                        if (!(drawable2 instanceof cn) || !((cn) drawable2).c()) {
                                            paint = qbaVar3.P;
                                            int alpha2 = paint.getAlpha();
                                            paint.setAlpha((int) (abaVar.getAlpha() * alpha2 * abaVar.U));
                                            float f14 = M2;
                                            canvas.drawRoundRect(rectF, f14, f14, paint);
                                            paint.setAlpha(alpha2);
                                        }
                                    }
                                    paint = qbaVar3.Q;
                                    int alpha22 = paint.getAlpha();
                                    paint.setAlpha((int) (abaVar.getAlpha() * alpha22 * abaVar.U));
                                    float f142 = M2;
                                    canvas.drawRoundRect(rectF, f142, f142, paint);
                                    paint.setAlpha(alpha22);
                                }
                                canvas.restore();
                                if (abaVar.getBackground() != null) {
                                    abaVar.getBackground().setBounds((int) abaVar.getX(), (int) abaVar.getY(), abaVar.getWidth() + ((int) abaVar.getX()), abaVar.getHeight() + ((int) abaVar.getY()));
                                    abaVar.getBackground().setAlpha((int) (abaVar.getAlpha() * 255.0f));
                                    abaVar.getBackground().draw(canvas);
                                    abaVar.getBackground().setAlpha(ex7.d4);
                                }
                                if (arrayList2 == null) {
                                    arrayList2 = !this.j3.isEmpty() ? (ArrayList) sh4.n(1, this.j3) : new ArrayList();
                                    this.i3.put(y, arrayList2);
                                }
                                arrayList2.add(abaVar);
                                zaa zaaVar = abaVar.L;
                                if (zaaVar != null && zaaVar.getVisibility() == 0 && abaVar.L.getImageReceiver() == null && (imageReceiver2 = abaVar.n) != null) {
                                    abaVar.L.setImageReceiver(imageReceiver2);
                                }
                            }
                            boolean z5 = z3;
                            if (z && childAt != null && RecyclerView.U(childAt) == this.n3.S1 - 1) {
                                f4 = 1.0f;
                                float interpolation = i63.g.getInterpolation(mvh.a((SystemClock.elapsedRealtime() - this.n3.U1) / 200.0f, 0.0f, 1.0f));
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
                    int i13 = ex7.d4;
                    float f18 = f7;
                    i = 0;
                    while (i < this.i3.size()) {
                        ArrayList arrayList3 = (ArrayList) this.i3.valueAt(i);
                        aba abaVar2 = (aba) arrayList3.get(0);
                        this.k3.b = arrayList3;
                        canvas.save();
                        canvas.translate(abaVar2.getLeft(), abaVar2.getY());
                        this.k3.a = abaVar2.getLeft();
                        int measuredWidth = getMeasuredWidth() - (abaVar2.getLeft() << 1);
                        int measuredHeight = abaVar2.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            saa saaVar = this.k3;
                            float alpha3 = getAlpha();
                            ArrayList arrayList4 = saaVar.b;
                            if (arrayList4 != null) {
                                saaVar.c = f17;
                                if (!arrayList4.isEmpty()) {
                                    View view = (View) saaVar.b.get(0);
                                    if (view.getY() > (saaVar.e.getHeight() - saaVar.e.getPaddingBottom()) - view.getHeight()) {
                                        saaVar.c = (mvh.a((-((view.getY() - saaVar.e.getHeight()) + saaVar.e.getPaddingBottom())) / view.getHeight(), f18, f17) * 0.75f) + 0.25f;
                                    }
                                }
                                if (gp5.b) {
                                    alpha3 = f17;
                                }
                                long currentTimeMillis = System.currentTimeMillis();
                                taa taaVar = saaVar.e;
                                int i14 = 0;
                                while (i14 < saaVar.b.size()) {
                                    aba abaVar3 = (aba) saaVar.b.get(i14);
                                    if (!abaVar3.b) {
                                        boolean z6 = abaVar3.a;
                                        qba qbaVar4 = taaVar.n3;
                                        if (z6) {
                                            premiumStar = qbaVar4.getPremiumStar();
                                            if (premiumStar != null) {
                                                premiumStar.setAlpha(i13);
                                                abaVar3.setDrawable(premiumStar);
                                            }
                                        } else {
                                            i5 = i14;
                                            if (qbaVar4.U1 > j3) {
                                                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                                qba qbaVar5 = taaVar.n3;
                                                if (elapsedRealtime2 - qbaVar5.U1 < qbaVar5.e()) {
                                                    qba qbaVar6 = taaVar.n3;
                                                    if (qbaVar6.S1 >= 0 && qbaVar6.T1 >= 0 && qbaVar6.U1 > j3) {
                                                        int U = RecyclerView.U(abaVar3);
                                                        qba qbaVar7 = taaVar.n3;
                                                        int i15 = qbaVar7.S1;
                                                        int i16 = U - i15;
                                                        int i17 = qbaVar7.T1 - i15;
                                                        if (i16 < 0 || i16 >= i17) {
                                                            alpha = 1.0f;
                                                        } else {
                                                            float f19 = i17;
                                                            alpha = nm.s(mvh.a((SystemClock.elapsedRealtime() - taaVar.n3.U1) / qbaVar7.d(), 0.0f, 1.0f), i16, f19, f19 / 4.0f) * 1.0f;
                                                        }
                                                        if (!abaVar3.r || abaVar3.S) {
                                                            imageReceiver = abaVar3.f;
                                                            imageReceiver.setAlpha(alpha);
                                                        } else {
                                                            if (abaVar3.e != null) {
                                                                Drawable drawable3 = abaVar3.H;
                                                                cn cnVar = drawable3 instanceof cn ? (cn) drawable3 : null;
                                                                if (cnVar != null && (imageReceiver = cnVar.k) != null) {
                                                                    cnVar.setAlpha((int) (alpha * 255.0f));
                                                                    abaVar3.setDrawable(cnVar);
                                                                    abaVar3.H.setColorFilter(taaVar.n3.o1);
                                                                }
                                                            }
                                                            i14 = i5 + 1;
                                                            i13 = ex7.d4;
                                                        }
                                                        qba qbaVar8 = taaVar.n3;
                                                        imageReceiver.Q((qbaVar8.P1 || (qbaVar8.Q1 && abaVar3.N)) ? false : true);
                                                        if (abaVar3.N) {
                                                            imageReceiver.o0(0);
                                                        } else {
                                                            imageReceiver.o0(nm.M(4.0f));
                                                        }
                                                        abaVar3.n = imageReceiver;
                                                        if (imageReceiver.x() != null) {
                                                            abaVar3.n.x().R(currentTimeMillis);
                                                        }
                                                        if (abaVar3.n.l() == null) {
                                                            abaVar3.n.l().D(currentTimeMillis);
                                                        }
                                                        i14 = i5 + 1;
                                                        i13 = ex7.d4;
                                                    }
                                                }
                                            }
                                            alpha = abaVar3.getAlpha() * 1.0f;
                                            if (abaVar3.r) {
                                            }
                                            imageReceiver = abaVar3.f;
                                            imageReceiver.setAlpha(alpha);
                                            qba qbaVar82 = taaVar.n3;
                                            imageReceiver.Q((qbaVar82.P1 || (qbaVar82.Q1 && abaVar3.N)) ? false : true);
                                            if (abaVar3.N) {
                                            }
                                            abaVar3.n = imageReceiver;
                                            if (imageReceiver.x() != null) {
                                            }
                                            if (abaVar3.n.l() == null) {
                                            }
                                            i14 = i5 + 1;
                                            i13 = ex7.d4;
                                        }
                                    }
                                    i5 = i14;
                                    i14 = i5 + 1;
                                    i13 = ex7.d4;
                                }
                                taa taaVar2 = saaVar.e;
                                if (saaVar.b != null) {
                                    canvas.save();
                                    canvas.translate(-saaVar.a, 0.0f);
                                    float f20 = alpha3;
                                    for (int i18 = 0; i18 < saaVar.b.size(); i18++) {
                                        aba abaVar4 = (aba) saaVar.b.get(i18);
                                        if (!abaVar4.b) {
                                            float scaleX = abaVar4.getScaleX();
                                            int i19 = taaVar2.n3.d0;
                                            if (i19 == 13) {
                                                scaleX *= 0.87f;
                                            }
                                            float f21 = abaVar4.P;
                                            if (f21 != 0.0f || (abaVar4.U > 0.0f && i19 != 3 && i19 != 4)) {
                                                scaleX *= ((1.0f - Math.max((i19 == 3 || i19 == 4) ? 1.0f : 0.7f * abaVar4.U, f21)) * 0.2f) + 0.8f;
                                            }
                                            if (taaVar2.n3.U1 > j3) {
                                                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                                                qba qbaVar9 = taaVar2.n3;
                                                if (elapsedRealtime3 - qbaVar9.U1 < qbaVar9.e()) {
                                                    z2 = true;
                                                    if (z2) {
                                                        qba qbaVar10 = taaVar2.n3;
                                                        if (qbaVar10.S1 >= 0 && qbaVar10.T1 >= 0 && qbaVar10.U1 > j3) {
                                                            int U2 = RecyclerView.U(abaVar4);
                                                            qba qbaVar11 = taaVar2.n3;
                                                            int i20 = qbaVar11.S1;
                                                            int i21 = U2 - i20;
                                                            int i22 = qbaVar11.T1 - i20;
                                                            if (i21 >= 0 && i21 < i22) {
                                                                float a = mvh.a((SystemClock.elapsedRealtime() - taaVar2.n3.U1) / qbaVar11.d(), 0.0f, 1.0f);
                                                                float f22 = i21;
                                                                float f23 = i22;
                                                                float f24 = f23 / 4.0f;
                                                                float s = nm.s(a, f22, f23, f24);
                                                                scaleX *= (saaVar.d.getInterpolation(nm.s(a, f22, f23, f24)) * 0.5f) + 0.5f;
                                                                f20 = s;
                                                            }
                                                            rect = nm.Q;
                                                            rect.set(abaVar4.getPaddingLeft() + ((int) abaVar4.getX()), abaVar4.getPaddingTop(), (abaVar4.getWidth() + ((int) abaVar4.getX())) - abaVar4.getPaddingRight(), abaVar4.getHeight() - abaVar4.getPaddingBottom());
                                                            if (!taaVar2.n3.B1 && !z2) {
                                                                rect.offset(0, (int) abaVar4.getTranslationY());
                                                            }
                                                            if (abaVar4.a) {
                                                                drawable = taaVar2.n3.getPremiumStar();
                                                                int i23 = taaVar2.n3.d0;
                                                                if (i23 == 5 || i23 == 10 || i23 == 9 || i23 == 7) {
                                                                    rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                                                                }
                                                                drawable.setBounds(rect);
                                                                drawable.setAlpha(ex7.d4);
                                                            } else if (abaVar4.r || abaVar4.S) {
                                                                ImageReceiver imageReceiver3 = abaVar4.f;
                                                                if (imageReceiver3 != null) {
                                                                    imageReceiver3.h0(rect);
                                                                }
                                                                drawable = null;
                                                            } else if ((abaVar4.e != null || taaVar2.n3.d0 == 13) && !abaVar4.b && (drawable = abaVar4.H) != null) {
                                                                drawable.setAlpha(ex7.d4);
                                                                drawable.setBounds(rect);
                                                            }
                                                            porterDuffColorFilter = taaVar2.n3.o1;
                                                            if (porterDuffColorFilter != null) {
                                                                Drawable drawable4 = abaVar4.H;
                                                                if (drawable4 instanceof cn) {
                                                                    drawable4.setColorFilter(porterDuffColorFilter);
                                                                }
                                                            }
                                                            float f25 = saaVar.c;
                                                            abaVar4.Q = f25;
                                                            abaVar4.R = i18;
                                                            if (scaleX == 1.0f || f25 < 1.0f) {
                                                                canvas.save();
                                                                f3 = abaVar4.U;
                                                                if (f3 > 1.0f && (i4 = taaVar2.n3.d0) != 3 && i4 != 4 && i4 != 6) {
                                                                    float V1 = nm.V1(1.0f, 0.85f, f3);
                                                                    canvas.scale(V1, V1, rect.centerX(), rect.centerY());
                                                                }
                                                                i3 = taaVar2.n3.d0;
                                                                if (i3 != 6 || i3 == 13 || i3 == 14) {
                                                                    canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                                                } else {
                                                                    abaVar4.getHeight();
                                                                    float f26 = saaVar.c;
                                                                    if (f26 < 1.0f) {
                                                                        canvas.scale(1.0f, f26, 0.0f, 0.0f);
                                                                        canvas.skew((1.0f - saaVar.c) * (1.0f - ((i18 * 2.0f) / saaVar.b.size())), 0.0f);
                                                                    }
                                                                }
                                                                saaVar.a(canvas, drawable, abaVar4, f20);
                                                                canvas.restore();
                                                            } else {
                                                                saaVar.a(canvas, drawable, abaVar4, f20);
                                                            }
                                                        }
                                                    }
                                                    f20 *= abaVar4.getAlpha();
                                                    rect = nm.Q;
                                                    rect.set(abaVar4.getPaddingLeft() + ((int) abaVar4.getX()), abaVar4.getPaddingTop(), (abaVar4.getWidth() + ((int) abaVar4.getX())) - abaVar4.getPaddingRight(), abaVar4.getHeight() - abaVar4.getPaddingBottom());
                                                    if (!taaVar2.n3.B1) {
                                                        rect.offset(0, (int) abaVar4.getTranslationY());
                                                    }
                                                    if (abaVar4.a) {
                                                    }
                                                    porterDuffColorFilter = taaVar2.n3.o1;
                                                    if (porterDuffColorFilter != null) {
                                                    }
                                                    float f252 = saaVar.c;
                                                    abaVar4.Q = f252;
                                                    abaVar4.R = i18;
                                                    if (scaleX == 1.0f) {
                                                    }
                                                    canvas.save();
                                                    f3 = abaVar4.U;
                                                    if (f3 > 1.0f) {
                                                        float V12 = nm.V1(1.0f, 0.85f, f3);
                                                        canvas.scale(V12, V12, rect.centerX(), rect.centerY());
                                                    }
                                                    i3 = taaVar2.n3.d0;
                                                    if (i3 != 6) {
                                                    }
                                                    canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                                    saaVar.a(canvas, drawable, abaVar4, f20);
                                                    canvas.restore();
                                                }
                                            }
                                            z2 = false;
                                            if (z2) {
                                            }
                                            f20 *= abaVar4.getAlpha();
                                            rect = nm.Q;
                                            rect.set(abaVar4.getPaddingLeft() + ((int) abaVar4.getX()), abaVar4.getPaddingTop(), (abaVar4.getWidth() + ((int) abaVar4.getX())) - abaVar4.getPaddingRight(), abaVar4.getHeight() - abaVar4.getPaddingBottom());
                                            if (!taaVar2.n3.B1) {
                                            }
                                            if (abaVar4.a) {
                                            }
                                            porterDuffColorFilter = taaVar2.n3.o1;
                                            if (porterDuffColorFilter != null) {
                                            }
                                            float f2522 = saaVar.c;
                                            abaVar4.Q = f2522;
                                            abaVar4.R = i18;
                                            if (scaleX == 1.0f) {
                                            }
                                            canvas.save();
                                            f3 = abaVar4.U;
                                            if (f3 > 1.0f) {
                                            }
                                            i3 = taaVar2.n3.d0;
                                            if (i3 != 6) {
                                            }
                                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                            saaVar.a(canvas, drawable, abaVar4, f20);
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
                                i13 = ex7.d4;
                            }
                        }
                        f = f17;
                        f2 = f18;
                        canvas.restore();
                        i++;
                        f18 = f2;
                        f17 = f;
                        i13 = ex7.d4;
                    }
                    this.k3.b = null;
                    for (i2 = 0; i2 < getChildCount(); i2++) {
                        View childAt2 = getChildAt(i2);
                        if (childAt2 instanceof aba) {
                            aba abaVar5 = (aba) childAt2;
                            zaa zaaVar2 = abaVar5.L;
                            if (zaaVar2 != null && zaaVar2.getVisibility() == 0) {
                                canvas.save();
                                canvas.translate((int) ((abaVar5.getX() + abaVar5.getMeasuredWidth()) - abaVar5.L.getMeasuredWidth()), (int) ((abaVar5.getY() + abaVar5.getMeasuredHeight()) - abaVar5.L.getMeasuredHeight()));
                                Drawable drawable5 = abaVar5.H;
                                ImageReceiver imageReceiver4 = drawable5 instanceof cn ? ((cn) drawable5).k : abaVar5.f;
                                zaa zaaVar3 = abaVar5.L;
                                if (!zaaVar3.h) {
                                    zaaVar3.setImageReceiver(imageReceiver4);
                                }
                                abaVar5.L.draw(canvas);
                                canvas.restore();
                            }
                            if (abaVar5.M != null) {
                                canvas.save();
                                int M3 = nm.M(17.0f);
                                float f27 = M3;
                                canvas.translate((int) ((abaVar5.getX() + abaVar5.getMeasuredWidth()) - f27), (int) ((abaVar5.getY() + abaVar5.getMeasuredHeight()) - f27));
                                abaVar5.M.setBounds(0, 0, M3, M3);
                                abaVar5.M.draw(canvas);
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
                    runnable = gp5.c;
                    if (runnable == null) {
                        runnable.run();
                        gp5.c = null;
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
        int i132 = ex7.d4;
        float f182 = f72;
        i = 0;
        while (i < this.i3.size()) {
        }
        this.k3.b = null;
        while (i2 < getChildCount()) {
        }
        canvas.restoreToCount(saveCount);
        runnable = gp5.c;
        if (runnable == null) {
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        if (gp5.b(this) || this.l3) {
            return;
        }
        this.l3 = true;
        super.invalidate();
    }

    @Override // ch9
    public final void n1() {
        if (gp5.b(this)) {
            return;
        }
        super.n1();
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qba qbaVar = this.n3;
        if (this == qbaVar.l0) {
            qbaVar.Z0.H();
        }
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        qba qbaVar = this.n3;
        if (this == qbaVar.l0) {
            qbaVar.Z0.J();
        }
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (gp5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
