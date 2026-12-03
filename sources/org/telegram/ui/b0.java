package org.telegram.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class b0 extends lc9 {
    public final /* synthetic */ PremiumPreviewFragment c;

    public b0(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return i == 1 || i == 8;
    }

    @Override // sc9
    public final int b() {
        return this.c.h;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean] */
    @Override // sc9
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
    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        String str;
        View view = pd9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        boolean z = premiumPreviewFragment.i0;
        ?? r2 = premiumPreviewFragment.n;
        if (i >= r2 && i < premiumPreviewFragment.r) {
            ((eq8) view).a((zq8) premiumPreviewFragment.b.get(i - (r2 == true ? 1 : 0)), i != premiumPreviewFragment.r - 1);
            return;
        }
        int i2 = premiumPreviewFragment.w;
        if (i >= i2 && i < premiumPreviewFragment.x) {
            ((eq8) view).a((zq8) premiumPreviewFragment.c.get(i - i2), i != premiumPreviewFragment.x - 1);
            return;
        }
        if (i == premiumPreviewFragment.y) {
            grb grbVar = (grb) view;
            grbVar.setText("");
            grbVar.setFixedSize(12);
            return;
        }
        if (i != premiumPreviewFragment.E && i != premiumPreviewFragment.F && i != premiumPreviewFragment.I) {
            if (i == premiumPreviewFragment.s) {
                ((hj5) view).setText(qf6.M0(2131746710, null));
                return;
            }
            if (i == premiumPreviewFragment.H) {
                ((hj5) view).setText(qf6.M0(2131745062, null));
                return;
            }
            if (i == premiumPreviewFragment.showAdsRow) {
                TLRPC.UserFull Y1 = premiumPreviewFragment.getMessagesController().Y1(premiumPreviewFragment.getUserConfig().e());
                qqb qqbVar = (qqb) view;
                String M0 = qf6.M0(2131745064, null);
                if (Y1 != null && !Y1.sponsored_enabled) {
                    r3 = false;
                }
                qqbVar.l(M0, r3, false);
                return;
            }
            return;
        }
        grb grbVar2 = (grb) view;
        if (!z) {
            grbVar2.setTextColor(wtb.p1(0.75f, -1));
            grbVar2.getTextView().setLinkTextColor(-1);
            grbVar2.setLinkTextRippleColor(Integer.valueOf(wtb.p1(0.15f, -1)));
        }
        grbVar2.setFixedSize(0);
        if (i == premiumPreviewFragment.I) {
            grbVar2.setText(pl.F2(pl.P2(qf6.M0(2131745063, null), -1, 0, new rj8(this, (byte) 6), null), true));
            return;
        }
        if (i == premiumPreviewFragment.E) {
            if (premiumPreviewFragment.h0) {
                grbVar2.setText(qf6.M0(2131746709, null));
                return;
            }
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = premiumPreviewFragment.getMediaDataController().E;
            if (tL_help_premiumPromo != null) {
                SpannableString spannableString = new SpannableString(tL_help_premiumPromo.status_text);
                iw6.h(tL_help_premiumPromo.status_entities, tL_help_premiumPromo.status_text, spannableString, -1);
                for (qsb qsbVar : (qsb[]) spannableString.getSpans(0, spannableString.length(), qsb.class)) {
                    psb psbVar = qsbVar.b;
                    TLRPC.MessageEntity messageEntity = psbVar.d;
                    if (messageEntity != null) {
                        String str2 = tL_help_premiumPromo.status_text;
                        int i3 = messageEntity.offset;
                        str = TextUtils.substring(str2, i3, messageEntity.length + i3);
                    } else {
                        str = null;
                    }
                    TLRPC.MessageEntity messageEntity2 = psbVar.d;
                    if (messageEntity2 instanceof TLRPC.TL_messageEntityBotCommand) {
                        spannableString.setSpan(new dec(str, 0, psbVar), psbVar.b, psbVar.c, 33);
                    } else if ((messageEntity2 instanceof TLRPC.TL_messageEntityHashtag) || (messageEntity2 instanceof TLRPC.TL_messageEntityMention) || (messageEntity2 instanceof TLRPC.TL_messageEntityCashtag)) {
                        spannableString.setSpan(new gec(str, psbVar), psbVar.b, psbVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityEmail) {
                        spannableString.setSpan(new iec(a10.i("mailto:", str), psbVar), psbVar.b, psbVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) {
                        if (str.toLowerCase().contains("://")) {
                            spannableString.setSpan(new eec(str, psbVar), psbVar.b, psbVar.c, 33);
                        } else {
                            spannableString.setSpan(new eec("http://".concat(str), psbVar), psbVar.b, psbVar.c, 33);
                        }
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBankCard) {
                        spannableString.setSpan(new gec(a10.i("card:", str), psbVar), psbVar.b, psbVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityPhone) {
                        String i4 = fc8.i(str, false);
                        if (str.startsWith("+")) {
                            i4 = a10.i("+", i4);
                        }
                        spannableString.setSpan(new eec(a10.i("tel:", i4), psbVar), psbVar.b, psbVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                        iec iecVar = new iec(psbVar.d.url, psbVar);
                        iecVar.b = true;
                        spannableString.setSpan(iecVar, psbVar.b, psbVar.c, 33);
                        if (!z) {
                            spannableString.setSpan(new zdc(pl.o()), psbVar.b, psbVar.c, 33);
                        }
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                        spannableString.setSpan(new jec(String.valueOf(((TLRPC.TL_messageEntityMentionName) psbVar.d).user_id), 0, psbVar), psbVar.b, psbVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                        spannableString.setSpan(new jec(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) psbVar.d).user_id.user_id), 0, psbVar), psbVar.b, psbVar.c, 33);
                    } else if ((psbVar.a & 4) != 0) {
                        spannableString.setSpan(new fec(spannableString, psbVar.b, psbVar.c, (byte) 0, psbVar), psbVar.b, psbVar.c, 33);
                    } else {
                        spannableString.setSpan(new qsb(psbVar, 0), psbVar.b, psbVar.c, 33);
                    }
                    if ((psbVar.a & 256) != 0) {
                        spannableString.setSpan(new qsb(psbVar, 0), psbVar.b, psbVar.c, 33);
                    }
                }
                grbVar2.setText(spannableString);
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View pq8Var;
        View fiaVar;
        stb stbVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                pq8Var = new pq8(this, context);
                break;
            case 2:
                fiaVar = new fia(context, 0, 0);
                pq8Var = fiaVar;
                break;
            case 3:
            default:
                pq8Var = new tb((byte) 29, context, this);
                pq8Var.setTag(-33024);
                break;
            case 4:
                fiaVar = new u1(context, (byte) 0);
                pq8Var = fiaVar;
                break;
            case 5:
                pq8Var = new grb(context);
                break;
            case 6:
                pq8Var = new View(context);
                pq8Var.setTag(-33024);
                break;
            case 7:
                pq8Var = new hj5(context);
                break;
            case 8:
                stbVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                pq8Var = new qqb(23, stbVar, context, false, true);
                break;
        }
        return x07.h(pq8Var, pq8Var, -1, -2);
    }
}
