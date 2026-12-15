// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah2 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ah2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qmc
    public final void a(Object obj) {
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        kjc kjcVar;
        kjc kjcVar2;
        byte b = this.a;
        String str = "";
        Object obj2 = this.b;
        switch (b) {
            case 0:
                hh2 hh2Var = (hh2) obj2;
                List<TLRPC.TL_chatThemeUniqueGift> list = (List) obj;
                if (list != null) {
                    for (TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift : list) {
                        hh2Var.e.put(tL_chatThemeUniqueGift.gift.slug, new c24(hh2Var.currentAccount, tL_chatThemeUniqueGift));
                    }
                    break;
                }
                break;
            case 1:
                y7 y7Var = (y7) obj2;
                Bitmap bitmap = (Bitmap) obj;
                Paint paint = y7Var.G;
                y7Var.a0 = false;
                y7Var.f = bitmap;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                y7Var.h = new BitmapShader(bitmap, tileMode, tileMode);
                Matrix matrix = y7Var.n;
                if (matrix == null) {
                    y7Var.n = new Matrix();
                } else {
                    matrix.reset();
                }
                y7Var.n.postScale(8.0f, 8.0f);
                Matrix matrix2 = y7Var.n;
                int[] iArr = y7Var.r;
                matrix2.postTranslate(-iArr[0], -iArr[1]);
                y7Var.h.setLocalMatrix(y7Var.n);
                paint.setShader(y7Var.h);
                ColorMatrix colorMatrix = new ColorMatrix();
                bm.i(colorMatrix, -0.2f);
                paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                y7Var.invalidate();
                break;
            case 2:
                de deVar = (de) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                if (bitmap2 != null) {
                    f55 f55Var = new f55();
                    deVar.C0 = f55Var;
                    f55Var.c(bitmap2);
                    Matrix matrix3 = new Matrix();
                    Point point = bm.q;
                    matrix3.setScale(point.x / bitmap2.getWidth(), ((point.y + bm.m) + bm.n) / bitmap2.getHeight());
                    deVar.C0.d(matrix3);
                    deVar.D0.set(matrix3);
                    f55 f55Var2 = deVar.C0;
                    tm0 tm0Var = new tm0(f55Var2, f55Var2, f55Var2);
                    pd pdVar = deVar.Y0;
                    xm0 xm0Var = new xm0(deVar.P0);
                    xm0Var.e = new hd(deVar);
                    xm0Var.b(0, 0);
                    xm0Var.d(0, 0);
                    xm0Var.c(0, 0);
                    deVar.E0 = tm0Var.c(pdVar, xm0Var, false);
                    deVar.Y0.invalidate();
                    break;
                }
                break;
            case 3:
                ((be) obj2).run();
                break;
            case 4:
                ((px) obj2).L.p0 = ((Integer) obj).intValue() - bm.n > bm.M(20.0f);
                break;
            case 5:
                HashMap hashMap = ((tn0) obj2).x;
                hashMap.clear();
                hashMap.putAll((HashMap) obj);
                break;
            case 6:
                xa7 xa7Var = (xa7) obj2;
                TLRPC.payments_GiveawayInfo payments_giveawayinfo = (TLRPC.payments_GiveawayInfo) obj;
                TLRPC.MessageMedia messageMedia = xa7Var.k.media;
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
                long j = xa7Var.k.date * 1000;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    String b2 = ho0.b(xa7Var);
                    TLRPC.Chat M0 = ij7.s1(wkc.t0).M0(Long.valueOf(-xa7Var.a1()));
                    boolean z = M0 != null && bf2.V(M0);
                    l31 l31Var = new l31(Q.getParentActivity(), Q.getResourceProvider());
                    if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        l31Var.g(R.raw.chats_infotip, 30, 30, new String[0]);
                        l31Var.b.setText(fi6.M0(2131753358, null));
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfo) {
                        if (((TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo).participating) {
                            l31Var.g(R.raw.forward, 30, 30, new String[0]);
                            l31Var.b.setText(fi6.M0(2131753356, null));
                        } else {
                            l31Var.g(R.raw.chats_infotip, 30, 30, new String[0]);
                            l31Var.b.setText(fi6.M0(2131753357, null));
                        }
                    }
                    l31Var.b.setSingleLine(false);
                    l31Var.b.setMaxLines(2);
                    c41 c41Var = new c41(Q.getResourceProvider(), Q.getParentActivity(), true);
                    c41Var.e(fi6.M0(2131748728, null));
                    c41Var.b = new fh7(payments_giveawayinfo, z, b2, j, tL_messageMediaGiveaway2, Q);
                    l31Var.setButton(c41Var);
                    e41.g(Q, l31Var, 2750).j();
                    break;
                }
                break;
            case 7:
                eq0 eq0Var = (eq0) obj2;
                ArrayList arrayList = eq0Var.b;
                arrayList.clear();
                arrayList.addAll((ArrayList) obj);
                pjc pjcVar = eq0Var.a;
                if (pjcVar != null && (kjcVar = pjcVar.h3) != null) {
                    kjcVar.O(true);
                    break;
                }
                break;
            case 8:
                ts0 ts0Var = (ts0) obj2;
                String str2 = (String) obj;
                ArrayList arrayList2 = ts0Var.h;
                if (!arrayList2.contains(str2)) {
                    arrayList2.add(str2);
                    ts0Var.i(true);
                }
                bm.g3(new d40(ts0Var, str2, (byte) 16), 120L);
                break;
            case 9:
                uw0 uw0Var = ((BotWebViewContainer$WebViewProxy) obj2).b;
                StringBuilder sb = new StringBuilder("window.navigator.__share__receive(");
                String str3 = str;
                if (!((Boolean) obj).booleanValue()) {
                    str3 = "'abort'";
                }
                sb.append(str3);
                sb.append(")");
                uw0Var.c(sb.toString());
                break;
            case 10:
                p51 p51Var = (p51) obj2;
                boolean z2 = ((Integer) obj).intValue() > bm.M(20.0f);
                if (p51Var.G != z2) {
                    p51Var.G = z2;
                    if (!z2) {
                        p51Var.a.D0(0);
                        break;
                    }
                }
                break;
            case 11:
                ((dd1) obj2).x(((Integer) obj).intValue());
                break;
            case 12:
                CharSequence charSequence = (CharSequence) obj;
                xc1 xc1Var = ((hd1) obj2).f;
                xc1Var.setText(charSequence);
                xc1Var.A(charSequence.length(), charSequence.length());
                break;
            case 13:
                ((sd1) obj2).d0(((Long) obj).longValue());
                break;
            case 14:
                bm.f3(new i41((fi1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 23));
                break;
            case 15:
                bm.f3(new i41((vk1) obj2, (TL_stories.TL_premium_boostsStatus) obj, (byte) 29));
                break;
            case 16:
                ((kq9) obj2).a((uo3) obj);
                break;
            case 17:
                ((zxc) obj2).setEditMenuProgress(((Float) obj).floatValue());
                break;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((n72) obj2).y;
                chatAttachAlertPhotoLayout.R0(null, null, ((Long) obj).longValue());
                chatAttachAlertPhotoLayout.d.dismiss();
                break;
            case 19:
                bm.e0(((a92) obj2).L, new jn0((byte) 6));
                break;
            case 20:
                xq9 xq9Var = (xq9) obj2;
                TL_iv.RichMessage richMessage = (TL_iv.RichMessage) obj;
                int i = xq9Var.b;
                int i2 = xq9Var.a;
                gr9 gr9Var = xq9Var.e;
                if (richMessage != null) {
                    ArrayList arrayList3 = gr9Var.u3;
                    ArrayList arrayList4 = gr9Var.u3;
                    if (i2 < arrayList3.size() && i < arrayList4.size()) {
                        tp9 tp9Var = gr9Var.S3;
                        if (tp9Var != null) {
                            tp9Var.d();
                        }
                        uq9 uq9Var = gr9Var.w3;
                        if (uq9Var != null) {
                            uq9Var.e(false);
                        }
                        wl0 wl0Var = (wl0) arrayList4.get(i2);
                        wl0 wl0Var2 = (wl0) arrayList4.get(i);
                        String W4 = gr9.D3(wl0Var.b) ? gr9Var.W4(wl0Var) : "";
                        CharSequence charSequence2 = str;
                        if (gr9.D3(wl0Var2.b)) {
                            charSequence2 = gr9Var.W4(wl0Var2);
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(W4.subSequence(0, Math.max(0, Math.min(xq9Var.c, W4.length()))));
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(charSequence2.subSequence(Math.max(0, Math.min(xq9Var.d, charSequence2.length())), charSequence2.length()));
                        ArrayList arrayList5 = new ArrayList();
                        gr9.Z2(arrayList5, richMessage.blocks, null);
                        if (arrayList5.isEmpty()) {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(spannableStringBuilder);
                            spannableStringBuilder3.append((CharSequence) spannableStringBuilder2);
                            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                            cv9.b(pageblockparagraph, spannableStringBuilder3);
                            arrayList5.add(new wl0(pageblockparagraph, wl0Var.c, wl0Var.d));
                        } else {
                            if (spannableStringBuilder.length() > 0) {
                                wl0 wl0Var3 = (wl0) arrayList5.get(0);
                                if (gr9.D3(wl0Var3.b)) {
                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(spannableStringBuilder);
                                    spannableStringBuilder4.append((CharSequence) cv9.z(wl0Var3.b));
                                    cv9.b(wl0Var3.b, spannableStringBuilder4);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    cv9.b(pageblockparagraph2, spannableStringBuilder);
                                    arrayList5.add(0, new wl0(pageblockparagraph2, wl0Var.c, wl0Var.d));
                                }
                            }
                            if (spannableStringBuilder2.length() > 0) {
                                wl0 wl0Var4 = (wl0) o40.h(1, arrayList5);
                                if (gr9.D3(wl0Var4.b)) {
                                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(cv9.z(wl0Var4.b));
                                    spannableStringBuilder5.append((CharSequence) spannableStringBuilder2);
                                    cv9.b(wl0Var4.b, spannableStringBuilder5);
                                } else {
                                    TL_iv.pageBlockParagraph pageblockparagraph3 = new TL_iv.pageBlockParagraph();
                                    cv9.b(pageblockparagraph3, spannableStringBuilder2);
                                    arrayList5.add(new wl0(pageblockparagraph3, wl0Var2.c, wl0Var2.d));
                                }
                            }
                        }
                        TL_iv.RichMessage richMessage2 = gr9Var.t3;
                        if (richMessage2 == null) {
                            gr9Var.t3 = richMessage;
                        } else {
                            ArrayList<TLRPC.Photo> arrayList6 = richMessage.photos;
                            if (arrayList6 != null) {
                                richMessage2.photos.addAll(arrayList6);
                            }
                            ArrayList<TLRPC.Document> arrayList7 = richMessage.documents;
                            if (arrayList7 != null) {
                                gr9Var.t3.documents.addAll(arrayList7);
                            }
                        }
                        for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                            gr9Var.D4((wl0) arrayList5.get(i3));
                        }
                        while (i >= i2) {
                            arrayList4.remove(i);
                            i--;
                        }
                        arrayList4.addAll(i2, arrayList5);
                        gr9Var.A4();
                        gr9Var.h3.O(false);
                        tp9 tp9Var2 = gr9Var.S3;
                        if (tp9Var2 != null) {
                            tp9Var2.h();
                        }
                        gr9Var.q3.onContentChanged();
                        gr9Var.post(new ak9(xq9Var, arrayList5.isEmpty() ? null : (wl0) o40.h(1, arrayList5), (byte) 16));
                        break;
                    }
                }
                break;
            case 21:
                ((m92) obj2).a.K.X1((TL_iv.RichMessage) obj);
                break;
            case 22:
                ((wf2) obj2).e.T = (String) obj;
                break;
            case 23:
                ji2 ji2Var = ((fi2) obj2).d;
                ji2Var.A1 = ((Integer) obj).intValue();
                bm.X3(ji2Var.r0, ji2Var.c);
                break;
            case 24:
                wi2 wi2Var = (wi2) obj2;
                TL_account.connectedBots connectedbots = (TL_account.connectedBots) obj;
                wi2Var.H = connectedbots;
                TL_account.TL_connectedBot tL_connectedBot = (connectedbots == null || connectedbots.connected_bots.isEmpty()) ? null : wi2Var.H.connected_bots.get(0);
                wi2Var.I = tL_connectedBot;
                wi2Var.N = tL_connectedBot == null ? null : wi2Var.getMessagesController().X1(Long.valueOf(wi2Var.I.bot_id));
                TL_account.TL_connectedBot tL_connectedBot2 = wi2Var.I;
                wi2Var.K = tL_connectedBot2 != null ? TL_account.TL_businessBotRights.clone(tL_connectedBot2.rights) : TL_account.TL_businessBotRights.makeDefault();
                TL_account.TL_connectedBot tL_connectedBot3 = wi2Var.I;
                wi2Var.J = tL_connectedBot3 != null ? tL_connectedBot3.recipients.exclude_selected : true;
                d61 d61Var = wi2Var.w;
                if (d61Var != null) {
                    d61Var.i(tL_connectedBot3 != null ? tL_connectedBot3.recipients : null);
                }
                pjc pjcVar2 = wi2Var.c;
                if (pjcVar2 != null && (kjcVar2 = pjcVar2.h3) != null) {
                    kjcVar2.O(true);
                }
                wi2Var.b0(true);
                wi2Var.U = true;
                break;
            case 25:
                wn2 wn2Var = (wn2) obj2;
                wn2Var.k0.n.P = ((Float) obj).floatValue();
                vn2 vn2Var = wn2Var.k0;
                un2 un2Var = vn2Var.d;
                if (un2Var != null) {
                    un2Var.setVolume(vn2Var.n.P);
                    break;
                }
                break;
            case 26:
                bq2 bq2Var = (bq2) obj2;
                ArrayList arrayList8 = (ArrayList) obj;
                ArrayList arrayList9 = bq2Var.n;
                boolean z3 = arrayList9 == null || arrayList9.isEmpty();
                bq2Var.n = arrayList8;
                pjc pjcVar3 = bq2Var.f;
                if (pjcVar3 != null) {
                    pjcVar3.h3.O(z3);
                    break;
                }
                break;
            case 27:
                ((tw2) obj2).d0((TL_account.TL_birthday) obj);
                break;
            case 28:
                ((i13) obj2).V0((Pair) obj);
                break;
            default:
                ((ji3) obj2).k0(true);
                break;
        }
    }
}
