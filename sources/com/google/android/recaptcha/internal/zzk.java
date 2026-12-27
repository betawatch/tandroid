package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
final class zzk extends b0c implements k15 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzgr zzd;
    final /* synthetic */ long zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzk(zzq zzqVar, String str, zzgr zzgrVar, long j, p13 p13Var) {
        super(2, p13Var);
        this.zzb = zzqVar;
        this.zzc = str;
        this.zzd = zzgrVar;
        this.zze = j;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        zzk zzkVar = new zzk(this.zzb, this.zzc, this.zzd, this.zze, p13Var);
        zzkVar.zzf = obj;
        return zzkVar;
    }

    @Override // k15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzk) create((k23) obj, (p13) obj2)).invokeSuspend(rde.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        q5h.b(obj);
        if (i == 0) {
            k23 k23Var = (k23) this.zzf;
            ArrayList arrayList = new ArrayList();
            for (zzg zzgVar : this.zzb.zzd()) {
                if (zzgVar.zzi()) {
                    arrayList.add(i2g.a(k23Var, new zzj(this.zzd, zzgVar, this.zzc, this.zze, null)));
                }
            }
            xj3[] xj3VarArr = (xj3[]) arrayList.toArray(new xj3[0]);
            xj3[] xj3VarArr2 = (xj3[]) Arrays.copyOf(xj3VarArr, xj3VarArr.length);
            this.zza = 1;
            obj = j0g.a(xj3VarArr2, this);
            l23 l23Var = l23.a;
            if (obj == l23Var) {
                return l23Var;
            }
        }
        String str = this.zzc;
        zzxw zzf = zzxx.zzf();
        zzf.zze(str);
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            Object obj2 = ((pv9) it.next()).a;
            if (!(obj2 instanceof ov9)) {
                zzf.zzh((zzxx) obj2);
            }
        }
        return (zzxx) zzf.zzk();
    }
}
