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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class pmc extends bi9 {
    public cc6 f3;
    public final jmc g3;
    public m16 h3;
    public boolean i3;
    public boolean j3;
    public boolean k3;
    public cj9 l3;
    public boolean m3;

    public pmc(Context context, int i, int i2, boolean z, vpc vpcVar, aqc aqcVar, bqc bqcVar, k0c k0cVar, int i3, int i4) {
        super(context, k0cVar);
        this.m3 = true;
        byte b = 0;
        if (i3 == -1) {
            wh2 wh2Var = new wh2(this, i4);
            this.f3 = wh2Var;
            setLayoutManager(wh2Var);
        } else {
            mmc mmcVar = new mmc(this, i3, b);
            mmcVar.O = new nmc(this, mmcVar, b);
            this.f3 = mmcVar;
            setLayoutManager(mmcVar);
        }
        jmc jmcVar = new jmc(this, context, i, i2, z, vpcVar, k0cVar);
        this.g3 = jmcVar;
        setAdapter(jmcVar);
        if (aqcVar != null) {
            setOnItemClickListener(new n2a(this, aqcVar, (byte) 21));
        }
        if (bqcVar != null) {
            setOnItemLongClickListener(new n2a(this, bqcVar, (byte) 22));
        }
        omc omcVar = new omc(this);
        omcVar.m = false;
        omcVar.C = false;
        omcVar.o(a73.h);
        omcVar.n(350L);
        setItemAnimator(omcVar);
    }

    @Override // bi9
    public final void A1(int i, float f, boolean z) {
        B1(new w22(this, (byte) 12), new vb((byte) 13), i, f, z);
    }

    public final void H1(boolean z) {
        if (this.k3 == z) {
            return;
        }
        this.k3 = z;
        this.g3.O = z;
        bm.e0(this, new gr9(this, (byte) 28));
    }

    public final int I1(int i) {
        int i2 = 0;
        while (true) {
            jmc jmcVar = this.g3;
            if (i2 >= jmcVar.E.size()) {
                return -1;
            }
            ykc G = jmcVar.G(i2);
            if (G != null && G.d == i) {
                return i2;
            }
            i2++;
        }
    }

    public final View J1(int i) {
        int i2 = 0;
        while (true) {
            jmc jmcVar = this.g3;
            if (i2 >= jmcVar.E.size()) {
                i2 = -1;
                break;
            }
            ykc G = jmcVar.G(i2);
            if (G != null && G.d == i) {
                break;
            }
            i2++;
        }
        return b1(i2);
    }

    public final View K1(Object obj) {
        int i = 0;
        while (true) {
            jmc jmcVar = this.g3;
            if (i >= jmcVar.E.size()) {
                i = -1;
                break;
            }
            ykc G = jmcVar.G(i);
            if (G != null && G.H == obj) {
                break;
            }
            i++;
        }
        return b1(i);
    }

    public boolean L1() {
        return false;
    }

    public final void M1(vpc vpcVar, boolean z) {
        this.j3 = z;
        m16 m16Var = new m16(new z20(this, (byte) 8));
        this.h3 = m16Var;
        m16Var.h(this);
        this.g3.N = vpcVar;
    }

    @Override // bi9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!h1()) {
            jmc jmcVar = this.g3;
            ArrayList arrayList = jmcVar.H;
            for (int i = 0; i < arrayList.size(); i++) {
                gmc gmcVar = (gmc) arrayList.get(i);
                int i2 = gmcVar.b;
                if (i2 >= 0) {
                    int i3 = gmcVar.a;
                    int u0 = p0c.u0(jmcVar.n ? p0c.b5 : p0c.X5, jmcVar.x);
                    if (i2 >= i3 && i3 >= 0 && i2 >= 0) {
                        int i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        int i5 = TLObject.FLAG_31;
                        for (int i6 = 0; i6 < getChildCount(); i6++) {
                            View childAt = getChildAt(i6);
                            if (childAt != null) {
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= i3 && U <= i2) {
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
                            paint.setColor(u0);
                            canvas.drawRect(0.0f, i4, getWidth(), i5, this.t2);
                        }
                    }
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    public int getSpanCount() {
        cc6 cc6Var = this.f3;
        if (cc6Var instanceof ma4) {
            return ((ma4) cc6Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.m3 = z;
    }

    public void setSpanCount(int i) {
        cc6 cc6Var = this.f3;
        if (cc6Var instanceof ma4) {
            ((ma4) cc6Var).x1(i);
            return;
        }
        if (cc6Var == null || i == -1) {
            return;
        }
        getContext();
        byte b = 1;
        mmc mmcVar = new mmc(this, i, b);
        mmcVar.O = new nmc(this, mmcVar, b);
        this.f3 = mmcVar;
        setLayoutManager(mmcVar);
    }

    public void N1() {
    }

    public void O1() {
    }

    public void S1() {
    }

    public void P1(cj9 cj9Var) {
    }

    public void Q1(cj9 cj9Var) {
    }

    public void R1(cj9 cj9Var) {
    }

    public pmc(Context context, int i, int i2, boolean z, vpc vpcVar, aqc aqcVar, bqc bqcVar, k0c k0cVar) {
        this(context, i, i2, z, vpcVar, aqcVar, bqcVar, k0cVar, -1, 1);
    }

    public pmc(e eVar, vpc vpcVar, aqc aqcVar, bqc bqcVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, vpcVar, aqcVar, bqcVar, eVar.getResourceProvider());
    }
}
