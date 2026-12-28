// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bg8 implements qh8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ eg8 d;

    public /* synthetic */ bg8(eg8 eg8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = eg8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // qh8
    public final boolean d() {
        byte b = this.a;
        return true;
    }

    @Override // qh8
    public final void g() {
        byte b = this.a;
    }

    @Override // qh8
    public final void h(Editable editable) {
        byte b = this.a;
        eg8 eg8Var = this.d;
        switch (b) {
            case 0:
                zx3 zx3Var = eg8Var.S;
                eg8Var.a = editable;
                zx3Var.setText(editable);
                break;
            default:
                zx3 zx3Var2 = eg8Var.S;
                eg8Var.a = editable;
                zx3Var2.setText(editable);
                break;
        }
    }

    @Override // qh8
    public final void j() {
        byte b = this.a;
    }

    @Override // qh8
    public final void m(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        eg8 eg8Var = this.d;
        switch (b) {
            case 0:
                eg8Var.removeSelfFromStack();
                if (!z) {
                    eg8Var.i0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
            default:
                eg8Var.removeSelfFromStack();
                if (!z) {
                    eg8Var.i0(hashMap, arrayList, z2, i);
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

    private final void e() {
    }
}
