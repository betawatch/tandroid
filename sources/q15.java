// default package

import android.content.Intent;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class q15 extends d01 {
    public final TLRPC.TL_payments_checkedGiftCode R1;
    public final boolean S1;
    public p15 T1;
    public final String U1;

    public q15(e eVar, TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode, String str) {
        super(eVar, true);
        this.S1 = tL_payments_checkedGiftCode.used_date == 0;
        this.R1 = tL_payments_checkedGiftCode;
        this.U1 = str;
        this.w0 = false;
        this.x0 = false;
        D();
        S0();
        p15 p15Var = this.T1;
        uy0 uy0Var = this.c;
        p15Var.getClass();
        p15Var.d = tL_payments_checkedGiftCode.used_date == 0;
        p15Var.e = eVar;
        p15Var.f = tL_payments_checkedGiftCode;
        p15Var.h = str;
        p15Var.n = uy0Var;
    }

    public static boolean U0(Intent intent, e21 e21Var) {
        String scheme;
        String path;
        Uri data = intent.getData();
        if (data == null || (scheme = data.getScheme()) == null) {
            return false;
        }
        if (!scheme.equals("http") && !scheme.equals("https")) {
            if (!scheme.equals("tg")) {
                return false;
            }
            String uri = data.toString();
            String lastPathSegment = data.getLastPathSegment();
            if ((!uri.startsWith("tg:giftcode") && !uri.startsWith("tg://giftcode")) || lastPathSegment == null) {
                return false;
            }
            V0(LaunchActivity.R(), lastPathSegment, e21Var);
            return true;
        }
        String lowerCase = data.getHost().toLowerCase();
        if ((!lowerCase.equals("telegram.me") && !lowerCase.equals("t.me") && !lowerCase.equals("telegram.dog")) || (path = data.getPath()) == null) {
            return false;
        }
        String lastPathSegment2 = data.getLastPathSegment();
        if (!path.startsWith("/giftcode") || lastPathSegment2 == null) {
            return false;
        }
        V0(LaunchActivity.R(), lastPathSegment2, e21Var);
        return true;
    }

    public static void V0(e eVar, String str, e21 e21Var) {
        if (eVar == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        byte b = 1;
        if (e21Var != null) {
            e21Var.d();
            e21Var.b = new to0(atomicBoolean, (byte) 1);
        }
        bw0 bw0Var = new bw0((Object) atomicBoolean, (Object) eVar, (Object) str, (Object) e21Var, (byte) 10);
        no0 no0Var = new no0(atomicBoolean, e21Var, b);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(t9f.w0);
        mk7 w1 = mk7.w1(t9f.w0);
        t7e t7eVar = new t7e();
        t7eVar.slug = str;
        connectionsManager.sendRequest(t7eVar, new dp0(w1, bw0Var, no0Var));
    }

    @Override // d01
    public final bh9 C0(ch9 ch9Var) {
        p15 p15Var = new p15(this, this.K0);
        this.T1 = p15Var;
        return p15Var;
    }

    @Override // d01
    public final CharSequence F0() {
        return this.S1 ? fj6.M0(2131753455, null) : fj6.M0(2131753128, null);
    }

    @Override // d01
    public final void L0(uwa uwaVar) {
        o41.a(this.c, new o00((byte) 7));
    }
}
