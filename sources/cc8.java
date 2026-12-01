// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class cc8 implements rd8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ fc8 d;

    public /* synthetic */ cc8(fc8 fc8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = fc8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // rd8
    public final void b() {
        byte b = this.a;
    }

    @Override // rd8
    public final boolean d() {
        byte b = this.a;
        return true;
    }

    @Override // rd8
    public final void h(Editable editable) {
        byte b = this.a;
        fc8 fc8Var = this.d;
        switch (b) {
            case 0:
                uv3 uv3Var = fc8Var.P;
                fc8Var.a = editable;
                uv3Var.setText(editable);
                break;
            default:
                uv3 uv3Var2 = fc8Var.P;
                fc8Var.a = editable;
                uv3Var2.setText(editable);
                break;
        }
    }

    @Override // rd8
    public final void o() {
        byte b = this.a;
    }

    @Override // rd8
    public final void s(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        fc8 fc8Var = this.d;
        switch (b) {
            case 0:
                fc8Var.removeSelfFromStack();
                if (!z) {
                    fc8Var.Z(hashMap, arrayList, z2, i);
                    break;
                }
                break;
            default:
                fc8Var.removeSelfFromStack();
                if (!z) {
                    fc8Var.Z(hashMap, arrayList, z2, i);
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
