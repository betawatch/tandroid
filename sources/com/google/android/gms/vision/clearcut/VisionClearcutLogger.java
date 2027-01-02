package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class VisionClearcutLogger {
    private final mi2 zza;
    private boolean zzb = true;

    public VisionClearcutLogger(Context context) {
        this.zza = new mi2(context);
    }

    public final void zza(int i, cfh cfhVar) {
        txh txhVar;
        cfhVar.getClass();
        try {
            int h = cfhVar.h();
            byte[] bArr = new byte[h];
            nwh nwhVar = new nwh(h, bArr);
            i9i i9iVar = i9i.c;
            i9iVar.getClass();
            aai a = i9iVar.a(cfhVar.getClass());
            cla claVar = nwhVar.a;
            if (claVar == null) {
                claVar = new cla(nwhVar);
            }
            a.g(cfhVar, claVar);
            if (nwhVar.e() != 0) {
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
                    mi2 mi2Var = this.zza;
                    mi2Var.getClass();
                    yf0 yf0Var = new yf0(mi2Var, bArr);
                    ((vph) yf0Var.e).c = i;
                    yf0Var.d();
                    return;
                }
                bfh k = cfh.k();
                try {
                    txh txhVar2 = txh.b;
                    if (txhVar2 == null) {
                        synchronized (txh.class) {
                            txhVar = txh.b;
                            if (txhVar == null) {
                                txhVar = ozh.a();
                                txh.b = txhVar;
                            }
                        }
                        txhVar2 = txhVar;
                    }
                    k.c(bArr, h, txhVar2);
                    String obj = k.toString();
                    if (Log.isLoggable("Vision", 6)) {
                        Log.e("Vision", "Would have logged:\n" + obj);
                    }
                } catch (Exception e) {
                    a2i.a(e, "Parsing error", new Object[0]);
                }
            } catch (Exception e2) {
                kdh.a.a(e2);
                a2i.a(e2, "Failed to log", new Object[0]);
            }
        } catch (IOException e3) {
            String name = cfh.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e3);
        }
    }
}
