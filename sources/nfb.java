// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class nfb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pfb b;

    public /* synthetic */ nfb(pfb pfbVar, byte b) {
        this.a = b;
        this.b = pfbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final pfb pfbVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                cn.g3(new Runnable() { // from class: ofb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        pfb pfbVar2 = pfbVar;
                        switch (b3) {
                            case 0:
                                long j = pfbVar2.b;
                                int i = pfbVar2.a;
                                ArrayList arrayList = pfbVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        pfbVar2.j();
                                        pfbVar2.d = true;
                                        pfbVar2.c = false;
                                        v28.f(i).k(v28.N3, Long.valueOf(j), pfbVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    pfbVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (pfbVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            qfb qfbVar = new qfb(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            qfbVar.c = true;
                                            qfbVar.d = i3;
                                            pfbVar2.h.put(Integer.valueOf(i3), qfbVar);
                                        }
                                    }
                                    pfbVar2.d = true;
                                    pfbVar2.c = false;
                                    v28.f(i).k(v28.N3, Long.valueOf(j), pfbVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = pfbVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        pfbVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    pfbVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = pfbVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        pfbVar2.e.set(f2, tL_starGiftCollection3);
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
                cn.g3(new Runnable() { // from class: ofb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        pfb pfbVar2 = pfbVar;
                        switch (b32) {
                            case 0:
                                long j = pfbVar2.b;
                                int i = pfbVar2.a;
                                ArrayList arrayList = pfbVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        pfbVar2.j();
                                        pfbVar2.d = true;
                                        pfbVar2.c = false;
                                        v28.f(i).k(v28.N3, Long.valueOf(j), pfbVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    pfbVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (pfbVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            qfb qfbVar = new qfb(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            qfbVar.c = true;
                                            qfbVar.d = i3;
                                            pfbVar2.h.put(Integer.valueOf(i3), qfbVar);
                                        }
                                    }
                                    pfbVar2.d = true;
                                    pfbVar2.c = false;
                                    v28.f(i).k(v28.N3, Long.valueOf(j), pfbVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = pfbVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        pfbVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    pfbVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = pfbVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        pfbVar2.e.set(f2, tL_starGiftCollection3);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                pfbVar.getClass();
                final byte b4 = 2;
                cn.g3(new Runnable() { // from class: ofb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        pfb pfbVar2 = pfbVar;
                        switch (b32) {
                            case 0:
                                long j = pfbVar2.b;
                                int i = pfbVar2.a;
                                ArrayList arrayList = pfbVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        pfbVar2.j();
                                        pfbVar2.d = true;
                                        pfbVar2.c = false;
                                        v28.f(i).k(v28.N3, Long.valueOf(j), pfbVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    pfbVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (pfbVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            qfb qfbVar = new qfb(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            qfbVar.c = true;
                                            qfbVar.d = i3;
                                            pfbVar2.h.put(Integer.valueOf(i3), qfbVar);
                                        }
                                    }
                                    pfbVar2.d = true;
                                    pfbVar2.c = false;
                                    v28.f(i).k(v28.N3, Long.valueOf(j), pfbVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = pfbVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        pfbVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    pfbVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = pfbVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        pfbVar2.e.set(f2, tL_starGiftCollection3);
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
