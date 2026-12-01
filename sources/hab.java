// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hab implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dbb b;

    public /* synthetic */ hab(dbb dbbVar, byte b) {
        this.a = b;
        this.b = dbbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final dbb dbbVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() { // from class: jab
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        dbb dbbVar2 = dbbVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = dbbVar2.L;
                                int i = dbbVar2.a;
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
                                    dbbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    dbbVar2.O = true;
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
                                    dbbVar2.N = tL_contacts_blockedSlice.count;
                                    dbbVar2.O = hashSet.size() >= dbbVar2.N;
                                }
                                nr7.f(i).k(nr7.b3, new Object[0]);
                                dbbVar2.P = false;
                                dbbVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = dbbVar2.a;
                                ArrayList arrayList3 = dbbVar2.T;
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
                                dbbVar2.U = false;
                                dbbVar2.V = true;
                                nr7.f(i4).k(nr7.d3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                gl.d3(new Runnable() { // from class: jab
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        dbb dbbVar2 = dbbVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = dbbVar2.L;
                                int i = dbbVar2.a;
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
                                    dbbVar2.N = Math.max(hashSet.size(), tL_contacts_blocked.count);
                                    dbbVar2.O = true;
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
                                    dbbVar2.N = tL_contacts_blockedSlice.count;
                                    dbbVar2.O = hashSet.size() >= dbbVar2.N;
                                }
                                nr7.f(i).k(nr7.b3, new Object[0]);
                                dbbVar2.P = false;
                                dbbVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = dbbVar2.a;
                                ArrayList arrayList3 = dbbVar2.T;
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
                                dbbVar2.U = false;
                                dbbVar2.V = true;
                                nr7.f(i4).k(nr7.d3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 2:
                dbbVar.getClass();
                gl.d3(new gab(dbbVar, b3));
                break;
            case 3:
                dbbVar.getClass();
                if (tL_error == null) {
                    gl.d3(new gab(dbbVar, b3));
                    break;
                }
                break;
            case 4:
                TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                if (updates != null) {
                    fg7.s1(dbbVar.a).X3(updates.updates, updates.users, updates.chats, false, updates.date);
                    gl.d3(new gab(dbbVar, b2));
                    break;
                }
                break;
            default:
                gl.d3(new pxa((Object) dbbVar, (Object) tLObject, (Object) tL_error, (byte) 13));
                break;
        }
    }
}
