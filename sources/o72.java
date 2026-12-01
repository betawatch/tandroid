// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class o72 implements d22 {
    public final /* synthetic */ e a;
    public final /* synthetic */ shc b;
    public final /* synthetic */ r41 c;

    public o72(r41 r41Var, shc shcVar, e eVar) {
        this.a = eVar;
        this.b = shcVar;
        this.c = r41Var;
    }

    @Override // d22
    public final boolean B0() {
        return false;
    }

    @Override // d22
    public final void p(p1 p1Var) {
        nr7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override // d22
    public final boolean x() {
        return false;
    }

    @Override // d22
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        r41 r41Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = r41Var.p1;
        shc shcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            ij.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new n72(shcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                mca mcaVar = new mca();
                if (obj instanceof sr6) {
                    sr6 sr6Var = (sr6) obj;
                    String str = sr6Var.h;
                    if (str != null) {
                        mcaVar.c = str;
                    } else {
                        mcaVar.c = sr6Var.I;
                    }
                    mcaVar.e = sr6Var.c;
                    mcaVar.f = sr6Var.g;
                    mcaVar.k = sr6Var.s;
                    mcaVar.p = sr6Var.d();
                    mcaVar.z = sr6Var.m;
                    mcaVar.q = true;
                    mcaVar.o = sr6Var.b;
                    CharSequence charSequence = sr6Var.a;
                    mcaVar.d = charSequence != null ? charSequence.toString() : null;
                    mcaVar.i = sr6Var.n;
                    mcaVar.j = sr6Var.r;
                    mcaVar.h = sr6Var.x;
                    mcaVar.v = sr6Var.S;
                    mcaVar.y = sr6Var;
                } else if (obj instanceof wr6) {
                    wr6 wr6Var = (wr6) obj;
                    String str2 = wr6Var.h;
                    if (str2 != null) {
                        mcaVar.c = str2;
                    } else {
                        mcaVar.l = wr6Var;
                    }
                    mcaVar.e = wr6Var.c;
                    mcaVar.f = wr6Var.g;
                    mcaVar.k = wr6Var.s;
                    CharSequence charSequence2 = wr6Var.I;
                    mcaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                    mcaVar.i = wr6Var.n;
                    mcaVar.j = wr6Var.r;
                    mcaVar.h = wr6Var.x;
                    TLRPC.BotInlineResult botInlineResult = wr6Var.N;
                    if (botInlineResult != null && wr6Var.H) {
                        mcaVar.m = botInlineResult;
                        mcaVar.n = wr6Var.O;
                    }
                    System.currentTimeMillis();
                }
                shcVar.a(new sl8(mcaVar));
            }
        }
        r41Var.W(true);
    }

    @Override // d22
    public final void L() {
    }

    @Override // d22
    public final void b0() {
    }

    @Override // d22
    public final void f0(Object obj) {
    }

    @Override // d22
    public final void q0(TLRPC.User user) {
    }

    @Override // d22
    public final void n0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
