// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kw0 implements ve {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ kw0(long j, ege egeVar, int i, long j2, k88 k88Var) {
        this.b = j;
        this.e = egeVar;
        this.c = i;
        this.d = j2;
        this.f = k88Var;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj2;
                hw0 hw0Var = (hw0) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    lwc lwcVar = new lwc();
                    lwcVar.enabled = false;
                    int i2 = this.c;
                    lwcVar.bot = wp7.w1(i2).s1(this.b);
                    lwcVar.peer = wp7.w1(i2).n1(this.d);
                    ConnectionsManager.getInstance(i2).sendRequest(lwcVar, new jn(zArr, hw0Var, (byte) 7));
                    break;
                }
                break;
            default:
                final ege egeVar = (ege) obj2;
                final k88 k88Var = (k88) obj;
                final e T = LaunchActivity.T();
                if (T != null) {
                    final TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                    final long j = this.b;
                    final int i3 = this.c;
                    final long j2 = this.d;
                    bae baeVar = new bae() { // from class: kd5
                        @Override // bae
                        public final void e(w2c w2cVar) {
                            ege egeVar2 = egeVar;
                            int i4 = i3;
                            long j3 = j2;
                            e eVar = e.this;
                            k10 k10Var = new k10(egeVar2, i4, j3, eVar, k88Var, (byte) 4);
                            int currentAccount = eVar.getCurrentAccount();
                            boolean[] zArr2 = md5.a;
                            if (zArr2[currentAccount]) {
                                return;
                            }
                            zArr2[currentAccount] = true;
                            md5.b(eVar, j, w2cVar, twoStepVerificationActivity, null, k10Var);
                        }
                    };
                    twoStepVerificationActivity.c0 = (byte) 1;
                    twoStepVerificationActivity.e0 = baeVar;
                    twoStepVerificationActivity.F0(new ed5(T, twoStepVerificationActivity, (byte) 1));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ kw0(boolean[] zArr, int i, long j, long j2, hw0 hw0Var) {
        this.e = zArr;
        this.c = i;
        this.b = j;
        this.d = j2;
        this.f = hw0Var;
    }
}
