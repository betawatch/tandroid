// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class l8i {
    public static ArrayList a(int i, ArrayList arrayList) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            b((oic) obj, linkedHashSet);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashSet.size());
        rd7 w1 = rd7.w1(i);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            l.getClass();
            w8d b2 = w1.b2(l);
            if (b2 != null) {
                g6c u1 = w1.u1(b2);
                if (!(u1 instanceof i6c)) {
                    arrayList2.add(u1);
                }
            }
        }
        return arrayList2;
    }

    public static void b(oic oicVar, LinkedHashSet linkedHashSet) {
        ArrayList<dlc> arrayList;
        if (oicVar != null) {
            d(oicVar.text, linkedHashSet);
            rkc rkcVar = oicVar.caption;
            if (rkcVar != null) {
                d(rkcVar.text, linkedHashSet);
                d(rkcVar.credit, linkedHashSet);
            }
            int i = 0;
            if (oicVar instanceof zic) {
                ArrayList<qkc> arrayList2 = ((zic) oicVar).buttons;
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    while (i < size) {
                        qkc qkcVar = arrayList2.get(i);
                        i++;
                        qkc qkcVar2 = qkcVar;
                        if (qkcVar2 != null) {
                            bxb bxbVar = qkcVar2.type;
                            if (bxbVar instanceof kxb) {
                                long j = ((kxb) bxbVar).user_id;
                                if (j != 0) {
                                    linkedHashSet.add(Long.valueOf(j));
                                }
                            }
                            d(qkcVar2.text, linkedHashSet);
                        }
                    }
                    return;
                }
                return;
            }
            if (oicVar instanceof vic) {
                d(((vic) oicVar).caption_text, linkedHashSet);
                return;
            }
            if (oicVar instanceof ekc) {
                d(((ekc) oicVar).caption_text, linkedHashSet);
                return;
            }
            if (oicVar instanceof wic) {
                wic wicVar = (wic) oicVar;
                d(wicVar.caption_text, linkedHashSet);
                c(wicVar.blocks, linkedHashSet);
                return;
            }
            if (oicVar instanceof ejc) {
                ejc ejcVar = (ejc) oicVar;
                d(ejcVar.title, linkedHashSet);
                c(ejcVar.blocks, linkedHashSet);
                return;
            }
            if (oicVar instanceof vjc) {
                ArrayList<skc> arrayList3 = ((vjc) oicVar).items;
                if (arrayList3 != null) {
                    int size2 = arrayList3.size();
                    while (i < size2) {
                        skc skcVar = arrayList3.get(i);
                        i++;
                        skc skcVar2 = skcVar;
                        if (skcVar2 instanceof vkc) {
                            d(((vkc) skcVar2).text, linkedHashSet);
                        } else if (skcVar2 instanceof tkc) {
                            c(((tkc) skcVar2).blocks, linkedHashSet);
                        }
                    }
                    return;
                }
                return;
            }
            if (oicVar instanceof yjc) {
                ArrayList<xkc> arrayList4 = ((yjc) oicVar).items;
                if (arrayList4 != null) {
                    int size3 = arrayList4.size();
                    while (i < size3) {
                        xkc xkcVar = arrayList4.get(i);
                        i++;
                        xkc xkcVar2 = xkcVar;
                        if (xkcVar2 instanceof alc) {
                            d(((alc) xkcVar2).text, linkedHashSet);
                        } else if (xkcVar2 instanceof ykc) {
                            c(((ykc) xkcVar2).blocks, linkedHashSet);
                        }
                    }
                    return;
                }
                return;
            }
            if (!(oicVar instanceof kkc)) {
                if (oicVar instanceof bjc) {
                    c(((bjc) oicVar).items, linkedHashSet);
                    return;
                }
                if (oicVar instanceof gkc) {
                    c(((gkc) oicVar).items, linkedHashSet);
                    return;
                }
                if (oicVar instanceof ijc) {
                    c(((ijc) oicVar).blocks, linkedHashSet);
                    return;
                } else if (oicVar instanceof djc) {
                    b(((djc) oicVar).cover, linkedHashSet);
                    return;
                } else {
                    if (oicVar instanceof fkc) {
                        d(((fkc) oicVar).title, linkedHashSet);
                        return;
                    }
                    return;
                }
            }
            kkc kkcVar = (kkc) oicVar;
            d(kkcVar.title, linkedHashSet);
            ArrayList<elc> arrayList5 = kkcVar.rows;
            if (arrayList5 != null) {
                int size4 = arrayList5.size();
                int i2 = 0;
                while (i2 < size4) {
                    elc elcVar = arrayList5.get(i2);
                    i2++;
                    elc elcVar2 = elcVar;
                    if (elcVar2 != null && (arrayList = elcVar2.cells) != null) {
                        int size5 = arrayList.size();
                        int i3 = 0;
                        while (i3 < size5) {
                            dlc dlcVar = arrayList.get(i3);
                            i3++;
                            dlc dlcVar2 = dlcVar;
                            if (dlcVar2 != null) {
                                d(dlcVar2.text, linkedHashSet);
                            }
                        }
                    }
                }
            }
        }
    }

    public static void c(ArrayList arrayList, LinkedHashSet linkedHashSet) {
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                b((oic) obj, linkedHashSet);
            }
        }
    }

    public static void d(qrc qrcVar, LinkedHashSet linkedHashSet) {
        if (qrcVar != null) {
            if (qrcVar instanceof yrc) {
                bxb bxbVar = ((yrc) qrcVar).type;
                if (bxbVar instanceof kxb) {
                    long j = ((kxb) bxbVar).user_id;
                    if (j != 0) {
                        linkedHashSet.add(Long.valueOf(j));
                    }
                }
            } else if (qrcVar instanceof dsc) {
                d(((dsc) qrcVar).old_text, linkedHashSet);
            }
            d(qrcVar.text, linkedHashSet);
            ArrayList<qrc> arrayList = qrcVar.texts;
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    qrc qrcVar2 = arrayList.get(i);
                    i++;
                    d(qrcVar2, linkedHashSet);
                }
            }
        }
    }
}
