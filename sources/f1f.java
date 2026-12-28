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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class f1f extends jf9 {
    public final Context c;
    public boolean r;
    public boolean s;
    public int x;
    public final /* synthetic */ g1f y;
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final SparseArray f = new SparseArray();
    public final HashMap h = new HashMap();
    public final ArrayList n = new ArrayList();
    public int w = 5;

    public f1f(g1f g1fVar, Context context) {
        this.y = g1fVar;
        this.c = context;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return kg9Var.f == 5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0106, code lost:
    
        if (r8.get(r0).equals(-1) != false) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(int i, View view, boolean z) {
        rrc rrcVar;
        boolean z2;
        boolean z3;
        g1f g1fVar = this.y;
        LongSparseArray longSparseArray = g1fVar.e;
        LongSparseArray longSparseArray2 = g1fVar.d;
        rrc[] rrcVarArr = g1fVar.c;
        int i2 = g1fVar.a;
        sy6 e0 = sy6.e0(i2);
        int i3 = this.x;
        SparseArray sparseArray = this.d;
        boolean z4 = true;
        ArrayList arrayList = this.e;
        if (i < i3) {
            rrcVar = (rrc) arrayList.get(((Integer) sparseArray.get(i)).intValue());
            ArrayList arrayList2 = e0.y0[0];
            boolean z5 = arrayList2 != null && arrayList2.contains(Long.valueOf(rrcVar.set.id));
            if (z5) {
                e0.h1(rrcVar.set.id);
            }
            z2 = z5;
        } else {
            rrcVar = (rrc) arrayList.get(((Integer) sparseArray.get(i)).intValue());
            z2 = false;
        }
        rrc rrcVar2 = rrcVar;
        e0.s1(rrcVar2);
        int i4 = 0;
        while (true) {
            if (i4 >= rrcVarArr.length) {
                z3 = false;
                break;
            }
            if (rrcVarArr[i4] != null) {
                TLRPC.TL_messages_stickerSet q0 = sy6.e0(i2).q0(rrcVarArr[i4].set.id);
                if (q0 != null && !q0.set.archived) {
                    rrcVarArr[i4] = null;
                } else if (rrcVarArr[i4].set.id == rrcVar2.set.id) {
                    z3 = true;
                    break;
                }
            }
            i4++;
        }
        boolean E0 = e0.E0(rrcVar2.set.id, true);
        boolean z6 = longSparseArray2.indexOfKey(rrcVar2.set.id) >= 0;
        boolean z7 = longSparseArray.indexOfKey(rrcVar2.set.id) >= 0;
        if (z6 && E0) {
            longSparseArray2.remove(rrcVar2.set.id);
            z6 = false;
        } else if (z7 && !E0) {
            longSparseArray.remove(rrcVar2.set.id);
        }
        xc4 xc4Var = (xc4) view;
        xc4Var.c(rrcVar2, z2, z, 0, 0, z3);
        xc4Var.b(!z3 && z6, z);
        if (i > 0) {
            int i5 = i - 1;
            if (sparseArray.get(i5) != null) {
            }
            xc4Var.setNeedDivider(z4);
        }
        z4 = false;
        xc4Var.setNeedDivider(z4);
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
    
        if ((r10 instanceof uc4) == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        ((uc4) r10).f.a(true, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        if ((r10 instanceof xc4) == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
    
        ((xc4) r10).b(true, true);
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
    
        r3 = (rrc) r10.get(r1);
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
    public final void F(rrc rrcVar, FrameLayout frameLayout) {
        g1f g1fVar = this.y;
        rrc[] rrcVarArr = g1fVar.c;
        int i = 0;
        while (true) {
            if (i >= rrcVarArr.length) {
                break;
            }
            if (rrcVarArr[i] != null) {
                TLRPC.TL_messages_stickerSet q0 = sy6.e0(g1fVar.a).q0(rrcVarArr[i].set.id);
                if (q0 != null && !q0.set.archived) {
                    rrcVarArr[i] = null;
                    break;
                } else if (rrcVarArr[i].set.id == rrcVar.set.id) {
                    return;
                }
            }
            i++;
        }
    }

    public final void G() {
        int i;
        int i2;
        g1f g1fVar = this.y;
        int measuredWidth = g1fVar.getMeasuredWidth();
        int i3 = 0;
        if (measuredWidth != 0) {
            int max = Math.max(5, measuredWidth / nm.M(72.0f));
            this.w = max;
            z0f z0fVar = g1fVar.r;
            if (z0fVar.J != max) {
                z0fVar.x1(max);
                g1fVar.N = false;
            }
        }
        if (g1fVar.N) {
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
        sy6 e0 = sy6.e0(g1fVar.a);
        ArrayList arrayList2 = new ArrayList(e0.w0[0]);
        int size = arrayList2.size();
        arrayList2.addAll(this.n);
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int i6 = 1;
            if (i4 >= arrayList2.size()) {
                break;
            }
            rrc rrcVar = (rrc) arrayList2.get(i4);
            if (!rrcVar.covers.isEmpty() || rrcVar.cover != null) {
                if (i4 == size) {
                    int i7 = this.x;
                    this.x = i7 + 1;
                    sparseArray.put(i7, -1);
                }
                arrayList.add(rrcVar);
                sparseArray2.put(this.x, rrcVar);
                hashMap.put(rrcVar, Integer.valueOf(this.x));
                int i8 = this.x;
                this.x = i8 + 1;
                int i9 = i5 + 1;
                sparseArray.put(i8, Integer.valueOf(i5));
                if (rrcVar.covers.isEmpty()) {
                    sparseArray.put(this.x, rrcVar.cover);
                } else {
                    i6 = (int) Math.ceil(rrcVar.covers.size() / this.w);
                    for (int i10 = i3; i10 < rrcVar.covers.size(); i10++) {
                        sparseArray.put(this.x + i10, rrcVar.covers.get(i10));
                    }
                }
                int i11 = 0;
                while (true) {
                    i = this.w * i6;
                    i2 = this.x;
                    if (i11 >= i) {
                        break;
                    }
                    sparseArray2.put(i2 + i11, rrcVar);
                    i11++;
                }
                this.x = i + i2;
                i5 = i9;
            }
            i4++;
            i3 = 0;
        }
        if (this.x != 0) {
            g1fVar.N = true;
            g1fVar.O = e0.a0();
        }
        f();
    }

    @Override // of9
    public final int b() {
        return this.x + 1;
    }

    @Override // of9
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

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 == 0) {
            ((xab) view).d((TLRPC.Document) this.d.get(i), null, this.f.get(i), null, false, false);
        } else {
            if (i2 == 1) {
                ((y54) view).setHeight(nm.M(82.0f));
                return;
            }
            if (i2 != 2) {
                if (i2 == 4) {
                    ((id5) view).setText(ki6.M0(2131747329, null));
                    return;
                } else if (i2 != 5) {
                    return;
                }
            }
            E(i, view, false);
        }
    }

    @Override // of9
    public final void w(kg9 kg9Var, int i, List list) {
        if (!list.contains(0)) {
            t(kg9Var, i);
            return;
        }
        int i2 = kg9Var.f;
        if (i2 == 2 || i2 == 5) {
            E(i, kg9Var.a, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5, types: [android.view.View] */
    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        g1f g1fVar = this.y;
        wie wieVar = g1fVar.T;
        final byte b = 0;
        boolean z = false;
        byte b2 = 3;
        Context context = this.c;
        if (i != 0) {
            final byte b3 = 1;
            if (i == 1) {
                frameLayout = new y54(context);
            } else if (i == 2) {
                xc4 xc4Var = new xc4(17, g1fVar.T, this.c, true, true);
                xc4Var.setAddOnClickListener(new View.OnClickListener(this) { // from class: e1f
                    public final /* synthetic */ f1f b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = b;
                        f1f f1fVar = this.b;
                        switch (b4) {
                            case 0:
                                xc4 xc4Var2 = (xc4) view.getParent();
                                rrc stickerSet = xc4Var2.getStickerSet();
                                g1f g1fVar2 = f1fVar.y;
                                LongSparseArray longSparseArray = g1fVar2.d;
                                LongSparseArray longSparseArray2 = g1fVar2.e;
                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                    if (!xc4Var2.r) {
                                        f1fVar.F(stickerSet, xc4Var2);
                                        break;
                                    } else {
                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                        g1fVar2.b.h(stickerSet);
                                        break;
                                    }
                                }
                                break;
                            default:
                                uc4 uc4Var = (uc4) view.getParent();
                                rrc stickerSet2 = uc4Var.getStickerSet();
                                g1f g1fVar3 = f1fVar.y;
                                LongSparseArray longSparseArray3 = g1fVar3.d;
                                LongSparseArray longSparseArray4 = g1fVar3.e;
                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                    if (!uc4Var.w) {
                                        f1fVar.F(stickerSet2, uc4Var);
                                        break;
                                    } else {
                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                        g1fVar3.b.h(stickerSet2);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                frameLayout = xc4Var;
            } else if (i == 3) {
                frameLayout = new View(context);
            } else if (i == 4) {
                frameLayout = new id5(context, wieVar);
            } else if (i != 5) {
                frameLayout = null;
            } else {
                uc4 uc4Var = new uc4(context, wieVar);
                uc4Var.setAddOnClickListener(new View.OnClickListener(this) { // from class: e1f
                    public final /* synthetic */ f1f b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = b3;
                        f1f f1fVar = this.b;
                        switch (b4) {
                            case 0:
                                xc4 xc4Var2 = (xc4) view.getParent();
                                rrc stickerSet = xc4Var2.getStickerSet();
                                g1f g1fVar2 = f1fVar.y;
                                LongSparseArray longSparseArray = g1fVar2.d;
                                LongSparseArray longSparseArray2 = g1fVar2.e;
                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                    if (!xc4Var2.r) {
                                        f1fVar.F(stickerSet, xc4Var2);
                                        break;
                                    } else {
                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                        g1fVar2.b.h(stickerSet);
                                        break;
                                    }
                                }
                                break;
                            default:
                                uc4 uc4Var2 = (uc4) view.getParent();
                                rrc stickerSet2 = uc4Var2.getStickerSet();
                                g1f g1fVar3 = f1fVar.y;
                                LongSparseArray longSparseArray3 = g1fVar3.d;
                                LongSparseArray longSparseArray4 = g1fVar3.e;
                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                    if (!uc4Var2.w) {
                                        f1fVar.F(stickerSet2, uc4Var2);
                                        break;
                                    } else {
                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                        g1fVar3.b.h(stickerSet2);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                uc4Var.getImageView().setLayerNum(3);
                frameLayout = uc4Var;
            }
        } else {
            k54 k54Var = new k54(context, z ? 1 : 0, wieVar, b2);
            k54Var.getImageView().k0(3);
            frameLayout = k54Var;
        }
        return new ue9(frameLayout);
    }
}
