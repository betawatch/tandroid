// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class b82 implements q22 {
    public final /* synthetic */ e a;
    public final /* synthetic */ pic b;
    public final /* synthetic */ d51 c;

    public b82(d51 d51Var, pic picVar, e eVar) {
        this.a = eVar;
        this.b = picVar;
        this.c = d51Var;
    }

    @Override // q22
    public final void n(p1 p1Var) {
        ds7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override // q22
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        d51 d51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d51Var.p1;
        pic picVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            qj.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new a82(picVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                bda bdaVar = new bda();
                if (obj instanceof ks6) {
                    ks6 ks6Var = (ks6) obj;
                    String str = ks6Var.h;
                    if (str != null) {
                        bdaVar.c = str;
                    } else {
                        bdaVar.c = ks6Var.I;
                    }
                    bdaVar.e = ks6Var.c;
                    bdaVar.f = ks6Var.g;
                    bdaVar.k = ks6Var.s;
                    bdaVar.p = ks6Var.d();
                    bdaVar.z = ks6Var.m;
                    bdaVar.q = true;
                    bdaVar.o = ks6Var.b;
                    CharSequence charSequence = ks6Var.a;
                    bdaVar.d = charSequence != null ? charSequence.toString() : null;
                    bdaVar.i = ks6Var.n;
                    bdaVar.j = ks6Var.r;
                    bdaVar.h = ks6Var.x;
                    bdaVar.v = ks6Var.S;
                    bdaVar.y = ks6Var;
                } else if (obj instanceof os6) {
                    os6 os6Var = (os6) obj;
                    String str2 = os6Var.h;
                    if (str2 != null) {
                        bdaVar.c = str2;
                    } else {
                        bdaVar.l = os6Var;
                    }
                    bdaVar.e = os6Var.c;
                    bdaVar.f = os6Var.g;
                    bdaVar.k = os6Var.s;
                    CharSequence charSequence2 = os6Var.I;
                    bdaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                    bdaVar.i = os6Var.n;
                    bdaVar.j = os6Var.r;
                    bdaVar.h = os6Var.x;
                    TLRPC.BotInlineResult botInlineResult = os6Var.N;
                    if (botInlineResult != null && os6Var.H) {
                        bdaVar.m = botInlineResult;
                        bdaVar.n = os6Var.O;
                    }
                    System.currentTimeMillis();
                }
                picVar.a(new im8(bdaVar));
            }
        }
        d51Var.W(true);
    }

    @Override // q22
    public final boolean x() {
        return false;
    }

    @Override // q22
    public final boolean z0() {
        return false;
    }

    @Override // q22
    public final void R() {
    }

    @Override // q22
    public final void b0() {
    }

    @Override // q22
    public final void e0(Object obj) {
    }

    @Override // q22
    public final void p0(TLRPC.User user) {
    }

    @Override // q22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
