package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class VisionClearcutLogger {
    private final ij2 zza;
    private boolean zzb = true;

    public VisionClearcutLogger(Context context) {
        this.zza = new ij2(context);
    }

    public final void zza(int i, jfh jfhVar) {
        ayh ayhVar;
        jfhVar.getClass();
        try {
            int h = jfhVar.h();
            byte[] bArr = new byte[h];
            uwh uwhVar = new uwh(h, bArr);
            o9i o9iVar = o9i.c;
            o9iVar.getClass();
            gai a = o9iVar.a(jfhVar.getClass());
            kig kigVar = uwhVar.a;
            if (kigVar == null) {
                kigVar = new kig(uwhVar);
            }
            a.e(jfhVar, kigVar);
            if (uwhVar.e() != 0) {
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
                    ij2 ij2Var = this.zza;
                    ij2Var.getClass();
                    zf0 zf0Var = new zf0(ij2Var, bArr);
                    ((cqh) zf0Var.e).c = i;
                    zf0Var.d();
                    return;
                }
                ifh k = jfh.k();
                try {
                    ayh ayhVar2 = ayh.b;
                    if (ayhVar2 == null) {
                        synchronized (ayh.class) {
                            ayhVar = ayh.b;
                            if (ayhVar == null) {
                                ayhVar = vzh.a();
                                ayh.b = ayhVar;
                            }
                        }
                        ayhVar2 = ayhVar;
                    }
                    k.c(bArr, h, ayhVar2);
                    String obj = k.toString();
                    if (Log.isLoggable("Vision", 6)) {
                        Log.e("Vision", "Would have logged:\n" + obj);
                    }
                } catch (Exception e) {
                    a2i.a(e, "Parsing error", new Object[0]);
                }
            } catch (Exception e2) {
                rdh.a.a(e2);
                a2i.a(e2, "Failed to log", new Object[0]);
            }
        } catch (IOException e3) {
            String name = jfh.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e3);
        }
    }
}
