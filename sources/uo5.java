// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class uo5 implements q12 {
    public final /* synthetic */ yo5 a;

    public uo5(yo5 yo5Var) {
        this.a = yo5Var;
    }

    @Override // q12
    public final boolean E0() {
        return false;
    }

    @Override // q12
    public final void O0(vq0 vq0Var) {
        vq0Var.run();
    }

    @Override // q12
    public final void R() {
        this.a.q();
    }

    @Override // q12
    public final void V() {
        gl.u1(this.a.a.getFragmentView().findFocus());
    }

    @Override // q12
    public final boolean o() {
        return false;
    }

    @Override // q12
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s12 s12Var;
        yo5 yo5Var = this.a;
        e eVar = yo5Var.a;
        if (eVar == null || eVar.getParentActivity() == null || (s12Var = yo5Var.c) == null) {
            return;
        }
        if (i != 8 && i != 7) {
            s12Var.I(i);
            if (i == 0) {
                yo5Var.l();
                return;
            }
            return;
        }
        HashMap<Object, Object> selectedPhotos = s12Var.d2.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = yo5Var.c.d2.getSelectedPhotosOrder();
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
            daa daaVar = new daa();
            arrayList.add(daaVar);
            if (obj instanceof rp6) {
                rp6 rp6Var = (rp6) obj;
                String str = rp6Var.h;
                if (str != null) {
                    daaVar.c = str;
                } else {
                    daaVar.c = rp6Var.I;
                }
                daaVar.e = rp6Var.c;
                daaVar.f = rp6Var.g;
                daaVar.k = rp6Var.s;
                daaVar.p = rp6Var.d();
                daaVar.o = rp6Var.b;
                daaVar.z = rp6Var.m;
                daaVar.q = true;
                CharSequence charSequence = rp6Var.a;
                daaVar.d = charSequence != null ? charSequence.toString() : null;
                daaVar.i = rp6Var.n;
                daaVar.j = rp6Var.r;
                daaVar.h = rp6Var.x;
                TLRPC.VideoSize videoSize = rp6Var.S;
                daaVar.v = videoSize;
                z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
            } else if (obj instanceof vp6) {
                vp6 vp6Var = (vp6) obj;
                String str2 = vp6Var.h;
                if (str2 != null) {
                    daaVar.c = str2;
                } else {
                    daaVar.l = vp6Var;
                }
                daaVar.e = vp6Var.c;
                daaVar.f = vp6Var.g;
                daaVar.k = vp6Var.s;
                CharSequence charSequence2 = vp6Var.I;
                daaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                daaVar.i = vp6Var.n;
                daaVar.j = vp6Var.r;
                daaVar.h = vp6Var.x;
                TLRPC.BotInlineResult botInlineResult = vp6Var.N;
                if (botInlineResult != null && vp6Var.H) {
                    daaVar.m = botInlineResult;
                    daaVar.n = vp6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        yo5Var.e(arrayList, z5);
        if (i != 8) {
            yo5Var.c.a(true);
        }
    }

    @Override // q12
    public final void e0(Object obj) {
    }

    @Override // q12
    public final void i0(TLRPC.User user) {
    }

    @Override // q12
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
