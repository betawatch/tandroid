package org.telegram.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class b0 extends sb9 {
    public final /* synthetic */ PremiumPreviewFragment c;

    public b0(PremiumPreviewFragment premiumPreviewFragment) {
        this.c = premiumPreviewFragment;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        return i == 1 || i == 8;
    }

    @Override // bc9
    public final int b() {
        return this.c.h;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean] */
    @Override // bc9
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
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
        String str;
        int i2;
        View view = yc9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.c;
        boolean z = premiumPreviewFragment.i0;
        ?? r5 = premiumPreviewFragment.n;
        if (i >= r5 && i < premiumPreviewFragment.r) {
            ((op8) view).a((jq8) premiumPreviewFragment.b.get(i - (r5 == true ? 1 : 0)), i != premiumPreviewFragment.r - 1);
            return;
        }
        int i3 = premiumPreviewFragment.w;
        if (i >= i3 && i < premiumPreviewFragment.x) {
            ((op8) view).a((jq8) premiumPreviewFragment.c.get(i - i3), i != premiumPreviewFragment.x - 1);
            return;
        }
        if (i == premiumPreviewFragment.y) {
            lqb lqbVar = (lqb) view;
            lqbVar.setText("");
            lqbVar.setFixedSize(12);
            return;
        }
        String str2 = null;
        if (i != premiumPreviewFragment.E && i != premiumPreviewFragment.F && i != premiumPreviewFragment.I) {
            if (i == premiumPreviewFragment.s) {
                ((mi5) view).setText(ve6.M0(2131746715, null));
                return;
            }
            if (i == premiumPreviewFragment.H) {
                ((mi5) view).setText(ve6.M0(2131745070, null));
                return;
            }
            if (i == premiumPreviewFragment.showAdsRow) {
                TLRPC.UserFull Y1 = premiumPreviewFragment.getMessagesController().Y1(premiumPreviewFragment.getUserConfig().e());
                vpb vpbVar = (vpb) view;
                String M0 = ve6.M0(2131745072, null);
                if (Y1 != null && !Y1.sponsored_enabled) {
                    r6 = false;
                }
                vpbVar.l(M0, r6, false);
                return;
            }
            return;
        }
        lqb lqbVar2 = (lqb) view;
        if (!z) {
            lqbVar2.setTextColor(ctb.p1(0.75f, -1));
            lqbVar2.getTextView().setLinkTextColor(-1);
            lqbVar2.setLinkTextRippleColor(Integer.valueOf(ctb.p1(0.15f, -1)));
        }
        lqbVar2.setFixedSize(0);
        if (i == premiumPreviewFragment.I) {
            lqbVar2.setText(gl.E2(gl.O2(ve6.M0(2131745071, null), -1, 0, new dl8(this, (byte) 4), null), true));
            return;
        }
        if (i == premiumPreviewFragment.E) {
            if (premiumPreviewFragment.h0) {
                lqbVar2.setText(ve6.M0(2131746714, null));
                return;
            }
            TLRPC.TL_help_premiumPromo tL_help_premiumPromo = premiumPreviewFragment.getMediaDataController().E;
            if (tL_help_premiumPromo != null) {
                SpannableString spannableString = new SpannableString(tL_help_premiumPromo.status_text);
                ov6.h(tL_help_premiumPromo.status_entities, tL_help_premiumPromo.status_text, spannableString, -1);
                vrb[] vrbVarArr = (vrb[]) spannableString.getSpans(0, spannableString.length(), vrb.class);
                int length = vrbVarArr.length;
                int i4 = 0;
                while (i4 < length) {
                    urb urbVar = vrbVarArr[i4].b;
                    TLRPC.MessageEntity messageEntity = urbVar.d;
                    if (messageEntity != null) {
                        String str3 = tL_help_premiumPromo.status_text;
                        int i5 = messageEntity.offset;
                        str = TextUtils.substring(str3, i5, messageEntity.length + i5);
                    } else {
                        str = str2;
                    }
                    TLRPC.MessageEntity messageEntity2 = urbVar.d;
                    if (messageEntity2 instanceof TLRPC.TL_messageEntityBotCommand) {
                        spannableString.setSpan(new gdc(str, 0, urbVar), urbVar.b, urbVar.c, 33);
                    } else {
                        if ((messageEntity2 instanceof TLRPC.TL_messageEntityHashtag) || (messageEntity2 instanceof TLRPC.TL_messageEntityMention) || (messageEntity2 instanceof TLRPC.TL_messageEntityCashtag)) {
                            i2 = 33;
                            spannableString.setSpan(new jdc(str, urbVar), urbVar.b, urbVar.c, 33);
                        } else if (messageEntity2 instanceof TLRPC.TL_messageEntityEmail) {
                            spannableString.setSpan(new ldc(m00.i("mailto:", str), urbVar), urbVar.b, urbVar.c, 33);
                        } else if (messageEntity2 instanceof TLRPC.TL_messageEntityUrl) {
                            if (str.toLowerCase().contains("://")) {
                                spannableString.setSpan(new hdc(str, urbVar), urbVar.b, urbVar.c, 33);
                            } else {
                                spannableString.setSpan(new hdc("http://".concat(str), urbVar), urbVar.b, urbVar.c, 33);
                            }
                        } else if (messageEntity2 instanceof TLRPC.TL_messageEntityBankCard) {
                            spannableString.setSpan(new jdc(m00.i("card:", str), urbVar), urbVar.b, urbVar.c, 33);
                        } else if (messageEntity2 instanceof TLRPC.TL_messageEntityPhone) {
                            String h = ob8.h(str, false);
                            if (str.startsWith("+")) {
                                h = m00.i("+", h);
                            }
                            spannableString.setSpan(new hdc(m00.i("tel:", h), urbVar), urbVar.b, urbVar.c, 33);
                        } else if (messageEntity2 instanceof TLRPC.TL_messageEntityTextUrl) {
                            ldc ldcVar = new ldc(urbVar.d.url, urbVar);
                            ldcVar.b = true;
                            spannableString.setSpan(ldcVar, urbVar.b, urbVar.c, 33);
                            if (!z) {
                                spannableString.setSpan(new cdc(gl.o()), urbVar.b, urbVar.c, 33);
                            }
                        } else if (messageEntity2 instanceof TLRPC.TL_messageEntityMentionName) {
                            spannableString.setSpan(new mdc(String.valueOf(((TLRPC.TL_messageEntityMentionName) urbVar.d).user_id), 0, urbVar), urbVar.b, urbVar.c, 33);
                        } else if (messageEntity2 instanceof TLRPC.TL_inputMessageEntityMentionName) {
                            spannableString.setSpan(new mdc(String.valueOf(((TLRPC.TL_inputMessageEntityMentionName) urbVar.d).user_id.user_id), 0, urbVar), urbVar.b, urbVar.c, 33);
                        } else if ((urbVar.a & 4) != 0) {
                            i2 = 33;
                            spannableString.setSpan(new idc(spannableString, urbVar.b, urbVar.c, (byte) 0, urbVar), urbVar.b, urbVar.c, 33);
                        } else {
                            spannableString.setSpan(new vrb(urbVar, 0), urbVar.b, urbVar.c, 33);
                            i4++;
                            str2 = null;
                        }
                        if ((urbVar.a & 256) == 0) {
                            spannableString.setSpan(new vrb(urbVar, 0), urbVar.b, urbVar.c, i2);
                        }
                        i4++;
                        str2 = null;
                    }
                    i2 = 33;
                    if ((urbVar.a & 256) == 0) {
                    }
                    i4++;
                    str2 = null;
                }
                lqbVar2.setText(spannableString);
            }
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View zp8Var;
        View ohaVar;
        ysb ysbVar;
        Context context = viewGroup.getContext();
        switch (i) {
            case 1:
                zp8Var = new zp8(this, context);
                break;
            case 2:
                ohaVar = new oha(context, 0, 0);
                zp8Var = ohaVar;
                break;
            case 3:
            default:
                zp8Var = new sb((byte) 29, context, this);
                zp8Var.setTag(-33024);
                break;
            case 4:
                ohaVar = new u1(context, (byte) 0);
                zp8Var = ohaVar;
                break;
            case 5:
                zp8Var = new lqb(context);
                break;
            case 6:
                zp8Var = new View(context);
                zp8Var.setTag(-33024);
                break;
            case 7:
                zp8Var = new mi5(context);
                break;
            case 8:
                ysbVar = ((org.telegram.ui.ActionBar.e) this.c).resourceProvider;
                zp8Var = new vpb(23, ysbVar, context, false, true);
                break;
        }
        return sw6.h(zp8Var, zp8Var, -1, -2);
    }
}
