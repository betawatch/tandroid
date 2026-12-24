// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o8b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q8b b;

    public /* synthetic */ o8b(q8b q8bVar, byte b) {
        this.a = b;
        this.b = q8bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final q8b q8bVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.g3(new Runnable() { // from class: p8b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        q8b q8bVar2 = q8bVar;
                        switch (b3) {
                            case 0:
                                long j = q8bVar2.b;
                                int i = q8bVar2.a;
                                ArrayList arrayList = q8bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        q8bVar2.j();
                                        q8bVar2.d = true;
                                        q8bVar2.c = false;
                                        xw7.f(i).k(xw7.N3, Long.valueOf(j), q8bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    q8bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (q8bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            r8b r8bVar = new r8b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            r8bVar.c = true;
                                            r8bVar.d = i3;
                                            q8bVar2.h.put(Integer.valueOf(i3), r8bVar);
                                        }
                                    }
                                    q8bVar2.d = true;
                                    q8bVar2.c = false;
                                    xw7.f(i).k(xw7.N3, Long.valueOf(j), q8bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = q8bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        q8bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    q8bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = q8bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        q8bVar2.e.set(f2, tL_starGiftCollection3);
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
                bm.g3(new Runnable() { // from class: p8b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        q8b q8bVar2 = q8bVar;
                        switch (b32) {
                            case 0:
                                long j = q8bVar2.b;
                                int i = q8bVar2.a;
                                ArrayList arrayList = q8bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        q8bVar2.j();
                                        q8bVar2.d = true;
                                        q8bVar2.c = false;
                                        xw7.f(i).k(xw7.N3, Long.valueOf(j), q8bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    q8bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (q8bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            r8b r8bVar = new r8b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            r8bVar.c = true;
                                            r8bVar.d = i3;
                                            q8bVar2.h.put(Integer.valueOf(i3), r8bVar);
                                        }
                                    }
                                    q8bVar2.d = true;
                                    q8bVar2.c = false;
                                    xw7.f(i).k(xw7.N3, Long.valueOf(j), q8bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = q8bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        q8bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    q8bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = q8bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        q8bVar2.e.set(f2, tL_starGiftCollection3);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                q8bVar.getClass();
                final byte b4 = 2;
                bm.g3(new Runnable() { // from class: p8b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        q8b q8bVar2 = q8bVar;
                        switch (b32) {
                            case 0:
                                long j = q8bVar2.b;
                                int i = q8bVar2.a;
                                ArrayList arrayList = q8bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        q8bVar2.j();
                                        q8bVar2.d = true;
                                        q8bVar2.c = false;
                                        xw7.f(i).k(xw7.N3, Long.valueOf(j), q8bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    q8bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (q8bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            r8b r8bVar = new r8b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            r8bVar.c = true;
                                            r8bVar.d = i3;
                                            q8bVar2.h.put(Integer.valueOf(i3), r8bVar);
                                        }
                                    }
                                    q8bVar2.d = true;
                                    q8bVar2.c = false;
                                    xw7.f(i).k(xw7.N3, Long.valueOf(j), q8bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = q8bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        q8bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    q8bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = q8bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        q8bVar2.e.set(f2, tL_starGiftCollection3);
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
