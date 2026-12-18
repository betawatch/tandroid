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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uf implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        Comparator waVar;
        Comparator waVar2;
        int i;
        byte b = this.a;
        byte b2 = 14;
        byte b3 = 10;
        byte b4 = 29;
        byte b5 = 2;
        String str = null;
        byte b6 = 9;
        int i2 = 0;
        Object[] objArr = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                k5 k5Var = (k5) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    ep7.s1(k5Var.a).Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 1:
                cm.f3(new e47(obj, (Object) tL_error, (Object) tLObject, b6));
                return;
            case 2:
                cm.f3(new e47(obj, (Object) tL_error, (Object) tLObject, b2));
                return;
            case 3:
                cm.f3(new n40((kl0) obj, tLObject, b6));
                return;
            case 4:
                lja ljaVar = (lja) obj;
                if (tLObject != null) {
                    TLRPC.TL_help_countriesList tL_help_countriesList = (TLRPC.TL_help_countriesList) tLObject;
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_help_countriesList.countries.size(); i3++) {
                        TLRPC.TL_help_country tL_help_country = tL_help_countriesList.countries.get(i3);
                        String str2 = tL_help_country.name;
                        if (str2 != null) {
                            tL_help_country.default_name = str2;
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
                        Collator collator = Collator.getInstance(on6.D0().y != null ? on6.D0().y : Locale.getDefault());
                        Objects.requireNonNull(collator);
                        waVar = new jp0(collator, (byte) 0);
                    } else {
                        waVar = new wa((byte) 9);
                    }
                    Collections.sort(arrayList, waVar);
                    Iterator it = hashMap.values().iterator();
                    while (it.hasNext()) {
                        Collections.sort((List) it.next(), new kp0(waVar, (byte) 0));
                    }
                    cm.f3(new e47((Object) ljaVar, (Object) hashMap, (Object) arrayList, (byte) 20));
                    return;
                }
                return;
            case 5:
                di2 di2Var = (di2) obj;
                if (tLObject != null) {
                    TLRPC.TL_help_countriesList tL_help_countriesList2 = (TLRPC.TL_help_countriesList) tLObject;
                    HashMap hashMap2 = new HashMap();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i4 = 0; i4 < tL_help_countriesList2.countries.size(); i4++) {
                        TLRPC.TL_help_country tL_help_country2 = tL_help_countriesList2.countries.get(i4);
                        boolean equalsIgnoreCase = tL_help_country2.iso2.equalsIgnoreCase("FT");
                        String str3 = tL_help_country2.name;
                        if (str3 != null) {
                            tL_help_country2.default_name = str3;
                        }
                        if (!tL_help_country2.hidden || equalsIgnoreCase) {
                            if (equalsIgnoreCase) {
                                String M0 = on6.M0(2131750475, null);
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
                        Collator collator2 = Collator.getInstance(on6.D0().y != null ? on6.D0().y : Locale.getDefault());
                        Objects.requireNonNull(collator2);
                        waVar2 = new jp0(collator2, (byte) 0);
                    } else {
                        waVar2 = new wa((byte) 9);
                    }
                    Collections.sort(arrayList2, waVar2);
                    Iterator it2 = hashMap2.values().iterator();
                    while (it2.hasNext()) {
                        Collections.sort((List) it2.next(), new kp0(waVar2, (byte) 1));
                    }
                    cm.f3(new e47((Object) di2Var, (Object) hashMap2, (Object) arrayList2, (byte) 22));
                    return;
                }
                return;
            case 6:
                cm.f3(new n40((ev0) obj, tLObject, (byte) 18));
                return;
            case 7:
                cm.f3(new n40((fv0) obj, tLObject, (byte) 19));
                return;
            case 8:
                cm.f3(new m21((y51) obj, tLObject, (byte) 3));
                return;
            case 9:
                g61 g61Var = (g61) obj;
                g61Var.getClass();
                cm.f3(new lx0(g61Var, tL_error, tLObject, (byte) 5));
                return;
            case 10:
                cm.f3(new lx0((nb1) obj, tL_error, tLObject, (byte) 12));
                return;
            case 11:
                cm.f3(new e02((x42) obj, tL_error, b3));
                return;
            case 12:
                cm.f3(new fq1((ec2) obj, (byte) 27));
                return;
            case 13:
                cm.f3(new e02((sd2) obj, tLObject, b4));
                return;
            case 14:
                mj2 mj2Var = (mj2) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    mj2Var.getMessagesController().Z3(updates, false);
                    if (updates.chats.isEmpty()) {
                        return;
                    }
                    cm.g3(new nd2(mj2Var, updates, (byte) 14), 1000L);
                    return;
                }
                return;
            case 15:
                yx2 yx2Var = (yx2) obj;
                yx2Var.getClass();
                cm.f3(new mx2(yx2Var, b5));
                return;
            case 16:
                cm.f3(new xy2((v53) obj, tLObject, (byte) 13));
                return;
            case 17:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                dataSettingsActivity.getClass();
                cm.f3(new cb3(dataSettingsActivity, objArr == true ? 1 : 0));
                return;
            case 18:
                cm.f3(new gj3((sp3) obj, tLObject, (byte) 8));
                return;
            case 19:
                ar3 ar3Var = (ar3) obj;
                ar3Var.getClass();
                cm.f3(new gj3(ar3Var, tLObject, b3));
                return;
            case 20:
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                if (tLObject instanceof Vector) {
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList<T> arrayList4 = ((Vector) tLObject).objects;
                    int size = arrayList4.size();
                    while (i2 < size) {
                        Object obj2 = arrayList4.get(i2);
                        i2++;
                        if (obj2 instanceof TLRPC.TL_transcriptionModel) {
                            TLRPC.TL_transcriptionModel tL_transcriptionModel = (TLRPC.TL_transcriptionModel) obj2;
                            if (tL_transcriptionModel.document instanceof TLRPC.TL_document) {
                                arrayList3.add(tL_transcriptionModel);
                            }
                        }
                    }
                    synchronized (ct3.class) {
                        ct3.a = arrayList3;
                        ct3.l(arrayList3);
                    }
                    pj4.b("Dictation: speech models: " + arrayList3.size() + " from the server");
                    DictationAsr.g0();
                    DictationAsr.p();
                } else {
                    le9.s(tL_error != null ? tL_error.text : null, new StringBuilder("Dictation: speech models: list failed: "));
                }
                synchronized (ct3.class) {
                    ct3.c = null;
                }
                countDownLatch.countDown();
                return;
            case 21:
                cm.f3(new fi2((bw3) obj, tLObject, b5));
                return;
            case 22:
                cm.f3(new gj3((c24) obj, tLObject, b4));
                return;
            case 23:
                cm.f3(new s34((f64) obj, tLObject, b5));
                return;
            case 24:
                n74 n74Var = (n74) obj;
                if (tLObject != null) {
                    cm.f3(new s34(n74Var, tLObject, (byte) 6));
                    return;
                }
                return;
            case 25:
                xf xfVar = (xf) obj;
                if (tL_error != null) {
                    str = tL_error.text;
                    i = tL_error.code;
                } else {
                    i = 0;
                }
                boolean z = tLObject instanceof TLRPC.TL_boolTrue;
                int i5 = -3;
                if (str == null) {
                    if (z) {
                        i5 = -1;
                    }
                } else if (str.equals("ACCESS_DENIED")) {
                    i5 = -2;
                } else {
                    if (i == 420) {
                        try {
                            i5 = Math.max(0, Integer.parseInt(str.substring(str.lastIndexOf(95) + 1)));
                        } catch (NumberFormatException unused) {
                        }
                    }
                    if (i < 0 || i >= 500 || str.contains("TIMEOUT") || str.equals("ENGINE_SWITCHED") || str.equals("TL_VERIFICATION_ERROR")) {
                        i5 = -4;
                    }
                }
                qh4.e.postRunnable(new k43(xfVar, i5, b6), 0L);
                return;
            case 26:
                ui4 ui4Var = (ui4) obj;
                if (tL_error != null) {
                    ui4Var.h(0, false);
                    return;
                }
                if (tLObject instanceof Vector) {
                    ui4Var.E0 = false;
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        if (ui4Var.q0 == null) {
                            ui4Var.q0 = new HashMap();
                        }
                        for (int i6 = 0; i6 < vector.objects.size(); i6++) {
                            TLRPC.TL_fileHash tL_fileHash = (TLRPC.TL_fileHash) vector.objects.get(i6);
                            ui4Var.q0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                        }
                    }
                    for (int i7 = 0; i7 < ui4Var.I0.size(); i7++) {
                        ti4 ti4Var = (ti4) ui4Var.I0.get(i7);
                        if (ui4Var.M != null || ui4Var.a0 == ti4Var.e) {
                            ui4Var.I0.remove(i7);
                            if (ui4Var.k(ti4Var, null)) {
                                return;
                            }
                            TLRPC.TL_upload_file tL_upload_file = ti4Var.f;
                            if (tL_upload_file != null) {
                                tL_upload_file.disableFree = false;
                                tL_upload_file.freeResources();
                                return;
                            }
                            TLRPC.TL_upload_webFile tL_upload_webFile = ti4Var.g;
                            if (tL_upload_webFile != null) {
                                tL_upload_webFile.disableFree = false;
                                tL_upload_webFile.freeResources();
                                return;
                            }
                            TLRPC.TL_upload_cdnFile tL_upload_cdnFile = ti4Var.h;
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
            case 27:
                cm.f3(new l43((pm4) obj, tL_error, tLObject, (byte) 28));
                return;
            case 28:
                to4 to4Var = (to4) obj;
                if (to4Var != null) {
                    cm.f3(to4Var);
                    return;
                }
                return;
            default:
                cm.f3(new cx2((rvc) obj, tLObject, tL_error, (byte) 1));
                return;
        }
    }
}
