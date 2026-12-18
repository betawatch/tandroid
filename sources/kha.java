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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class kha extends bn9 {
    public final SparseArray j3;
    public final ArrayList k3;
    public final jha l3;
    public boolean m3;
    public final LongSparseArray n3;
    public final /* synthetic */ iia o3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kha(iia iiaVar, Context context) {
        super(context, null);
        this.o3 = iiaVar;
        this.j3 = new SparseArray();
        this.k3 = new ArrayList();
        this.l3 = new jha(this);
        this.n3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(cm.M(4.0f));
        m7c.l(this, 20, j6c.c6, this.r2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (((rm) r1).c() != false) goto L10;
     */
    @Override // bn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean N0(View view, float f, float f2) {
        if (view instanceof rha) {
            rha rhaVar = (rha) view;
            if (!rhaVar.a) {
                Drawable drawable = rhaVar.H;
                if (drawable instanceof rm) {
                }
            }
            setSelectorDrawableColor(lq2.o(this.o3.j1, 30));
            return true;
        }
        m7c.l(this, 20, j6c.c6, this.r2);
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
    @Override // bn9, android.view.ViewGroup, android.view.View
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
        this.m3 = false;
        int saveCount = canvas.getSaveCount();
        int i8 = this.o3.d0;
        int i9 = 14;
        if (i8 != 6 && i8 != 14 && i8 != 13 && !this.I1.isEmpty()) {
            this.F1.setBounds(this.I1);
            canvas.save();
            lx2 lx2Var = this.q2;
            if (lx2Var != null) {
                lx2Var.accept(canvas);
            }
            this.F1.draw(canvas);
            canvas.restore();
        }
        int i10 = 0;
        while (true) {
            int size = this.j3.size();
            sparseArray = this.j3;
            if (i10 >= size) {
                break;
            }
            ArrayList arrayList = (ArrayList) sparseArray.valueAt(i10);
            arrayList.clear();
            this.k3.add(arrayList);
            i10++;
        }
        sparseArray.clear();
        long j = 0;
        if (this.o3.U1 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            iia iiaVar = this.o3;
            if (elapsedRealtime - iiaVar.U1 < iiaVar.e()) {
                iia iiaVar2 = this.o3;
                if (iiaVar2.R1 != null && iiaVar2.S1 >= 0) {
                    z = true;
                    float f7 = 0.0f;
                    float f8 = 1.0f;
                    if (this.n3 != null) {
                        int i11 = 0;
                        boolean z3 = false;
                        while (i11 < getChildCount()) {
                            View childAt = getChildAt(i11);
                            long j2 = j;
                            if (childAt instanceof rha) {
                                rha rhaVar = (rha) childAt;
                                if (rhaVar.isPressed()) {
                                    float f9 = rhaVar.P;
                                    if (f9 != f8 && rhaVar.a0.d0 != i9) {
                                        rhaVar.P = Utilities.i(f9 + 0.16f, f8, f7);
                                        rhaVar.invalidate();
                                    }
                                }
                                int i12 = rhaVar.c;
                                int y = this.o3.B1 ? (int) childAt.getY() : childAt.getTop();
                                ArrayList arrayList2 = (ArrayList) this.j3.get(y);
                                canvas.save();
                                canvas.translate(rhaVar.getX(), rhaVar.getY());
                                if (rhaVar.w != null) {
                                    qhb collectionParticles = this.o3.getCollectionParticles();
                                    collectionParticles.f(i7, i7, rhaVar.getWidth(), rhaVar.getHeight());
                                    if (!z3) {
                                        collectionParticles.d();
                                        z3 = true;
                                    }
                                    canvas.save();
                                    float f10 = i12 % 6 == 2 ? -1.0f : f8;
                                    f6 = f7;
                                    canvas.scale(f10, f10, rhaVar.getWidth() / 2.0f, rhaVar.getHeight() / 2.0f);
                                    canvas.rotate((i12 % 4) * 90, rhaVar.getWidth() / 2.0f, rhaVar.getHeight() / 2.0f);
                                    collectionParticles.a(canvas, rhaVar.w.intValue());
                                    canvas.restore();
                                } else {
                                    f6 = f7;
                                }
                                iia iiaVar3 = rhaVar.a0;
                                boolean z4 = rhaVar.N;
                                if ((z4 || rhaVar.O || rhaVar.U > f6) && !rhaVar.b) {
                                    if (z4 || rhaVar.O) {
                                        float f11 = rhaVar.T;
                                        if (f11 < f8) {
                                            rhaVar.T = ((1000.0f / cm.r) / 240.0f) + f11;
                                            invalidate();
                                        }
                                    }
                                    if (!rhaVar.N && !rhaVar.O) {
                                        float f12 = rhaVar.T;
                                        if (f12 > f6) {
                                            rhaVar.T = f12 - ((1000.0f / cm.r) / 240.0f);
                                            invalidate();
                                        }
                                    }
                                    rhaVar.U = Utilities.i(rhaVar.N ? i83.h.getInterpolation(rhaVar.T) : f8 - i83.h.getInterpolation(f8 - rhaVar.T), f8, f6);
                                    int M = cm.M(iiaVar3.d0 == 6 ? 1.5f : f8);
                                    int M2 = cm.M(iiaVar3.d0 == 6 ? 6.0f : 4.0f);
                                    RectF rectF = cm.P;
                                    rectF.set(0.0f, 0.0f, rhaVar.getMeasuredWidth(), rhaVar.getMeasuredHeight());
                                    float f13 = M;
                                    rectF.inset(f13, f13);
                                    if (!rhaVar.a) {
                                        Drawable drawable2 = rhaVar.H;
                                        if (!(drawable2 instanceof rm) || !((rm) drawable2).c()) {
                                            paint = iiaVar3.P;
                                            int alpha2 = paint.getAlpha();
                                            paint.setAlpha((int) (rhaVar.getAlpha() * alpha2 * rhaVar.U));
                                            float f14 = M2;
                                            canvas.drawRoundRect(rectF, f14, f14, paint);
                                            paint.setAlpha(alpha2);
                                        }
                                    }
                                    paint = iiaVar3.Q;
                                    int alpha22 = paint.getAlpha();
                                    paint.setAlpha((int) (rhaVar.getAlpha() * alpha22 * rhaVar.U));
                                    float f142 = M2;
                                    canvas.drawRoundRect(rectF, f142, f142, paint);
                                    paint.setAlpha(alpha22);
                                }
                                canvas.restore();
                                if (rhaVar.getBackground() != null) {
                                    rhaVar.getBackground().setBounds((int) rhaVar.getX(), (int) rhaVar.getY(), rhaVar.getWidth() + ((int) rhaVar.getX()), rhaVar.getHeight() + ((int) rhaVar.getY()));
                                    rhaVar.getBackground().setAlpha((int) (rhaVar.getAlpha() * 255.0f));
                                    rhaVar.getBackground().draw(canvas);
                                    rhaVar.getBackground().setAlpha(v18.d4);
                                }
                                if (arrayList2 == null) {
                                    arrayList2 = !this.k3.isEmpty() ? (ArrayList) nk4.n(1, this.k3) : new ArrayList();
                                    this.j3.put(y, arrayList2);
                                }
                                arrayList2.add(rhaVar);
                                qha qhaVar = rhaVar.L;
                                if (qhaVar != null && qhaVar.getVisibility() == 0 && rhaVar.L.getImageReceiver() == null && (imageReceiver2 = rhaVar.n) != null) {
                                    rhaVar.L.setImageReceiver(imageReceiver2);
                                }
                            }
                            boolean z5 = z3;
                            if (z && childAt != null && RecyclerView.U(childAt) == this.o3.S1 - 1) {
                                f4 = 1.0f;
                                float interpolation = i83.g.getInterpolation(dff.a((SystemClock.elapsedRealtime() - this.o3.U1) / 200.0f, 0.0f, 1.0f));
                                if (interpolation < 1.0f) {
                                    float f15 = 1.0f - interpolation;
                                    i6 = i11;
                                    f5 = 0.0f;
                                    canvas.saveLayerAlpha(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom(), (int) (f15 * 255.0f), 31);
                                    canvas.translate(childAt.getLeft(), childAt.getTop() + 0.0f);
                                    float f16 = (f15 * 0.5f) + 0.5f;
                                    canvas.scale(f16, f16, childAt.getWidth() / 2.0f, childAt.getHeight() / 2.0f);
                                    this.o3.R1.draw(canvas);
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
                    int i13 = v18.d4;
                    float f18 = f7;
                    i = 0;
                    while (i < this.j3.size()) {
                        ArrayList arrayList3 = (ArrayList) this.j3.valueAt(i);
                        rha rhaVar2 = (rha) arrayList3.get(0);
                        this.l3.b = arrayList3;
                        canvas.save();
                        canvas.translate(rhaVar2.getLeft(), rhaVar2.getY());
                        this.l3.a = rhaVar2.getLeft();
                        int measuredWidth = getMeasuredWidth() - (rhaVar2.getLeft() << 1);
                        int measuredHeight = rhaVar2.getMeasuredHeight();
                        if (measuredWidth > 0 && measuredHeight > 0) {
                            jha jhaVar = this.l3;
                            float alpha3 = getAlpha();
                            ArrayList arrayList4 = jhaVar.b;
                            if (arrayList4 != null) {
                                jhaVar.c = f17;
                                if (!arrayList4.isEmpty()) {
                                    View view = (View) jhaVar.b.get(0);
                                    if (view.getY() > (jhaVar.e.getHeight() - jhaVar.e.getPaddingBottom()) - view.getHeight()) {
                                        jhaVar.c = (dff.a((-((view.getY() - jhaVar.e.getHeight()) + jhaVar.e.getPaddingBottom())) / view.getHeight(), f18, f17) * 0.75f) + 0.25f;
                                    }
                                }
                                if (vt5.b) {
                                    alpha3 = f17;
                                }
                                long currentTimeMillis = System.currentTimeMillis();
                                kha khaVar = jhaVar.e;
                                int i14 = 0;
                                while (i14 < jhaVar.b.size()) {
                                    rha rhaVar3 = (rha) jhaVar.b.get(i14);
                                    if (!rhaVar3.b) {
                                        boolean z6 = rhaVar3.a;
                                        iia iiaVar4 = khaVar.o3;
                                        if (z6) {
                                            premiumStar = iiaVar4.getPremiumStar();
                                            if (premiumStar != null) {
                                                premiumStar.setAlpha(i13);
                                                rhaVar3.setDrawable(premiumStar);
                                            }
                                        } else {
                                            i5 = i14;
                                            if (iiaVar4.U1 > j3) {
                                                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                                iia iiaVar5 = khaVar.o3;
                                                if (elapsedRealtime2 - iiaVar5.U1 < iiaVar5.e()) {
                                                    iia iiaVar6 = khaVar.o3;
                                                    if (iiaVar6.S1 >= 0 && iiaVar6.T1 >= 0 && iiaVar6.U1 > j3) {
                                                        int U = RecyclerView.U(rhaVar3);
                                                        iia iiaVar7 = khaVar.o3;
                                                        int i15 = iiaVar7.S1;
                                                        int i16 = U - i15;
                                                        int i17 = iiaVar7.T1 - i15;
                                                        if (i16 < 0 || i16 >= i17) {
                                                            alpha = 1.0f;
                                                        } else {
                                                            float f19 = i17;
                                                            alpha = cm.s(dff.a((SystemClock.elapsedRealtime() - khaVar.o3.U1) / iiaVar7.d(), 0.0f, 1.0f), i16, f19, f19 / 4.0f) * 1.0f;
                                                        }
                                                        if (!rhaVar3.r || rhaVar3.S) {
                                                            imageReceiver = rhaVar3.f;
                                                            imageReceiver.setAlpha(alpha);
                                                        } else {
                                                            if (rhaVar3.e != null) {
                                                                Drawable drawable3 = rhaVar3.H;
                                                                rm rmVar = drawable3 instanceof rm ? (rm) drawable3 : null;
                                                                if (rmVar != null && (imageReceiver = rmVar.k) != null) {
                                                                    rmVar.setAlpha((int) (alpha * 255.0f));
                                                                    rhaVar3.setDrawable(rmVar);
                                                                    rhaVar3.H.setColorFilter(khaVar.o3.o1);
                                                                }
                                                            }
                                                            i14 = i5 + 1;
                                                            i13 = v18.d4;
                                                        }
                                                        iia iiaVar8 = khaVar.o3;
                                                        imageReceiver.Q((iiaVar8.P1 || (iiaVar8.Q1 && rhaVar3.N)) ? false : true);
                                                        if (rhaVar3.N) {
                                                            imageReceiver.p0(0);
                                                        } else {
                                                            imageReceiver.p0(cm.M(4.0f));
                                                        }
                                                        rhaVar3.n = imageReceiver;
                                                        if (imageReceiver.x() != null) {
                                                            rhaVar3.n.x().R(currentTimeMillis);
                                                        }
                                                        if (rhaVar3.n.l() == null) {
                                                            rhaVar3.n.l().D(currentTimeMillis);
                                                        }
                                                        i14 = i5 + 1;
                                                        i13 = v18.d4;
                                                    }
                                                }
                                            }
                                            alpha = rhaVar3.getAlpha() * 1.0f;
                                            if (rhaVar3.r) {
                                            }
                                            imageReceiver = rhaVar3.f;
                                            imageReceiver.setAlpha(alpha);
                                            iia iiaVar82 = khaVar.o3;
                                            imageReceiver.Q((iiaVar82.P1 || (iiaVar82.Q1 && rhaVar3.N)) ? false : true);
                                            if (rhaVar3.N) {
                                            }
                                            rhaVar3.n = imageReceiver;
                                            if (imageReceiver.x() != null) {
                                            }
                                            if (rhaVar3.n.l() == null) {
                                            }
                                            i14 = i5 + 1;
                                            i13 = v18.d4;
                                        }
                                    }
                                    i5 = i14;
                                    i14 = i5 + 1;
                                    i13 = v18.d4;
                                }
                                kha khaVar2 = jhaVar.e;
                                if (jhaVar.b != null) {
                                    canvas.save();
                                    canvas.translate(-jhaVar.a, 0.0f);
                                    float f20 = alpha3;
                                    for (int i18 = 0; i18 < jhaVar.b.size(); i18++) {
                                        rha rhaVar4 = (rha) jhaVar.b.get(i18);
                                        if (!rhaVar4.b) {
                                            float scaleX = rhaVar4.getScaleX();
                                            int i19 = khaVar2.o3.d0;
                                            if (i19 == 13) {
                                                scaleX *= 0.87f;
                                            }
                                            float f21 = rhaVar4.P;
                                            if (f21 != 0.0f || (rhaVar4.U > 0.0f && i19 != 3 && i19 != 4)) {
                                                scaleX *= ((1.0f - Math.max((i19 == 3 || i19 == 4) ? 1.0f : 0.7f * rhaVar4.U, f21)) * 0.2f) + 0.8f;
                                            }
                                            if (khaVar2.o3.U1 > j3) {
                                                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                                                iia iiaVar9 = khaVar2.o3;
                                                if (elapsedRealtime3 - iiaVar9.U1 < iiaVar9.e()) {
                                                    z2 = true;
                                                    if (z2) {
                                                        iia iiaVar10 = khaVar2.o3;
                                                        if (iiaVar10.S1 >= 0 && iiaVar10.T1 >= 0 && iiaVar10.U1 > j3) {
                                                            int U2 = RecyclerView.U(rhaVar4);
                                                            iia iiaVar11 = khaVar2.o3;
                                                            int i20 = iiaVar11.S1;
                                                            int i21 = U2 - i20;
                                                            int i22 = iiaVar11.T1 - i20;
                                                            if (i21 >= 0 && i21 < i22) {
                                                                float a = dff.a((SystemClock.elapsedRealtime() - khaVar2.o3.U1) / iiaVar11.d(), 0.0f, 1.0f);
                                                                float f22 = i21;
                                                                float f23 = i22;
                                                                float f24 = f23 / 4.0f;
                                                                float s = cm.s(a, f22, f23, f24);
                                                                scaleX *= (jhaVar.d.getInterpolation(cm.s(a, f22, f23, f24)) * 0.5f) + 0.5f;
                                                                f20 = s;
                                                            }
                                                            rect = cm.Q;
                                                            rect.set(rhaVar4.getPaddingLeft() + ((int) rhaVar4.getX()), rhaVar4.getPaddingTop(), (rhaVar4.getWidth() + ((int) rhaVar4.getX())) - rhaVar4.getPaddingRight(), rhaVar4.getHeight() - rhaVar4.getPaddingBottom());
                                                            if (!khaVar2.o3.B1 && !z2) {
                                                                rect.offset(0, (int) rhaVar4.getTranslationY());
                                                            }
                                                            if (rhaVar4.a) {
                                                                drawable = khaVar2.o3.getPremiumStar();
                                                                int i23 = khaVar2.o3.d0;
                                                                if (i23 == 5 || i23 == 10 || i23 == 9 || i23 == 7) {
                                                                    rect.inset((int) ((-rect.width()) * 0.15f), (int) ((-rect.height()) * 0.15f));
                                                                }
                                                                drawable.setBounds(rect);
                                                                drawable.setAlpha(v18.d4);
                                                            } else if (rhaVar4.r || rhaVar4.S) {
                                                                ImageReceiver imageReceiver3 = rhaVar4.f;
                                                                if (imageReceiver3 != null) {
                                                                    imageReceiver3.i0(rect);
                                                                }
                                                                drawable = null;
                                                            } else if ((rhaVar4.e != null || khaVar2.o3.d0 == 13) && !rhaVar4.b && (drawable = rhaVar4.H) != null) {
                                                                drawable.setAlpha(v18.d4);
                                                                drawable.setBounds(rect);
                                                            }
                                                            porterDuffColorFilter = khaVar2.o3.o1;
                                                            if (porterDuffColorFilter != null) {
                                                                Drawable drawable4 = rhaVar4.H;
                                                                if (drawable4 instanceof rm) {
                                                                    drawable4.setColorFilter(porterDuffColorFilter);
                                                                }
                                                            }
                                                            float f25 = jhaVar.c;
                                                            rhaVar4.Q = f25;
                                                            rhaVar4.R = i18;
                                                            if (scaleX == 1.0f || f25 < 1.0f) {
                                                                canvas.save();
                                                                f3 = rhaVar4.U;
                                                                if (f3 > 1.0f && (i4 = khaVar2.o3.d0) != 3 && i4 != 4 && i4 != 6) {
                                                                    float U1 = cm.U1(1.0f, 0.85f, f3);
                                                                    canvas.scale(U1, U1, rect.centerX(), rect.centerY());
                                                                }
                                                                i3 = khaVar2.o3.d0;
                                                                if (i3 != 6 || i3 == 13 || i3 == 14) {
                                                                    canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                                                } else {
                                                                    rhaVar4.getHeight();
                                                                    float f26 = jhaVar.c;
                                                                    if (f26 < 1.0f) {
                                                                        canvas.scale(1.0f, f26, 0.0f, 0.0f);
                                                                        canvas.skew((1.0f - jhaVar.c) * (1.0f - ((i18 * 2.0f) / jhaVar.b.size())), 0.0f);
                                                                    }
                                                                }
                                                                jhaVar.a(canvas, drawable, rhaVar4, f20);
                                                                canvas.restore();
                                                            } else {
                                                                jhaVar.a(canvas, drawable, rhaVar4, f20);
                                                            }
                                                        }
                                                    }
                                                    f20 *= rhaVar4.getAlpha();
                                                    rect = cm.Q;
                                                    rect.set(rhaVar4.getPaddingLeft() + ((int) rhaVar4.getX()), rhaVar4.getPaddingTop(), (rhaVar4.getWidth() + ((int) rhaVar4.getX())) - rhaVar4.getPaddingRight(), rhaVar4.getHeight() - rhaVar4.getPaddingBottom());
                                                    if (!khaVar2.o3.B1) {
                                                        rect.offset(0, (int) rhaVar4.getTranslationY());
                                                    }
                                                    if (rhaVar4.a) {
                                                    }
                                                    porterDuffColorFilter = khaVar2.o3.o1;
                                                    if (porterDuffColorFilter != null) {
                                                    }
                                                    float f252 = jhaVar.c;
                                                    rhaVar4.Q = f252;
                                                    rhaVar4.R = i18;
                                                    if (scaleX == 1.0f) {
                                                    }
                                                    canvas.save();
                                                    f3 = rhaVar4.U;
                                                    if (f3 > 1.0f) {
                                                        float U12 = cm.U1(1.0f, 0.85f, f3);
                                                        canvas.scale(U12, U12, rect.centerX(), rect.centerY());
                                                    }
                                                    i3 = khaVar2.o3.d0;
                                                    if (i3 != 6) {
                                                    }
                                                    canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                                    jhaVar.a(canvas, drawable, rhaVar4, f20);
                                                    canvas.restore();
                                                }
                                            }
                                            z2 = false;
                                            if (z2) {
                                            }
                                            f20 *= rhaVar4.getAlpha();
                                            rect = cm.Q;
                                            rect.set(rhaVar4.getPaddingLeft() + ((int) rhaVar4.getX()), rhaVar4.getPaddingTop(), (rhaVar4.getWidth() + ((int) rhaVar4.getX())) - rhaVar4.getPaddingRight(), rhaVar4.getHeight() - rhaVar4.getPaddingBottom());
                                            if (!khaVar2.o3.B1) {
                                            }
                                            if (rhaVar4.a) {
                                            }
                                            porterDuffColorFilter = khaVar2.o3.o1;
                                            if (porterDuffColorFilter != null) {
                                            }
                                            float f2522 = jhaVar.c;
                                            rhaVar4.Q = f2522;
                                            rhaVar4.R = i18;
                                            if (scaleX == 1.0f) {
                                            }
                                            canvas.save();
                                            f3 = rhaVar4.U;
                                            if (f3 > 1.0f) {
                                            }
                                            i3 = khaVar2.o3.d0;
                                            if (i3 != 6) {
                                            }
                                            canvas.scale(scaleX, scaleX, rect.centerX(), rect.centerY());
                                            jhaVar.a(canvas, drawable, rhaVar4, f20);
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
                                i13 = v18.d4;
                            }
                        }
                        f = f17;
                        f2 = f18;
                        canvas.restore();
                        i++;
                        f18 = f2;
                        f17 = f;
                        i13 = v18.d4;
                    }
                    this.l3.b = null;
                    for (i2 = 0; i2 < getChildCount(); i2++) {
                        View childAt2 = getChildAt(i2);
                        if (childAt2 instanceof rha) {
                            rha rhaVar5 = (rha) childAt2;
                            qha qhaVar2 = rhaVar5.L;
                            if (qhaVar2 != null && qhaVar2.getVisibility() == 0) {
                                canvas.save();
                                canvas.translate((int) ((rhaVar5.getX() + rhaVar5.getMeasuredWidth()) - rhaVar5.L.getMeasuredWidth()), (int) ((rhaVar5.getY() + rhaVar5.getMeasuredHeight()) - rhaVar5.L.getMeasuredHeight()));
                                Drawable drawable5 = rhaVar5.H;
                                ImageReceiver imageReceiver4 = drawable5 instanceof rm ? ((rm) drawable5).k : rhaVar5.f;
                                qha qhaVar3 = rhaVar5.L;
                                if (!qhaVar3.h) {
                                    qhaVar3.setImageReceiver(imageReceiver4);
                                }
                                rhaVar5.L.draw(canvas);
                                canvas.restore();
                            }
                            if (rhaVar5.M != null) {
                                canvas.save();
                                int M3 = cm.M(17.0f);
                                float f27 = M3;
                                canvas.translate((int) ((rhaVar5.getX() + rhaVar5.getMeasuredWidth()) - f27), (int) ((rhaVar5.getY() + rhaVar5.getMeasuredHeight()) - f27));
                                rhaVar5.M.setBounds(0, 0, M3, M3);
                                rhaVar5.M.draw(canvas);
                                canvas.restore();
                            }
                        } else if (childAt2 != null && childAt2 != this.o3.R1) {
                            canvas.save();
                            canvas.translate((int) childAt2.getX(), (int) childAt2.getY());
                            childAt2.draw(canvas);
                            canvas.restore();
                        }
                    }
                    canvas.restoreToCount(saveCount);
                    runnable = vt5.c;
                    if (runnable == null) {
                        runnable.run();
                        vt5.c = null;
                        return;
                    }
                    return;
                }
            }
        }
        z = false;
        float f72 = 0.0f;
        float f82 = 1.0f;
        if (this.n3 != null) {
        }
        float f172 = f82;
        long j32 = j;
        int i132 = v18.d4;
        float f182 = f72;
        i = 0;
        while (i < this.j3.size()) {
        }
        this.l3.b = null;
        while (i2 < getChildCount()) {
        }
        canvas.restoreToCount(saveCount);
        runnable = vt5.c;
        if (runnable == null) {
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        if (vt5.b(this) || this.m3) {
            return;
        }
        this.m3 = true;
        super.invalidate();
    }

    @Override // bn9
    public final void m1() {
        if (vt5.b(this)) {
            return;
        }
        super.m1();
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        iia iiaVar = this.o3;
        if (this == iiaVar.l0) {
            iiaVar.Z0.H();
        }
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        iia iiaVar = this.o3;
        if (this == iiaVar.l0) {
            iiaVar.Z0.J();
        }
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (vt5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
