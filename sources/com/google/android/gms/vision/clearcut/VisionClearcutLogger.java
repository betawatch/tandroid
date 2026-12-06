package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class VisionClearcutLogger {
    private final vk2 zza;
    private boolean zzb = true;

    public VisionClearcutLogger(Context context) {
        this.zza = new vk2(context);
    }

    public final void zza(int i, afe afeVar) {
        txe txeVar;
        afeVar.getClass();
        try {
            int h = afeVar.h();
            byte[] bArr = new byte[h];
            nwe nweVar = new nwe(h, bArr);
            h9f h9fVar = h9f.c;
            h9fVar.getClass();
            z9f a = h9fVar.a(afeVar.getClass());
            sg9 sg9Var = nweVar.a;
            if (sg9Var == null) {
                sg9Var = new sg9(nweVar);
            }
            a.d(afeVar, sg9Var);
            if (nweVar.e() != 0) {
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
                    vk2 vk2Var = this.zza;
                    vk2Var.getClass();
                    jf0 jf0Var = new jf0(vk2Var, bArr);
                    ((vpe) jf0Var.e).c = i;
                    jf0Var.a();
                    return;
                }
                zee k = afe.k();
                try {
                    txe txeVar2 = txe.b;
                    if (txeVar2 == null) {
                        synchronized (txe.class) {
                            txeVar = txe.b;
                            if (txeVar == null) {
                                txeVar = oze.a();
                                txe.b = txeVar;
                            }
                        }
                        txeVar2 = txeVar;
                    }
                    k.c(bArr, h, txeVar2);
                    String obj = k.toString();
                    if (Log.isLoggable("Vision", 6)) {
                        Log.e("Vision", "Would have logged:\n" + obj);
                    }
                } catch (Exception e) {
                    pze.a(e, "Parsing error", new Object[0]);
                }
            } catch (Exception e2) {
                ide.a.b(e2);
                pze.a(e2, "Failed to log", new Object[0]);
            }
        } catch (IOException e3) {
            String name = afe.class.getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e3);
        }
    }
}
