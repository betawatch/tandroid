// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qp5 implements m22 {
    public final /* synthetic */ up5 a;

    public qp5(up5 up5Var) {
        this.a = up5Var;
    }

    @Override // m22
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        o22 o22Var;
        up5 up5Var = this.a;
        e eVar = up5Var.a;
        if (eVar == null || eVar.getParentActivity() == null || (o22Var = up5Var.c) == null) {
            return;
        }
        if (i != 8 && i != 7) {
            o22Var.I(i);
            if (i == 0) {
                up5Var.l();
                return;
            }
            return;
        }
        HashMap<Object, Object> selectedPhotos = o22Var.d2.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = up5Var.c.d2.getSelectedPhotosOrder();
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
            iaa iaaVar = new iaa();
            arrayList.add(iaaVar);
            if (obj instanceof lq6) {
                lq6 lq6Var = (lq6) obj;
                String str = lq6Var.h;
                if (str != null) {
                    iaaVar.c = str;
                } else {
                    iaaVar.c = lq6Var.I;
                }
                iaaVar.e = lq6Var.c;
                iaaVar.f = lq6Var.g;
                iaaVar.k = lq6Var.s;
                iaaVar.p = lq6Var.d();
                iaaVar.o = lq6Var.b;
                iaaVar.z = lq6Var.m;
                iaaVar.q = true;
                CharSequence charSequence = lq6Var.a;
                iaaVar.d = charSequence != null ? charSequence.toString() : null;
                iaaVar.i = lq6Var.n;
                iaaVar.j = lq6Var.r;
                iaaVar.h = lq6Var.x;
                TLRPC.VideoSize videoSize = lq6Var.S;
                iaaVar.v = videoSize;
                z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
            } else if (obj instanceof pq6) {
                pq6 pq6Var = (pq6) obj;
                String str2 = pq6Var.h;
                if (str2 != null) {
                    iaaVar.c = str2;
                } else {
                    iaaVar.l = pq6Var;
                }
                iaaVar.e = pq6Var.c;
                iaaVar.f = pq6Var.g;
                iaaVar.k = pq6Var.s;
                CharSequence charSequence2 = pq6Var.I;
                iaaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                iaaVar.i = pq6Var.n;
                iaaVar.j = pq6Var.r;
                iaaVar.h = pq6Var.x;
                TLRPC.BotInlineResult botInlineResult = pq6Var.N;
                if (botInlineResult != null && pq6Var.H) {
                    iaaVar.m = botInlineResult;
                    iaaVar.n = pq6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        up5Var.e(arrayList, z5);
        if (i != 8) {
            up5Var.c.a(true);
        }
    }

    @Override // m22
    public final boolean J() {
        return false;
    }

    @Override // m22
    public final boolean O0() {
        return false;
    }

    @Override // m22
    public final void c1(vr0 vr0Var) {
        vr0Var.run();
    }

    @Override // m22
    public final void f0() {
        this.a.q();
    }

    @Override // m22
    public final void m0() {
        hm.t1(this.a.a.getFragmentView().findFocus());
    }

    @Override // m22
    public final void E0(TLRPC.User user) {
    }

    @Override // m22
    public final void v0(Object obj) {
    }

    @Override // m22
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
