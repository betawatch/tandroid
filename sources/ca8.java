// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ca8 implements qb8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ fa8 d;

    public /* synthetic */ ca8(fa8 fa8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = fa8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // qb8
    public final boolean f() {
        byte b = this.a;
        return true;
    }

    @Override // qb8
    public final void k() {
        byte b = this.a;
    }

    @Override // qb8
    public final void l(Editable editable) {
        byte b = this.a;
        fa8 fa8Var = this.d;
        switch (b) {
            case 0:
                qv3 qv3Var = fa8Var.P;
                fa8Var.a = editable;
                qv3Var.setText(editable);
                break;
            default:
                qv3 qv3Var2 = fa8Var.P;
                fa8Var.a = editable;
                qv3Var2.setText(editable);
                break;
        }
    }

    @Override // qb8
    public final void p() {
        byte b = this.a;
    }

    @Override // qb8
    public final void s(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        fa8 fa8Var = this.d;
        switch (b) {
            case 0:
                fa8Var.removeSelfFromStack();
                if (!z) {
                    fa8Var.a0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
            default:
                fa8Var.removeSelfFromStack();
                if (!z) {
                    fa8Var.a0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
        }
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }
}
