package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class VisionClearcutLogger {
    private final jj2 zza;
    private boolean zzb = true;

    public VisionClearcutLogger(Context context) {
        this.zza = new jj2(context);
    }

    public final void zza(int i, k9e k9eVar) {
        fse fseVar;
        k9eVar.getClass();
        try {
            int h = k9eVar.h();
            byte[] bArr = new byte[h];
            zqe zqeVar = new zqe(h, bArr);
            t3f t3fVar = t3f.c;
            t3fVar.getClass();
            l4f a = t3fVar.a(k9eVar.getClass());
            dcd dcdVar = zqeVar.a;
            if (dcdVar == null) {
                dcdVar = new dcd(zqeVar);
            }
            a.e(k9eVar, dcdVar);
            if (zqeVar.e() != 0) {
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
                    jj2 jj2Var = this.zza;
                    jj2Var.getClass();
                    ge0 ge0Var = new ge0(jj2Var, bArr);
                    ((hke) ge0Var.e).c = i;
                    ge0Var.a();
                    return;
                }
                j9e k = k9e.k();
                try {
                    fse fseVar2 = fse.b;
                    if (fseVar2 == null) {
                        synchronized (fse.class) {
                            fseVar = fse.b;
                            if (fseVar == null) {
                                fseVar = aue.a();
                                fse.b = fseVar;
                            }
                        }
                        fseVar2 = fseVar;
                    }
                    k.c(bArr, h, fseVar2);
                    String obj = k.toString();
                    if (Log.isLoggable("Vision", 6)) {
                        Log.e("Vision", "Would have logged:\n" + obj);
                    }
                } catch (Exception e) {
                    qte.a(e, "Parsing error", new Object[0]);
                }
            } catch (Exception e2) {
                s7e.a.a(e2);
                qte.a(e2, "Failed to log", new Object[0]);
            }
        } catch (IOException e3) {
            String name = k9e.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e3);
        }
    }
}
