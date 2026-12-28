// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hdb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ deb b;

    public /* synthetic */ hdb(deb debVar, byte b) {
        this.a = b;
        this.b = debVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final deb debVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() { // from class: jdb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        deb debVar2 = debVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = debVar2.L;
                                int i = debVar2.a;
                                if (tLObject2 instanceof d7d) {
                                    d7d d7dVar = (d7d) tLObject2;
                                    gj7.w1(i).q4(d7dVar.users, false);
                                    gj7.w1(i).j4(d7dVar.chats, false);
                                    hashSet.clear();
                                    ArrayList<dic> arrayList = d7dVar.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        dic dicVar = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(fj3.n(dicVar.peer_id)));
                                    }
                                    debVar2.N = Math.max(hashSet.size(), d7dVar.count);
                                    debVar2.O = true;
                                } else if (tLObject2 instanceof e7d) {
                                    e7d e7dVar = (e7d) tLObject2;
                                    gj7.w1(i).q4(e7dVar.users, false);
                                    gj7.w1(i).j4(e7dVar.chats, false);
                                    ArrayList<dic> arrayList2 = e7dVar.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        dic dicVar2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(fj3.n(dicVar2.peer_id)));
                                    }
                                    debVar2.N = e7dVar.count;
                                    debVar2.O = hashSet.size() >= debVar2.N;
                                }
                                yv7.f(i).k(yv7.d3, new Object[0]);
                                debVar2.P = false;
                                debVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = debVar2.a;
                                ArrayList arrayList3 = debVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new y5c());
                                if (tLObject2 instanceof vad) {
                                    ArrayList<tub> arrayList4 = ((vad) tLObject2).chats;
                                    gj7.w1(i4).j4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        tub tubVar = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(gj7.o1(tubVar));
                                    }
                                }
                                debVar2.U = false;
                                debVar2.V = true;
                                yv7.f(i4).k(yv7.f3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                nm.h3(new Runnable() { // from class: jdb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        deb debVar2 = debVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = debVar2.L;
                                int i = debVar2.a;
                                if (tLObject2 instanceof d7d) {
                                    d7d d7dVar = (d7d) tLObject2;
                                    gj7.w1(i).q4(d7dVar.users, false);
                                    gj7.w1(i).j4(d7dVar.chats, false);
                                    hashSet.clear();
                                    ArrayList<dic> arrayList = d7dVar.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        dic dicVar = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(fj3.n(dicVar.peer_id)));
                                    }
                                    debVar2.N = Math.max(hashSet.size(), d7dVar.count);
                                    debVar2.O = true;
                                } else if (tLObject2 instanceof e7d) {
                                    e7d e7dVar = (e7d) tLObject2;
                                    gj7.w1(i).q4(e7dVar.users, false);
                                    gj7.w1(i).j4(e7dVar.chats, false);
                                    ArrayList<dic> arrayList2 = e7dVar.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        dic dicVar2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(fj3.n(dicVar2.peer_id)));
                                    }
                                    debVar2.N = e7dVar.count;
                                    debVar2.O = hashSet.size() >= debVar2.N;
                                }
                                yv7.f(i).k(yv7.d3, new Object[0]);
                                debVar2.P = false;
                                debVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = debVar2.a;
                                ArrayList arrayList3 = debVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new y5c());
                                if (tLObject2 instanceof vad) {
                                    ArrayList<tub> arrayList4 = ((vad) tLObject2).chats;
                                    gj7.w1(i4).j4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        tub tubVar = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(gj7.o1(tubVar));
                                    }
                                }
                                debVar2.U = false;
                                debVar2.V = true;
                                yv7.f(i4).k(yv7.f3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 2:
                debVar.getClass();
                nm.h3(new gdb(debVar, b3));
                break;
            case 3:
                debVar.getClass();
                if (tL_error == null) {
                    nm.h3(new gdb(debVar, b3));
                    break;
                }
                break;
            case 4:
                ezc ezcVar = (ezc) tLObject;
                if (ezcVar != null) {
                    gj7.w1(debVar.a).e4(ezcVar.updates, ezcVar.users, ezcVar.chats, false, ezcVar.date);
                    nm.h3(new gdb(debVar, b2));
                    break;
                }
                break;
            default:
                nm.h3(new xna((Object) debVar, (Object) tLObject, (Object) tL_error, (byte) 28));
                break;
        }
    }
}
