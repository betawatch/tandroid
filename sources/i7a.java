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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class i7a extends td9 {
    public final SparseArray f3;
    public final ArrayList g3;
    public final ArrayList h3;
    public final ArrayList i3;
    public final ArrayList j3;
    public boolean k3;
    public final LongSparseArray l3;
    public final /* synthetic */ g8a m3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7a(g8a g8aVar, Context context) {
        super(context, null);
        this.m3 = g8aVar;
        this.f3 = new SparseArray();
        this.g3 = new ArrayList();
        this.h3 = new ArrayList();
        this.i3 = new ArrayList();
        this.j3 = new ArrayList();
        this.l3 = new LongSparseArray();
        setDrawSelectorBehind(true);
        setClipToPadding(false);
        setSelectorRadius(pl.M(4.0f));
        jwb.l(this, 20, lvb.i6, this.o2);
    }

    public static void F1(ArrayList arrayList) {
        for (int i = 0; i < arrayList.size(); i++) {
            ((h7a) arrayList.get(i)).f();
        }
        arrayList.clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (((em) r1).c() != false) goto L10;
     */
    @Override // td9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L0(View view, float f, float f2) {
        if (view instanceof p7a) {
            p7a p7aVar = (p7a) view;
            if (!p7aVar.a) {
                Drawable drawable = p7aVar.F;
                if (drawable instanceof em) {
                }
            }
            setSelectorDrawableColor(mo2.o(this.m3.g1, 30));
            return true;
        }
        jwb.l(this, 20, lvb.i6, this.o2);
        return true;
    }

    @Override // td9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        h7a h7aVar;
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
            g8a g8aVar = this.m3;
            int i2 = g8aVar.a0;
            int i3 = 14;
            if (i2 != 6 && i2 != 14 && i2 != 13) {
                Rect rect = this.F1;
                if (!rect.isEmpty()) {
                    this.C1.setBounds(rect);
                    canvas2.save();
                    lv2 lv2Var = this.n2;
                    if (lv2Var != null) {
                        lv2Var.accept(canvas2);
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
            boolean z3 = g8aVar.R1 > 0 && SystemClock.elapsedRealtime() - g8aVar.R1 < g8aVar.e() && g8aVar.O1 != null && g8aVar.P1 >= 0;
            if (this.l3 != null) {
                int i5 = 0;
                boolean z4 = false;
                while (i5 < getChildCount()) {
                    View childAt = getChildAt(i5);
                    if (childAt instanceof p7a) {
                        p7a p7aVar = (p7a) childAt;
                        g8a g8aVar2 = p7aVar.W;
                        int i6 = g8aVar2.a0;
                        if (p7aVar.isPressed()) {
                            float f3 = p7aVar.O;
                            if (f3 != 1.0f && i6 != i3) {
                                p7aVar.O = Utilities.i(f3 + 0.16f, 1.0f, 0.0f);
                                p7aVar.invalidate();
                            }
                        }
                        int i7 = p7aVar.c;
                        int y = g8aVar.y1 ? (int) childAt.getY() : childAt.getTop();
                        ArrayList arrayList5 = (ArrayList) sparseArray.get(y);
                        canvas2.save();
                        canvas2.translate(p7aVar.getX(), p7aVar.getY());
                        if (p7aVar.x != null) {
                            e7b collectionParticles = g8aVar.getCollectionParticles();
                            i = i5;
                            boolean z5 = z4;
                            collectionParticles.f(0, 0, p7aVar.getWidth(), p7aVar.getHeight());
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
                            canvas2.scale(f2, f, p7aVar.getWidth() / 2.0f, p7aVar.getHeight() / 2.0f);
                            canvas2.rotate((i7 % 4) * 90, p7aVar.getWidth() / 2.0f, p7aVar.getHeight() / 2.0f);
                            collectionParticles.a(canvas2, p7aVar.x.intValue());
                            canvas2.restore();
                            z4 = z2;
                        } else {
                            i = i5;
                            view = childAt;
                        }
                        boolean z6 = p7aVar.M;
                        if ((z6 || p7aVar.N || p7aVar.T > 0.0f) && !p7aVar.b) {
                            if (z6 || p7aVar.N) {
                                float f4 = p7aVar.S;
                                if (f4 < 1.0f) {
                                    p7aVar.S = ((1000.0f / pl.r) / 240.0f) + f4;
                                    invalidate();
                                }
                            }
                            if (!p7aVar.M && !p7aVar.N) {
                                float f5 = p7aVar.S;
                                if (f5 > 0.0f) {
                                    p7aVar.S = f5 - ((1000.0f / pl.r) / 240.0f);
                                    invalidate();
                                }
                            }
                            p7aVar.T = Utilities.i(p7aVar.M ? j63.h.getInterpolation(p7aVar.S) : 1.0f - j63.h.getInterpolation(1.0f - p7aVar.S), 1.0f, 0.0f);
                            int M = pl.M(i6 == 6 ? 1.5f : 1.0f);
                            int M2 = pl.M(i6 == 6 ? 6.0f : 4.0f);
                            RectF rectF = pl.P;
                            rectF.set(0.0f, 0.0f, p7aVar.getMeasuredWidth(), p7aVar.getMeasuredHeight());
                            float f6 = M;
                            rectF.inset(f6, f6);
                            if (!p7aVar.a) {
                                Drawable drawable = p7aVar.F;
                                if (!(drawable instanceof em) || !((em) drawable).c()) {
                                    paint = g8aVar2.M;
                                    int alpha = paint.getAlpha();
                                    paint.setAlpha((int) (p7aVar.getAlpha() * alpha * p7aVar.T));
                                    float f7 = M2;
                                    canvas2.drawRoundRect(rectF, f7, f7, paint);
                                    paint.setAlpha(alpha);
                                }
                            }
                            paint = g8aVar2.N;
                            int alpha2 = paint.getAlpha();
                            paint.setAlpha((int) (p7aVar.getAlpha() * alpha2 * p7aVar.T));
                            float f72 = M2;
                            canvas2.drawRoundRect(rectF, f72, f72, paint);
                            paint.setAlpha(alpha2);
                        }
                        canvas2.restore();
                        if (p7aVar.getBackground() != null) {
                            p7aVar.getBackground().setBounds((int) p7aVar.getX(), (int) p7aVar.getY(), p7aVar.getWidth() + ((int) p7aVar.getX()), p7aVar.getHeight() + ((int) p7aVar.getY()));
                            p7aVar.getBackground().setAlpha((int) (p7aVar.getAlpha() * 255.0f));
                            p7aVar.getBackground().draw(canvas2);
                            p7aVar.getBackground().setAlpha(rt7.d4);
                        }
                        if (arrayList5 == null) {
                            arrayList3 = !arrayList.isEmpty() ? (ArrayList) tg4.m(1, arrayList) : new ArrayList();
                            sparseArray.put(y, arrayList3);
                        } else {
                            arrayList3 = arrayList5;
                        }
                        arrayList3.add(p7aVar);
                        o7a o7aVar = p7aVar.K;
                        if (o7aVar != null && o7aVar.getVisibility() == 0 && p7aVar.K.getImageReceiver() == null && (imageReceiver = p7aVar.r) != null) {
                            p7aVar.K.setImageReceiver(imageReceiver);
                        }
                    } else {
                        i = i5;
                        view = childAt;
                    }
                    boolean z7 = z4;
                    if (z3 && view != null && RecyclerView.S(view) == g8aVar.P1 - 1) {
                        float interpolation = j63.g.getInterpolation(p1f.a((SystemClock.elapsedRealtime() - g8aVar.R1) / 200.0f, 0.0f, 1.0f));
                        if (interpolation < 1.0f) {
                            float f8 = 1.0f - interpolation;
                            canvas2.saveLayerAlpha(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), (int) (f8 * 255.0f), 31);
                            canvas2.translate(view.getLeft(), view.getTop() + 0.0f);
                            float f9 = (f8 * 0.5f) + 0.5f;
                            canvas2.scale(f9, f9, view.getWidth() / 2.0f, view.getHeight() / 2.0f);
                            g8aVar.O1.draw(canvas2);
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
                p7a p7aVar2 = (p7a) arrayList8.get(0);
                int S = RecyclerView.S(p7aVar2);
                int i9 = 0;
                while (true) {
                    if (i9 >= arrayList6.size()) {
                        h7aVar = null;
                        break;
                    } else {
                        if (((h7a) arrayList6.get(i9)).N == S) {
                            h7aVar = (h7a) arrayList6.get(i9);
                            arrayList6.remove(i9);
                            break;
                        }
                        i9++;
                    }
                }
                if (h7aVar == null) {
                    if (arrayList2.isEmpty()) {
                        h7aVar = new h7a(this);
                        h7aVar.l(7);
                    } else {
                        h7aVar = (h7a) tg4.m(1, arrayList2);
                    }
                    h7aVar.N = S;
                    h7aVar.e();
                }
                arrayList7.add(h7aVar);
                h7aVar.P = arrayList8;
                canvas2.save();
                canvas2.translate(p7aVar2.getLeft(), p7aVar2.getY());
                h7aVar.O = p7aVar2.getLeft();
                int measuredWidth = getMeasuredWidth() - (p7aVar2.getLeft() << 1);
                int measuredHeight = p7aVar2.getMeasuredHeight();
                if (measuredWidth > 0 && measuredHeight > 0) {
                    Canvas canvas3 = canvas2;
                    h7aVar.a(canvas3, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
                    canvas2 = canvas3;
                }
                canvas2.restore();
                i8++;
            }
            for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                if (arrayList2.size() < 3) {
                    arrayList2.add((h7a) arrayList6.get(i10));
                    ((h7a) arrayList6.get(i10)).P = null;
                    ((h7a) arrayList6.get(i10)).k();
                } else {
                    ((h7a) arrayList6.get(i10)).f();
                }
            }
            arrayList6.clear();
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt2 = getChildAt(i11);
                if (childAt2 instanceof p7a) {
                    p7a p7aVar3 = (p7a) childAt2;
                    o7a o7aVar2 = p7aVar3.K;
                    if (o7aVar2 != null && o7aVar2.getVisibility() == 0) {
                        canvas2.save();
                        canvas2.translate((int) ((p7aVar3.getX() + p7aVar3.getMeasuredWidth()) - p7aVar3.K.getMeasuredWidth()), (int) ((p7aVar3.getY() + p7aVar3.getMeasuredHeight()) - p7aVar3.K.getMeasuredHeight()));
                        Drawable drawable2 = p7aVar3.F;
                        ImageReceiver imageReceiver2 = drawable2 instanceof em ? ((em) drawable2).k : p7aVar3.h;
                        o7a o7aVar3 = p7aVar3.K;
                        if (!o7aVar3.h) {
                            o7aVar3.setImageReceiver(imageReceiver2);
                        }
                        p7aVar3.K.draw(canvas2);
                        canvas2.restore();
                    }
                    if (p7aVar3.L != null) {
                        canvas2.save();
                        int M3 = pl.M(17.0f);
                        float f10 = M3;
                        canvas2.translate((int) ((p7aVar3.getX() + p7aVar3.getMeasuredWidth()) - f10), (int) ((p7aVar3.getY() + p7aVar3.getMeasuredHeight()) - f10));
                        p7aVar3.L.setBounds(0, 0, M3, M3);
                        p7aVar3.L.draw(canvas2);
                        canvas2.restore();
                    }
                } else if (childAt2 != null && childAt2 != g8aVar.O1) {
                    canvas2.save();
                    canvas2.translate((int) childAt2.getX(), (int) childAt2.getY());
                    childAt2.draw(canvas2);
                    canvas2.restore();
                }
            }
            canvas2.restoreToCount(saveCount);
            Runnable runnable = um5.c;
            if (runnable != null) {
                runnable.run();
                um5.c = null;
            }
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        if (um5.b(this) || this.k3) {
            return;
        }
        this.k3 = true;
        super.invalidate();
    }

    @Override // td9
    public final void l1() {
        if (um5.b(this)) {
            return;
        }
        super.l1();
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        g8a g8aVar = this.m3;
        if (this == g8aVar.i0) {
            g8aVar.W0.I();
        }
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g8a g8aVar = this.m3;
        if (this == g8aVar.i0) {
            g8aVar.W0.K();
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
        if (um5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
