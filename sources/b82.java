// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class b82 implements q22 {
    public final /* synthetic */ e a;
    public final /* synthetic */ ubf b;
    public final /* synthetic */ x51 c;

    public b82(x51 x51Var, ubf ubfVar, e eVar) {
        this.a = eVar;
        this.b = ubfVar;
        this.c = x51Var;
    }

    @Override // q22
    public final boolean L1() {
        return false;
    }

    @Override // q22
    public final boolean Z() {
        return false;
    }

    @Override // q22
    public final void k(o1 o1Var) {
        ex7.f(this.a.getCurrentAccount()).d(o1Var);
    }

    @Override // q22
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        x51 x51Var = this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = x51Var.s1;
        ubf ubfVar = this.b;
        if (i == 15) {
            e eVar = this.a;
            qk.d0(eVar.getContext(), eVar.getResourceProvider(), null, null, new a82(ubfVar, (byte) 0), null);
        } else if (i == 7 || i == 8) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotosOrder.size() > 0) {
                Object obj = selectedPhotos.get(selectedPhotosOrder.get(0));
                nha nhaVar = new nha();
                if (obj instanceof bw6) {
                    bw6 bw6Var = (bw6) obj;
                    String str = bw6Var.h;
                    if (str != null) {
                        nhaVar.c = str;
                    } else {
                        nhaVar.c = bw6Var.I;
                    }
                    nhaVar.e = bw6Var.c;
                    nhaVar.f = bw6Var.g;
                    nhaVar.k = bw6Var.s;
                    nhaVar.p = bw6Var.d();
                    nhaVar.z = bw6Var.m;
                    nhaVar.q = true;
                    nhaVar.o = bw6Var.b;
                    CharSequence charSequence = bw6Var.a;
                    nhaVar.d = charSequence != null ? charSequence.toString() : null;
                    nhaVar.i = bw6Var.n;
                    nhaVar.j = bw6Var.r;
                    nhaVar.h = bw6Var.x;
                    nhaVar.v = bw6Var.S;
                    nhaVar.y = bw6Var;
                } else if (obj instanceof fw6) {
                    fw6 fw6Var = (fw6) obj;
                    String str2 = fw6Var.h;
                    if (str2 != null) {
                        nhaVar.c = str2;
                    } else {
                        nhaVar.l = fw6Var;
                    }
                    nhaVar.e = fw6Var.c;
                    nhaVar.f = fw6Var.g;
                    nhaVar.k = fw6Var.s;
                    CharSequence charSequence2 = fw6Var.I;
                    nhaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                    nhaVar.i = fw6Var.n;
                    nhaVar.j = fw6Var.r;
                    nhaVar.h = fw6Var.x;
                    ntb ntbVar = fw6Var.N;
                    if (ntbVar != null && fw6Var.H) {
                        nhaVar.m = ntbVar;
                        nhaVar.n = fw6Var.O;
                    }
                    System.currentTimeMillis();
                }
                ubfVar.a(new hr8(nhaVar));
            }
        }
        x51Var.W(true);
    }

    @Override // q22
    public final void B0() {
    }

    @Override // q22
    public final void o0() {
    }

    @Override // q22
    public final void K0(Object obj) {
    }

    @Override // q22
    public final void V(k2d k2dVar) {
    }

    @Override // q22
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
