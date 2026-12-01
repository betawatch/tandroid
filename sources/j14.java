// default package

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class j14 extends e24 {
    public final /* synthetic */ e F0;
    public final /* synthetic */ boolean G0;
    public final /* synthetic */ w34 H0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j14(w34 w34Var, Context context, atb atbVar, e eVar, boolean z) {
        super(w34Var, context, atbVar);
        this.H0 = w34Var;
        this.F0 = eVar;
        this.G0 = z;
    }

    @Override // rz9
    public final void j() {
        k14 k14Var = this.H0.D0;
        if (k14Var != null) {
            k14Var.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rz9
    public final void o(int i, int i2) {
        byte b;
        w34 w34Var = this.H0;
        lv3 lv3Var = w34Var.g2;
        int i3 = w34Var.F1;
        int i4 = i - i3;
        int i5 = i2 - i3;
        int i6 = w34Var.d1;
        nv6 d0 = nv6.d0(i6);
        ArrayList arrayList = w34Var.e1;
        arrayList.add(i5, (TLRPC.TL_messages_stickerSet) arrayList.remove(i4));
        byte b2 = 0;
        Collections.sort(d0.t0(0), new vz0(this, (byte) 3));
        ArrayList arrayList2 = w34Var.F2;
        if (arrayList2 != null) {
            arrayList2.clear();
            w34Var.F2.addAll(arrayList);
        }
        w34Var.C();
        gl.r(lv3Var);
        gl.e3(lv3Var, 1500L);
        nv6 d02 = nv6.d0(i6);
        d02.Y[0] = nv6.s(d02.H[0]);
        TLRPC.TL_messages_reorderStickerSets tL_messages_reorderStickerSets = new TLRPC.TL_messages_reorderStickerSets();
        tL_messages_reorderStickerSets.masks = false;
        tL_messages_reorderStickerSets.emojis = false;
        int i7 = w34Var.f0;
        while (true) {
            b = 1;
            if (i7 >= arrayList.size()) {
                break;
            } else {
                i7 = ute.c(i7, 1, ((TLRPC.TL_messages_stickerSet) arrayList.get(i7)).set.id, tL_messages_reorderStickerSets.order);
            }
        }
        ConnectionsManager.getInstance(i6).sendRequest(tL_messages_reorderStickerSets, new ag2(b2));
        or7.f(i6).k(or7.x0, 0, Boolean.TRUE);
        w34Var.Y(true);
        if (wja.W) {
            wja.N();
            e eVar = this.F0;
            if (eVar != null) {
                p31.b0(eVar).L(R.raw.filter_reorder, ue6.M0(2131751294, null), ue6.M0(2131751293, null), ue6.N0("Settings"), new nw1(eVar, b)).j();
                return;
            }
            FrameLayout frameLayout = w34Var.r;
            if (frameLayout != null) {
                new p31(frameLayout, w34Var.a2).I(R.raw.filter_reorder, ue6.M0(2131751294, null), ue6.M0(2131751293, null)).j();
            }
        }
    }

    @Override // rz9
    public final void p() {
        w34 w34Var = this.H0;
        w34Var.Z();
        k14 k14Var = w34Var.D0;
        if (k14Var != null) {
            k14Var.invalidate();
        }
        invalidate();
        x24 x24Var = w34Var.u1;
        if (x24Var != null) {
            x24Var.t();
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
