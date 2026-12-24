// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class bi8 implements pj8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ ei8 d;

    public /* synthetic */ bi8(ei8 ei8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = ei8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // pj8
    public final boolean d() {
        byte b = this.a;
        return true;
    }

    @Override // pj8
    public final void h() {
        byte b = this.a;
    }

    @Override // pj8
    public final void k(Editable editable) {
        byte b = this.a;
        ei8 ei8Var = this.d;
        switch (b) {
            case 0:
                nx3 nx3Var = ei8Var.P;
                ei8Var.a = editable;
                nx3Var.setText(editable);
                break;
            default:
                nx3 nx3Var2 = ei8Var.P;
                ei8Var.a = editable;
                nx3Var2.setText(editable);
                break;
        }
    }

    @Override // pj8
    public final void m() {
        byte b = this.a;
    }

    @Override // pj8
    public final void q(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        ei8 ei8Var = this.d;
        switch (b) {
            case 0:
                ei8Var.removeSelfFromStack();
                if (!z) {
                    ei8Var.a0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
            default:
                ei8Var.removeSelfFromStack();
                if (!z) {
                    ei8Var.a0(hashMap, arrayList, z2, i);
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
