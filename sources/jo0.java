// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jo0 extends na {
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

    public static jo0 b(int i, TLRPC.Chat chat, boolean z) {
        jo0 jo0Var = new jo0(9, false);
        jo0Var.e = chat;
        jo0Var.d = null;
        jo0Var.g = z;
        jo0Var.i = i;
        return jo0Var;
    }

    public static jo0 c(CharSequence charSequence, boolean z) {
        jo0 jo0Var = new jo0(7, false);
        jo0Var.c = charSequence;
        jo0Var.g = z;
        return jo0Var;
    }

    public static jo0 d(TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption, int i, long j, boolean z, boolean z2) {
        jo0 jo0Var = new jo0(17, z);
        jo0Var.i = i;
        jo0Var.h = j;
        jo0Var.m = tL_starsGiveawayOption;
        jo0Var.g = z2;
        return jo0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static jo0 e(int i, int i2, ArrayList arrayList, boolean z) {
        jo0 jo0Var = new jo0(11, i2 == i);
        jo0Var.l = i;
        jo0Var.g = z;
        jo0Var.f = arrayList;
        return jo0Var;
    }

    public static jo0 f(String str) {
        jo0 jo0Var = new jo0(6, false);
        jo0Var.c = str;
        return jo0Var;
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
        jo0 jo0Var;
        int i;
        int i2;
        if (this == naVar) {
            return true;
        }
        if (jo0.class == naVar.getClass() && (i = (jo0Var = (jo0) naVar).a) == (i2 = this.a)) {
            return i2 == 0 ? this.g == jo0Var.g : i == 17 ? this.i == jo0Var.i && this.h == jo0Var.h && this.m == jo0Var.m && this.g == jo0Var.g && this.b == jo0Var.b : i2 == 5 ? this.i == jo0Var.i && g(this.k, jo0Var.k) : i2 == 13 && this.i == jo0Var.i && TextUtils.equals(this.c, jo0Var.c);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jo0.class != obj.getClass()) {
            return false;
        }
        jo0 jo0Var = (jo0) obj;
        int i = this.a;
        if (i != jo0Var.a) {
            return false;
        }
        if (i != 0) {
            return i == 17 ? this.i == jo0Var.i && this.m == jo0Var.m : i == 5 ? g(this.k, jo0Var.k) : i == 13 ? TextUtils.equals(this.c, jo0Var.c) : this.e == jo0Var.e && this.f == jo0Var.f && this.d == jo0Var.d && this.m == jo0Var.m && this.g == jo0Var.g && this.i == jo0Var.i && this.j == jo0Var.j && this.h == jo0Var.h && this.l == jo0Var.l && TextUtils.equals(this.c, jo0Var.c);
        }
        return true;
    }
}
