// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class o92 implements x42 {
    public final /* synthetic */ b32 a;
    public final /* synthetic */ q92 b;

    public o92(q92 q92Var, b32 b32Var) {
        this.b = q92Var;
        this.a = b32Var;
    }

    @Override // x42
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.d.k1.startActivityForResult(intent, 21);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // x42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        kr9 kr9Var = this.b.K;
        if (!arrayList.isEmpty()) {
            kr9Var.e2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            bb7 bb7Var = (bb7) arrayList3.get(0);
            kr9Var.getClass();
            if (bb7Var != null && bb7Var.F0() != null) {
                TLRPC.Document F0 = bb7Var.F0();
                TLRPC.Message message = bb7Var.k;
                kr9Var.f2(F0, message != null ? message.attachPath : null);
            }
        }
        this.a.W(true);
    }

    @Override // x42
    public final void T() {
    }

    @Override // x42
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
    }
}
