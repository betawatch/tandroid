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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                    kq7.w1(k5Var.a).f4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                an.h3(new h57((gu) obj, tL_error, tLObject, b6));
                return;
            case 2:
                an.h3(new h57((vf0) obj, tL_error, tLObject, b3));
                return;
            case 3:
                an.h3(new y20((hm0) obj, tLObject, (byte) 10));
                return;
            case 4:
                wka wkaVar = (wka) obj;
                if (tLObject != null) {
                    ckc ckcVar = (ckc) tLObject;
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < ckcVar.countries.size(); i2++) {
                        TLRPC.TL_help_country tL_help_country = ckcVar.countries.get(i2);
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
                        Collator collator = Collator.getInstance(qo6.D0().y != null ? qo6.D0().y : Locale.getDefault());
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
                    an.h3(new h57(wkaVar, hashMap, arrayList, b2));
                    return;
                }
                return;
            case 5:
                yi2 yi2Var = (yi2) obj;
                if (tLObject != null) {
                    ckc ckcVar2 = (ckc) tLObject;
                    HashMap hashMap2 = new HashMap();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i3 = 0; i3 < ckcVar2.countries.size(); i3++) {
                        TLRPC.TL_help_country tL_help_country2 = ckcVar2.countries.get(i3);
                        boolean equalsIgnoreCase = tL_help_country2.iso2.equalsIgnoreCase("FT");
                        String str2 = tL_help_country2.name;
                        if (str2 != null) {
                            tL_help_country2.default_name = str2;
                        }
                        if (!tL_help_country2.hidden || equalsIgnoreCase) {
                            if (equalsIgnoreCase) {
                                String M0 = qo6.M0(2131750439, null);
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
                        Collator collator2 = Collator.getInstance(qo6.D0().y != null ? qo6.D0().y : Locale.getDefault());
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
                    an.h3(new h57((Object) yi2Var, (Object) hashMap2, (Object) arrayList2, (byte) 22));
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
                an.h3(new b31((s61) obj, tLObject, (byte) 4));
                return;
            case 9:
                a71 a71Var = (a71) obj;
                a71Var.getClass();
                an.h3(new fy0(a71Var, tL_error, tLObject, (byte) 5));
                return;
            case 10:
                an.h3(new fy0((gc1) obj, tL_error, tLObject, (byte) 12));
                return;
            case 11:
                an.h3(new v02((n52) obj, tL_error, b4));
                return;
            case 12:
                an.h3(new xc2((yc2) obj, objArr4 == true ? 1 : 0));
                return;
            case 13:
                an.h3(new ce2((le2) obj, tLObject, objArr5 == true ? 1 : 0));
                return;
            case 14:
                hk2 hk2Var = (hk2) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    hk2Var.getMessagesController().f4(updates, false);
                    if (updates.chats.isEmpty()) {
                        return;
                    }
                    an.i3(new ce2(hk2Var, updates, (byte) 15), 1000L);
                    return;
                }
                return;
            case 15:
                ty2 ty2Var = (ty2) obj;
                ty2Var.getClass();
                an.h3(new hy2(ty2Var, b5));
                return;
            case 16:
                an.h3(new sz2((q63) obj, tLObject, b3));
                return;
            case 17:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                dataSettingsActivity.getClass();
                an.h3(new yb3(dataSettingsActivity, objArr6 == true ? 1 : 0));
                return;
            case 18:
                an.h3(new uj3((qq3) obj, tLObject, b6));
                return;
            case 19:
                yr3 yr3Var = (yr3) obj;
                yr3Var.getClass();
                an.h3(new uj3(yr3Var, tLObject, b4));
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
                        if (obj2 instanceof w9c) {
                            w9c w9cVar = (w9c) obj2;
                            if (w9cVar.document instanceof TLRPC.TL_document) {
                                arrayList3.add(w9cVar);
                            }
                        }
                    }
                    synchronized (du3.class) {
                        du3.a = arrayList3;
                        du3.l(arrayList3);
                    }
                    mk4.b("Dictation: speech models: " + arrayList3.size() + " from the server");
                    DictationAsr.r0();
                    DictationAsr.v();
                } else {
                    de9.r(tL_error != null ? tL_error.text : null, new StringBuilder("Dictation: speech models: list failed: "));
                }
                synchronized (du3.class) {
                    du3.c = null;
                }
                countDownLatch.countDown();
                return;
            case 21:
                an.h3(new aj2((cx3) obj, tLObject, b5));
                return;
            case 22:
                an.h3(new e34((f34) obj, tLObject, objArr7 == true ? 1 : 0));
                return;
            case 23:
                an.h3(new e34((g74) obj, tLObject, (byte) 3));
                return;
            case 24:
                o84 o84Var = (o84) obj;
                if (tLObject != null) {
                    an.h3(new e34(o84Var, tLObject, (byte) 7));
                    return;
                }
                return;
            case 25:
                rj4 rj4Var = (rj4) obj;
                if (tL_error != null) {
                    rj4Var.h(0, false);
                    return;
                }
                if (tLObject instanceof Vector) {
                    rj4Var.F0 = false;
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        if (rj4Var.r0 == null) {
                            rj4Var.r0 = new HashMap();
                        }
                        for (int i4 = 0; i4 < vector.objects.size(); i4++) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector.objects.get(i4);
                            rj4Var.r0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                        }
                    }
                    for (int i5 = 0; i5 < rj4Var.J0.size(); i5++) {
                        qj4 qj4Var = (qj4) rj4Var.J0.get(i5);
                        if (rj4Var.N != null || rj4Var.b0 == qj4Var.e) {
                            rj4Var.J0.remove(i5);
                            if (rj4Var.k(qj4Var, null)) {
                                return;
                            }
                            TLRPC.TL_upload_file tL_upload_file = qj4Var.f;
                            if (tL_upload_file != null) {
                                tL_upload_file.disableFree = false;
                                tL_upload_file.freeResources();
                                return;
                            }
                            TLRPC.TL_upload_webFile tL_upload_webFile = qj4Var.g;
                            if (tL_upload_webFile != null) {
                                tL_upload_webFile.disableFree = false;
                                tL_upload_webFile.freeResources();
                                return;
                            }
                            TLRPC.TL_upload_cdnFile tL_upload_cdnFile = qj4Var.h;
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
                an.h3(new jn4(obj, (Object) tL_error, (Object) tLObject, (byte) (objArr8 == true ? 1 : 0)));
                return;
            case 27:
                rp4 rp4Var = (rp4) obj;
                if (rp4Var != null) {
                    an.h3(rp4Var);
                    return;
                }
                return;
            case 28:
                an.h3(new en4((md5) obj, tLObject, (byte) 25));
                return;
            default:
                an.h3(new jn4(obj, (Object) tL_error, (Object) tLObject, (byte) 21));
                return;
        }
    }
}
