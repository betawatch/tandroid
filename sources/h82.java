// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class h82 implements v22 {
    public final /* synthetic */ e a;
    public final /* synthetic */ zmc b;
    public final /* synthetic */ o51 c;

    public h82(o51 o51Var, zmc zmcVar, e eVar) {
        this.a = eVar;
        this.b = zmcVar;
        this.c = o51Var;
    }

    @Override // v22
    public final void A(p1 p1Var) {
        sv7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override // v22
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        o51 o51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o51Var.p1;
        zmc zmcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            dk.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new g82(zmcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                qga qgaVar = new qga();
                if (obj instanceof uu6) {
                    uu6 uu6Var = (uu6) obj;
                    String str = uu6Var.h;
                    if (str != null) {
                        qgaVar.c = str;
                    } else {
                        qgaVar.c = uu6Var.I;
                    }
                    qgaVar.e = uu6Var.c;
                    qgaVar.f = uu6Var.g;
                    qgaVar.k = uu6Var.s;
                    qgaVar.p = uu6Var.d();
                    qgaVar.z = uu6Var.m;
                    qgaVar.q = true;
                    qgaVar.o = uu6Var.b;
                    CharSequence charSequence = uu6Var.a;
                    qgaVar.d = charSequence != null ? charSequence.toString() : null;
                    qgaVar.i = uu6Var.n;
                    qgaVar.j = uu6Var.r;
                    qgaVar.h = uu6Var.x;
                    qgaVar.v = uu6Var.S;
                    qgaVar.y = uu6Var;
                } else if (obj instanceof yu6) {
                    yu6 yu6Var = (yu6) obj;
                    String str2 = yu6Var.h;
                    if (str2 != null) {
                        qgaVar.c = str2;
                    } else {
                        qgaVar.l = yu6Var;
                    }
                    qgaVar.e = yu6Var.c;
                    qgaVar.f = yu6Var.g;
                    qgaVar.k = yu6Var.s;
                    CharSequence charSequence2 = yu6Var.I;
                    qgaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                    qgaVar.i = yu6Var.n;
                    qgaVar.j = yu6Var.r;
                    qgaVar.h = yu6Var.x;
                    TLRPC.BotInlineResult botInlineResult = yu6Var.N;
                    if (botInlineResult != null && yu6Var.H) {
                        qgaVar.m = botInlineResult;
                        qgaVar.n = yu6Var.O;
                    }
                    System.currentTimeMillis();
                }
                zmcVar.a(new yp8(qgaVar));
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
