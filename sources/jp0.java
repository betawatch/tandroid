// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jp0 extends na {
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

    public static jp0 b(int i, TLRPC.Chat chat, boolean z) {
        jp0 jp0Var = new jp0(9, false);
        jp0Var.e = chat;
        jp0Var.d = null;
        jp0Var.g = z;
        jp0Var.i = i;
        return jp0Var;
    }

    public static jp0 c(CharSequence charSequence, boolean z) {
        jp0 jp0Var = new jp0(7, false);
        jp0Var.c = charSequence;
        jp0Var.g = z;
        return jp0Var;
    }

    public static jp0 d(TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption, int i, long j, boolean z, boolean z2) {
        jp0 jp0Var = new jp0(17, z);
        jp0Var.i = i;
        jp0Var.h = j;
        jp0Var.m = tL_starsGiveawayOption;
        jp0Var.g = z2;
        return jp0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static jp0 e(int i, int i2, ArrayList arrayList, boolean z) {
        jp0 jp0Var = new jp0(11, i2 == i);
        jp0Var.l = i;
        jp0Var.g = z;
        jp0Var.f = arrayList;
        return jp0Var;
    }

    public static jp0 f(String str) {
        jp0 jp0Var = new jp0(6, false);
        jp0Var.c = str;
        return jp0Var;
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
        jp0 jp0Var;
        int i;
        int i2;
        if (this == naVar) {
            return true;
        }
        if (jp0.class == naVar.getClass() && (i = (jp0Var = (jp0) naVar).a) == (i2 = this.a)) {
            return i2 == 0 ? this.g == jp0Var.g : i == 17 ? this.i == jp0Var.i && this.h == jp0Var.h && this.m == jp0Var.m && this.g == jp0Var.g && this.b == jp0Var.b : i2 == 5 ? this.i == jp0Var.i && g(this.k, jp0Var.k) : i2 == 13 && this.i == jp0Var.i && TextUtils.equals(this.c, jp0Var.c);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jp0.class != obj.getClass()) {
            return false;
        }
        jp0 jp0Var = (jp0) obj;
        int i = this.a;
        if (i != jp0Var.a) {
            return false;
        }
        if (i != 0) {
            return i == 17 ? this.i == jp0Var.i && this.m == jp0Var.m : i == 5 ? g(this.k, jp0Var.k) : i == 13 ? TextUtils.equals(this.c, jp0Var.c) : this.e == jp0Var.e && this.f == jp0Var.f && this.d == jp0Var.d && this.m == jp0Var.m && this.g == jp0Var.g && this.i == jp0Var.i && this.j == jp0Var.j && this.h == jp0Var.h && this.l == jp0Var.l && TextUtils.equals(this.c, jp0Var.c);
        }
        return true;
    }
}
