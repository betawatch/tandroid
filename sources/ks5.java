// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ks5 implements u3a {
    public final dd a;
    public final dd b;
    public long c;

    public ks5(long j, long[] jArr, long[] jArr2) {
        dd ddVar;
        dd ddVar2;
        y1f.f(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            ddVar = new dd(length, (byte) 9);
            this.a = ddVar;
            ddVar2 = new dd(length, (byte) 9);
            this.b = ddVar2;
        } else {
            int i = length + 1;
            ddVar = new dd(i, (byte) 9);
            this.a = ddVar;
            ddVar2 = new dd(i, (byte) 9);
            this.b = ddVar2;
            ddVar.Y(0L);
            ddVar2.Y(0L);
        }
        ddVar.Z(jArr);
        ddVar2.Z(jArr2);
        this.c = j;
    }

    @Override // u3a
    public final boolean c() {
        return this.b.b > 0;
    }

    @Override // u3a
    public final boolean d() {
        return false;
    }

    @Override // u3a
    public final t3a e(long j) {
        dd ddVar = this.b;
        if (ddVar.b == 0) {
            w3a w3aVar = w3a.c;
            return new t3a(w3aVar, w3aVar);
        }
        int c = mhc.c(ddVar, j);
        long h0 = ddVar.h0(c);
        dd ddVar2 = this.a;
        w3a w3aVar2 = new w3a(h0, ddVar2.h0(c));
        if (h0 == j || c == ddVar.b - 1) {
            return new t3a(w3aVar2, w3aVar2);
        }
        int i = c + 1;
        return new t3a(w3aVar2, new w3a(ddVar.h0(i), ddVar2.h0(i)));
    }

    @Override // u3a
    public final long h() {
        return this.c;
    }

    public final void i(long j, long j2) {
        dd ddVar = this.b;
        int i = ddVar.b;
        dd ddVar2 = this.a;
        if (i == 0 && j > 0) {
            ddVar2.Y(0L);
            ddVar.Y(0L);
        }
        ddVar2.Y(j2);
        ddVar.Y(j);
    }
}
