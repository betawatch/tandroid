// default package

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class atb extends na {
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

    public atb(int i, boolean z) {
        super(i, z);
        this.p = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static atb b(String str, CharSequence charSequence, int i) {
        atb atbVar = new atb(9, false);
        atbVar.e = str;
        atbVar.f = charSequence;
        atbVar.q = i;
        return atbVar;
    }

    public static atb c() {
        return new atb(0, false);
    }

    public static atb d() {
        atb atbVar = new atb(-1, false);
        atbVar.o = -1;
        return atbVar;
    }

    public static atb e() {
        return new atb(1, false);
    }

    public static atb f() {
        return new atb(2, false);
    }

    public static atb g(CharSequence charSequence) {
        atb atbVar = new atb(6, false);
        atbVar.e = charSequence;
        return atbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static atb h(int i, int i2, boolean z) {
        atb atbVar = new atb(3, false);
        atbVar.i = i;
        atbVar.k = z;
        atbVar.j = i2;
        return atbVar;
    }

    public static atb i(TLRPC.User user, boolean z, boolean z2) {
        atb atbVar = new atb(3, true);
        atbVar.g = user;
        atbVar.k = z;
        atbVar.l = z2;
        return atbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || atb.class != obj.getClass()) {
            return false;
        }
        atb atbVar = (atb) obj;
        int i = this.a;
        if (i != atbVar.a) {
            return false;
        }
        if (i == -1 && (this.o != atbVar.o || this.p != atbVar.p)) {
            return false;
        }
        if (i == 3 && (this.g != atbVar.g || this.h != atbVar.h || this.i != atbVar.i || this.j != atbVar.j || this.k != atbVar.k || this.m != atbVar.m || this.n != atbVar.n)) {
            return false;
        }
        if (i == 0 && this.c != atbVar.c) {
            return false;
        }
        if (i == 2 && !TextUtils.equals(this.e, atbVar.e)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.e, atbVar.e)) {
            return false;
        }
        int i2 = this.a;
        if ((i2 == 4 || i2 == 11) && !(TextUtils.equals(this.e, atbVar.e) && TextUtils.equals(this.f, atbVar.f))) {
            return false;
        }
        if (this.a == 6 && (!TextUtils.equals(this.e, atbVar.e) || this.c != atbVar.c)) {
            return false;
        }
        if (this.a == 7 && (this.c != atbVar.c || !TextUtils.equals(this.e, atbVar.e) || this.k != atbVar.k)) {
            return false;
        }
        if (this.a != 9 || (this.q == atbVar.q && this.d == atbVar.d && TextUtils.equals(this.e, atbVar.e) && TextUtils.equals(this.f, atbVar.f))) {
            return this.a != 10 || this.q == atbVar.q;
        }
        return false;
    }
}
