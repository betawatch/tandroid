package com.google.android.recaptcha.internal;

import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class zzjr implements zzjt {
    public static final zzjr zza = new zzjr();

    private zzjr() {
    }

    @Override // com.google.android.recaptcha.internal.zzjt
    public final void zza(int i, zziz zzizVar, zzzt... zzztVarArr) {
        Object array;
        if (zzztVarArr.length != 2) {
            u5d.e(4, 3, null);
            return;
        }
        Object zza2 = zzizVar.zzc().zza(zzztVarArr[0]);
        if (zza2 == null) {
            zza2 = null;
        }
        if (zza2 == null) {
            u5d.e(4, 5, null);
            return;
        }
        Object zza3 = zzizVar.zzc().zza(zzztVarArr[1]);
        if (true != (zza3 instanceof Integer)) {
            zza3 = null;
        }
        Integer num = (Integer) zza3;
        if (num == null) {
            u5d.e(4, 5, null);
            return;
        }
        int intValue = num.intValue();
        try {
            if (zza2 instanceof Integer) {
                array = Integer.valueOf(((Number) zza2).intValue() / intValue);
            } else {
                if (!(zza2 instanceof int[])) {
                    throw new zzdm(4, 5, null);
                }
                int[] iArr = (int[]) zza2;
                ArrayList arrayList = new ArrayList(iArr.length);
                for (int i2 : iArr) {
                    arrayList.add(Integer.valueOf(i2 / intValue));
                }
                array = arrayList.toArray(new Integer[0]);
            }
            zzizVar.zzc().zze(i, array);
        } catch (ArithmeticException e) {
            u5d.e(4, 6, e);
        }
    }
}
