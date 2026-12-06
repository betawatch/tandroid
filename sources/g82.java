// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class g82 implements v22 {
    public final /* synthetic */ e a;
    public final /* synthetic */ mkc b;
    public final /* synthetic */ j51 c;

    public g82(j51 j51Var, mkc mkcVar, e eVar) {
        this.a = eVar;
        this.b = mkcVar;
        this.c = j51Var;
    }

    @Override // v22
    public final void C0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        j51 j51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j51Var.p1;
        mkc mkcVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            xj.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new f82(mkcVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                uea ueaVar = new uea();
                if (obj instanceof ct6) {
                    ct6 ct6Var = (ct6) obj;
                    String str = ct6Var.h;
                    if (str != null) {
                        ueaVar.c = str;
                    } else {
                        ueaVar.c = ct6Var.I;
                    }
                    ueaVar.e = ct6Var.c;
                    ueaVar.f = ct6Var.g;
                    ueaVar.k = ct6Var.s;
                    ueaVar.p = ct6Var.d();
                    ueaVar.z = ct6Var.m;
                    ueaVar.q = true;
                    ueaVar.o = ct6Var.b;
                    CharSequence charSequence = ct6Var.a;
                    ueaVar.d = charSequence != null ? charSequence.toString() : null;
                    ueaVar.i = ct6Var.n;
                    ueaVar.j = ct6Var.r;
                    ueaVar.h = ct6Var.x;
                    ueaVar.v = ct6Var.S;
                    ueaVar.y = ct6Var;
                } else if (obj instanceof gt6) {
                    gt6 gt6Var = (gt6) obj;
                    String str2 = gt6Var.h;
                    if (str2 != null) {
                        ueaVar.c = str2;
                    } else {
                        ueaVar.l = gt6Var;
                    }
                    ueaVar.e = gt6Var.c;
                    ueaVar.f = gt6Var.g;
                    ueaVar.k = gt6Var.s;
                    CharSequence charSequence2 = gt6Var.I;
                    ueaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                    ueaVar.i = gt6Var.n;
                    ueaVar.j = gt6Var.r;
                    ueaVar.h = gt6Var.x;
                    TLRPC.BotInlineResult botInlineResult = gt6Var.N;
                    if (botInlineResult != null && gt6Var.H) {
                        ueaVar.m = botInlineResult;
                        ueaVar.n = gt6Var.O;
                    }
                    System.currentTimeMillis();
                }
                mkcVar.a(new xn8(ueaVar));
            }
        }
        j51Var.W(true);
    }

    @Override // v22
    public final boolean I0() {
        return false;
    }

    @Override // v22
    public final void n(p1 p1Var) {
        yt7.f(this.a.getCurrentAccount()).d(p1Var);
    }

    @Override // v22
    public final boolean x() {
        return false;
    }

    @Override // v22
    public final void Q() {
    }

    @Override // v22
    public final void e0() {
    }

    @Override // v22
    public final void h0(Object obj) {
    }

    @Override // v22
    public final void y0(TLRPC.User user) {
    }

    @Override // v22
    public final void o0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
