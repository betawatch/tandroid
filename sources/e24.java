// default package

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class e24 extends z24 {
    public final /* synthetic */ e F0;
    public final /* synthetic */ boolean G0;
    public final /* synthetic */ r44 H0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e24(r44 r44Var, Context context, stb stbVar, e eVar, boolean z) {
        super(r44Var, context, stbVar);
        this.H0 = r44Var;
        this.F0 = eVar;
        this.G0 = z;
    }

    @Override // h0a
    public final void j() {
        f24 f24Var = this.H0.D0;
        if (f24Var != null) {
            f24Var.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h0a
    public final void o(int i, int i2) {
        byte b;
        r44 r44Var = this.H0;
        fw3 fw3Var = r44Var.g2;
        int i3 = r44Var.F1;
        int i4 = i - i3;
        int i5 = i2 - i3;
        int i6 = r44Var.d1;
        hw6 d0 = hw6.d0(i6);
        ArrayList arrayList = r44Var.e1;
        arrayList.add(i5, (TLRPC.TL_messages_stickerSet) arrayList.remove(i4));
        byte b2 = 0;
        Collections.sort(d0.t0(0), new h01(this, (byte) 4));
        ArrayList arrayList2 = r44Var.F2;
        if (arrayList2 != null) {
            arrayList2.clear();
            r44Var.F2.addAll(arrayList);
        }
        r44Var.B();
        ol.r(fw3Var);
        ol.e3(fw3Var, 1500L);
        hw6 d02 = hw6.d0(i6);
        d02.Y[0] = hw6.s(d02.H[0]);
        TLRPC.TL_messages_reorderStickerSets tL_messages_reorderStickerSets = new TLRPC.TL_messages_reorderStickerSets();
        tL_messages_reorderStickerSets.masks = false;
        tL_messages_reorderStickerSets.emojis = false;
        int i7 = r44Var.f0;
        while (true) {
            b = 1;
            if (i7 >= arrayList.size()) {
                break;
            } else {
                i7 = u5f.c(i7, 1, ((TLRPC.TL_messages_stickerSet) arrayList.get(i7)).set.id, tL_messages_reorderStickerSets.order);
            }
        }
        ConnectionsManager.getInstance(i6).sendRequest(tL_messages_reorderStickerSets, new ng2(b2));
        es7.f(i6).k(es7.x0, 0, Boolean.TRUE);
        r44Var.Y(true);
        if (mka.V) {
            mka.N();
            e eVar = this.F0;
            if (eVar != null) {
                b41.b0(eVar).L(R.raw.filter_reorder, pf6.M0(2131751294, null), pf6.M0(2131751293, null), pf6.N0("Settings"), new ax1(eVar, b)).j();
                return;
            }
            FrameLayout frameLayout = r44Var.r;
            if (frameLayout != null) {
                new b41(frameLayout, r44Var.a2).I(R.raw.filter_reorder, pf6.M0(2131751294, null), pf6.M0(2131751293, null)).j();
            }
        }
    }

    @Override // h0a
    public final void p() {
        r44 r44Var = this.H0;
        r44Var.Z();
        f24 f24Var = r44Var.D0;
        if (f24Var != null) {
            f24Var.invalidate();
        }
        invalidate();
        s34 s34Var = r44Var.u1;
        if (s34Var != null) {
            s34Var.t();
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
