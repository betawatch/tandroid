package org.telegram.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class y extends qb9 {
    public final /* synthetic */ PremiumPreviewFragment c;

    public y(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        return i == 1 || i == 8;
    }

    @Override // vb9
    public final int b() {
        return this.c.h;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean] */
    @Override // vb9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        if (i >= premiumPreviewFragment.n && i < premiumPreviewFragment.r) {
            return 1;
        }
        if (i >= premiumPreviewFragment.w && i < premiumPreviewFragment.x) {
            return 1;
        }
        if (i == 0) {
            return 4;
        }
        if (i == premiumPreviewFragment.y || i == premiumPreviewFragment.H || i == premiumPreviewFragment.I || i == premiumPreviewFragment.L) {
            return 5;
        }
        if (i == premiumPreviewFragment.J) {
            return 6;
        }
        if (i == premiumPreviewFragment.s || i == premiumPreviewFragment.K) {
            return 7;
        }
        return i == premiumPreviewFragment.showAdsRow ? 8 : 0;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        String str;
        View view = rc9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        boolean z = premiumPreviewFragment.l0;
        ?? r2 = premiumPreviewFragment.n;
        if (i >= r2 && i < premiumPreviewFragment.r) {
            ((hq8) view).a((ar8) premiumPreviewFragment.b.get(i - (r2 == true ? 1 : 0)), i != premiumPreviewFragment.r - 1);
            return;
        }
        int i2 = premiumPreviewFragment.w;
        if (i >= i2 && i < premiumPreviewFragment.x) {
            ((hq8) view).a((ar8) premiumPreviewFragment.c.get(i - i2), i != premiumPreviewFragment.x - 1);
            return;
        }
        if (i == premiumPreviewFragment.y) {
            hse hseVar = (hse) view;
            hseVar.setText("");
            hseVar.setFixedSize(12);
            return;
        }
        if (i != premiumPreviewFragment.H && i != premiumPreviewFragment.I && i != premiumPreviewFragment.L) {
            if (i == premiumPreviewFragment.s) {
                ((xi5) view).setText(rf6.M0(2131746527, null));
                return;
            }
            if (i == premiumPreviewFragment.K) {
                ((xi5) view).setText(rf6.M0(2131744873, null));
                return;
            }
            if (i == premiumPreviewFragment.showAdsRow) {
                t8d c2 = premiumPreviewFragment.getMessagesController().c2(premiumPreviewFragment.getUserConfig().e());
                rre rreVar = (rre) view;
                String M0 = rf6.M0(2131744875, null);
                if (c2 != null && !c2.sponsored_enabled) {
                    r3 = false;
                }
                rreVar.l(M0, r3, false);
                return;
            }
            return;
        }
        hse hseVar2 = (hse) view;
        if (!z) {
            hseVar2.setTextColor(ave.q1(0.75f, -1));
            hseVar2.getTextView().setLinkTextColor(-1);
            hseVar2.setLinkTextRippleColor(Integer.valueOf(ave.q1(0.15f, -1)));
        }
        hseVar2.setFixedSize(0);
        if (i == premiumPreviewFragment.L) {
            hseVar2.setText(pm.I2(pm.S2(rf6.M0(2131744874, null), -1, 0, new ke8(this, (byte) 23), null), true));
            return;
        }
        if (i == premiumPreviewFragment.H) {
            if (premiumPreviewFragment.k0) {
                hseVar2.setText(rf6.M0(2131746526, null));
                return;
            }
            gkd gkdVar = premiumPreviewFragment.getMediaDataController().H;
            if (gkdVar != null) {
                SpannableString spannableString = new SpannableString(gkdVar.status_text);
                cw6.j(gkdVar.status_entities, gkdVar.status_text, spannableString, -1);
                for (rte rteVar : (rte[]) spannableString.getSpans(0, spannableString.length(), rte.class)) {
                    qte qteVar = rteVar.b;
                    fec fecVar = qteVar.d;
                    if (fecVar != null) {
                        String str2 = gkdVar.status_text;
                        int i3 = fecVar.offset;
                        str = TextUtils.substring(str2, i3, fecVar.length + i3);
                    } else {
                        str = null;
                    }
                    fec fecVar2 = qteVar.d;
                    if (fecVar2 instanceof kec) {
                        spannableString.setSpan(new bff(str, 0, qteVar), qteVar.b, qteVar.c, 33);
                    } else if ((fecVar2 instanceof tec) || (fecVar2 instanceof vec) || (fecVar2 instanceof lec)) {
                        spannableString.setSpan(new eff(str, qteVar), qteVar.b, qteVar.c, 33);
                    } else if (fecVar2 instanceof rec) {
                        spannableString.setSpan(new gff(c50.i("mailto:", str), qteVar), qteVar.b, qteVar.c, 33);
                    } else if (fecVar2 instanceof ffc) {
                        if (str.toLowerCase().contains("://")) {
                            spannableString.setSpan(new cff(str, qteVar), qteVar.b, qteVar.c, 33);
                        } else {
                            spannableString.setSpan(new cff("http://".concat(str), qteVar), qteVar.b, qteVar.c, 33);
                        }
                    } else if (fecVar2 instanceof hec) {
                        spannableString.setSpan(new eff(c50.i("card:", str), qteVar), qteVar.b, qteVar.c, 33);
                    } else if (fecVar2 instanceof xec) {
                        String i4 = oc8.i(str, false);
                        if (str.startsWith("+")) {
                            i4 = c50.i("+", i4);
                        }
                        spannableString.setSpan(new cff(c50.i("tel:", i4), qteVar), qteVar.b, qteVar.c, 33);
                    } else if (fecVar2 instanceof bfc) {
                        gff gffVar = new gff(qteVar.d.url, qteVar);
                        gffVar.b = true;
                        spannableString.setSpan(gffVar, qteVar.b, qteVar.c, 33);
                        if (!z) {
                            spannableString.setSpan(new xef(pm.o()), qteVar.b, qteVar.c, 33);
                        }
                    } else if (fecVar2 instanceof wec) {
                        spannableString.setSpan(new hff(String.valueOf(((wec) qteVar.d).user_id), 0, qteVar), qteVar.b, qteVar.c, 33);
                    } else if (fecVar2 instanceof gec) {
                        spannableString.setSpan(new hff(String.valueOf(((gec) qteVar.d).user_id.user_id), 0, qteVar), qteVar.b, qteVar.c, 33);
                    } else if ((qteVar.a & 4) != 0) {
                        spannableString.setSpan(new dff(spannableString, qteVar.b, qteVar.c, (byte) 0, qteVar), qteVar.b, qteVar.c, 33);
                    } else {
                        spannableString.setSpan(new rte(qteVar, 0), qteVar.b, qteVar.c, 33);
                    }
                    if ((qteVar.a & 256) != 0) {
                        spannableString.setSpan(new rte(qteVar, 0), qteVar.b, qteVar.c, 33);
                    }
                }
                hseVar2.setText(spannableString);
            }
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View rq8Var;
        View igaVar;
        wue wueVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                rq8Var = new rq8(this, context);
                break;
            case 2:
                igaVar = new iga(context, 0, 0);
                rq8Var = igaVar;
                break;
            case 3:
            default:
                rq8Var = new ti8((byte) 1, context, this);
                rq8Var.setTag(-33024);
                break;
            case 4:
                igaVar = new t1(context, (byte) 0);
                rq8Var = igaVar;
                break;
            case 5:
                rq8Var = new hse(context);
                break;
            case 6:
                rq8Var = new View(context);
                rq8Var.setTag(-33024);
                break;
            case 7:
                rq8Var = new xi5(context);
                break;
            case 8:
                wueVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                rq8Var = new rre(23, wueVar, context, false, true);
                break;
        }
        return zo6.j(rq8Var, rq8Var, -1, -2);
    }
}
