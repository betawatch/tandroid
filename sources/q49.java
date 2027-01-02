// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class q49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w49 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ q49(w49 w49Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = w49Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        w49 w49Var = this.b;
        switch (b) {
            case 0:
                jq7.f(w49Var.b).d(new q49(w49Var, tLObject, (byte) 1));
                break;
            default:
                w49Var.b(tLObject);
                break;
        }
    }
}
