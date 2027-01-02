package org.telegram.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y extends z79 {
    public final /* synthetic */ PremiumPreviewFragment c;

    public y(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        int i = z89Var.f;
        return i == 1 || i == 8;
    }

    @Override // d89
    public final int b() {
        return this.c.h;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean] */
    @Override // d89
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
    @Override // d89
    public final void t(z89 z89Var, int i) {
        String str;
        View view = z89Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        boolean z = premiumPreviewFragment.l0;
        ?? r2 = premiumPreviewFragment.n;
        if (i >= r2 && i < premiumPreviewFragment.r) {
            ((hn8) view).a((zn8) premiumPreviewFragment.b.get(i - (r2 == true ? 1 : 0)), i != premiumPreviewFragment.r - 1);
            return;
        }
        int i2 = premiumPreviewFragment.w;
        if (i >= i2 && i < premiumPreviewFragment.x) {
            ((hn8) view).a((zn8) premiumPreviewFragment.c.get(i - i2), i != premiumPreviewFragment.x - 1);
            return;
        }
        if (i == premiumPreviewFragment.y) {
            mse mseVar = (mse) view;
            mseVar.setText("");
            mseVar.setFixedSize(12);
            return;
        }
        if (i != premiumPreviewFragment.H && i != premiumPreviewFragment.I && i != premiumPreviewFragment.L) {
            if (i == premiumPreviewFragment.s) {
                ((bh5) view).setText(md6.M0(2131746527, null));
                return;
            }
            if (i == premiumPreviewFragment.K) {
                ((bh5) view).setText(md6.M0(2131744873, null));
                return;
            }
            if (i == premiumPreviewFragment.showAdsRow) {
                x8d c2 = premiumPreviewFragment.getMessagesController().c2(premiumPreviewFragment.getUserConfig().e());
                wre wreVar = (wre) view;
                String M0 = md6.M0(2131744875, null);
                if (c2 != null && !c2.sponsored_enabled) {
                    r3 = false;
                }
                wreVar.l(M0, r3, false);
                return;
            }
            return;
        }
        mse mseVar2 = (mse) view;
        if (!z) {
            mseVar2.setTextColor(eve.q1(0.75f, -1));
            mseVar2.getTextView().setLinkTextColor(-1);
            mseVar2.setLinkTextRippleColor(Integer.valueOf(eve.q1(0.15f, -1)));
        }
        mseVar2.setFixedSize(0);
        if (i == premiumPreviewFragment.L) {
            mseVar2.setText(pm.I2(pm.S2(md6.M0(2131744874, null), -1, 0, new rb8(this, (byte) 22), null), true));
            return;
        }
        if (i == premiumPreviewFragment.H) {
            if (premiumPreviewFragment.k0) {
                mseVar2.setText(md6.M0(2131746526, null));
                return;
            }
            kkd kkdVar = premiumPreviewFragment.getMediaDataController().H;
            if (kkdVar != null) {
                SpannableString spannableString = new SpannableString(kkdVar.status_text);
                ut6.j(kkdVar.status_entities, kkdVar.status_text, spannableString, -1);
                for (vte vteVar : (vte[]) spannableString.getSpans(0, spannableString.length(), vte.class)) {
                    ute uteVar = vteVar.b;
                    wcc wccVar = uteVar.d;
                    if (wccVar != null) {
                        String str2 = kkdVar.status_text;
                        int i3 = wccVar.offset;
                        str = TextUtils.substring(str2, i3, wccVar.length + i3);
                    } else {
                        str = null;
                    }
                    wcc wccVar2 = uteVar.d;
                    if (wccVar2 instanceof cdc) {
                        spannableString.setSpan(new aff(str, 0, uteVar), uteVar.b, uteVar.c, 33);
                    } else if ((wccVar2 instanceof ldc) || (wccVar2 instanceof ndc) || (wccVar2 instanceof ddc)) {
                        spannableString.setSpan(new dff(str, uteVar), uteVar.b, uteVar.c, 33);
                    } else if (wccVar2 instanceof jdc) {
                        spannableString.setSpan(new fff(b50.i("mailto:", str), uteVar), uteVar.b, uteVar.c, 33);
                    } else if (wccVar2 instanceof ydc) {
                        if (str.toLowerCase().contains("://")) {
                            spannableString.setSpan(new bff(str, uteVar), uteVar.b, uteVar.c, 33);
                        } else {
                            spannableString.setSpan(new bff("http://".concat(str), uteVar), uteVar.b, uteVar.c, 33);
                        }
                    } else if (wccVar2 instanceof ycc) {
                        spannableString.setSpan(new dff(b50.i("card:", str), uteVar), uteVar.b, uteVar.c, 33);
                    } else if (wccVar2 instanceof qdc) {
                        String i4 = x98.i(str, false);
                        if (str.startsWith("+")) {
                            i4 = b50.i("+", i4);
                        }
                        spannableString.setSpan(new bff(b50.i("tel:", i4), uteVar), uteVar.b, uteVar.c, 33);
                    } else if (wccVar2 instanceof udc) {
                        fff fffVar = new fff(uteVar.d.url, uteVar);
                        fffVar.b = true;
                        spannableString.setSpan(fffVar, uteVar.b, uteVar.c, 33);
                        if (!z) {
                            spannableString.setSpan(new wef(pm.o()), uteVar.b, uteVar.c, 33);
                        }
                    } else if (wccVar2 instanceof odc) {
                        spannableString.setSpan(new gff(String.valueOf(((odc) uteVar.d).user_id), 0, uteVar), uteVar.b, uteVar.c, 33);
                    } else if (wccVar2 instanceof xcc) {
                        spannableString.setSpan(new gff(String.valueOf(((xcc) uteVar.d).user_id.user_id), 0, uteVar), uteVar.b, uteVar.c, 33);
                    } else if ((uteVar.a & 4) != 0) {
                        spannableString.setSpan(new cff(spannableString, uteVar.b, uteVar.c, (byte) 0, uteVar), uteVar.b, uteVar.c, 33);
                    } else {
                        spannableString.setSpan(new vte(uteVar, 0), uteVar.b, uteVar.c, 33);
                    }
                    if ((uteVar.a & 256) != 0) {
                        spannableString.setSpan(new vte(uteVar, 0), uteVar.b, uteVar.c, 33);
                    }
                }
                mseVar2.setText(spannableString);
            }
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View rn8Var;
        View ubaVar;
        ave aveVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                rn8Var = new rn8(this, context);
                break;
            case 2:
                ubaVar = new uba(context, 0, 0);
                rn8Var = ubaVar;
                break;
            case 3:
            default:
                rn8Var = new zf8((byte) 1, context, this);
                rn8Var.setTag(-33024);
                break;
            case 4:
                ubaVar = new t1(context, (byte) 0);
                rn8Var = ubaVar;
                break;
            case 5:
                rn8Var = new mse(context);
                break;
            case 6:
                rn8Var = new View(context);
                rn8Var.setTag(-33024);
                break;
            case 7:
                rn8Var = new bh5(context);
                break;
            case 8:
                aveVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                rn8Var = new wre(23, aveVar, context, false, true);
                break;
        }
        return tm6.k(rn8Var, rn8Var, -1, -2);
    }
}
