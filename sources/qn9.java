// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class qn9 implements x42 {
    public final /* synthetic */ b32 a;
    public final /* synthetic */ yn9 b;

    public qn9(yn9 yn9Var, b32 b32Var) {
        this.b = yn9Var;
        this.a = b32Var;
    }

    @Override // x42
    public final void A() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.startActivityForResult(intent, 21);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // x42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        boolean isEmpty = arrayList.isEmpty();
        yn9 yn9Var = this.b;
        if (!isEmpty) {
            yn9Var.Q.e2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            op9 op9Var = yn9Var.Q;
            k97 k97Var = (k97) arrayList3.get(0);
            op9Var.getClass();
            if (k97Var != null && k97Var.F0() != null) {
                TLRPC.Document F0 = k97Var.F0();
                TLRPC.Message message = k97Var.k;
                op9Var.f2(F0, message != null ? message.attachPath : null);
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
