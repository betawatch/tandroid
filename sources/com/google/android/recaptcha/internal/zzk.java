package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
final class zzk extends gyb implements l05 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzgr zzd;
    final /* synthetic */ long zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzk(zzq zzqVar, String str, zzgr zzgrVar, long j, v03 v03Var) {
        super(2, v03Var);
        this.zzb = zzqVar;
        this.zzc = str;
        this.zzd = zzgrVar;
        this.zze = j;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        zzk zzkVar = new zzk(this.zzb, this.zzc, this.zzd, this.zze, v03Var);
        zzkVar.zzf = obj;
        return zzkVar;
    }

    @Override // l05
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzk) create((q13) obj, (v03) obj2)).invokeSuspend(fsc.a);
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        wjf.b(obj);
        if (i == 0) {
            q13 q13Var = (q13) this.zzf;
            ArrayList arrayList = new ArrayList();
            for (zzg zzgVar : this.zzb.zzd()) {
                if (zzgVar.zzi()) {
                    arrayList.add(lge.a(q13Var, new zzj(this.zzd, zzgVar, this.zzc, this.zze, null)));
                }
            }
            bj3[] bj3VarArr = (bj3[]) arrayList.toArray(new bj3[0]);
            bj3[] bj3VarArr2 = (bj3[]) Arrays.copyOf(bj3VarArr, bj3VarArr.length);
            this.zza = 1;
            obj = gee.a(bj3VarArr2, this);
            r13 r13Var = r13.a;
            if (obj == r13Var) {
                return r13Var;
            }
        }
        String str = this.zzc;
        zzxw zzf = zzxx.zzf();
        zzf.zze(str);
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            Object obj2 = ((du9) it.next()).a;
            if (!(obj2 instanceof cu9)) {
                zzf.zzh((zzxx) obj2);
            }
        }
        return (zzxx) zzf.zzk();
    }
}
