// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class it5 implements z22 {
    public final /* synthetic */ mt5 a;

    public it5(mt5 mt5Var) {
        this.a = mt5Var;
    }

    @Override // z22
    public final void H() {
        this.a.q();
    }

    @Override // z22
    public final void I() {
        bm.w1(this.a.a.getFragmentView().findFocus());
    }

    @Override // z22
    public final void l(p1 p1Var) {
        p1Var.run();
    }

    @Override // z22
    public final boolean w() {
        return false;
    }

    @Override // z22
    public final void x0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        f32 f32Var;
        mt5 mt5Var = this.a;
        e eVar = mt5Var.a;
        if (eVar == null || eVar.getParentActivity() == null || (f32Var = mt5Var.c) == null) {
            return;
        }
        if (i != 8 && i != 7) {
            f32Var.Y(i);
            if (i == 0) {
                mt5Var.l();
                return;
            }
            return;
        }
        HashMap<Object, Object> selectedPhotos = f32Var.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = mt5Var.c.p1.getSelectedPhotosOrder();
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
            pfa pfaVar = new pfa();
            arrayList.add(pfaVar);
            if (obj instanceof hu6) {
                hu6 hu6Var = (hu6) obj;
                String str = hu6Var.h;
                if (str != null) {
                    pfaVar.c = str;
                } else {
                    pfaVar.c = hu6Var.I;
                }
                pfaVar.e = hu6Var.c;
                pfaVar.f = hu6Var.g;
                pfaVar.k = hu6Var.s;
                pfaVar.p = hu6Var.d();
                pfaVar.o = hu6Var.b;
                pfaVar.z = hu6Var.m;
                pfaVar.q = true;
                CharSequence charSequence = hu6Var.a;
                pfaVar.d = charSequence != null ? charSequence.toString() : null;
                pfaVar.i = hu6Var.n;
                pfaVar.j = hu6Var.r;
                pfaVar.h = hu6Var.x;
                TLRPC.VideoSize videoSize = hu6Var.S;
                pfaVar.v = videoSize;
                z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
            } else if (obj instanceof lu6) {
                lu6 lu6Var = (lu6) obj;
                String str2 = lu6Var.h;
                if (str2 != null) {
                    pfaVar.c = str2;
                } else {
                    pfaVar.l = lu6Var;
                }
                pfaVar.e = lu6Var.c;
                pfaVar.f = lu6Var.g;
                pfaVar.k = lu6Var.s;
                CharSequence charSequence2 = lu6Var.I;
                pfaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                pfaVar.i = lu6Var.n;
                pfaVar.j = lu6Var.r;
                pfaVar.h = lu6Var.x;
                TLRPC.BotInlineResult botInlineResult = lu6Var.N;
                if (botInlineResult != null && lu6Var.H) {
                    pfaVar.m = botInlineResult;
                    pfaVar.n = lu6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        mt5Var.e(arrayList, z5);
        if (i != 8) {
            mt5Var.c.W(true);
        }
    }

    @Override // z22
    public final boolean z0() {
        return false;
    }

    @Override // z22
    public final void K(Object obj) {
    }

    @Override // z22
    public final void i0(TLRPC.User user) {
    }

    @Override // z22
    public final void a0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
