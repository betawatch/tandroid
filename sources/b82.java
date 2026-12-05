// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class b82 implements q22 {
    public final /* synthetic */ e a;
    public final /* synthetic */ fkc b;
    public final /* synthetic */ e51 c;

    public b82(e51 e51Var, fkc fkcVar, e eVar) {
        this.a = eVar;
        this.b = fkcVar;
        this.c = e51Var;
    }

    @Override // q22
    public final void o(p1 p1Var) {
        rt7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override // q22
    public final void u0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        e51 e51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = e51Var.p1;
        fkc fkcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            rj.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new a82(fkcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                jea jeaVar = new jea();
                if (obj instanceof ws6) {
                    ws6 ws6Var = (ws6) obj;
                    String str = ws6Var.h;
                    if (str != null) {
                        jeaVar.c = str;
                    } else {
                        jeaVar.c = ws6Var.I;
                    }
                    jeaVar.e = ws6Var.c;
                    jeaVar.f = ws6Var.g;
                    jeaVar.k = ws6Var.s;
                    jeaVar.p = ws6Var.d();
                    jeaVar.z = ws6Var.m;
                    jeaVar.q = true;
                    jeaVar.o = ws6Var.b;
                    CharSequence charSequence = ws6Var.a;
                    jeaVar.d = charSequence != null ? charSequence.toString() : null;
                    jeaVar.i = ws6Var.n;
                    jeaVar.j = ws6Var.r;
                    jeaVar.h = ws6Var.x;
                    jeaVar.v = ws6Var.S;
                    jeaVar.y = ws6Var;
                } else if (obj instanceof at6) {
                    at6 at6Var = (at6) obj;
                    String str2 = at6Var.h;
                    if (str2 != null) {
                        jeaVar.c = str2;
                    } else {
                        jeaVar.l = at6Var;
                    }
                    jeaVar.e = at6Var.c;
                    jeaVar.f = at6Var.g;
                    jeaVar.k = at6Var.s;
                    CharSequence charSequence2 = at6Var.I;
                    jeaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                    jeaVar.i = at6Var.n;
                    jeaVar.j = at6Var.r;
                    jeaVar.h = at6Var.x;
                    TLRPC.BotInlineResult botInlineResult = at6Var.N;
                    if (botInlineResult != null && at6Var.H) {
                        jeaVar.m = botInlineResult;
                        jeaVar.n = at6Var.O;
                    }
                    System.currentTimeMillis();
                }
                fkcVar.a(new qn8(jeaVar));
            }
        }
        e51Var.W(true);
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
    public final void L() {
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
