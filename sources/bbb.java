// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                ol.d3(new Runnable() { // from class: dbb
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
                                    zg7.s1(i).i4(tL_contacts_blocked.users, false);
                                    zg7.s1(i).b4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(uh3.n(tL_peerBlocked.peer_id)));
                                    }
                                    xbbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    xbbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    zg7.s1(i).i4(tL_contacts_blockedSlice.users, false);
                                    zg7.s1(i).b4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(uh3.n(tL_peerBlocked2.peer_id)));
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
                                    zg7.s1(i4).b4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(zg7.l1(chat));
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
                ol.d3(new Runnable() { // from class: dbb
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
                                    zg7.s1(i).i4(tL_contacts_blocked.users, false);
                                    zg7.s1(i).b4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(uh3.n(tL_peerBlocked.peer_id)));
                                    }
                                    xbbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    xbbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    zg7.s1(i).i4(tL_contacts_blockedSlice.users, false);
                                    zg7.s1(i).b4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(uh3.n(tL_peerBlocked2.peer_id)));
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
                                    zg7.s1(i4).b4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(zg7.l1(chat));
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
                ol.d3(new abb(xbbVar, b3));
                break;
            case 3:
                xbbVar.getClass();
                if (tL_error == null) {
                    ol.d3(new abb(xbbVar, b3));
                    break;
                }
                break;
            case 4:
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                if (updates != null) {
                    zg7.s1(xbbVar.a).W3(updates.updates, updates.users, updates.chats, false, updates.date);
                    ol.d3(new abb(xbbVar, b2));
                    break;
                }
                break;
            default:
                ol.d3(new jya((Object) xbbVar, (Object) tLObject, (Object) tL_error, (byte) 14));
                break;
        }
    }
}
