// default package

import java.io.IOException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class l0i implements Cloneable {
    public final p0i a;
    public p0i b;
    public boolean c = false;

    public l0i(p0i p0iVar) {
        this.a = p0iVar;
        this.b = (p0i) p0iVar.d(4);
    }

    public static void b(p0i p0iVar, p0i p0iVar2) {
        i9i i9iVar = i9i.c;
        i9iVar.getClass();
        i9iVar.a(p0iVar.getClass()).e(p0iVar, p0iVar2);
    }

    public final void a(p0i p0iVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, p0iVar);
    }

    public final void c(byte[] bArr, int i, txh txhVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        try {
            i9i i9iVar = i9i.c;
            p0i p0iVar = this.b;
            i9iVar.getClass();
            aai a = i9iVar.a(p0iVar.getClass());
            p0i p0iVar2 = this.b;
            fog fogVar = new fog();
            txhVar.getClass();
            a.c(p0iVar2, bArr, 0, i, fogVar);
        } catch (i2i e) {
            throw e;
        } catch (IOException e2) {
            o7f.g("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw i2i.a();
        }
    }

    public final /* synthetic */ Object clone() {
        l0i l0iVar = (l0i) this.a.d(5);
        l0iVar.a(e());
        return l0iVar;
    }

    public final void d() {
        p0i p0iVar = (p0i) this.b.d(4);
        b(p0iVar, this.b);
        this.b = p0iVar;
    }

    public final p0i e() {
        boolean z = this.c;
        p0i p0iVar = this.b;
        if (z) {
            return p0iVar;
        }
        i9i i9iVar = i9i.c;
        i9iVar.getClass();
        i9iVar.a(p0iVar.getClass()).b(p0iVar);
        this.c = true;
        return this.b;
    }

    public final p0i f() {
        p0i e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                i9i i9iVar = i9i.c;
                i9iVar.getClass();
                z = i9iVar.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new kp2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
