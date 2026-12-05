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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jg2 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jg2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fkc
    public final void a(Object obj) {
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        ahc ahcVar;
        ahc ahcVar2;
        byte b = this.a;
        String str = "";
        Object obj2 = this.b;
        switch (b) {
            case 0:
                qg2 qg2Var = (qg2) obj2;
                List<TLRPC.TL_chatThemeUniqueGift> list = (List) obj;
                if (list != null) {
                    for (TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift : list) {
                        qg2Var.e.put(tL_chatThemeUniqueGift.gift.slug, new i14(qg2Var.currentAccount, tL_chatThemeUniqueGift));
                    }
                    break;
                }
                break;
            case 1:
                x7 x7Var = (x7) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Paint paint = x7Var.G;
                x7Var.a0 = false;
                x7Var.f = bitmap;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                x7Var.h = new BitmapShader(bitmap, tileMode, tileMode);
                Matrix matrix = x7Var.n;
                if (matrix == null) {
                    x7Var.n = new Matrix();
                } else {
                    matrix.reset();
                }
                x7Var.n.postScale(8.0f, 8.0f);
                Matrix matrix2 = x7Var.n;
                int[] iArr = x7Var.r;
                matrix2.postTranslate(-iArr[0], -iArr[1]);
                x7Var.h.setLocalMatrix(x7Var.n);
                paint.setShader(x7Var.h);
                ColorMatrix colorMatrix = new ColorMatrix();
                pl.i(colorMatrix, -0.2f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                x7Var.invalidate();
                break;
            case 2:
                qd qdVar = (qd) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (bitmap2 != null) {
                    if (qdVar.G0 == null) {
                        qdVar.G0 = new Paint(1);
                    }
                    qdVar.D0 = bitmap2;
                    Bitmap bitmap3 = qdVar.D0;
                    Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode2, tileMode2);
                    qdVar.F0 = bitmapShader;
                    qdVar.G0.setShader(bitmapShader);
                    Matrix matrix3 = new Matrix();
                    qdVar.E0 = matrix3;
                    matrix3.postScale(8.0f, 8.0f);
                    Matrix matrix4 = qdVar.E0;
                    int[] iArr2 = qdVar.y0;
                    matrix4.postTranslate(-iArr2[0], -iArr2[1]);
                    qdVar.F0.setLocalMatrix(qdVar.E0);
                    qdVar.b1.invalidate();
                    break;
                }
                break;
            case 3:
                ((he) obj2).run();
                break;
            case 4:
                ((fx) obj2).L.p0 = ((Integer) obj).intValue() - pl.n > pl.M(20.0f);
                break;
            case 5:
                HashMap hashMap = ((in0) obj2).x;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                break;
            case 6:
                e97 e97Var = (e97) obj2;
                TLRPC.payments_GiveawayInfo payments_giveawayinfo = (TLRPC.payments_GiveawayInfo) obj;
                TLRPC.MessageMedia messageMedia = e97Var.k.media;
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
                long j = e97Var.k.date * 1000;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    String b2 = wn0.b(e97Var);
                    TLRPC.Chat M0 = kh7.s1(nic.t0).M0(Long.valueOf(-e97Var.a1()));
                    boolean z = M0 != null && ne2.V(M0);
                    b31 b31Var = new b31(Q.getParentActivity(), Q.getResourceProvider());
                    if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        b31Var.g(R.raw.chats_infotip, 30, 30, new String[0]);
                        b31Var.b.setText(ag6.M0(2131753356, null));
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfo) {
                        if (((TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo).participating) {
                            b31Var.g(R.raw.forward, 30, 30, new String[0]);
                            b31Var.b.setText(ag6.M0(2131753354, null));
                        } else {
                            b31Var.g(R.raw.chats_infotip, 30, 30, new String[0]);
                            b31Var.b.setText(ag6.M0(2131753355, null));
                        }
                    }
                    b31Var.b.setSingleLine(false);
                    b31Var.b.setMaxLines(2);
                    s31 s31Var = new s31(Q.getResourceProvider(), Q.getParentActivity(), true);
                    s31Var.e(ag6.M0(2131748753, null));
                    s31Var.b = new kf7(payments_giveawayinfo, z, b2, j, tL_messageMediaGiveaway2, Q);
                    b31Var.setButton(s31Var);
                    u31.g(Q, b31Var, 2750).j();
                    break;
                }
                break;
            case 7:
                tp0 tp0Var = (tp0) obj2;
                ArrayList arrayList = tp0Var.b;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj);
                fhc fhcVar = tp0Var.a;
                if (fhcVar != null && (ahcVar = fhcVar.g3) != null) {
                    ahcVar.O(true);
                    break;
                }
                break;
            case 8:
                is0 is0Var = (is0) obj2;
                String str2 = (String) obj;
                ArrayList arrayList2 = is0Var.h;
                if (!arrayList2.contains(str2)) {
                    arrayList2.add(str2);
                    is0Var.i(true);
                }
                pl.f3(new x30(is0Var, str2, (byte) 15), 120L);
                break;
            case 9:
                lw0 lw0Var = ((BotWebViewContainer$WebViewProxy) obj2).b;
                StringBuilder sb = new StringBuilder("window.navigator.__share__receive(");
                String str3 = str;
                if (!((Boolean) obj).booleanValue()) {
                    str3 = "'abort'";
                }
                sb.append(str3);
                sb.append(")");
                lw0Var.c(sb.toString());
                break;
            case 10:
                f51 f51Var = (f51) obj2;
                boolean z2 = ((Integer) obj).intValue() > pl.M(20.0f);
                if (f51Var.G != z2) {
                    f51Var.G = z2;
                    if (!z2) {
                        f51Var.a.C0(0);
                        break;
                    }
                }
                break;
            case 11:
                ((qc1) obj2).x(((Integer) obj).intValue());
                break;
            case 12:
                CharSequence charSequence = (CharSequence) obj;
                kc1 kc1Var = ((uc1) obj2).f;
                kc1Var.setText(charSequence);
                kc1Var.A(charSequence.length(), charSequence.length());
                break;
            case 13:
                ((fd1) obj2).O(((Long) obj).longValue());
                break;
            case 14:
                pl.e3(new y31((uh1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 22));
                break;
            case 15:
                pl.e3(new y31((jk1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 28));
                break;
            case 16:
                ((pw9) obj2).a((zn3) obj);
                break;
            case 17:
                ((ovc) obj2).setEditMenuProgress(((Float) obj).floatValue());
                break;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((h72) obj2).x;
                chatAttachAlertPhotoLayout.K0(null, null, ((Long) obj).longValue());
                chatAttachAlertPhotoLayout.d.dismiss();
                break;
            case 19:
                pl.e0(((t82) obj2).L, new zm0((byte) 6));
                break;
            case 20:
                uo9 uo9Var = (uo9) obj2;
                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj;
                int i = uo9Var.b;
                int i2 = uo9Var.a;
                dp9 dp9Var = uo9Var.e;
                if (richMessage != null) {
                    ArrayList arrayList3 = dp9Var.t3;
                    ArrayList arrayList4 = dp9Var.t3;
                    if (i2 < arrayList3.size() && i < arrayList4.size()) {
                        rn9 rn9Var = dp9Var.R3;
                        if (rn9Var != null) {
                            rn9Var.d();
                        }
                        ro9 ro9Var = dp9Var.v3;
                        if (ro9Var != null) {
                            ro9Var.e(false);
                        }
                        kl0 kl0Var = (kl0) arrayList4.get(i2);
                        kl0 kl0Var2 = (kl0) arrayList4.get(i);
                        String V4 = dp9.C3(kl0Var.b) ? dp9Var.V4(kl0Var) : "";
                        CharSequence charSequence2 = str;
                        if (dp9.C3(kl0Var2.b)) {
                            charSequence2 = dp9Var.V4(kl0Var2);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(V4.subSequence(0, Math.max(0, Math.min(uo9Var.c, V4.length()))));
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence2.subSequence(Math.max(0, Math.min(uo9Var.d, charSequence2.length())), charSequence2.length()));
                        ArrayList arrayList5 = new ArrayList();
                        dp9.Y2(arrayList5, richMessage.blocks, null);
                        if (arrayList5.isEmpty()) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder);
                            spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            zs9.b(pageblockparagraph, spannableStringBuilder3);
                            arrayList5.add(new kl0(pageblockparagraph, kl0Var.c, kl0Var.d));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                kl0 kl0Var3 = (kl0) arrayList5.get(0);
                                if (dp9.C3(kl0Var3.b)) {
                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(spannableStringBuilder);
                                    spannableStringBuilder4.append((CharSequence) zs9.z(kl0Var3.b));
                                    zs9.b(kl0Var3.b, spannableStringBuilder4);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    zs9.b(pageblockparagraph2, spannableStringBuilder);
                                    arrayList5.add(0, new kl0(pageblockparagraph2, kl0Var.c, kl0Var.d));
                                }
                            }
                            if (spannableStringBuilder2.length() > 0) {
                                kl0 kl0Var4 = (kl0) a10.g(1, arrayList5);
                                if (dp9.C3(kl0Var4.b)) {
                                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(zs9.z(kl0Var4.b));
                                    spannableStringBuilder5.append((CharSequence) spannableStringBuilder2);
                                    zs9.b(kl0Var4.b, spannableStringBuilder5);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph3 = new TL_iv.pageBlockParagraph();
                                    zs9.b(pageblockparagraph3, spannableStringBuilder2);
                                    arrayList5.add(new kl0(pageblockparagraph3, kl0Var2.c, kl0Var2.d));
                                }
                            }
                        }
                        TL_iv.RichMessage richMessage2 = dp9Var.s3;
                        if (richMessage2 == null) {
                            dp9Var.s3 = richMessage;
                        } else {
                            ArrayList<TLRPC.Photo> arrayList6 = richMessage.photos;
                            if (arrayList6 != null) {
                                richMessage2.photos.addAll(arrayList6);
                            }
                            ArrayList<TLRPC.Document> arrayList7 = richMessage.documents;
                            if (arrayList7 != null) {
                                dp9Var.s3.documents.addAll(arrayList7);
                            }
                        }
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            dp9Var.C4((kl0) arrayList5.get(i3));
                        }
                        while (i >= i2) {
                            arrayList4.remove(i);
                            i--;
                        }
                        arrayList4.addAll(i2, arrayList5);
                        dp9Var.z4();
                        dp9Var.g3.O(false);
                        rn9 rn9Var2 = dp9Var.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.h();
                        }
                        dp9Var.p3.onContentChanged();
                        dp9Var.post(new hi9(uo9Var, arrayList5.isEmpty() ? null : (kl0) a10.g(1, arrayList5), (byte) 8));
                        break;
                    }
                }
                break;
            case 21:
                ((f92) obj2).a.K.W1((TL_iv.RichMessage) obj);
                break;
            case 22:
                ((ff2) obj2).e.T = (String) obj;
                break;
            case 23:
                rh2 rh2Var = ((nh2) obj2).d;
                rh2Var.A1 = ((Integer) obj).intValue();
                pl.W3(rh2Var.r0, rh2Var.c);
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
                t51 t51Var = bi2Var.w;
                if (t51Var != null) {
                    t51Var.i(tL_connectedBot3 != null ? tL_connectedBot3.recipients : null);
                }
                fhc fhcVar2 = bi2Var.c;
                if (fhcVar2 != null && (ahcVar2 = fhcVar2.g3) != null) {
                    ahcVar2.O(true);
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
                hp2 hp2Var = (hp2) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                ArrayList arrayList9 = hp2Var.n;
                boolean z3 = arrayList9 == null || arrayList9.isEmpty();
                hp2Var.n = arrayList8;
                fhc fhcVar3 = hp2Var.f;
                if (fhcVar3 != null) {
                    fhcVar3.g3.O(z3);
                    break;
                }
                break;
            case 27:
                ((yv2) obj2).c0((TL_account.TL_birthday) obj);
                break;
            case 28:
                ((o03) obj2).V0((Pair) obj);
                break;
            default:
                ((mh3) obj2).l0(true);
                break;
        }
    }
}
