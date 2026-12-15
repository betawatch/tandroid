// default package

import java.io.IOException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class b3f implements Cloneable {
    public final f3f a;
    public f3f b;
    public boolean c = false;

    public b3f(f3f f3fVar) {
        this.a = f3fVar;
        this.b = (f3f) f3fVar.d(4);
    }

    public static void b(f3f f3fVar, f3f f3fVar2) {
        xbf xbfVar = xbf.c;
        xbfVar.getClass();
        xbfVar.a(f3fVar.getClass()).d(f3fVar, f3fVar2);
    }

    public final void a(f3f f3fVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, f3fVar);
    }

    public final void c(byte[] bArr, int i, j0f j0fVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        try {
            xbf xbfVar = xbf.c;
            f3f f3fVar = this.b;
            xbfVar.getClass();
            pcf a = xbfVar.a(f3fVar.getClass());
            f3f f3fVar2 = this.b;
            oqd oqdVar = new oqd();
            j0fVar.getClass();
            a.c(f3fVar2, bArr, 0, i, oqdVar);
        } catch (x4f e) {
            throw e;
        } catch (IOException e2) {
            pfc.h("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw x4f.a();
        }
    }

    public final /* synthetic */ Object clone() {
        b3f b3fVar = (b3f) this.a.d(5);
        b3fVar.a(e());
        return b3fVar;
    }

    public final void d() {
        f3f f3fVar = (f3f) this.b.d(4);
        b(f3fVar, this.b);
        this.b = f3fVar;
    }

    public final f3f e() {
        boolean z = this.c;
        f3f f3fVar = this.b;
        if (z) {
            return f3fVar;
        }
        xbf xbfVar = xbf.c;
        xbfVar.getClass();
        xbfVar.a(f3fVar.getClass()).b(f3fVar);
        this.c = true;
        return this.b;
    }

    public final f3f f() {
        f3f e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                xbf xbfVar = xbf.c;
                xbfVar.getClass();
                z = xbfVar.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new ks2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
