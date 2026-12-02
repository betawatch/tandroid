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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class g24 extends tb9 {
    public int E;
    public int F;
    public final /* synthetic */ w34 G;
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

    public g24(w34 w34Var) {
        this.G = w34Var;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        return i == 0 || i == 4 || i == 3 || i == 6;
    }

    public final void E(int i, View view) {
        w34 w34Var = this.G;
        ArrayList arrayList = w34Var.r1;
        int i2 = this.x.get(i);
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        k24 k24Var = (k24) arrayList.get(i2);
        if (k24Var.h) {
            return;
        }
        byte b = 0;
        boolean z = i2 + 1 == arrayList.size();
        int intValue = ((Integer) this.y.get(i2)).intValue();
        w34Var.p1.add(Long.valueOf(k24Var.b.id));
        boolean z2 = dgc.h(w34Var.d1).p() || w34Var.V0;
        int i3 = w34Var.R.J * 3;
        int size = ((k24Var.f && !k24Var.g && (k24Var.e || z2)) || k24Var.h) ? k24Var.c.size() : Math.min(i3, k24Var.c.size());
        Integer num = null;
        Integer valueOf = k24Var.c.size() > i3 ? Integer.valueOf(intValue + 1 + size) : null;
        k24Var.h = true;
        int size2 = k24Var.c.size() - size;
        if (size2 > 0) {
            valueOf = Integer.valueOf(intValue + 1 + size);
            num = Integer.valueOf(size2);
        }
        G(false);
        H();
        if (valueOf == null || num == null) {
            return;
        }
        w34Var.s2 = view;
        w34Var.t2 = valueOf.intValue();
        w34Var.u2 = num.intValue() + valueOf.intValue();
        w34Var.v2 = SystemClock.elapsedRealtime();
        p(valueOf.intValue(), num.intValue());
        g(valueOf.intValue());
        if (z) {
            w34Var.post(new f24(this, num.intValue() > i3 / 2 ? 1.5f : 4.0f, valueOf.intValue(), b));
        }
    }

    public final void F(boolean z) {
        w34 w34Var = this.G;
        ArrayList arrayList = w34Var.o1;
        if (w34Var.T2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.n);
        nv6 d0 = nv6.d0(w34Var.d1);
        ArrayList arrayList3 = d0.t0[1];
        arrayList.clear();
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList3.get(i);
            if (!d0.D0(stickerSetCovered.set.id, true) || w34Var.q1.contains(Long.valueOf(stickerSetCovered.set.id))) {
                arrayList.add(stickerSetCovered);
            }
        }
        G(z);
        H();
        u34 u34Var = w34Var.U;
        if (u34Var != null) {
            u34Var.f();
        }
        l28.a(new h62(this, arrayList2, (byte) 2), false).c(this);
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet a0;
        w34 w34Var = this.G;
        ArrayList arrayList2 = w34Var.o1;
        ArrayList arrayList3 = w34Var.p1;
        int i = w34Var.d1;
        ArrayList arrayList4 = w34Var.r1;
        arrayList4.clear();
        if (w34Var.d2) {
            nv6 d0 = nv6.d0(i);
            if (z || (arrayList = this.h) == null) {
                arrayList = new ArrayList(d0.t0(5));
                this.h = arrayList;
            }
            boolean z3 = dgc.h(i).p() || w34Var.V0;
            TLRPC.ChatFull chatFull = w34Var.K1;
            if (chatFull != null && (stickerSet = chatFull.emojiset) != null && (a0 = d0.a0(stickerSet)) != null) {
                k24 k24Var = new k24();
                k24Var.b = w34Var.K1.emojiset;
                k24Var.c = new ArrayList(a0.documents);
                k24Var.e = true;
                k24Var.f = true;
                k24Var.g = false;
                k24Var.h = true;
                k24Var.i = true;
                arrayList4.add(k24Var);
                TLRPC.StickerSet stickerSet2 = k24Var.b;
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
                    if (tL_messages_stickerSet2 != null && !z77.U3(tL_messages_stickerSet2)) {
                        k24 k24Var2 = new k24();
                        k24Var2.b = tL_messages_stickerSet2.set;
                        k24Var2.c = new ArrayList(tL_messages_stickerSet2.documents);
                        k24Var2.e = true;
                        k24Var2.f = d0.D0(tL_messages_stickerSet2.set.id, true);
                        k24Var2.g = false;
                        k24Var2.h = true;
                        arrayList4.add(k24Var2);
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                if (z3) {
                    k24 k24Var3 = new k24();
                    TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet3.set;
                    k24Var3.b = stickerSet3;
                    k24Var3.c = tL_messages_stickerSet3.documents;
                    k24Var3.e = false;
                    k24Var3.f = d0.D0(stickerSet3.id, true);
                    k24Var3.g = false;
                    k24Var3.h = true;
                    arrayList4.add(k24Var3);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (tL_messages_stickerSet3 != null && tL_messages_stickerSet3.documents != null) {
                        for (int i5 = 0; i5 < tL_messages_stickerSet3.documents.size(); i5++) {
                            boolean m3 = z77.m3(tL_messages_stickerSet3.documents.get(i5));
                            ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet3.documents;
                            if (m3) {
                                arrayList5.add(arrayList7.get(i5));
                            } else {
                                arrayList6.add(arrayList7.get(i5));
                            }
                        }
                    }
                    if (arrayList5.size() > 0) {
                        k24 k24Var4 = new k24();
                        k24Var4.b = tL_messages_stickerSet3.set;
                        k24Var4.c = new ArrayList(arrayList5);
                        k24Var4.e = true;
                        k24Var4.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        k24Var4.g = false;
                        k24Var4.h = true;
                        arrayList4.add(k24Var4);
                    }
                    if (arrayList6.size() > 0) {
                        k24 k24Var5 = new k24();
                        k24Var5.b = tL_messages_stickerSet3.set;
                        k24Var5.c = new ArrayList(arrayList6);
                        k24Var5.e = false;
                        k24Var5.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        k24Var5.g = false;
                        k24Var5.h = arrayList3.contains(Long.valueOf(k24Var5.b.id));
                        arrayList4.add(k24Var5);
                    }
                }
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList2.get(i6);
                k24 k24Var6 = new k24();
                k24Var6.f = d0.D0(stickerSetCovered.set.id, true);
                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                k24Var6.b = stickerSet4;
                if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                    k24Var6.c = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                    TLRPC.TL_messages_stickerSet m0 = d0.m0(nv6.b0(stickerSet4), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                    if (m0 != null) {
                        k24Var6.c = m0.documents;
                    } else {
                        k24Var6.d = nv6.b0(stickerSetCovered.set);
                    }
                } else {
                    k24Var6.c = stickerSetCovered.covers;
                }
                ArrayList arrayList8 = k24Var6.c;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= k24Var6.c.size()) {
                            z2 = false;
                            break;
                        } else {
                            if (!z77.m3((TLRPC.Document) k24Var6.c.get(i7))) {
                                z2 = true;
                                break;
                            }
                            i7++;
                        }
                    }
                    k24Var6.e = !z2;
                    k24Var6.h = arrayList3.contains(Long.valueOf(k24Var6.b.id));
                    k24Var6.g = true;
                    arrayList4.add(k24Var6);
                }
            }
            b24 b24Var = w34Var.J;
            if (b24Var != null) {
                b24Var.p(w34Var.getEmojipacks());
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
        throw new UnsupportedOperationException("Method not decompiled: g24.H():void");
    }

    @Override // cc9
    public final int b() {
        return this.E;
    }

    @Override // cc9
    public final long c(int i) {
        return i;
    }

    @Override // cc9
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
            char[] cArr = sy3.a;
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

    @Override // cc9
    public final void f() {
        F(false);
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        String str;
        String str2;
        Long l;
        TLRPC.Document document;
        int i2;
        int i3 = i;
        w34 w34Var = this.G;
        String[] strArr = w34Var.b1;
        x14 x14Var = w34Var.R;
        int i4 = w34Var.d1;
        ArrayList arrayList = w34Var.r1;
        int i5 = zc9Var.f;
        View view = zc9Var.a;
        boolean z = true;
        k24 k24Var = null;
        if (i5 != 0) {
            SparseIntArray sparseIntArray = this.r;
            if (i5 == 1) {
                v8b v8bVar = (v8b) view;
                v8bVar.getClass();
                int i6 = sparseIntArray.get(i3);
                if (i3 == this.c) {
                    v8bVar.b(ue6.M0(2131750792, null), R.drawable.msg_close, ue6.M0(2131754895, null), 0, 0);
                    return;
                }
                if (i3 == this.f) {
                    v8bVar.a(0, ue6.M0(2131746075, null));
                    return;
                } else {
                    if (i6 < strArr.length) {
                        v8bVar.a(0, strArr[i6]);
                        return;
                    }
                    try {
                        v8bVar.a(0, ((k24) arrayList.get(i6 - strArr.length)).b.title);
                        return;
                    } catch (Exception unused) {
                        v8bVar.a(0, "");
                        return;
                    }
                }
            }
            byte b = 6;
            byte b2 = 5;
            if (i5 != 5) {
                if (i5 == 6) {
                    m24 m24Var = (m24) view;
                    int i7 = this.x.get(i3);
                    int i8 = x14Var.J * 3;
                    if (i7 >= 0 && i7 < arrayList.size()) {
                        k24Var = (k24) arrayList.get(i7);
                    }
                    if (k24Var != null) {
                        m24Var.a.setText("+" + ((k24Var.c.size() - i8) + 1));
                        return;
                    }
                    return;
                }
                return;
            }
            o24 o24Var = (o24) view;
            int length = sparseIntArray.get(i3) - strArr.length;
            k24 k24Var2 = (k24) arrayList.get(length);
            int i9 = length - 1;
            k24 k24Var3 = i9 >= 0 ? (k24) arrayList.get(i9) : null;
            if (k24Var2 == null || !k24Var2.g || (k24Var3 != null && !k24Var3.e && k24Var3.f && !dgc.h(i4).p())) {
                z = false;
            }
            if (k24Var2 != null && k24Var2.d != null) {
                nv6.d0(i4).n0(k24Var2.d, false);
                k24Var2.d = null;
            }
            fp8 fp8Var = o24Var.r;
            if (k24Var2 != null) {
                o24Var.x = k24Var2;
                o24Var.y = z;
                o24Var.d.l(k24Var2.b.title, false);
                o24Var.e.setVisibility(k24Var2.i ? 0 : 8);
                if (!k24Var2.f || k24Var2.b.official) {
                    fp8Var.b(ue6.M0(2131743518, null), new n24(o24Var, b), false);
                } else {
                    fp8Var.b(ue6.M0(2131745796, null), new n24(o24Var, b2), false);
                }
                o24Var.a(false);
                return;
            }
            return;
        }
        f34 f34Var = (f34) view;
        f34Var.a = i3;
        f34Var.e = null;
        if (w34Var.e0) {
            i3--;
        }
        if (this.f >= 0) {
            i3--;
        }
        if (this.d >= 0) {
            i3 -= 2;
        }
        int size = w34Var.getRecentEmoji().size();
        if (i3 < size) {
            String str3 = w34Var.getRecentEmoji().get(i3);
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
                String[][] strArr2 = sy3.f;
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
                    String str4 = (String) yw3.j.get(str);
                    if (str4 != null) {
                        String c = w34.c(str, str4);
                        str2 = str;
                        str = c;
                    }
                }
            }
            str2 = str;
            if (str2 == null) {
                boolean p = dgc.h(i4).p();
                int i12 = x14Var.J * 3;
                int i13 = 0;
                while (true) {
                    ArrayList arrayList2 = this.y;
                    if (i13 >= arrayList2.size()) {
                        break;
                    }
                    k24 k24Var4 = (k24) arrayList.get(i13);
                    int intValue = ((Integer) arrayList2.get(i13)).intValue() + 1;
                    int size2 = ((k24Var4.f && !k24Var4.g && (k24Var4.e || p)) || k24Var4.h) ? k24Var4.c.size() : Math.min(i12, k24Var4.c.size());
                    int i14 = f34Var.a;
                    if (i14 < intValue || (i2 = i14 - intValue) >= size2) {
                        i13++;
                    } else {
                        f34Var.e = k24Var4;
                        TLRPC.Document document2 = (TLRPC.Document) k24Var4.c.get(i2);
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
            f34Var.setPadding(gl.M(3.0f), gl.M(3.0f), gl.M(3.0f), gl.M(3.0f));
            f34Var.a(null, z);
            if (f34Var.getSpan() == null || f34Var.getSpan().getDocumentId() != l.longValue()) {
                if (document != null) {
                    f34Var.setSpan(new gm(document, (Paint.FontMetricsInt) null));
                } else {
                    f34Var.setSpan(new gm(l.longValue(), (Paint.FontMetricsInt) null));
                }
            }
        } else {
            f34Var.setPadding(0, 0, 0, 0);
            f34Var.a(yw3.f(str), z);
            f34Var.setSpan(null);
        }
        f34Var.setTag(str2);
        f34Var.setContentDescription(str);
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        w34 w34Var = this.G;
        if (i == 0) {
            view = new f34(w34Var.getContext());
        } else if (i == 1) {
            v8b v8bVar = new v8b(w34Var.getContext(), true, false, w34Var.a2, w34Var.j2);
            v8bVar.setOnIconClickListener(new ri3(this, (byte) 7));
            view = v8bVar;
        } else if (i == 3) {
            view = new l24(w34Var, w34Var.getContext());
        } else if (i == 4) {
            Context context = w34Var.getContext();
            u34 u34Var = new u34(w34Var, true);
            w34Var.U = u34Var;
            eu euVar = new eu(w34Var, context, u34Var);
            euVar.setPadding(gl.M(8.0f), gl.M(4.0f), gl.M(8.0f), 0);
            euVar.setClipToPadding(false);
            euVar.i(new or1((byte) 2));
            euVar.setOnItemClickListener(new u(this, (byte) 24));
            view = euVar;
        } else if (i == 5) {
            view = new o24(w34Var, w34Var.getContext());
        } else if (i != 6) {
            View view2 = new View(w34Var.getContext());
            view2.setLayoutParams(new lc9(-1, w34Var.c1));
            view = view2;
        } else {
            Context context2 = w34Var.getContext();
            atb atbVar = w34Var.a2;
            m24 m24Var = new m24(context2);
            TextView textView = new TextView(context2);
            m24Var.a = textView;
            textView.setTextSize(1, 13.0f);
            cub.X(textView, etb.d6, atbVar);
            int M = gl.M(11.0f);
            int i2 = etb.Lf;
            ShapeDrawable b0 = etb.b0(M, yn2.o(etb.v0(i2, atbVar), 99));
            ytb g = cub.g(i2, 99);
            textView.setBackground(b0);
            cub.j(textView, b0, g, null, atbVar);
            textView.setTypeface(gl.o());
            textView.setPadding(gl.M(6.0f), gl.M(1.66f), gl.M(6.0f), gl.M(2.0f));
            m24Var.addView(textView, vxe.e(-2, -2, 17));
            view = m24Var;
        }
        return new eb9(view);
    }
}
