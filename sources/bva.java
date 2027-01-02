// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class bva implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dva b;

    public /* synthetic */ bva(dva dvaVar, byte b) {
        this.a = b;
        this.b = dvaVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        final dva dvaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                pm.h3(new Runnable() { // from class: cva
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TLObject tLObject2 = tLObject;
                        dva dvaVar2 = dvaVar;
                        switch (b3) {
                            case 0:
                                long j = dvaVar2.b;
                                int i = dvaVar2.a;
                                ArrayList arrayList = dvaVar2.e;
                                if (!(tLObject2 instanceof grd)) {
                                    if (tLObject2 instanceof hrd) {
                                        dvaVar2.j();
                                        dvaVar2.d = true;
                                        dvaVar2.c = false;
                                        jq7.f(i).k(jq7.N3, Long.valueOf(j), dvaVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((grd) tLObject2).collections);
                                    dvaVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        hxc hxcVar = (hxc) obj;
                                        if (dvaVar2.e(hxcVar.collection_id) == null) {
                                            eva evaVar = new eva(i, j, false);
                                            int i3 = hxcVar.collection_id;
                                            evaVar.c = true;
                                            evaVar.d = i3;
                                            dvaVar2.h.put(Integer.valueOf(i3), evaVar);
                                        }
                                    }
                                    dvaVar2.d = true;
                                    dvaVar2.c = false;
                                    jq7.f(i).k(jq7.N3, Long.valueOf(j), dvaVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof hxc) {
                                    hxc hxcVar2 = (hxc) tLObject2;
                                    int f = dvaVar2.f(hxcVar2.collection_id);
                                    if (f >= 0) {
                                        dvaVar2.e.set(f, hxcVar2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof hxc)) {
                                    dvaVar2.getClass();
                                    break;
                                } else {
                                    hxc hxcVar3 = (hxc) tLObject2;
                                    int f2 = dvaVar2.f(hxcVar3.collection_id);
                                    if (f2 >= 0) {
                                        dvaVar2.e.set(f2, hxcVar3);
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
                pm.h3(new Runnable() { // from class: cva
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        TLObject tLObject2 = tLObject;
                        dva dvaVar2 = dvaVar;
                        switch (b32) {
                            case 0:
                                long j = dvaVar2.b;
                                int i = dvaVar2.a;
                                ArrayList arrayList = dvaVar2.e;
                                if (!(tLObject2 instanceof grd)) {
                                    if (tLObject2 instanceof hrd) {
                                        dvaVar2.j();
                                        dvaVar2.d = true;
                                        dvaVar2.c = false;
                                        jq7.f(i).k(jq7.N3, Long.valueOf(j), dvaVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((grd) tLObject2).collections);
                                    dvaVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        hxc hxcVar = (hxc) obj;
                                        if (dvaVar2.e(hxcVar.collection_id) == null) {
                                            eva evaVar = new eva(i, j, false);
                                            int i3 = hxcVar.collection_id;
                                            evaVar.c = true;
                                            evaVar.d = i3;
                                            dvaVar2.h.put(Integer.valueOf(i3), evaVar);
                                        }
                                    }
                                    dvaVar2.d = true;
                                    dvaVar2.c = false;
                                    jq7.f(i).k(jq7.N3, Long.valueOf(j), dvaVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof hxc) {
                                    hxc hxcVar2 = (hxc) tLObject2;
                                    int f = dvaVar2.f(hxcVar2.collection_id);
                                    if (f >= 0) {
                                        dvaVar2.e.set(f, hxcVar2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof hxc)) {
                                    dvaVar2.getClass();
                                    break;
                                } else {
                                    hxc hxcVar3 = (hxc) tLObject2;
                                    int f2 = dvaVar2.f(hxcVar3.collection_id);
                                    if (f2 >= 0) {
                                        dvaVar2.e.set(f2, hxcVar3);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                dvaVar.getClass();
                final byte b4 = 2;
                pm.h3(new Runnable() { // from class: cva
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b4;
                        TLObject tLObject2 = tLObject;
                        dva dvaVar2 = dvaVar;
                        switch (b32) {
                            case 0:
                                long j = dvaVar2.b;
                                int i = dvaVar2.a;
                                ArrayList arrayList = dvaVar2.e;
                                if (!(tLObject2 instanceof grd)) {
                                    if (tLObject2 instanceof hrd) {
                                        dvaVar2.j();
                                        dvaVar2.d = true;
                                        dvaVar2.c = false;
                                        jq7.f(i).k(jq7.N3, Long.valueOf(j), dvaVar2);
                                        break;
                                    }
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(((grd) tLObject2).collections);
                                    dvaVar2.j();
                                    int size = arrayList.size();
                                    int i2 = 0;
                                    while (i2 < size) {
                                        Object obj = arrayList.get(i2);
                                        i2++;
                                        hxc hxcVar = (hxc) obj;
                                        if (dvaVar2.e(hxcVar.collection_id) == null) {
                                            eva evaVar = new eva(i, j, false);
                                            int i3 = hxcVar.collection_id;
                                            evaVar.c = true;
                                            evaVar.d = i3;
                                            dvaVar2.h.put(Integer.valueOf(i3), evaVar);
                                        }
                                    }
                                    dvaVar2.d = true;
                                    dvaVar2.c = false;
                                    jq7.f(i).k(jq7.N3, Long.valueOf(j), dvaVar2);
                                    break;
                                }
                                break;
                            case 1:
                                if (tLObject2 instanceof hxc) {
                                    hxc hxcVar2 = (hxc) tLObject2;
                                    int f = dvaVar2.f(hxcVar2.collection_id);
                                    if (f >= 0) {
                                        dvaVar2.e.set(f, hxcVar2);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!(tLObject2 instanceof hxc)) {
                                    dvaVar2.getClass();
                                    break;
                                } else {
                                    hxc hxcVar3 = (hxc) tLObject2;
                                    int f2 = dvaVar2.f(hxcVar3.collection_id);
                                    if (f2 >= 0) {
                                        dvaVar2.e.set(f2, hxcVar3);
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
