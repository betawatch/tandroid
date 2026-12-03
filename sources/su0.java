// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class su0 implements nd {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ su0(long j, nxa nxaVar, int i, long j2, t46 t46Var) {
        this.b = j;
        this.e = nxaVar;
        this.c = i;
        this.d = j2;
        this.f = t46Var;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj2;
                pu0 pu0Var = (pu0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    TL_bots.setCustomVerification setcustomverification = new TL_bots.setCustomVerification();
                    setcustomverification.enabled = false;
                    setcustomverification.flags |= 1;
                    int i2 = this.c;
                    setcustomverification.bot = ah7.s1(i2).o1(this.b);
                    setcustomverification.peer = ah7.s1(i2).j1(this.d);
                    ConnectionsManager.getInstance(i2).sendRequest(setcustomverification, new yl(zArr, pu0Var, (byte) 7));
                    break;
                }
                break;
            default:
                final nxa nxaVar = (nxa) obj2;
                final t46 t46Var = (t46) obj;
                final e S = LaunchActivity.S();
                if (S != null) {
                    final TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    final long j = this.b;
                    final int i3 = this.c;
                    final long j2 = this.d;
                    bdc bdcVar = new bdc() { // from class: g55
                        @Override // bdc
                        public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
                            nxa nxaVar2 = nxaVar;
                            int i4 = i3;
                            long j3 = j2;
                            e eVar = e.this;
                            vz vzVar = new vz(nxaVar2, i4, j3, eVar, t46Var, (byte) 4);
                            int currentAccount = eVar.getCurrentAccount();
                            boolean[] zArr2 = k55.a;
                            if (zArr2[currentAccount]) {
                                return;
                            }
                            zArr2[currentAccount] = true;
                            k55.b(eVar, j, tL_inputCheckPasswordSRP, twoStepVerificationActivity, null, vzVar);
                        }
                    };
                    twoStepVerificationActivity.a0 = (byte) 1;
                    twoStepVerificationActivity.c0 = bdcVar;
                    twoStepVerificationActivity.x0(new a55(S, twoStepVerificationActivity, (byte) 1));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ su0(boolean[] zArr, int i, long j, long j2, pu0 pu0Var) {
        this.e = zArr;
        this.c = i;
        this.b = j;
        this.d = j2;
        this.f = pu0Var;
    }
}
