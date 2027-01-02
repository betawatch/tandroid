// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class t2b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o3b b;

    public /* synthetic */ t2b(o3b o3bVar, byte b) {
        this.a = b;
        this.b = o3bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final o3b o3bVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new Runnable() { // from class: v2b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        o3b o3bVar2 = o3bVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = o3bVar2.L;
                                int i = o3bVar2.a;
                                if (tLObject2 instanceof did) {
                                    did didVar = (did) tLObject2;
                                    rd7.w1(i).o4(didVar.users, false);
                                    rd7.w1(i).h4(didVar.chats, false);
                                    hashSet.clear();
                                    ArrayList<zlc> arrayList = didVar.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        zlc zlcVar = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(pth.n(zlcVar.peer_id)));
                                    }
                                    o3bVar2.N = hashSet.size();
                                    o3bVar2.O = true;
                                } else if (tLObject2 instanceof eid) {
                                    eid eidVar = (eid) tLObject2;
                                    rd7.w1(i).o4(eidVar.users, false);
                                    rd7.w1(i).h4(eidVar.chats, false);
                                    ArrayList<zlc> arrayList2 = eidVar.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        zlc zlcVar2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(pth.n(zlcVar2.peer_id)));
                                    }
                                    o3bVar2.N = eidVar.count;
                                    o3bVar2.O = hashSet.size() >= o3bVar2.N;
                                }
                                jq7.f(i).k(jq7.d3, new Object[0]);
                                o3bVar2.P = false;
                                o3bVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = o3bVar2.a;
                                ArrayList arrayList3 = o3bVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new a3c());
                                if (tLObject2 instanceof amd) {
                                    ArrayList<jlb> arrayList4 = ((amd) tLObject2).chats;
                                    rd7.w1(i4).h4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        jlb jlbVar = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(rd7.o1(jlbVar));
                                    }
                                }
                                o3bVar2.U = false;
                                o3bVar2.V = true;
                                jq7.f(i4).k(jq7.f3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                pm.h3(new Runnable() { // from class: v2b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        o3b o3bVar2 = o3bVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = o3bVar2.L;
                                int i = o3bVar2.a;
                                if (tLObject2 instanceof did) {
                                    did didVar = (did) tLObject2;
                                    rd7.w1(i).o4(didVar.users, false);
                                    rd7.w1(i).h4(didVar.chats, false);
                                    hashSet.clear();
                                    ArrayList<zlc> arrayList = didVar.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        zlc zlcVar = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(pth.n(zlcVar.peer_id)));
                                    }
                                    o3bVar2.N = hashSet.size();
                                    o3bVar2.O = true;
                                } else if (tLObject2 instanceof eid) {
                                    eid eidVar = (eid) tLObject2;
                                    rd7.w1(i).o4(eidVar.users, false);
                                    rd7.w1(i).h4(eidVar.chats, false);
                                    ArrayList<zlc> arrayList2 = eidVar.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        zlc zlcVar2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(pth.n(zlcVar2.peer_id)));
                                    }
                                    o3bVar2.N = eidVar.count;
                                    o3bVar2.O = hashSet.size() >= o3bVar2.N;
                                }
                                jq7.f(i).k(jq7.d3, new Object[0]);
                                o3bVar2.P = false;
                                o3bVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = o3bVar2.a;
                                ArrayList arrayList3 = o3bVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new a3c());
                                if (tLObject2 instanceof amd) {
                                    ArrayList<jlb> arrayList4 = ((amd) tLObject2).chats;
                                    rd7.w1(i4).h4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        jlb jlbVar = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(rd7.o1(jlbVar));
                                    }
                                }
                                o3bVar2.U = false;
                                o3bVar2.V = true;
                                jq7.f(i4).k(jq7.f3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 2:
                o3bVar.getClass();
                pm.h3(new s2b(o3bVar, b2));
                break;
            case 3:
                o3bVar.getClass();
                if (bvbVar == null) {
                    pm.h3(new s2b(o3bVar, b2));
                    break;
                }
                break;
            case 4:
                k8d k8dVar = (k8d) tLObject;
                if (k8dVar != null) {
                    rd7.w1(o3bVar.a).c4(k8dVar.updates, k8dVar.users, k8dVar.chats, false, k8dVar.date);
                    pm.h3(new s2b(o3bVar, b3));
                    break;
                }
                break;
            default:
                pm.h3(new r2b(o3bVar, tLObject, bvbVar, b3));
                break;
        }
    }
}
