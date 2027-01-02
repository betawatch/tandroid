// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.service.media.MediaBrowserService;
import android.util.SparseArray;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Cells.f;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class r2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ r2b(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n57 n57Var;
        int j1;
        i0d i0dVar;
        boolean contains;
        a9c a9cVar;
        int i;
        int i2;
        bu1 bu1Var = null;
        byte b = 1;
        r7 = false;
        boolean z = false;
        switch (this.a) {
            case 0:
                o3b o3bVar = (o3b) this.c;
                TLObject tLObject = (TLObject) this.b;
                bvb bvbVar = (bvb) this.d;
                int i3 = o3bVar.a;
                o3bVar.R = true;
                if (dja.b(xfb.b, tLObject)) {
                    o3bVar.S = null;
                    jq7.f(i3).k(jq7.e3, new Object[0]);
                    break;
                } else if (tLObject instanceof ktd) {
                    o3bVar.S = new dz(1, ((ktd) tLObject).count_remains, -1L);
                    jq7.f(i3).k(jq7.e3, new Object[0]);
                    break;
                } else {
                    o3bVar.m(bvbVar);
                    break;
                }
            case 1:
                a3b a3bVar = (a3b) this.c;
                TLObject tLObject2 = (TLObject) this.b;
                Runnable runnable = (Runnable) this.d;
                d3b d3bVar = a3bVar.q;
                ArrayList arrayList = a3bVar.G;
                ArrayList arrayList2 = a3bVar.i;
                ArrayList arrayList3 = a3bVar.H;
                a3bVar.F = 0;
                a3bVar.C = false;
                a3bVar.D = true;
                a3bVar.r = true;
                ArrayList arrayList4 = new ArrayList();
                if (tLObject2 instanceof Vector) {
                    ArrayList<T> arrayList5 = ((Vector) tLObject2).objects;
                    int size = arrayList5.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList5.get(i4);
                        i4++;
                        arrayList4.add((nhb) obj);
                    }
                } else if (tLObject2 instanceof hhd) {
                    hhd hhdVar = (hhd) tLObject2;
                    arrayList.clear();
                    arrayList.addAll(hhdVar.lang_codes);
                    arrayList4.addAll(hhdVar.media);
                }
                ArrayList arrayList6 = new ArrayList(arrayList2);
                arrayList2.clear();
                arrayList3.clear();
                int size2 = arrayList4.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj2 = arrayList4.get(i5);
                    i5++;
                    nhb nhbVar = (nhb) obj2;
                    ArrayList arrayList7 = arrayList4;
                    n57 n57Var2 = new n57(a3bVar.c, new z2b(a3bVar, a3bVar.d, nhbVar));
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList6.size()) {
                            n57Var = null;
                        } else if (rd7.t0(kdi.a(((n57) arrayList6.get(i6)).l), nhbVar.media)) {
                            n57Var = (n57) arrayList6.get(i6);
                        } else {
                            i6++;
                        }
                    }
                    i0d i0dVar2 = n57Var2.l;
                    a9c a9cVar2 = n57Var2.k;
                    if (n57Var == null) {
                        j1 = a3bVar.I;
                        a3bVar.I = j1 + 1;
                    } else {
                        j1 = n57Var.j1();
                    }
                    a9cVar2.id = j1;
                    i0dVar2.id = j1;
                    n57Var2.j = a3bVar;
                    n57Var2.s0(false);
                    if (arrayList3.isEmpty()) {
                        arrayList3.add(new ArrayList());
                    }
                    ((ArrayList) arrayList3.get(0)).add(Integer.valueOf(n57Var2.j1()));
                    arrayList2.add(n57Var2);
                    arrayList4 = arrayList7;
                }
                pm.r(d3bVar);
                pm.h3(d3bVar);
                if (runnable != null) {
                    pm.h3(runnable);
                    break;
                }
                break;
            case 2:
                a3b a3bVar2 = (a3b) this.c;
                z2b z2bVar = (z2b) this.b;
                ec7 ec7Var = (ec7) this.d;
                ArrayList arrayList8 = a3bVar2.i;
                for (int i7 = 0; i7 < arrayList8.size(); i7++) {
                    n57 n57Var3 = (n57) arrayList8.get(i7);
                    if (n57Var3 != null && (i0dVar = n57Var3.l) != null && kdi.a(i0dVar) != null) {
                        if (kdi.a(z2bVar).document != null) {
                            if (kdi.a(i0dVar).document == null) {
                                continue;
                            } else if (kdi.a(i0dVar).document.id == kdi.a(z2bVar).document.id) {
                                ec7Var.a((z2b) i0dVar);
                                break;
                            }
                        }
                        if (kdi.a(z2bVar).photo != null && kdi.a(i0dVar).photo != null && kdi.a(i0dVar).photo.id == kdi.a(z2bVar).photo.id) {
                            ec7Var.a((z2b) i0dVar);
                            break;
                        }
                    }
                }
                ec7Var.a(null);
                break;
            case 3:
                j5b j5bVar = (j5b) this.c;
                ym3 ym3Var = (ym3) this.b;
                long[] jArr = (long[]) this.d;
                if (j5bVar.E != null && j5bVar.J != null) {
                    if (DictationAsr.N(ym3Var)) {
                        DictationAsr.g0(jArr);
                        j5bVar.E.i(jArr[0], jArr[1], true);
                        break;
                    } else if (DictationAsr.M(ym3Var)) {
                        j5bVar.A();
                        break;
                    }
                }
                break;
            case 4:
                String[] strArr = (String[]) this.c;
                int[][] iArr = (int[][]) this.b;
                fqa fqaVar = (fqa) this.d;
                for (int i8 = 0; i8 < strArr.length; i8++) {
                    String str = strArr[i8];
                    if (str != null) {
                        AnimatedFileNative.d(str, iArr[i8], 0L);
                    }
                }
                pm.h3(fqaVar);
                break;
            case 5:
                String str2 = (String) this.c;
                int[][] iArr2 = (int[][]) this.b;
                fqa fqaVar2 = (fqa) this.d;
                AnimatedFileNative.d(str2, iArr2[0], 0L);
                pm.h3(fqaVar2);
                break;
            case 6:
                e7b e7bVar = (e7b) this.c;
                TLObject tLObject3 = (TLObject) this.b;
                rd7 rd7Var = (rd7) this.d;
                j7b j7bVar = e7bVar.d0;
                e7bVar.w.setLoading(false);
                if (tLObject3 != null) {
                    int i9 = j7b.W1;
                    ArrayList E0 = j7bVar.E0();
                    for (int i10 = 0; i10 < E0.size(); i10++) {
                        w8d w8dVar = (w8d) E0.get(i10);
                        if (w8dVar != null && (contains = e7bVar.c.contains(Long.valueOf(w8dVar.id))) != w8dVar.close_friend) {
                            w8dVar.close_friend = contains;
                            int i11 = w8dVar.flags2;
                            w8dVar.flags2 = contains ? i11 | 4 : i11 & (-5);
                            rd7Var.n4(w8dVar, false, false);
                        }
                    }
                }
                j7bVar.B0();
                if (j7bVar.S1) {
                    j7bVar.C0(new h7b(1, j7bVar.a, (ArrayList) null), new t88(j7bVar, b), false);
                    break;
                } else {
                    j7bVar.B0();
                    j7bVar.k1.E(0);
                    break;
                }
            case 7:
                e9b e9bVar = (e9b) this.c;
                ((s5b) this.b).O0 = (File) this.d;
                b8b b8bVar = e9bVar.h1;
                if (b8bVar != null) {
                    b8bVar.b.j3.O(false);
                    break;
                }
                break;
            case 8:
                e9b e9bVar2 = (e9b) this.c;
                Bitmap bitmap = (Bitmap) this.b;
                Runnable runnable2 = (Runnable) this.d;
                if (bitmap != null) {
                    try {
                        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), e9bVar2.F0.getMatrix(), true);
                        bitmap.recycle();
                        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 80, (int) (createBitmap.getHeight() / (createBitmap.getWidth() / 80.0f)), true);
                        if (createScaledBitmap != null) {
                            if (createScaledBitmap != createBitmap) {
                                createBitmap.recycle();
                            }
                            Utilities.blurBitmap(createScaledBitmap, 7);
                            FileOutputStream fileOutputStream = new FileOutputStream(new File(a.h(), "cthumb.jpg"));
                            createScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                            createScaledBitmap.recycle();
                            fileOutputStream.close();
                        }
                    } catch (Throwable unused) {
                    }
                }
                pm.h3(runnable2);
                break;
            case 9:
                n9b n9bVar = (n9b) this.c;
                g3b g3bVar = (g3b) this.b;
                ArrayList arrayList9 = (ArrayList) this.d;
                v9b v9bVar = n9bVar.d;
                v9bVar.r0.D(v9bVar.h, g3bVar.d, arrayList9);
                break;
            case 10:
                ((MediaBrowserService.Result) ((l36) this.b).b).sendResult(((gre) this.c).d((String) this.d));
                break;
            case 11:
                ((pk7) this.c).q((String) this.b, (Bundle) this.d);
                break;
            case 12:
                dve dveVar = (dve) this.c;
                TLObject tLObject4 = (TLObject) this.b;
                dve dveVar2 = (dve) this.d;
                if (tLObject4 instanceof qbd) {
                    qbd qbdVar = (qbd) tLObject4;
                    dveVar.k0 = sc4.t(null, qbdVar.document);
                    jq7.f(dveVar.I).a(dveVar, jq7.a2);
                    jq7.f(dveVar.I).a(dveVar, jq7.b2);
                    sc4.I(dveVar2.I).a0(qbdVar.document, qbdVar, 1, 1);
                    break;
                } else {
                    dveVar.r();
                    break;
                }
            case 13:
                ((yxe) this.c).i0((bvb) this.d, (ozd) this.b);
                break;
            case 14:
                yxe yxeVar = (yxe) this.c;
                String str3 = (String) this.b;
                bvb bvbVar2 = (bvb) this.d;
                yxeVar.y = 0;
                String str4 = yxeVar.H;
                if (str4 != null && str4.equals(str3)) {
                    if (bvbVar2 == null || (!"THEME_SLUG_INVALID".equals(bvbVar2.text) && !"THEME_SLUG_OCCUPIED".equals(bvbVar2.text))) {
                        yxeVar.l0(eve.q6, md6.a0("SetUrlAvailable", null, 2131745031, str3));
                        break;
                    } else {
                        yxeVar.l0(eve.j7, md6.M0(2131745029, null));
                        break;
                    }
                }
                break;
            case 15:
                f fVar = (f) this.c;
                dve dveVar3 = (dve) this.b;
                dveVar3.f = !dveVar3.b((File) this.d, dveVar3.c);
                pm.h3(new qwe((Object) fVar, (Object) dveVar3, (byte) 3));
                break;
            case 16:
                e0f e0fVar = (e0f) this.c;
                TLObject tLObject5 = (TLObject) this.b;
                SharedPreferences sharedPreferences = (SharedPreferences) this.d;
                ArrayList arrayList10 = e0fVar.d;
                if (tLObject5 instanceof xkd) {
                    arrayList10.clear();
                    arrayList10.addAll(((xkd) tLObject5).timezones);
                    SerializedData serializedData = new SerializedData(tLObject5.getObjectSize());
                    tLObject5.serializeToStream(serializedData);
                    sharedPreferences.edit().putString("timezones", Utilities.f(serializedData.toByteArray())).apply();
                    jq7.f(e0fVar.a).k(jq7.x3, new Object[0]);
                }
                e0fVar.c = true;
                e0fVar.b = false;
                break;
            case 17:
                p0f p0fVar = (p0f) this.c;
                ku1 ku1Var = (ku1) this.b;
                t1d t1dVar = (t1d) this.d;
                n57 n57Var4 = p0fVar.K;
                int i12 = t1dVar.id;
                if (n57Var4 != null && (a9cVar = n57Var4.k) != null && (a9cVar.media instanceof efc)) {
                    n57.E0(a9cVar);
                    bu1Var = new bu1();
                    bu1Var.a = n57Var4;
                    bu1Var.b = -1;
                    bu1Var.c = -1;
                    bu1Var.g = true;
                    bu1Var.d = i12;
                    bu1Var.f();
                }
                ku1Var.vc(n57Var4, bu1Var);
                p0fVar.b(false);
                break;
            case 18:
                e4f e4fVar = (e4f) this.c;
                ArrayList arrayList11 = (ArrayList) this.b;
                pnd pndVar = (pnd) this.d;
                ArrayList arrayList12 = e4fVar.h;
                arrayList12.clear();
                ArrayList arrayList13 = e4fVar.f;
                arrayList13.clear();
                arrayList12.addAll(arrayList11);
                arrayList13.addAll(pndVar.chats);
                e4fVar.d.f();
                byte b2 = 2;
                if (e4fVar.a.getMeasuredHeight() > 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    e4fVar.H = ofFloat;
                    ofFloat.addUpdateListener(new w5b(e4fVar, (byte) 11));
                    e4fVar.H.setDuration(100L);
                    e4fVar.H.start();
                } else {
                    e4fVar.I = 1.0f;
                }
                pm.r(e4fVar.M);
                if (e4fVar.J.getVisibility() == 0) {
                    e4fVar.J.animate().alpha(0.0f).setListener(new b4f(e4fVar, b2)).start();
                    break;
                }
                break;
            case 19:
                n6f n6fVar = (n6f) this.c;
                ArrayList arrayList14 = (ArrayList) this.b;
                Runnable runnable3 = (Runnable) this.d;
                n6fVar.s.e(arrayList14, n6fVar.a);
                runnable3.run();
                break;
            case 20:
                k6f k6fVar = (k6f) this.c;
                String str5 = (String) this.d;
                TLObject tLObject6 = (TLObject) this.b;
                ArrayList arrayList15 = k6fVar.j0;
                if (str5.equals(k6fVar.h0)) {
                    int i13 = k6fVar.q0;
                    k6fVar.v0 = false;
                    k6fVar.r0 = false;
                    if (tLObject6 instanceof und) {
                        und undVar = (und) tLObject6;
                        for (int i14 = 0; i14 < undVar.messages.size(); i14++) {
                            a9c a9cVar3 = undVar.messages.get(i14);
                            i = ((e) k6fVar.z0).currentAccount;
                            n57 n57Var5 = new n57(i, a9cVar3, false, false);
                            n57Var5.a6(str5, true);
                            arrayList15.add(n57Var5);
                        }
                        k6fVar.N();
                        if (arrayList15.size() < undVar.count && !undVar.messages.isEmpty()) {
                            z = true;
                        }
                        k6fVar.s0 = z;
                    } else {
                        k6fVar.s0 = false;
                    }
                    if (k6fVar.q0 == 0) {
                        k6fVar.t0.e(k6fVar.r0, true);
                    }
                    k6fVar.u0.b(i13);
                    break;
                }
                break;
            case 21:
                x9f x9fVar = (x9f) this.c;
                vp5 vp5Var = (vp5) this.b;
                j74 j74Var = (j74) this.d;
                ya3 ya3Var = x9fVar.e;
                da9 g = vp5Var.g();
                yy6 yy6Var = x9fVar.d;
                String str6 = (String) yy6Var.c;
                String str7 = (String) yy6Var.d;
                za3 za3Var = (za3) ya3Var.b;
                k74 k74Var = za3Var.o;
                mwh.a(k74Var, g, str6, str7);
                pcb pcbVar = za3Var.h;
                k74Var.q = j74Var;
                pcbVar.e(k74Var.a(), j74Var);
                break;
            case 22:
                fcf fcfVar = (fcf) this.c;
                i0d i0dVar3 = (i0d) this.b;
                kci kciVar = (kci) this.d;
                i0dVar3.detectedLng = "und";
                fcfVar.getMessagesController().S1().k.h(i0dVar3.dialogId, i0dVar3);
                fcfVar.S.remove(kciVar);
                break;
            case 23:
                cdf cdfVar = (cdf) this.c;
                bvb bvbVar3 = (bvb) this.d;
                TLObject tLObject7 = (TLObject) this.b;
                SparseArray sparseArray = cdfVar.f;
                ArrayList arrayList16 = cdfVar.e;
                ArrayList arrayList17 = cdfVar.n;
                SparseArray sparseArray2 = cdfVar.d;
                cdfVar.r = false;
                if (bvbVar3 != null || !(tLObject7 instanceof end)) {
                    cdfVar.s = true;
                    break;
                } else {
                    ArrayList<vzc> arrayList18 = ((end) tLObject7).sets;
                    if (arrayList18.size() < 40) {
                        cdfVar.s = true;
                    }
                    if (!arrayList18.isEmpty()) {
                        if (arrayList17.isEmpty()) {
                            int i15 = cdfVar.x;
                            cdfVar.x = i15 + 1;
                            sparseArray2.put(i15, -1);
                        }
                        arrayList17.addAll(arrayList18);
                        int size3 = arrayList16.size();
                        for (int i16 = 0; i16 < arrayList18.size(); i16++) {
                            vzc vzcVar = arrayList18.get(i16);
                            if (!vzcVar.covers.isEmpty() || vzcVar.cover != null) {
                                arrayList16.add(vzcVar);
                                sparseArray.put(cdfVar.x, vzcVar);
                                int i17 = cdfVar.x;
                                cdfVar.x = i17 + 1;
                                int i18 = size3 + 1;
                                sparseArray2.put(i17, Integer.valueOf(size3));
                                if (vzcVar.covers.isEmpty()) {
                                    sparseArray2.put(cdfVar.x, vzcVar.cover);
                                    i2 = 1;
                                } else {
                                    i2 = (int) Math.ceil(vzcVar.covers.size() / cdfVar.w);
                                    for (int i19 = 0; i19 < vzcVar.covers.size(); i19++) {
                                        sparseArray2.put(cdfVar.x + i19, vzcVar.covers.get(i19));
                                    }
                                }
                                int i20 = 0;
                                while (true) {
                                    int i21 = cdfVar.w * i2;
                                    int i22 = cdfVar.x;
                                    if (i20 < i21) {
                                        sparseArray.put(i22 + i20, vzcVar);
                                        i20++;
                                    } else {
                                        cdfVar.x = i21 + i22;
                                        size3 = i18;
                                    }
                                }
                            }
                        }
                        cdfVar.f();
                        break;
                    }
                }
                break;
            case 24:
                ijf ijfVar = (ijf) this.c;
                ArrayList arrayList19 = (ArrayList) this.b;
                ArrayList arrayList20 = (ArrayList) this.d;
                jv9 jv9Var = ijfVar.f;
                if (ijfVar.n) {
                    ijfVar.h = null;
                    ijfVar.d = arrayList19;
                    ijfVar.e = arrayList20;
                    jv9Var.f(arrayList19, null);
                    if (ijfVar.n && !jv9Var.e()) {
                        ijfVar.w.f.e(false, true);
                    }
                    ijfVar.f();
                    break;
                }
                break;
            case 25:
                f96 f96Var = (f96) this.c;
                kaa kaaVar = (kaa) this.b;
                try {
                    try {
                        kaaVar.o(((ty) this.d).apply(fyh.a(f96Var)));
                        break;
                    } catch (Throwable th) {
                        kaaVar.n(th);
                        return;
                    }
                } catch (Error e) {
                    e = e;
                    kaaVar.n(e);
                    return;
                } catch (CancellationException unused2) {
                    kaaVar.cancel(false);
                    return;
                } catch (RuntimeException e2) {
                    e = e2;
                    kaaVar.n(e);
                    return;
                } catch (ExecutionException e3) {
                    e = e3;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    kaaVar.n(e);
                    return;
                }
            case 26:
                kaa kaaVar2 = (kaa) this.c;
                hh6 hh6Var = (hh6) this.b;
                l9a l9aVar = (l9a) this.d;
                try {
                    if (!(kaaVar2.a instanceof h2)) {
                        hh6Var.run();
                        kaaVar2.m(l9aVar);
                        break;
                    }
                } catch (Throwable th2) {
                    kaaVar2.n(th2);
                    return;
                }
                break;
            case 27:
                int[] iArr3 = (int[]) this.c;
                xjf[] xjfVarArr = (xjf[]) this.b;
                Runnable runnable4 = (Runnable) this.d;
                Pattern pattern = Utilities.a;
                int i23 = iArr3[0] + 1;
                iArr3[0] = i23;
                if (i23 == xjfVarArr.length) {
                    runnable4.run();
                    break;
                }
                break;
            case 28:
                ((VideoAds) this.c).lambda$show$3((w31) this.b, (zvc) this.d);
                break;
            default:
                ((VideoAds) this.c).lambda$show$5((w31) this.b, (boolean[]) this.d);
                break;
        }
    }

    public /* synthetic */ r2b(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}
