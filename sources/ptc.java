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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class ptc extends un9 {
    public bi6 i3;
    public final jtc j3;
    public j76 k3;
    public boolean l3;
    public boolean m3;
    public boolean n3;
    public vo9 o3;
    public boolean p3;

    public ptc(Context context, int i, int i2, boolean z, vwc vwcVar, axc axcVar, bxc bxcVar, z6c z6cVar, int i3, int i4) {
        super(context, z6cVar);
        this.p3 = true;
        byte b = 0;
        if (i3 == -1) {
            bk2 bk2Var = new bk2(this, i4);
            this.i3 = bk2Var;
            setLayoutManager(bk2Var);
        } else {
            mtc mtcVar = new mtc(this, i3, b);
            mtcVar.O = new ntc(this, mtcVar, b);
            this.i3 = mtcVar;
            setLayoutManager(mtcVar);
        }
        jtc jtcVar = new jtc(this, context, i, i2, z, vwcVar, z6cVar);
        this.j3 = jtcVar;
        setAdapter(jtcVar);
        if (axcVar != null) {
            setOnItemClickListener(new l8a((Object) this, (Object) axcVar, (byte) 23));
        }
        if (bxcVar != null) {
            setOnItemLongClickListener(new l8a((Object) this, (Object) bxcVar, (byte) 24));
        }
        otc otcVar = new otc(this);
        otcVar.m = false;
        otcVar.C = false;
        otcVar.o(k93.h);
        otcVar.n(350L);
        setItemAnimator(otcVar);
    }

    @Override // un9
    public final void A1(int i, float f, boolean z) {
        B1(new a52(this, (byte) 12), new vb((byte) 13), i, f, z);
    }

    public final void I1(boolean z) {
        if (this.n3 == z) {
            return;
        }
        this.n3 = z;
        this.j3.R = z;
        cn.e0(this, new yw9(this, (byte) 27));
    }

    public final int J1(int i) {
        int i2 = 0;
        while (true) {
            jtc jtcVar = this.j3;
            if (i2 >= jtcVar.H.size()) {
                return -1;
            }
            yrc G = jtcVar.G(i2);
            if (G != null && G.d == i) {
                return i2;
            }
            i2++;
        }
    }

    public final View K1(int i) {
        int i2 = 0;
        while (true) {
            jtc jtcVar = this.j3;
            if (i2 >= jtcVar.H.size()) {
                i2 = -1;
                break;
            }
            yrc G = jtcVar.G(i2);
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
            jtc jtcVar = this.j3;
            if (i >= jtcVar.H.size()) {
                i = -1;
                break;
            }
            yrc G = jtcVar.G(i);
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

    public final void N1(vwc vwcVar, boolean z) {
        this.m3 = z;
        j76 j76Var = new j76(new k40(this, (byte) 8));
        this.k3 = j76Var;
        j76Var.h(this);
        this.j3.Q = vwcVar;
    }

    @Override // un9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!h1()) {
            jtc jtcVar = this.j3;
            ArrayList arrayList = jtcVar.K;
            for (int i = 0; i < arrayList.size(); i++) {
                gtc gtcVar = (gtc) arrayList.get(i);
                int i2 = gtcVar.b;
                if (i2 >= 0) {
                    int i3 = gtcVar.a;
                    int u0 = d7c.u0(jtcVar.n ? d7c.b5 : d7c.X5, jtcVar.x);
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
        bi6 bi6Var = this.i3;
        if (bi6Var instanceof bf4) {
            return ((bf4) bi6Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.p3 = z;
    }

    public void setSpanCount(int i) {
        bi6 bi6Var = this.i3;
        if (bi6Var instanceof bf4) {
            ((bf4) bi6Var).x1(i);
            return;
        }
        if (bi6Var == null || i == -1) {
            return;
        }
        getContext();
        byte b = 1;
        mtc mtcVar = new mtc(this, i, b);
        mtcVar.O = new ntc(this, mtcVar, b);
        this.i3 = mtcVar;
        setLayoutManager(mtcVar);
    }

    public void O1() {
    }

    public void P1() {
    }

    public void T1() {
    }

    public void Q1(vo9 vo9Var) {
    }

    public void R1(vo9 vo9Var) {
    }

    public void S1(vo9 vo9Var) {
    }

    public ptc(Context context, int i, int i2, boolean z, vwc vwcVar, axc axcVar, bxc bxcVar, z6c z6cVar) {
        this(context, i, i2, z, vwcVar, axcVar, bxcVar, z6cVar, -1, 1);
    }

    public ptc(e eVar, vwc vwcVar, axc axcVar, bxc bxcVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, vwcVar, axcVar, bxcVar, eVar.getResourceProvider());
    }
}
