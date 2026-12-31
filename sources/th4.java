// default package

import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class th4 extends na {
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
    public oxb m;

    public static th4 b(int i, String str, boolean z) {
        th4 th4Var = new th4(4, false);
        th4Var.k = i;
        th4Var.d = str;
        th4Var.l = z;
        return th4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static th4 c(int i, String str, String str2, boolean z) {
        th4 th4Var = new th4(1, false);
        th4Var.g = z;
        th4Var.d = str;
        th4Var.i = str2;
        th4Var.j = i;
        return th4Var;
    }

    public static th4 d(String str) {
        th4 th4Var = new th4(TextUtils.isEmpty(str) ? 3 : 6, false);
        th4Var.d = str;
        return th4Var;
    }

    public final boolean equals(Object obj) {
        oxb oxbVar;
        oxb oxbVar2;
        if (this != obj) {
            if (obj == null || th4.class != obj.getClass()) {
                return false;
            }
            th4 th4Var = (th4) obj;
            int i = this.a;
            if (i != th4Var.a) {
                return false;
            }
            if (i == 11) {
                if (!TextUtils.equals(this.d, th4Var.d) || !TextUtils.equals(this.e, th4Var.e)) {
                    return false;
                }
            } else {
                if ((i == 0 || i == 1 || i == 3 || i == 4) && !TextUtils.equals(this.d, th4Var.d)) {
                    return false;
                }
                int i2 = this.a;
                if (i2 == 0) {
                    if (this.f != th4Var.f) {
                        return false;
                    }
                } else if (i2 == 1) {
                    if (this.h != th4Var.h || !TextUtils.equals(this.i, th4Var.i) || this.j != th4Var.j) {
                        return false;
                    }
                } else if (i2 == 7 && (oxbVar = this.m) != (oxbVar2 = th4Var.m)) {
                    if (!TextUtils.equals(oxbVar.url, oxbVar2.url)) {
                        return false;
                    }
                    oxb oxbVar3 = this.m;
                    boolean z = oxbVar3.revoked;
                    oxb oxbVar4 = th4Var.m;
                    if (z != oxbVar4.revoked || !TextUtils.equals(oxbVar3.title, oxbVar4.title) || this.m.peers.size() != th4Var.m.peers.size()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
