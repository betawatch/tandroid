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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class fhc extends td9 {
    public g96 f3;
    public final ahc g3;
    public ty5 h3;
    public boolean i3;
    public boolean j3;
    public boolean k3;
    public ue9 l3;
    public boolean m3;

    public fhc(Context context, int i, int i2, boolean z, yjc yjcVar, dkc dkcVar, ekc ekcVar, hvb hvbVar, int i3, int i4) {
        super(context, hvbVar);
        byte b = 1;
        this.m3 = true;
        byte b2 = 0;
        if (i3 == -1) {
            eh2 eh2Var = new eh2(this, i4);
            this.f3 = eh2Var;
            setLayoutManager(eh2Var);
        } else {
            dhc dhcVar = new dhc(this, i3, b2);
            dhcVar.O = new xna(this, dhcVar, b);
            this.f3 = dhcVar;
            setLayoutManager(dhcVar);
        }
        ahc ahcVar = new ahc(this, context, i, i2, z, yjcVar, hvbVar);
        this.g3 = ahcVar;
        setAdapter(ahcVar);
        if (dkcVar != null) {
            setOnItemClickListener(new q3a(this, dkcVar, (byte) 18));
        }
        if (ekcVar != null) {
            setOnItemLongClickListener(new q3a(this, ekcVar, (byte) 19));
        }
        ehc ehcVar = new ehc(this);
        ehcVar.m = false;
        ehcVar.C = false;
        ehcVar.o(j63.h);
        ehcVar.n(350L);
        setItemAnimator(ehcVar);
    }

    public final void F1(boolean z) {
        if (this.k3 == z) {
            return;
        }
        this.k3 = z;
        this.g3.O = z;
        pl.e0(this, new pw9(this, (byte) 22));
    }

    public final int G1(int i) {
        int i2 = 0;
        while (true) {
            ahc ahcVar = this.g3;
            if (i2 >= ahcVar.E.size()) {
                return -1;
            }
            rfc G = ahcVar.G(i2);
            if (G != null && G.d == i) {
                return i2;
            }
            i2++;
        }
    }

    public final View H1(int i) {
        int i2 = 0;
        while (true) {
            ahc ahcVar = this.g3;
            if (i2 >= ahcVar.E.size()) {
                i2 = -1;
                break;
            }
            rfc G = ahcVar.G(i2);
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
            ahc ahcVar = this.g3;
            if (i >= ahcVar.E.size()) {
                i = -1;
                break;
            }
            rfc G = ahcVar.G(i);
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

    public final void K1(yjc yjcVar, boolean z) {
        this.j3 = z;
        ty5 ty5Var = new ty5(new q20(this, (byte) 8));
        this.h3 = ty5Var;
        ty5Var.h(this);
        this.g3.N = yjcVar;
    }

    @Override // td9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!f1()) {
            ahc ahcVar = this.g3;
            ArrayList arrayList = ahcVar.H;
            for (int i = 0; i < arrayList.size(); i++) {
                xgc xgcVar = (xgc) arrayList.get(i);
                int i2 = xgcVar.b;
                if (i2 >= 0) {
                    int i3 = xgcVar.a;
                    int v0 = lvb.v0(ahcVar.n ? lvb.h5 : lvb.d6, ahcVar.x);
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
        g96 g96Var = this.f3;
        if (g96Var instanceof r94) {
            return ((r94) g96Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.m3 = z;
    }

    public void setSpanCount(int i) {
        g96 g96Var = this.f3;
        if (g96Var instanceof r94) {
            ((r94) g96Var).x1(i);
            return;
        }
        if (g96Var == null || i == -1) {
            return;
        }
        getContext();
        dhc dhcVar = new dhc(this, i, (byte) 1);
        dhcVar.O = new xna(this, dhcVar, (byte) 2);
        this.f3 = dhcVar;
        setLayoutManager(dhcVar);
    }

    @Override // td9
    public final void y1(int i, float f, boolean z) {
        z1(new y22(this, (byte) 11), new sb((byte) 13), i, f, z);
    }

    public void L1() {
    }

    public void M1() {
    }

    public void N1(ue9 ue9Var) {
    }

    public void O1(ue9 ue9Var) {
    }

    public void P1(ue9 ue9Var) {
    }

    public void Q1() {
    }

    public fhc(Context context, int i, int i2, boolean z, yjc yjcVar, dkc dkcVar, ekc ekcVar, hvb hvbVar) {
        this(context, i, i2, z, yjcVar, dkcVar, ekcVar, hvbVar, -1, 1);
    }

    public fhc(e eVar, yjc yjcVar, dkc dkcVar, ekc ekcVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, yjcVar, dkcVar, ekcVar, eVar.getResourceProvider());
    }
}
