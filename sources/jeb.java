// default package

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class jeb extends ja {
    public byte c;
    public BitmapDrawable d;
    public CharSequence e;
    public CharSequence f;
    public TLRPC.User g;
    public TLRPC.Chat h;
    public byte i;
    public int j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public int o;
    public int p;
    public byte q;

    public jeb(int i, boolean z) {
        super(i, z);
        this.p = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static jeb b(String str, CharSequence charSequence, int i) {
        jeb jebVar = new jeb(9, false);
        jebVar.e = str;
        jebVar.f = charSequence;
        jebVar.q = i;
        return jebVar;
    }

    public static jeb c() {
        return new jeb(0, false);
    }

    public static jeb d() {
        jeb jebVar = new jeb(-1, false);
        jebVar.o = -1;
        return jebVar;
    }

    public static jeb e() {
        return new jeb(1, false);
    }

    public static jeb f() {
        return new jeb(2, false);
    }

    public static jeb g(CharSequence charSequence) {
        jeb jebVar = new jeb(6, false);
        jebVar.e = charSequence;
        return jebVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static jeb h(int i, int i2, boolean z) {
        jeb jebVar = new jeb(3, false);
        jebVar.i = i;
        jebVar.k = z;
        jebVar.j = i2;
        return jebVar;
    }

    public static jeb i(TLRPC.User user, boolean z, boolean z2) {
        jeb jebVar = new jeb(3, true);
        jebVar.g = user;
        jebVar.k = z;
        jebVar.l = z2;
        return jebVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jeb.class != obj.getClass()) {
            return false;
        }
        jeb jebVar = (jeb) obj;
        int i = this.a;
        if (i != jebVar.a) {
            return false;
        }
        if (i == -1 && (this.o != jebVar.o || this.p != jebVar.p)) {
            return false;
        }
        if (i == 3 && (this.g != jebVar.g || this.h != jebVar.h || this.i != jebVar.i || this.j != jebVar.j || this.k != jebVar.k || this.m != jebVar.m || this.n != jebVar.n)) {
            return false;
        }
        if (i == 0 && this.c != jebVar.c) {
            return false;
        }
        if (i == 2 && !TextUtils.equals(this.e, jebVar.e)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.e, jebVar.e)) {
            return false;
        }
        int i2 = this.a;
        if ((i2 == 4 || i2 == 11) && !(TextUtils.equals(this.e, jebVar.e) && TextUtils.equals(this.f, jebVar.f))) {
            return false;
        }
        if (this.a == 6 && (!TextUtils.equals(this.e, jebVar.e) || this.c != jebVar.c)) {
            return false;
        }
        if (this.a == 7 && (this.c != jebVar.c || !TextUtils.equals(this.e, jebVar.e) || this.k != jebVar.k)) {
            return false;
        }
        if (this.a != 9 || (this.q == jebVar.q && this.d == jebVar.d && TextUtils.equals(this.e, jebVar.e) && TextUtils.equals(this.f, jebVar.f))) {
            return this.a != 10 || this.q == jebVar.q;
        }
        return false;
    }
}
