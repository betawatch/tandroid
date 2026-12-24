// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class c82 implements o22 {
    public final /* synthetic */ e a;
    public final /* synthetic */ cqc b;
    public final /* synthetic */ l51 c;

    public c82(l51 l51Var, cqc cqcVar, e eVar) {
        this.a = eVar;
        this.b = cqcVar;
        this.c = l51Var;
    }

    @Override // o22
    public final void E0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        l51 l51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = l51Var.p1;
        cqc cqcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            dk.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new b82(cqcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                oia oiaVar = new oia();
                if (obj instanceof xv6) {
                    xv6 xv6Var = (xv6) obj;
                    String str = xv6Var.h;
                    if (str != null) {
                        oiaVar.c = str;
                    } else {
                        oiaVar.c = xv6Var.I;
                    }
                    oiaVar.e = xv6Var.c;
                    oiaVar.f = xv6Var.g;
                    oiaVar.k = xv6Var.s;
                    oiaVar.p = xv6Var.d();
                    oiaVar.z = xv6Var.m;
                    oiaVar.q = true;
                    oiaVar.o = xv6Var.b;
                    CharSequence charSequence = xv6Var.a;
                    oiaVar.d = charSequence != null ? charSequence.toString() : null;
                    oiaVar.i = xv6Var.n;
                    oiaVar.j = xv6Var.r;
                    oiaVar.h = xv6Var.x;
                    oiaVar.v = xv6Var.S;
                    oiaVar.y = xv6Var;
                } else if (obj instanceof bw6) {
                    bw6 bw6Var = (bw6) obj;
                    String str2 = bw6Var.h;
                    if (str2 != null) {
                        oiaVar.c = str2;
                    } else {
                        oiaVar.l = bw6Var;
                    }
                    oiaVar.e = bw6Var.c;
                    oiaVar.f = bw6Var.g;
                    oiaVar.k = bw6Var.s;
                    CharSequence charSequence2 = bw6Var.I;
                    oiaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                    oiaVar.i = bw6Var.n;
                    oiaVar.j = bw6Var.r;
                    oiaVar.h = bw6Var.x;
                    TLRPC.BotInlineResult botInlineResult = bw6Var.N;
                    if (botInlineResult != null && bw6Var.H) {
                        oiaVar.m = botInlineResult;
                        oiaVar.n = bw6Var.O;
                    }
                    System.currentTimeMillis();
                }
                cqcVar.a(new qr8(oiaVar));
            }
        }
        l51Var.V(true);
    }

    @Override // o22
    public final boolean I() {
        return false;
    }

    @Override // o22
    public final boolean I0() {
        return false;
    }

    @Override // o22
    public final void s(p1 p1Var) {
        xw7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override // o22
    public final void Q() {
    }

    @Override // o22
    public final void T() {
    }

    @Override // o22
    public final void j0(Object obj) {
    }

    @Override // o22
    public final void u0(TLRPC.User user) {
    }

    @Override // o22
    public final void m0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
