// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class k5b extends j81 {
    public final /* synthetic */ byte e;

    public /* synthetic */ k5b(byte b) {
        this.e = b;
    }

    @Override // j81
    public final void e(int i, Object obj, rjf rjfVar) {
        switch (this.e) {
            case 0:
                wi7.c0(i).a.b(new lw8(i, obj, rjfVar, (byte) 19));
                break;
            default:
                super.e(i, obj, rjfVar);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // j81
    public final void f(int i, Object obj, long j, i81 i81Var) {
        y9e y9eVar;
        byte b = 3;
        switch (this.e) {
            case 0:
                Integer num = (Integer) obj;
                byte b2 = 2;
                if (num.intValue() == 1) {
                    cae caeVar = new cae();
                    caeVar.hash = (int) j;
                    y9eVar = caeVar;
                } else if (num.intValue() == 2) {
                    bae baeVar = new bae();
                    baeVar.hash = (int) j;
                    y9eVar = baeVar;
                } else if (num.intValue() == 3) {
                    dae daeVar = new dae();
                    daeVar.hash = (int) j;
                    y9eVar = daeVar;
                } else {
                    y9e y9eVar2 = new y9e();
                    y9eVar2.hash = (int) j;
                    y9eVar = y9eVar2;
                }
                ConnectionsManager.getInstance(i).sendRequest(y9eVar, new cf7(i81Var, b2));
                break;
            default:
                mee meeVar = new mee();
                meeVar.emoticon = (String) obj;
                meeVar.hash = j;
                ConnectionsManager.getInstance(i).sendRequest(meeVar, new cf7(i81Var, b));
                break;
        }
    }

    @Override // j81
    public final void g(int i, Object obj, Object obj2) {
        switch (this.e) {
            case 0:
                wi7.c0(i).a.b(new lw8(i, obj2, obj, (byte) 20));
                break;
        }
    }
}
