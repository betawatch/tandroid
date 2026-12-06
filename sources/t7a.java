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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class t7a extends ce9 {
    public final SparseArray g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public final ArrayList k3;
    public boolean l3;
    public final LongSparseArray m3;
    public final /* synthetic */ r8a n3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7a(r8a r8aVar, Context context) {
        super(context, null);
        this.n3 = r8aVar;
        this.g3 = new SparseArray();
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.k3 = new ArrayList();
        this.m3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(ul.M(4.0f));
        qwb.l(this, 20, svb.i6, this.o2);
    }

    public static void G1(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            ((s7a) arrayList.get(i)).f();
        }
        arrayList.clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (((jm) r1).c() != false) goto L10;
     */
    @Override // ce9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean M0(View view, float f, float f2) {
        if (view instanceof a8a) {
            a8a a8aVar = (a8a) view;
            if (!a8aVar.a) {
                Drawable drawable = a8aVar.F;
                if (drawable instanceof jm) {
                }
            }
            setSelectorDrawableColor(qo2.o(this.n3.g1, 30));
            return true;
        }
        qwb.l(this, 20, svb.i6, this.o2);
        return true;
    }

    @Override // ce9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        s7a s7aVar;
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
            r8a r8aVar = this.n3;
            int i2 = r8aVar.a0;
            int i3 = 14;
            if (i2 != 6 && i2 != 14 && i2 != 13) {
                Rect rect = this.F1;
                if (!rect.isEmpty()) {
                    this.C1.setBounds(rect);
                    canvas2.save();
                    pv2 pv2Var = this.n2;
                    if (pv2Var != null) {
                        pv2Var.accept(canvas2);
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
            boolean z3 = r8aVar.R1 > 0 && SystemClock.elapsedRealtime() - r8aVar.R1 < r8aVar.e() && r8aVar.O1 != null && r8aVar.P1 >= 0;
            if (this.m3 != null) {
                int i5 = 0;
                boolean z4 = false;
                while (i5 < getChildCount()) {
                    View childAt = getChildAt(i5);
                    if (childAt instanceof a8a) {
                        a8a a8aVar = (a8a) childAt;
                        r8a r8aVar2 = a8aVar.W;
                        int i6 = r8aVar2.a0;
                        if (a8aVar.isPressed()) {
                            float f3 = a8aVar.O;
                            if (f3 != 1.0f && i6 != i3) {
                                a8aVar.O = Utilities.i(f3 + 0.16f, 1.0f, 0.0f);
                                a8aVar.invalidate();
                            }
                        }
                        int i7 = a8aVar.c;
                        int y = r8aVar.y1 ? (int) childAt.getY() : childAt.getTop();
                        ArrayList arrayList5 = (ArrayList) sparseArray.get(y);
                        canvas2.save();
                        canvas2.translate(a8aVar.getX(), a8aVar.getY());
                        if (a8aVar.x != null) {
                            n7b collectionParticles = r8aVar.getCollectionParticles();
                            i = i5;
                            boolean z5 = z4;
                            collectionParticles.f(0, 0, a8aVar.getWidth(), a8aVar.getHeight());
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
                            canvas2.scale(f2, f, a8aVar.getWidth() / 2.0f, a8aVar.getHeight() / 2.0f);
                            canvas2.rotate((i7 % 4) * 90, a8aVar.getWidth() / 2.0f, a8aVar.getHeight() / 2.0f);
                            collectionParticles.a(canvas2, a8aVar.x.intValue());
                            canvas2.restore();
                            z4 = z2;
                        } else {
                            i = i5;
                            view = childAt;
                        }
                        boolean z6 = a8aVar.M;
                        if ((z6 || a8aVar.N || a8aVar.T > 0.0f) && !a8aVar.b) {
                            if (z6 || a8aVar.N) {
                                float f4 = a8aVar.S;
                                if (f4 < 1.0f) {
                                    a8aVar.S = ((1000.0f / ul.r) / 240.0f) + f4;
                                    invalidate();
                                }
                            }
                            if (!a8aVar.M && !a8aVar.N) {
                                float f5 = a8aVar.S;
                                if (f5 > 0.0f) {
                                    a8aVar.S = f5 - ((1000.0f / ul.r) / 240.0f);
                                    invalidate();
                                }
                            }
                            a8aVar.T = Utilities.i(a8aVar.M ? n63.h.getInterpolation(a8aVar.S) : 1.0f - n63.h.getInterpolation(1.0f - a8aVar.S), 1.0f, 0.0f);
                            int M = ul.M(i6 == 6 ? 1.5f : 1.0f);
                            int M2 = ul.M(i6 == 6 ? 6.0f : 4.0f);
                            RectF rectF = ul.P;
                            rectF.set(0.0f, 0.0f, a8aVar.getMeasuredWidth(), a8aVar.getMeasuredHeight());
                            float f6 = M;
                            rectF.inset(f6, f6);
                            if (!a8aVar.a) {
                                Drawable drawable = a8aVar.F;
                                if (!(drawable instanceof jm) || !((jm) drawable).c()) {
                                    paint = r8aVar2.M;
                                    int alpha = paint.getAlpha();
                                    paint.setAlpha((int) (a8aVar.getAlpha() * alpha * a8aVar.T));
                                    float f7 = M2;
                                    canvas2.drawRoundRect(rectF, f7, f7, paint);
                                    paint.setAlpha(alpha);
                                }
                            }
                            paint = r8aVar2.N;
                            int alpha2 = paint.getAlpha();
                            paint.setAlpha((int) (a8aVar.getAlpha() * alpha2 * a8aVar.T));
                            float f72 = M2;
                            canvas2.drawRoundRect(rectF, f72, f72, paint);
                            paint.setAlpha(alpha2);
                        }
                        canvas2.restore();
                        if (a8aVar.getBackground() != null) {
                            a8aVar.getBackground().setBounds((int) a8aVar.getX(), (int) a8aVar.getY(), a8aVar.getWidth() + ((int) a8aVar.getX()), a8aVar.getHeight() + ((int) a8aVar.getY()));
                            a8aVar.getBackground().setAlpha((int) (a8aVar.getAlpha() * 255.0f));
                            a8aVar.getBackground().draw(canvas2);
                            a8aVar.getBackground().setAlpha(yt7.d4);
                        }
                        if (arrayList5 == null) {
                            arrayList3 = !arrayList.isEmpty() ? (ArrayList) xg4.l(1, arrayList) : new ArrayList();
                            sparseArray.put(y, arrayList3);
                        } else {
                            arrayList3 = arrayList5;
                        }
                        arrayList3.add(a8aVar);
                        z7a z7aVar = a8aVar.K;
                        if (z7aVar != null && z7aVar.getVisibility() == 0 && a8aVar.K.getImageReceiver() == null && (imageReceiver = a8aVar.r) != null) {
                            a8aVar.K.setImageReceiver(imageReceiver);
                        }
                    } else {
                        i = i5;
                        view = childAt;
                    }
                    boolean z7 = z4;
                    if (z3 && view != null && RecyclerView.S(view) == r8aVar.P1 - 1) {
                        float interpolation = n63.g.getInterpolation(t1f.a((SystemClock.elapsedRealtime() - r8aVar.R1) / 200.0f, 0.0f, 1.0f));
                        if (interpolation < 1.0f) {
                            float f8 = 1.0f - interpolation;
                            canvas2.saveLayerAlpha(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), (int) (f8 * 255.0f), 31);
                            canvas2.translate(view.getLeft(), view.getTop() + 0.0f);
                            float f9 = (f8 * 0.5f) + 0.5f;
                            canvas2.scale(f9, f9, view.getWidth() / 2.0f, view.getHeight() / 2.0f);
                            r8aVar.O1.draw(canvas2);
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
                a8a a8aVar2 = (a8a) arrayList8.get(0);
                int S = RecyclerView.S(a8aVar2);
                int i9 = 0;
                while (true) {
                    if (i9 >= arrayList6.size()) {
                        s7aVar = null;
                        break;
                    } else {
                        if (((s7a) arrayList6.get(i9)).N == S) {
                            s7aVar = (s7a) arrayList6.get(i9);
                            arrayList6.remove(i9);
                            break;
                        }
                        i9++;
                    }
                }
                if (s7aVar == null) {
                    if (arrayList2.isEmpty()) {
                        s7aVar = new s7a(this);
                        s7aVar.l(7);
                    } else {
                        s7aVar = (s7a) xg4.l(1, arrayList2);
                    }
                    s7aVar.N = S;
                    s7aVar.e();
                }
                arrayList7.add(s7aVar);
                s7aVar.P = arrayList8;
                canvas2.save();
                canvas2.translate(a8aVar2.getLeft(), a8aVar2.getY());
                s7aVar.O = a8aVar2.getLeft();
                int measuredWidth = getMeasuredWidth() - (a8aVar2.getLeft() << 1);
                int measuredHeight = a8aVar2.getMeasuredHeight();
                if (measuredWidth > 0 && measuredHeight > 0) {
                    Canvas canvas3 = canvas2;
                    s7aVar.a(canvas3, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
                    canvas2 = canvas3;
                }
                canvas2.restore();
                i8++;
            }
            for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                if (arrayList2.size() < 3) {
                    arrayList2.add((s7a) arrayList6.get(i10));
                    ((s7a) arrayList6.get(i10)).P = null;
                    ((s7a) arrayList6.get(i10)).k();
                } else {
                    ((s7a) arrayList6.get(i10)).f();
                }
            }
            arrayList6.clear();
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt2 = getChildAt(i11);
                if (childAt2 instanceof a8a) {
                    a8a a8aVar3 = (a8a) childAt2;
                    z7a z7aVar2 = a8aVar3.K;
                    if (z7aVar2 != null && z7aVar2.getVisibility() == 0) {
                        canvas2.save();
                        canvas2.translate((int) ((a8aVar3.getX() + a8aVar3.getMeasuredWidth()) - a8aVar3.K.getMeasuredWidth()), (int) ((a8aVar3.getY() + a8aVar3.getMeasuredHeight()) - a8aVar3.K.getMeasuredHeight()));
                        Drawable drawable2 = a8aVar3.F;
                        ImageReceiver imageReceiver2 = drawable2 instanceof jm ? ((jm) drawable2).k : a8aVar3.h;
                        z7a z7aVar3 = a8aVar3.K;
                        if (!z7aVar3.h) {
                            z7aVar3.setImageReceiver(imageReceiver2);
                        }
                        a8aVar3.K.draw(canvas2);
                        canvas2.restore();
                    }
                    if (a8aVar3.L != null) {
                        canvas2.save();
                        int M3 = ul.M(17.0f);
                        float f10 = M3;
                        canvas2.translate((int) ((a8aVar3.getX() + a8aVar3.getMeasuredWidth()) - f10), (int) ((a8aVar3.getY() + a8aVar3.getMeasuredHeight()) - f10));
                        a8aVar3.L.setBounds(0, 0, M3, M3);
                        a8aVar3.L.draw(canvas2);
                        canvas2.restore();
                    }
                } else if (childAt2 != null && childAt2 != r8aVar.O1) {
                    canvas2.save();
                    canvas2.translate((int) childAt2.getX(), (int) childAt2.getY());
                    childAt2.draw(canvas2);
                    canvas2.restore();
                }
            }
            canvas2.restoreToCount(saveCount);
            Runnable runnable = an5.c;
            if (runnable != null) {
                runnable.run();
                an5.c = null;
            }
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        if (an5.b(this) || this.l3) {
            return;
        }
        this.l3 = true;
        super.invalidate();
    }

    @Override // ce9
    public final void m1() {
        if (an5.b(this)) {
            return;
        }
        super.m1();
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        r8a r8aVar = this.n3;
        if (this == r8aVar.i0) {
            r8aVar.W0.I();
        }
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        r8a r8aVar = this.n3;
        if (this == r8aVar.i0) {
            r8aVar.W0.K();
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
        if (an5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
