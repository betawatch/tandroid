// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class o7b implements Runnable {
    public final /* synthetic */ p7b a;

    public o7b(p7b p7bVar) {
        this.a = p7bVar;
    }

    public final void a() {
        p7b p7bVar = this.a;
        if (p7bVar.U) {
            return;
        }
        p7bVar.U = true;
        p7bVar.M.clear();
        p7bVar.N.clear();
        p7bVar.J.clear();
        p7bVar.I.clear();
        p7bVar.K.clear();
        p7bVar.L.clear();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007f, code lost:
    
        if (r14.charAt(r7) <= 57343) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009c, code lost:
    
        if (r14.charAt(r7) != 9794) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v28, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v38, types: [java.lang.CharSequence] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int C1;
        HashMap hashMap;
        int C12;
        int i3;
        String str;
        p7b p7bVar = this.a;
        HashMap hashMap2 = p7bVar.K;
        HashMap hashMap3 = p7bVar.L;
        HashMap hashMap4 = p7bVar.M;
        ArrayList arrayList = p7bVar.J;
        xc9 xc9Var = p7bVar.e;
        int i4 = p7bVar.c;
        if (TextUtils.isEmpty(p7bVar.V)) {
            return;
        }
        zj2 progressDrawable = ((edf) xc9Var.c).h.getProgressDrawable();
        progressDrawable.e = true;
        progressDrawable.b = System.currentTimeMillis();
        progressDrawable.invalidateSelf();
        p7bVar.U = false;
        int i5 = p7bVar.T + 1;
        p7bVar.T = i5;
        ArrayList arrayList2 = new ArrayList(0);
        LongSparseArray longSparseArray = new LongSparseArray(0);
        HashMap hashMap5 = cw6.e0(i4).h0;
        if (p7bVar.V.length() <= 14) {
            String str2 = p7bVar.V;
            int length = str2.length();
            i2 = 1;
            int i6 = 0;
            while (i6 < length) {
                int i7 = i4;
                if (i6 < length - 1) {
                    if (str2.charAt(i6) == 55356) {
                        int i8 = i6 + 1;
                        i3 = length;
                        if (str2.charAt(i8) >= 57339) {
                        }
                    } else {
                        i3 = length;
                    }
                    if (str2.charAt(i6) == 8205) {
                        int i9 = i6 + 1;
                        if (str2.charAt(i9) != 9792) {
                        }
                        length = i3 - 2;
                        str = TextUtils.concat(str2.subSequence(0, i6), str2.subSequence(i6 + 2, str2.length()));
                        i6--;
                        str2 = str;
                        i6++;
                        i4 = i7;
                    }
                } else {
                    i3 = length;
                }
                if (str2.charAt(i6) == 65039) {
                    length = i3 - 1;
                    str = TextUtils.concat(str2.subSequence(0, i6), str2.subSequence(i6 + 1, str2.length()));
                    i6--;
                    str2 = str;
                    i6++;
                    i4 = i7;
                } else {
                    length = i3;
                    i6++;
                    i4 = i7;
                }
            }
            i = i4;
            ArrayList arrayList3 = hashMap5 != null ? (ArrayList) hashMap5.get(str2.toString()) : null;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                a();
                arrayList2.addAll(arrayList3);
                int i10 = 0;
                for (int size = arrayList3.size(); i10 < size; size = size) {
                    TLRPC.Document document = (TLRPC.Document) arrayList3.get(i10);
                    longSparseArray.put(document.id, document);
                    i10++;
                    arrayList3 = arrayList3;
                }
                hashMap4.put(arrayList2, p7bVar.V);
                p7bVar.N.add(arrayList2);
            }
        } else {
            i = i4;
            i2 = 1;
        }
        if (hashMap5 != null && !hashMap5.isEmpty() && p7bVar.V.length() > i2) {
            String[] H0 = pm.H0();
            if (!Arrays.equals(((bdf) xc9Var.b).b(), H0)) {
                cw6.e0(i).P(H0, false);
            }
            ((bdf) xc9Var.b).i(H0);
            cw6.e0(i).X(((bdf) xc9Var.b).b(), p7bVar.V, false, new ug(this, i5, hashMap5, (byte) 19), false);
        }
        ArrayList u0 = cw6.e0(i).u0(0);
        int size2 = u0.size();
        int i11 = 0;
        while (i11 < size2) {
            dpd dpdVar = (dpd) u0.get(i11);
            int C13 = pm.C1(dpdVar.set.title, p7bVar.V);
            if (C13 >= 0) {
                if (C13 != 0) {
                    hashMap = hashMap4;
                    if (dpdVar.set.title.charAt(C13 - 1) != ' ') {
                    }
                } else {
                    hashMap = hashMap4;
                }
                a();
                arrayList.add(dpdVar);
                hashMap3.put(dpdVar, Integer.valueOf(C13));
            } else {
                hashMap = hashMap4;
                String str3 = dpdVar.set.short_name;
                if (str3 != null && (C12 = pm.C1(str3, p7bVar.V)) >= 0 && (C12 == 0 || dpdVar.set.short_name.charAt(C12 - 1) == ' ')) {
                    a();
                    arrayList.add(dpdVar);
                    hashMap2.put(dpdVar, Boolean.TRUE);
                }
            }
            i11++;
            hashMap4 = hashMap;
        }
        HashMap hashMap6 = hashMap4;
        ArrayList u02 = cw6.e0(i).u0(3);
        int size3 = u02.size();
        for (int i12 = 0; i12 < size3; i12++) {
            dpd dpdVar2 = (dpd) u02.get(i12);
            int C14 = pm.C1(dpdVar2.set.title, p7bVar.V);
            if (C14 < 0) {
                String str4 = dpdVar2.set.short_name;
                if (str4 != null && (C1 = pm.C1(str4, p7bVar.V)) >= 0 && (C1 == 0 || dpdVar2.set.short_name.charAt(C1 - 1) == ' ')) {
                    a();
                    arrayList.add(dpdVar2);
                    hashMap2.put(dpdVar2, Boolean.TRUE);
                }
            } else if (C14 == 0 || dpdVar2.set.title.charAt(C14 - 1) == ' ') {
                a();
                arrayList.add(dpdVar2);
                hashMap3.put(dpdVar2, Integer.valueOf(C14));
            }
        }
        if (!arrayList.isEmpty() || !hashMap6.isEmpty()) {
            xc9Var.T(true);
        }
        pee peeVar = new pee();
        peeVar.q = p7bVar.V;
        p7bVar.R = ConnectionsManager.getInstance(i).sendRequest(peeVar, new boa(this, peeVar, (byte) 12));
        if (wx3.h(p7bVar.V)) {
            gce gceVar = new gce();
            gceVar.emoticon = p7bVar.V;
            gceVar.hash = 0L;
            p7bVar.S = ConnectionsManager.getInstance(i).sendRequest(gceVar, new gv0((Object) this, (Object) gceVar, (Object) arrayList2, (Object) longSparseArray, (byte) 26));
        }
        p7bVar.f();
    }
}
