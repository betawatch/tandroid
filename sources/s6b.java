// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s6b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u6b b;

    public /* synthetic */ s6b(u6b u6bVar, byte b) {
        this.a = b;
        this.b = u6bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final u6b u6bVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.f3(new Runnable() { // from class: t6b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        u6b u6bVar2 = u6bVar;
                        switch (b3) {
                            case 0:
                                long j = u6bVar2.b;
                                int i = u6bVar2.a;
                                ArrayList arrayList = u6bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        u6bVar2.j();
                                        u6bVar2.d = true;
                                        u6bVar2.c = false;
                                        sv7.f(i).k(sv7.K3, Long.valueOf(j), u6bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    u6bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (u6bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            v6b v6bVar = new v6b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            v6bVar.c = true;
                                            v6bVar.d = i3;
                                            u6bVar2.h.put(Integer.valueOf(i3), v6bVar);
                                        }
                                    }
                                    u6bVar2.d = true;
                                    u6bVar2.c = false;
                                    sv7.f(i).k(sv7.K3, Long.valueOf(j), u6bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = u6bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        u6bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    u6bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = u6bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        u6bVar2.e.set(f2, tL_starGiftCollection3);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: t6b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        u6b u6bVar2 = u6bVar;
                        switch (b32) {
                            case 0:
                                long j = u6bVar2.b;
                                int i = u6bVar2.a;
                                ArrayList arrayList = u6bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        u6bVar2.j();
                                        u6bVar2.d = true;
                                        u6bVar2.c = false;
                                        sv7.f(i).k(sv7.K3, Long.valueOf(j), u6bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    u6bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (u6bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            v6b v6bVar = new v6b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            v6bVar.c = true;
                                            v6bVar.d = i3;
                                            u6bVar2.h.put(Integer.valueOf(i3), v6bVar);
                                        }
                                    }
                                    u6bVar2.d = true;
                                    u6bVar2.c = false;
                                    sv7.f(i).k(sv7.K3, Long.valueOf(j), u6bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = u6bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        u6bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    u6bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = u6bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        u6bVar2.e.set(f2, tL_starGiftCollection3);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                u6bVar.getClass();
                final byte b4 = 2;
                bm.f3(new Runnable() { // from class: t6b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        u6b u6bVar2 = u6bVar;
                        switch (b32) {
                            case 0:
                                long j = u6bVar2.b;
                                int i = u6bVar2.a;
                                ArrayList arrayList = u6bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        u6bVar2.j();
                                        u6bVar2.d = true;
                                        u6bVar2.c = false;
                                        sv7.f(i).k(sv7.K3, Long.valueOf(j), u6bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    u6bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (u6bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            v6b v6bVar = new v6b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            v6bVar.c = true;
                                            v6bVar.d = i3;
                                            u6bVar2.h.put(Integer.valueOf(i3), v6bVar);
                                        }
                                    }
                                    u6bVar2.d = true;
                                    u6bVar2.c = false;
                                    sv7.f(i).k(sv7.K3, Long.valueOf(j), u6bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = u6bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        u6bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    u6bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = u6bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        u6bVar2.e.set(f2, tL_starGiftCollection3);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
