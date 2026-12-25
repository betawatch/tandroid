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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ug implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ug(Object obj, byte b) {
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
                    cq7.w1(k5Var.a).e4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                cn.g3(new z47(obj, (Object) tL_error, (Object) tLObject, b6));
                return;
            case 2:
                cn.g3(new z47(obj, (Object) tL_error, (Object) tLObject, b3));
                return;
            case 3:
                cn.g3(new a30((km0) obj, tLObject, (byte) 10));
                return;
            case 4:
                dka dkaVar = (dka) obj;
                if (tLObject != null) {
                    TLRPC.TL_help_countriesList tL_help_countriesList = (TLRPC.TL_help_countriesList) tLObject;
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < tL_help_countriesList.countries.size(); i2++) {
                        TLRPC.TL_help_country tL_help_country = tL_help_countriesList.countries.get(i2);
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
                        Collator collator = Collator.getInstance(uo6.D0().y != null ? uo6.D0().y : Locale.getDefault());
                        Objects.requireNonNull(collator);
                        waVar = new iq0(collator, objArr2 == true ? 1 : 0);
                    } else {
                        waVar = new wa((byte) 9);
                    }
                    Collections.sort(arrayList, waVar);
                    Iterator it = hashMap.values().iterator();
                    while (it.hasNext()) {
                        Collections.sort((List) it.next(), new jq0(waVar, objArr == true ? 1 : 0));
                    }
                    cn.g3(new z47(dkaVar, hashMap, arrayList, b2));
                    return;
                }
                return;
            case 5:
                fj2 fj2Var = (fj2) obj;
                if (tLObject != null) {
                    TLRPC.TL_help_countriesList tL_help_countriesList2 = (TLRPC.TL_help_countriesList) tLObject;
                    HashMap hashMap2 = new HashMap();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i3 = 0; i3 < tL_help_countriesList2.countries.size(); i3++) {
                        TLRPC.TL_help_country tL_help_country2 = tL_help_countriesList2.countries.get(i3);
                        boolean equalsIgnoreCase = tL_help_country2.iso2.equalsIgnoreCase("FT");
                        String str2 = tL_help_country2.name;
                        if (str2 != null) {
                            tL_help_country2.default_name = str2;
                        }
                        if (!tL_help_country2.hidden || equalsIgnoreCase) {
                            if (equalsIgnoreCase) {
                                String M0 = uo6.M0(2131750439, null);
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
                        Collator collator2 = Collator.getInstance(uo6.D0().y != null ? uo6.D0().y : Locale.getDefault());
                        Objects.requireNonNull(collator2);
                        waVar2 = new iq0(collator2, objArr3 == true ? 1 : 0);
                    } else {
                        waVar2 = new wa((byte) 9);
                    }
                    Collections.sort(arrayList2, waVar2);
                    Iterator it2 = hashMap2.values().iterator();
                    while (it2.hasNext()) {
                        Collections.sort((List) it2.next(), new jq0(waVar2, b7));
                    }
                    cn.g3(new z47((Object) fj2Var, (Object) hashMap2, (Object) arrayList2, (byte) 22));
                    return;
                }
                return;
            case 6:
                cn.g3(new a30((cw0) obj, tLObject, (byte) 19));
                return;
            case 7:
                cn.g3(new a30((dw0) obj, tLObject, b2));
                return;
            case 8:
                cn.g3(new f31((w61) obj, tLObject, (byte) 4));
                return;
            case 9:
                e71 e71Var = (e71) obj;
                e71Var.getClass();
                cn.g3(new jy0(e71Var, tL_error, tLObject, (byte) 5));
                return;
            case 10:
                cn.g3(new jy0((kc1) obj, tL_error, tLObject, (byte) 12));
                return;
            case 11:
                cn.g3(new a12((s52) obj, tL_error, b4));
                return;
            case 12:
                cn.g3(new dd2((ed2) obj, objArr4 == true ? 1 : 0));
                return;
            case 13:
                cn.g3(new je2((se2) obj, tLObject, objArr5 == true ? 1 : 0));
                return;
            case 14:
                ok2 ok2Var = (ok2) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ok2Var.getMessagesController().e4(updates, false);
                    if (updates.chats.isEmpty()) {
                        return;
                    }
                    cn.h3(new je2(ok2Var, updates, (byte) 15), 1000L);
                    return;
                }
                return;
            case 15:
                zy2 zy2Var = (zy2) obj;
                zy2Var.getClass();
                cn.g3(new ny2(zy2Var, b5));
                return;
            case 16:
                cn.g3(new yz2((w63) obj, tLObject, b3));
                return;
            case 17:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                dataSettingsActivity.getClass();
                cn.g3(new ec3(dataSettingsActivity, objArr6 == true ? 1 : 0));
                return;
            case 18:
                cn.g3(new bk3((vq3) obj, tLObject, b6));
                return;
            case 19:
                lea leaVar = (lea) obj;
                leaVar.getClass();
                cn.g3(new bk3(leaVar, tLObject, b4));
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
                        if (obj2 instanceof TLRPC.TL_transcriptionModel) {
                            TLRPC.TL_transcriptionModel tL_transcriptionModel = (TLRPC.TL_transcriptionModel) obj2;
                            if (tL_transcriptionModel.document instanceof TLRPC.TL_document) {
                                arrayList3.add(tL_transcriptionModel);
                            }
                        }
                    }
                    synchronized (hu3.class) {
                        hu3.a = arrayList3;
                        hu3.l(arrayList3);
                    }
                    rk4.b("Dictation: speech models: " + arrayList3.size() + " from the server");
                    DictationAsr.r0();
                    DictationAsr.v();
                } else {
                    hd9.r(tL_error != null ? tL_error.text : null, new StringBuilder("Dictation: speech models: list failed: "));
                }
                synchronized (hu3.class) {
                    hu3.c = null;
                }
                countDownLatch.countDown();
                return;
            case 21:
                cn.g3(new hj2((gx3) obj, tLObject, b5));
                return;
            case 22:
                cn.g3(new h34((i34) obj, tLObject, objArr7 == true ? 1 : 0));
                return;
            case 23:
                cn.g3(new h34((k74) obj, tLObject, (byte) 3));
                return;
            case 24:
                s84 s84Var = (s84) obj;
                if (tLObject != null) {
                    cn.g3(new h34(s84Var, tLObject, (byte) 7));
                    return;
                }
                return;
            case 25:
                wj4 wj4Var = (wj4) obj;
                if (tL_error != null) {
                    wj4Var.h(0, false);
                    return;
                }
                if (tLObject instanceof Vector) {
                    wj4Var.F0 = false;
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        if (wj4Var.r0 == null) {
                            wj4Var.r0 = new HashMap();
                        }
                        for (int i4 = 0; i4 < vector.objects.size(); i4++) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector.objects.get(i4);
                            wj4Var.r0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                        }
                    }
                    for (int i5 = 0; i5 < wj4Var.J0.size(); i5++) {
                        vj4 vj4Var = (vj4) wj4Var.J0.get(i5);
                        if (wj4Var.N != null || wj4Var.b0 == vj4Var.e) {
                            wj4Var.J0.remove(i5);
                            if (wj4Var.k(vj4Var, null)) {
                                return;
                            }
                            TLRPC.TL_upload_file tL_upload_file = vj4Var.f;
                            if (tL_upload_file != null) {
                                tL_upload_file.disableFree = false;
                                tL_upload_file.freeResources();
                                return;
                            }
                            TLRPC.TL_upload_webFile tL_upload_webFile = vj4Var.g;
                            if (tL_upload_webFile != null) {
                                tL_upload_webFile.disableFree = false;
                                tL_upload_webFile.freeResources();
                                return;
                            }
                            TLRPC.TL_upload_cdnFile tL_upload_cdnFile = vj4Var.h;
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
                cn.g3(new on4(obj, (Object) tL_error, (Object) tLObject, (byte) (objArr8 == true ? 1 : 0)));
                return;
            case 27:
                yp4 yp4Var = (yp4) obj;
                if (yp4Var != null) {
                    cn.g3(yp4Var);
                    return;
                }
                return;
            case 28:
                cn.g3(new jn4((pd5) obj, tLObject, (byte) 25));
                return;
            default:
                cn.g3(new on4(obj, (Object) tL_error, (Object) tLObject, (byte) 21));
                return;
        }
    }
}
