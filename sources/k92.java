// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class k92 implements x32 {
    public final /* synthetic */ e a;
    public final /* synthetic */ yvc b;
    public final /* synthetic */ f61 c;

    public k92(f61 f61Var, yvc yvcVar, e eVar) {
        this.a = eVar;
        this.b = yvcVar;
        this.c = f61Var;
    }

    @Override // x32
    public final boolean F() {
        return false;
    }

    @Override // x32
    public final void G0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        f61 f61Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f61Var.s1;
        yvc yvcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            ek.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new j92(yvcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                moa moaVar = new moa();
                if (obj instanceof p07) {
                    p07 p07Var = (p07) obj;
                    String str = p07Var.h;
                    if (str != null) {
                        moaVar.c = str;
                    } else {
                        moaVar.c = p07Var.I;
                    }
                    moaVar.e = p07Var.c;
                    moaVar.f = p07Var.g;
                    moaVar.k = p07Var.s;
                    moaVar.p = p07Var.d();
                    moaVar.z = p07Var.m;
                    moaVar.q = true;
                    moaVar.o = p07Var.b;
                    CharSequence charSequence = p07Var.a;
                    moaVar.d = charSequence != null ? charSequence.toString() : null;
                    moaVar.i = p07Var.n;
                    moaVar.j = p07Var.r;
                    moaVar.h = p07Var.x;
                    moaVar.v = p07Var.S;
                    moaVar.y = p07Var;
                } else if (obj instanceof t07) {
                    t07 t07Var = (t07) obj;
                    String str2 = t07Var.h;
                    if (str2 != null) {
                        moaVar.c = str2;
                    } else {
                        moaVar.l = t07Var;
                    }
                    moaVar.e = t07Var.c;
                    moaVar.f = t07Var.g;
                    moaVar.k = t07Var.s;
                    CharSequence charSequence2 = t07Var.I;
                    moaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                    moaVar.i = t07Var.n;
                    moaVar.j = t07Var.r;
                    moaVar.h = t07Var.x;
                    TLRPC.BotInlineResult botInlineResult = t07Var.N;
                    if (botInlineResult != null && t07Var.H) {
                        moaVar.m = botInlineResult;
                        moaVar.n = t07Var.O;
                    }
                    System.currentTimeMillis();
                }
                yvcVar.a(new rw8(moaVar));
            }
        }
        f61Var.V(true);
    }

    @Override // x32
    public final boolean J0() {
        return false;
    }

    @Override // x32
    public final void u(o1 o1Var) {
        v18.f(this.a.getCurrentAccount()).d(o1Var);
    }

    @Override // x32
    public final void n0() {
    }

    @Override // x32
    public final void s0() {
    }

    @Override // x32
    public final void C0(TLRPC.User user) {
    }

    @Override // x32
    public final void w0(Object obj) {
    }

    @Override // x32
    public final void x0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
