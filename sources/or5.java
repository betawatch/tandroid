// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class or5 implements q22 {
    public final /* synthetic */ sr5 a;

    public or5(sr5 sr5Var) {
        this.a = sr5Var;
    }

    @Override // q22
    public final void R() {
        this.a.q();
    }

    @Override // q22
    public final void b0() {
        ol.u1(this.a.a.getFragmentView().findFocus());
    }

    @Override // q22
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    @Override // q22
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        w22 w22Var;
        sr5 sr5Var = this.a;
        e eVar = sr5Var.a;
        if (eVar == null || eVar.getParentActivity() == null || (w22Var = sr5Var.c) == null) {
            return;
        }
        if (i != 8 && i != 7) {
            w22Var.Y(i);
            if (i == 0) {
                sr5Var.l();
                return;
            }
            return;
        }
        HashMap<Object, Object> selectedPhotos = w22Var.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = sr5Var.c.p1.getSelectedPhotosOrder();
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
            bda bdaVar = new bda();
            arrayList.add(bdaVar);
            if (obj instanceof ks6) {
                ks6 ks6Var = (ks6) obj;
                String str = ks6Var.h;
                if (str != null) {
                    bdaVar.c = str;
                } else {
                    bdaVar.c = ks6Var.I;
                }
                bdaVar.e = ks6Var.c;
                bdaVar.f = ks6Var.g;
                bdaVar.k = ks6Var.s;
                bdaVar.p = ks6Var.d();
                bdaVar.o = ks6Var.b;
                bdaVar.z = ks6Var.m;
                bdaVar.q = true;
                CharSequence charSequence = ks6Var.a;
                bdaVar.d = charSequence != null ? charSequence.toString() : null;
                bdaVar.i = ks6Var.n;
                bdaVar.j = ks6Var.r;
                bdaVar.h = ks6Var.x;
                TLRPC.VideoSize videoSize = ks6Var.S;
                bdaVar.v = videoSize;
                z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
            } else if (obj instanceof os6) {
                os6 os6Var = (os6) obj;
                String str2 = os6Var.h;
                if (str2 != null) {
                    bdaVar.c = str2;
                } else {
                    bdaVar.l = os6Var;
                }
                bdaVar.e = os6Var.c;
                bdaVar.f = os6Var.g;
                bdaVar.k = os6Var.s;
                CharSequence charSequence2 = os6Var.I;
                bdaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                bdaVar.i = os6Var.n;
                bdaVar.j = os6Var.r;
                bdaVar.h = os6Var.x;
                TLRPC.BotInlineResult botInlineResult = os6Var.N;
                if (botInlineResult != null && os6Var.H) {
                    bdaVar.m = botInlineResult;
                    bdaVar.n = os6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        sr5Var.e(arrayList, z5);
        if (i != 8) {
            sr5Var.c.W(true);
        }
    }

    @Override // q22
    public final boolean x() {
        return false;
    }

    @Override // q22
    public final boolean z0() {
        return false;
    }

    @Override // q22
    public final void e0(Object obj) {
    }

    @Override // q22
    public final void p0(TLRPC.User user) {
    }

    @Override // q22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
