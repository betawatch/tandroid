// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jl6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ul6 b;
    public final /* synthetic */ bvb c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ jl6(ul6 ul6Var, bvb bvbVar, TLObject tLObject, byte b) {
        this.a = b;
        this.b = ul6Var;
        this.c = bvbVar;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        bvb bvbVar = this.c;
        ul6 ul6Var = this.b;
        switch (b) {
            case 0:
                ul6Var.m0(bvbVar, tLObject);
                break;
            default:
                ul6Var.getNotificationCenter().d(new jl6(ul6Var, bvbVar, tLObject, (byte) 0));
                break;
        }
    }
}
