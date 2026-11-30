// default package

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class k04 extends f14 {
    public final /* synthetic */ e F0;
    public final /* synthetic */ boolean G0;
    public final /* synthetic */ x24 H0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k04(x24 x24Var, Context context, kqb kqbVar, e eVar, boolean z) {
        super(x24Var, context, kqbVar);
        this.H0 = x24Var;
        this.F0 = eVar;
        this.G0 = z;
    }

    @Override // hx9
    public final void j() {
        l04 l04Var = this.H0.D0;
        if (l04Var != null) {
            l04Var.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // hx9
    public final void o(int i, int i2) {
        byte b;
        x24 x24Var = this.H0;
        i04 i04Var = x24Var.g2;
        int i3 = x24Var.F1;
        int i4 = i - i3;
        int i5 = i2 - i3;
        int i6 = x24Var.d1;
        ot6 d0 = ot6.d0(i6);
        ArrayList arrayList = x24Var.e1;
        arrayList.add(i5, (TLRPC.TL_messages_stickerSet) arrayList.remove(i4));
        byte b2 = 0;
        Collections.sort(d0.t0(0), new kz0(this, (byte) 2));
        ArrayList arrayList2 = x24Var.F2;
        if (arrayList2 != null) {
            arrayList2.clear();
            x24Var.F2.addAll(arrayList);
        }
        x24Var.C();
        gl.r(i04Var);
        gl.e3(i04Var, 1500L);
        ot6 d02 = ot6.d0(i6);
        d02.Y[0] = ot6.s(d02.H[0]);
        TLRPC.TL_messages_reorderStickerSets tL_messages_reorderStickerSets = new TLRPC.TL_messages_reorderStickerSets();
        tL_messages_reorderStickerSets.masks = false;
        tL_messages_reorderStickerSets.emojis = false;
        int i7 = x24Var.f0;
        while (true) {
            b = 1;
            if (i7 >= arrayList.size()) {
                break;
            } else {
                i7 = a2f.c(i7, 1, ((TLRPC.TL_messages_stickerSet) arrayList.get(i7)).set.id, tL_messages_reorderStickerSets.order);
            }
        }
        ConnectionsManager.getInstance(i6).sendRequest(tL_messages_reorderStickerSets, new gf2(b2));
        ep7.f(i6).k(ep7.x0, 0, Boolean.TRUE);
        x24Var.X(true);
        if (kha.W) {
            kha.N();
            e eVar = this.F0;
            if (eVar != null) {
                e31.b0(eVar).L(R.raw.filter_reorder, sc6.M0(2131751294, null), sc6.M0(2131751293, null), sc6.N0("Settings"), new bw1(eVar, b)).j();
                return;
            }
            FrameLayout frameLayout = x24Var.r;
            if (frameLayout != null) {
                new e31(frameLayout, x24Var.a2).I(R.raw.filter_reorder, sc6.M0(2131751294, null), sc6.M0(2131751293, null)).j();
            }
        }
    }

    @Override // hx9
    public final void p() {
        x24 x24Var = this.H0;
        x24Var.Y();
        l04 l04Var = x24Var.D0;
        if (l04Var != null) {
            l04Var.invalidate();
        }
        invalidate();
        y14 y14Var = x24Var.u1;
        if (y14Var != null) {
            y14Var.t();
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
