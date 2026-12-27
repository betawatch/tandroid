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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class cee extends oo9 {
    public xh6 i3;
    public final wde j3;
    public e76 k3;
    public boolean l3;
    public boolean m3;
    public boolean n3;
    public pp9 o3;
    public boolean p3;

    public cee(Context context, int i, int i2, boolean z, jhe jheVar, ohe oheVar, phe pheVar, krd krdVar, int i3, int i4) {
        super(context, krdVar);
        this.p3 = true;
        byte b = 0;
        if (i3 == -1) {
            uj2 uj2Var = new uj2(this, i4);
            this.i3 = uj2Var;
            setLayoutManager(uj2Var);
        } else {
            zde zdeVar = new zde(this, i3, b);
            zdeVar.O = new aee(this, zdeVar, b);
            this.i3 = zdeVar;
            setLayoutManager(zdeVar);
        }
        wde wdeVar = new wde(this, context, i, i2, z, jheVar, krdVar);
        this.j3 = wdeVar;
        setAdapter(wdeVar);
        if (oheVar != null) {
            setOnItemClickListener(new m6a((Object) this, (Object) oheVar, (byte) 24));
        }
        if (pheVar != null) {
            setOnItemLongClickListener(new m6a((Object) this, (Object) pheVar, (byte) 25));
        }
        bee beeVar = new bee(this);
        beeVar.m = false;
        beeVar.C = false;
        beeVar.o(d93.h);
        beeVar.n(350L);
        setItemAnimator(beeVar);
    }

    @Override // oo9
    public final void A1(int i, float f, boolean z) {
        B1(new v42(this, (byte) 12), new vb((byte) 13), i, f, z);
    }

    public final void I1(boolean z) {
        if (this.n3 == z) {
            return;
        }
        this.n3 = z;
        this.j3.R = z;
        an.e0(this, new rx9(this, (byte) 27));
    }

    public final int J1(int i) {
        int i2 = 0;
        while (true) {
            wde wdeVar = this.j3;
            if (i2 >= wdeVar.H.size()) {
                return -1;
            }
            lce G = wdeVar.G(i2);
            if (G != null && G.d == i) {
                return i2;
            }
            i2++;
        }
    }

    public final View K1(int i) {
        int i2 = 0;
        while (true) {
            wde wdeVar = this.j3;
            if (i2 >= wdeVar.H.size()) {
                i2 = -1;
                break;
            }
            lce G = wdeVar.G(i2);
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
            wde wdeVar = this.j3;
            if (i >= wdeVar.H.size()) {
                i = -1;
                break;
            }
            lce G = wdeVar.G(i);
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

    public final void N1(jhe jheVar, boolean z) {
        this.m3 = z;
        e76 e76Var = new e76(new i40(this, (byte) 8));
        this.k3 = e76Var;
        e76Var.h(this);
        this.j3.Q = jheVar;
    }

    @Override // oo9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!h1()) {
            wde wdeVar = this.j3;
            ArrayList arrayList = wdeVar.K;
            for (int i = 0; i < arrayList.size(); i++) {
                tde tdeVar = (tde) arrayList.get(i);
                int i2 = tdeVar.b;
                if (i2 >= 0) {
                    int i3 = tdeVar.a;
                    int u0 = ord.u0(wdeVar.n ? ord.b5 : ord.X5, wdeVar.x);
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
        xh6 xh6Var = this.i3;
        if (xh6Var instanceof we4) {
            return ((we4) xh6Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.p3 = z;
    }

    public void setSpanCount(int i) {
        xh6 xh6Var = this.i3;
        if (xh6Var instanceof we4) {
            ((we4) xh6Var).x1(i);
            return;
        }
        if (xh6Var == null || i == -1) {
            return;
        }
        getContext();
        byte b = 1;
        zde zdeVar = new zde(this, i, b);
        zdeVar.O = new aee(this, zdeVar, b);
        this.i3 = zdeVar;
        setLayoutManager(zdeVar);
    }

    public void O1() {
    }

    public void P1() {
    }

    public void T1() {
    }

    public void Q1(pp9 pp9Var) {
    }

    public void R1(pp9 pp9Var) {
    }

    public void S1(pp9 pp9Var) {
    }

    public cee(Context context, int i, int i2, boolean z, jhe jheVar, ohe oheVar, phe pheVar, krd krdVar) {
        this(context, i, i2, z, jheVar, oheVar, pheVar, krdVar, -1, 1);
    }

    public cee(e eVar, jhe jheVar, ohe oheVar, phe pheVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, jheVar, oheVar, pheVar, eVar.getResourceProvider());
    }
}
