// default package

import android.content.Intent;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rz4 extends rz0 {
    public final TLRPC.TL_payments_checkedGiftCode O1;
    public final boolean P1;
    public qz4 Q1;
    public final String R1;

    public rz4(e eVar, TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode, String str) {
        super(eVar, true);
        this.P1 = tL_payments_checkedGiftCode.used_date == 0;
        this.O1 = tL_payments_checkedGiftCode;
        this.R1 = str;
        this.t0 = false;
        this.u0 = false;
        F();
        R0();
        qz4 qz4Var = this.Q1;
        hy0 hy0Var = this.c;
        qz4Var.getClass();
        qz4Var.d = tL_payments_checkedGiftCode.used_date == 0;
        qz4Var.e = eVar;
        qz4Var.f = tL_payments_checkedGiftCode;
        qz4Var.h = str;
        qz4Var.n = hy0Var;
    }

    public static boolean T0(Intent intent, p11 p11Var) {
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
            U0(LaunchActivity.Q(), lastPathSegment, p11Var);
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
        U0(LaunchActivity.Q(), lastPathSegment2, p11Var);
        return true;
    }

    public static void U0(e eVar, String str, p11 p11Var) {
        if (eVar == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        byte b = 1;
        if (p11Var != null) {
            p11Var.d();
            p11Var.b = new xn0(atomicBoolean, (byte) 1);
        }
        ov0 ov0Var = new ov0((Object) atomicBoolean, (Object) eVar, (Object) str, (Object) p11Var, (byte) 10);
        qn0 qn0Var = new qn0(atomicBoolean, p11Var, b);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(uic.t0);
        qh7 s1 = qh7.s1(uic.t0);
        TLRPC.TL_payments_checkGiftCode tL_payments_checkGiftCode = new TLRPC.TL_payments_checkGiftCode();
        tL_payments_checkGiftCode.slug = str;
        connectionsManager.sendRequest(tL_payments_checkGiftCode, new io0(s1, ov0Var, qn0Var));
    }

    @Override // rz0
    public final be9 B0(ce9 ce9Var) {
        qz4 qz4Var = new qz4(this, this.H0);
        this.Q1 = qz4Var;
        return qz4Var;
    }

    @Override // rz0
    public final CharSequence E0() {
        return this.P1 ? fg6.M0(2131753486, null) : fg6.M0(2131753159, null);
    }

    @Override // rz0
    public final void K0(kua kuaVar) {
        z31.a(this.c, new tz((byte) 8));
    }
}
