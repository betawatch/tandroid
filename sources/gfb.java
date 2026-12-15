// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gfb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cgb b;

    public /* synthetic */ gfb(cgb cgbVar, byte b) {
        this.a = b;
        this.b = cgbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final cgb cgbVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() { // from class: ifb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        cgb cgbVar2 = cgbVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = cgbVar2.L;
                                int i = cgbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    mj7.s1(i).k4(tL_contacts_blocked.users, false);
                                    mj7.s1(i).d4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(si3.n(tL_peerBlocked.peer_id)));
                                    }
                                    cgbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    cgbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    mj7.s1(i).k4(tL_contacts_blockedSlice.users, false);
                                    mj7.s1(i).d4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(si3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    cgbVar2.N = tL_contacts_blockedSlice.count;
                                    cgbVar2.O = hashSet.size() >= cgbVar2.N;
                                }
                                sv7.f(i).k(sv7.d3, new Object[0]);
                                cgbVar2.P = false;
                                cgbVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = cgbVar2.a;
                                ArrayList arrayList3 = cgbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    mj7.s1(i4).d4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(mj7.l1(chat));
                                    }
                                }
                                cgbVar2.U = false;
                                cgbVar2.V = true;
                                sv7.f(i4).k(sv7.f3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                bm.f3(new Runnable() { // from class: ifb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        cgb cgbVar2 = cgbVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = cgbVar2.L;
                                int i = cgbVar2.a;
                                if (tLObject2 instanceof TLRPC.TL_contacts_blocked) {
                                    TLRPC.TL_contacts_blocked tL_contacts_blocked = (TLRPC.TL_contacts_blocked) tLObject2;
                                    mj7.s1(i).k4(tL_contacts_blocked.users, false);
                                    mj7.s1(i).d4(tL_contacts_blocked.chats, false);
                                    hashSet.clear();
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList = tL_contacts_blocked.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(si3.n(tL_peerBlocked.peer_id)));
                                    }
                                    cgbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    cgbVar2.O = true;
                                } else if (tLObject2 instanceof TLRPC.TL_contacts_blockedSlice) {
                                    TLRPC.TL_contacts_blockedSlice tL_contacts_blockedSlice = (TLRPC.TL_contacts_blockedSlice) tLObject2;
                                    mj7.s1(i).k4(tL_contacts_blockedSlice.users, false);
                                    mj7.s1(i).d4(tL_contacts_blockedSlice.chats, false);
                                    ArrayList<TLRPC.TL_peerBlocked> arrayList2 = tL_contacts_blockedSlice.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        TLRPC.TL_peerBlocked tL_peerBlocked2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(si3.n(tL_peerBlocked2.peer_id)));
                                    }
                                    cgbVar2.N = tL_contacts_blockedSlice.count;
                                    cgbVar2.O = hashSet.size() >= cgbVar2.N;
                                }
                                sv7.f(i).k(sv7.d3, new Object[0]);
                                cgbVar2.P = false;
                                cgbVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = cgbVar2.a;
                                ArrayList arrayList3 = cgbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new TLRPC.TL_inputPeerSelf());
                                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                                    ArrayList<TLRPC.Chat> arrayList4 = ((TLRPC.TL_messages_chats) tLObject2).chats;
                                    mj7.s1(i4).d4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        TLRPC.Chat chat = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(mj7.l1(chat));
                                    }
                                }
                                cgbVar2.U = false;
                                cgbVar2.V = true;
                                sv7.f(i4).k(sv7.f3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 2:
                cgbVar.getClass();
                bm.f3(new ffb(cgbVar, b3));
                break;
            case 3:
                cgbVar.getClass();
                if (tL_error == null) {
                    bm.f3(new ffb(cgbVar, b3));
                    break;
                }
                break;
            case 4:
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                if (updates != null) {
                    mj7.s1(cgbVar.a).Y3(updates.updates, updates.users, updates.chats, false, updates.date);
                    bm.f3(new ffb(cgbVar, b2));
                    break;
                }
                break;
            default:
                bm.f3(new kza((Object) cgbVar, (Object) tLObject, (Object) tL_error, (byte) 19));
                break;
        }
    }
}
