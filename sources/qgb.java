// default package

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public abstract class qgb extends ajf {
    public long A0;
    public ArrayList B0;
    public int C0;
    public final ogb D0;
    public ArrayList E0;
    public pg8 F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public int J0;
    public Runnable K0;
    public final rg8 L0;
    public int M0;
    public int N0;
    public float O0;
    public boolean P0;
    public final oca Q0;
    public final lmb R0;
    public int S0;
    public final ArrayList T0;
    public float U0;

    public qgb(int i, Context context, lmb lmbVar, y73 y73Var) {
        super(context);
        this.E0 = new ArrayList();
        byte b = 1;
        this.H0 = true;
        bmb bmbVar = (bmb) this;
        this.Q0 = new oca((Object) bmbVar, (byte) 9);
        this.S0 = -1;
        this.T0 = new ArrayList();
        this.C0 = i;
        this.L0 = new rg8(context);
        this.R0 = lmbVar;
        ogb ogbVar = new ogb(bmbVar, context, lmbVar, y73Var);
        this.D0 = ogbVar;
        setAdapter(ogbVar);
        w6a w6aVar = new w6a(bmbVar, (byte) 27);
        boolean z = this.q0 == null;
        this.q0 = w6aVar;
        setChildrenDrawingOrderEnabled(true);
        this.s0 = (byte) 1;
        this.r0 = (byte) 2;
        if (z) {
            s();
        }
        setOffscreenPageLimit(0);
        b(new av8(bmbVar, lmbVar, b));
        setOverScrollMode(2);
    }

    public static boolean C(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList != null) {
            if (arrayList2 == null || arrayList.size() != arrayList2.size()) {
                return false;
            }
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != arrayList2.get(i)) {
                    return false;
                }
            }
            return true;
        }
        if (arrayList2 == null) {
            return true;
        }
        return false;
    }

    public final void A() {
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= getChildCount()) {
                z = true;
                break;
            }
            pgb pgbVar = (pgb) getChildAt(i);
            if (pgbVar.d && !pgbVar.a.s1.a()) {
                break;
            } else {
                i++;
            }
        }
        this.R0.c(z);
    }

    public final void B() {
        if (this.S0 >= 0) {
            for (int i = 0; i < getChildCount(); i++) {
                if (((Integer) getChildAt(i).getTag()).intValue() == getCurrentItem() && getCurrentItem() == this.S0) {
                    pgb pgbVar = (pgb) getChildAt(i);
                    if (!pgbVar.d) {
                        this.S0 = -1;
                        pgbVar.a(true);
                        ArrayList arrayList = this.B0;
                        tg8 tg8Var = pgbVar.a;
                        long j = pgbVar.b;
                        if (arrayList != null) {
                            ArrayList arrayList2 = pgbVar.c;
                            tg8Var.f1 = j;
                            tg8Var.d1 = arrayList2;
                            tg8Var.Y(0);
                        } else {
                            tg8Var.J0(0, j);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000b, code lost:
    
        if (r10 == null) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(int i, long j, ArrayList arrayList) {
        boolean z;
        ogb ogbVar;
        int size;
        lmb lmbVar;
        ArrayList arrayList2;
        int i2 = 0;
        if (this.A0 == j) {
            ArrayList arrayList3 = this.B0;
            if (arrayList3 != null) {
                if (arrayList != null && arrayList3.size() == arrayList.size()) {
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        if (!C((ArrayList) arrayList3.get(i3), (ArrayList) arrayList.get(i3))) {
                            break;
                        }
                    }
                    if (this.C0 == i) {
                        return;
                    }
                }
            }
        }
        if (this.A0 == j && this.C0 == i && (arrayList2 = this.B0) != null && arrayList != null && arrayList.size() > arrayList2.size()) {
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (C((ArrayList) arrayList2.get(i4), (ArrayList) arrayList.get(i4))) {
                }
            }
            z = true;
            this.A0 = j;
            this.B0 = arrayList;
            this.C0 = i;
            ogbVar = this.D0;
            if (!z && ogbVar != null) {
                ogbVar.g();
                this.G0 = true;
                return;
            }
            setAdapter(null);
            setAdapter(ogbVar);
            while (true) {
                size = arrayList.size();
                lmbVar = this.R0;
                if (i2 < size || ((ArrayList) arrayList.get(i2)).contains(Integer.valueOf(lmbVar.S0))) {
                    break;
                } else {
                    i2++;
                }
            }
            if (lmbVar.U0) {
                i2 = (arrayList.size() - 1) - i2;
            }
            setCurrentItem(i2);
            this.G0 = true;
        }
        z = false;
        this.A0 = j;
        this.B0 = arrayList;
        this.C0 = i;
        ogbVar = this.D0;
        if (!z) {
        }
        setAdapter(null);
        setAdapter(ogbVar);
        while (true) {
            size = arrayList.size();
            lmbVar = this.R0;
            if (i2 < size) {
                break;
            } else {
                break;
            }
            i2++;
        }
        if (lmbVar.U0) {
        }
        setCurrentItem(i2);
        this.G0 = true;
    }

    public final boolean E(boolean z) {
        lmb lmbVar = this.R0;
        boolean z2 = false;
        if (z) {
            int currentItem = getCurrentItem();
            ArrayList arrayList = this.B0;
            if (arrayList == null) {
                arrayList = this.E0;
            }
            if (currentItem < arrayList.size() - 1) {
                int currentItem2 = getCurrentItem() + 1;
                if (lmbVar.a && Build.VERSION.SDK_INT < 33) {
                    z2 = true;
                }
                x(currentItem2, !z2);
                return true;
            }
        }
        if (z || getCurrentItem() <= 0) {
            return false;
        }
        int currentItem3 = getCurrentItem() - 1;
        if (lmbVar.a && Build.VERSION.SDK_INT < 33) {
            z2 = true;
        }
        x(currentItem3, !z2);
        return true;
    }

    public final void F() {
        for (int i = 0; i < getChildCount(); i++) {
            tg8 tg8Var = (tg8) ((FrameLayout) getChildAt(i)).getChildAt(0);
            tg8Var.setActive(((Integer) getChildAt(i).getTag()).intValue() == getCurrentItem() && !tg8Var.x3);
        }
    }

    public long getCurrentDialogId() {
        if (this.B0 != null) {
            return this.A0;
        }
        if (getCurrentItem() < this.E0.size()) {
            return ((Long) this.E0.get(getCurrentItem())).longValue();
        }
        return 0L;
    }

    public tg8 getCurrentPeerView() {
        for (int i = 0; i < getChildCount(); i++) {
            if (((Integer) getChildAt(i).getTag()).intValue() == getCurrentItem()) {
                return (tg8) ((FrameLayout) getChildAt(i)).getChildAt(0);
            }
        }
        return null;
    }

    public ArrayList<Long> getDialogIds() {
        return this.E0;
    }

    @Override // ajf, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.H0 && !this.P0) {
            try {
                return super.onInterceptTouchEvent(motionEvent);
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        return false;
    }

    @Override // ajf, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.G0) {
            this.G0 = false;
            tg8 currentPeerView = getCurrentPeerView();
            if (currentPeerView != null) {
                pg8 pg8Var = this.F0;
                cmb cmbVar = (cmb) pg8Var;
                cmbVar.a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
            }
        }
        B();
        F();
    }

    @Override // ajf, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.H0 && !this.P0) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.P0) {
            return motionEvent.getAction() == 0 || motionEvent.getAction() == 2;
        }
        return false;
    }

    public void setDelegate(pg8 pg8Var) {
        this.F0 = pg8Var;
    }

    public void setHorizontalProgressToDismiss(float f) {
        if (Math.abs(f) > 1.0f || this.U0 == f) {
            return;
        }
        this.U0 = f;
        setCameraDistance(getWidth() * 15);
        setPivotX(f < 0.0f ? getWidth() : 0.0f);
        setPivotY(getHeight() * 0.5f);
        setRotationY(f * 90.0f);
    }

    public void setKeyboardHeight(int i) {
        if (this.I0 != i) {
            this.I0 = i;
            tg8 currentPeerView = getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.requestLayout();
            }
        }
    }

    public void setPaused(boolean z) {
        for (int i = 0; i < getChildCount(); i++) {
            ((tg8) ((FrameLayout) getChildAt(i)).getChildAt(0)).setPaused(z);
        }
    }
}
