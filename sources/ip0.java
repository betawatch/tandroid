// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ip0 extends na {
    public CharSequence c;
    public TLRPC.InputPeer d;
    public TLRPC.Chat e;
    public Object f;
    public boolean g;
    public long h;
    public int i;
    public int j;
    public List k;
    public byte l;
    public TLObject m;

    public static ip0 b(int i, TLRPC.Chat chat, boolean z) {
        ip0 ip0Var = new ip0(9, false);
        ip0Var.e = chat;
        ip0Var.d = null;
        ip0Var.g = z;
        ip0Var.i = i;
        return ip0Var;
    }

    public static ip0 c(CharSequence charSequence, boolean z) {
        ip0 ip0Var = new ip0(7, false);
        ip0Var.c = charSequence;
        ip0Var.g = z;
        return ip0Var;
    }

    public static ip0 d(TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption, int i, long j, boolean z, boolean z2) {
        ip0 ip0Var = new ip0(17, z);
        ip0Var.i = i;
        ip0Var.h = j;
        ip0Var.m = tL_starsGiveawayOption;
        ip0Var.g = z2;
        return ip0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ip0 e(int i, int i2, ArrayList arrayList, boolean z) {
        ip0 ip0Var = new ip0(11, i2 == i);
        ip0Var.l = i;
        ip0Var.g = z;
        ip0Var.f = arrayList;
        return ip0Var;
    }

    public static ip0 f(String str) {
        ip0 ip0Var = new ip0(6, false);
        ip0Var.c = str;
        return ip0Var;
    }

    public static boolean g(List list, List list2) {
        if (list != null) {
            if (list2 == null || list.size() != list2.size()) {
                return false;
            }
            for (int i = 0; i < list.size(); i++) {
                if (((Integer) list.get(i)).intValue() != ((Integer) list2.get(i)).intValue()) {
                    return false;
                }
            }
            return true;
        }
        if (list2 == null) {
            return true;
        }
        return false;
    }

    @Override // na
    public final boolean a(na naVar) {
        ip0 ip0Var;
        int i;
        int i2;
        if (this == naVar) {
            return true;
        }
        if (ip0.class == naVar.getClass() && (i = (ip0Var = (ip0) naVar).a) == (i2 = this.a)) {
            return i2 == 0 ? this.g == ip0Var.g : i == 17 ? this.i == ip0Var.i && this.h == ip0Var.h && this.m == ip0Var.m && this.g == ip0Var.g && this.b == ip0Var.b : i2 == 5 ? this.i == ip0Var.i && g(this.k, ip0Var.k) : i2 == 13 && this.i == ip0Var.i && TextUtils.equals(this.c, ip0Var.c);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ip0.class != obj.getClass()) {
            return false;
        }
        ip0 ip0Var = (ip0) obj;
        int i = this.a;
        if (i != ip0Var.a) {
            return false;
        }
        if (i != 0) {
            return i == 17 ? this.i == ip0Var.i && this.m == ip0Var.m : i == 5 ? g(this.k, ip0Var.k) : i == 13 ? TextUtils.equals(this.c, ip0Var.c) : this.e == ip0Var.e && this.f == ip0Var.f && this.d == ip0Var.d && this.m == ip0Var.m && this.g == ip0Var.g && this.i == ip0Var.i && this.j == ip0Var.j && this.h == ip0Var.h && this.l == ip0Var.l && TextUtils.equals(this.c, ip0Var.c);
        }
        return true;
    }
}
