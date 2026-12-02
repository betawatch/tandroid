// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class gn0 extends ka {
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

    public static gn0 b(int i, TLRPC.Chat chat, boolean z) {
        gn0 gn0Var = new gn0(9, false);
        gn0Var.e = chat;
        gn0Var.d = null;
        gn0Var.g = z;
        gn0Var.i = i;
        return gn0Var;
    }

    public static gn0 c(CharSequence charSequence, boolean z) {
        gn0 gn0Var = new gn0(7, false);
        gn0Var.c = charSequence;
        gn0Var.g = z;
        return gn0Var;
    }

    public static gn0 d(TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption, int i, long j, boolean z, boolean z2) {
        gn0 gn0Var = new gn0(17, z);
        gn0Var.i = i;
        gn0Var.h = j;
        gn0Var.m = tL_starsGiveawayOption;
        gn0Var.g = z2;
        return gn0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static gn0 e(int i, int i2, ArrayList arrayList, boolean z) {
        gn0 gn0Var = new gn0(11, i2 == i);
        gn0Var.l = i;
        gn0Var.g = z;
        gn0Var.f = arrayList;
        return gn0Var;
    }

    public static gn0 f(String str) {
        gn0 gn0Var = new gn0(6, false);
        gn0Var.c = str;
        return gn0Var;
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
        gn0 gn0Var;
        int i;
        int i2;
        if (this == kaVar) {
            return true;
        }
        if (gn0.class == kaVar.getClass() && (i = (gn0Var = (gn0) kaVar).a) == (i2 = this.a)) {
            return i2 == 0 ? this.g == gn0Var.g : i == 17 ? this.i == gn0Var.i && this.h == gn0Var.h && this.m == gn0Var.m && this.g == gn0Var.g && this.b == gn0Var.b : i2 == 5 ? this.i == gn0Var.i && g(this.k, gn0Var.k) : i2 == 13 && this.i == gn0Var.i && TextUtils.equals(this.c, gn0Var.c);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gn0.class != obj.getClass()) {
            return false;
        }
        gn0 gn0Var = (gn0) obj;
        int i = this.a;
        if (i != gn0Var.a) {
            return false;
        }
        if (i != 0) {
            return i == 17 ? this.i == gn0Var.i && this.m == gn0Var.m : i == 5 ? g(this.k, gn0Var.k) : i == 13 ? TextUtils.equals(this.c, gn0Var.c) : this.e == gn0Var.e && this.f == gn0Var.f && this.d == gn0Var.d && this.m == gn0Var.m && this.g == gn0Var.g && this.i == gn0Var.i && this.j == gn0Var.j && this.h == gn0Var.h && this.l == gn0Var.l && TextUtils.equals(this.c, gn0Var.c);
        }
        return true;
    }
}
