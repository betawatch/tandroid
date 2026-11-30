// default package

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class n04 extends i14 {
    public final /* synthetic */ e F0;
    public final /* synthetic */ boolean G0;
    public final /* synthetic */ a34 H0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n04(a34 a34Var, Context context, trb trbVar, e eVar, boolean z) {
        super(a34Var, context, trbVar);
        this.H0 = a34Var;
        this.F0 = eVar;
        this.G0 = z;
    }

    @Override // oy9
    public final void j() {
        o04 o04Var = this.H0.D0;
        if (o04Var != null) {
            o04Var.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // oy9
    public final void o(int i, int i2) {
        byte b;
        a34 a34Var = this.H0;
        l04 l04Var = a34Var.g2;
        int i3 = a34Var.F1;
        int i4 = i - i3;
        int i5 = i2 - i3;
        int i6 = a34Var.d1;
        qu6 d0 = qu6.d0(i6);
        ArrayList arrayList = a34Var.e1;
        arrayList.add(i5, (TLRPC.TL_messages_stickerSet) arrayList.remove(i4));
        byte b2 = 0;
        Collections.sort(d0.t0(0), new kz0(this, (byte) 3));
        ArrayList arrayList2 = a34Var.F2;
        if (arrayList2 != null) {
            arrayList2.clear();
            a34Var.F2.addAll(arrayList);
        }
        a34Var.C();
        hl.r(l04Var);
        hl.e3(l04Var, 1500L);
        qu6 d02 = qu6.d0(i6);
        d02.Y[0] = qu6.s(d02.H[0]);
        TLRPC.TL_messages_reorderStickerSets tL_messages_reorderStickerSets = new TLRPC.TL_messages_reorderStickerSets();
        tL_messages_reorderStickerSets.masks = false;
        tL_messages_reorderStickerSets.emojis = false;
        int i7 = a34Var.f0;
        while (true) {
            b = 1;
            if (i7 >= arrayList.size()) {
                break;
            } else {
                i7 = rse.c(i7, 1, ((TLRPC.TL_messages_stickerSet) arrayList.get(i7)).set.id, tL_messages_reorderStickerSets.order);
            }
        }
        ConnectionsManager.getInstance(i6).sendRequest(tL_messages_reorderStickerSets, new hf2(b2));
        lq7.f(i6).k(lq7.x0, 0, Boolean.TRUE);
        a34Var.Y(true);
        if (qia.W) {
            qia.N();
            e eVar = this.F0;
            if (eVar != null) {
                e31.b0(eVar).L(R.raw.filter_reorder, xd6.M0(2131751294, null), xd6.M0(2131751293, null), xd6.N0("Settings"), new bw1(eVar, b)).j();
                return;
            }
            FrameLayout frameLayout = a34Var.r;
            if (frameLayout != null) {
                new e31(frameLayout, a34Var.a2).I(R.raw.filter_reorder, xd6.M0(2131751294, null), xd6.M0(2131751293, null)).j();
            }
        }
    }

    @Override // oy9
    public final void p() {
        a34 a34Var = this.H0;
        a34Var.Z();
        o04 o04Var = a34Var.D0;
        if (o04Var != null) {
            o04Var.invalidate();
        }
        invalidate();
        b24 b24Var = a34Var.u1;
        if (b24Var != null) {
            b24Var.t();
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
