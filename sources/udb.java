// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class udb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ reb b;

    public /* synthetic */ udb(reb rebVar, byte b) {
        this.a = b;
        this.b = rebVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final reb rebVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() { // from class: wdb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        reb rebVar2 = rebVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = rebVar2.L;
                                int i = rebVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    xi7.s1(i).k4(tL_contacts_blocked.users, false);
                                    xi7.s1(i).d4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(gi3.n(tL_peerBlocked.peer_id)));
                                    }
                                    rebVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    rebVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    xi7.s1(i).k4(tL_contacts_blockedSlice.users, false);
                                    xi7.s1(i).d4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(gi3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    rebVar2.N = tL_contacts_blockedSlice.count;
                                    rebVar2.O = hashSet.size() >= rebVar2.N;
                                }
                                dv7.f(i).k(dv7.d3, new Object[0]);
                                rebVar2.P = false;
                                rebVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = rebVar2.a;
                                ArrayList arrayList3 = rebVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    xi7.s1(i4).d4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(xi7.l1(chat));
                                    }
                                }
                                rebVar2.U = false;
                                rebVar2.V = true;
                                dv7.f(i4).k(dv7.f3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                bm.f3(new Runnable() { // from class: wdb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        reb rebVar2 = rebVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = rebVar2.L;
                                int i = rebVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    xi7.s1(i).k4(tL_contacts_blocked.users, false);
                                    xi7.s1(i).d4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(gi3.n(tL_peerBlocked.peer_id)));
                                    }
                                    rebVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    rebVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    xi7.s1(i).k4(tL_contacts_blockedSlice.users, false);
                                    xi7.s1(i).d4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(gi3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    rebVar2.N = tL_contacts_blockedSlice.count;
                                    rebVar2.O = hashSet.size() >= rebVar2.N;
                                }
                                dv7.f(i).k(dv7.d3, new Object[0]);
                                rebVar2.P = false;
                                rebVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = rebVar2.a;
                                ArrayList arrayList3 = rebVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    xi7.s1(i4).d4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(xi7.l1(chat));
                                    }
                                }
                                rebVar2.U = false;
                                rebVar2.V = true;
                                dv7.f(i4).k(dv7.f3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 2:
                rebVar.getClass();
                bm.f3(new tdb(rebVar, b3));
                break;
            case 3:
                rebVar.getClass();
                if (tL_error == null) {
                    bm.f3(new tdb(rebVar, b3));
                    break;
                }
                break;
            case 4:
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                if (updates != null) {
                    xi7.s1(rebVar.a).Y3(updates.updates, updates.users, updates.chats, false, updates.date);
                    bm.f3(new tdb(rebVar, b2));
                    break;
                }
                break;
            default:
                bm.f3(new n0b((Object) rebVar, (Object) tLObject, (Object) tL_error, (byte) 16));
                break;
        }
    }
}
