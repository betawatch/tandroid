// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class b82 implements q22 {
    public final /* synthetic */ e a;
    public final /* synthetic */ qic b;
    public final /* synthetic */ d51 c;

    public b82(d51 d51Var, qic qicVar, e eVar) {
        this.a = eVar;
        this.b = qicVar;
        this.c = d51Var;
    }

    @Override // q22
    public final void n(p1 p1Var) {
        es7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override // q22
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        d51 d51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d51Var.p1;
        qic qicVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            qj.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new a82(qicVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                cda cdaVar = new cda();
                if (obj instanceof ls6) {
                    ls6 ls6Var = (ls6) obj;
                    String str = ls6Var.h;
                    if (str != null) {
                        cdaVar.c = str;
                    } else {
                        cdaVar.c = ls6Var.I;
                    }
                    cdaVar.e = ls6Var.c;
                    cdaVar.f = ls6Var.g;
                    cdaVar.k = ls6Var.s;
                    cdaVar.p = ls6Var.d();
                    cdaVar.z = ls6Var.m;
                    cdaVar.q = true;
                    cdaVar.o = ls6Var.b;
                    CharSequence charSequence = ls6Var.a;
                    cdaVar.d = charSequence != null ? charSequence.toString() : null;
                    cdaVar.i = ls6Var.n;
                    cdaVar.j = ls6Var.r;
                    cdaVar.h = ls6Var.x;
                    cdaVar.v = ls6Var.S;
                    cdaVar.y = ls6Var;
                } else if (obj instanceof ps6) {
                    ps6 ps6Var = (ps6) obj;
                    String str2 = ps6Var.h;
                    if (str2 != null) {
                        cdaVar.c = str2;
                    } else {
                        cdaVar.l = ps6Var;
                    }
                    cdaVar.e = ps6Var.c;
                    cdaVar.f = ps6Var.g;
                    cdaVar.k = ps6Var.s;
                    CharSequence charSequence2 = ps6Var.I;
                    cdaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                    cdaVar.i = ps6Var.n;
                    cdaVar.j = ps6Var.r;
                    cdaVar.h = ps6Var.x;
                    TLRPC.BotInlineResult botInlineResult = ps6Var.N;
                    if (botInlineResult != null && ps6Var.H) {
                        cdaVar.m = botInlineResult;
                        cdaVar.n = ps6Var.O;
                    }
                    System.currentTimeMillis();
                }
                qicVar.a(new jm8(cdaVar));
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
