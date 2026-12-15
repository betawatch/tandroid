package org.telegram.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class b0 extends dg9 {
    public final /* synthetic */ PremiumPreviewFragment c;

    public b0(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        return i == 1 || i == 8;
    }

    @Override // jg9
    public final int b() {
        return this.c.h;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean] */
    @Override // jg9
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
        if (i == premiumPreviewFragment.y || i == premiumPreviewFragment.E || i == premiumPreviewFragment.F || i == premiumPreviewFragment.I) {
            return 5;
        }
        if (i == premiumPreviewFragment.G) {
            return 6;
        }
        if (i == premiumPreviewFragment.s || i == premiumPreviewFragment.H) {
            return 7;
        }
        return i == premiumPreviewFragment.showAdsRow ? 8 : 0;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        String str;
        View view = fh9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        boolean z = premiumPreviewFragment.i0;
        ?? r2 = premiumPreviewFragment.n;
        if (i >= r2 && i < premiumPreviewFragment.r) {
            ((tt8) view).a((ou8) premiumPreviewFragment.b.get(i - (r2 == true ? 1 : 0)), i != premiumPreviewFragment.r - 1);
            return;
        }
        int i2 = premiumPreviewFragment.w;
        if (i >= i2 && i < premiumPreviewFragment.x) {
            ((tt8) view).a((ou8) premiumPreviewFragment.c.get(i - i2), i != premiumPreviewFragment.x - 1);
            return;
        }
        if (i == premiumPreviewFragment.y) {
            ovb ovbVar = (ovb) view;
            ovbVar.setText("");
            ovbVar.setFixedSize(12);
            return;
        }
        if (i != premiumPreviewFragment.E && i != premiumPreviewFragment.F && i != premiumPreviewFragment.I) {
            if (i == premiumPreviewFragment.s) {
                ((wl5) view).setText(ii6.M0(2131746638, null));
                return;
            }
            if (i == premiumPreviewFragment.H) {
                ((wl5) view).setText(ii6.M0(2131744984, null));
                return;
            }
            if (i == premiumPreviewFragment.showAdsRow) {
                TLRPC.UserFull Y1 = premiumPreviewFragment.getMessagesController().Y1(premiumPreviewFragment.getUserConfig().e());
                yub yubVar = (yub) view;
                String M0 = ii6.M0(2131744986, null);
                if (Y1 != null && !Y1.sponsored_enabled) {
                    r3 = false;
                }
                yubVar.l(M0, r3, false);
                return;
            }
            return;
        }
        ovb ovbVar2 = (ovb) view;
        if (!z) {
            ovbVar2.setTextColor(eyb.p1(0.75f, -1));
            ovbVar2.getTextView().setLinkTextColor(-1);
            ovbVar2.setLinkTextRippleColor(Integer.valueOf(eyb.p1(0.15f, -1)));
        }
        ovbVar2.setFixedSize(0);
        if (i == premiumPreviewFragment.I) {
            ovbVar2.setText(bm.G2(bm.Q2(ii6.M0(2131744985, null), -1, 0, new hl8(this, (byte) 15), null), true));
            return;
        }
        if (i == premiumPreviewFragment.E) {
            if (premiumPreviewFragment.h0) {
                ovbVar2.setText(ii6.M0(2131746637, null));
                return;
            }
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = premiumPreviewFragment.getMediaDataController().E;
            if (tL_help_premiumPromo != null) {
                SpannableString spannableString = new SpannableString(tL_help_premiumPromo.status_text);
                qy6.h(tL_help_premiumPromo.status_entities, tL_help_premiumPromo.status_text, spannableString, -1);
                for (ywb ywbVar : (ywb[]) spannableString.getSpans(0, spannableString.length(), ywb.class)) {
                    xwb xwbVar = ywbVar.b;
                    TLRPC.MessageEntity messageEntity = xwbVar.d;
                    if (messageEntity != null) {
                        String str2 = tL_help_premiumPromo.status_text;
                        int i3 = messageEntity.offset;
                        str = TextUtils.substring(str2, i3, messageEntity.length + i3);
                    } else {
                        str = null;
                    }
                    TLRPC.MessageEntity messageEntity2 = xwbVar.d;
                    if (messageEntity2 instanceof TLRPC.TL_messageEntityBotCommand) {
                        spannableString.setSpan(new jic(str, 0, xwbVar), xwbVar.b, xwbVar.c, 33);
                    } else if ((messageEntity2 instanceof TLRPC.TL_messageEntityHashtag) || (messageEntity2 instanceof TLRPC.TL_messageEntityMention) || (messageEntity2 instanceof TLRPC.TL_messageEntityCashtag)) {
                        spannableString.setSpan(new mic(str, xwbVar), xwbVar.b, xwbVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityEmail) {
                        spannableString.setSpan(new oic(o40.j("mailto:", str), xwbVar), xwbVar.b, xwbVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) {
                        if (str.toLowerCase().contains("://")) {
                            spannableString.setSpan(new kic(str, xwbVar), xwbVar.b, xwbVar.c, 33);
                        } else {
                            spannableString.setSpan(new kic("http://".concat(str), xwbVar), xwbVar.b, xwbVar.c, 33);
                        }
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBankCard) {
                        spannableString.setSpan(new mic(o40.j("card:", str), xwbVar), xwbVar.b, xwbVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityPhone) {
                        String i4 = wf8.i(str, false);
                        if (str.startsWith("+")) {
                            i4 = o40.j("+", i4);
                        }
                        spannableString.setSpan(new kic(o40.j("tel:", i4), xwbVar), xwbVar.b, xwbVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                        oic oicVar = new oic(xwbVar.d.url, xwbVar);
                        oicVar.b = true;
                        spannableString.setSpan(oicVar, xwbVar.b, xwbVar.c, 33);
                        if (!z) {
                            spannableString.setSpan(new fic(bm.o()), xwbVar.b, xwbVar.c, 33);
                        }
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                        spannableString.setSpan(new pic(String.valueOf(((TLRPC.TL_messageEntityMentionName) xwbVar.d).user_id), 0, xwbVar), xwbVar.b, xwbVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                        spannableString.setSpan(new pic(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) xwbVar.d).user_id.user_id), 0, xwbVar), xwbVar.b, xwbVar.c, 33);
                    } else if ((xwbVar.a & 4) != 0) {
                        spannableString.setSpan(new lic(spannableString, xwbVar.b, xwbVar.c, (byte) 0, xwbVar), xwbVar.b, xwbVar.c, 33);
                    } else {
                        spannableString.setSpan(new ywb(xwbVar, 0), xwbVar.b, xwbVar.c, 33);
                    }
                    if ((xwbVar.a & 256) != 0) {
                        spannableString.setSpan(new ywb(xwbVar, 0), xwbVar.b, xwbVar.c, 33);
                    }
                }
                ovbVar2.setText(spannableString);
            }
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View eu8Var;
        View amaVar;
        ayb aybVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                eu8Var = new eu8(this, context);
                break;
            case 2:
                amaVar = new ama(context, 0, 0);
                eu8Var = amaVar;
                break;
            case 3:
            default:
                eu8Var = new wb((byte) 29, context, this);
                eu8Var.setTag(-33024);
                break;
            case 4:
                amaVar = new u1(context, (byte) 0);
                eu8Var = amaVar;
                break;
            case 5:
                eu8Var = new ovb(context);
                break;
            case 6:
                eu8Var = new View(context);
                eu8Var.setTag(-33024);
                break;
            case 7:
                eu8Var = new wl5(context);
                break;
            case 8:
                aybVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                eu8Var = new yub(23, aybVar, context, false, true);
                break;
        }
        return e37.h(eu8Var, eu8Var, -1, -2);
    }
}
