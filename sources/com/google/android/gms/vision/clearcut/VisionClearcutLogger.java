package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class VisionClearcutLogger {
    private final qk2 zza;
    private boolean zzb = true;

    public VisionClearcutLogger(Context context) {
        this.zza = new qk2(context);
    }

    public final void zza(int i, gde gdeVar) {
        zve zveVar;
        gdeVar.getClass();
        try {
            int h = gdeVar.h();
            byte[] bArr = new byte[h];
            tue tueVar = new tue(h, bArr);
            n7f n7fVar = n7f.c;
            n7fVar.getClass();
            f8f a = n7fVar.a(gdeVar.getClass());
            yc9 yc9Var = tueVar.a;
            if (yc9Var == null) {
                yc9Var = new yc9(tueVar);
            }
            a.d(gdeVar, yc9Var);
            if (tueVar.e() != 0) {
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
                    qk2 qk2Var = this.zza;
                    qk2Var.getClass();
                    df0 df0Var = new df0(qk2Var, bArr);
                    ((boe) df0Var.e).c = i;
                    df0Var.a();
                    return;
                }
                fde k = gde.k();
                try {
                    zve zveVar2 = zve.b;
                    if (zveVar2 == null) {
                        synchronized (zve.class) {
                            zveVar = zve.b;
                            if (zveVar == null) {
                                zveVar = uxe.a();
                                zve.b = zveVar;
                            }
                        }
                        zveVar2 = zveVar;
                    }
                    k.c(bArr, h, zveVar2);
                    String obj = k.toString();
                    if (Log.isLoggable("Vision", 6)) {
                        Log.e("Vision", "Would have logged:\n" + obj);
                    }
                } catch (Exception e) {
                    vxe.a(e, "Parsing error", new Object[0]);
                }
            } catch (Exception e2) {
                obe.a.a(e2);
                vxe.a(e2, "Failed to log", new Object[0]);
            }
        } catch (IOException e3) {
            String name = gde.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e3);
        }
    }
}
