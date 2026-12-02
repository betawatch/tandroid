package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public class VisionClearcutLogger {
    private final dk2 zza;
    private boolean zzb = true;

    public VisionClearcutLogger(Context context) {
        this.zza = new dk2(context);
    }

    public final void zza(int i, hce hceVar) {
        bve bveVar;
        hceVar.getClass();
        try {
            int h = hceVar.h();
            byte[] bArr = new byte[h];
            vte vteVar = new vte(h, bArr);
            o6f o6fVar = o6f.c;
            o6fVar.getClass();
            g7f a = o6fVar.a(hceVar.getClass());
            zed zedVar = vteVar.a;
            if (zedVar == null) {
                zedVar = new zed(vteVar);
            }
            a.e(hceVar, zedVar);
            if (vteVar.e() != 0) {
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
                    dk2 dk2Var = this.zza;
                    dk2Var.getClass();
                    qe0 qe0Var = new qe0(dk2Var, bArr);
                    ((cne) qe0Var.e).c = i;
                    qe0Var.a();
                    return;
                }
                gce k = hce.k();
                try {
                    bve bveVar2 = bve.b;
                    if (bveVar2 == null) {
                        synchronized (bve.class) {
                            bveVar = bve.b;
                            if (bveVar == null) {
                                bveVar = wwe.a();
                                bve.b = bveVar;
                            }
                        }
                        bveVar2 = bveVar;
                    }
                    k.c(bArr, h, bveVar2);
                    String obj = k.toString();
                    if (Log.isLoggable("Vision", 6)) {
                        Log.e("Vision", "Would have logged:\n" + obj);
                    }
                } catch (Exception e) {
                    xwe.a(e, "Parsing error", new Object[0]);
                }
            } catch (Exception e2) {
                pae.a.a(e2);
                xwe.a(e2, "Failed to log", new Object[0]);
            }
        } catch (IOException e3) {
            String name = hce.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e3);
        }
    }
}
