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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf2 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cf2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // gfc
    public final void a(Object obj) {
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        ccc cccVar;
        ccc cccVar2;
        byte b = this.a;
        String str = "";
        Object obj2 = this.b;
        switch (b) {
            case 0:
                jf2 jf2Var = (jf2) obj2;
                List<TLRPC.TL_chatThemeUniqueGift> list = (List) obj;
                if (list != null) {
                    for (TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift : list) {
                        jf2Var.e.put(tL_chatThemeUniqueGift.gift.slug, new nz3(jf2Var.currentAccount, tL_chatThemeUniqueGift));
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
                gl.i(colorMatrix, -0.2f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                w7Var.invalidate();
                break;
            case 2:
                hd hdVar = (hd) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (bitmap2 != null) {
                    if (hdVar.G0 == null) {
                        hdVar.G0 = new Paint(1);
                    }
                    hdVar.D0 = bitmap2;
                    Bitmap bitmap3 = hdVar.D0;
                    Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode2, tileMode2);
                    hdVar.F0 = bitmapShader;
                    hdVar.G0.setShader(bitmapShader);
                    Matrix matrix3 = new Matrix();
                    hdVar.E0 = matrix3;
                    matrix3.postScale(8.0f, 8.0f);
                    Matrix matrix4 = hdVar.E0;
                    int[] iArr2 = hdVar.y0;
                    matrix4.postTranslate(-iArr2[0], -iArr2[1]);
                    hdVar.F0.setLocalMatrix(hdVar.E0);
                    hdVar.b1.invalidate();
                    break;
                }
                break;
            case 3:
                ((yd) obj2).run();
                break;
            case 4:
                ((sw) obj2).L.p0 = ((Integer) obj).intValue() - gl.n > gl.M(20.0f);
                break;
            case 5:
                HashMap hashMap = ((km0) obj2).x;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                break;
            case 6:
                y57 y57Var = (y57) obj2;
                TLRPC.payments_GiveawayInfo payments_giveawayinfo = (TLRPC.payments_GiveawayInfo) obj;
                TLRPC.MessageMedia messageMedia = y57Var.k.media;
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
                long j = y57Var.k.date * 1000;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    String b2 = ym0.b(y57Var);
                    TLRPC.Chat M0 = ce7.s1(pdc.t0).M0(Long.valueOf(-y57Var.Z0()));
                    boolean z = M0 != null && fd2.V(M0);
                    d21 d21Var = new d21(Q.getParentActivity(), Q.getResourceProvider());
                    if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        d21Var.g(R.raw.chats_infotip, 30, 30, new String[0]);
                        d21Var.b.setText(sc6.M0(2131753356, null));
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfo) {
                        if (((TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo).participating) {
                            d21Var.g(R.raw.forward, 30, 30, new String[0]);
                            d21Var.b.setText(sc6.M0(2131753354, null));
                        } else {
                            d21Var.g(R.raw.chats_infotip, 30, 30, new String[0]);
                            d21Var.b.setText(sc6.M0(2131753355, null));
                        }
                    }
                    d21Var.b.setSingleLine(false);
                    d21Var.b.setMaxLines(2);
                    u21 u21Var = new u21(Q.getResourceProvider(), Q.getParentActivity(), true);
                    u21Var.e(sc6.M0(2131748756, null));
                    u21Var.b = new dc7(payments_giveawayinfo, z, b2, j, tL_messageMediaGiveaway2, Q);
                    d21Var.setButton(u21Var);
                    w21.g(Q, d21Var, 2750).j();
                    break;
                }
                break;
            case 7:
                vo0 vo0Var = (vo0) obj2;
                ArrayList arrayList = vo0Var.b;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj);
                hcc hccVar = vo0Var.a;
                if (hccVar != null && (cccVar = hccVar.g3) != null) {
                    cccVar.O(true);
                    break;
                }
                break;
            case 8:
                kr0 kr0Var = (kr0) obj2;
                String str2 = (String) obj;
                ArrayList arrayList2 = kr0Var.h;
                if (!arrayList2.contains(str2)) {
                    arrayList2.add(str2);
                    kr0Var.i(true);
                }
                gl.e3(new z20(kr0Var, str2, (byte) 15), 120L);
                break;
            case 9:
                nv0 nv0Var = ((BotWebViewContainer$WebViewProxy) obj2).b;
                StringBuilder sb = new StringBuilder("window.navigator.__share__receive(");
                String str3 = str;
                if (!((Boolean) obj).booleanValue()) {
                    str3 = "'abort'";
                }
                sb.append(str3);
                sb.append(")");
                nv0Var.c(sb.toString());
                break;
            case 10:
                h41 h41Var = (h41) obj2;
                boolean z2 = ((Integer) obj).intValue() > gl.M(20.0f);
                if (h41Var.G != z2) {
                    h41Var.G = z2;
                    if (!z2) {
                        h41Var.a.B0(0);
                        break;
                    }
                }
                break;
            case 11:
                ((sb1) obj2).x(((Integer) obj).intValue());
                break;
            case 12:
                CharSequence charSequence = (CharSequence) obj;
                mb1 mb1Var = ((wb1) obj2).f;
                mb1Var.setText(charSequence);
                mb1Var.w(charSequence.length(), charSequence.length());
                break;
            case 13:
                ((hc1) obj2).M(((Long) obj).longValue());
                break;
            case 14:
                gl.d3(new a31((vg1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 22));
                break;
            case 15:
                gl.d3(new a31((kj1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 28));
                break;
            case 16:
                ((ak9) obj2).a((mm3) obj);
                break;
            case 17:
                ((pqc) obj2).setEditMenuProgress(((Float) obj).floatValue());
                break;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((a62) obj2).w;
                chatAttachAlertPhotoLayout.t0(null, null, ((Long) obj).longValue());
                chatAttachAlertPhotoLayout.b.dismiss();
                break;
            case 19:
                gl.e0(((l72) obj2).s, new bm0((byte) 6));
                break;
            case 20:
                ok9 ok9Var = (ok9) obj2;
                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj;
                int i = ok9Var.b;
                int i2 = ok9Var.a;
                xk9 xk9Var = ok9Var.e;
                if (richMessage != null) {
                    ArrayList arrayList3 = xk9Var.t3;
                    ArrayList arrayList4 = xk9Var.t3;
                    if (i2 < arrayList3.size() && i < arrayList4.size()) {
                        kj9 kj9Var = xk9Var.R3;
                        if (kj9Var != null) {
                            kj9Var.d();
                        }
                        lk9 lk9Var = xk9Var.v3;
                        if (lk9Var != null) {
                            lk9Var.e(false);
                        }
                        mk0 mk0Var = (mk0) arrayList4.get(i2);
                        mk0 mk0Var2 = (mk0) arrayList4.get(i);
                        String S4 = xk9.z3(mk0Var.b) ? xk9Var.S4(mk0Var) : "";
                        CharSequence charSequence2 = str;
                        if (xk9.z3(mk0Var2.b)) {
                            charSequence2 = xk9Var.S4(mk0Var2);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(S4.subSequence(0, Math.max(0, Math.min(ok9Var.c, S4.length()))));
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence2.subSequence(Math.max(0, Math.min(ok9Var.d, charSequence2.length())), charSequence2.length()));
                        ArrayList arrayList5 = new ArrayList();
                        xk9.V2(arrayList5, richMessage.blocks, null);
                        if (arrayList5.isEmpty()) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder);
                            spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            so9.b(pageblockparagraph, spannableStringBuilder3);
                            arrayList5.add(new mk0(pageblockparagraph, mk0Var.c, mk0Var.d));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                mk0 mk0Var3 = (mk0) arrayList5.get(0);
                                if (xk9.z3(mk0Var3.b)) {
                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(spannableStringBuilder);
                                    spannableStringBuilder4.append((CharSequence) so9.z(mk0Var3.b));
                                    so9.b(mk0Var3.b, spannableStringBuilder4);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    so9.b(pageblockparagraph2, spannableStringBuilder);
                                    arrayList5.add(0, new mk0(pageblockparagraph2, mk0Var.c, mk0Var.d));
                                }
                            }
                            if (spannableStringBuilder2.length() > 0) {
                                mk0 mk0Var4 = (mk0) b00.g(1, arrayList5);
                                if (xk9.z3(mk0Var4.b)) {
                                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(so9.z(mk0Var4.b));
                                    spannableStringBuilder5.append((CharSequence) spannableStringBuilder2);
                                    so9.b(mk0Var4.b, spannableStringBuilder5);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph3 = new TL_iv.pageBlockParagraph();
                                    so9.b(pageblockparagraph3, spannableStringBuilder2);
                                    arrayList5.add(new mk0(pageblockparagraph3, mk0Var2.c, mk0Var2.d));
                                }
                            }
                        }
                        TL_iv.RichMessage richMessage2 = xk9Var.s3;
                        if (richMessage2 == null) {
                            xk9Var.s3 = richMessage;
                        } else {
                            ArrayList<TLRPC.Photo> arrayList6 = richMessage.photos;
                            if (arrayList6 != null) {
                                richMessage2.photos.addAll(arrayList6);
                            }
                            ArrayList<TLRPC.Document> arrayList7 = richMessage.documents;
                            if (arrayList7 != null) {
                                xk9Var.s3.documents.addAll(arrayList7);
                            }
                        }
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            xk9Var.z4((mk0) arrayList5.get(i3));
                        }
                        while (i >= i2) {
                            arrayList4.remove(i);
                            i--;
                        }
                        arrayList4.addAll(i2, arrayList5);
                        xk9Var.w4();
                        xk9Var.g3.O(false);
                        kj9 kj9Var2 = xk9Var.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.h();
                        }
                        xk9Var.p3.onContentChanged();
                        xk9Var.post(new v19(ok9Var, arrayList5.isEmpty() ? null : (mk0) b00.g(1, arrayList5), (byte) 26));
                        break;
                    }
                }
                break;
            case 21:
                ((x72) obj2).a.r.T1((TL_iv.RichMessage) obj);
                break;
            case 22:
                ((xd2) obj2).e.T = (String) obj;
                break;
            case 23:
                kg2 kg2Var = ((gg2) obj2).d;
                kg2Var.A1 = ((Integer) obj).intValue();
                gl.V3(kg2Var.r0, kg2Var.c);
                break;
            case 24:
                vg2 vg2Var = (vg2) obj2;
                TL_account.connectedBots connectedbots = (TL_account.connectedBots) obj;
                vg2Var.H = connectedbots;
                TL_account.TL_connectedBot tL_connectedBot = (connectedbots == null || connectedbots.connected_bots.isEmpty()) ? null : vg2Var.H.connected_bots.get(0);
                vg2Var.I = tL_connectedBot;
                vg2Var.N = tL_connectedBot == null ? null : vg2Var.getMessagesController().X1(Long.valueOf(vg2Var.I.bot_id));
                TL_account.TL_connectedBot tL_connectedBot2 = vg2Var.I;
                vg2Var.K = tL_connectedBot2 != null ? TL_account.TL_businessBotRights.clone(tL_connectedBot2.rights) : TL_account.TL_businessBotRights.makeDefault();
                TL_account.TL_connectedBot tL_connectedBot3 = vg2Var.I;
                vg2Var.J = tL_connectedBot3 != null ? tL_connectedBot3.recipients.exclude_selected : true;
                v41 v41Var = vg2Var.w;
                if (v41Var != null) {
                    v41Var.i(tL_connectedBot3 != null ? tL_connectedBot3.recipients : null);
                }
                hcc hccVar2 = vg2Var.c;
                if (hccVar2 != null && (cccVar2 = hccVar2.g3) != null) {
                    cccVar2.O(true);
                }
                vg2Var.Y(true);
                vg2Var.U = true;
                break;
            case 25:
                tl2 tl2Var = (tl2) obj2;
                tl2Var.k0.n.P = ((Float) obj).floatValue();
                sl2 sl2Var = tl2Var.k0;
                rl2 rl2Var = sl2Var.d;
                if (rl2Var != null) {
                    rl2Var.setVolume(sl2Var.n.P);
                    break;
                }
                break;
            case 26:
                zn2 zn2Var = (zn2) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                ArrayList arrayList9 = zn2Var.n;
                boolean z3 = arrayList9 == null || arrayList9.isEmpty();
                zn2Var.n = arrayList8;
                hcc hccVar3 = zn2Var.f;
                if (hccVar3 != null) {
                    hccVar3.g3.O(z3);
                    break;
                }
                break;
            case 27:
                ((lu2) obj2).a0((TL_account.TL_birthday) obj);
                break;
            default:
                ((az2) obj2).b1((Pair) obj);
                break;
        }
    }
}
