// default package

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_reorderStickerSets;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class b34 extends w34 {
    public final /* synthetic */ e F0;
    public final /* synthetic */ boolean G0;
    public final /* synthetic */ n54 H0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b34(n54 n54Var, Context context, k0c k0cVar, e eVar, boolean z) {
        super(n54Var, context, k0cVar);
        this.H0 = n54Var;
        this.F0 = eVar;
        this.G0 = z;
    }

    @Override // r5a
    public final void j() {
        c34 c34Var = this.H0.D0;
        if (c34Var != null) {
            c34Var.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r5a
    public final void o(int i, int i2) {
        n54 n54Var = this.H0;
        gx3 gx3Var = n54Var.f2;
        int i3 = n54Var.F1;
        int i4 = i - i3;
        int i5 = i2 - i3;
        int i6 = n54Var.d1;
        uz6 e0 = uz6.e0(i6);
        ArrayList arrayList = n54Var.e1;
        arrayList.add(i5, (TLRPC.TL_messages_stickerSet) arrayList.remove(i4));
        byte b = 0;
        Collections.sort(e0.u0(0), new p01(this, (byte) 4));
        ArrayList arrayList2 = n54Var.E2;
        if (arrayList2 != null) {
            arrayList2.clear();
            n54Var.E2.addAll(arrayList);
        }
        n54Var.C();
        bm.r(gx3Var);
        bm.h3(gx3Var, 1500L);
        uz6 e02 = uz6.e0(i6);
        e02.Y[0] = uz6.t(e02.H[0]);
        TLMethod_messages_reorderStickerSets tLMethod_messages_reorderStickerSets = new TLMethod_messages_reorderStickerSets();
        tLMethod_messages_reorderStickerSets.masks = false;
        tLMethod_messages_reorderStickerSets.emojis = false;
        for (int i7 = n54Var.f0; i7 < arrayList.size(); i7 = odf.c(i7, 1, ((TLRPC.TL_messages_stickerSet) arrayList.get(i7)).set.id, tLMethod_messages_reorderStickerSets.order)) {
        }
        ConnectionsManager.getInstance(i6).sendRequest(tLMethod_messages_reorderStickerSets, new eh2(b));
        xw7 f = xw7.f(i6);
        byte b2 = 2;
        f.k(xw7.z0, 0, Boolean.TRUE);
        n54Var.X(true);
        if (hqa.V) {
            hqa.P();
            e eVar = this.F0;
            if (eVar != null) {
                j41.b0(eVar).L(R.raw.filter_reorder, wi6.M0(2131751293, null), wi6.M0(2131751292, null), wi6.N0("Settings"), new hh0(eVar, b2)).j();
                return;
            }
            FrameLayout frameLayout = n54Var.r;
            if (frameLayout != null) {
                new j41(frameLayout, n54Var.a2).I(R.raw.filter_reorder, wi6.M0(2131751293, null), wi6.M0(2131751292, null)).j();
            }
        }
    }

    @Override // r5a
    public final void p() {
        n54 n54Var = this.H0;
        n54Var.Y();
        c34 c34Var = n54Var.D0;
        if (c34Var != null) {
            c34Var.invalidate();
        }
        invalidate();
        o44 o44Var = n54Var.u1;
        if (o44Var != null) {
            o44Var.t();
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
