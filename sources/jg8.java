// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jg8 implements xh8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ mg8 d;

    public /* synthetic */ jg8(mg8 mg8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = mg8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // xh8
    public final boolean e() {
        byte b = this.a;
        return true;
    }

    @Override // xh8
    public final void h() {
        byte b = this.a;
    }

    @Override // xh8
    public final void i(Editable editable) {
        byte b = this.a;
        mg8 mg8Var = this.d;
        switch (b) {
            case 0:
                lx3 lx3Var = mg8Var.P;
                mg8Var.a = editable;
                lx3Var.setText(editable);
                break;
            default:
                lx3 lx3Var2 = mg8Var.P;
                mg8Var.a = editable;
                lx3Var2.setText(editable);
                break;
        }
    }

    @Override // xh8
    public final void j() {
        byte b = this.a;
    }

    @Override // xh8
    public final void l(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        mg8 mg8Var = this.d;
        switch (b) {
            case 0:
                mg8Var.removeSelfFromStack();
                if (!z) {
                    mg8Var.b0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
            default:
                mg8Var.removeSelfFromStack();
                if (!z) {
                    mg8Var.b0(hashMap, arrayList, z2, i);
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
