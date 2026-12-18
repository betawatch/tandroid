// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cn8 implements qo8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ fn8 d;

    public /* synthetic */ cn8(fn8 fn8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = fn8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // qo8
    public final void J() {
        byte b = this.a;
    }

    @Override // qo8
    public final void N(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        fn8 fn8Var = this.d;
        switch (b) {
            case 0:
                fn8Var.removeSelfFromStack();
                if (!z) {
                    fn8Var.h0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
            default:
                fn8Var.removeSelfFromStack();
                if (!z) {
                    fn8Var.h0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
        }
    }

    @Override // qo8
    public final boolean f() {
        byte b = this.a;
        return true;
    }

    @Override // qo8
    public final void q() {
        byte b = this.a;
    }

    @Override // qo8
    public final void t(Editable editable) {
        byte b = this.a;
        fn8 fn8Var = this.d;
        switch (b) {
            case 0:
                yz3 yz3Var = fn8Var.S;
                fn8Var.a = editable;
                yz3Var.setText(editable);
                break;
            default:
                yz3 yz3Var2 = fn8Var.S;
                fn8Var.a = editable;
                yz3Var2.setText(editable);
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
