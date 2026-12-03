// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class abb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wbb b;

    public /* synthetic */ abb(wbb wbbVar, byte b) {
        this.a = b;
        this.b = wbbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final wbb wbbVar = this.b;
        switch (b) {
            case 0:
                ol.d3(new Runnable() { // from class: cbb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        wbb wbbVar2 = wbbVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = wbbVar2.L;
                                int i = wbbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    yg7.s1(i).i4(tL_contacts_blocked.users, false);
                                    yg7.s1(i).b4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(uh3.n(tL_peerBlocked.peer_id)));
                                    }
                                    wbbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    wbbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    yg7.s1(i).i4(tL_contacts_blockedSlice.users, false);
                                    yg7.s1(i).b4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(uh3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    wbbVar2.N = tL_contacts_blockedSlice.count;
                                    wbbVar2.O = hashSet.size() >= wbbVar2.N;
                                }
                                ds7.f(i).k(ds7.b3, new Object[0]);
                                wbbVar2.P = false;
                                wbbVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = wbbVar2.a;
                                ArrayList arrayList3 = wbbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    yg7.s1(i4).b4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(yg7.l1(chat));
                                    }
                                }
                                wbbVar2.U = false;
                                wbbVar2.V = true;
                                ds7.f(i4).k(ds7.d3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                ol.d3(new Runnable() { // from class: cbb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        wbb wbbVar2 = wbbVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = wbbVar2.L;
                                int i = wbbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    yg7.s1(i).i4(tL_contacts_blocked.users, false);
                                    yg7.s1(i).b4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(uh3.n(tL_peerBlocked.peer_id)));
                                    }
                                    wbbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    wbbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    yg7.s1(i).i4(tL_contacts_blockedSlice.users, false);
                                    yg7.s1(i).b4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(uh3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    wbbVar2.N = tL_contacts_blockedSlice.count;
                                    wbbVar2.O = hashSet.size() >= wbbVar2.N;
                                }
                                ds7.f(i).k(ds7.b3, new Object[0]);
                                wbbVar2.P = false;
                                wbbVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = wbbVar2.a;
                                ArrayList arrayList3 = wbbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    yg7.s1(i4).b4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(yg7.l1(chat));
                                    }
                                }
                                wbbVar2.U = false;
                                wbbVar2.V = true;
                                ds7.f(i4).k(ds7.d3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 2:
                wbbVar.getClass();
                ol.d3(new zab(wbbVar, b3));
                break;
            case 3:
                wbbVar.getClass();
                if (tL_error == null) {
                    ol.d3(new zab(wbbVar, b3));
                    break;
                }
                break;
            case 4:
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                if (updates != null) {
                    yg7.s1(wbbVar.a).W3(updates.updates, updates.users, updates.chats, false, updates.date);
                    ol.d3(new zab(wbbVar, b2));
                    break;
                }
                break;
            default:
                ol.d3(new iya((Object) wbbVar, (Object) tLObject, (Object) tL_error, (byte) 14));
                break;
        }
    }
}
