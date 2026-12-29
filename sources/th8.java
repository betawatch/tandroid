// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class th8 implements ij8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ wh8 d;

    public /* synthetic */ th8(wh8 wh8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = wh8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // ij8
    public final boolean d() {
        byte b = this.a;
        return true;
    }

    @Override // ij8
    public final void g() {
        byte b = this.a;
    }

    @Override // ij8
    public final void h(Editable editable) {
        byte b = this.a;
        wh8 wh8Var = this.d;
        switch (b) {
            case 0:
                ay3 ay3Var = wh8Var.S;
                wh8Var.a = editable;
                ay3Var.setText(editable);
                break;
            default:
                ay3 ay3Var2 = wh8Var.S;
                wh8Var.a = editable;
                ay3Var2.setText(editable);
                break;
        }
    }

    @Override // ij8
    public final void j() {
        byte b = this.a;
    }

    @Override // ij8
    public final void n(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        wh8 wh8Var = this.d;
        switch (b) {
            case 0:
                wh8Var.removeSelfFromStack();
                if (!z) {
                    wh8Var.i0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
            default:
                wh8Var.removeSelfFromStack();
                if (!z) {
                    wh8Var.i0(hashMap, arrayList, z2, i);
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
