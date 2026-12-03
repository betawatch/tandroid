package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public class VisionClearcutLogger {
    private final rk2 zza;
    private boolean zzb = true;

    public VisionClearcutLogger(Context context) {
        this.zza = new rk2(context);
    }

    public final void zza(int i, fde fdeVar) {
        yve yveVar;
        fdeVar.getClass();
        try {
            int h = fdeVar.h();
            byte[] bArr = new byte[h];
            sue sueVar = new sue(h, bArr);
            m7f m7fVar = m7f.c;
            m7fVar.getClass();
            e8f a = m7fVar.a(fdeVar.getClass());
            yc9 yc9Var = sueVar.a;
            if (yc9Var == null) {
                yc9Var = new yc9(sueVar);
            }
            a.d(fdeVar, yc9Var);
            if (sueVar.e() != 0) {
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
                    rk2 rk2Var = this.zza;
                    rk2Var.getClass();
                    ef0 ef0Var = new ef0(rk2Var, bArr);
                    ((aoe) ef0Var.e).c = i;
                    ef0Var.a();
                    return;
                }
                ede k = fde.k();
                try {
                    yve yveVar2 = yve.b;
                    if (yveVar2 == null) {
                        synchronized (yve.class) {
                            yveVar = yve.b;
                            if (yveVar == null) {
                                yveVar = txe.a();
                                yve.b = yveVar;
                            }
                        }
                        yveVar2 = yveVar;
                    }
                    k.c(bArr, h, yveVar2);
                    String obj = k.toString();
                    if (Log.isLoggable("Vision", 6)) {
                        Log.e("Vision", "Would have logged:\n" + obj);
                    }
                } catch (Exception e) {
                    uxe.a(e, "Parsing error", new Object[0]);
                }
            } catch (Exception e2) {
                nbe.a.a(e2);
                uxe.a(e2, "Failed to log", new Object[0]);
            }
        } catch (IOException e3) {
            String name = fde.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e3);
        }
    }
}
