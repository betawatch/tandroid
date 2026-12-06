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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class mhc extends ce9 {
    public l96 g3;
    public final hhc h3;
    public yy5 i3;
    public boolean j3;
    public boolean k3;
    public boolean l3;
    public ef9 m3;
    public boolean n3;

    public mhc(Context context, int i, int i2, boolean z, fkc fkcVar, kkc kkcVar, lkc lkcVar, nvb nvbVar, int i3, int i4) {
        super(context, nvbVar);
        byte b = 1;
        this.n3 = true;
        byte b2 = 0;
        if (i3 == -1) {
            jh2 jh2Var = new jh2(this, i4);
            this.g3 = jh2Var;
            setLayoutManager(jh2Var);
        } else {
            khc khcVar = new khc(this, i3, b2);
            khcVar.O = new joa(this, khcVar, b);
            this.g3 = khcVar;
            setLayoutManager(khcVar);
        }
        hhc hhcVar = new hhc(this, context, i, i2, z, fkcVar, nvbVar);
        this.h3 = hhcVar;
        setAdapter(hhcVar);
        if (kkcVar != null) {
            setOnItemClickListener(new b7a(this, kkcVar, (byte) 18));
        }
        if (lkcVar != null) {
            setOnItemLongClickListener(new b7a(this, lkcVar, (byte) 19));
        }
        lhc lhcVar = new lhc(this);
        lhcVar.m = false;
        lhcVar.C = false;
        lhcVar.o(n63.h);
        lhcVar.n(350L);
        setItemAnimator(lhcVar);
    }

    public final void G1(boolean z) {
        if (this.l3 == z) {
            return;
        }
        this.l3 = z;
        this.h3.O = z;
        ul.e0(this, new ax9(this, (byte) 22));
    }

    public final int H1(int i) {
        int i2 = 0;
        while (true) {
            hhc hhcVar = this.h3;
            if (i2 >= hhcVar.E.size()) {
                return -1;
            }
            yfc G = hhcVar.G(i2);
            if (G != null && G.d == i) {
                return i2;
            }
            i2++;
        }
    }

    public final View I1(int i) {
        int i2 = 0;
        while (true) {
            hhc hhcVar = this.h3;
            if (i2 >= hhcVar.E.size()) {
                i2 = -1;
                break;
            }
            yfc G = hhcVar.G(i2);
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
            hhc hhcVar = this.h3;
            if (i >= hhcVar.E.size()) {
                i = -1;
                break;
            }
            yfc G = hhcVar.G(i);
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

    public final void L1(fkc fkcVar, boolean z) {
        this.k3 = z;
        yy5 yy5Var = new yy5(new v20(this, (byte) 8));
        this.i3 = yy5Var;
        yy5Var.h(this);
        this.h3.N = fkcVar;
    }

    @Override // ce9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!g1()) {
            hhc hhcVar = this.h3;
            ArrayList arrayList = hhcVar.H;
            for (int i = 0; i < arrayList.size(); i++) {
                ehc ehcVar = (ehc) arrayList.get(i);
                int i2 = ehcVar.b;
                if (i2 >= 0) {
                    int i3 = ehcVar.a;
                    int w0 = svb.w0(hhcVar.n ? svb.h5 : svb.d6, hhcVar.x);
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
        l96 l96Var = this.g3;
        if (l96Var instanceof v94) {
            return ((v94) l96Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.n3 = z;
    }

    public void setSpanCount(int i) {
        l96 l96Var = this.g3;
        if (l96Var instanceof v94) {
            ((v94) l96Var).x1(i);
            return;
        }
        if (l96Var == null || i == -1) {
            return;
        }
        getContext();
        khc khcVar = new khc(this, i, (byte) 1);
        khcVar.O = new joa(this, khcVar, (byte) 2);
        this.g3 = khcVar;
        setLayoutManager(khcVar);
    }

    @Override // ce9
    public final void z1(int i, float f, boolean z) {
        A1(new d32(this, (byte) 11), new ub((byte) 13), i, f, z);
    }

    public void M1() {
    }

    public void N1() {
    }

    public void O1(ef9 ef9Var) {
    }

    public void P1(ef9 ef9Var) {
    }

    public void Q1(ef9 ef9Var) {
    }

    public void R1() {
    }

    public mhc(Context context, int i, int i2, boolean z, fkc fkcVar, kkc kkcVar, lkc lkcVar, nvb nvbVar) {
        this(context, i, i2, z, fkcVar, kkcVar, lkcVar, nvbVar, -1, 1);
    }

    public mhc(e eVar, fkc fkcVar, kkc kkcVar, lkc lkcVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, fkcVar, kkcVar, lkcVar, eVar.getResourceProvider());
    }
}
