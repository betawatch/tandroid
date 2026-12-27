// default package

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class ipb extends ane {
    public long A0;
    public ArrayList B0;
    public int C0;
    public final gpb D0;
    public ArrayList E0;
    public bm8 F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public int J0;
    public Runnable K0;
    public final dm8 L0;
    public int M0;
    public int N0;
    public float O0;
    public boolean P0;
    public final e2b Q0;
    public final gvb R0;
    public int S0;
    public final ArrayList T0;
    public float U0;

    public ipb(int i, Context context, gvb gvbVar, ta3 ta3Var) {
        super(context);
        this.E0 = new ArrayList();
        byte b = 1;
        this.H0 = true;
        wub wubVar = (wub) this;
        this.Q0 = new e2b((Object) wubVar, (byte) 5);
        this.S0 = -1;
        this.T0 = new ArrayList();
        this.C0 = i;
        this.L0 = new dm8(context);
        this.R0 = gvbVar;
        gpb gpbVar = new gpb(wubVar, context, gvbVar, ta3Var);
        this.D0 = gpbVar;
        setAdapter(gpbVar);
        vja vjaVar = new vja(wubVar, (byte) 24);
        boolean z = this.q0 == null;
        this.q0 = vjaVar;
        setChildrenDrawingOrderEnabled(true);
        this.s0 = (byte) 1;
        this.r0 = (byte) 2;
        if (z) {
            s();
        }
        setOffscreenPageLimit(0);
        b(new t09(wubVar, gvbVar, b));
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
            hpb hpbVar = (hpb) getChildAt(i);
            if (hpbVar.d && !hpbVar.a.s1.a()) {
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
                    hpb hpbVar = (hpb) getChildAt(i);
                    if (!hpbVar.d) {
                        this.S0 = -1;
                        hpbVar.a(true);
                        ArrayList arrayList = this.B0;
                        fm8 fm8Var = hpbVar.a;
                        long j = hpbVar.b;
                        if (arrayList != null) {
                            ArrayList arrayList2 = hpbVar.c;
                            fm8Var.f1 = j;
                            fm8Var.d1 = arrayList2;
                            fm8Var.Y(0);
                        } else {
                            fm8Var.J0(0, j);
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
        gpb gpbVar;
        int size;
        gvb gvbVar;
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
            gpbVar = this.D0;
            if (!z && gpbVar != null) {
                gpbVar.g();
                this.G0 = true;
                return;
            }
            setAdapter(null);
            setAdapter(gpbVar);
            while (true) {
                size = arrayList.size();
                gvbVar = this.R0;
                if (i2 < size || ((ArrayList) arrayList.get(i2)).contains(Integer.valueOf(gvbVar.S0))) {
                    break;
                } else {
                    i2++;
                }
            }
            if (gvbVar.U0) {
                i2 = (arrayList.size() - 1) - i2;
            }
            setCurrentItem(i2);
            this.G0 = true;
        }
        z = false;
        this.A0 = j;
        this.B0 = arrayList;
        this.C0 = i;
        gpbVar = this.D0;
        if (!z) {
        }
        setAdapter(null);
        setAdapter(gpbVar);
        while (true) {
            size = arrayList.size();
            gvbVar = this.R0;
            if (i2 < size) {
                break;
            } else {
                break;
            }
            i2++;
        }
        if (gvbVar.U0) {
        }
        setCurrentItem(i2);
        this.G0 = true;
    }

    public final boolean E(boolean z) {
        gvb gvbVar = this.R0;
        boolean z2 = false;
        if (z) {
            int currentItem = getCurrentItem();
            ArrayList arrayList = this.B0;
            if (arrayList == null) {
                arrayList = this.E0;
            }
            if (currentItem < arrayList.size() - 1) {
                int currentItem2 = getCurrentItem() + 1;
                if (gvbVar.a && Build.VERSION.SDK_INT < 33) {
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
        if (gvbVar.a && Build.VERSION.SDK_INT < 33) {
            z2 = true;
        }
        x(currentItem3, !z2);
        return true;
    }

    public final void F() {
        for (int i = 0; i < getChildCount(); i++) {
            fm8 fm8Var = (fm8) ((FrameLayout) getChildAt(i)).getChildAt(0);
            fm8Var.setActive(((Integer) getChildAt(i).getTag()).intValue() == getCurrentItem() && !fm8Var.x3);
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

    public fm8 getCurrentPeerView() {
        for (int i = 0; i < getChildCount(); i++) {
            if (((Integer) getChildAt(i).getTag()).intValue() == getCurrentItem()) {
                return (fm8) ((FrameLayout) getChildAt(i)).getChildAt(0);
            }
        }
        return null;
    }

    public ArrayList<Long> getDialogIds() {
        return this.E0;
    }

    @Override // ane, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.H0 && !this.P0) {
            try {
                return super.onInterceptTouchEvent(motionEvent);
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
        return false;
    }

    @Override // ane, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.G0) {
            this.G0 = false;
            fm8 currentPeerView = getCurrentPeerView();
            if (currentPeerView != null) {
                bm8 bm8Var = this.F0;
                xub xubVar = (xub) bm8Var;
                xubVar.a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
            }
        }
        B();
        F();
    }

    @Override // ane, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.H0 && !this.P0) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.P0) {
            return motionEvent.getAction() == 0 || motionEvent.getAction() == 2;
        }
        return false;
    }

    public void setDelegate(bm8 bm8Var) {
        this.F0 = bm8Var;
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
            fm8 currentPeerView = getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.requestLayout();
            }
        }
    }

    public void setPaused(boolean z) {
        for (int i = 0; i < getChildCount(); i++) {
            ((fm8) ((FrameLayout) getChildAt(i)).getChildAt(0)).setPaused(z);
        }
    }
}
