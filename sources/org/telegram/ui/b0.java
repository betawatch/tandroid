package org.telegram.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class b0 extends to9 {
    public final /* synthetic */ PremiumPreviewFragment c;

    public b0(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        return i == 1 || i == 8;
    }

    @Override // zo9
    public final int b() {
        return this.c.h;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean] */
    @Override // zo9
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
    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        String str;
        View view = vp9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        boolean z = premiumPreviewFragment.l0;
        ?? r2 = premiumPreviewFragment.n;
        if (i >= r2 && i < premiumPreviewFragment.r) {
            ((a29) view).a((w29) premiumPreviewFragment.b.get(i - (r2 == true ? 1 : 0)), i != premiumPreviewFragment.r - 1);
            return;
        }
        int i2 = premiumPreviewFragment.w;
        if (i >= i2 && i < premiumPreviewFragment.x) {
            ((a29) view).a((w29) premiumPreviewFragment.c.get(i - i2), i != premiumPreviewFragment.x - 1);
            return;
        }
        if (i == premiumPreviewFragment.y) {
            s5c s5cVar = (s5c) view;
            s5cVar.setText("");
            s5cVar.setFixedSize(12);
            return;
        }
        if (i != premiumPreviewFragment.H && i != premiumPreviewFragment.I && i != premiumPreviewFragment.L) {
            if (i == premiumPreviewFragment.s) {
                ((xr5) view).setText(xo6.M0(2131746557, null));
                return;
            }
            if (i == premiumPreviewFragment.K) {
                ((xr5) view).setText(xo6.M0(2131744903, null));
                return;
            }
            if (i == premiumPreviewFragment.showAdsRow) {
                TLRPC.UserFull b2 = premiumPreviewFragment.getMessagesController().b2(premiumPreviewFragment.getUserConfig().e());
                c5c c5cVar = (c5c) view;
                String M0 = xo6.M0(2131744905, null);
                if (b2 != null && !b2.sponsored_enabled) {
                    r3 = false;
                }
                c5cVar.l(M0, r3, false);
                return;
            }
            return;
        }
        s5c s5cVar2 = (s5c) view;
        if (!z) {
            s5cVar2.setTextColor(l8c.q1(0.75f, -1));
            s5cVar2.getTextView().setLinkTextColor(-1);
            s5cVar2.setLinkTextRippleColor(Integer.valueOf(l8c.q1(0.15f, -1)));
        }
        s5cVar2.setFixedSize(0);
        if (i == premiumPreviewFragment.L) {
            s5cVar2.setText(cn.H2(cn.R2(xo6.M0(2131744904, null), -1, 0, new aq8(this, (byte) 22), null), true));
            return;
        }
        if (i == premiumPreviewFragment.H) {
            if (premiumPreviewFragment.k0) {
                s5cVar2.setText(xo6.M0(2131746556, null));
                return;
            }
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = premiumPreviewFragment.getMediaDataController().H;
            if (tL_help_premiumPromo != null) {
                SpannableString spannableString = new SpannableString(tL_help_premiumPromo.status_text);
                x57.i(tL_help_premiumPromo.status_entities, tL_help_premiumPromo.status_text, spannableString, -1);
                for (d7c d7cVar : (d7c[]) spannableString.getSpans(0, spannableString.length(), d7c.class)) {
                    c7c c7cVar = d7cVar.b;
                    TLRPC.MessageEntity messageEntity = c7cVar.d;
                    if (messageEntity != null) {
                        String str2 = tL_help_premiumPromo.status_text;
                        int i3 = messageEntity.offset;
                        str = TextUtils.substring(str2, i3, messageEntity.length + i3);
                    } else {
                        str = null;
                    }
                    TLRPC.MessageEntity messageEntity2 = c7cVar.d;
                    if (messageEntity2 instanceof TLRPC.TL_messageEntityBotCommand) {
                        spannableString.setSpan(new itc(str, 0, c7cVar), c7cVar.b, c7cVar.c, 33);
                    } else if ((messageEntity2 instanceof TLRPC.TL_messageEntityHashtag) || (messageEntity2 instanceof TLRPC.TL_messageEntityMention) || (messageEntity2 instanceof TLRPC.TL_messageEntityCashtag)) {
                        spannableString.setSpan(new ltc(str, c7cVar), c7cVar.b, c7cVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityEmail) {
                        spannableString.setSpan(new ntc(y50.i("mailto:", str), c7cVar), c7cVar.b, c7cVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) {
                        if (str.toLowerCase().contains("://")) {
                            spannableString.setSpan(new jtc(str, c7cVar), c7cVar.b, c7cVar.c, 33);
                        } else {
                            spannableString.setSpan(new jtc("http://".concat(str), c7cVar), c7cVar.b, c7cVar.c, 33);
                        }
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBankCard) {
                        spannableString.setSpan(new ltc(y50.i("card:", str), c7cVar), c7cVar.b, c7cVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityPhone) {
                        String i4 = ao8.i(str, false);
                        if (str.startsWith("+")) {
                            i4 = y50.i("+", i4);
                        }
                        spannableString.setSpan(new jtc(y50.i("tel:", i4), c7cVar), c7cVar.b, c7cVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                        ntc ntcVar = new ntc(c7cVar.d.url, c7cVar);
                        ntcVar.b = true;
                        spannableString.setSpan(ntcVar, c7cVar.b, c7cVar.c, 33);
                        if (!z) {
                            spannableString.setSpan(new etc(cn.o()), c7cVar.b, c7cVar.c, 33);
                        }
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                        spannableString.setSpan(new otc(String.valueOf(((TLRPC.TL_messageEntityMentionName) c7cVar.d).user_id), 0, c7cVar), c7cVar.b, c7cVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                        spannableString.setSpan(new otc(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) c7cVar.d).user_id.user_id), 0, c7cVar), c7cVar.b, c7cVar.c, 33);
                    } else if ((c7cVar.a & 4) != 0) {
                        spannableString.setSpan(new ktc(spannableString, c7cVar.b, c7cVar.c, (byte) 0, c7cVar), c7cVar.b, c7cVar.c, 33);
                    } else {
                        spannableString.setSpan(new d7c(c7cVar, 0), c7cVar.b, c7cVar.c, 33);
                    }
                    if ((c7cVar.a & 256) != 0) {
                        spannableString.setSpan(new d7c(c7cVar, 0), c7cVar.b, c7cVar.c, 33);
                    }
                }
                s5cVar2.setText(spannableString);
            }
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View m29Var;
        View qvaVar;
        h8c h8cVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                m29Var = new m29(this, context);
                break;
            case 2:
                qvaVar = new qva(context, 0, 0);
                m29Var = qvaVar;
                break;
            case 3:
            default:
                m29Var = new wb((byte) 29, context, this);
                m29Var.setTag(-33024);
                break;
            case 4:
                qvaVar = new t1(context, (byte) 0);
                m29Var = qvaVar;
                break;
            case 5:
                m29Var = new s5c(context);
                break;
            case 6:
                m29Var = new View(context);
                m29Var.setTag(-33024);
                break;
            case 7:
                m29Var = new xr5(context);
                break;
            case 8:
                h8cVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                m29Var = new c5c(23, h8cVar, context, false, true);
                break;
        }
        return yz6.g(m29Var, m29Var, -1, -2);
    }
}
