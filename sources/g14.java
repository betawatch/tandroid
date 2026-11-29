// default package

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class g14 extends b24 {
    public final /* synthetic */ e F0;
    public final /* synthetic */ boolean G0;
    public final /* synthetic */ t34 H0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g14(t34 t34Var, Context context, wqb wqbVar, e eVar, boolean z) {
        super(t34Var, context, wqbVar);
        this.H0 = t34Var;
        this.F0 = eVar;
        this.G0 = z;
    }

    @Override // px9
    public final void j() {
        h14 h14Var = this.H0.D0;
        if (h14Var != null) {
            h14Var.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // px9
    public final void o(int i, int i2) {
        byte b;
        t34 t34Var = this.H0;
        e14 e14Var = t34Var.g2;
        int i3 = t34Var.F1;
        int i4 = i - i3;
        int i5 = i2 - i3;
        int i6 = t34Var.d1;
        iu6 d0 = iu6.d0(i6);
        ArrayList arrayList = t34Var.e1;
        arrayList.add(i5, (TLRPC.TL_messages_stickerSet) arrayList.remove(i4));
        byte b2 = 0;
        Collections.sort(d0.t0(0), new j01(this, (byte) 3));
        ArrayList arrayList2 = t34Var.F2;
        if (arrayList2 != null) {
            arrayList2.clear();
            t34Var.F2.addAll(arrayList);
        }
        t34Var.C();
        hm.r(e14Var);
        hm.d3(e14Var, 1500L);
        iu6 d02 = iu6.d0(i6);
        d02.Y[0] = iu6.s(d02.H[0]);
        TLRPC.TL_messages_reorderStickerSets tL_messages_reorderStickerSets = new TLRPC.TL_messages_reorderStickerSets();
        tL_messages_reorderStickerSets.masks = false;
        tL_messages_reorderStickerSets.emojis = false;
        int i7 = t34Var.f0;
        while (true) {
            b = 1;
            if (i7 >= arrayList.size()) {
                break;
            } else {
                i7 = m2f.c(i7, 1, ((TLRPC.TL_messages_stickerSet) arrayList.get(i7)).set.id, tL_messages_reorderStickerSets.order);
            }
        }
        ConnectionsManager.getInstance(i6).sendRequest(tL_messages_reorderStickerSets, new dg2(b2));
        op7.f(i6).k(op7.x0, 0, Boolean.TRUE);
        t34Var.Y(true);
        if (rha.W) {
            rha.N();
            e eVar = this.F0;
            if (eVar != null) {
                d41.b0(eVar).L(R.raw.filter_reorder, nd6.M0(2131751270, null), nd6.M0(2131751269, null), nd6.N0("Settings"), new bx1(eVar, b)).j();
                return;
            }
            FrameLayout frameLayout = t34Var.r;
            if (frameLayout != null) {
                new d41(frameLayout, t34Var.a2).I(R.raw.filter_reorder, nd6.M0(2131751270, null), nd6.M0(2131751269, null)).j();
            }
        }
    }

    @Override // px9
    public final void p() {
        t34 t34Var = this.H0;
        t34Var.Z();
        h14 h14Var = t34Var.D0;
        if (h14Var != null) {
            h14Var.invalidate();
        }
        invalidate();
        u24 u24Var = t34Var.u1;
        if (u24Var != null) {
            u24Var.t();
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            if (this.G0) {
                return;
            }
            this.H0.y0.invalidate();
        }
    }
}
