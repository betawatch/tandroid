// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fp0 extends na {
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

    public static fp0 b(int i, TLRPC.Chat chat, boolean z) {
        fp0 fp0Var = new fp0(9, false);
        fp0Var.e = chat;
        fp0Var.d = null;
        fp0Var.g = z;
        fp0Var.i = i;
        return fp0Var;
    }

    public static fp0 c(CharSequence charSequence, boolean z) {
        fp0 fp0Var = new fp0(7, false);
        fp0Var.c = charSequence;
        fp0Var.g = z;
        return fp0Var;
    }

    public static fp0 d(TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption, int i, long j, boolean z, boolean z2) {
        fp0 fp0Var = new fp0(17, z);
        fp0Var.i = i;
        fp0Var.h = j;
        fp0Var.m = tL_starsGiveawayOption;
        fp0Var.g = z2;
        return fp0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static fp0 e(int i, int i2, ArrayList arrayList, boolean z) {
        fp0 fp0Var = new fp0(11, i2 == i);
        fp0Var.l = i;
        fp0Var.g = z;
        fp0Var.f = arrayList;
        return fp0Var;
    }

    public static fp0 f(String str) {
        fp0 fp0Var = new fp0(6, false);
        fp0Var.c = str;
        return fp0Var;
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
        fp0 fp0Var;
        int i;
        int i2;
        if (this == naVar) {
            return true;
        }
        if (fp0.class == naVar.getClass() && (i = (fp0Var = (fp0) naVar).a) == (i2 = this.a)) {
            return i2 == 0 ? this.g == fp0Var.g : i == 17 ? this.i == fp0Var.i && this.h == fp0Var.h && this.m == fp0Var.m && this.g == fp0Var.g && this.b == fp0Var.b : i2 == 5 ? this.i == fp0Var.i && g(this.k, fp0Var.k) : i2 == 13 && this.i == fp0Var.i && TextUtils.equals(this.c, fp0Var.c);
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fp0.class != obj.getClass()) {
            return false;
        }
        fp0 fp0Var = (fp0) obj;
        int i = this.a;
        if (i != fp0Var.a) {
            return false;
        }
        if (i != 0) {
            return i == 17 ? this.i == fp0Var.i && this.m == fp0Var.m : i == 5 ? g(this.k, fp0Var.k) : i == 13 ? TextUtils.equals(this.c, fp0Var.c) : this.e == fp0Var.e && this.f == fp0Var.f && this.d == fp0Var.d && this.m == fp0Var.m && this.g == fp0Var.g && this.i == fp0Var.i && this.j == fp0Var.j && this.h == fp0Var.h && this.l == fp0Var.l && TextUtils.equals(this.c, fp0Var.c);
        }
        return true;
    }
}
