// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class eu5 implements v22 {
    public final /* synthetic */ iu5 a;

    public eu5(iu5 iu5Var) {
        this.a = iu5Var;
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
        iu5 iu5Var = this.a;
        e eVar = iu5Var.a;
        if (eVar == null || eVar.getParentActivity() == null || (b32Var = iu5Var.c) == null) {
            return;
        }
        if (i != 8 && i != 7) {
            b32Var.Y(i);
            if (i == 0) {
                iu5Var.l();
                return;
            }
            return;
        }
        HashMap<Object, Object> selectedPhotos = b32Var.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = iu5Var.c.p1.getSelectedPhotosOrder();
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
            pga pgaVar = new pga();
            arrayList.add(pgaVar);
            if (obj instanceof tu6) {
                tu6 tu6Var = (tu6) obj;
                String str = tu6Var.h;
                if (str != null) {
                    pgaVar.c = str;
                } else {
                    pgaVar.c = tu6Var.I;
                }
                pgaVar.e = tu6Var.c;
                pgaVar.f = tu6Var.g;
                pgaVar.k = tu6Var.s;
                pgaVar.p = tu6Var.d();
                pgaVar.o = tu6Var.b;
                pgaVar.z = tu6Var.m;
                pgaVar.q = true;
                CharSequence charSequence = tu6Var.a;
                pgaVar.d = charSequence != null ? charSequence.toString() : null;
                pgaVar.i = tu6Var.n;
                pgaVar.j = tu6Var.r;
                pgaVar.h = tu6Var.x;
                TLRPC.VideoSize videoSize = tu6Var.S;
                pgaVar.v = videoSize;
                z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
            } else if (obj instanceof xu6) {
                xu6 xu6Var = (xu6) obj;
                String str2 = xu6Var.h;
                if (str2 != null) {
                    pgaVar.c = str2;
                } else {
                    pgaVar.l = xu6Var;
                }
                pgaVar.e = xu6Var.c;
                pgaVar.f = xu6Var.g;
                pgaVar.k = xu6Var.s;
                CharSequence charSequence2 = xu6Var.I;
                pgaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                pgaVar.i = xu6Var.n;
                pgaVar.j = xu6Var.r;
                pgaVar.h = xu6Var.x;
                TLRPC.BotInlineResult botInlineResult = xu6Var.N;
                if (botInlineResult != null && xu6Var.H) {
                    pgaVar.m = botInlineResult;
                    pgaVar.n = xu6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        iu5Var.e(arrayList, z5);
        if (i != 8) {
            iu5Var.c.W(true);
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
