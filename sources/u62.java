// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class u62 implements q12 {
    public final /* synthetic */ e a;
    public final /* synthetic */ ngc b;
    public final /* synthetic */ g41 c;

    public u62(g41 g41Var, ngc ngcVar, e eVar) {
        this.a = eVar;
        this.b = ngcVar;
        this.c = g41Var;
    }

    @Override // q12
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        g41 g41Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = g41Var.d2;
        ngc ngcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            jj.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new t62(ngcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                jba jbaVar = new jba();
                if (obj instanceof uq6) {
                    uq6 uq6Var = (uq6) obj;
                    String str = uq6Var.h;
                    if (str != null) {
                        jbaVar.c = str;
                    } else {
                        jbaVar.c = uq6Var.I;
                    }
                    jbaVar.e = uq6Var.c;
                    jbaVar.f = uq6Var.g;
                    jbaVar.k = uq6Var.s;
                    jbaVar.p = uq6Var.d();
                    jbaVar.z = uq6Var.m;
                    jbaVar.q = true;
                    jbaVar.o = uq6Var.b;
                    CharSequence charSequence = uq6Var.a;
                    jbaVar.d = charSequence != null ? charSequence.toString() : null;
                    jbaVar.i = uq6Var.n;
                    jbaVar.j = uq6Var.r;
                    jbaVar.h = uq6Var.x;
                    jbaVar.v = uq6Var.S;
                    jbaVar.y = uq6Var;
                } else if (obj instanceof yq6) {
                    yq6 yq6Var = (yq6) obj;
                    String str2 = yq6Var.h;
                    if (str2 != null) {
                        jbaVar.c = str2;
                    } else {
                        jbaVar.l = yq6Var;
                    }
                    jbaVar.e = yq6Var.c;
                    jbaVar.f = yq6Var.g;
                    jbaVar.k = yq6Var.s;
                    CharSequence charSequence2 = yq6Var.I;
                    jbaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                    jbaVar.i = yq6Var.n;
                    jbaVar.j = yq6Var.r;
                    jbaVar.h = yq6Var.x;
                    TLRPC.BotInlineResult botInlineResult = yq6Var.N;
                    if (botInlineResult != null && yq6Var.H) {
                        jbaVar.m = botInlineResult;
                        jbaVar.n = yq6Var.O;
                    }
                    System.currentTimeMillis();
                }
                ngcVar.a(new ok8(jbaVar));
            }
        }
        g41Var.a(true);
    }

    @Override // q12
    public final boolean J() {
        return false;
    }

    @Override // q12
    public final boolean O0() {
        return false;
    }

    @Override // q12
    public final void b1(vq0 vq0Var) {
        lq7.f(this.a.getCurrentAccount()).d(vq0Var);
    }

    @Override // q12
    public final void E0(TLRPC.User user) {
    }

    @Override // q12
    public final void f0() {
    }

    @Override // q12
    public final void m0() {
    }

    @Override // q12
    public final void v0(Object obj) {
    }

    @Override // q12
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
