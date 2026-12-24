// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gz9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b0a b;
    public final /* synthetic */ nn0 c;

    public /* synthetic */ gz9(b0a b0aVar, nn0 nn0Var, byte b) {
        this.a = b;
        this.b = b0aVar;
        this.c = nn0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nn0 nn0Var = this.c;
        b0a b0aVar = this.b;
        switch (b) {
            case 0:
                View K1 = b0aVar.K1(nn0Var);
                if (K1 instanceof w3a) {
                    w3a w3aVar = (w3a) K1;
                    w3aVar.A();
                    w3aVar.getEditText().setSelection(0);
                    break;
                }
                break;
            case 1:
                b0aVar.h3(nn0Var);
                break;
            case 2:
                b0aVar.h3(nn0Var);
                break;
            case 3:
                b0aVar.i3(nn0Var);
                break;
            case 4:
                b0aVar.h3(nn0Var);
                break;
            default:
                b0aVar.h3(nn0Var);
                break;
        }
    }
}
