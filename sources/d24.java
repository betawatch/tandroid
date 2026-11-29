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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class d24 extends t99 {
    public int E;
    public int F;
    public final /* synthetic */ t34 G;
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

    public d24(t34 t34Var) {
        this.G = t34Var;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        return i == 0 || i == 4 || i == 3 || i == 6;
    }

    public final void E(int i, View view) {
        t34 t34Var = this.G;
        ArrayList arrayList = t34Var.r1;
        int i2 = this.x.get(i);
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        h24 h24Var = (h24) arrayList.get(i2);
        if (h24Var.h) {
            return;
        }
        byte b = 0;
        boolean z = i2 + 1 == arrayList.size();
        int intValue = ((Integer) this.y.get(i2)).intValue();
        t34Var.p1.add(Long.valueOf(h24Var.b.id));
        boolean z2 = aec.h(t34Var.d1).p() || t34Var.V0;
        int i3 = t34Var.R.J * 3;
        int size = ((h24Var.f && !h24Var.g && (h24Var.e || z2)) || h24Var.h) ? h24Var.c.size() : Math.min(i3, h24Var.c.size());
        Integer num = null;
        Integer valueOf = h24Var.c.size() > i3 ? Integer.valueOf(intValue + 1 + size) : null;
        h24Var.h = true;
        int size2 = h24Var.c.size() - size;
        if (size2 > 0) {
            valueOf = Integer.valueOf(intValue + 1 + size);
            num = Integer.valueOf(size2);
        }
        G(false);
        H();
        if (valueOf == null || num == null) {
            return;
        }
        t34Var.s2 = view;
        t34Var.t2 = valueOf.intValue();
        t34Var.u2 = num.intValue() + valueOf.intValue();
        t34Var.v2 = SystemClock.elapsedRealtime();
        p(valueOf.intValue(), num.intValue());
        g(valueOf.intValue());
        if (z) {
            t34Var.post(new c24(this, num.intValue() > i3 / 2 ? 1.5f : 4.0f, valueOf.intValue(), b));
        }
    }

    public final void F(boolean z) {
        t34 t34Var = this.G;
        ArrayList arrayList = t34Var.o1;
        if (t34Var.T2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.n);
        iu6 d0 = iu6.d0(t34Var.d1);
        ArrayList arrayList3 = d0.t0[1];
        arrayList.clear();
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList3.get(i);
            if (!d0.D0(stickerSetCovered.set.id, true) || t34Var.q1.contains(Long.valueOf(stickerSetCovered.set.id))) {
                arrayList.add(stickerSetCovered);
            }
        }
        G(z);
        H();
        r34 r34Var = t34Var.U;
        if (r34Var != null) {
            r34Var.f();
        }
        l08.a(new l62(this, arrayList2, (byte) 2), false).c(this);
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet a0;
        t34 t34Var = this.G;
        ArrayList arrayList2 = t34Var.o1;
        ArrayList arrayList3 = t34Var.p1;
        int i = t34Var.d1;
        ArrayList arrayList4 = t34Var.r1;
        arrayList4.clear();
        if (t34Var.d2) {
            iu6 d0 = iu6.d0(i);
            if (z || (arrayList = this.h) == null) {
                arrayList = new ArrayList(d0.t0(5));
                this.h = arrayList;
            }
            boolean z3 = aec.h(i).p() || t34Var.V0;
            TLRPC.ChatFull chatFull = t34Var.K1;
            if (chatFull != null && (stickerSet = chatFull.emojiset) != null && (a0 = d0.a0(stickerSet)) != null) {
                h24 h24Var = new h24();
                h24Var.b = t34Var.K1.emojiset;
                h24Var.c = new ArrayList(a0.documents);
                h24Var.e = true;
                h24Var.f = true;
                h24Var.g = false;
                h24Var.h = true;
                h24Var.i = true;
                arrayList4.add(h24Var);
                TLRPC.StickerSet stickerSet2 = h24Var.b;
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
                    if (tL_messages_stickerSet2 != null && !s67.U3(tL_messages_stickerSet2)) {
                        h24 h24Var2 = new h24();
                        h24Var2.b = tL_messages_stickerSet2.set;
                        h24Var2.c = new ArrayList(tL_messages_stickerSet2.documents);
                        h24Var2.e = true;
                        h24Var2.f = d0.D0(tL_messages_stickerSet2.set.id, true);
                        h24Var2.g = false;
                        h24Var2.h = true;
                        arrayList4.add(h24Var2);
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                if (z3) {
                    h24 h24Var3 = new h24();
                    TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet3.set;
                    h24Var3.b = stickerSet3;
                    h24Var3.c = tL_messages_stickerSet3.documents;
                    h24Var3.e = false;
                    h24Var3.f = d0.D0(stickerSet3.id, true);
                    h24Var3.g = false;
                    h24Var3.h = true;
                    arrayList4.add(h24Var3);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (tL_messages_stickerSet3 != null && tL_messages_stickerSet3.documents != null) {
                        for (int i5 = 0; i5 < tL_messages_stickerSet3.documents.size(); i5++) {
                            boolean m3 = s67.m3(tL_messages_stickerSet3.documents.get(i5));
                            ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet3.documents;
                            if (m3) {
                                arrayList5.add(arrayList7.get(i5));
                            } else {
                                arrayList6.add(arrayList7.get(i5));
                            }
                        }
                    }
                    if (arrayList5.size() > 0) {
                        h24 h24Var4 = new h24();
                        h24Var4.b = tL_messages_stickerSet3.set;
                        h24Var4.c = new ArrayList(arrayList5);
                        h24Var4.e = true;
                        h24Var4.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        h24Var4.g = false;
                        h24Var4.h = true;
                        arrayList4.add(h24Var4);
                    }
                    if (arrayList6.size() > 0) {
                        h24 h24Var5 = new h24();
                        h24Var5.b = tL_messages_stickerSet3.set;
                        h24Var5.c = new ArrayList(arrayList6);
                        h24Var5.e = false;
                        h24Var5.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        h24Var5.g = false;
                        h24Var5.h = arrayList3.contains(Long.valueOf(h24Var5.b.id));
                        arrayList4.add(h24Var5);
                    }
                }
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList2.get(i6);
                h24 h24Var6 = new h24();
                h24Var6.f = d0.D0(stickerSetCovered.set.id, true);
                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                h24Var6.b = stickerSet4;
                if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                    h24Var6.c = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                    TLRPC.TL_messages_stickerSet m0 = d0.m0(iu6.b0(stickerSet4), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                    if (m0 != null) {
                        h24Var6.c = m0.documents;
                    } else {
                        h24Var6.d = iu6.b0(stickerSetCovered.set);
                    }
                } else {
                    h24Var6.c = stickerSetCovered.covers;
                }
                ArrayList arrayList8 = h24Var6.c;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= h24Var6.c.size()) {
                            z2 = false;
                            break;
                        } else {
                            if (!s67.m3((TLRPC.Document) h24Var6.c.get(i7))) {
                                z2 = true;
                                break;
                            }
                            i7++;
                        }
                    }
                    h24Var6.e = !z2;
                    h24Var6.h = arrayList3.contains(Long.valueOf(h24Var6.b.id));
                    h24Var6.g = true;
                    arrayList4.add(h24Var6);
                }
            }
            y14 y14Var = t34Var.J;
            if (y14Var != null) {
                y14Var.p(t34Var.getEmojipacks());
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
        throw new UnsupportedOperationException("Method not decompiled: d24.H():void");
    }

    @Override // aa9
    public final int b() {
        return this.E;
    }

    @Override // aa9
    public final long c(int i) {
        return i;
    }

    @Override // aa9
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
            char[] cArr = py3.a;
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

    @Override // aa9
    public final void f() {
        F(false);
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        String str;
        String str2;
        Long l;
        TLRPC.Document document;
        int i2;
        int i3 = i;
        t34 t34Var = this.G;
        String[] strArr = t34Var.b1;
        u14 u14Var = t34Var.R;
        int i4 = t34Var.d1;
        ArrayList arrayList = t34Var.r1;
        int i5 = xa9Var.f;
        View view = xa9Var.a;
        boolean z = true;
        h24 h24Var = null;
        if (i5 != 0) {
            SparseIntArray sparseIntArray = this.r;
            if (i5 == 1) {
                q6b q6bVar = (q6b) view;
                q6bVar.getClass();
                int i6 = sparseIntArray.get(i3);
                if (i3 == this.c) {
                    q6bVar.b(nd6.M0(2131750768, null), R.drawable.msg_close, nd6.M0(2131754895, null), 0, 0);
                    return;
                }
                if (i3 == this.f) {
                    q6bVar.a(0, nd6.M0(2131746056, null));
                    return;
                } else {
                    if (i6 < strArr.length) {
                        q6bVar.a(0, strArr[i6]);
                        return;
                    }
                    try {
                        q6bVar.a(0, ((h24) arrayList.get(i6 - strArr.length)).b.title);
                        return;
                    } catch (Exception unused) {
                        q6bVar.a(0, "");
                        return;
                    }
                }
            }
            byte b = 6;
            byte b2 = 5;
            if (i5 != 5) {
                if (i5 == 6) {
                    j24 j24Var = (j24) view;
                    int i7 = this.x.get(i3);
                    int i8 = u14Var.J * 3;
                    if (i7 >= 0 && i7 < arrayList.size()) {
                        h24Var = (h24) arrayList.get(i7);
                    }
                    if (h24Var != null) {
                        j24Var.a.setText("+" + ((h24Var.c.size() - i8) + 1));
                        return;
                    }
                    return;
                }
                return;
            }
            l24 l24Var = (l24) view;
            int length = sparseIntArray.get(i3) - strArr.length;
            h24 h24Var2 = (h24) arrayList.get(length);
            int i9 = length - 1;
            h24 h24Var3 = i9 >= 0 ? (h24) arrayList.get(i9) : null;
            if (h24Var2 == null || !h24Var2.g || (h24Var3 != null && !h24Var3.e && h24Var3.f && !aec.h(i4).p())) {
                z = false;
            }
            if (h24Var2 != null && h24Var2.d != null) {
                iu6.d0(i4).n0(h24Var2.d, false);
                h24Var2.d = null;
            }
            an8 an8Var = l24Var.r;
            if (h24Var2 != null) {
                l24Var.x = h24Var2;
                l24Var.y = z;
                l24Var.d.l(h24Var2.b.title, false);
                l24Var.e.setVisibility(h24Var2.i ? 0 : 8);
                if (!h24Var2.f || h24Var2.b.official) {
                    an8Var.b(nd6.M0(2131743499, null), new k24(l24Var, b), false);
                } else {
                    an8Var.b(nd6.M0(2131745777, null), new k24(l24Var, b2), false);
                }
                l24Var.a(false);
                return;
            }
            return;
        }
        c34 c34Var = (c34) view;
        c34Var.a = i3;
        c34Var.e = null;
        if (t34Var.e0) {
            i3--;
        }
        if (this.f >= 0) {
            i3--;
        }
        if (this.d >= 0) {
            i3 -= 2;
        }
        int size = t34Var.getRecentEmoji().size();
        if (i3 < size) {
            String str3 = t34Var.getRecentEmoji().get(i3);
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
                String[][] strArr2 = py3.f;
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
                    String str4 = (String) uw3.j.get(str);
                    if (str4 != null) {
                        String c = t34.c(str, str4);
                        str2 = str;
                        str = c;
                    }
                }
            }
            str2 = str;
            if (str2 == null) {
                boolean p = aec.h(i4).p();
                int i12 = u14Var.J * 3;
                int i13 = 0;
                while (true) {
                    ArrayList arrayList2 = this.y;
                    if (i13 >= arrayList2.size()) {
                        break;
                    }
                    h24 h24Var4 = (h24) arrayList.get(i13);
                    int intValue = ((Integer) arrayList2.get(i13)).intValue() + 1;
                    int size2 = ((h24Var4.f && !h24Var4.g && (h24Var4.e || p)) || h24Var4.h) ? h24Var4.c.size() : Math.min(i12, h24Var4.c.size());
                    int i14 = c34Var.a;
                    if (i14 < intValue || (i2 = i14 - intValue) >= size2) {
                        i13++;
                    } else {
                        c34Var.e = h24Var4;
                        TLRPC.Document document2 = (TLRPC.Document) h24Var4.c.get(i2);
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
            c34Var.setPadding(hm.L(3.0f), hm.L(3.0f), hm.L(3.0f), hm.L(3.0f));
            c34Var.a(null, z);
            if (c34Var.getSpan() == null || c34Var.getSpan().getDocumentId() != l.longValue()) {
                if (document != null) {
                    c34Var.setSpan(new hn(document, (Paint.FontMetricsInt) null));
                } else {
                    c34Var.setSpan(new hn(l.longValue(), (Paint.FontMetricsInt) null));
                }
            }
        } else {
            c34Var.setPadding(0, 0, 0, 0);
            c34Var.a(uw3.f(str), z);
            c34Var.setSpan(null);
        }
        c34Var.setTag(str2);
        c34Var.setContentDescription(str);
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        t34 t34Var = this.G;
        if (i == 0) {
            view = new c34(t34Var.getContext());
        } else if (i == 1) {
            q6b q6bVar = new q6b(t34Var.getContext(), true, false, t34Var.a2, t34Var.j2);
            q6bVar.setOnIconClickListener(new jg3(this, (byte) 8));
            view = q6bVar;
        } else if (i == 3) {
            view = new i24(t34Var, t34Var.getContext());
        } else if (i == 4) {
            Context context = t34Var.getContext();
            r34 r34Var = new r34(t34Var, true);
            t34Var.U = r34Var;
            fv fvVar = new fv(t34Var, context, r34Var);
            fvVar.setPadding(hm.L(8.0f), hm.L(4.0f), hm.L(8.0f), 0);
            fvVar.setClipToPadding(false);
            fvVar.i(new bs1((byte) 2));
            fvVar.setOnItemClickListener(new u(this, (byte) 25));
            view = fvVar;
        } else if (i == 5) {
            view = new l24(t34Var, t34Var.getContext());
        } else if (i != 6) {
            View view2 = new View(t34Var.getContext());
            view2.setLayoutParams(new ja9(-1, t34Var.c1));
            view = view2;
        } else {
            Context context2 = t34Var.getContext();
            wqb wqbVar = t34Var.a2;
            j24 j24Var = new j24(context2);
            TextView textView = new TextView(context2);
            j24Var.a = textView;
            textView.setTextSize(1, 13.0f);
            asb.X(textView, brb.d6, wqbVar);
            int L = hm.L(11.0f);
            int i2 = brb.Lf;
            ShapeDrawable b0 = brb.b0(L, co2.p(brb.v0(i2, wqbVar), 99));
            wrb g = asb.g(i2, 99);
            textView.setBackground(b0);
            asb.j(textView, b0, g, null, wqbVar);
            textView.setTypeface(hm.o());
            textView.setPadding(hm.L(6.0f), hm.L(1.66f), hm.L(6.0f), hm.L(2.0f));
            j24Var.addView(textView, dve.e(-2, -2, 17));
            view = j24Var;
        }
        return new e99(view);
    }
}
