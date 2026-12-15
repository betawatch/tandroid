// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class h82 implements v22 {
    public final /* synthetic */ e a;
    public final /* synthetic */ cnc b;
    public final /* synthetic */ o51 c;

    public h82(o51 o51Var, cnc cncVar, e eVar) {
        this.a = eVar;
        this.b = cncVar;
        this.c = o51Var;
    }

    @Override // v22
    public final void A(p1 p1Var) {
        uv7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override // v22
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        o51 o51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o51Var.p1;
        cnc cncVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            dk.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new g82(cncVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                sga sgaVar = new sga();
                if (obj instanceof wu6) {
                    wu6 wu6Var = (wu6) obj;
                    String str = wu6Var.h;
                    if (str != null) {
                        sgaVar.c = str;
                    } else {
                        sgaVar.c = wu6Var.I;
                    }
                    sgaVar.e = wu6Var.c;
                    sgaVar.f = wu6Var.g;
                    sgaVar.k = wu6Var.s;
                    sgaVar.p = wu6Var.d();
                    sgaVar.z = wu6Var.m;
                    sgaVar.q = true;
                    sgaVar.o = wu6Var.b;
                    CharSequence charSequence = wu6Var.a;
                    sgaVar.d = charSequence != null ? charSequence.toString() : null;
                    sgaVar.i = wu6Var.n;
                    sgaVar.j = wu6Var.r;
                    sgaVar.h = wu6Var.x;
                    sgaVar.v = wu6Var.S;
                    sgaVar.y = wu6Var;
                } else if (obj instanceof av6) {
                    av6 av6Var = (av6) obj;
                    String str2 = av6Var.h;
                    if (str2 != null) {
                        sgaVar.c = str2;
                    } else {
                        sgaVar.l = av6Var;
                    }
                    sgaVar.e = av6Var.c;
                    sgaVar.f = av6Var.g;
                    sgaVar.k = av6Var.s;
                    CharSequence charSequence2 = av6Var.I;
                    sgaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                    sgaVar.i = av6Var.n;
                    sgaVar.j = av6Var.r;
                    sgaVar.h = av6Var.x;
                    TLRPC.BotInlineResult botInlineResult = av6Var.N;
                    if (botInlineResult != null && av6Var.H) {
                        sgaVar.m = botInlineResult;
                        sgaVar.n = av6Var.O;
                    }
                    System.currentTimeMillis();
                }
                cncVar.a(new aq8(sgaVar));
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
