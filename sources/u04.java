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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class u04 extends z79 {
    public int H;
    public int I;
    public final /* synthetic */ d24 J;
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

    public u04(d24 d24Var) {
        this.J = d24Var;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        int i = z89Var.f;
        return i == 0 || i == 4 || i == 3 || i == 6;
    }

    public final void E(int i, View view) {
        d24 d24Var = this.J;
        ArrayList arrayList = d24Var.u1;
        int i2 = this.x.get(i);
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        x04 x04Var = (x04) arrayList.get(i2);
        if (x04Var.h) {
            return;
        }
        byte b = 0;
        boolean z = i2 + 1 == arrayList.size();
        int intValue = ((Integer) this.y.get(i2)).intValue();
        d24Var.s1.add(Long.valueOf(x04Var.b.id));
        boolean z2 = yhf.h(d24Var.g1).p() || d24Var.Y0;
        int i3 = d24Var.U.J * 3;
        int size = ((x04Var.f && !x04Var.g && (x04Var.e || z2)) || x04Var.h) ? x04Var.c.size() : Math.min(i3, x04Var.c.size());
        Integer num = null;
        Integer valueOf = x04Var.c.size() > i3 ? Integer.valueOf(intValue + 1 + size) : null;
        x04Var.h = true;
        int size2 = x04Var.c.size() - size;
        if (size2 > 0) {
            valueOf = Integer.valueOf(intValue + 1 + size);
            num = Integer.valueOf(size2);
        }
        G(false);
        H();
        if (valueOf == null || num == null) {
            return;
        }
        d24Var.u2 = view;
        d24Var.v2 = valueOf.intValue();
        d24Var.w2 = num.intValue() + valueOf.intValue();
        d24Var.x2 = SystemClock.elapsedRealtime();
        p(valueOf.intValue(), num.intValue());
        g(valueOf.intValue());
        if (z) {
            d24Var.post(new t04(this, num.intValue() > i3 / 2 ? 1.5f : 4.0f, valueOf.intValue(), b));
        }
    }

    public final void F(boolean z) {
        d24 d24Var = this.J;
        ArrayList arrayList = d24Var.r1;
        if (d24Var.V2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.n);
        ut6 e0 = ut6.e0(d24Var.g1);
        ArrayList arrayList3 = e0.w0[1];
        arrayList.clear();
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            vzc vzcVar = (vzc) arrayList3.get(i);
            if (!e0.E0(vzcVar.set.id, true) || d24Var.t1.contains(Long.valueOf(vzcVar.set.id))) {
                arrayList.add(vzcVar);
            }
        }
        G(z);
        H();
        b24 b24Var = d24Var.a0;
        if (b24Var != null) {
            b24Var.f();
        }
        vp7.a(new c52(this, arrayList2, (byte) 2), false).c(this);
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        boolean z2;
        uzc uzcVar;
        jpd b0;
        d24 d24Var = this.J;
        ArrayList arrayList2 = d24Var.r1;
        ArrayList arrayList3 = d24Var.s1;
        int i = d24Var.g1;
        ArrayList arrayList4 = d24Var.u1;
        arrayList4.clear();
        if (d24Var.g2) {
            ut6 e0 = ut6.e0(i);
            if (z || (arrayList = this.h) == null) {
                arrayList = new ArrayList(e0.u0(5));
                this.h = arrayList;
            }
            boolean z3 = yhf.h(i).p() || d24Var.Y0;
            nlb nlbVar = d24Var.N1;
            if (nlbVar != null && (uzcVar = nlbVar.emojiset) != null && (b0 = e0.b0(uzcVar)) != null) {
                x04 x04Var = new x04();
                x04Var.b = d24Var.N1.emojiset;
                x04Var.c = new ArrayList(b0.documents);
                x04Var.e = true;
                x04Var.f = true;
                x04Var.g = false;
                x04Var.h = true;
                x04Var.i = true;
                arrayList4.add(x04Var);
                uzc uzcVar2 = x04Var.b;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    jpd jpdVar = (jpd) arrayList.get(i2);
                    if (jpdVar != null && jpdVar.set.id == uzcVar2.id) {
                        arrayList.remove(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (!z3) {
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    jpd jpdVar2 = (jpd) arrayList.get(i3);
                    if (jpdVar2 != null && !n57.i4(jpdVar2)) {
                        x04 x04Var2 = new x04();
                        x04Var2.b = jpdVar2.set;
                        x04Var2.c = new ArrayList(jpdVar2.documents);
                        x04Var2.e = true;
                        x04Var2.f = e0.E0(jpdVar2.set.id, true);
                        x04Var2.g = false;
                        x04Var2.h = true;
                        arrayList4.add(x04Var2);
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                jpd jpdVar3 = (jpd) arrayList.get(i4);
                if (z3) {
                    x04 x04Var3 = new x04();
                    uzc uzcVar3 = jpdVar3.set;
                    x04Var3.b = uzcVar3;
                    x04Var3.c = jpdVar3.documents;
                    x04Var3.e = false;
                    x04Var3.f = e0.E0(uzcVar3.id, true);
                    x04Var3.g = false;
                    x04Var3.h = true;
                    arrayList4.add(x04Var3);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (jpdVar3 != null && jpdVar3.documents != null) {
                        for (int i5 = 0; i5 < jpdVar3.documents.size(); i5++) {
                            boolean A3 = n57.A3(jpdVar3.documents.get(i5));
                            ArrayList<dsb> arrayList7 = jpdVar3.documents;
                            if (A3) {
                                arrayList5.add(arrayList7.get(i5));
                            } else {
                                arrayList6.add(arrayList7.get(i5));
                            }
                        }
                    }
                    if (arrayList5.size() > 0) {
                        x04 x04Var4 = new x04();
                        x04Var4.b = jpdVar3.set;
                        x04Var4.c = new ArrayList(arrayList5);
                        x04Var4.e = true;
                        x04Var4.f = e0.E0(jpdVar3.set.id, true);
                        x04Var4.g = false;
                        x04Var4.h = true;
                        arrayList4.add(x04Var4);
                    }
                    if (arrayList6.size() > 0) {
                        x04 x04Var5 = new x04();
                        x04Var5.b = jpdVar3.set;
                        x04Var5.c = new ArrayList(arrayList6);
                        x04Var5.e = false;
                        x04Var5.f = e0.E0(jpdVar3.set.id, true);
                        x04Var5.g = false;
                        x04Var5.h = arrayList3.contains(Long.valueOf(x04Var5.b.id));
                        arrayList4.add(x04Var5);
                    }
                }
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                vzc vzcVar = (vzc) arrayList2.get(i6);
                x04 x04Var6 = new x04();
                x04Var6.f = e0.E0(vzcVar.set.id, true);
                uzc uzcVar4 = vzcVar.set;
                x04Var6.b = uzcVar4;
                if (vzcVar instanceof xzc) {
                    x04Var6.c = ((xzc) vzcVar).documents;
                } else if (vzcVar instanceof a0d) {
                    jpd n0 = e0.n0(ut6.c0(uzcVar4), Integer.valueOf(vzcVar.set.hash), true, false, null);
                    if (n0 != null) {
                        x04Var6.c = n0.documents;
                    } else {
                        x04Var6.d = ut6.c0(vzcVar.set);
                    }
                } else {
                    x04Var6.c = vzcVar.covers;
                }
                ArrayList arrayList8 = x04Var6.c;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= x04Var6.c.size()) {
                            z2 = false;
                            break;
                        } else {
                            if (!n57.A3((dsb) x04Var6.c.get(i7))) {
                                z2 = true;
                                break;
                            }
                            i7++;
                        }
                    }
                    x04Var6.e = !z2;
                    x04Var6.h = arrayList3.contains(Long.valueOf(x04Var6.b.id));
                    x04Var6.g = true;
                    arrayList4.add(x04Var6);
                }
            }
            ex3 ex3Var = d24Var.M;
            if (ex3Var != null) {
                ex3Var.p(d24Var.getEmojipacks());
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
        throw new UnsupportedOperationException("Method not decompiled: u04.H():void");
    }

    @Override // d89
    public final int b() {
        return this.H;
    }

    @Override // d89
    public final long c(int i) {
        return i;
    }

    @Override // d89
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
            char[] cArr = cy3.a;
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

    @Override // d89
    public final void f() {
        F(false);
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        String str;
        String str2;
        Long l;
        dsb dsbVar;
        int i2;
        int i3 = i;
        d24 d24Var = this.J;
        String[] strArr = d24Var.e1;
        d04 d04Var = d24Var.U;
        int i4 = d24Var.g1;
        ArrayList arrayList = d24Var.u1;
        int i5 = z89Var.f;
        View view = z89Var.a;
        boolean z = true;
        x04 x04Var = null;
        if (i5 != 0) {
            SparseIntArray sparseIntArray = this.r;
            if (i5 == 1) {
                n1b n1bVar = (n1b) view;
                n1bVar.getClass();
                int i6 = sparseIntArray.get(i3);
                if (i3 == this.c) {
                    n1bVar.b(md6.M0(2131750758, null), R.drawable.msg_close, md6.M0(2131754895, null), 0, 0);
                    return;
                }
                if (i3 == this.f) {
                    n1bVar.a(0, md6.M0(2131745892, null));
                    return;
                } else {
                    if (i6 < strArr.length) {
                        n1bVar.a(0, strArr[i6]);
                        return;
                    }
                    try {
                        n1bVar.a(0, ((x04) arrayList.get(i6 - strArr.length)).b.title);
                        return;
                    } catch (Exception unused) {
                        n1bVar.a(0, "");
                        return;
                    }
                }
            }
            byte b = 6;
            byte b2 = 5;
            if (i5 != 5) {
                if (i5 == 6) {
                    z04 z04Var = (z04) view;
                    int i7 = this.x.get(i3);
                    int i8 = d04Var.J * 3;
                    if (i7 >= 0 && i7 < arrayList.size()) {
                        x04Var = (x04) arrayList.get(i7);
                    }
                    if (x04Var != null) {
                        z04Var.a.setText("+" + ((x04Var.c.size() - i8) + 1));
                        return;
                    }
                    return;
                }
                return;
            }
            b14 b14Var = (b14) view;
            int length = sparseIntArray.get(i3) - strArr.length;
            x04 x04Var2 = (x04) arrayList.get(length);
            int i9 = length - 1;
            x04 x04Var3 = i9 >= 0 ? (x04) arrayList.get(i9) : null;
            if (x04Var2 == null || !x04Var2.g || (x04Var3 != null && !x04Var3.e && x04Var3.f && !yhf.h(i4).p())) {
                z = false;
            }
            if (x04Var2 != null && x04Var2.d != null) {
                ut6.e0(i4).o0(x04Var2.d, false);
                x04Var2.d = null;
            }
            xm8 xm8Var = b14Var.r;
            if (x04Var2 != null) {
                b14Var.x = x04Var2;
                b14Var.y = z;
                b14Var.d.l(x04Var2.b.title, false);
                b14Var.e.setVisibility(x04Var2.i ? 0 : 8);
                if (!x04Var2.f || x04Var2.b.official) {
                    xm8Var.b(md6.M0(2131743227, null), new a14(b14Var, b), false);
                } else {
                    xm8Var.b(md6.M0(2131745610, null), new a14(b14Var, b2), false);
                }
                b14Var.a(false);
                return;
            }
            return;
        }
        o14 o14Var = (o14) view;
        o14Var.a = i3;
        o14Var.e = null;
        if (d24Var.h0) {
            i3--;
        }
        if (this.f >= 0) {
            i3--;
        }
        if (this.d >= 0) {
            i3 -= 2;
        }
        int size = d24Var.getRecentEmoji().size();
        if (i3 < size) {
            String str3 = d24Var.getRecentEmoji().get(i3);
            if (str3 != null && str3.startsWith("animated_")) {
                try {
                    l = Long.valueOf(Long.parseLong(str3.substring(9)));
                    str = null;
                } catch (Exception unused2) {
                }
                str2 = str;
                dsbVar = null;
            }
            str = str3;
            l = null;
            str2 = str;
            dsbVar = null;
        } else {
            int i10 = 0;
            while (true) {
                String[][] strArr2 = cy3.e;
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
                    String str4 = (String) lw3.j.get(str);
                    if (str4 != null) {
                        String c = d24.c(str, str4);
                        str2 = str;
                        str = c;
                    }
                }
            }
            str2 = str;
            if (str2 == null) {
                boolean p = yhf.h(i4).p();
                int i12 = d04Var.J * 3;
                int i13 = 0;
                while (true) {
                    ArrayList arrayList2 = this.y;
                    if (i13 >= arrayList2.size()) {
                        break;
                    }
                    x04 x04Var4 = (x04) arrayList.get(i13);
                    int intValue = ((Integer) arrayList2.get(i13)).intValue() + 1;
                    int size2 = ((x04Var4.f && !x04Var4.g && (x04Var4.e || p)) || x04Var4.h) ? x04Var4.c.size() : Math.min(i12, x04Var4.c.size());
                    int i14 = o14Var.a;
                    if (i14 < intValue || (i2 = i14 - intValue) >= size2) {
                        i13++;
                    } else {
                        o14Var.e = x04Var4;
                        dsb dsbVar2 = (dsb) x04Var4.c.get(i2);
                        dsbVar = dsbVar2;
                        l = dsbVar2 == null ? null : Long.valueOf(dsbVar2.id);
                    }
                }
            }
            l = null;
            dsbVar = null;
            z = false;
        }
        if (l != null) {
            o14Var.setPadding(pm.M(3.0f), pm.M(3.0f), pm.M(3.0f), pm.M(3.0f));
            o14Var.a(null, z);
            if (o14Var.getSpan() == null || o14Var.getSpan().getDocumentId() != l.longValue()) {
                if (dsbVar != null) {
                    o14Var.b(new pn(dsbVar, (Paint.FontMetricsInt) null), d24Var.c);
                } else {
                    o14Var.b(new pn(l.longValue(), (Paint.FontMetricsInt) null), d24Var.c);
                }
            }
        } else {
            o14Var.setPadding(0, 0, 0, 0);
            o14Var.a(lw3.f(str), z);
            o14Var.b(null, d24Var.c);
        }
        o14Var.setTag(str2);
        o14Var.setContentDescription(str);
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View view;
        d24 d24Var = this.J;
        if (i != 0) {
            byte b = 1;
            if (i == 1) {
                n1b n1bVar = new n1b(d24Var.getContext(), true, false, d24Var.d2, d24Var.l2);
                n1bVar.setOnIconClickListener(new af3(this, (byte) 9));
                view = n1bVar;
            } else if (i == 3) {
                view = new y04(d24Var, d24Var.getContext());
            } else if (i == 4) {
                Context context = d24Var.getContext();
                b24 b24Var = new b24(d24Var, true);
                d24Var.a0 = b24Var;
                pv pvVar = new pv(d24Var, context, b24Var);
                pvVar.setPadding(pm.M(8.0f), pm.M(4.0f), pm.M(8.0f), 0);
                pvVar.setClipToPadding(false);
                pvVar.i(new ah3(b));
                pvVar.setOnItemClickListener(new t(this, (byte) 25));
                view = pvVar;
            } else if (i == 5) {
                view = new b14(d24Var, d24Var.getContext());
            } else if (i != 6) {
                View view2 = new View(d24Var.getContext());
                view2.setLayoutParams(new l89(-1, d24Var.f1));
                view = view2;
            } else {
                Context context2 = d24Var.getContext();
                ave aveVar = d24Var.d2;
                z04 z04Var = new z04(context2);
                TextView textView = new TextView(context2);
                z04Var.a = textView;
                textView.setTextSize(1, 13.0f);
                fwe.X(textView, eve.X5, aveVar);
                int M = pm.M(11.0f);
                int i2 = eve.Ff;
                ShapeDrawable Z = eve.Z(M, im2.p(eve.u0(i2, aveVar), 99));
                bwe g = fwe.g(i2, 99);
                textView.setBackground(Z);
                fwe.j(textView, Z, g, null, aveVar);
                textView.setTypeface(pm.o());
                textView.setPadding(pm.M(6.0f), pm.M(1.66f), pm.M(6.0f), pm.M(2.0f));
                z04Var.addView(textView, f2i.e(-2, -2, 17));
                view = z04Var;
            }
        } else {
            view = new o14(d24Var.getContext());
        }
        return new k79(view);
    }
}
