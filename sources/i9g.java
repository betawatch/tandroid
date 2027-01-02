// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class i9g {
    public long A;
    public boolean B;
    public boolean C;
    public int D;
    public int E;
    public int F;
    public int G;
    public double H;
    public double I;
    public double J;
    public long K;
    public boolean L;
    public int M;
    public boolean N;
    public final Runnable O;
    public final String a;
    public final int b;
    public final long c;
    public final int d;
    public final int e;
    public final int f;
    public final byte[] g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final long l;
    public final String m;
    public final long n;
    public final boolean o;
    public xs0 p;
    public String q;
    public String r;
    public long s;
    public kfc t;
    public String u;
    public r9g v;
    public yl9 w;
    public final ArrayList x;
    public yl9 y;
    public int z;

    public i9g(String str, int i, long j, int i2, long j2, kfc kfcVar, boolean z) {
        this.x = new ArrayList();
        this.O = new e5g(this, (byte) 6);
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = i2;
        this.n = j2;
        this.e = Math.max(0, kfcVar.width);
        this.f = Math.max(0, kfcVar.height);
        this.g = kfcVar.payload;
        this.k = z;
        boolean z2 = !z && kfcVar.is_copy;
        this.h = z2;
        this.i = !z && kfcVar.can_query && i2 > 0;
        this.j = !z && kfcVar.background_query && i2 > 0;
        this.l = kfcVar.widget_id;
        String str2 = null;
        if (!z && !z2) {
            if (pth.D(j)) {
                str2 = "private";
            } else {
                jlb O0 = rd7.w1(i).O0(Long.valueOf(-j));
                if (O0 != null) {
                    str2 = !lc2.T(O0) ? "group" : O0.megagroup ? "supergroup" : "channel";
                }
            }
        }
        this.m = str2;
        this.t = kfcVar;
        this.q = l9g.C(kfcVar.chat_data);
        this.r = l9g.C(kfcVar.public_data);
        this.s = kfcVar.public_data_hash;
        this.o = false;
    }

    public final String a() {
        long j = this.c;
        return l9g.B(this.b, this.d, j);
    }

    public i9g(String str, int i, long j, ohb ohbVar) {
        this.x = new ArrayList();
        this.O = new e5g(this, (byte) 6);
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = 0;
        this.n = j;
        this.e = 0;
        this.f = 0;
        this.g = ohbVar.payload;
        this.k = false;
        this.h = false;
        this.i = ohbVar.can_query;
        this.j = ohbVar.background_query;
        this.l = 0L;
        this.m = null;
        this.t = null;
        this.q = l9g.C(ohbVar.chat_data);
        this.r = l9g.C(ohbVar.public_data);
        this.s = ohbVar.public_data_hash;
        this.o = true;
    }
}
