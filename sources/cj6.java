// default package

import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cj6 {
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

    public static cj6 a(String str) {
        cj6 cj6Var = null;
        if (str != null && str.length() != 0) {
            String[] split = str.split("\\|");
            if (split.length >= 4) {
                cj6Var = new cj6();
                cj6Var.a = split[0];
                cj6Var.b = split[1];
                cj6Var.c = split[2].toLowerCase();
                cj6Var.d = split[3];
                if (split.length >= 5) {
                    cj6Var.h = Utilities.A(split[4]).intValue();
                }
                cj6Var.e = split.length >= 6 ? split[5] : "";
                cj6Var.f = split.length >= 7 ? split[6] : cj6Var.c;
                if (split.length >= 8) {
                    cj6Var.g = Utilities.A(split[7]).intValue() == 1;
                }
                if (split.length >= 9) {
                    cj6Var.i = Utilities.A(split[8]).intValue();
                }
                if (split.length >= 10) {
                    cj6Var.k = Utilities.A(split[9]).intValue();
                } else {
                    cj6Var.k = ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                if (!TextUtils.isEmpty(cj6Var.e)) {
                    cj6Var.e = cj6Var.e.replace("-", "_");
                }
            }
        }
        return cj6Var;
    }

    public final String b() {
        if (this.d == null || i() || j()) {
            boolean j = j();
            String str = this.c;
            return j ? h50.i("unofficial_", str) : str;
        }
        return "local_" + this.c;
    }

    public final String c() {
        return this.c.replace("_", "-");
    }

    public final File d() {
        if (j()) {
            return new File(a.h(), h50.k(new StringBuilder("unofficial_base_"), this.c, ".xml"));
        }
        return null;
    }

    public final File e() {
        if (i()) {
            return new File(a.h(), h50.k(new StringBuilder("remote_"), this.c, ".xml"));
        }
        if (j()) {
            return new File(a.h(), h50.k(new StringBuilder("unofficial_"), this.c, ".xml"));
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
