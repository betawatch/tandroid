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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public abstract class k5a extends ub9 {
    public final SparseArray f3;
    public final ArrayList g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public boolean k3;
    public final LongSparseArray l3;
    public final /* synthetic */ i6a m3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5a(i6a i6aVar, Context context) {
        super(context, null);
        this.m3 = i6aVar;
        this.f3 = new SparseArray();
        this.g3 = new ArrayList();
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.l3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(gl.M(4.0f));
        cub.l(this, 20, etb.i6, this.o2);
    }

    public static void F1(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            ((j5a) arrayList.get(i)).f();
        }
        arrayList.clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (((vl) r1).c() != false) goto L10;
     */
    @Override // ub9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L0(View view, float f, float f2) {
        if (view instanceof r5a) {
            r5a r5aVar = (r5a) view;
            if (!r5aVar.a) {
                Drawable drawable = r5aVar.F;
                if (drawable instanceof vl) {
                }
            }
            setSelectorDrawableColor(yn2.o(this.m3.g1, 30));
            return true;
        }
        cub.l(this, 20, etb.i6, this.o2);
        return true;
    }

    @Override // ub9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        j5a j5aVar;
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
            i6a i6aVar = this.m3;
            int i2 = i6aVar.a0;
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
            boolean z3 = i6aVar.R1 > 0 && SystemClock.elapsedRealtime() - i6aVar.R1 < i6aVar.e() && i6aVar.O1 != null && i6aVar.P1 >= 0;
            if (this.l3 != null) {
                int i5 = 0;
                boolean z4 = false;
                while (i5 < getChildCount()) {
                    View childAt = getChildAt(i5);
                    if (childAt instanceof r5a) {
                        r5a r5aVar = (r5a) childAt;
                        i6a i6aVar2 = r5aVar.W;
                        int i6 = i6aVar2.a0;
                        if (r5aVar.isPressed()) {
                            float f3 = r5aVar.O;
                            if (f3 != 1.0f && i6 != i3) {
                                r5aVar.O = Utilities.i(f3 + 0.16f, 1.0f, 0.0f);
                                r5aVar.invalidate();
                            }
                        }
                        int i7 = r5aVar.c;
                        int y = i6aVar.y1 ? (int) childAt.getY() : childAt.getTop();
                        ArrayList arrayList5 = (ArrayList) sparseArray.get(y);
                        canvas2.save();
                        canvas2.translate(r5aVar.getX(), r5aVar.getY());
                        if (r5aVar.x != null) {
                            x4b collectionParticles = i6aVar.getCollectionParticles();
                            i = i5;
                            boolean z5 = z4;
                            collectionParticles.f(0, 0, r5aVar.getWidth(), r5aVar.getHeight());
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
                            canvas2.scale(f2, f, r5aVar.getWidth() / 2.0f, r5aVar.getHeight() / 2.0f);
                            canvas2.rotate((i7 % 4) * 90, r5aVar.getWidth() / 2.0f, r5aVar.getHeight() / 2.0f);
                            collectionParticles.a(canvas2, r5aVar.x.intValue());
                            canvas2.restore();
                            z4 = z2;
                        } else {
                            i = i5;
                            view = childAt;
                        }
                        boolean z6 = r5aVar.M;
                        if ((z6 || r5aVar.N || r5aVar.T > 0.0f) && !r5aVar.b) {
                            if (z6 || r5aVar.N) {
                                float f4 = r5aVar.S;
                                if (f4 < 1.0f) {
                                    r5aVar.S = ((1000.0f / gl.r) / 240.0f) + f4;
                                    invalidate();
                                }
                            }
                            if (!r5aVar.M && !r5aVar.N) {
                                float f5 = r5aVar.S;
                                if (f5 > 0.0f) {
                                    r5aVar.S = f5 - ((1000.0f / gl.r) / 240.0f);
                                    invalidate();
                                }
                            }
                            r5aVar.T = Utilities.i(r5aVar.M ? q53.h.getInterpolation(r5aVar.S) : 1.0f - q53.h.getInterpolation(1.0f - r5aVar.S), 1.0f, 0.0f);
                            int M = gl.M(i6 == 6 ? 1.5f : 1.0f);
                            int M2 = gl.M(i6 == 6 ? 6.0f : 4.0f);
                            RectF rectF = gl.P;
                            rectF.set(0.0f, 0.0f, r5aVar.getMeasuredWidth(), r5aVar.getMeasuredHeight());
                            float f6 = M;
                            rectF.inset(f6, f6);
                            if (!r5aVar.a) {
                                Drawable drawable = r5aVar.F;
                                if (!(drawable instanceof vl) || !((vl) drawable).c()) {
                                    paint = i6aVar2.M;
                                    int alpha = paint.getAlpha();
                                    paint.setAlpha((int) (r5aVar.getAlpha() * alpha * r5aVar.T));
                                    float f7 = M2;
                                    canvas2.drawRoundRect(rectF, f7, f7, paint);
                                    paint.setAlpha(alpha);
                                }
                            }
                            paint = i6aVar2.N;
                            int alpha2 = paint.getAlpha();
                            paint.setAlpha((int) (r5aVar.getAlpha() * alpha2 * r5aVar.T));
                            float f72 = M2;
                            canvas2.drawRoundRect(rectF, f72, f72, paint);
                            paint.setAlpha(alpha2);
                        }
                        canvas2.restore();
                        if (r5aVar.getBackground() != null) {
                            r5aVar.getBackground().setBounds((int) r5aVar.getX(), (int) r5aVar.getY(), r5aVar.getWidth() + ((int) r5aVar.getX()), r5aVar.getHeight() + ((int) r5aVar.getY()));
                            r5aVar.getBackground().setAlpha((int) (r5aVar.getAlpha() * 255.0f));
                            r5aVar.getBackground().draw(canvas2);
                            r5aVar.getBackground().setAlpha(or7.d4);
                        }
                        if (arrayList5 == null) {
                            arrayList3 = !arrayList.isEmpty() ? (ArrayList) nf4.m(1, arrayList) : new ArrayList();
                            sparseArray.put(y, arrayList3);
                        } else {
                            arrayList3 = arrayList5;
                        }
                        arrayList3.add(r5aVar);
                        q5a q5aVar = r5aVar.K;
                        if (q5aVar != null && q5aVar.getVisibility() == 0 && r5aVar.K.getImageReceiver() == null && (imageReceiver = r5aVar.r) != null) {
                            r5aVar.K.setImageReceiver(imageReceiver);
                        }
                    } else {
                        i = i5;
                        view = childAt;
                    }
                    boolean z7 = z4;
                    if (z3 && view != null && RecyclerView.S(view) == i6aVar.P1 - 1) {
                        float interpolation = q53.g.getInterpolation(bze.a((SystemClock.elapsedRealtime() - i6aVar.R1) / 200.0f, 0.0f, 1.0f));
                        if (interpolation < 1.0f) {
                            float f8 = 1.0f - interpolation;
                            canvas2.saveLayerAlpha(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), (int) (f8 * 255.0f), 31);
                            canvas2.translate(view.getLeft(), view.getTop() + 0.0f);
                            float f9 = (f8 * 0.5f) + 0.5f;
                            canvas2.scale(f9, f9, view.getWidth() / 2.0f, view.getHeight() / 2.0f);
                            i6aVar.O1.draw(canvas2);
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
                r5a r5aVar2 = (r5a) arrayList8.get(0);
                int S = RecyclerView.S(r5aVar2);
                int i9 = 0;
                while (true) {
                    if (i9 >= arrayList6.size()) {
                        j5aVar = null;
                        break;
                    } else {
                        if (((j5a) arrayList6.get(i9)).N == S) {
                            j5aVar = (j5a) arrayList6.get(i9);
                            arrayList6.remove(i9);
                            break;
                        }
                        i9++;
                    }
                }
                if (j5aVar == null) {
                    if (arrayList2.isEmpty()) {
                        j5aVar = new j5a(this);
                        j5aVar.l(7);
                    } else {
                        j5aVar = (j5a) nf4.m(1, arrayList2);
                    }
                    j5aVar.N = S;
                    j5aVar.e();
                }
                arrayList7.add(j5aVar);
                j5aVar.P = arrayList8;
                canvas2.save();
                canvas2.translate(r5aVar2.getLeft(), r5aVar2.getY());
                j5aVar.O = r5aVar2.getLeft();
                int measuredWidth = getMeasuredWidth() - (r5aVar2.getLeft() << 1);
                int measuredHeight = r5aVar2.getMeasuredHeight();
                if (measuredWidth > 0 && measuredHeight > 0) {
                    Canvas canvas3 = canvas2;
                    j5aVar.a(canvas3, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
                    canvas2 = canvas3;
                }
                canvas2.restore();
                i8++;
            }
            for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                if (arrayList2.size() < 3) {
                    arrayList2.add((j5a) arrayList6.get(i10));
                    ((j5a) arrayList6.get(i10)).P = null;
                    ((j5a) arrayList6.get(i10)).k();
                } else {
                    ((j5a) arrayList6.get(i10)).f();
                }
            }
            arrayList6.clear();
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt2 = getChildAt(i11);
                if (childAt2 instanceof r5a) {
                    r5a r5aVar3 = (r5a) childAt2;
                    q5a q5aVar2 = r5aVar3.K;
                    if (q5aVar2 != null && q5aVar2.getVisibility() == 0) {
                        canvas2.save();
                        canvas2.translate((int) ((r5aVar3.getX() + r5aVar3.getMeasuredWidth()) - r5aVar3.K.getMeasuredWidth()), (int) ((r5aVar3.getY() + r5aVar3.getMeasuredHeight()) - r5aVar3.K.getMeasuredHeight()));
                        Drawable drawable2 = r5aVar3.F;
                        ImageReceiver imageReceiver2 = drawable2 instanceof vl ? ((vl) drawable2).k : r5aVar3.h;
                        q5a q5aVar3 = r5aVar3.K;
                        if (!q5aVar3.h) {
                            q5aVar3.setImageReceiver(imageReceiver2);
                        }
                        r5aVar3.K.draw(canvas2);
                        canvas2.restore();
                    }
                    if (r5aVar3.L != null) {
                        canvas2.save();
                        int M3 = gl.M(17.0f);
                        float f10 = M3;
                        canvas2.translate((int) ((r5aVar3.getX() + r5aVar3.getMeasuredWidth()) - f10), (int) ((r5aVar3.getY() + r5aVar3.getMeasuredHeight()) - f10));
                        r5aVar3.L.setBounds(0, 0, M3, M3);
                        r5aVar3.L.draw(canvas2);
                        canvas2.restore();
                    }
                } else if (childAt2 != null && childAt2 != i6aVar.O1) {
                    canvas2.save();
                    canvas2.translate((int) childAt2.getX(), (int) childAt2.getY());
                    childAt2.draw(canvas2);
                    canvas2.restore();
                }
            }
            canvas2.restoreToCount(saveCount);
            Runnable runnable = rl5.c;
            if (runnable != null) {
                runnable.run();
                rl5.c = null;
            }
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        if (rl5.b(this) || this.k3) {
            return;
        }
        this.k3 = true;
        super.invalidate();
    }

    @Override // ub9
    public final void l1() {
        if (rl5.b(this)) {
            return;
        }
        super.l1();
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        i6a i6aVar = this.m3;
        if (this == i6aVar.i0) {
            i6aVar.W0.I();
        }
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i6a i6aVar = this.m3;
        if (this == i6aVar.i0) {
            i6aVar.W0.K();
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
        if (rl5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
