package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class VisionClearcutLogger {
    private final ll2 zza;
    private boolean zzb = true;

    public VisionClearcutLogger(Context context) {
        this.zza = new ll2(context);
    }

    public final void zza(int i, ehe eheVar) {
        xze xzeVar;
        eheVar.getClass();
        try {
            int h = eheVar.h();
            byte[] bArr = new byte[h];
            rye ryeVar = new rye(h, bArr);
            lbf lbfVar = lbf.c;
            lbfVar.getClass();
            dcf a = lbfVar.a(eheVar.getClass());
            mid midVar = ryeVar.a;
            if (midVar == null) {
                midVar = new mid(ryeVar);
            }
            a.e(eheVar, midVar);
            if (ryeVar.e() != 0) {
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
                    ll2 ll2Var = this.zza;
                    ll2Var.getClass();
                    pf0 pf0Var = new pf0(ll2Var, bArr);
                    ((zre) pf0Var.e).c = i;
                    pf0Var.a();
                    return;
                }
                dhe k = ehe.k();
                try {
                    xze xzeVar2 = xze.b;
                    if (xzeVar2 == null) {
                        synchronized (xze.class) {
                            xzeVar = xze.b;
                            if (xzeVar == null) {
                                xzeVar = s1f.a();
                                xze.b = xzeVar;
                            }
                        }
                        xzeVar2 = xzeVar;
                    }
                    k.c(bArr, h, xzeVar2);
                    String obj = k.toString();
                    if (Log.isLoggable("Vision", 6)) {
                        Log.e("Vision", "Would have logged:\n" + obj);
                    }
                } catch (Exception e) {
                    j2f.a(e, "Parsing error", new Object[0]);
                }
            } catch (Exception e2) {
                mfe.a.a(e2);
                j2f.a(e2, "Failed to log", new Object[0]);
            }
        } catch (IOException e3) {
            String name = ehe.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e3);
        }
    }
}
