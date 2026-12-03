// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p2b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r2b b;

    public /* synthetic */ p2b(r2b r2bVar, byte b) {
        this.a = b;
        this.b = r2bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final r2b r2bVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                ol.d3(new Runnable() { // from class: q2b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        r2b r2bVar2 = r2bVar;
                        switch (b3) {
                            case 0:
                                long j = r2bVar2.b;
                                int i = r2bVar2.a;
                                ArrayList arrayList = r2bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        r2bVar2.j();
                                        r2bVar2.d = true;
                                        r2bVar2.c = false;
                                        ds7.f(i).k(ds7.I3, Long.valueOf(j), r2bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    r2bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (r2bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            s2b s2bVar = new s2b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            s2bVar.c = true;
                                            s2bVar.d = i3;
                                            r2bVar2.h.put(Integer.valueOf(i3), s2bVar);
                                        }
                                    }
                                    r2bVar2.d = true;
                                    r2bVar2.c = false;
                                    ds7.f(i).k(ds7.I3, Long.valueOf(j), r2bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = r2bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        r2bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    r2bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = r2bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        r2bVar2.e.set(f2, tL_starGiftCollection3);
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
                ol.d3(new Runnable() { // from class: q2b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        r2b r2bVar2 = r2bVar;
                        switch (b32) {
                            case 0:
                                long j = r2bVar2.b;
                                int i = r2bVar2.a;
                                ArrayList arrayList = r2bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        r2bVar2.j();
                                        r2bVar2.d = true;
                                        r2bVar2.c = false;
                                        ds7.f(i).k(ds7.I3, Long.valueOf(j), r2bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    r2bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (r2bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            s2b s2bVar = new s2b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            s2bVar.c = true;
                                            s2bVar.d = i3;
                                            r2bVar2.h.put(Integer.valueOf(i3), s2bVar);
                                        }
                                    }
                                    r2bVar2.d = true;
                                    r2bVar2.c = false;
                                    ds7.f(i).k(ds7.I3, Long.valueOf(j), r2bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = r2bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        r2bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    r2bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = r2bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        r2bVar2.e.set(f2, tL_starGiftCollection3);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                r2bVar.getClass();
                final byte b4 = 2;
                ol.d3(new Runnable() { // from class: q2b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        r2b r2bVar2 = r2bVar;
                        switch (b32) {
                            case 0:
                                long j = r2bVar2.b;
                                int i = r2bVar2.a;
                                ArrayList arrayList = r2bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        r2bVar2.j();
                                        r2bVar2.d = true;
                                        r2bVar2.c = false;
                                        ds7.f(i).k(ds7.I3, Long.valueOf(j), r2bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    r2bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (r2bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            s2b s2bVar = new s2b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            s2bVar.c = true;
                                            s2bVar.d = i3;
                                            r2bVar2.h.put(Integer.valueOf(i3), s2bVar);
                                        }
                                    }
                                    r2bVar2.d = true;
                                    r2bVar2.c = false;
                                    ds7.f(i).k(ds7.I3, Long.valueOf(j), r2bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = r2bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        r2bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    r2bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = r2bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        r2bVar2.e.set(f2, tL_starGiftCollection3);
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
