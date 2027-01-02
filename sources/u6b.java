// default package

import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class u6b extends na {
    public byte c;
    public BitmapDrawable d;
    public CharSequence e;
    public CharSequence f;
    public w8d g;
    public jlb h;
    public byte i;
    public int j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public int o;
    public int p;
    public byte q;

    public u6b(int i, boolean z) {
        super(i, z);
        this.p = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static u6b b(String str, CharSequence charSequence, int i) {
        u6b u6bVar = new u6b(9, false);
        u6bVar.e = str;
        u6bVar.f = charSequence;
        u6bVar.q = i;
        return u6bVar;
    }

    public static u6b c() {
        return new u6b(0, false);
    }

    public static u6b d() {
        u6b u6bVar = new u6b(-1, false);
        u6bVar.o = -1;
        return u6bVar;
    }

    public static u6b e() {
        return new u6b(1, false);
    }

    public static u6b f() {
        return new u6b(2, false);
    }

    public static u6b g(CharSequence charSequence) {
        u6b u6bVar = new u6b(6, false);
        u6bVar.e = charSequence;
        return u6bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static u6b h(int i, int i2, boolean z) {
        u6b u6bVar = new u6b(3, false);
        u6bVar.i = i;
        u6bVar.k = z;
        u6bVar.j = i2;
        return u6bVar;
    }

    public static u6b i(w8d w8dVar, boolean z, boolean z2) {
        u6b u6bVar = new u6b(3, true);
        u6bVar.g = w8dVar;
        u6bVar.k = z;
        u6bVar.l = z2;
        return u6bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u6b.class != obj.getClass()) {
            return false;
        }
        u6b u6bVar = (u6b) obj;
        int i = this.a;
        if (i != u6bVar.a) {
            return false;
        }
        if (i == -1 && (this.o != u6bVar.o || this.p != u6bVar.p)) {
            return false;
        }
        if (i == 3 && (this.g != u6bVar.g || this.h != u6bVar.h || this.i != u6bVar.i || this.j != u6bVar.j || this.k != u6bVar.k || this.m != u6bVar.m || this.n != u6bVar.n)) {
            return false;
        }
        if (i == 0 && this.c != u6bVar.c) {
            return false;
        }
        if (i == 2 && !TextUtils.equals(this.e, u6bVar.e)) {
            return false;
        }
        if (this.a == 8 && !TextUtils.equals(this.e, u6bVar.e)) {
            return false;
        }
        int i2 = this.a;
        if ((i2 == 4 || i2 == 11) && !(TextUtils.equals(this.e, u6bVar.e) && TextUtils.equals(this.f, u6bVar.f))) {
            return false;
        }
        if (this.a == 6 && (!TextUtils.equals(this.e, u6bVar.e) || this.c != u6bVar.c)) {
            return false;
        }
        if (this.a == 7 && (this.c != u6bVar.c || !TextUtils.equals(this.e, u6bVar.e) || this.k != u6bVar.k)) {
            return false;
        }
        if (this.a != 9 || (this.q == u6bVar.q && this.d == u6bVar.d && TextUtils.equals(this.e, u6bVar.e) && TextUtils.equals(this.f, u6bVar.f))) {
            return this.a != 10 || this.q == u6bVar.q;
        }
        return false;
    }
}
