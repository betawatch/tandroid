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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class qce extends pn9 {
    public vh6 i3;
    public final kce j3;
    public c76 k3;
    public boolean l3;
    public boolean m3;
    public boolean n3;
    public qo9 o3;
    public boolean p3;

    public qce(Context context, int i, int i2, boolean z, xfe xfeVar, cge cgeVar, dge dgeVar, bqd bqdVar, int i3, int i4) {
        super(context, bqdVar);
        this.p3 = true;
        byte b = 0;
        if (i3 == -1) {
            tj2 tj2Var = new tj2(this, i4);
            this.i3 = tj2Var;
            setLayoutManager(tj2Var);
        } else {
            nce nceVar = new nce(this, i3, b);
            nceVar.O = new oce(this, nceVar, b);
            this.i3 = nceVar;
            setLayoutManager(nceVar);
        }
        kce kceVar = new kce(this, context, i, i2, z, xfeVar, bqdVar);
        this.j3 = kceVar;
        setAdapter(kceVar);
        if (cgeVar != null) {
            setOnItemClickListener(new m5a((Object) this, (Object) cgeVar, (byte) 24));
        }
        if (dgeVar != null) {
            setOnItemLongClickListener(new m5a((Object) this, (Object) dgeVar, (byte) 25));
        }
        pce pceVar = new pce(this);
        pceVar.m = false;
        pceVar.C = false;
        pceVar.o(c93.h);
        pceVar.n(350L);
        setItemAnimator(pceVar);
    }

    @Override // pn9
    public final void A1(int i, float f, boolean z) {
        B1(new u42(this, (byte) 12), new vb((byte) 13), i, f, z);
    }

    public final void I1(boolean z) {
        if (this.n3 == z) {
            return;
        }
        this.n3 = z;
        this.j3.R = z;
        an.e0(this, new sw9(this, (byte) 27));
    }

    public final int J1(int i) {
        int i2 = 0;
        while (true) {
            kce kceVar = this.j3;
            if (i2 >= kceVar.H.size()) {
                return -1;
            }
            zae G = kceVar.G(i2);
            if (G != null && G.d == i) {
                return i2;
            }
            i2++;
        }
    }

    public final View K1(int i) {
        int i2 = 0;
        while (true) {
            kce kceVar = this.j3;
            if (i2 >= kceVar.H.size()) {
                i2 = -1;
                break;
            }
            zae G = kceVar.G(i2);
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
            kce kceVar = this.j3;
            if (i >= kceVar.H.size()) {
                i = -1;
                break;
            }
            zae G = kceVar.G(i);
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

    public final void N1(xfe xfeVar, boolean z) {
        this.m3 = z;
        c76 c76Var = new c76(new i40(this, (byte) 8));
        this.k3 = c76Var;
        c76Var.h(this);
        this.j3.Q = xfeVar;
    }

    @Override // pn9, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!h1()) {
            kce kceVar = this.j3;
            ArrayList arrayList = kceVar.K;
            for (int i = 0; i < arrayList.size(); i++) {
                hce hceVar = (hce) arrayList.get(i);
                int i2 = hceVar.b;
                if (i2 >= 0) {
                    int i3 = hceVar.a;
                    int u0 = fqd.u0(kceVar.n ? fqd.b5 : fqd.X5, kceVar.x);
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
        vh6 vh6Var = this.i3;
        if (vh6Var instanceof ve4) {
            return ((ve4) vh6Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.p3 = z;
    }

    public void setSpanCount(int i) {
        vh6 vh6Var = this.i3;
        if (vh6Var instanceof ve4) {
            ((ve4) vh6Var).x1(i);
            return;
        }
        if (vh6Var == null || i == -1) {
            return;
        }
        getContext();
        byte b = 1;
        nce nceVar = new nce(this, i, b);
        nceVar.O = new oce(this, nceVar, b);
        this.i3 = nceVar;
        setLayoutManager(nceVar);
    }

    public void O1() {
    }

    public void P1() {
    }

    public void T1() {
    }

    public void Q1(qo9 qo9Var) {
    }

    public void R1(qo9 qo9Var) {
    }

    public void S1(qo9 qo9Var) {
    }

    public qce(Context context, int i, int i2, boolean z, xfe xfeVar, cge cgeVar, dge dgeVar, bqd bqdVar) {
        this(context, i, i2, z, xfeVar, cgeVar, dgeVar, bqdVar, -1, 1);
    }

    public qce(e eVar, xfe xfeVar, cge cgeVar, dge dgeVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, xfeVar, cgeVar, dgeVar, eVar.getResourceProvider());
    }
}
