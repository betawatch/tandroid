// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class pfc extends lc9 {
    public u86 f3;
    public final kfc g3;
    public hy5 h3;
    public boolean i3;
    public boolean j3;
    public boolean k3;
    public od9 l3;
    public boolean m3;

    public pfc(Context context, int i, int i2, boolean z, iic iicVar, nic nicVar, oic oicVar, rtb rtbVar, int i3, int i4) {
        super(context, rtbVar);
        byte b = 1;
        this.m3 = true;
        byte b2 = 0;
        if (i3 == -1) {
            eh2 eh2Var = new eh2(this, i4);
            this.f3 = eh2Var;
            setLayoutManager(eh2Var);
        } else {
            nfc nfcVar = new nfc(this, i3, b2);
            nfcVar.O = new nma(this, nfcVar, b);
            this.f3 = nfcVar;
            setLayoutManager(nfcVar);
        }
        kfc kfcVar = new kfc(this, context, i, i2, z, iicVar, rtbVar);
        this.g3 = kfcVar;
        setAdapter(kfcVar);
        if (nicVar != null) {
            setOnItemClickListener(new j2a(this, nicVar, (byte) 18));
        }
        if (oicVar != null) {
            setOnItemLongClickListener(new j2a(this, oicVar, (byte) 19));
        }
        ofc ofcVar = new ofc(this);
        ofcVar.m = false;
        ofcVar.C = false;
        ofcVar.o(j63.h);
        ofcVar.n(350L);
        setItemAnimator(ofcVar);
    }

    public final void G1(boolean z) {
        if (this.k3 == z) {
            return;
        }
        this.k3 = z;
        this.g3.O = z;
        ol.e0(this, new an9(this, (byte) 23));
    }

    public final int H1(int i) {
        int i2 = 0;
        while (true) {
            kfc kfcVar = this.g3;
            if (i2 >= kfcVar.E.size()) {
                return -1;
            }
            bec G = kfcVar.G(i2);
            if (G != null && G.d == i) {
                return i2;
            }
            i2++;
        }
    }

    public final View I1(int i) {
        int i2 = 0;
        while (true) {
            kfc kfcVar = this.g3;
            if (i2 >= kfcVar.E.size()) {
                i2 = -1;
                break;
            }
            bec G = kfcVar.G(i2);
            if (G != null && G.d == i) {
                break;
            }
            i2++;
        }
        return Y0(i2);
    }

    public final View J1(Object obj) {
        int i = 0;
        while (true) {
            kfc kfcVar = this.g3;
            if (i >= kfcVar.E.size()) {
                i = -1;
                break;
            }
            bec G = kfcVar.G(i);
            if (G != null && G.H == obj) {
                break;
            }
            i++;
        }
        return Y0(i);
    }

    public boolean K1() {
        return false;
    }

    public final void L1(iic iicVar, boolean z) {
        this.j3 = z;
        hy5 hy5Var = new hy5(new p20(this, (byte) 8));
        this.h3 = hy5Var;
        hy5Var.h(this);
        this.g3.N = iicVar;
    }

    @Override // lc9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!g1()) {
            kfc kfcVar = this.g3;
            ArrayList arrayList = kfcVar.H;
            for (int i = 0; i < arrayList.size(); i++) {
                hfc hfcVar = (hfc) arrayList.get(i);
                int i2 = hfcVar.b;
                if (i2 >= 0) {
                    int i3 = hfcVar.a;
                    int v0 = wtb.v0(kfcVar.n ? wtb.h5 : wtb.d6, kfcVar.x);
                    if (i2 >= i3 && i3 >= 0 && i2 >= 0) {
                        int i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        int i5 = TLObject.FLAG_31;
                        for (int i6 = 0; i6 < getChildCount(); i6++) {
                            View childAt = getChildAt(i6);
                            if (childAt != null) {
                                int S = RecyclerView.S(childAt);
                                int top = childAt.getTop();
                                if (S >= i3 && S <= i2) {
                                    i4 = Math.min(top, i4);
                                    i5 = Math.max((int) ((childAt.getAlpha() * childAt.getHeight()) + top), i5);
                                }
                            }
                        }
                        if (i4 < i5) {
                            Paint paint = this.t2;
                            if (paint == null) {
                                paint = new Paint(1);
                                this.t2 = paint;
                            }
                            paint.setColor(v0);
                            canvas.drawRect(0.0f, i4, getWidth(), i5, this.t2);
                        }
                    }
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    public int getSpanCount() {
        u86 u86Var = this.f3;
        if (u86Var instanceof r94) {
            return ((r94) u86Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.m3 = z;
    }

    public void setSpanCount(int i) {
        u86 u86Var = this.f3;
        if (u86Var instanceof r94) {
            ((r94) u86Var).x1(i);
            return;
        }
        if (u86Var == null || i == -1) {
            return;
        }
        getContext();
        nfc nfcVar = new nfc(this, i, (byte) 1);
        nfcVar.O = new nma(this, nfcVar, (byte) 2);
        this.f3 = nfcVar;
        setLayoutManager(nfcVar);
    }

    @Override // lc9
    public final void z1(int i, float f, boolean z) {
        A1(new y22(this, (byte) 11), new sb((byte) 13), i, f, z);
    }

    public void M1() {
    }

    public void N1() {
    }

    public void O1(od9 od9Var) {
    }

    public void P1(od9 od9Var) {
    }

    public void Q1(od9 od9Var) {
    }

    public void R1() {
    }

    public pfc(Context context, int i, int i2, boolean z, iic iicVar, nic nicVar, oic oicVar, rtb rtbVar) {
        this(context, i, i2, z, iicVar, nicVar, oicVar, rtbVar, -1, 1);
    }

    public pfc(e eVar, iic iicVar, nic nicVar, oic oicVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, iicVar, nicVar, oicVar, eVar.getResourceProvider());
    }
}
