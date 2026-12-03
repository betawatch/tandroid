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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class i6a extends lc9 {
    public int c;
    public int d;
    public int h;
    public final /* synthetic */ y6a s;
    public int e = -1;
    public int f = -1;
    public int n = 1;
    public final ArrayList r = new ArrayList();

    public i6a(y6a y6aVar) {
        this.s = y6aVar;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return i == 3 || i == 4;
    }

    public final void E(boolean z) {
        y6a y6aVar = this.s;
        int i = y6aVar.a0;
        ArrayList arrayList = this.r;
        new ArrayList(arrayList);
        this.h = -1;
        this.c = -1;
        boolean z2 = false;
        this.n = 0;
        arrayList.clear();
        ArrayList arrayList2 = y6aVar.C1;
        byte b = 1;
        if (arrayList2 != null) {
            if (i == 4 && !arrayList2.isEmpty()) {
                int i2 = this.n;
                this.n = i2 + 1;
                this.e = i2;
                arrayList.add(1);
            }
            this.d = this.n;
            for (int i3 = 0; i3 < y6aVar.C1.size(); i3++) {
                this.n++;
                arrayList.add(Integer.valueOf(Objects.hash(-4342, y6aVar.C1.get(i3))));
            }
        }
        if (i == 14) {
            ArrayList arrayList3 = y6aVar.D1;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                int i4 = this.n;
                this.n = i4 + 1;
                this.f = i4;
                arrayList.add(2);
                this.c = this.n;
                for (int i5 = 0; i5 < y6aVar.D1.size(); i5++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, y6aVar.D1.get(i5))));
                }
            }
        } else {
            ArrayList arrayList4 = y6aVar.E1;
            if (arrayList4 != null) {
                if (i == 4 && !arrayList4.isEmpty()) {
                    int i6 = this.n;
                    this.n = i6 + 1;
                    this.f = i6;
                    arrayList.add(2);
                }
                this.c = this.n;
                for (int i7 = 0; i7 < y6aVar.E1.size(); i7++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, y6aVar.E1.get(i7))));
                }
            }
        }
        ArrayList arrayList5 = y6aVar.F1;
        if (arrayList5 != null) {
            int i8 = this.n;
            this.h = i8;
            this.n = arrayList5.size() + i8;
        }
        f();
        if (y6aVar.A1 && this.n == 0) {
            z2 = true;
        }
        if (y6aVar.I1 != z2) {
            y6aVar.I1 = z2;
            ValueAnimator valueAnimator = y6aVar.J1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            y6aVar.J1 = ofFloat;
            ofFloat.addUpdateListener(new e5a(y6aVar, z2, b));
            y6aVar.J1.addListener(new r5a(y6aVar, z2, b));
            y6aVar.J1.setInterpolator(k63.h);
            y6aVar.J1.setDuration(100L);
            y6aVar.J1.start();
            if (z2) {
                y6a.D(y6aVar.W, y6aVar.m0);
            }
        }
    }

    @Override // sc9
    public final int b() {
        return this.n;
    }

    @Override // sc9
    public final int d(int i) {
        int i2;
        y6a y6aVar = this.s;
        int i3 = y6aVar.a0;
        if (i == this.e || i == this.f) {
            return 6;
        }
        if (i3 == 14) {
            ArrayList arrayList = y6aVar.D1;
            if (arrayList != null && i >= (i2 = this.c) && i - i2 < arrayList.size()) {
                return 4;
            }
        } else {
            if (i > this.c && (i - r2) - 1 < y6aVar.E1.size()) {
                return 5;
            }
        }
        ArrayList arrayList2 = y6aVar.C1;
        if (arrayList2 == null) {
            return 3;
        }
        if (i > this.d && (i - r3) - 1 < arrayList2.size() && (i3 == 13 || ((ga9) y6aVar.C1.get((i - this.d) - 1)).g != 0)) {
            return 3;
        }
        int i4 = i - this.h;
        if (i4 < 0 || i4 >= y6aVar.F1.size()) {
            return 4;
        }
        return !(y6aVar.F1.get(i - this.h) instanceof v6a) ? 3 : 6;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        TLRPC.Document document;
        Long l;
        int i2;
        boolean contains;
        int cacheType;
        int i3;
        ga9 ga9Var;
        int cacheType2;
        int i4;
        int indexOf;
        y6a y6aVar = this.s;
        HashSet hashSet = y6aVar.L;
        int i5 = y6aVar.a0;
        int i6 = y6aVar.W;
        l5a l5aVar = y6aVar.j0;
        int i7 = pd9Var.f;
        View view = pd9Var.a;
        if (i7 == 6) {
            d6a d6aVar = (d6a) view;
            ArrayList arrayList = y6aVar.F1;
            if (arrayList != null && (i4 = i - this.h) >= 0 && i4 < arrayList.size()) {
                TLRPC.Document document2 = (TLRPC.Document) y6aVar.F1.get(i - this.h);
                if (document2 instanceof v6a) {
                    CharSequence charSequence = ((v6a) document2).a;
                    String str = y6aVar.B1;
                    d6aVar.getClass();
                    if (charSequence != null && str != null && (indexOf = charSequence.toString().toLowerCase().indexOf(str.toLowerCase())) >= 0) {
                        SpannableString spannableString = new SpannableString(charSequence);
                        spannableString.setSpan(new ForegroundColorSpan(wtb.v0(wtb.Mf, d6aVar.f.a1)), indexOf, str.length() + indexOf, 33);
                        charSequence = spannableString;
                    }
                    d6aVar.a.setText(charSequence);
                    d6aVar.b(false);
                }
            } else if (i == this.e) {
                d6aVar.a(qf6.M0(2131751153, null), false);
            } else if (i5 == 14) {
                d6aVar.a(qf6.M0(2131744517, null), false);
            } else {
                d6aVar.a(qf6.M0(2131754751, null), false);
            }
            d6aVar.c.setVisibility(8);
            return;
        }
        if (i7 == 5) {
            TLRPC.Document document3 = (TLRPC.Document) y6aVar.E1.get((i - this.c) - 1);
            h6a h6aVar = (h6a) view;
            h6aVar.a(l5aVar);
            h6aVar.h.Z(er5.b(document3), "100_100_firstframe", null, null, nr3.f(document3, wtb.m6, 0.2f, null), 0L, "tgs", document3, 0);
            h6aVar.R = true;
            h6aVar.d = document3;
            h6aVar.e = null;
            return;
        }
        if (i7 != 4) {
            if (i7 == 3) {
                h6a h6aVar2 = (h6a) view;
                h6aVar2.a = false;
                h6aVar2.c = i;
                h6aVar2.setPadding(pl.M(1.0f), pl.M(1.0f), pl.M(1.0f), pl.M(1.0f));
                h6aVar2.setDrawable(null);
                ArrayList arrayList2 = y6aVar.C1;
                if (arrayList2 == null || i < 0 || i >= arrayList2.size()) {
                    ArrayList arrayList3 = y6aVar.F1;
                    if (arrayList3 != null && (i2 = i - this.h) >= 0 && i2 < arrayList3.size()) {
                        document = (TLRPC.Document) y6aVar.F1.get(i - this.h);
                        if (!(document instanceof v6a)) {
                            l = null;
                        }
                    }
                    document = null;
                    l = null;
                } else {
                    ga9 ga9Var2 = (ga9) y6aVar.C1.get(i);
                    h6aVar2.y = ga9Var2;
                    long j = ga9Var2.g;
                    if (j == 0) {
                        boolean contains2 = y6aVar.K.contains(ga9Var2);
                        h6aVar2.E = true;
                        h6aVar2.setDrawable(tx3.g(ga9Var2.f));
                        h6aVar2.d(contains2, false);
                        return;
                    }
                    l = Long.valueOf(j);
                    if (i5 == 14 && !ygc.h(i6).p() && ga9Var2.b && ga9Var2.d) {
                        h6aVar2.b();
                        h6aVar2.K.setVisibility(0);
                    } else {
                        g6a g6aVar = h6aVar2.K;
                        if (g6aVar != null) {
                            g6aVar.setVisibility(4);
                        }
                    }
                    document = null;
                }
                if (l == null && document == null) {
                    contains = false;
                } else {
                    if (document != null) {
                        h6aVar2.e = new pm(document, (Paint.FontMetricsInt) null);
                        h6aVar2.d = document;
                        contains = hashSet.contains(Long.valueOf(document.id));
                    } else {
                        pm pmVar = new pm(l.longValue(), (Paint.FontMetricsInt) null);
                        h6aVar2.e = pmVar;
                        h6aVar2.d = pmVar.document;
                        contains = hashSet.contains(l);
                    }
                    em emVar = (em) l5aVar.l3.get(h6aVar2.e.getDocumentId());
                    if (emVar == null) {
                        cacheType = y6aVar.getCacheType();
                        emVar = em.m(i6, h6aVar2.e.getDocumentId(), null, cacheType);
                        l5aVar.l3.put(h6aVar2.e.getDocumentId(), emVar);
                    }
                    h6aVar2.setDrawable(emVar);
                }
                h6aVar2.d(contains, false);
                return;
            }
            return;
        }
        h6a h6aVar3 = (h6a) view;
        h6aVar3.c = i;
        ImageReceiver imageReceiver = h6aVar3.n;
        ArrayList arrayList4 = y6aVar.C1;
        if (arrayList4 == null || i < 0 || i >= arrayList4.size()) {
            ArrayList arrayList5 = y6aVar.D1;
            if (arrayList5 == null || i < (i3 = this.c) || i - i3 >= arrayList5.size()) {
                return;
            } else {
                ga9Var = (ga9) y6aVar.D1.get(i - this.c);
            }
        } else {
            ga9Var = (ga9) y6aVar.C1.get(i);
        }
        if (h6aVar3.h == null) {
            ImageReceiver imageReceiver2 = new ImageReceiver(h6aVar3);
            h6aVar3.h = imageReceiver2;
            imageReceiver2.m0(7);
            h6aVar3.h.I();
        }
        h6aVar3.h.p0(l5aVar);
        h6aVar3.y = ga9Var;
        h6aVar3.E = false;
        h6aVar3.d(y6aVar.K.contains(ga9Var), false);
        h6aVar3.b = false;
        h6aVar3.invalidate();
        if (i5 == 13) {
            h6aVar3.setDrawable(tx3.g(ga9Var.f));
        } else if (ga9Var.b || ga9Var.f == null) {
            h6aVar3.s = false;
            h6aVar3.e = new pm(ga9Var.g, (Paint.FontMetricsInt) null);
            h6aVar3.d = null;
            h6aVar3.h.f();
            imageReceiver.f();
            em emVar2 = (em) l5aVar.l3.get(h6aVar3.e.getDocumentId());
            if (emVar2 == null) {
                cacheType2 = y6aVar.getCacheType();
                emVar2 = em.m(i6, h6aVar3.e.getDocumentId(), null, cacheType2);
                l5aVar.l3.put(h6aVar3.e.getDocumentId(), emVar2);
            }
            h6aVar3.setDrawable(emVar2);
        } else {
            h6aVar3.s = true;
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iw6.d0(i6).r.get(ga9Var.f);
            if (tL_availableReaction != null) {
                cmb f = nr3.f(tL_availableReaction.activate_animation, wtb.m6, 0.2f, null);
                boolean e = hc6.e(8200);
                ImageReceiver imageReceiver3 = h6aVar3.h;
                TLRPC.Document document4 = tL_availableReaction.select_animation;
                if (e) {
                    ga9 ga9Var3 = ga9Var;
                    imageReceiver3.Y(er5.b(document4), "60_60_pcache", er5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", ga9Var3, 0);
                    ga9Var = ga9Var3;
                } else {
                    imageReceiver3.Z(er5.b(document4), "60_60_firstframe", null, null, f, 0L, "tgs", ga9Var, 0);
                }
                iw6.d0(i6);
                iw6.o1(imageReceiver, er5.b(tL_availableReaction.around_animation), ca9.a());
            } else {
                h6aVar3.h.f();
                imageReceiver.f();
            }
            h6aVar3.e = null;
            h6aVar3.d = null;
            h6aVar3.setDrawable(null);
            g6a g6aVar2 = h6aVar3.K;
            if (g6aVar2 != null) {
                g6aVar2.setVisibility(8);
                h6aVar3.K.setImageReceiver(null);
            }
            if (tL_availableReaction == null && ga9Var.b) {
                h6aVar3.setDrawable(tx3.g(ga9Var.f));
            }
        }
        if (!ygc.h(i6).p() && i5 == 14 && ga9Var.b && ga9Var.d) {
            h6aVar3.b();
            h6aVar3.K.setVisibility(0);
            h6aVar3.setEmojicon(null);
            return;
        }
        if (ga9Var.e) {
            h6aVar3.setEmojicon(ga9Var.f);
        } else {
            h6aVar3.setEmojicon(null);
        }
        g6a g6aVar3 = h6aVar3.K;
        if (g6aVar3 != null) {
            g6aVar3.setVisibility(4);
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View h6aVar;
        y6a y6aVar = this.s;
        if (i == 6) {
            h6aVar = new d6a(y6aVar, y6aVar.getContext(), y6aVar.a0 == 6);
        } else if (i == 7) {
            h6aVar = new i82(y6aVar.getContext(), (byte) 25);
            h6aVar.setTag("searchbox");
        } else {
            h6aVar = new h6a(y6aVar, y6aVar.getContext());
        }
        if (y6aVar.g()) {
            h6aVar.setScaleX(0.0f);
            h6aVar.setScaleY(0.0f);
        }
        return new wb9(h6aVar);
    }
}
