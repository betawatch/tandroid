// default package

import android.content.Context;
import android.text.Editable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class c51 extends bw3 {
    public final /* synthetic */ byte F;
    public final /* synthetic */ e51 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c51(e51 e51Var, Context context, String str, int i, stb stbVar, byte b) {
        super(context, str, false, false, i, stbVar);
        this.F = b;
        switch (b) {
            case 1:
                this.G = e51Var;
                super(context, str, true, false, i, stbVar);
                break;
            default:
                this.G = e51Var;
                break;
        }
    }

    @Override // bw3
    public final void a(boolean z) {
        wa waVar;
        wa waVar2;
        byte b = this.F;
        e51 e51Var = this.G;
        switch (b) {
            case 0:
                if (z && (waVar = e51Var.a) != null) {
                    waVar.C0(2);
                    break;
                }
                break;
            default:
                if (z && (waVar2 = e51Var.a) != null) {
                    waVar2.C0(3);
                    break;
                }
                break;
        }
    }

    @Override // bw3
    public final void b(Editable editable) {
        byte b = this.F;
        e51 e51Var = this.G;
        switch (b) {
            case 0:
                e51Var.n.c(e51Var.s.getText().toString(), e51Var.w.getText().toString());
                e51Var.g0(true);
                break;
            default:
                e51Var.n.c(e51Var.s.getText().toString(), e51Var.w.getText().toString());
                e51Var.g0(true);
                break;
        }
    }
}
