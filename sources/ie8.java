// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ie8 implements xf8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ le8 d;

    public /* synthetic */ ie8(le8 le8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = le8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // xf8
    public final boolean e() {
        byte b = this.a;
        return true;
    }

    @Override // xf8
    public final void g() {
        byte b = this.a;
    }

    @Override // xf8
    public final void k(Editable editable) {
        byte b = this.a;
        le8 le8Var = this.d;
        switch (b) {
            case 0:
                tw3 tw3Var = le8Var.P;
                le8Var.a = editable;
                tw3Var.setText(editable);
                break;
            default:
                tw3 tw3Var2 = le8Var.P;
                le8Var.a = editable;
                tw3Var2.setText(editable);
                break;
        }
    }

    @Override // xf8
    public final void o() {
        byte b = this.a;
    }

    @Override // xf8
    public final void q(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        le8 le8Var = this.d;
        switch (b) {
            case 0:
                le8Var.removeSelfFromStack();
                if (!z) {
                    le8Var.a0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
            default:
                le8Var.removeSelfFromStack();
                if (!z) {
                    le8Var.a0(hashMap, arrayList, z2, i);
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
