package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
final class zzn extends lob implements tv4 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ zzgr zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzxn zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzn(zzq zzqVar, zzgr zzgrVar, long j, zzxn zzxnVar, gz2 gz2Var) {
        super(2, gz2Var);
        this.zzb = zzqVar;
        this.zzc = zzgrVar;
        this.zzd = j;
        this.zze = zzxnVar;
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        zzn zznVar = new zzn(this.zzb, this.zzc, this.zzd, this.zze, gz2Var);
        zznVar.zzf = obj;
        return zznVar;
    }

    @Override // tv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzn) create((b03) obj, (gz2) obj2)).invokeSuspend(whc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        f7f.b(obj);
        if (i == 0) {
            b03 b03Var = (b03) this.zzf;
            ArrayList arrayList = new ArrayList();
            Iterator it = this.zzb.zzd().iterator();
            while (it.hasNext()) {
                arrayList.add(x3e.a(b03Var, new zzm(this.zzc, (zzg) it.next(), this.zzd, this.zze, null)));
            }
            bg3[] bg3VarArr = (bg3[]) arrayList.toArray(new bg3[0]);
            bg3[] bg3VarArr2 = (bg3[]) Arrays.copyOf(bg3VarArr, bg3VarArr.length);
            this.zza = 1;
            obj = r1e.a(bg3VarArr2, this);
            c03 c03Var = c03.a;
            if (obj == c03Var) {
                return c03Var;
            }
        }
        List list = (List) obj;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (!(((dm9) it2.next()).a instanceof cm9)) {
                    return whc.a;
                }
            }
        }
        throw new zzcg(zzce.zzb, zzcd.zzY, null, null, 12, null);
    }
}
