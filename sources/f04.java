// default package

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class f04 extends s04 {
    public final /* synthetic */ e I0;
    public final /* synthetic */ boolean J0;
    public final /* synthetic */ d24 K0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f04(d24 d24Var, Context context, ave aveVar, e eVar, boolean z) {
        super(d24Var, context, aveVar);
        this.K0 = d24Var;
        this.I0 = eVar;
        this.J0 = z;
    }

    @Override // qu9
    public final void j() {
        ey9 ey9Var = this.K0.G0;
        if (ey9Var != null) {
            ey9Var.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qu9
    public final void o(int i, int i2) {
        d24 d24Var = this.K0;
        zq3 zq3Var = d24Var.i2;
        int i3 = d24Var.I1;
        int i4 = i - i3;
        int i5 = i2 - i3;
        int i6 = d24Var.g1;
        ut6 e0 = ut6.e0(i6);
        ArrayList arrayList = d24Var.h1;
        arrayList.add(i5, (jpd) arrayList.remove(i4));
        Collections.sort(e0.u0(0), new l01(this, (byte) 4));
        ArrayList arrayList2 = d24Var.H2;
        if (arrayList2 != null) {
            arrayList2.clear();
            d24Var.H2.addAll(arrayList);
        }
        d24Var.B();
        pm.r(zq3Var);
        pm.i3(zq3Var, 1500L);
        ut6 e02 = ut6.e0(i6);
        e02.b0[0] = ut6.t(e02.K[0]);
        vde vdeVar = new vde();
        vdeVar.masks = false;
        vdeVar.emojis = false;
        for (int i7 = d24Var.i0; i7 < arrayList.size(); i7 = zlg.f(i7, 1, ((jpd) arrayList.get(i7)).set.id, vdeVar.order)) {
        }
        byte b = 2;
        ConnectionsManager.getInstance(i6).sendRequest(vdeVar, new gf1(b));
        jq7.f(i6).k(jq7.z0, 0, Boolean.TRUE);
        d24Var.X(true);
        if (yda.V) {
            yda.P();
            e eVar = this.I0;
            if (eVar != null) {
                d41.b0(eVar).L(R.raw.filter_reorder, md6.M0(2131751260, null), md6.M0(2131751259, null), md6.N0("Settings"), new qh0(eVar, b)).j();
                return;
            }
            FrameLayout frameLayout = d24Var.r;
            if (frameLayout != null) {
                new d41(frameLayout, d24Var.d2).I(R.raw.filter_reorder, md6.M0(2131751260, null), md6.M0(2131751259, null)).j();
            }
        }
    }

    @Override // qu9
    public final void p() {
        d24 d24Var = this.K0;
        d24Var.Y();
        ey9 ey9Var = d24Var.G0;
        if (ey9Var != null) {
            ey9Var.invalidate();
        }
        invalidate();
        i14 i14Var = d24Var.x1;
        if (i14Var != null) {
            i14Var.Y1();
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
