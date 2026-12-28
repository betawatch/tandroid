package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class VisionClearcutLogger {
    private final tk2 zza;
    private boolean zzb = true;

    public VisionClearcutLogger(Context context) {
        this.zza = new tk2(context);
    }

    public final void zza(int i, b4h b4hVar) {
        smh smhVar;
        b4hVar.getClass();
        try {
            int h = b4hVar.h();
            byte[] bArr = new byte[h];
            mlh mlhVar = new mlh(h, bArr);
            gyh gyhVar = gyh.c;
            gyhVar.getClass();
            zyh a = gyhVar.a(b4hVar.getClass());
            afe afeVar = mlhVar.a;
            if (afeVar == null) {
                afeVar = new afe(mlhVar);
            }
            a.d(b4hVar, afeVar);
            if (mlhVar.e() != 0) {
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
                    tk2 tk2Var = this.zza;
                    tk2Var.getClass();
                    fg0 fg0Var = new fg0(tk2Var, bArr);
                    ((ueh) fg0Var.e).c = i;
                    fg0Var.d();
                    return;
                }
                a4h k = b4h.k();
                try {
                    smh smhVar2 = smh.b;
                    if (smhVar2 == null) {
                        synchronized (smh.class) {
                            smhVar = smh.b;
                            if (smhVar == null) {
                                smhVar = noh.a();
                                smh.b = smhVar;
                            }
                        }
                        smhVar2 = smhVar;
                    }
                    k.c(bArr, h, smhVar2);
                    String obj = k.toString();
                    if (Log.isLoggable("Vision", 6)) {
                        Log.e("Vision", "Would have logged:\n" + obj);
                    }
                } catch (Exception e) {
                    dqh.a(e, "Parsing error", new Object[0]);
                }
            } catch (Exception e2) {
                j2h.a.a(e2);
                dqh.a(e2, "Failed to log", new Object[0]);
            }
        } catch (IOException e3) {
            String name = b4h.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e3);
        }
    }
}
