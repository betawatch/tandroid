// default package

import android.content.Intent;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fx4 extends nz0 {
    public final gqd R1;
    public final boolean S1;
    public ex4 T1;
    public final String U1;

    public fx4(e eVar, gqd gqdVar, String str) {
        super(eVar, true);
        this.S1 = gqdVar.used_date == 0;
        this.R1 = gqdVar;
        this.U1 = str;
        this.w0 = false;
        this.x0 = false;
        D();
        S0();
        ex4 ex4Var = this.T1;
        ey0 ey0Var = this.c;
        ex4Var.getClass();
        ex4Var.d = gqdVar.used_date == 0;
        ex4Var.e = eVar;
        ex4Var.f = gqdVar;
        ex4Var.h = str;
        ex4Var.n = ey0Var;
    }

    public static boolean U0(Intent intent, o11 o11Var) {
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
            V0(LaunchActivity.R(), lastPathSegment, o11Var);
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
        V0(LaunchActivity.R(), lastPathSegment2, o11Var);
        return true;
    }

    public static void V0(e eVar, String str, o11 o11Var) {
        if (eVar == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        byte b = 1;
        if (o11Var != null) {
            o11Var.d();
            o11Var.b = new ko0(atomicBoolean, (byte) 1);
        }
        mv0 mv0Var = new mv0((Object) atomicBoolean, (Object) eVar, (Object) str, (Object) o11Var, (byte) 10);
        eo0 eo0Var = new eo0(atomicBoolean, o11Var, b);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(yhf.w0);
        rd7 w1 = rd7.w1(yhf.w0);
        che cheVar = new che();
        cheVar.slug = str;
        connectionsManager.sendRequest(cheVar, new to0(w1, mv0Var, eo0Var));
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        ex4 ex4Var = new ex4(this, this.K0);
        this.T1 = ex4Var;
        return ex4Var;
    }

    @Override // nz0
    public final CharSequence F0() {
        return this.S1 ? md6.M0(2131753455, null) : md6.M0(2131753128, null);
    }

    @Override // nz0
    public final void L0(gla glaVar) {
        w31.a(this.c, new j00((byte) 7));
    }
}
