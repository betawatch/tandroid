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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class scc extends u99 {
    public v66 f3;
    public final ncc g3;
    public hw5 h3;
    public boolean i3;
    public boolean j3;
    public boolean k3;
    public xa9 l3;
    public boolean m3;

    public scc(Context context, int i, int i2, boolean z, kfc kfcVar, pfc pfcVar, qfc qfcVar, wqb wqbVar, int i3, int i4) {
        super(context, wqbVar);
        byte b = 1;
        this.m3 = true;
        byte b2 = 0;
        if (i3 == -1) {
            ug2 ug2Var = new ug2(this, i4);
            this.f3 = ug2Var;
            setLayoutManager(ug2Var);
        } else {
            qcc qccVar = new qcc(this, i3, b2);
            qccVar.O = new uja(this, qccVar, b);
            this.f3 = qccVar;
            setLayoutManager(qccVar);
        }
        ncc nccVar = new ncc(this, context, i, i2, z, kfcVar, wqbVar);
        this.g3 = nccVar;
        setAdapter(nccVar);
        if (pfcVar != null) {
            setOnItemClickListener(new sz9(this, pfcVar, (byte) 18));
        }
        if (qfcVar != null) {
            setOnItemLongClickListener(new sz9(this, qfcVar, (byte) 19));
        }
        rcc rccVar = new rcc(this);
        rccVar.m = false;
        rccVar.C = false;
        rccVar.o(r53.h);
        rccVar.n(350L);
        setItemAnimator(rccVar);
    }

    public final void B1(boolean z) {
        if (this.k3 == z) {
            return;
        }
        this.k3 = z;
        this.g3.O = z;
        hm.d0(this, new kk9(this, (byte) 23));
    }

    public final int C1(int i) {
        int i2 = 0;
        while (true) {
            ncc nccVar = this.g3;
            if (i2 >= nccVar.E.size()) {
                return -1;
            }
            ebc G = nccVar.G(i2);
            if (G != null && G.d == i) {
                return i2;
            }
            i2++;
        }
    }

    public final View D1(int i) {
        int i2 = 0;
        while (true) {
            ncc nccVar = this.g3;
            if (i2 >= nccVar.E.size()) {
                i2 = -1;
                break;
            }
            ebc G = nccVar.G(i2);
            if (G != null && G.d == i) {
                break;
            }
            i2++;
        }
        return W0(i2);
    }

    public final View E1(Object obj) {
        int i = 0;
        while (true) {
            ncc nccVar = this.g3;
            if (i >= nccVar.E.size()) {
                i = -1;
                break;
            }
            ebc G = nccVar.G(i);
            if (G != null && G.H == obj) {
                break;
            }
            i++;
        }
        return W0(i);
    }

    public boolean F1() {
        return false;
    }

    public final void G1(kfc kfcVar, boolean z) {
        this.j3 = z;
        hw5 hw5Var = new hw5(new r20(this, (byte) 8));
        this.h3 = hw5Var;
        hw5Var.h(this);
        this.g3.N = kfcVar;
    }

    @Override // u99, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!e1()) {
            ncc nccVar = this.g3;
            ArrayList arrayList = nccVar.H;
            for (int i = 0; i < arrayList.size(); i++) {
                kcc kccVar = (kcc) arrayList.get(i);
                int i2 = kccVar.b;
                if (i2 >= 0) {
                    int i3 = kccVar.a;
                    int v0 = brb.v0(nccVar.n ? brb.h5 : brb.d6, nccVar.x);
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
        v66 v66Var = this.f3;
        if (v66Var instanceof t84) {
            return ((t84) v66Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.m3 = z;
    }

    public void setSpanCount(int i) {
        v66 v66Var = this.f3;
        if (v66Var instanceof t84) {
            ((t84) v66Var).x1(i);
            return;
        }
        if (v66Var == null || i == -1) {
            return;
        }
        getContext();
        qcc qccVar = new qcc(this, i, (byte) 1);
        qccVar.O = new uja(this, qccVar, (byte) 2);
        this.f3 = qccVar;
        setLayoutManager(qccVar);
    }

    @Override // u99
    public final void u1(int i, float f, boolean z) {
        v1(new q22(this, (byte) 11), new sb((byte) 13), i, f, z);
    }

    public void H1() {
    }

    public void I1() {
    }

    public void M1() {
    }

    public void J1(xa9 xa9Var) {
    }

    public void K1(xa9 xa9Var) {
    }

    public void L1(xa9 xa9Var) {
    }

    public scc(Context context, int i, int i2, boolean z, kfc kfcVar, pfc pfcVar, qfc qfcVar, wqb wqbVar) {
        this(context, i, i2, z, kfcVar, pfcVar, qfcVar, wqbVar, -1, 1);
    }

    public scc(e eVar, kfc kfcVar, pfc pfcVar, qfc qfcVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, kfcVar, pfcVar, qfcVar, eVar.getResourceProvider());
    }
}
