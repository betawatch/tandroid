// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class dc8 implements sd8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ gc8 d;

    public /* synthetic */ dc8(gc8 gc8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = gc8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // sd8
    public final void b() {
        byte b = this.a;
    }

    @Override // sd8
    public final boolean d() {
        byte b = this.a;
        return true;
    }

    @Override // sd8
    public final void h(Editable editable) {
        byte b = this.a;
        gc8 gc8Var = this.d;
        switch (b) {
            case 0:
                tv3 tv3Var = gc8Var.P;
                gc8Var.a = editable;
                tv3Var.setText(editable);
                break;
            default:
                tv3 tv3Var2 = gc8Var.P;
                gc8Var.a = editable;
                tv3Var2.setText(editable);
                break;
        }
    }

    @Override // sd8
    public final void o() {
        byte b = this.a;
    }

    @Override // sd8
    public final void s(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        gc8 gc8Var = this.d;
        switch (b) {
            case 0:
                gc8Var.removeSelfFromStack();
                if (!z) {
                    gc8Var.a0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
            default:
                gc8Var.removeSelfFromStack();
                if (!z) {
                    gc8Var.a0(hashMap, arrayList, z2, i);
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
