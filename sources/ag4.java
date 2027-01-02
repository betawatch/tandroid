// default package

import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ag4 extends na {
    public View.OnClickListener c;
    public String d;
    public String e;
    public boolean f;
    public boolean g;
    public long h;
    public String i;
    public short j;
    public int k;
    public boolean l;
    public hvb m;

    public static ag4 b(int i, String str, boolean z) {
        ag4 ag4Var = new ag4(4, false);
        ag4Var.k = i;
        ag4Var.d = str;
        ag4Var.l = z;
        return ag4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ag4 c(int i, String str, String str2, boolean z) {
        ag4 ag4Var = new ag4(1, false);
        ag4Var.g = z;
        ag4Var.d = str;
        ag4Var.i = str2;
        ag4Var.j = i;
        return ag4Var;
    }

    public static ag4 d(String str) {
        ag4 ag4Var = new ag4(TextUtils.isEmpty(str) ? 3 : 6, false);
        ag4Var.d = str;
        return ag4Var;
    }

    public final boolean equals(Object obj) {
        hvb hvbVar;
        hvb hvbVar2;
        if (this != obj) {
            if (obj == null || ag4.class != obj.getClass()) {
                return false;
            }
            ag4 ag4Var = (ag4) obj;
            int i = this.a;
            if (i != ag4Var.a) {
                return false;
            }
            if (i == 11) {
                if (!TextUtils.equals(this.d, ag4Var.d) || !TextUtils.equals(this.e, ag4Var.e)) {
                    return false;
                }
            } else {
                if ((i == 0 || i == 1 || i == 3 || i == 4) && !TextUtils.equals(this.d, ag4Var.d)) {
                    return false;
                }
                int i2 = this.a;
                if (i2 == 0) {
                    if (this.f != ag4Var.f) {
                        return false;
                    }
                } else if (i2 == 1) {
                    if (this.h != ag4Var.h || !TextUtils.equals(this.i, ag4Var.i) || this.j != ag4Var.j) {
                        return false;
                    }
                } else if (i2 == 7 && (hvbVar = this.m) != (hvbVar2 = ag4Var.m)) {
                    if (!TextUtils.equals(hvbVar.url, hvbVar2.url)) {
                        return false;
                    }
                    hvb hvbVar3 = this.m;
                    boolean z = hvbVar3.revoked;
                    hvb hvbVar4 = ag4Var.m;
                    if (z != hvbVar4.revoked || !TextUtils.equals(hvbVar3.title, hvbVar4.title) || this.m.peers.size() != ag4Var.m.peers.size()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
