// default package

import android.text.Editable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ef8 implements tg8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ hf8 d;

    public /* synthetic */ ef8(hf8 hf8Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.d = hf8Var;
        this.b = hashMap;
        this.c = arrayList;
    }

    @Override // tg8
    public final boolean e() {
        byte b = this.a;
        return true;
    }

    @Override // tg8
    public final void g() {
        byte b = this.a;
    }

    @Override // tg8
    public final void k(Editable editable) {
        byte b = this.a;
        hf8 hf8Var = this.d;
        switch (b) {
            case 0:
                vw3 vw3Var = hf8Var.P;
                hf8Var.a = editable;
                vw3Var.setText(editable);
                break;
            default:
                vw3 vw3Var2 = hf8Var.P;
                hf8Var.a = editable;
                vw3Var2.setText(editable);
                break;
        }
    }

    @Override // tg8
    public final void p() {
        byte b = this.a;
    }

    @Override // tg8
    public final void q(int i, boolean z, boolean z2) {
        byte b = this.a;
        ArrayList arrayList = this.c;
        HashMap hashMap = this.b;
        hf8 hf8Var = this.d;
        switch (b) {
            case 0:
                hf8Var.removeSelfFromStack();
                if (!z) {
                    hf8Var.b0(hashMap, arrayList, z2, i);
                    break;
                }
                break;
            default:
                hf8Var.removeSelfFromStack();
                if (!z) {
                    hf8Var.b0(hashMap, arrayList, z2, i);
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
