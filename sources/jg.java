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
import org.telegram.tgnet.Vector;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jg implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jg(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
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
                if (tLObject instanceof k8d) {
                    rd7.w1(l5Var.a).d4((k8d) tLObject, false);
                    return;
                }
                return;
            case 1:
                pm.h3(new ar6((tt) obj, bvbVar, tLObject, b2));
                return;
            case 2:
                pm.h3(new ar6((we0) obj, bvbVar, tLObject, b3));
                return;
            case 3:
                pm.h3(new d20((el0) obj, tLObject, b2));
                return;
            case 4:
                c2a c2aVar = (c2a) obj;
                if (tLObject != null) {
                    sjd sjdVar = (sjd) tLObject;
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < sjdVar.countries.size(); i2++) {
                        ujd ujdVar = sjdVar.countries.get(i2);
                        String str = ujdVar.name;
                        if (str != null) {
                            ujdVar.default_name = str;
                        }
                        if (!ujdVar.hidden && !ujdVar.iso2.equalsIgnoreCase("FT")) {
                            String upperCase = ujdVar.default_name.substring(0, 1).toUpperCase();
                            List list = (List) hashMap.get(upperCase);
                            if (list == null) {
                                list = new ArrayList();
                                hashMap.put(upperCase, list);
                                arrayList.add(upperCase);
                            }
                            list.add(ujdVar);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 24) {
                        Collator collator = Collator.getInstance(md6.D0().y != null ? md6.D0().y : Locale.getDefault());
                        Objects.requireNonNull(collator);
                        waVar = new zo0(collator, (byte) 0);
                    } else {
                        waVar = new wa((byte) 9);
                    }
                    Collections.sort(arrayList, waVar);
                    Iterator it = hashMap.values().iterator();
                    while (it.hasNext()) {
                        Collections.sort((List) it.next(), new ap0(waVar, (byte) 0));
                    }
                    pm.h3(new ar6((Object) c2aVar, (Object) hashMap, (Object) arrayList, (byte) 21));
                    return;
                }
                return;
            case 5:
                fe2 fe2Var = (fe2) obj;
                if (tLObject != null) {
                    sjd sjdVar2 = (sjd) tLObject;
                    HashMap hashMap2 = new HashMap();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i3 = 0; i3 < sjdVar2.countries.size(); i3++) {
                        ujd ujdVar2 = sjdVar2.countries.get(i3);
                        boolean equalsIgnoreCase = ujdVar2.iso2.equalsIgnoreCase("FT");
                        String str2 = ujdVar2.name;
                        if (str2 != null) {
                            ujdVar2.default_name = str2;
                        }
                        if (!ujdVar2.hidden || equalsIgnoreCase) {
                            if (equalsIgnoreCase) {
                                String M0 = md6.M0(2131750439, null);
                                ujdVar2.default_name = M0;
                                ujdVar2.name = M0;
                            }
                            String upperCase2 = ujdVar2.default_name.substring(0, 1).toUpperCase();
                            List list2 = (List) hashMap2.get(upperCase2);
                            if (list2 == null) {
                                list2 = new ArrayList();
                                hashMap2.put(upperCase2, list2);
                                arrayList2.add(upperCase2);
                            }
                            list2.add(ujdVar2);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 24) {
                        Collator collator2 = Collator.getInstance(md6.D0().y != null ? md6.D0().y : Locale.getDefault());
                        Objects.requireNonNull(collator2);
                        waVar2 = new zo0(collator2, (byte) 0);
                    } else {
                        waVar2 = new wa((byte) 9);
                    }
                    Collections.sort(arrayList2, waVar2);
                    Iterator it2 = hashMap2.values().iterator();
                    while (it2.hasNext()) {
                        Collections.sort((List) it2.next(), new ap0(waVar2, (byte) 1));
                    }
                    pm.h3(new ar6((Object) fe2Var, (Object) hashMap2, (Object) arrayList2, (byte) 23));
                    return;
                }
                return;
            case 6:
                pm.h3(new d20((ku0) obj, tLObject, (byte) 19));
                return;
            case 7:
                pm.h3(new d20((lu0) obj, tLObject, (byte) 20));
                return;
            case 8:
                pm.h3(new k11((y41) obj, tLObject, (byte) 4));
                return;
            case 9:
                g51 g51Var = (g51) obj;
                g51Var.getClass();
                pm.h3(new vv0(g51Var, bvbVar, tLObject, (byte) 6));
                return;
            case 10:
                pm.h3(new vv0((fa1) obj, bvbVar, tLObject, (byte) 13));
                return;
            case 11:
                pm.h3(new nx1((z12) obj, bvbVar, b4));
                return;
            case 12:
                pm.h3(new w82((x82) obj, objArr == true ? 1 : 0));
                return;
            case 13:
                pm.h3(new x92((ba2) obj, tLObject, objArr2 == true ? 1 : 0));
                return;
            case 14:
                nf2 nf2Var = (nf2) obj;
                if (tLObject != null) {
                    k8d k8dVar = (k8d) tLObject;
                    nf2Var.getMessagesController().d4(k8dVar, false);
                    if (k8dVar.chats.isEmpty()) {
                        return;
                    }
                    pm.i3(new x92(nf2Var, k8dVar, b3), 1000L);
                    return;
                }
                return;
            case 15:
                pt2 pt2Var = (pt2) obj;
                pt2Var.getClass();
                pm.h3(new et2(pt2Var, b5));
                return;
            case 16:
                pm.h3(new mu2(obj, (Object) tLObject, (byte) 14));
                return;
            case 17:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                dataSettingsActivity.getClass();
                pm.h3(new j63(dataSettingsActivity, objArr3 == true ? 1 : 0));
                return;
            case 18:
                pm.h3(new fe3((uk3) obj, tLObject, b6));
                return;
            case 19:
                uw9 uw9Var = (uw9) obj;
                uw9Var.getClass();
                pm.h3(new fe3(uw9Var, tLObject, b4));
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
                        if (obj2 instanceof c2d) {
                            c2d c2dVar = (c2d) obj2;
                            if (c2dVar.document instanceof rsb) {
                                arrayList3.add(c2dVar);
                            }
                        }
                    }
                    synchronized (eo3.class) {
                        eo3.a = arrayList3;
                        eo3.m(arrayList3);
                    }
                    xc4.b("Dictation: speech models: " + arrayList3.size() + " from the server");
                    DictationAsr.r0();
                    DictationAsr.v();
                } else {
                    s98.q(bvbVar != null ? bvbVar.text : null, new StringBuilder("Dictation: speech models: list failed: "));
                }
                synchronized (eo3.class) {
                    eo3.c = null;
                }
                countDownLatch.countDown();
                return;
            case 21:
                pm.h3(new he2((cr3) obj, tLObject, b5));
                return;
            case 22:
                pm.h3(new yw3((zw3) obj, tLObject, objArr4 == true ? 1 : 0));
                return;
            case 23:
                pm.h3(new yw3((yhg) obj, tLObject, (byte) 3));
                return;
            case 24:
                m14 m14Var = (m14) obj;
                if (tLObject != null) {
                    pm.h3(new yw3(m14Var, tLObject, (byte) 7));
                    return;
                }
                return;
            case 25:
                pm.h3(new pf4((wf4) obj, bvbVar, tLObject, b7));
                return;
            case 26:
                rh4 rh4Var = (rh4) obj;
                if (rh4Var != null) {
                    pm.h3(rh4Var);
                    return;
                }
                return;
            case 27:
                pm.h3(new of4((t45) obj, tLObject, (byte) 25));
                return;
            case 28:
                pm.h3(new pf4(obj, (Object) bvbVar, (Object) tLObject, (byte) 22));
                return;
            default:
                wq1 wq1Var = (wq1) obj;
                if (tLObject instanceof p8d) {
                    rd7.w1(((vb5) wq1Var.c).m1.a).d4((p8d) tLObject, false);
                    return;
                }
                return;
        }
    }
}
