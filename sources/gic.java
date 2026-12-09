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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class gic extends hf9 {
    public ra6 g3;
    public final bic h3;
    public c06 i3;
    public boolean j3;
    public boolean k3;
    public boolean l3;
    public ig9 m3;
    public boolean n3;

    public gic(Context context, int i, int i2, boolean z, zkc zkcVar, elc elcVar, flc flcVar, iwb iwbVar, int i3, int i4) {
        super(context, iwbVar);
        byte b = 1;
        this.n3 = true;
        byte b2 = 0;
        if (i3 == -1) {
            nh2 nh2Var = new nh2(this, i4);
            this.g3 = nh2Var;
            setLayoutManager(nh2Var);
        } else {
            eic eicVar = new eic(this, i3, b2);
            eicVar.O = new epa(this, eicVar, b);
            this.g3 = eicVar;
            setLayoutManager(eicVar);
        }
        bic bicVar = new bic(this, context, i, i2, z, zkcVar, iwbVar);
        this.h3 = bicVar;
        setAdapter(bicVar);
        if (elcVar != null) {
            setOnItemClickListener(new v7a(this, elcVar, (byte) 18));
        }
        if (flcVar != null) {
            setOnItemLongClickListener(new v7a(this, flcVar, (byte) 19));
        }
        fic ficVar = new fic(this);
        ficVar.m = false;
        ficVar.C = false;
        ficVar.o(t63.h);
        ficVar.n(350L);
        setItemAnimator(ficVar);
    }

    public final void G1(boolean z) {
        if (this.l3 == z) {
            return;
        }
        this.l3 = z;
        this.h3.O = z;
        bm.e0(this, new xx9(this, (byte) 23));
    }

    public final int H1(int i) {
        int i2 = 0;
        while (true) {
            bic bicVar = this.h3;
            if (i2 >= bicVar.E.size()) {
                return -1;
            }
            sgc G = bicVar.G(i2);
            if (G != null && G.d == i) {
                return i2;
            }
            i2++;
        }
    }

    public final View I1(int i) {
        int i2 = 0;
        while (true) {
            bic bicVar = this.h3;
            if (i2 >= bicVar.E.size()) {
                i2 = -1;
                break;
            }
            sgc G = bicVar.G(i2);
            if (G != null && G.d == i) {
                break;
            }
            i2++;
        }
        return Z0(i2);
    }

    public final View J1(Object obj) {
        int i = 0;
        while (true) {
            bic bicVar = this.h3;
            if (i >= bicVar.E.size()) {
                i = -1;
                break;
            }
            sgc G = bicVar.G(i);
            if (G != null && G.H == obj) {
                break;
            }
            i++;
        }
        return Z0(i);
    }

    public boolean K1() {
        return false;
    }

    public final void L1(zkc zkcVar, boolean z) {
        this.k3 = z;
        c06 c06Var = new c06(new a30(this, (byte) 8));
        this.i3 = c06Var;
        c06Var.h(this);
        this.h3.N = zkcVar;
    }

    @Override // hf9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!g1()) {
            bic bicVar = this.h3;
            ArrayList arrayList = bicVar.H;
            for (int i = 0; i < arrayList.size(); i++) {
                yhc yhcVar = (yhc) arrayList.get(i);
                int i2 = yhcVar.b;
                if (i2 >= 0) {
                    int i3 = yhcVar.a;
                    int w0 = nwb.w0(bicVar.n ? nwb.h5 : nwb.d6, bicVar.x);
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
                            paint.setColor(w0);
                            canvas.drawRect(0.0f, i4, getWidth(), i5, this.t2);
                        }
                    }
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    public int getSpanCount() {
        ra6 ra6Var = this.g3;
        if (ra6Var instanceof z94) {
            return ((z94) ra6Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.n3 = z;
    }

    public void setSpanCount(int i) {
        ra6 ra6Var = this.g3;
        if (ra6Var instanceof z94) {
            ((z94) ra6Var).x1(i);
            return;
        }
        if (ra6Var == null || i == -1) {
            return;
        }
        getContext();
        eic eicVar = new eic(this, i, (byte) 1);
        eicVar.O = new epa(this, eicVar, (byte) 2);
        this.g3 = eicVar;
        setLayoutManager(eicVar);
    }

    @Override // hf9
    public final void z1(int i, float f, boolean z) {
        A1(new h32(this, (byte) 11), new vb((byte) 13), i, f, z);
    }

    public void M1() {
    }

    public void N1() {
    }

    public void O1(ig9 ig9Var) {
    }

    public void P1(ig9 ig9Var) {
    }

    public void Q1(ig9 ig9Var) {
    }

    public void R1() {
    }

    public gic(Context context, int i, int i2, boolean z, zkc zkcVar, elc elcVar, flc flcVar, iwb iwbVar) {
        this(context, i, i2, z, zkcVar, elcVar, flcVar, iwbVar, -1, 1);
    }

    public gic(e eVar, zkc zkcVar, elc elcVar, flc flcVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, zkcVar, elcVar, flcVar, eVar.getResourceProvider());
    }
}
