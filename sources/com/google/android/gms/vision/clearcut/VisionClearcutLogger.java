package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class VisionClearcutLogger {
    private final qk2 zza;
    private boolean zzb = true;

    public VisionClearcutLogger(Context context) {
        this.zza = new qk2(context);
    }

    public final void zza(int i, vee veeVar) {
        pxe pxeVar;
        veeVar.getClass();
        try {
            int h = veeVar.h();
            byte[] bArr = new byte[h];
            jwe jweVar = new jwe(h, bArr);
            c9f c9fVar = c9f.c;
            c9fVar.getClass();
            u9f a = c9fVar.a(veeVar.getClass());
            hpe hpeVar = jweVar.a;
            if (hpeVar == null) {
                hpeVar = new hpe();
                Charset charset = e1f.a;
                hpeVar.a = jweVar;
                jweVar.a = hpeVar;
            }
            a.c(veeVar, hpeVar);
            if (jweVar.e() != 0) {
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
                    qk2 qk2Var = this.zza;
                    qk2Var.getClass();
                    ef0 ef0Var = new ef0(qk2Var, bArr);
                    ((qpe) ef0Var.e).c = i;
                    ef0Var.a();
                    return;
                }
                uee k = vee.k();
                try {
                    pxe pxeVar2 = pxe.b;
                    if (pxeVar2 == null) {
                        synchronized (pxe.class) {
                            pxeVar = pxe.b;
                            if (pxeVar == null) {
                                pxeVar = kze.a();
                                pxe.b = pxeVar;
                            }
                        }
                        pxeVar2 = pxeVar;
                    }
                    k.c(bArr, h, pxeVar2);
                    String obj = k.toString();
                    if (Log.isLoggable("Vision", 6)) {
                        Log.e("Vision", "Would have logged:\n" + obj);
                    }
                } catch (Exception e) {
                    lze.a(e, "Parsing error", new Object[0]);
                }
            } catch (Exception e2) {
                dde.a.b(e2);
                lze.a(e2, "Failed to log", new Object[0]);
            }
        } catch (IOException e3) {
            String name = vee.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e3);
        }
    }
}
