// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class mu5 implements q22 {
    public final /* synthetic */ qu5 a;

    public mu5(qu5 qu5Var) {
        this.a = qu5Var;
    }

    @Override // q22
    public final void B0() {
        nm.x1(this.a.a.getFragmentView().findFocus());
    }

    @Override // q22
    public final boolean L1() {
        return false;
    }

    @Override // q22
    public final boolean Z() {
        return false;
    }

    @Override // q22
    public final void k(o1 o1Var) {
        o1Var.run();
    }

    @Override // q22
    public final void o0() {
        this.a.q();
    }

    @Override // q22
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        w22 w22Var;
        qu5 qu5Var = this.a;
        e eVar = qu5Var.a;
        if (eVar == null || eVar.getParentActivity() == null || (w22Var = qu5Var.c) == null) {
            return;
        }
        if (i != 8 && i != 7) {
            w22Var.Y(i);
            if (i == 0) {
                qu5Var.l();
                return;
            }
            return;
        }
        HashMap<Object, Object> selectedPhotos = w22Var.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = qu5Var.c.s1.getSelectedPhotosOrder();
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
            nha nhaVar = new nha();
            arrayList.add(nhaVar);
            if (obj instanceof bw6) {
                bw6 bw6Var = (bw6) obj;
                String str = bw6Var.h;
                if (str != null) {
                    nhaVar.c = str;
                } else {
                    nhaVar.c = bw6Var.I;
                }
                nhaVar.e = bw6Var.c;
                nhaVar.f = bw6Var.g;
                nhaVar.k = bw6Var.s;
                nhaVar.p = bw6Var.d();
                nhaVar.o = bw6Var.b;
                nhaVar.z = bw6Var.m;
                nhaVar.q = true;
                CharSequence charSequence = bw6Var.a;
                nhaVar.d = charSequence != null ? charSequence.toString() : null;
                nhaVar.i = bw6Var.n;
                nhaVar.j = bw6Var.r;
                nhaVar.h = bw6Var.x;
                TLRPC.VideoSize videoSize = bw6Var.S;
                nhaVar.v = videoSize;
                z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
            } else if (obj instanceof fw6) {
                fw6 fw6Var = (fw6) obj;
                String str2 = fw6Var.h;
                if (str2 != null) {
                    nhaVar.c = str2;
                } else {
                    nhaVar.l = fw6Var;
                }
                nhaVar.e = fw6Var.c;
                nhaVar.f = fw6Var.g;
                nhaVar.k = fw6Var.s;
                CharSequence charSequence2 = fw6Var.I;
                nhaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                nhaVar.i = fw6Var.n;
                nhaVar.j = fw6Var.r;
                nhaVar.h = fw6Var.x;
                ntb ntbVar = fw6Var.N;
                if (ntbVar != null && fw6Var.H) {
                    nhaVar.m = ntbVar;
                    nhaVar.n = fw6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        qu5Var.e(arrayList, z5);
        if (i != 8) {
            qu5Var.c.W(true);
        }
    }

    @Override // q22
    public final void K0(Object obj) {
    }

    @Override // q22
    public final void V(k2d k2dVar) {
    }

    @Override // q22
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
