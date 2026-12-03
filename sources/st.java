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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class st implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ st(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // pic
    public final void a(Object obj) {
        Uri uri;
        Intent intent;
        BufferedReader bufferedReader;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.ChatFull N0;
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
                    ol.c(spannableStringBuilder, 1, false, true);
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
                        kw0 webView = mVar.getWebView();
                        String str2 = l1a.a().b;
                        webView.loadUrl(str2 != null ? str2 + URLEncoder.encode(str) : null);
                        break;
                    } else {
                        if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                            str = k11.x(uri, "https", null, uri.getEncodedPath(), "/");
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
                yg7.s1(oVar2.Y).m(str3, true);
                if (!TextUtils.isEmpty(str4) && !TextUtils.equals(str4, str3)) {
                    yg7.s1(oVar2.Y).m(str4, true);
                }
                if (bool.booleanValue()) {
                    LaunchActivity.J1 = new kt(oVar2, b);
                    break;
                } else {
                    oVar2.a0();
                    break;
                }
                break;
            case 2:
                sz szVar = (sz) this.b;
                ((boolean[]) this.c)[0] = false;
                new p5(szVar.getContext(), (rtb) this.d, szVar.c2, (List) obj).show();
                break;
            case 3:
                d00 d00Var = (d00) this.b;
                boolean[] zArr = (boolean[]) this.c;
                rtb rtbVar = (rtb) this.d;
                List list = (List) obj;
                zArr[0] = false;
                if (d00Var.d2 != null) {
                    new p5(d00Var.getContext(), rtbVar, d00Var.d2, list).show();
                    d00Var.dismiss();
                    break;
                }
                break;
            case 4:
                f30 f30Var = (f30) this.b;
                pd pdVar = (pd) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj;
                if (inputFile == null) {
                    pdVar.dismiss();
                    break;
                } else {
                    TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                    tL_messages_uploadMedia.peer = yg7.s1(f30Var.a).j1(xgc.h(f30Var.a).e());
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                    tL_inputMediaUploadedDocument.file = inputFile;
                    tL_inputMediaUploadedDocument.mime_type = document2.mime_type;
                    tL_inputMediaUploadedDocument.attributes.addAll(document2.attributes);
                    ConnectionsManager.getInstance(f30Var.a).sendRequest(tL_messages_uploadMedia, new xl(f30Var, pdVar, true ? (byte) 1 : (byte) 0));
                    break;
                }
            case 5:
                ow0 ow0Var = (ow0) this.b;
                String str5 = (String) this.c;
                mw0 mw0Var = (mw0) this.d;
                Boolean bool2 = (Boolean) obj;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool2.booleanValue() ? TextUtils.isEmpty(str5) ? "removed" : "updated" : "failed");
                    ow0Var.u(mw0Var, "biometry_token_updated", jSONObject);
                    break;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 6:
                xh1 xh1Var = (xh1) this.b;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) this.c;
                pic picVar = (pic) this.d;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) obj;
                xh1Var.m = tL_premium_boostsStatus.next_level_boosts <= 0;
                xh1Var.a(tL_premium_myBoosts);
                picVar.a(xh1Var);
                break;
            case 7:
                bw1 bw1Var = (bw1) this.b;
                n87 n87Var = (n87) this.c;
                s87 s87Var = (s87) this.d;
                Long l = (Long) obj;
                if (n87Var != null) {
                    ArrayList arrayList2 = n87Var.d;
                    int i5 = 0;
                    while (i5 < arrayList2.size()) {
                        if (!bw1Var.getSendMessagesHelper().j0(l.longValue(), (s87) arrayList2.get(i5), false)) {
                            z = false;
                        }
                        i5++;
                        z = z;
                    }
                    if (z && bw1Var.g4 == 0) {
                        bw1Var.da(false);
                        break;
                    }
                } else if (bw1Var.getSendMessagesHelper().j0(l.longValue(), s87Var, false)) {
                    bw1Var.Gd(false);
                    if (bw1Var.g4 == 0) {
                        bw1Var.da(false);
                        break;
                    }
                }
                break;
            case 8:
                bw1 bw1Var2 = (bw1) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str6 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (bw1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", ix2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str6.startsWith("+")) {
                        TLRPC.User f = bw1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            ue4.g(e2, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                d03 d03Var = new d03();
                                d03Var.a = split[2];
                                String str7 = split[0];
                                d03Var.c = str7;
                                d03Var.d = split[1];
                                List list2 = (List) hashMap.get(str7);
                                if (list2 == null) {
                                    String str8 = split[0];
                                    ArrayList arrayList4 = new ArrayList();
                                    hashMap.put(str8, arrayList4);
                                    list2 = arrayList4;
                                }
                                list2.add(d03Var);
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
                                            String str10 = ((d03) list3.get(0)).c;
                                            if (str10.endsWith("0") && str6.startsWith("0")) {
                                                str6 = str6.substring(1);
                                            }
                                            str6 = ig4.y("+", str10, str6);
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
                                    str6 = ig4.y("+", upperCase, str6);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str6);
                    contentValues.put("data2", (Integer) 2);
                    arrayList3.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList3);
                    bw1Var2.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 9:
                ((bw1) this.b).j9((TLRPC.TL_attachMenuBot) this.d, (TLRPC.User) this.c);
                break;
            case 10:
                lv1 lv1Var = (lv1) this.b;
                pd pdVar2 = (pd) this.c;
                ld2 ld2Var = (ld2) this.d;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                pdVar2.b(200L);
                boolean z2 = lv1Var.a.getMessagesController().l4.l.f && !TextUtils.isEmpty(lv1Var.a.getMessagesController().l4.Z2.f);
                boolean z3 = (contentsettings == null || !contentsettings.sensitive_can_change) && z2;
                boolean[] zArr2 = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(lv1Var.a.getParentActivity());
                byte b3 = 9;
                if (z2) {
                    zArr2[0] = true;
                } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                    ii2 ii2Var = new ii2(1, lv1Var.a.getResourceProvider(), lv1Var.a.getParentActivity());
                    ii2Var.setBackground(wtb.L0(false));
                    ii2Var.e(of6.M0(2131748225, null), "", zArr2[0], false, false);
                    ii2Var.setPadding(of6.a0 ? ol.M(16.0f) : ol.M(8.0f), 0, of6.a0 ? ol.M(8.0f) : ol.M(16.0f), 0);
                    frameLayout.addView(ii2Var, sye.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    ii2Var.setOnClickListener(new ke(zArr2, b3));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, lv1Var.a.getResourceProvider(), lv1Var.a.getParentActivity());
                alertDialog$Builder.a.S = of6.M0(2131748216, null);
                alertDialog$Builder.a.U = of6.M0(z3 ? 2131748218 : 2131748219, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.H = (byte) 9;
                alertDialog$Builder.g(of6.M0(z3 ? 2131748217 : 2131752562, null), null);
                if (!z3) {
                    alertDialog$Builder.j(of6.M0(2131748224, null), new zf(lv1Var, ld2Var, zArr2, z2, contentsettings));
                }
                lv1Var.a.showDialog(alertDialog$Builder.a);
                break;
            case 11:
                lv1 lv1Var2 = (lv1) this.b;
                s87 s87Var2 = (s87) this.c;
                vu1 vu1Var = (vu1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    bw1 bw1Var3 = lv1Var2.a;
                    int D0 = s87Var2.D0();
                    TLRPC.MessageMedia n1 = s87.n1(s87Var2.k);
                    if (n1 instanceof TLRPC.TL_messageMediaDice) {
                        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) n1).game_outcome;
                    }
                    y0 y0Var = new y0(lv1Var2, s87Var2, (byte) 25);
                    int i7 = jwa.U1;
                    TLRPC.EmojiGameInfo emojiGameInfo = yg7.s1(bw1Var3.getCurrentAccount()).m5;
                    if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                        long j = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).prev_stake;
                        a31 a31Var = new a31(bw1Var3.getContext(), bw1Var3.getResourceProvider());
                        a31Var.a.setScaleX(1.25f);
                        a31Var.a.setScaleY(1.25f);
                        if (D0 == 1) {
                            a31Var.a.setImageResource(R.drawable.dice1);
                        } else if (D0 == 2) {
                            a31Var.a.setImageResource(R.drawable.dice2);
                        } else {
                            n79 n79Var = a31Var.a;
                            if (D0 == 3) {
                                n79Var.setImageResource(R.drawable.dice3);
                            } else if (D0 == 4) {
                                n79Var.setImageResource(R.drawable.dice4);
                            } else if (D0 == 5) {
                                n79Var.setImageResource(R.drawable.dice5);
                            } else if (D0 == 6) {
                                n79Var.setImageResource(R.drawable.dice6);
                            } else {
                                n79Var.setScaleX(0.8f);
                                a31Var.a.setScaleY(0.8f);
                                a31Var.a.setImageDrawable(sx3.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(of6.M0(2131744879, null));
                        spannableStringBuilder2.append((CharSequence) e5b.K0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) x51.b(of6.M0(2131744877, null), new jca((Object) bw1Var3, (Object) y0Var, (byte) 16), bw1Var3.getResourceProvider(), null));
                        ol.C2(a31Var.b);
                        w51 w51Var = new w51(bw1Var3.getContext());
                        a31Var.b = w51Var;
                        w51Var.setSingleLine();
                        a31Var.b.setTypeface(Typeface.SANS_SERIF);
                        a31Var.b.setTextSize(1, 15.0f);
                        a31Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        a31Var.b.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
                        a31Var.addView(a31Var.b, sye.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        a31Var.b.setText(e5b.S0(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        uub.G(a31Var.b, wtb.xj, bw1Var3.getResourceProvider());
                        a31Var.setTextColor(wtb.v0(wtb.yj, bw1Var3.getResourceProvider()));
                        a31Var.b.setSingleLine(false);
                        a31Var.b.setMaxLines(2);
                        r31 r31Var = new r31(bw1Var3.getResourceProvider(), bw1Var3.getContext(), true);
                        r31Var.e(of6.M0(2131744878, null));
                        r31Var.b = new gwa(y0Var, j, b2);
                        a31Var.setButton(r31Var);
                        b41.b0(bw1Var3).b(a31Var, 2750).j();
                        break;
                    }
                } else {
                    vu1Var.run();
                    break;
                }
                break;
            case 12:
                o82 o82Var = (o82) this.b;
                bw1 bw1Var4 = (bw1) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                Long l2 = (Long) obj;
                if (bw1Var4.W7()) {
                    qj.J(bw1Var4.getParentActivity(), bw1Var4.a(), new pe((Object) o82Var, (Object) tL_messageMediaToDo, (Object) l2, (byte) 24));
                    break;
                } else {
                    o82Var.v0.a(tL_messageMediaToDo, null, null, null, true, 0, l2.longValue());
                    o82Var.d.W(true);
                    break;
                }
            case 13:
                ((rl3) this.b).c4((TLRPC.TL_attachMenuBot) this.c, (LaunchActivity) this.d);
                break;
            case 14:
                rl3 rl3Var = (rl3) this.b;
                pd pdVar3 = (pd) this.c;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                pdVar3.q(150L);
                Boolean bool4 = rl3Var.H.bot_participant;
                if (bool4 == null || !bool4.booleanValue()) {
                    runnable.run();
                    break;
                } else {
                    rl3Var.getMessagesController().k(l3.longValue(), rl3Var.getMessagesController().X1(Long.valueOf(rl3Var.I)), null, rl3Var, false, runnable, new ae(runnable, (byte) 11));
                    break;
                }
            case 15:
                q34 q34Var = (q34) this.b;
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
                        TLRPC.TL_messages_stickerSet m0 = gw6.d0(q34Var.a.G.d1).m0(gw6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = m0 != null ? m0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList5.add(new k34(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                break;
            case 16:
                qa4 qa4Var = (qa4) this.b;
                pa4 pa4Var = (pa4) this.c;
                s87 s87Var3 = (s87) this.d;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) obj;
                qa4Var.b.put(pa4Var.b, tL_factCheck);
                s87Var3.k.factcheck = tL_factCheck;
                break;
            case 17:
                Utilities.d.c(new cp1((pf4) this.b, (String) this.c, (String) this.d, (ibb) obj, (byte) 19));
                break;
            case 18:
                c cVar = (c) this.b;
                iic iicVar = (iic) this.c;
                String str11 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    iicVar.a(null, null);
                    break;
                } else {
                    TL_wallet.walletUserAddress walletuseraddress = new TL_wallet.walletUserAddress();
                    walletuseraddress.user_id = 0L;
                    walletuseraddress.address = str11;
                    walletuseraddress.public_key = bArr;
                    cVar.P.put(str11, walletuseraddress);
                    iicVar.a(walletuseraddress, null);
                    break;
                }
            case 19:
                c cVar2 = (c) this.b;
                pic picVar2 = (pic) this.c;
                Runnable runnable3 = (Runnable) this.d;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, picVar2);
                cVar2.r.put(wallettransaction, runnable3);
                break;
            case 20:
                y65 y65Var = (y65) this.b;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) this.c;
                c cVar3 = (c) this.d;
                if (((Boolean) obj).booleanValue()) {
                    y65Var.h(walletstakinginfo);
                } else {
                    y65Var.m();
                    y65Var.g(true);
                }
                cVar3.M();
                break;
            case 21:
                r85 r85Var = (r85) this.b;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                a82 a82Var = (a82) this.d;
                r85Var.getClass();
                ol.d3(new cp1(r85Var, tonconnectsession, (String) obj, a82Var, (byte) 27));
                break;
            case 22:
                r85 r85Var2 = (r85) this.b;
                n85 n85Var = (n85) this.c;
                y82 y82Var = (y82) this.d;
                String str12 = (String) obj;
                r85Var2.getClass();
                n85Var.p = !n85Var.n && !r85Var2.i(n85Var) && r85Var2.A(n85Var) && str12 == null;
                y82Var.a(null, str12);
                break;
            case 23:
                r85 r85Var3 = (r85) this.b;
                n85 n85Var2 = (n85) this.c;
                pic picVar3 = (pic) this.d;
                String str13 = (String) obj;
                n85Var2.m = false;
                if (n85Var2.r == null && r85Var3.g == n85Var2) {
                    r85Var3.g = null;
                }
                picVar3.a(str13);
                break;
            case 24:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                j11 j11Var = (j11) this.c;
                int[] iArr = (int[]) this.d;
                Long l4 = (Long) obj;
                String str14 = LaunchActivity.C1;
                if (j11Var != null) {
                    j11Var.b();
                }
                if ((l4 != null ? yg7.s1(launchActivity.P).b2(l4.longValue()) : null) != null) {
                    new g15(launchActivity, iArr[0], l4.longValue(), null, null).show();
                    break;
                } else {
                    e Q = LaunchActivity.Q();
                    if (Q != null && (Q instanceof bw1)) {
                        ((bw1) Q).Qb();
                        break;
                    }
                }
                break;
            case 25:
                i86 i86Var = (i86) this.b;
                je6 je6Var = (je6) this.c;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) this.d;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj;
                je6Var.setLoading(false);
                if (tL_premium_boostsStatus2 != null) {
                    i86Var.S1.boosts++;
                    if (i86Var.Y1 == 32 && (N0 = yg7.s1(i86Var.a).N0(-i86Var.R1)) != null) {
                        N0.boosts_applied++;
                    }
                    i86Var.f1();
                    i86Var.l1(tL_premium_boostsStatus2, i86Var.V1);
                    xh1 xh1Var2 = i86Var.T1;
                    xh1Var2.m = i86Var.S1.next_level_boosts <= 0;
                    xh1Var2.l = true;
                    xh1Var2.a(tL_premium_myBoosts2);
                    i86Var.h1();
                    break;
                }
                break;
            case 26:
                ba6 ba6Var = (ba6) this.b;
                TLRPC.User[] userArr = (TLRPC.User[]) this.c;
                y95 y95Var = (y95) this.d;
                Long l5 = (Long) obj;
                TLRPC.User X1 = l5 == null ? null : yg7.s1(ba6Var.b).X1(l5);
                userArr[0] = X1;
                if (X1 == null) {
                    ba6Var.c();
                    ttb.x(null, 2131747852, ba6.d(), null);
                    break;
                } else {
                    y95Var.run();
                    break;
                }
            case 27:
                boolean[] zArr3 = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                av6 av6Var = (av6) this.d;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr3[0]) {
                    arrayListArr[0] = arrayList7;
                    av6Var.run();
                    zArr3[0] = true;
                    break;
                }
                break;
            case 28:
                String str15 = (String) this.b;
                af0 af0Var = (af0) this.c;
                String str16 = (String) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null) {
                    ArrayList j2 = sx3.j(str15, null);
                    for (int i8 = 0; i8 < j2.size(); i8++) {
                        ((qx3) j2.get(i8)).c = sx3.c(((qx3) j2.get(i8)).c.toString());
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
                                qx3 qx3Var = (qx3) obj3;
                                for (0; i < tL_messages_stickerSet.packs.size(); i + 1) {
                                    i = (tL_messages_stickerSet.packs.get(i).documents.contains(Long.valueOf(document.id)) && TextUtils.equals(sx3.c(tL_messages_stickerSet.packs.get(i).emoticon), qx3Var.c)) ? 0 : i + 1;
                                }
                            }
                        } else {
                            document = null;
                        }
                        i9++;
                    }
                    if (document != null) {
                        af0Var.q(cr5.b(document), str16, mr3.f(document, wtb.m6, 0.2f, null), document);
                        af0Var.invalidate();
                        break;
                    }
                }
                break;
            default:
                boolean[] zArr4 = (boolean[]) this.b;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.c;
                dd7 dd7Var = (dd7) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (!zArr4[0]) {
                    if (userFull != null) {
                        botInfoArr[0] = userFull.bot_info;
                    }
                    ol.d3(dd7Var);
                    break;
                }
                break;
        }
    }
}
