// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class kg8 implements yh8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ ng8 d;

    public /* synthetic */ kg8(ng8 ng8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = ng8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // yh8
    public final boolean e() {
        byte b = this.a;
        return true;
    }

    @Override // yh8
    public final void h() {
        byte b = this.a;
    }

    @Override // yh8
    public final void i(Editable editable) {
        byte b = this.a;
        ng8 ng8Var = this.d;
        switch (b) {
            case 0:
                mx3 mx3Var = ng8Var.P;
                ng8Var.a = editable;
                mx3Var.setText(editable);
                break;
            default:
                mx3 mx3Var2 = ng8Var.P;
                ng8Var.a = editable;
                mx3Var2.setText(editable);
                break;
        }
    }

    @Override // yh8
    public final void j() {
        byte b = this.a;
    }

    @Override // yh8
    public final void l(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        ng8 ng8Var = this.d;
        switch (b) {
            case 0:
                ng8Var.removeSelfFromStack();
                if (!z) {
                    ng8Var.b0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
            default:
                ng8Var.removeSelfFromStack();
                if (!z) {
                    ng8Var.b0(hashMap, arrayList, z2, i);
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
