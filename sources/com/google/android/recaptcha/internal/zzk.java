package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
final class zzk extends i0c implements q15 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzgr zzd;
    final /* synthetic */ long zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzk(zzq zzqVar, String str, zzgr zzgrVar, long j, x13 x13Var) {
        super(2, x13Var);
        this.zzb = zzqVar;
        this.zzc = str;
        this.zzd = zzgrVar;
        this.zze = j;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        zzk zzkVar = new zzk(this.zzb, this.zzc, this.zzd, this.zze, x13Var);
        zzkVar.zzf = obj;
        return zzkVar;
    }

    @Override // q15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzk) create((s23) obj, (x13) obj2)).invokeSuspend(nuc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        jmf.b(obj);
        if (i == 0) {
            s23 s23Var = (s23) this.zzf;
            ArrayList arrayList = new ArrayList();
            for (zzg zzgVar : this.zzb.zzd()) {
                if (zzgVar.zzi()) {
                    arrayList.add(bje.a(s23Var, new zzj(this.zzd, zzgVar, this.zzc, this.zze, null)));
                }
            }
            gk3[] gk3VarArr = (gk3[]) arrayList.toArray(new gk3[0]);
            gk3[] gk3VarArr2 = (gk3[]) Arrays.copyOf(gk3VarArr, gk3VarArr.length);
            this.zza = 1;
            obj = wge.a(gk3VarArr2, this);
            t23 t23Var = t23.a;
            if (obj == t23Var) {
                return t23Var;
            }
        }
        String str = this.zzc;
        zzxw zzf = zzxx.zzf();
        zzf.zze(str);
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            Object obj2 = ((uv9) it.next()).a;
            if (!(obj2 instanceof tv9)) {
                zzf.zzh((zzxx) obj2);
            }
        }
        return (zzxx) zzf.zzk();
    }
}
