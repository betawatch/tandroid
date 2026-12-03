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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class c34 extends lc9 {
    public int E;
    public int F;
    public final /* synthetic */ s44 G;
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

    public c34(s44 s44Var) {
        this.G = s44Var;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return i == 0 || i == 4 || i == 3 || i == 6;
    }

    public final void E(int i, View view) {
        s44 s44Var = this.G;
        ArrayList arrayList = s44Var.r1;
        int i2 = this.x.get(i);
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        g34 g34Var = (g34) arrayList.get(i2);
        if (g34Var.h) {
            return;
        }
        byte b = 0;
        boolean z = i2 + 1 == arrayList.size();
        int intValue = ((Integer) this.y.get(i2)).intValue();
        s44Var.p1.add(Long.valueOf(g34Var.b.id));
        boolean z2 = ygc.h(s44Var.d1).p() || s44Var.V0;
        int i3 = s44Var.R.J * 3;
        int size = ((g34Var.f && !g34Var.g && (g34Var.e || z2)) || g34Var.h) ? g34Var.c.size() : Math.min(i3, g34Var.c.size());
        Integer num = null;
        Integer valueOf = g34Var.c.size() > i3 ? Integer.valueOf(intValue + 1 + size) : null;
        g34Var.h = true;
        int size2 = g34Var.c.size() - size;
        if (size2 > 0) {
            valueOf = Integer.valueOf(intValue + 1 + size);
            num = Integer.valueOf(size2);
        }
        G(false);
        H();
        if (valueOf == null || num == null) {
            return;
        }
        s44Var.s2 = view;
        s44Var.t2 = valueOf.intValue();
        s44Var.u2 = num.intValue() + valueOf.intValue();
        s44Var.v2 = SystemClock.elapsedRealtime();
        p(valueOf.intValue(), num.intValue());
        g(valueOf.intValue());
        if (z) {
            s44Var.post(new b34(this, num.intValue() > i3 / 2 ? 1.5f : 4.0f, valueOf.intValue(), b));
        }
    }

    public final void F(boolean z) {
        s44 s44Var = this.G;
        ArrayList arrayList = s44Var.o1;
        if (s44Var.T2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.n);
        iw6 d0 = iw6.d0(s44Var.d1);
        ArrayList arrayList3 = d0.t0[1];
        arrayList.clear();
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList3.get(i);
            if (!d0.D0(stickerSetCovered.set.id, true) || s44Var.q1.contains(Long.valueOf(stickerSetCovered.set.id))) {
                arrayList.add(stickerSetCovered);
            }
        }
        G(z);
        H();
        q44 q44Var = s44Var.U;
        if (q44Var != null) {
            q44Var.f();
        }
        b38.a(new v62(this, arrayList2, (byte) 2), false).c(this);
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet a0;
        s44 s44Var = this.G;
        ArrayList arrayList2 = s44Var.o1;
        ArrayList arrayList3 = s44Var.p1;
        int i = s44Var.d1;
        ArrayList arrayList4 = s44Var.r1;
        arrayList4.clear();
        if (s44Var.d2) {
            iw6 d0 = iw6.d0(i);
            if (z || (arrayList = this.h) == null) {
                arrayList = new ArrayList(d0.t0(5));
                this.h = arrayList;
            }
            boolean z3 = ygc.h(i).p() || s44Var.V0;
            TLRPC.ChatFull chatFull = s44Var.K1;
            if (chatFull != null && (stickerSet = chatFull.emojiset) != null && (a0 = d0.a0(stickerSet)) != null) {
                g34 g34Var = new g34();
                g34Var.b = s44Var.K1.emojiset;
                g34Var.c = new ArrayList(a0.documents);
                g34Var.e = true;
                g34Var.f = true;
                g34Var.g = false;
                g34Var.h = true;
                g34Var.i = true;
                arrayList4.add(g34Var);
                TLRPC.StickerSet stickerSet2 = g34Var.b;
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
                    if (tL_messages_stickerSet2 != null && !u87.V3(tL_messages_stickerSet2)) {
                        g34 g34Var2 = new g34();
                        g34Var2.b = tL_messages_stickerSet2.set;
                        g34Var2.c = new ArrayList(tL_messages_stickerSet2.documents);
                        g34Var2.e = true;
                        g34Var2.f = d0.D0(tL_messages_stickerSet2.set.id, true);
                        g34Var2.g = false;
                        g34Var2.h = true;
                        arrayList4.add(g34Var2);
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                if (z3) {
                    g34 g34Var3 = new g34();
                    TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet3.set;
                    g34Var3.b = stickerSet3;
                    g34Var3.c = tL_messages_stickerSet3.documents;
                    g34Var3.e = false;
                    g34Var3.f = d0.D0(stickerSet3.id, true);
                    g34Var3.g = false;
                    g34Var3.h = true;
                    arrayList4.add(g34Var3);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (tL_messages_stickerSet3 != null && tL_messages_stickerSet3.documents != null) {
                        for (int i5 = 0; i5 < tL_messages_stickerSet3.documents.size(); i5++) {
                            boolean n3 = u87.n3(tL_messages_stickerSet3.documents.get(i5));
                            ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet3.documents;
                            if (n3) {
                                arrayList5.add(arrayList7.get(i5));
                            } else {
                                arrayList6.add(arrayList7.get(i5));
                            }
                        }
                    }
                    if (arrayList5.size() > 0) {
                        g34 g34Var4 = new g34();
                        g34Var4.b = tL_messages_stickerSet3.set;
                        g34Var4.c = new ArrayList(arrayList5);
                        g34Var4.e = true;
                        g34Var4.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        g34Var4.g = false;
                        g34Var4.h = true;
                        arrayList4.add(g34Var4);
                    }
                    if (arrayList6.size() > 0) {
                        g34 g34Var5 = new g34();
                        g34Var5.b = tL_messages_stickerSet3.set;
                        g34Var5.c = new ArrayList(arrayList6);
                        g34Var5.e = false;
                        g34Var5.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        g34Var5.g = false;
                        g34Var5.h = arrayList3.contains(Long.valueOf(g34Var5.b.id));
                        arrayList4.add(g34Var5);
                    }
                }
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList2.get(i6);
                g34 g34Var6 = new g34();
                g34Var6.f = d0.D0(stickerSetCovered.set.id, true);
                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                g34Var6.b = stickerSet4;
                if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                    g34Var6.c = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                    TLRPC.TL_messages_stickerSet m0 = d0.m0(iw6.b0(stickerSet4), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                    if (m0 != null) {
                        g34Var6.c = m0.documents;
                    } else {
                        g34Var6.d = iw6.b0(stickerSetCovered.set);
                    }
                } else {
                    g34Var6.c = stickerSetCovered.covers;
                }
                ArrayList arrayList8 = g34Var6.c;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= g34Var6.c.size()) {
                            z2 = false;
                            break;
                        } else {
                            if (!u87.n3((TLRPC.Document) g34Var6.c.get(i7))) {
                                z2 = true;
                                break;
                            }
                            i7++;
                        }
                    }
                    g34Var6.e = !z2;
                    g34Var6.h = arrayList3.contains(Long.valueOf(g34Var6.b.id));
                    g34Var6.g = true;
                    arrayList4.add(g34Var6);
                }
            }
            x24 x24Var = s44Var.J;
            if (x24Var != null) {
                x24Var.p(s44Var.getEmojipacks());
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
        throw new UnsupportedOperationException("Method not decompiled: c34.H():void");
    }

    @Override // sc9
    public final int b() {
        return this.E;
    }

    @Override // sc9
    public final long c(int i) {
        return i;
    }

    @Override // sc9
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
            char[] cArr = nz3.a;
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

    @Override // sc9
    public final void f() {
        F(false);
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        String str;
        String str2;
        Long l;
        TLRPC.Document document;
        int i2;
        int i3 = i;
        s44 s44Var = this.G;
        String[] strArr = s44Var.b1;
        t24 t24Var = s44Var.R;
        int i4 = s44Var.d1;
        ArrayList arrayList = s44Var.r1;
        int i5 = pd9Var.f;
        View view = pd9Var.a;
        boolean z = true;
        g34 g34Var = null;
        if (i5 != 0) {
            SparseIntArray sparseIntArray = this.r;
            if (i5 == 1) {
                o9b o9bVar = (o9b) view;
                o9bVar.getClass();
                int i6 = sparseIntArray.get(i3);
                if (i3 == this.c) {
                    o9bVar.b(qf6.M0(2131750792, null), R.drawable.msg_close, qf6.M0(2131754895, null), 0, 0);
                    return;
                }
                if (i3 == this.f) {
                    o9bVar.a(0, qf6.M0(2131746075, null));
                    return;
                } else {
                    if (i6 < strArr.length) {
                        o9bVar.a(0, strArr[i6]);
                        return;
                    }
                    try {
                        o9bVar.a(0, ((g34) arrayList.get(i6 - strArr.length)).b.title);
                        return;
                    } catch (Exception unused) {
                        o9bVar.a(0, "");
                        return;
                    }
                }
            }
            byte b = 6;
            byte b2 = 5;
            if (i5 != 5) {
                if (i5 == 6) {
                    i34 i34Var = (i34) view;
                    int i7 = this.x.get(i3);
                    int i8 = t24Var.J * 3;
                    if (i7 >= 0 && i7 < arrayList.size()) {
                        g34Var = (g34) arrayList.get(i7);
                    }
                    if (g34Var != null) {
                        i34Var.a.setText("+" + ((g34Var.c.size() - i8) + 1));
                        return;
                    }
                    return;
                }
                return;
            }
            k34 k34Var = (k34) view;
            int length = sparseIntArray.get(i3) - strArr.length;
            g34 g34Var2 = (g34) arrayList.get(length);
            int i9 = length - 1;
            g34 g34Var3 = i9 >= 0 ? (g34) arrayList.get(i9) : null;
            if (g34Var2 == null || !g34Var2.g || (g34Var3 != null && !g34Var3.e && g34Var3.f && !ygc.h(i4).p())) {
                z = false;
            }
            if (g34Var2 != null && g34Var2.d != null) {
                iw6.d0(i4).n0(g34Var2.d, false);
                g34Var2.d = null;
            }
            up8 up8Var = k34Var.r;
            if (g34Var2 != null) {
                k34Var.x = g34Var2;
                k34Var.y = z;
                k34Var.d.l(g34Var2.b.title, false);
                k34Var.e.setVisibility(g34Var2.i ? 0 : 8);
                if (!g34Var2.f || g34Var2.b.official) {
                    up8Var.b(qf6.M0(2131743515, null), new j34(k34Var, b), false);
                } else {
                    up8Var.b(qf6.M0(2131745794, null), new j34(k34Var, b2), false);
                }
                k34Var.a(false);
                return;
            }
            return;
        }
        b44 b44Var = (b44) view;
        b44Var.a = i3;
        b44Var.e = null;
        if (s44Var.e0) {
            i3--;
        }
        if (this.f >= 0) {
            i3--;
        }
        if (this.d >= 0) {
            i3 -= 2;
        }
        int size = s44Var.getRecentEmoji().size();
        if (i3 < size) {
            String str3 = s44Var.getRecentEmoji().get(i3);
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
                String[][] strArr2 = nz3.f;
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
                    String str4 = (String) tx3.j.get(str);
                    if (str4 != null) {
                        String c = s44.c(str, str4);
                        str2 = str;
                        str = c;
                    }
                }
            }
            str2 = str;
            if (str2 == null) {
                boolean p = ygc.h(i4).p();
                int i12 = t24Var.J * 3;
                int i13 = 0;
                while (true) {
                    ArrayList arrayList2 = this.y;
                    if (i13 >= arrayList2.size()) {
                        break;
                    }
                    g34 g34Var4 = (g34) arrayList.get(i13);
                    int intValue = ((Integer) arrayList2.get(i13)).intValue() + 1;
                    int size2 = ((g34Var4.f && !g34Var4.g && (g34Var4.e || p)) || g34Var4.h) ? g34Var4.c.size() : Math.min(i12, g34Var4.c.size());
                    int i14 = b44Var.a;
                    if (i14 < intValue || (i2 = i14 - intValue) >= size2) {
                        i13++;
                    } else {
                        b44Var.e = g34Var4;
                        TLRPC.Document document2 = (TLRPC.Document) g34Var4.c.get(i2);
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
            b44Var.setPadding(pl.M(3.0f), pl.M(3.0f), pl.M(3.0f), pl.M(3.0f));
            b44Var.a(null, z);
            if (b44Var.getSpan() == null || b44Var.getSpan().getDocumentId() != l.longValue()) {
                if (document != null) {
                    b44Var.setSpan(new pm(document, (Paint.FontMetricsInt) null));
                } else {
                    b44Var.setSpan(new pm(l.longValue(), (Paint.FontMetricsInt) null));
                }
            }
        } else {
            b44Var.setPadding(0, 0, 0, 0);
            b44Var.a(tx3.f(str), z);
            b44Var.setSpan(null);
        }
        b44Var.setTag(str2);
        b44Var.setContentDescription(str);
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        s44 s44Var = this.G;
        if (i == 0) {
            view = new b44(s44Var.getContext());
        } else if (i == 1) {
            o9b o9bVar = new o9b(s44Var.getContext(), true, false, s44Var.a2, s44Var.j2);
            o9bVar.setOnIconClickListener(new lj3(this, (byte) 7));
            view = o9bVar;
        } else if (i == 3) {
            view = new h34(s44Var, s44Var.getContext());
        } else if (i == 4) {
            Context context = s44Var.getContext();
            q44 q44Var = new q44(s44Var, true);
            s44Var.U = q44Var;
            su suVar = new su(s44Var, context, q44Var);
            suVar.setPadding(pl.M(8.0f), pl.M(4.0f), pl.M(8.0f), 0);
            suVar.setClipToPadding(false);
            suVar.i(new cs1((byte) 2));
            suVar.setOnItemClickListener(new u(this, (byte) 24));
            view = suVar;
        } else if (i == 5) {
            view = new k34(s44Var, s44Var.getContext());
        } else if (i != 6) {
            View view2 = new View(s44Var.getContext());
            view2.setLayoutParams(new bd9(-1, s44Var.c1));
            view = view2;
        } else {
            Context context2 = s44Var.getContext();
            stb stbVar = s44Var.a2;
            i34 i34Var = new i34(context2);
            TextView textView = new TextView(context2);
            i34Var.a = textView;
            textView.setTextSize(1, 13.0f);
            uub.X(textView, wtb.d6, stbVar);
            int M = pl.M(11.0f);
            int i2 = wtb.Lf;
            ShapeDrawable b0 = wtb.b0(M, mo2.o(wtb.v0(i2, stbVar), 99));
            qub g = uub.g(i2, 99);
            textView.setBackground(b0);
            uub.j(textView, b0, g, null, stbVar);
            textView.setTypeface(pl.o());
            textView.setPadding(pl.M(6.0f), pl.M(1.66f), pl.M(6.0f), pl.M(2.0f));
            i34Var.addView(textView, sye.e(-2, -2, 17));
            view = i34Var;
        }
        return new wb9(view);
    }
}
