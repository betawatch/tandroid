// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class a06 implements n42 {
    public final /* synthetic */ e06 a;

    public a06(e06 e06Var) {
        this.a = e06Var;
    }

    @Override // n42
    public final boolean I() {
        return false;
    }

    @Override // n42
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        t42 t42Var;
        e06 e06Var = this.a;
        e eVar = e06Var.a;
        if (eVar == null || eVar.getParentActivity() == null || (t42Var = e06Var.c) == null) {
            return;
        }
        if (i != 8 && i != 7) {
            t42Var.X(i);
            if (i == 0) {
                e06Var.l();
                return;
            }
            return;
        }
        HashMap<Object, Object> selectedPhotos = t42Var.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = e06Var.c.s1.getSelectedPhotosOrder();
        ArrayList arrayList = new ArrayList();
        boolean z5 = false;
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            Object obj = selectedPhotos.get(selectedPhotosOrder.get(i4));
            vpa vpaVar = new vpa();
            arrayList.add(vpaVar);
            if (obj instanceof t17) {
                t17 t17Var = (t17) obj;
                String str = t17Var.h;
                if (str != null) {
                    vpaVar.c = str;
                } else {
                    vpaVar.c = t17Var.I;
                }
                vpaVar.e = t17Var.c;
                vpaVar.f = t17Var.g;
                vpaVar.k = t17Var.s;
                vpaVar.p = t17Var.d();
                vpaVar.o = t17Var.b;
                vpaVar.z = t17Var.m;
                vpaVar.q = true;
                CharSequence charSequence = t17Var.a;
                vpaVar.d = charSequence != null ? charSequence.toString() : null;
                vpaVar.i = t17Var.n;
                vpaVar.j = t17Var.r;
                vpaVar.h = t17Var.x;
                TLRPC.VideoSize videoSize = t17Var.S;
                vpaVar.v = videoSize;
                z5 = videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup;
            } else if (obj instanceof x17) {
                x17 x17Var = (x17) obj;
                String str2 = x17Var.h;
                if (str2 != null) {
                    vpaVar.c = str2;
                } else {
                    vpaVar.l = x17Var;
                }
                vpaVar.e = x17Var.c;
                vpaVar.f = x17Var.g;
                vpaVar.k = x17Var.s;
                CharSequence charSequence2 = x17Var.I;
                vpaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                vpaVar.i = x17Var.n;
                vpaVar.j = x17Var.r;
                vpaVar.h = x17Var.x;
                TLRPC.BotInlineResult botInlineResult = x17Var.N;
                if (botInlineResult != null && x17Var.H) {
                    vpaVar.m = botInlineResult;
                    vpaVar.n = x17Var.O;
                }
                System.currentTimeMillis();
            }
        }
        e06Var.e(arrayList, z5);
        if (i != 8) {
            e06Var.c.V(true);
        }
    }

    @Override // n42
    public final boolean K0() {
        return false;
    }

    @Override // n42
    public final void N() {
        this.a.q();
    }

    @Override // n42
    public final void m0() {
        an.x1(this.a.a.getFragmentView().findFocus());
    }

    @Override // n42
    public final void s(o1 o1Var) {
        o1Var.run();
    }

    @Override // n42
    public final void E0(TLRPC.User user) {
    }

    @Override // n42
    public final void z0(Object obj) {
    }

    @Override // n42
    public final void A0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
