// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class hd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qf b;

    public /* synthetic */ hd4(qf qfVar, byte b) {
        this.a = b;
        this.b = qfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qf qfVar = this.b;
        switch (b) {
            case 0:
                ((pd4) qfVar.c).a(qfVar.b, -4, (ArrayList) qfVar.d);
                break;
            case 1:
                ((pd4) qfVar.c).a(qfVar.b, -3, (ArrayList) qfVar.d);
                break;
            default:
                ((pd4) qfVar.c).a(qfVar.b, -4, (ArrayList) qfVar.d);
                break;
        }
    }
}
