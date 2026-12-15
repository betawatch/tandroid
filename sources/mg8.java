// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class mg8 implements ai8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ pg8 d;

    public /* synthetic */ mg8(pg8 pg8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = pg8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // ai8
    public final boolean e() {
        byte b = this.a;
        return true;
    }

    @Override // ai8
    public final void h() {
        byte b = this.a;
    }

    @Override // ai8
    public final void i(Editable editable) {
        byte b = this.a;
        pg8 pg8Var = this.d;
        switch (b) {
            case 0:
                mx3 mx3Var = pg8Var.P;
                pg8Var.a = editable;
                mx3Var.setText(editable);
                break;
            default:
                mx3 mx3Var2 = pg8Var.P;
                pg8Var.a = editable;
                mx3Var2.setText(editable);
                break;
        }
    }

    @Override // ai8
    public final void j() {
        byte b = this.a;
    }

    @Override // ai8
    public final void l(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        pg8 pg8Var = this.d;
        switch (b) {
            case 0:
                pg8Var.removeSelfFromStack();
                if (!z) {
                    pg8Var.b0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
            default:
                pg8Var.removeSelfFromStack();
                if (!z) {
                    pg8Var.b0(hashMap, arrayList, z2, i);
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
