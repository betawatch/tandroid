// default package

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class llb extends na {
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

    public llb(int i, boolean z) {
        super(i, z);
        this.p = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static llb b(String str, CharSequence charSequence, int i) {
        llb llbVar = new llb(9, false);
        llbVar.e = str;
        llbVar.f = charSequence;
        llbVar.q = i;
        return llbVar;
    }

    public static llb c() {
        return new llb(0, false);
    }

    public static llb d() {
        llb llbVar = new llb(-1, false);
        llbVar.o = -1;
        return llbVar;
    }

    public static llb e() {
        return new llb(1, false);
    }

    public static llb f() {
        return new llb(2, false);
    }

    public static llb g(CharSequence charSequence) {
        llb llbVar = new llb(6, false);
        llbVar.e = charSequence;
        return llbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static llb h(int i, int i2, boolean z) {
        llb llbVar = new llb(3, false);
        llbVar.i = i;
        llbVar.k = z;
        llbVar.j = i2;
        return llbVar;
    }

    public static llb i(TLRPC.User user, boolean z, boolean z2) {
        llb llbVar = new llb(3, true);
        llbVar.g = user;
        llbVar.k = z;
        llbVar.l = z2;
        return llbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || llb.class != obj.getClass()) {
            return false;
        }
        llb llbVar = (llb) obj;
        int i = this.a;
        if (i != llbVar.a) {
            return false;
        }
        if (i == -1 && (this.o != llbVar.o || this.p != llbVar.p)) {
            return false;
        }
        if (i == 3 && (this.g != llbVar.g || this.h != llbVar.h || this.i != llbVar.i || this.j != llbVar.j || this.k != llbVar.k || this.m != llbVar.m || this.n != llbVar.n)) {
            return false;
        }
        if (i == 0 && this.c != llbVar.c) {
            return false;
        }
        if (i == 2 && !TextUtils.equals(this.e, llbVar.e)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.e, llbVar.e)) {
            return false;
        }
        int i2 = this.a;
        if ((i2 == 4 || i2 == 11) && !(TextUtils.equals(this.e, llbVar.e) && TextUtils.equals(this.f, llbVar.f))) {
            return false;
        }
        if (this.a == 6 && (!TextUtils.equals(this.e, llbVar.e) || this.c != llbVar.c)) {
            return false;
        }
        if (this.a == 7 && (this.c != llbVar.c || !TextUtils.equals(this.e, llbVar.e) || this.k != llbVar.k)) {
            return false;
        }
        if (this.a != 9 || (this.q == llbVar.q && this.d == llbVar.d && TextUtils.equals(this.e, llbVar.e) && TextUtils.equals(this.f, llbVar.f))) {
            return this.a != 10 || this.q == llbVar.q;
        }
        return false;
    }
}
