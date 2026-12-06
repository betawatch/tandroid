// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.os.SystemClock;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class g34 extends be9 {
    public int E;
    public int F;
    public final /* synthetic */ w44 G;
    public ArrayList h;
    public int c = -1;
    public int d = -1;
    public int e = -1;
    public int f = -1;
    public final ArrayList n = new ArrayList();
    public final SparseIntArray r = new SparseIntArray();
    public final SparseIntArray s = new SparseIntArray();
    public final SparseIntArray w = new SparseIntArray();
    public final SparseIntArray x = new SparseIntArray();
    public final ArrayList y = new ArrayList();

    public g34(w44 w44Var) {
        this.G = w44Var;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        return i == 0 || i == 4 || i == 3 || i == 6;
    }

    public final void E(int i, View view) {
        w44 w44Var = this.G;
        ArrayList arrayList = w44Var.r1;
        int i2 = this.x.get(i);
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        k34 k34Var = (k34) arrayList.get(i2);
        if (k34Var.h) {
            return;
        }
        byte b = 0;
        boolean z = i2 + 1 == arrayList.size();
        int intValue = ((Integer) this.y.get(i2)).intValue();
        w44Var.p1.add(Long.valueOf(k34Var.b.id));
        boolean z2 = uic.h(w44Var.d1).p() || w44Var.V0;
        int i3 = w44Var.R.J * 3;
        int size = ((k34Var.f && !k34Var.g && (k34Var.e || z2)) || k34Var.h) ? k34Var.c.size() : Math.min(i3, k34Var.c.size());
        Integer num = null;
        Integer valueOf = k34Var.c.size() > i3 ? Integer.valueOf(intValue + 1 + size) : null;
        k34Var.h = true;
        int size2 = k34Var.c.size() - size;
        if (size2 > 0) {
            valueOf = Integer.valueOf(intValue + 1 + size);
            num = Integer.valueOf(size2);
        }
        G(false);
        H();
        if (valueOf == null || num == null) {
            return;
        }
        w44Var.s2 = view;
        w44Var.t2 = valueOf.intValue();
        w44Var.u2 = num.intValue() + valueOf.intValue();
        w44Var.v2 = SystemClock.elapsedRealtime();
        p(valueOf.intValue(), num.intValue());
        g(valueOf.intValue());
        if (z) {
            w44Var.post(new f34(this, num.intValue() > i3 / 2 ? 1.5f : 4.0f, valueOf.intValue(), b));
        }
    }

    public final void F(boolean z) {
        w44 w44Var = this.G;
        ArrayList arrayList = w44Var.o1;
        if (w44Var.T2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.n);
        yw6 d0 = yw6.d0(w44Var.d1);
        ArrayList arrayList3 = d0.t0[1];
        arrayList.clear();
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList3.get(i);
            if (!d0.D0(stickerSetCovered.set.id, true) || w44Var.q1.contains(Long.valueOf(stickerSetCovered.set.id))) {
                arrayList.add(stickerSetCovered);
            }
        }
        G(z);
        H();
        u44 u44Var = w44Var.U;
        if (u44Var != null) {
            u44Var.f();
        }
        p48.a(new z62(this, arrayList2, (byte) 2), false).c(this);
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet a0;
        w44 w44Var = this.G;
        ArrayList arrayList2 = w44Var.o1;
        ArrayList arrayList3 = w44Var.p1;
        int i = w44Var.d1;
        ArrayList arrayList4 = w44Var.r1;
        arrayList4.clear();
        if (w44Var.d2) {
            yw6 d0 = yw6.d0(i);
            if (z || (arrayList = this.h) == null) {
                arrayList = new ArrayList(d0.t0(5));
                this.h = arrayList;
            }
            boolean z3 = uic.h(i).p() || w44Var.V0;
            TLRPC.ChatFull chatFull = w44Var.K1;
            if (chatFull != null && (stickerSet = chatFull.emojiset) != null && (a0 = d0.a0(stickerSet)) != null) {
                k34 k34Var = new k34();
                k34Var.b = w44Var.K1.emojiset;
                k34Var.c = new ArrayList(a0.documents);
                k34Var.e = true;
                k34Var.f = true;
                k34Var.g = false;
                k34Var.h = true;
                k34Var.i = true;
                arrayList4.add(k34Var);
                TLRPC.StickerSet stickerSet2 = k34Var.b;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i2);
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set.id == stickerSet2.id) {
                        arrayList.remove(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (!z3) {
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
                    if (tL_messages_stickerSet2 != null && !k97.V3(tL_messages_stickerSet2)) {
                        k34 k34Var2 = new k34();
                        k34Var2.b = tL_messages_stickerSet2.set;
                        k34Var2.c = new ArrayList(tL_messages_stickerSet2.documents);
                        k34Var2.e = true;
                        k34Var2.f = d0.D0(tL_messages_stickerSet2.set.id, true);
                        k34Var2.g = false;
                        k34Var2.h = true;
                        arrayList4.add(k34Var2);
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                if (z3) {
                    k34 k34Var3 = new k34();
                    TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet3.set;
                    k34Var3.b = stickerSet3;
                    k34Var3.c = tL_messages_stickerSet3.documents;
                    k34Var3.e = false;
                    k34Var3.f = d0.D0(stickerSet3.id, true);
                    k34Var3.g = false;
                    k34Var3.h = true;
                    arrayList4.add(k34Var3);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (tL_messages_stickerSet3 != null && tL_messages_stickerSet3.documents != null) {
                        for (int i5 = 0; i5 < tL_messages_stickerSet3.documents.size(); i5++) {
                            boolean n3 = k97.n3(tL_messages_stickerSet3.documents.get(i5));
                            ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet3.documents;
                            if (n3) {
                                arrayList5.add(arrayList7.get(i5));
                            } else {
                                arrayList6.add(arrayList7.get(i5));
                            }
                        }
                    }
                    if (arrayList5.size() > 0) {
                        k34 k34Var4 = new k34();
                        k34Var4.b = tL_messages_stickerSet3.set;
                        k34Var4.c = new ArrayList(arrayList5);
                        k34Var4.e = true;
                        k34Var4.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        k34Var4.g = false;
                        k34Var4.h = true;
                        arrayList4.add(k34Var4);
                    }
                    if (arrayList6.size() > 0) {
                        k34 k34Var5 = new k34();
                        k34Var5.b = tL_messages_stickerSet3.set;
                        k34Var5.c = new ArrayList(arrayList6);
                        k34Var5.e = false;
                        k34Var5.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        k34Var5.g = false;
                        k34Var5.h = arrayList3.contains(Long.valueOf(k34Var5.b.id));
                        arrayList4.add(k34Var5);
                    }
                }
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList2.get(i6);
                k34 k34Var6 = new k34();
                k34Var6.f = d0.D0(stickerSetCovered.set.id, true);
                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                k34Var6.b = stickerSet4;
                if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                    k34Var6.c = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                    TLRPC.TL_messages_stickerSet m0 = d0.m0(yw6.b0(stickerSet4), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                    if (m0 != null) {
                        k34Var6.c = m0.documents;
                    } else {
                        k34Var6.d = yw6.b0(stickerSetCovered.set);
                    }
                } else {
                    k34Var6.c = stickerSetCovered.covers;
                }
                ArrayList arrayList8 = k34Var6.c;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= k34Var6.c.size()) {
                            z2 = false;
                            break;
                        } else {
                            if (!k97.n3((TLRPC.Document) k34Var6.c.get(i7))) {
                                z2 = true;
                                break;
                            }
                            i7++;
                        }
                    }
                    k34Var6.e = !z2;
                    k34Var6.h = arrayList3.contains(Long.valueOf(k34Var6.b.id));
                    k34Var6.g = true;
                    arrayList4.add(k34Var6);
                }
            }
            b34 b34Var = w44Var.J;
            if (b34Var != null) {
                b34Var.p(w44Var.getEmojipacks());
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SimplifyVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v28 boolean, still in use, count: 3, list:
          (r11v28 boolean) from 0x00d9: IF  (r11v28 boolean) == true  -> B:29:0x00dd A[HIDDEN] (LINE:218)
          (r11v28 boolean) from 0x00e5: IF  (r11v28 boolean) == true  -> B:41:0x00e9 A[HIDDEN] (LINE:230)
          (r11v28 boolean) from 0x00fe: IF  (r11v28 boolean) == true  -> B:32:0x0100 A[HIDDEN] (LINE:255)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:174)
        	at jadx.core.utils.InsnRemover.unbindAllArgs(InsnRemover.java:106)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:90)
        	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:174)
        	at jadx.core.dex.instructions.args.InsnArg.wrapInstruction(InsnArg.java:141)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyArgs(SimplifyVisitor.java:116)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyInsn(SimplifyVisitor.java:132)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyBlock(SimplifyVisitor.java:86)
        	at jadx.core.dex.visitors.SimplifyVisitor.visit(SimplifyVisitor.java:71)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02e3 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0125 A[LOOP:0: B:43:0x011e->B:45:0x0125, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0146 A[EDGE_INSN: B:46:0x0146->B:47:0x0146 BREAK  A[LOOP:0: B:43:0x011e->B:45:0x0125], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x019d A[EDGE_INSN: B:56:0x019d->B:57:0x019d BREAK  A[LOOP:1: B:48:0x0148->B:55:0x0198], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H() {
        /*
            Method dump skipped, instructions count: 740
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g34.H():void");
    }

    @Override // ie9
    public final int b() {
        return this.E;
    }

    @Override // ie9
    public final long c(int i) {
        return i;
    }

    @Override // ie9
    public final int d(int i) {
        if (i == this.d) {
            return 4;
        }
        if (i == this.c || i == this.f) {
            return 1;
        }
        SparseIntArray sparseIntArray = this.r;
        if (sparseIntArray.indexOfKey(i) >= 0) {
            int i2 = sparseIntArray.get(i);
            char[] cArr = sz3.a;
            return i2 >= 8 ? 5 : 1;
        }
        if (this.G.e0 && i == 0) {
            return 2;
        }
        if (this.w.indexOfKey(i) >= 0) {
            return 3;
        }
        return this.x.indexOfKey(i) >= 0 ? 6 : 0;
    }

    @Override // ie9
    public final void f() {
        F(false);
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        String str;
        String str2;
        Long l;
        TLRPC.Document document;
        int i2;
        int i3 = i;
        w44 w44Var = this.G;
        String[] strArr = w44Var.b1;
        x24 x24Var = w44Var.R;
        int i4 = w44Var.d1;
        ArrayList arrayList = w44Var.r1;
        int i5 = ef9Var.f;
        View view = ef9Var.a;
        boolean z = true;
        k34 k34Var = null;
        if (i5 != 0) {
            SparseIntArray sparseIntArray = this.r;
            if (i5 == 1) {
                kbb kbbVar = (kbb) view;
                kbbVar.getClass();
                int i6 = sparseIntArray.get(i3);
                if (i3 == this.c) {
                    kbbVar.b(fg6.M0(2131750793, null), R.drawable.msg_close, fg6.M0(2131754895, null), 0, 0);
                    return;
                }
                if (i3 == this.f) {
                    kbbVar.a(0, fg6.M0(2131746036, null));
                    return;
                } else {
                    if (i6 < strArr.length) {
                        kbbVar.a(0, strArr[i6]);
                        return;
                    }
                    try {
                        kbbVar.a(0, ((k34) arrayList.get(i6 - strArr.length)).b.title);
                        return;
                    } catch (Exception unused) {
                        kbbVar.a(0, "");
                        return;
                    }
                }
            }
            byte b = 6;
            byte b2 = 5;
            if (i5 != 5) {
                if (i5 == 6) {
                    m34 m34Var = (m34) view;
                    int i7 = this.x.get(i3);
                    int i8 = x24Var.J * 3;
                    if (i7 >= 0 && i7 < arrayList.size()) {
                        k34Var = (k34) arrayList.get(i7);
                    }
                    if (k34Var != null) {
                        m34Var.a.setText("+" + ((k34Var.c.size() - i8) + 1));
                        return;
                    }
                    return;
                }
                return;
            }
            o34 o34Var = (o34) view;
            int length = sparseIntArray.get(i3) - strArr.length;
            k34 k34Var2 = (k34) arrayList.get(length);
            int i9 = length - 1;
            k34 k34Var3 = i9 >= 0 ? (k34) arrayList.get(i9) : null;
            if (k34Var2 == null || !k34Var2.g || (k34Var3 != null && !k34Var3.e && k34Var3.f && !uic.h(i4).p())) {
                z = false;
            }
            if (k34Var2 != null && k34Var2.d != null) {
                yw6.d0(i4).n0(k34Var2.d, false);
                k34Var2.d = null;
            }
            kr8 kr8Var = o34Var.r;
            if (k34Var2 != null) {
                o34Var.x = k34Var2;
                o34Var.y = z;
                o34Var.d.l(k34Var2.b.title, false);
                o34Var.e.setVisibility(k34Var2.i ? 0 : 8);
                if (!k34Var2.f || k34Var2.b.official) {
                    kr8Var.b(fg6.M0(2131743473, null), new n34(o34Var, b), false);
                } else {
                    kr8Var.b(fg6.M0(2131745754, null), new n34(o34Var, b2), false);
                }
                o34Var.a(false);
                return;
            }
            return;
        }
        f44 f44Var = (f44) view;
        f44Var.a = i3;
        f44Var.e = null;
        if (w44Var.e0) {
            i3--;
        }
        if (this.f >= 0) {
            i3--;
        }
        if (this.d >= 0) {
            i3 -= 2;
        }
        int size = w44Var.getRecentEmoji().size();
        if (i3 < size) {
            String str3 = w44Var.getRecentEmoji().get(i3);
            if (str3 != null && str3.startsWith("animated_")) {
                try {
                    l = Long.valueOf(Long.parseLong(str3.substring(9)));
                    str = null;
                } catch (Exception unused2) {
                }
                str2 = str;
                document = null;
            }
            str = str3;
            l = null;
            str2 = str;
            document = null;
        } else {
            int i10 = 0;
            while (true) {
                String[][] strArr2 = sz3.f;
                if (i10 >= 8) {
                    str = null;
                    break;
                }
                String[] strArr3 = strArr2[i10];
                int length2 = strArr3.length + 1;
                int i11 = (i3 - size) - 1;
                if (i11 < 0 || i3 >= size + length2) {
                    size += length2;
                    i10++;
                } else {
                    str = strArr3[i11];
                    String str4 = (String) yx3.j.get(str);
                    if (str4 != null) {
                        String a = w44.a(str, str4);
                        str2 = str;
                        str = a;
                    }
                }
            }
            str2 = str;
            if (str2 == null) {
                boolean p = uic.h(i4).p();
                int i12 = x24Var.J * 3;
                int i13 = 0;
                while (true) {
                    ArrayList arrayList2 = this.y;
                    if (i13 >= arrayList2.size()) {
                        break;
                    }
                    k34 k34Var4 = (k34) arrayList.get(i13);
                    int intValue = ((Integer) arrayList2.get(i13)).intValue() + 1;
                    int size2 = ((k34Var4.f && !k34Var4.g && (k34Var4.e || p)) || k34Var4.h) ? k34Var4.c.size() : Math.min(i12, k34Var4.c.size());
                    int i14 = f44Var.a;
                    if (i14 < intValue || (i2 = i14 - intValue) >= size2) {
                        i13++;
                    } else {
                        f44Var.e = k34Var4;
                        TLRPC.Document document2 = (TLRPC.Document) k34Var4.c.get(i2);
                        document = document2;
                        l = document2 == null ? null : Long.valueOf(document2.id);
                    }
                }
            }
            l = null;
            document = null;
            z = false;
        }
        if (l != null) {
            f44Var.setPadding(ul.M(3.0f), ul.M(3.0f), ul.M(3.0f), ul.M(3.0f));
            f44Var.a(null, z);
            if (f44Var.getSpan() == null || f44Var.getSpan().getDocumentId() != l.longValue()) {
                if (document != null) {
                    f44Var.setSpan(new um(document, (Paint.FontMetricsInt) null));
                } else {
                    f44Var.setSpan(new um(l.longValue(), (Paint.FontMetricsInt) null));
                }
            }
        } else {
            f44Var.setPadding(0, 0, 0, 0);
            f44Var.a(yx3.f(str), z);
            f44Var.setSpan(null);
        }
        f44Var.setTag(str2);
        f44Var.setContentDescription(str);
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        w44 w44Var = this.G;
        if (i == 0) {
            view = new f44(w44Var.getContext());
        } else if (i == 1) {
            kbb kbbVar = new kbb(w44Var.getContext(), true, false, w44Var.a2, w44Var.j2);
            kbbVar.setOnIconClickListener(new qj3(this, (byte) 7));
            view = kbbVar;
        } else if (i == 3) {
            view = new l34(w44Var, w44Var.getContext());
        } else if (i == 4) {
            Context context = w44Var.getContext();
            u44 u44Var = new u44(w44Var, true);
            w44Var.U = u44Var;
            xu xuVar = new xu(w44Var, context, u44Var);
            xuVar.setPadding(ul.M(8.0f), ul.M(4.0f), ul.M(8.0f), 0);
            xuVar.setClipToPadding(false);
            xuVar.i(new hs1((byte) 2));
            xuVar.setOnItemClickListener(new u(this, (byte) 24));
            view = xuVar;
        } else if (i == 5) {
            view = new o34(w44Var, w44Var.getContext());
        } else if (i != 6) {
            View view2 = new View(w44Var.getContext());
            view2.setLayoutParams(new qe9(-1, w44Var.c1));
            view = view2;
        } else {
            Context context2 = w44Var.getContext();
            nvb nvbVar = w44Var.a2;
            m34 m34Var = new m34(context2);
            TextView textView = new TextView(context2);
            m34Var.a = textView;
            textView.setTextSize(1, 13.0f);
            qwb.X(textView, svb.d6, nvbVar);
            int M = ul.M(11.0f);
            int i2 = svb.Lf;
            ShapeDrawable b0 = svb.b0(M, qo2.o(svb.w0(i2, nvbVar), 99));
            mwb g = qwb.g(i2, 99);
            textView.setBackground(b0);
            qwb.j(textView, b0, g, null, nvbVar);
            textView.setTypeface(ul.o());
            textView.setPadding(ul.M(6.0f), ul.M(1.66f), ul.M(6.0f), ul.M(2.0f));
            m34Var.addView(textView, n0f.e(-2, -2, 17));
            view = m34Var;
        }
        return new md9(view);
    }
}
