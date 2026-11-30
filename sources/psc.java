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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class psc extends mlc {
    public boolean W;
    public final osc a0;
    public final /* synthetic */ ArrayList b0;
    public final /* synthetic */ b c0;
    public final /* synthetic */ int d0;
    public final /* synthetic */ Rect e0;
    public final /* synthetic */ View[] f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [osc] */
    public psc(Context context, kqb kqbVar, final ArrayList arrayList, final b bVar, int i, Rect rect, View[] viewArr) {
        super(context, kqbVar);
        this.b0 = arrayList;
        this.c0 = bVar;
        this.d0 = i;
        this.e0 = rect;
        this.f0 = viewArr;
        this.a0 = new ap7() { // from class: osc
            @Override // ap7
            public final void didReceivedNotification(int i2, int i3, Object[] objArr) {
                ArrayList arrayList2 = arrayList;
                ArrayList arrayList3 = bVar.c;
                c[] cVarArr = c.T;
                IdentityHashMap identityHashMap = new IdentityHashMap();
                HashMap hashMap = new HashMap();
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    c.I(identityHashMap, hashMap, i4, (TL_wallet.walletTransaction) arrayList2.get(i4), true);
                }
                int size = arrayList3.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList3.get(i5);
                    i5++;
                    TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                    TreeSet treeSet = (TreeSet) identityHashMap.get(wallettransaction);
                    int intValue = (treeSet == null || treeSet.isEmpty()) ? -1 : ((Integer) treeSet.first()).intValue();
                    ArrayList v0 = c.v0(wallettransaction);
                    int size2 = v0.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = v0.get(i6);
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
                            c.I(identityHashMap, hashMap, intValue, wallettransaction2, false);
                            arrayList2.set(intValue, wallettransaction);
                            c.I(identityHashMap, hashMap, intValue, wallettransaction, true);
                        }
                    } else {
                        arrayList2.add(wallettransaction);
                        c.I(identityHashMap, hashMap, arrayList2.size() - 1, wallettransaction, true);
                    }
                }
            }
        };
    }

    @Override // mlc
    public final void G(View view, float f) {
        view.setTranslationX(f);
        if (getMeasuredWidth() > 0) {
            float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
            view.setTranslationX(f - ((2.0f * i) * this.e0.left));
            view.setPivotX(i > 0.0f ? 0.0f : view.getMeasuredWidth());
            view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
            view.setScaleX(1.0f - Math.abs(0.25f * i));
            view.setRotationY(10.0f * i);
            uuc uucVar = (uuc) view.findViewWithTag(uuc.class);
            if (uucVar != null) {
                boolean z = this.W;
                long nanoTime = System.nanoTime();
                if (!uucVar.T) {
                    uucVar.T = true;
                    uucVar.O = i;
                    uucVar.S = nanoTime;
                    return;
                }
                float f2 = i - uucVar.O;
                uucVar.O = i;
                if (!z) {
                    uucVar.R = 0.0f;
                    uucVar.S = nanoTime;
                } else if (f2 != 0.0f) {
                    float w = uv6.w(nanoTime - uucVar.S, 1.0E9f, 0.033333335f, 0.008333334f);
                    uucVar.S = nanoTime;
                    float f3 = f2 / w;
                    float M = (-(f3 - uucVar.R)) * gl.M(140.0f);
                    uucVar.R = f3;
                    if (uucVar.P == null) {
                        hsa hsaVar = new hsa(uucVar, hsa.o);
                        uucVar.P = hsaVar;
                        isa isaVar = new isa(0.0f);
                        isaVar.a(0.32f);
                        isaVar.b(300.0f);
                        hsaVar.m = isaVar;
                        uucVar.P.b(new ouc(uucVar, (byte) 1));
                    }
                    float f4 = mqb.f(uucVar.Q, M, gl.M(1600.0f), -gl.M(1600.0f));
                    uucVar.Q = f4;
                    hsa hsaVar2 = uucVar.P;
                    hsaVar2.a = f4;
                    hsaVar2.c(0.0f);
                }
                if (f2 != 0.0f) {
                    uucVar.V = Math.max(-720.0f, Math.min(720.0f, uucVar.V - (f2 * 300.0f)));
                    if (uucVar.a0 || !uucVar.n) {
                        return;
                    }
                    uucVar.a0 = true;
                    uucVar.W = 0L;
                    Choreographer.getInstance().postFrameCallback(uucVar.b0);
                }
            }
        }
    }

    public final void M() {
        if (this.b >= this.b0.size() - 2) {
            b bVar = this.c0;
            if (bVar.k || bVar.h) {
                return;
            }
            bVar.h();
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

    @Override // mlc
    public final float getAvailableTranslationX() {
        int measuredWidth = getMeasuredWidth();
        Rect rect = this.e0;
        return Math.max(1, (measuredWidth - rect.left) - rect.right);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7.f(this.d0).b(this.a0, ep7.e4);
        M();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.f(this.d0).n(this.a0, ep7.e4);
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

    @Override // mlc
    public final void t(View view, View view2, int i, int i2) {
        requestLayout();
        View childAt = ((FrameLayout) view).getChildAt(0);
        if (childAt != null && (childAt.getTag() instanceof Runnable)) {
            ((Runnable) childAt.getTag()).run();
        }
        M();
        w21 w21Var = w21.x;
        if (w21Var != null) {
            w21Var.c(0L, false);
        }
    }

    @Override // mlc
    public final void x(boolean z) {
        requestLayout();
        View view = this.f0[0];
        if (view != null) {
            view.invalidate();
        }
    }
}
