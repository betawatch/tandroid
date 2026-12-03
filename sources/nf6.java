// default package

import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class nf6 {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public boolean g;
    public int h;
    public int i;
    public boolean j;
    public int k;

    public static nf6 a(String str) {
        nf6 nf6Var = null;
        if (str != null && str.length() != 0) {
            String[] split = str.split("\\|");
            if (split.length >= 4) {
                nf6Var = new nf6();
                nf6Var.a = split[0];
                nf6Var.b = split[1];
                nf6Var.c = split[2].toLowerCase();
                nf6Var.d = split[3];
                if (split.length >= 5) {
                    nf6Var.h = Utilities.z(split[4]).intValue();
                }
                nf6Var.e = split.length >= 6 ? split[5] : "";
                nf6Var.f = split.length >= 7 ? split[6] : nf6Var.c;
                if (split.length >= 8) {
                    nf6Var.g = Utilities.z(split[7]).intValue() == 1;
                }
                if (split.length >= 9) {
                    nf6Var.i = Utilities.z(split[8]).intValue();
                }
                if (split.length >= 10) {
                    nf6Var.k = Utilities.z(split[9]).intValue();
                } else {
                    nf6Var.k = ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                if (!TextUtils.isEmpty(nf6Var.e)) {
                    nf6Var.e = nf6Var.e.replace("-", "_");
                }
            }
        }
        return nf6Var;
    }

    public final String b() {
        if (this.d == null || i() || j()) {
            boolean j = j();
            String str = this.c;
            return j ? a10.i("unofficial_", str) : str;
        }
        return "local_" + this.c;
    }

    public final String c() {
        return this.c.replace("_", "-");
    }

    public final File d() {
        if (j()) {
            return new File(a.h(), a10.k(new StringBuilder("unofficial_base_"), this.c, ".xml"));
        }
        return null;
    }

    public final File e() {
        if (i()) {
            return new File(a.h(), a10.k(new StringBuilder("remote_"), this.c, ".xml"));
        }
        if (j()) {
            return new File(a.h(), a10.k(new StringBuilder("unofficial_"), this.c, ".xml"));
        }
        if (TextUtils.isEmpty(this.d)) {
            return null;
        }
        return new File(this.d);
    }

    public final String f() {
        String str = this.e;
        if (str == null) {
            str = "";
        }
        TextUtils.isEmpty(this.f);
        return this.a + "|" + this.b + "|" + this.c + "|" + this.d + "|" + this.h + "|" + str + "|" + this.f + "|" + (this.g ? 1 : 0) + "|" + this.i + "|" + this.k;
    }

    public final boolean g() {
        return (!j() || TextUtils.isEmpty(this.e) || this.e.equals(this.c)) ? false : true;
    }

    public final boolean h() {
        return (TextUtils.isEmpty(this.d) || i() || j()) ? false : true;
    }

    public final boolean i() {
        return "remote".equals(this.d);
    }

    public final boolean j() {
        return "unofficial".equals(this.d);
    }
}
