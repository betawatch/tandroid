package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class VisionClearcutLogger {
    private final ik2 zza;
    private boolean zzb = true;

    public VisionClearcutLogger(Context context) {
        this.zza = new ik2(context);
    }

    public final void zza(int i, y9e y9eVar) {
        rse rseVar;
        y9eVar.getClass();
        try {
            int h = y9eVar.h();
            byte[] bArr = new byte[h];
            lre lreVar = new lre(h, bArr);
            f4f f4fVar = f4f.c;
            f4fVar.getClass();
            x4f a = f4fVar.a(y9eVar.getClass());
            ptd ptdVar = lreVar.a;
            if (ptdVar == null) {
                ptdVar = new ptd(lreVar);
            }
            a.d(y9eVar, ptdVar);
            if (lreVar.e() != 0) {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            if (i < 0 || i > 3) {
                Object[] objArr = {Integer.valueOf(i)};
                if (Log.isLoggable("Vision", 4)) {
                    Log.i("Vision", String.format("Illegal event code: %d", objArr));
                    return;
                }
                return;
            }
            try {
                if (this.zzb) {
                    ik2 ik2Var = this.zza;
                    ik2Var.getClass();
                    gf0 gf0Var = new gf0(ik2Var, bArr);
                    ((tke) gf0Var.e).c = i;
                    gf0Var.a();
                    return;
                }
                x9e k = y9e.k();
                try {
                    rse rseVar2 = rse.b;
                    if (rseVar2 == null) {
                        synchronized (rse.class) {
                            rseVar = rse.b;
                            if (rseVar == null) {
                                rseVar = mue.a();
                                rse.b = rseVar;
                            }
                        }
                        rseVar2 = rseVar;
                    }
                    k.c(bArr, h, rseVar2);
                    String obj = k.toString();
                    if (Log.isLoggable("Vision", 6)) {
                        Log.e("Vision", "Would have logged:\n" + obj);
                    }
                } catch (Exception e) {
                    gue.a(e, "Parsing error", new Object[0]);
                }
            } catch (Exception e2) {
                g8e.a.a(e2);
                gue.a(e2, "Failed to log", new Object[0]);
            }
        } catch (IOException e3) {
            String name = y9e.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e3);
        }
    }
}
