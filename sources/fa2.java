// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fa2 implements s42 {
    public final /* synthetic */ e a;
    public final /* synthetic */ cxc b;
    public final /* synthetic */ d71 c;

    public fa2(d71 d71Var, cxc cxcVar, e eVar) {
        this.a = eVar;
        this.b = cxcVar;
        this.c = d71Var;
    }

    @Override // s42
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        d71 d71Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d71Var.s1;
        cxc cxcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            el.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new ea2(cxcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                dpa dpaVar = new dpa();
                if (obj instanceof l17) {
                    l17 l17Var = (l17) obj;
                    String str = l17Var.h;
                    if (str != null) {
                        dpaVar.c = str;
                    } else {
                        dpaVar.c = l17Var.I;
                    }
                    dpaVar.e = l17Var.c;
                    dpaVar.f = l17Var.g;
                    dpaVar.k = l17Var.s;
                    dpaVar.p = l17Var.d();
                    dpaVar.z = l17Var.m;
                    dpaVar.q = true;
                    dpaVar.o = l17Var.b;
                    CharSequence charSequence = l17Var.a;
                    dpaVar.d = charSequence != null ? charSequence.toString() : null;
                    dpaVar.i = l17Var.n;
                    dpaVar.j = l17Var.r;
                    dpaVar.h = l17Var.x;
                    dpaVar.v = l17Var.S;
                    dpaVar.y = l17Var;
                } else if (obj instanceof p17) {
                    p17 p17Var = (p17) obj;
                    String str2 = p17Var.h;
                    if (str2 != null) {
                        dpaVar.c = str2;
                    } else {
                        dpaVar.l = p17Var;
                    }
                    dpaVar.e = p17Var.c;
                    dpaVar.f = p17Var.g;
                    dpaVar.k = p17Var.s;
                    CharSequence charSequence2 = p17Var.I;
                    dpaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                    dpaVar.i = p17Var.n;
                    dpaVar.j = p17Var.r;
                    dpaVar.h = p17Var.x;
                    TLRPC.BotInlineResult botInlineResult = p17Var.N;
                    if (botInlineResult != null && p17Var.H) {
                        dpaVar.m = botInlineResult;
                        dpaVar.n = p17Var.O;
                    }
                    System.currentTimeMillis();
                }
                cxcVar.a(new ex8(dpaVar));
            }
        }
        d71Var.V(true);
    }

    @Override // s42
    public final boolean K() {
        return false;
    }

    @Override // s42
    public final boolean M0() {
        return false;
    }

    @Override // s42
    public final void u(o1 o1Var) {
        v28.f(this.a.getCurrentAccount()).d(o1Var);
    }

    @Override // s42
    public final void g0() {
    }

    @Override // s42
    public final void j0() {
    }

    @Override // s42
    public final void A0(TLRPC.User user) {
    }

    @Override // s42
    public final void x0(Object obj) {
    }

    @Override // s42
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
