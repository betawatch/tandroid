package org.telegram.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class b0 extends tb9 {
    public final /* synthetic */ PremiumPreviewFragment c;

    public b0(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        return i == 1 || i == 8;
    }

    @Override // cc9
    public final int b() {
        return this.c.h;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean] */
    @Override // cc9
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
    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        String str;
        View view = zc9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        boolean z = premiumPreviewFragment.i0;
        ?? r2 = premiumPreviewFragment.n;
        if (i >= r2 && i < premiumPreviewFragment.r) {
            ((pp8) view).a((kq8) premiumPreviewFragment.b.get(i - (r2 == true ? 1 : 0)), i != premiumPreviewFragment.r - 1);
            return;
        }
        int i2 = premiumPreviewFragment.w;
        if (i >= i2 && i < premiumPreviewFragment.x) {
            ((pp8) view).a((kq8) premiumPreviewFragment.c.get(i - i2), i != premiumPreviewFragment.x - 1);
            return;
        }
        if (i == premiumPreviewFragment.y) {
            nqb nqbVar = (nqb) view;
            nqbVar.setText("");
            nqbVar.setFixedSize(12);
            return;
        }
        if (i != premiumPreviewFragment.E && i != premiumPreviewFragment.F && i != premiumPreviewFragment.I) {
            if (i == premiumPreviewFragment.s) {
                ((li5) view).setText(ue6.M0(2131746710, null));
                return;
            }
            if (i == premiumPreviewFragment.H) {
                ((li5) view).setText(ue6.M0(2131745065, null));
                return;
            }
            if (i == premiumPreviewFragment.showAdsRow) {
                TLRPC.UserFull Y1 = premiumPreviewFragment.getMessagesController().Y1(premiumPreviewFragment.getUserConfig().e());
                xpb xpbVar = (xpb) view;
                String M0 = ue6.M0(2131745067, null);
                if (Y1 != null && !Y1.sponsored_enabled) {
                    r3 = false;
                }
                xpbVar.l(M0, r3, false);
                return;
            }
            return;
        }
        nqb nqbVar2 = (nqb) view;
        if (!z) {
            nqbVar2.setTextColor(etb.p1(0.75f, -1));
            nqbVar2.getTextView().setLinkTextColor(-1);
            nqbVar2.setLinkTextRippleColor(Integer.valueOf(etb.p1(0.15f, -1)));
        }
        nqbVar2.setFixedSize(0);
        if (i == premiumPreviewFragment.I) {
            nqbVar2.setText(gl.E2(gl.O2(ue6.M0(2131745066, null), -1, 0, new bj8(this, (byte) 7), null), true));
            return;
        }
        if (i == premiumPreviewFragment.E) {
            if (premiumPreviewFragment.h0) {
                nqbVar2.setText(ue6.M0(2131746709, null));
                return;
            }
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = premiumPreviewFragment.getMediaDataController().E;
            if (tL_help_premiumPromo != null) {
                SpannableString spannableString = new SpannableString(tL_help_premiumPromo.status_text);
                nv6.h(tL_help_premiumPromo.status_entities, tL_help_premiumPromo.status_text, spannableString, -1);
                for (xrb xrbVar : (xrb[]) spannableString.getSpans(0, spannableString.length(), xrb.class)) {
                    wrb wrbVar = xrbVar.b;
                    TLRPC.MessageEntity messageEntity = wrbVar.d;
                    if (messageEntity != null) {
                        String str2 = tL_help_premiumPromo.status_text;
                        int i3 = messageEntity.offset;
                        str = TextUtils.substring(str2, i3, messageEntity.length + i3);
                    } else {
                        str = null;
                    }
                    TLRPC.MessageEntity messageEntity2 = wrbVar.d;
                    if (messageEntity2 instanceof TLRPC.TL_messageEntityBotCommand) {
                        spannableString.setSpan(new idc(str, 0, wrbVar), wrbVar.b, wrbVar.c, 33);
                    } else if ((messageEntity2 instanceof TLRPC.TL_messageEntityHashtag) || (messageEntity2 instanceof TLRPC.TL_messageEntityMention) || (messageEntity2 instanceof TLRPC.TL_messageEntityCashtag)) {
                        spannableString.setSpan(new ldc(str, wrbVar), wrbVar.b, wrbVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityEmail) {
                        spannableString.setSpan(new ndc(m00.i("mailto:", str), wrbVar), wrbVar.b, wrbVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) {
                        if (str.toLowerCase().contains("://")) {
                            spannableString.setSpan(new jdc(str, wrbVar), wrbVar.b, wrbVar.c, 33);
                        } else {
                            spannableString.setSpan(new jdc("http://".concat(str), wrbVar), wrbVar.b, wrbVar.c, 33);
                        }
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBankCard) {
                        spannableString.setSpan(new ldc(m00.i("card:", str), wrbVar), wrbVar.b, wrbVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityPhone) {
                        String h = pb8.h(str, false);
                        if (str.startsWith("+")) {
                            h = m00.i("+", h);
                        }
                        spannableString.setSpan(new jdc(m00.i("tel:", h), wrbVar), wrbVar.b, wrbVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                        ndc ndcVar = new ndc(wrbVar.d.url, wrbVar);
                        ndcVar.b = true;
                        spannableString.setSpan(ndcVar, wrbVar.b, wrbVar.c, 33);
                        if (!z) {
                            spannableString.setSpan(new edc(gl.o()), wrbVar.b, wrbVar.c, 33);
                        }
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                        spannableString.setSpan(new odc(String.valueOf(((TLRPC.TL_messageEntityMentionName) wrbVar.d).user_id), 0, wrbVar), wrbVar.b, wrbVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                        spannableString.setSpan(new odc(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) wrbVar.d).user_id.user_id), 0, wrbVar), wrbVar.b, wrbVar.c, 33);
                    } else if ((wrbVar.a & 4) != 0) {
                        spannableString.setSpan(new kdc(spannableString, wrbVar.b, wrbVar.c, (byte) 0, wrbVar), wrbVar.b, wrbVar.c, 33);
                    } else {
                        spannableString.setSpan(new xrb(wrbVar, 0), wrbVar.b, wrbVar.c, 33);
                    }
                    if ((wrbVar.a & 256) != 0) {
                        spannableString.setSpan(new xrb(wrbVar, 0), wrbVar.b, wrbVar.c, 33);
                    }
                }
                nqbVar2.setText(spannableString);
            }
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View aq8Var;
        View phaVar;
        atb atbVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                aq8Var = new aq8(this, context);
                break;
            case 2:
                phaVar = new pha(context, 0, 0);
                aq8Var = phaVar;
                break;
            case 3:
            default:
                aq8Var = new sb((byte) 29, context, this);
                aq8Var.setTag(-33024);
                break;
            case 4:
                phaVar = new u1(context, (byte) 0);
                aq8Var = phaVar;
                break;
            case 5:
                aq8Var = new nqb(context);
                break;
            case 6:
                aq8Var = new View(context);
                aq8Var.setTag(-33024);
                break;
            case 7:
                aq8Var = new li5(context);
                break;
            case 8:
                atbVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                aq8Var = new xpb(23, atbVar, context, false, true);
                break;
        }
        return rw6.h(aq8Var, aq8Var, -1, -2);
    }
}
