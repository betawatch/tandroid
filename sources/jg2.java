// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.web.BotWebViewContainer$WebViewProxy;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jg2 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jg2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // pic
    public final void a(Object obj) {
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        kfc kfcVar;
        kfc kfcVar2;
        byte b = this.a;
        String str = "";
        Object obj2 = this.b;
        switch (b) {
            case 0:
                qg2 qg2Var = (qg2) obj2;
                List<TLRPC.TL_chatThemeUniqueGift> list = (List) obj;
                if (list != null) {
                    for (TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift : list) {
                        qg2Var.e.put(tL_chatThemeUniqueGift.gift.slug, new h14(qg2Var.currentAccount, tL_chatThemeUniqueGift));
                    }
                    break;
                }
                break;
            case 1:
                w7 w7Var = (w7) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Paint paint = w7Var.G;
                w7Var.a0 = false;
                w7Var.f = bitmap;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                w7Var.h = new BitmapShader(bitmap, tileMode, tileMode);
                Matrix matrix = w7Var.n;
                if (matrix == null) {
                    w7Var.n = new Matrix();
                } else {
                    matrix.reset();
                }
                w7Var.n.postScale(8.0f, 8.0f);
                Matrix matrix2 = w7Var.n;
                int[] iArr = w7Var.r;
                matrix2.postTranslate(-iArr[0], -iArr[1]);
                w7Var.h.setLocalMatrix(w7Var.n);
                paint.setShader(w7Var.h);
                ColorMatrix colorMatrix = new ColorMatrix();
                ol.i(colorMatrix, -0.2f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                w7Var.invalidate();
                break;
            case 2:
                pd pdVar = (pd) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (bitmap2 != null) {
                    if (pdVar.G0 == null) {
                        pdVar.G0 = new Paint(1);
                    }
                    pdVar.D0 = bitmap2;
                    Bitmap bitmap3 = pdVar.D0;
                    Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode2, tileMode2);
                    pdVar.F0 = bitmapShader;
                    pdVar.G0.setShader(bitmapShader);
                    Matrix matrix3 = new Matrix();
                    pdVar.E0 = matrix3;
                    matrix3.postScale(8.0f, 8.0f);
                    Matrix matrix4 = pdVar.E0;
                    int[] iArr2 = pdVar.y0;
                    matrix4.postTranslate(-iArr2[0], -iArr2[1]);
                    pdVar.F0.setLocalMatrix(pdVar.E0);
                    pdVar.b1.invalidate();
                    break;
                }
                break;
            case 3:
                ((ge) obj2).run();
                break;
            case 4:
                ((ex) obj2).L.p0 = ((Integer) obj).intValue() - ol.n > ol.M(20.0f);
                break;
            case 5:
                HashMap hashMap = ((hn0) obj2).x;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                break;
            case 6:
                s87 s87Var = (s87) obj2;
                TLRPC.payments_GiveawayInfo payments_giveawayinfo = (TLRPC.payments_GiveawayInfo) obj;
                TLRPC.MessageMedia messageMedia = s87Var.k.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaGiveawayResults) {
                    TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = (TLRPC.TL_messageMediaGiveawayResults) messageMedia;
                    tL_messageMediaGiveaway = new TLRPC.TL_messageMediaGiveaway();
                    tL_messageMediaGiveaway.prize_description = tL_messageMediaGiveawayResults.prize_description;
                    tL_messageMediaGiveaway.months = tL_messageMediaGiveawayResults.months;
                    tL_messageMediaGiveaway.quantity = tL_messageMediaGiveawayResults.winners_count + tL_messageMediaGiveawayResults.unclaimed_count;
                    tL_messageMediaGiveaway.only_new_subscribers = tL_messageMediaGiveawayResults.only_new_subscribers;
                    tL_messageMediaGiveaway.until_date = tL_messageMediaGiveawayResults.until_date;
                    if ((tL_messageMediaGiveawayResults.flags & 32) != 0) {
                        tL_messageMediaGiveaway.flags |= 32;
                        tL_messageMediaGiveaway.stars = tL_messageMediaGiveawayResults.stars;
                    }
                } else {
                    tL_messageMediaGiveaway = (TLRPC.TL_messageMediaGiveaway) messageMedia;
                }
                TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway2 = tL_messageMediaGiveaway;
                long j = s87Var.k.date * 1000;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    String b2 = vn0.b(s87Var);
                    TLRPC.Chat M0 = yg7.s1(xgc.t0).M0(Long.valueOf(-s87Var.Z0()));
                    boolean z = M0 != null && ne2.V(M0);
                    a31 a31Var = new a31(Q.getParentActivity(), Q.getResourceProvider());
                    if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        a31Var.g(R.raw.chats_infotip, 30, 30, new String[0]);
                        a31Var.b.setText(of6.M0(2131753356, null));
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfo) {
                        if (((TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo).participating) {
                            a31Var.g(R.raw.forward, 30, 30, new String[0]);
                            a31Var.b.setText(of6.M0(2131753354, null));
                        } else {
                            a31Var.g(R.raw.chats_infotip, 30, 30, new String[0]);
                            a31Var.b.setText(of6.M0(2131753355, null));
                        }
                    }
                    a31Var.b.setSingleLine(false);
                    a31Var.b.setMaxLines(2);
                    r31 r31Var = new r31(Q.getResourceProvider(), Q.getParentActivity(), true);
                    r31Var.e(of6.M0(2131748753, null));
                    r31Var.b = new ye7(payments_giveawayinfo, z, b2, j, tL_messageMediaGiveaway2, Q);
                    a31Var.setButton(r31Var);
                    t31.g(Q, a31Var, 2750).j();
                    break;
                }
                break;
            case 7:
                sp0 sp0Var = (sp0) obj2;
                ArrayList arrayList = sp0Var.b;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj);
                pfc pfcVar = sp0Var.a;
                if (pfcVar != null && (kfcVar = pfcVar.g3) != null) {
                    kfcVar.O(true);
                    break;
                }
                break;
            case 8:
                hs0 hs0Var = (hs0) obj2;
                String str2 = (String) obj;
                ArrayList arrayList2 = hs0Var.h;
                if (!arrayList2.contains(str2)) {
                    arrayList2.add(str2);
                    hs0Var.i(true);
                }
                ol.e3(new w30(hs0Var, str2, (byte) 15), 120L);
                break;
            case 9:
                kw0 kw0Var = ((BotWebViewContainer$WebViewProxy) obj2).b;
                StringBuilder sb = new StringBuilder("window.navigator.__share__receive(");
                String str3 = str;
                if (!((Boolean) obj).booleanValue()) {
                    str3 = "'abort'";
                }
                sb.append(str3);
                sb.append(")");
                kw0Var.c(sb.toString());
                break;
            case 10:
                e51 e51Var = (e51) obj2;
                boolean z2 = ((Integer) obj).intValue() > ol.M(20.0f);
                if (e51Var.G != z2) {
                    e51Var.G = z2;
                    if (!z2) {
                        e51Var.a.C0(0);
                        break;
                    }
                }
                break;
            case 11:
                ((pc1) obj2).x(((Integer) obj).intValue());
                break;
            case 12:
                CharSequence charSequence = (CharSequence) obj;
                jc1 jc1Var = ((tc1) obj2).f;
                jc1Var.setText(charSequence);
                jc1Var.A(charSequence.length(), charSequence.length());
                break;
            case 13:
                ((ed1) obj2).M(((Long) obj).longValue());
                break;
            case 14:
                ol.d3(new x31((uh1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 22));
                break;
            case 15:
                ol.d3(new x31((jk1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 28));
                break;
            case 16:
                ((an9) obj2).a((zn3) obj);
                break;
            case 17:
                ((ytc) obj2).setEditMenuProgress(((Float) obj).floatValue());
                break;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((h72) obj2).x;
                chatAttachAlertPhotoLayout.K0(null, null, ((Long) obj).longValue());
                chatAttachAlertPhotoLayout.d.dismiss();
                break;
            case 19:
                ol.e0(((t82) obj2).L, new ym0((byte) 6));
                break;
            case 20:
                on9 on9Var = (on9) obj2;
                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj;
                int i = on9Var.b;
                int i2 = on9Var.a;
                xn9 xn9Var = on9Var.e;
                if (richMessage != null) {
                    ArrayList arrayList3 = xn9Var.t3;
                    ArrayList arrayList4 = xn9Var.t3;
                    if (i2 < arrayList3.size() && i < arrayList4.size()) {
                        km9 km9Var = xn9Var.R3;
                        if (km9Var != null) {
                            km9Var.d();
                        }
                        ln9 ln9Var = xn9Var.v3;
                        if (ln9Var != null) {
                            ln9Var.e(false);
                        }
                        jl0 jl0Var = (jl0) arrayList4.get(i2);
                        jl0 jl0Var2 = (jl0) arrayList4.get(i);
                        String W4 = xn9.D3(jl0Var.b) ? xn9Var.W4(jl0Var) : "";
                        CharSequence charSequence2 = str;
                        if (xn9.D3(jl0Var2.b)) {
                            charSequence2 = xn9Var.W4(jl0Var2);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(W4.subSequence(0, Math.max(0, Math.min(on9Var.c, W4.length()))));
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence2.subSequence(Math.max(0, Math.min(on9Var.d, charSequence2.length())), charSequence2.length()));
                        ArrayList arrayList5 = new ArrayList();
                        xn9.Z2(arrayList5, richMessage.blocks, null);
                        if (arrayList5.isEmpty()) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder);
                            spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            tr9.b(pageblockparagraph, spannableStringBuilder3);
                            arrayList5.add(new jl0(pageblockparagraph, jl0Var.c, jl0Var.d));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                jl0 jl0Var3 = (jl0) arrayList5.get(0);
                                if (xn9.D3(jl0Var3.b)) {
                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(spannableStringBuilder);
                                    spannableStringBuilder4.append((CharSequence) tr9.z(jl0Var3.b));
                                    tr9.b(jl0Var3.b, spannableStringBuilder4);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    tr9.b(pageblockparagraph2, spannableStringBuilder);
                                    arrayList5.add(0, new jl0(pageblockparagraph2, jl0Var.c, jl0Var.d));
                                }
                            }
                            if (spannableStringBuilder2.length() > 0) {
                                jl0 jl0Var4 = (jl0) z00.g(1, arrayList5);
                                if (xn9.D3(jl0Var4.b)) {
                                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(tr9.z(jl0Var4.b));
                                    spannableStringBuilder5.append((CharSequence) spannableStringBuilder2);
                                    tr9.b(jl0Var4.b, spannableStringBuilder5);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph3 = new TL_iv.pageBlockParagraph();
                                    tr9.b(pageblockparagraph3, spannableStringBuilder2);
                                    arrayList5.add(new jl0(pageblockparagraph3, jl0Var2.c, jl0Var2.d));
                                }
                            }
                        }
                        TL_iv.RichMessage richMessage2 = xn9Var.s3;
                        if (richMessage2 == null) {
                            xn9Var.s3 = richMessage;
                        } else {
                            ArrayList<TLRPC.Photo> arrayList6 = richMessage.photos;
                            if (arrayList6 != null) {
                                richMessage2.photos.addAll(arrayList6);
                            }
                            ArrayList<TLRPC.Document> arrayList7 = richMessage.documents;
                            if (arrayList7 != null) {
                                xn9Var.s3.documents.addAll(arrayList7);
                            }
                        }
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            xn9Var.D4((jl0) arrayList5.get(i3));
                        }
                        while (i >= i2) {
                            arrayList4.remove(i);
                            i--;
                        }
                        arrayList4.addAll(i2, arrayList5);
                        xn9Var.A4();
                        xn9Var.g3.O(false);
                        km9 km9Var2 = xn9Var.R3;
                        if (km9Var2 != null) {
                            km9Var2.h();
                        }
                        xn9Var.p3.onContentChanged();
                        xn9Var.post(new r49(on9Var, arrayList5.isEmpty() ? null : (jl0) z00.g(1, arrayList5), (byte) 28));
                        break;
                    }
                }
                break;
            case 21:
                ((f92) obj2).a.K.X1((TL_iv.RichMessage) obj);
                break;
            case 22:
                ((ff2) obj2).e.T = (String) obj;
                break;
            case 23:
                rh2 rh2Var = ((nh2) obj2).d;
                rh2Var.A1 = ((Integer) obj).intValue();
                ol.V3(rh2Var.r0, rh2Var.c);
                break;
            case 24:
                bi2 bi2Var = (bi2) obj2;
                TL_account.connectedBots connectedbots = (TL_account.connectedBots) obj;
                bi2Var.H = connectedbots;
                TL_account.TL_connectedBot tL_connectedBot = (connectedbots == null || connectedbots.connected_bots.isEmpty()) ? null : bi2Var.H.connected_bots.get(0);
                bi2Var.I = tL_connectedBot;
                bi2Var.N = tL_connectedBot == null ? null : bi2Var.getMessagesController().X1(Long.valueOf(bi2Var.I.bot_id));
                TL_account.TL_connectedBot tL_connectedBot2 = bi2Var.I;
                bi2Var.K = tL_connectedBot2 != null ? TL_account.TL_businessBotRights.clone(tL_connectedBot2.rights) : TL_account.TL_businessBotRights.makeDefault();
                TL_account.TL_connectedBot tL_connectedBot3 = bi2Var.I;
                bi2Var.J = tL_connectedBot3 != null ? tL_connectedBot3.recipients.exclude_selected : true;
                s51 s51Var = bi2Var.w;
                if (s51Var != null) {
                    s51Var.i(tL_connectedBot3 != null ? tL_connectedBot3.recipients : null);
                }
                pfc pfcVar2 = bi2Var.c;
                if (pfcVar2 != null && (kfcVar2 = pfcVar2.g3) != null) {
                    kfcVar2.O(true);
                }
                bi2Var.a0(true);
                bi2Var.U = true;
                break;
            case 25:
                bn2 bn2Var = (bn2) obj2;
                bn2Var.k0.n.P = ((Float) obj).floatValue();
                an2 an2Var = bn2Var.k0;
                zm2 zm2Var = an2Var.d;
                if (zm2Var != null) {
                    zm2Var.setVolume(an2Var.n.P);
                    break;
                }
                break;
            case 26:
                gp2 gp2Var = (gp2) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                ArrayList arrayList9 = gp2Var.n;
                boolean z3 = arrayList9 == null || arrayList9.isEmpty();
                gp2Var.n = arrayList8;
                pfc pfcVar3 = gp2Var.f;
                if (pfcVar3 != null) {
                    pfcVar3.g3.O(z3);
                    break;
                }
                break;
            case 27:
                ((yv2) obj2).c0((TL_account.TL_birthday) obj);
                break;
            default:
                ((o03) obj2).V0((Pair) obj);
                break;
        }
    }
}
