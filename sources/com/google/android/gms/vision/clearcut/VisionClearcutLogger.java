package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class VisionClearcutLogger {
    private final uk2 zza;
    private boolean zzb = true;

    public VisionClearcutLogger(Context context) {
        this.zza = new uk2(context);
    }

    public final void zza(int i, v7h v7hVar) {
        mqh mqhVar;
        v7hVar.getClass();
        try {
            int h = v7hVar.h();
            byte[] bArr = new byte[h];
            gph gphVar = new gph(h, bArr);
            z1i z1iVar = z1i.c;
            z1iVar.getClass();
            s2i a = z1iVar.a(v7hVar.getClass());
            whe wheVar = gphVar.a;
            if (wheVar == null) {
                wheVar = new whe(gphVar);
            }
            a.d(v7hVar, wheVar);
            if (gphVar.e() != 0) {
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
                    uk2 uk2Var = this.zza;
                    uk2Var.getClass();
                    fg0 fg0Var = new fg0(uk2Var, bArr);
                    ((oih) fg0Var.e).c = i;
                    fg0Var.d();
                    return;
                }
                u7h k = v7h.k();
                try {
                    mqh mqhVar2 = mqh.b;
                    if (mqhVar2 == null) {
                        synchronized (mqh.class) {
                            mqhVar = mqh.b;
                            if (mqhVar == null) {
                                mqhVar = hsh.a();
                                mqh.b = mqhVar;
                            }
                        }
                        mqhVar2 = mqhVar;
                    }
                    k.c(bArr, h, mqhVar2);
                    String obj = k.toString();
                    if (Log.isLoggable("Vision", 6)) {
                        Log.e("Vision", "Would have logged:\n" + obj);
                    }
                } catch (Exception e) {
                    xth.a(e, "Parsing error", new Object[0]);
                }
            } catch (Exception e2) {
                d6h.a.a(e2);
                xth.a(e2, "Failed to log", new Object[0]);
            }
        } catch (IOException e3) {
            String name = v7h.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e3);
        }
    }
}
