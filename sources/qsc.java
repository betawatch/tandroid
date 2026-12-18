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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class qsc extends bn9 {
    public ug6 j3;
    public final ksc k3;
    public e66 l3;
    public boolean m3;
    public boolean n3;
    public boolean o3;
    public co9 p3;
    public boolean q3;

    public qsc(Context context, int i, int i2, boolean z, rvc rvcVar, wvc wvcVar, xvc xvcVar, f6c f6cVar, int i3, int i4) {
        super(context, f6cVar);
        this.q3 = true;
        byte b = 0;
        if (i3 == -1) {
            zi2 zi2Var = new zi2(this, i4);
            this.j3 = zi2Var;
            setLayoutManager(zi2Var);
        } else {
            nsc nscVar = new nsc(this, i3, b);
            nscVar.O = new osc(this, nscVar, b);
            this.j3 = nscVar;
            setLayoutManager(nscVar);
        }
        ksc kscVar = new ksc(this, context, i, i2, z, rvcVar, f6cVar);
        this.k3 = kscVar;
        setAdapter(kscVar);
        if (wvcVar != null) {
            setOnItemClickListener(new g8a((Object) this, (Object) wvcVar, (byte) 23));
        }
        if (xvcVar != null) {
            setOnItemLongClickListener(new g8a((Object) this, (Object) xvcVar, (byte) 24));
        }
        psc pscVar = new psc(this);
        pscVar.m = false;
        pscVar.C = false;
        pscVar.o(i83.h);
        pscVar.n(350L);
        setItemAnimator(pscVar);
    }

    public final void G1(boolean z) {
        if (this.o3 == z) {
            return;
        }
        this.o3 = z;
        this.k3.R = z;
        cm.e0(this, new nx9(this, (byte) 24));
    }

    public final int H1(int i) {
        int i2 = 0;
        while (true) {
            ksc kscVar = this.k3;
            if (i2 >= kscVar.H.size()) {
                return -1;
            }
            zqc G = kscVar.G(i2);
            if (G != null && G.d == i) {
                return i2;
            }
            i2++;
        }
    }

    public final View I1(int i) {
        int i2 = 0;
        while (true) {
            ksc kscVar = this.k3;
            if (i2 >= kscVar.H.size()) {
                i2 = -1;
                break;
            }
            zqc G = kscVar.G(i2);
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
            ksc kscVar = this.k3;
            if (i >= kscVar.H.size()) {
                i = -1;
                break;
            }
            zqc G = kscVar.G(i);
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

    public final void L1(rvc rvcVar, boolean z) {
        this.n3 = z;
        e66 e66Var = new e66(new j30(this, (byte) 8));
        this.l3 = e66Var;
        e66Var.h(this);
        this.k3.Q = rvcVar;
    }

    @Override // bn9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!g1()) {
            ksc kscVar = this.k3;
            ArrayList arrayList = kscVar.K;
            for (int i = 0; i < arrayList.size(); i++) {
                hsc hscVar = (hsc) arrayList.get(i);
                int i2 = hscVar.b;
                if (i2 >= 0) {
                    int i3 = hscVar.a;
                    int u0 = j6c.u0(kscVar.n ? j6c.b5 : j6c.X5, kscVar.x);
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
        ug6 ug6Var = this.j3;
        if (ug6Var instanceof zd4) {
            return ((zd4) ug6Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.q3 = z;
    }

    public void setSpanCount(int i) {
        ug6 ug6Var = this.j3;
        if (ug6Var instanceof zd4) {
            ((zd4) ug6Var).x1(i);
            return;
        }
        if (ug6Var == null || i == -1) {
            return;
        }
        getContext();
        byte b = 1;
        nsc nscVar = new nsc(this, i, b);
        nscVar.O = new osc(this, nscVar, b);
        this.j3 = nscVar;
        setLayoutManager(nscVar);
    }

    @Override // bn9
    public final void z1(int i, float f, boolean z) {
        A1(new f42(this, (byte) 12), new vb((byte) 13), i, f, z);
    }

    public void M1() {
    }

    public void N1() {
    }

    public void R1() {
    }

    public void O1(co9 co9Var) {
    }

    public void P1(co9 co9Var) {
    }

    public void Q1(co9 co9Var) {
    }

    public qsc(Context context, int i, int i2, boolean z, rvc rvcVar, wvc wvcVar, xvc xvcVar, f6c f6cVar) {
        this(context, i, i2, z, rvcVar, wvcVar, xvcVar, f6cVar, -1, 1);
    }

    public qsc(e eVar, rvc rvcVar, wvc wvcVar, xvc xvcVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, rvcVar, wvcVar, xvcVar, eVar.getResourceProvider());
    }
}
