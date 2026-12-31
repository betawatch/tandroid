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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class s4a extends rb9 {
    public final SparseArray i3;
    public final ArrayList j3;
    public final r4a k3;
    public boolean l3;
    public final LongSparseArray m3;
    public final /* synthetic */ q5a n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4a(q5a q5aVar, Context context) {
        super(context, null);
        this.n3 = q5aVar;
        this.i3 = new SparseArray();
        this.j3 = new ArrayList();
        this.k3 = new r4a(this);
        this.m3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(pm.M(4.0f));
        bwe.l(this, 20, ave.c6, this.r2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (((en) r1).c() != false) goto L10;
     */
    @Override // rb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean O0(View view, float f, float f2) {
        if (view instanceof z4a) {
            z4a z4aVar = (z4a) view;
            if (!z4aVar.a) {
                Drawable drawable = z4aVar.H;
                if (drawable instanceof en) {
                }
            }
            setSelectorDrawableColor(en2.p(this.n3.j1, 30));
            return true;
        }
        bwe.l(this, 20, ave.c6, this.r2);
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
    @Override // rb9, android.view.ViewGroup, android.view.View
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
            au2 au2Var = this.q2;
            if (au2Var != null) {
                au2Var.accept(canvas);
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
            q5a q5aVar = this.n3;
            if (elapsedRealtime - q5aVar.U1 < q5aVar.e()) {
                q5a q5aVar2 = this.n3;
                if (q5aVar2.R1 != null && q5aVar2.S1 >= 0) {
                    z = true;
                    float f7 = 0.0f;
                    float f8 = 1.0f;
                    if (this.m3 != null) {
                        int i11 = 0;
                        boolean z3 = false;
                        while (i11 < getChildCount()) {
                            View childAt = getChildAt(i11);
                            long j2 = j;
                            if (childAt instanceof z4a) {
                                z4a z4aVar = (z4a) childAt;
                                if (z4aVar.isPressed()) {
                                    float f9 = z4aVar.P;
                                    if (f9 != f8 && z4aVar.a0.d0 != i9) {
                                        z4aVar.P = Utilities.i(f9 + 0.16f, f8, f7);
                                        z4aVar.invalidate();
                                    }
                                }
                                int i12 = z4aVar.c;
                                int y = this.n3.B1 ? (int) childAt.getY() : childAt.getTop();
                                ArrayList arrayList2 = (ArrayList) this.i3.get(y);
                                canvas.save();
                                canvas.translate(z4aVar.getX(), z4aVar.getY());
                                if (z4aVar.w != null) {
                                    y2b collectionParticles = this.n3.getCollectionParticles();
                                    collectionParticles.f(i7, i7, z4aVar.getWidth(), z4aVar.getHeight());
                                    if (!z3) {
                                        collectionParticles.d();
                                        z3 = true;
                                    }
                                    canvas.save();
                                    float f10 = i12 % 6 == 2 ? -1.0f : f8;
                                    f6 = f7;
                                    canvas.scale(f10, f10, z4aVar.getWidth() / 2.0f, z4aVar.getHeight() / 2.0f);
                                    canvas.rotate((i12 % 4) * 90, z4aVar.getWidth() / 2.0f, z4aVar.getHeight() / 2.0f);
                                    collectionParticles.a(canvas, z4aVar.w.intValue());
                                    canvas.restore();
                                } else {
                                    f6 = f7;
                                }
                                q5a q5aVar3 = z4aVar.a0;
                                boolean z4 = z4aVar.N;
                                if ((z4 || z4aVar.O || z4aVar.U > f6) && !z4aVar.b) {
                                    if (z4 || z4aVar.O) {
                                        float f11 = z4aVar.T;
                                        if (f11 < f8) {
                                            z4aVar.T = ((1000.0f / pm.r) / 240.0f) + f11;
                                            invalidate();
                                        }
                                    }
                                    if (!z4aVar.N && !z4aVar.O) {
                                        float f12 = z4aVar.T;
                                        if (f12 > f6) {
                                            z4aVar.T = f12 - ((1000.0f / pm.r) / 240.0f);
                                            invalidate();
                                        }
                                    }
                                    z4aVar.U = Utilities.i(z4aVar.N ? t43.h.getInterpolation(z4aVar.T) : f8 - t43.h.getInterpolation(f8 - z4aVar.T), f8, f6);
                                    int M = pm.M(q5aVar3.d0 == 6 ? 1.5f : f8);
                                    int M2 = pm.M(q5aVar3.d0 == 6 ? 6.0f : 4.0f);
                                    RectF rectF = pm.P;
                                    rectF.set(0.0f, 0.0f, z4aVar.getMeasuredWidth(), z4aVar.getMeasuredHeight());
                                    float f13 = M;
                                    rectF.inset(f13, f13);
                                    if (!z4aVar.a) {
                                        Drawable drawable2 = z4aVar.H;
                                        if (!(drawable2 instanceof en) || !((en) drawable2).c()) {
                                            paint = q5aVar3.P;
                                            int alpha2 = paint.getAlpha();
                                            paint.setAlpha((int) (z4aVar.getAlpha() * alpha2 * z4aVar.U));
                                            float f14 = M2;
                                            canvas.drawRoundRect(rectF, f14, f14, paint);
                                            paint.setAlpha(alpha2);
                                        }
                                    }
                                    paint = q5aVar3.Q;
                                    int alpha22 = paint.getAlpha();
                                    paint.setAlpha((int) (z4aVar.getAlpha() * alpha22 * z4aVar.U));
                                    float f142 = M2;
                                    canvas.drawRoundRect(rectF, f142, f142, paint);
                                    paint.setAlpha(alpha22);
                                }
                                canvas.restore();
                                if (z4aVar.getBackground() != null) {
                                    z4aVar.getBackground().setBounds((int) z4aVar.getX(), (int) z4aVar.getY(), z4aVar.getWidth() + ((int) z4aVar.getX()), z4aVar.getHeight() + ((int) z4aVar.getY()));
                                    z4aVar.getBackground().setAlpha((int) (z4aVar.getAlpha() * 255.0f));
                                    z4aVar.getBackground().draw(canvas);
                                    z4aVar.getBackground().setAlpha(ws7.d4);
                                }
                                if (arrayList2 == null) {
                                    arrayList2 = !this.j3.isEmpty() ? (ArrayList) of4.o(1, this.j3) : new ArrayList();
                                    this.i3.put(y, arrayList2);
                                }
                                arrayList2.add(z4aVar);
                                y4a y4aVar = z4aVar.L;
                                if (y4aVar != null && y4aVar.getVisibility() == 0 && z4aVar.L.getImageReceiver() == null && (imageReceiver2 = z4aVar.n) != null) {
                                    z4aVar.L.setImageReceiver(imageReceiver2);
                                }
                            }
                            boolean z5 = z3;
                            if (z && childAt != null && RecyclerView.U(childAt) == this.n3.S1 - 1) {
                                f4 = 1.0f;
                                float interpolation = t43.g.getInterpolation(o3i.a((SystemClock.elapsedRealtime() - this.n3.U1) / 200.0f, 0.0f, 1.0f));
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
                    int i13 = ws7.d4;
                    float f18 = f7;
                    i = 0;
                    while (i < this.i3.size()) {
                        ArrayList arrayList3 = (ArrayList) this.i3.valueAt(i);
                        z4a z4aVar2 = (z4a) arrayList3.get(0);
                        this.k3.b = arrayList3;
                        canvas.save();
                        canvas.translate(z4aVar2.getLeft(), z4aVar2.getY());
                        this.k3.a = z4aVar2.getLeft();
                        int measuredWidth = getMeasuredWidth() - (z4aVar2.getLeft() << 1);
                        int measuredHeight = z4aVar2.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            r4a r4aVar = this.k3;
                            float alpha3 = getAlpha();
                            ArrayList arrayList4 = r4aVar.b;
                            if (arrayList4 != null) {
                                r4aVar.c = f17;
                                if (!arrayList4.isEmpty()) {
                                    View view = (View) r4aVar.b.get(0);
                                    if (view.getY() > (r4aVar.e.getHeight() - r4aVar.e.getPaddingBottom()) - view.getHeight()) {
                                        r4aVar.c = (o3i.a((-((view.getY() - r4aVar.e.getHeight()) + r4aVar.e.getPaddingBottom())) / view.getHeight(), f18, f17) * 0.75f) + 0.25f;
                                    }
                                }
                                if (cm5.b) {
                                    alpha3 = f17;
                                }
                                long currentTimeMillis = System.currentTimeMillis();
                                s4a s4aVar = r4aVar.e;
                                int i14 = 0;
                                while (i14 < r4aVar.b.size()) {
                                    z4a z4aVar3 = (z4a) r4aVar.b.get(i14);
                                    if (!z4aVar3.b) {
                                        boolean z6 = z4aVar3.a;
                                        q5a q5aVar4 = s4aVar.n3;
                                        if (z6) {
                                            premiumStar = q5aVar4.getPremiumStar();
                                            if (premiumStar != null) {
                                                premiumStar.setAlpha(i13);
                                                z4aVar3.setDrawable(premiumStar);
                                            }
                                        } else {
                                            i5 = i14;
                                            if (q5aVar4.U1 > j3) {
                                                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                                q5a q5aVar5 = s4aVar.n3;
                                                if (elapsedRealtime2 - q5aVar5.U1 < q5aVar5.e()) {
                                                    q5a q5aVar6 = s4aVar.n3;
                                                    if (q5aVar6.S1 >= 0 && q5aVar6.T1 >= 0 && q5aVar6.U1 > j3) {
                                                        int U = RecyclerView.U(z4aVar3);
                                                        q5a q5aVar7 = s4aVar.n3;
                                                        int i15 = q5aVar7.S1;
                                                        int i16 = U - i15;
                                                        int i17 = q5aVar7.T1 - i15;
                                                        if (i16 < 0 || i16 >= i17) {
                                                            alpha = 1.0f;
                                                        } else {
                                                            float f19 = i17;
                                                            alpha = pm.s(o3i.a((SystemClock.elapsedRealtime() - s4aVar.n3.U1) / q5aVar7.d(), 0.0f, 1.0f), i16, f19, f19 / 4.0f) * 1.0f;
                                                        }
                                                        if (!z4aVar3.r || z4aVar3.S) {
                                                            imageReceiver = z4aVar3.f;
                                                            imageReceiver.setAlpha(alpha);
                                                        } else {
                                                            if (z4aVar3.e != null) {
                                                                Drawable drawable3 = z4aVar3.H;
                                                                en enVar = drawable3 instanceof en ? (en) drawable3 : null;
                                                                if (enVar != null && (imageReceiver = enVar.k) != null) {
                                                                    enVar.setAlpha((int) (alpha * 255.0f));
                                                                    z4aVar3.setDrawable(enVar);
                                                                    z4aVar3.H.setColorFilter(s4aVar.n3.o1);
                                                                }
                                                            }
                                                            i14 = i5 + 1;
                                                            i13 = ws7.d4;
                                                        }
                                                        q5a q5aVar8 = s4aVar.n3;
                                                        imageReceiver.Q((q5aVar8.P1 || (q5aVar8.Q1 && z4aVar3.N)) ? false : true);
                                                        if (z4aVar3.N) {
                                                            imageReceiver.o0(0);
                                                        } else {
                                                            imageReceiver.o0(pm.M(4.0f));
                                                        }
                                                        z4aVar3.n = imageReceiver;
                                                        if (imageReceiver.x() != null) {
                                                            z4aVar3.n.x().R(currentTimeMillis);
                                                        }
                                                        if (z4aVar3.n.l() == null) {
                                                            z4aVar3.n.l().D(currentTimeMillis);
                                                        }
                                                        i14 = i5 + 1;
                                                        i13 = ws7.d4;
                                                    }
                                                }
                                            }
                                            alpha = z4aVar3.getAlpha() * 1.0f;
                                            if (z4aVar3.r) {
                                            }
                                            imageReceiver = z4aVar3.f;
                                            imageReceiver.setAlpha(alpha);
                                            q5a q5aVar82 = s4aVar.n3;
                                            imageReceiver.Q((q5aVar82.P1 || (q5aVar82.Q1 && z4aVar3.N)) ? false : true);
                                            if (z4aVar3.N) {
                                            }
                                            z4aVar3.n = imageReceiver;
                                            if (imageReceiver.x() != null) {
                                            }
                                            if (z4aVar3.n.l() == null) {
                                            }
                                            i14 = i5 + 1;
                                            i13 = ws7.d4;
                                        }
                                    }
                                    i5 = i14;
                                    i14 = i5 + 1;
                                    i13 = ws7.d4;
                                }
                                s4a s4aVar2 = r4aVar.e;
                                if (r4aVar.b != null) {
                                    canvas.save();
                                    canvas.translate(-r4aVar.a, 0.0f);
                                    float f20 = alpha3;
                                    for (int i18 = 0; i18 < r4aVar.b.size(); i18++) {
                                        z4a z4aVar4 = (z4a) r4aVar.b.get(i18);
                                        if (!z4aVar4.b) {
                                            float scaleX = z4aVar4.getScaleX();
                                            int i19 = s4aVar2.n3.d0;
                                            if (i19 == 13) {
                                                scaleX *= 0.87f;
                                            }
                                            float f21 = z4aVar4.P;
                                            if (f21 != 0.0f || (z4aVar4.U > 0.0f && i19 != 3 && i19 != 4)) {
                                                scaleX *= ((1.0f - Math.max((i19 == 3 || i19 == 4) ? 1.0f : 0.7f * z4aVar4.U, f21)) * 0.2f) + 0.8f;
                                            }
                                            if (s4aVar2.n3.U1 > j3) {
                                                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                                                q5a q5aVar9 = s4aVar2.n3;
                                                if (elapsedRealtime3 - q5aVar9.U1 < q5aVar9.e()) {
                                                    z2 = true;
                                                    if (z2) {
                                                        q5a q5aVar10 = s4aVar2.n3;
                                                        if (q5aVar10.S1 >= 0 && q5aVar10.T1 >= 0 && q5aVar10.U1 > j3) {
                                                            int U2 = RecyclerView.U(z4aVar4);
                                                            q5a q5aVar11 = s4aVar2.n3;
                                                            int i20 = q5aVar11.S1;
                                                            int i21 = U2 - i20;
                                                            int i22 = q5aVar11.T1 - i20;
                                                            if (i21 >= 0 && i21 < i22) {
                                                                float a = o3i.a((SystemClock.elapsedRealtime() - s4aVar2.n3.U1) / q5aVar11.d(), 0.0f, 1.0f);
                                                                float f22 = i21;
                                                                float f23 = i22;
                                                                float f24 = f23 / 4.0f;
                                                                float s = pm.s(a, f22, f23, f24);
                                                                scaleX *= (r4aVar.d.getInterpolation(pm.s(a, f22, f23, f24)) * 0.5f) + 0.5f;
                                                                f20 = s;
                                                            }
                                                            rect = pm.Q;
                                                            rect.set(z4aVar4.getPaddingLeft() + ((int) z4aVar4.getX()), z4aVar4.getPaddingTop(), (z4aVar4.getWidth() + ((int) z4aVar4.getX())) - z4aVar4.getPaddingRight(), z4aVar4.getHeight() - z4aVar4.getPaddingBottom());
                                                            if (!s4aVar2.n3.B1 && !z2) {
                                                                rect.offset(0, (int) z4aVar4.getTranslationY());
                                                            }
                                                            if (z4aVar4.a) {
                                                                drawable = s4aVar2.n3.getPremiumStar();
                                                                int i23 = s4aVar2.n3.d0;
                                                                if (i23 == 5 || i23 == 10 || i23 == 9 || i23 == 7) {
                                                                    rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                                                                }
                                                                drawable.setBounds(rect);
                                                                drawable.setAlpha(ws7.d4);
                                                            } else if (z4aVar4.r || z4aVar4.S) {
                                                                ImageReceiver imageReceiver3 = z4aVar4.f;
                                                                if (imageReceiver3 != null) {
                                                                    imageReceiver3.h0(rect);
                                                                }
                                                                drawable = null;
                                                            } else if ((z4aVar4.e != null || s4aVar2.n3.d0 == 13) && !z4aVar4.b && (drawable = z4aVar4.H) != null) {
                                                                drawable.setAlpha(ws7.d4);
                                                                drawable.setBounds(rect);
                                                            }
                                                            porterDuffColorFilter = s4aVar2.n3.o1;
                                                            if (porterDuffColorFilter != null) {
                                                                Drawable drawable4 = z4aVar4.H;
                                                                if (drawable4 instanceof en) {
                                                                    drawable4.setColorFilter(porterDuffColorFilter);
                                                                }
                                                            }
                                                            float f25 = r4aVar.c;
                                                            z4aVar4.Q = f25;
                                                            z4aVar4.R = i18;
                                                            if (scaleX == 1.0f || f25 < 1.0f) {
                                                                canvas.save();
                                                                f3 = z4aVar4.U;
                                                                if (f3 > 1.0f && (i4 = s4aVar2.n3.d0) != 3 && i4 != 4 && i4 != 6) {
                                                                    float V1 = pm.V1(1.0f, 0.85f, f3);
                                                                    canvas.scale(V1, V1, rect.centerX(), rect.centerY());
                                                                }
                                                                i3 = s4aVar2.n3.d0;
                                                                if (i3 != 6 || i3 == 13 || i3 == 14) {
                                                                    canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                                                } else {
                                                                    z4aVar4.getHeight();
                                                                    float f26 = r4aVar.c;
                                                                    if (f26 < 1.0f) {
                                                                        canvas.scale(1.0f, f26, 0.0f, 0.0f);
                                                                        canvas.skew((1.0f - r4aVar.c) * (1.0f - ((i18 * 2.0f) / r4aVar.b.size())), 0.0f);
                                                                    }
                                                                }
                                                                r4aVar.a(canvas, drawable, z4aVar4, f20);
                                                                canvas.restore();
                                                            } else {
                                                                r4aVar.a(canvas, drawable, z4aVar4, f20);
                                                            }
                                                        }
                                                    }
                                                    f20 *= z4aVar4.getAlpha();
                                                    rect = pm.Q;
                                                    rect.set(z4aVar4.getPaddingLeft() + ((int) z4aVar4.getX()), z4aVar4.getPaddingTop(), (z4aVar4.getWidth() + ((int) z4aVar4.getX())) - z4aVar4.getPaddingRight(), z4aVar4.getHeight() - z4aVar4.getPaddingBottom());
                                                    if (!s4aVar2.n3.B1) {
                                                        rect.offset(0, (int) z4aVar4.getTranslationY());
                                                    }
                                                    if (z4aVar4.a) {
                                                    }
                                                    porterDuffColorFilter = s4aVar2.n3.o1;
                                                    if (porterDuffColorFilter != null) {
                                                    }
                                                    float f252 = r4aVar.c;
                                                    z4aVar4.Q = f252;
                                                    z4aVar4.R = i18;
                                                    if (scaleX == 1.0f) {
                                                    }
                                                    canvas.save();
                                                    f3 = z4aVar4.U;
                                                    if (f3 > 1.0f) {
                                                        float V12 = pm.V1(1.0f, 0.85f, f3);
                                                        canvas.scale(V12, V12, rect.centerX(), rect.centerY());
                                                    }
                                                    i3 = s4aVar2.n3.d0;
                                                    if (i3 != 6) {
                                                    }
                                                    canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                                    r4aVar.a(canvas, drawable, z4aVar4, f20);
                                                    canvas.restore();
                                                }
                                            }
                                            z2 = false;
                                            if (z2) {
                                            }
                                            f20 *= z4aVar4.getAlpha();
                                            rect = pm.Q;
                                            rect.set(z4aVar4.getPaddingLeft() + ((int) z4aVar4.getX()), z4aVar4.getPaddingTop(), (z4aVar4.getWidth() + ((int) z4aVar4.getX())) - z4aVar4.getPaddingRight(), z4aVar4.getHeight() - z4aVar4.getPaddingBottom());
                                            if (!s4aVar2.n3.B1) {
                                            }
                                            if (z4aVar4.a) {
                                            }
                                            porterDuffColorFilter = s4aVar2.n3.o1;
                                            if (porterDuffColorFilter != null) {
                                            }
                                            float f2522 = r4aVar.c;
                                            z4aVar4.Q = f2522;
                                            z4aVar4.R = i18;
                                            if (scaleX == 1.0f) {
                                            }
                                            canvas.save();
                                            f3 = z4aVar4.U;
                                            if (f3 > 1.0f) {
                                            }
                                            i3 = s4aVar2.n3.d0;
                                            if (i3 != 6) {
                                            }
                                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                            r4aVar.a(canvas, drawable, z4aVar4, f20);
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
                                i13 = ws7.d4;
                            }
                        }
                        f = f17;
                        f2 = f18;
                        canvas.restore();
                        i++;
                        f18 = f2;
                        f17 = f;
                        i13 = ws7.d4;
                    }
                    this.k3.b = null;
                    for (i2 = 0; i2 < getChildCount(); i2++) {
                        View childAt2 = getChildAt(i2);
                        if (childAt2 instanceof z4a) {
                            z4a z4aVar5 = (z4a) childAt2;
                            y4a y4aVar2 = z4aVar5.L;
                            if (y4aVar2 != null && y4aVar2.getVisibility() == 0) {
                                canvas.save();
                                canvas.translate((int) ((z4aVar5.getX() + z4aVar5.getMeasuredWidth()) - z4aVar5.L.getMeasuredWidth()), (int) ((z4aVar5.getY() + z4aVar5.getMeasuredHeight()) - z4aVar5.L.getMeasuredHeight()));
                                Drawable drawable5 = z4aVar5.H;
                                ImageReceiver imageReceiver4 = drawable5 instanceof en ? ((en) drawable5).k : z4aVar5.f;
                                y4a y4aVar3 = z4aVar5.L;
                                if (!y4aVar3.h) {
                                    y4aVar3.setImageReceiver(imageReceiver4);
                                }
                                z4aVar5.L.draw(canvas);
                                canvas.restore();
                            }
                            if (z4aVar5.M != null) {
                                canvas.save();
                                int M3 = pm.M(17.0f);
                                float f27 = M3;
                                canvas.translate((int) ((z4aVar5.getX() + z4aVar5.getMeasuredWidth()) - f27), (int) ((z4aVar5.getY() + z4aVar5.getMeasuredHeight()) - f27));
                                z4aVar5.M.setBounds(0, 0, M3, M3);
                                z4aVar5.M.draw(canvas);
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
                    runnable = cm5.c;
                    if (runnable == null) {
                        runnable.run();
                        cm5.c = null;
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
        int i132 = ws7.d4;
        float f182 = f72;
        i = 0;
        while (i < this.i3.size()) {
        }
        this.k3.b = null;
        while (i2 < getChildCount()) {
        }
        canvas.restoreToCount(saveCount);
        runnable = cm5.c;
        if (runnable == null) {
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        if (cm5.b(this) || this.l3) {
            return;
        }
        this.l3 = true;
        super.invalidate();
    }

    @Override // rb9
    public final void n1() {
        if (cm5.b(this)) {
            return;
        }
        super.n1();
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q5a q5aVar = this.n3;
        if (this == q5aVar.l0) {
            q5aVar.Z0.H();
        }
    }

    @Override // rb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q5a q5aVar = this.n3;
        if (this == q5aVar.l0) {
            q5aVar.Z0.J();
        }
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (cm5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
