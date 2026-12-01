package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class VisionClearcutLogger {
    private final dk2 zza;
    private boolean zzb = true;

    public VisionClearcutLogger(Context context) {
        this.zza = new dk2(context);
    }

    public final void zza(int i, gce gceVar) {
        ave aveVar;
        gceVar.getClass();
        try {
            int h = gceVar.h();
            byte[] bArr = new byte[h];
            ute uteVar = new ute(h, bArr);
            n6f n6fVar = n6f.c;
            n6fVar.getClass();
            f7f a = n6fVar.a(gceVar.getClass());
            yed yedVar = uteVar.a;
            if (yedVar == null) {
                yedVar = new yed(uteVar);
            }
            a.e(gceVar, yedVar);
            if (uteVar.e() != 0) {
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
                    ((bne) qe0Var.e).c = i;
                    qe0Var.a();
                    return;
                }
                fce k = gce.k();
                try {
                    ave aveVar2 = ave.b;
                    if (aveVar2 == null) {
                        synchronized (ave.class) {
                            aveVar = ave.b;
                            if (aveVar == null) {
                                aveVar = vwe.a();
                                ave.b = aveVar;
                            }
                        }
                        aveVar2 = aveVar;
                    }
                    k.c(bArr, h, aveVar2);
                    String obj = k.toString();
                    if (Log.isLoggable("Vision", 6)) {
                        Log.e("Vision", "Would have logged:\n" + obj);
                    }
                } catch (Exception e) {
                    wwe.a(e, "Parsing error", new Object[0]);
                }
            } catch (Exception e2) {
                oae.a.a(e2);
                wwe.a(e2, "Failed to log", new Object[0]);
            }
        } catch (IOException e3) {
            String name = gce.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e3);
        }
    }
}
