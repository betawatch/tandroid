package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class VisionClearcutLogger {
    private final zk2 zza;
    private boolean zzb = true;

    public VisionClearcutLogger(Context context) {
        this.zza = new zk2(context);
    }

    public final void zza(int i, mfe mfeVar) {
        eye eyeVar;
        mfeVar.getClass();
        try {
            int h = mfeVar.h();
            byte[] bArr = new byte[h];
            ywe yweVar = new ywe(h, bArr);
            s9f s9fVar = s9f.c;
            s9fVar.getClass();
            kaf a = s9fVar.a(mfeVar.getClass());
            uj9 uj9Var = yweVar.a;
            if (uj9Var == null) {
                uj9Var = new uj9(yweVar);
            }
            a.d(mfeVar, uj9Var);
            if (yweVar.e() != 0) {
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
                    zk2 zk2Var = this.zza;
                    zk2Var.getClass();
                    of0 of0Var = new of0(zk2Var, bArr);
                    ((gqe) of0Var.e).c = i;
                    of0Var.a();
                    return;
                }
                lfe k = mfe.k();
                try {
                    eye eyeVar2 = eye.b;
                    if (eyeVar2 == null) {
                        synchronized (eye.class) {
                            eyeVar = eye.b;
                            if (eyeVar == null) {
                                eyeVar = zze.a();
                                eye.b = eyeVar;
                            }
                        }
                        eyeVar2 = eyeVar;
                    }
                    k.c(bArr, h, eyeVar2);
                    String obj = k.toString();
                    if (Log.isLoggable("Vision", 6)) {
                        Log.e("Vision", "Would have logged:\n" + obj);
                    }
                } catch (Exception e) {
                    p0f.a(e, "Parsing error", new Object[0]);
                }
            } catch (Exception e2) {
                ude.a.a(e2);
                p0f.a(e2, "Failed to log", new Object[0]);
            }
        } catch (IOException e3) {
            String name = mfe.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e3);
        }
    }
}
