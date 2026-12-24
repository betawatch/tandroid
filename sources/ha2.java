// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ha2 implements u42 {
    public final /* synthetic */ e a;
    public final /* synthetic */ kyc b;
    public final /* synthetic */ f71 c;

    public ha2(f71 f71Var, kyc kycVar, e eVar) {
        this.a = eVar;
        this.b = kycVar;
        this.c = f71Var;
    }

    @Override // u42
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        f71 f71Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f71Var.s1;
        kyc kycVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            el.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new ga2(kycVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                dqa dqaVar = new dqa();
                if (obj instanceof a27) {
                    a27 a27Var = (a27) obj;
                    String str = a27Var.h;
                    if (str != null) {
                        dqaVar.c = str;
                    } else {
                        dqaVar.c = a27Var.I;
                    }
                    dqaVar.e = a27Var.c;
                    dqaVar.f = a27Var.g;
                    dqaVar.k = a27Var.s;
                    dqaVar.p = a27Var.d();
                    dqaVar.z = a27Var.m;
                    dqaVar.q = true;
                    dqaVar.o = a27Var.b;
                    CharSequence charSequence = a27Var.a;
                    dqaVar.d = charSequence != null ? charSequence.toString() : null;
                    dqaVar.i = a27Var.n;
                    dqaVar.j = a27Var.r;
                    dqaVar.h = a27Var.x;
                    dqaVar.v = a27Var.S;
                    dqaVar.y = a27Var;
                } else if (obj instanceof e27) {
                    e27 e27Var = (e27) obj;
                    String str2 = e27Var.h;
                    if (str2 != null) {
                        dqaVar.c = str2;
                    } else {
                        dqaVar.l = e27Var;
                    }
                    dqaVar.e = e27Var.c;
                    dqaVar.f = e27Var.g;
                    dqaVar.k = e27Var.s;
                    CharSequence charSequence2 = e27Var.I;
                    dqaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                    dqaVar.i = e27Var.n;
                    dqaVar.j = e27Var.r;
                    dqaVar.h = e27Var.x;
                    TLRPC.BotInlineResult botInlineResult = e27Var.N;
                    if (botInlineResult != null && e27Var.H) {
                        dqaVar.m = botInlineResult;
                        dqaVar.n = e27Var.O;
                    }
                    System.currentTimeMillis();
                }
                kycVar.a(new ey8(dqaVar));
            }
        }
        f71Var.V(true);
    }

    @Override // u42
    public final boolean K() {
        return false;
    }

    @Override // u42
    public final boolean N0() {
        return false;
    }

    @Override // u42
    public final void u(o1 o1Var) {
        j38.f(this.a.getCurrentAccount()).d(o1Var);
    }

    @Override // u42
    public final void h0() {
    }

    @Override // u42
    public final void k0() {
    }

    @Override // u42
    public final void B0(TLRPC.User user) {
    }

    @Override // u42
    public final void y0(Object obj) {
    }

    @Override // u42
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
