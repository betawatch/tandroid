// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gg8 implements uh8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ jg8 d;

    public /* synthetic */ gg8(jg8 jg8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = jg8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // uh8
    public final boolean e() {
        byte b = this.a;
        return true;
    }

    @Override // uh8
    public final void h() {
        byte b = this.a;
    }

    @Override // uh8
    public final void i(Editable editable) {
        byte b = this.a;
        jg8 jg8Var = this.d;
        switch (b) {
            case 0:
                jx3 jx3Var = jg8Var.P;
                jg8Var.a = editable;
                jx3Var.setText(editable);
                break;
            default:
                jx3 jx3Var2 = jg8Var.P;
                jg8Var.a = editable;
                jx3Var2.setText(editable);
                break;
        }
    }

    @Override // uh8
    public final void j() {
        byte b = this.a;
    }

    @Override // uh8
    public final void l(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        jg8 jg8Var = this.d;
        switch (b) {
            case 0:
                jg8Var.removeSelfFromStack();
                if (!z) {
                    jg8Var.b0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
            default:
                jg8Var.removeSelfFromStack();
                if (!z) {
                    jg8Var.b0(hashMap, arrayList, z2, i);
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
