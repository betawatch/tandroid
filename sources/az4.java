// default package

import android.content.Intent;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class az4 extends sz0 {
    public final bqd R1;
    public final boolean S1;
    public zy4 T1;
    public final String U1;

    public az4(e eVar, bqd bqdVar, String str) {
        super(eVar, true);
        this.S1 = bqdVar.used_date == 0;
        this.R1 = bqdVar;
        this.U1 = str;
        this.w0 = false;
        this.x0 = false;
        D();
        S0();
        zy4 zy4Var = this.T1;
        jy0 jy0Var = this.c;
        zy4Var.getClass();
        zy4Var.d = bqdVar.used_date == 0;
        zy4Var.e = eVar;
        zy4Var.f = bqdVar;
        zy4Var.h = str;
        zy4Var.n = jy0Var;
    }

    public static boolean U0(Intent intent, t11 t11Var) {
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
            V0(LaunchActivity.R(), lastPathSegment, t11Var);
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
        V0(LaunchActivity.R(), lastPathSegment2, t11Var);
        return true;
    }

    public static void V0(e eVar, String str, t11 t11Var) {
        if (eVar == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        byte b = 1;
        if (t11Var != null) {
            t11Var.d();
            t11Var.b = new no0(atomicBoolean, (byte) 1);
        }
        qv0 qv0Var = new qv0((Object) atomicBoolean, (Object) eVar, (Object) str, (Object) t11Var, (byte) 10);
        ho0 ho0Var = new ho0(atomicBoolean, t11Var, b);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(zhf.w0);
        gg7 w1 = gg7.w1(zhf.w0);
        uge ugeVar = new uge();
        ugeVar.slug = str;
        connectionsManager.sendRequest(ugeVar, new wo0(w1, qv0Var, ho0Var));
    }

    @Override // sz0
    public final qb9 B0(rb9 rb9Var) {
        zy4 zy4Var = new zy4(this, this.K0);
        this.T1 = zy4Var;
        return zy4Var;
    }

    @Override // sz0
    public final CharSequence E0() {
        return this.S1 ? rf6.M0(2131753455, null) : rf6.M0(2131753128, null);
    }

    @Override // sz0
    public final void L0(cqa cqaVar) {
        c41.a(this.c, new k00((byte) 7));
    }
}
