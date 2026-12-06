// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class l4b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n4b b;

    public /* synthetic */ l4b(n4b n4bVar, byte b) {
        this.a = b;
        this.b = n4bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final n4b n4bVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                ul.e3(new Runnable() { // from class: m4b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        n4b n4bVar2 = n4bVar;
                        switch (b3) {
                            case 0:
                                long j = n4bVar2.b;
                                int i = n4bVar2.a;
                                ArrayList arrayList = n4bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        n4bVar2.j();
                                        n4bVar2.d = true;
                                        n4bVar2.c = false;
                                        yt7.f(i).k(yt7.K3, Long.valueOf(j), n4bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    n4bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (n4bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            o4b o4bVar = new o4b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            o4bVar.c = true;
                                            o4bVar.d = i3;
                                            n4bVar2.h.put(Integer.valueOf(i3), o4bVar);
                                        }
                                    }
                                    n4bVar2.d = true;
                                    n4bVar2.c = false;
                                    yt7.f(i).k(yt7.K3, Long.valueOf(j), n4bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = n4bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        n4bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    n4bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = n4bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        n4bVar2.e.set(f2, tL_starGiftCollection3);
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
                ul.e3(new Runnable() { // from class: m4b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        n4b n4bVar2 = n4bVar;
                        switch (b32) {
                            case 0:
                                long j = n4bVar2.b;
                                int i = n4bVar2.a;
                                ArrayList arrayList = n4bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        n4bVar2.j();
                                        n4bVar2.d = true;
                                        n4bVar2.c = false;
                                        yt7.f(i).k(yt7.K3, Long.valueOf(j), n4bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    n4bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (n4bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            o4b o4bVar = new o4b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            o4bVar.c = true;
                                            o4bVar.d = i3;
                                            n4bVar2.h.put(Integer.valueOf(i3), o4bVar);
                                        }
                                    }
                                    n4bVar2.d = true;
                                    n4bVar2.c = false;
                                    yt7.f(i).k(yt7.K3, Long.valueOf(j), n4bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = n4bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        n4bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    n4bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = n4bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        n4bVar2.e.set(f2, tL_starGiftCollection3);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                n4bVar.getClass();
                final byte b4 = 2;
                ul.e3(new Runnable() { // from class: m4b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        n4b n4bVar2 = n4bVar;
                        switch (b32) {
                            case 0:
                                long j = n4bVar2.b;
                                int i = n4bVar2.a;
                                ArrayList arrayList = n4bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        n4bVar2.j();
                                        n4bVar2.d = true;
                                        n4bVar2.c = false;
                                        yt7.f(i).k(yt7.K3, Long.valueOf(j), n4bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    n4bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (n4bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            o4b o4bVar = new o4b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            o4bVar.c = true;
                                            o4bVar.d = i3;
                                            n4bVar2.h.put(Integer.valueOf(i3), o4bVar);
                                        }
                                    }
                                    n4bVar2.d = true;
                                    n4bVar2.c = false;
                                    yt7.f(i).k(yt7.K3, Long.valueOf(j), n4bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = n4bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        n4bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    n4bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = n4bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        n4bVar2.e.set(f2, tL_starGiftCollection3);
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
