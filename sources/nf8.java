// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nf8 implements ch8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ qf8 d;

    public /* synthetic */ nf8(qf8 qf8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = qf8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // ch8
    public final boolean e() {
        byte b = this.a;
        return true;
    }

    @Override // ch8
    public final void g() {
        byte b = this.a;
    }

    @Override // ch8
    public final void k(Editable editable) {
        byte b = this.a;
        qf8 qf8Var = this.d;
        switch (b) {
            case 0:
                xw3 xw3Var = qf8Var.P;
                qf8Var.a = editable;
                xw3Var.setText(editable);
                break;
            default:
                xw3 xw3Var2 = qf8Var.P;
                qf8Var.a = editable;
                xw3Var2.setText(editable);
                break;
        }
    }

    @Override // ch8
    public final void v() {
        byte b = this.a;
    }

    @Override // ch8
    public final void z(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        qf8 qf8Var = this.d;
        switch (b) {
            case 0:
                qf8Var.removeSelfFromStack();
                if (!z) {
                    qf8Var.a0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
            default:
                qf8Var.removeSelfFromStack();
                if (!z) {
                    qf8Var.a0(hashMap, arrayList, z2, i);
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
