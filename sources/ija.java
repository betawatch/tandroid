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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ija extends to9 {
    public int c;
    public int d;
    public int h;
    public final /* synthetic */ xja s;
    public int e = -1;
    public int f = -1;
    public int n = 1;
    public final ArrayList r = new ArrayList();

    public ija(xja xjaVar) {
        this.s = xjaVar;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        return i == 3 || i == 4;
    }

    public final void E(boolean z) {
        xja xjaVar = this.s;
        int i = xjaVar.d0;
        ArrayList arrayList = this.r;
        new ArrayList(arrayList);
        this.h = -1;
        this.c = -1;
        boolean z2 = false;
        this.n = 0;
        arrayList.clear();
        ArrayList arrayList2 = xjaVar.F1;
        byte b = 1;
        if (arrayList2 != null) {
            if (i == 4 && !arrayList2.isEmpty()) {
                int i2 = this.n;
                this.n = i2 + 1;
                this.e = i2;
                arrayList.add(1);
            }
            this.d = this.n;
            for (int i3 = 0; i3 < xjaVar.F1.size(); i3++) {
                this.n++;
                arrayList.add(Integer.valueOf(Objects.hash(-4342, xjaVar.F1.get(i3))));
            }
        }
        if (i == 14) {
            ArrayList arrayList3 = xjaVar.G1;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                int i4 = this.n;
                this.n = i4 + 1;
                this.f = i4;
                arrayList.add(2);
                this.c = this.n;
                for (int i5 = 0; i5 < xjaVar.G1.size(); i5++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, xjaVar.G1.get(i5))));
                }
            }
        } else {
            ArrayList arrayList4 = xjaVar.H1;
            if (arrayList4 != null) {
                if (i == 4 && !arrayList4.isEmpty()) {
                    int i6 = this.n;
                    this.n = i6 + 1;
                    this.f = i6;
                    arrayList.add(2);
                }
                this.c = this.n;
                for (int i7 = 0; i7 < xjaVar.H1.size(); i7++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, xjaVar.H1.get(i7))));
                }
            }
        }
        ArrayList arrayList5 = xjaVar.I1;
        if (arrayList5 != null) {
            int i8 = this.n;
            this.h = i8;
            this.n = arrayList5.size() + i8;
        }
        f();
        if (xjaVar.D1 && this.n == 0) {
            z2 = true;
        }
        if (xjaVar.L1 != z2) {
            xjaVar.L1 = z2;
            ValueAnimator valueAnimator = xjaVar.M1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            xjaVar.M1 = ofFloat;
            ofFloat.addUpdateListener(new dia(xjaVar, z2, b));
            xjaVar.M1.addListener(new ria(xjaVar, z2, b));
            xjaVar.M1.setInterpolator(m93.h);
            xjaVar.M1.setDuration(100L);
            xjaVar.M1.start();
            if (z2) {
                xja.C(xjaVar.c0, xjaVar.p0);
            }
        }
    }

    @Override // zo9
    public final int b() {
        return this.n;
    }

    @Override // zo9
    public final int d(int i) {
        int i2;
        xja xjaVar = this.s;
        int i3 = xjaVar.d0;
        if (i == this.e || i == this.f) {
            return 6;
        }
        if (i3 == 14) {
            ArrayList arrayList = xjaVar.G1;
            if (arrayList != null && i >= (i2 = this.c) && i - i2 < arrayList.size()) {
                return 4;
            }
        } else {
            if (i > this.c && (i - r2) - 1 < xjaVar.H1.size()) {
                return 5;
            }
        }
        ArrayList arrayList2 = xjaVar.F1;
        if (arrayList2 == null) {
            return 3;
        }
        if (i > this.d && (i - r3) - 1 < arrayList2.size() && (i3 == 13 || ((pm9) xjaVar.F1.get((i - this.d) - 1)).g != 0)) {
            return 3;
        }
        int i4 = i - this.h;
        if (i4 < 0 || i4 >= xjaVar.I1.size()) {
            return 4;
        }
        return !(xjaVar.I1.get(i - this.h) instanceof uja) ? 3 : 6;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        TLRPC.Document document;
        Long l;
        int i2;
        boolean contains;
        int cacheType;
        int i3;
        pm9 pm9Var;
        int cacheType2;
        int i4;
        int indexOf;
        xja xjaVar = this.s;
        HashSet hashSet = xjaVar.O;
        int i5 = xjaVar.d0;
        int i6 = xjaVar.c0;
        kia kiaVar = xjaVar.m0;
        int i7 = vp9Var.f;
        View view = vp9Var.a;
        if (i7 == 6) {
            dja djaVar = (dja) view;
            ArrayList arrayList = xjaVar.I1;
            if (arrayList != null && (i4 = i - this.h) >= 0 && i4 < arrayList.size()) {
                TLRPC.Document document2 = (TLRPC.Document) xjaVar.I1.get(i - this.h);
                if (document2 instanceof uja) {
                    CharSequence charSequence = ((uja) document2).a;
                    String str = xjaVar.E1;
                    djaVar.getClass();
                    if (charSequence != null && str != null && (indexOf = charSequence.toString().toLowerCase().indexOf(str.toLowerCase())) >= 0) {
                        SpannableString spannableString = new SpannableString(charSequence);
                        spannableString.setSpan(new ForegroundColorSpan(l8c.u0(l8c.Gf, djaVar.f.d1)), indexOf, str.length() + indexOf, 33);
                        charSequence = spannableString;
                    }
                    djaVar.a.setText(charSequence);
                    djaVar.b(false);
                }
            } else if (i == this.e) {
                djaVar.a(xo6.M0(2131751119, null), false);
            } else if (i5 == 14) {
                djaVar.a(xo6.M0(2131744326, null), false);
            } else {
                djaVar.a(xo6.M0(2131754751, null), false);
            }
            djaVar.c.setVisibility(8);
            return;
        }
        if (i7 == 5) {
            TLRPC.Document document3 = (TLRPC.Document) xjaVar.H1.get((i - this.c) - 1);
            hja hjaVar = (hja) view;
            hjaVar.a(kiaVar);
            hjaVar.f.Y(xz5.b(document3), "100_100_firstframe", null, null, hw3.f(document3, l8c.g6, 0.2f, null), 0L, "tgs", document3, 0);
            hjaVar.S = true;
            hjaVar.d = document3;
            hjaVar.e = null;
            return;
        }
        if (i7 != 4) {
            if (i7 == 3) {
                hja hjaVar2 = (hja) view;
                hjaVar2.a = false;
                hjaVar2.c = i;
                hjaVar2.setPadding(cn.M(1.0f), cn.M(1.0f), cn.M(1.0f), cn.M(1.0f));
                hjaVar2.setDrawable(null);
                ArrayList arrayList2 = xjaVar.F1;
                if (arrayList2 == null || i < 0 || i >= arrayList2.size()) {
                    ArrayList arrayList3 = xjaVar.I1;
                    if (arrayList3 != null && (i2 = i - this.h) >= 0 && i2 < arrayList3.size()) {
                        document = (TLRPC.Document) xjaVar.I1.get(i - this.h);
                        if (!(document instanceof uja)) {
                            l = null;
                        }
                    }
                    document = null;
                    l = null;
                } else {
                    pm9 pm9Var2 = (pm9) xjaVar.F1.get(i);
                    hjaVar2.x = pm9Var2;
                    long j = pm9Var2.g;
                    if (j == 0) {
                        boolean contains2 = xjaVar.N.contains(pm9Var2);
                        hjaVar2.y = true;
                        hjaVar2.setDrawable(u24.g(pm9Var2.f));
                        hjaVar2.d(contains2, false);
                        return;
                    }
                    l = Long.valueOf(j);
                    if (i5 == 14 && !hwc.h(i6).p() && pm9Var2.b && pm9Var2.d) {
                        hjaVar2.b();
                        hjaVar2.L.setVisibility(0);
                    } else {
                        gja gjaVar = hjaVar2.L;
                        if (gjaVar != null) {
                            gjaVar.setVisibility(4);
                        }
                    }
                    document = null;
                }
                if (l == null && document == null) {
                    contains = false;
                } else {
                    if (document != null) {
                        hjaVar2.e = new co(document, (Paint.FontMetricsInt) null);
                        hjaVar2.d = document;
                        contains = hashSet.contains(Long.valueOf(document.id));
                    } else {
                        co coVar = new co(l.longValue(), (Paint.FontMetricsInt) null);
                        hjaVar2.e = coVar;
                        hjaVar2.d = coVar.document;
                        contains = hashSet.contains(l);
                    }
                    rn rnVar = (rn) kiaVar.m3.get(hjaVar2.e.getDocumentId());
                    if (rnVar == null) {
                        cacheType = xjaVar.getCacheType();
                        rnVar = rn.m(i6, hjaVar2.e.getDocumentId(), null, cacheType);
                        kiaVar.m3.put(hjaVar2.e.getDocumentId(), rnVar);
                    }
                    hjaVar2.setDrawable(rnVar);
                }
                hjaVar2.d(contains, false);
                return;
            }
            return;
        }
        hja hjaVar3 = (hja) view;
        hjaVar3.c = i;
        ImageReceiver imageReceiver = hjaVar3.h;
        ArrayList arrayList4 = xjaVar.F1;
        if (arrayList4 == null || i < 0 || i >= arrayList4.size()) {
            ArrayList arrayList5 = xjaVar.G1;
            if (arrayList5 == null || i < (i3 = this.c) || i - i3 >= arrayList5.size()) {
                return;
            } else {
                pm9Var = (pm9) xjaVar.G1.get(i - this.c);
            }
        } else {
            pm9Var = (pm9) xjaVar.F1.get(i);
        }
        if (hjaVar3.f == null) {
            ImageReceiver imageReceiver2 = new ImageReceiver(hjaVar3);
            hjaVar3.f = imageReceiver2;
            imageReceiver2.l0(7);
            hjaVar3.f.H();
        }
        hjaVar3.f.o0(kiaVar);
        hjaVar3.x = pm9Var;
        hjaVar3.y = false;
        hjaVar3.d(xjaVar.N.contains(pm9Var), false);
        hjaVar3.b = false;
        hjaVar3.invalidate();
        if (i5 == 13) {
            hjaVar3.setDrawable(u24.g(pm9Var.f));
        } else if (pm9Var.b || pm9Var.f == null) {
            hjaVar3.r = false;
            hjaVar3.e = new co(pm9Var.g, (Paint.FontMetricsInt) null);
            hjaVar3.d = null;
            hjaVar3.f.f();
            imageReceiver.f();
            rn rnVar2 = (rn) kiaVar.m3.get(hjaVar3.e.getDocumentId());
            if (rnVar2 == null) {
                cacheType2 = xjaVar.getCacheType();
                rnVar2 = rn.m(i6, hjaVar3.e.getDocumentId(), null, cacheType2);
                kiaVar.m3.put(hjaVar3.e.getDocumentId(), rnVar2);
            }
            hjaVar3.setDrawable(rnVar2);
        } else {
            hjaVar3.r = true;
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) x57.e0(i6).r.get(pm9Var.f);
            if (tL_availableReaction != null) {
                q0c f = hw3.f(tL_availableReaction.activate_animation, l8c.g6, 0.2f, null);
                boolean e = ol6.e(8200);
                ImageReceiver imageReceiver3 = hjaVar3.f;
                TLRPC.Document document4 = tL_availableReaction.select_animation;
                if (e) {
                    pm9 pm9Var3 = pm9Var;
                    imageReceiver3.X(xz5.b(document4), "60_60_pcache", xz5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", pm9Var3, 0);
                    pm9Var = pm9Var3;
                } else {
                    imageReceiver3.Y(xz5.b(document4), "60_60_firstframe", null, null, f, 0L, "tgs", pm9Var, 0);
                }
                x57.e0(i6);
                x57.p1(imageReceiver, xz5.b(tL_availableReaction.around_animation), lm9.a());
            } else {
                hjaVar3.f.f();
                imageReceiver.f();
            }
            hjaVar3.e = null;
            hjaVar3.d = null;
            hjaVar3.setDrawable(null);
            gja gjaVar2 = hjaVar3.L;
            if (gjaVar2 != null) {
                gjaVar2.setVisibility(8);
                hjaVar3.L.setImageReceiver(null);
            }
            if (tL_availableReaction == null && pm9Var.b) {
                hjaVar3.setDrawable(u24.g(pm9Var.f));
            }
        }
        if (!hwc.h(i6).p() && i5 == 14 && pm9Var.b && pm9Var.d) {
            hjaVar3.b();
            hjaVar3.L.setVisibility(0);
            hjaVar3.setEmojicon(null);
            return;
        }
        if (pm9Var.e) {
            hjaVar3.setEmojicon(pm9Var.f);
        } else {
            hjaVar3.setEmojicon(null);
        }
        gja gjaVar3 = hjaVar3.L;
        if (gjaVar3 != null) {
            gjaVar3.setVisibility(4);
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View hjaVar;
        ValueAnimator valueAnimator;
        xja xjaVar = this.s;
        if (i == 6) {
            hjaVar = new dja(xjaVar, xjaVar.getContext(), xjaVar.d0 == 6);
        } else if (i == 7) {
            hjaVar = new na2(xjaVar.getContext(), (byte) 25);
            hjaVar.setTag("searchbox");
        } else {
            hjaVar = new hja(xjaVar, xjaVar.getContext());
        }
        if (xjaVar.a0 || ((valueAnimator = xjaVar.Z1) != null && valueAnimator.isRunning())) {
            hjaVar.setScaleX(0.0f);
            hjaVar.setScaleY(0.0f);
        }
        return new eo9(hjaVar);
    }
}
