// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sza implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uza b;

    public /* synthetic */ sza(uza uzaVar, byte b) {
        this.a = b;
        this.b = uzaVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final uza uzaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                hm.c3(new Runnable() { // from class: tza
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        uza uzaVar2 = uzaVar;
                        switch (b3) {
                            case 0:
                                long j = uzaVar2.b;
                                int i = uzaVar2.a;
                                ArrayList arrayList = uzaVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        uzaVar2.j();
                                        uzaVar2.d = true;
                                        uzaVar2.c = false;
                                        op7.f(i).k(op7.I3, Long.valueOf(j), uzaVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    uzaVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (uzaVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            vza vzaVar = new vza(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            vzaVar.c = true;
                                            vzaVar.d = i3;
                                            uzaVar2.h.put(Integer.valueOf(i3), vzaVar);
                                        }
                                    }
                                    uzaVar2.d = true;
                                    uzaVar2.c = false;
                                    op7.f(i).k(op7.I3, Long.valueOf(j), uzaVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = uzaVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        uzaVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    uzaVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = uzaVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        uzaVar2.e.set(f2, tL_starGiftCollection3);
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
                hm.c3(new Runnable() { // from class: tza
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        uza uzaVar2 = uzaVar;
                        switch (b32) {
                            case 0:
                                long j = uzaVar2.b;
                                int i = uzaVar2.a;
                                ArrayList arrayList = uzaVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        uzaVar2.j();
                                        uzaVar2.d = true;
                                        uzaVar2.c = false;
                                        op7.f(i).k(op7.I3, Long.valueOf(j), uzaVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    uzaVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (uzaVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            vza vzaVar = new vza(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            vzaVar.c = true;
                                            vzaVar.d = i3;
                                            uzaVar2.h.put(Integer.valueOf(i3), vzaVar);
                                        }
                                    }
                                    uzaVar2.d = true;
                                    uzaVar2.c = false;
                                    op7.f(i).k(op7.I3, Long.valueOf(j), uzaVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = uzaVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        uzaVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    uzaVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = uzaVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        uzaVar2.e.set(f2, tL_starGiftCollection3);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                uzaVar.getClass();
                final byte b4 = 2;
                hm.c3(new Runnable() { // from class: tza
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        uza uzaVar2 = uzaVar;
                        switch (b32) {
                            case 0:
                                long j = uzaVar2.b;
                                int i = uzaVar2.a;
                                ArrayList arrayList = uzaVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        uzaVar2.j();
                                        uzaVar2.d = true;
                                        uzaVar2.c = false;
                                        op7.f(i).k(op7.I3, Long.valueOf(j), uzaVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    uzaVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (uzaVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            vza vzaVar = new vza(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            vzaVar.c = true;
                                            vzaVar.d = i3;
                                            uzaVar2.h.put(Integer.valueOf(i3), vzaVar);
                                        }
                                    }
                                    uzaVar2.d = true;
                                    uzaVar2.c = false;
                                    op7.f(i).k(op7.I3, Long.valueOf(j), uzaVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = uzaVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        uzaVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    uzaVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = uzaVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        uzaVar2.e.set(f2, tL_starGiftCollection3);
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
