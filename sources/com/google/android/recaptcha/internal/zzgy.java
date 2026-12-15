package com.google.android.recaptcha.internal;

import android.content.ContentValues;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
final class zzgy extends dqb implements hw4 {
    final /* synthetic */ zzgz zza;
    final /* synthetic */ zzzm zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgy(zzgz zzgzVar, zzzm zzzmVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.zza = zzgzVar;
        this.zzb = zzzmVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new zzgy(this.zza, this.zzb, qz2Var);
    }

    @Override // hw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgy) create((l03) obj, (qz2) obj2)).invokeSuspend(ojc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        zzgo zzgoVar;
        zzgo zzgoVar2;
        zzgo zzgoVar3;
        zzgo zzgoVar4;
        zzgo zzgoVar5;
        zzgo zzgoVar6;
        c9f.b(obj);
        zzzm zzzmVar = this.zzb;
        zzgz zzgzVar = this.zza;
        synchronized (zzgs.class) {
            zzgoVar = zzgzVar.zzc;
            if (zzgoVar != null) {
                byte[] zzd = zzzmVar.zzd();
                zzgp zzgpVar = new zzgp(zzpp.zzg().zzi(zzd, 0, zzd.length), System.currentTimeMillis(), 0);
                zzgoVar2 = zzgzVar.zzc;
                ContentValues contentValues = new ContentValues();
                contentValues.put("ss", zzgpVar.zzc());
                contentValues.put("ts", Long.valueOf(zzgpVar.zzb()));
                zzgoVar2.getWritableDatabase().insert("ce", null, contentValues);
                zzgoVar3 = zzgzVar.zzc;
                int zzb = zzgoVar3.zzb() - 500;
                if (zzb > 0) {
                    zzgoVar5 = zzgzVar.zzc;
                    List g = eo2.g(zzgoVar5.zzd(), zzb);
                    zzgoVar6 = zzgzVar.zzc;
                    zzgoVar6.zza(g);
                }
                zzgoVar4 = zzgzVar.zzc;
                if (zzgoVar4.zzb() >= 20) {
                    zzgzVar.zzf();
                }
            }
        }
        return ojc.a;
    }
}
