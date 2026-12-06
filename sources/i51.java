// default package

import android.content.Context;
import android.text.Editable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class i51 extends hw3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ k51 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i51(k51 k51Var, Context context, String str, int i, nvb nvbVar, byte b) {
        super(context, str, false, false, i, nvbVar);
        this.F = b;
        switch (b) {
            case 1:
                this.G = k51Var;
                super(context, str, true, false, i, nvbVar);
                break;
            default:
                this.G = k51Var;
                break;
        }
    }

    @Override // hw3
    public final void a(boolean z) {
        ya yaVar;
        ya yaVar2;
        byte b = this.F;
        k51 k51Var = this.G;
        switch (b) {
            case 0:
                if (z && (yaVar = k51Var.a) != null) {
                    yaVar.C0(2);
                    break;
                }
                break;
            default:
                if (z && (yaVar2 = k51Var.a) != null) {
                    yaVar2.C0(3);
                    break;
                }
                break;
        }
    }

    @Override // hw3
    public final void b(Editable editable) {
        byte b = this.F;
        k51 k51Var = this.G;
        switch (b) {
            case 0:
                k51Var.n.c(k51Var.s.getText().toString(), k51Var.w.getText().toString());
                k51Var.g0(true);
                break;
            default:
                k51Var.n.c(k51Var.s.getText().toString(), k51Var.w.getText().toString());
                k51Var.g0(true);
                break;
        }
    }
}
