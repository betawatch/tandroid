// default package

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ffe extends e11 {
    public final efe R1;
    public kce S1;
    public final o3b T1;
    public final ja5 U1;
    public boolean V1;

    public ffe(efe efeVar) {
        super(1, 0, efeVar.f, (Context) efeVar.a, false);
        this.R1 = efeVar;
        this.t1 = 0.3f;
        q0(fqd.U6);
        an.F2(this.n1);
        this.u1 = false;
        wi0 wi0Var = new wi0(this.Y0, new tjd((Object) this, (byte) 18));
        pn9 pn9Var = this.m1;
        int i = this.v0;
        pn9Var.setPadding(i, 0, i, an.n);
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnScrollListener(new obb(this, (byte) 12));
        this.m1.addOnLayoutChangeListener(new on1(this, (byte) 13));
        this.m1.setOnItemClickListener(new k0(this, efeVar, (byte) 24));
        o3b o3bVar = new o3b(efeVar.a, this.K0);
        this.T1 = o3bVar;
        o3bVar.setBackButtonImage(R.drawable.ic_ab_back);
        o3bVar.setTitle(oo6.M0(2131750429, null));
        o3bVar.setActionBarMenuOnItemClick(new t39(this, (byte) 27));
        wi0Var.j((FrameLayout) this.b, this.m1, o3bVar, this.K0);
        int i2 = this.v0;
        an.A3(o3bVar, i2, 0, i2, 0);
        ja5 b = wi0Var.b(o3bVar);
        this.U1 = b;
        o3bVar.setBackground(b);
        this.Y0.i(this.b);
        this.S1.O(false);
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(pn9Var, getContext(), this.a, 0, false, new thb(this, (byte) 13), this.K0);
        this.S1 = kceVar;
        kceVar.r = false;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return oo6.M0(2131750429, null);
    }

    @Override // d01
    public final int J() {
        return an.n;
    }

    @Override // e11
    public final void N0(Canvas canvas, View view) {
        U0();
        super.N0(canvas, view);
    }

    public final void U0() {
        pn9 pn9Var = this.m1;
        float height = pn9Var.getChildCount() == 0 ? pn9Var.getHeight() : 0.0f;
        int i = 0;
        while (true) {
            if (i >= pn9Var.getChildCount()) {
                break;
            }
            View childAt = pn9Var.getChildAt(i);
            if (RecyclerView.U(childAt) == 1) {
                height = childAt.getY() + pn9Var.getY();
                break;
            }
            i++;
        }
        float max = Math.max(0.0f, height - an.m);
        this.T1.setTranslationY(max);
        this.U1.setAlpha((int) (Utilities.l(1.0f - (max / an.M(24.0f))) * 255.0f));
    }

    @Override // d01
    public final void W(Configuration configuration) {
        this.S1.O(false);
    }
}
