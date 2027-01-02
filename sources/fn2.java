// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fn2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kn2 b;

    public /* synthetic */ fn2(kn2 kn2Var, byte b) {
        this.a = b;
        this.b = kn2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kn2 kn2Var = this.b;
        switch (b) {
            case 0:
                kn2Var.h0();
                break;
            default:
                jq7 notificationCenter = kn2Var.getNotificationCenter();
                int i = rd7.A5;
                notificationCenter.k(2, Integer.valueOf(TLObject.FLAG_13));
                break;
        }
    }
}
