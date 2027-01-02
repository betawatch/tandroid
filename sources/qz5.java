// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class qz5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ hla c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qz5(hla hlaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = hlaVar;
        this.d = obj;
        this.b = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        hla hlaVar = this.c;
        switch (b) {
            case 0:
                g06 g06Var = (g06) hlaVar;
                if (g06Var.F1 == ((wz5) obj)) {
                    g06Var.F1 = null;
                }
                g06Var.k0(false);
                g06Var.y0(i);
                break;
            default:
                q08 q08Var = (q08) hlaVar;
                q08Var.U1 = null;
                if (((boolean[]) obj)[0]) {
                    q08Var.s0(false);
                }
                q08Var.L0(i);
                break;
        }
    }
}
