package org.telegram.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class b0 extends fg9 {
    public final /* synthetic */ PremiumPreviewFragment c;

    public b0(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        return i == 1 || i == 8;
    }

    @Override // lg9
    public final int b() {
        return this.c.h;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean] */
    @Override // lg9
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
    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        String str;
        View view = hh9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        boolean z = premiumPreviewFragment.i0;
        ?? r2 = premiumPreviewFragment.n;
        if (i >= r2 && i < premiumPreviewFragment.r) {
            ((vt8) view).a((qu8) premiumPreviewFragment.b.get(i - (r2 == true ? 1 : 0)), i != premiumPreviewFragment.r - 1);
            return;
        }
        int i2 = premiumPreviewFragment.w;
        if (i >= i2 && i < premiumPreviewFragment.x) {
            ((vt8) view).a((qu8) premiumPreviewFragment.c.get(i - i2), i != premiumPreviewFragment.x - 1);
            return;
        }
        if (i == premiumPreviewFragment.y) {
            qvb qvbVar = (qvb) view;
            qvbVar.setText("");
            qvbVar.setFixedSize(12);
            return;
        }
        if (i != premiumPreviewFragment.E && i != premiumPreviewFragment.F && i != premiumPreviewFragment.I) {
            if (i == premiumPreviewFragment.s) {
                ((yl5) view).setText(ki6.M0(2131746638, null));
                return;
            }
            if (i == premiumPreviewFragment.H) {
                ((yl5) view).setText(ki6.M0(2131744984, null));
                return;
            }
            if (i == premiumPreviewFragment.showAdsRow) {
                TLRPC.UserFull Y1 = premiumPreviewFragment.getMessagesController().Y1(premiumPreviewFragment.getUserConfig().e());
                avb avbVar = (avb) view;
                String M0 = ki6.M0(2131744986, null);
                if (Y1 != null && !Y1.sponsored_enabled) {
                    r3 = false;
                }
                avbVar.l(M0, r3, false);
                return;
            }
            return;
        }
        qvb qvbVar2 = (qvb) view;
        if (!z) {
            qvbVar2.setTextColor(gyb.p1(0.75f, -1));
            qvbVar2.getTextView().setLinkTextColor(-1);
            qvbVar2.setLinkTextRippleColor(Integer.valueOf(gyb.p1(0.15f, -1)));
        }
        qvbVar2.setFixedSize(0);
        if (i == premiumPreviewFragment.I) {
            qvbVar2.setText(bm.G2(bm.Q2(ki6.M0(2131744985, null), -1, 0, new il8(this, (byte) 16), null), true));
            return;
        }
        if (i == premiumPreviewFragment.E) {
            if (premiumPreviewFragment.h0) {
                qvbVar2.setText(ki6.M0(2131746637, null));
                return;
            }
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = premiumPreviewFragment.getMediaDataController().E;
            if (tL_help_premiumPromo != null) {
                SpannableString spannableString = new SpannableString(tL_help_premiumPromo.status_text);
                sy6.h(tL_help_premiumPromo.status_entities, tL_help_premiumPromo.status_text, spannableString, -1);
                for (axb axbVar : (axb[]) spannableString.getSpans(0, spannableString.length(), axb.class)) {
                    zwb zwbVar = axbVar.b;
                    TLRPC.MessageEntity messageEntity = zwbVar.d;
                    if (messageEntity != null) {
                        String str2 = tL_help_premiumPromo.status_text;
                        int i3 = messageEntity.offset;
                        str = TextUtils.substring(str2, i3, messageEntity.length + i3);
                    } else {
                        str = null;
                    }
                    TLRPC.MessageEntity messageEntity2 = zwbVar.d;
                    if (messageEntity2 instanceof TLRPC.TL_messageEntityBotCommand) {
                        spannableString.setSpan(new lic(str, 0, zwbVar), zwbVar.b, zwbVar.c, 33);
                    } else if ((messageEntity2 instanceof TLRPC.TL_messageEntityHashtag) || (messageEntity2 instanceof TLRPC.TL_messageEntityMention) || (messageEntity2 instanceof TLRPC.TL_messageEntityCashtag)) {
                        spannableString.setSpan(new oic(str, zwbVar), zwbVar.b, zwbVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityEmail) {
                        spannableString.setSpan(new qic(o40.j("mailto:", str), zwbVar), zwbVar.b, zwbVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) {
                        if (str.toLowerCase().contains("://")) {
                            spannableString.setSpan(new mic(str, zwbVar), zwbVar.b, zwbVar.c, 33);
                        } else {
                            spannableString.setSpan(new mic("http://".concat(str), zwbVar), zwbVar.b, zwbVar.c, 33);
                        }
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBankCard) {
                        spannableString.setSpan(new oic(o40.j("card:", str), zwbVar), zwbVar.b, zwbVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityPhone) {
                        String i4 = yf8.i(str, false);
                        if (str.startsWith("+")) {
                            i4 = o40.j("+", i4);
                        }
                        spannableString.setSpan(new mic(o40.j("tel:", i4), zwbVar), zwbVar.b, zwbVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                        qic qicVar = new qic(zwbVar.d.url, zwbVar);
                        qicVar.b = true;
                        spannableString.setSpan(qicVar, zwbVar.b, zwbVar.c, 33);
                        if (!z) {
                            spannableString.setSpan(new hic(bm.o()), zwbVar.b, zwbVar.c, 33);
                        }
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                        spannableString.setSpan(new ric(String.valueOf(((TLRPC.TL_messageEntityMentionName) zwbVar.d).user_id), 0, zwbVar), zwbVar.b, zwbVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                        spannableString.setSpan(new ric(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) zwbVar.d).user_id.user_id), 0, zwbVar), zwbVar.b, zwbVar.c, 33);
                    } else if ((zwbVar.a & 4) != 0) {
                        spannableString.setSpan(new nic(spannableString, zwbVar.b, zwbVar.c, (byte) 0, zwbVar), zwbVar.b, zwbVar.c, 33);
                    } else {
                        spannableString.setSpan(new axb(zwbVar, 0), zwbVar.b, zwbVar.c, 33);
                    }
                    if ((zwbVar.a & 256) != 0) {
                        spannableString.setSpan(new axb(zwbVar, 0), zwbVar.b, zwbVar.c, 33);
                    }
                }
                qvbVar2.setText(spannableString);
            }
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View gu8Var;
        View cmaVar;
        cyb cybVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                gu8Var = new gu8(this, context);
                break;
            case 2:
                cmaVar = new cma(context, 0, 0);
                gu8Var = cmaVar;
                break;
            case 3:
            default:
                gu8Var = new wb((byte) 29, context, this);
                gu8Var.setTag(-33024);
                break;
            case 4:
                cmaVar = new u1(context, (byte) 0);
                gu8Var = cmaVar;
                break;
            case 5:
                gu8Var = new qvb(context);
                break;
            case 6:
                gu8Var = new View(context);
                gu8Var.setTag(-33024);
                break;
            case 7:
                gu8Var = new yl5(context);
                break;
            case 8:
                cybVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                gu8Var = new avb(23, cybVar, context, false, true);
                break;
        }
        return g37.h(gu8Var, gu8Var, -1, -2);
    }
}
