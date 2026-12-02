// default package

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class cfb extends ka {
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

    public cfb(int i, boolean z) {
        super(i, z);
        this.p = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static cfb b(String str, CharSequence charSequence, int i) {
        cfb cfbVar = new cfb(9, false);
        cfbVar.e = str;
        cfbVar.f = charSequence;
        cfbVar.q = i;
        return cfbVar;
    }

    public static cfb c() {
        return new cfb(0, false);
    }

    public static cfb d() {
        cfb cfbVar = new cfb(-1, false);
        cfbVar.o = -1;
        return cfbVar;
    }

    public static cfb e() {
        return new cfb(1, false);
    }

    public static cfb f() {
        return new cfb(2, false);
    }

    public static cfb g(CharSequence charSequence) {
        cfb cfbVar = new cfb(6, false);
        cfbVar.e = charSequence;
        return cfbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static cfb h(int i, int i2, boolean z) {
        cfb cfbVar = new cfb(3, false);
        cfbVar.i = i;
        cfbVar.k = z;
        cfbVar.j = i2;
        return cfbVar;
    }

    public static cfb i(TLRPC.User user, boolean z, boolean z2) {
        cfb cfbVar = new cfb(3, true);
        cfbVar.g = user;
        cfbVar.k = z;
        cfbVar.l = z2;
        return cfbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cfb.class != obj.getClass()) {
            return false;
        }
        cfb cfbVar = (cfb) obj;
        int i = this.a;
        if (i != cfbVar.a) {
            return false;
        }
        if (i == -1 && (this.o != cfbVar.o || this.p != cfbVar.p)) {
            return false;
        }
        if (i == 3 && (this.g != cfbVar.g || this.h != cfbVar.h || this.i != cfbVar.i || this.j != cfbVar.j || this.k != cfbVar.k || this.m != cfbVar.m || this.n != cfbVar.n)) {
            return false;
        }
        if (i == 0 && this.c != cfbVar.c) {
            return false;
        }
        if (i == 2 && !TextUtils.equals(this.e, cfbVar.e)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.e, cfbVar.e)) {
            return false;
        }
        int i2 = this.a;
        if ((i2 == 4 || i2 == 11) && !(TextUtils.equals(this.e, cfbVar.e) && TextUtils.equals(this.f, cfbVar.f))) {
            return false;
        }
        if (this.a == 6 && (!TextUtils.equals(this.e, cfbVar.e) || this.c != cfbVar.c)) {
            return false;
        }
        if (this.a == 7 && (this.c != cfbVar.c || !TextUtils.equals(this.e, cfbVar.e) || this.k != cfbVar.k)) {
            return false;
        }
        if (this.a != 9 || (this.q == cfbVar.q && this.d == cfbVar.d && TextUtils.equals(this.e, cfbVar.e) && TextUtils.equals(this.f, cfbVar.f))) {
            return this.a != 10 || this.q == cfbVar.q;
        }
        return false;
    }
}
