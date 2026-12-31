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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class hg implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hg(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        Comparator waVar;
        Comparator waVar2;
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
                l5 l5Var = (l5) obj;
                if (tLObject instanceof g8d) {
                    gg7.w1(l5Var.a).d4((g8d) tLObject, false);
                    return;
                }
                return;
            case 1:
                pm.h3(new ft6((tt) obj, jxbVar, tLObject, b2));
                return;
            case 2:
                pm.h3(new ft6((xe0) obj, jxbVar, tLObject, b3));
                return;
            case 3:
                pm.h3(new e20((gl0) obj, tLObject, b2));
                return;
            case 4:
                n6a n6aVar = (n6a) obj;
                if (tLObject != null) {
                    ojd ojdVar = (ojd) tLObject;
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < ojdVar.countries.size(); i2++) {
                        qjd qjdVar = ojdVar.countries.get(i2);
                        String str = qjdVar.name;
                        if (str != null) {
                            qjdVar.default_name = str;
                        }
                        if (!qjdVar.hidden && !qjdVar.iso2.equalsIgnoreCase("FT")) {
                            String upperCase = qjdVar.default_name.substring(0, 1).toUpperCase();
                            List list = (List) hashMap.get(upperCase);
                            if (list == null) {
                                list = new ArrayList();
                                hashMap.put(upperCase, list);
                                arrayList.add(upperCase);
                            }
                            list.add(qjdVar);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 24) {
                        Collator collator = Collator.getInstance(rf6.D0().y != null ? rf6.D0().y : Locale.getDefault());
                        Objects.requireNonNull(collator);
                        waVar = new cp0(collator, (byte) 0);
                    } else {
                        waVar = new wa((byte) 9);
                    }
                    Collections.sort(arrayList, waVar);
                    Iterator it = hashMap.values().iterator();
                    while (it.hasNext()) {
                        Collections.sort((List) it.next(), new dp0(waVar, (byte) 0));
                    }
                    pm.h3(new ft6((Object) n6aVar, (Object) hashMap, (Object) arrayList, (byte) 21));
                    return;
                }
                return;
            case 5:
                af2 af2Var = (af2) obj;
                if (tLObject != null) {
                    ojd ojdVar2 = (ojd) tLObject;
                    HashMap hashMap2 = new HashMap();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i3 = 0; i3 < ojdVar2.countries.size(); i3++) {
                        qjd qjdVar2 = ojdVar2.countries.get(i3);
                        boolean equalsIgnoreCase = qjdVar2.iso2.equalsIgnoreCase("FT");
                        String str2 = qjdVar2.name;
                        if (str2 != null) {
                            qjdVar2.default_name = str2;
                        }
                        if (!qjdVar2.hidden || equalsIgnoreCase) {
                            if (equalsIgnoreCase) {
                                String M0 = rf6.M0(2131750439, null);
                                qjdVar2.default_name = M0;
                                qjdVar2.name = M0;
                            }
                            String upperCase2 = qjdVar2.default_name.substring(0, 1).toUpperCase();
                            List list2 = (List) hashMap2.get(upperCase2);
                            if (list2 == null) {
                                list2 = new ArrayList();
                                hashMap2.put(upperCase2, list2);
                                arrayList2.add(upperCase2);
                            }
                            list2.add(qjdVar2);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 24) {
                        Collator collator2 = Collator.getInstance(rf6.D0().y != null ? rf6.D0().y : Locale.getDefault());
                        Objects.requireNonNull(collator2);
                        waVar2 = new cp0(collator2, (byte) 0);
                    } else {
                        waVar2 = new wa((byte) 9);
                    }
                    Collections.sort(arrayList2, waVar2);
                    Iterator it2 = hashMap2.values().iterator();
                    while (it2.hasNext()) {
                        Collections.sort((List) it2.next(), new dp0(waVar2, (byte) 1));
                    }
                    pm.h3(new ft6((Object) af2Var, (Object) hashMap2, (Object) arrayList2, (byte) 23));
                    return;
                }
                return;
            case 6:
                pm.h3(new e20((nu0) obj, tLObject, (byte) 19));
                return;
            case 7:
                pm.h3(new e20((ou0) obj, tLObject, (byte) 20));
                return;
            case 8:
                pm.h3(new p11((e51) obj, tLObject, (byte) 4));
                return;
            case 9:
                m51 m51Var = (m51) obj;
                m51Var.getClass();
                pm.h3(new zv0(m51Var, jxbVar, tLObject, (byte) 6));
                return;
            case 10:
                pm.h3(new zv0((la1) obj, jxbVar, tLObject, (byte) 13));
                return;
            case 11:
                pm.h3(new ay1((m22) obj, jxbVar, b4));
                return;
            case 12:
                pm.h3(new p92((q92) obj, objArr == true ? 1 : 0));
                return;
            case 13:
                pm.h3(new sa2((wa2) obj, tLObject, objArr2 == true ? 1 : 0));
                return;
            case 14:
                ig2 ig2Var = (ig2) obj;
                if (tLObject != null) {
                    g8d g8dVar = (g8d) tLObject;
                    ig2Var.getMessagesController().d4(g8dVar, false);
                    if (g8dVar.chats.isEmpty()) {
                        return;
                    }
                    pm.i3(new sa2(ig2Var, g8dVar, b3), 1000L);
                    return;
                }
                return;
            case 15:
                nu2 nu2Var = (nu2) obj;
                nu2Var.getClass();
                pm.h3(new du2(nu2Var, b5));
                return;
            case 16:
                pm.h3(new kv2(obj, (Object) tLObject, (byte) 14));
                return;
            case 17:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                dataSettingsActivity.getClass();
                pm.h3(new n73(dataSettingsActivity, objArr3 == true ? 1 : 0));
                return;
            case 18:
                pm.h3(new jf3((am3) obj, tLObject, b6));
                return;
            case 19:
                in3 in3Var = (in3) obj;
                in3Var.getClass();
                pm.h3(new jf3(in3Var, tLObject, b4));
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
                        if (obj2 instanceof y1d) {
                            y1d y1dVar = (y1d) obj2;
                            if (y1dVar.document instanceof TLRPC.TL_document) {
                                arrayList3.add(y1dVar);
                            }
                        }
                    }
                    synchronized (np3.class) {
                        np3.a = arrayList3;
                        np3.l(arrayList3);
                    }
                    qe4.b("Dictation: speech models: " + arrayList3.size() + " from the server");
                    DictationAsr.r0();
                    DictationAsr.v();
                } else {
                    dd8.q(jxbVar != null ? jxbVar.text : null, new StringBuilder("Dictation: speech models: list failed: "));
                }
                synchronized (np3.class) {
                    np3.c = null;
                }
                countDownLatch.countDown();
                return;
            case 21:
                pm.h3(new cf2((ls3) obj, tLObject, b5));
                return;
            case 22:
                pm.h3(new ly3((my3) obj, tLObject, objArr4 == true ? 1 : 0));
                return;
            case 23:
                pm.h3(new ly3((c24) obj, tLObject, (byte) 3));
                return;
            case 24:
                e34 e34Var = (e34) obj;
                if (tLObject != null) {
                    pm.h3(new ly3(e34Var, tLObject, (byte) 7));
                    return;
                }
                return;
            case 25:
                pm.h3(new ih4((ph4) obj, jxbVar, tLObject, b7));
                return;
            case 26:
                kj4 kj4Var = (kj4) obj;
                if (kj4Var != null) {
                    pm.h3(kj4Var);
                    return;
                }
                return;
            case 27:
                pm.h3(new hh4((p65) obj, tLObject, (byte) 25));
                return;
            case 28:
                pm.h3(new ih4(obj, (Object) jxbVar, (Object) tLObject, (byte) 22));
                return;
            default:
                aa2 aa2Var = (aa2) obj;
                if (tLObject instanceof l8d) {
                    gg7.w1(((rd5) aa2Var.c).m1.a).d4((l8d) tLObject, false);
                    return;
                }
                return;
        }
    }
}
