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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class a84 extends to9 {
    public int H;
    public int I;
    public final /* synthetic */ p94 J;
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

    public a84(p94 p94Var) {
        this.J = p94Var;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        return i == 0 || i == 4 || i == 3 || i == 6;
    }

    public final void E(int i, View view) {
        p94 p94Var = this.J;
        ArrayList arrayList = p94Var.u1;
        int i2 = this.x.get(i);
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        d84 d84Var = (d84) arrayList.get(i2);
        if (d84Var.h) {
            return;
        }
        byte b = 0;
        boolean z = i2 + 1 == arrayList.size();
        int intValue = ((Integer) this.y.get(i2)).intValue();
        p94Var.s1.add(Long.valueOf(d84Var.b.id));
        boolean z2 = hwc.h(p94Var.g1).p() || p94Var.Y0;
        int i3 = p94Var.U.J * 3;
        int size = ((d84Var.f && !d84Var.g && (d84Var.e || z2)) || d84Var.h) ? d84Var.c.size() : Math.min(i3, d84Var.c.size());
        Integer num = null;
        Integer valueOf = d84Var.c.size() > i3 ? Integer.valueOf(intValue + 1 + size) : null;
        d84Var.h = true;
        int size2 = d84Var.c.size() - size;
        if (size2 > 0) {
            valueOf = Integer.valueOf(intValue + 1 + size);
            num = Integer.valueOf(size2);
        }
        G(false);
        H();
        if (valueOf == null || num == null) {
            return;
        }
        p94Var.u2 = view;
        p94Var.v2 = valueOf.intValue();
        p94Var.w2 = num.intValue() + valueOf.intValue();
        p94Var.x2 = SystemClock.elapsedRealtime();
        p(valueOf.intValue(), num.intValue());
        g(valueOf.intValue());
        if (z) {
            p94Var.post(new z74(this, num.intValue() > i3 / 2 ? 1.5f : 4.0f, valueOf.intValue(), b));
        }
    }

    public final void F(boolean z) {
        p94 p94Var = this.J;
        ArrayList arrayList = p94Var.r1;
        if (p94Var.V2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.n);
        x57 e0 = x57.e0(p94Var.g1);
        ArrayList arrayList3 = e0.w0[1];
        arrayList.clear();
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList3.get(i);
            if (!e0.E0(stickerSetCovered.set.id, true) || p94Var.t1.contains(Long.valueOf(stickerSetCovered.set.id))) {
                arrayList.add(stickerSetCovered);
            }
        }
        G(z);
        H();
        n94 n94Var = p94Var.a0;
        if (n94Var != null) {
            n94Var.f();
        }
        v28.a(new z82(this, arrayList2, (byte) 2), false).c(this);
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet b0;
        p94 p94Var = this.J;
        ArrayList arrayList2 = p94Var.r1;
        ArrayList arrayList3 = p94Var.s1;
        int i = p94Var.g1;
        ArrayList arrayList4 = p94Var.u1;
        arrayList4.clear();
        if (p94Var.g2) {
            x57 e0 = x57.e0(i);
            if (z || (arrayList = this.h) == null) {
                arrayList = new ArrayList(e0.u0(5));
                this.h = arrayList;
            }
            boolean z3 = hwc.h(i).p() || p94Var.Y0;
            TLRPC.ChatFull chatFull = p94Var.N1;
            if (chatFull != null && (stickerSet = chatFull.emojiset) != null && (b0 = e0.b0(stickerSet)) != null) {
                d84 d84Var = new d84();
                d84Var.b = p94Var.N1.emojiset;
                d84Var.c = new ArrayList(b0.documents);
                d84Var.e = true;
                d84Var.f = true;
                d84Var.g = false;
                d84Var.h = true;
                d84Var.i = true;
                arrayList4.add(d84Var);
                TLRPC.StickerSet stickerSet2 = d84Var.b;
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
                    if (tL_messages_stickerSet2 != null && !fi7.g4(tL_messages_stickerSet2)) {
                        d84 d84Var2 = new d84();
                        d84Var2.b = tL_messages_stickerSet2.set;
                        d84Var2.c = new ArrayList(tL_messages_stickerSet2.documents);
                        d84Var2.e = true;
                        d84Var2.f = e0.E0(tL_messages_stickerSet2.set.id, true);
                        d84Var2.g = false;
                        d84Var2.h = true;
                        arrayList4.add(d84Var2);
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                if (z3) {
                    d84 d84Var3 = new d84();
                    TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet3.set;
                    d84Var3.b = stickerSet3;
                    d84Var3.c = tL_messages_stickerSet3.documents;
                    d84Var3.e = false;
                    d84Var3.f = e0.E0(stickerSet3.id, true);
                    d84Var3.g = false;
                    d84Var3.h = true;
                    arrayList4.add(d84Var3);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (tL_messages_stickerSet3 != null && tL_messages_stickerSet3.documents != null) {
                        for (int i5 = 0; i5 < tL_messages_stickerSet3.documents.size(); i5++) {
                            boolean y3 = fi7.y3(tL_messages_stickerSet3.documents.get(i5));
                            ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet3.documents;
                            if (y3) {
                                arrayList5.add(arrayList7.get(i5));
                            } else {
                                arrayList6.add(arrayList7.get(i5));
                            }
                        }
                    }
                    if (arrayList5.size() > 0) {
                        d84 d84Var4 = new d84();
                        d84Var4.b = tL_messages_stickerSet3.set;
                        d84Var4.c = new ArrayList(arrayList5);
                        d84Var4.e = true;
                        d84Var4.f = e0.E0(tL_messages_stickerSet3.set.id, true);
                        d84Var4.g = false;
                        d84Var4.h = true;
                        arrayList4.add(d84Var4);
                    }
                    if (arrayList6.size() > 0) {
                        d84 d84Var5 = new d84();
                        d84Var5.b = tL_messages_stickerSet3.set;
                        d84Var5.c = new ArrayList(arrayList6);
                        d84Var5.e = false;
                        d84Var5.f = e0.E0(tL_messages_stickerSet3.set.id, true);
                        d84Var5.g = false;
                        d84Var5.h = arrayList3.contains(Long.valueOf(d84Var5.b.id));
                        arrayList4.add(d84Var5);
                    }
                }
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList2.get(i6);
                d84 d84Var6 = new d84();
                d84Var6.f = e0.E0(stickerSetCovered.set.id, true);
                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                d84Var6.b = stickerSet4;
                if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                    d84Var6.c = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                    TLRPC.TL_messages_stickerSet n0 = e0.n0(x57.c0(stickerSet4), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                    if (n0 != null) {
                        d84Var6.c = n0.documents;
                    } else {
                        d84Var6.d = x57.c0(stickerSetCovered.set);
                    }
                } else {
                    d84Var6.c = stickerSetCovered.covers;
                }
                ArrayList arrayList8 = d84Var6.c;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= d84Var6.c.size()) {
                            z2 = false;
                            break;
                        } else {
                            if (!fi7.y3((TLRPC.Document) d84Var6.c.get(i7))) {
                                z2 = true;
                                break;
                            }
                            i7++;
                        }
                    }
                    d84Var6.e = !z2;
                    d84Var6.h = arrayList3.contains(Long.valueOf(d84Var6.b.id));
                    d84Var6.g = true;
                    arrayList4.add(d84Var6);
                }
            }
            v74 v74Var = p94Var.M;
            if (v74Var != null) {
                v74Var.p(p94Var.getEmojipacks());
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
        throw new UnsupportedOperationException("Method not decompiled: a84.H():void");
    }

    @Override // zo9
    public final int b() {
        return this.H;
    }

    @Override // zo9
    public final long c(int i) {
        return i;
    }

    @Override // zo9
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
            char[] cArr = n44.a;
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

    @Override // zo9
    public final void f() {
        F(false);
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        String str;
        String str2;
        Long l;
        TLRPC.Document document;
        int i2;
        int i3 = i;
        p94 p94Var = this.J;
        String[] strArr = p94Var.e1;
        r74 r74Var = p94Var.U;
        int i4 = p94Var.g1;
        ArrayList arrayList = p94Var.u1;
        int i5 = vp9Var.f;
        View view = vp9Var.a;
        boolean z = true;
        d84 d84Var = null;
        if (i5 != 0) {
            SparseIntArray sparseIntArray = this.r;
            if (i5 == 1) {
                knb knbVar = (knb) view;
                knbVar.getClass();
                int i6 = sparseIntArray.get(i3);
                if (i3 == this.c) {
                    knbVar.b(xo6.M0(2131750758, null), R.drawable.msg_close, xo6.M0(2131754895, null), 0, 0);
                    return;
                }
                if (i3 == this.f) {
                    knbVar.a(0, xo6.M0(2131745922, null));
                    return;
                } else {
                    if (i6 < strArr.length) {
                        knbVar.a(0, strArr[i6]);
                        return;
                    }
                    try {
                        knbVar.a(0, ((d84) arrayList.get(i6 - strArr.length)).b.title);
                        return;
                    } catch (Exception unused) {
                        knbVar.a(0, "");
                        return;
                    }
                }
            }
            byte b = 6;
            byte b2 = 5;
            if (i5 != 5) {
                if (i5 == 6) {
                    f84 f84Var = (f84) view;
                    int i7 = this.x.get(i3);
                    int i8 = r74Var.J * 3;
                    if (i7 >= 0 && i7 < arrayList.size()) {
                        d84Var = (d84) arrayList.get(i7);
                    }
                    if (d84Var != null) {
                        f84Var.a.setText("+" + ((d84Var.c.size() - i8) + 1));
                        return;
                    }
                    return;
                }
                return;
            }
            h84 h84Var = (h84) view;
            int length = sparseIntArray.get(i3) - strArr.length;
            d84 d84Var2 = (d84) arrayList.get(length);
            int i9 = length - 1;
            d84 d84Var3 = i9 >= 0 ? (d84) arrayList.get(i9) : null;
            if (d84Var2 == null || !d84Var2.g || (d84Var3 != null && !d84Var3.e && d84Var3.f && !hwc.h(i4).p())) {
                z = false;
            }
            if (d84Var2 != null && d84Var2.d != null) {
                x57.e0(i4).o0(d84Var2.d, false);
                d84Var2.d = null;
            }
            q19 q19Var = h84Var.r;
            if (d84Var2 != null) {
                h84Var.x = d84Var2;
                h84Var.y = z;
                h84Var.d.l(d84Var2.b.title, false);
                h84Var.e.setVisibility(d84Var2.i ? 0 : 8);
                if (!d84Var2.f || d84Var2.b.official) {
                    q19Var.b(xo6.M0(2131743322, null), new g84(h84Var, b), false);
                } else {
                    q19Var.b(xo6.M0(2131745640, null), new g84(h84Var, b2), false);
                }
                h84Var.a(false);
                return;
            }
            return;
        }
        y84 y84Var = (y84) view;
        y84Var.a = i3;
        y84Var.e = null;
        if (p94Var.h0) {
            i3--;
        }
        if (this.f >= 0) {
            i3--;
        }
        if (this.d >= 0) {
            i3 -= 2;
        }
        int size = p94Var.getRecentEmoji().size();
        if (i3 < size) {
            String str3 = p94Var.getRecentEmoji().get(i3);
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
                String[][] strArr2 = n44.e;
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
                    String str4 = (String) u24.j.get(str);
                    if (str4 != null) {
                        String c = p94.c(str, str4);
                        str2 = str;
                        str = c;
                    }
                }
            }
            str2 = str;
            if (str2 == null) {
                boolean p = hwc.h(i4).p();
                int i12 = r74Var.J * 3;
                int i13 = 0;
                while (true) {
                    ArrayList arrayList2 = this.y;
                    if (i13 >= arrayList2.size()) {
                        break;
                    }
                    d84 d84Var4 = (d84) arrayList.get(i13);
                    int intValue = ((Integer) arrayList2.get(i13)).intValue() + 1;
                    int size2 = ((d84Var4.f && !d84Var4.g && (d84Var4.e || p)) || d84Var4.h) ? d84Var4.c.size() : Math.min(i12, d84Var4.c.size());
                    int i14 = y84Var.a;
                    if (i14 < intValue || (i2 = i14 - intValue) >= size2) {
                        i13++;
                    } else {
                        y84Var.e = d84Var4;
                        TLRPC.Document document2 = (TLRPC.Document) d84Var4.c.get(i2);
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
            y84Var.setPadding(cn.M(3.0f), cn.M(3.0f), cn.M(3.0f), cn.M(3.0f));
            y84Var.a(null, z);
            if (y84Var.getSpan() == null || y84Var.getSpan().getDocumentId() != l.longValue()) {
                if (document != null) {
                    y84Var.b(new co(document, (Paint.FontMetricsInt) null), p94Var.c);
                } else {
                    y84Var.b(new co(l.longValue(), (Paint.FontMetricsInt) null), p94Var.c);
                }
            }
        } else {
            y84Var.setPadding(0, 0, 0, 0);
            y84Var.a(u24.f(str), z);
            y84Var.b(null, p94Var.c);
        }
        y84Var.setTag(str2);
        y84Var.setContentDescription(str);
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        p94 p94Var = this.J;
        if (i != 0) {
            byte b = 1;
            if (i == 1) {
                knb knbVar = new knb(p94Var.getContext(), true, false, p94Var.d2, p94Var.l2);
                knbVar.setOnIconClickListener(new xk3(this, (byte) 9));
                view = knbVar;
            } else if (i == 3) {
                view = new e84(p94Var, p94Var.getContext());
            } else if (i == 4) {
                Context context = p94Var.getContext();
                n94 n94Var = new n94(p94Var, true);
                p94Var.a0 = n94Var;
                ew ewVar = new ew(p94Var, context, n94Var);
                ewVar.setPadding(cn.M(8.0f), cn.M(4.0f), cn.M(8.0f), 0);
                ewVar.setClipToPadding(false);
                ewVar.i(new ym3(b));
                ewVar.setOnItemClickListener(new t(this, (byte) 25));
                view = ewVar;
            } else if (i == 5) {
                view = new h84(p94Var, p94Var.getContext());
            } else if (i != 6) {
                View view2 = new View(p94Var.getContext());
                view2.setLayoutParams(new hp9(-1, p94Var.f1));
                view = view2;
            } else {
                Context context2 = p94Var.getContext();
                h8c h8cVar = p94Var.d2;
                f84 f84Var = new f84(context2);
                TextView textView = new TextView(context2);
                f84Var.a = textView;
                textView.setTextSize(1, 13.0f);
                n9c.X(textView, l8c.X5, h8cVar);
                int M = cn.M(11.0f);
                int i2 = l8c.Ff;
                ShapeDrawable Z = l8c.Z(M, or2.p(l8c.u0(i2, h8cVar), 99));
                j9c g = n9c.g(i2, 99);
                textView.setBackground(Z);
                n9c.j(textView, Z, g, null, h8cVar);
                textView.setTypeface(cn.o());
                textView.setPadding(cn.M(6.0f), cn.M(1.66f), cn.M(6.0f), cn.M(2.0f));
                f84Var.addView(textView, mgf.e(-2, -2, 17));
                view = f84Var;
            }
        } else {
            view = new y84(p94Var.getContext());
        }
        return new eo9(view);
    }
}
