// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class n9a extends dg9 {
    public final SparseArray g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public boolean l3;
    public final LongSparseArray m3;
    public final /* synthetic */ maa n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n9a(maa maaVar, Context context) {
        super(context, null);
        this.n3 = maaVar;
        this.g3 = new SparseArray();
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.m3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(bm.M(4.0f));
        ezb.l(this, 20, cyb.c6, this.o2);
    }

    public static void G1(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            ((m9a) arrayList.get(i)).f();
        }
        arrayList.clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (((qm) r1).c() != false) goto L10;
     */
    @Override // dg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean N0(View view, float f, float f2) {
        if (view instanceof u9a) {
            u9a u9aVar = (u9a) view;
            if (!u9aVar.a) {
                Drawable drawable = u9aVar.F;
                if (drawable instanceof qm) {
                }
            }
            setSelectorDrawableColor(hp2.o(this.n3.g1, 30));
            return true;
        }
        ezb.l(this, 20, cyb.c6, this.o2);
        return true;
    }

    @Override // dg9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        m9a m9aVar;
        int i;
        View view;
        Paint paint;
        ArrayList arrayList3;
        ImageReceiver imageReceiver;
        boolean z;
        float f;
        boolean z2;
        float f2;
        Canvas canvas2 = canvas;
        if (getVisibility() == 0) {
            this.l3 = false;
            int saveCount = canvas2.getSaveCount();
            maa maaVar = this.n3;
            int i2 = maaVar.a0;
            int i3 = 14;
            if (i2 != 6 && i2 != 14 && i2 != 13) {
                Rect rect = this.F1;
                if (!rect.isEmpty()) {
                    this.C1.setBounds(rect);
                    canvas2.save();
                    fw2 fw2Var = this.n2;
                    if (fw2Var != null) {
                        fw2Var.accept(canvas2);
                    }
                    this.C1.draw(canvas2);
                    canvas2.restore();
                }
            }
            int i4 = 0;
            while (true) {
                sparseArray = this.g3;
                int size = sparseArray.size();
                arrayList = this.h3;
                if (i4 >= size) {
                    break;
                }
                ArrayList arrayList4 = (ArrayList) sparseArray.valueAt(i4);
                arrayList4.clear();
                arrayList.add(arrayList4);
                i4++;
            }
            sparseArray.clear();
            boolean z3 = maaVar.R1 > 0 && SystemClock.elapsedRealtime() - maaVar.R1 < maaVar.e() && maaVar.O1 != null && maaVar.P1 >= 0;
            if (this.m3 != null) {
                int i5 = 0;
                boolean z4 = false;
                while (i5 < getChildCount()) {
                    View childAt = getChildAt(i5);
                    if (childAt instanceof u9a) {
                        u9a u9aVar = (u9a) childAt;
                        maa maaVar2 = u9aVar.W;
                        int i6 = maaVar2.a0;
                        if (u9aVar.isPressed()) {
                            float f3 = u9aVar.O;
                            if (f3 != 1.0f && i6 != i3) {
                                u9aVar.O = Utilities.i(f3 + 0.16f, 1.0f, 0.0f);
                                u9aVar.invalidate();
                            }
                        }
                        int i7 = u9aVar.c;
                        int y = maaVar.y1 ? (int) childAt.getY() : childAt.getTop();
                        ArrayList arrayList5 = (ArrayList) sparseArray.get(y);
                        canvas2.save();
                        canvas2.translate(u9aVar.getX(), u9aVar.getY());
                        if (u9aVar.x != null) {
                            u9b collectionParticles = maaVar.getCollectionParticles();
                            i = i5;
                            boolean z5 = z4;
                            collectionParticles.f(0, 0, u9aVar.getWidth(), u9aVar.getHeight());
                            if (z5) {
                                z = z5;
                            } else {
                                collectionParticles.d();
                                z = true;
                            }
                            canvas2.save();
                            if (i7 % 6 == 2) {
                                f = -1.0f;
                                f2 = -1.0f;
                                z2 = z;
                            } else {
                                f = 1.0f;
                                z2 = z;
                                f2 = 1.0f;
                            }
                            view = childAt;
                            canvas2.scale(f2, f, u9aVar.getWidth() / 2.0f, u9aVar.getHeight() / 2.0f);
                            canvas2.rotate((i7 % 4) * 90, u9aVar.getWidth() / 2.0f, u9aVar.getHeight() / 2.0f);
                            collectionParticles.a(canvas2, u9aVar.x.intValue());
                            canvas2.restore();
                            z4 = z2;
                        } else {
                            i = i5;
                            view = childAt;
                        }
                        boolean z6 = u9aVar.M;
                        if ((z6 || u9aVar.N || u9aVar.T > 0.0f) && !u9aVar.b) {
                            if (z6 || u9aVar.N) {
                                float f4 = u9aVar.S;
                                if (f4 < 1.0f) {
                                    u9aVar.S = ((1000.0f / bm.r) / 240.0f) + f4;
                                    invalidate();
                                }
                            }
                            if (!u9aVar.M && !u9aVar.N) {
                                float f5 = u9aVar.S;
                                if (f5 > 0.0f) {
                                    u9aVar.S = f5 - ((1000.0f / bm.r) / 240.0f);
                                    invalidate();
                                }
                            }
                            u9aVar.T = Utilities.i(u9aVar.M ? f73.h.getInterpolation(u9aVar.S) : 1.0f - f73.h.getInterpolation(1.0f - u9aVar.S), 1.0f, 0.0f);
                            int M = bm.M(i6 == 6 ? 1.5f : 1.0f);
                            int M2 = bm.M(i6 == 6 ? 6.0f : 4.0f);
                            RectF rectF = bm.P;
                            rectF.set(0.0f, 0.0f, u9aVar.getMeasuredWidth(), u9aVar.getMeasuredHeight());
                            float f6 = M;
                            rectF.inset(f6, f6);
                            if (!u9aVar.a) {
                                Drawable drawable = u9aVar.F;
                                if (!(drawable instanceof qm) || !((qm) drawable).c()) {
                                    paint = maaVar2.M;
                                    int alpha = paint.getAlpha();
                                    paint.setAlpha((int) (u9aVar.getAlpha() * alpha * u9aVar.T));
                                    float f7 = M2;
                                    canvas2.drawRoundRect(rectF, f7, f7, paint);
                                    paint.setAlpha(alpha);
                                }
                            }
                            paint = maaVar2.N;
                            int alpha2 = paint.getAlpha();
                            paint.setAlpha((int) (u9aVar.getAlpha() * alpha2 * u9aVar.T));
                            float f72 = M2;
                            canvas2.drawRoundRect(rectF, f72, f72, paint);
                            paint.setAlpha(alpha2);
                        }
                        canvas2.restore();
                        if (u9aVar.getBackground() != null) {
                            u9aVar.getBackground().setBounds((int) u9aVar.getX(), (int) u9aVar.getY(), u9aVar.getWidth() + ((int) u9aVar.getX()), u9aVar.getHeight() + ((int) u9aVar.getY()));
                            u9aVar.getBackground().setAlpha((int) (u9aVar.getAlpha() * 255.0f));
                            u9aVar.getBackground().draw(canvas2);
                            u9aVar.getBackground().setAlpha(rv7.d4);
                        }
                        if (arrayList5 == null) {
                            arrayList3 = !arrayList.isEmpty() ? (ArrayList) io4.l(1, arrayList) : new ArrayList();
                            sparseArray.put(y, arrayList3);
                        } else {
                            arrayList3 = arrayList5;
                        }
                        arrayList3.add(u9aVar);
                        t9a t9aVar = u9aVar.K;
                        if (t9aVar != null && t9aVar.getVisibility() == 0 && u9aVar.K.getImageReceiver() == null && (imageReceiver = u9aVar.r) != null) {
                            u9aVar.K.setImageReceiver(imageReceiver);
                        }
                    } else {
                        i = i5;
                        view = childAt;
                    }
                    boolean z7 = z4;
                    if (z3 && view != null && RecyclerView.T(view) == maaVar.P1 - 1) {
                        float interpolation = f73.g.getInterpolation(m4f.a((SystemClock.elapsedRealtime() - maaVar.R1) / 200.0f, 0.0f, 1.0f));
                        if (interpolation < 1.0f) {
                            float f8 = 1.0f - interpolation;
                            canvas2.saveLayerAlpha(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), (int) (f8 * 255.0f), 31);
                            canvas2.translate(view.getLeft(), view.getTop() + 0.0f);
                            float f9 = (f8 * 0.5f) + 0.5f;
                            canvas2.scale(f9, f9, view.getWidth() / 2.0f, view.getHeight() / 2.0f);
                            maaVar.O1.draw(canvas2);
                            canvas2.restore();
                        }
                    }
                    i5 = i + 1;
                    z4 = z7;
                    i3 = 14;
                }
            }
            ArrayList arrayList6 = this.k3;
            arrayList6.clear();
            ArrayList arrayList7 = this.j3;
            arrayList6.addAll(arrayList7);
            arrayList7.clear();
            long currentTimeMillis = System.currentTimeMillis();
            int i8 = 0;
            while (true) {
                int size2 = sparseArray.size();
                arrayList2 = this.i3;
                if (i8 >= size2) {
                    break;
                }
                ArrayList arrayList8 = (ArrayList) sparseArray.valueAt(i8);
                u9a u9aVar2 = (u9a) arrayList8.get(0);
                int T = RecyclerView.T(u9aVar2);
                int i9 = 0;
                while (true) {
                    if (i9 >= arrayList6.size()) {
                        m9aVar = null;
                        break;
                    } else {
                        if (((m9a) arrayList6.get(i9)).N == T) {
                            m9aVar = (m9a) arrayList6.get(i9);
                            arrayList6.remove(i9);
                            break;
                        }
                        i9++;
                    }
                }
                if (m9aVar == null) {
                    if (arrayList2.isEmpty()) {
                        m9aVar = new m9a(this);
                        m9aVar.l(7);
                    } else {
                        m9aVar = (m9a) io4.l(1, arrayList2);
                    }
                    m9aVar.N = T;
                    m9aVar.e();
                }
                arrayList7.add(m9aVar);
                m9aVar.P = arrayList8;
                canvas2.save();
                canvas2.translate(u9aVar2.getLeft(), u9aVar2.getY());
                m9aVar.O = u9aVar2.getLeft();
                int measuredWidth = getMeasuredWidth() - (u9aVar2.getLeft() << 1);
                int measuredHeight = u9aVar2.getMeasuredHeight();
                if (measuredWidth > 0 && measuredHeight > 0) {
                    Canvas canvas3 = canvas2;
                    m9aVar.a(canvas3, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
                    canvas2 = canvas3;
                }
                canvas2.restore();
                i8++;
            }
            for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                if (arrayList2.size() < 3) {
                    arrayList2.add((m9a) arrayList6.get(i10));
                    ((m9a) arrayList6.get(i10)).P = null;
                    ((m9a) arrayList6.get(i10)).k();
                } else {
                    ((m9a) arrayList6.get(i10)).f();
                }
            }
            arrayList6.clear();
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt2 = getChildAt(i11);
                if (childAt2 instanceof u9a) {
                    u9a u9aVar3 = (u9a) childAt2;
                    t9a t9aVar2 = u9aVar3.K;
                    if (t9aVar2 != null && t9aVar2.getVisibility() == 0) {
                        canvas2.save();
                        canvas2.translate((int) ((u9aVar3.getX() + u9aVar3.getMeasuredWidth()) - u9aVar3.K.getMeasuredWidth()), (int) ((u9aVar3.getY() + u9aVar3.getMeasuredHeight()) - u9aVar3.K.getMeasuredHeight()));
                        Drawable drawable2 = u9aVar3.F;
                        ImageReceiver imageReceiver2 = drawable2 instanceof qm ? ((qm) drawable2).k : u9aVar3.h;
                        t9a t9aVar3 = u9aVar3.K;
                        if (!t9aVar3.h) {
                            t9aVar3.setImageReceiver(imageReceiver2);
                        }
                        u9aVar3.K.draw(canvas2);
                        canvas2.restore();
                    }
                    if (u9aVar3.L != null) {
                        canvas2.save();
                        int M3 = bm.M(17.0f);
                        float f10 = M3;
                        canvas2.translate((int) ((u9aVar3.getX() + u9aVar3.getMeasuredWidth()) - f10), (int) ((u9aVar3.getY() + u9aVar3.getMeasuredHeight()) - f10));
                        u9aVar3.L.setBounds(0, 0, M3, M3);
                        u9aVar3.L.draw(canvas2);
                        canvas2.restore();
                    }
                } else if (childAt2 != null && childAt2 != maaVar.O1) {
                    canvas2.save();
                    canvas2.translate((int) childAt2.getX(), (int) childAt2.getY());
                    childAt2.draw(canvas2);
                    canvas2.restore();
                }
            }
            canvas2.restoreToCount(saveCount);
            Runnable runnable = ap5.c;
            if (runnable != null) {
                runnable.run();
                ap5.c = null;
            }
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        if (ap5.b(this) || this.l3) {
            return;
        }
        this.l3 = true;
        super.invalidate();
    }

    @Override // dg9
    public final void m1() {
        if (ap5.b(this)) {
            return;
        }
        super.m1();
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        maa maaVar = this.n3;
        if (this == maaVar.i0) {
            maaVar.W0.I();
        }
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        maa maaVar = this.n3;
        if (this == maaVar.i0) {
            maaVar.W0.K();
        }
        G1(this.i3);
        G1(this.j3);
        G1(this.k3);
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (ap5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
