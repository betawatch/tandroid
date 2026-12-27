// default package

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class bsb extends na {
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

    public bsb(int i, boolean z) {
        super(i, z);
        this.p = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static bsb b(String str, CharSequence charSequence, int i) {
        bsb bsbVar = new bsb(9, false);
        bsbVar.e = str;
        bsbVar.f = charSequence;
        bsbVar.q = i;
        return bsbVar;
    }

    public static bsb c() {
        return new bsb(0, false);
    }

    public static bsb d() {
        bsb bsbVar = new bsb(-1, false);
        bsbVar.o = -1;
        return bsbVar;
    }

    public static bsb e() {
        return new bsb(1, false);
    }

    public static bsb f() {
        return new bsb(2, false);
    }

    public static bsb g(CharSequence charSequence) {
        bsb bsbVar = new bsb(6, false);
        bsbVar.e = charSequence;
        return bsbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static bsb h(int i, int i2, boolean z) {
        bsb bsbVar = new bsb(3, false);
        bsbVar.i = i;
        bsbVar.k = z;
        bsbVar.j = i2;
        return bsbVar;
    }

    public static bsb i(TLRPC.User user, boolean z, boolean z2) {
        bsb bsbVar = new bsb(3, true);
        bsbVar.g = user;
        bsbVar.k = z;
        bsbVar.l = z2;
        return bsbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bsb.class != obj.getClass()) {
            return false;
        }
        bsb bsbVar = (bsb) obj;
        int i = this.a;
        if (i != bsbVar.a) {
            return false;
        }
        if (i == -1 && (this.o != bsbVar.o || this.p != bsbVar.p)) {
            return false;
        }
        if (i == 3 && (this.g != bsbVar.g || this.h != bsbVar.h || this.i != bsbVar.i || this.j != bsbVar.j || this.k != bsbVar.k || this.m != bsbVar.m || this.n != bsbVar.n)) {
            return false;
        }
        if (i == 0 && this.c != bsbVar.c) {
            return false;
        }
        if (i == 2 && !TextUtils.equals(this.e, bsbVar.e)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.e, bsbVar.e)) {
            return false;
        }
        int i2 = this.a;
        if ((i2 == 4 || i2 == 11) && !(TextUtils.equals(this.e, bsbVar.e) && TextUtils.equals(this.f, bsbVar.f))) {
            return false;
        }
        if (this.a == 6 && (!TextUtils.equals(this.e, bsbVar.e) || this.c != bsbVar.c)) {
            return false;
        }
        if (this.a == 7 && (this.c != bsbVar.c || !TextUtils.equals(this.e, bsbVar.e) || this.k != bsbVar.k)) {
            return false;
        }
        if (this.a != 9 || (this.q == bsbVar.q && this.d == bsbVar.d && TextUtils.equals(this.e, bsbVar.e) && TextUtils.equals(this.f, bsbVar.f))) {
            return this.a != 10 || this.q == bsbVar.q;
        }
        return false;
    }
}
