// default package

import android.content.Intent;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class j05 extends wz0 {
    public final TLRPC.TL_payments_checkedGiftCode O1;
    public final boolean P1;
    public i05 Q1;
    public final String R1;

    public j05(e eVar, TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode, String str) {
        super(eVar, true);
        this.P1 = tL_payments_checkedGiftCode.used_date == 0;
        this.O1 = tL_payments_checkedGiftCode;
        this.R1 = str;
        this.t0 = false;
        this.u0 = false;
        G();
        R0();
        i05 i05Var = this.Q1;
        my0 my0Var = this.c;
        i05Var.getClass();
        i05Var.d = tL_payments_checkedGiftCode.used_date == 0;
        i05Var.e = eVar;
        i05Var.f = tL_payments_checkedGiftCode;
        i05Var.h = str;
        i05Var.n = my0Var;
    }

    public static boolean T0(Intent intent, u11 u11Var) {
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
            U0(LaunchActivity.Q(), lastPathSegment, u11Var);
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
        U0(LaunchActivity.Q(), lastPathSegment2, u11Var);
        return true;
    }

    public static void U0(e eVar, String str, u11 u11Var) {
        if (eVar == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        byte b = 1;
        if (u11Var != null) {
            u11Var.d();
            u11Var.b = new do0(atomicBoolean, (byte) 1);
        }
        tv0 tv0Var = new tv0((Object) atomicBoolean, (Object) eVar, (Object) str, (Object) u11Var, (byte) 10);
        wn0 wn0Var = new wn0(atomicBoolean, u11Var, b);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(wkc.t0);
        ij7 s1 = ij7.s1(wkc.t0);
        TLRPC.TL_payments_checkGiftCode tL_payments_checkGiftCode = new TLRPC.TL_payments_checkGiftCode();
        tL_payments_checkGiftCode.slug = str;
        connectionsManager.sendRequest(tL_payments_checkGiftCode, new oo0(s1, tv0Var, wn0Var));
    }

    @Override // wz0
    public final zf9 B0(ag9 ag9Var) {
        i05 i05Var = new i05(this, this.H0);
        this.Q1 = i05Var;
        return i05Var;
    }

    @Override // wz0
    public final CharSequence E0() {
        return this.P1 ? fi6.M0(2131753487, null) : fi6.M0(2131753160, null);
    }

    @Override // wz0
    public final void K0(jwa jwaVar) {
        e41.a(this.c, new zz((byte) 8));
    }
}
