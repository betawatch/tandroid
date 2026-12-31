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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class pgf extends rb9 {
    public l86 i3;
    public final kgf j3;
    public cy5 k3;
    public boolean l3;
    public boolean m3;
    public boolean n3;
    public rc9 o3;
    public boolean p3;

    public pgf(Context context, int i, int i2, boolean z, rjf rjfVar, wjf wjfVar, xjf xjfVar, wue wueVar, int i3, int i4) {
        super(context, wueVar);
        byte b = 1;
        this.p3 = true;
        byte b2 = 0;
        if (i3 == -1) {
            wf2 wf2Var = new wf2(this, i4);
            this.i3 = wf2Var;
            setLayoutManager(wf2Var);
        } else {
            ngf ngfVar = new ngf(this, i3, b2);
            ngfVar.O = new xja(this, ngfVar, b);
            this.i3 = ngfVar;
            setLayoutManager(ngfVar);
        }
        kgf kgfVar = new kgf(this, context, i, i2, z, rjfVar, wueVar);
        this.j3 = kgfVar;
        setAdapter(kgfVar);
        if (wjfVar != null) {
            setOnItemClickListener(new zs9((Object) this, (Object) wjfVar, (byte) 24));
        }
        if (xjfVar != null) {
            setOnItemLongClickListener(new zs9((Object) this, (Object) xjfVar, (byte) 25));
        }
        ogf ogfVar = new ogf(this);
        ogfVar.m = false;
        ogfVar.C = false;
        ogfVar.o(t43.h);
        ogfVar.n(350L);
        setItemAnimator(ogfVar);
    }

    @Override // rb9
    public final void A1(int i, float f, boolean z) {
        B1(new u12(this, (byte) 12), new vb((byte) 13), i, f, z);
    }

    public final void I1(boolean z) {
        if (this.n3 == z) {
            return;
        }
        this.n3 = z;
        this.j3.R = z;
        pm.e0(this, new pk9(this, (byte) 27));
    }

    public final int J1(int i) {
        int i2 = 0;
        while (true) {
            kgf kgfVar = this.j3;
            if (i2 >= kgfVar.H.size()) {
                return -1;
            }
            aff G = kgfVar.G(i2);
            if (G != null && G.d == i) {
                return i2;
            }
            i2++;
        }
    }

    public final View K1(int i) {
        int i2 = 0;
        while (true) {
            kgf kgfVar = this.j3;
            if (i2 >= kgfVar.H.size()) {
                i2 = -1;
                break;
            }
            aff G = kgfVar.G(i2);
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
            kgf kgfVar = this.j3;
            if (i >= kgfVar.H.size()) {
                i = -1;
                break;
            }
            aff G = kgfVar.G(i);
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

    public final void N1(rjf rjfVar, boolean z) {
        this.m3 = z;
        cy5 cy5Var = new cy5(new o30(this, (byte) 8));
        this.k3 = cy5Var;
        cy5Var.h(this);
        this.j3.Q = rjfVar;
    }

    @Override // rb9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!h1()) {
            kgf kgfVar = this.j3;
            ArrayList arrayList = kgfVar.K;
            for (int i = 0; i < arrayList.size(); i++) {
                hgf hgfVar = (hgf) arrayList.get(i);
                int i2 = hgfVar.b;
                if (i2 >= 0) {
                    int i3 = hgfVar.a;
                    int u0 = ave.u0(kgfVar.n ? ave.b5 : ave.X5, kgfVar.x);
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
        l86 l86Var = this.i3;
        if (l86Var instanceof h94) {
            return ((h94) l86Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.p3 = z;
    }

    public void setSpanCount(int i) {
        l86 l86Var = this.i3;
        if (l86Var instanceof h94) {
            ((h94) l86Var).x1(i);
            return;
        }
        if (l86Var == null || i == -1) {
            return;
        }
        getContext();
        ngf ngfVar = new ngf(this, i, (byte) 1);
        ngfVar.O = new xja(this, ngfVar, (byte) 2);
        this.i3 = ngfVar;
        setLayoutManager(ngfVar);
    }

    public void O1() {
    }

    public void P1() {
    }

    public void T1() {
    }

    public void Q1(rc9 rc9Var) {
    }

    public void R1(rc9 rc9Var) {
    }

    public void S1(rc9 rc9Var) {
    }

    public pgf(Context context, int i, int i2, boolean z, rjf rjfVar, wjf wjfVar, xjf xjfVar, wue wueVar) {
        this(context, i, i2, z, rjfVar, wjfVar, xjfVar, wueVar, -1, 1);
    }

    public pgf(e eVar, rjf rjfVar, wjf wjfVar, xjf xjfVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, rjfVar, wjfVar, xjfVar, eVar.getResourceProvider());
    }
}
