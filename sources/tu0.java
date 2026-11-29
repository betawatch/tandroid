// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tu0 implements fe {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tu0(long j, qua quaVar, int i, long j2, s26 s26Var) {
        this.b = j;
        this.e = quaVar;
        this.c = i;
        this.d = j2;
        this.f = s26Var;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj2;
                qu0 qu0Var = (qu0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    TL_bots.setCustomVerification setcustomverification = new TL_bots.setCustomVerification();
                    setcustomverification.enabled = false;
                    setcustomverification.flags |= 1;
                    int i2 = this.c;
                    setcustomverification.bot = ye7.t1(i2).p1(this.b);
                    setcustomverification.peer = ye7.t1(i2).k1(this.d);
                    ConnectionsManager.getInstance(i2).sendRequest(setcustomverification, new qm(zArr, qu0Var, (byte) 7));
                    break;
                }
                break;
            default:
                final qua quaVar = (qua) obj2;
                final s26 s26Var = (s26) obj;
                final e S = LaunchActivity.S();
                if (S != null) {
                    final TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    final long j = this.b;
                    final int i3 = this.c;
                    final long j2 = this.d;
                    cac cacVar = new cac() { // from class: n35
                        @Override // cac
                        public final void i(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
                            qua quaVar2 = quaVar;
                            int i4 = i3;
                            long j3 = j2;
                            e eVar = e.this;
                            vz vzVar = new vz(quaVar2, i4, j3, eVar, s26Var, (byte) 4);
                            int currentAccount = eVar.getCurrentAccount();
                            boolean[] zArr2 = r35.a;
                            if (zArr2[currentAccount]) {
                                return;
                            }
                            zArr2[currentAccount] = true;
                            r35.b(eVar, j, tL_inputCheckPasswordSRP, twoStepVerificationActivity, null, vzVar);
                        }
                    };
                    twoStepVerificationActivity.a0 = (byte) 1;
                    twoStepVerificationActivity.c0 = cacVar;
                    twoStepVerificationActivity.x0(new h35(S, twoStepVerificationActivity, (byte) 1));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ tu0(boolean[] zArr, int i, long j, long j2, qu0 qu0Var) {
        this.e = zArr;
        this.c = i;
        this.b = j;
        this.d = j2;
        this.f = qu0Var;
    }
}
