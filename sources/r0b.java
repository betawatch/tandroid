// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r0b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t0b b;

    public /* synthetic */ r0b(t0b t0bVar, byte b) {
        this.a = b;
        this.b = t0bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final t0b t0bVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                hl.d3(new Runnable() { // from class: s0b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        t0b t0bVar2 = t0bVar;
                        switch (b3) {
                            case 0:
                                long j = t0bVar2.b;
                                int i = t0bVar2.a;
                                ArrayList arrayList = t0bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        t0bVar2.j();
                                        t0bVar2.d = true;
                                        t0bVar2.c = false;
                                        lq7.f(i).k(lq7.I3, Long.valueOf(j), t0bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    t0bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (t0bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            v0b v0bVar = new v0b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            v0bVar.c = true;
                                            v0bVar.d = i3;
                                            t0bVar2.h.put(Integer.valueOf(i3), v0bVar);
                                        }
                                    }
                                    t0bVar2.d = true;
                                    t0bVar2.c = false;
                                    lq7.f(i).k(lq7.I3, Long.valueOf(j), t0bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = t0bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        t0bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    t0bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = t0bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        t0bVar2.e.set(f2, tL_starGiftCollection3);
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
                hl.d3(new Runnable() { // from class: s0b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        t0b t0bVar2 = t0bVar;
                        switch (b32) {
                            case 0:
                                long j = t0bVar2.b;
                                int i = t0bVar2.a;
                                ArrayList arrayList = t0bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        t0bVar2.j();
                                        t0bVar2.d = true;
                                        t0bVar2.c = false;
                                        lq7.f(i).k(lq7.I3, Long.valueOf(j), t0bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    t0bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (t0bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            v0b v0bVar = new v0b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            v0bVar.c = true;
                                            v0bVar.d = i3;
                                            t0bVar2.h.put(Integer.valueOf(i3), v0bVar);
                                        }
                                    }
                                    t0bVar2.d = true;
                                    t0bVar2.c = false;
                                    lq7.f(i).k(lq7.I3, Long.valueOf(j), t0bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = t0bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        t0bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    t0bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = t0bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        t0bVar2.e.set(f2, tL_starGiftCollection3);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                t0bVar.getClass();
                final byte b4 = 2;
                hl.d3(new Runnable() { // from class: s0b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        t0b t0bVar2 = t0bVar;
                        switch (b32) {
                            case 0:
                                long j = t0bVar2.b;
                                int i = t0bVar2.a;
                                ArrayList arrayList = t0bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        t0bVar2.j();
                                        t0bVar2.d = true;
                                        t0bVar2.c = false;
                                        lq7.f(i).k(lq7.I3, Long.valueOf(j), t0bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    t0bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (t0bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            v0b v0bVar = new v0b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            v0bVar.c = true;
                                            v0bVar.d = i3;
                                            t0bVar2.h.put(Integer.valueOf(i3), v0bVar);
                                        }
                                    }
                                    t0bVar2.d = true;
                                    t0bVar2.c = false;
                                    lq7.f(i).k(lq7.I3, Long.valueOf(j), t0bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = t0bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        t0bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    t0bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = t0bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        t0bVar2.e.set(f2, tL_starGiftCollection3);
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
