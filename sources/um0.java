// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class um0 extends ja {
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

    public static um0 b(int i, TLRPC.Chat chat, boolean z) {
        um0 um0Var = new um0(9, false);
        um0Var.e = chat;
        um0Var.d = null;
        um0Var.g = z;
        um0Var.i = i;
        return um0Var;
    }

    public static um0 c(CharSequence charSequence, boolean z) {
        um0 um0Var = new um0(7, false);
        um0Var.c = charSequence;
        um0Var.g = z;
        return um0Var;
    }

    public static um0 d(TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption, int i, long j, boolean z, boolean z2) {
        um0 um0Var = new um0(17, z);
        um0Var.i = i;
        um0Var.h = j;
        um0Var.m = tL_starsGiveawayOption;
        um0Var.g = z2;
        return um0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static um0 e(int i, int i2, ArrayList arrayList, boolean z) {
        um0 um0Var = new um0(11, i2 == i);
        um0Var.l = i;
        um0Var.g = z;
        um0Var.f = arrayList;
        return um0Var;
    }

    public static um0 f(String str) {
        um0 um0Var = new um0(6, false);
        um0Var.c = str;
        return um0Var;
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

    @Override // ja
    public final boolean a(ja jaVar) {
        um0 um0Var;
        int i;
        int i2;
        if (this == jaVar) {
            return true;
        }
        if (um0.class == jaVar.getClass() && (i = (um0Var = (um0) jaVar).a) == (i2 = this.a)) {
            return i2 == 0 ? this.g == um0Var.g : i == 17 ? this.i == um0Var.i && this.h == um0Var.h && this.m == um0Var.m && this.g == um0Var.g && this.b == um0Var.b : i2 == 5 ? this.i == um0Var.i && g(this.k, um0Var.k) : i2 == 13 && this.i == um0Var.i && TextUtils.equals(this.c, um0Var.c);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || um0.class != obj.getClass()) {
            return false;
        }
        um0 um0Var = (um0) obj;
        int i = this.a;
        if (i != um0Var.a) {
            return false;
        }
        if (i != 0) {
            return i == 17 ? this.i == um0Var.i && this.m == um0Var.m : i == 5 ? g(this.k, um0Var.k) : i == 13 ? TextUtils.equals(this.c, um0Var.c) : this.e == um0Var.e && this.f == um0Var.f && this.d == um0Var.d && this.m == um0Var.m && this.g == um0Var.g && this.i == um0Var.i && this.j == um0Var.j && this.h == um0Var.h && this.l == um0Var.l && TextUtils.equals(this.c, um0Var.c);
        }
        return true;
    }
}
