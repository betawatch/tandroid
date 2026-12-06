// default package

import java.io.IOException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class l0f implements Cloneable {
    public final p0f a;
    public p0f b;
    public boolean c = false;

    public l0f(p0f p0fVar) {
        this.a = p0fVar;
        this.b = (p0f) p0fVar.d(4);
    }

    public static void b(p0f p0fVar, p0f p0fVar2) {
        h9f h9fVar = h9f.c;
        h9fVar.getClass();
        h9fVar.a(p0fVar.getClass()).e(p0fVar, p0fVar2);
    }

    public final void a(p0f p0fVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, p0fVar);
    }

    public final void c(byte[] bArr, int i, txe txeVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        try {
            h9f h9fVar = h9f.c;
            p0f p0fVar = this.b;
            h9fVar.getClass();
            z9f a = h9fVar.a(p0fVar.getClass());
            p0f p0fVar2 = this.b;
            ynd yndVar = new ynd();
            txeVar.getClass();
            a.c(p0fVar2, bArr, 0, i, yndVar);
        } catch (h2f e) {
            throw e;
        } catch (IOException e2) {
            lec.g("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw h2f.a();
        }
    }

    public final /* synthetic */ Object clone() {
        l0f l0fVar = (l0f) this.a.d(5);
        l0fVar.a(e());
        return l0fVar;
    }

    public final void d() {
        p0f p0fVar = (p0f) this.b.d(4);
        b(p0fVar, this.b);
        this.b = p0fVar;
    }

    public final p0f e() {
        boolean z = this.c;
        p0f p0fVar = this.b;
        if (z) {
            return p0fVar;
        }
        h9f h9fVar = h9f.c;
        h9fVar.getClass();
        h9fVar.a(p0fVar.getClass()).b(p0fVar);
        this.c = true;
        return this.b;
    }

    public final p0f f() {
        p0f e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                h9f h9fVar = h9f.c;
                h9fVar.getClass();
                z = h9fVar.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new ur2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
