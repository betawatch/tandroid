package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class VisionClearcutLogger {
    private final ll2 zza;
    private boolean zzb = true;

    public VisionClearcutLogger(Context context) {
        this.zza = new ll2(context);
    }

    public final void zza(int i, ohe oheVar) {
        h0f h0fVar;
        oheVar.getClass();
        try {
            int h = oheVar.h();
            byte[] bArr = new byte[h];
            bze bzeVar = new bze(h, bArr);
            vbf vbfVar = vbf.c;
            vbfVar.getClass();
            ncf a = vbfVar.a(oheVar.getClass());
            vid vidVar = bzeVar.a;
            if (vidVar == null) {
                vidVar = new vid(bzeVar);
            }
            a.e(oheVar, vidVar);
            if (bzeVar.e() != 0) {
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
                    ((jse) pf0Var.e).c = i;
                    pf0Var.a();
                    return;
                }
                nhe k = ohe.k();
                try {
                    h0f h0fVar2 = h0f.b;
                    if (h0fVar2 == null) {
                        synchronized (h0f.class) {
                            h0fVar = h0f.b;
                            if (h0fVar == null) {
                                h0fVar = c2f.a();
                                h0f.b = h0fVar;
                            }
                        }
                        h0fVar2 = h0fVar;
                    }
                    k.c(bArr, h, h0fVar2);
                    String obj = k.toString();
                    if (Log.isLoggable("Vision", 6)) {
                        Log.e("Vision", "Would have logged:\n" + obj);
                    }
                } catch (Exception e) {
                    t2f.a(e, "Parsing error", new Object[0]);
                }
            } catch (Exception e2) {
                wfe.a.a(e2);
                t2f.a(e2, "Failed to log", new Object[0]);
            }
        } catch (IOException e3) {
            String name = ohe.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e3);
        }
    }
}
