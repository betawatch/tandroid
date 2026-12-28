// default package

import java.io.IOException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class kph implements Cloneable {
    public final oph a;
    public oph b;
    public boolean c = false;

    public kph(oph ophVar) {
        this.a = ophVar;
        this.b = (oph) ophVar.d(4);
    }

    public static void b(oph ophVar, oph ophVar2) {
        gyh gyhVar = gyh.c;
        gyhVar.getClass();
        gyhVar.a(ophVar.getClass()).e(ophVar, ophVar2);
    }

    public final void a(oph ophVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, ophVar);
    }

    public final void c(byte[] bArr, int i, smh smhVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        try {
            gyh gyhVar = gyh.c;
            oph ophVar = this.b;
            gyhVar.getClass();
            zyh a = gyhVar.a(ophVar.getClass());
            oph ophVar2 = this.b;
            bdg bdgVar = new bdg();
            smhVar.getClass();
            a.c(ophVar2, bArr, 0, i, bdgVar);
        } catch (hrh e) {
            throw e;
        } catch (IOException e2) {
            wte.i("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw hrh.a();
        }
    }

    public final /* synthetic */ Object clone() {
        kph kphVar = (kph) this.a.d(5);
        kphVar.a(e());
        return kphVar;
    }

    public final void d() {
        oph ophVar = (oph) this.b.d(4);
        b(ophVar, this.b);
        this.b = ophVar;
    }

    public final oph e() {
        boolean z = this.c;
        oph ophVar = this.b;
        if (z) {
            return ophVar;
        }
        gyh gyhVar = gyh.c;
        gyhVar.getClass();
        gyhVar.a(ophVar.getClass()).b(ophVar);
        this.c = true;
        return this.b;
    }

    public final oph f() {
        oph e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                gyh gyhVar = gyh.c;
                gyhVar.getClass();
                z = gyhVar.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new vr2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
