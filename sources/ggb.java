// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ggb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ igb b;

    public /* synthetic */ ggb(igb igbVar, byte b) {
        this.a = b;
        this.b = igbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final igb igbVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                an.h3(new Runnable() { // from class: hgb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        igb igbVar2 = igbVar;
                        switch (b3) {
                            case 0:
                                long j = igbVar2.b;
                                int i = igbVar2.a;
                                ArrayList arrayList = igbVar2.e;
                                if (!(tLObject2 instanceof ooc)) {
                                    if (tLObject2 instanceof poc) {
                                        igbVar2.j();
                                        igbVar2.d = true;
                                        igbVar2.c = false;
                                        e38.f(i).k(e38.N3, Long.valueOf(j), igbVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((ooc) tLObject2).collections);
                                    igbVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (igbVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            jgb jgbVar = new jgb(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            jgbVar.c = true;
                                            jgbVar.d = i3;
                                            igbVar2.h.put(Integer.valueOf(i3), jgbVar);
                                        }
                                    }
                                    igbVar2.d = true;
                                    igbVar2.c = false;
                                    e38.f(i).k(e38.N3, Long.valueOf(j), igbVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = igbVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        igbVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    igbVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = igbVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        igbVar2.e.set(f2, tL_starGiftCollection3);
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
                an.h3(new Runnable() { // from class: hgb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        igb igbVar2 = igbVar;
                        switch (b32) {
                            case 0:
                                long j = igbVar2.b;
                                int i = igbVar2.a;
                                ArrayList arrayList = igbVar2.e;
                                if (!(tLObject2 instanceof ooc)) {
                                    if (tLObject2 instanceof poc) {
                                        igbVar2.j();
                                        igbVar2.d = true;
                                        igbVar2.c = false;
                                        e38.f(i).k(e38.N3, Long.valueOf(j), igbVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((ooc) tLObject2).collections);
                                    igbVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (igbVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            jgb jgbVar = new jgb(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            jgbVar.c = true;
                                            jgbVar.d = i3;
                                            igbVar2.h.put(Integer.valueOf(i3), jgbVar);
                                        }
                                    }
                                    igbVar2.d = true;
                                    igbVar2.c = false;
                                    e38.f(i).k(e38.N3, Long.valueOf(j), igbVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = igbVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        igbVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    igbVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = igbVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        igbVar2.e.set(f2, tL_starGiftCollection3);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                igbVar.getClass();
                final byte b4 = 2;
                an.h3(new Runnable() { // from class: hgb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        igb igbVar2 = igbVar;
                        switch (b32) {
                            case 0:
                                long j = igbVar2.b;
                                int i = igbVar2.a;
                                ArrayList arrayList = igbVar2.e;
                                if (!(tLObject2 instanceof ooc)) {
                                    if (tLObject2 instanceof poc) {
                                        igbVar2.j();
                                        igbVar2.d = true;
                                        igbVar2.c = false;
                                        e38.f(i).k(e38.N3, Long.valueOf(j), igbVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((ooc) tLObject2).collections);
                                    igbVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                                        if (igbVar2.e(tL_starGiftCollection.collection_id) == null) {
                                            jgb jgbVar = new jgb(i, j, false);
                                            int i3 = tL_starGiftCollection.collection_id;
                                            jgbVar.c = true;
                                            jgbVar.d = i3;
                                            igbVar2.h.put(Integer.valueOf(i3), jgbVar);
                                        }
                                    }
                                    igbVar2.d = true;
                                    igbVar2.c = false;
                                    e38.f(i).k(e38.N3, Long.valueOf(j), igbVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof TL_stars.TL_starGiftCollection) {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f = igbVar2.f(tL_starGiftCollection2.collection_id);
                                    if (f >= 0) {
                                        igbVar2.e.set(f, tL_starGiftCollection2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof TL_stars.TL_starGiftCollection)) {
                                    igbVar2.getClass();
                                    break;
                                } else {
                                    TL_stars.TL_starGiftCollection tL_starGiftCollection3 = (TL_stars.TL_starGiftCollection) tLObject2;
                                    int f2 = igbVar2.f(tL_starGiftCollection3.collection_id);
                                    if (f2 >= 0) {
                                        igbVar2.e.set(f2, tL_starGiftCollection3);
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
