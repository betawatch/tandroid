// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d8b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z8b b;

    public /* synthetic */ d8b(z8b z8bVar, byte b) {
        this.a = b;
        this.b = z8bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final z8b z8bVar = this.b;
        switch (b) {
            case 0:
                hm.c3(new Runnable() { // from class: f8b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        z8b z8bVar2 = z8bVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = z8bVar2.L;
                                int i = z8bVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    ye7.t1(i).k4(tL_contacts_blocked.users, false);
                                    ye7.t1(i).d4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(fh3.n(tL_peerBlocked.peer_id)));
                                    }
                                    z8bVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    z8bVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    ye7.t1(i).k4(tL_contacts_blockedSlice.users, false);
                                    ye7.t1(i).d4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(fh3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    z8bVar2.N = tL_contacts_blockedSlice.count;
                                    z8bVar2.O = hashSet.size() >= z8bVar2.N;
                                }
                                op7.f(i).k(op7.b3, new Object[0]);
                                z8bVar2.P = false;
                                z8bVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = z8bVar2.a;
                                ArrayList arrayList3 = z8bVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    ye7.t1(i4).d4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(ye7.m1(chat));
                                    }
                                }
                                z8bVar2.U = false;
                                z8bVar2.V = true;
                                op7.f(i4).k(op7.d3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                hm.c3(new Runnable() { // from class: f8b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        z8b z8bVar2 = z8bVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = z8bVar2.L;
                                int i = z8bVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    ye7.t1(i).k4(tL_contacts_blocked.users, false);
                                    ye7.t1(i).d4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(fh3.n(tL_peerBlocked.peer_id)));
                                    }
                                    z8bVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    z8bVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    ye7.t1(i).k4(tL_contacts_blockedSlice.users, false);
                                    ye7.t1(i).d4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(fh3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    z8bVar2.N = tL_contacts_blockedSlice.count;
                                    z8bVar2.O = hashSet.size() >= z8bVar2.N;
                                }
                                op7.f(i).k(op7.b3, new Object[0]);
                                z8bVar2.P = false;
                                z8bVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = z8bVar2.a;
                                ArrayList arrayList3 = z8bVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    ye7.t1(i4).d4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(ye7.m1(chat));
                                    }
                                }
                                z8bVar2.U = false;
                                z8bVar2.V = true;
                                op7.f(i4).k(op7.d3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 2:
                z8bVar.getClass();
                hm.c3(new c8b(z8bVar, b3));
                break;
            case 3:
                z8bVar.getClass();
                if (tL_error == null) {
                    hm.c3(new c8b(z8bVar, b3));
                    break;
                }
                break;
            case 4:
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                if (updates != null) {
                    ye7.t1(z8bVar.a).Y3(updates.updates, updates.users, updates.chats, false, updates.date);
                    hm.c3(new c8b(z8bVar, b2));
                    break;
                }
                break;
            default:
                hm.c3(new kza(z8bVar, tLObject, tL_error, (byte) 8));
                break;
        }
    }
}
