package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
final class zzk extends oib implements ft4 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzgr zzd;
    final /* synthetic */ long zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzk(zzq zzqVar, String str, zzgr zzgrVar, long j, ix2 ix2Var) {
        super(2, ix2Var);
        this.zzb = zzqVar;
        this.zzc = str;
        this.zzd = zzgrVar;
        this.zze = j;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        zzk zzkVar = new zzk(this.zzb, this.zzc, this.zzd, this.zze, ix2Var);
        zzkVar.zzf = obj;
        return zzkVar;
    }

    @Override // ft4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzk) create((dy2) obj, (ix2) obj2)).invokeSuspend(xbc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        k0f.b(obj);
        if (i == 0) {
            dy2 dy2Var = (dy2) this.zzf;
            ArrayList arrayList = new ArrayList();
            for (zzg zzgVar : this.zzb.zzd()) {
                if (zzgVar.zzi()) {
                    arrayList.add(cxd.a(dy2Var, new zzj(this.zzd, zzgVar, this.zzc, this.zze, null)));
                }
            }
            ae3[] ae3VarArr = (ae3[]) arrayList.toArray(new ae3[0]);
            ae3[] ae3VarArr2 = (ae3[]) Arrays.copyOf(ae3VarArr, ae3VarArr.length);
            this.zza = 1;
            obj = lud.a(ae3VarArr2, this);
            ey2 ey2Var = ey2.a;
            if (obj == ey2Var) {
                return ey2Var;
            }
        }
        String str = this.zzc;
        zzxw zzf = zzxx.zzf();
        zzf.zze(str);
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            Object obj2 = ((rg9) it.next()).a;
            if (!(obj2 instanceof qg9)) {
                zzf.zzh((zzxx) obj2);
            }
        }
        return (zzxx) zzf.zzk();
    }
}
