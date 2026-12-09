// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class k82 implements z22 {
    public final /* synthetic */ e a;
    public final /* synthetic */ glc b;
    public final /* synthetic */ o51 c;

    public k82(o51 o51Var, glc glcVar, e eVar) {
        this.a = eVar;
        this.b = glcVar;
        this.c = o51Var;
    }

    @Override // z22
    public final void l(p1 p1Var) {
        dv7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override // z22
    public final boolean w() {
        return false;
    }

    @Override // z22
    public final void x0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        o51 o51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o51Var.p1;
        glc glcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            dk.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new j82(glcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                pfa pfaVar = new pfa();
                if (obj instanceof hu6) {
                    hu6 hu6Var = (hu6) obj;
                    String str = hu6Var.h;
                    if (str != null) {
                        pfaVar.c = str;
                    } else {
                        pfaVar.c = hu6Var.I;
                    }
                    pfaVar.e = hu6Var.c;
                    pfaVar.f = hu6Var.g;
                    pfaVar.k = hu6Var.s;
                    pfaVar.p = hu6Var.d();
                    pfaVar.z = hu6Var.m;
                    pfaVar.q = true;
                    pfaVar.o = hu6Var.b;
                    CharSequence charSequence = hu6Var.a;
                    pfaVar.d = charSequence != null ? charSequence.toString() : null;
                    pfaVar.i = hu6Var.n;
                    pfaVar.j = hu6Var.r;
                    pfaVar.h = hu6Var.x;
                    pfaVar.v = hu6Var.S;
                    pfaVar.y = hu6Var;
                } else if (obj instanceof lu6) {
                    lu6 lu6Var = (lu6) obj;
                    String str2 = lu6Var.h;
                    if (str2 != null) {
                        pfaVar.c = str2;
                    } else {
                        pfaVar.l = lu6Var;
                    }
                    pfaVar.e = lu6Var.c;
                    pfaVar.f = lu6Var.g;
                    pfaVar.k = lu6Var.s;
                    CharSequence charSequence2 = lu6Var.I;
                    pfaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                    pfaVar.i = lu6Var.n;
                    pfaVar.j = lu6Var.r;
                    pfaVar.h = lu6Var.x;
                    TLRPC.BotInlineResult botInlineResult = lu6Var.N;
                    if (botInlineResult != null && lu6Var.H) {
                        pfaVar.m = botInlineResult;
                        pfaVar.n = lu6Var.O;
                    }
                    System.currentTimeMillis();
                }
                glcVar.a(new ep8(pfaVar));
            }
        }
        o51Var.W(true);
    }

    @Override // z22
    public final boolean z0() {
        return false;
    }

    @Override // z22
    public final void H() {
    }

    @Override // z22
    public final void I() {
    }

    @Override // z22
    public final void K(Object obj) {
    }

    @Override // z22
    public final void i0(TLRPC.User user) {
    }

    @Override // z22
    public final void a0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
