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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class t4f extends kf9 {
    public tb6 i3;
    public final o4f j3;
    public m16 k3;
    public boolean l3;
    public boolean m3;
    public boolean n3;
    public kg9 o3;
    public boolean p3;

    public t4f(Context context, int i, int i2, boolean z, w7f w7fVar, b8f b8fVar, c8f c8fVar, wie wieVar, int i3, int i4) {
        super(context, wieVar);
        byte b = 1;
        this.p3 = true;
        byte b2 = 0;
        if (i3 == -1) {
            ih2 ih2Var = new ih2(this, i4);
            this.i3 = ih2Var;
            setLayoutManager(ih2Var);
        } else {
            r4f r4fVar = new r4f(this, i3, b2);
            r4fVar.O = new qoa(this, r4fVar, b);
            this.i3 = r4fVar;
            setLayoutManager(r4fVar);
        }
        o4f o4fVar = new o4f(this, context, i, i2, z, w7fVar, wieVar);
        this.j3 = o4fVar;
        setAdapter(o4fVar);
        if (b8fVar != null) {
            setOnItemClickListener(new dx9((Object) this, (Object) b8fVar, (byte) 24));
        }
        if (c8fVar != null) {
            setOnItemLongClickListener(new dx9((Object) this, (Object) c8fVar, (byte) 25));
        }
        s4f s4fVar = new s4f(this);
        s4fVar.m = false;
        s4fVar.C = false;
        s4fVar.o(h63.h);
        s4fVar.n(350L);
        setItemAnimator(s4fVar);
    }

    @Override // kf9
    public final void A1(int i, float f, boolean z) {
        B1(new x22(this, (byte) 12), new tb((byte) 13), i, f, z);
    }

    public final void I1(boolean z) {
        if (this.n3 == z) {
            return;
        }
        this.n3 = z;
        this.j3.R = z;
        nm.e0(this, new mo9(this, (byte) 27));
    }

    public final int J1(int i) {
        int i2 = 0;
        while (true) {
            o4f o4fVar = this.j3;
            if (i2 >= o4fVar.H.size()) {
                return -1;
            }
            d3f G = o4fVar.G(i2);
            if (G != null && G.d == i) {
                return i2;
            }
            i2++;
        }
    }

    public final View K1(int i) {
        int i2 = 0;
        while (true) {
            o4f o4fVar = this.j3;
            if (i2 >= o4fVar.H.size()) {
                i2 = -1;
                break;
            }
            d3f G = o4fVar.G(i2);
            if (G != null && G.d == i) {
                break;
            }
            i2++;
        }
        return b1(i2);
    }

    public final View L1(Object obj) {
        int i = 0;
        while (true) {
            o4f o4fVar = this.j3;
            if (i >= o4fVar.H.size()) {
                i = -1;
                break;
            }
            d3f G = o4fVar.G(i);
            if (G != null && G.H == obj) {
                break;
            }
            i++;
        }
        return b1(i);
    }

    public boolean M1() {
        return false;
    }

    public final void N1(w7f w7fVar, boolean z) {
        this.m3 = z;
        m16 m16Var = new m16(new t30(this, (byte) 8));
        this.k3 = m16Var;
        m16Var.h(this);
        this.j3.Q = w7fVar;
    }

    @Override // kf9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!h1()) {
            o4f o4fVar = this.j3;
            ArrayList arrayList = o4fVar.K;
            for (int i = 0; i < arrayList.size(); i++) {
                l4f l4fVar = (l4f) arrayList.get(i);
                int i2 = l4fVar.b;
                if (i2 >= 0) {
                    int i3 = l4fVar.a;
                    int u0 = aje.u0(o4fVar.n ? aje.b5 : aje.X5, o4fVar.x);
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
                            Paint paint = this.w2;
                            if (paint == null) {
                                paint = new Paint(1);
                                this.w2 = paint;
                            }
                            paint.setColor(u0);
                            canvas.drawRect(0.0f, i4, getWidth(), i5, this.w2);
                        }
                    }
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    public int getSpanCount() {
        tb6 tb6Var = this.i3;
        if (tb6Var instanceof hb4) {
            return ((hb4) tb6Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.p3 = z;
    }

    public void setSpanCount(int i) {
        tb6 tb6Var = this.i3;
        if (tb6Var instanceof hb4) {
            ((hb4) tb6Var).x1(i);
            return;
        }
        if (tb6Var == null || i == -1) {
            return;
        }
        getContext();
        r4f r4fVar = new r4f(this, i, (byte) 1);
        r4fVar.O = new qoa(this, r4fVar, (byte) 2);
        this.i3 = r4fVar;
        setLayoutManager(r4fVar);
    }

    public void O1() {
    }

    public void P1() {
    }

    public void T1() {
    }

    public void Q1(kg9 kg9Var) {
    }

    public void R1(kg9 kg9Var) {
    }

    public void S1(kg9 kg9Var) {
    }

    public t4f(Context context, int i, int i2, boolean z, w7f w7fVar, b8f b8fVar, c8f c8fVar, wie wieVar) {
        this(context, i, i2, z, w7fVar, b8fVar, c8fVar, wieVar, -1, 1);
    }

    public t4f(e eVar, w7f w7fVar, b8f b8fVar, c8f c8fVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, w7fVar, b8fVar, c8fVar, eVar.getResourceProvider());
    }
}
