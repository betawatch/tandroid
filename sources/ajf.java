// default package

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ajf extends sz0 {
    public final zif R1;
    public kgf S1;
    public final poa T1;
    public final p35 U1;
    public boolean V1;

    public ajf(zif zifVar) {
        super(1, 0, zifVar.f, (Context) zifVar.a, false);
        this.R1 = zifVar;
        this.t1 = 0.3f;
        p0(ave.U6);
        pm.F2(this.n1);
        this.u1 = false;
        byte b = 24;
        xh0 xh0Var = new xh0(this.Y0, new i9b(this, b));
        rb9 rb9Var = this.m1;
        int i = this.v0;
        rb9Var.setPadding(i, 0, i, pm.n);
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnScrollListener(new pma(this, (byte) 19));
        this.m1.addOnLayoutChangeListener(new ml1(this, (byte) 13));
        this.m1.setOnItemClickListener(new k0(this, zifVar, b));
        poa poaVar = new poa(zifVar.a, this.K0);
        this.T1 = poaVar;
        poaVar.setBackButtonImage(R.drawable.ic_ab_back);
        poaVar.setTitle(rf6.M0(2131750429, null));
        poaVar.setActionBarMenuOnItemClick(new u4f(this, (byte) 7));
        xh0Var.j((FrameLayout) this.b, this.m1, poaVar, this.K0);
        int i2 = this.v0;
        pm.A3(poaVar, i2, 0, i2, 0);
        p35 b2 = xh0Var.b(poaVar);
        this.U1 = b2;
        poaVar.setBackground(b2);
        this.Y0.i(this.b);
        this.S1.O(false);
    }

    @Override // sz0
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(rb9Var, getContext(), this.a, 0, false, new j2b(this, (byte) 13), this.K0);
        this.S1 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override // sz0
    public final CharSequence E0() {
        return rf6.M0(2131750429, null);
    }

    @Override // sy0
    public final int J() {
        return pm.n;
    }

    @Override // sz0
    public final void N0(Canvas canvas, View view) {
        U0();
        super.N0(canvas, view);
    }

    public final void U0() {
        rb9 rb9Var = this.m1;
        float height = rb9Var.getChildCount() == 0 ? rb9Var.getHeight() : 0.0f;
        int i = 0;
        while (true) {
            if (i >= rb9Var.getChildCount()) {
                break;
            }
            View childAt = rb9Var.getChildAt(i);
            if (RecyclerView.U(childAt) == 1) {
                height = childAt.getY() + rb9Var.getY();
                break;
            }
            i++;
        }
        float max = Math.max(0.0f, height - pm.m);
        this.T1.setTranslationY(max);
        this.U1.setAlpha((int) (Utilities.l(1.0f - (max / pm.M(24.0f))) * 255.0f));
    }

    @Override // sy0
    public final void W(Configuration configuration) {
        this.S1.O(false);
    }
}
