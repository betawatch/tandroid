// default package

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class uhb extends na {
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

    public uhb(int i, boolean z) {
        super(i, z);
        this.p = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static uhb b(String str, CharSequence charSequence, int i) {
        uhb uhbVar = new uhb(9, false);
        uhbVar.e = str;
        uhbVar.f = charSequence;
        uhbVar.q = i;
        return uhbVar;
    }

    public static uhb c() {
        return new uhb(0, false);
    }

    public static uhb d() {
        uhb uhbVar = new uhb(-1, false);
        uhbVar.o = -1;
        return uhbVar;
    }

    public static uhb e() {
        return new uhb(1, false);
    }

    public static uhb f() {
        return new uhb(2, false);
    }

    public static uhb g(CharSequence charSequence) {
        uhb uhbVar = new uhb(6, false);
        uhbVar.e = charSequence;
        return uhbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static uhb h(int i, int i2, boolean z) {
        uhb uhbVar = new uhb(3, false);
        uhbVar.i = i;
        uhbVar.k = z;
        uhbVar.j = i2;
        return uhbVar;
    }

    public static uhb i(TLRPC.User user, boolean z, boolean z2) {
        uhb uhbVar = new uhb(3, true);
        uhbVar.g = user;
        uhbVar.k = z;
        uhbVar.l = z2;
        return uhbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || uhb.class != obj.getClass()) {
            return false;
        }
        uhb uhbVar = (uhb) obj;
        int i = this.a;
        if (i != uhbVar.a) {
            return false;
        }
        if (i == -1 && (this.o != uhbVar.o || this.p != uhbVar.p)) {
            return false;
        }
        if (i == 3 && (this.g != uhbVar.g || this.h != uhbVar.h || this.i != uhbVar.i || this.j != uhbVar.j || this.k != uhbVar.k || this.m != uhbVar.m || this.n != uhbVar.n)) {
            return false;
        }
        if (i == 0 && this.c != uhbVar.c) {
            return false;
        }
        if (i == 2 && !TextUtils.equals(this.e, uhbVar.e)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.e, uhbVar.e)) {
            return false;
        }
        int i2 = this.a;
        if ((i2 == 4 || i2 == 11) && !(TextUtils.equals(this.e, uhbVar.e) && TextUtils.equals(this.f, uhbVar.f))) {
            return false;
        }
        if (this.a == 6 && (!TextUtils.equals(this.e, uhbVar.e) || this.c != uhbVar.c)) {
            return false;
        }
        if (this.a == 7 && (this.c != uhbVar.c || !TextUtils.equals(this.e, uhbVar.e) || this.k != uhbVar.k)) {
            return false;
        }
        if (this.a != 9 || (this.q == uhbVar.q && this.d == uhbVar.d && TextUtils.equals(this.e, uhbVar.e) && TextUtils.equals(this.f, uhbVar.f))) {
            return this.a != 10 || this.q == uhbVar.q;
        }
        return false;
    }
}
