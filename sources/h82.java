// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class h82 implements v22 {
    public final /* synthetic */ e a;
    public final /* synthetic */ xmc b;
    public final /* synthetic */ o51 c;

    public h82(o51 o51Var, xmc xmcVar, e eVar) {
        this.a = eVar;
        this.b = xmcVar;
        this.c = o51Var;
    }

    @Override // v22
    public final void A(p1 p1Var) {
        rv7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override // v22
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        o51 o51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o51Var.p1;
        xmc xmcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            dk.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new g82(xmcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                pga pgaVar = new pga();
                if (obj instanceof tu6) {
                    tu6 tu6Var = (tu6) obj;
                    String str = tu6Var.h;
                    if (str != null) {
                        pgaVar.c = str;
                    } else {
                        pgaVar.c = tu6Var.I;
                    }
                    pgaVar.e = tu6Var.c;
                    pgaVar.f = tu6Var.g;
                    pgaVar.k = tu6Var.s;
                    pgaVar.p = tu6Var.d();
                    pgaVar.z = tu6Var.m;
                    pgaVar.q = true;
                    pgaVar.o = tu6Var.b;
                    CharSequence charSequence = tu6Var.a;
                    pgaVar.d = charSequence != null ? charSequence.toString() : null;
                    pgaVar.i = tu6Var.n;
                    pgaVar.j = tu6Var.r;
                    pgaVar.h = tu6Var.x;
                    pgaVar.v = tu6Var.S;
                    pgaVar.y = tu6Var;
                } else if (obj instanceof xu6) {
                    xu6 xu6Var = (xu6) obj;
                    String str2 = xu6Var.h;
                    if (str2 != null) {
                        pgaVar.c = str2;
                    } else {
                        pgaVar.l = xu6Var;
                    }
                    pgaVar.e = xu6Var.c;
                    pgaVar.f = xu6Var.g;
                    pgaVar.k = xu6Var.s;
                    CharSequence charSequence2 = xu6Var.I;
                    pgaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                    pgaVar.i = xu6Var.n;
                    pgaVar.j = xu6Var.r;
                    pgaVar.h = xu6Var.x;
                    TLRPC.BotInlineResult botInlineResult = xu6Var.N;
                    if (botInlineResult != null && xu6Var.H) {
                        pgaVar.m = botInlineResult;
                        pgaVar.n = xu6Var.O;
                    }
                    System.currentTimeMillis();
                }
                xmcVar.a(new xp8(pgaVar));
            }
        }
        o51Var.W(true);
    }

    @Override // v22
    public final boolean U1() {
        return false;
    }

    @Override // v22
    public final boolean V() {
        return false;
    }

    @Override // v22
    public final void B0() {
    }

    @Override // v22
    public final void M0() {
    }

    @Override // v22
    public final void T0(Object obj) {
    }

    @Override // v22
    public final void i1(TLRPC.User user) {
    }

    @Override // v22
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
