// default package

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public abstract class qob extends z2d {
    public long A0;
    public ArrayList B0;
    public int C0;
    public final oob D0;
    public ArrayList E0;
    public tl8 F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public int J0;
    public Runnable K0;
    public final vl8 L0;
    public int M0;
    public int N0;
    public float O0;
    public boolean P0;
    public final x1b Q0;
    public final kub R0;
    public int S0;
    public final ArrayList T0;
    public float U0;

    public qob(int i, Context context, kub kubVar, y93 y93Var) {
        super(context);
        this.E0 = new ArrayList();
        byte b = 1;
        this.H0 = true;
        aub aubVar = (aub) this;
        this.Q0 = new x1b((Object) aubVar, (byte) 5);
        this.S0 = -1;
        this.T0 = new ArrayList();
        this.C0 = i;
        this.L0 = new vl8(context);
        this.R0 = kubVar;
        oob oobVar = new oob(aubVar, context, kubVar, y93Var);
        this.D0 = oobVar;
        setAdapter(oobVar);
        uva uvaVar = new uva(aubVar, (byte) 21);
        boolean z = this.q0 == null;
        this.q0 = uvaVar;
        setChildrenDrawingOrderEnabled(true);
        this.s0 = (byte) 1;
        this.r0 = (byte) 2;
        if (z) {
            s();
        }
        setOffscreenPageLimit(0);
        b(new j09(aubVar, kubVar, b));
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
            pob pobVar = (pob) getChildAt(i);
            if (pobVar.d && !pobVar.a.s1.a()) {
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
                    pob pobVar = (pob) getChildAt(i);
                    if (!pobVar.d) {
                        this.S0 = -1;
                        pobVar.a(true);
                        ArrayList arrayList = this.B0;
                        xl8 xl8Var = pobVar.a;
                        long j = pobVar.b;
                        if (arrayList != null) {
                            ArrayList arrayList2 = pobVar.c;
                            xl8Var.f1 = j;
                            xl8Var.d1 = arrayList2;
                            xl8Var.Y(0);
                        } else {
                            xl8Var.J0(0, j);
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
        oob oobVar;
        int size;
        kub kubVar;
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
            oobVar = this.D0;
            if (!z && oobVar != null) {
                oobVar.g();
                this.G0 = true;
                return;
            }
            setAdapter(null);
            setAdapter(oobVar);
            while (true) {
                size = arrayList.size();
                kubVar = this.R0;
                if (i2 < size || ((ArrayList) arrayList.get(i2)).contains(Integer.valueOf(kubVar.S0))) {
                    break;
                } else {
                    i2++;
                }
            }
            if (kubVar.U0) {
                i2 = (arrayList.size() - 1) - i2;
            }
            setCurrentItem(i2);
            this.G0 = true;
        }
        z = false;
        this.A0 = j;
        this.B0 = arrayList;
        this.C0 = i;
        oobVar = this.D0;
        if (!z) {
        }
        setAdapter(null);
        setAdapter(oobVar);
        while (true) {
            size = arrayList.size();
            kubVar = this.R0;
            if (i2 < size) {
                break;
            } else {
                break;
            }
            i2++;
        }
        if (kubVar.U0) {
        }
        setCurrentItem(i2);
        this.G0 = true;
    }

    public final boolean E(boolean z) {
        kub kubVar = this.R0;
        boolean z2 = false;
        if (z) {
            int currentItem = getCurrentItem();
            ArrayList arrayList = this.B0;
            if (arrayList == null) {
                arrayList = this.E0;
            }
            if (currentItem < arrayList.size() - 1) {
                int currentItem2 = getCurrentItem() + 1;
                if (kubVar.a && Build.VERSION.SDK_INT < 33) {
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
        if (kubVar.a && Build.VERSION.SDK_INT < 33) {
            z2 = true;
        }
        x(currentItem3, !z2);
        return true;
    }

    public final void F() {
        for (int i = 0; i < getChildCount(); i++) {
            xl8 xl8Var = (xl8) ((FrameLayout) getChildAt(i)).getChildAt(0);
            xl8Var.setActive(((Integer) getChildAt(i).getTag()).intValue() == getCurrentItem() && !xl8Var.x3);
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

    public xl8 getCurrentPeerView() {
        for (int i = 0; i < getChildCount(); i++) {
            if (((Integer) getChildAt(i).getTag()).intValue() == getCurrentItem()) {
                return (xl8) ((FrameLayout) getChildAt(i)).getChildAt(0);
            }
        }
        return null;
    }

    public ArrayList<Long> getDialogIds() {
        return this.E0;
    }

    @Override // z2d, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.H0 && !this.P0) {
            try {
                return super.onInterceptTouchEvent(motionEvent);
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        return false;
    }

    @Override // z2d, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.G0) {
            this.G0 = false;
            xl8 currentPeerView = getCurrentPeerView();
            if (currentPeerView != null) {
                tl8 tl8Var = this.F0;
                bub bubVar = (bub) tl8Var;
                bubVar.a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
            }
        }
        B();
        F();
    }

    @Override // z2d, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.H0 && !this.P0) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.P0) {
            return motionEvent.getAction() == 0 || motionEvent.getAction() == 2;
        }
        return false;
    }

    public void setDelegate(tl8 tl8Var) {
        this.F0 = tl8Var;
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
            xl8 currentPeerView = getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.requestLayout();
            }
        }
    }

    public void setPaused(boolean z) {
        for (int i = 0; i < getChildCount(); i++) {
            ((xl8) ((FrameLayout) getChildAt(i)).getChildAt(0)).setPaused(z);
        }
    }
}
