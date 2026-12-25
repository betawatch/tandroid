// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class on8 implements ep8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ rn8 d;

    public /* synthetic */ on8(rn8 rn8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = rn8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // ep8
    public final void I() {
        byte b = this.a;
    }

    @Override // ep8
    public final void L(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        rn8 rn8Var = this.d;
        switch (b) {
            case 0:
                rn8Var.removeSelfFromStack();
                if (!z) {
                    rn8Var.h0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
            default:
                rn8Var.removeSelfFromStack();
                if (!z) {
                    rn8Var.h0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
        }
    }

    @Override // ep8
    public final boolean f() {
        byte b = this.a;
        return true;
    }

    @Override // ep8
    public final void n() {
        byte b = this.a;
    }

    @Override // ep8
    public final void s(Editable editable) {
        byte b = this.a;
        rn8 rn8Var = this.d;
        switch (b) {
            case 0:
                e14 e14Var = rn8Var.S;
                rn8Var.a = editable;
                e14Var.setText(editable);
                break;
            default:
                e14 e14Var2 = rn8Var.S;
                rn8Var.a = editable;
                e14Var2.setText(editable);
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
