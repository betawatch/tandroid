// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class h82 implements v22 {
    public final /* synthetic */ e a;
    public final /* synthetic */ xkc b;
    public final /* synthetic */ o51 c;

    public h82(o51 o51Var, xkc xkcVar, e eVar) {
        this.a = eVar;
        this.b = xkcVar;
        this.c = o51Var;
    }

    @Override // v22
    public final void D0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        o51 o51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o51Var.p1;
        xkc xkcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            ck.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new g82(xkcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                hfa hfaVar = new hfa();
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
                    hfaVar.z = vt6Var.m;
                    hfaVar.q = true;
                    hfaVar.o = vt6Var.b;
                    CharSequence charSequence = vt6Var.a;
                    hfaVar.d = charSequence != null ? charSequence.toString() : null;
                    hfaVar.i = vt6Var.n;
                    hfaVar.j = vt6Var.r;
                    hfaVar.h = vt6Var.x;
                    hfaVar.v = vt6Var.S;
                    hfaVar.y = vt6Var;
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
                xkcVar.a(new uo8(hfaVar));
            }
        }
        o51Var.W(true);
    }

    @Override // v22
    public final boolean E0() {
        return false;
    }

    @Override // v22
    public final void m(p1 p1Var) {
        ru7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override // v22
    public final boolean w() {
        return false;
    }

    @Override // v22
    public final void a0() {
    }

    @Override // v22
    public final void h0() {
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
