// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class o72 implements d22 {
    public final /* synthetic */ e a;
    public final /* synthetic */ vhc b;
    public final /* synthetic */ r41 c;

    public o72(r41 r41Var, vhc vhcVar, e eVar) {
        this.a = eVar;
        this.b = vhcVar;
        this.c = r41Var;
    }

    @Override // d22
    public final boolean B0() {
        return false;
    }

    @Override // d22
    public final void p(p1 p1Var) {
        or7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override // d22
    public final boolean x() {
        return false;
    }

    @Override // d22
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        r41 r41Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = r41Var.p1;
        vhc vhcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            ij.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new n72(vhcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                nca ncaVar = new nca();
                if (obj instanceof rr6) {
                    rr6 rr6Var = (rr6) obj;
                    String str = rr6Var.h;
                    if (str != null) {
                        ncaVar.c = str;
                    } else {
                        ncaVar.c = rr6Var.I;
                    }
                    ncaVar.e = rr6Var.c;
                    ncaVar.f = rr6Var.g;
                    ncaVar.k = rr6Var.s;
                    ncaVar.p = rr6Var.d();
                    ncaVar.z = rr6Var.m;
                    ncaVar.q = true;
                    ncaVar.o = rr6Var.b;
                    CharSequence charSequence = rr6Var.a;
                    ncaVar.d = charSequence != null ? charSequence.toString() : null;
                    ncaVar.i = rr6Var.n;
                    ncaVar.j = rr6Var.r;
                    ncaVar.h = rr6Var.x;
                    ncaVar.v = rr6Var.S;
                    ncaVar.y = rr6Var;
                } else if (obj instanceof vr6) {
                    vr6 vr6Var = (vr6) obj;
                    String str2 = vr6Var.h;
                    if (str2 != null) {
                        ncaVar.c = str2;
                    } else {
                        ncaVar.l = vr6Var;
                    }
                    ncaVar.e = vr6Var.c;
                    ncaVar.f = vr6Var.g;
                    ncaVar.k = vr6Var.s;
                    CharSequence charSequence2 = vr6Var.I;
                    ncaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                    ncaVar.i = vr6Var.n;
                    ncaVar.j = vr6Var.r;
                    ncaVar.h = vr6Var.x;
                    TLRPC.BotInlineResult botInlineResult = vr6Var.N;
                    if (botInlineResult != null && vr6Var.H) {
                        ncaVar.m = botInlineResult;
                        ncaVar.n = vr6Var.O;
                    }
                    System.currentTimeMillis();
                }
                vhcVar.a(new tl8(ncaVar));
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
