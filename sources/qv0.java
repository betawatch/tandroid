// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qv0 implements wd {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qv0(long j, yvc yvcVar, int i, long j2, x78 x78Var) {
        this.b = j;
        this.e = yvcVar;
        this.c = i;
        this.d = j2;
        this.f = x78Var;
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj2;
                nv0 nv0Var = (nv0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    TL_bots.setCustomVerification setcustomverification = new TL_bots.setCustomVerification();
                    setcustomverification.enabled = false;
                    setcustomverification.flags |= 1;
                    int i2 = this.c;
                    setcustomverification.bot = ep7.s1(i2).o1(this.b);
                    setcustomverification.peer = ep7.s1(i2).j1(this.d);
                    ConnectionsManager.getInstance(i2).sendRequest(setcustomverification, new lm(zArr, nv0Var, (byte) 7));
                    break;
                }
                break;
            default:
                final yvc yvcVar = (yvc) obj2;
                final x78 x78Var = (x78) obj;
                final e S = LaunchActivity.S();
                if (S != null) {
                    final TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    final long j = this.b;
                    final int i3 = this.c;
                    final long j2 = this.d;
                    cqc cqcVar = new cqc() { // from class: hc5
                        @Override // cqc
                        public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
                            yvc yvcVar2 = yvcVar;
                            int i4 = i3;
                            long j3 = j2;
                            e eVar = e.this;
                            m00 m00Var = new m00(yvcVar2, i4, j3, eVar, x78Var, (byte) 4);
                            int currentAccount = eVar.getCurrentAccount();
                            boolean[] zArr2 = lc5.a;
                            if (zArr2[currentAccount]) {
                                return;
                            }
                            zArr2[currentAccount] = true;
                            lc5.b(eVar, j, tL_inputCheckPasswordSRP, twoStepVerificationActivity, null, m00Var);
                        }
                    };
                    twoStepVerificationActivity.c0 = (byte) 1;
                    twoStepVerificationActivity.e0 = cqcVar;
                    twoStepVerificationActivity.F0(new bc5(S, twoStepVerificationActivity, (byte) 1));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qv0(boolean[] zArr, int i, long j, long j2, nv0 nv0Var) {
        this.e = zArr;
        this.c = i;
        this.b = j;
        this.d = j2;
        this.f = nv0Var;
    }
}
