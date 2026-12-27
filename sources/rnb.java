// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rnb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nob b;

    public /* synthetic */ rnb(nob nobVar, byte b) {
        this.a = b;
        this.b = nobVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final nob nobVar = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() { // from class: tnb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        nob nobVar2 = nobVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = nobVar2.L;
                                int i = nobVar2.a;
                                if (tLObject2 instanceof thc) {
                                    thc thcVar = (thc) tLObject2;
                                    wp7.w1(i).q4(thcVar.users, false);
                                    wp7.w1(i).j4(thcVar.chats, false);
                                    hashSet.clear();
                                    ArrayList<l5c> arrayList = thcVar.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        l5c l5cVar = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(cm3.n(l5cVar.peer_id)));
                                    }
                                    nobVar2.N = Math.max(hashSet.size(), thcVar.count);
                                    nobVar2.O = true;
                                } else if (tLObject2 instanceof uhc) {
                                    uhc uhcVar = (uhc) tLObject2;
                                    wp7.w1(i).q4(uhcVar.users, false);
                                    wp7.w1(i).j4(uhcVar.chats, false);
                                    ArrayList<l5c> arrayList2 = uhcVar.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        l5c l5cVar2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(cm3.n(l5cVar2.peer_id)));
                                    }
                                    nobVar2.N = uhcVar.count;
                                    nobVar2.O = hashSet.size() >= nobVar2.N;
                                }
                                q28.f(i).k(q28.d3, new Object[0]);
                                nobVar2.P = false;
                                nobVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = nobVar2.a;
                                ArrayList arrayList3 = nobVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof zjc) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((zjc) tLObject2).chats;
                                    wp7.w1(i4).j4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(wp7.p1(chat));
                                    }
                                }
                                nobVar2.U = false;
                                nobVar2.V = true;
                                q28.f(i4).k(q28.f3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                an.h3(new Runnable() { // from class: tnb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        nob nobVar2 = nobVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = nobVar2.L;
                                int i = nobVar2.a;
                                if (tLObject2 instanceof thc) {
                                    thc thcVar = (thc) tLObject2;
                                    wp7.w1(i).q4(thcVar.users, false);
                                    wp7.w1(i).j4(thcVar.chats, false);
                                    hashSet.clear();
                                    ArrayList<l5c> arrayList = thcVar.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        l5c l5cVar = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(cm3.n(l5cVar.peer_id)));
                                    }
                                    nobVar2.N = Math.max(hashSet.size(), thcVar.count);
                                    nobVar2.O = true;
                                } else if (tLObject2 instanceof uhc) {
                                    uhc uhcVar = (uhc) tLObject2;
                                    wp7.w1(i).q4(uhcVar.users, false);
                                    wp7.w1(i).j4(uhcVar.chats, false);
                                    ArrayList<l5c> arrayList2 = uhcVar.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        l5c l5cVar2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(cm3.n(l5cVar2.peer_id)));
                                    }
                                    nobVar2.N = uhcVar.count;
                                    nobVar2.O = hashSet.size() >= nobVar2.N;
                                }
                                q28.f(i).k(q28.d3, new Object[0]);
                                nobVar2.P = false;
                                nobVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = nobVar2.a;
                                ArrayList arrayList3 = nobVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof zjc) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((zjc) tLObject2).chats;
                                    wp7.w1(i4).j4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(wp7.p1(chat));
                                    }
                                }
                                nobVar2.U = false;
                                nobVar2.V = true;
                                q28.f(i4).k(q28.f3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 2:
                nobVar.getClass();
                an.h3(new qnb(nobVar, b3));
                break;
            case 3:
                nobVar.getClass();
                if (tL_error == null) {
                    an.h3(new qnb(nobVar, b3));
                    break;
                }
                break;
            case 4:
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                if (updates != null) {
                    wp7.w1(nobVar.a).e4(updates.updates, updates.users, updates.chats, false, updates.date);
                    an.h3(new qnb(nobVar, b2));
                    break;
                }
                break;
            default:
                an.h3(new hxa((Object) nobVar, (Object) tLObject, (Object) tL_error, (byte) 28));
                break;
        }
    }
}
