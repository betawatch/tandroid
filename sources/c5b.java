// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class c5b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e5b b;

    public /* synthetic */ c5b(e5b e5bVar, byte b) {
        this.a = b;
        this.b = e5bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final e5b e5bVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                nm.h3(new Runnable() { // from class: d5b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        e5b e5bVar2 = e5bVar;
                        switch (b3) {
                            case 0:
                                long j = e5bVar2.b;
                                int i = e5bVar2.a;
                                ArrayList arrayList = e5bVar2.e;
                                if (!(tLObject2 instanceof pfd)) {
                                    if (tLObject2 instanceof qfd) {
                                        e5bVar2.j();
                                        e5bVar2.d = true;
                                        e5bVar2.c = false;
                                        yv7.f(i).k(yv7.N3, Long.valueOf(j), e5bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((pfd) tLObject2).collections);
                                    e5bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        iqc iqcVar = (iqc) obj;
                                        if (e5bVar2.e(iqcVar.collection_id) == null) {
                                            f5b f5bVar = new f5b(i, j, false);
                                            int i3 = iqcVar.collection_id;
                                            f5bVar.c = true;
                                            f5bVar.d = i3;
                                            e5bVar2.h.put(Integer.valueOf(i3), f5bVar);
                                        }
                                    }
                                    e5bVar2.d = true;
                                    e5bVar2.c = false;
                                    yv7.f(i).k(yv7.N3, Long.valueOf(j), e5bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof iqc) {
                                    iqc iqcVar2 = (iqc) tLObject2;
                                    int f = e5bVar2.f(iqcVar2.collection_id);
                                    if (f >= 0) {
                                        e5bVar2.e.set(f, iqcVar2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof iqc)) {
                                    e5bVar2.getClass();
                                    break;
                                } else {
                                    iqc iqcVar3 = (iqc) tLObject2;
                                    int f2 = e5bVar2.f(iqcVar3.collection_id);
                                    if (f2 >= 0) {
                                        e5bVar2.e.set(f2, iqcVar3);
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
                nm.h3(new Runnable() { // from class: d5b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        e5b e5bVar2 = e5bVar;
                        switch (b32) {
                            case 0:
                                long j = e5bVar2.b;
                                int i = e5bVar2.a;
                                ArrayList arrayList = e5bVar2.e;
                                if (!(tLObject2 instanceof pfd)) {
                                    if (tLObject2 instanceof qfd) {
                                        e5bVar2.j();
                                        e5bVar2.d = true;
                                        e5bVar2.c = false;
                                        yv7.f(i).k(yv7.N3, Long.valueOf(j), e5bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((pfd) tLObject2).collections);
                                    e5bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        iqc iqcVar = (iqc) obj;
                                        if (e5bVar2.e(iqcVar.collection_id) == null) {
                                            f5b f5bVar = new f5b(i, j, false);
                                            int i3 = iqcVar.collection_id;
                                            f5bVar.c = true;
                                            f5bVar.d = i3;
                                            e5bVar2.h.put(Integer.valueOf(i3), f5bVar);
                                        }
                                    }
                                    e5bVar2.d = true;
                                    e5bVar2.c = false;
                                    yv7.f(i).k(yv7.N3, Long.valueOf(j), e5bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof iqc) {
                                    iqc iqcVar2 = (iqc) tLObject2;
                                    int f = e5bVar2.f(iqcVar2.collection_id);
                                    if (f >= 0) {
                                        e5bVar2.e.set(f, iqcVar2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof iqc)) {
                                    e5bVar2.getClass();
                                    break;
                                } else {
                                    iqc iqcVar3 = (iqc) tLObject2;
                                    int f2 = e5bVar2.f(iqcVar3.collection_id);
                                    if (f2 >= 0) {
                                        e5bVar2.e.set(f2, iqcVar3);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                e5bVar.getClass();
                final byte b4 = 2;
                nm.h3(new Runnable() { // from class: d5b
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        e5b e5bVar2 = e5bVar;
                        switch (b32) {
                            case 0:
                                long j = e5bVar2.b;
                                int i = e5bVar2.a;
                                ArrayList arrayList = e5bVar2.e;
                                if (!(tLObject2 instanceof pfd)) {
                                    if (tLObject2 instanceof qfd) {
                                        e5bVar2.j();
                                        e5bVar2.d = true;
                                        e5bVar2.c = false;
                                        yv7.f(i).k(yv7.N3, Long.valueOf(j), e5bVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((pfd) tLObject2).collections);
                                    e5bVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        iqc iqcVar = (iqc) obj;
                                        if (e5bVar2.e(iqcVar.collection_id) == null) {
                                            f5b f5bVar = new f5b(i, j, false);
                                            int i3 = iqcVar.collection_id;
                                            f5bVar.c = true;
                                            f5bVar.d = i3;
                                            e5bVar2.h.put(Integer.valueOf(i3), f5bVar);
                                        }
                                    }
                                    e5bVar2.d = true;
                                    e5bVar2.c = false;
                                    yv7.f(i).k(yv7.N3, Long.valueOf(j), e5bVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof iqc) {
                                    iqc iqcVar2 = (iqc) tLObject2;
                                    int f = e5bVar2.f(iqcVar2.collection_id);
                                    if (f >= 0) {
                                        e5bVar2.e.set(f, iqcVar2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof iqc)) {
                                    e5bVar2.getClass();
                                    break;
                                } else {
                                    iqc iqcVar3 = (iqc) tLObject2;
                                    int f2 = e5bVar2.f(iqcVar3.collection_id);
                                    if (f2 >= 0) {
                                        e5bVar2.e.set(f2, iqcVar3);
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
