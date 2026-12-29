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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class l8f extends ch9 {
    public xb6 i3;
    public final f8f j3;
    public n16 k3;
    public boolean l3;
    public boolean m3;
    public boolean n3;
    public ci9 o3;
    public boolean p3;

    public l8f(Context context, int i, int i2, boolean z, nbf nbfVar, sbf sbfVar, tbf tbfVar, ule uleVar, int i3, int i4) {
        super(context, uleVar);
        byte b = 1;
        this.p3 = true;
        byte b2 = 0;
        if (i3 == -1) {
            jh2 jh2Var = new jh2(this, i4);
            this.i3 = jh2Var;
            setLayoutManager(jh2Var);
        } else {
            j8f j8fVar = new j8f(this, i3, b2);
            j8fVar.O = new jqa(this, j8fVar, b);
            this.i3 = j8fVar;
            setLayoutManager(j8fVar);
        }
        f8f f8fVar = new f8f(this, context, i, i2, z, nbfVar, uleVar);
        this.j3 = f8fVar;
        setAdapter(f8fVar);
        if (sbfVar != null) {
            setOnItemClickListener(new hv9((Object) this, (Object) sbfVar, (byte) 25));
        }
        if (tbfVar != null) {
            setOnItemLongClickListener(new hv9((Object) this, (Object) tbfVar, (byte) 26));
        }
        k8f k8fVar = new k8f(this);
        k8fVar.m = false;
        k8fVar.C = false;
        k8fVar.o(i63.h);
        k8fVar.n(350L);
        setItemAnimator(k8fVar);
    }

    @Override // ch9
    public final void A1(int i, float f, boolean z) {
        B1(new y22(this, (byte) 12), new tb((byte) 13), i, f, z);
    }

    public final void I1(boolean z) {
        if (this.n3 == z) {
            return;
        }
        this.n3 = z;
        this.j3.R = z;
        nm.e0(this, new fq9(this, (byte) 27));
    }

    public final int J1(int i) {
        int i2 = 0;
        while (true) {
            f8f f8fVar = this.j3;
            if (i2 >= f8fVar.H.size()) {
                return -1;
            }
            v6f G = f8fVar.G(i2);
            if (G != null && G.d == i) {
                return i2;
            }
            i2++;
        }
    }

    public final View K1(int i) {
        int i2 = 0;
        while (true) {
            f8f f8fVar = this.j3;
            if (i2 >= f8fVar.H.size()) {
                i2 = -1;
                break;
            }
            v6f G = f8fVar.G(i2);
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
            f8f f8fVar = this.j3;
            if (i >= f8fVar.H.size()) {
                i = -1;
                break;
            }
            v6f G = f8fVar.G(i);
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

    public final void N1(nbf nbfVar, boolean z) {
        this.m3 = z;
        n16 n16Var = new n16(new t30(this, (byte) 8));
        this.k3 = n16Var;
        n16Var.h(this);
        this.j3.Q = nbfVar;
    }

    @Override // ch9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!h1()) {
            f8f f8fVar = this.j3;
            ArrayList arrayList = f8fVar.K;
            for (int i = 0; i < arrayList.size(); i++) {
                c8f c8fVar = (c8f) arrayList.get(i);
                int i2 = c8fVar.b;
                if (i2 >= 0) {
                    int i3 = c8fVar.a;
                    int u0 = yle.u0(f8fVar.n ? yle.b5 : yle.X5, f8fVar.x);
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
        xb6 xb6Var = this.i3;
        if (xb6Var instanceof ib4) {
            return ((ib4) xb6Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.p3 = z;
    }

    public void setSpanCount(int i) {
        xb6 xb6Var = this.i3;
        if (xb6Var instanceof ib4) {
            ((ib4) xb6Var).x1(i);
            return;
        }
        if (xb6Var == null || i == -1) {
            return;
        }
        getContext();
        j8f j8fVar = new j8f(this, i, (byte) 1);
        j8fVar.O = new jqa(this, j8fVar, (byte) 2);
        this.i3 = j8fVar;
        setLayoutManager(j8fVar);
    }

    public void O1() {
    }

    public void P1() {
    }

    public void T1() {
    }

    public void Q1(ci9 ci9Var) {
    }

    public void R1(ci9 ci9Var) {
    }

    public void S1(ci9 ci9Var) {
    }

    public l8f(Context context, int i, int i2, boolean z, nbf nbfVar, sbf sbfVar, tbf tbfVar, ule uleVar) {
        this(context, i, i2, z, nbfVar, sbfVar, tbfVar, uleVar, -1, 1);
    }

    public l8f(e eVar, nbf nbfVar, sbf sbfVar, tbf tbfVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, nbfVar, sbfVar, tbfVar, eVar.getResourceProvider());
    }
}
