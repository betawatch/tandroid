// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class oo8 implements eq8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ ro8 d;

    public /* synthetic */ oo8(ro8 ro8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = ro8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // eq8
    public final void I() {
        byte b = this.a;
    }

    @Override // eq8
    public final void L(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        ro8 ro8Var = this.d;
        switch (b) {
            case 0:
                ro8Var.removeSelfFromStack();
                if (!z) {
                    ro8Var.h0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
            default:
                ro8Var.removeSelfFromStack();
                if (!z) {
                    ro8Var.h0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
        }
    }

    @Override // eq8
    public final boolean f() {
        byte b = this.a;
        return true;
    }

    @Override // eq8
    public final void n() {
        byte b = this.a;
    }

    @Override // eq8
    public final void s(Editable editable) {
        byte b = this.a;
        ro8 ro8Var = this.d;
        switch (b) {
            case 0:
                g14 g14Var = ro8Var.S;
                ro8Var.a = editable;
                g14Var.setText(editable);
                break;
            default:
                g14 g14Var2 = ro8Var.S;
                ro8Var.a = editable;
                g14Var2.setText(editable);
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
