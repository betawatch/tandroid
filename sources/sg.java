// default package

import android.os.Build;
import j$.util.Objects;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sg implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sg(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        Comparator waVar;
        Comparator waVar2;
        byte b = this.a;
        byte b2 = 20;
        byte b3 = 14;
        byte b4 = 11;
        byte b5 = 2;
        byte b6 = 9;
        byte b7 = 1;
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                k5 k5Var = (k5) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    wp7.w1(k5Var.a).f4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                an.h3(new t47(obj, (Object) tL_error, (Object) tLObject, b6));
                return;
            case 2:
                an.h3(new t47(obj, (Object) tL_error, (Object) tLObject, b3));
                return;
            case 3:
                an.h3(new y20((hm0) obj, tLObject, (byte) 10));
                return;
            case 4:
                wja wjaVar = (wja) obj;
                if (tLObject != null) {
                    uic uicVar = (uic) tLObject;
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < uicVar.countries.size(); i2++) {
                        TLRPC.TL_help_country tL_help_country = uicVar.countries.get(i2);
                        String str = tL_help_country.name;
                        if (str != null) {
                            tL_help_country.default_name = str;
                        }
                        if (!tL_help_country.hidden && !tL_help_country.iso2.equalsIgnoreCase("FT")) {
                            String upperCase = tL_help_country.default_name.substring(0, 1).toUpperCase();
                            List list = (List) hashMap.get(upperCase);
                            if (list == null) {
                                list = new ArrayList();
                                hashMap.put(upperCase, list);
                                arrayList.add(upperCase);
                            }
                            list.add(tL_help_country);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 24) {
                        Collator collator = Collator.getInstance(oo6.D0().y != null ? oo6.D0().y : Locale.getDefault());
                        Objects.requireNonNull(collator);
                        waVar = new fq0(collator, objArr2 == true ? 1 : 0);
                    } else {
                        waVar = new wa((byte) 9);
                    }
                    Collections.sort(arrayList, waVar);
                    Iterator it = hashMap.values().iterator();
                    while (it.hasNext()) {
                        Collections.sort((List) it.next(), new gq0(waVar, objArr == true ? 1 : 0));
                    }
                    an.h3(new t47(wjaVar, hashMap, arrayList, b2));
                    return;
                }
                return;
            case 5:
                xi2 xi2Var = (xi2) obj;
                if (tLObject != null) {
                    uic uicVar2 = (uic) tLObject;
                    HashMap hashMap2 = new HashMap();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i3 = 0; i3 < uicVar2.countries.size(); i3++) {
                        TLRPC.TL_help_country tL_help_country2 = uicVar2.countries.get(i3);
                        boolean equalsIgnoreCase = tL_help_country2.iso2.equalsIgnoreCase("FT");
                        String str2 = tL_help_country2.name;
                        if (str2 != null) {
                            tL_help_country2.default_name = str2;
                        }
                        if (!tL_help_country2.hidden || equalsIgnoreCase) {
                            if (equalsIgnoreCase) {
                                String M0 = oo6.M0(2131750439, null);
                                tL_help_country2.default_name = M0;
                                tL_help_country2.name = M0;
                            }
                            String upperCase2 = tL_help_country2.default_name.substring(0, 1).toUpperCase();
                            List list2 = (List) hashMap2.get(upperCase2);
                            if (list2 == null) {
                                list2 = new ArrayList();
                                hashMap2.put(upperCase2, list2);
                                arrayList2.add(upperCase2);
                            }
                            list2.add(tL_help_country2);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 24) {
                        Collator collator2 = Collator.getInstance(oo6.D0().y != null ? oo6.D0().y : Locale.getDefault());
                        Objects.requireNonNull(collator2);
                        waVar2 = new fq0(collator2, objArr3 == true ? 1 : 0);
                    } else {
                        waVar2 = new wa((byte) 9);
                    }
                    Collections.sort(arrayList2, waVar2);
                    Iterator it2 = hashMap2.values().iterator();
                    while (it2.hasNext()) {
                        Collections.sort((List) it2.next(), new gq0(waVar2, b7));
                    }
                    an.h3(new t47((Object) xi2Var, (Object) hashMap2, (Object) arrayList2, (byte) 22));
                    return;
                }
                return;
            case 6:
                an.h3(new y20((yv0) obj, tLObject, (byte) 19));
                return;
            case 7:
                an.h3(new y20((zv0) obj, tLObject, b2));
                return;
            case 8:
                an.h3(new a31((r61) obj, tLObject, (byte) 4));
                return;
            case 9:
                z61 z61Var = (z61) obj;
                z61Var.getClass();
                an.h3(new fy0(z61Var, tL_error, tLObject, (byte) 5));
                return;
            case 10:
                an.h3(new fy0((fc1) obj, tL_error, tLObject, (byte) 12));
                return;
            case 11:
                an.h3(new u02((m52) obj, tL_error, b4));
                return;
            case 12:
                an.h3(new wc2((xc2) obj, objArr4 == true ? 1 : 0));
                return;
            case 13:
                an.h3(new be2((ke2) obj, tLObject, objArr5 == true ? 1 : 0));
                return;
            case 14:
                gk2 gk2Var = (gk2) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    gk2Var.getMessagesController().f4(updates, false);
                    if (updates.chats.isEmpty()) {
                        return;
                    }
                    an.i3(new be2(gk2Var, updates, (byte) 15), 1000L);
                    return;
                }
                return;
            case 15:
                sy2 sy2Var = (sy2) obj;
                sy2Var.getClass();
                an.h3(new gy2(sy2Var, b5));
                return;
            case 16:
                an.h3(new rz2((p63) obj, tLObject, b3));
                return;
            case 17:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                dataSettingsActivity.getClass();
                an.h3(new xb3(dataSettingsActivity, objArr6 == true ? 1 : 0));
                return;
            case 18:
                an.h3(new tj3((pq3) obj, tLObject, b6));
                return;
            case 19:
                xr3 xr3Var = (xr3) obj;
                xr3Var.getClass();
                an.h3(new tj3(xr3Var, tLObject, b4));
                return;
            case 20:
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                if (tLObject instanceof Vector) {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList<T> arrayList4 = ((Vector) tLObject).objects;
                    int size = arrayList4.size();
                    while (i < size) {
                        Object obj2 = arrayList4.get(i);
                        i++;
                        if (obj2 instanceof o8c) {
                            o8c o8cVar = (o8c) obj2;
                            if (o8cVar.document instanceof TLRPC.TL_document) {
                                arrayList3.add(o8cVar);
                            }
                        }
                    }
                    synchronized (cu3.class) {
                        cu3.a = arrayList3;
                        cu3.l(arrayList3);
                    }
                    lk4.b("Dictation: speech models: " + arrayList3.size() + " from the server");
                    DictationAsr.r0();
                    DictationAsr.v();
                } else {
                    dd9.r(tL_error != null ? tL_error.text : null, new StringBuilder("Dictation: speech models: list failed: "));
                }
                synchronized (cu3.class) {
                    cu3.c = null;
                }
                countDownLatch.countDown();
                return;
            case 21:
                an.h3(new zi2((bx3) obj, tLObject, b5));
                return;
            case 22:
                an.h3(new d34((e34) obj, tLObject, objArr7 == true ? 1 : 0));
                return;
            case 23:
                an.h3(new d34((f74) obj, tLObject, (byte) 3));
                return;
            case 24:
                n84 n84Var = (n84) obj;
                if (tLObject != null) {
                    an.h3(new d34(n84Var, tLObject, (byte) 7));
                    return;
                }
                return;
            case 25:
                qj4 qj4Var = (qj4) obj;
                if (tL_error != null) {
                    qj4Var.h(0, false);
                    return;
                }
                if (tLObject instanceof Vector) {
                    qj4Var.F0 = false;
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        if (qj4Var.r0 == null) {
                            qj4Var.r0 = new HashMap();
                        }
                        for (int i4 = 0; i4 < vector.objects.size(); i4++) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector.objects.get(i4);
                            qj4Var.r0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                        }
                    }
                    for (int i5 = 0; i5 < qj4Var.J0.size(); i5++) {
                        pj4 pj4Var = (pj4) qj4Var.J0.get(i5);
                        if (qj4Var.N != null || qj4Var.b0 == pj4Var.e) {
                            qj4Var.J0.remove(i5);
                            if (qj4Var.k(pj4Var, null)) {
                                return;
                            }
                            TLRPC.TL_upload_file tL_upload_file = pj4Var.f;
                            if (tL_upload_file != null) {
                                tL_upload_file.disableFree = false;
                                tL_upload_file.freeResources();
                                return;
                            }
                            TLRPC.TL_upload_webFile tL_upload_webFile = pj4Var.g;
                            if (tL_upload_webFile != null) {
                                tL_upload_webFile.disableFree = false;
                                tL_upload_webFile.freeResources();
                                return;
                            }
                            TLRPC.TL_upload_cdnFile tL_upload_cdnFile = pj4Var.h;
                            if (tL_upload_cdnFile != null) {
                                tL_upload_cdnFile.disableFree = false;
                                tL_upload_cdnFile.freeResources();
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 26:
                an.h3(new in4(obj, (Object) tL_error, (Object) tLObject, (byte) (objArr8 == true ? 1 : 0)));
                return;
            case 27:
                qp4 qp4Var = (qp4) obj;
                if (qp4Var != null) {
                    an.h3(qp4Var);
                    return;
                }
                return;
            case 28:
                an.h3(new dn4((ld5) obj, tLObject, (byte) 25));
                return;
            default:
                an.h3(new in4(obj, (Object) tL_error, (Object) tLObject, (byte) 21));
                return;
        }
    }
}
