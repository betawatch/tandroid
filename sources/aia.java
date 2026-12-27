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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class aia extends on9 {
    public int c;
    public int d;
    public int h;
    public final /* synthetic */ pia s;
    public int e = -1;
    public int f = -1;
    public int n = 1;
    public final ArrayList r = new ArrayList();

    public aia(pia piaVar) {
        this.s = piaVar;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        return i == 3 || i == 4;
    }

    public final void E(boolean z) {
        pia piaVar = this.s;
        int i = piaVar.d0;
        ArrayList arrayList = this.r;
        new ArrayList(arrayList);
        this.h = -1;
        this.c = -1;
        boolean z2 = false;
        this.n = 0;
        arrayList.clear();
        ArrayList arrayList2 = piaVar.F1;
        byte b = 1;
        if (arrayList2 != null) {
            if (i == 4 && !arrayList2.isEmpty()) {
                int i2 = this.n;
                this.n = i2 + 1;
                this.e = i2;
                arrayList.add(1);
            }
            this.d = this.n;
            for (int i3 = 0; i3 < piaVar.F1.size(); i3++) {
                this.n++;
                arrayList.add(Integer.valueOf(Objects.hash(-4342, piaVar.F1.get(i3))));
            }
        }
        if (i == 14) {
            ArrayList arrayList3 = piaVar.G1;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                int i4 = this.n;
                this.n = i4 + 1;
                this.f = i4;
                arrayList.add(2);
                this.c = this.n;
                for (int i5 = 0; i5 < piaVar.G1.size(); i5++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, piaVar.G1.get(i5))));
                }
            }
        } else {
            ArrayList arrayList4 = piaVar.H1;
            if (arrayList4 != null) {
                if (i == 4 && !arrayList4.isEmpty()) {
                    int i6 = this.n;
                    this.n = i6 + 1;
                    this.f = i6;
                    arrayList.add(2);
                }
                this.c = this.n;
                for (int i7 = 0; i7 < piaVar.H1.size(); i7++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, piaVar.H1.get(i7))));
                }
            }
        }
        ArrayList arrayList5 = piaVar.I1;
        if (arrayList5 != null) {
            int i8 = this.n;
            this.h = i8;
            this.n = arrayList5.size() + i8;
        }
        f();
        if (piaVar.D1 && this.n == 0) {
            z2 = true;
        }
        if (piaVar.L1 != z2) {
            piaVar.L1 = z2;
            ValueAnimator valueAnimator = piaVar.M1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            piaVar.M1 = ofFloat;
            ofFloat.addUpdateListener(new wga(piaVar, z2, b));
            piaVar.M1.addListener(new jha(piaVar, z2, b));
            piaVar.M1.setInterpolator(c93.h);
            piaVar.M1.setDuration(100L);
            piaVar.M1.start();
            if (z2) {
                pia.C(piaVar.c0, piaVar.p0);
            }
        }
    }

    @Override // un9
    public final int b() {
        return this.n;
    }

    @Override // un9
    public final int d(int i) {
        int i2;
        pia piaVar = this.s;
        int i3 = piaVar.d0;
        if (i == this.e || i == this.f) {
            return 6;
        }
        if (i3 == 14) {
            ArrayList arrayList = piaVar.G1;
            if (arrayList != null && i >= (i2 = this.c) && i - i2 < arrayList.size()) {
                return 4;
            }
        } else {
            if (i > this.c && (i - r2) - 1 < piaVar.H1.size()) {
                return 5;
            }
        }
        ArrayList arrayList2 = piaVar.F1;
        if (arrayList2 == null) {
            return 3;
        }
        if (i > this.d && (i - r3) - 1 < arrayList2.size() && (i3 == 13 || ((kl9) piaVar.F1.get((i - this.d) - 1)).g != 0)) {
            return 3;
        }
        int i4 = i - this.h;
        if (i4 < 0 || i4 >= piaVar.I1.size()) {
            return 4;
        }
        return !(piaVar.I1.get(i - this.h) instanceof mia) ? 3 : 6;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        TLRPC.Document document;
        Long l;
        int i2;
        boolean contains;
        int cacheType;
        int i3;
        kl9 kl9Var;
        int cacheType2;
        int i4;
        int indexOf;
        pia piaVar = this.s;
        HashSet hashSet = piaVar.O;
        int i5 = piaVar.d0;
        int i6 = piaVar.c0;
        dha dhaVar = piaVar.m0;
        int i7 = qo9Var.f;
        View view = qo9Var.a;
        if (i7 == 6) {
            vha vhaVar = (vha) view;
            ArrayList arrayList = piaVar.I1;
            if (arrayList != null && (i4 = i - this.h) >= 0 && i4 < arrayList.size()) {
                TLRPC.Document document2 = (TLRPC.Document) piaVar.I1.get(i - this.h);
                if (document2 instanceof mia) {
                    CharSequence charSequence = ((mia) document2).a;
                    String str = piaVar.E1;
                    vhaVar.getClass();
                    if (charSequence != null && str != null && (indexOf = charSequence.toString().toLowerCase().indexOf(str.toLowerCase())) >= 0) {
                        SpannableString spannableString = new SpannableString(charSequence);
                        spannableString.setSpan(new ForegroundColorSpan(fqd.u0(fqd.Gf, vhaVar.f.d1)), indexOf, str.length() + indexOf, 33);
                        charSequence = spannableString;
                    }
                    vhaVar.a.setText(charSequence);
                    vhaVar.b(false);
                }
            } else if (i == this.e) {
                vhaVar.a(oo6.M0(2131751119, null), false);
            } else if (i5 == 14) {
                vhaVar.a(oo6.M0(2131744329, null), false);
            } else {
                vhaVar.a(oo6.M0(2131754751, null), false);
            }
            vhaVar.c.setVisibility(8);
            return;
        }
        if (i7 == 5) {
            TLRPC.Document document3 = (TLRPC.Document) piaVar.H1.get((i - this.c) - 1);
            zha zhaVar = (zha) view;
            zhaVar.a(dhaVar);
            zhaVar.f.Y(mz5.b(document3), "100_100_firstframe", null, null, aw3.f(document3, fqd.g6, 0.2f, null), 0L, "tgs", document3, 0);
            zhaVar.S = true;
            zhaVar.d = document3;
            zhaVar.e = null;
            return;
        }
        if (i7 != 4) {
            if (i7 == 3) {
                zha zhaVar2 = (zha) view;
                zhaVar2.a = false;
                zhaVar2.c = i;
                zhaVar2.setPadding(an.M(1.0f), an.M(1.0f), an.M(1.0f), an.M(1.0f));
                zhaVar2.setDrawable(null);
                ArrayList arrayList2 = piaVar.F1;
                if (arrayList2 == null || i < 0 || i >= arrayList2.size()) {
                    ArrayList arrayList3 = piaVar.I1;
                    if (arrayList3 != null && (i2 = i - this.h) >= 0 && i2 < arrayList3.size()) {
                        document = (TLRPC.Document) piaVar.I1.get(i - this.h);
                        if (!(document instanceof mia)) {
                            l = null;
                        }
                    }
                    document = null;
                    l = null;
                } else {
                    kl9 kl9Var2 = (kl9) piaVar.F1.get(i);
                    zhaVar2.x = kl9Var2;
                    long j = kl9Var2.g;
                    if (j == 0) {
                        boolean contains2 = piaVar.N.contains(kl9Var2);
                        zhaVar2.y = true;
                        zhaVar2.setDrawable(o24.g(kl9Var2.f));
                        zhaVar2.d(contains2, false);
                        return;
                    }
                    l = Long.valueOf(j);
                    if (i5 == 14 && !aee.h(i6).p() && kl9Var2.b && kl9Var2.d) {
                        zhaVar2.b();
                        zhaVar2.L.setVisibility(0);
                    } else {
                        yha yhaVar = zhaVar2.L;
                        if (yhaVar != null) {
                            yhaVar.setVisibility(4);
                        }
                    }
                    document = null;
                }
                if (l == null && document == null) {
                    contains = false;
                } else {
                    if (document != null) {
                        zhaVar2.e = new ao(document, (Paint.FontMetricsInt) null);
                        zhaVar2.d = document;
                        contains = hashSet.contains(Long.valueOf(document.id));
                    } else {
                        ao aoVar = new ao(l.longValue(), (Paint.FontMetricsInt) null);
                        zhaVar2.e = aoVar;
                        zhaVar2.d = aoVar.document;
                        contains = hashSet.contains(l);
                    }
                    pn pnVar = (pn) dhaVar.m3.get(zhaVar2.e.getDocumentId());
                    if (pnVar == null) {
                        cacheType = piaVar.getCacheType();
                        pnVar = pn.m(i6, zhaVar2.e.getDocumentId(), null, cacheType);
                        dhaVar.m3.put(zhaVar2.e.getDocumentId(), pnVar);
                    }
                    zhaVar2.setDrawable(pnVar);
                }
                zhaVar2.d(contains, false);
                return;
            }
            return;
        }
        zha zhaVar3 = (zha) view;
        zhaVar3.c = i;
        ImageReceiver imageReceiver = zhaVar3.h;
        ArrayList arrayList4 = piaVar.F1;
        if (arrayList4 == null || i < 0 || i >= arrayList4.size()) {
            ArrayList arrayList5 = piaVar.G1;
            if (arrayList5 == null || i < (i3 = this.c) || i - i3 >= arrayList5.size()) {
                return;
            } else {
                kl9Var = (kl9) piaVar.G1.get(i - this.c);
            }
        } else {
            kl9Var = (kl9) piaVar.F1.get(i);
        }
        if (zhaVar3.f == null) {
            ImageReceiver imageReceiver2 = new ImageReceiver(zhaVar3);
            zhaVar3.f = imageReceiver2;
            imageReceiver2.l0(7);
            zhaVar3.f.H();
        }
        zhaVar3.f.o0(dhaVar);
        zhaVar3.x = kl9Var;
        zhaVar3.y = false;
        zhaVar3.d(piaVar.N.contains(kl9Var), false);
        zhaVar3.b = false;
        zhaVar3.invalidate();
        if (i5 == 13) {
            zhaVar3.setDrawable(o24.g(kl9Var.f));
        } else if (kl9Var.b || kl9Var.f == null) {
            zhaVar3.r = false;
            zhaVar3.e = new ao(kl9Var.g, (Paint.FontMetricsInt) null);
            zhaVar3.d = null;
            zhaVar3.f.f();
            imageReceiver.f();
            pn pnVar2 = (pn) dhaVar.m3.get(zhaVar3.e.getDocumentId());
            if (pnVar2 == null) {
                cacheType2 = piaVar.getCacheType();
                pnVar2 = pn.m(i6, zhaVar3.e.getDocumentId(), null, cacheType2);
                dhaVar.m3.put(zhaVar3.e.getDocumentId(), pnVar2);
            }
            zhaVar3.setDrawable(pnVar2);
        } else {
            zhaVar3.r = true;
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) c57.e0(i6).r.get(kl9Var.f);
            if (tL_availableReaction != null) {
                czb f = aw3.f(tL_availableReaction.activate_animation, fqd.g6, 0.2f, null);
                boolean e = gl6.e(8200);
                ImageReceiver imageReceiver3 = zhaVar3.f;
                TLRPC.Document document4 = tL_availableReaction.select_animation;
                if (e) {
                    kl9 kl9Var3 = kl9Var;
                    imageReceiver3.X(mz5.b(document4), "60_60_pcache", mz5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", kl9Var3, 0);
                    kl9Var = kl9Var3;
                } else {
                    imageReceiver3.Y(mz5.b(document4), "60_60_firstframe", null, null, f, 0L, "tgs", kl9Var, 0);
                }
                c57.e0(i6);
                c57.p1(imageReceiver, mz5.b(tL_availableReaction.around_animation), gl9.a());
            } else {
                zhaVar3.f.f();
                imageReceiver.f();
            }
            zhaVar3.e = null;
            zhaVar3.d = null;
            zhaVar3.setDrawable(null);
            yha yhaVar2 = zhaVar3.L;
            if (yhaVar2 != null) {
                yhaVar2.setVisibility(8);
                zhaVar3.L.setImageReceiver(null);
            }
            if (tL_availableReaction == null && kl9Var.b) {
                zhaVar3.setDrawable(o24.g(kl9Var.f));
            }
        }
        if (!aee.h(i6).p() && i5 == 14 && kl9Var.b && kl9Var.d) {
            zhaVar3.b();
            zhaVar3.L.setVisibility(0);
            zhaVar3.setEmojicon(null);
            return;
        }
        if (kl9Var.e) {
            zhaVar3.setEmojicon(kl9Var.f);
        } else {
            zhaVar3.setEmojicon(null);
        }
        yha yhaVar3 = zhaVar3.L;
        if (yhaVar3 != null) {
            yhaVar3.setVisibility(4);
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View zhaVar;
        ValueAnimator valueAnimator;
        pia piaVar = this.s;
        if (i == 6) {
            zhaVar = new vha(piaVar, piaVar.getContext(), piaVar.d0 == 6);
        } else if (i == 7) {
            zhaVar = new fa2(piaVar.getContext(), (byte) 25);
            zhaVar.setTag("searchbox");
        } else {
            zhaVar = new zha(piaVar, piaVar.getContext());
        }
        if (piaVar.a0 || ((valueAnimator = piaVar.Z1) != null && valueAnimator.isRunning())) {
            zhaVar.setScaleX(0.0f);
            zhaVar.setScaleY(0.0f);
        }
        return new zm9(zhaVar);
    }
}
