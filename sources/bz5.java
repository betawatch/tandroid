// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bz5 implements x32 {
    public final /* synthetic */ fz5 a;

    public bz5(fz5 fz5Var) {
        this.a = fz5Var;
    }

    @Override // x32
    public final boolean F() {
        return false;
    }

    @Override // x32
    public final void G0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        d42 d42Var;
        fz5 fz5Var = this.a;
        e eVar = fz5Var.a;
        if (eVar == null || eVar.getParentActivity() == null || (d42Var = fz5Var.c) == null) {
            return;
        }
        if (i != 8 && i != 7) {
            d42Var.X(i);
            if (i == 0) {
                fz5Var.l();
                return;
            }
            return;
        }
        HashMap<Object, Object> selectedPhotos = d42Var.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = fz5Var.c.s1.getSelectedPhotosOrder();
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
            moa moaVar = new moa();
            arrayList.add(moaVar);
            if (obj instanceof p07) {
                p07 p07Var = (p07) obj;
                String str = p07Var.h;
                if (str != null) {
                    moaVar.c = str;
                } else {
                    moaVar.c = p07Var.I;
                }
                moaVar.e = p07Var.c;
                moaVar.f = p07Var.g;
                moaVar.k = p07Var.s;
                moaVar.p = p07Var.d();
                moaVar.o = p07Var.b;
                moaVar.z = p07Var.m;
                moaVar.q = true;
                CharSequence charSequence = p07Var.a;
                moaVar.d = charSequence != null ? charSequence.toString() : null;
                moaVar.i = p07Var.n;
                moaVar.j = p07Var.r;
                moaVar.h = p07Var.x;
                TLRPC.VideoSize videoSize = p07Var.S;
                moaVar.v = videoSize;
                z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
            } else if (obj instanceof t07) {
                t07 t07Var = (t07) obj;
                String str2 = t07Var.h;
                if (str2 != null) {
                    moaVar.c = str2;
                } else {
                    moaVar.l = t07Var;
                }
                moaVar.e = t07Var.c;
                moaVar.f = t07Var.g;
                moaVar.k = t07Var.s;
                CharSequence charSequence2 = t07Var.I;
                moaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                moaVar.i = t07Var.n;
                moaVar.j = t07Var.r;
                moaVar.h = t07Var.x;
                TLRPC.BotInlineResult botInlineResult = t07Var.N;
                if (botInlineResult != null && t07Var.H) {
                    moaVar.m = botInlineResult;
                    moaVar.n = t07Var.O;
                }
                System.currentTimeMillis();
            }
        }
        fz5Var.e(arrayList, z5);
        if (i != 8) {
            fz5Var.c.V(true);
        }
    }

    @Override // x32
    public final boolean J0() {
        return false;
    }

    @Override // x32
    public final void n0() {
        this.a.q();
    }

    @Override // x32
    public final void s0() {
        cm.w1(this.a.a.getFragmentView().findFocus());
    }

    @Override // x32
    public final void u(o1 o1Var) {
        o1Var.run();
    }

    @Override // x32
    public final void C0(TLRPC.User user) {
    }

    @Override // x32
    public final void w0(Object obj) {
    }

    @Override // x32
    public final void x0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
