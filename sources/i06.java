// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class i06 implements u42 {
    public final /* synthetic */ m06 a;

    public i06(m06 m06Var) {
        this.a = m06Var;
    }

    @Override // u42
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        a52 a52Var;
        m06 m06Var = this.a;
        e eVar = m06Var.a;
        if (eVar == null || eVar.getParentActivity() == null || (a52Var = m06Var.c) == null) {
            return;
        }
        if (i != 8 && i != 7) {
            a52Var.X(i);
            if (i == 0) {
                m06Var.l();
                return;
            }
            return;
        }
        HashMap<Object, Object> selectedPhotos = a52Var.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = m06Var.c.s1.getSelectedPhotosOrder();
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
            dqa dqaVar = new dqa();
            arrayList.add(dqaVar);
            if (obj instanceof a27) {
                a27 a27Var = (a27) obj;
                String str = a27Var.h;
                if (str != null) {
                    dqaVar.c = str;
                } else {
                    dqaVar.c = a27Var.I;
                }
                dqaVar.e = a27Var.c;
                dqaVar.f = a27Var.g;
                dqaVar.k = a27Var.s;
                dqaVar.p = a27Var.d();
                dqaVar.o = a27Var.b;
                dqaVar.z = a27Var.m;
                dqaVar.q = true;
                CharSequence charSequence = a27Var.a;
                dqaVar.d = charSequence != null ? charSequence.toString() : null;
                dqaVar.i = a27Var.n;
                dqaVar.j = a27Var.r;
                dqaVar.h = a27Var.x;
                TLRPC.VideoSize videoSize = a27Var.S;
                dqaVar.v = videoSize;
                z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
            } else if (obj instanceof e27) {
                e27 e27Var = (e27) obj;
                String str2 = e27Var.h;
                if (str2 != null) {
                    dqaVar.c = str2;
                } else {
                    dqaVar.l = e27Var;
                }
                dqaVar.e = e27Var.c;
                dqaVar.f = e27Var.g;
                dqaVar.k = e27Var.s;
                CharSequence charSequence2 = e27Var.I;
                dqaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                dqaVar.i = e27Var.n;
                dqaVar.j = e27Var.r;
                dqaVar.h = e27Var.x;
                TLRPC.BotInlineResult botInlineResult = e27Var.N;
                if (botInlineResult != null && e27Var.H) {
                    dqaVar.m = botInlineResult;
                    dqaVar.n = e27Var.O;
                }
                System.currentTimeMillis();
            }
        }
        m06Var.e(arrayList, z5);
        if (i != 8) {
            m06Var.c.V(true);
        }
    }

    @Override // u42
    public final boolean K() {
        return false;
    }

    @Override // u42
    public final boolean N0() {
        return false;
    }

    @Override // u42
    public final void h0() {
        this.a.q();
    }

    @Override // u42
    public final void k0() {
        cn.x1(this.a.a.getFragmentView().findFocus());
    }

    @Override // u42
    public final void u(o1 o1Var) {
        o1Var.run();
    }

    @Override // u42
    public final void B0(TLRPC.User user) {
    }

    @Override // u42
    public final void y0(Object obj) {
    }

    @Override // u42
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
