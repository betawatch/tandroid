// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.TreeSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class cvc extends xnc {
    public boolean W;
    public final bvc a0;
    public final /* synthetic */ ArrayList b0;
    public final /* synthetic */ b c0;
    public final /* synthetic */ int d0;
    public final /* synthetic */ Rect e0;
    public final /* synthetic */ View[] f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [bvc] */
    public cvc(Context context, ysb ysbVar, final ArrayList arrayList, final b bVar, int i, Rect rect, View[] viewArr) {
        super(context, ysbVar);
        this.b0 = arrayList;
        this.c0 = bVar;
        this.d0 = i;
        this.e0 = rect;
        this.f0 = viewArr;
        this.a0 = new jr7() { // from class: bvc
            @Override // jr7
            public final void didReceivedNotification(int i2, int i3, Object[] objArr) {
                ArrayList arrayList2 = arrayList;
                ArrayList arrayList3 = bVar.c;
                c[] cVarArr = c.T;
                IdentityHashMap identityHashMap = new IdentityHashMap();
                HashMap hashMap = new HashMap();
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    c.L(identityHashMap, hashMap, i4, (TL_wallet.walletTransaction) arrayList2.get(i4), true);
                }
                int size = arrayList3.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList3.get(i5);
                    i5++;
                    TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                    TreeSet treeSet = (TreeSet) identityHashMap.get(wallettransaction);
                    int intValue = (treeSet == null || treeSet.isEmpty()) ? -1 : ((Integer) treeSet.first()).intValue();
                    ArrayList y0 = c.y0(wallettransaction);
                    int size2 = y0.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = y0.get(i6);
                        i6++;
                        TreeSet treeSet2 = (TreeSet) hashMap.get((String) obj2);
                        if (treeSet2 != null && !treeSet2.isEmpty()) {
                            int intValue2 = ((Integer) treeSet2.first()).intValue();
                            intValue = intValue < 0 ? intValue2 : Math.min(intValue, intValue2);
                        }
                    }
                    if (intValue >= 0) {
                        TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) arrayList2.get(intValue);
                        if (wallettransaction2 != wallettransaction) {
                            c.L(identityHashMap, hashMap, intValue, wallettransaction2, false);
                            arrayList2.set(intValue, wallettransaction);
                            c.L(identityHashMap, hashMap, intValue, wallettransaction, true);
                        }
                    } else {
                        arrayList2.add(wallettransaction);
                        c.L(identityHashMap, hashMap, arrayList2.size() - 1, wallettransaction, true);
                    }
                }
            }
        };
    }

    @Override // xnc
    public final void F(View view, float f) {
        view.setTranslationX(f);
        if (getMeasuredWidth() > 0) {
            float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
            view.setTranslationX(f - ((2.0f * i) * this.e0.left));
            view.setPivotX(i > 0.0f ? 0.0f : view.getMeasuredWidth());
            view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
            view.setScaleX(1.0f - Math.abs(0.25f * i));
            view.setRotationY(10.0f * i);
            ixc ixcVar = (ixc) view.findViewWithTag(ixc.class);
            if (ixcVar != null) {
                boolean z = this.W;
                long nanoTime = System.nanoTime();
                if (!ixcVar.T) {
                    ixcVar.T = true;
                    ixcVar.O = i;
                    ixcVar.S = nanoTime;
                    return;
                }
                float f2 = i - ixcVar.O;
                ixcVar.O = i;
                if (!z) {
                    ixcVar.R = 0.0f;
                    ixcVar.S = nanoTime;
                } else if (f2 != 0.0f) {
                    float x = sw6.x(nanoTime - ixcVar.S, 1.0E9f, 0.033333335f, 0.008333334f);
                    ixcVar.S = nanoTime;
                    float f3 = f2 / x;
                    float M = (-(f3 - ixcVar.R)) * gl.M(140.0f);
                    ixcVar.R = f3;
                    if (ixcVar.P == null) {
                        tua tuaVar = new tua(ixcVar, tua.o);
                        ixcVar.P = tuaVar;
                        uua uuaVar = new uua(0.0f);
                        uuaVar.a(0.32f);
                        uuaVar.b(300.0f);
                        tuaVar.m = uuaVar;
                        ixcVar.P.b(new cxc(ixcVar, (byte) 1));
                    }
                    float f4 = nsb.f(ixcVar.Q, M, gl.M(1600.0f), -gl.M(1600.0f));
                    ixcVar.Q = f4;
                    tua tuaVar2 = ixcVar.P;
                    tuaVar2.a = f4;
                    tuaVar2.c(0.0f);
                }
                if (f2 != 0.0f) {
                    ixcVar.V = Math.max(-720.0f, Math.min(720.0f, ixcVar.V - (f2 * 300.0f)));
                    if (ixcVar.a0 || !ixcVar.n) {
                        return;
                    }
                    ixcVar.a0 = true;
                    ixcVar.W = 0L;
                    Choreographer.getInstance().postFrameCallback(ixcVar.b0);
                }
            }
        }
    }

    public final void L() {
        if (this.b >= this.b0.size() - 2) {
            b bVar = this.c0;
            if (bVar.l || bVar.i) {
                return;
            }
            bVar.i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        Rect rect = this.e0;
        canvas.clipRect(rect.left, -getHeight(), getWidth() - rect.right, getHeight() << 1);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.W = true;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.W = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // xnc
    public final float getAvailableTranslationX() {
        int measuredWidth = getMeasuredWidth();
        Rect rect = this.e0;
        return Math.max(1, (measuredWidth - rect.left) - rect.right);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nr7.f(this.d0).b(this.a0, nr7.d4);
        L();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.f(this.d0).n(this.a0, nr7.d4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View view = getViewPages()[0];
        if (view != null) {
            view.measure(i, 0);
            int measuredHeight = view.getMeasuredHeight();
            View view2 = getViewPages()[1];
            if (view2 != null && view2.getVisibility() == 0 && getMeasuredWidth() > 0) {
                view2.measure(i, 0);
                measuredHeight = gl.V1(Utilities.i(Math.abs(view.getTranslationX()) / getAvailableTranslationX(), 1.0f, 0.0f), measuredHeight, view2.getMeasuredHeight());
            }
            i2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }

    @Override // xnc
    public final void r(View view, View view2, int i, int i2) {
        requestLayout();
        View childAt = ((FrameLayout) view).getChildAt(0);
        if (childAt != null && (childAt.getTag() instanceof Runnable)) {
            ((Runnable) childAt.getTag()).run();
        }
        L();
        h31 h31Var = h31.x;
        if (h31Var != null) {
            h31Var.c(0L, false);
        }
    }

    @Override // xnc
    public final void v(boolean z) {
        requestLayout();
        View view = this.f0[0];
        if (view != null) {
            view.invalidate();
        }
    }
}
