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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ft implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ft(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void b(Object obj) {
        boolean[] zArr = (boolean[]) this.b;
        TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.c;
        ia7 ia7Var = (ia7) this.d;
        TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
        if (zArr[0]) {
            return;
        }
        if (userFull != null) {
            botInfoArr[0] = userFull.bot_info;
        }
        gl.d3(ia7Var);
    }

    @Override // gfc
    public final void a(Object obj) {
        Uri uri;
        Intent intent;
        int i;
        boolean z;
        BufferedReader bufferedReader;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.ChatFull N0;
        TLRPC.Document document;
        int i2;
        Intent intent2;
        String str;
        boolean z2;
        BufferedReader bufferedReader2;
        switch (this.a) {
            case 0:
                o oVar = (o) this.b;
                m mVar = (m) this.c;
                Activity activity = (Activity) this.d;
                String str2 = (String) obj;
                if (!TextUtils.isEmpty(str2) && mVar.getWebView() != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2.trim());
                    gl.c(spannableStringBuilder, 1, false, true);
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
                        uri = Uri.parse(str2);
                    } catch (Exception unused) {
                        uri = null;
                    }
                    if ((uRLSpanArr.length <= 0 || length != 0 || i3 <= 0) && (uri == null || uri.getScheme() == null)) {
                        eb.b(activity, str2);
                        nv0 webView = mVar.getWebView();
                        String str3 = ly9.a().b;
                        webView.loadUrl(str3 == null ? null : str3 + URLEncoder.encode(str2));
                        break;
                    } else {
                        if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                            str2 = n01.x(uri, "https", null, uri.getEncodedPath(), "/");
                        }
                        mVar.getWebView().loadUrl(str2);
                        break;
                    }
                }
                break;
            case 1:
                o oVar2 = (o) this.b;
                String str4 = (String) this.c;
                String str5 = (String) this.d;
                Boolean bool = (Boolean) obj;
                ce7.s1(oVar2.Y).m(str4, true);
                if (!TextUtils.isEmpty(str5) && !TextUtils.equals(str5, str4)) {
                    ce7.s1(oVar2.Y).m(str5, true);
                }
                if (bool.booleanValue()) {
                    LaunchActivity.J1 = new xs(oVar2, (byte) 5);
                    break;
                } else {
                    oVar2.a0();
                    break;
                }
            case 2:
                ty tyVar = (ty) this.b;
                ((boolean[]) this.c)[0] = false;
                new p5(tyVar.getContext(), (kqb) this.d, tyVar.g2, (List) obj).show();
                break;
            case 3:
                ez ezVar = (ez) this.b;
                boolean[] zArr = (boolean[]) this.c;
                kqb kqbVar = (kqb) this.d;
                List list = (List) obj;
                zArr[0] = false;
                if (ezVar.h2 != null) {
                    new p5(ezVar.getContext(), kqbVar, ezVar.h2, list).show();
                    ezVar.dismiss();
                    break;
                }
                break;
            case 4:
                i20 i20Var = (i20) this.b;
                hd hdVar = (hd) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj;
                if (inputFile == null) {
                    hdVar.dismiss();
                    break;
                } else {
                    TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                    tL_messages_uploadMedia.peer = ce7.s1(i20Var.a).j1(pdc.h(i20Var.a).e());
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                    tL_inputMediaUploadedDocument.file = inputFile;
                    tL_inputMediaUploadedDocument.mime_type = document2.mime_type;
                    tL_inputMediaUploadedDocument.attributes.addAll(document2.attributes);
                    ConnectionsManager.getInstance(i20Var.a).sendRequest(tL_messages_uploadMedia, new pl(i20Var, hdVar, (byte) 1));
                    break;
                }
            case 5:
                rv0 rv0Var = (rv0) this.b;
                String str6 = (String) this.c;
                pv0 pv0Var = (pv0) this.d;
                Boolean bool2 = (Boolean) obj;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool2.booleanValue() ? TextUtils.isEmpty(str6) ? "removed" : "updated" : "failed");
                    rv0Var.u(pv0Var, "biometry_token_updated", jSONObject);
                    break;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 6:
                yg1 yg1Var = (yg1) this.b;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) this.c;
                gfc gfcVar = (gfc) this.d;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) obj;
                yg1Var.m = tL_premium_boostsStatus.next_level_boosts <= 0;
                yg1Var.a(tL_premium_myBoosts);
                gfcVar.a(yg1Var);
                break;
            case 7:
                cv1 cv1Var = (cv1) this.b;
                t57 t57Var = (t57) this.c;
                y57 y57Var = (y57) this.d;
                Long l = (Long) obj;
                if (t57Var != null) {
                    ArrayList arrayList2 = t57Var.d;
                    boolean z3 = true;
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        if (!cv1Var.getSendMessagesHelper().j0(l.longValue(), (y57) arrayList2.get(i5), false)) {
                            z3 = false;
                        }
                    }
                    if (z3 && cv1Var.g4 == 0) {
                        cv1Var.da(false);
                        break;
                    }
                } else if (cv1Var.getSendMessagesHelper().j0(l.longValue(), y57Var, false)) {
                    cv1Var.Fd(false);
                    if (cv1Var.g4 == 0) {
                        cv1Var.da(false);
                        break;
                    }
                }
                break;
            case 8:
                cv1 cv1Var2 = (cv1) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str7 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (cv1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent3 = intent;
                    if (user != null) {
                        intent3.putExtra("name", uv2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str7.startsWith("+")) {
                        TLRPC.User f = cv1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            i = 1;
                            yc4.g(e2, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                py2 py2Var = new py2();
                                py2Var.a = split[2];
                                String str8 = split[0];
                                py2Var.c = str8;
                                py2Var.d = split[1];
                                List list2 = (List) hashMap.get(str8);
                                if (list2 == null) {
                                    String str9 = split[0];
                                    list2 = new ArrayList();
                                    hashMap.put(str9, list2);
                                }
                                list2.add(py2Var);
                            } else {
                                bufferedReader.close();
                                i = 1;
                                String str10 = f.phone;
                                int i6 = 4;
                                while (true) {
                                    if (i6 < i) {
                                        z = false;
                                    } else {
                                        List list3 = (List) hashMap.get(str10.substring(0, i6));
                                        if (list3 == null || list3.size() <= 0) {
                                            i6--;
                                            i = 1;
                                        } else {
                                            String str11 = ((py2) list3.get(0)).c;
                                            if (str11.endsWith("0") && str7.startsWith("0")) {
                                                str7 = str7.substring(1);
                                            }
                                            str7 = me4.y("+", str11, str7);
                                            z = true;
                                        }
                                    }
                                }
                                if (!z) {
                                    Context context = a.b;
                                    String upperCase = context != null ? ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US) : Locale.getDefault().getCountry();
                                    if (upperCase.endsWith("0") && str7.startsWith("0")) {
                                        str7 = str7.substring(1);
                                    }
                                    str7 = me4.y("+", upperCase, str7);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str7);
                    contentValues.put("data2", (Integer) 2);
                    arrayList3.add(contentValues);
                    intent3.putExtra("finishActivityOnSaveCompleted", true);
                    intent3.putParcelableArrayListExtra("data", arrayList3);
                    cv1Var2.getParentActivity().startActivity(intent3);
                    break;
                }
                break;
            case 9:
                ((cv1) this.b).j9((TLRPC.TL_attachMenuBot) this.d, (TLRPC.User) this.c);
                break;
            case 10:
                mu1 mu1Var = (mu1) this.b;
                hd hdVar2 = (hd) this.c;
                ec2 ec2Var = (ec2) this.d;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                hdVar2.b(200L);
                boolean z4 = mu1Var.a.getMessagesController().l4.l.f && !TextUtils.isEmpty(mu1Var.a.getMessagesController().l4.X2.f);
                boolean z5 = (contentsettings == null || !contentsettings.sensitive_can_change) && z4;
                boolean[] zArr2 = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(mu1Var.a.getParentActivity());
                if (z4) {
                    zArr2[0] = true;
                } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                    bh2 bh2Var = new bh2(1, mu1Var.a.getResourceProvider(), mu1Var.a.getParentActivity());
                    bh2Var.setBackground(pqb.L0(false));
                    bh2Var.e(sc6.M0(2131748228, null), "", zArr2[0], false, false);
                    bh2Var.setPadding(sc6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, sc6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
                    frameLayout.addView(bh2Var, que.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    bh2Var.setOnClickListener(new ce(zArr2, (byte) 9));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mu1Var.a.getResourceProvider(), mu1Var.a.getParentActivity());
                alertDialog$Builder.a.S = sc6.M0(2131748219, null);
                alertDialog$Builder.a.U = sc6.M0(z5 ? 2131748221 : 2131748222, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.H = (byte) 9;
                alertDialog$Builder.g(sc6.M0(z5 ? 2131748220 : 2131752562, null), null);
                if (!z5) {
                    alertDialog$Builder.j(sc6.M0(2131748227, null), new rf(mu1Var, ec2Var, zArr2, z4, contentsettings));
                }
                mu1Var.a.showDialog(alertDialog$Builder.a);
                break;
            case 11:
                mu1 mu1Var2 = (mu1) this.b;
                y57 y57Var2 = (y57) this.c;
                wt1 wt1Var = (wt1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    cv1 cv1Var3 = mu1Var2.a;
                    int D0 = y57Var2.D0();
                    TLRPC.MessageMedia n1 = y57.n1(y57Var2.k);
                    if (n1 instanceof TLRPC.TL_messageMediaDice) {
                        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) n1).game_outcome;
                    }
                    y0 y0Var = new y0(mu1Var2, y57Var2, (byte) 25);
                    int i7 = eta.Y1;
                    TLRPC.EmojiGameInfo emojiGameInfo = ce7.s1(cv1Var3.getCurrentAccount()).m5;
                    if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                        long j = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).prev_stake;
                        d21 d21Var = new d21(cv1Var3.getContext(), cv1Var3.getResourceProvider());
                        d21Var.a.setScaleX(1.25f);
                        d21Var.a.setScaleY(1.25f);
                        if (D0 == 1) {
                            d21Var.a.setImageResource(R.drawable.dice1);
                        } else if (D0 == 2) {
                            d21Var.a.setImageResource(R.drawable.dice2);
                        } else {
                            m49 m49Var = d21Var.a;
                            if (D0 == 3) {
                                m49Var.setImageResource(R.drawable.dice3);
                            } else if (D0 == 4) {
                                m49Var.setImageResource(R.drawable.dice4);
                            } else if (D0 == 5) {
                                m49Var.setImageResource(R.drawable.dice5);
                            } else if (D0 == 6) {
                                m49Var.setImageResource(R.drawable.dice6);
                            } else {
                                m49Var.setScaleX(0.8f);
                                d21Var.a.setScaleY(0.8f);
                                d21Var.a.setImageDrawable(yv3.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sc6.M0(2131744885, null));
                        spannableStringBuilder2.append((CharSequence) b2b.J0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) a51.b(sc6.M0(2131744883, null), new x9a((Object) cv1Var3, (Object) y0Var, (byte) 14), cv1Var3.getResourceProvider(), null));
                        gl.C2(d21Var.b);
                        z41 z41Var = new z41(cv1Var3.getContext());
                        d21Var.b = z41Var;
                        z41Var.setSingleLine();
                        d21Var.b.setTypeface(Typeface.SANS_SERIF);
                        d21Var.b.setTextSize(1, 15.0f);
                        d21Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        d21Var.b.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
                        d21Var.addView(d21Var.b, que.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        d21Var.b.setText(b2b.R0(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        nrb.G(d21Var.b, pqb.xj, cv1Var3.getResourceProvider());
                        d21Var.setTextColor(pqb.v0(pqb.yj, cv1Var3.getResourceProvider()));
                        d21Var.b.setSingleLine(false);
                        d21Var.b.setMaxLines(2);
                        u21 u21Var = new u21(cv1Var3.getResourceProvider(), cv1Var3.getContext(), true);
                        u21Var.e(sc6.M0(2131744884, null));
                        u21Var.b = new bta(y0Var, j, (byte) 0);
                        d21Var.setButton(u21Var);
                        e31.b0(cv1Var3).b(d21Var, 2750).j();
                        break;
                    }
                } else {
                    wt1Var.run();
                    break;
                }
                break;
            case 12:
                g72 g72Var = (g72) this.b;
                cv1 cv1Var4 = (cv1) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                Long l2 = (Long) obj;
                if (cv1Var4.W7()) {
                    ij.I(cv1Var4.getParentActivity(), cv1Var4.a(), new he((Object) g72Var, (Object) tL_messageMediaToDo, (Object) l2, (byte) 24));
                    break;
                } else {
                    g72Var.k0.a(tL_messageMediaToDo, null, null, null, true, 0, l2.longValue());
                    g72Var.b.a(true);
                    break;
                }
            case 13:
                ((dk3) this.b).b4((TLRPC.TL_attachMenuBot) this.c, (LaunchActivity) this.d);
                break;
            case 14:
                dk3 dk3Var = (dk3) this.b;
                hd hdVar3 = (hd) this.c;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                hdVar3.q(150L);
                Boolean bool4 = dk3Var.H.bot_participant;
                if (bool4 == null || !bool4.booleanValue()) {
                    runnable.run();
                    break;
                } else {
                    dk3Var.getMessagesController().k(l3.longValue(), dk3Var.getMessagesController().X1(Long.valueOf(dk3Var.I)), null, dk3Var, false, runnable, new sd(runnable, (byte) 11));
                    break;
                }
            case 15:
                w14 w14Var = (w14) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ArrayList arrayList5 = (ArrayList) obj;
                int size = arrayList5.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj2 = arrayList5.get(i8);
                    i8++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj2;
                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                        arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                        TLRPC.TL_messages_stickerSet m0 = ot6.d0(w14Var.a.G.d1).m0(ot6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = m0 != null ? m0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList4.add(new q14(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                break;
            case 16:
                z84 z84Var = (z84) this.b;
                y84 y84Var = (y84) this.c;
                y57 y57Var3 = (y57) this.d;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) obj;
                z84Var.b.put(y84Var.b, tL_factCheck);
                y57Var3.k.factcheck = tL_factCheck;
                break;
            case 17:
                Utilities.d.c(new co1((td4) this.b, (String) this.c, (String) this.d, (e8b) obj, (byte) 19));
                break;
            case 18:
                c cVar = (c) this.b;
                zec zecVar = (zec) this.c;
                String str12 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    zecVar.a(null, null);
                    break;
                } else {
                    TL_wallet.walletUserAddress walletuseraddress = new TL_wallet.walletUserAddress();
                    walletuseraddress.user_id = 0L;
                    walletuseraddress.address = str12;
                    walletuseraddress.public_key = bArr;
                    cVar.P.put(str12, walletuseraddress);
                    zecVar.a(walletuseraddress, null);
                    break;
                }
            case 19:
                c cVar2 = (c) this.b;
                gfc gfcVar2 = (gfc) this.c;
                Runnable runnable3 = (Runnable) this.d;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, gfcVar2);
                cVar2.r.put(wallettransaction, runnable3);
                break;
            case 20:
                x55 x55Var = (x55) this.b;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                s62 s62Var = (s62) this.d;
                x55Var.getClass();
                gl.d3(new co1(x55Var, tonconnectsession, (String) obj, s62Var, (byte) 27));
                break;
            case 21:
                x55 x55Var2 = (x55) this.b;
                t55 t55Var = (t55) this.c;
                p72 p72Var = (p72) this.d;
                String str13 = (String) obj;
                x55Var2.getClass();
                t55Var.p = !t55Var.n && !x55Var2.i(t55Var) && x55Var2.A(t55Var) && str13 == null;
                p72Var.a(null, str13);
                break;
            case 22:
                x55 x55Var3 = (x55) this.b;
                t55 t55Var2 = (t55) this.c;
                gfc gfcVar3 = (gfc) this.d;
                String str14 = (String) obj;
                t55Var2.m = false;
                if (t55Var2.r == null && x55Var3.g == t55Var2) {
                    x55Var3.g = null;
                }
                gfcVar3.a(str14);
                break;
            case 23:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                m01 m01Var = (m01) this.c;
                int[] iArr = (int[]) this.d;
                Long l4 = (Long) obj;
                String str15 = LaunchActivity.C1;
                if (m01Var != null) {
                    m01Var.b();
                }
                if ((l4 == null ? null : ce7.s1(launchActivity.P).b2(l4.longValue())) != null) {
                    new vy4(launchActivity, iArr[0], l4.longValue(), null, null).show();
                    break;
                } else {
                    e Q = LaunchActivity.Q();
                    if (Q != null && (Q instanceof cv1)) {
                        ((cv1) Q).Pb();
                        break;
                    }
                }
                break;
            case 24:
                o56 o56Var = (o56) this.b;
                ob6 ob6Var = (ob6) this.c;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) this.d;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj;
                ob6Var.setLoading(false);
                if (tL_premium_boostsStatus2 != null) {
                    o56Var.W1.boosts++;
                    if (o56Var.c2 == 32 && (N0 = ce7.s1(o56Var.a).N0(-o56Var.V1)) != null) {
                        N0.boosts_applied++;
                    }
                    o56Var.l1();
                    o56Var.r1(tL_premium_boostsStatus2, o56Var.Z1);
                    yg1 yg1Var2 = o56Var.X1;
                    yg1Var2.m = o56Var.W1.next_level_boosts <= 0;
                    yg1Var2.l = true;
                    yg1Var2.a(tL_premium_myBoosts2);
                    o56Var.n1();
                    break;
                }
                break;
            case 25:
                h76 h76Var = (h76) this.b;
                TLRPC.User[] userArr = (TLRPC.User[]) this.c;
                d75 d75Var = (d75) this.d;
                Long l5 = (Long) obj;
                TLRPC.User X1 = l5 == null ? null : ce7.s1(h76Var.b).X1(l5);
                userArr[0] = X1;
                if (X1 == null) {
                    h76Var.c();
                    mqb.x(null, 2131747857, h76.d(), null);
                    break;
                } else {
                    d75Var.run();
                    break;
                }
            case 26:
                boolean[] zArr3 = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                is6 is6Var = (is6) this.d;
                ArrayList arrayList6 = (ArrayList) obj;
                if (!zArr3[0]) {
                    arrayListArr[0] = arrayList6;
                    is6Var.run();
                    zArr3[0] = true;
                    break;
                }
                break;
            case 27:
                String str16 = (String) this.b;
                de0 de0Var = (de0) this.c;
                String str17 = (String) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null) {
                    ArrayList j2 = yv3.j(str16, null);
                    for (int i9 = 0; i9 < j2.size(); i9++) {
                        ((wv3) j2.get(i9)).c = yv3.c(((wv3) j2.get(i9)).c.toString());
                    }
                    int i10 = 0;
                    while (true) {
                        if (i10 < tL_messages_stickerSet.documents.size()) {
                            document = tL_messages_stickerSet.documents.get(i10);
                            int size2 = j2.size();
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj3 = j2.get(i11);
                                i11++;
                                wv3 wv3Var = (wv3) obj3;
                                while (i2 < tL_messages_stickerSet.packs.size()) {
                                    i2 = (tL_messages_stickerSet.packs.get(i2).documents.contains(Long.valueOf(document.id)) && TextUtils.equals(yv3.c(tL_messages_stickerSet.packs.get(i2).emoticon), wv3Var.c)) ? 0 : i2 + 1;
                                }
                            }
                        } else {
                            document = null;
                        }
                        i10++;
                    }
                    if (document != null) {
                        de0Var.q(io5.b(document), str17, vp3.f(document, pqb.m6, 0.2f, null), document);
                        de0Var.invalidate();
                        break;
                    }
                }
                break;
            case 28:
                b(obj);
                break;
            default:
                go7 go7Var = (go7) this.b;
                TLRPC.User user2 = (TLRPC.User) this.c;
                String str18 = (String) this.d;
                Boolean bool5 = (Boolean) obj;
                if (go7Var.a.getParentActivity() != null) {
                    if (bool5.booleanValue()) {
                        intent2 = new Intent("android.intent.action.INSERT");
                        intent2.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent2 = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent2.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent4 = intent2;
                    if (user2 != null) {
                        intent4.putExtra("name", uv2.m(0, user2.first_name, user2.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList7 = new ArrayList<>();
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str18.startsWith("+")) {
                        TLRPC.User f2 = pdc.h(go7Var.a.getCurrentAccount()).f();
                        HashMap hashMap2 = new HashMap();
                        try {
                            bufferedReader2 = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e3) {
                            yc4.g(e3, true);
                        }
                        while (true) {
                            String readLine2 = bufferedReader2.readLine();
                            if (readLine2 != null) {
                                String[] split2 = readLine2.split(";");
                                py2 py2Var2 = new py2();
                                py2Var2.a = split2[2];
                                String str19 = split2[0];
                                py2Var2.c = str19;
                                py2Var2.d = split2[1];
                                List list4 = (List) hashMap2.get(str19);
                                if (list4 == null) {
                                    String str20 = split2[0];
                                    list4 = new ArrayList();
                                    hashMap2.put(str20, list4);
                                }
                                list4.add(py2Var2);
                            } else {
                                bufferedReader2.close();
                                if (f2 == null || (str = f2.phone) == null) {
                                    str = "";
                                }
                                int min = Math.min(4, str.length());
                                while (true) {
                                    if (min >= 1) {
                                        List list5 = (List) hashMap2.get(str.substring(0, min));
                                        if (list5 == null || list5.size() <= 0) {
                                            min--;
                                        } else {
                                            String str21 = ((py2) list5.get(0)).c;
                                            if (str21.endsWith("0") && str18.startsWith("0")) {
                                                str18 = str18.substring(1);
                                            }
                                            str18 = me4.y("+", str21, str18);
                                            z2 = true;
                                        }
                                    } else {
                                        z2 = false;
                                    }
                                }
                                if (!z2) {
                                    Context context2 = a.b;
                                    String upperCase2 = context2 != null ? ((TelephonyManager) context2.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US) : Locale.getDefault().getCountry();
                                    if (upperCase2.endsWith("0") && str18.startsWith("0")) {
                                        str18 = str18.substring(1);
                                    }
                                    str18 = me4.y("+", upperCase2, str18);
                                }
                            }
                        }
                    }
                    contentValues2.put("data1", str18);
                    contentValues2.put("data2", (Integer) 2);
                    arrayList7.add(contentValues2);
                    intent4.putExtra("finishActivityOnSaveCompleted", true);
                    intent4.putParcelableArrayListExtra("data", arrayList7);
                    go7Var.a.getParentActivity().startActivity(intent4);
                    break;
                }
                break;
        }
    }
}
