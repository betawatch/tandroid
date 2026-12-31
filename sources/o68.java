// default package

import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class o68 implements RequestDelegate {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ byte[] b;
    public final /* synthetic */ uwd c;
    public final /* synthetic */ String d;
    public final /* synthetic */ x68 e;

    public o68(x68 x68Var, boolean z, byte[] bArr, uwd uwdVar, String str) {
        this.e = x68Var;
        this.a = z;
        this.b = bArr;
        this.c = uwdVar;
        this.d = str;
    }

    public final void a() {
        int i;
        fo5 fo5Var;
        fo5 fo5Var2;
        int i2;
        x68 x68Var = this.e;
        if (x68Var.c0 == null) {
            return;
        }
        if (!this.a) {
            i2 = ((e) x68Var).currentAccount;
            zhf h = zhf.h(i2);
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.i1;
            h.p0 = SystemClock.elapsedRealtime();
            h.n0 = bArr;
            h.o0 = bArr2;
        }
        pm.x1(this.e.c0[0]);
        x68 x68Var2 = this.e;
        x68Var2.j1 = true;
        long j = x68Var2.c;
        x68 x68Var3 = new x68(j == 0 ? 8 : 0, j, x68Var2.h, x68Var2.r, x68Var2.d, x68Var2.e, x68Var2.n, x68Var2.H, x68Var2.N);
        x68 x68Var4 = this.e;
        x68Var3.h1 = x68Var4.h1;
        i = ((e) x68Var4).currentAccount;
        ((e) x68Var3).currentAccount = i;
        x68 x68Var5 = this.e;
        x68Var3.i1 = x68Var5.i1;
        x68Var3.g1 = x68Var5.g1;
        x68Var3.f1 = x68Var5.f1;
        x68Var3.G1 = x68Var5.G1;
        fo5Var = ((e) x68Var5).parentLayout;
        if (fo5Var != null) {
            fo5Var2 = ((e) this.e).parentLayout;
            if (((ActionBarLayout) fo5Var2).i()) {
                this.e.l1 = x68Var3;
                return;
            }
        }
        this.e.presentFragment(x68Var3, true);
    }

    public final void b() {
        int i;
        fzd fzdVar = new fzd();
        x68 x68Var = this.e;
        led ledVar = x68Var.N;
        umc umcVar = ledVar.current_algo;
        if (umcVar instanceof vmc) {
            fzdVar.password = k8i.d(this.b, ledVar.srp_id, ledVar.srp_B, (vmc) umcVar);
        }
        med medVar = new med();
        fzdVar.new_settings = medVar;
        medVar.new_secure_settings = new fuc();
        fuc fucVar = fzdVar.new_settings.new_secure_settings;
        fucVar.secure_secret = new byte[0];
        fucVar.secure_algo = new ytc();
        med medVar2 = fzdVar.new_settings;
        medVar2.new_secure_settings.secure_secret_id = 0L;
        medVar2.flags |= 4;
        i = ((e) x68Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(this.c, new l68(this, (byte) 2));
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        int i;
        if (jxbVar == null) {
            Utilities.e.b(new jf7((Object) this, tLObject, (Object) this.d, this.a, (byte) 9));
        } else {
            if (!"SRP_ID_INVALID".equals(jxbVar.text)) {
                pm.h3(new pv6((Object) this, this.a, (Object) jxbVar, (byte) 10));
                return;
            }
            twd twdVar = new twd();
            i = ((e) this.e).currentAccount;
            ConnectionsManager.getInstance(i).sendRequest(twdVar, new x91(this, this.a, (byte) 7), 8);
        }
    }
}
