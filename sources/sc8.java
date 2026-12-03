// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sc8 implements he8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ vc8 d;

    public /* synthetic */ sc8(vc8 vc8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = vc8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // he8
    public final void b() {
        byte b = this.a;
    }

    @Override // he8
    public final boolean d() {
        byte b = this.a;
        return true;
    }

    @Override // he8
    public final void j(Editable editable) {
        byte b = this.a;
        vc8 vc8Var = this.d;
        switch (b) {
            case 0:
                nw3 nw3Var = vc8Var.P;
                vc8Var.a = editable;
                nw3Var.setText(editable);
                break;
            default:
                nw3 nw3Var2 = vc8Var.P;
                vc8Var.a = editable;
                nw3Var2.setText(editable);
                break;
        }
    }

    @Override // he8
    public final void q() {
        byte b = this.a;
    }

    @Override // he8
    public final void s(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        vc8 vc8Var = this.d;
        switch (b) {
            case 0:
                vc8Var.removeSelfFromStack();
                if (!z) {
                    vc8Var.a0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
            default:
                vc8Var.removeSelfFromStack();
                if (!z) {
                    vc8Var.a0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    private final void e() {
    }

    private final void f() {
    }
}
