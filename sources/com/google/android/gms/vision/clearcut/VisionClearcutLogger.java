package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class VisionClearcutLogger {
    private final ll2 zza;
    private boolean zzb = true;

    public VisionClearcutLogger(Context context) {
        this.zza = new ll2(context);
    }

    public final void zza(int i, ble bleVar) {
        t3f t3fVar;
        bleVar.getClass();
        try {
            int h = bleVar.h();
            byte[] bArr = new byte[h];
            n2f n2fVar = new n2f(h, bArr);
            iff iffVar = iff.c;
            iffVar.getClass();
            agf a = iffVar.a(bleVar.getClass());
            dgd dgdVar = n2fVar.a;
            if (dgdVar == null) {
                dgdVar = new dgd(n2fVar);
            }
            a.g(bleVar, dgdVar);
            if (n2fVar.e() != 0) {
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
                    ((vve) pf0Var.e).c = i;
                    pf0Var.a();
                    return;
                }
                ale k = ble.k();
                try {
                    t3f t3fVar2 = t3f.b;
                    if (t3fVar2 == null) {
                        synchronized (t3f.class) {
                            t3fVar = t3f.b;
                            if (t3fVar == null) {
                                t3fVar = p5f.a();
                                t3f.b = t3fVar;
                            }
                        }
                        t3fVar2 = t3fVar;
                    }
                    k.c(bArr, h, t3fVar2);
                    String obj = k.toString();
                    if (Log.isLoggable("Vision", 6)) {
                        Log.e("Vision", "Would have logged:\n" + obj);
                    }
                } catch (Exception e) {
                    q5f.a(e, "Parsing error", new Object[0]);
                }
            } catch (Exception e2) {
                jje.a.b(e2);
                q5f.a(e2, "Failed to log", new Object[0]);
            }
        } catch (IOException e3) {
            String name = ble.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e3);
        }
    }
}
