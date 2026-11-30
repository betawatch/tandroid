// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class r98 implements hb8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ u98 d;

    public /* synthetic */ r98(u98 u98Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = u98Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // hb8
    public final void C(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        u98 u98Var = this.d;
        switch (b) {
            case 0:
                u98Var.removeSelfFromStack();
                if (!z) {
                    u98Var.Y(hashMap, arrayList, z2, i);
                    break;
                }
                break;
            default:
                u98Var.removeSelfFromStack();
                if (!z) {
                    u98Var.Y(hashMap, arrayList, z2, i);
                    break;
                }
                break;
        }
    }

    @Override // hb8
    public final boolean f() {
        byte b = this.a;
        return true;
    }

    @Override // hb8
    public final void h() {
        byte b = this.a;
    }

    @Override // hb8
    public final void l(Editable editable) {
        byte b = this.a;
        u98 u98Var = this.d;
        switch (b) {
            case 0:
                su3 su3Var = u98Var.N;
                u98Var.a = editable;
                su3Var.setText(editable);
                break;
            default:
                su3 su3Var2 = u98Var.N;
                u98Var.a = editable;
                su3Var2.setText(editable);
                break;
        }
    }

    @Override // hb8
    public final void y() {
        byte b = this.a;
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
