package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class VisionClearcutLogger {
    private final ll2 zza;
    private boolean zzb = true;

    public VisionClearcutLogger(Context context) {
        this.zza = new ll2(context);
    }

    public final void zza(int i, she sheVar) {
        l0f l0fVar;
        sheVar.getClass();
        try {
            int h = sheVar.h();
            byte[] bArr = new byte[h];
            fze fzeVar = new fze(h, bArr);
            zbf zbfVar = zbf.c;
            zbfVar.getClass();
            rcf a = zbfVar.a(sheVar.getClass());
            zid zidVar = fzeVar.a;
            if (zidVar == null) {
                zidVar = new zid(fzeVar);
            }
            a.e(sheVar, zidVar);
            if (fzeVar.e() != 0) {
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
                    ((nse) pf0Var.e).c = i;
                    pf0Var.a();
                    return;
                }
                rhe k = she.k();
                try {
                    l0f l0fVar2 = l0f.b;
                    if (l0fVar2 == null) {
                        synchronized (l0f.class) {
                            l0fVar = l0f.b;
                            if (l0fVar == null) {
                                l0fVar = g2f.a();
                                l0f.b = l0fVar;
                            }
                        }
                        l0fVar2 = l0fVar;
                    }
                    k.c(bArr, h, l0fVar2);
                    String obj = k.toString();
                    if (Log.isLoggable("Vision", 6)) {
                        Log.e("Vision", "Would have logged:\n" + obj);
                    }
                } catch (Exception e) {
                    x2f.a(e, "Parsing error", new Object[0]);
                }
            } catch (Exception e2) {
                age.a.a(e2);
                x2f.a(e2, "Failed to log", new Object[0]);
            }
        } catch (IOException e3) {
            String name = she.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e3);
        }
    }
}
