// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v1b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x1b b;

    public /* synthetic */ v1b(x1b x1bVar, byte b) {
        this.a = b;
        this.b = x1bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final x1b x1bVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                gl.d3(new Runnable() { // from class: w1b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        x1b x1bVar2 = x1bVar;
                        switch (b3) {
                            case 0:
                                long j = x1bVar2.b;
                                int i = x1bVar2.a;
                                ArrayList arrayList = x1bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        x1bVar2.j();
                                        x1bVar2.d = true;
                                        x1bVar2.c = false;
                                        nr7.f(i).k(nr7.I3, Long.valueOf(j), x1bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    x1bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (x1bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            z1b z1bVar = new z1b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            z1bVar.c = true;
                                            z1bVar.d = i3;
                                            x1bVar2.h.put(Integer.valueOf(i3), z1bVar);
                                        }
                                    }
                                    x1bVar2.d = true;
                                    x1bVar2.c = false;
                                    nr7.f(i).k(nr7.I3, Long.valueOf(j), x1bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = x1bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        x1bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    x1bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = x1bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        x1bVar2.e.set(f2, tL_starGiftCollection3);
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
                gl.d3(new Runnable() { // from class: w1b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        x1b x1bVar2 = x1bVar;
                        switch (b32) {
                            case 0:
                                long j = x1bVar2.b;
                                int i = x1bVar2.a;
                                ArrayList arrayList = x1bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        x1bVar2.j();
                                        x1bVar2.d = true;
                                        x1bVar2.c = false;
                                        nr7.f(i).k(nr7.I3, Long.valueOf(j), x1bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    x1bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (x1bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            z1b z1bVar = new z1b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            z1bVar.c = true;
                                            z1bVar.d = i3;
                                            x1bVar2.h.put(Integer.valueOf(i3), z1bVar);
                                        }
                                    }
                                    x1bVar2.d = true;
                                    x1bVar2.c = false;
                                    nr7.f(i).k(nr7.I3, Long.valueOf(j), x1bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = x1bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        x1bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    x1bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = x1bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        x1bVar2.e.set(f2, tL_starGiftCollection3);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                x1bVar.getClass();
                final byte b4 = 2;
                gl.d3(new Runnable() { // from class: w1b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        x1b x1bVar2 = x1bVar;
                        switch (b32) {
                            case 0:
                                long j = x1bVar2.b;
                                int i = x1bVar2.a;
                                ArrayList arrayList = x1bVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        x1bVar2.j();
                                        x1bVar2.d = true;
                                        x1bVar2.c = false;
                                        nr7.f(i).k(nr7.I3, Long.valueOf(j), x1bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    x1bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (x1bVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            z1b z1bVar = new z1b(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            z1bVar.c = true;
                                            z1bVar.d = i3;
                                            x1bVar2.h.put(Integer.valueOf(i3), z1bVar);
                                        }
                                    }
                                    x1bVar2.d = true;
                                    x1bVar2.c = false;
                                    nr7.f(i).k(nr7.I3, Long.valueOf(j), x1bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = x1bVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        x1bVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    x1bVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = x1bVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        x1bVar2.e.set(f2, tL_starGiftCollection3);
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
