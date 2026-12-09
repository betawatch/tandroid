// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g5b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i5b b;

    public /* synthetic */ g5b(i5b i5bVar, byte b) {
        this.a = b;
        this.b = i5bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final i5b i5bVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.f3(new Runnable() { // from class: h5b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        i5b i5bVar2 = i5bVar;
                        switch (b3) {
                            case 0:
                                long j = i5bVar2.b;
                                int i = i5bVar2.a;
                                ArrayList arrayList = i5bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        i5bVar2.j();
                                        i5bVar2.d = true;
                                        i5bVar2.c = false;
                                        dv7.f(i).k(dv7.K3, Long.valueOf(j), i5bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    i5bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (i5bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            j5b j5bVar = new j5b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            j5bVar.c = true;
                                            j5bVar.d = i3;
                                            i5bVar2.h.put(Integer.valueOf(i3), j5bVar);
                                        }
                                    }
                                    i5bVar2.d = true;
                                    i5bVar2.c = false;
                                    dv7.f(i).k(dv7.K3, Long.valueOf(j), i5bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = i5bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        i5bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    i5bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = i5bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        i5bVar2.e.set(f2, tL_starGiftCollection3);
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
                bm.f3(new Runnable() { // from class: h5b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        i5b i5bVar2 = i5bVar;
                        switch (b32) {
                            case 0:
                                long j = i5bVar2.b;
                                int i = i5bVar2.a;
                                ArrayList arrayList = i5bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        i5bVar2.j();
                                        i5bVar2.d = true;
                                        i5bVar2.c = false;
                                        dv7.f(i).k(dv7.K3, Long.valueOf(j), i5bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    i5bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (i5bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            j5b j5bVar = new j5b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            j5bVar.c = true;
                                            j5bVar.d = i3;
                                            i5bVar2.h.put(Integer.valueOf(i3), j5bVar);
                                        }
                                    }
                                    i5bVar2.d = true;
                                    i5bVar2.c = false;
                                    dv7.f(i).k(dv7.K3, Long.valueOf(j), i5bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = i5bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        i5bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    i5bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = i5bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        i5bVar2.e.set(f2, tL_starGiftCollection3);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                i5bVar.getClass();
                final byte b4 = 2;
                bm.f3(new Runnable() { // from class: h5b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        i5b i5bVar2 = i5bVar;
                        switch (b32) {
                            case 0:
                                long j = i5bVar2.b;
                                int i = i5bVar2.a;
                                ArrayList arrayList = i5bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        i5bVar2.j();
                                        i5bVar2.d = true;
                                        i5bVar2.c = false;
                                        dv7.f(i).k(dv7.K3, Long.valueOf(j), i5bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    i5bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (i5bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            j5b j5bVar = new j5b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            j5bVar.c = true;
                                            j5bVar.d = i3;
                                            i5bVar2.h.put(Integer.valueOf(i3), j5bVar);
                                        }
                                    }
                                    i5bVar2.d = true;
                                    i5bVar2.c = false;
                                    dv7.f(i).k(dv7.K3, Long.valueOf(j), i5bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = i5bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        i5bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    i5bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = i5bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        i5bVar2.e.set(f2, tL_starGiftCollection3);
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
