// default package

import java.io.IOException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class oxg implements Cloneable {
    public final sxg a;
    public sxg b;
    public boolean c = false;

    public oxg(sxg sxgVar) {
        this.a = sxgVar;
        this.b = (sxg) sxgVar.d(4);
    }

    public static void b(sxg sxgVar, sxg sxgVar2) {
        k6h k6hVar = k6h.c;
        k6hVar.getClass();
        k6hVar.a(sxgVar.getClass()).d(sxgVar, sxgVar2);
    }

    public final void a(sxg sxgVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, sxgVar);
    }

    public final void c(byte[] bArr, int i, wug wugVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        try {
            k6h k6hVar = k6h.c;
            sxg sxgVar = this.b;
            k6hVar.getClass();
            c7h a = k6hVar.a(sxgVar.getClass());
            sxg sxgVar2 = this.b;
            elf elfVar = new elf();
            wugVar.getClass();
            a.c(sxgVar2, bArr, 0, i, elfVar);
        } catch (kzg e) {
            throw e;
        } catch (IOException e2) {
            mvd.h("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw kzg.a();
        }
    }

    public final /* synthetic */ Object clone() {
        oxg oxgVar = (oxg) this.a.d(5);
        oxgVar.a(e());
        return oxgVar;
    }

    public final void d() {
        sxg sxgVar = (sxg) this.b.d(4);
        b(sxgVar, this.b);
        this.b = sxgVar;
    }

    public final sxg e() {
        boolean z = this.c;
        sxg sxgVar = this.b;
        if (z) {
            return sxgVar;
        }
        k6h k6hVar = k6h.c;
        k6hVar.getClass();
        k6hVar.a(sxgVar.getClass()).b(sxgVar);
        this.c = true;
        return this.b;
    }

    public final sxg f() {
        sxg e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                k6h k6hVar = k6h.c;
                k6hVar.getClass();
                z = k6hVar.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new ju2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
