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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cdf extends z79 {
    public final Context c;
    public boolean r;
    public boolean s;
    public int x;
    public final /* synthetic */ ddf y;
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final SparseArray f = new SparseArray();
    public final HashMap h = new HashMap();
    public final ArrayList n = new ArrayList();
    public int w = 5;

    public cdf(ddf ddfVar, Context context) {
        this.y = ddfVar;
        this.c = context;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        return z89Var.f == 5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0106, code lost:
    
        if (r8.get(r0).equals(-1) != false) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(int i, View view, boolean z) {
        vzc vzcVar;
        boolean z2;
        boolean z3;
        ddf ddfVar = this.y;
        LongSparseArray longSparseArray = ddfVar.e;
        LongSparseArray longSparseArray2 = ddfVar.d;
        vzc[] vzcVarArr = ddfVar.c;
        int i2 = ddfVar.a;
        ut6 e0 = ut6.e0(i2);
        int i3 = this.x;
        SparseArray sparseArray = this.d;
        boolean z4 = true;
        ArrayList arrayList = this.e;
        if (i < i3) {
            vzcVar = (vzc) arrayList.get(((Integer) sparseArray.get(i)).intValue());
            ArrayList arrayList2 = e0.y0[0];
            boolean z5 = arrayList2 != null && arrayList2.contains(Long.valueOf(vzcVar.set.id));
            if (z5) {
                e0.h1(vzcVar.set.id);
            }
            z2 = z5;
        } else {
            vzcVar = (vzc) arrayList.get(((Integer) sparseArray.get(i)).intValue());
            z2 = false;
        }
        vzc vzcVar2 = vzcVar;
        e0.s1(vzcVar2);
        int i4 = 0;
        while (true) {
            if (i4 >= vzcVarArr.length) {
                z3 = false;
                break;
            }
            if (vzcVarArr[i4] != null) {
                jpd q0 = ut6.e0(i2).q0(vzcVarArr[i4].set.id);
                if (q0 != null && !q0.set.archived) {
                    vzcVarArr[i4] = null;
                } else if (vzcVarArr[i4].set.id == vzcVar2.set.id) {
                    z3 = true;
                    break;
                }
            }
            i4++;
        }
        boolean E0 = e0.E0(vzcVar2.set.id, true);
        boolean z6 = longSparseArray2.indexOfKey(vzcVar2.set.id) >= 0;
        boolean z7 = longSparseArray.indexOfKey(vzcVar2.set.id) >= 0;
        if (z6 && E0) {
            longSparseArray2.remove(vzcVar2.set.id);
            z6 = false;
        } else if (z7 && !E0) {
            longSparseArray.remove(vzcVar2.set.id);
        }
        f94 f94Var = (f94) view;
        f94Var.c(vzcVar2, z2, z, 0, 0, z3);
        f94Var.b(!z3 && z6, z);
        if (i > 0) {
            int i5 = i - 1;
            if (sparseArray.get(i5) != null) {
            }
            f94Var.setNeedDivider(z4);
        }
        z4 = false;
        f94Var.setNeedDivider(z4);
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
    
        if ((r10 instanceof c94) == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        ((c94) r10).f.a(true, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        if ((r10 instanceof f94) == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
    
        ((f94) r10).b(true, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        r0.d.put(r9.set.id, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006f, code lost:
    
        if (r10 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0071, code lost:
    
        r0.b.j(r9, r1);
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
    
        r3 = (vzc) r10.get(r1);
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
    public final void F(vzc vzcVar, FrameLayout frameLayout) {
        ddf ddfVar = this.y;
        vzc[] vzcVarArr = ddfVar.c;
        int i = 0;
        while (true) {
            if (i >= vzcVarArr.length) {
                break;
            }
            if (vzcVarArr[i] != null) {
                jpd q0 = ut6.e0(ddfVar.a).q0(vzcVarArr[i].set.id);
                if (q0 != null && !q0.set.archived) {
                    vzcVarArr[i] = null;
                    break;
                } else if (vzcVarArr[i].set.id == vzcVar.set.id) {
                    return;
                }
            }
            i++;
        }
    }

    public final void G() {
        int i;
        int i2;
        ddf ddfVar = this.y;
        int measuredWidth = ddfVar.getMeasuredWidth();
        int i3 = 0;
        if (measuredWidth != 0) {
            int max = Math.max(5, measuredWidth / pm.M(72.0f));
            this.w = max;
            zcf zcfVar = ddfVar.r;
            if (zcfVar.J != max) {
                zcfVar.x1(max);
                ddfVar.N = false;
            }
        }
        if (ddfVar.N) {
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
        ut6 e0 = ut6.e0(ddfVar.a);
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
            vzc vzcVar = (vzc) arrayList2.get(i4);
            if (!vzcVar.covers.isEmpty() || vzcVar.cover != null) {
                if (i4 == size) {
                    int i7 = this.x;
                    this.x = i7 + 1;
                    sparseArray.put(i7, -1);
                }
                arrayList.add(vzcVar);
                sparseArray2.put(this.x, vzcVar);
                hashMap.put(vzcVar, Integer.valueOf(this.x));
                int i8 = this.x;
                this.x = i8 + 1;
                int i9 = i5 + 1;
                sparseArray.put(i8, Integer.valueOf(i5));
                if (vzcVar.covers.isEmpty()) {
                    sparseArray.put(this.x, vzcVar.cover);
                } else {
                    i6 = (int) Math.ceil(vzcVar.covers.size() / this.w);
                    for (int i10 = i3; i10 < vzcVar.covers.size(); i10++) {
                        sparseArray.put(this.x + i10, vzcVar.covers.get(i10));
                    }
                }
                int i11 = 0;
                while (true) {
                    i = this.w * i6;
                    i2 = this.x;
                    if (i11 >= i) {
                        break;
                    }
                    sparseArray2.put(i2 + i11, vzcVar);
                    i11++;
                }
                this.x = i + i2;
                i5 = i9;
            }
            i4++;
            i3 = 0;
        }
        if (this.x != 0) {
            ddfVar.N = true;
            ddfVar.O = e0.a0();
        }
        f();
    }

    @Override // d89
    public final int b() {
        return this.x + 1;
    }

    @Override // d89
    public final int d(int i) {
        if (i == this.x) {
            return 3;
        }
        Object obj = this.d.get(i);
        if (obj == null) {
            return 1;
        }
        if (obj instanceof dsb) {
            return 0;
        }
        return obj.equals(-1) ? 4 : 2;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        int i2 = z89Var.f;
        View view = z89Var.a;
        if (i2 == 0) {
            ((p0b) view).d((dsb) this.d.get(i), null, this.f.get(i), null, false, false);
        } else {
            if (i2 == 1) {
                ((i24) view).setHeight(pm.M(82.0f));
                return;
            }
            if (i2 != 2) {
                if (i2 == 4) {
                    ((u85) view).setText(md6.M0(2131747296, null));
                    return;
                } else if (i2 != 5) {
                    return;
                }
            }
            E(i, view, false);
        }
    }

    @Override // d89
    public final void w(z89 z89Var, int i, List list) {
        if (!list.contains(0)) {
            t(z89Var, i);
            return;
        }
        int i2 = z89Var.f;
        if (i2 == 2 || i2 == 5) {
            E(i, z89Var.a, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5, types: [android.view.View] */
    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        ddf ddfVar = this.y;
        ave aveVar = ddfVar.T;
        final byte b = 0;
        boolean z = false;
        byte b2 = 3;
        Context context = this.c;
        if (i != 0) {
            final byte b3 = 1;
            if (i == 1) {
                frameLayout = new i24(context);
            } else if (i == 2) {
                f94 f94Var = new f94(17, ddfVar.T, this.c, true, true);
                f94Var.setAddOnClickListener(new View.OnClickListener(this) { // from class: bdf
                    public final /* synthetic */ cdf b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = b;
                        cdf cdfVar = this.b;
                        switch (b4) {
                            case 0:
                                f94 f94Var2 = (f94) view.getParent();
                                vzc stickerSet = f94Var2.getStickerSet();
                                ddf ddfVar2 = cdfVar.y;
                                LongSparseArray longSparseArray = ddfVar2.d;
                                LongSparseArray longSparseArray2 = ddfVar2.e;
                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                    if (!f94Var2.r) {
                                        cdfVar.F(stickerSet, f94Var2);
                                        break;
                                    } else {
                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                        ddfVar2.b.k(stickerSet);
                                        break;
                                    }
                                }
                                break;
                            default:
                                c94 c94Var = (c94) view.getParent();
                                vzc stickerSet2 = c94Var.getStickerSet();
                                ddf ddfVar3 = cdfVar.y;
                                LongSparseArray longSparseArray3 = ddfVar3.d;
                                LongSparseArray longSparseArray4 = ddfVar3.e;
                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                    if (!c94Var.w) {
                                        cdfVar.F(stickerSet2, c94Var);
                                        break;
                                    } else {
                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                        ddfVar3.b.k(stickerSet2);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                frameLayout = f94Var;
            } else if (i == 3) {
                frameLayout = new View(context);
            } else if (i == 4) {
                frameLayout = new u85(context, aveVar);
            } else if (i != 5) {
                frameLayout = null;
            } else {
                c94 c94Var = new c94(context, aveVar);
                c94Var.setAddOnClickListener(new View.OnClickListener(this) { // from class: bdf
                    public final /* synthetic */ cdf b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = b3;
                        cdf cdfVar = this.b;
                        switch (b4) {
                            case 0:
                                f94 f94Var2 = (f94) view.getParent();
                                vzc stickerSet = f94Var2.getStickerSet();
                                ddf ddfVar2 = cdfVar.y;
                                LongSparseArray longSparseArray = ddfVar2.d;
                                LongSparseArray longSparseArray2 = ddfVar2.e;
                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                    if (!f94Var2.r) {
                                        cdfVar.F(stickerSet, f94Var2);
                                        break;
                                    } else {
                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                        ddfVar2.b.k(stickerSet);
                                        break;
                                    }
                                }
                                break;
                            default:
                                c94 c94Var2 = (c94) view.getParent();
                                vzc stickerSet2 = c94Var2.getStickerSet();
                                ddf ddfVar3 = cdfVar.y;
                                LongSparseArray longSparseArray3 = ddfVar3.d;
                                LongSparseArray longSparseArray4 = ddfVar3.e;
                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                    if (!c94Var2.w) {
                                        cdfVar.F(stickerSet2, c94Var2);
                                        break;
                                    } else {
                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                        ddfVar3.b.k(stickerSet2);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                c94Var.getImageView().setLayerNum(3);
                frameLayout = c94Var;
            }
        } else {
            v14 v14Var = new v14(context, z ? 1 : 0, aveVar, b2);
            v14Var.getImageView().k0(3);
            frameLayout = v14Var;
        }
        return new k79(frameLayout);
    }
}
