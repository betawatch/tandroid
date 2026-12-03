// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class c82 implements r22 {
    public final /* synthetic */ e a;
    public final /* synthetic */ qic b;
    public final /* synthetic */ e51 c;

    public c82(e51 e51Var, qic qicVar, e eVar) {
        this.a = eVar;
        this.b = qicVar;
        this.c = e51Var;
    }

    @Override // r22
    public final void n(p1 p1Var) {
        es7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override // r22
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        e51 e51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = e51Var.p1;
        qic qicVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            rj.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new b82(qicVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                cda cdaVar = new cda();
                if (obj instanceof ms6) {
                    ms6 ms6Var = (ms6) obj;
                    String str = ms6Var.h;
                    if (str != null) {
                        cdaVar.c = str;
                    } else {
                        cdaVar.c = ms6Var.I;
                    }
                    cdaVar.e = ms6Var.c;
                    cdaVar.f = ms6Var.g;
                    cdaVar.k = ms6Var.s;
                    cdaVar.p = ms6Var.d();
                    cdaVar.z = ms6Var.m;
                    cdaVar.q = true;
                    cdaVar.o = ms6Var.b;
                    CharSequence charSequence = ms6Var.a;
                    cdaVar.d = charSequence != null ? charSequence.toString() : null;
                    cdaVar.i = ms6Var.n;
                    cdaVar.j = ms6Var.r;
                    cdaVar.h = ms6Var.x;
                    cdaVar.v = ms6Var.S;
                    cdaVar.y = ms6Var;
                } else if (obj instanceof qs6) {
                    qs6 qs6Var = (qs6) obj;
                    String str2 = qs6Var.h;
                    if (str2 != null) {
                        cdaVar.c = str2;
                    } else {
                        cdaVar.l = qs6Var;
                    }
                    cdaVar.e = qs6Var.c;
                    cdaVar.f = qs6Var.g;
                    cdaVar.k = qs6Var.s;
                    CharSequence charSequence2 = qs6Var.I;
                    cdaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                    cdaVar.i = qs6Var.n;
                    cdaVar.j = qs6Var.r;
                    cdaVar.h = qs6Var.x;
                    TLRPC.BotInlineResult botInlineResult = qs6Var.N;
                    if (botInlineResult != null && qs6Var.H) {
                        cdaVar.m = botInlineResult;
                        cdaVar.n = qs6Var.O;
                    }
                    System.currentTimeMillis();
                }
                qicVar.a(new jm8(cdaVar));
            }
        }
        e51Var.W(true);
    }

    @Override // r22
    public final boolean x() {
        return false;
    }

    @Override // r22
    public final boolean z0() {
        return false;
    }

    @Override // r22
    public final void R() {
    }

    @Override // r22
    public final void b0() {
    }

    @Override // r22
    public final void e0(Object obj) {
    }

    @Override // r22
    public final void p0(TLRPC.User user) {
    }

    @Override // r22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
