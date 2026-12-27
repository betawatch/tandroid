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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t74 extends on9 {
    public int H;
    public int I;
    public final /* synthetic */ i94 J;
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

    public t74(i94 i94Var) {
        this.J = i94Var;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        return i == 0 || i == 4 || i == 3 || i == 6;
    }

    public final void E(int i, View view) {
        i94 i94Var = this.J;
        ArrayList arrayList = i94Var.u1;
        int i2 = this.x.get(i);
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        w74 w74Var = (w74) arrayList.get(i2);
        if (w74Var.h) {
            return;
        }
        byte b = 0;
        boolean z = i2 + 1 == arrayList.size();
        int intValue = ((Integer) this.y.get(i2)).intValue();
        i94Var.s1.add(Long.valueOf(w74Var.b.id));
        boolean z2 = aee.h(i94Var.g1).p() || i94Var.Y0;
        int i3 = i94Var.U.J * 3;
        int size = ((w74Var.f && !w74Var.g && (w74Var.e || z2)) || w74Var.h) ? w74Var.c.size() : Math.min(i3, w74Var.c.size());
        Integer num = null;
        Integer valueOf = w74Var.c.size() > i3 ? Integer.valueOf(intValue + 1 + size) : null;
        w74Var.h = true;
        int size2 = w74Var.c.size() - size;
        if (size2 > 0) {
            valueOf = Integer.valueOf(intValue + 1 + size);
            num = Integer.valueOf(size2);
        }
        G(false);
        H();
        if (valueOf == null || num == null) {
            return;
        }
        i94Var.u2 = view;
        i94Var.v2 = valueOf.intValue();
        i94Var.w2 = num.intValue() + valueOf.intValue();
        i94Var.x2 = SystemClock.elapsedRealtime();
        p(valueOf.intValue(), num.intValue());
        g(valueOf.intValue());
        if (z) {
            i94Var.post(new s74(this, num.intValue() > i3 / 2 ? 1.5f : 4.0f, valueOf.intValue(), b));
        }
    }

    public final void F(boolean z) {
        i94 i94Var = this.J;
        ArrayList arrayList = i94Var.r1;
        if (i94Var.V2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.n);
        c57 e0 = c57.e0(i94Var.g1);
        ArrayList arrayList3 = e0.w0[1];
        arrayList.clear();
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList3.get(i);
            if (!e0.E0(stickerSetCovered.set.id, true) || i94Var.t1.contains(Long.valueOf(stickerSetCovered.set.id))) {
                arrayList.add(stickerSetCovered);
            }
        }
        G(z);
        H();
        g94 g94Var = i94Var.a0;
        if (g94Var != null) {
            g94Var.f();
        }
        oae.b(new r82(this, arrayList2, (byte) 2), false).c(this);
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet b0;
        i94 i94Var = this.J;
        ArrayList arrayList2 = i94Var.r1;
        ArrayList arrayList3 = i94Var.s1;
        int i = i94Var.g1;
        ArrayList arrayList4 = i94Var.u1;
        arrayList4.clear();
        if (i94Var.g2) {
            c57 e0 = c57.e0(i);
            if (z || (arrayList = this.h) == null) {
                arrayList = new ArrayList(e0.u0(5));
                this.h = arrayList;
            }
            boolean z3 = aee.h(i).p() || i94Var.Y0;
            TLRPC.ChatFull chatFull = i94Var.N1;
            if (chatFull != null && (stickerSet = chatFull.emojiset) != null && (b0 = e0.b0(stickerSet)) != null) {
                w74 w74Var = new w74();
                w74Var.b = i94Var.N1.emojiset;
                w74Var.c = new ArrayList(b0.documents);
                w74Var.e = true;
                w74Var.f = true;
                w74Var.g = false;
                w74Var.h = true;
                w74Var.i = true;
                arrayList4.add(w74Var);
                TLRPC.StickerSet stickerSet2 = w74Var.b;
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
                    if (tL_messages_stickerSet2 != null && !hh7.g4(tL_messages_stickerSet2)) {
                        w74 w74Var2 = new w74();
                        w74Var2.b = tL_messages_stickerSet2.set;
                        w74Var2.c = new ArrayList(tL_messages_stickerSet2.documents);
                        w74Var2.e = true;
                        w74Var2.f = e0.E0(tL_messages_stickerSet2.set.id, true);
                        w74Var2.g = false;
                        w74Var2.h = true;
                        arrayList4.add(w74Var2);
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                if (z3) {
                    w74 w74Var3 = new w74();
                    TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet3.set;
                    w74Var3.b = stickerSet3;
                    w74Var3.c = tL_messages_stickerSet3.documents;
                    w74Var3.e = false;
                    w74Var3.f = e0.E0(stickerSet3.id, true);
                    w74Var3.g = false;
                    w74Var3.h = true;
                    arrayList4.add(w74Var3);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (tL_messages_stickerSet3 != null && tL_messages_stickerSet3.documents != null) {
                        for (int i5 = 0; i5 < tL_messages_stickerSet3.documents.size(); i5++) {
                            boolean y3 = hh7.y3(tL_messages_stickerSet3.documents.get(i5));
                            ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet3.documents;
                            if (y3) {
                                arrayList5.add(arrayList7.get(i5));
                            } else {
                                arrayList6.add(arrayList7.get(i5));
                            }
                        }
                    }
                    if (arrayList5.size() > 0) {
                        w74 w74Var4 = new w74();
                        w74Var4.b = tL_messages_stickerSet3.set;
                        w74Var4.c = new ArrayList(arrayList5);
                        w74Var4.e = true;
                        w74Var4.f = e0.E0(tL_messages_stickerSet3.set.id, true);
                        w74Var4.g = false;
                        w74Var4.h = true;
                        arrayList4.add(w74Var4);
                    }
                    if (arrayList6.size() > 0) {
                        w74 w74Var5 = new w74();
                        w74Var5.b = tL_messages_stickerSet3.set;
                        w74Var5.c = new ArrayList(arrayList6);
                        w74Var5.e = false;
                        w74Var5.f = e0.E0(tL_messages_stickerSet3.set.id, true);
                        w74Var5.g = false;
                        w74Var5.h = arrayList3.contains(Long.valueOf(w74Var5.b.id));
                        arrayList4.add(w74Var5);
                    }
                }
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList2.get(i6);
                w74 w74Var6 = new w74();
                w74Var6.f = e0.E0(stickerSetCovered.set.id, true);
                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                w74Var6.b = stickerSet4;
                if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                    w74Var6.c = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                    TLRPC.TL_messages_stickerSet n0 = e0.n0(c57.c0(stickerSet4), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                    if (n0 != null) {
                        w74Var6.c = n0.documents;
                    } else {
                        w74Var6.d = c57.c0(stickerSetCovered.set);
                    }
                } else {
                    w74Var6.c = stickerSetCovered.covers;
                }
                ArrayList arrayList8 = w74Var6.c;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= w74Var6.c.size()) {
                            z2 = false;
                            break;
                        } else {
                            if (!hh7.y3((TLRPC.Document) w74Var6.c.get(i7))) {
                                z2 = true;
                                break;
                            }
                            i7++;
                        }
                    }
                    w74Var6.e = !z2;
                    w74Var6.h = arrayList3.contains(Long.valueOf(w74Var6.b.id));
                    w74Var6.g = true;
                    arrayList4.add(w74Var6);
                }
            }
            o74 o74Var = i94Var.M;
            if (o74Var != null) {
                o74Var.p(i94Var.getEmojipacks());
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
        throw new UnsupportedOperationException("Method not decompiled: t74.H():void");
    }

    @Override // un9
    public final int b() {
        return this.H;
    }

    @Override // un9
    public final long c(int i) {
        return i;
    }

    @Override // un9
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
            char[] cArr = h44.a;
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

    @Override // un9
    public final void f() {
        F(false);
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        String str;
        String str2;
        Long l;
        TLRPC.Document document;
        int i2;
        int i3 = i;
        i94 i94Var = this.J;
        String[] strArr = i94Var.e1;
        k74 k74Var = i94Var.U;
        int i4 = i94Var.g1;
        ArrayList arrayList = i94Var.u1;
        int i5 = qo9Var.f;
        View view = qo9Var.a;
        boolean z = true;
        w74 w74Var = null;
        if (i5 != 0) {
            SparseIntArray sparseIntArray = this.r;
            if (i5 == 1) {
                emb embVar = (emb) view;
                embVar.getClass();
                int i6 = sparseIntArray.get(i3);
                if (i3 == this.c) {
                    embVar.b(oo6.M0(2131750758, null), R.drawable.msg_close, oo6.M0(2131754895, null), 0, 0);
                    return;
                }
                if (i3 == this.f) {
                    embVar.a(0, oo6.M0(2131745925, null));
                    return;
                } else {
                    if (i6 < strArr.length) {
                        embVar.a(0, strArr[i6]);
                        return;
                    }
                    try {
                        embVar.a(0, ((w74) arrayList.get(i6 - strArr.length)).b.title);
                        return;
                    } catch (Exception unused) {
                        embVar.a(0, "");
                        return;
                    }
                }
            }
            byte b = 6;
            byte b2 = 5;
            if (i5 != 5) {
                if (i5 == 6) {
                    y74 y74Var = (y74) view;
                    int i7 = this.x.get(i3);
                    int i8 = k74Var.J * 3;
                    if (i7 >= 0 && i7 < arrayList.size()) {
                        w74Var = (w74) arrayList.get(i7);
                    }
                    if (w74Var != null) {
                        y74Var.a.setText("+" + ((w74Var.c.size() - i8) + 1));
                        return;
                    }
                    return;
                }
                return;
            }
            a84 a84Var = (a84) view;
            int length = sparseIntArray.get(i3) - strArr.length;
            w74 w74Var2 = (w74) arrayList.get(length);
            int i9 = length - 1;
            w74 w74Var3 = i9 >= 0 ? (w74) arrayList.get(i9) : null;
            if (w74Var2 == null || !w74Var2.g || (w74Var3 != null && !w74Var3.e && w74Var3.f && !aee.h(i4).p())) {
                z = false;
            }
            if (w74Var2 != null && w74Var2.d != null) {
                c57.e0(i4).o0(w74Var2.d, false);
                w74Var2.d = null;
            }
            n09 n09Var = a84Var.r;
            if (w74Var2 != null) {
                a84Var.x = w74Var2;
                a84Var.y = z;
                a84Var.d.l(w74Var2.b.title, false);
                a84Var.e.setVisibility(w74Var2.i ? 0 : 8);
                if (!w74Var2.f || w74Var2.b.official) {
                    n09Var.b(oo6.M0(2131743325, null), new z74(a84Var, b), false);
                } else {
                    n09Var.b(oo6.M0(2131745643, null), new z74(a84Var, b2), false);
                }
                a84Var.a(false);
                return;
            }
            return;
        }
        r84 r84Var = (r84) view;
        r84Var.a = i3;
        r84Var.e = null;
        if (i94Var.h0) {
            i3--;
        }
        if (this.f >= 0) {
            i3--;
        }
        if (this.d >= 0) {
            i3 -= 2;
        }
        int size = i94Var.getRecentEmoji().size();
        if (i3 < size) {
            String str3 = i94Var.getRecentEmoji().get(i3);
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
                String[][] strArr2 = h44.e;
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
                    String str4 = (String) o24.j.get(str);
                    if (str4 != null) {
                        String a = i94.a(str, str4);
                        str2 = str;
                        str = a;
                    }
                }
            }
            str2 = str;
            if (str2 == null) {
                boolean p = aee.h(i4).p();
                int i12 = k74Var.J * 3;
                int i13 = 0;
                while (true) {
                    ArrayList arrayList2 = this.y;
                    if (i13 >= arrayList2.size()) {
                        break;
                    }
                    w74 w74Var4 = (w74) arrayList.get(i13);
                    int intValue = ((Integer) arrayList2.get(i13)).intValue() + 1;
                    int size2 = ((w74Var4.f && !w74Var4.g && (w74Var4.e || p)) || w74Var4.h) ? w74Var4.c.size() : Math.min(i12, w74Var4.c.size());
                    int i14 = r84Var.a;
                    if (i14 < intValue || (i2 = i14 - intValue) >= size2) {
                        i13++;
                    } else {
                        r84Var.e = w74Var4;
                        TLRPC.Document document2 = (TLRPC.Document) w74Var4.c.get(i2);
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
            r84Var.setPadding(an.M(3.0f), an.M(3.0f), an.M(3.0f), an.M(3.0f));
            r84Var.a(null, z);
            if (r84Var.getSpan() == null || r84Var.getSpan().getDocumentId() != l.longValue()) {
                if (document != null) {
                    r84Var.b(new ao(document, (Paint.FontMetricsInt) null), i94Var.c);
                } else {
                    r84Var.b(new ao(l.longValue(), (Paint.FontMetricsInt) null), i94Var.c);
                }
            }
        } else {
            r84Var.setPadding(0, 0, 0, 0);
            r84Var.a(o24.f(str), z);
            r84Var.b(null, i94Var.c);
        }
        r84Var.setTag(str2);
        r84Var.setContentDescription(str);
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        i94 i94Var = this.J;
        if (i != 0) {
            byte b = 1;
            if (i == 1) {
                emb embVar = new emb(i94Var.getContext(), true, false, i94Var.d2, i94Var.l2);
                embVar.setOnIconClickListener(new ok3(this, (byte) 9));
                view = embVar;
            } else if (i == 3) {
                view = new x74(i94Var, i94Var.getContext());
            } else if (i == 4) {
                Context context = i94Var.getContext();
                g94 g94Var = new g94(i94Var, true);
                i94Var.a0 = g94Var;
                cw cwVar = new cw(i94Var, context, g94Var);
                cwVar.setPadding(an.M(8.0f), an.M(4.0f), an.M(8.0f), 0);
                cwVar.setClipToPadding(false);
                cwVar.i(new qm3(b));
                cwVar.setOnItemClickListener(new t(this, (byte) 25));
                view = cwVar;
            } else if (i == 5) {
                view = new a84(i94Var, i94Var.getContext());
            } else if (i != 6) {
                View view2 = new View(i94Var.getContext());
                view2.setLayoutParams(new co9(-1, i94Var.f1));
                view = view2;
            } else {
                Context context2 = i94Var.getContext();
                bqd bqdVar = i94Var.d2;
                y74 y74Var = new y74(context2);
                TextView textView = new TextView(context2);
                y74Var.a = textView;
                textView.setTextSize(1, 13.0f);
                hrd.X(textView, fqd.X5, bqdVar);
                int M = an.M(11.0f);
                int i2 = fqd.Ff;
                ShapeDrawable Z = fqd.Z(M, fr2.p(fqd.u0(i2, bqdVar), 99));
                drd g = hrd.g(i2, 99);
                textView.setBackground(Z);
                hrd.j(textView, Z, g, null, bqdVar);
                textView.setTypeface(an.o());
                textView.setPadding(an.M(6.0f), an.M(1.66f), an.M(6.0f), an.M(2.0f));
                y74Var.addView(textView, hyg.e(-2, -2, 17));
                view = y74Var;
            }
        } else {
            view = new r84(i94Var.getContext());
        }
        return new zm9(view);
    }
}
