package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class VisionClearcutLogger {
    private final rn2 zza;
    private boolean zzb = true;

    public VisionClearcutLogger(Context context) {
        this.zza = new rn2(context);
    }

    public final void zza(int i, nue nueVar) {
        fdf fdfVar;
        nueVar.getClass();
        try {
            int h = nueVar.h();
            byte[] bArr = new byte[h];
            zbf zbfVar = new zbf(h, bArr);
            sof sofVar = sof.c;
            sofVar.getClass();
            kpf a = sofVar.a(nueVar.getClass());
            hee heeVar = zbfVar.a;
            if (heeVar == null) {
                heeVar = new hee(zbfVar);
            }
            a.d(nueVar, heeVar);
            if (zbfVar.e() != 0) {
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
                    rn2 rn2Var = this.zza;
                    rn2Var.getClass();
                    bh0 bh0Var = new bh0(rn2Var, bArr);
                    ((h5f) bh0Var.e).c = i;
                    bh0Var.d();
                    return;
                }
                mue k = nue.k();
                try {
                    fdf fdfVar2 = fdf.b;
                    if (fdfVar2 == null) {
                        synchronized (fdf.class) {
                            fdfVar = fdf.b;
                            if (fdfVar == null) {
                                fdfVar = aff.a();
                                fdf.b = fdfVar;
                            }
                        }
                        fdfVar2 = fdfVar;
                    }
                    k.c(bArr, h, fdfVar2);
                    String obj = k.toString();
                    if (Log.isLoggable("Vision", 6)) {
                        Log.e("Vision", "Would have logged:\n" + obj);
                    }
                } catch (Exception e) {
                    fgf.a(e, "Parsing error", new Object[0]);
                }
            } catch (Exception e2) {
                vse.a.a(e2);
                fgf.a(e2, "Failed to log", new Object[0]);
            }
        } catch (IOException e3) {
            String name = nue.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e3);
        }
    }
}
