package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class VisionClearcutLogger {
    private final pn2 zza;
    private boolean zzb = true;

    public VisionClearcutLogger(Context context) {
        this.zza = new pn2(context);
    }

    public final void zza(int i, ete eteVar) {
        wbf wbfVar;
        eteVar.getClass();
        try {
            int h = eteVar.h();
            byte[] bArr = new byte[h];
            qaf qafVar = new qaf(h, bArr);
            jnf jnfVar = jnf.c;
            jnfVar.getClass();
            bof a = jnfVar.a(eteVar.getClass());
            yce yceVar = qafVar.a;
            if (yceVar == null) {
                yceVar = new yce(qafVar);
            }
            a.d(eteVar, yceVar);
            if (qafVar.e() != 0) {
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
                    pn2 pn2Var = this.zza;
                    pn2Var.getClass();
                    bh0 bh0Var = new bh0(pn2Var, bArr);
                    ((y3f) bh0Var.e).c = i;
                    bh0Var.d();
                    return;
                }
                dte k = ete.k();
                try {
                    wbf wbfVar2 = wbf.b;
                    if (wbfVar2 == null) {
                        synchronized (wbf.class) {
                            wbfVar = wbf.b;
                            if (wbfVar == null) {
                                wbfVar = rdf.a();
                                wbf.b = wbfVar;
                            }
                        }
                        wbfVar2 = wbfVar;
                    }
                    k.c(bArr, h, wbfVar2);
                    String obj = k.toString();
                    if (Log.isLoggable("Vision", 6)) {
                        Log.e("Vision", "Would have logged:\n" + obj);
                    }
                } catch (Exception e) {
                    xef.a(e, "Parsing error", new Object[0]);
                }
            } catch (Exception e2) {
                mre.a.a(e2);
                xef.a(e2, "Failed to log", new Object[0]);
            }
        } catch (IOException e3) {
            String name = ete.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e3);
        }
    }
}
