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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public class qfc extends mc9 {
    public w86 f3;
    public final lfc g3;
    public jy5 h3;
    public boolean i3;
    public boolean j3;
    public boolean k3;
    public pd9 l3;
    public boolean m3;

    public qfc(Context context, int i, int i2, boolean z, jic jicVar, oic oicVar, pic picVar, stb stbVar, int i3, int i4) {
        super(context, stbVar);
        byte b = 1;
        this.m3 = true;
        byte b2 = 0;
        if (i3 == -1) {
            fh2 fh2Var = new fh2(this, i4);
            this.f3 = fh2Var;
            setLayoutManager(fh2Var);
        } else {
            ofc ofcVar = new ofc(this, i3, b2);
            ofcVar.O = new pma(this, ofcVar, b);
            this.f3 = ofcVar;
            setLayoutManager(ofcVar);
        }
        lfc lfcVar = new lfc(this, context, i, i2, z, jicVar, stbVar);
        this.g3 = lfcVar;
        setAdapter(lfcVar);
        if (oicVar != null) {
            setOnItemClickListener(new k2a(this, oicVar, (byte) 18));
        }
        if (picVar != null) {
            setOnItemLongClickListener(new k2a(this, picVar, (byte) 19));
        }
        pfc pfcVar = new pfc(this);
        pfcVar.m = false;
        pfcVar.C = false;
        pfcVar.o(k63.h);
        pfcVar.n(350L);
        setItemAnimator(pfcVar);
    }

    public final void G1(boolean z) {
        if (this.k3 == z) {
            return;
        }
        this.k3 = z;
        this.g3.O = z;
        pl.e0(this, new bn9(this, (byte) 23));
    }

    public final int H1(int i) {
        int i2 = 0;
        while (true) {
            lfc lfcVar = this.g3;
            if (i2 >= lfcVar.E.size()) {
                return -1;
            }
            cec G = lfcVar.G(i2);
            if (G != null && G.d == i) {
                return i2;
            }
            i2++;
        }
    }

    public final View I1(int i) {
        int i2 = 0;
        while (true) {
            lfc lfcVar = this.g3;
            if (i2 >= lfcVar.E.size()) {
                i2 = -1;
                break;
            }
            cec G = lfcVar.G(i2);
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
            lfc lfcVar = this.g3;
            if (i >= lfcVar.E.size()) {
                i = -1;
                break;
            }
            cec G = lfcVar.G(i);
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

    public final void L1(jic jicVar, boolean z) {
        this.j3 = z;
        jy5 jy5Var = new jy5(new q20(this, (byte) 8));
        this.h3 = jy5Var;
        jy5Var.h(this);
        this.g3.N = jicVar;
    }

    @Override // mc9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!g1()) {
            lfc lfcVar = this.g3;
            ArrayList arrayList = lfcVar.H;
            for (int i = 0; i < arrayList.size(); i++) {
                ifc ifcVar = (ifc) arrayList.get(i);
                int i2 = ifcVar.b;
                if (i2 >= 0) {
                    int i3 = ifcVar.a;
                    int v0 = wtb.v0(lfcVar.n ? wtb.h5 : wtb.d6, lfcVar.x);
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
        w86 w86Var = this.f3;
        if (w86Var instanceof s94) {
            return ((s94) w86Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.m3 = z;
    }

    public void setSpanCount(int i) {
        w86 w86Var = this.f3;
        if (w86Var instanceof s94) {
            ((s94) w86Var).x1(i);
            return;
        }
        if (w86Var == null || i == -1) {
            return;
        }
        getContext();
        ofc ofcVar = new ofc(this, i, (byte) 1);
        ofcVar.O = new pma(this, ofcVar, (byte) 2);
        this.f3 = ofcVar;
        setLayoutManager(ofcVar);
    }

    @Override // mc9
    public final void z1(int i, float f, boolean z) {
        A1(new z22(this, (byte) 11), new sb((byte) 13), i, f, z);
    }

    public void M1() {
    }

    public void N1() {
    }

    public void O1(pd9 pd9Var) {
    }

    public void P1(pd9 pd9Var) {
    }

    public void Q1(pd9 pd9Var) {
    }

    public void R1() {
    }

    public qfc(Context context, int i, int i2, boolean z, jic jicVar, oic oicVar, pic picVar, stb stbVar) {
        this(context, i, i2, z, jicVar, oicVar, picVar, stbVar, -1, 1);
    }

    public qfc(e eVar, jic jicVar, oic oicVar, pic picVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, jicVar, oicVar, picVar, eVar.getResourceProvider());
    }
}
