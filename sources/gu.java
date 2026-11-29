// default package

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Parcelable;
import android.telephony.TelephonyManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.widget.FrameLayout;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gu implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gu(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // rfc
    public final void a(Object obj) {
        Uri uri;
        Intent intent;
        BufferedReader bufferedReader;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.ChatFull O0;
        TLRPC.Document document;
        int i;
        byte b = 5;
        boolean z = true;
        byte b2 = 0;
        int i2 = 0;
        switch (this.a) {
            case 0:
                o oVar = (o) this.b;
                m mVar = (m) this.c;
                Activity activity = (Activity) this.d;
                String str = (String) obj;
                if (!TextUtils.isEmpty(str) && mVar.getWebView() != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.trim());
                    hm.c(spannableStringBuilder, 1, false, true);
                    URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
                    int length = spannableStringBuilder.length();
                    int i3 = 0;
                    for (int i4 = 0; i4 < uRLSpanArr.length; i4++) {
                        length = Math.min(spannableStringBuilder.getSpanStart(uRLSpanArr[i4]), length);
                        i3 = Math.max(spannableStringBuilder.getSpanEnd(uRLSpanArr[i4]), i3);
                    }
                    oVar.i0.k(false);
                    Pattern pattern = Utilities.a;
                    try {
                        uri = Uri.parse(str);
                    } catch (Exception unused) {
                        uri = null;
                    }
                    if ((uRLSpanArr.length <= 0 || length != 0 || i3 <= 0) && (uri == null || uri.getScheme() == null)) {
                        fb.b(activity, str);
                        mw0 webView = mVar.getWebView();
                        String str2 = ty9.a().b;
                        webView.loadUrl(str2 != null ? str2 + URLEncoder.encode(str) : null);
                        break;
                    } else {
                        if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                            str = m11.x(uri, "https", null, uri.getEncodedPath(), "/");
                        }
                        mVar.getWebView().loadUrl(str);
                        break;
                    }
                }
                break;
            case 1:
                o oVar2 = (o) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                Boolean bool = (Boolean) obj;
                ye7.t1(oVar2.Y).m(str3, true);
                if (!TextUtils.isEmpty(str4) && !TextUtils.equals(str4, str3)) {
                    ye7.t1(oVar2.Y).m(str4, true);
                }
                if (bool.booleanValue()) {
                    LaunchActivity.J1 = new yt(oVar2, b);
                    break;
                } else {
                    oVar2.a0();
                    break;
                }
                break;
            case 2:
                tz tzVar = (tz) this.b;
                ((boolean[]) this.c)[0] = false;
                new p5(tzVar.getContext(), (wqb) this.d, tzVar.g2, (List) obj).show();
                break;
            case 3:
                e00 e00Var = (e00) this.b;
                boolean[] zArr = (boolean[]) this.c;
                wqb wqbVar = (wqb) this.d;
                List list = (List) obj;
                zArr[0] = false;
                if (e00Var.h2 != null) {
                    new p5(e00Var.getContext(), wqbVar, e00Var.h2, list).show();
                    e00Var.dismiss();
                    break;
                }
                break;
            case 4:
                i30 i30Var = (i30) this.b;
                ie ieVar = (ie) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj;
                if (inputFile == null) {
                    ieVar.dismiss();
                    break;
                } else {
                    TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                    tL_messages_uploadMedia.peer = ye7.t1(i30Var.a).k1(aec.h(i30Var.a).e());
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                    tL_inputMediaUploadedDocument.file = inputFile;
                    tL_inputMediaUploadedDocument.mime_type = document2.mime_type;
                    tL_inputMediaUploadedDocument.attributes.addAll(document2.attributes);
                    ConnectionsManager.getInstance(i30Var.a).sendRequest(tL_messages_uploadMedia, new qm(i30Var, ieVar, true ? (byte) 1 : (byte) 0));
                    break;
                }
            case 5:
                qw0 qw0Var = (qw0) this.b;
                String str5 = (String) this.c;
                ow0 ow0Var = (ow0) this.d;
                Boolean bool2 = (Boolean) obj;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool2.booleanValue() ? TextUtils.isEmpty(str5) ? "removed" : "updated" : "failed");
                    qw0Var.u(ow0Var, "biometry_token_updated", jSONObject);
                    break;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 6:
                wh1 wh1Var = (wh1) this.b;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) this.c;
                rfc rfcVar = (rfc) this.d;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) obj;
                wh1Var.m = tL_premium_boostsStatus.next_level_boosts <= 0;
                wh1Var.a(tL_premium_myBoosts);
                rfcVar.a(wh1Var);
                break;
            case 7:
                zv1 zv1Var = (zv1) this.b;
                n67 n67Var = (n67) this.c;
                s67 s67Var = (s67) this.d;
                Long l = (Long) obj;
                if (n67Var != null) {
                    ArrayList arrayList2 = n67Var.d;
                    int i5 = 0;
                    while (i5 < arrayList2.size()) {
                        if (!zv1Var.getSendMessagesHelper().j0(l.longValue(), (s67) arrayList2.get(i5), false)) {
                            z = false;
                        }
                        i5++;
                        z = z;
                    }
                    if (z && zv1Var.g4 == 0) {
                        zv1Var.ea(false);
                        break;
                    }
                } else if (zv1Var.getSendMessagesHelper().j0(l.longValue(), s67Var, false)) {
                    zv1Var.Hd(false);
                    if (zv1Var.g4 == 0) {
                        zv1Var.ea(false);
                        break;
                    }
                }
                break;
            case 8:
                zv1 zv1Var2 = (zv1) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str6 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (zv1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", rw2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str6.startsWith("+")) {
                        TLRPC.User f = zv1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            fd4.g(e2, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                mz2 mz2Var = new mz2();
                                mz2Var.a = split[2];
                                String str7 = split[0];
                                mz2Var.c = str7;
                                mz2Var.d = split[1];
                                List list2 = (List) hashMap.get(str7);
                                if (list2 == null) {
                                    String str8 = split[0];
                                    ArrayList arrayList4 = new ArrayList();
                                    hashMap.put(str8, arrayList4);
                                    list2 = arrayList4;
                                }
                                list2.add(mz2Var);
                            } else {
                                bufferedReader.close();
                                String str9 = f.phone;
                                int i6 = 4;
                                while (true) {
                                    if (i6 >= 1) {
                                        List list3 = (List) hashMap.get(str9.substring(0, i6));
                                        if (list3 == null || list3.size() <= 0) {
                                            i6--;
                                        } else {
                                            String str10 = ((mz2) list3.get(0)).c;
                                            if (str10.endsWith("0") && str6.startsWith("0")) {
                                                str6 = str6.substring(1);
                                            }
                                            str6 = te4.y("+", str10, str6);
                                            b2 = 1;
                                        }
                                    }
                                }
                                if (b2 == 0) {
                                    Context context = a.b;
                                    String upperCase = context != null ? ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US) : Locale.getDefault().getCountry();
                                    if (upperCase.endsWith("0") && str6.startsWith("0")) {
                                        str6 = str6.substring(1);
                                    }
                                    str6 = te4.y("+", upperCase, str6);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str6);
                    contentValues.put("data2", (Integer) 2);
                    arrayList3.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList3);
                    zv1Var2.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 9:
                ((zv1) this.b).k9((TLRPC.TL_attachMenuBot) this.d, (TLRPC.User) this.c);
                break;
            case 10:
                jv1 jv1Var = (jv1) this.b;
                ie ieVar2 = (ie) this.c;
                bd2 bd2Var = (bd2) this.d;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                ieVar2.b(200L);
                boolean z2 = jv1Var.a.getMessagesController().m4.l.f && !TextUtils.isEmpty(jv1Var.a.getMessagesController().m4.X2.f);
                boolean z3 = (contentsettings == null || !contentsettings.sensitive_can_change) && z2;
                boolean[] zArr2 = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(jv1Var.a.getParentActivity());
                byte b3 = 9;
                if (z2) {
                    zArr2[0] = true;
                } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                    ai2 ai2Var = new ai2(1, jv1Var.a.getResourceProvider(), jv1Var.a.getParentActivity());
                    ai2Var.setBackground(brb.L0(false));
                    ai2Var.e(nd6.M0(2131748204, null), "", zArr2[0], false, false);
                    ai2Var.setPadding(nd6.a0 ? hm.L(16.0f) : hm.L(8.0f), 0, nd6.a0 ? hm.L(8.0f) : hm.L(16.0f), 0);
                    frameLayout.addView(ai2Var, dve.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    ai2Var.setOnClickListener(new df(zArr2, b3));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, jv1Var.a.getResourceProvider(), jv1Var.a.getParentActivity());
                alertDialog$Builder.a.S = nd6.M0(2131748195, null);
                alertDialog$Builder.a.U = nd6.M0(z3 ? 2131748197 : 2131748198, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.H = (byte) 9;
                alertDialog$Builder.g(nd6.M0(z3 ? 2131748196 : 2131752538, null), null);
                if (!z3) {
                    alertDialog$Builder.j(nd6.M0(2131748203, null), new sg(jv1Var, bd2Var, zArr2, z2, contentsettings));
                }
                jv1Var.a.showDialog(alertDialog$Builder.a);
                break;
            case 11:
                jv1 jv1Var2 = (jv1) this.b;
                s67 s67Var2 = (s67) this.c;
                tu1 tu1Var = (tu1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    zv1 zv1Var3 = jv1Var2.a;
                    int D0 = s67Var2.D0();
                    TLRPC.MessageMedia n1 = s67.n1(s67Var2.k);
                    if (n1 instanceof TLRPC.TL_messageMediaDice) {
                        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) n1).game_outcome;
                    }
                    y0 y0Var = new y0(jv1Var2, s67Var2, (byte) 26);
                    int i7 = nta.Y1;
                    TLRPC.EmojiGameInfo emojiGameInfo = ye7.t1(zv1Var3.getCurrentAccount()).n5;
                    if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                        long j = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).prev_stake;
                        c31 c31Var = new c31(zv1Var3.getContext(), zv1Var3.getResourceProvider());
                        c31Var.a.setScaleX(1.25f);
                        c31Var.a.setScaleY(1.25f);
                        if (D0 == 1) {
                            c31Var.a.setImageResource(R.drawable.dice1);
                        } else if (D0 == 2) {
                            c31Var.a.setImageResource(R.drawable.dice2);
                        } else {
                            t49 t49Var = c31Var.a;
                            if (D0 == 3) {
                                t49Var.setImageResource(R.drawable.dice3);
                            } else if (D0 == 4) {
                                t49Var.setImageResource(R.drawable.dice4);
                            } else if (D0 == 5) {
                                t49Var.setImageResource(R.drawable.dice5);
                            } else if (D0 == 6) {
                                t49Var.setImageResource(R.drawable.dice6);
                            } else {
                                t49Var.setScaleX(0.8f);
                                c31Var.a.setScaleY(0.8f);
                                c31Var.a.setImageDrawable(uw3.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(nd6.M0(2131744861, null));
                        spannableStringBuilder2.append((CharSequence) h2b.K0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) z51.b(nd6.M0(2131744859, null), new naa((Object) zv1Var3, (Object) y0Var, (byte) 12), zv1Var3.getResourceProvider(), null));
                        hm.B2(c31Var.b);
                        y51 y51Var = new y51(zv1Var3.getContext());
                        c31Var.b = y51Var;
                        y51Var.setSingleLine();
                        c31Var.b.setTypeface(Typeface.SANS_SERIF);
                        c31Var.b.setTextSize(1, 15.0f);
                        c31Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        c31Var.b.setPadding(0, hm.L(8.0f), 0, hm.L(8.0f));
                        c31Var.addView(c31Var.b, dve.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        c31Var.b.setText(h2b.S0(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        asb.G(c31Var.b, brb.xj, zv1Var3.getResourceProvider());
                        c31Var.setTextColor(brb.v0(brb.yj, zv1Var3.getResourceProvider()));
                        c31Var.b.setSingleLine(false);
                        c31Var.b.setMaxLines(2);
                        t31 t31Var = new t31(zv1Var3.getResourceProvider(), zv1Var3.getContext(), true);
                        t31Var.e(nd6.M0(2131744860, null));
                        t31Var.b = new kta(y0Var, j, b2);
                        c31Var.setButton(t31Var);
                        d41.b0(zv1Var3).b(c31Var, 2750).j();
                        break;
                    }
                } else {
                    tu1Var.run();
                    break;
                }
                break;
            case 12:
                d82 d82Var = (d82) this.b;
                zv1 zv1Var4 = (zv1) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                Long l2 = (Long) obj;
                if (zv1Var4.X7()) {
                    jk.I(zv1Var4.getParentActivity(), zv1Var4.a(), new jf((Object) d82Var, (Object) tL_messageMediaToDo, (Object) l2, (byte) 24));
                    break;
                } else {
                    d82Var.k0.a(tL_messageMediaToDo, null, null, null, true, 0, l2.longValue());
                    d82Var.b.a(true);
                    break;
                }
            case 13:
                ((bl3) this.b).c4((TLRPC.TL_attachMenuBot) this.c, (LaunchActivity) this.d);
                break;
            case 14:
                bl3 bl3Var = (bl3) this.b;
                ie ieVar3 = (ie) this.c;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                ieVar3.q(150L);
                Boolean bool4 = bl3Var.H.bot_participant;
                if (bool4 == null || !bool4.booleanValue()) {
                    runnable.run();
                    break;
                } else {
                    bl3Var.getMessagesController().k(l3.longValue(), bl3Var.getMessagesController().Y1(Long.valueOf(bl3Var.I)), null, bl3Var, false, runnable, new te(runnable, (byte) 11));
                    break;
                }
            case 15:
                s24 s24Var = (s24) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ArrayList arrayList6 = (ArrayList) obj;
                int size = arrayList6.size();
                while (i2 < size) {
                    Object obj2 = arrayList6.get(i2);
                    i2++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj2;
                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                        arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                        TLRPC.TL_messages_stickerSet m0 = iu6.d0(s24Var.a.G.d1).m0(iu6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = m0 != null ? m0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList5.add(new m24(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                break;
            case 16:
                t94 t94Var = (t94) this.b;
                s94 s94Var = (s94) this.c;
                s67 s67Var3 = (s67) this.d;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) obj;
                t94Var.b.put(s94Var.b, tL_factCheck);
                s67Var3.k.factcheck = tL_factCheck;
                break;
            case 17:
                Utilities.d.c(new bp1((ae4) this.b, (String) this.c, (String) this.d, (l8b) obj, (byte) 19));
                break;
            case 18:
                c cVar = (c) this.b;
                kfc kfcVar = (kfc) this.c;
                String str11 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    kfcVar.a(null, null);
                    break;
                } else {
                    TL_wallet.walletUserAddress walletuseraddress = new TL_wallet.walletUserAddress();
                    walletuseraddress.user_id = 0L;
                    walletuseraddress.address = str11;
                    walletuseraddress.public_key = bArr;
                    cVar.P.put(str11, walletuseraddress);
                    kfcVar.a(walletuseraddress, null);
                    break;
                }
            case 19:
                c cVar2 = (c) this.b;
                rfc rfcVar2 = (rfc) this.c;
                Runnable runnable3 = (Runnable) this.d;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, rfcVar2);
                cVar2.r.put(wallettransaction, runnable3);
                break;
            case 20:
                s65 s65Var = (s65) this.b;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                p72 p72Var = (p72) this.d;
                s65Var.getClass();
                hm.c3(new bp1(s65Var, tonconnectsession, (String) obj, p72Var, (byte) 27));
                break;
            case 21:
                s65 s65Var2 = (s65) this.b;
                o65 o65Var = (o65) this.c;
                m82 m82Var = (m82) this.d;
                String str12 = (String) obj;
                s65Var2.getClass();
                o65Var.p = !o65Var.n && !s65Var2.i(o65Var) && s65Var2.A(o65Var) && str12 == null;
                m82Var.a(null, str12);
                break;
            case 22:
                s65 s65Var3 = (s65) this.b;
                o65 o65Var2 = (o65) this.c;
                rfc rfcVar3 = (rfc) this.d;
                String str13 = (String) obj;
                o65Var2.m = false;
                if (o65Var2.r == null && s65Var3.g == o65Var2) {
                    s65Var3.g = null;
                }
                rfcVar3.a(str13);
                break;
            case 23:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                l11 l11Var = (l11) this.c;
                int[] iArr = (int[]) this.d;
                Long l4 = (Long) obj;
                String str14 = LaunchActivity.C1;
                if (l11Var != null) {
                    l11Var.b();
                }
                if ((l4 != null ? ye7.t1(launchActivity.P).c2(l4.longValue()) : null) != null) {
                    new rz4(launchActivity, iArr[0], l4.longValue(), null, null).show();
                    break;
                } else {
                    e Q = LaunchActivity.Q();
                    if (Q != null && (Q instanceof zv1)) {
                        ((zv1) Q).Qb();
                        break;
                    }
                }
                break;
            case 24:
                j66 j66Var = (j66) this.b;
                jc6 jc6Var = (jc6) this.c;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) this.d;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj;
                jc6Var.setLoading(false);
                if (tL_premium_boostsStatus2 != null) {
                    j66Var.W1.boosts++;
                    if (j66Var.c2 == 32 && (O0 = ye7.t1(j66Var.a).O0(-j66Var.V1)) != null) {
                        O0.boosts_applied++;
                    }
                    j66Var.l1();
                    j66Var.r1(tL_premium_boostsStatus2, j66Var.Z1);
                    wh1 wh1Var2 = j66Var.X1;
                    wh1Var2.m = j66Var.W1.next_level_boosts <= 0;
                    wh1Var2.l = true;
                    wh1Var2.a(tL_premium_myBoosts2);
                    j66Var.n1();
                    break;
                }
                break;
            case 25:
                c86 c86Var = (c86) this.b;
                TLRPC.User[] userArr = (TLRPC.User[]) this.c;
                y75 y75Var = (y75) this.d;
                Long l5 = (Long) obj;
                TLRPC.User Y1 = l5 == null ? null : ye7.t1(c86Var.b).Y1(l5);
                userArr[0] = Y1;
                if (Y1 == null) {
                    c86Var.c();
                    yqb.x(null, 2131747833, c86.d(), null);
                    break;
                } else {
                    y75Var.run();
                    break;
                }
            case 26:
                boolean[] zArr3 = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                ct6 ct6Var = (ct6) this.d;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr3[0]) {
                    arrayListArr[0] = arrayList7;
                    ct6Var.run();
                    zArr3[0] = true;
                    break;
                }
                break;
            case 27:
                String str15 = (String) this.b;
                df0 df0Var = (df0) this.c;
                String str16 = (String) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null) {
                    ArrayList j2 = uw3.j(str15, null);
                    for (int i8 = 0; i8 < j2.size(); i8++) {
                        ((sw3) j2.get(i8)).c = uw3.c(((sw3) j2.get(i8)).c.toString());
                    }
                    int i9 = 0;
                    while (true) {
                        if (i9 < tL_messages_stickerSet.documents.size()) {
                            document = tL_messages_stickerSet.documents.get(i9);
                            int size2 = j2.size();
                            int i10 = 0;
                            while (i10 < size2) {
                                Object obj3 = j2.get(i10);
                                i10++;
                                sw3 sw3Var = (sw3) obj3;
                                for (0; i < tL_messages_stickerSet.packs.size(); i + 1) {
                                    i = (tL_messages_stickerSet.packs.get(i).documents.contains(Long.valueOf(document.id)) && TextUtils.equals(uw3.c(tL_messages_stickerSet.packs.get(i).emoticon), sw3Var.c)) ? 0 : i + 1;
                                }
                            }
                        } else {
                            document = null;
                        }
                        i9++;
                    }
                    if (document != null) {
                        df0Var.q(ep5.b(document), str16, sq3.f(document, brb.m6, 0.2f, null), document);
                        df0Var.invalidate();
                        break;
                    }
                }
                break;
            case 28:
                boolean[] zArr4 = (boolean[]) this.b;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.c;
                eb7 eb7Var = (eb7) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (!zArr4[0]) {
                    if (userFull != null) {
                        botInfoArr[0] = userFull.bot_info;
                    }
                    hm.c3(eb7Var);
                    break;
                }
                break;
            default:
                nv7.v((TL_stars.TL_starGiftUnique) this.b, nd6.a0(null, null, !((Boolean) obj).booleanValue() ? 2131749549 : ((Boolean) this.c).booleanValue() ? 2131749546 : 2131749547, (String) this.d));
                break;
        }
    }
}
