// default package

import java.io.IOException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class gjh extends g4h {
    private static final gjh zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private glh zzh;
    private int zzi;

    static {
        gjh gjhVar = new gjh();
        zzb = gjhVar;
        g4h.k(gjh.class, gjhVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [cdh] */
    /* JADX WARN: Type inference failed for: r2v1, types: [g4h, java.lang.Object] */
    public static gjh n(byte[] bArr, rzg rzgVar) {
        gjh gjhVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            ?? r2 = (g4h) gjhVar.d(4);
            try {
                ?? a = kch.c.a(r2.getClass());
                js6 js6Var = new js6();
                rzgVar.getClass();
                a.b(r2, bArr, 0, length, js6Var);
                a.zzf(r2);
                gjhVar = r2;
            } catch (x5h e) {
                throw e;
            } catch (IOException e2) {
                if (e2.getCause() instanceof x5h) {
                    throw ((x5h) e2.getCause());
                }
                throw new x5h(e2.getMessage(), e2);
            } catch (IndexOutOfBoundsException unused) {
                i1g.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (wfh e3) {
                i1g.l(e3.getMessage());
                return null;
            }
        }
        if (gjhVar == null || g4h.c(gjhVar, true)) {
            return gjhVar;
        }
        i1g.l(new wfh().getMessage());
        return null;
    }

    public static void p(gjh gjhVar, emh emhVar) {
        gjhVar.zzi = emhVar.a;
        gjhVar.zzd |= 4;
    }

    public static /* synthetic */ void q(gjh gjhVar, glh glhVar) {
        gjhVar.zzh = glhVar;
        gjhVar.zzd |= 2;
    }

    public static /* synthetic */ void r(gjh gjhVar, gqh gqhVar) {
        gjhVar.zzf = gqhVar;
        gjhVar.zze = 7;
    }

    public static /* synthetic */ void s(gjh gjhVar, eth ethVar) {
        gjhVar.zzf = ethVar;
        gjhVar.zze = 6;
    }

    public static /* synthetic */ void t(gjh gjhVar, int i) {
        gjhVar.zzg = i - 1;
        gjhVar.zzd |= 1;
    }

    public static uih u() {
        return (uih) zzb.f();
    }

    @Override // g4h
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wch(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", btg.c, "zzh", moh.class, "zzi", btg.e, eth.class, gqh.class});
        }
        if (i2 == 3) {
            return new gjh();
        }
        if (i2 == 4) {
            return new uih(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final gqh o() {
        return this.zze == 7 ? (gqh) this.zzf : gqh.o();
    }
}
