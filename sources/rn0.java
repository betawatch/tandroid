// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rn0 extends na {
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

    public static rn0 b(int i, TLRPC.Chat chat, boolean z) {
        rn0 rn0Var = new rn0(9, false);
        rn0Var.e = chat;
        rn0Var.d = null;
        rn0Var.g = z;
        rn0Var.i = i;
        return rn0Var;
    }

    public static rn0 c(CharSequence charSequence, boolean z) {
        rn0 rn0Var = new rn0(7, false);
        rn0Var.c = charSequence;
        rn0Var.g = z;
        return rn0Var;
    }

    public static rn0 d(TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption, int i, long j, boolean z, boolean z2) {
        rn0 rn0Var = new rn0(17, z);
        rn0Var.i = i;
        rn0Var.h = j;
        rn0Var.m = tL_starsGiveawayOption;
        rn0Var.g = z2;
        return rn0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static rn0 e(int i, int i2, ArrayList arrayList, boolean z) {
        rn0 rn0Var = new rn0(11, i2 == i);
        rn0Var.l = i;
        rn0Var.g = z;
        rn0Var.f = arrayList;
        return rn0Var;
    }

    public static rn0 f(String str) {
        rn0 rn0Var = new rn0(6, false);
        rn0Var.c = str;
        return rn0Var;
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
        rn0 rn0Var;
        int i;
        int i2;
        if (this == naVar) {
            return true;
        }
        if (rn0.class == naVar.getClass() && (i = (rn0Var = (rn0) naVar).a) == (i2 = this.a)) {
            return i2 == 0 ? this.g == rn0Var.g : i == 17 ? this.i == rn0Var.i && this.h == rn0Var.h && this.m == rn0Var.m && this.g == rn0Var.g && this.b == rn0Var.b : i2 == 5 ? this.i == rn0Var.i && g(this.k, rn0Var.k) : i2 == 13 && this.i == rn0Var.i && TextUtils.equals(this.c, rn0Var.c);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rn0.class != obj.getClass()) {
            return false;
        }
        rn0 rn0Var = (rn0) obj;
        int i = this.a;
        if (i != rn0Var.a) {
            return false;
        }
        if (i != 0) {
            return i == 17 ? this.i == rn0Var.i && this.m == rn0Var.m : i == 5 ? g(this.k, rn0Var.k) : i == 13 ? TextUtils.equals(this.c, rn0Var.c) : this.e == rn0Var.e && this.f == rn0Var.f && this.d == rn0Var.d && this.m == rn0Var.m && this.g == rn0Var.g && this.i == rn0Var.i && this.j == rn0Var.j && this.h == rn0Var.h && this.l == rn0Var.l && TextUtils.equals(this.c, rn0Var.c);
        }
        return true;
    }
}
