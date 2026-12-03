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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tt implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tt(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // qic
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
                    pl.c(spannableStringBuilder, 1, false, true);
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
                        lw0 webView = mVar.getWebView();
                        String str2 = m1a.a().b;
                        webView.loadUrl(str2 != null ? str2 + URLEncoder.encode(str) : null);
                        break;
                    } else {
                        if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                            str = l11.x(uri, "https", null, uri.getEncodedPath(), "/");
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
                ah7.s1(oVar2.Y).m(str3, true);
                if (!TextUtils.isEmpty(str4) && !TextUtils.equals(str4, str3)) {
                    ah7.s1(oVar2.Y).m(str4, true);
                }
                if (bool.booleanValue()) {
                    LaunchActivity.J1 = new lt(oVar2, b);
                    break;
                } else {
                    oVar2.a0();
                    break;
                }
                break;
            case 2:
                tz tzVar = (tz) this.b;
                ((boolean[]) this.c)[0] = false;
                new p5(tzVar.getContext(), (stb) this.d, tzVar.c2, (List) obj).show();
                break;
            case 3:
                e00 e00Var = (e00) this.b;
                boolean[] zArr = (boolean[]) this.c;
                stb stbVar = (stb) this.d;
                List list = (List) obj;
                zArr[0] = false;
                if (e00Var.d2 != null) {
                    new p5(e00Var.getContext(), stbVar, e00Var.d2, list).show();
                    e00Var.dismiss();
                    break;
                }
                break;
            case 4:
                g30 g30Var = (g30) this.b;
                qd qdVar = (qd) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj;
                if (inputFile == null) {
                    qdVar.dismiss();
                    break;
                } else {
                    TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                    tL_messages_uploadMedia.peer = ah7.s1(g30Var.a).j1(ygc.h(g30Var.a).e());
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                    tL_inputMediaUploadedDocument.file = inputFile;
                    tL_inputMediaUploadedDocument.mime_type = document2.mime_type;
                    tL_inputMediaUploadedDocument.attributes.addAll(document2.attributes);
                    ConnectionsManager.getInstance(g30Var.a).sendRequest(tL_messages_uploadMedia, new yl(g30Var, qdVar, true ? (byte) 1 : (byte) 0));
                    break;
                }
            case 5:
                pw0 pw0Var = (pw0) this.b;
                String str5 = (String) this.c;
                nw0 nw0Var = (nw0) this.d;
                Boolean bool2 = (Boolean) obj;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool2.booleanValue() ? TextUtils.isEmpty(str5) ? "removed" : "updated" : "failed");
                    pw0Var.u(nw0Var, "biometry_token_updated", jSONObject);
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 6:
                yh1 yh1Var = (yh1) this.b;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) this.c;
                qic qicVar = (qic) this.d;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) obj;
                yh1Var.m = tL_premium_boostsStatus.next_level_boosts <= 0;
                yh1Var.a(tL_premium_myBoosts);
                qicVar.a(yh1Var);
                break;
            case 7:
                cw1 cw1Var = (cw1) this.b;
                p87 p87Var = (p87) this.c;
                u87 u87Var = (u87) this.d;
                Long l = (Long) obj;
                if (p87Var != null) {
                    ArrayList arrayList2 = p87Var.d;
                    int i5 = 0;
                    while (i5 < arrayList2.size()) {
                        if (!cw1Var.getSendMessagesHelper().j0(l.longValue(), (u87) arrayList2.get(i5), false)) {
                            z = false;
                        }
                        i5++;
                        z = z;
                    }
                    if (z && cw1Var.g4 == 0) {
                        cw1Var.da(false);
                        break;
                    }
                } else if (cw1Var.getSendMessagesHelper().j0(l.longValue(), u87Var, false)) {
                    cw1Var.Gd(false);
                    if (cw1Var.g4 == 0) {
                        cw1Var.da(false);
                        break;
                    }
                }
                break;
            case 8:
                cw1 cw1Var2 = (cw1) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str6 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (cw1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", jx2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str6.startsWith("+")) {
                        TLRPC.User f = cw1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            ve4.g(e2, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                e03 e03Var = new e03();
                                e03Var.a = split[2];
                                String str7 = split[0];
                                e03Var.c = str7;
                                e03Var.d = split[1];
                                List list2 = (List) hashMap.get(str7);
                                if (list2 == null) {
                                    String str8 = split[0];
                                    ArrayList arrayList4 = new ArrayList();
                                    hashMap.put(str8, arrayList4);
                                    list2 = arrayList4;
                                }
                                list2.add(e03Var);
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
                                            String str10 = ((e03) list3.get(0)).c;
                                            if (str10.endsWith("0") && str6.startsWith("0")) {
                                                str6 = str6.substring(1);
                                            }
                                            str6 = en4.x("+", str10, str6);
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
                                    str6 = en4.x("+", upperCase, str6);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str6);
                    contentValues.put("data2", (Integer) 2);
                    arrayList3.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList3);
                    cw1Var2.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 9:
                ((cw1) this.b).j9((TLRPC.TL_attachMenuBot) this.d, (TLRPC.User) this.c);
                break;
            case 10:
                mv1 mv1Var = (mv1) this.b;
                qd qdVar2 = (qd) this.c;
                md2 md2Var = (md2) this.d;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                qdVar2.b(200L);
                boolean z2 = mv1Var.a.getMessagesController().n4.l.f && !TextUtils.isEmpty(mv1Var.a.getMessagesController().n4.Z2.f);
                boolean z3 = (contentsettings == null || !contentsettings.sensitive_can_change) && z2;
                boolean[] zArr2 = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(mv1Var.a.getParentActivity());
                byte b3 = 9;
                if (z2) {
                    zArr2[0] = true;
                } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                    ji2 ji2Var = new ji2(1, mv1Var.a.getResourceProvider(), mv1Var.a.getParentActivity());
                    ji2Var.setBackground(wtb.L0(false));
                    ji2Var.e(qf6.M0(2131748225, null), "", zArr2[0], false, false);
                    ji2Var.setPadding(qf6.a0 ? pl.M(16.0f) : pl.M(8.0f), 0, qf6.a0 ? pl.M(8.0f) : pl.M(16.0f), 0);
                    frameLayout.addView(ji2Var, sye.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    ji2Var.setOnClickListener(new le(zArr2, b3));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mv1Var.a.getResourceProvider(), mv1Var.a.getParentActivity());
                alertDialog$Builder.a.S = qf6.M0(2131748216, null);
                alertDialog$Builder.a.U = qf6.M0(z3 ? 2131748218 : 2131748219, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.H = (byte) 9;
                alertDialog$Builder.g(qf6.M0(z3 ? 2131748217 : 2131752562, null), null);
                if (!z3) {
                    alertDialog$Builder.j(qf6.M0(2131748224, null), new ag(mv1Var, md2Var, zArr2, z2, contentsettings));
                }
                mv1Var.a.showDialog(alertDialog$Builder.a);
                break;
            case 11:
                mv1 mv1Var2 = (mv1) this.b;
                u87 u87Var2 = (u87) this.c;
                wu1 wu1Var = (wu1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    cw1 cw1Var3 = mv1Var2.a;
                    int D0 = u87Var2.D0();
                    TLRPC.MessageMedia o1 = u87.o1(u87Var2.k);
                    if (o1 instanceof TLRPC.TL_messageMediaDice) {
                        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) o1).game_outcome;
                    }
                    y0 y0Var = new y0(mv1Var2, u87Var2, (byte) 25);
                    int i7 = kwa.U1;
                    TLRPC.EmojiGameInfo emojiGameInfo = ah7.s1(cw1Var3.getCurrentAccount()).o5;
                    if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                        long j = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).prev_stake;
                        b31 b31Var = new b31(cw1Var3.getContext(), cw1Var3.getResourceProvider());
                        b31Var.a.setScaleX(1.25f);
                        b31Var.a.setScaleY(1.25f);
                        if (D0 == 1) {
                            b31Var.a.setImageResource(R.drawable.dice1);
                        } else if (D0 == 2) {
                            b31Var.a.setImageResource(R.drawable.dice2);
                        } else {
                            o79 o79Var = b31Var.a;
                            if (D0 == 3) {
                                o79Var.setImageResource(R.drawable.dice3);
                            } else if (D0 == 4) {
                                o79Var.setImageResource(R.drawable.dice4);
                            } else if (D0 == 5) {
                                o79Var.setImageResource(R.drawable.dice5);
                            } else if (D0 == 6) {
                                o79Var.setImageResource(R.drawable.dice6);
                            } else {
                                o79Var.setScaleX(0.8f);
                                b31Var.a.setScaleY(0.8f);
                                b31Var.a.setImageDrawable(tx3.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(qf6.M0(2131744877, null));
                        spannableStringBuilder2.append((CharSequence) f5b.K0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) y51.b(qf6.M0(2131744875, null), new kca((Object) cw1Var3, (Object) y0Var, (byte) 16), cw1Var3.getResourceProvider(), null));
                        pl.D2(b31Var.b);
                        x51 x51Var = new x51(cw1Var3.getContext());
                        b31Var.b = x51Var;
                        x51Var.setSingleLine();
                        b31Var.b.setTypeface(Typeface.SANS_SERIF);
                        b31Var.b.setTextSize(1, 15.0f);
                        b31Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        b31Var.b.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
                        b31Var.addView(b31Var.b, sye.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        b31Var.b.setText(f5b.S0(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        uub.G(b31Var.b, wtb.xj, cw1Var3.getResourceProvider());
                        b31Var.setTextColor(wtb.v0(wtb.yj, cw1Var3.getResourceProvider()));
                        b31Var.b.setSingleLine(false);
                        b31Var.b.setMaxLines(2);
                        s31 s31Var = new s31(cw1Var3.getResourceProvider(), cw1Var3.getContext(), true);
                        s31Var.e(qf6.M0(2131744876, null));
                        s31Var.b = new hwa(y0Var, j, b2);
                        b31Var.setButton(s31Var);
                        c41.b0(cw1Var3).b(b31Var, 2750).j();
                        break;
                    }
                } else {
                    wu1Var.run();
                    break;
                }
                break;
            case 12:
                p82 p82Var = (p82) this.b;
                cw1 cw1Var4 = (cw1) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                Long l2 = (Long) obj;
                if (cw1Var4.W7()) {
                    rj.J(cw1Var4.getParentActivity(), cw1Var4.a(), new qe((Object) p82Var, (Object) tL_messageMediaToDo, (Object) l2, (byte) 24));
                    break;
                } else {
                    p82Var.v0.a(tL_messageMediaToDo, null, null, null, true, 0, l2.longValue());
                    p82Var.d.W(true);
                    break;
                }
            case 13:
                ((sl3) this.b).c4((TLRPC.TL_attachMenuBot) this.c, (LaunchActivity) this.d);
                break;
            case 14:
                sl3 sl3Var = (sl3) this.b;
                qd qdVar3 = (qd) this.c;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                qdVar3.q(150L);
                Boolean bool4 = sl3Var.H.bot_participant;
                if (bool4 == null || !bool4.booleanValue()) {
                    runnable.run();
                    break;
                } else {
                    sl3Var.getMessagesController().k(l3.longValue(), sl3Var.getMessagesController().X1(Long.valueOf(sl3Var.I)), null, sl3Var, false, runnable, new be(runnable, (byte) 11));
                    break;
                }
            case 15:
                r34 r34Var = (r34) this.b;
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
                        TLRPC.TL_messages_stickerSet m0 = iw6.d0(r34Var.a.G.d1).m0(iw6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = m0 != null ? m0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList5.add(new l34(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                break;
            case 16:
                ra4 ra4Var = (ra4) this.b;
                qa4 qa4Var = (qa4) this.c;
                u87 u87Var3 = (u87) this.d;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) obj;
                ra4Var.b.put(qa4Var.b, tL_factCheck);
                u87Var3.k.factcheck = tL_factCheck;
                break;
            case 17:
                Utilities.d.b(new ep1((rf4) this.b, (String) this.c, (String) this.d, (jbb) obj, (byte) 19));
                break;
            case 18:
                c cVar = (c) this.b;
                jic jicVar = (jic) this.c;
                String str11 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    jicVar.a(null, null);
                    break;
                } else {
                    TL_wallet.walletUserAddress walletuseraddress = new TL_wallet.walletUserAddress();
                    walletuseraddress.user_id = 0L;
                    walletuseraddress.address = str11;
                    walletuseraddress.public_key = bArr;
                    cVar.P.put(str11, walletuseraddress);
                    jicVar.a(walletuseraddress, null);
                    break;
                }
            case 19:
                c cVar2 = (c) this.b;
                qic qicVar2 = (qic) this.c;
                Runnable runnable3 = (Runnable) this.d;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, qicVar2);
                cVar2.r.put(wallettransaction, runnable3);
                break;
            case 20:
                a75 a75Var = (a75) this.b;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) this.c;
                c cVar3 = (c) this.d;
                if (((Boolean) obj).booleanValue()) {
                    a75Var.h(walletstakinginfo);
                } else {
                    a75Var.m();
                    a75Var.g(true);
                }
                cVar3.M();
                break;
            case 21:
                t85 t85Var = (t85) this.b;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                b82 b82Var = (b82) this.d;
                t85Var.getClass();
                pl.e3(new ep1(t85Var, tonconnectsession, (String) obj, b82Var, (byte) 27));
                break;
            case 22:
                t85 t85Var2 = (t85) this.b;
                p85 p85Var = (p85) this.c;
                z82 z82Var = (z82) this.d;
                String str12 = (String) obj;
                t85Var2.getClass();
                p85Var.p = !p85Var.n && !t85Var2.i(p85Var) && t85Var2.A(p85Var) && str12 == null;
                z82Var.a(null, str12);
                break;
            case 23:
                t85 t85Var3 = (t85) this.b;
                p85 p85Var2 = (p85) this.c;
                qic qicVar3 = (qic) this.d;
                String str13 = (String) obj;
                p85Var2.m = false;
                if (p85Var2.r == null && t85Var3.g == p85Var2) {
                    t85Var3.g = null;
                }
                qicVar3.a(str13);
                break;
            case 24:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                k11 k11Var = (k11) this.c;
                int[] iArr = (int[]) this.d;
                Long l4 = (Long) obj;
                String str14 = LaunchActivity.C1;
                if (k11Var != null) {
                    k11Var.b();
                }
                if ((l4 != null ? ah7.s1(launchActivity.P).b2(l4.longValue()) : null) != null) {
                    new i15(launchActivity, iArr[0], l4.longValue(), null, null).show();
                    break;
                } else {
                    e Q = LaunchActivity.Q();
                    if (Q != null && (Q instanceof cw1)) {
                        ((cw1) Q).Qb();
                        break;
                    }
                }
                break;
            case 25:
                k86 k86Var = (k86) this.b;
                le6 le6Var = (le6) this.c;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) this.d;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj;
                le6Var.setLoading(false);
                if (tL_premium_boostsStatus2 != null) {
                    k86Var.S1.boosts++;
                    if (k86Var.Y1 == 32 && (N0 = ah7.s1(k86Var.a).N0(-k86Var.R1)) != null) {
                        N0.boosts_applied++;
                    }
                    k86Var.f1();
                    k86Var.l1(tL_premium_boostsStatus2, k86Var.V1);
                    yh1 yh1Var2 = k86Var.T1;
                    yh1Var2.m = k86Var.S1.next_level_boosts <= 0;
                    yh1Var2.l = true;
                    yh1Var2.a(tL_premium_myBoosts2);
                    k86Var.h1();
                    break;
                }
                break;
            case 26:
                da6 da6Var = (da6) this.b;
                TLRPC.User[] userArr = (TLRPC.User[]) this.c;
                aa5 aa5Var = (aa5) this.d;
                Long l5 = (Long) obj;
                TLRPC.User X1 = l5 == null ? null : ah7.s1(da6Var.b).X1(l5);
                userArr[0] = X1;
                if (X1 == null) {
                    da6Var.c();
                    zzb.x(null, 2131747852, da6.d(), null);
                    break;
                } else {
                    aa5Var.run();
                    break;
                }
            case 27:
                boolean[] zArr3 = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                cv6 cv6Var = (cv6) this.d;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr3[0]) {
                    arrayListArr[0] = arrayList7;
                    cv6Var.run();
                    zArr3[0] = true;
                    break;
                }
                break;
            case 28:
                String str15 = (String) this.b;
                bf0 bf0Var = (bf0) this.c;
                String str16 = (String) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null) {
                    ArrayList j2 = tx3.j(str15, null);
                    for (int i8 = 0; i8 < j2.size(); i8++) {
                        ((rx3) j2.get(i8)).c = tx3.c(((rx3) j2.get(i8)).c.toString());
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
                                rx3 rx3Var = (rx3) obj3;
                                for (0; i < tL_messages_stickerSet.packs.size(); i + 1) {
                                    i = (tL_messages_stickerSet.packs.get(i).documents.contains(Long.valueOf(document.id)) && TextUtils.equals(tx3.c(tL_messages_stickerSet.packs.get(i).emoticon), rx3Var.c)) ? 0 : i + 1;
                                }
                            }
                        } else {
                            document = null;
                        }
                        i9++;
                    }
                    if (document != null) {
                        bf0Var.q(er5.b(document), str16, nr3.f(document, wtb.m6, 0.2f, null), document);
                        bf0Var.invalidate();
                        break;
                    }
                }
                break;
            default:
                boolean[] zArr4 = (boolean[]) this.b;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.c;
                ad7 ad7Var = (ad7) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (!zArr4[0]) {
                    if (userFull != null) {
                        botInfoArr[0] = userFull.bot_info;
                    }
                    pl.e3(ad7Var);
                    break;
                }
                break;
        }
    }
}
