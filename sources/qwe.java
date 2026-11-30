// default package

import java.io.IOException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class qwe implements Cloneable {
    public final uwe a;
    public uwe b;
    public boolean c = false;

    public qwe(uwe uweVar) {
        this.a = uweVar;
        this.b = (uwe) uweVar.d(4);
    }

    public static void b(uwe uweVar, uwe uweVar2) {
        l5f l5fVar = l5f.c;
        l5fVar.getClass();
        l5fVar.a(uweVar.getClass()).e(uweVar, uweVar2);
    }

    public final void a(uwe uweVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        b(this.b, uweVar);
    }

    public final void c(byte[] bArr, int i, yte yteVar) {
        if (this.c) {
            d();
            this.c = false;
        }
        try {
            l5f l5fVar = l5f.c;
            uwe uweVar = this.b;
            l5fVar.getClass();
            d6f a = l5fVar.a(uweVar.getClass());
            uwe uweVar2 = this.b;
            akd akdVar = new akd();
            yteVar.getClass();
            a.c(uweVar2, bArr, 0, i, akdVar);
        } catch (mye e) {
            throw e;
        } catch (IOException e2) {
            fhc.g("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw mye.a();
        }
    }

    public final /* synthetic */ Object clone() {
        qwe qweVar = (qwe) this.a.d(5);
        qweVar.a(e());
        return qweVar;
    }

    public final void d() {
        uwe uweVar = (uwe) this.b.d(4);
        b(uweVar, this.b);
        this.b = uweVar;
    }

    public final uwe e() {
        boolean z = this.c;
        uwe uweVar = this.b;
        if (z) {
            return uweVar;
        }
        l5f l5fVar = l5f.c;
        l5fVar.getClass();
        l5fVar.a(uweVar.getClass()).b(uweVar);
        this.c = true;
        return this.b;
    }

    public final uwe f() {
        uwe e = e();
        boolean z = true;
        byte byteValue = ((Byte) e.d(1)).byteValue();
        if (byteValue != 1) {
            if (byteValue == 0) {
                z = false;
            } else {
                l5f l5fVar = l5f.c;
                l5fVar.getClass();
                z = l5fVar.a(e.getClass()).a(e);
                e.d(2);
            }
        }
        if (z) {
            return e;
        }
        throw new jq2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}
