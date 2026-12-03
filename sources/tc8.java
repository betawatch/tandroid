// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class tc8 implements ie8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ wc8 d;

    public /* synthetic */ tc8(wc8 wc8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = wc8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // ie8
    public final void b() {
        byte b = this.a;
    }

    @Override // ie8
    public final boolean d() {
        byte b = this.a;
        return true;
    }

    @Override // ie8
    public final void j(Editable editable) {
        byte b = this.a;
        wc8 wc8Var = this.d;
        switch (b) {
            case 0:
                ow3 ow3Var = wc8Var.P;
                wc8Var.a = editable;
                ow3Var.setText(editable);
                break;
            default:
                ow3 ow3Var2 = wc8Var.P;
                wc8Var.a = editable;
                ow3Var2.setText(editable);
                break;
        }
    }

    @Override // ie8
    public final void q() {
        byte b = this.a;
    }

    @Override // ie8
    public final void s(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        wc8 wc8Var = this.d;
        switch (b) {
            case 0:
                wc8Var.removeSelfFromStack();
                if (!z) {
                    wc8Var.a0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
            default:
                wc8Var.removeSelfFromStack();
                if (!z) {
                    wc8Var.a0(hashMap, arrayList, z2, i);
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
