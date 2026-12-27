package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class VisionClearcutLogger {
    private final jn2 zza;
    private boolean zzb = true;

    public VisionClearcutLogger(Context context) {
        this.zza = new jn2(context);
    }

    public final void zza(int i, tdg tdgVar) {
        lwg lwgVar;
        tdgVar.getClass();
        try {
            int h = tdgVar.h();
            byte[] bArr = new byte[h];
            fvg fvgVar = new fvg(h, bArr);
            z7h z7hVar = z7h.c;
            z7hVar.getClass();
            q8h a = z7hVar.a(tdgVar.getClass());
            tgf tgfVar = fvgVar.a;
            if (tgfVar == null) {
                tgfVar = new tgf(fvgVar);
            }
            a.e(tdgVar, tgfVar);
            if (fvgVar.e() != 0) {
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
                    jn2 jn2Var = this.zza;
                    jn2Var.getClass();
                    yg0 yg0Var = new yg0(jn2Var, bArr);
                    ((nog) yg0Var.e).c = i;
                    yg0Var.d();
                    return;
                }
                sdg k = tdg.k();
                try {
                    lwg lwgVar2 = lwg.b;
                    if (lwgVar2 == null) {
                        synchronized (lwg.class) {
                            lwgVar = lwg.b;
                            if (lwgVar == null) {
                                lwgVar = gyg.a();
                                lwg.b = lwgVar;
                            }
                        }
                        lwgVar2 = lwgVar;
                    }
                    k.c(bArr, h, lwgVar2);
                    String obj = k.toString();
                    if (Log.isLoggable("Vision", 6)) {
                        Log.e("Vision", "Would have logged:\n" + obj);
                    }
                } catch (Exception e) {
                    mzg.a(e, "Parsing error", new Object[0]);
                }
            } catch (Exception e2) {
                bcg.a.a(e2);
                mzg.a(e2, "Failed to log", new Object[0]);
            }
        } catch (IOException e3) {
            String name = tdg.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e3);
        }
    }
}
