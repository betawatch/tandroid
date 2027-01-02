// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class k0b extends d81 {
    public final /* synthetic */ byte e;

    public /* synthetic */ k0b(byte b) {
        this.e = b;
    }

    @Override // d81
    public final void e(int i, Object obj, qjf qjfVar) {
        switch (this.e) {
            case 0:
                hg7.c0(i).a.b(new ft8(i, obj, qjfVar, (byte) 19));
                break;
            default:
                super.e(i, obj, qjfVar);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d81
    public final void f(int i, Object obj, long j, c81 c81Var) {
        dae daeVar;
        byte b = 3;
        switch (this.e) {
            case 0:
                Integer num = (Integer) obj;
                byte b2 = 2;
                if (num.intValue() == 1) {
                    hae haeVar = new hae();
                    haeVar.hash = (int) j;
                    daeVar = haeVar;
                } else if (num.intValue() == 2) {
                    gae gaeVar = new gae();
                    gaeVar.hash = (int) j;
                    daeVar = gaeVar;
                } else if (num.intValue() == 3) {
                    iae iaeVar = new iae();
                    iaeVar.hash = (int) j;
                    daeVar = iaeVar;
                } else {
                    dae daeVar2 = new dae();
                    daeVar2.hash = (int) j;
                    daeVar = daeVar2;
                }
                ConnectionsManager.getInstance(i).sendRequest(daeVar, new nc7(c81Var, b2));
                break;
            default:
                see seeVar = new see();
                seeVar.emoticon = (String) obj;
                seeVar.hash = j;
                ConnectionsManager.getInstance(i).sendRequest(seeVar, new nc7(c81Var, b));
                break;
        }
    }

    @Override // d81
    public final void g(int i, Object obj, Object obj2) {
        switch (this.e) {
            case 0:
                hg7.c0(i).a.b(new ft8(i, obj2, obj, (byte) 20));
                break;
        }
    }
}
