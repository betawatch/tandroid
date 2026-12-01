package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
final class zzk extends alb implements hu4 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzgr zzd;
    final /* synthetic */ long zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzk(zzq zzqVar, String str, zzgr zzgrVar, long j, dy2 dy2Var) {
        super(2, dy2Var);
        this.zzb = zzqVar;
        this.zzc = str;
        this.zzd = zzgrVar;
        this.zze = j;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        zzk zzkVar = new zzk(this.zzb, this.zzc, this.zzd, this.zze, dy2Var);
        zzkVar.zzf = obj;
        return zzkVar;
    }

    @Override // hu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzk) create((yy2) obj, (dy2) obj2)).invokeSuspend(jec.a);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        l3f.b(obj);
        if (i == 0) {
            yy2 yy2Var = (yy2) this.zzf;
            ArrayList arrayList = new ArrayList();
            for (zzg zzgVar : this.zzb.zzd()) {
                if (zzgVar.zzi()) {
                    arrayList.add(j0e.a(yy2Var, new zzj(this.zzd, zzgVar, this.zzc, this.zze, null)));
                }
            }
            ye3[] ye3VarArr = (ye3[]) arrayList.toArray(new ye3[0]);
            ye3[] ye3VarArr2 = (ye3[]) Arrays.copyOf(ye3VarArr, ye3VarArr.length);
            this.zza = 1;
            obj = eyd.a(ye3VarArr2, this);
            zy2 zy2Var = zy2.a;
            if (obj == zy2Var) {
                return zy2Var;
            }
        }
        String str = this.zzc;
        zzxw zzf = zzxx.zzf();
        zzf.zze(str);
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            Object obj2 = ((cj9) it.next()).a;
            if (!(obj2 instanceof bj9)) {
                zzf.zzh((zzxx) obj2);
            }
        }
        return (zzxx) zzf.zzk();
    }
}
