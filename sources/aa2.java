// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class aa2 implements n42 {
    public final /* synthetic */ e a;
    public final /* synthetic */ qhe b;
    public final /* synthetic */ z61 c;

    public aa2(z61 z61Var, qhe qheVar, e eVar) {
        this.a = eVar;
        this.b = qheVar;
        this.c = z61Var;
    }

    @Override // n42
    public final boolean I() {
        return false;
    }

    @Override // n42
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        z61 z61Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = z61Var.s1;
        qhe qheVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            dl.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new z92(qheVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                vpa vpaVar = new vpa();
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
                    vpaVar.z = t17Var.m;
                    vpaVar.q = true;
                    vpaVar.o = t17Var.b;
                    CharSequence charSequence = t17Var.a;
                    vpaVar.d = charSequence != null ? charSequence.toString() : null;
                    vpaVar.i = t17Var.n;
                    vpaVar.j = t17Var.r;
                    vpaVar.h = t17Var.x;
                    vpaVar.v = t17Var.S;
                    vpaVar.y = t17Var;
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
                qheVar.a(new zx8(vpaVar));
            }
        }
        z61Var.V(true);
    }

    @Override // n42
    public final boolean K0() {
        return false;
    }

    @Override // n42
    public final void s(o1 o1Var) {
        e38.f(this.a.getCurrentAccount()).d(o1Var);
    }

    @Override // n42
    public final void N() {
    }

    @Override // n42
    public final void m0() {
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
