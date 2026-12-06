// default package

import android.content.Context;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class udc extends be9 {
    public final Context c;
    public boolean r;
    public boolean s;
    public int x;
    public final /* synthetic */ vdc y;
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final SparseArray f = new SparseArray();
    public final HashMap h = new HashMap();
    public final ArrayList n = new ArrayList();
    public int w = 5;

    public udc(vdc vdcVar, Context context) {
        this.y = vdcVar;
        this.c = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return ef9Var.f == 5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0106, code lost:
    
        if (r8.get(r0).equals(-1) != false) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(int i, View view, boolean z) {
        TLRPC.StickerSetCovered stickerSetCovered;
        boolean z2;
        boolean z3;
        vdc vdcVar = this.y;
        LongSparseArray longSparseArray = vdcVar.e;
        LongSparseArray longSparseArray2 = vdcVar.d;
        TLRPC.StickerSetCovered[] stickerSetCoveredArr = vdcVar.c;
        int i2 = vdcVar.a;
        yw6 d0 = yw6.d0(i2);
        int i3 = this.x;
        SparseArray sparseArray = this.d;
        boolean z4 = true;
        ArrayList arrayList = this.e;
        if (i < i3) {
            stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue());
            ArrayList arrayList2 = d0.v0[0];
            boolean z5 = arrayList2 != null && arrayList2.contains(Long.valueOf(stickerSetCovered.set.id));
            if (z5) {
                d0.g1(stickerSetCovered.set.id);
            }
            z2 = z5;
        } else {
            stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(((Integer) sparseArray.get(i)).intValue());
            z2 = false;
        }
        TLRPC.StickerSetCovered stickerSetCovered2 = stickerSetCovered;
        d0.r1(stickerSetCovered2);
        int i4 = 0;
        while (true) {
            if (i4 >= stickerSetCoveredArr.length) {
                z3 = false;
                break;
            }
            if (stickerSetCoveredArr[i4] != null) {
                TLRPC.TL_messages_stickerSet p0 = yw6.d0(i2).p0(stickerSetCoveredArr[i4].set.id);
                if (p0 != null && !p0.set.archived) {
                    stickerSetCoveredArr[i4] = null;
                } else if (stickerSetCoveredArr[i4].set.id == stickerSetCovered2.set.id) {
                    z3 = true;
                    break;
                }
            }
            i4++;
        }
        boolean D0 = d0.D0(stickerSetCovered2.set.id, true);
        boolean z6 = longSparseArray2.indexOfKey(stickerSetCovered2.set.id) >= 0;
        boolean z7 = longSparseArray.indexOfKey(stickerSetCovered2.set.id) >= 0;
        if (z6 && D0) {
            longSparseArray2.remove(stickerSetCovered2.set.id);
            z6 = false;
        } else if (z7 && !D0) {
            longSparseArray.remove(stickerSetCovered2.set.id);
        }
        lb4 lb4Var = (lb4) view;
        lb4Var.c(stickerSetCovered2, z2, z, 0, 0, z3);
        lb4Var.b(!z3 && z6, z);
        if (i > 0) {
            int i5 = i - 1;
            if (sparseArray.get(i5) != null) {
            }
            lb4Var.setNeedDivider(z4);
        }
        z4 = false;
        lb4Var.setNeedDivider(z4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003d, code lost:
    
        if (r3 >= r1.length) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
    
        if (r1[r3] != null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0047, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        r1[r3] = r9;
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004b, code lost:
    
        if (r1 != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
    
        if (r10 == null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        if ((r10 instanceof hb4) == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        ((hb4) r10).f.a(true, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        if ((r10 instanceof lb4) == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
    
        ((lb4) r10).b(true, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        r0.d.put(r9.set.id, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006f, code lost:
    
        if (r10 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0071, code lost:
    
        r0.b.g(r9, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0076, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0077, code lost:
    
        r10 = r8.f;
        r0 = r10.size();
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007e, code lost:
    
        if (r1 >= r0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0080, code lost:
    
        r3 = (org.telegram.tgnet.TLRPC.StickerSetCovered) r10.get(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0086, code lost:
    
        if (r3 == null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0092, code lost:
    
        if (r3.set.id != r9.set.id) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0094, code lost:
    
        h(r1, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009c, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x004a, code lost:
    
        r1 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F(TLRPC.StickerSetCovered stickerSetCovered, FrameLayout frameLayout) {
        vdc vdcVar = this.y;
        TLRPC.StickerSetCovered[] stickerSetCoveredArr = vdcVar.c;
        int i = 0;
        while (true) {
            if (i >= stickerSetCoveredArr.length) {
                break;
            }
            if (stickerSetCoveredArr[i] != null) {
                TLRPC.TL_messages_stickerSet p0 = yw6.d0(vdcVar.a).p0(stickerSetCoveredArr[i].set.id);
                if (p0 != null && !p0.set.archived) {
                    stickerSetCoveredArr[i] = null;
                    break;
                } else if (stickerSetCoveredArr[i].set.id == stickerSetCovered.set.id) {
                    return;
                }
            }
            i++;
        }
    }

    public final void G() {
        int i;
        int i2;
        vdc vdcVar = this.y;
        int measuredWidth = vdcVar.getMeasuredWidth();
        int i3 = 0;
        if (measuredWidth != 0) {
            int max = Math.max(5, measuredWidth / ul.M(72.0f));
            this.w = max;
            mdc mdcVar = vdcVar.r;
            if (mdcVar.J != max) {
                mdcVar.x1(max);
                vdcVar.K = false;
            }
        }
        if (vdcVar.K) {
            return;
        }
        SparseArray sparseArray = this.d;
        sparseArray.clear();
        SparseArray sparseArray2 = this.f;
        sparseArray2.clear();
        HashMap hashMap = this.h;
        hashMap.clear();
        ArrayList arrayList = this.e;
        arrayList.clear();
        this.x = 0;
        yw6 d0 = yw6.d0(vdcVar.a);
        ArrayList arrayList2 = new ArrayList(d0.t0[0]);
        int size = arrayList2.size();
        arrayList2.addAll(this.n);
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int i6 = 1;
            if (i4 >= arrayList2.size()) {
                break;
            }
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList2.get(i4);
            if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                if (i4 == size) {
                    int i7 = this.x;
                    this.x = i7 + 1;
                    sparseArray.put(i7, -1);
                }
                arrayList.add(stickerSetCovered);
                sparseArray2.put(this.x, stickerSetCovered);
                hashMap.put(stickerSetCovered, Integer.valueOf(this.x));
                int i8 = this.x;
                this.x = i8 + 1;
                int i9 = i5 + 1;
                sparseArray.put(i8, Integer.valueOf(i5));
                if (stickerSetCovered.covers.isEmpty()) {
                    sparseArray.put(this.x, stickerSetCovered.cover);
                } else {
                    i6 = (int) Math.ceil(stickerSetCovered.covers.size() / this.w);
                    for (int i10 = i3; i10 < stickerSetCovered.covers.size(); i10++) {
                        sparseArray.put(this.x + i10, stickerSetCovered.covers.get(i10));
                    }
                }
                int i11 = 0;
                while (true) {
                    i = this.w * i6;
                    i2 = this.x;
                    if (i11 >= i) {
                        break;
                    }
                    sparseArray2.put(i2 + i11, stickerSetCovered);
                    i11++;
                }
                this.x = i + i2;
                i5 = i9;
            }
            i4++;
            i3 = 0;
        }
        if (this.x != 0) {
            vdcVar.K = true;
            vdcVar.L = d0.Z();
        }
        f();
    }

    @Override // ie9
    public final int b() {
        return this.x + 1;
    }

    @Override // ie9
    public final int d(int i) {
        if (i == this.x) {
            return 3;
        }
        Object obj = this.d.get(i);
        if (obj == null) {
            return 1;
        }
        if (obj instanceof TLRPC.Document) {
            return 0;
        }
        return obj.equals(-1) ? 4 : 2;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 == 0) {
            ((nab) view).d((TLRPC.Document) this.d.get(i), null, this.f.get(i), null, false, false);
        } else {
            if (i2 == 1) {
                ((b54) view).setHeight(ul.M(82.0f));
                return;
            }
            if (i2 != 2) {
                if (i2 == 4) {
                    ((w95) view).setText(fg6.M0(2131747439, null));
                    return;
                } else if (i2 != 5) {
                    return;
                }
            }
            E(i, view, false);
        }
    }

    @Override // ie9
    public final void u(ef9 ef9Var, int i, List list) {
        if (!list.contains(0)) {
            t(ef9Var, i);
            return;
        }
        int i2 = ef9Var.f;
        if (i2 == 2 || i2 == 5) {
            E(i, ef9Var.a, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5, types: [android.view.View] */
    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        vdc vdcVar = this.y;
        nvb nvbVar = vdcVar.Q;
        final byte b = 0;
        boolean z = false;
        byte b2 = 3;
        Context context = this.c;
        if (i != 0) {
            final byte b3 = 1;
            if (i == 1) {
                frameLayout = new b54(context);
            } else if (i == 2) {
                lb4 lb4Var = new lb4(17, vdcVar.Q, this.c, true, true);
                lb4Var.setAddOnClickListener(new View.OnClickListener(this) { // from class: tdc
                    public final /* synthetic */ udc b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = b;
                        udc udcVar = this.b;
                        switch (b4) {
                            case 0:
                                lb4 lb4Var2 = (lb4) view.getParent();
                                TLRPC.StickerSetCovered stickerSet = lb4Var2.getStickerSet();
                                vdc vdcVar2 = udcVar.y;
                                LongSparseArray longSparseArray = vdcVar2.d;
                                LongSparseArray longSparseArray2 = vdcVar2.e;
                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                    if (!lb4Var2.r) {
                                        udcVar.F(stickerSet, lb4Var2);
                                        break;
                                    } else {
                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                        vdcVar2.b.h(stickerSet);
                                        break;
                                    }
                                }
                                break;
                            default:
                                hb4 hb4Var = (hb4) view.getParent();
                                TLRPC.StickerSetCovered stickerSet2 = hb4Var.getStickerSet();
                                vdc vdcVar3 = udcVar.y;
                                LongSparseArray longSparseArray3 = vdcVar3.d;
                                LongSparseArray longSparseArray4 = vdcVar3.e;
                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                    if (!hb4Var.w) {
                                        udcVar.F(stickerSet2, hb4Var);
                                        break;
                                    } else {
                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                        vdcVar3.b.h(stickerSet2);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                frameLayout = lb4Var;
            } else if (i == 3) {
                frameLayout = new View(context);
            } else if (i == 4) {
                frameLayout = new w95(context, nvbVar);
            } else if (i != 5) {
                frameLayout = null;
            } else {
                hb4 hb4Var = new hb4(context, nvbVar);
                hb4Var.setAddOnClickListener(new View.OnClickListener(this) { // from class: tdc
                    public final /* synthetic */ udc b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = b3;
                        udc udcVar = this.b;
                        switch (b4) {
                            case 0:
                                lb4 lb4Var2 = (lb4) view.getParent();
                                TLRPC.StickerSetCovered stickerSet = lb4Var2.getStickerSet();
                                vdc vdcVar2 = udcVar.y;
                                LongSparseArray longSparseArray = vdcVar2.d;
                                LongSparseArray longSparseArray2 = vdcVar2.e;
                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                    if (!lb4Var2.r) {
                                        udcVar.F(stickerSet, lb4Var2);
                                        break;
                                    } else {
                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                        vdcVar2.b.h(stickerSet);
                                        break;
                                    }
                                }
                                break;
                            default:
                                hb4 hb4Var2 = (hb4) view.getParent();
                                TLRPC.StickerSetCovered stickerSet2 = hb4Var2.getStickerSet();
                                vdc vdcVar3 = udcVar.y;
                                LongSparseArray longSparseArray3 = vdcVar3.d;
                                LongSparseArray longSparseArray4 = vdcVar3.e;
                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                    if (!hb4Var2.w) {
                                        udcVar.F(stickerSet2, hb4Var2);
                                        break;
                                    } else {
                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                        vdcVar3.b.h(stickerSet2);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                hb4Var.getImageView().setLayerNum(3);
                frameLayout = hb4Var;
            }
        } else {
            n44 n44Var = new n44(context, z ? 1 : 0, nvbVar, b2);
            n44Var.getImageView().m0(3);
            frameLayout = n44Var;
        }
        return new md9(frameLayout);
    }
}
