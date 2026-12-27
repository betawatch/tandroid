package org.telegram.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class b0 extends on9 {
    public final /* synthetic */ PremiumPreviewFragment c;

    public b0(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        return i == 1 || i == 8;
    }

    @Override // un9
    public final int b() {
        return this.c.h;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean] */
    @Override // un9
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
    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        String str;
        View view = qo9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        boolean z = premiumPreviewFragment.l0;
        ?? r2 = premiumPreviewFragment.n;
        if (i >= r2 && i < premiumPreviewFragment.r) {
            ((x09) view).a((s19) premiumPreviewFragment.b.get(i - (r2 == true ? 1 : 0)), i != premiumPreviewFragment.r - 1);
            return;
        }
        int i2 = premiumPreviewFragment.w;
        if (i >= i2 && i < premiumPreviewFragment.x) {
            ((x09) view).a((s19) premiumPreviewFragment.c.get(i - i2), i != premiumPreviewFragment.x - 1);
            return;
        }
        if (i == premiumPreviewFragment.y) {
            ond ondVar = (ond) view;
            ondVar.setText("");
            ondVar.setFixedSize(12);
            return;
        }
        if (i != premiumPreviewFragment.H && i != premiumPreviewFragment.I && i != premiumPreviewFragment.L) {
            if (i == premiumPreviewFragment.s) {
                ((mr5) view).setText(oo6.M0(2131746560, null));
                return;
            }
            if (i == premiumPreviewFragment.K) {
                ((mr5) view).setText(oo6.M0(2131744906, null));
                return;
            }
            if (i == premiumPreviewFragment.showAdsRow) {
                TLRPC.UserFull c2 = premiumPreviewFragment.getMessagesController().c2(premiumPreviewFragment.getUserConfig().e());
                ymd ymdVar = (ymd) view;
                String M0 = oo6.M0(2131744908, null);
                if (c2 != null && !c2.sponsored_enabled) {
                    r3 = false;
                }
                ymdVar.l(M0, r3, false);
                return;
            }
            return;
        }
        ond ondVar2 = (ond) view;
        if (!z) {
            ondVar2.setTextColor(fqd.q1(0.75f, -1));
            ondVar2.getTextView().setLinkTextColor(-1);
            ondVar2.setLinkTextRippleColor(Integer.valueOf(fqd.q1(0.15f, -1)));
        }
        ondVar2.setFixedSize(0);
        if (i == premiumPreviewFragment.L) {
            ondVar2.setText(an.I2(an.S2(oo6.M0(2131744907, null), -1, 0, new vo8(this, (byte) 22), null), true));
            return;
        }
        if (i == premiumPreviewFragment.H) {
            if (premiumPreviewFragment.k0) {
                ondVar2.setText(oo6.M0(2131746559, null));
                return;
            }
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = premiumPreviewFragment.getMediaDataController().H;
            if (tL_help_premiumPromo != null) {
                SpannableString spannableString = new SpannableString(tL_help_premiumPromo.status_text);
                c57.i(tL_help_premiumPromo.status_entities, tL_help_premiumPromo.status_text, spannableString, -1);
                for (yod yodVar : (yod[]) spannableString.getSpans(0, spannableString.length(), yod.class)) {
                    xod xodVar = yodVar.b;
                    TLRPC.MessageEntity messageEntity = xodVar.d;
                    if (messageEntity != null) {
                        String str2 = tL_help_premiumPromo.status_text;
                        int i3 = messageEntity.offset;
                        str = TextUtils.substring(str2, i3, messageEntity.length + i3);
                    } else {
                        str = null;
                    }
                    TLRPC.MessageEntity messageEntity2 = xodVar.d;
                    if (messageEntity2 instanceof TLRPC.TL_messageEntityBotCommand) {
                        spannableString.setSpan(new abe(str, 0, xodVar), xodVar.b, xodVar.c, 33);
                    } else if ((messageEntity2 instanceof TLRPC.TL_messageEntityHashtag) || (messageEntity2 instanceof TLRPC.TL_messageEntityMention) || (messageEntity2 instanceof TLRPC.TL_messageEntityCashtag)) {
                        spannableString.setSpan(new dbe(str, xodVar), xodVar.b, xodVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityEmail) {
                        spannableString.setSpan(new fbe(w50.i("mailto:", str), xodVar), xodVar.b, xodVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) {
                        if (str.toLowerCase().contains("://")) {
                            spannableString.setSpan(new bbe(str, xodVar), xodVar.b, xodVar.c, 33);
                        } else {
                            spannableString.setSpan(new bbe("http://".concat(str), xodVar), xodVar.b, xodVar.c, 33);
                        }
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBankCard) {
                        spannableString.setSpan(new dbe(w50.i("card:", str), xodVar), xodVar.b, xodVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityPhone) {
                        String i4 = wm8.i(str, false);
                        if (str.startsWith("+")) {
                            i4 = w50.i("+", i4);
                        }
                        spannableString.setSpan(new bbe(w50.i("tel:", i4), xodVar), xodVar.b, xodVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                        fbe fbeVar = new fbe(xodVar.d.url, xodVar);
                        fbeVar.b = true;
                        spannableString.setSpan(fbeVar, xodVar.b, xodVar.c, 33);
                        if (!z) {
                            spannableString.setSpan(new wae(an.o()), xodVar.b, xodVar.c, 33);
                        }
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                        spannableString.setSpan(new gbe(String.valueOf(((TLRPC.TL_messageEntityMentionName) xodVar.d).user_id), 0, xodVar), xodVar.b, xodVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                        spannableString.setSpan(new gbe(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) xodVar.d).user_id.user_id), 0, xodVar), xodVar.b, xodVar.c, 33);
                    } else if ((xodVar.a & 4) != 0) {
                        spannableString.setSpan(new cbe(spannableString, xodVar.b, xodVar.c, (byte) 0, xodVar), xodVar.b, xodVar.c, 33);
                    } else {
                        spannableString.setSpan(new yod(xodVar, 0), xodVar.b, xodVar.c, 33);
                    }
                    if ((xodVar.a & 256) != 0) {
                        spannableString.setSpan(new yod(xodVar, 0), xodVar.b, xodVar.c, 33);
                    }
                }
                ondVar2.setText(spannableString);
            }
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View i19Var;
        View iuaVar;
        bqd bqdVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                i19Var = new i19(this, context);
                break;
            case 2:
                iuaVar = new iua(context, 0, 0);
                i19Var = iuaVar;
                break;
            case 3:
            default:
                i19Var = new wb((byte) 29, context, this);
                i19Var.setTag(-33024);
                break;
            case 4:
                iuaVar = new t1(context, (byte) 0);
                i19Var = iuaVar;
                break;
            case 5:
                i19Var = new ond(context);
                break;
            case 6:
                i19Var = new View(context);
                i19Var.setTag(-33024);
                break;
            case 7:
                i19Var = new mr5(context);
                break;
            case 8:
                bqdVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                i19Var = new ymd(23, bqdVar, context, false, true);
                break;
        }
        return cz6.h(i19Var, i19Var, -1, -2);
    }
}
