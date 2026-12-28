// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class a82 implements p22 {
    public final /* synthetic */ e a;
    public final /* synthetic */ d8f b;
    public final /* synthetic */ w51 c;

    public a82(w51 w51Var, d8f d8fVar, e eVar) {
        this.a = eVar;
        this.b = d8fVar;
        this.c = w51Var;
    }

    @Override // p22
    public final boolean K1() {
        return false;
    }

    @Override // p22
    public final boolean a0() {
        return false;
    }

    @Override // p22
    public final void k(o1 o1Var) {
        yv7.f(this.a.getCurrentAccount()).d(o1Var);
    }

    @Override // p22
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        w51 w51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w51Var.s1;
        d8f d8fVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            qk.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new z72(d8fVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                ufa ufaVar = new ufa();
                if (obj instanceof uu6) {
                    uu6 uu6Var = (uu6) obj;
                    String str = uu6Var.h;
                    if (str != null) {
                        ufaVar.c = str;
                    } else {
                        ufaVar.c = uu6Var.I;
                    }
                    ufaVar.e = uu6Var.c;
                    ufaVar.f = uu6Var.g;
                    ufaVar.k = uu6Var.s;
                    ufaVar.p = uu6Var.d();
                    ufaVar.z = uu6Var.m;
                    ufaVar.q = true;
                    ufaVar.o = uu6Var.b;
                    CharSequence charSequence = uu6Var.a;
                    ufaVar.d = charSequence != null ? charSequence.toString() : null;
                    ufaVar.i = uu6Var.n;
                    ufaVar.j = uu6Var.r;
                    ufaVar.h = uu6Var.x;
                    ufaVar.v = uu6Var.S;
                    ufaVar.y = uu6Var;
                } else if (obj instanceof yu6) {
                    yu6 yu6Var = (yu6) obj;
                    String str2 = yu6Var.h;
                    if (str2 != null) {
                        ufaVar.c = str2;
                    } else {
                        ufaVar.l = yu6Var;
                    }
                    ufaVar.e = yu6Var.c;
                    ufaVar.f = yu6Var.g;
                    ufaVar.k = yu6Var.s;
                    CharSequence charSequence2 = yu6Var.I;
                    ufaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                    ufaVar.i = yu6Var.n;
                    ufaVar.j = yu6Var.r;
                    ufaVar.h = yu6Var.x;
                    frb frbVar = yu6Var.N;
                    if (frbVar != null && yu6Var.H) {
                        ufaVar.m = frbVar;
                        ufaVar.n = yu6Var.O;
                    }
                    System.currentTimeMillis();
                }
                d8fVar.a(new pp8(ufaVar));
            }
        }
        w51Var.V(true);
    }

    @Override // p22
    public final void B0() {
    }

    @Override // p22
    public final void p0() {
    }

    @Override // p22
    public final void K0(Object obj) {
    }

    @Override // p22
    public final void W(qzc qzcVar) {
    }

    @Override // p22
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
