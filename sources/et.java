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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class et implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ et(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // vhc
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
                        uri = Uri.parse(str);
                    } catch (Exception unused) {
                        uri = null;
                    }
                    if ((uRLSpanArr.length <= 0 || length != 0 || i3 <= 0) && (uri == null || uri.getScheme() == null)) {
                        eb.b(activity, str);
                        yv0 webView = mVar.getWebView();
                        String str2 = w0a.a().b;
                        webView.loadUrl(str2 != null ? str2 + URLEncoder.encode(str) : null);
                        break;
                    } else {
                        if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                            str = y01.x(uri, "https", null, uri.getEncodedPath(), "/");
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
                fg7.s1(oVar2.Y).m(str3, true);
                if (!TextUtils.isEmpty(str4) && !TextUtils.equals(str4, str3)) {
                    fg7.s1(oVar2.Y).m(str4, true);
                }
                if (bool.booleanValue()) {
                    LaunchActivity.J1 = new ws(oVar2, b);
                    break;
                } else {
                    oVar2.a0();
                    break;
                }
                break;
            case 2:
                fz fzVar = (fz) this.b;
                ((boolean[]) this.c)[0] = false;
                new p5(fzVar.getContext(), (atb) this.d, fzVar.c2, (List) obj).show();
                break;
            case 3:
                qz qzVar = (qz) this.b;
                boolean[] zArr = (boolean[]) this.c;
                atb atbVar = (atb) this.d;
                List list = (List) obj;
                zArr[0] = false;
                if (qzVar.d2 != null) {
                    new p5(qzVar.getContext(), atbVar, qzVar.d2, list).show();
                    qzVar.dismiss();
                    break;
                }
                break;
            case 4:
                s20 s20Var = (s20) this.b;
                hd hdVar = (hd) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj;
                if (inputFile == null) {
                    hdVar.dismiss();
                    break;
                } else {
                    TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                    tL_messages_uploadMedia.peer = fg7.s1(s20Var.a).j1(dgc.h(s20Var.a).e());
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                    tL_inputMediaUploadedDocument.file = inputFile;
                    tL_inputMediaUploadedDocument.mime_type = document2.mime_type;
                    tL_inputMediaUploadedDocument.attributes.addAll(document2.attributes);
                    ConnectionsManager.getInstance(s20Var.a).sendRequest(tL_messages_uploadMedia, new pl(s20Var, hdVar, true ? (byte) 1 : (byte) 0));
                    break;
                }
            case 5:
                cw0 cw0Var = (cw0) this.b;
                String str5 = (String) this.c;
                aw0 aw0Var = (aw0) this.d;
                Boolean bool2 = (Boolean) obj;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool2.booleanValue() ? TextUtils.isEmpty(str5) ? "removed" : "updated" : "failed");
                    cw0Var.u(aw0Var, "biometry_token_updated", jSONObject);
                    break;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 6:
                kh1 kh1Var = (kh1) this.b;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) this.c;
                vhc vhcVar = (vhc) this.d;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) obj;
                kh1Var.m = tL_premium_boostsStatus.next_level_boosts <= 0;
                kh1Var.a(tL_premium_myBoosts);
                vhcVar.a(kh1Var);
                break;
            case 7:
                ov1 ov1Var = (ov1) this.b;
                u77 u77Var = (u77) this.c;
                z77 z77Var = (z77) this.d;
                Long l = (Long) obj;
                if (u77Var != null) {
                    ArrayList arrayList2 = u77Var.d;
                    int i5 = 0;
                    while (i5 < arrayList2.size()) {
                        if (!ov1Var.getSendMessagesHelper().j0(l.longValue(), (z77) arrayList2.get(i5), false)) {
                            z = false;
                        }
                        i5++;
                        z = z;
                    }
                    if (z && ov1Var.g4 == 0) {
                        ov1Var.da(false);
                        break;
                    }
                } else if (ov1Var.getSendMessagesHelper().j0(l.longValue(), z77Var, false)) {
                    ov1Var.Fd(false);
                    if (ov1Var.g4 == 0) {
                        ov1Var.da(false);
                        break;
                    }
                }
                break;
            case 8:
                ov1 ov1Var2 = (ov1) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str6 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (ov1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", pw2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str6.startsWith("+")) {
                        TLRPC.User f = ov1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            zd4.g(e2, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                kz2 kz2Var = new kz2();
                                kz2Var.a = split[2];
                                String str7 = split[0];
                                kz2Var.c = str7;
                                kz2Var.d = split[1];
                                List list2 = (List) hashMap.get(str7);
                                if (list2 == null) {
                                    String str8 = split[0];
                                    ArrayList arrayList4 = new ArrayList();
                                    hashMap.put(str8, arrayList4);
                                    list2 = arrayList4;
                                }
                                list2.add(kz2Var);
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
                                            String str10 = ((kz2) list3.get(0)).c;
                                            if (str10.endsWith("0") && str6.startsWith("0")) {
                                                str6 = str6.substring(1);
                                            }
                                            str6 = rw6.o("+", str10, str6);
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
                                    str6 = rw6.o("+", upperCase, str6);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str6);
                    contentValues.put("data2", (Integer) 2);
                    arrayList3.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList3);
                    ov1Var2.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 9:
                ((ov1) this.b).j9((TLRPC.TL_attachMenuBot) this.d, (TLRPC.User) this.c);
                break;
            case 10:
                yu1 yu1Var = (yu1) this.b;
                hd hdVar2 = (hd) this.c;
                yc2 yc2Var = (yc2) this.d;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                hdVar2.b(200L);
                boolean z2 = yu1Var.a.getMessagesController().l4.l.f && !TextUtils.isEmpty(yu1Var.a.getMessagesController().l4.Y2.f);
                boolean z3 = (contentsettings == null || !contentsettings.sensitive_can_change) && z2;
                boolean[] zArr2 = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(yu1Var.a.getParentActivity());
                byte b3 = 9;
                if (z2) {
                    zArr2[0] = true;
                } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                    vh2 vh2Var = new vh2(1, yu1Var.a.getResourceProvider(), yu1Var.a.getParentActivity());
                    vh2Var.setBackground(etb.L0(false));
                    vh2Var.e(ue6.M0(2131748228, null), "", zArr2[0], false, false);
                    vh2Var.setPadding(ue6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, ue6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
                    frameLayout.addView(vh2Var, vxe.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    vh2Var.setOnClickListener(new ce(zArr2, b3));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yu1Var.a.getResourceProvider(), yu1Var.a.getParentActivity());
                alertDialog$Builder.a.S = ue6.M0(2131748219, null);
                alertDialog$Builder.a.U = ue6.M0(z3 ? 2131748221 : 2131748222, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.H = (byte) 9;
                alertDialog$Builder.g(ue6.M0(z3 ? 2131748220 : 2131752562, null), null);
                if (!z3) {
                    alertDialog$Builder.j(ue6.M0(2131748227, null), new rf(yu1Var, yc2Var, zArr2, z2, contentsettings));
                }
                yu1Var.a.showDialog(alertDialog$Builder.a);
                break;
            case 11:
                yu1 yu1Var2 = (yu1) this.b;
                z77 z77Var2 = (z77) this.c;
                iu1 iu1Var = (iu1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    ov1 ov1Var3 = yu1Var2.a;
                    int D0 = z77Var2.D0();
                    TLRPC.MessageMedia n1 = z77.n1(z77Var2.k);
                    if (n1 instanceof TLRPC.TL_messageMediaDice) {
                        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) n1).game_outcome;
                    }
                    y0 y0Var = new y0(yu1Var2, z77Var2, (byte) 25);
                    int i7 = rva.U1;
                    TLRPC.EmojiGameInfo emojiGameInfo = fg7.s1(ov1Var3.getCurrentAccount()).m5;
                    if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                        long j = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).prev_stake;
                        o21 o21Var = new o21(ov1Var3.getContext(), ov1Var3.getResourceProvider());
                        o21Var.a.setScaleX(1.25f);
                        o21Var.a.setScaleY(1.25f);
                        if (D0 == 1) {
                            o21Var.a.setImageResource(R.drawable.dice1);
                        } else if (D0 == 2) {
                            o21Var.a.setImageResource(R.drawable.dice2);
                        } else {
                            w69 w69Var = o21Var.a;
                            if (D0 == 3) {
                                w69Var.setImageResource(R.drawable.dice3);
                            } else if (D0 == 4) {
                                w69Var.setImageResource(R.drawable.dice4);
                            } else if (D0 == 5) {
                                w69Var.setImageResource(R.drawable.dice5);
                            } else if (D0 == 6) {
                                w69Var.setImageResource(R.drawable.dice6);
                            } else {
                                w69Var.setScaleX(0.8f);
                                o21Var.a.setScaleY(0.8f);
                                o21Var.a.setImageDrawable(yw3.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ue6.M0(2131744883, null));
                        spannableStringBuilder2.append((CharSequence) m4b.K0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) l51.b(ue6.M0(2131744881, null), new vba((Object) ov1Var3, (Object) y0Var, (byte) 16), ov1Var3.getResourceProvider(), null));
                        gl.C2(o21Var.b);
                        k51 k51Var = new k51(ov1Var3.getContext());
                        o21Var.b = k51Var;
                        k51Var.setSingleLine();
                        o21Var.b.setTypeface(Typeface.SANS_SERIF);
                        o21Var.b.setTextSize(1, 15.0f);
                        o21Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        o21Var.b.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
                        o21Var.addView(o21Var.b, vxe.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        o21Var.b.setText(m4b.S0(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        cub.G(o21Var.b, etb.xj, ov1Var3.getResourceProvider());
                        o21Var.setTextColor(etb.v0(etb.yj, ov1Var3.getResourceProvider()));
                        o21Var.b.setSingleLine(false);
                        o21Var.b.setMaxLines(2);
                        f31 f31Var = new f31(ov1Var3.getResourceProvider(), ov1Var3.getContext(), true);
                        f31Var.e(ue6.M0(2131744882, null));
                        f31Var.b = new ova(y0Var, j, b2);
                        o21Var.setButton(f31Var);
                        p31.b0(ov1Var3).b(o21Var, 2750).j();
                        break;
                    }
                } else {
                    iu1Var.run();
                    break;
                }
                break;
            case 12:
                b82 b82Var = (b82) this.b;
                ov1 ov1Var4 = (ov1) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                Long l2 = (Long) obj;
                if (ov1Var4.W7()) {
                    ij.J(ov1Var4.getParentActivity(), ov1Var4.a(), new he((Object) b82Var, (Object) tL_messageMediaToDo, (Object) l2, (byte) 24));
                    break;
                } else {
                    b82Var.v0.a(tL_messageMediaToDo, null, null, null, true, 0, l2.longValue());
                    b82Var.d.W(true);
                    break;
                }
            case 13:
                ((yk3) this.b).c4((TLRPC.TL_attachMenuBot) this.c, (LaunchActivity) this.d);
                break;
            case 14:
                yk3 yk3Var = (yk3) this.b;
                hd hdVar3 = (hd) this.c;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                hdVar3.q(150L);
                Boolean bool4 = yk3Var.H.bot_participant;
                if (bool4 == null || !bool4.booleanValue()) {
                    runnable.run();
                    break;
                } else {
                    yk3Var.getMessagesController().k(l3.longValue(), yk3Var.getMessagesController().X1(Long.valueOf(yk3Var.I)), null, yk3Var, false, runnable, new sd(runnable, (byte) 11));
                    break;
                }
            case 15:
                v24 v24Var = (v24) this.b;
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
                        TLRPC.TL_messages_stickerSet m0 = nv6.d0(v24Var.a.G.d1).m0(nv6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = m0 != null ? m0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList5.add(new p24(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                break;
            case 16:
                w94 w94Var = (w94) this.b;
                v94 v94Var = (v94) this.c;
                z77 z77Var3 = (z77) this.d;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) obj;
                w94Var.b.put(v94Var.b, tL_factCheck);
                z77Var3.k.factcheck = tL_factCheck;
                break;
            case 17:
                Utilities.d.c(new po1((ue4) this.b, (String) this.c, (String) this.d, (qab) obj, (byte) 19));
                break;
            case 18:
                c cVar = (c) this.b;
                ohc ohcVar = (ohc) this.c;
                String str11 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    ohcVar.a(null, null);
                    break;
                } else {
                    TL_wallet.walletUserAddress walletuseraddress = new TL_wallet.walletUserAddress();
                    walletuseraddress.user_id = 0L;
                    walletuseraddress.address = str11;
                    walletuseraddress.public_key = bArr;
                    cVar.P.put(str11, walletuseraddress);
                    ohcVar.a(walletuseraddress, null);
                    break;
                }
            case 19:
                c cVar2 = (c) this.b;
                vhc vhcVar2 = (vhc) this.c;
                Runnable runnable3 = (Runnable) this.d;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, vhcVar2);
                cVar2.r.put(wallettransaction, runnable3);
                break;
            case 20:
                e65 e65Var = (e65) this.b;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) this.c;
                c cVar3 = (c) this.d;
                if (((Boolean) obj).booleanValue()) {
                    e65Var.h(walletstakinginfo);
                } else {
                    e65Var.m();
                    e65Var.g(true);
                }
                cVar3.M();
                break;
            case 21:
                x75 x75Var = (x75) this.b;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                n72 n72Var = (n72) this.d;
                x75Var.getClass();
                gl.d3(new po1(x75Var, tonconnectsession, (String) obj, n72Var, (byte) 27));
                break;
            case 22:
                x75 x75Var2 = (x75) this.b;
                t75 t75Var = (t75) this.c;
                l82 l82Var = (l82) this.d;
                String str12 = (String) obj;
                x75Var2.getClass();
                t75Var.p = !t75Var.n && !x75Var2.i(t75Var) && x75Var2.A(t75Var) && str12 == null;
                l82Var.a(null, str12);
                break;
            case 23:
                x75 x75Var3 = (x75) this.b;
                t75 t75Var2 = (t75) this.c;
                vhc vhcVar3 = (vhc) this.d;
                String str13 = (String) obj;
                t75Var2.m = false;
                if (t75Var2.r == null && x75Var3.g == t75Var2) {
                    x75Var3.g = null;
                }
                vhcVar3.a(str13);
                break;
            case 24:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                x01 x01Var = (x01) this.c;
                int[] iArr = (int[]) this.d;
                Long l4 = (Long) obj;
                String str14 = LaunchActivity.C1;
                if (x01Var != null) {
                    x01Var.b();
                }
                if ((l4 != null ? fg7.s1(launchActivity.P).b2(l4.longValue()) : null) != null) {
                    new m05(launchActivity, iArr[0], l4.longValue(), null, null).show();
                    break;
                } else {
                    e Q = LaunchActivity.Q();
                    if (Q != null && (Q instanceof ov1)) {
                        ((ov1) Q).Qb();
                        break;
                    }
                }
                break;
            case 25:
                o76 o76Var = (o76) this.b;
                pd6 pd6Var = (pd6) this.c;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) this.d;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj;
                pd6Var.setLoading(false);
                if (tL_premium_boostsStatus2 != null) {
                    o76Var.S1.boosts++;
                    if (o76Var.Y1 == 32 && (N0 = fg7.s1(o76Var.a).N0(-o76Var.R1)) != null) {
                        N0.boosts_applied++;
                    }
                    o76Var.f1();
                    o76Var.l1(tL_premium_boostsStatus2, o76Var.V1);
                    kh1 kh1Var2 = o76Var.T1;
                    kh1Var2.m = o76Var.S1.next_level_boosts <= 0;
                    kh1Var2.l = true;
                    kh1Var2.a(tL_premium_myBoosts2);
                    o76Var.h1();
                    break;
                }
                break;
            case 26:
                i96 i96Var = (i96) this.b;
                TLRPC.User[] userArr = (TLRPC.User[]) this.c;
                e95 e95Var = (e95) this.d;
                Long l5 = (Long) obj;
                TLRPC.User X1 = l5 == null ? null : fg7.s1(i96Var.b).X1(l5);
                userArr[0] = X1;
                if (X1 == null) {
                    i96Var.c();
                    psb.y(null, 2131747855, i96.d(), null);
                    break;
                } else {
                    e95Var.run();
                    break;
                }
            case 27:
                boolean[] zArr3 = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                hu6 hu6Var = (hu6) this.d;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr3[0]) {
                    arrayListArr[0] = arrayList7;
                    hu6Var.run();
                    zArr3[0] = true;
                    break;
                }
                break;
            case 28:
                String str15 = (String) this.b;
                ne0 ne0Var = (ne0) this.c;
                String str16 = (String) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null) {
                    ArrayList j2 = yw3.j(str15, null);
                    for (int i8 = 0; i8 < j2.size(); i8++) {
                        ((ww3) j2.get(i8)).c = yw3.c(((ww3) j2.get(i8)).c.toString());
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
                                ww3 ww3Var = (ww3) obj3;
                                for (0; i < tL_messages_stickerSet.packs.size(); i + 1) {
                                    i = (tL_messages_stickerSet.packs.get(i).documents.contains(Long.valueOf(document.id)) && TextUtils.equals(yw3.c(tL_messages_stickerSet.packs.get(i).emoticon), ww3Var.c)) ? 0 : i + 1;
                                }
                            }
                        } else {
                            document = null;
                        }
                        i9++;
                    }
                    if (document != null) {
                        ne0Var.q(iq5.b(document), str16, rq3.f(document, etb.m6, 0.2f, null), document);
                        ne0Var.invalidate();
                        break;
                    }
                }
                break;
            default:
                boolean[] zArr4 = (boolean[]) this.b;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.c;
                lc7 lc7Var = (lc7) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (!zArr4[0]) {
                    if (userFull != null) {
                        botInfoArr[0] = userFull.bot_info;
                    }
                    gl.d3(lc7Var);
                    break;
                }
                break;
        }
    }
}
