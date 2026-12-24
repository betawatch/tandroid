// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class qn0 extends na {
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

    public static qn0 b(int i, TLRPC.Chat chat, boolean z) {
        qn0 qn0Var = new qn0(9, false);
        qn0Var.e = chat;
        qn0Var.d = null;
        qn0Var.g = z;
        qn0Var.i = i;
        return qn0Var;
    }

    public static qn0 c(CharSequence charSequence, boolean z) {
        qn0 qn0Var = new qn0(7, false);
        qn0Var.c = charSequence;
        qn0Var.g = z;
        return qn0Var;
    }

    public static qn0 d(TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption, int i, long j, boolean z, boolean z2) {
        qn0 qn0Var = new qn0(17, z);
        qn0Var.i = i;
        qn0Var.h = j;
        qn0Var.m = tL_starsGiveawayOption;
        qn0Var.g = z2;
        return qn0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static qn0 e(int i, int i2, ArrayList arrayList, boolean z) {
        qn0 qn0Var = new qn0(11, i2 == i);
        qn0Var.l = i;
        qn0Var.g = z;
        qn0Var.f = arrayList;
        return qn0Var;
    }

    public static qn0 f(String str) {
        qn0 qn0Var = new qn0(6, false);
        qn0Var.c = str;
        return qn0Var;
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
        qn0 qn0Var;
        int i;
        int i2;
        if (this == naVar) {
            return true;
        }
        if (qn0.class == naVar.getClass() && (i = (qn0Var = (qn0) naVar).a) == (i2 = this.a)) {
            return i2 == 0 ? this.g == qn0Var.g : i == 17 ? this.i == qn0Var.i && this.h == qn0Var.h && this.m == qn0Var.m && this.g == qn0Var.g && this.b == qn0Var.b : i2 == 5 ? this.i == qn0Var.i && g(this.k, qn0Var.k) : i2 == 13 && this.i == qn0Var.i && TextUtils.equals(this.c, qn0Var.c);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qn0.class != obj.getClass()) {
            return false;
        }
        qn0 qn0Var = (qn0) obj;
        int i = this.a;
        if (i != qn0Var.a) {
            return false;
        }
        if (i != 0) {
            return i == 17 ? this.i == qn0Var.i && this.m == qn0Var.m : i == 5 ? g(this.k, qn0Var.k) : i == 13 ? TextUtils.equals(this.c, qn0Var.c) : this.e == qn0Var.e && this.f == qn0Var.f && this.d == qn0Var.d && this.m == qn0Var.m && this.g == qn0Var.g && this.i == qn0Var.i && this.j == qn0Var.j && this.h == qn0Var.h && this.l == qn0Var.l && TextUtils.equals(this.c, qn0Var.c);
        }
        return true;
    }
}
