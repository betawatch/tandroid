package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class VisionClearcutLogger {
    private final ll2 zza;
    private boolean zzb = true;

    public VisionClearcutLogger(Context context) {
        this.zza = new ll2(context);
    }

    public final void zza(int i, qhe qheVar) {
        j0f j0fVar;
        qheVar.getClass();
        try {
            int h = qheVar.h();
            byte[] bArr = new byte[h];
            dze dzeVar = new dze(h, bArr);
            xbf xbfVar = xbf.c;
            xbfVar.getClass();
            pcf a = xbfVar.a(qheVar.getClass());
            xid xidVar = dzeVar.a;
            if (xidVar == null) {
                xidVar = new xid(dzeVar);
            }
            a.e(qheVar, xidVar);
            if (dzeVar.e() != 0) {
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
                    ll2 ll2Var = this.zza;
                    ll2Var.getClass();
                    pf0 pf0Var = new pf0(ll2Var, bArr);
                    ((lse) pf0Var.e).c = i;
                    pf0Var.a();
                    return;
                }
                phe k = qhe.k();
                try {
                    j0f j0fVar2 = j0f.b;
                    if (j0fVar2 == null) {
                        synchronized (j0f.class) {
                            j0fVar = j0f.b;
                            if (j0fVar == null) {
                                j0fVar = e2f.a();
                                j0f.b = j0fVar;
                            }
                        }
                        j0fVar2 = j0fVar;
                    }
                    k.c(bArr, h, j0fVar2);
                    String obj = k.toString();
                    if (Log.isLoggable("Vision", 6)) {
                        Log.e("Vision", "Would have logged:\n" + obj);
                    }
                } catch (Exception e) {
                    v2f.a(e, "Parsing error", new Object[0]);
                }
            } catch (Exception e2) {
                yfe.a.a(e2);
                v2f.a(e2, "Failed to log", new Object[0]);
            }
        } catch (IOException e3) {
            String name = qhe.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e3);
        }
    }
}
