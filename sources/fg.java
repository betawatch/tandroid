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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fg implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fg(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        Comparator uaVar;
        Comparator uaVar2;
        byte b = this.a;
        byte b2 = 10;
        byte b3 = 15;
        byte b4 = 11;
        byte b5 = 2;
        byte b6 = 9;
        byte b7 = 1;
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                j5 j5Var = (j5) obj;
                if (tLObject instanceof y1d) {
                    mk7.w1(j5Var.a).d4((y1d) tLObject, false);
                    return;
                }
                return;
            case 1:
                nm.h3(new qz6((st) obj, tL_error, tLObject, b2));
                return;
            case 2:
                nm.h3(new qz6((cf0) obj, tL_error, tLObject, b3));
                return;
            case 3:
                nm.h3(new j20((ml0) obj, tLObject, b2));
                return;
            case 4:
                nca ncaVar = (nca) obj;
                if (tLObject != null) {
                    lbd lbdVar = (lbd) tLObject;
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < lbdVar.countries.size(); i2++) {
                        nbd nbdVar = lbdVar.countries.get(i2);
                        String str = nbdVar.name;
                        if (str != null) {
                            nbdVar.default_name = str;
                        }
                        if (!nbdVar.hidden && !nbdVar.iso2.equalsIgnoreCase("FT")) {
                            String upperCase = nbdVar.default_name.substring(0, 1).toUpperCase();
                            List list = (List) hashMap.get(upperCase);
                            if (list == null) {
                                list = new ArrayList();
                                hashMap.put(upperCase, list);
                                arrayList.add(upperCase);
                            }
                            list.add(nbdVar);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 24) {
                        Collator collator = Collator.getInstance(fj6.D0().y != null ? fj6.D0().y : Locale.getDefault());
                        Objects.requireNonNull(collator);
                        uaVar = new jp0(collator, (byte) 0);
                    } else {
                        uaVar = new ua((byte) 9);
                    }
                    Collections.sort(arrayList, uaVar);
                    Iterator it = hashMap.values().iterator();
                    while (it.hasNext()) {
                        Collections.sort((List) it.next(), new kp0(uaVar, (byte) 0));
                    }
                    nm.h3(new qz6((Object) ncaVar, (Object) hashMap, (Object) arrayList, (byte) 21));
                    return;
                }
                return;
            case 5:
                ng2 ng2Var = (ng2) obj;
                if (tLObject != null) {
                    lbd lbdVar2 = (lbd) tLObject;
                    HashMap hashMap2 = new HashMap();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i3 = 0; i3 < lbdVar2.countries.size(); i3++) {
                        nbd nbdVar2 = lbdVar2.countries.get(i3);
                        boolean equalsIgnoreCase = nbdVar2.iso2.equalsIgnoreCase("FT");
                        String str2 = nbdVar2.name;
                        if (str2 != null) {
                            nbdVar2.default_name = str2;
                        }
                        if (!nbdVar2.hidden || equalsIgnoreCase) {
                            if (equalsIgnoreCase) {
                                String M0 = fj6.M0(2131750439, null);
                                nbdVar2.default_name = M0;
                                nbdVar2.name = M0;
                            }
                            String upperCase2 = nbdVar2.default_name.substring(0, 1).toUpperCase();
                            List list2 = (List) hashMap2.get(upperCase2);
                            if (list2 == null) {
                                list2 = new ArrayList();
                                hashMap2.put(upperCase2, list2);
                                arrayList2.add(upperCase2);
                            }
                            list2.add(nbdVar2);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 24) {
                        Collator collator2 = Collator.getInstance(fj6.D0().y != null ? fj6.D0().y : Locale.getDefault());
                        Objects.requireNonNull(collator2);
                        uaVar2 = new jp0(collator2, (byte) 0);
                    } else {
                        uaVar2 = new ua((byte) 9);
                    }
                    Collections.sort(arrayList2, uaVar2);
                    Iterator it2 = hashMap2.values().iterator();
                    while (it2.hasNext()) {
                        Collections.sort((List) it2.next(), new kp0(uaVar2, (byte) 1));
                    }
                    nm.h3(new qz6((Object) ng2Var, (Object) hashMap2, (Object) arrayList2, (byte) 23));
                    return;
                }
                return;
            case 6:
                nm.h3(new j20((yu0) obj, tLObject, (byte) 19));
                return;
            case 7:
                nm.h3(new j20((zu0) obj, tLObject, (byte) 20));
                return;
            case 8:
                nm.h3(new a21((q51) obj, tLObject, (byte) 4));
                return;
            case 9:
                y51 y51Var = (y51) obj;
                y51Var.getClass();
                nm.h3(new kw0(y51Var, tL_error, tLObject, (byte) 6));
                return;
            case 10:
                nm.h3(new kw0((ab1) obj, tL_error, tLObject, (byte) 13));
                return;
            case 11:
                nm.h3(new bz1((q32) obj, tL_error, b4));
                return;
            case 12:
                nm.h3(new wa2((xa2) obj, objArr == true ? 1 : 0));
                return;
            case 13:
                nm.h3(new ac2((ec2) obj, tLObject, objArr2 == true ? 1 : 0));
                return;
            case 14:
                vh2 vh2Var = (vh2) obj;
                if (tLObject != null) {
                    y1d y1dVar = (y1d) tLObject;
                    vh2Var.getMessagesController().d4(y1dVar, false);
                    if (y1dVar.chats.isEmpty()) {
                        return;
                    }
                    nm.i3(new ac2(vh2Var, y1dVar, b3), 1000L);
                    return;
                }
                return;
            case 15:
                cw2 cw2Var = (cw2) obj;
                cw2Var.getClass();
                nm.h3(new qv2(cw2Var, b5));
                return;
            case 16:
                nm.h3(new zw2(obj, (Object) tLObject, (byte) 14));
                return;
            case 17:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                dataSettingsActivity.getClass();
                nm.h3(new c93(dataSettingsActivity, objArr3 == true ? 1 : 0));
                return;
            case 18:
                nm.h3(new ah3((rn3) obj, tLObject, b6));
                return;
            case 19:
                e7a e7aVar = (e7a) obj;
                e7aVar.getClass();
                nm.h3(new ah3(e7aVar, tLObject, b4));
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
                        if (obj2 instanceof pvc) {
                            pvc pvcVar = (pvc) obj2;
                            if (pvcVar.document instanceof TLRPC.TL_document) {
                                arrayList3.add(pvcVar);
                            }
                        }
                    }
                    synchronized (dr3.class) {
                        dr3.a = arrayList3;
                        dr3.l(arrayList3);
                    }
                    ug4.b("Dictation: speech models: " + arrayList3.size() + " from the server");
                    DictationAsr.r0();
                    DictationAsr.v();
                } else {
                    y69.r(tL_error != null ? tL_error.text : null, new StringBuilder("Dictation: speech models: list failed: "));
                }
                synchronized (dr3.class) {
                    dr3.c = null;
                }
                countDownLatch.countDown();
                return;
            case 21:
                nm.h3(new pg2((bu3) obj, tLObject, b5));
                return;
            case 22:
                nm.h3(new c04((d04) obj, tLObject, objArr4 == true ? 1 : 0));
                return;
            case 23:
                nm.h3(new c04((w34) obj, tLObject, (byte) 3));
                return;
            case 24:
                a54 a54Var = (a54) obj;
                if (tLObject != null) {
                    nm.h3(new c04(a54Var, tLObject, (byte) 7));
                    return;
                }
                return;
            case 25:
                nm.h3(new oj4((wj4) obj, tL_error, tLObject, b7));
                return;
            case 26:
                yl4 yl4Var = (yl4) obj;
                if (yl4Var != null) {
                    nm.h3(yl4Var);
                    return;
                }
                return;
            case 27:
                nm.h3(new nj4((k95) obj, tLObject, (byte) 25));
                return;
            case 28:
                nm.h3(new oj4(obj, (Object) tL_error, (Object) tLObject, (byte) 22));
                return;
            default:
                tf5 tf5Var = (tf5) obj;
                if (tLObject instanceof d2d) {
                    mk7.w1(tf5Var.b.m1.a).d4((d2d) tLObject, false);
                    return;
                }
                return;
        }
    }
}
