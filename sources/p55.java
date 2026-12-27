// default package

import android.content.Intent;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p55 extends e11 {
    public final TLRPC.TL_payments_checkedGiftCode R1;
    public final boolean S1;
    public o55 T1;
    public final String U1;

    public p55(e eVar, TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode, String str) {
        super(eVar, true);
        this.S1 = tL_payments_checkedGiftCode.used_date == 0;
        this.R1 = tL_payments_checkedGiftCode;
        this.U1 = str;
        this.w0 = false;
        this.x0 = false;
        D();
        S0();
        o55 o55Var = this.T1;
        uz0 uz0Var = this.c;
        o55Var.getClass();
        o55Var.d = tL_payments_checkedGiftCode.used_date == 0;
        o55Var.e = eVar;
        o55Var.f = tL_payments_checkedGiftCode;
        o55Var.h = str;
        o55Var.n = uz0Var;
    }

    public static boolean U0(Intent intent, e31 e31Var) {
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
            V0(LaunchActivity.R(), lastPathSegment, e31Var);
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
        V0(LaunchActivity.R(), lastPathSegment2, e31Var);
        return true;
    }

    public static void V0(e eVar, String str, e31 e31Var) {
        if (eVar == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        byte b = 1;
        if (e31Var != null) {
            e31Var.d();
            e31Var.b = new pp0(atomicBoolean, (byte) 1);
        }
        bx0 bx0Var = new bx0((Object) atomicBoolean, (Object) eVar, (Object) str, (Object) e31Var, (byte) 10);
        jp0 jp0Var = new jp0(atomicBoolean, e31Var, b);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(aee.w0);
        wp7 w1 = wp7.w1(aee.w0);
        obd obdVar = new obd();
        obdVar.slug = str;
        connectionsManager.sendRequest(obdVar, new aq0(w1, bx0Var, jp0Var));
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        o55 o55Var = new o55(this, this.K0);
        this.T1 = o55Var;
        return o55Var;
    }

    @Override // e11
    public final CharSequence F0() {
        return this.S1 ? oo6.M0(2131753455, null) : oo6.M0(2131753128, null);
    }

    @Override // e11
    public final void L0(c5b c5bVar) {
        p51.a(this.c, new d10((byte) 7));
    }
}
