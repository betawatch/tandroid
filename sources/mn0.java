// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mn0 extends ma {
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

    public static mn0 b(int i, TLRPC.Chat chat, boolean z) {
        mn0 mn0Var = new mn0(9, false);
        mn0Var.e = chat;
        mn0Var.d = null;
        mn0Var.g = z;
        mn0Var.i = i;
        return mn0Var;
    }

    public static mn0 c(CharSequence charSequence, boolean z) {
        mn0 mn0Var = new mn0(7, false);
        mn0Var.c = charSequence;
        mn0Var.g = z;
        return mn0Var;
    }

    public static mn0 d(TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption, int i, long j, boolean z, boolean z2) {
        mn0 mn0Var = new mn0(17, z);
        mn0Var.i = i;
        mn0Var.h = j;
        mn0Var.m = tL_starsGiveawayOption;
        mn0Var.g = z2;
        return mn0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static mn0 e(int i, int i2, ArrayList arrayList, boolean z) {
        mn0 mn0Var = new mn0(11, i2 == i);
        mn0Var.l = i;
        mn0Var.g = z;
        mn0Var.f = arrayList;
        return mn0Var;
    }

    public static mn0 f(String str) {
        mn0 mn0Var = new mn0(6, false);
        mn0Var.c = str;
        return mn0Var;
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

    @Override // ma
    public final boolean a(ma maVar) {
        mn0 mn0Var;
        int i;
        int i2;
        if (this == maVar) {
            return true;
        }
        if (mn0.class == maVar.getClass() && (i = (mn0Var = (mn0) maVar).a) == (i2 = this.a)) {
            return i2 == 0 ? this.g == mn0Var.g : i == 17 ? this.i == mn0Var.i && this.h == mn0Var.h && this.m == mn0Var.m && this.g == mn0Var.g && this.b == mn0Var.b : i2 == 5 ? this.i == mn0Var.i && g(this.k, mn0Var.k) : i2 == 13 && this.i == mn0Var.i && TextUtils.equals(this.c, mn0Var.c);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mn0.class != obj.getClass()) {
            return false;
        }
        mn0 mn0Var = (mn0) obj;
        int i = this.a;
        if (i != mn0Var.a) {
            return false;
        }
        if (i != 0) {
            return i == 17 ? this.i == mn0Var.i && this.m == mn0Var.m : i == 5 ? g(this.k, mn0Var.k) : i == 13 ? TextUtils.equals(this.c, mn0Var.c) : this.e == mn0Var.e && this.f == mn0Var.f && this.d == mn0Var.d && this.m == mn0Var.m && this.g == mn0Var.g && this.i == mn0Var.i && this.j == mn0Var.j && this.h == mn0Var.h && this.l == mn0Var.l && TextUtils.equals(this.c, mn0Var.c);
        }
        return true;
    }
}
