// default package

import java.io.IOException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class kdf implements Cloneable {
    public final odf a;
    public odf b;
    public boolean c = false;

    public kdf(odf odfVar) {
        this.a = odfVar;
        this.b = (odf) odfVar.d(4);
    }

    public static void b(odf odfVar, odf odfVar2) {
        fmf fmfVar = fmf.c;
        fmfVar.getClass();
        fmfVar.a(odfVar.getClass()).e(odfVar, odfVar2);
    }

    public final void a(odf odfVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, odfVar);
    }

    public final void c(byte[] bArr, int i, saf safVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        try {
            fmf fmfVar = fmf.c;
            odf odfVar = this.b;
            fmfVar.getClass();
            xmf a = fmfVar.a(odfVar.getClass());
            odf odfVar2 = this.b;
            y0e y0eVar = new y0e();
            safVar.getClass();
            a.d(odfVar2, bArr, 0, i, y0eVar);
        } catch (gff e) {
            throw e;
        } catch (IOException e2) {
            nhc.k("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw gff.a();
        }
    }

    public final /* synthetic */ Object clone() {
        kdf kdfVar = (kdf) this.a.d(5);
        kdfVar.a(e());
        return kdfVar;
    }

    public final void d() {
        odf odfVar = (odf) this.b.d(4);
        b(odfVar, this.b);
        this.b = odfVar;
    }

    public final odf e() {
        boolean z = this.c;
        odf odfVar = this.b;
        if (z) {
            return odfVar;
        }
        fmf fmfVar = fmf.c;
        fmfVar.getClass();
        fmfVar.a(odfVar.getClass()).b(odfVar);
        this.c = true;
        return this.b;
    }

    public final odf f() {
        odf e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                fmf fmfVar = fmf.c;
                fmfVar.getClass();
                z = fmfVar.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new pt2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
