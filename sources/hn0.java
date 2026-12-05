// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hn0 extends ka {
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

    public static hn0 b(int i, TLRPC.Chat chat, boolean z) {
        hn0 hn0Var = new hn0(9, false);
        hn0Var.e = chat;
        hn0Var.d = null;
        hn0Var.g = z;
        hn0Var.i = i;
        return hn0Var;
    }

    public static hn0 c(CharSequence charSequence, boolean z) {
        hn0 hn0Var = new hn0(7, false);
        hn0Var.c = charSequence;
        hn0Var.g = z;
        return hn0Var;
    }

    public static hn0 d(TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption, int i, long j, boolean z, boolean z2) {
        hn0 hn0Var = new hn0(17, z);
        hn0Var.i = i;
        hn0Var.h = j;
        hn0Var.m = tL_starsGiveawayOption;
        hn0Var.g = z2;
        return hn0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static hn0 e(int i, int i2, ArrayList arrayList, boolean z) {
        hn0 hn0Var = new hn0(11, i2 == i);
        hn0Var.l = i;
        hn0Var.g = z;
        hn0Var.f = arrayList;
        return hn0Var;
    }

    public static hn0 f(String str) {
        hn0 hn0Var = new hn0(6, false);
        hn0Var.c = str;
        return hn0Var;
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

    @Override // ka
    public final boolean a(ka kaVar) {
        hn0 hn0Var;
        int i;
        int i2;
        if (this == kaVar) {
            return true;
        }
        if (hn0.class == kaVar.getClass() && (i = (hn0Var = (hn0) kaVar).a) == (i2 = this.a)) {
            return i2 == 0 ? this.g == hn0Var.g : i == 17 ? this.i == hn0Var.i && this.h == hn0Var.h && this.m == hn0Var.m && this.g == hn0Var.g && this.b == hn0Var.b : i2 == 5 ? this.i == hn0Var.i && g(this.k, hn0Var.k) : i2 == 13 && this.i == hn0Var.i && TextUtils.equals(this.c, hn0Var.c);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hn0.class != obj.getClass()) {
            return false;
        }
        hn0 hn0Var = (hn0) obj;
        int i = this.a;
        if (i != hn0Var.a) {
            return false;
        }
        if (i != 0) {
            return i == 17 ? this.i == hn0Var.i && this.m == hn0Var.m : i == 5 ? g(this.k, hn0Var.k) : i == 13 ? TextUtils.equals(this.c, hn0Var.c) : this.e == hn0Var.e && this.f == hn0Var.f && this.d == hn0Var.d && this.m == hn0Var.m && this.g == hn0Var.g && this.i == hn0Var.i && this.j == hn0Var.j && this.h == hn0Var.h && this.l == hn0Var.l && TextUtils.equals(this.c, hn0Var.c);
        }
        return true;
    }
}
