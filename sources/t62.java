// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class t62 implements q12 {
    public final /* synthetic */ e a;
    public final /* synthetic */ gfc b;
    public final /* synthetic */ g41 c;

    public t62(g41 g41Var, gfc gfcVar, e eVar) {
        this.a = eVar;
        this.b = gfcVar;
        this.c = g41Var;
    }

    @Override // q12
    public final boolean E0() {
        return false;
    }

    @Override // q12
    public final void O0(vq0 vq0Var) {
        ep7.f(this.a.getCurrentAccount()).d(vq0Var);
    }

    @Override // q12
    public final boolean o() {
        return false;
    }

    @Override // q12
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        g41 g41Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = g41Var.d2;
        gfc gfcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            ij.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new s62(gfcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                daa daaVar = new daa();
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
                    daaVar.z = rp6Var.m;
                    daaVar.q = true;
                    daaVar.o = rp6Var.b;
                    CharSequence charSequence = rp6Var.a;
                    daaVar.d = charSequence != null ? charSequence.toString() : null;
                    daaVar.i = rp6Var.n;
                    daaVar.j = rp6Var.r;
                    daaVar.h = rp6Var.x;
                    daaVar.v = rp6Var.S;
                    daaVar.y = rp6Var;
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
                gfcVar.a(new fj8(daaVar));
            }
        }
        g41Var.a(true);
    }

    @Override // q12
    public final void R() {
    }

    @Override // q12
    public final void V() {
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
