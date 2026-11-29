package org.telegram.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class b0 extends t99 {
    public final /* synthetic */ PremiumPreviewFragment c;

    public b0(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        return i == 1 || i == 8;
    }

    @Override // aa9
    public final int b() {
        return this.c.h;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean] */
    @Override // aa9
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

    /* JADX WARN: Removed duplicated region for block: B:74:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x029b A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v0, types: [boolean] */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
        String str;
        int i2;
        View view = xa9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        boolean z = premiumPreviewFragment.i0;
        ?? r5 = premiumPreviewFragment.n;
        if (i >= r5 && i < premiumPreviewFragment.r) {
            ((kn8) view).a((fo8) premiumPreviewFragment.b.get(i - (r5 == true ? 1 : 0)), i != premiumPreviewFragment.r - 1);
            return;
        }
        int i3 = premiumPreviewFragment.w;
        if (i >= i3 && i < premiumPreviewFragment.x) {
            ((kn8) view).a((fo8) premiumPreviewFragment.c.get(i - i3), i != premiumPreviewFragment.x - 1);
            return;
        }
        if (i == premiumPreviewFragment.y) {
            job jobVar = (job) view;
            jobVar.setText("");
            jobVar.setFixedSize(12);
            return;
        }
        String str2 = null;
        if (i != premiumPreviewFragment.E && i != premiumPreviewFragment.F && i != premiumPreviewFragment.I) {
            if (i == premiumPreviewFragment.s) {
                ((fh5) view).setText(nd6.M0(2131746691, null));
                return;
            }
            if (i == premiumPreviewFragment.H) {
                ((fh5) view).setText(nd6.M0(2131745046, null));
                return;
            }
            if (i == premiumPreviewFragment.showAdsRow) {
                TLRPC.UserFull Z1 = premiumPreviewFragment.getMessagesController().Z1(premiumPreviewFragment.getUserConfig().e());
                tnb tnbVar = (tnb) view;
                String M0 = nd6.M0(2131745048, null);
                if (Z1 != null && !Z1.sponsored_enabled) {
                    r6 = false;
                }
                tnbVar.l(M0, r6, false);
                return;
            }
            return;
        }
        job jobVar2 = (job) view;
        if (!z) {
            jobVar2.setTextColor(brb.p1(0.75f, -1));
            jobVar2.getTextView().setLinkTextColor(-1);
            jobVar2.setLinkTextRippleColor(Integer.valueOf(brb.p1(0.15f, -1)));
        }
        jobVar2.setFixedSize(0);
        if (i == premiumPreviewFragment.I) {
            jobVar2.setText(hm.D2(hm.N2(nd6.M0(2131745047, null), -1, 0, new aj8(this, (byte) 4), null), true));
            return;
        }
        if (i == premiumPreviewFragment.E) {
            if (premiumPreviewFragment.h0) {
                jobVar2.setText(nd6.M0(2131746690, null));
                return;
            }
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = premiumPreviewFragment.getMediaDataController().E;
            if (tL_help_premiumPromo != null) {
                SpannableString spannableString = new SpannableString(tL_help_premiumPromo.status_text);
                iu6.h(tL_help_premiumPromo.status_entities, tL_help_premiumPromo.status_text, spannableString, -1);
                tpb[] tpbVarArr = (tpb[]) spannableString.getSpans(0, spannableString.length(), tpb.class);
                int length = tpbVarArr.length;
                int i4 = 0;
                while (i4 < length) {
                    spb spbVar = tpbVarArr[i4].b;
                    TLRPC.MessageEntity messageEntity = spbVar.d;
                    if (messageEntity != null) {
                        String str3 = tL_help_premiumPromo.status_text;
                        int i5 = messageEntity.offset;
                        str = TextUtils.substring(str3, i5, messageEntity.length + i5);
                    } else {
                        str = str2;
                    }
                    TLRPC.MessageEntity messageEntity2 = spbVar.d;
                    if (messageEntity2 instanceof TLRPC.TL_messageEntityBotCommand) {
                        spannableString.setSpan(new fbc(str, 0, spbVar), spbVar.b, spbVar.c, 33);
                    } else {
                        if ((messageEntity2 instanceof TLRPC.TL_messageEntityHashtag) || (messageEntity2 instanceof TLRPC.TL_messageEntityMention) || (messageEntity2 instanceof TLRPC.TL_messageEntityCashtag)) {
                            i2 = 33;
                            spannableString.setSpan(new ibc(str, spbVar), spbVar.b, spbVar.c, 33);
                        } else if (messageEntity2 instanceof TLRPC.TL_messageEntityEmail) {
                            spannableString.setSpan(new kbc(b10.i("mailto:", str), spbVar), spbVar.b, spbVar.c, 33);
                        } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) {
                            if (str.toLowerCase().contains("://")) {
                                spannableString.setSpan(new gbc(str, spbVar), spbVar.b, spbVar.c, 33);
                            } else {
                                spannableString.setSpan(new gbc("http://".concat(str), spbVar), spbVar.b, spbVar.c, 33);
                            }
                        } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBankCard) {
                            spannableString.setSpan(new ibc(b10.i("card:", str), spbVar), spbVar.b, spbVar.c, 33);
                        } else if (messageEntity2 instanceof TLRPC.TL_messageEntityPhone) {
                            String h = o98.h(str, false);
                            if (str.startsWith("+")) {
                                h = b10.i("+", h);
                            }
                            spannableString.setSpan(new gbc(b10.i("tel:", h), spbVar), spbVar.b, spbVar.c, 33);
                        } else if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                            kbc kbcVar = new kbc(spbVar.d.url, spbVar);
                            kbcVar.b = true;
                            spannableString.setSpan(kbcVar, spbVar.b, spbVar.c, 33);
                            if (!z) {
                                spannableString.setSpan(new bbc(hm.o()), spbVar.b, spbVar.c, 33);
                            }
                        } else if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                            spannableString.setSpan(new lbc(String.valueOf(((TLRPC.TL_messageEntityMentionName) spbVar.d).user_id), 0, spbVar), spbVar.b, spbVar.c, 33);
                        } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                            spannableString.setSpan(new lbc(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) spbVar.d).user_id.user_id), 0, spbVar), spbVar.b, spbVar.c, 33);
                        } else if ((spbVar.a & 4) != 0) {
                            i2 = 33;
                            spannableString.setSpan(new hbc(spannableString, spbVar.b, spbVar.c, (byte) 0, spbVar), spbVar.b, spbVar.c, 33);
                        } else {
                            spannableString.setSpan(new tpb(spbVar, 0), spbVar.b, spbVar.c, 33);
                            i4++;
                            str2 = null;
                        }
                        if ((spbVar.a & 256) == 0) {
                            spannableString.setSpan(new tpb(spbVar, 0), spbVar.b, spbVar.c, i2);
                        }
                        i4++;
                        str2 = null;
                    }
                    i2 = 33;
                    if ((spbVar.a & 256) == 0) {
                    }
                    i4++;
                    str2 = null;
                }
                jobVar2.setText(spannableString);
            }
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View vn8Var;
        View kfaVar;
        wqb wqbVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                vn8Var = new vn8(this, context);
                break;
            case 2:
                kfaVar = new kfa(context, 0, 0);
                vn8Var = kfaVar;
                break;
            case 3:
            default:
                vn8Var = new tb((byte) 28, context, this);
                vn8Var.setTag(-33024);
                break;
            case 4:
                kfaVar = new u1(context, (byte) 0);
                vn8Var = kfaVar;
                break;
            case 5:
                vn8Var = new job(context);
                break;
            case 6:
                vn8Var = new View(context);
                vn8Var.setTag(-33024);
                break;
            case 7:
                vn8Var = new fh5(context);
                break;
            case 8:
                wqbVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                vn8Var = new tnb(23, wqbVar, context, false, true);
                break;
        }
        return ow6.h(vn8Var, vn8Var, -1, -2);
    }
}
