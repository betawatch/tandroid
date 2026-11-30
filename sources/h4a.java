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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class h4a extends ra9 {
    public final SparseArray f3;
    public final ArrayList g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public boolean k3;
    public final LongSparseArray l3;
    public final /* synthetic */ f5a m3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4a(f5a f5aVar, Context context) {
        super(context, null);
        this.m3 = f5aVar;
        this.f3 = new SparseArray();
        this.g3 = new ArrayList();
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.l3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(hl.M(4.0f));
        vsb.l(this, 20, xrb.i6, this.o2);
    }

    public static void C1(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            ((g4a) arrayList.get(i)).f();
        }
        arrayList.clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (((wl) r1).c() != false) goto L10;
     */
    @Override // ra9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean K0(View view, float f, float f2) {
        if (view instanceof o4a) {
            o4a o4aVar = (o4a) view;
            if (!o4aVar.a) {
                Drawable drawable = o4aVar.F;
                if (drawable instanceof wl) {
                }
            }
            setSelectorDrawableColor(fn2.o(this.m3.g1, 30));
            return true;
        }
        vsb.l(this, 20, xrb.i6, this.o2);
        return true;
    }

    @Override // ra9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        g4a g4aVar;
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
            this.k3 = false;
            int saveCount = canvas2.getSaveCount();
            f5a f5aVar = this.m3;
            int i2 = f5aVar.a0;
            int i3 = 14;
            if (i2 != 6 && i2 != 14 && i2 != 13) {
                Rect rect = this.F1;
                if (!rect.isEmpty()) {
                    this.C1.setBounds(rect);
                    canvas2.save();
                    yt2 yt2Var = this.n2;
                    if (yt2Var != null) {
                        yt2Var.accept(canvas2);
                    }
                    this.C1.draw(canvas2);
                    canvas2.restore();
                }
            }
            int i4 = 0;
            while (true) {
                sparseArray = this.f3;
                int size = sparseArray.size();
                arrayList = this.g3;
                if (i4 >= size) {
                    break;
                }
                ArrayList arrayList4 = (ArrayList) sparseArray.valueAt(i4);
                arrayList4.clear();
                arrayList.add(arrayList4);
                i4++;
            }
            sparseArray.clear();
            boolean z3 = f5aVar.R1 > 0 && SystemClock.elapsedRealtime() - f5aVar.R1 < f5aVar.e() && f5aVar.O1 != null && f5aVar.P1 >= 0;
            if (this.l3 != null) {
                int i5 = 0;
                boolean z4 = false;
                while (i5 < getChildCount()) {
                    View childAt = getChildAt(i5);
                    if (childAt instanceof o4a) {
                        o4a o4aVar = (o4a) childAt;
                        f5a f5aVar2 = o4aVar.W;
                        int i6 = f5aVar2.a0;
                        if (o4aVar.isPressed()) {
                            float f3 = o4aVar.O;
                            if (f3 != 1.0f && i6 != i3) {
                                o4aVar.O = Utilities.i(f3 + 0.16f, 1.0f, 0.0f);
                                o4aVar.invalidate();
                            }
                        }
                        int i7 = o4aVar.c;
                        int y = f5aVar.y1 ? (int) childAt.getY() : childAt.getTop();
                        ArrayList arrayList5 = (ArrayList) sparseArray.get(y);
                        canvas2.save();
                        canvas2.translate(o4aVar.getX(), o4aVar.getY());
                        if (o4aVar.x != null) {
                            s3b collectionParticles = f5aVar.getCollectionParticles();
                            i = i5;
                            boolean z5 = z4;
                            collectionParticles.f(0, 0, o4aVar.getWidth(), o4aVar.getHeight());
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
                            canvas2.scale(f2, f, o4aVar.getWidth() / 2.0f, o4aVar.getHeight() / 2.0f);
                            canvas2.rotate((i7 % 4) * 90, o4aVar.getWidth() / 2.0f, o4aVar.getHeight() / 2.0f);
                            collectionParticles.a(canvas2, o4aVar.x.intValue());
                            canvas2.restore();
                            z4 = z2;
                        } else {
                            i = i5;
                            view = childAt;
                        }
                        boolean z6 = o4aVar.M;
                        if ((z6 || o4aVar.N || o4aVar.T > 0.0f) && !o4aVar.b) {
                            if (z6 || o4aVar.N) {
                                float f4 = o4aVar.S;
                                if (f4 < 1.0f) {
                                    o4aVar.S = ((1000.0f / hl.r) / 240.0f) + f4;
                                    invalidate();
                                }
                            }
                            if (!o4aVar.M && !o4aVar.N) {
                                float f5 = o4aVar.S;
                                if (f5 > 0.0f) {
                                    o4aVar.S = f5 - ((1000.0f / hl.r) / 240.0f);
                                    invalidate();
                                }
                            }
                            o4aVar.T = Utilities.i(o4aVar.M ? v43.h.getInterpolation(o4aVar.S) : 1.0f - v43.h.getInterpolation(1.0f - o4aVar.S), 1.0f, 0.0f);
                            int M = hl.M(i6 == 6 ? 1.5f : 1.0f);
                            int M2 = hl.M(i6 == 6 ? 6.0f : 4.0f);
                            RectF rectF = hl.P;
                            rectF.set(0.0f, 0.0f, o4aVar.getMeasuredWidth(), o4aVar.getMeasuredHeight());
                            float f6 = M;
                            rectF.inset(f6, f6);
                            if (!o4aVar.a) {
                                Drawable drawable = o4aVar.F;
                                if (!(drawable instanceof wl) || !((wl) drawable).c()) {
                                    paint = f5aVar2.M;
                                    int alpha = paint.getAlpha();
                                    paint.setAlpha((int) (o4aVar.getAlpha() * alpha * o4aVar.T));
                                    float f7 = M2;
                                    canvas2.drawRoundRect(rectF, f7, f7, paint);
                                    paint.setAlpha(alpha);
                                }
                            }
                            paint = f5aVar2.N;
                            int alpha2 = paint.getAlpha();
                            paint.setAlpha((int) (o4aVar.getAlpha() * alpha2 * o4aVar.T));
                            float f72 = M2;
                            canvas2.drawRoundRect(rectF, f72, f72, paint);
                            paint.setAlpha(alpha2);
                        }
                        canvas2.restore();
                        if (o4aVar.getBackground() != null) {
                            o4aVar.getBackground().setBounds((int) o4aVar.getX(), (int) o4aVar.getY(), o4aVar.getWidth() + ((int) o4aVar.getX()), o4aVar.getHeight() + ((int) o4aVar.getY()));
                            o4aVar.getBackground().setAlpha((int) (o4aVar.getAlpha() * 255.0f));
                            o4aVar.getBackground().draw(canvas2);
                            o4aVar.getBackground().setAlpha(lq7.d4);
                        }
                        if (arrayList5 == null) {
                            arrayList3 = !arrayList.isEmpty() ? (ArrayList) se4.m(1, arrayList) : new ArrayList();
                            sparseArray.put(y, arrayList3);
                        } else {
                            arrayList3 = arrayList5;
                        }
                        arrayList3.add(o4aVar);
                        n4a n4aVar = o4aVar.K;
                        if (n4aVar != null && n4aVar.getVisibility() == 0 && o4aVar.K.getImageReceiver() == null && (imageReceiver = o4aVar.r) != null) {
                            o4aVar.K.setImageReceiver(imageReceiver);
                        }
                    } else {
                        i = i5;
                        view = childAt;
                    }
                    boolean z7 = z4;
                    if (z3 && view != null && RecyclerView.S(view) == f5aVar.P1 - 1) {
                        float interpolation = v43.g.getInterpolation(xxe.a((SystemClock.elapsedRealtime() - f5aVar.R1) / 200.0f, 0.0f, 1.0f));
                        if (interpolation < 1.0f) {
                            float f8 = 1.0f - interpolation;
                            canvas2.saveLayerAlpha(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), (int) (f8 * 255.0f), 31);
                            canvas2.translate(view.getLeft(), view.getTop() + 0.0f);
                            float f9 = (f8 * 0.5f) + 0.5f;
                            canvas2.scale(f9, f9, view.getWidth() / 2.0f, view.getHeight() / 2.0f);
                            f5aVar.O1.draw(canvas2);
                            canvas2.restore();
                        }
                    }
                    i5 = i + 1;
                    z4 = z7;
                    i3 = 14;
                }
            }
            ArrayList arrayList6 = this.j3;
            arrayList6.clear();
            ArrayList arrayList7 = this.i3;
            arrayList6.addAll(arrayList7);
            arrayList7.clear();
            long currentTimeMillis = System.currentTimeMillis();
            int i8 = 0;
            while (true) {
                int size2 = sparseArray.size();
                arrayList2 = this.h3;
                if (i8 >= size2) {
                    break;
                }
                ArrayList arrayList8 = (ArrayList) sparseArray.valueAt(i8);
                o4a o4aVar2 = (o4a) arrayList8.get(0);
                int S = RecyclerView.S(o4aVar2);
                int i9 = 0;
                while (true) {
                    if (i9 >= arrayList6.size()) {
                        g4aVar = null;
                        break;
                    } else {
                        if (((g4a) arrayList6.get(i9)).N == S) {
                            g4aVar = (g4a) arrayList6.get(i9);
                            arrayList6.remove(i9);
                            break;
                        }
                        i9++;
                    }
                }
                if (g4aVar == null) {
                    if (arrayList2.isEmpty()) {
                        g4aVar = new g4a(this);
                        g4aVar.l(7);
                    } else {
                        g4aVar = (g4a) se4.m(1, arrayList2);
                    }
                    g4aVar.N = S;
                    g4aVar.e();
                }
                arrayList7.add(g4aVar);
                g4aVar.P = arrayList8;
                canvas2.save();
                canvas2.translate(o4aVar2.getLeft(), o4aVar2.getY());
                g4aVar.O = o4aVar2.getLeft();
                int measuredWidth = getMeasuredWidth() - (o4aVar2.getLeft() << 1);
                int measuredHeight = o4aVar2.getMeasuredHeight();
                if (measuredWidth > 0 && measuredHeight > 0) {
                    Canvas canvas3 = canvas2;
                    g4aVar.a(canvas3, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
                    canvas2 = canvas3;
                }
                canvas2.restore();
                i8++;
            }
            for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                if (arrayList2.size() < 3) {
                    arrayList2.add((g4a) arrayList6.get(i10));
                    ((g4a) arrayList6.get(i10)).P = null;
                    ((g4a) arrayList6.get(i10)).k();
                } else {
                    ((g4a) arrayList6.get(i10)).f();
                }
            }
            arrayList6.clear();
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt2 = getChildAt(i11);
                if (childAt2 instanceof o4a) {
                    o4a o4aVar3 = (o4a) childAt2;
                    n4a n4aVar2 = o4aVar3.K;
                    if (n4aVar2 != null && n4aVar2.getVisibility() == 0) {
                        canvas2.save();
                        canvas2.translate((int) ((o4aVar3.getX() + o4aVar3.getMeasuredWidth()) - o4aVar3.K.getMeasuredWidth()), (int) ((o4aVar3.getY() + o4aVar3.getMeasuredHeight()) - o4aVar3.K.getMeasuredHeight()));
                        Drawable drawable2 = o4aVar3.F;
                        ImageReceiver imageReceiver2 = drawable2 instanceof wl ? ((wl) drawable2).k : o4aVar3.h;
                        n4a n4aVar3 = o4aVar3.K;
                        if (!n4aVar3.h) {
                            n4aVar3.setImageReceiver(imageReceiver2);
                        }
                        o4aVar3.K.draw(canvas2);
                        canvas2.restore();
                    }
                    if (o4aVar3.L != null) {
                        canvas2.save();
                        int M3 = hl.M(17.0f);
                        float f10 = M3;
                        canvas2.translate((int) ((o4aVar3.getX() + o4aVar3.getMeasuredWidth()) - f10), (int) ((o4aVar3.getY() + o4aVar3.getMeasuredHeight()) - f10));
                        o4aVar3.L.setBounds(0, 0, M3, M3);
                        o4aVar3.L.draw(canvas2);
                        canvas2.restore();
                    }
                } else if (childAt2 != null && childAt2 != f5aVar.O1) {
                    canvas2.save();
                    canvas2.translate((int) childAt2.getX(), (int) childAt2.getY());
                    childAt2.draw(canvas2);
                    canvas2.restore();
                }
            }
            canvas2.restoreToCount(saveCount);
            Runnable runnable = uk5.c;
            if (runnable != null) {
                runnable.run();
                uk5.c = null;
            }
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        if (uk5.b(this) || this.k3) {
            return;
        }
        this.k3 = true;
        super.invalidate();
    }

    @Override // ra9
    public final void k1() {
        if (uk5.b(this)) {
            return;
        }
        super.k1();
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        f5a f5aVar = this.m3;
        if (this == f5aVar.i0) {
            f5aVar.W0.I();
        }
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f5a f5aVar = this.m3;
        if (this == f5aVar.i0) {
            f5aVar.W0.K();
        }
        C1(this.h3);
        C1(this.i3);
        C1(this.j3);
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (uk5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
