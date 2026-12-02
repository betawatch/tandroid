// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iab implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ebb b;

    public /* synthetic */ iab(ebb ebbVar, byte b) {
        this.a = b;
        this.b = ebbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final ebb ebbVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() { // from class: kab
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        ebb ebbVar2 = ebbVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = ebbVar2.L;
                                int i = ebbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    fg7.s1(i).j4(tL_contacts_blocked.users, false);
                                    fg7.s1(i).c4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(bh3.n(tL_peerBlocked.peer_id)));
                                    }
                                    ebbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    ebbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    fg7.s1(i).j4(tL_contacts_blockedSlice.users, false);
                                    fg7.s1(i).c4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(bh3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    ebbVar2.N = tL_contacts_blockedSlice.count;
                                    ebbVar2.O = hashSet.size() >= ebbVar2.N;
                                }
                                or7.f(i).k(or7.b3, new Object[0]);
                                ebbVar2.P = false;
                                ebbVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = ebbVar2.a;
                                ArrayList arrayList3 = ebbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    fg7.s1(i4).c4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(fg7.l1(chat));
                                    }
                                }
                                ebbVar2.U = false;
                                ebbVar2.V = true;
                                or7.f(i4).k(or7.d3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                gl.d3(new Runnable() { // from class: kab
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        ebb ebbVar2 = ebbVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = ebbVar2.L;
                                int i = ebbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    fg7.s1(i).j4(tL_contacts_blocked.users, false);
                                    fg7.s1(i).c4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(bh3.n(tL_peerBlocked.peer_id)));
                                    }
                                    ebbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    ebbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    fg7.s1(i).j4(tL_contacts_blockedSlice.users, false);
                                    fg7.s1(i).c4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(bh3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    ebbVar2.N = tL_contacts_blockedSlice.count;
                                    ebbVar2.O = hashSet.size() >= ebbVar2.N;
                                }
                                or7.f(i).k(or7.b3, new Object[0]);
                                ebbVar2.P = false;
                                ebbVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = ebbVar2.a;
                                ArrayList arrayList3 = ebbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    fg7.s1(i4).c4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(fg7.l1(chat));
                                    }
                                }
                                ebbVar2.U = false;
                                ebbVar2.V = true;
                                or7.f(i4).k(or7.d3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 2:
                ebbVar.getClass();
                gl.d3(new hab(ebbVar, b3));
                break;
            case 3:
                ebbVar.getClass();
                if (tL_error == null) {
                    gl.d3(new hab(ebbVar, b3));
                    break;
                }
                break;
            case 4:
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                if (updates != null) {
                    fg7.s1(ebbVar.a).X3(updates.updates, updates.users, updates.chats, false, updates.date);
                    gl.d3(new hab(ebbVar, b2));
                    break;
                }
                break;
            default:
                gl.d3(new qxa((Object) ebbVar, (Object) tLObject, (Object) tL_error, (byte) 14));
                break;
        }
    }
}
