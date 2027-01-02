// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ga8 implements ub8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ ja8 d;

    public /* synthetic */ ga8(ja8 ja8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = ja8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // ub8
    public final boolean g() {
        byte b = this.a;
        return true;
    }

    @Override // ub8
    public final void k() {
        byte b = this.a;
    }

    @Override // ub8
    public final void l(Editable editable) {
        byte b = this.a;
        ja8 ja8Var = this.d;
        switch (b) {
            case 0:
                zu3 zu3Var = ja8Var.S;
                ja8Var.a = editable;
                zu3Var.setText(editable);
                break;
            default:
                zu3 zu3Var2 = ja8Var.S;
                ja8Var.a = editable;
                zu3Var2.setText(editable);
                break;
        }
    }

    @Override // ub8
    public final void t() {
        byte b = this.a;
    }

    @Override // ub8
    public final void v(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        ja8 ja8Var = this.d;
        switch (b) {
            case 0:
                ja8Var.removeSelfFromStack();
                if (!z) {
                    ja8Var.g0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
            default:
                ja8Var.removeSelfFromStack();
                if (!z) {
                    ja8Var.g0(hashMap, arrayList, z2, i);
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
