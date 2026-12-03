// default package

import android.content.Intent;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class bz4 extends lz0 {
    public final TLRPC.TL_payments_checkedGiftCode O1;
    public final boolean P1;
    public az4 Q1;
    public final String R1;

    public bz4(e eVar, TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode, String str) {
        super(eVar, true);
        this.P1 = tL_payments_checkedGiftCode.used_date == 0;
        this.O1 = tL_payments_checkedGiftCode;
        this.R1 = str;
        this.t0 = false;
        this.u0 = false;
        F();
        R0();
        az4 az4Var = this.Q1;
        by0 by0Var = this.c;
        az4Var.getClass();
        az4Var.d = tL_payments_checkedGiftCode.used_date == 0;
        az4Var.e = eVar;
        az4Var.f = tL_payments_checkedGiftCode;
        az4Var.h = str;
        az4Var.n = by0Var;
    }

    public static boolean T0(Intent intent, j11 j11Var) {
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
            U0(LaunchActivity.Q(), lastPathSegment, j11Var);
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
        U0(LaunchActivity.Q(), lastPathSegment2, j11Var);
        return true;
    }

    public static void U0(e eVar, String str, j11 j11Var) {
        if (eVar == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        byte b = 1;
        if (j11Var != null) {
            j11Var.d();
            j11Var.b = new rn0(atomicBoolean, (byte) 1);
        }
        iv0 iv0Var = new iv0((Object) atomicBoolean, (Object) eVar, (Object) str, (Object) j11Var, (byte) 10);
        kn0 kn0Var = new kn0(atomicBoolean, j11Var, b);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(xgc.t0);
        yg7 s1 = yg7.s1(xgc.t0);
        TLRPC.TL_payments_checkGiftCode tL_payments_checkGiftCode = new TLRPC.TL_payments_checkGiftCode();
        tL_payments_checkGiftCode.slug = str;
        connectionsManager.sendRequest(tL_payments_checkGiftCode, new co0(s1, iv0Var, kn0Var));
    }

    @Override // lz0
    public final kc9 B0(lc9 lc9Var) {
        az4 az4Var = new az4(this, this.H0);
        this.Q1 = az4Var;
        return az4Var;
    }

    @Override // lz0
    public final CharSequence E0() {
        return this.P1 ? of6.M0(2131753485, null) : of6.M0(2131753158, null);
    }

    @Override // lz0
    public final void K0(osa osaVar) {
        t31.a(this.c, new nz((byte) 8));
    }
}
