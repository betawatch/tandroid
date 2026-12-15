// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ifb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ egb b;

    public /* synthetic */ ifb(egb egbVar, byte b) {
        this.a = b;
        this.b = egbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final egb egbVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() { // from class: kfb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        egb egbVar2 = egbVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = egbVar2.L;
                                int i = egbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    oj7.s1(i).k4(tL_contacts_blocked.users, false);
                                    oj7.s1(i).d4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(si3.n(tL_peerBlocked.peer_id)));
                                    }
                                    egbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    egbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    oj7.s1(i).k4(tL_contacts_blockedSlice.users, false);
                                    oj7.s1(i).d4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(si3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    egbVar2.N = tL_contacts_blockedSlice.count;
                                    egbVar2.O = hashSet.size() >= egbVar2.N;
                                }
                                uv7.f(i).k(uv7.d3, new Object[0]);
                                egbVar2.P = false;
                                egbVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = egbVar2.a;
                                ArrayList arrayList3 = egbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    oj7.s1(i4).d4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(oj7.l1(chat));
                                    }
                                }
                                egbVar2.U = false;
                                egbVar2.V = true;
                                uv7.f(i4).k(uv7.f3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                bm.f3(new Runnable() { // from class: kfb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        egb egbVar2 = egbVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = egbVar2.L;
                                int i = egbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    oj7.s1(i).k4(tL_contacts_blocked.users, false);
                                    oj7.s1(i).d4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(si3.n(tL_peerBlocked.peer_id)));
                                    }
                                    egbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    egbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    oj7.s1(i).k4(tL_contacts_blockedSlice.users, false);
                                    oj7.s1(i).d4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(si3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    egbVar2.N = tL_contacts_blockedSlice.count;
                                    egbVar2.O = hashSet.size() >= egbVar2.N;
                                }
                                uv7.f(i).k(uv7.d3, new Object[0]);
                                egbVar2.P = false;
                                egbVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = egbVar2.a;
                                ArrayList arrayList3 = egbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    oj7.s1(i4).d4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(oj7.l1(chat));
                                    }
                                }
                                egbVar2.U = false;
                                egbVar2.V = true;
                                uv7.f(i4).k(uv7.f3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 2:
                egbVar.getClass();
                bm.f3(new hfb(egbVar, b3));
                break;
            case 3:
                egbVar.getClass();
                if (tL_error == null) {
                    bm.f3(new hfb(egbVar, b3));
                    break;
                }
                break;
            case 4:
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                if (updates != null) {
                    oj7.s1(egbVar.a).Y3(updates.updates, updates.users, updates.chats, false, updates.date);
                    bm.f3(new hfb(egbVar, b2));
                    break;
                }
                break;
            default:
                bm.f3(new mza((Object) egbVar, (Object) tLObject, (Object) tL_error, (byte) 19));
                break;
        }
    }
}
