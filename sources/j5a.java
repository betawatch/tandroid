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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class j5a extends tb9 {
    public final SparseArray f3;
    public final ArrayList g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public boolean k3;
    public final LongSparseArray l3;
    public final /* synthetic */ h6a m3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5a(h6a h6aVar, Context context) {
        super(context, null);
        this.m3 = h6aVar;
        this.f3 = new SparseArray();
        this.g3 = new ArrayList();
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.l3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(gl.M(4.0f));
        aub.l(this, 20, ctb.i6, this.o2);
    }

    public static void F1(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            ((i5a) arrayList.get(i)).f();
        }
        arrayList.clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (((vl) r1).c() != false) goto L10;
     */
    @Override // tb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L0(View view, float f, float f2) {
        if (view instanceof q5a) {
            q5a q5aVar = (q5a) view;
            if (!q5aVar.a) {
                Drawable drawable = q5aVar.F;
                if (drawable instanceof vl) {
                }
            }
            setSelectorDrawableColor(yn2.o(this.m3.g1, 30));
            return true;
        }
        aub.l(this, 20, ctb.i6, this.o2);
        return true;
    }

    @Override // tb9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        i5a i5aVar;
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
            h6a h6aVar = this.m3;
            int i2 = h6aVar.a0;
            int i3 = 14;
            if (i2 != 6 && i2 != 14 && i2 != 13) {
                Rect rect = this.F1;
                if (!rect.isEmpty()) {
                    this.C1.setBounds(rect);
                    canvas2.save();
                    su2 su2Var = this.n2;
                    if (su2Var != null) {
                        su2Var.accept(canvas2);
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
            boolean z3 = h6aVar.R1 > 0 && SystemClock.elapsedRealtime() - h6aVar.R1 < h6aVar.e() && h6aVar.O1 != null && h6aVar.P1 >= 0;
            if (this.l3 != null) {
                int i5 = 0;
                boolean z4 = false;
                while (i5 < getChildCount()) {
                    View childAt = getChildAt(i5);
                    if (childAt instanceof q5a) {
                        q5a q5aVar = (q5a) childAt;
                        h6a h6aVar2 = q5aVar.W;
                        int i6 = h6aVar2.a0;
                        if (q5aVar.isPressed()) {
                            float f3 = q5aVar.O;
                            if (f3 != 1.0f && i6 != i3) {
                                q5aVar.O = Utilities.i(f3 + 0.16f, 1.0f, 0.0f);
                                q5aVar.invalidate();
                            }
                        }
                        int i7 = q5aVar.c;
                        int y = h6aVar.y1 ? (int) childAt.getY() : childAt.getTop();
                        ArrayList arrayList5 = (ArrayList) sparseArray.get(y);
                        canvas2.save();
                        canvas2.translate(q5aVar.getX(), q5aVar.getY());
                        if (q5aVar.x != null) {
                            w4b collectionParticles = h6aVar.getCollectionParticles();
                            i = i5;
                            boolean z5 = z4;
                            collectionParticles.f(0, 0, q5aVar.getWidth(), q5aVar.getHeight());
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
                            canvas2.scale(f2, f, q5aVar.getWidth() / 2.0f, q5aVar.getHeight() / 2.0f);
                            canvas2.rotate((i7 % 4) * 90, q5aVar.getWidth() / 2.0f, q5aVar.getHeight() / 2.0f);
                            collectionParticles.a(canvas2, q5aVar.x.intValue());
                            canvas2.restore();
                            z4 = z2;
                        } else {
                            i = i5;
                            view = childAt;
                        }
                        boolean z6 = q5aVar.M;
                        if ((z6 || q5aVar.N || q5aVar.T > 0.0f) && !q5aVar.b) {
                            if (z6 || q5aVar.N) {
                                float f4 = q5aVar.S;
                                if (f4 < 1.0f) {
                                    q5aVar.S = ((1000.0f / gl.r) / 240.0f) + f4;
                                    invalidate();
                                }
                            }
                            if (!q5aVar.M && !q5aVar.N) {
                                float f5 = q5aVar.S;
                                if (f5 > 0.0f) {
                                    q5aVar.S = f5 - ((1000.0f / gl.r) / 240.0f);
                                    invalidate();
                                }
                            }
                            q5aVar.T = Utilities.i(q5aVar.M ? q53.h.getInterpolation(q5aVar.S) : 1.0f - q53.h.getInterpolation(1.0f - q5aVar.S), 1.0f, 0.0f);
                            int M = gl.M(i6 == 6 ? 1.5f : 1.0f);
                            int M2 = gl.M(i6 == 6 ? 6.0f : 4.0f);
                            RectF rectF = gl.P;
                            rectF.set(0.0f, 0.0f, q5aVar.getMeasuredWidth(), q5aVar.getMeasuredHeight());
                            float f6 = M;
                            rectF.inset(f6, f6);
                            if (!q5aVar.a) {
                                Drawable drawable = q5aVar.F;
                                if (!(drawable instanceof vl) || !((vl) drawable).c()) {
                                    paint = h6aVar2.M;
                                    int alpha = paint.getAlpha();
                                    paint.setAlpha((int) (q5aVar.getAlpha() * alpha * q5aVar.T));
                                    float f7 = M2;
                                    canvas2.drawRoundRect(rectF, f7, f7, paint);
                                    paint.setAlpha(alpha);
                                }
                            }
                            paint = h6aVar2.N;
                            int alpha2 = paint.getAlpha();
                            paint.setAlpha((int) (q5aVar.getAlpha() * alpha2 * q5aVar.T));
                            float f72 = M2;
                            canvas2.drawRoundRect(rectF, f72, f72, paint);
                            paint.setAlpha(alpha2);
                        }
                        canvas2.restore();
                        if (q5aVar.getBackground() != null) {
                            q5aVar.getBackground().setBounds((int) q5aVar.getX(), (int) q5aVar.getY(), q5aVar.getWidth() + ((int) q5aVar.getX()), q5aVar.getHeight() + ((int) q5aVar.getY()));
                            q5aVar.getBackground().setAlpha((int) (q5aVar.getAlpha() * 255.0f));
                            q5aVar.getBackground().draw(canvas2);
                            q5aVar.getBackground().setAlpha(nr7.d4);
                        }
                        if (arrayList5 == null) {
                            arrayList3 = !arrayList.isEmpty() ? (ArrayList) of4.m(1, arrayList) : new ArrayList();
                            sparseArray.put(y, arrayList3);
                        } else {
                            arrayList3 = arrayList5;
                        }
                        arrayList3.add(q5aVar);
                        p5a p5aVar = q5aVar.K;
                        if (p5aVar != null && p5aVar.getVisibility() == 0 && q5aVar.K.getImageReceiver() == null && (imageReceiver = q5aVar.r) != null) {
                            q5aVar.K.setImageReceiver(imageReceiver);
                        }
                    } else {
                        i = i5;
                        view = childAt;
                    }
                    boolean z7 = z4;
                    if (z3 && view != null && RecyclerView.S(view) == h6aVar.P1 - 1) {
                        float interpolation = q53.g.getInterpolation(aze.a((SystemClock.elapsedRealtime() - h6aVar.R1) / 200.0f, 0.0f, 1.0f));
                        if (interpolation < 1.0f) {
                            float f8 = 1.0f - interpolation;
                            canvas2.saveLayerAlpha(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), (int) (f8 * 255.0f), 31);
                            canvas2.translate(view.getLeft(), view.getTop() + 0.0f);
                            float f9 = (f8 * 0.5f) + 0.5f;
                            canvas2.scale(f9, f9, view.getWidth() / 2.0f, view.getHeight() / 2.0f);
                            h6aVar.O1.draw(canvas2);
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
                q5a q5aVar2 = (q5a) arrayList8.get(0);
                int S = RecyclerView.S(q5aVar2);
                int i9 = 0;
                while (true) {
                    if (i9 >= arrayList6.size()) {
                        i5aVar = null;
                        break;
                    } else {
                        if (((i5a) arrayList6.get(i9)).N == S) {
                            i5aVar = (i5a) arrayList6.get(i9);
                            arrayList6.remove(i9);
                            break;
                        }
                        i9++;
                    }
                }
                if (i5aVar == null) {
                    if (arrayList2.isEmpty()) {
                        i5aVar = new i5a(this);
                        i5aVar.l(7);
                    } else {
                        i5aVar = (i5a) of4.m(1, arrayList2);
                    }
                    i5aVar.N = S;
                    i5aVar.e();
                }
                arrayList7.add(i5aVar);
                i5aVar.P = arrayList8;
                canvas2.save();
                canvas2.translate(q5aVar2.getLeft(), q5aVar2.getY());
                i5aVar.O = q5aVar2.getLeft();
                int measuredWidth = getMeasuredWidth() - (q5aVar2.getLeft() << 1);
                int measuredHeight = q5aVar2.getMeasuredHeight();
                if (measuredWidth > 0 && measuredHeight > 0) {
                    Canvas canvas3 = canvas2;
                    i5aVar.a(canvas3, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
                    canvas2 = canvas3;
                }
                canvas2.restore();
                i8++;
            }
            for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                if (arrayList2.size() < 3) {
                    arrayList2.add((i5a) arrayList6.get(i10));
                    ((i5a) arrayList6.get(i10)).P = null;
                    ((i5a) arrayList6.get(i10)).k();
                } else {
                    ((i5a) arrayList6.get(i10)).f();
                }
            }
            arrayList6.clear();
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt2 = getChildAt(i11);
                if (childAt2 instanceof q5a) {
                    q5a q5aVar3 = (q5a) childAt2;
                    p5a p5aVar2 = q5aVar3.K;
                    if (p5aVar2 != null && p5aVar2.getVisibility() == 0) {
                        canvas2.save();
                        canvas2.translate((int) ((q5aVar3.getX() + q5aVar3.getMeasuredWidth()) - q5aVar3.K.getMeasuredWidth()), (int) ((q5aVar3.getY() + q5aVar3.getMeasuredHeight()) - q5aVar3.K.getMeasuredHeight()));
                        Drawable drawable2 = q5aVar3.F;
                        ImageReceiver imageReceiver2 = drawable2 instanceof vl ? ((vl) drawable2).k : q5aVar3.h;
                        p5a p5aVar3 = q5aVar3.K;
                        if (!p5aVar3.h) {
                            p5aVar3.setImageReceiver(imageReceiver2);
                        }
                        q5aVar3.K.draw(canvas2);
                        canvas2.restore();
                    }
                    if (q5aVar3.L != null) {
                        canvas2.save();
                        int M3 = gl.M(17.0f);
                        float f10 = M3;
                        canvas2.translate((int) ((q5aVar3.getX() + q5aVar3.getMeasuredWidth()) - f10), (int) ((q5aVar3.getY() + q5aVar3.getMeasuredHeight()) - f10));
                        q5aVar3.L.setBounds(0, 0, M3, M3);
                        q5aVar3.L.draw(canvas2);
                        canvas2.restore();
                    }
                } else if (childAt2 != null && childAt2 != h6aVar.O1) {
                    canvas2.save();
                    canvas2.translate((int) childAt2.getX(), (int) childAt2.getY());
                    childAt2.draw(canvas2);
                    canvas2.restore();
                }
            }
            canvas2.restoreToCount(saveCount);
            Runnable runnable = sl5.c;
            if (runnable != null) {
                runnable.run();
                sl5.c = null;
            }
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        if (sl5.b(this) || this.k3) {
            return;
        }
        this.k3 = true;
        super.invalidate();
    }

    @Override // tb9
    public final void l1() {
        if (sl5.b(this)) {
            return;
        }
        super.l1();
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        h6a h6aVar = this.m3;
        if (this == h6aVar.i0) {
            h6aVar.W0.I();
        }
    }

    @Override // tb9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h6a h6aVar = this.m3;
        if (this == h6aVar.i0) {
            h6aVar.W0.K();
        }
        F1(this.h3);
        F1(this.i3);
        F1(this.j3);
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        super.setAlpha(f);
        invalidate();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (sl5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
