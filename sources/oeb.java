// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class oeb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qeb b;

    public /* synthetic */ oeb(qeb qebVar, byte b) {
        this.a = b;
        this.b = qebVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final qeb qebVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                cm.f3(new Runnable() { // from class: peb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        qeb qebVar2 = qebVar;
                        switch (b3) {
                            case 0:
                                long j = qebVar2.b;
                                int i = qebVar2.a;
                                ArrayList arrayList = qebVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        qebVar2.j();
                                        qebVar2.d = true;
                                        qebVar2.c = false;
                                        v18.f(i).k(v18.K3, Long.valueOf(j), qebVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    qebVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (qebVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            reb rebVar = new reb(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            rebVar.c = true;
                                            rebVar.d = i3;
                                            qebVar2.h.put(Integer.valueOf(i3), rebVar);
                                        }
                                    }
                                    qebVar2.d = true;
                                    qebVar2.c = false;
                                    v18.f(i).k(v18.K3, Long.valueOf(j), qebVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = qebVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        qebVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    qebVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = qebVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        qebVar2.e.set(f2, tL_starGiftCollection3);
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
                cm.f3(new Runnable() { // from class: peb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        qeb qebVar2 = qebVar;
                        switch (b32) {
                            case 0:
                                long j = qebVar2.b;
                                int i = qebVar2.a;
                                ArrayList arrayList = qebVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        qebVar2.j();
                                        qebVar2.d = true;
                                        qebVar2.c = false;
                                        v18.f(i).k(v18.K3, Long.valueOf(j), qebVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    qebVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (qebVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            reb rebVar = new reb(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            rebVar.c = true;
                                            rebVar.d = i3;
                                            qebVar2.h.put(Integer.valueOf(i3), rebVar);
                                        }
                                    }
                                    qebVar2.d = true;
                                    qebVar2.c = false;
                                    v18.f(i).k(v18.K3, Long.valueOf(j), qebVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = qebVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        qebVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    qebVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = qebVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        qebVar2.e.set(f2, tL_starGiftCollection3);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                qebVar.getClass();
                final byte b4 = 2;
                cm.f3(new Runnable() { // from class: peb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        qeb qebVar2 = qebVar;
                        switch (b32) {
                            case 0:
                                long j = qebVar2.b;
                                int i = qebVar2.a;
                                ArrayList arrayList = qebVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        qebVar2.j();
                                        qebVar2.d = true;
                                        qebVar2.c = false;
                                        v18.f(i).k(v18.K3, Long.valueOf(j), qebVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    qebVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (qebVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            reb rebVar = new reb(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            rebVar.c = true;
                                            rebVar.d = i3;
                                            qebVar2.h.put(Integer.valueOf(i3), rebVar);
                                        }
                                    }
                                    qebVar2.d = true;
                                    qebVar2.c = false;
                                    v18.f(i).k(v18.K3, Long.valueOf(j), qebVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = qebVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        qebVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    qebVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = qebVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        qebVar2.e.set(f2, tL_starGiftCollection3);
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
