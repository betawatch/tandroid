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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ddf extends qb9 {
    public final Context c;
    public boolean r;
    public boolean s;
    public int x;
    public final /* synthetic */ edf y;
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final SparseArray f = new SparseArray();
    public final HashMap h = new HashMap();
    public final ArrayList n = new ArrayList();
    public int w = 5;

    public ddf(edf edfVar, Context context) {
        this.y = edfVar;
        this.c = context;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return rc9Var.f == 5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0106, code lost:
    
        if (r8.get(r0).equals(-1) != false) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(int i, View view, boolean z) {
        szc szcVar;
        boolean z2;
        boolean z3;
        edf edfVar = this.y;
        LongSparseArray longSparseArray = edfVar.e;
        LongSparseArray longSparseArray2 = edfVar.d;
        szc[] szcVarArr = edfVar.c;
        int i2 = edfVar.a;
        cw6 e0 = cw6.e0(i2);
        int i3 = this.x;
        SparseArray sparseArray = this.d;
        boolean z4 = true;
        ArrayList arrayList = this.e;
        if (i < i3) {
            szcVar = (szc) arrayList.get(((Integer) sparseArray.get(i)).intValue());
            ArrayList arrayList2 = e0.y0[0];
            boolean z5 = arrayList2 != null && arrayList2.contains(Long.valueOf(szcVar.set.id));
            if (z5) {
                e0.h1(szcVar.set.id);
            }
            z2 = z5;
        } else {
            szcVar = (szc) arrayList.get(((Integer) sparseArray.get(i)).intValue());
            z2 = false;
        }
        szc szcVar2 = szcVar;
        e0.s1(szcVar2);
        int i4 = 0;
        while (true) {
            if (i4 >= szcVarArr.length) {
                z3 = false;
                break;
            }
            if (szcVarArr[i4] != null) {
                dpd q0 = cw6.e0(i2).q0(szcVarArr[i4].set.id);
                if (q0 != null && !q0.set.archived) {
                    szcVarArr[i4] = null;
                } else if (szcVarArr[i4].set.id == szcVar2.set.id) {
                    z3 = true;
                    break;
                }
            }
            i4++;
        }
        boolean E0 = e0.E0(szcVar2.set.id, true);
        boolean z6 = longSparseArray2.indexOfKey(szcVar2.set.id) >= 0;
        boolean z7 = longSparseArray.indexOfKey(szcVar2.set.id) >= 0;
        if (z6 && E0) {
            longSparseArray2.remove(szcVar2.set.id);
            z6 = false;
        } else if (z7 && !E0) {
            longSparseArray.remove(szcVar2.set.id);
        }
        xa4 xa4Var = (xa4) view;
        xa4Var.c(szcVar2, z2, z, 0, 0, z3);
        xa4Var.b(!z3 && z6, z);
        if (i > 0) {
            int i5 = i - 1;
            if (sparseArray.get(i5) != null) {
            }
            xa4Var.setNeedDivider(z4);
        }
        z4 = false;
        xa4Var.setNeedDivider(z4);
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
    
        if ((r10 instanceof ua4) == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        ((ua4) r10).f.a(true, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        if ((r10 instanceof xa4) == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
    
        ((xa4) r10).b(true, true);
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
    
        r3 = (szc) r10.get(r1);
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
    public final void F(szc szcVar, FrameLayout frameLayout) {
        edf edfVar = this.y;
        szc[] szcVarArr = edfVar.c;
        int i = 0;
        while (true) {
            if (i >= szcVarArr.length) {
                break;
            }
            if (szcVarArr[i] != null) {
                dpd q0 = cw6.e0(edfVar.a).q0(szcVarArr[i].set.id);
                if (q0 != null && !q0.set.archived) {
                    szcVarArr[i] = null;
                    break;
                } else if (szcVarArr[i].set.id == szcVar.set.id) {
                    return;
                }
            }
            i++;
        }
    }

    public final void G() {
        int i;
        int i2;
        edf edfVar = this.y;
        int measuredWidth = edfVar.getMeasuredWidth();
        int i3 = 0;
        if (measuredWidth != 0) {
            int max = Math.max(5, measuredWidth / pm.M(72.0f));
            this.w = max;
            ycf ycfVar = edfVar.r;
            if (ycfVar.J != max) {
                ycfVar.x1(max);
                edfVar.N = false;
            }
        }
        if (edfVar.N) {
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
        cw6 e0 = cw6.e0(edfVar.a);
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
            szc szcVar = (szc) arrayList2.get(i4);
            if (!szcVar.covers.isEmpty() || szcVar.cover != null) {
                if (i4 == size) {
                    int i7 = this.x;
                    this.x = i7 + 1;
                    sparseArray.put(i7, -1);
                }
                arrayList.add(szcVar);
                sparseArray2.put(this.x, szcVar);
                hashMap.put(szcVar, Integer.valueOf(this.x));
                int i8 = this.x;
                this.x = i8 + 1;
                int i9 = i5 + 1;
                sparseArray.put(i8, Integer.valueOf(i5));
                if (szcVar.covers.isEmpty()) {
                    sparseArray.put(this.x, szcVar.cover);
                } else {
                    i6 = (int) Math.ceil(szcVar.covers.size() / this.w);
                    for (int i10 = i3; i10 < szcVar.covers.size(); i10++) {
                        sparseArray.put(this.x + i10, szcVar.covers.get(i10));
                    }
                }
                int i11 = 0;
                while (true) {
                    i = this.w * i6;
                    i2 = this.x;
                    if (i11 >= i) {
                        break;
                    }
                    sparseArray2.put(i2 + i11, szcVar);
                    i11++;
                }
                this.x = i + i2;
                i5 = i9;
            }
            i4++;
            i3 = 0;
        }
        if (this.x != 0) {
            edfVar.N = true;
            edfVar.O = e0.a0();
        }
        f();
    }

    @Override // vb9
    public final int b() {
        return this.x + 1;
    }

    @Override // vb9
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

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 == 0) {
            ((p5b) view).d((TLRPC.Document) this.d.get(i), null, this.f.get(i), null, false, false);
        } else {
            if (i2 == 1) {
                ((b44) view).setHeight(pm.M(82.0f));
                return;
            }
            if (i2 != 2) {
                if (i2 == 4) {
                    ((qa5) view).setText(rf6.M0(2131747296, null));
                    return;
                } else if (i2 != 5) {
                    return;
                }
            }
            E(i, view, false);
        }
    }

    @Override // vb9
    public final void w(rc9 rc9Var, int i, List list) {
        if (!list.contains(0)) {
            t(rc9Var, i);
            return;
        }
        int i2 = rc9Var.f;
        if (i2 == 2 || i2 == 5) {
            E(i, rc9Var.a, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5, types: [android.view.View] */
    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        edf edfVar = this.y;
        wue wueVar = edfVar.T;
        final byte b = 0;
        boolean z = false;
        byte b2 = 3;
        Context context = this.c;
        if (i != 0) {
            final byte b3 = 1;
            if (i == 1) {
                frameLayout = new b44(context);
            } else if (i == 2) {
                xa4 xa4Var = new xa4(17, edfVar.T, this.c, true, true);
                xa4Var.setAddOnClickListener(new View.OnClickListener(this) { // from class: cdf
                    public final /* synthetic */ ddf b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = b;
                        ddf ddfVar = this.b;
                        switch (b4) {
                            case 0:
                                xa4 xa4Var2 = (xa4) view.getParent();
                                szc stickerSet = xa4Var2.getStickerSet();
                                edf edfVar2 = ddfVar.y;
                                LongSparseArray longSparseArray = edfVar2.d;
                                LongSparseArray longSparseArray2 = edfVar2.e;
                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                    if (!xa4Var2.r) {
                                        ddfVar.F(stickerSet, xa4Var2);
                                        break;
                                    } else {
                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                        edfVar2.b.h(stickerSet);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ua4 ua4Var = (ua4) view.getParent();
                                szc stickerSet2 = ua4Var.getStickerSet();
                                edf edfVar3 = ddfVar.y;
                                LongSparseArray longSparseArray3 = edfVar3.d;
                                LongSparseArray longSparseArray4 = edfVar3.e;
                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                    if (!ua4Var.w) {
                                        ddfVar.F(stickerSet2, ua4Var);
                                        break;
                                    } else {
                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                        edfVar3.b.h(stickerSet2);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                frameLayout = xa4Var;
            } else if (i == 3) {
                frameLayout = new View(context);
            } else if (i == 4) {
                frameLayout = new qa5(context, wueVar);
            } else if (i != 5) {
                frameLayout = null;
            } else {
                ua4 ua4Var = new ua4(context, wueVar);
                ua4Var.setAddOnClickListener(new View.OnClickListener(this) { // from class: cdf
                    public final /* synthetic */ ddf b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = b3;
                        ddf ddfVar = this.b;
                        switch (b4) {
                            case 0:
                                xa4 xa4Var2 = (xa4) view.getParent();
                                szc stickerSet = xa4Var2.getStickerSet();
                                edf edfVar2 = ddfVar.y;
                                LongSparseArray longSparseArray = edfVar2.d;
                                LongSparseArray longSparseArray2 = edfVar2.e;
                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                    if (!xa4Var2.r) {
                                        ddfVar.F(stickerSet, xa4Var2);
                                        break;
                                    } else {
                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                        edfVar2.b.h(stickerSet);
                                        break;
                                    }
                                }
                                break;
                            default:
                                ua4 ua4Var2 = (ua4) view.getParent();
                                szc stickerSet2 = ua4Var2.getStickerSet();
                                edf edfVar3 = ddfVar.y;
                                LongSparseArray longSparseArray3 = edfVar3.d;
                                LongSparseArray longSparseArray4 = edfVar3.e;
                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                    if (!ua4Var2.w) {
                                        ddfVar.F(stickerSet2, ua4Var2);
                                        break;
                                    } else {
                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                        edfVar3.b.h(stickerSet2);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
                ua4Var.getImageView().setLayerNum(3);
                frameLayout = ua4Var;
            }
        } else {
            o34 o34Var = new o34(context, z ? 1 : 0, wueVar, b2);
            o34Var.getImageView().k0(3);
            frameLayout = o34Var;
        }
        return new bb9(frameLayout);
    }
}
