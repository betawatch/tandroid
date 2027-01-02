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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class g0a extends a89 {
    public final SparseArray i3;
    public final ArrayList j3;
    public final f0a k3;
    public boolean l3;
    public final LongSparseArray m3;
    public final /* synthetic */ d1a n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0a(d1a d1aVar, Context context) {
        super(context, null);
        this.n3 = d1aVar;
        this.i3 = new SparseArray();
        this.j3 = new ArrayList();
        this.k3 = new f0a(this);
        this.m3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(pm.M(4.0f));
        fwe.l(this, 20, eve.c6, this.r2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (((en) r1).c() != false) goto L10;
     */
    @Override // a89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean O0(View view, float f, float f2) {
        if (view instanceof n0a) {
            n0a n0aVar = (n0a) view;
            if (!n0aVar.a) {
                Drawable drawable = n0aVar.H;
                if (drawable instanceof en) {
                }
            }
            setSelectorDrawableColor(im2.p(this.n3.j1, 30));
            return true;
        }
        fwe.l(this, 20, eve.c6, this.r2);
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
    @Override // a89, android.view.ViewGroup, android.view.View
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
            dt2 dt2Var = this.q2;
            if (dt2Var != null) {
                dt2Var.accept(canvas);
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
            d1a d1aVar = this.n3;
            if (elapsedRealtime - d1aVar.U1 < d1aVar.e()) {
                d1a d1aVar2 = this.n3;
                if (d1aVar2.R1 != null && d1aVar2.S1 >= 0) {
                    z = true;
                    float f7 = 0.0f;
                    float f8 = 1.0f;
                    if (this.m3 != null) {
                        int i11 = 0;
                        boolean z3 = false;
                        while (i11 < getChildCount()) {
                            View childAt = getChildAt(i11);
                            long j2 = j;
                            if (childAt instanceof n0a) {
                                n0a n0aVar = (n0a) childAt;
                                if (n0aVar.isPressed()) {
                                    float f9 = n0aVar.P;
                                    if (f9 != f8 && n0aVar.a0.d0 != i9) {
                                        n0aVar.P = Utilities.i(f9 + 0.16f, f8, f7);
                                        n0aVar.invalidate();
                                    }
                                }
                                int i12 = n0aVar.c;
                                int y = this.n3.B1 ? (int) childAt.getY() : childAt.getTop();
                                ArrayList arrayList2 = (ArrayList) this.i3.get(y);
                                canvas.save();
                                canvas.translate(n0aVar.getX(), n0aVar.getY());
                                if (n0aVar.w != null) {
                                    zxa collectionParticles = this.n3.getCollectionParticles();
                                    collectionParticles.f(i7, i7, n0aVar.getWidth(), n0aVar.getHeight());
                                    if (!z3) {
                                        collectionParticles.d();
                                        z3 = true;
                                    }
                                    canvas.save();
                                    float f10 = i12 % 6 == 2 ? -1.0f : f8;
                                    f6 = f7;
                                    canvas.scale(f10, f10, n0aVar.getWidth() / 2.0f, n0aVar.getHeight() / 2.0f);
                                    canvas.rotate((i12 % 4) * 90, n0aVar.getWidth() / 2.0f, n0aVar.getHeight() / 2.0f);
                                    collectionParticles.a(canvas, n0aVar.w.intValue());
                                    canvas.restore();
                                } else {
                                    f6 = f7;
                                }
                                d1a d1aVar3 = n0aVar.a0;
                                boolean z4 = n0aVar.N;
                                if ((z4 || n0aVar.O || n0aVar.U > f6) && !n0aVar.b) {
                                    if (z4 || n0aVar.O) {
                                        float f11 = n0aVar.T;
                                        if (f11 < f8) {
                                            n0aVar.T = ((1000.0f / pm.r) / 240.0f) + f11;
                                            invalidate();
                                        }
                                    }
                                    if (!n0aVar.N && !n0aVar.O) {
                                        float f12 = n0aVar.T;
                                        if (f12 > f6) {
                                            n0aVar.T = f12 - ((1000.0f / pm.r) / 240.0f);
                                            invalidate();
                                        }
                                    }
                                    n0aVar.U = Utilities.i(n0aVar.N ? q33.h.getInterpolation(n0aVar.T) : f8 - q33.h.getInterpolation(f8 - n0aVar.T), f8, f6);
                                    int M = pm.M(d1aVar3.d0 == 6 ? 1.5f : f8);
                                    int M2 = pm.M(d1aVar3.d0 == 6 ? 6.0f : 4.0f);
                                    RectF rectF = pm.P;
                                    rectF.set(0.0f, 0.0f, n0aVar.getMeasuredWidth(), n0aVar.getMeasuredHeight());
                                    float f13 = M;
                                    rectF.inset(f13, f13);
                                    if (!n0aVar.a) {
                                        Drawable drawable2 = n0aVar.H;
                                        if (!(drawable2 instanceof en) || !((en) drawable2).c()) {
                                            paint = d1aVar3.P;
                                            int alpha2 = paint.getAlpha();
                                            paint.setAlpha((int) (n0aVar.getAlpha() * alpha2 * n0aVar.U));
                                            float f14 = M2;
                                            canvas.drawRoundRect(rectF, f14, f14, paint);
                                            paint.setAlpha(alpha2);
                                        }
                                    }
                                    paint = d1aVar3.Q;
                                    int alpha22 = paint.getAlpha();
                                    paint.setAlpha((int) (n0aVar.getAlpha() * alpha22 * n0aVar.U));
                                    float f142 = M2;
                                    canvas.drawRoundRect(rectF, f142, f142, paint);
                                    paint.setAlpha(alpha22);
                                }
                                canvas.restore();
                                if (n0aVar.getBackground() != null) {
                                    n0aVar.getBackground().setBounds((int) n0aVar.getX(), (int) n0aVar.getY(), n0aVar.getWidth() + ((int) n0aVar.getX()), n0aVar.getHeight() + ((int) n0aVar.getY()));
                                    n0aVar.getBackground().setAlpha((int) (n0aVar.getAlpha() * 255.0f));
                                    n0aVar.getBackground().draw(canvas);
                                    n0aVar.getBackground().setAlpha(jq7.d4);
                                }
                                if (arrayList2 == null) {
                                    arrayList2 = !this.j3.isEmpty() ? (ArrayList) vd4.o(1, this.j3) : new ArrayList();
                                    this.i3.put(y, arrayList2);
                                }
                                arrayList2.add(n0aVar);
                                m0a m0aVar = n0aVar.L;
                                if (m0aVar != null && m0aVar.getVisibility() == 0 && n0aVar.L.getImageReceiver() == null && (imageReceiver2 = n0aVar.n) != null) {
                                    n0aVar.L.setImageReceiver(imageReceiver2);
                                }
                            }
                            boolean z5 = z3;
                            if (z && childAt != null && RecyclerView.U(childAt) == this.n3.S1 - 1) {
                                f4 = 1.0f;
                                float interpolation = q33.g.getInterpolation(s3i.a((SystemClock.elapsedRealtime() - this.n3.U1) / 200.0f, 0.0f, 1.0f));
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
                    int i13 = jq7.d4;
                    float f18 = f7;
                    i = 0;
                    while (i < this.i3.size()) {
                        ArrayList arrayList3 = (ArrayList) this.i3.valueAt(i);
                        n0a n0aVar2 = (n0a) arrayList3.get(0);
                        this.k3.b = arrayList3;
                        canvas.save();
                        canvas.translate(n0aVar2.getLeft(), n0aVar2.getY());
                        this.k3.a = n0aVar2.getLeft();
                        int measuredWidth = getMeasuredWidth() - (n0aVar2.getLeft() << 1);
                        int measuredHeight = n0aVar2.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            f0a f0aVar = this.k3;
                            float alpha3 = getAlpha();
                            ArrayList arrayList4 = f0aVar.b;
                            if (arrayList4 != null) {
                                f0aVar.c = f17;
                                if (!arrayList4.isEmpty()) {
                                    View view = (View) f0aVar.b.get(0);
                                    if (view.getY() > (f0aVar.e.getHeight() - f0aVar.e.getPaddingBottom()) - view.getHeight()) {
                                        f0aVar.c = (s3i.a((-((view.getY() - f0aVar.e.getHeight()) + f0aVar.e.getPaddingBottom())) / view.getHeight(), f18, f17) * 0.75f) + 0.25f;
                                    }
                                }
                                if (ek5.b) {
                                    alpha3 = f17;
                                }
                                long currentTimeMillis = System.currentTimeMillis();
                                g0a g0aVar = f0aVar.e;
                                int i14 = 0;
                                while (i14 < f0aVar.b.size()) {
                                    n0a n0aVar3 = (n0a) f0aVar.b.get(i14);
                                    if (!n0aVar3.b) {
                                        boolean z6 = n0aVar3.a;
                                        d1a d1aVar4 = g0aVar.n3;
                                        if (z6) {
                                            premiumStar = d1aVar4.getPremiumStar();
                                            if (premiumStar != null) {
                                                premiumStar.setAlpha(i13);
                                                n0aVar3.setDrawable(premiumStar);
                                            }
                                        } else {
                                            i5 = i14;
                                            if (d1aVar4.U1 > j3) {
                                                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                                d1a d1aVar5 = g0aVar.n3;
                                                if (elapsedRealtime2 - d1aVar5.U1 < d1aVar5.e()) {
                                                    d1a d1aVar6 = g0aVar.n3;
                                                    if (d1aVar6.S1 >= 0 && d1aVar6.T1 >= 0 && d1aVar6.U1 > j3) {
                                                        int U = RecyclerView.U(n0aVar3);
                                                        d1a d1aVar7 = g0aVar.n3;
                                                        int i15 = d1aVar7.S1;
                                                        int i16 = U - i15;
                                                        int i17 = d1aVar7.T1 - i15;
                                                        if (i16 < 0 || i16 >= i17) {
                                                            alpha = 1.0f;
                                                        } else {
                                                            float f19 = i17;
                                                            alpha = pm.s(s3i.a((SystemClock.elapsedRealtime() - g0aVar.n3.U1) / d1aVar7.d(), 0.0f, 1.0f), i16, f19, f19 / 4.0f) * 1.0f;
                                                        }
                                                        if (!n0aVar3.r || n0aVar3.S) {
                                                            imageReceiver = n0aVar3.f;
                                                            imageReceiver.setAlpha(alpha);
                                                        } else {
                                                            if (n0aVar3.e != null) {
                                                                Drawable drawable3 = n0aVar3.H;
                                                                en enVar = drawable3 instanceof en ? (en) drawable3 : null;
                                                                if (enVar != null && (imageReceiver = enVar.k) != null) {
                                                                    enVar.setAlpha((int) (alpha * 255.0f));
                                                                    n0aVar3.setDrawable(enVar);
                                                                    n0aVar3.H.setColorFilter(g0aVar.n3.o1);
                                                                }
                                                            }
                                                            i14 = i5 + 1;
                                                            i13 = jq7.d4;
                                                        }
                                                        d1a d1aVar8 = g0aVar.n3;
                                                        imageReceiver.Q((d1aVar8.P1 || (d1aVar8.Q1 && n0aVar3.N)) ? false : true);
                                                        if (n0aVar3.N) {
                                                            imageReceiver.o0(0);
                                                        } else {
                                                            imageReceiver.o0(pm.M(4.0f));
                                                        }
                                                        n0aVar3.n = imageReceiver;
                                                        if (imageReceiver.x() != null) {
                                                            n0aVar3.n.x().R(currentTimeMillis);
                                                        }
                                                        if (n0aVar3.n.l() == null) {
                                                            n0aVar3.n.l().D(currentTimeMillis);
                                                        }
                                                        i14 = i5 + 1;
                                                        i13 = jq7.d4;
                                                    }
                                                }
                                            }
                                            alpha = n0aVar3.getAlpha() * 1.0f;
                                            if (n0aVar3.r) {
                                            }
                                            imageReceiver = n0aVar3.f;
                                            imageReceiver.setAlpha(alpha);
                                            d1a d1aVar82 = g0aVar.n3;
                                            imageReceiver.Q((d1aVar82.P1 || (d1aVar82.Q1 && n0aVar3.N)) ? false : true);
                                            if (n0aVar3.N) {
                                            }
                                            n0aVar3.n = imageReceiver;
                                            if (imageReceiver.x() != null) {
                                            }
                                            if (n0aVar3.n.l() == null) {
                                            }
                                            i14 = i5 + 1;
                                            i13 = jq7.d4;
                                        }
                                    }
                                    i5 = i14;
                                    i14 = i5 + 1;
                                    i13 = jq7.d4;
                                }
                                g0a g0aVar2 = f0aVar.e;
                                if (f0aVar.b != null) {
                                    canvas.save();
                                    canvas.translate(-f0aVar.a, 0.0f);
                                    float f20 = alpha3;
                                    for (int i18 = 0; i18 < f0aVar.b.size(); i18++) {
                                        n0a n0aVar4 = (n0a) f0aVar.b.get(i18);
                                        if (!n0aVar4.b) {
                                            float scaleX = n0aVar4.getScaleX();
                                            int i19 = g0aVar2.n3.d0;
                                            if (i19 == 13) {
                                                scaleX *= 0.87f;
                                            }
                                            float f21 = n0aVar4.P;
                                            if (f21 != 0.0f || (n0aVar4.U > 0.0f && i19 != 3 && i19 != 4)) {
                                                scaleX *= ((1.0f - Math.max((i19 == 3 || i19 == 4) ? 1.0f : 0.7f * n0aVar4.U, f21)) * 0.2f) + 0.8f;
                                            }
                                            if (g0aVar2.n3.U1 > j3) {
                                                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                                                d1a d1aVar9 = g0aVar2.n3;
                                                if (elapsedRealtime3 - d1aVar9.U1 < d1aVar9.e()) {
                                                    z2 = true;
                                                    if (z2) {
                                                        d1a d1aVar10 = g0aVar2.n3;
                                                        if (d1aVar10.S1 >= 0 && d1aVar10.T1 >= 0 && d1aVar10.U1 > j3) {
                                                            int U2 = RecyclerView.U(n0aVar4);
                                                            d1a d1aVar11 = g0aVar2.n3;
                                                            int i20 = d1aVar11.S1;
                                                            int i21 = U2 - i20;
                                                            int i22 = d1aVar11.T1 - i20;
                                                            if (i21 >= 0 && i21 < i22) {
                                                                float a = s3i.a((SystemClock.elapsedRealtime() - g0aVar2.n3.U1) / d1aVar11.d(), 0.0f, 1.0f);
                                                                float f22 = i21;
                                                                float f23 = i22;
                                                                float f24 = f23 / 4.0f;
                                                                float s = pm.s(a, f22, f23, f24);
                                                                scaleX *= (f0aVar.d.getInterpolation(pm.s(a, f22, f23, f24)) * 0.5f) + 0.5f;
                                                                f20 = s;
                                                            }
                                                            rect = pm.Q;
                                                            rect.set(n0aVar4.getPaddingLeft() + ((int) n0aVar4.getX()), n0aVar4.getPaddingTop(), (n0aVar4.getWidth() + ((int) n0aVar4.getX())) - n0aVar4.getPaddingRight(), n0aVar4.getHeight() - n0aVar4.getPaddingBottom());
                                                            if (!g0aVar2.n3.B1 && !z2) {
                                                                rect.offset(0, (int) n0aVar4.getTranslationY());
                                                            }
                                                            if (n0aVar4.a) {
                                                                drawable = g0aVar2.n3.getPremiumStar();
                                                                int i23 = g0aVar2.n3.d0;
                                                                if (i23 == 5 || i23 == 10 || i23 == 9 || i23 == 7) {
                                                                    rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                                                                }
                                                                drawable.setBounds(rect);
                                                                drawable.setAlpha(jq7.d4);
                                                            } else if (n0aVar4.r || n0aVar4.S) {
                                                                ImageReceiver imageReceiver3 = n0aVar4.f;
                                                                if (imageReceiver3 != null) {
                                                                    imageReceiver3.h0(rect);
                                                                }
                                                                drawable = null;
                                                            } else if ((n0aVar4.e != null || g0aVar2.n3.d0 == 13) && !n0aVar4.b && (drawable = n0aVar4.H) != null) {
                                                                drawable.setAlpha(jq7.d4);
                                                                drawable.setBounds(rect);
                                                            }
                                                            porterDuffColorFilter = g0aVar2.n3.o1;
                                                            if (porterDuffColorFilter != null) {
                                                                Drawable drawable4 = n0aVar4.H;
                                                                if (drawable4 instanceof en) {
                                                                    drawable4.setColorFilter(porterDuffColorFilter);
                                                                }
                                                            }
                                                            float f25 = f0aVar.c;
                                                            n0aVar4.Q = f25;
                                                            n0aVar4.R = i18;
                                                            if (scaleX == 1.0f || f25 < 1.0f) {
                                                                canvas.save();
                                                                f3 = n0aVar4.U;
                                                                if (f3 > 1.0f && (i4 = g0aVar2.n3.d0) != 3 && i4 != 4 && i4 != 6) {
                                                                    float V1 = pm.V1(1.0f, 0.85f, f3);
                                                                    canvas.scale(V1, V1, rect.centerX(), rect.centerY());
                                                                }
                                                                i3 = g0aVar2.n3.d0;
                                                                if (i3 != 6 || i3 == 13 || i3 == 14) {
                                                                    canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                                                } else {
                                                                    n0aVar4.getHeight();
                                                                    float f26 = f0aVar.c;
                                                                    if (f26 < 1.0f) {
                                                                        canvas.scale(1.0f, f26, 0.0f, 0.0f);
                                                                        canvas.skew((1.0f - f0aVar.c) * (1.0f - ((i18 * 2.0f) / f0aVar.b.size())), 0.0f);
                                                                    }
                                                                }
                                                                f0aVar.a(canvas, drawable, n0aVar4, f20);
                                                                canvas.restore();
                                                            } else {
                                                                f0aVar.a(canvas, drawable, n0aVar4, f20);
                                                            }
                                                        }
                                                    }
                                                    f20 *= n0aVar4.getAlpha();
                                                    rect = pm.Q;
                                                    rect.set(n0aVar4.getPaddingLeft() + ((int) n0aVar4.getX()), n0aVar4.getPaddingTop(), (n0aVar4.getWidth() + ((int) n0aVar4.getX())) - n0aVar4.getPaddingRight(), n0aVar4.getHeight() - n0aVar4.getPaddingBottom());
                                                    if (!g0aVar2.n3.B1) {
                                                        rect.offset(0, (int) n0aVar4.getTranslationY());
                                                    }
                                                    if (n0aVar4.a) {
                                                    }
                                                    porterDuffColorFilter = g0aVar2.n3.o1;
                                                    if (porterDuffColorFilter != null) {
                                                    }
                                                    float f252 = f0aVar.c;
                                                    n0aVar4.Q = f252;
                                                    n0aVar4.R = i18;
                                                    if (scaleX == 1.0f) {
                                                    }
                                                    canvas.save();
                                                    f3 = n0aVar4.U;
                                                    if (f3 > 1.0f) {
                                                        float V12 = pm.V1(1.0f, 0.85f, f3);
                                                        canvas.scale(V12, V12, rect.centerX(), rect.centerY());
                                                    }
                                                    i3 = g0aVar2.n3.d0;
                                                    if (i3 != 6) {
                                                    }
                                                    canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                                    f0aVar.a(canvas, drawable, n0aVar4, f20);
                                                    canvas.restore();
                                                }
                                            }
                                            z2 = false;
                                            if (z2) {
                                            }
                                            f20 *= n0aVar4.getAlpha();
                                            rect = pm.Q;
                                            rect.set(n0aVar4.getPaddingLeft() + ((int) n0aVar4.getX()), n0aVar4.getPaddingTop(), (n0aVar4.getWidth() + ((int) n0aVar4.getX())) - n0aVar4.getPaddingRight(), n0aVar4.getHeight() - n0aVar4.getPaddingBottom());
                                            if (!g0aVar2.n3.B1) {
                                            }
                                            if (n0aVar4.a) {
                                            }
                                            porterDuffColorFilter = g0aVar2.n3.o1;
                                            if (porterDuffColorFilter != null) {
                                            }
                                            float f2522 = f0aVar.c;
                                            n0aVar4.Q = f2522;
                                            n0aVar4.R = i18;
                                            if (scaleX == 1.0f) {
                                            }
                                            canvas.save();
                                            f3 = n0aVar4.U;
                                            if (f3 > 1.0f) {
                                            }
                                            i3 = g0aVar2.n3.d0;
                                            if (i3 != 6) {
                                            }
                                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                            f0aVar.a(canvas, drawable, n0aVar4, f20);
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
                                i13 = jq7.d4;
                            }
                        }
                        f = f17;
                        f2 = f18;
                        canvas.restore();
                        i++;
                        f18 = f2;
                        f17 = f;
                        i13 = jq7.d4;
                    }
                    this.k3.b = null;
                    for (i2 = 0; i2 < getChildCount(); i2++) {
                        View childAt2 = getChildAt(i2);
                        if (childAt2 instanceof n0a) {
                            n0a n0aVar5 = (n0a) childAt2;
                            m0a m0aVar2 = n0aVar5.L;
                            if (m0aVar2 != null && m0aVar2.getVisibility() == 0) {
                                canvas.save();
                                canvas.translate((int) ((n0aVar5.getX() + n0aVar5.getMeasuredWidth()) - n0aVar5.L.getMeasuredWidth()), (int) ((n0aVar5.getY() + n0aVar5.getMeasuredHeight()) - n0aVar5.L.getMeasuredHeight()));
                                Drawable drawable5 = n0aVar5.H;
                                ImageReceiver imageReceiver4 = drawable5 instanceof en ? ((en) drawable5).k : n0aVar5.f;
                                m0a m0aVar3 = n0aVar5.L;
                                if (!m0aVar3.h) {
                                    m0aVar3.setImageReceiver(imageReceiver4);
                                }
                                n0aVar5.L.draw(canvas);
                                canvas.restore();
                            }
                            if (n0aVar5.M != null) {
                                canvas.save();
                                int M3 = pm.M(17.0f);
                                float f27 = M3;
                                canvas.translate((int) ((n0aVar5.getX() + n0aVar5.getMeasuredWidth()) - f27), (int) ((n0aVar5.getY() + n0aVar5.getMeasuredHeight()) - f27));
                                n0aVar5.M.setBounds(0, 0, M3, M3);
                                n0aVar5.M.draw(canvas);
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
                    runnable = ek5.c;
                    if (runnable == null) {
                        runnable.run();
                        ek5.c = null;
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
        int i132 = jq7.d4;
        float f182 = f72;
        i = 0;
        while (i < this.i3.size()) {
        }
        this.k3.b = null;
        while (i2 < getChildCount()) {
        }
        canvas.restoreToCount(saveCount);
        runnable = ek5.c;
        if (runnable == null) {
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        if (ek5.b(this) || this.l3) {
            return;
        }
        this.l3 = true;
        super.invalidate();
    }

    @Override // a89
    public final void n1() {
        if (ek5.b(this)) {
            return;
        }
        super.n1();
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        d1a d1aVar = this.n3;
        if (this == d1aVar.l0) {
            d1aVar.Z0.H();
        }
    }

    @Override // a89, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d1a d1aVar = this.n3;
        if (this == d1aVar.l0) {
            d1aVar.Z0.J();
        }
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (ek5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
