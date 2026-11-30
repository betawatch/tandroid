// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kza implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mza b;

    public /* synthetic */ kza(mza mzaVar, byte b) {
        this.a = b;
        this.b = mzaVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final mza mzaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                gl.d3(new Runnable() { // from class: lza
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        mza mzaVar2 = mzaVar;
                        switch (b3) {
                            case 0:
                                long j = mzaVar2.b;
                                int i = mzaVar2.a;
                                ArrayList arrayList = mzaVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        mzaVar2.j();
                                        mzaVar2.d = true;
                                        mzaVar2.c = false;
                                        ep7.f(i).k(ep7.J3, Long.valueOf(j), mzaVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    mzaVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (mzaVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            nza nzaVar = new nza(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            nzaVar.c = true;
                                            nzaVar.d = i3;
                                            mzaVar2.h.put(Integer.valueOf(i3), nzaVar);
                                        }
                                    }
                                    mzaVar2.d = true;
                                    mzaVar2.c = false;
                                    ep7.f(i).k(ep7.J3, Long.valueOf(j), mzaVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = mzaVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        mzaVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    mzaVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = mzaVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        mzaVar2.e.set(f2, tL_starGiftCollection3);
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
                gl.d3(new Runnable() { // from class: lza
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        mza mzaVar2 = mzaVar;
                        switch (b32) {
                            case 0:
                                long j = mzaVar2.b;
                                int i = mzaVar2.a;
                                ArrayList arrayList = mzaVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        mzaVar2.j();
                                        mzaVar2.d = true;
                                        mzaVar2.c = false;
                                        ep7.f(i).k(ep7.J3, Long.valueOf(j), mzaVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    mzaVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (mzaVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            nza nzaVar = new nza(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            nzaVar.c = true;
                                            nzaVar.d = i3;
                                            mzaVar2.h.put(Integer.valueOf(i3), nzaVar);
                                        }
                                    }
                                    mzaVar2.d = true;
                                    mzaVar2.c = false;
                                    ep7.f(i).k(ep7.J3, Long.valueOf(j), mzaVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = mzaVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        mzaVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    mzaVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = mzaVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        mzaVar2.e.set(f2, tL_starGiftCollection3);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                mzaVar.getClass();
                final byte b4 = 2;
                gl.d3(new Runnable() { // from class: lza
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        mza mzaVar2 = mzaVar;
                        switch (b32) {
                            case 0:
                                long j = mzaVar2.b;
                                int i = mzaVar2.a;
                                ArrayList arrayList = mzaVar2.e;
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollections)) {
                                    if (tLObject2 instanceof TL_stars.TL_starGiftCollectionsNotModified) {
                                        mzaVar2.j();
                                        mzaVar2.d = true;
                                        mzaVar2.c = false;
                                        ep7.f(i).k(ep7.J3, Long.valueOf(j), mzaVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((TL_stars.TL_starGiftCollections) tLObject2).collections);
                                    mzaVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (mzaVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            nza nzaVar = new nza(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            nzaVar.c = true;
                                            nzaVar.d = i3;
                                            mzaVar2.h.put(Integer.valueOf(i3), nzaVar);
                                        }
                                    }
                                    mzaVar2.d = true;
                                    mzaVar2.c = false;
                                    ep7.f(i).k(ep7.J3, Long.valueOf(j), mzaVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = mzaVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        mzaVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    mzaVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = mzaVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        mzaVar2.e.set(f2, tL_starGiftCollection3);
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
