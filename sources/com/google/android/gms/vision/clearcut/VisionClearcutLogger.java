package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class VisionClearcutLogger {
    private final om2 zza;
    private boolean zzb = true;

    public VisionClearcutLogger(Context context) {
        this.zza = new om2(context);
    }

    public final void zza(int i, yre yreVar) {
        saf safVar;
        yreVar.getClass();
        try {
            int h = yreVar.h();
            byte[] bArr = new byte[h];
            m9f m9fVar = new m9f(h, bArr);
            fmf fmfVar = fmf.c;
            fmfVar.getClass();
            xmf a = fmfVar.a(yreVar.getClass());
            l2f l2fVar = m9fVar.a;
            if (l2fVar == null) {
                l2fVar = new l2f();
                Charset charset = hef.a;
                l2fVar.a = m9fVar;
                m9fVar.a = l2fVar;
            }
            a.c(yreVar, l2fVar);
            if (m9fVar.e() != 0) {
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
                    om2 om2Var = this.zza;
                    om2Var.getClass();
                    ag0 ag0Var = new ag0(om2Var, bArr);
                    ((u2f) ag0Var.e).c = i;
                    ag0Var.d();
                    return;
                }
                xre k = yre.k();
                try {
                    saf safVar2 = saf.b;
                    if (safVar2 == null) {
                        synchronized (saf.class) {
                            safVar = saf.b;
                            if (safVar == null) {
                                safVar = ncf.a();
                                saf.b = safVar;
                            }
                        }
                        safVar2 = safVar;
                    }
                    k.c(bArr, h, safVar2);
                    String obj = k.toString();
                    if (Log.isLoggable("Vision", 6)) {
                        Log.e("Vision", "Would have logged:\n" + obj);
                    }
                } catch (Exception e) {
                    sdf.a(e, "Parsing error", new Object[0]);
                }
            } catch (Exception e2) {
                gqe.a.a(e2);
                sdf.a(e2, "Failed to log", new Object[0]);
            }
        } catch (IOException e3) {
            String name = yre.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e3);
        }
    }
}
