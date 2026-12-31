// default package

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class v14 extends j24 {
    public final /* synthetic */ e I0;
    public final /* synthetic */ boolean J0;
    public final /* synthetic */ w34 K0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v14(w34 w34Var, Context context, wue wueVar, e eVar, boolean z) {
        super(w34Var, context, wueVar);
        this.K0 = w34Var;
        this.I0 = eVar;
        this.J0 = z;
    }

    @Override // yy9
    public final void j() {
        o2a o2aVar = this.K0.G0;
        if (o2aVar != null) {
            o2aVar.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yy9
    public final void o(int i, int i2) {
        w34 w34Var = this.K0;
        bt3 bt3Var = w34Var.i2;
        int i3 = w34Var.I1;
        int i4 = i - i3;
        int i5 = i2 - i3;
        int i6 = w34Var.g1;
        cw6 e0 = cw6.e0(i6);
        ArrayList arrayList = w34Var.h1;
        arrayList.add(i5, (dpd) arrayList.remove(i4));
        Collections.sort(e0.u0(0), new q01(this, (byte) 4));
        ArrayList arrayList2 = w34Var.H2;
        if (arrayList2 != null) {
            arrayList2.clear();
            w34Var.H2.addAll(arrayList);
        }
        w34Var.B();
        pm.r(bt3Var);
        pm.i3(bt3Var, 1500L);
        cw6 e02 = cw6.e0(i6);
        e02.b0[0] = cw6.t(e02.K[0]);
        pde pdeVar = new pde();
        pdeVar.masks = false;
        pdeVar.emojis = false;
        for (int i7 = w34Var.i0; i7 < arrayList.size(); i7 = emg.f(i7, 1, ((dpd) arrayList.get(i7)).set.id, pdeVar.order)) {
        }
        byte b = 2;
        ConnectionsManager.getInstance(i6).sendRequest(pdeVar, new mf1(b));
        ws7.f(i6).k(ws7.z0, 0, Boolean.TRUE);
        w34Var.X(true);
        if (oia.V) {
            oia.P();
            e eVar = this.I0;
            if (eVar != null) {
                j41.b0(eVar).L(R.raw.filter_reorder, rf6.M0(2131751260, null), rf6.M0(2131751259, null), rf6.N0("Settings"), new rh0(eVar, b)).j();
                return;
            }
            FrameLayout frameLayout = w34Var.r;
            if (frameLayout != null) {
                new j41(frameLayout, w34Var.d2).I(R.raw.filter_reorder, rf6.M0(2131751260, null), rf6.M0(2131751259, null)).j();
            }
        }
    }

    @Override // yy9
    public final void p() {
        w34 w34Var = this.K0;
        w34Var.Y();
        o2a o2aVar = w34Var.G0;
        if (o2aVar != null) {
            o2aVar.invalidate();
        }
        invalidate();
        a34 a34Var = w34Var.x1;
        if (a34Var != null) {
            a34Var.r();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            if (this.J0) {
                return;
            }
            this.K0.B0.invalidate();
        }
    }
}
