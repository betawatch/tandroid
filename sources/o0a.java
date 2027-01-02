// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o0a extends z79 {
    public int c;
    public int d;
    public int h;
    public final /* synthetic */ d1a s;
    public int e = -1;
    public int f = -1;
    public int n = 1;
    public final ArrayList r = new ArrayList();

    public o0a(d1a d1aVar) {
        this.s = d1aVar;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        int i = z89Var.f;
        return i == 3 || i == 4;
    }

    public final void E(boolean z) {
        d1a d1aVar = this.s;
        int i = d1aVar.d0;
        ArrayList arrayList = this.r;
        new ArrayList(arrayList);
        this.h = -1;
        this.c = -1;
        boolean z2 = false;
        this.n = 0;
        arrayList.clear();
        ArrayList arrayList2 = d1aVar.F1;
        byte b = 1;
        if (arrayList2 != null) {
            if (i == 4 && !arrayList2.isEmpty()) {
                int i2 = this.n;
                this.n = i2 + 1;
                this.e = i2;
                arrayList.add(1);
            }
            this.d = this.n;
            for (int i3 = 0; i3 < d1aVar.F1.size(); i3++) {
                this.n++;
                arrayList.add(Integer.valueOf(Objects.hash(-4342, d1aVar.F1.get(i3))));
            }
        }
        if (i == 14) {
            ArrayList arrayList3 = d1aVar.G1;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                int i4 = this.n;
                this.n = i4 + 1;
                this.f = i4;
                arrayList.add(2);
                this.c = this.n;
                for (int i5 = 0; i5 < d1aVar.G1.size(); i5++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, d1aVar.G1.get(i5))));
                }
            }
        } else {
            ArrayList arrayList4 = d1aVar.H1;
            if (arrayList4 != null) {
                if (i == 4 && !arrayList4.isEmpty()) {
                    int i6 = this.n;
                    this.n = i6 + 1;
                    this.f = i6;
                    arrayList.add(2);
                }
                this.c = this.n;
                for (int i7 = 0; i7 < d1aVar.H1.size(); i7++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, d1aVar.H1.get(i7))));
                }
            }
        }
        ArrayList arrayList5 = d1aVar.I1;
        if (arrayList5 != null) {
            int i8 = this.n;
            this.h = i8;
            this.n = arrayList5.size() + i8;
        }
        f();
        if (d1aVar.D1 && this.n == 0) {
            z2 = true;
        }
        if (d1aVar.L1 != z2) {
            d1aVar.L1 = z2;
            ValueAnimator valueAnimator = d1aVar.M1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            d1aVar.M1 = ofFloat;
            ofFloat.addUpdateListener(new lz9(d1aVar, z2, b));
            d1aVar.M1.addListener(new yz9(d1aVar, z2, b));
            d1aVar.M1.setInterpolator(q33.h);
            d1aVar.M1.setDuration(100L);
            d1aVar.M1.start();
            if (z2) {
                d1a.C(d1aVar.c0, d1aVar.p0);
            }
        }
    }

    @Override // d89
    public final int b() {
        return this.n;
    }

    @Override // d89
    public final int d(int i) {
        int i2;
        d1a d1aVar = this.s;
        int i3 = d1aVar.d0;
        if (i == this.e || i == this.f) {
            return 6;
        }
        if (i3 == 14) {
            ArrayList arrayList = d1aVar.G1;
            if (arrayList != null && i >= (i2 = this.c) && i - i2 < arrayList.size()) {
                return 4;
            }
        } else {
            if (i > this.c && (i - r2) - 1 < d1aVar.H1.size()) {
                return 5;
            }
        }
        ArrayList arrayList2 = d1aVar.F1;
        if (arrayList2 == null) {
            return 3;
        }
        if (i > this.d && (i - r3) - 1 < arrayList2.size() && (i3 == 13 || ((a69) d1aVar.F1.get((i - this.d) - 1)).g != 0)) {
            return 3;
        }
        int i4 = i - this.h;
        if (i4 < 0 || i4 >= d1aVar.I1.size()) {
            return 4;
        }
        return !(d1aVar.I1.get(i - this.h) instanceof a1a) ? 3 : 6;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        dsb dsbVar;
        Long l;
        int i2;
        boolean contains;
        int cacheType;
        int i3;
        a69 a69Var;
        int cacheType2;
        int i4;
        int indexOf;
        d1a d1aVar = this.s;
        HashSet hashSet = d1aVar.O;
        int i5 = d1aVar.d0;
        int i6 = d1aVar.c0;
        tz9 tz9Var = d1aVar.m0;
        int i7 = z89Var.f;
        View view = z89Var.a;
        if (i7 == 6) {
            j0a j0aVar = (j0a) view;
            ArrayList arrayList = d1aVar.I1;
            if (arrayList != null && (i4 = i - this.h) >= 0 && i4 < arrayList.size()) {
                dsb dsbVar2 = (dsb) d1aVar.I1.get(i - this.h);
                if (dsbVar2 instanceof a1a) {
                    CharSequence charSequence = ((a1a) dsbVar2).a;
                    String str = d1aVar.E1;
                    j0aVar.getClass();
                    if (charSequence != null && str != null && (indexOf = charSequence.toString().toLowerCase().indexOf(str.toLowerCase())) >= 0) {
                        SpannableString spannableString = new SpannableString(charSequence);
                        spannableString.setSpan(new ForegroundColorSpan(eve.u0(eve.Gf, j0aVar.f.d1)), indexOf, str.length() + indexOf, 33);
                        charSequence = spannableString;
                    }
                    j0aVar.a.setText(charSequence);
                    j0aVar.b(false);
                }
            } else if (i == this.e) {
                j0aVar.a(md6.M0(2131751119, null), false);
            } else if (i5 == 14) {
                j0aVar.a(md6.M0(2131744259, null), false);
            } else {
                j0aVar.a(md6.M0(2131754751, null), false);
            }
            j0aVar.c.setVisibility(8);
            return;
        }
        if (i7 == 5) {
            dsb dsbVar3 = (dsb) d1aVar.H1.get((i - this.c) - 1);
            n0a n0aVar = (n0a) view;
            n0aVar.a(tz9Var);
            n0aVar.f.X(vo5.b(dsbVar3), "100_100_firstframe", null, null, iuh.e(dsbVar3, eve.g6, 0.2f, null), 0L, "tgs", dsbVar3, 0);
            n0aVar.S = true;
            n0aVar.d = dsbVar3;
            n0aVar.e = null;
            return;
        }
        if (i7 != 4) {
            if (i7 == 3) {
                n0a n0aVar2 = (n0a) view;
                n0aVar2.a = false;
                n0aVar2.c = i;
                n0aVar2.setPadding(pm.M(1.0f), pm.M(1.0f), pm.M(1.0f), pm.M(1.0f));
                n0aVar2.setDrawable(null);
                ArrayList arrayList2 = d1aVar.F1;
                if (arrayList2 == null || i < 0 || i >= arrayList2.size()) {
                    ArrayList arrayList3 = d1aVar.I1;
                    if (arrayList3 != null && (i2 = i - this.h) >= 0 && i2 < arrayList3.size()) {
                        dsbVar = (dsb) d1aVar.I1.get(i - this.h);
                        if (!(dsbVar instanceof a1a)) {
                            l = null;
                        }
                    }
                    dsbVar = null;
                    l = null;
                } else {
                    a69 a69Var2 = (a69) d1aVar.F1.get(i);
                    n0aVar2.x = a69Var2;
                    long j = a69Var2.g;
                    if (j == 0) {
                        boolean contains2 = d1aVar.N.contains(a69Var2);
                        n0aVar2.y = true;
                        n0aVar2.setDrawable(lw3.g(a69Var2.f));
                        n0aVar2.d(contains2, false);
                        return;
                    }
                    l = Long.valueOf(j);
                    if (i5 == 14 && !yhf.h(i6).p() && a69Var2.b && a69Var2.d) {
                        n0aVar2.b();
                        n0aVar2.L.setVisibility(0);
                    } else {
                        m0a m0aVar = n0aVar2.L;
                        if (m0aVar != null) {
                            m0aVar.setVisibility(4);
                        }
                    }
                    dsbVar = null;
                }
                if (l == null && dsbVar == null) {
                    contains = false;
                } else {
                    if (dsbVar != null) {
                        n0aVar2.e = new pn(dsbVar, (Paint.FontMetricsInt) null);
                        n0aVar2.d = dsbVar;
                        contains = hashSet.contains(Long.valueOf(dsbVar.id));
                    } else {
                        pn pnVar = new pn(l.longValue(), (Paint.FontMetricsInt) null);
                        n0aVar2.e = pnVar;
                        n0aVar2.d = pnVar.document;
                        contains = hashSet.contains(l);
                    }
                    en enVar = (en) tz9Var.m3.get(n0aVar2.e.getDocumentId());
                    if (enVar == null) {
                        cacheType = d1aVar.getCacheType();
                        enVar = en.m(i6, n0aVar2.e.getDocumentId(), null, cacheType);
                        tz9Var.m3.put(n0aVar2.e.getDocumentId(), enVar);
                    }
                    n0aVar2.setDrawable(enVar);
                }
                n0aVar2.d(contains, false);
                return;
            }
            return;
        }
        n0a n0aVar3 = (n0a) view;
        n0aVar3.c = i;
        ImageReceiver imageReceiver = n0aVar3.h;
        ArrayList arrayList4 = d1aVar.F1;
        if (arrayList4 == null || i < 0 || i >= arrayList4.size()) {
            ArrayList arrayList5 = d1aVar.G1;
            if (arrayList5 == null || i < (i3 = this.c) || i - i3 >= arrayList5.size()) {
                return;
            } else {
                a69Var = (a69) d1aVar.G1.get(i - this.c);
            }
        } else {
            a69Var = (a69) d1aVar.F1.get(i);
        }
        if (n0aVar3.f == null) {
            ImageReceiver imageReceiver2 = new ImageReceiver(n0aVar3);
            n0aVar3.f = imageReceiver2;
            imageReceiver2.k0(7);
            n0aVar3.f.H();
        }
        n0aVar3.f.n0(tz9Var);
        n0aVar3.x = a69Var;
        n0aVar3.y = false;
        n0aVar3.d(d1aVar.N.contains(a69Var), false);
        n0aVar3.b = false;
        n0aVar3.invalidate();
        if (i5 == 13) {
            n0aVar3.setDrawable(lw3.g(a69Var.f));
        } else if (a69Var.b || a69Var.f == null) {
            n0aVar3.r = false;
            n0aVar3.e = new pn(a69Var.g, (Paint.FontMetricsInt) null);
            n0aVar3.d = null;
            n0aVar3.f.f();
            imageReceiver.f();
            en enVar2 = (en) tz9Var.m3.get(n0aVar3.e.getDocumentId());
            if (enVar2 == null) {
                cacheType2 = d1aVar.getCacheType();
                enVar2 = en.m(i6, n0aVar3.e.getDocumentId(), null, cacheType2);
                tz9Var.m3.put(n0aVar3.e.getDocumentId(), enVar2);
            }
            n0aVar3.setDrawable(enVar2);
        } else {
            n0aVar3.r = true;
            tfb tfbVar = (tfb) ut6.e0(i6).r.get(a69Var.f);
            if (tfbVar != null) {
                aeb e = iuh.e(tfbVar.activate_animation, eve.g6, 0.2f, null);
                boolean e2 = a3i.e(8200);
                ImageReceiver imageReceiver3 = n0aVar3.f;
                dsb dsbVar4 = tfbVar.select_animation;
                if (e2) {
                    a69 a69Var3 = a69Var;
                    imageReceiver3.W(vo5.b(dsbVar4), "60_60_pcache", vo5.b(tfbVar.select_animation), "30_30_firstframe", null, null, e, 0L, "tgs", a69Var3, 0);
                    a69Var = a69Var3;
                } else {
                    imageReceiver3.X(vo5.b(dsbVar4), "60_60_firstframe", null, null, e, 0L, "tgs", a69Var, 0);
                }
                ut6.e0(i6);
                ut6.p1(imageReceiver, vo5.b(tfbVar.around_animation), w59.a());
            } else {
                n0aVar3.f.f();
                imageReceiver.f();
            }
            n0aVar3.e = null;
            n0aVar3.d = null;
            n0aVar3.setDrawable(null);
            m0a m0aVar2 = n0aVar3.L;
            if (m0aVar2 != null) {
                m0aVar2.setVisibility(8);
                n0aVar3.L.setImageReceiver(null);
            }
            if (tfbVar == null && a69Var.b) {
                n0aVar3.setDrawable(lw3.g(a69Var.f));
            }
        }
        if (!yhf.h(i6).p() && i5 == 14 && a69Var.b && a69Var.d) {
            n0aVar3.b();
            n0aVar3.L.setVisibility(0);
            n0aVar3.setEmojicon(null);
            return;
        }
        if (a69Var.e) {
            n0aVar3.setEmojicon(a69Var.f);
        } else {
            n0aVar3.setEmojicon(null);
        }
        m0a m0aVar3 = n0aVar3.L;
        if (m0aVar3 != null) {
            m0aVar3.setVisibility(4);
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View n0aVar;
        ValueAnimator valueAnimator;
        d1a d1aVar = this.s;
        if (i == 6) {
            n0aVar = new j0a(d1aVar, d1aVar.getContext(), d1aVar.d0 == 6);
        } else if (i == 7) {
            n0aVar = new m62(d1aVar.getContext(), (byte) 26);
            n0aVar.setTag("searchbox");
        } else {
            n0aVar = new n0a(d1aVar, d1aVar.getContext());
        }
        if (d1aVar.a0 || ((valueAnimator = d1aVar.Z1) != null && valueAnimator.isRunning())) {
            n0aVar.setScaleX(0.0f);
            n0aVar.setScaleY(0.0f);
        }
        return new k79(n0aVar);
    }
}
