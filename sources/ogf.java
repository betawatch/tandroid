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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class ogf extends a89 {
    public h66 i3;
    public final jgf j3;
    public zv5 k3;
    public boolean l3;
    public boolean m3;
    public boolean n3;
    public z89 o3;
    public boolean p3;

    public ogf(Context context, int i, int i2, boolean z, qjf qjfVar, vjf vjfVar, wjf wjfVar, ave aveVar, int i3, int i4) {
        super(context, aveVar);
        byte b = 1;
        this.p3 = true;
        byte b2 = 0;
        if (i3 == -1) {
            bf2 bf2Var = new bf2(this, i4);
            this.i3 = bf2Var;
            setLayoutManager(bf2Var);
        } else {
            mgf mgfVar = new mgf(this, i3, b2);
            mgfVar.O = new hfa(this, mgfVar, b);
            this.i3 = mgfVar;
            setLayoutManager(mgfVar);
        }
        jgf jgfVar = new jgf(this, context, i, i2, z, qjfVar, aveVar);
        this.j3 = jgfVar;
        setAdapter(jgfVar);
        if (vjfVar != null) {
            setOnItemClickListener(new qo9((Object) this, (Object) vjfVar, (byte) 24));
        }
        if (wjfVar != null) {
            setOnItemLongClickListener(new qo9((Object) this, (Object) wjfVar, (byte) 25));
        }
        ngf ngfVar = new ngf(this);
        ngfVar.m = false;
        ngfVar.C = false;
        ngfVar.o(q33.h);
        ngfVar.n(350L);
        setItemAnimator(ngfVar);
    }

    @Override // a89
    public final void A1(int i, float f, boolean z) {
        B1(new h12(this, (byte) 12), new vb((byte) 13), i, f, z);
    }

    public final void I1(boolean z) {
        if (this.n3 == z) {
            return;
        }
        this.n3 = z;
        this.j3.R = z;
        pm.e0(this, new tg9(this, (byte) 27));
    }

    public final int J1(int i) {
        int i2 = 0;
        while (true) {
            jgf jgfVar = this.j3;
            if (i2 >= jgfVar.H.size()) {
                return -1;
            }
            zef G = jgfVar.G(i2);
            if (G != null && G.d == i) {
                return i2;
            }
            i2++;
        }
    }

    public final View K1(int i) {
        int i2 = 0;
        while (true) {
            jgf jgfVar = this.j3;
            if (i2 >= jgfVar.H.size()) {
                i2 = -1;
                break;
            }
            zef G = jgfVar.G(i2);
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
            jgf jgfVar = this.j3;
            if (i >= jgfVar.H.size()) {
                i = -1;
                break;
            }
            zef G = jgfVar.G(i);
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

    public final void N1(qjf qjfVar, boolean z) {
        this.m3 = z;
        zv5 zv5Var = new zv5(new n30(this, (byte) 8));
        this.k3 = zv5Var;
        zv5Var.h(this);
        this.j3.Q = qjfVar;
    }

    @Override // a89, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!h1()) {
            jgf jgfVar = this.j3;
            ArrayList arrayList = jgfVar.K;
            for (int i = 0; i < arrayList.size(); i++) {
                ggf ggfVar = (ggf) arrayList.get(i);
                int i2 = ggfVar.b;
                if (i2 >= 0) {
                    int i3 = ggfVar.a;
                    int u0 = eve.u0(jgfVar.n ? eve.b5 : eve.X5, jgfVar.x);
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
        h66 h66Var = this.i3;
        if (h66Var instanceof p74) {
            return ((p74) h66Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.p3 = z;
    }

    public void setSpanCount(int i) {
        h66 h66Var = this.i3;
        if (h66Var instanceof p74) {
            ((p74) h66Var).x1(i);
            return;
        }
        if (h66Var == null || i == -1) {
            return;
        }
        getContext();
        mgf mgfVar = new mgf(this, i, (byte) 1);
        mgfVar.O = new hfa(this, mgfVar, (byte) 2);
        this.i3 = mgfVar;
        setLayoutManager(mgfVar);
    }

    public void O1() {
    }

    public void P1() {
    }

    public void T1() {
    }

    public void Q1(z89 z89Var) {
    }

    public void R1(z89 z89Var) {
    }

    public void S1(z89 z89Var) {
    }

    public ogf(Context context, int i, int i2, boolean z, qjf qjfVar, vjf vjfVar, wjf wjfVar, ave aveVar) {
        this(context, i, i2, z, qjfVar, vjfVar, wjfVar, aveVar, -1, 1);
    }

    public ogf(e eVar, qjf qjfVar, vjf vjfVar, wjf wjfVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, qjfVar, vjfVar, wjfVar, eVar.getResourceProvider());
    }
}
