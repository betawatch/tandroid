package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
final class zzk extends lsb implements ow4 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzgr zzd;
    final /* synthetic */ long zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzk(zzq zzqVar, String str, zzgr zzgrVar, long j, nz2 nz2Var) {
        super(2, nz2Var);
        this.zzb = zzqVar;
        this.zzc = str;
        this.zzd = zzgrVar;
        this.zze = j;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        zzk zzkVar = new zzk(this.zzb, this.zzc, this.zzd, this.zze, nz2Var);
        zzkVar.zzf = obj;
        return zzkVar;
    }

    @Override // ow4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzk) create((i03) obj, (nz2) obj2)).invokeSuspend(emc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        icf.b(obj);
        if (i == 0) {
            i03 i03Var = (i03) this.zzf;
            ArrayList arrayList = new ArrayList();
            for (zzg zzgVar : this.zzb.zzd()) {
                if (zzgVar.zzi()) {
                    arrayList.add(y8e.a(i03Var, new zzj(this.zzd, zzgVar, this.zzc, this.zze, null)));
                }
            }
            kg3[] kg3VarArr = (kg3[]) arrayList.toArray(new kg3[0]);
            kg3[] kg3VarArr2 = (kg3[]) Arrays.copyOf(kg3VarArr, kg3VarArr.length);
            this.zza = 1;
            obj = y6e.a(kg3VarArr2, this);
            j03 j03Var = j03.a;
            if (obj == j03Var) {
                return j03Var;
            }
        }
        String str = this.zzc;
        zzxw zzf = zzxx.zzf();
        zzf.zze(str);
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            Object obj2 = ((bp9) it.next()).a;
            if (!(obj2 instanceof ap9)) {
                zzf.zzh((zzxx) obj2);
            }
        }
        return (zzxx) zzf.zzk();
    }
}
