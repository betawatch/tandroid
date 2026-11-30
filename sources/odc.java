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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class odc extends ra9 {
    public e76 f3;
    public final jdc g3;
    public pw5 h3;
    public boolean i3;
    public boolean j3;
    public boolean k3;
    public ub9 l3;
    public boolean m3;

    public odc(Context context, int i, int i2, boolean z, ggc ggcVar, lgc lgcVar, mgc mgcVar, trb trbVar, int i3, int i4) {
        super(context, trbVar);
        byte b = 1;
        this.m3 = true;
        byte b2 = 0;
        if (i3 == -1) {
            yf2 yf2Var = new yf2(this, i4);
            this.f3 = yf2Var;
            setLayoutManager(yf2Var);
        } else {
            mdc mdcVar = new mdc(this, i3, b2);
            mdcVar.O = new tka(this, mdcVar, b);
            this.f3 = mdcVar;
            setLayoutManager(mdcVar);
        }
        jdc jdcVar = new jdc(this, context, i, i2, z, ggcVar, trbVar);
        this.g3 = jdcVar;
        setAdapter(jdcVar);
        if (lgcVar != null) {
            setOnItemClickListener(new r0a(this, lgcVar, (byte) 18));
        }
        if (mgcVar != null) {
            setOnItemLongClickListener(new r0a(this, mgcVar, (byte) 19));
        }
        ndc ndcVar = new ndc(this);
        ndcVar.m = false;
        ndcVar.C = false;
        ndcVar.o(v43.h);
        ndcVar.n(350L);
        setItemAnimator(ndcVar);
    }

    public final void C1(boolean z) {
        if (this.k3 == z) {
            return;
        }
        this.k3 = z;
        this.g3.O = z;
        hl.e0(this, new hl9(this, (byte) 23));
    }

    public final int D1(int i) {
        int i2 = 0;
        while (true) {
            jdc jdcVar = this.g3;
            if (i2 >= jdcVar.E.size()) {
                return -1;
            }
            acc G = jdcVar.G(i2);
            if (G != null && G.d == i) {
                return i2;
            }
            i2++;
        }
    }

    public final View E1(int i) {
        int i2 = 0;
        while (true) {
            jdc jdcVar = this.g3;
            if (i2 >= jdcVar.E.size()) {
                i2 = -1;
                break;
            }
            acc G = jdcVar.G(i2);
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
            jdc jdcVar = this.g3;
            if (i >= jdcVar.E.size()) {
                i = -1;
                break;
            }
            acc G = jdcVar.G(i);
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

    public final void H1(ggc ggcVar, boolean z) {
        this.j3 = z;
        pw5 pw5Var = new pw5(new r10(this, (byte) 8));
        this.h3 = pw5Var;
        pw5Var.h(this);
        this.g3.N = ggcVar;
    }

    @Override // ra9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!f1()) {
            jdc jdcVar = this.g3;
            ArrayList arrayList = jdcVar.H;
            for (int i = 0; i < arrayList.size(); i++) {
                gdc gdcVar = (gdc) arrayList.get(i);
                int i2 = gdcVar.b;
                if (i2 >= 0) {
                    int i3 = gdcVar.a;
                    int v0 = xrb.v0(jdcVar.n ? xrb.h5 : xrb.d6, jdcVar.x);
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
        e76 e76Var = this.f3;
        if (e76Var instanceof b84) {
            return ((b84) e76Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.m3 = z;
    }

    public void setSpanCount(int i) {
        e76 e76Var = this.f3;
        if (e76Var instanceof b84) {
            ((b84) e76Var).x1(i);
            return;
        }
        if (e76Var == null || i == -1) {
            return;
        }
        getContext();
        mdc mdcVar = new mdc(this, i, (byte) 1);
        mdcVar.O = new tka(this, mdcVar, (byte) 2);
        this.f3 = mdcVar;
        setLayoutManager(mdcVar);
    }

    @Override // ra9
    public final void v1(int i, float f, boolean z) {
        w1(new u12(this, (byte) 11), new sb((byte) 13), i, f, z);
    }

    public void I1() {
    }

    public void J1() {
    }

    public void K1(ub9 ub9Var) {
    }

    public void L1(ub9 ub9Var) {
    }

    public void M1(ub9 ub9Var) {
    }

    public void N1() {
    }

    public odc(Context context, int i, int i2, boolean z, ggc ggcVar, lgc lgcVar, mgc mgcVar, trb trbVar) {
        this(context, i, i2, z, ggcVar, lgcVar, mgcVar, trbVar, -1, 1);
    }

    public odc(e eVar, ggc ggcVar, lgc lgcVar, mgc mgcVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, ggcVar, lgcVar, mgcVar, eVar.getResourceProvider());
    }
}
