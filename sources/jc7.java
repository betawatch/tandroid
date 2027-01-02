// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class jc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ k8d c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ jc7(rd7 rd7Var, k8d k8dVar, boolean z, byte b) {
        this.a = b;
        this.b = rd7Var;
        this.c = k8dVar;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.d.b(new jc7(this.b, this.c, this.d, (byte) 1));
                break;
            default:
                this.b.d4(this.c, this.d);
                break;
        }
    }
}
