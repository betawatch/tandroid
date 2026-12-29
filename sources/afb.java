// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class afb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xfb b;

    public /* synthetic */ afb(xfb xfbVar, byte b) {
        this.a = b;
        this.b = xfbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 1;
        final byte b3 = 0;
        final xfb xfbVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() { // from class: dfb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        xfb xfbVar2 = xfbVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = xfbVar2.L;
                                int i = xfbVar2.a;
                                if (tLObject2 instanceof x9d) {
                                    x9d x9dVar = (x9d) tLObject2;
                                    mk7.w1(i).o4(x9dVar.users, false);
                                    mk7.w1(i).h4(x9dVar.chats, false);
                                    hashSet.clear();
                                    ArrayList<vkc> arrayList = x9dVar.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        vkc vkcVar = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(gj3.n(vkcVar.peer_id)));
                                    }
                                    xfbVar2.N = Math.max(hashSet.size(), x9dVar.count);
                                    xfbVar2.O = true;
                                } else if (tLObject2 instanceof y9d) {
                                    y9d y9dVar = (y9d) tLObject2;
                                    mk7.w1(i).o4(y9dVar.users, false);
                                    mk7.w1(i).h4(y9dVar.chats, false);
                                    ArrayList<vkc> arrayList2 = y9dVar.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        vkc vkcVar2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(gj3.n(vkcVar2.peer_id)));
                                    }
                                    xfbVar2.N = y9dVar.count;
                                    xfbVar2.O = hashSet.size() >= xfbVar2.N;
                                }
                                ex7.f(i).k(ex7.d3, new Object[0]);
                                xfbVar2.P = false;
                                xfbVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = xfbVar2.a;
                                ArrayList arrayList3 = xfbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new p8c());
                                if (tLObject2 instanceof pdd) {
                                    ArrayList<bxb> arrayList4 = ((pdd) tLObject2).chats;
                                    mk7.w1(i4).h4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        bxb bxbVar = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(mk7.o1(bxbVar));
                                    }
                                }
                                xfbVar2.U = false;
                                xfbVar2.V = true;
                                ex7.f(i4).k(ex7.f3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 1:
                nm.h3(new Runnable() { // from class: dfb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        xfb xfbVar2 = xfbVar;
                        switch (b4) {
                            case 0:
                                HashSet hashSet = xfbVar2.L;
                                int i = xfbVar2.a;
                                if (tLObject2 instanceof x9d) {
                                    x9d x9dVar = (x9d) tLObject2;
                                    mk7.w1(i).o4(x9dVar.users, false);
                                    mk7.w1(i).h4(x9dVar.chats, false);
                                    hashSet.clear();
                                    ArrayList<vkc> arrayList = x9dVar.blocked;
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        vkc vkcVar = arrayList.get(i2);
                                        i2++;
                                        hashSet.add(Long.valueOf(gj3.n(vkcVar.peer_id)));
                                    }
                                    xfbVar2.N = Math.max(hashSet.size(), x9dVar.count);
                                    xfbVar2.O = true;
                                } else if (tLObject2 instanceof y9d) {
                                    y9d y9dVar = (y9d) tLObject2;
                                    mk7.w1(i).o4(y9dVar.users, false);
                                    mk7.w1(i).h4(y9dVar.chats, false);
                                    ArrayList<vkc> arrayList2 = y9dVar.blocked;
                                    int size2 = arrayList2.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        vkc vkcVar2 = arrayList2.get(i3);
                                        i3++;
                                        hashSet.add(Long.valueOf(gj3.n(vkcVar2.peer_id)));
                                    }
                                    xfbVar2.N = y9dVar.count;
                                    xfbVar2.O = hashSet.size() >= xfbVar2.N;
                                }
                                ex7.f(i).k(ex7.d3, new Object[0]);
                                xfbVar2.P = false;
                                xfbVar2.Q = System.currentTimeMillis();
                                break;
                            default:
                                int i4 = xfbVar2.a;
                                ArrayList arrayList3 = xfbVar2.T;
                                arrayList3.clear();
                                arrayList3.add(new p8c());
                                if (tLObject2 instanceof pdd) {
                                    ArrayList<bxb> arrayList4 = ((pdd) tLObject2).chats;
                                    mk7.w1(i4).h4(arrayList4, false);
                                    int size3 = arrayList4.size();
                                    int i5 = 0;
                                    while (i5 < size3) {
                                        bxb bxbVar = arrayList4.get(i5);
                                        i5++;
                                        arrayList3.add(mk7.o1(bxbVar));
                                    }
                                }
                                xfbVar2.U = false;
                                xfbVar2.V = true;
                                ex7.f(i4).k(ex7.f3, new Object[0]);
                                break;
                        }
                    }
                });
                break;
            case 2:
                xfbVar.getClass();
                nm.h3(new zeb(xfbVar, b2));
                break;
            case 3:
                xfbVar.getClass();
                if (tL_error == null) {
                    nm.h3(new zeb(xfbVar, b2));
                    break;
                }
                break;
            case 4:
                y1d y1dVar = (y1d) tLObject;
                if (y1dVar != null) {
                    mk7.w1(xfbVar.a).c4(y1dVar.updates, y1dVar.users, y1dVar.chats, false, y1dVar.date);
                    nm.h3(new zeb(xfbVar, b3));
                    break;
                }
                break;
            default:
                nm.h3(new bfb(xfbVar, tLObject, tL_error, b3));
                break;
        }
    }
}
