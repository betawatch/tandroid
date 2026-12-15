// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class h82 implements v22 {
    public final /* synthetic */ e a;
    public final /* synthetic */ qmc b;
    public final /* synthetic */ o51 c;

    public h82(o51 o51Var, qmc qmcVar, e eVar) {
        this.a = eVar;
        this.b = qmcVar;
        this.c = o51Var;
    }

    @Override // v22
    public final void A(p1 p1Var) {
        ov7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override // v22
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        o51 o51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o51Var.p1;
        qmc qmcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            dk.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new g82(qmcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                mga mgaVar = new mga();
                if (obj instanceof qu6) {
                    qu6 qu6Var = (qu6) obj;
                    String str = qu6Var.h;
                    if (str != null) {
                        mgaVar.c = str;
                    } else {
                        mgaVar.c = qu6Var.I;
                    }
                    mgaVar.e = qu6Var.c;
                    mgaVar.f = qu6Var.g;
                    mgaVar.k = qu6Var.s;
                    mgaVar.p = qu6Var.d();
                    mgaVar.z = qu6Var.m;
                    mgaVar.q = true;
                    mgaVar.o = qu6Var.b;
                    CharSequence charSequence = qu6Var.a;
                    mgaVar.d = charSequence != null ? charSequence.toString() : null;
                    mgaVar.i = qu6Var.n;
                    mgaVar.j = qu6Var.r;
                    mgaVar.h = qu6Var.x;
                    mgaVar.v = qu6Var.S;
                    mgaVar.y = qu6Var;
                } else if (obj instanceof uu6) {
                    uu6 uu6Var = (uu6) obj;
                    String str2 = uu6Var.h;
                    if (str2 != null) {
                        mgaVar.c = str2;
                    } else {
                        mgaVar.l = uu6Var;
                    }
                    mgaVar.e = uu6Var.c;
                    mgaVar.f = uu6Var.g;
                    mgaVar.k = uu6Var.s;
                    CharSequence charSequence2 = uu6Var.I;
                    mgaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                    mgaVar.i = uu6Var.n;
                    mgaVar.j = uu6Var.r;
                    mgaVar.h = uu6Var.x;
                    TLRPC.BotInlineResult botInlineResult = uu6Var.N;
                    if (botInlineResult != null && uu6Var.H) {
                        mgaVar.m = botInlineResult;
                        mgaVar.n = uu6Var.O;
                    }
                    System.currentTimeMillis();
                }
                qmcVar.a(new up8(mgaVar));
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
