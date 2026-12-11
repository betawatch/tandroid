// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sn0 extends ma {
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

    public static sn0 b(int i, TLRPC.Chat chat, boolean z) {
        sn0 sn0Var = new sn0(9, false);
        sn0Var.e = chat;
        sn0Var.d = null;
        sn0Var.g = z;
        sn0Var.i = i;
        return sn0Var;
    }

    public static sn0 c(CharSequence charSequence, boolean z) {
        sn0 sn0Var = new sn0(7, false);
        sn0Var.c = charSequence;
        sn0Var.g = z;
        return sn0Var;
    }

    public static sn0 d(TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption, int i, long j, boolean z, boolean z2) {
        sn0 sn0Var = new sn0(17, z);
        sn0Var.i = i;
        sn0Var.h = j;
        sn0Var.m = tL_starsGiveawayOption;
        sn0Var.g = z2;
        return sn0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static sn0 e(int i, int i2, ArrayList arrayList, boolean z) {
        sn0 sn0Var = new sn0(11, i2 == i);
        sn0Var.l = i;
        sn0Var.g = z;
        sn0Var.f = arrayList;
        return sn0Var;
    }

    public static sn0 f(String str) {
        sn0 sn0Var = new sn0(6, false);
        sn0Var.c = str;
        return sn0Var;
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
        sn0 sn0Var;
        int i;
        int i2;
        if (this == maVar) {
            return true;
        }
        if (sn0.class == maVar.getClass() && (i = (sn0Var = (sn0) maVar).a) == (i2 = this.a)) {
            return i2 == 0 ? this.g == sn0Var.g : i == 17 ? this.i == sn0Var.i && this.h == sn0Var.h && this.m == sn0Var.m && this.g == sn0Var.g && this.b == sn0Var.b : i2 == 5 ? this.i == sn0Var.i && g(this.k, sn0Var.k) : i2 == 13 && this.i == sn0Var.i && TextUtils.equals(this.c, sn0Var.c);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sn0.class != obj.getClass()) {
            return false;
        }
        sn0 sn0Var = (sn0) obj;
        int i = this.a;
        if (i != sn0Var.a) {
            return false;
        }
        if (i != 0) {
            return i == 17 ? this.i == sn0Var.i && this.m == sn0Var.m : i == 5 ? g(this.k, sn0Var.k) : i == 13 ? TextUtils.equals(this.c, sn0Var.c) : this.e == sn0Var.e && this.f == sn0Var.f && this.d == sn0Var.d && this.m == sn0Var.m && this.g == sn0Var.g && this.i == sn0Var.i && this.j == sn0Var.j && this.h == sn0Var.h && this.l == sn0Var.l && TextUtils.equals(this.c, sn0Var.c);
        }
        return true;
    }
}
