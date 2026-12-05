package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
final class zzk extends hnb implements jv4 {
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

    @Override // og0
    public final wy2 create(Object obj, wy2 wy2Var) {
        zzk zzkVar = new zzk(this.zzb, this.zzc, this.zzd, this.zze, wy2Var);
        zzkVar.zzf = obj;
        return zzkVar;
    }

    @Override // jv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzk) create((rz2) obj, (wy2) obj2)).invokeSuspend(vgc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        e6f.b(obj);
        if (i == 0) {
            rz2 rz2Var = (rz2) this.zzf;
            ArrayList arrayList = new ArrayList();
            for (zzg zzgVar : this.zzb.zzd()) {
                if (zzgVar.zzi()) {
                    arrayList.add(z2e.a(rz2Var, new zzj(this.zzd, zzgVar, this.zzc, this.zze, null)));
                }
            }
            rf3[] rf3VarArr = (rf3[]) arrayList.toArray(new rf3[0]);
            rf3[] rf3VarArr2 = (rf3[]) Arrays.copyOf(rf3VarArr, rf3VarArr.length);
            this.zza = 1;
            obj = u0e.a(rf3VarArr2, this);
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
            Object obj2 = ((yk9) it.next()).a;
            if (!(obj2 instanceof xk9)) {
                zzf.zzh((zzxx) obj2);
            }
        }
        return (zzxx) zzf.zzk();
    }
}
