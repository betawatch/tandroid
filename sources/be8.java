// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class be8 implements qf8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ ee8 d;

    public /* synthetic */ be8(ee8 ee8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = ee8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // qf8
    public final boolean d() {
        byte b = this.a;
        return true;
    }

    @Override // qf8
    public final void h() {
        byte b = this.a;
    }

    @Override // qf8
    public final void l(Editable editable) {
        byte b = this.a;
        ee8 ee8Var = this.d;
        switch (b) {
            case 0:
                pw3 pw3Var = ee8Var.P;
                ee8Var.a = editable;
                pw3Var.setText(editable);
                break;
            default:
                pw3 pw3Var2 = ee8Var.P;
                ee8Var.a = editable;
                pw3Var2.setText(editable);
                break;
        }
    }

    @Override // qf8
    public final void p() {
        byte b = this.a;
    }

    @Override // qf8
    public final void r(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        ee8 ee8Var = this.d;
        switch (b) {
            case 0:
                ee8Var.removeSelfFromStack();
                if (!z) {
                    ee8Var.a0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
            default:
                ee8Var.removeSelfFromStack();
                if (!z) {
                    ee8Var.a0(hashMap, arrayList, z2, i);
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
