// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ht5 implements v22 {
    public final /* synthetic */ lt5 a;

    public ht5(lt5 lt5Var) {
        this.a = lt5Var;
    }

    @Override // v22
    public final void D0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var;
        lt5 lt5Var = this.a;
        e eVar = lt5Var.a;
        if (eVar == null || eVar.getParentActivity() == null || (b32Var = lt5Var.c) == null) {
            return;
        }
        if (i != 8 && i != 7) {
            b32Var.Y(i);
            if (i == 0) {
                lt5Var.l();
                return;
            }
            return;
        }
        HashMap<Object, Object> selectedPhotos = b32Var.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = lt5Var.c.p1.getSelectedPhotosOrder();
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
            hfa hfaVar = new hfa();
            arrayList.add(hfaVar);
            if (obj instanceof vt6) {
                vt6 vt6Var = (vt6) obj;
                String str = vt6Var.h;
                if (str != null) {
                    hfaVar.c = str;
                } else {
                    hfaVar.c = vt6Var.I;
                }
                hfaVar.e = vt6Var.c;
                hfaVar.f = vt6Var.g;
                hfaVar.k = vt6Var.s;
                hfaVar.p = vt6Var.d();
                hfaVar.o = vt6Var.b;
                hfaVar.z = vt6Var.m;
                hfaVar.q = true;
                CharSequence charSequence = vt6Var.a;
                hfaVar.d = charSequence != null ? charSequence.toString() : null;
                hfaVar.i = vt6Var.n;
                hfaVar.j = vt6Var.r;
                hfaVar.h = vt6Var.x;
                TLRPC.VideoSize videoSize = vt6Var.S;
                hfaVar.v = videoSize;
                z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
            } else if (obj instanceof zt6) {
                zt6 zt6Var = (zt6) obj;
                String str2 = zt6Var.h;
                if (str2 != null) {
                    hfaVar.c = str2;
                } else {
                    hfaVar.l = zt6Var;
                }
                hfaVar.e = zt6Var.c;
                hfaVar.f = zt6Var.g;
                hfaVar.k = zt6Var.s;
                CharSequence charSequence2 = zt6Var.I;
                hfaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                hfaVar.i = zt6Var.n;
                hfaVar.j = zt6Var.r;
                hfaVar.h = zt6Var.x;
                TLRPC.BotInlineResult botInlineResult = zt6Var.N;
                if (botInlineResult != null && zt6Var.H) {
                    hfaVar.m = botInlineResult;
                    hfaVar.n = zt6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        lt5Var.e(arrayList, z5);
        if (i != 8) {
            lt5Var.c.W(true);
        }
    }

    @Override // v22
    public final boolean E0() {
        return false;
    }

    @Override // v22
    public final void a0() {
        this.a.q();
    }

    @Override // v22
    public final void h0() {
        am.w1(this.a.a.getFragmentView().findFocus());
    }

    @Override // v22
    public final void m(p1 p1Var) {
        p1Var.run();
    }

    @Override // v22
    public final boolean w() {
        return false;
    }

    @Override // v22
    public final void o0(Object obj) {
    }

    @Override // v22
    public final void z0(TLRPC.User user) {
    }

    @Override // v22
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
