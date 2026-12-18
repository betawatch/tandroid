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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class t64 extends an9 {
    public int H;
    public int I;
    public final /* synthetic */ i84 J;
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

    public t64(i84 i84Var) {
        this.J = i84Var;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        return i == 0 || i == 4 || i == 3 || i == 6;
    }

    public final void E(int i, View view) {
        i84 i84Var = this.J;
        ArrayList arrayList = i84Var.u1;
        int i2 = this.x.get(i);
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        w64 w64Var = (w64) arrayList.get(i2);
        if (w64Var.h) {
            return;
        }
        byte b = 0;
        boolean z = i2 + 1 == arrayList.size();
        int intValue = ((Integer) this.y.get(i2)).intValue();
        i84Var.s1.add(Long.valueOf(w64Var.b.id));
        boolean z2 = ztc.h(i84Var.g1).p() || i84Var.Y0;
        int i3 = i84Var.U.J * 3;
        int size = ((w64Var.f && !w64Var.g && (w64Var.e || z2)) || w64Var.h) ? w64Var.c.size() : Math.min(i3, w64Var.c.size());
        Integer num = null;
        Integer valueOf = w64Var.c.size() > i3 ? Integer.valueOf(intValue + 1 + size) : null;
        w64Var.h = true;
        int size2 = w64Var.c.size() - size;
        if (size2 > 0) {
            valueOf = Integer.valueOf(intValue + 1 + size);
            num = Integer.valueOf(size2);
        }
        G(false);
        H();
        if (valueOf == null || num == null) {
            return;
        }
        i84Var.u2 = view;
        i84Var.v2 = valueOf.intValue();
        i84Var.w2 = num.intValue() + valueOf.intValue();
        i84Var.x2 = SystemClock.elapsedRealtime();
        p(valueOf.intValue(), num.intValue());
        g(valueOf.intValue());
        if (z) {
            i84Var.post(new s64(this, num.intValue() > i3 / 2 ? 1.5f : 4.0f, valueOf.intValue(), b));
        }
    }

    public final void F(boolean z) {
        i84 i84Var = this.J;
        ArrayList arrayList = i84Var.r1;
        if (i84Var.V2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.n);
        l47 d0 = l47.d0(i84Var.g1);
        ArrayList arrayList3 = d0.w0[1];
        arrayList.clear();
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList3.get(i);
            if (!d0.D0(stickerSetCovered.set.id, true) || i84Var.t1.contains(Long.valueOf(stickerSetCovered.set.id))) {
                arrayList.add(stickerSetCovered);
            }
        }
        G(z);
        H();
        g84 g84Var = i84Var.a0;
        if (g84Var != null) {
            g84Var.f();
        }
        h18.a(new c82(this, arrayList2, (byte) 2), false).c(this);
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet a0;
        i84 i84Var = this.J;
        ArrayList arrayList2 = i84Var.r1;
        ArrayList arrayList3 = i84Var.s1;
        int i = i84Var.g1;
        ArrayList arrayList4 = i84Var.u1;
        arrayList4.clear();
        if (i84Var.g2) {
            l47 d0 = l47.d0(i);
            if (z || (arrayList = this.h) == null) {
                arrayList = new ArrayList(d0.t0(5));
                this.h = arrayList;
            }
            boolean z3 = ztc.h(i).p() || i84Var.Y0;
            TLRPC.ChatFull chatFull = i84Var.N1;
            if (chatFull != null && (stickerSet = chatFull.emojiset) != null && (a0 = d0.a0(stickerSet)) != null) {
                w64 w64Var = new w64();
                w64Var.b = i84Var.N1.emojiset;
                w64Var.c = new ArrayList(a0.documents);
                w64Var.e = true;
                w64Var.f = true;
                w64Var.g = false;
                w64Var.h = true;
                w64Var.i = true;
                arrayList4.add(w64Var);
                TLRPC.StickerSet stickerSet2 = w64Var.b;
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
                    if (tL_messages_stickerSet2 != null && !ug7.Z3(tL_messages_stickerSet2)) {
                        w64 w64Var2 = new w64();
                        w64Var2.b = tL_messages_stickerSet2.set;
                        w64Var2.c = new ArrayList(tL_messages_stickerSet2.documents);
                        w64Var2.e = true;
                        w64Var2.f = d0.D0(tL_messages_stickerSet2.set.id, true);
                        w64Var2.g = false;
                        w64Var2.h = true;
                        arrayList4.add(w64Var2);
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                if (z3) {
                    w64 w64Var3 = new w64();
                    TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet3.set;
                    w64Var3.b = stickerSet3;
                    w64Var3.c = tL_messages_stickerSet3.documents;
                    w64Var3.e = false;
                    w64Var3.f = d0.D0(stickerSet3.id, true);
                    w64Var3.g = false;
                    w64Var3.h = true;
                    arrayList4.add(w64Var3);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (tL_messages_stickerSet3 != null && tL_messages_stickerSet3.documents != null) {
                        for (int i5 = 0; i5 < tL_messages_stickerSet3.documents.size(); i5++) {
                            boolean r3 = ug7.r3(tL_messages_stickerSet3.documents.get(i5));
                            ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet3.documents;
                            if (r3) {
                                arrayList5.add(arrayList7.get(i5));
                            } else {
                                arrayList6.add(arrayList7.get(i5));
                            }
                        }
                    }
                    if (arrayList5.size() > 0) {
                        w64 w64Var4 = new w64();
                        w64Var4.b = tL_messages_stickerSet3.set;
                        w64Var4.c = new ArrayList(arrayList5);
                        w64Var4.e = true;
                        w64Var4.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        w64Var4.g = false;
                        w64Var4.h = true;
                        arrayList4.add(w64Var4);
                    }
                    if (arrayList6.size() > 0) {
                        w64 w64Var5 = new w64();
                        w64Var5.b = tL_messages_stickerSet3.set;
                        w64Var5.c = new ArrayList(arrayList6);
                        w64Var5.e = false;
                        w64Var5.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        w64Var5.g = false;
                        w64Var5.h = arrayList3.contains(Long.valueOf(w64Var5.b.id));
                        arrayList4.add(w64Var5);
                    }
                }
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList2.get(i6);
                w64 w64Var6 = new w64();
                w64Var6.f = d0.D0(stickerSetCovered.set.id, true);
                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                w64Var6.b = stickerSet4;
                if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                    w64Var6.c = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                    TLRPC.TL_messages_stickerSet m0 = d0.m0(l47.b0(stickerSet4), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                    if (m0 != null) {
                        w64Var6.c = m0.documents;
                    } else {
                        w64Var6.d = l47.b0(stickerSetCovered.set);
                    }
                } else {
                    w64Var6.c = stickerSetCovered.covers;
                }
                ArrayList arrayList8 = w64Var6.c;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= w64Var6.c.size()) {
                            z2 = false;
                            break;
                        } else {
                            if (!ug7.r3((TLRPC.Document) w64Var6.c.get(i7))) {
                                z2 = true;
                                break;
                            }
                            i7++;
                        }
                    }
                    w64Var6.e = !z2;
                    w64Var6.h = arrayList3.contains(Long.valueOf(w64Var6.b.id));
                    w64Var6.g = true;
                    arrayList4.add(w64Var6);
                }
            }
            o64 o64Var = i84Var.M;
            if (o64Var != null) {
                o64Var.p(i84Var.getEmojipacks());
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
        throw new UnsupportedOperationException("Method not decompiled: t64.H():void");
    }

    @Override // gn9
    public final int b() {
        return this.H;
    }

    @Override // gn9
    public final long c(int i) {
        return i;
    }

    @Override // gn9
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
            char[] cArr = f34.a;
            return i2 >= 8 ? 5 : 1;
        }
        if (this.J.h0 && i == 0) {
            return 2;
        }
        if (this.w.indexOfKey(i) >= 0) {
            return 3;
        }
        return this.x.indexOfKey(i) >= 0 ? 6 : 0;
    }

    @Override // gn9
    public final void f() {
        F(false);
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        String str;
        String str2;
        Long l;
        TLRPC.Document document;
        int i2;
        int i3 = i;
        i84 i84Var = this.J;
        String[] strArr = i84Var.e1;
        k64 k64Var = i84Var.U;
        int i4 = i84Var.g1;
        ArrayList arrayList = i84Var.u1;
        int i5 = co9Var.f;
        View view = co9Var.a;
        boolean z = true;
        w64 w64Var = null;
        if (i5 != 0) {
            SparseIntArray sparseIntArray = this.r;
            if (i5 == 1) {
                mlb mlbVar = (mlb) view;
                mlbVar.getClass();
                int i6 = sparseIntArray.get(i3);
                if (i3 == this.c) {
                    mlbVar.b(on6.M0(2131750794, null), R.drawable.msg_close, on6.M0(2131754895, null), 0, 0);
                    return;
                }
                if (i3 == this.f) {
                    mlbVar.a(0, on6.M0(2131745967, null));
                    return;
                } else {
                    if (i6 < strArr.length) {
                        mlbVar.a(0, strArr[i6]);
                        return;
                    }
                    try {
                        mlbVar.a(0, ((w64) arrayList.get(i6 - strArr.length)).b.title);
                        return;
                    } catch (Exception unused) {
                        mlbVar.a(0, "");
                        return;
                    }
                }
            }
            byte b = 6;
            byte b2 = 5;
            if (i5 != 5) {
                if (i5 == 6) {
                    y64 y64Var = (y64) view;
                    int i7 = this.x.get(i3);
                    int i8 = k64Var.J * 3;
                    if (i7 >= 0 && i7 < arrayList.size()) {
                        w64Var = (w64) arrayList.get(i7);
                    }
                    if (w64Var != null) {
                        y64Var.a.setText("+" + ((w64Var.c.size() - i8) + 1));
                        return;
                    }
                    return;
                }
                return;
            }
            a74 a74Var = (a74) view;
            int length = sparseIntArray.get(i3) - strArr.length;
            w64 w64Var2 = (w64) arrayList.get(length);
            int i9 = length - 1;
            w64 w64Var3 = i9 >= 0 ? (w64) arrayList.get(i9) : null;
            if (w64Var2 == null || !w64Var2.g || (w64Var3 != null && !w64Var3.e && w64Var3.f && !ztc.h(i4).p())) {
                z = false;
            }
            if (w64Var2 != null && w64Var2.d != null) {
                l47.d0(i4).n0(w64Var2.d, false);
                w64Var2.d = null;
            }
            d09 d09Var = a74Var.r;
            if (w64Var2 != null) {
                a74Var.x = w64Var2;
                a74Var.y = z;
                a74Var.d.l(w64Var2.b.title, false);
                a74Var.e.setVisibility(w64Var2.i ? 0 : 8);
                if (!w64Var2.f || w64Var2.b.official) {
                    d09Var.b(on6.M0(2131743398, null), new z64(a74Var, b), false);
                } else {
                    d09Var.b(on6.M0(2131745685, null), new z64(a74Var, b2), false);
                }
                a74Var.a(false);
                return;
            }
            return;
        }
        r74 r74Var = (r74) view;
        r74Var.a = i3;
        r74Var.e = null;
        if (i84Var.h0) {
            i3--;
        }
        if (this.f >= 0) {
            i3--;
        }
        if (this.d >= 0) {
            i3 -= 2;
        }
        int size = i84Var.getRecentEmoji().size();
        if (i3 < size) {
            String str3 = i84Var.getRecentEmoji().get(i3);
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
                String[][] strArr2 = f34.e;
                if (i10 >= r9) {
                    str = null;
                    break;
                }
                String[] strArr3 = strArr2[i10];
                int length2 = strArr3.length + 1;
                int i11 = (i3 - size) - 1;
                if (i11 < 0 || i3 >= size + length2) {
                    size += length2;
                    i10++;
                    r9 = 8;
                } else {
                    str = strArr3[i11];
                    String str4 = (String) m14.j.get(str);
                    if (str4 != null) {
                        String c = i84.c(str, str4);
                        str2 = str;
                        str = c;
                    }
                }
            }
            str2 = str;
            if (str2 == null) {
                boolean p = ztc.h(i4).p();
                int i12 = k64Var.J * 3;
                int i13 = 0;
                while (true) {
                    ArrayList arrayList2 = this.y;
                    if (i13 >= arrayList2.size()) {
                        break;
                    }
                    w64 w64Var4 = (w64) arrayList.get(i13);
                    int intValue = ((Integer) arrayList2.get(i13)).intValue() + 1;
                    int size2 = ((w64Var4.f && !w64Var4.g && (w64Var4.e || p)) || w64Var4.h) ? w64Var4.c.size() : Math.min(i12, w64Var4.c.size());
                    int i14 = r74Var.a;
                    if (i14 < intValue || (i2 = i14 - intValue) >= size2) {
                        i13++;
                    } else {
                        r74Var.e = w64Var4;
                        TLRPC.Document document2 = (TLRPC.Document) w64Var4.c.get(i2);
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
            r74Var.setPadding(cm.M(3.0f), cm.M(3.0f), cm.M(3.0f), cm.M(3.0f));
            r74Var.a(null, z);
            if (r74Var.getSpan() == null || r74Var.getSpan().getDocumentId() != l.longValue()) {
                if (document != null) {
                    r74Var.b(new cn(document, (Paint.FontMetricsInt) null), i84Var.c);
                } else {
                    r74Var.b(new cn(l.longValue(), (Paint.FontMetricsInt) null), i84Var.c);
                }
            }
        } else {
            r74Var.setPadding(0, 0, 0, 0);
            r74Var.a(m14.f(str), z);
            r74Var.b(null, i84Var.c);
        }
        r74Var.setTag(str2);
        r74Var.setContentDescription(str);
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        i84 i84Var = this.J;
        if (i == 0) {
            view = new r74(i84Var.getContext());
        } else if (i == 1) {
            mlb mlbVar = new mlb(i84Var.getContext(), true, false, i84Var.d2, i84Var.l2);
            mlbVar.setOnIconClickListener(new kk3(this, (byte) 8));
            view = mlbVar;
        } else if (i == 3) {
            view = new x64(i84Var, i84Var.getContext());
        } else if (i == 4) {
            Context context = i84Var.getContext();
            g84 g84Var = new g84(i84Var, true);
            i84Var.a0 = g84Var;
            ev evVar = new ev(i84Var, context, g84Var);
            evVar.setPadding(cm.M(8.0f), cm.M(4.0f), cm.M(8.0f), 0);
            evVar.setClipToPadding(false);
            evVar.i(new bt1((byte) 2));
            evVar.setOnItemClickListener(new t(this, (byte) 24));
            view = evVar;
        } else if (i == 5) {
            view = new a74(i84Var, i84Var.getContext());
        } else if (i != 6) {
            View view2 = new View(i84Var.getContext());
            view2.setLayoutParams(new on9(-1, i84Var.f1));
            view = view2;
        } else {
            Context context2 = i84Var.getContext();
            f6c f6cVar = i84Var.d2;
            y64 y64Var = new y64(context2);
            TextView textView = new TextView(context2);
            y64Var.a = textView;
            textView.setTextSize(1, 13.0f);
            m7c.X(textView, j6c.X5, f6cVar);
            int M = cm.M(11.0f);
            int i2 = j6c.Ff;
            ShapeDrawable Y = j6c.Y(M, lq2.o(j6c.u0(i2, f6cVar), 99));
            i7c g = m7c.g(i2, 99);
            textView.setBackground(Y);
            m7c.j(textView, Y, g, null, f6cVar);
            textView.setTypeface(cm.o());
            textView.setPadding(cm.M(6.0f), cm.M(1.66f), cm.M(6.0f), cm.M(2.0f));
            y64Var.addView(textView, zdf.e(-2, -2, 17));
            view = y64Var;
        }
        return new lm9(view);
    }
}
