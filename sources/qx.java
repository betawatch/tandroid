// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.LongSparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashSet;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qx extends ch9 {
    public final /* synthetic */ byte i3 = 2;
    public final Object j3;
    public final /* synthetic */ KeyEvent.Callback k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx(zm2 zm2Var, Activity activity) {
        super(activity, null);
        this.k3 = zm2Var;
        this.j3 = new cl2((byte) 17);
    }

    public final void I1(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 90 && childAt.getBottom() < getMeasuredHeight()) {
                int measuredHeight = getMeasuredHeight();
                childAt.layout(0, measuredHeight - childAt.getMeasuredHeight(), childAt.getMeasuredWidth(), measuredHeight);
                return;
            }
        }
    }

    @Override // ch9
    public final boolean L0(float f) {
        switch (this.i3) {
            case 4:
                return f >= ((float) (nm.M(58.0f) + ((y4f) this.k3).I));
            default:
                return super.L0(f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ba  */
    @Override // ch9, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        boolean z;
        int i;
        byte b = this.i3;
        KeyEvent.Callback callback = this.k3;
        Object obj = this.j3;
        switch (b) {
            case 0:
                HashSet hashSet = l.g1;
                ((l) obj).k();
                super.dispatchDraw(canvas);
                break;
            case 1:
                zm2 zm2Var = (zm2) callback;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (zm2Var.d * 255.0f), 31);
                canvas.save();
                float paddingLeft = getPaddingLeft();
                float width = getWidth() - getPaddingRight();
                canvas.clipRect(paddingLeft, 0.0f, width, getHeight());
                canvas.translate((1.0f - zm2Var.d) * width, 0.0f);
                super.dispatchDraw(canvas);
                canvas.restore();
                canvas.save();
                RectF rectF = nm.P;
                rectF.set(paddingLeft, 0.0f, nm.M(12.0f) + paddingLeft, getHeight());
                cl2 cl2Var = (cl2) obj;
                cl2Var.l(canvas, rectF, 0, zm2Var.d);
                rectF.set(width - nm.M(12.0f), 0.0f, width, getHeight());
                cl2Var.l(canvas, rectF, 2, zm2Var.d);
                canvas.restore();
                canvas.restore();
                break;
            case 2:
                Paint paint = (Paint) obj;
                f24 f24Var = (f24) callback;
                sn snVar = f24Var.F1;
                if (snVar != null && f24Var.D1 >= 0 && f24Var.E1 >= 0 && f24Var.q1 != null && this.K) {
                    float f2 = snVar.f(false, 0.0f);
                    if (f2 > 0.0f) {
                        int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        int i3 = TLObject.FLAG_31;
                        for (int i4 = 0; i4 < getChildCount(); i4++) {
                            View childAt = getChildAt(i4);
                            int U = RecyclerView.U(childAt);
                            if (U != -1 && U >= f24Var.D1 && U <= f24Var.E1) {
                                i2 = Math.min(i2, childAt.getTop() + ((int) childAt.getTranslationY()));
                                i3 = Math.max(i3, childAt.getBottom() + ((int) childAt.getTranslationY()));
                            }
                        }
                        if (i2 < i3) {
                            paint.setColor(yle.q1(f2, yle.u0(yle.we, this.r2)));
                            canvas.drawRect(0.0f, i2, getMeasuredWidth(), i3, paint);
                        }
                        invalidate();
                    }
                }
                super.dispatchDraw(canvas);
                break;
            case 3:
                LongSparseIntArray longSparseIntArray = (LongSparseIntArray) obj;
                og5 og5Var = (og5) callback;
                RectF rectF2 = og5Var.o2;
                LongSparseIntArray longSparseIntArray2 = og5Var.q4;
                eg5 eg5Var = og5Var.P1;
                float f3 = Float.MAX_VALUE;
                boolean z2 = eg5Var.K != Float.MAX_VALUE;
                longSparseIntArray.clear();
                for (int i5 = 0; i5 < longSparseIntArray2.size(); i5++) {
                    longSparseIntArray.put(longSparseIntArray2.keyAt(i5), 1);
                }
                longSparseIntArray2.clear();
                int childCount = getChildCount();
                float f4 = 0.0f;
                int i6 = 0;
                boolean z3 = false;
                while (i6 < childCount) {
                    View childAt2 = getChildAt(i6);
                    ci9 J = J(childAt2);
                    if (J != null) {
                        int i7 = J.f;
                        z = z2;
                        if (i7 != 3 && i7 != 4 && i7 != 5 && i7 != 6 && i7 != 7) {
                            if (i7 == 1) {
                                View view = J.a;
                                if (view instanceof ui5) {
                                    ui5 ui5Var = (ui5) view;
                                    i = childCount;
                                    longSparseIntArray2.append(ui5Var.getPeerId(), 1);
                                    if (longSparseIntArray.get(ui5Var.getPeerId(), 0) == 0) {
                                        z3 = true;
                                    } else {
                                        longSparseIntArray.delete(ui5Var.getPeerId());
                                    }
                                    if (z) {
                                        f4 = Math.max(f4, childAt2.getY() + childAt2.getMeasuredHeight());
                                        f3 = Math.min(f3, Math.max(0.0f, childAt2.getY()));
                                    } else if (!eg5Var.I.contains(J)) {
                                        f3 = Math.min(f3, Math.max(0, childAt2.getTop()));
                                        f4 = Math.max(f4, childAt2.getBottom());
                                    }
                                    i6++;
                                    z2 = z;
                                    childCount = i;
                                }
                            }
                            i = childCount;
                            if (z) {
                            }
                            i6++;
                            z2 = z;
                            childCount = i;
                        }
                    } else {
                        z = z2;
                    }
                    i = childCount;
                    i6++;
                    z2 = z;
                    childCount = i;
                }
                boolean z4 = z2;
                if (longSparseIntArray.size() > 0) {
                    z3 = true;
                }
                if (z3) {
                    og5Var.I1();
                }
                if (z4) {
                    float f5 = eg5Var.K;
                    float f6 = eg5Var.F;
                    float f7 = 1.0f - f6;
                    f = (f3 * f6) + (f5 * f7);
                    f4 = (f4 * f6) + (f7 * eg5Var.J);
                } else {
                    f = f3;
                }
                if (f3 != Float.MAX_VALUE) {
                    rectF2.set((getMeasuredWidth() - (nm.S1() ? Math.min(nm.M(420.0f), getMeasuredWidth()) : getMeasuredWidth())) >> 1, f, getMeasuredWidth() - r5, Math.min(getMeasuredHeight() - getTranslationY(), f4));
                    canvas.drawRoundRect(rectF2, nm.M(13.0f), nm.M(13.0f), og5Var.v2);
                }
                canvas.save();
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                super.dispatchDraw(canvas);
                canvas.restore();
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // ch9, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 1:
                if (motionEvent.getX() > getPaddingLeft() && motionEvent.getX() < getWidth() - getPaddingRight()) {
                    break;
                }
                break;
            case 4:
                ((y4f) this.k3).J = true;
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.i3) {
            case 3:
                if (view != ((og5) this.k3).L4) {
                    break;
                }
                break;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.i3) {
            case 2:
                super.onDetachedFromWindow();
                f24 f24Var = (f24) this.k3;
                nn.release(f24Var.b, (LongSparseArray<cn>) f24Var.k1);
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        m8 m8Var;
        byte b = this.i3;
        Object obj = this.j3;
        switch (b) {
            case 0:
                l lVar = (l) obj;
                if (lVar.d != null && lVar.b == null && (((m8Var = lVar.L) == null || !m8Var.isShowing()) && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3))) {
                    lVar.b = null;
                    lVar.d = null;
                    lVar.f = null;
                } else if (lVar.d != null && lVar.b != null && motionEvent.getAction() == 1 && (getAdapter() instanceof my)) {
                    motionEvent2 = motionEvent;
                    l.i(lVar, (my) getAdapter(), motionEvent2, lVar.f, lVar.d, 0, 0);
                    return super.onInterceptTouchEvent(motionEvent2);
                }
                motionEvent2 = motionEvent;
                return super.onInterceptTouchEvent(motionEvent2);
            case 1:
                if (motionEvent.getX() <= getPaddingLeft() || motionEvent.getX() >= getWidth() - getPaddingRight()) {
                    return false;
                }
                getParent().requestDisallowInterceptTouchEvent(true);
                return super.onInterceptTouchEvent(motionEvent);
            case 2:
                oy2 e = oy2.e();
                f24 f24Var = (f24) this.k3;
                return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, f24Var.p1, f24Var.G1, this.r2);
            case 3:
            default:
                return super.onInterceptTouchEvent(motionEvent);
            case 4:
                return super.onInterceptTouchEvent(motionEvent) || ((v4f) obj).d(this, motionEvent);
        }
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        byte b = this.i3;
        KeyEvent.Callback callback = this.k3;
        switch (b) {
            case 0:
                I1(z, i, i2, i3, i4);
                ((k) callback).N = -1.0f;
                break;
            case 1:
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
            case 2:
                super.onLayout(z, i, i2, i3, i4);
                ((f24) callback).o1.a();
                break;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                eg5 eg5Var = ((og5) callback).P1;
                HashSet hashSet = eg5Var.I;
                og5 og5Var = eg5Var.L;
                HashSet hashSet2 = eg5Var.H;
                if (eg5Var.G == null) {
                    hashSet2.clear();
                    hashSet2.addAll(eg5Var.q);
                    hashSet.clear();
                    hashSet.addAll(eg5Var.p);
                    eg5Var.J = 0.0f;
                    eg5Var.K = Float.MAX_VALUE;
                    if (!hashSet2.isEmpty() || !hashSet.isEmpty()) {
                        qx qxVar = og5Var.I1;
                        int childCount = qxVar.getChildCount();
                        for (int i6 = 0; i6 < childCount; i6++) {
                            View childAt = qxVar.getChildAt(i6);
                            ci9 J = qxVar.J(childAt);
                            if (J != null && (i5 = J.f) != 3 && i5 != 4 && i5 != 5 && i5 != 7 && !hashSet2.contains(J)) {
                                eg5Var.J = Math.max(eg5Var.J, childAt.getY() + childAt.getMeasuredHeight());
                                eg5Var.K = Math.min(eg5Var.K, Math.max(0.0f, childAt.getY()));
                            }
                        }
                        eg5Var.F = 0.0f;
                        qxVar.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.i3) {
            case 2:
                View.MeasureSpec.getSize(i);
                ((f24) this.k3).w1.x1(40);
                super.onMeasure(i, i2);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        m8 m8Var;
        switch (this.i3) {
            case 0:
                l lVar = (l) this.j3;
                if (lVar.d != null && lVar.b == null && (((m8Var = lVar.L) == null || !m8Var.isShowing()) && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3))) {
                    lVar.b = null;
                    lVar.d = null;
                    lVar.f = null;
                }
                break;
            case 4:
                if (((y4f) this.k3).P == null) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        zx zxVar;
        switch (this.i3) {
            case 0:
                ay ayVar = ((l) this.j3).O;
                if (ayVar != null && (zxVar = ayVar.c) != null) {
                    zxVar.invalidate();
                    break;
                }
                break;
            case 2:
                f24 f24Var = (f24) this.k3;
                f24Var.o1.a();
                f24Var.b.invalidate();
                break;
        }
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.i3) {
            case 4:
                if (!((y4f) this.k3).L) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                super.requestLayout();
                break;
        }
    }

    @Override // ch9, android.view.View
    public final void setVisibility(int i) {
        switch (this.i3) {
            case 3:
                if (getVisibility() != i) {
                    for (int i2 = 0; i2 < getChildCount(); i2++) {
                        View childAt = getChildAt(i2);
                        if (childAt instanceof ug5) {
                            ((og5) this.k3).A0((ug5) childAt, childAt.isAttachedToWindow() && i == 0);
                        }
                    }
                }
                super.setVisibility(i);
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx(y4f y4fVar, Context context, v4f v4fVar) {
        super(context, null);
        this.k3 = y4fVar;
        this.j3 = v4fVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx(f24 f24Var, Context context, ule uleVar) {
        super(context, uleVar);
        this.k3 = f24Var;
        this.j3 = new Paint(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx(og5 og5Var, LaunchActivity launchActivity) {
        super(launchActivity, null);
        this.k3 = og5Var;
        this.j3 = new LongSparseIntArray();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx(k kVar, Activity activity) {
        super(activity, null);
        this.k3 = kVar;
        this.j3 = kVar.P;
    }
}
