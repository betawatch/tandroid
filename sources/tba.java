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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class tba extends ai9 {
    public int c;
    public int d;
    public int h;
    public final /* synthetic */ jca s;
    public int e = -1;
    public int f = -1;
    public int n = 1;
    public final ArrayList r = new ArrayList();

    public tba(jca jcaVar) {
        this.s = jcaVar;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        return i == 3 || i == 4;
    }

    public final void E(boolean z) {
        jca jcaVar = this.s;
        int i = jcaVar.a0;
        ArrayList arrayList = this.r;
        new ArrayList(arrayList);
        this.h = -1;
        this.c = -1;
        boolean z2 = false;
        this.n = 0;
        arrayList.clear();
        ArrayList arrayList2 = jcaVar.C1;
        byte b = 1;
        if (arrayList2 != null) {
            if (i == 4 && !arrayList2.isEmpty()) {
                int i2 = this.n;
                this.n = i2 + 1;
                this.e = i2;
                arrayList.add(1);
            }
            this.d = this.n;
            for (int i3 = 0; i3 < jcaVar.C1.size(); i3++) {
                this.n++;
                arrayList.add(Integer.valueOf(Objects.hash(-4342, jcaVar.C1.get(i3))));
            }
        }
        if (i == 14) {
            ArrayList arrayList3 = jcaVar.D1;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                int i4 = this.n;
                this.n = i4 + 1;
                this.f = i4;
                arrayList.add(2);
                this.c = this.n;
                for (int i5 = 0; i5 < jcaVar.D1.size(); i5++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, jcaVar.D1.get(i5))));
                }
            }
        } else {
            ArrayList arrayList4 = jcaVar.E1;
            if (arrayList4 != null) {
                if (i == 4 && !arrayList4.isEmpty()) {
                    int i6 = this.n;
                    this.n = i6 + 1;
                    this.f = i6;
                    arrayList.add(2);
                }
                this.c = this.n;
                for (int i7 = 0; i7 < jcaVar.E1.size(); i7++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, jcaVar.E1.get(i7))));
                }
            }
        }
        ArrayList arrayList5 = jcaVar.F1;
        if (arrayList5 != null) {
            int i8 = this.n;
            this.h = i8;
            this.n = arrayList5.size() + i8;
        }
        f();
        if (jcaVar.A1 && this.n == 0) {
            z2 = true;
        }
        if (jcaVar.I1 != z2) {
            jcaVar.I1 = z2;
            ValueAnimator valueAnimator = jcaVar.J1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            jcaVar.J1 = ofFloat;
            ofFloat.addUpdateListener(new paa(jcaVar, z2, b));
            jcaVar.J1.addListener(new cba(jcaVar, z2, b));
            jcaVar.J1.setInterpolator(a73.h);
            jcaVar.J1.setDuration(100L);
            jcaVar.J1.start();
            if (z2) {
                jca.C(jcaVar.W, jcaVar.m0);
            }
        }
    }

    @Override // gi9
    public final int b() {
        return this.n;
    }

    @Override // gi9
    public final int d(int i) {
        int i2;
        jca jcaVar = this.s;
        int i3 = jcaVar.a0;
        if (i == this.e || i == this.f) {
            return 6;
        }
        if (i3 == 14) {
            ArrayList arrayList = jcaVar.D1;
            if (arrayList != null && i >= (i2 = this.c) && i - i2 < arrayList.size()) {
                return 4;
            }
        } else {
            if (i > this.c && (i - r2) - 1 < jcaVar.E1.size()) {
                return 5;
            }
        }
        ArrayList arrayList2 = jcaVar.C1;
        if (arrayList2 == null) {
            return 3;
        }
        if (i > this.d && (i - r3) - 1 < arrayList2.size() && (i3 == 13 || ((vf9) jcaVar.C1.get((i - this.d) - 1)).g != 0)) {
            return 3;
        }
        int i4 = i - this.h;
        if (i4 < 0 || i4 >= jcaVar.F1.size()) {
            return 4;
        }
        return !(jcaVar.F1.get(i - this.h) instanceof gca) ? 3 : 6;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        TLRPC.Document document;
        Long l;
        int i2;
        boolean contains;
        int cacheType;
        int i3;
        vf9 vf9Var;
        int cacheType2;
        int i4;
        int indexOf;
        jca jcaVar = this.s;
        HashSet hashSet = jcaVar.L;
        int i5 = jcaVar.a0;
        int i6 = jcaVar.W;
        waa waaVar = jcaVar.j0;
        int i7 = cj9Var.f;
        View view = cj9Var.a;
        if (i7 == 6) {
            oba obaVar = (oba) view;
            ArrayList arrayList = jcaVar.F1;
            if (arrayList != null && (i4 = i - this.h) >= 0 && i4 < arrayList.size()) {
                TLRPC.Document document2 = (TLRPC.Document) jcaVar.F1.get(i - this.h);
                if (document2 instanceof gca) {
                    CharSequence charSequence = ((gca) document2).a;
                    String str = jcaVar.B1;
                    obaVar.getClass();
                    if (charSequence != null && str != null && (indexOf = charSequence.toString().toLowerCase().indexOf(str.toLowerCase())) >= 0) {
                        SpannableString spannableString = new SpannableString(charSequence);
                        spannableString.setSpan(new ForegroundColorSpan(p0c.u0(p0c.Gf, obaVar.f.a1)), indexOf, str.length() + indexOf, 33);
                        charSequence = spannableString;
                    }
                    obaVar.a.setText(charSequence);
                    obaVar.b(false);
                }
            } else if (i == this.e) {
                obaVar.a(wi6.M0(2131751152, null), false);
            } else if (i5 == 14) {
                obaVar.a(wi6.M0(2131744357, null), false);
            } else {
                obaVar.a(wi6.M0(2131754751, null), false);
            }
            obaVar.c.setVisibility(8);
            return;
        }
        if (i7 == 5) {
            TLRPC.Document document3 = (TLRPC.Document) jcaVar.E1.get((i - this.c) - 1);
            sba sbaVar = (sba) view;
            sbaVar.a(waaVar);
            sbaVar.f.X(gu5.b(document3), "100_100_firstframe", null, null, os3.f(document3, p0c.g6, 0.2f, null), 0L, "tgs", document3, 0);
            sbaVar.P = true;
            sbaVar.d = document3;
            sbaVar.e = null;
            return;
        }
        if (i7 != 4) {
            if (i7 == 3) {
                sba sbaVar2 = (sba) view;
                sbaVar2.a = false;
                sbaVar2.c = i;
                sbaVar2.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
                sbaVar2.setDrawable(null);
                ArrayList arrayList2 = jcaVar.C1;
                if (arrayList2 == null || i < 0 || i >= arrayList2.size()) {
                    ArrayList arrayList3 = jcaVar.F1;
                    if (arrayList3 != null && (i2 = i - this.h) >= 0 && i2 < arrayList3.size()) {
                        document = (TLRPC.Document) jcaVar.F1.get(i - this.h);
                        if (!(document instanceof gca)) {
                            l = null;
                        }
                    }
                    document = null;
                    l = null;
                } else {
                    vf9 vf9Var2 = (vf9) jcaVar.C1.get(i);
                    sbaVar2.x = vf9Var2;
                    long j = vf9Var2.g;
                    if (j == 0) {
                        boolean contains2 = jcaVar.K.contains(vf9Var2);
                        sbaVar2.y = true;
                        sbaVar2.setDrawable(sy3.g(vf9Var2.f));
                        sbaVar2.d(contains2, false);
                        return;
                    }
                    l = Long.valueOf(j);
                    if (i5 == 14 && !znc.h(i6).p() && vf9Var2.b && vf9Var2.d) {
                        sbaVar2.b();
                        sbaVar2.I.setVisibility(0);
                    } else {
                        rba rbaVar = sbaVar2.I;
                        if (rbaVar != null) {
                            rbaVar.setVisibility(4);
                        }
                    }
                    document = null;
                }
                if (l == null && document == null) {
                    contains = false;
                } else {
                    if (document != null) {
                        sbaVar2.e = new bn(document, (Paint.FontMetricsInt) null);
                        sbaVar2.d = document;
                        contains = hashSet.contains(Long.valueOf(document.id));
                    } else {
                        bn bnVar = new bn(l.longValue(), (Paint.FontMetricsInt) null);
                        sbaVar2.e = bnVar;
                        sbaVar2.d = bnVar.document;
                        contains = hashSet.contains(l);
                    }
                    qm qmVar = (qm) waaVar.j3.get(sbaVar2.e.getDocumentId());
                    if (qmVar == null) {
                        cacheType = jcaVar.getCacheType();
                        qmVar = qm.m(i6, sbaVar2.e.getDocumentId(), null, cacheType);
                        waaVar.j3.put(sbaVar2.e.getDocumentId(), qmVar);
                    }
                    sbaVar2.setDrawable(qmVar);
                }
                sbaVar2.d(contains, false);
                return;
            }
            return;
        }
        sba sbaVar3 = (sba) view;
        sbaVar3.c = i;
        ImageReceiver imageReceiver = sbaVar3.h;
        ArrayList arrayList4 = jcaVar.C1;
        if (arrayList4 == null || i < 0 || i >= arrayList4.size()) {
            ArrayList arrayList5 = jcaVar.D1;
            if (arrayList5 == null || i < (i3 = this.c) || i - i3 >= arrayList5.size()) {
                return;
            } else {
                vf9Var = (vf9) jcaVar.D1.get(i - this.c);
            }
        } else {
            vf9Var = (vf9) jcaVar.C1.get(i);
        }
        if (sbaVar3.f == null) {
            ImageReceiver imageReceiver2 = new ImageReceiver(sbaVar3);
            sbaVar3.f = imageReceiver2;
            imageReceiver2.k0(7);
            sbaVar3.f.H();
        }
        sbaVar3.f.n0(waaVar);
        sbaVar3.x = vf9Var;
        sbaVar3.y = false;
        sbaVar3.d(jcaVar.K.contains(vf9Var), false);
        sbaVar3.b = false;
        sbaVar3.invalidate();
        if (i5 == 13) {
            sbaVar3.setDrawable(sy3.g(vf9Var.f));
        } else if (vf9Var.b || vf9Var.f == null) {
            sbaVar3.r = false;
            sbaVar3.e = new bn(vf9Var.g, (Paint.FontMetricsInt) null);
            sbaVar3.d = null;
            sbaVar3.f.f();
            imageReceiver.f();
            qm qmVar2 = (qm) waaVar.j3.get(sbaVar3.e.getDocumentId());
            if (qmVar2 == null) {
                cacheType2 = jcaVar.getCacheType();
                qmVar2 = qm.m(i6, sbaVar3.e.getDocumentId(), null, cacheType2);
                waaVar.j3.put(sbaVar3.e.getDocumentId(), qmVar2);
            }
            sbaVar3.setDrawable(qmVar2);
        } else {
            sbaVar3.r = true;
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) uz6.e0(i6).r.get(vf9Var.f);
            if (tL_availableReaction != null) {
                tsb f = os3.f(tL_availableReaction.activate_animation, p0c.g6, 0.2f, null);
                boolean e = nf6.e(8200);
                ImageReceiver imageReceiver3 = sbaVar3.f;
                TLRPC.Document document4 = tL_availableReaction.select_animation;
                if (e) {
                    vf9 vf9Var3 = vf9Var;
                    imageReceiver3.W(gu5.b(document4), "60_60_pcache", gu5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", vf9Var3, 0);
                    vf9Var = vf9Var3;
                } else {
                    imageReceiver3.X(gu5.b(document4), "60_60_firstframe", null, null, f, 0L, "tgs", vf9Var, 0);
                }
                uz6.e0(i6);
                uz6.p1(imageReceiver, gu5.b(tL_availableReaction.around_animation), rf9.a());
            } else {
                sbaVar3.f.f();
                imageReceiver.f();
            }
            sbaVar3.e = null;
            sbaVar3.d = null;
            sbaVar3.setDrawable(null);
            rba rbaVar2 = sbaVar3.I;
            if (rbaVar2 != null) {
                rbaVar2.setVisibility(8);
                sbaVar3.I.setImageReceiver(null);
            }
            if (tL_availableReaction == null && vf9Var.b) {
                sbaVar3.setDrawable(sy3.g(vf9Var.f));
            }
        }
        if (!znc.h(i6).p() && i5 == 14 && vf9Var.b && vf9Var.d) {
            sbaVar3.b();
            sbaVar3.I.setVisibility(0);
            sbaVar3.setEmojicon(null);
            return;
        }
        if (vf9Var.e) {
            sbaVar3.setEmojicon(vf9Var.f);
        } else {
            sbaVar3.setEmojicon(null);
        }
        rba rbaVar3 = sbaVar3.I;
        if (rbaVar3 != null) {
            rbaVar3.setVisibility(4);
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View sbaVar;
        ValueAnimator valueAnimator;
        jca jcaVar = this.s;
        if (i == 6) {
            sbaVar = new oba(jcaVar, jcaVar.getContext(), jcaVar.a0 == 6);
        } else if (i == 7) {
            sbaVar = new i82(jcaVar.getContext(), (byte) 25);
            sbaVar.setTag("searchbox");
        } else {
            sbaVar = new sba(jcaVar, jcaVar.getContext());
        }
        if (jcaVar.U || ((valueAnimator = jcaVar.W1) != null && valueAnimator.isRunning())) {
            sbaVar.setScaleX(0.0f);
            sbaVar.setScaleY(0.0f);
        }
        return new lh9(sbaVar);
    }
}
