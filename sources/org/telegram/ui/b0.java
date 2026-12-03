package org.telegram.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class b0 extends kc9 {
    public final /* synthetic */ PremiumPreviewFragment c;

    public b0(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        return i == 1 || i == 8;
    }

    @Override // rc9
    public final int b() {
        return this.c.h;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean] */
    @Override // rc9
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
    @Override // rc9
    public final void t(od9 od9Var, int i) {
        String str;
        View view = od9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        boolean z = premiumPreviewFragment.i0;
        ?? r2 = premiumPreviewFragment.n;
        if (i >= r2 && i < premiumPreviewFragment.r) {
            ((dq8) view).a((yq8) premiumPreviewFragment.b.get(i - (r2 == true ? 1 : 0)), i != premiumPreviewFragment.r - 1);
            return;
        }
        int i2 = premiumPreviewFragment.w;
        if (i >= i2 && i < premiumPreviewFragment.x) {
            ((dq8) view).a((yq8) premiumPreviewFragment.c.get(i - i2), i != premiumPreviewFragment.x - 1);
            return;
        }
        if (i == premiumPreviewFragment.y) {
            frb frbVar = (frb) view;
            frbVar.setText("");
            frbVar.setFixedSize(12);
            return;
        }
        if (i != premiumPreviewFragment.E && i != premiumPreviewFragment.F && i != premiumPreviewFragment.I) {
            if (i == premiumPreviewFragment.s) {
                ((fj5) view).setText(of6.M0(2131746710, null));
                return;
            }
            if (i == premiumPreviewFragment.H) {
                ((fj5) view).setText(of6.M0(2131745065, null));
                return;
            }
            if (i == premiumPreviewFragment.showAdsRow) {
                TLRPC.UserFull Y1 = premiumPreviewFragment.getMessagesController().Y1(premiumPreviewFragment.getUserConfig().e());
                pqb pqbVar = (pqb) view;
                String M0 = of6.M0(2131745067, null);
                if (Y1 != null && !Y1.sponsored_enabled) {
                    r3 = false;
                }
                pqbVar.l(M0, r3, false);
                return;
            }
            return;
        }
        frb frbVar2 = (frb) view;
        if (!z) {
            frbVar2.setTextColor(wtb.p1(0.75f, -1));
            frbVar2.getTextView().setLinkTextColor(-1);
            frbVar2.setLinkTextRippleColor(Integer.valueOf(wtb.p1(0.15f, -1)));
        }
        frbVar2.setFixedSize(0);
        if (i == premiumPreviewFragment.I) {
            frbVar2.setText(ol.E2(ol.O2(of6.M0(2131745066, null), -1, 0, new qj8(this, (byte) 6), null), true));
            return;
        }
        if (i == premiumPreviewFragment.E) {
            if (premiumPreviewFragment.h0) {
                frbVar2.setText(of6.M0(2131746709, null));
                return;
            }
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = premiumPreviewFragment.getMediaDataController().E;
            if (tL_help_premiumPromo != null) {
                SpannableString spannableString = new SpannableString(tL_help_premiumPromo.status_text);
                gw6.h(tL_help_premiumPromo.status_entities, tL_help_premiumPromo.status_text, spannableString, -1);
                for (psb psbVar : (psb[]) spannableString.getSpans(0, spannableString.length(), psb.class)) {
                    osb osbVar = psbVar.b;
                    TLRPC.MessageEntity messageEntity = osbVar.d;
                    if (messageEntity != null) {
                        String str2 = tL_help_premiumPromo.status_text;
                        int i3 = messageEntity.offset;
                        str = TextUtils.substring(str2, i3, messageEntity.length + i3);
                    } else {
                        str = null;
                    }
                    TLRPC.MessageEntity messageEntity2 = osbVar.d;
                    if (messageEntity2 instanceof TLRPC.TL_messageEntityBotCommand) {
                        spannableString.setSpan(new cec(str, 0, osbVar), osbVar.b, osbVar.c, 33);
                    } else if ((messageEntity2 instanceof TLRPC.TL_messageEntityHashtag) || (messageEntity2 instanceof TLRPC.TL_messageEntityMention) || (messageEntity2 instanceof TLRPC.TL_messageEntityCashtag)) {
                        spannableString.setSpan(new fec(str, osbVar), osbVar.b, osbVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityEmail) {
                        spannableString.setSpan(new hec(z00.i("mailto:", str), osbVar), osbVar.b, osbVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) {
                        if (str.toLowerCase().contains("://")) {
                            spannableString.setSpan(new dec(str, osbVar), osbVar.b, osbVar.c, 33);
                        } else {
                            spannableString.setSpan(new dec("http://".concat(str), osbVar), osbVar.b, osbVar.c, 33);
                        }
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBankCard) {
                        spannableString.setSpan(new fec(z00.i("card:", str), osbVar), osbVar.b, osbVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityPhone) {
                        String i4 = ec8.i(str, false);
                        if (str.startsWith("+")) {
                            i4 = z00.i("+", i4);
                        }
                        spannableString.setSpan(new dec(z00.i("tel:", i4), osbVar), osbVar.b, osbVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                        hec hecVar = new hec(osbVar.d.url, osbVar);
                        hecVar.b = true;
                        spannableString.setSpan(hecVar, osbVar.b, osbVar.c, 33);
                        if (!z) {
                            spannableString.setSpan(new ydc(ol.o()), osbVar.b, osbVar.c, 33);
                        }
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                        spannableString.setSpan(new iec(String.valueOf(((TLRPC.TL_messageEntityMentionName) osbVar.d).user_id), 0, osbVar), osbVar.b, osbVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                        spannableString.setSpan(new iec(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) osbVar.d).user_id.user_id), 0, osbVar), osbVar.b, osbVar.c, 33);
                    } else if ((osbVar.a & 4) != 0) {
                        spannableString.setSpan(new eec(spannableString, osbVar.b, osbVar.c, (byte) 0, osbVar), osbVar.b, osbVar.c, 33);
                    } else {
                        spannableString.setSpan(new psb(osbVar, 0), osbVar.b, osbVar.c, 33);
                    }
                    if ((osbVar.a & 256) != 0) {
                        spannableString.setSpan(new psb(osbVar, 0), osbVar.b, osbVar.c, 33);
                    }
                }
                frbVar2.setText(spannableString);
            }
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View oq8Var;
        View eiaVar;
        rtb rtbVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                oq8Var = new oq8(this, context);
                break;
            case 2:
                eiaVar = new eia(context, 0, 0);
                oq8Var = eiaVar;
                break;
            case 3:
            default:
                oq8Var = new tb((byte) 29, context, this);
                oq8Var.setTag(-33024);
                break;
            case 4:
                eiaVar = new u1(context, (byte) 0);
                oq8Var = eiaVar;
                break;
            case 5:
                oq8Var = new frb(context);
                break;
            case 6:
                oq8Var = new View(context);
                oq8Var.setTag(-33024);
                break;
            case 7:
                oq8Var = new fj5(context);
                break;
            case 8:
                rtbVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                oq8Var = new pqb(23, rtbVar, context, false, true);
                break;
        }
        return my6.h(oq8Var, oq8Var, -1, -2);
    }
}
