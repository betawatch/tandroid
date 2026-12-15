// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class fu5 implements v22 {
    public final /* synthetic */ ju5 a;

    public fu5(ju5 ju5Var) {
        this.a = ju5Var;
    }

    @Override // v22
    public final void A(p1 p1Var) {
        p1Var.run();
    }

    @Override // v22
    public final void B0() {
        this.a.q();
    }

    @Override // v22
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var;
        ju5 ju5Var = this.a;
        e eVar = ju5Var.a;
        if (eVar == null || eVar.getParentActivity() == null || (b32Var = ju5Var.c) == null) {
            return;
        }
        if (i != 8 && i != 7) {
            b32Var.Y(i);
            if (i == 0) {
                ju5Var.l();
                return;
            }
            return;
        }
        HashMap<Object, Object> selectedPhotos = b32Var.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = ju5Var.c.p1.getSelectedPhotosOrder();
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
            qga qgaVar = new qga();
            arrayList.add(qgaVar);
            if (obj instanceof uu6) {
                uu6 uu6Var = (uu6) obj;
                String str = uu6Var.h;
                if (str != null) {
                    qgaVar.c = str;
                } else {
                    qgaVar.c = uu6Var.I;
                }
                qgaVar.e = uu6Var.c;
                qgaVar.f = uu6Var.g;
                qgaVar.k = uu6Var.s;
                qgaVar.p = uu6Var.d();
                qgaVar.o = uu6Var.b;
                qgaVar.z = uu6Var.m;
                qgaVar.q = true;
                CharSequence charSequence = uu6Var.a;
                qgaVar.d = charSequence != null ? charSequence.toString() : null;
                qgaVar.i = uu6Var.n;
                qgaVar.j = uu6Var.r;
                qgaVar.h = uu6Var.x;
                TLRPC.VideoSize videoSize = uu6Var.S;
                qgaVar.v = videoSize;
                z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
            } else if (obj instanceof yu6) {
                yu6 yu6Var = (yu6) obj;
                String str2 = yu6Var.h;
                if (str2 != null) {
                    qgaVar.c = str2;
                } else {
                    qgaVar.l = yu6Var;
                }
                qgaVar.e = yu6Var.c;
                qgaVar.f = yu6Var.g;
                qgaVar.k = yu6Var.s;
                CharSequence charSequence2 = yu6Var.I;
                qgaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                qgaVar.i = yu6Var.n;
                qgaVar.j = yu6Var.r;
                qgaVar.h = yu6Var.x;
                TLRPC.BotInlineResult botInlineResult = yu6Var.N;
                if (botInlineResult != null && yu6Var.H) {
                    qgaVar.m = botInlineResult;
                    qgaVar.n = yu6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        ju5Var.e(arrayList, z5);
        if (i != 8) {
            ju5Var.c.W(true);
        }
    }

    @Override // v22
    public final void M0() {
        bm.w1(this.a.a.getFragmentView().findFocus());
    }

    @Override // v22
    public final boolean U1() {
        return false;
    }

    @Override // v22
    public final boolean V() {
        return false;
    }

    @Override // v22
    public final void T0(Object obj) {
    }

    @Override // v22
    public final void i1(TLRPC.User user) {
    }

    @Override // v22
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
