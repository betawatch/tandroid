// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kn8 implements zo8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ nn8 d;

    public /* synthetic */ kn8(nn8 nn8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = nn8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // zo8
    public final void Q() {
        byte b = this.a;
    }

    @Override // zo8
    public final void U(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        nn8 nn8Var = this.d;
        switch (b) {
            case 0:
                nn8Var.removeSelfFromStack();
                if (!z) {
                    nn8Var.i0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
            default:
                nn8Var.removeSelfFromStack();
                if (!z) {
                    nn8Var.i0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
        }
    }

    @Override // zo8
    public final boolean g() {
        byte b = this.a;
        return true;
    }

    @Override // zo8
    public final void u() {
        byte b = this.a;
    }

    @Override // zo8
    public final void x(Editable editable) {
        byte b = this.a;
        nn8 nn8Var = this.d;
        switch (b) {
            case 0:
                a14 a14Var = nn8Var.S;
                nn8Var.a = editable;
                a14Var.setText(editable);
                break;
            default:
                a14 a14Var2 = nn8Var.S;
                nn8Var.a = editable;
                a14Var2.setText(editable);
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
