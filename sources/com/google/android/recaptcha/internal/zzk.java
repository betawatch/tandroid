package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
final class zzk extends lqb implements lx4 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzgr zzd;
    final /* synthetic */ long zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzk(zzq zzqVar, String str, zzgr zzgrVar, long j, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzb = zzqVar;
        this.zzc = str;
        this.zzd = zzgrVar;
        this.zze = j;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        zzk zzkVar = new zzk(this.zzb, this.zzc, this.zzd, this.zze, wy2Var);
        zzkVar.zzf = obj;
        return zzkVar;
    }

    @Override // lx4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzk) create((rz2) obj, (wy2) obj2)).invokeSuspend(a8f.a);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        wzh.b(obj);
        if (i == 0) {
            rz2 rz2Var = (rz2) this.zzf;
            ArrayList arrayList = new ArrayList();
            for (zzg zzgVar : this.zzb.zzd()) {
                if (zzgVar.zzi()) {
                    arrayList.add(uwg.a(rz2Var, new zzj(this.zzd, zzgVar, this.zzc, this.zze, null)));
                }
            }
            dh3[] dh3VarArr = (dh3[]) arrayList.toArray(new dh3[0]);
            dh3[] dh3VarArr2 = (dh3[]) Arrays.copyOf(dh3VarArr, dh3VarArr.length);
            this.zza = 1;
            obj = qug.a(dh3VarArr2, this);
            sz2 sz2Var = sz2.a;
            if (obj == sz2Var) {
                return sz2Var;
            }
        }
        String str = this.zzc;
        zzxw zzf = zzxx.zzf();
        zzf.zze(str);
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            Object obj2 = ((co9) it.next()).a;
            if (!(obj2 instanceof bo9)) {
                zzf.zzh((zzxx) obj2);
            }
        }
        return (zzxx) zzf.zzk();
    }
}
