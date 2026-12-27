// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ko8 implements zp8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ no8 d;

    public /* synthetic */ ko8(no8 no8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = no8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // zp8
    public final void Q() {
        byte b = this.a;
    }

    @Override // zp8
    public final void U(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        no8 no8Var = this.d;
        switch (b) {
            case 0:
                no8Var.removeSelfFromStack();
                if (!z) {
                    no8Var.i0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
            default:
                no8Var.removeSelfFromStack();
                if (!z) {
                    no8Var.i0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
        }
    }

    @Override // zp8
    public final boolean g() {
        byte b = this.a;
        return true;
    }

    @Override // zp8
    public final void u() {
        byte b = this.a;
    }

    @Override // zp8
    public final void x(Editable editable) {
        byte b = this.a;
        no8 no8Var = this.d;
        switch (b) {
            case 0:
                b14 b14Var = no8Var.S;
                no8Var.a = editable;
                b14Var.setText(editable);
                break;
            default:
                b14 b14Var2 = no8Var.S;
                no8Var.a = editable;
                b14Var2.setText(editable);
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
