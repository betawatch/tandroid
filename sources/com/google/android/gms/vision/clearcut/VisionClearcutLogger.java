package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class VisionClearcutLogger {
    private final kj2 zza;
    private boolean zzb = true;

    public VisionClearcutLogger(Context context) {
        this.zza = new kj2(context);
    }

    public final void zza(int i, ebe ebeVar) {
        yte yteVar;
        ebeVar.getClass();
        try {
            int h = ebeVar.h();
            byte[] bArr = new byte[h];
            sse sseVar = new sse(h, bArr);
            l5f l5fVar = l5f.c;
            l5fVar.getClass();
            d6f a = l5fVar.a(ebeVar.getClass());
            vud vudVar = sseVar.a;
            if (vudVar == null) {
                vudVar = new vud(sseVar);
            }
            a.d(ebeVar, vudVar);
            if (sseVar.e() != 0) {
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
                    kj2 kj2Var = this.zza;
                    kj2Var.getClass();
                    ge0 ge0Var = new ge0(kj2Var, bArr);
                    ((zle) ge0Var.e).c = i;
                    ge0Var.a();
                    return;
                }
                dbe k = ebe.k();
                try {
                    yte yteVar2 = yte.b;
                    if (yteVar2 == null) {
                        synchronized (yte.class) {
                            yteVar = yte.b;
                            if (yteVar == null) {
                                yteVar = tve.a();
                                yte.b = yteVar;
                            }
                        }
                        yteVar2 = yteVar;
                    }
                    k.c(bArr, h, yteVar2);
                    String obj = k.toString();
                    if (Log.isLoggable("Vision", 6)) {
                        Log.e("Vision", "Would have logged:\n" + obj);
                    }
                } catch (Exception e) {
                    qve.a(e, "Parsing error", new Object[0]);
                }
            } catch (Exception e2) {
                m9e.a.a(e2);
                qve.a(e2, "Failed to log", new Object[0]);
            }
        } catch (IOException e3) {
            String name = ebe.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e3);
        }
    }
}
