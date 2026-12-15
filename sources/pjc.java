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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class pjc extends ag9 {
    public lb6 g3;
    public final kjc h3;
    public w06 i3;
    public boolean j3;
    public boolean k3;
    public boolean l3;
    public bh9 m3;
    public boolean n3;

    public pjc(Context context, int i, int i2, boolean z, jmc jmcVar, omc omcVar, pmc pmcVar, rxb rxbVar, int i3, int i4) {
        super(context, rxbVar);
        byte b = 1;
        this.n3 = true;
        byte b2 = 0;
        if (i3 == -1) {
            wh2 wh2Var = new wh2(this, i4);
            this.g3 = wh2Var;
            setLayoutManager(wh2Var);
        } else {
            njc njcVar = new njc(this, i3, b2);
            njcVar.O = new gqa(this, njcVar, b);
            this.g3 = njcVar;
            setLayoutManager(njcVar);
        }
        kjc kjcVar = new kjc(this, context, i, i2, z, jmcVar, rxbVar);
        this.h3 = kjcVar;
        setAdapter(kjcVar);
        if (omcVar != null) {
            setOnItemClickListener(new u0a(this, omcVar, (byte) 21));
        }
        if (pmcVar != null) {
            setOnItemLongClickListener(new u0a(this, pmcVar, (byte) 22));
        }
        ojc ojcVar = new ojc(this);
        ojcVar.m = false;
        ojcVar.C = false;
        ojcVar.o(f73.h);
        ojcVar.n(350L);
        setItemAnimator(ojcVar);
    }

    public final void G1(boolean z) {
        if (this.l3 == z) {
            return;
        }
        this.l3 = z;
        this.h3.O = z;
        bm.e0(this, new kq9(this, (byte) 24));
    }

    public final int H1(int i) {
        int i2 = 0;
        while (true) {
            kjc kjcVar = this.h3;
            if (i2 >= kjcVar.E.size()) {
                return -1;
            }
            zhc G = kjcVar.G(i2);
            if (G != null && G.d == i) {
                return i2;
            }
            i2++;
        }
    }

    public final View I1(int i) {
        int i2 = 0;
        while (true) {
            kjc kjcVar = this.h3;
            if (i2 >= kjcVar.E.size()) {
                i2 = -1;
                break;
            }
            zhc G = kjcVar.G(i2);
            if (G != null && G.d == i) {
                break;
            }
            i2++;
        }
        return a1(i2);
    }

    public final View J1(Object obj) {
        int i = 0;
        while (true) {
            kjc kjcVar = this.h3;
            if (i >= kjcVar.E.size()) {
                i = -1;
                break;
            }
            zhc G = kjcVar.G(i);
            if (G != null && G.H == obj) {
                break;
            }
            i++;
        }
        return a1(i);
    }

    public boolean K1() {
        return false;
    }

    public final void L1(jmc jmcVar, boolean z) {
        this.k3 = z;
        w06 w06Var = new w06(new z20(this, (byte) 8));
        this.i3 = w06Var;
        w06Var.h(this);
        this.h3.N = jmcVar;
    }

    @Override // ag9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!g1()) {
            kjc kjcVar = this.h3;
            ArrayList arrayList = kjcVar.H;
            for (int i = 0; i < arrayList.size(); i++) {
                hjc hjcVar = (hjc) arrayList.get(i);
                int i2 = hjcVar.b;
                if (i2 >= 0) {
                    int i3 = hjcVar.a;
                    int u0 = vxb.u0(kjcVar.n ? vxb.b5 : vxb.X5, kjcVar.x);
                    if (i2 >= i3 && i3 >= 0 && i2 >= 0) {
                        int i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        int i5 = TLObject.FLAG_31;
                        for (int i6 = 0; i6 < getChildCount(); i6++) {
                            View childAt = getChildAt(i6);
                            if (childAt != null) {
                                int T = RecyclerView.T(childAt);
                                int top = childAt.getTop();
                                if (T >= i3 && T <= i2) {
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
        lb6 lb6Var = this.g3;
        if (lb6Var instanceof ma4) {
            return ((ma4) lb6Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.n3 = z;
    }

    public void setSpanCount(int i) {
        lb6 lb6Var = this.g3;
        if (lb6Var instanceof ma4) {
            ((ma4) lb6Var).x1(i);
            return;
        }
        if (lb6Var == null || i == -1) {
            return;
        }
        getContext();
        njc njcVar = new njc(this, i, (byte) 1);
        njcVar.O = new gqa(this, njcVar, (byte) 2);
        this.g3 = njcVar;
        setLayoutManager(njcVar);
    }

    @Override // ag9
    public final void z1(int i, float f, boolean z) {
        A1(new d32(this, (byte) 12), new vb((byte) 13), i, f, z);
    }

    public void M1() {
    }

    public void N1() {
    }

    public void O1(bh9 bh9Var) {
    }

    public void P1(bh9 bh9Var) {
    }

    public void Q1(bh9 bh9Var) {
    }

    public void R1() {
    }

    public pjc(Context context, int i, int i2, boolean z, jmc jmcVar, omc omcVar, pmc pmcVar, rxb rxbVar) {
        this(context, i, i2, z, jmcVar, omcVar, pmcVar, rxbVar, -1, 1);
    }

    public pjc(e eVar, jmc jmcVar, omc omcVar, pmc pmcVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, jmcVar, omcVar, pmcVar, eVar.getResourceProvider());
    }
}
