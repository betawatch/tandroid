// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class i71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b81 b;
    public final /* synthetic */ p c;
    public final /* synthetic */ q71 d;

    public /* synthetic */ i71(b81 b81Var, p pVar, q71 q71Var, byte b) {
        this.a = b;
        this.b = b81Var;
        this.c = pVar;
        this.d = q71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.b(new i71(this.b, this.c, this.d, (byte) 1));
                break;
            default:
                this.b.m0(this.c, this.d);
                break;
        }
    }
}
