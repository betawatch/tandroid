package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class VisionClearcutLogger {
    private final zk2 zza;
    private boolean zzb = true;

    public VisionClearcutLogger(Context context) {
        this.zza = new zk2(context);
    }

    public final void zza(int i, tfe tfeVar) {
        nye nyeVar;
        tfeVar.getClass();
        try {
            int h = tfeVar.h();
            byte[] bArr = new byte[h];
            gxe gxeVar = new gxe(h, bArr);
            baf bafVar = baf.c;
            bafVar.getClass();
            taf a = bafVar.a(tfeVar.getClass());
            zxe zxeVar = gxeVar.a;
            if (zxeVar == null) {
                zxeVar = new zxe();
                Charset charset = c2f.a;
                zxeVar.a = gxeVar;
                gxeVar.a = zxeVar;
            }
            a.c(tfeVar, zxeVar);
            if (gxeVar.e() != 0) {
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
                    zk2 zk2Var = this.zza;
                    zk2Var.getClass();
                    of0 of0Var = new of0(zk2Var, bArr);
                    ((oqe) of0Var.e).c = i;
                    of0Var.a();
                    return;
                }
                sfe k = tfe.k();
                try {
                    nye nyeVar2 = nye.b;
                    if (nyeVar2 == null) {
                        synchronized (nye.class) {
                            nyeVar = nye.b;
                            if (nyeVar == null) {
                                nyeVar = i0f.a();
                                nye.b = nyeVar;
                            }
                        }
                        nyeVar2 = nyeVar;
                    }
                    k.c(bArr, h, nyeVar2);
                    String obj = k.toString();
                    if (Log.isLoggable("Vision", 6)) {
                        Log.e("Vision", "Would have logged:\n" + obj);
                    }
                } catch (Exception e) {
                    y0f.a(e, "Parsing error", new Object[0]);
                }
            } catch (Exception e2) {
                bee.a.a(e2);
                y0f.a(e2, "Failed to log", new Object[0]);
            }
        } catch (IOException e3) {
            String name = tfe.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e3);
        }
    }
}
