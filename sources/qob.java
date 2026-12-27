// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qob implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ npb b;

    public /* synthetic */ qob(npb npbVar, byte b) {
        this.a = b;
        this.b = npbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final npb npbVar = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() { // from class: sob
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        npb npbVar2 = npbVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = npbVar2.L;
                                int i = npbVar2.a;
                                if (tLObject2 instanceof bjc) {
                                    bjc bjcVar = (bjc) tLObject2;
                                    kq7.w1(i).q4(bjcVar.users, false);
                                    kq7.w1(i).j4(bjcVar.chats, false);
                                    hashSet.clear();
                                    ArrayList<t6c> arrayList = bjcVar.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        t6c t6cVar = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(dm3.n(t6cVar.peer_id)));
                                    }
                                    npbVar2.N = Math.max(hashSet.size(), bjcVar.count);
                                    npbVar2.O = true;
                                } else if (tLObject2 instanceof cjc) {
                                    cjc cjcVar = (cjc) tLObject2;
                                    kq7.w1(i).q4(cjcVar.users, false);
                                    kq7.w1(i).j4(cjcVar.chats, false);
                                    ArrayList<t6c> arrayList2 = cjcVar.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        t6c t6cVar2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(dm3.n(t6cVar2.peer_id)));
                                    }
                                    npbVar2.N = cjcVar.count;
                                    npbVar2.O = hashSet.size() >= npbVar2.N;
                                }
                                e38.f(i).k(e38.d3, new Object[0]);
                                npbVar2.P = false;
                                npbVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = npbVar2.a;
                                ArrayList arrayList3 = npbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof hlc) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((hlc) tLObject2).chats;
                                    kq7.w1(i4).j4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(kq7.p1(chat));
                                    }
                                }
                                npbVar2.U = false;
                                npbVar2.V = true;
                                e38.f(i4).k(e38.f3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                an.h3(new Runnable() { // from class: sob
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        npb npbVar2 = npbVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = npbVar2.L;
                                int i = npbVar2.a;
                                if (tLObject2 instanceof bjc) {
                                    bjc bjcVar = (bjc) tLObject2;
                                    kq7.w1(i).q4(bjcVar.users, false);
                                    kq7.w1(i).j4(bjcVar.chats, false);
                                    hashSet.clear();
                                    ArrayList<t6c> arrayList = bjcVar.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        t6c t6cVar = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(dm3.n(t6cVar.peer_id)));
                                    }
                                    npbVar2.N = Math.max(hashSet.size(), bjcVar.count);
                                    npbVar2.O = true;
                                } else if (tLObject2 instanceof cjc) {
                                    cjc cjcVar = (cjc) tLObject2;
                                    kq7.w1(i).q4(cjcVar.users, false);
                                    kq7.w1(i).j4(cjcVar.chats, false);
                                    ArrayList<t6c> arrayList2 = cjcVar.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        t6c t6cVar2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(dm3.n(t6cVar2.peer_id)));
                                    }
                                    npbVar2.N = cjcVar.count;
                                    npbVar2.O = hashSet.size() >= npbVar2.N;
                                }
                                e38.f(i).k(e38.d3, new Object[0]);
                                npbVar2.P = false;
                                npbVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = npbVar2.a;
                                ArrayList arrayList3 = npbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof hlc) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((hlc) tLObject2).chats;
                                    kq7.w1(i4).j4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(kq7.p1(chat));
                                    }
                                }
                                npbVar2.U = false;
                                npbVar2.V = true;
                                e38.f(i4).k(e38.f3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 2:
                npbVar.getClass();
                an.h3(new pob(npbVar, b3));
                break;
            case 3:
                npbVar.getClass();
                if (tL_error == null) {
                    an.h3(new pob(npbVar, b3));
                    break;
                }
                break;
            case 4:
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                if (updates != null) {
                    kq7.w1(npbVar.a).e4(updates.updates, updates.users, updates.chats, false, updates.date);
                    an.h3(new pob(npbVar, b2));
                    break;
                }
                break;
            default:
                an.h3(new kta((Object) npbVar, (Object) tLObject, (Object) tL_error, (byte) 29));
                break;
        }
    }
}
