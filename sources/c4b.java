// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c4b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e4b b;

    public /* synthetic */ c4b(e4b e4bVar, byte b) {
        this.a = b;
        this.b = e4bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final e4b e4bVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                pl.e3(new Runnable() { // from class: d4b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        e4b e4bVar2 = e4bVar;
                        switch (b3) {
                            case 0:
                                long j = e4bVar2.b;
                                int i = e4bVar2.a;
                                ArrayList arrayList = e4bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        e4bVar2.j();
                                        e4bVar2.d = true;
                                        e4bVar2.c = false;
                                        rt7.f(i).k(rt7.K3, Long.valueOf(j), e4bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    e4bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (e4bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            f4b f4bVar = new f4b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            f4bVar.c = true;
                                            f4bVar.d = i3;
                                            e4bVar2.h.put(Integer.valueOf(i3), f4bVar);
                                        }
                                    }
                                    e4bVar2.d = true;
                                    e4bVar2.c = false;
                                    rt7.f(i).k(rt7.K3, Long.valueOf(j), e4bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = e4bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        e4bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    e4bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = e4bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        e4bVar2.e.set(f2, tL_starGiftCollection3);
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
                pl.e3(new Runnable() { // from class: d4b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        e4b e4bVar2 = e4bVar;
                        switch (b32) {
                            case 0:
                                long j = e4bVar2.b;
                                int i = e4bVar2.a;
                                ArrayList arrayList = e4bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        e4bVar2.j();
                                        e4bVar2.d = true;
                                        e4bVar2.c = false;
                                        rt7.f(i).k(rt7.K3, Long.valueOf(j), e4bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    e4bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (e4bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            f4b f4bVar = new f4b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            f4bVar.c = true;
                                            f4bVar.d = i3;
                                            e4bVar2.h.put(Integer.valueOf(i3), f4bVar);
                                        }
                                    }
                                    e4bVar2.d = true;
                                    e4bVar2.c = false;
                                    rt7.f(i).k(rt7.K3, Long.valueOf(j), e4bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = e4bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        e4bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    e4bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = e4bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        e4bVar2.e.set(f2, tL_starGiftCollection3);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                e4bVar.getClass();
                final byte b4 = 2;
                pl.e3(new Runnable() { // from class: d4b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        e4b e4bVar2 = e4bVar;
                        switch (b32) {
                            case 0:
                                long j = e4bVar2.b;
                                int i = e4bVar2.a;
                                ArrayList arrayList = e4bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        e4bVar2.j();
                                        e4bVar2.d = true;
                                        e4bVar2.c = false;
                                        rt7.f(i).k(rt7.K3, Long.valueOf(j), e4bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    e4bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (e4bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            f4b f4bVar = new f4b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            f4bVar.c = true;
                                            f4bVar.d = i3;
                                            e4bVar2.h.put(Integer.valueOf(i3), f4bVar);
                                        }
                                    }
                                    e4bVar2.d = true;
                                    e4bVar2.c = false;
                                    rt7.f(i).k(rt7.K3, Long.valueOf(j), e4bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = e4bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        e4bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    e4bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = e4bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        e4bVar2.e.set(f2, tL_starGiftCollection3);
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
