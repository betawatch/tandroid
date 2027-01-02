// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ol6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ul6 b;
    public final /* synthetic */ cvb c;
    public final /* synthetic */ bvb d;
    public final /* synthetic */ TLObject e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ ol6(ul6 ul6Var, cvb cvbVar, bvb bvbVar, TLObject tLObject, boolean z, byte b) {
        this.a = b;
        this.b = ul6Var;
        this.c = cvbVar;
        this.d = bvbVar;
        this.e = tLObject;
        this.f = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ul6 ul6Var = this.b;
                ul6Var.getNotificationCenter().d(new ol6(ul6Var, this.c, this.d, this.e, this.f, (byte) 1));
                break;
            default:
                this.b.n0(this.c, this.d, this.e, this.f);
                break;
        }
    }
}
