// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o6b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q6b b;

    public /* synthetic */ o6b(q6b q6bVar, byte b) {
        this.a = b;
        this.b = q6bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final q6b q6bVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.f3(new Runnable() { // from class: p6b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        q6b q6bVar2 = q6bVar;
                        switch (b3) {
                            case 0:
                                long j = q6bVar2.b;
                                int i = q6bVar2.a;
                                ArrayList arrayList = q6bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        q6bVar2.j();
                                        q6bVar2.d = true;
                                        q6bVar2.c = false;
                                        ov7.f(i).k(ov7.K3, Long.valueOf(j), q6bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    q6bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (q6bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            r6b r6bVar = new r6b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            r6bVar.c = true;
                                            r6bVar.d = i3;
                                            q6bVar2.h.put(Integer.valueOf(i3), r6bVar);
                                        }
                                    }
                                    q6bVar2.d = true;
                                    q6bVar2.c = false;
                                    ov7.f(i).k(ov7.K3, Long.valueOf(j), q6bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = q6bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        q6bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    q6bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = q6bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        q6bVar2.e.set(f2, tL_starGiftCollection3);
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
                bm.f3(new Runnable() { // from class: p6b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        q6b q6bVar2 = q6bVar;
                        switch (b32) {
                            case 0:
                                long j = q6bVar2.b;
                                int i = q6bVar2.a;
                                ArrayList arrayList = q6bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        q6bVar2.j();
                                        q6bVar2.d = true;
                                        q6bVar2.c = false;
                                        ov7.f(i).k(ov7.K3, Long.valueOf(j), q6bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    q6bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (q6bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            r6b r6bVar = new r6b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            r6bVar.c = true;
                                            r6bVar.d = i3;
                                            q6bVar2.h.put(Integer.valueOf(i3), r6bVar);
                                        }
                                    }
                                    q6bVar2.d = true;
                                    q6bVar2.c = false;
                                    ov7.f(i).k(ov7.K3, Long.valueOf(j), q6bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = q6bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        q6bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    q6bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = q6bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        q6bVar2.e.set(f2, tL_starGiftCollection3);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                q6bVar.getClass();
                final byte b4 = 2;
                bm.f3(new Runnable() { // from class: p6b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        q6b q6bVar2 = q6bVar;
                        switch (b32) {
                            case 0:
                                long j = q6bVar2.b;
                                int i = q6bVar2.a;
                                ArrayList arrayList = q6bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        q6bVar2.j();
                                        q6bVar2.d = true;
                                        q6bVar2.c = false;
                                        ov7.f(i).k(ov7.K3, Long.valueOf(j), q6bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    q6bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (q6bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            r6b r6bVar = new r6b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            r6bVar.c = true;
                                            r6bVar.d = i3;
                                            q6bVar2.h.put(Integer.valueOf(i3), r6bVar);
                                        }
                                    }
                                    q6bVar2.d = true;
                                    q6bVar2.c = false;
                                    ov7.f(i).k(ov7.K3, Long.valueOf(j), q6bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = q6bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        q6bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    q6bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = q6bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        q6bVar2.e.set(f2, tL_starGiftCollection3);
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
