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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class tec extends tb9 {
    public b86 f3;
    public final oec g3;
    public ox5 h3;
    public boolean i3;
    public boolean j3;
    public boolean k3;
    public yc9 l3;
    public boolean m3;

    public tec(Context context, int i, int i2, boolean z, lhc lhcVar, qhc qhcVar, rhc rhcVar, ysb ysbVar, int i3, int i4) {
        super(context, ysbVar);
        byte b = 1;
        this.m3 = true;
        byte b2 = 0;
        if (i3 == -1) {
            rg2 rg2Var = new rg2(this, i4);
            this.f3 = rg2Var;
            setLayoutManager(rg2Var);
        } else {
            rec recVar = new rec(this, i3, b2);
            recVar.O = new zla(this, recVar, b);
            this.f3 = recVar;
            setLayoutManager(recVar);
        }
        oec oecVar = new oec(this, context, i, i2, z, lhcVar, ysbVar);
        this.g3 = oecVar;
        setAdapter(oecVar);
        if (qhcVar != null) {
            setOnItemClickListener(new t1a(this, qhcVar, (byte) 18));
        }
        if (rhcVar != null) {
            setOnItemLongClickListener(new t1a(this, rhcVar, (byte) 19));
        }
        sec secVar = new sec(this);
        secVar.m = false;
        secVar.C = false;
        secVar.o(q53.h);
        secVar.n(350L);
        setItemAnimator(secVar);
    }

    public final void F1(boolean z) {
        if (this.k3 == z) {
            return;
        }
        this.k3 = z;
        this.g3.O = z;
        gl.e0(this, new km9(this, (byte) 23));
    }

    public final int G1(int i) {
        int i2 = 0;
        while (true) {
            oec oecVar = this.g3;
            if (i2 >= oecVar.E.size()) {
                return -1;
            }
            fdc G = oecVar.G(i2);
            if (G != null && G.d == i) {
                return i2;
            }
            i2++;
        }
    }

    public final View H1(int i) {
        int i2 = 0;
        while (true) {
            oec oecVar = this.g3;
            if (i2 >= oecVar.E.size()) {
                i2 = -1;
                break;
            }
            fdc G = oecVar.G(i2);
            if (G != null && G.d == i) {
                break;
            }
            i2++;
        }
        return Y0(i2);
    }

    public final View I1(Object obj) {
        int i = 0;
        while (true) {
            oec oecVar = this.g3;
            if (i >= oecVar.E.size()) {
                i = -1;
                break;
            }
            fdc G = oecVar.G(i);
            if (G != null && G.H == obj) {
                break;
            }
            i++;
        }
        return Y0(i);
    }

    public boolean J1() {
        return false;
    }

    public final void K1(lhc lhcVar, boolean z) {
        this.j3 = z;
        ox5 ox5Var = new ox5(new c20(this, (byte) 8));
        this.h3 = ox5Var;
        ox5Var.h(this);
        this.g3.N = lhcVar;
    }

    @Override // tb9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!g1()) {
            oec oecVar = this.g3;
            ArrayList arrayList = oecVar.H;
            for (int i = 0; i < arrayList.size(); i++) {
                lec lecVar = (lec) arrayList.get(i);
                int i2 = lecVar.b;
                if (i2 >= 0) {
                    int i3 = lecVar.a;
                    int v0 = ctb.v0(oecVar.n ? ctb.h5 : ctb.d6, oecVar.x);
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
        b86 b86Var = this.f3;
        if (b86Var instanceof x84) {
            return ((x84) b86Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.m3 = z;
    }

    public void setSpanCount(int i) {
        b86 b86Var = this.f3;
        if (b86Var instanceof x84) {
            ((x84) b86Var).x1(i);
            return;
        }
        if (b86Var == null || i == -1) {
            return;
        }
        getContext();
        rec recVar = new rec(this, i, (byte) 1);
        recVar.O = new zla(this, recVar, (byte) 2);
        this.f3 = recVar;
        setLayoutManager(recVar);
    }

    @Override // tb9
    public final void y1(int i, float f, boolean z) {
        z1(new l22(this, (byte) 11), new rb((byte) 13), i, f, z);
    }

    public void L1() {
    }

    public void M1() {
    }

    public void N1(yc9 yc9Var) {
    }

    public void O1(yc9 yc9Var) {
    }

    public void P1(yc9 yc9Var) {
    }

    public void Q1() {
    }

    public tec(Context context, int i, int i2, boolean z, lhc lhcVar, qhc qhcVar, rhc rhcVar, ysb ysbVar) {
        this(context, i, i2, z, lhcVar, qhcVar, rhcVar, ysbVar, -1, 1);
    }

    public tec(e eVar, lhc lhcVar, qhc qhcVar, rhc rhcVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, lhcVar, qhcVar, rhcVar, eVar.getResourceProvider());
    }
}
