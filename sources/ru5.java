// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ru5 implements o22 {
    public final /* synthetic */ vu5 a;

    public ru5(vu5 vu5Var) {
        this.a = vu5Var;
    }

    @Override // o22
    public final void E0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        u22 u22Var;
        vu5 vu5Var = this.a;
        e eVar = vu5Var.a;
        if (eVar == null || eVar.getParentActivity() == null || (u22Var = vu5Var.c) == null) {
            return;
        }
        if (i != 8 && i != 7) {
            u22Var.X(i);
            if (i == 0) {
                vu5Var.l();
                return;
            }
            return;
        }
        HashMap<Object, Object> selectedPhotos = u22Var.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = vu5Var.c.p1.getSelectedPhotosOrder();
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
            oia oiaVar = new oia();
            arrayList.add(oiaVar);
            if (obj instanceof xv6) {
                xv6 xv6Var = (xv6) obj;
                String str = xv6Var.h;
                if (str != null) {
                    oiaVar.c = str;
                } else {
                    oiaVar.c = xv6Var.I;
                }
                oiaVar.e = xv6Var.c;
                oiaVar.f = xv6Var.g;
                oiaVar.k = xv6Var.s;
                oiaVar.p = xv6Var.d();
                oiaVar.o = xv6Var.b;
                oiaVar.z = xv6Var.m;
                oiaVar.q = true;
                CharSequence charSequence = xv6Var.a;
                oiaVar.d = charSequence != null ? charSequence.toString() : null;
                oiaVar.i = xv6Var.n;
                oiaVar.j = xv6Var.r;
                oiaVar.h = xv6Var.x;
                TLRPC.VideoSize videoSize = xv6Var.S;
                oiaVar.v = videoSize;
                z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
            } else if (obj instanceof bw6) {
                bw6 bw6Var = (bw6) obj;
                String str2 = bw6Var.h;
                if (str2 != null) {
                    oiaVar.c = str2;
                } else {
                    oiaVar.l = bw6Var;
                }
                oiaVar.e = bw6Var.c;
                oiaVar.f = bw6Var.g;
                oiaVar.k = bw6Var.s;
                CharSequence charSequence2 = bw6Var.I;
                oiaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                oiaVar.i = bw6Var.n;
                oiaVar.j = bw6Var.r;
                oiaVar.h = bw6Var.x;
                TLRPC.BotInlineResult botInlineResult = bw6Var.N;
                if (botInlineResult != null && bw6Var.H) {
                    oiaVar.m = botInlineResult;
                    oiaVar.n = bw6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        vu5Var.e(arrayList, z5);
        if (i != 8) {
            vu5Var.c.V(true);
        }
    }

    @Override // o22
    public final boolean I() {
        return false;
    }

    @Override // o22
    public final boolean I0() {
        return false;
    }

    @Override // o22
    public final void Q() {
        this.a.q();
    }

    @Override // o22
    public final void T() {
        bm.x1(this.a.a.getFragmentView().findFocus());
    }

    @Override // o22
    public final void s(p1 p1Var) {
        p1Var.run();
    }

    @Override // o22
    public final void j0(Object obj) {
    }

    @Override // o22
    public final void u0(TLRPC.User user) {
    }

    @Override // o22
    public final void m0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
