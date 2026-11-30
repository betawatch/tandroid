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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class hcc extends l99 {
    public a66 f3;
    public final ccc g3;
    public mv5 h3;
    public boolean i3;
    public boolean j3;
    public boolean k3;
    public na9 l3;
    public boolean m3;

    public hcc(Context context, int i, int i2, boolean z, zec zecVar, efc efcVar, ffc ffcVar, kqb kqbVar, int i3, int i4) {
        super(context, kqbVar);
        byte b = 1;
        this.m3 = true;
        byte b2 = 0;
        if (i3 == -1) {
            xf2 xf2Var = new xf2(this, i4);
            this.f3 = xf2Var;
            setLayoutManager(xf2Var);
        } else {
            fcc fccVar = new fcc(this, i3, b2);
            fccVar.O = new nja(this, fccVar, b);
            this.f3 = fccVar;
            setLayoutManager(fccVar);
        }
        ccc cccVar = new ccc(this, context, i, i2, z, zecVar, kqbVar);
        this.g3 = cccVar;
        setAdapter(cccVar);
        if (efcVar != null) {
            setOnItemClickListener(new kz9(this, efcVar, (byte) 18));
        }
        if (ffcVar != null) {
            setOnItemLongClickListener(new kz9(this, ffcVar, (byte) 19));
        }
        gcc gccVar = new gcc(this);
        gccVar.m = false;
        gccVar.C = false;
        gccVar.o(t43.h);
        gccVar.n(350L);
        setItemAnimator(gccVar);
    }

    public final void C1(boolean z) {
        if (this.k3 == z) {
            return;
        }
        this.k3 = z;
        this.g3.O = z;
        gl.e0(this, new ak9(this, (byte) 23));
    }

    public final int D1(int i) {
        int i2 = 0;
        while (true) {
            ccc cccVar = this.g3;
            if (i2 >= cccVar.E.size()) {
                return -1;
            }
            tac G = cccVar.G(i2);
            if (G != null && G.d == i) {
                return i2;
            }
            i2++;
        }
    }

    public final View E1(int i) {
        int i2 = 0;
        while (true) {
            ccc cccVar = this.g3;
            if (i2 >= cccVar.E.size()) {
                i2 = -1;
                break;
            }
            tac G = cccVar.G(i2);
            if (G != null && G.d == i) {
                break;
            }
            i2++;
        }
        return X0(i2);
    }

    public final View F1(Object obj) {
        int i = 0;
        while (true) {
            ccc cccVar = this.g3;
            if (i >= cccVar.E.size()) {
                i = -1;
                break;
            }
            tac G = cccVar.G(i);
            if (G != null && G.H == obj) {
                break;
            }
            i++;
        }
        return X0(i);
    }

    public boolean G1() {
        return false;
    }

    public final void H1(zec zecVar, boolean z) {
        this.j3 = z;
        mv5 mv5Var = new mv5(new r10(this, (byte) 8));
        this.h3 = mv5Var;
        mv5Var.h(this);
        this.g3.N = zecVar;
    }

    @Override // l99, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!f1()) {
            ccc cccVar = this.g3;
            ArrayList arrayList = cccVar.H;
            for (int i = 0; i < arrayList.size(); i++) {
                zbc zbcVar = (zbc) arrayList.get(i);
                int i2 = zbcVar.b;
                if (i2 >= 0) {
                    int i3 = zbcVar.a;
                    int v0 = pqb.v0(cccVar.n ? pqb.h5 : pqb.d6, cccVar.x);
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
        a66 a66Var = this.f3;
        if (a66Var instanceof z74) {
            return ((z74) a66Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.m3 = z;
    }

    public void setSpanCount(int i) {
        a66 a66Var = this.f3;
        if (a66Var instanceof z74) {
            ((z74) a66Var).x1(i);
            return;
        }
        if (a66Var == null || i == -1) {
            return;
        }
        getContext();
        fcc fccVar = new fcc(this, i, (byte) 1);
        fccVar.O = new nja(this, fccVar, (byte) 2);
        this.f3 = fccVar;
        setLayoutManager(fccVar);
    }

    @Override // l99
    public final void v1(int i, float f, boolean z) {
        w1(new u12(this, (byte) 11), new rb((byte) 13), i, f, z);
    }

    public void I1() {
    }

    public void J1() {
    }

    public void N1() {
    }

    public void K1(na9 na9Var) {
    }

    public void L1(na9 na9Var) {
    }

    public void M1(na9 na9Var) {
    }

    public hcc(Context context, int i, int i2, boolean z, zec zecVar, efc efcVar, ffc ffcVar, kqb kqbVar) {
        this(context, i, i2, z, zecVar, efcVar, ffcVar, kqbVar, -1, 1);
    }

    public hcc(e eVar, zec zecVar, efc efcVar, ffc ffcVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, zecVar, efcVar, ffcVar, eVar.getResourceProvider());
    }
}
