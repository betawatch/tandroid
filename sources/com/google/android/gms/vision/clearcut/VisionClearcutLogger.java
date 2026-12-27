package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class VisionClearcutLogger {
    private final in2 zza;
    private boolean zzb = true;

    public VisionClearcutLogger(Context context) {
        this.zza = new in2(context);
    }

    public final void zza(int i, ecg ecgVar) {
        wug wugVar;
        ecgVar.getClass();
        try {
            int h = ecgVar.h();
            byte[] bArr = new byte[h];
            qtg qtgVar = new qtg(h, bArr);
            k6h k6hVar = k6h.c;
            k6hVar.getClass();
            c7h a = k6hVar.a(ecgVar.getClass());
            eff effVar = qtgVar.a;
            if (effVar == null) {
                effVar = new eff(qtgVar);
            }
            a.e(ecgVar, effVar);
            if (qtgVar.e() != 0) {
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
                    in2 in2Var = this.zza;
                    in2Var.getClass();
                    yg0 yg0Var = new yg0(in2Var, bArr);
                    ((ymg) yg0Var.e).c = i;
                    yg0Var.d();
                    return;
                }
                dcg k = ecg.k();
                try {
                    wug wugVar2 = wug.b;
                    if (wugVar2 == null) {
                        synchronized (wug.class) {
                            wugVar = wug.b;
                            if (wugVar == null) {
                                wugVar = rwg.a();
                                wug.b = wugVar;
                            }
                        }
                        wugVar2 = wugVar;
                    }
                    k.c(bArr, h, wugVar2);
                    String obj = k.toString();
                    if (Log.isLoggable("Vision", 6)) {
                        Log.e("Vision", "Would have logged:\n" + obj);
                    }
                } catch (Exception e) {
                    yxg.a(e, "Parsing error", new Object[0]);
                }
            } catch (Exception e2) {
                mag.a.a(e2);
                yxg.a(e2, "Failed to log", new Object[0]);
            }
        } catch (IOException e3) {
            String name = ecg.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e3);
        }
    }
}
