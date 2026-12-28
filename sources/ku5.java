// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ku5 implements p22 {
    public final /* synthetic */ ou5 a;

    public ku5(ou5 ou5Var) {
        this.a = ou5Var;
    }

    @Override // p22
    public final void B0() {
        nm.x1(this.a.a.getFragmentView().findFocus());
    }

    @Override // p22
    public final boolean K1() {
        return false;
    }

    @Override // p22
    public final boolean a0() {
        return false;
    }

    @Override // p22
    public final void k(o1 o1Var) {
        o1Var.run();
    }

    @Override // p22
    public final void p0() {
        this.a.q();
    }

    @Override // p22
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        v22 v22Var;
        ou5 ou5Var = this.a;
        e eVar = ou5Var.a;
        if (eVar == null || eVar.getParentActivity() == null || (v22Var = ou5Var.c) == null) {
            return;
        }
        if (i != 8 && i != 7) {
            v22Var.X(i);
            if (i == 0) {
                ou5Var.l();
                return;
            }
            return;
        }
        HashMap<Object, Object> selectedPhotos = v22Var.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = ou5Var.c.s1.getSelectedPhotosOrder();
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
            ufa ufaVar = new ufa();
            arrayList.add(ufaVar);
            if (obj instanceof uu6) {
                uu6 uu6Var = (uu6) obj;
                String str = uu6Var.h;
                if (str != null) {
                    ufaVar.c = str;
                } else {
                    ufaVar.c = uu6Var.I;
                }
                ufaVar.e = uu6Var.c;
                ufaVar.f = uu6Var.g;
                ufaVar.k = uu6Var.s;
                ufaVar.p = uu6Var.d();
                ufaVar.o = uu6Var.b;
                ufaVar.z = uu6Var.m;
                ufaVar.q = true;
                CharSequence charSequence = uu6Var.a;
                ufaVar.d = charSequence != null ? charSequence.toString() : null;
                ufaVar.i = uu6Var.n;
                ufaVar.j = uu6Var.r;
                ufaVar.h = uu6Var.x;
                TLRPC.VideoSize videoSize = uu6Var.S;
                ufaVar.v = videoSize;
                z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
            } else if (obj instanceof yu6) {
                yu6 yu6Var = (yu6) obj;
                String str2 = yu6Var.h;
                if (str2 != null) {
                    ufaVar.c = str2;
                } else {
                    ufaVar.l = yu6Var;
                }
                ufaVar.e = yu6Var.c;
                ufaVar.f = yu6Var.g;
                ufaVar.k = yu6Var.s;
                CharSequence charSequence2 = yu6Var.I;
                ufaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                ufaVar.i = yu6Var.n;
                ufaVar.j = yu6Var.r;
                ufaVar.h = yu6Var.x;
                frb frbVar = yu6Var.N;
                if (frbVar != null && yu6Var.H) {
                    ufaVar.m = frbVar;
                    ufaVar.n = yu6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        ou5Var.e(arrayList, z5);
        if (i != 8) {
            ou5Var.c.V(true);
        }
    }

    @Override // p22
    public final void K0(Object obj) {
    }

    @Override // p22
    public final void W(qzc qzcVar) {
    }

    @Override // p22
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
