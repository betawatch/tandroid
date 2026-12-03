// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bbb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xbb b;

    public /* synthetic */ bbb(xbb xbbVar, byte b) {
        this.a = b;
        this.b = xbbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final xbb xbbVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new Runnable() { // from class: dbb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        xbb xbbVar2 = xbbVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = xbbVar2.L;
                                int i = xbbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    ah7.s1(i).k4(tL_contacts_blocked.users, false);
                                    ah7.s1(i).d4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(vh3.n(tL_peerBlocked.peer_id)));
                                    }
                                    xbbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    xbbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    ah7.s1(i).k4(tL_contacts_blockedSlice.users, false);
                                    ah7.s1(i).d4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(vh3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    xbbVar2.N = tL_contacts_blockedSlice.count;
                                    xbbVar2.O = hashSet.size() >= xbbVar2.N;
                                }
                                es7.f(i).k(es7.b3, new Object[0]);
                                xbbVar2.P = false;
                                xbbVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = xbbVar2.a;
                                ArrayList arrayList3 = xbbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    ah7.s1(i4).d4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(ah7.l1(chat));
                                    }
                                }
                                xbbVar2.U = false;
                                xbbVar2.V = true;
                                es7.f(i4).k(es7.d3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                pl.e3(new Runnable() { // from class: dbb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        xbb xbbVar2 = xbbVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = xbbVar2.L;
                                int i = xbbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    ah7.s1(i).k4(tL_contacts_blocked.users, false);
                                    ah7.s1(i).d4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(vh3.n(tL_peerBlocked.peer_id)));
                                    }
                                    xbbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    xbbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    ah7.s1(i).k4(tL_contacts_blockedSlice.users, false);
                                    ah7.s1(i).d4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(vh3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    xbbVar2.N = tL_contacts_blockedSlice.count;
                                    xbbVar2.O = hashSet.size() >= xbbVar2.N;
                                }
                                es7.f(i).k(es7.b3, new Object[0]);
                                xbbVar2.P = false;
                                xbbVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = xbbVar2.a;
                                ArrayList arrayList3 = xbbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    ah7.s1(i4).d4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(ah7.l1(chat));
                                    }
                                }
                                xbbVar2.U = false;
                                xbbVar2.V = true;
                                es7.f(i4).k(es7.d3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 2:
                xbbVar.getClass();
                pl.e3(new abb(xbbVar, b3));
                break;
            case 3:
                xbbVar.getClass();
                if (tL_error == null) {
                    pl.e3(new abb(xbbVar, b3));
                    break;
                }
                break;
            case 4:
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                if (updates != null) {
                    ah7.s1(xbbVar.a).Y3(updates.updates, updates.users, updates.chats, false, updates.date);
                    pl.e3(new abb(xbbVar, b2));
                    break;
                }
                break;
            default:
                pl.e3(new jya((Object) xbbVar, (Object) tLObject, (Object) tL_error, (byte) 14));
                break;
        }
    }
}
