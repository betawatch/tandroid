// default package

import android.content.Intent;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class lx4 extends oy0 {
    public final TLRPC.TL_payments_checkedGiftCode S1;
    public final boolean T1;
    public kx4 U1;
    public final String V1;

    public lx4(e eVar, TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode, String str) {
        super(eVar, true);
        this.T1 = tL_payments_checkedGiftCode.used_date == 0;
        this.S1 = tL_payments_checkedGiftCode;
        this.V1 = str;
        this.v0 = false;
        this.w0 = false;
        J();
        X0();
        kx4 kx4Var = this.U1;
        ex0 ex0Var = this.c;
        kx4Var.getClass();
        kx4Var.d = tL_payments_checkedGiftCode.used_date == 0;
        kx4Var.e = eVar;
        kx4Var.f = tL_payments_checkedGiftCode;
        kx4Var.h = str;
        kx4Var.n = ex0Var;
    }

    public static boolean Z0(Intent intent, m01 m01Var) {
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
            a1(LaunchActivity.Q(), lastPathSegment, m01Var);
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
        a1(LaunchActivity.Q(), lastPathSegment2, m01Var);
        return true;
    }

    public static void a1(e eVar, String str, m01 m01Var) {
        if (eVar == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        byte b = 1;
        if (m01Var != null) {
            m01Var.d();
            m01Var.b = new um0(atomicBoolean, (byte) 1);
        }
        ku0 ku0Var = new ku0((Object) atomicBoolean, (Object) eVar, (Object) str, (Object) m01Var, (byte) 10);
        nm0 nm0Var = new nm0(atomicBoolean, m01Var, b);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(wec.t0);
        ef7 s1 = ef7.s1(wec.t0);
        TLRPC.TL_payments_checkGiftCode tL_payments_checkGiftCode = new TLRPC.TL_payments_checkGiftCode();
        tL_payments_checkGiftCode.slug = str;
        connectionsManager.sendRequest(tL_payments_checkGiftCode, new fn0(s1, ku0Var, nm0Var));
    }

    @Override // oy0
    public final qa9 H0(ra9 ra9Var) {
        kx4 kx4Var = new kx4(this, this.J0);
        this.U1 = kx4Var;
        return kx4Var;
    }

    @Override // oy0
    public final CharSequence K0() {
        return this.T1 ? xd6.M0(2131753485, null) : xd6.M0(2131753158, null);
    }

    @Override // oy0
    public final void Q0(rqa rqaVar) {
        w21.a(this.c, new oy((byte) 7));
    }
}
