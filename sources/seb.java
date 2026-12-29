// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class seb extends bh9 {
    public int H;
    public ImageView P;
    public TextView Q;
    public int R;
    public int S;
    public int T;
    public boolean U;
    public String V;
    public final ule X;
    public final Context d;
    public final ul9 e;
    public final juc[] f;
    public final LongSparseArray h;
    public final LongSparseArray n;
    public final int c = t9f.w0;
    public final SparseArray r = new SparseArray();
    public final SparseArray s = new SparseArray();
    public final SparseArray w = new SparseArray();
    public final SparseIntArray x = new SparseIntArray();
    public final SparseArray y = new SparseArray();
    public final ArrayList I = new ArrayList();
    public final ArrayList J = new ArrayList();
    public final HashMap K = new HashMap();
    public final HashMap L = new HashMap();
    public final HashMap M = new HashMap();
    public final ArrayList N = new ArrayList();
    public final SparseArray O = new SparseArray();
    public final reb W = new reb(this);

    public seb(Context context, ul9 ul9Var, juc[] jucVarArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, ule uleVar) {
        this.d = context;
        this.e = ul9Var;
        this.f = jucVarArr;
        this.h = longSparseArray;
        this.n = longSparseArray2;
        this.X = uleVar;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d5, code lost:
    
        if (r0 != false) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(yc4 yc4Var, int i, boolean z) {
        boolean z2;
        yc4 yc4Var2;
        boolean z3;
        int i2 = this.c;
        zz6 e0 = zz6.e0(i2);
        ArrayList arrayList = e0.y0[0];
        juc jucVar = (juc) this.s.get(i);
        boolean z4 = arrayList != null && arrayList.contains(Long.valueOf(jucVar.set.id));
        int i3 = 0;
        while (true) {
            juc[] jucVarArr = this.f;
            if (i3 >= jucVarArr.length) {
                z2 = false;
                break;
            }
            if (jucVarArr[i3] != null) {
                TLRPC.TL_messages_stickerSet q0 = zz6.e0(i2).q0(jucVarArr[i3].set.id);
                if (q0 != null && !q0.set.archived) {
                    jucVarArr[i3] = null;
                } else if (jucVarArr[i3].set.id == jucVar.set.id) {
                    z2 = true;
                    break;
                }
            }
            i3++;
        }
        int C1 = TextUtils.isEmpty(this.V) ? -1 : nm.C1(jucVar.set.title, this.V);
        if (C1 >= 0) {
            yc4Var2 = yc4Var;
            z3 = z;
            yc4Var2.c(jucVar, z4, z3, C1, this.V.length(), z2);
        } else {
            yc4Var2 = yc4Var;
            z3 = z;
            yc4Var2.c(jucVar, z4, z3, 0, 0, z2);
            if (!TextUtils.isEmpty(this.V) && nm.C1(jucVar.set.short_name, this.V) == 0) {
                yc4Var2.d(this.V.length(), jucVar.set.short_name);
            }
        }
        if (z4) {
            e0.h1(jucVar.set.id);
        }
        long j = jucVar.set.id;
        LongSparseArray longSparseArray = this.h;
        boolean z5 = longSparseArray.indexOfKey(j) >= 0;
        long j2 = jucVar.set.id;
        LongSparseArray longSparseArray2 = this.n;
        boolean z6 = longSparseArray2.indexOfKey(j2) >= 0;
        if (z5) {
            if (yc4Var2.r) {
                longSparseArray.remove(jucVar.set.id);
                z5 = false;
            }
            if (z6 && !yc4Var2.r) {
                longSparseArray2.remove(jucVar.set.id);
            }
        }
        yc4Var2.b(!z2 && z5, z3);
        e0.s1(jucVar);
        yc4Var2.setNeedDivider(i > 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        if (r1 >= r2.length) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
    
        if (r2[r1] != null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0045, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        r2[r1] = r8;
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
    
        if (r1 != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (r9 == null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004d, code lost:
    
        r9.b(true, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
    
        r7.h.put(r8.set.id, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0059, code lost:
    
        if (r9 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005b, code lost:
    
        ((v4f) r7.e.b).g(r9.getStickerSet(), r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0069, code lost:
    
        r9 = r7.O;
        r1 = r9.size();
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
    
        if (r2 >= r1) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0072, code lost:
    
        r3 = (juc) r9.get(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0078, code lost:
    
        if (r3 == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0084, code lost:
    
        if (r3.set.id != r8.set.id) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0086, code lost:
    
        h(r2, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008e, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0048, code lost:
    
        r1 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F(juc jucVar, yc4 yc4Var) {
        int i = 0;
        while (true) {
            juc[] jucVarArr = this.f;
            if (i >= jucVarArr.length) {
                break;
            }
            if (jucVarArr[i] != null) {
                TLRPC.TL_messages_stickerSet q0 = zz6.e0(this.c).q0(jucVarArr[i].set.id);
                if (q0 != null && !q0.set.archived) {
                    jucVarArr[i] = null;
                    break;
                } else if (jucVarArr[i].set.id == jucVar.set.id) {
                    return;
                }
            }
            i++;
        }
    }

    @Override // gh9
    public final int b() {
        return Math.max(1, this.H + 1);
    }

    @Override // gh9
    public final int d(int i) {
        if (i == 0 && this.H == 0) {
            return 5;
        }
        if (i == b() - 1) {
            return 4;
        }
        Object obj = this.s.get(i);
        if (obj == null) {
            return 1;
        }
        if (obj instanceof TLRPC.Document) {
            return 0;
        }
        return obj instanceof juc ? 3 : 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v20, types: [org.telegram.tgnet.TLRPC$TL_messages_stickerSet, org.telegram.tgnet.TLRPC$messages_StickerSet] */
    @Override // gh9
    public final void f() {
        ul9 ul9Var;
        int i;
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i2;
        ArrayList<TLRPC.Document> arrayList3;
        ArrayList arrayList4;
        juc jucVar;
        SparseArray sparseArray2 = this.r;
        sparseArray2.clear();
        SparseIntArray sparseIntArray = this.x;
        sparseIntArray.clear();
        SparseArray sparseArray3 = this.s;
        sparseArray3.clear();
        SparseArray sparseArray4 = this.O;
        sparseArray4.clear();
        SparseArray sparseArray5 = this.y;
        sparseArray5.clear();
        this.H = 0;
        ArrayList arrayList5 = this.I;
        int size = arrayList5.size();
        ArrayList arrayList6 = this.J;
        int size2 = arrayList6.size();
        ArrayList arrayList7 = this.N;
        int i3 = !arrayList7.isEmpty() ? 1 : 0;
        int i4 = 0;
        int i5 = 0;
        while (i4 < size + size2 + i3) {
            SparseArray sparseArray6 = this.w;
            ul9 ul9Var2 = this.e;
            if (i4 < size2) {
                ul9Var = ul9Var2;
                ?? r6 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i4);
                i = size;
                arrayList3 = r6.documents;
                sparseArray = sparseArray5;
                arrayList = arrayList6;
                arrayList2 = arrayList7;
                i2 = i3;
                jucVar = r6;
            } else {
                ul9Var = ul9Var2;
                i = size;
                int i6 = i4 - size2;
                if (i6 < i3) {
                    int size3 = arrayList7.size();
                    String str = "";
                    arrayList = arrayList6;
                    i2 = i3;
                    int i7 = 0;
                    int i8 = 0;
                    while (i7 < size3) {
                        int i9 = size3;
                        ArrayList arrayList8 = (ArrayList) arrayList7.get(i7);
                        int i10 = i7;
                        String str2 = (String) this.M.get(arrayList8);
                        if (str2 != null && !str.equals(str2)) {
                            sparseArray5.put(this.H + i8, str2);
                            str = str2;
                        }
                        int size4 = arrayList8.size();
                        SparseArray sparseArray7 = sparseArray5;
                        int i11 = 0;
                        while (i11 < size4) {
                            String str3 = str;
                            int i12 = this.H + i8;
                            int i13 = size4;
                            int h = (i8 / ul9Var.h()) + i5;
                            int i14 = i11;
                            TLRPC.Document document = (TLRPC.Document) arrayList8.get(i11);
                            sparseArray3.put(i12, document);
                            ArrayList arrayList9 = arrayList7;
                            int i15 = i8;
                            TLRPC.TL_messages_stickerSet q0 = zz6.e0(this.c).q0(zz6.s0(document));
                            if (q0 != null) {
                                sparseArray6.put(i12, q0);
                            }
                            sparseIntArray.put(i12, h);
                            i8 = i15 + 1;
                            i11 = i14 + 1;
                            str = str3;
                            size4 = i13;
                            arrayList7 = arrayList9;
                        }
                        i7 = i10 + 1;
                        size3 = i9;
                        sparseArray5 = sparseArray7;
                    }
                    sparseArray = sparseArray5;
                    arrayList2 = arrayList7;
                    int ceil = (int) Math.ceil(i8 / ul9Var.h());
                    for (int i16 = 0; i16 < ceil; i16++) {
                        sparseArray2.put(i5 + i16, Integer.valueOf(i8));
                    }
                    this.H = (ul9Var.h() * ceil) + this.H;
                    i5 += ceil;
                    arrayList4 = arrayList5;
                    i4++;
                    size = i;
                    arrayList6 = arrayList;
                    i3 = i2;
                    sparseArray5 = sparseArray;
                    arrayList5 = arrayList4;
                    arrayList7 = arrayList2;
                } else {
                    sparseArray = sparseArray5;
                    arrayList = arrayList6;
                    arrayList2 = arrayList7;
                    i2 = i3;
                    juc jucVar2 = (juc) arrayList5.get(i6 - i2);
                    arrayList3 = jucVar2.covers;
                    jucVar = jucVar2;
                }
            }
            if (!arrayList3.isEmpty()) {
                int ceil2 = (int) Math.ceil(arrayList3.size() / ul9Var.h());
                sparseArray3.put(this.H, jucVar);
                if (i4 >= size2 && (jucVar instanceof juc)) {
                    sparseArray4.put(this.H, jucVar);
                }
                sparseIntArray.put(this.H, i5);
                int size5 = arrayList3.size();
                int i17 = 0;
                while (i17 < size5) {
                    int i18 = i17 + 1;
                    int i19 = ceil2;
                    int i20 = this.H + i18;
                    int h2 = i17 / ul9Var.h();
                    ArrayList arrayList10 = arrayList5;
                    sparseArray3.put(i20, arrayList3.get(i17));
                    sparseArray6.put(i20, jucVar);
                    sparseIntArray.put(i20, h2 + i5 + 1);
                    if (i4 >= size2 && (jucVar instanceof juc)) {
                        sparseArray4.put(i20, jucVar);
                    }
                    i17 = i18;
                    ceil2 = i19;
                    arrayList5 = arrayList10;
                }
                int i21 = ceil2;
                arrayList4 = arrayList5;
                int i22 = i21 + 1;
                for (int i23 = 0; i23 < i22; i23++) {
                    sparseArray2.put(i5 + i23, jucVar);
                }
                this.H = (ul9Var.h() * i21) + 1 + this.H;
                i5 += i22;
                i4++;
                size = i;
                arrayList6 = arrayList;
                i3 = i2;
                sparseArray5 = sparseArray;
                arrayList5 = arrayList4;
                arrayList7 = arrayList2;
            }
            arrayList4 = arrayList5;
            i4++;
            size = i;
            arrayList6 = arrayList;
            i3 = i2;
            sparseArray5 = sparseArray;
            arrayList5 = arrayList4;
            arrayList7 = arrayList2;
        }
        super.f();
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        SparseArray sparseArray = this.s;
        if (i2 == 0) {
            ((qcb) view).d((TLRPC.Document) sparseArray.get(i), null, this.w.get(i), (String) this.y.get(i), false, false);
            return;
        }
        if (i2 == 1) {
            ((z54) view).setHeight(0);
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                E((yc4) view, i, false);
                return;
            }
            return;
        }
        odb odbVar = (odb) view;
        Object obj = sparseArray.get(i);
        if (obj instanceof TLRPC.TL_messages_stickerSet) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
            if (!TextUtils.isEmpty(this.V) && this.K.containsKey(tL_messages_stickerSet)) {
                TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                if (stickerSet != null) {
                    odbVar.a(0, stickerSet.title);
                }
                odbVar.c(this.V.length(), tL_messages_stickerSet.set.short_name);
                return;
            }
            Integer num = (Integer) this.L.get(tL_messages_stickerSet);
            TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet.set;
            if (stickerSet2 != null && num != null) {
                odbVar.b(stickerSet2.title, 0, null, num.intValue(), !TextUtils.isEmpty(this.V) ? this.V.length() : 0);
            }
            odbVar.c(0, null);
        }
    }

    @Override // gh9
    public final void w(ci9 ci9Var, int i, List list) {
        if (list.contains(0) && ci9Var.f == 3) {
            E((yc4) ci9Var.a, i, true);
        } else {
            t(ci9Var, i);
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        byte b = 2;
        ule uleVar = this.X;
        Context context = this.d;
        if (i == 0) {
            l54 l54Var = new l54(context, false, uleVar, b);
            l54Var.getImageView().k0(3);
            view = l54Var;
        } else if (i == 1) {
            view = new z54(context);
        } else if (i == 2) {
            view = new odb(this.d, false, true, this.X, false);
        } else if (i == 3) {
            yc4 yc4Var = new yc4(17, this.X, this.d, true, true);
            yc4Var.setAddOnClickListener(new yka(this, (byte) 19));
            view = yc4Var;
        } else if (i != 4) {
            view = null;
            if (i == 5) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(17);
                ImageView imageView = new ImageView(context);
                this.P = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                this.P.setImageResource(R.drawable.stickers_empty);
                ImageView imageView2 = this.P;
                int i2 = yle.xf;
                ane.s(imageView2, i2, uleVar, PorterDuff.Mode.MULTIPLY);
                linearLayout.addView(this.P, euh.o(-2, -2));
                linearLayout.addView(new Space(context), euh.o(-1, 15));
                TextView textView = new TextView(context);
                this.Q = textView;
                textView.setText(fj6.M0(2131747685, null));
                this.Q.setTextSize(1, 16.0f);
                ane.X(this.Q, i2, uleVar);
                linearLayout.addView(this.Q, euh.o(-2, -2));
                linearLayout.setMinimumHeight(nm.M(112.0f));
                linearLayout.setLayoutParams(euh.c(-1.0f, -1));
                view = linearLayout;
            }
        } else {
            view = new View(context);
        }
        return new mg9(view);
    }
}
