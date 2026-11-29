// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class q72 implements m22 {
    public final /* synthetic */ e a;
    public final /* synthetic */ rfc b;
    public final /* synthetic */ f51 c;

    public q72(f51 f51Var, rfc rfcVar, e eVar) {
        this.a = eVar;
        this.b = rfcVar;
        this.c = f51Var;
    }

    @Override // m22
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        f51 f51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f51Var.d2;
        rfc rfcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            jk.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new p72(rfcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                iaa iaaVar = new iaa();
                if (obj instanceof lq6) {
                    lq6 lq6Var = (lq6) obj;
                    String str = lq6Var.h;
                    if (str != null) {
                        iaaVar.c = str;
                    } else {
                        iaaVar.c = lq6Var.I;
                    }
                    iaaVar.e = lq6Var.c;
                    iaaVar.f = lq6Var.g;
                    iaaVar.k = lq6Var.s;
                    iaaVar.p = lq6Var.d();
                    iaaVar.z = lq6Var.m;
                    iaaVar.q = true;
                    iaaVar.o = lq6Var.b;
                    CharSequence charSequence = lq6Var.a;
                    iaaVar.d = charSequence != null ? charSequence.toString() : null;
                    iaaVar.i = lq6Var.n;
                    iaaVar.j = lq6Var.r;
                    iaaVar.h = lq6Var.x;
                    iaaVar.v = lq6Var.S;
                    iaaVar.y = lq6Var;
                } else if (obj instanceof pq6) {
                    pq6 pq6Var = (pq6) obj;
                    String str2 = pq6Var.h;
                    if (str2 != null) {
                        iaaVar.c = str2;
                    } else {
                        iaaVar.l = pq6Var;
                    }
                    iaaVar.e = pq6Var.c;
                    iaaVar.f = pq6Var.g;
                    iaaVar.k = pq6Var.s;
                    CharSequence charSequence2 = pq6Var.I;
                    iaaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                    iaaVar.i = pq6Var.n;
                    iaaVar.j = pq6Var.r;
                    iaaVar.h = pq6Var.x;
                    TLRPC.BotInlineResult botInlineResult = pq6Var.N;
                    if (botInlineResult != null && pq6Var.H) {
                        iaaVar.m = botInlineResult;
                        iaaVar.n = pq6Var.O;
                    }
                    System.currentTimeMillis();
                }
                rfcVar.a(new pj8(iaaVar));
            }
        }
        f51Var.a(true);
    }

    @Override // m22
    public final boolean J() {
        return false;
    }

    @Override // m22
    public final boolean O0() {
        return false;
    }

    @Override // m22
    public final void c1(vr0 vr0Var) {
        op7.f(this.a.getCurrentAccount()).d(vr0Var);
    }

    @Override // m22
    public final void f0() {
    }

    @Override // m22
    public final void m0() {
    }

    @Override // m22
    public final void E0(TLRPC.User user) {
    }

    @Override // m22
    public final void v0(Object obj) {
    }

    @Override // m22
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
