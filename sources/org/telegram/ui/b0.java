package org.telegram.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class b0 extends an9 {
    public final /* synthetic */ PremiumPreviewFragment c;

    public b0(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        return i == 1 || i == 8;
    }

    @Override // gn9
    public final int b() {
        return this.c.h;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean] */
    @Override // gn9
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
    @Override // gn9
    public final void t(co9 co9Var, int i) {
        String str;
        View view = co9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        boolean z = premiumPreviewFragment.l0;
        ?? r2 = premiumPreviewFragment.n;
        if (i >= r2 && i < premiumPreviewFragment.r) {
            ((n09) view).a((j19) premiumPreviewFragment.b.get(i - (r2 == true ? 1 : 0)), i != premiumPreviewFragment.r - 1);
            return;
        }
        int i2 = premiumPreviewFragment.w;
        if (i >= i2 && i < premiumPreviewFragment.x) {
            ((n09) view).a((j19) premiumPreviewFragment.c.get(i - i2), i != premiumPreviewFragment.x - 1);
            return;
        }
        if (i == premiumPreviewFragment.y) {
            r3c r3cVar = (r3c) view;
            r3cVar.setText("");
            r3cVar.setFixedSize(12);
            return;
        }
        if (i != premiumPreviewFragment.H && i != premiumPreviewFragment.I && i != premiumPreviewFragment.L) {
            if (i == premiumPreviewFragment.s) {
                ((qq5) view).setText(on6.M0(2131746602, null));
                return;
            }
            if (i == premiumPreviewFragment.K) {
                ((qq5) view).setText(on6.M0(2131744948, null));
                return;
            }
            if (i == premiumPreviewFragment.showAdsRow) {
                TLRPC.UserFull Y1 = premiumPreviewFragment.getMessagesController().Y1(premiumPreviewFragment.getUserConfig().e());
                b3c b3cVar = (b3c) view;
                String M0 = on6.M0(2131744950, null);
                if (Y1 != null && !Y1.sponsored_enabled) {
                    r3 = false;
                }
                b3cVar.l(M0, r3, false);
                return;
            }
            return;
        }
        r3c r3cVar2 = (r3c) view;
        if (!z) {
            r3cVar2.setTextColor(j6c.p1(0.75f, -1));
            r3cVar2.getTextView().setLinkTextColor(-1);
            r3cVar2.setLinkTextRippleColor(Integer.valueOf(j6c.p1(0.15f, -1)));
        }
        r3cVar2.setFixedSize(0);
        if (i == premiumPreviewFragment.L) {
            r3cVar2.setText(cm.G2(cm.Q2(on6.M0(2131744949, null), -1, 0, new pr8(this, (byte) 16), null), true));
            return;
        }
        if (i == premiumPreviewFragment.H) {
            if (premiumPreviewFragment.k0) {
                r3cVar2.setText(on6.M0(2131746601, null));
                return;
            }
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = premiumPreviewFragment.getMediaDataController().H;
            if (tL_help_premiumPromo != null) {
                SpannableString spannableString = new SpannableString(tL_help_premiumPromo.status_text);
                l47.h(tL_help_premiumPromo.status_entities, tL_help_premiumPromo.status_text, spannableString, -1);
                for (b5c b5cVar : (b5c[]) spannableString.getSpans(0, spannableString.length(), b5c.class)) {
                    a5c a5cVar = b5cVar.b;
                    TLRPC.MessageEntity messageEntity = a5cVar.d;
                    if (messageEntity != null) {
                        String str2 = tL_help_premiumPromo.status_text;
                        int i3 = messageEntity.offset;
                        str = TextUtils.substring(str2, i3, messageEntity.length + i3);
                    } else {
                        str = null;
                    }
                    TLRPC.MessageEntity messageEntity2 = a5cVar.d;
                    if (messageEntity2 instanceof TLRPC.TL_messageEntityBotCommand) {
                        spannableString.setSpan(new arc(str, 0, a5cVar), a5cVar.b, a5cVar.c, 33);
                    } else if ((messageEntity2 instanceof TLRPC.TL_messageEntityHashtag) || (messageEntity2 instanceof TLRPC.TL_messageEntityMention) || (messageEntity2 instanceof TLRPC.TL_messageEntityCashtag)) {
                        spannableString.setSpan(new drc(str, a5cVar), a5cVar.b, a5cVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityEmail) {
                        spannableString.setSpan(new frc(y40.i("mailto:", str), a5cVar), a5cVar.b, a5cVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) {
                        if (str.toLowerCase().contains("://")) {
                            spannableString.setSpan(new brc(str, a5cVar), a5cVar.b, a5cVar.c, 33);
                        } else {
                            spannableString.setSpan(new brc("http://".concat(str), a5cVar), a5cVar.b, a5cVar.c, 33);
                        }
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBankCard) {
                        spannableString.setSpan(new drc(y40.i("card:", str), a5cVar), a5cVar.b, a5cVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityPhone) {
                        String i4 = om8.i(str, false);
                        if (str.startsWith("+")) {
                            i4 = y40.i("+", i4);
                        }
                        spannableString.setSpan(new brc(y40.i("tel:", i4), a5cVar), a5cVar.b, a5cVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                        frc frcVar = new frc(a5cVar.d.url, a5cVar);
                        frcVar.b = true;
                        spannableString.setSpan(frcVar, a5cVar.b, a5cVar.c, 33);
                        if (!z) {
                            spannableString.setSpan(new wqc(cm.o()), a5cVar.b, a5cVar.c, 33);
                        }
                    } else if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                        spannableString.setSpan(new grc(String.valueOf(((TLRPC.TL_messageEntityMentionName) a5cVar.d).user_id), 0, a5cVar), a5cVar.b, a5cVar.c, 33);
                    } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                        spannableString.setSpan(new grc(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) a5cVar.d).user_id.user_id), 0, a5cVar), a5cVar.b, a5cVar.c, 33);
                    } else if ((a5cVar.a & 4) != 0) {
                        spannableString.setSpan(new crc(spannableString, a5cVar.b, a5cVar.c, (byte) 0, a5cVar), a5cVar.b, a5cVar.c, 33);
                    } else {
                        spannableString.setSpan(new b5c(a5cVar, 0), a5cVar.b, a5cVar.c, 33);
                    }
                    if ((a5cVar.a & 256) != 0) {
                        spannableString.setSpan(new b5c(a5cVar, 0), a5cVar.b, a5cVar.c, 33);
                    }
                }
                r3cVar2.setText(spannableString);
            }
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View y09Var;
        View auaVar;
        f6c f6cVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                y09Var = new y09(this, context);
                break;
            case 2:
                auaVar = new aua(context, 0, 0);
                y09Var = auaVar;
                break;
            case 3:
            default:
                y09Var = new wb((byte) 29, context, this);
                y09Var.setTag(-33024);
                break;
            case 4:
                auaVar = new t1(context, (byte) 0);
                y09Var = auaVar;
                break;
            case 5:
                y09Var = new r3c(context);
                break;
            case 6:
                y09Var = new View(context);
                y09Var.setTag(-33024);
                break;
            case 7:
                y09Var = new qq5(context);
                break;
            case 8:
                f6cVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                y09Var = new b3c(23, f6cVar, context, false, true);
                break;
        }
        return ny6.g(y09Var, y09Var, -1, -2);
    }
}
