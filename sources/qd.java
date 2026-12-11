// default package

import android.animation.ValueAnimator;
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
import android.view.Window;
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
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qd implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qd(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // xkc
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
        boolean z2 = false;
        int i2 = 0;
        switch (this.a) {
            case 0:
                rd rdVar = (rd) this.b;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) this.c;
                Window window = (Window) this.d;
                Float f = (Float) obj;
                if (rdVar.l == valueAnimatorArr[0]) {
                    window.setDimAmount(f.floatValue());
                    ce ceVar = rdVar.o;
                    rm0 rm0Var = ceVar.E0;
                    if (rm0Var != null) {
                        rm0Var.updateColors();
                        ceVar.Y0.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                o oVar = (o) this.b;
                m mVar = (m) this.c;
                Activity activity = (Activity) this.d;
                String str = (String) obj;
                if (!TextUtils.isEmpty(str) && mVar.getWebView() != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.trim());
                    am.c(spannableStringBuilder, 1, false, true);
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
                        hb.b(activity, str);
                        uw0 webView = mVar.getWebView();
                        String str2 = q3a.a().b;
                        webView.loadUrl(str2 != null ? str2 + URLEncoder.encode(str) : null);
                        break;
                    } else {
                        if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                            str = v11.x(uri, "https", null, uri.getEncodedPath(), "/");
                        }
                        mVar.getWebView().loadUrl(str);
                        break;
                    }
                }
                break;
            case 2:
                o oVar2 = (o) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                Boolean bool = (Boolean) obj;
                li7.s1(oVar2.Y).m(str3, true);
                if (!TextUtils.isEmpty(str4) && !TextUtils.equals(str4, str3)) {
                    li7.s1(oVar2.Y).m(str4, true);
                }
                if (bool.booleanValue()) {
                    LaunchActivity.K1 = new wt(oVar2, b);
                    break;
                } else {
                    oVar2.a0();
                    break;
                }
                break;
            case 3:
                d00 d00Var = (d00) this.b;
                ((boolean[]) this.c)[0] = false;
                new p5(d00Var.getContext(), (ewb) this.d, d00Var.c2, (List) obj).show();
                break;
            case 4:
                o00 o00Var = (o00) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ewb ewbVar = (ewb) this.d;
                List list = (List) obj;
                zArr[0] = false;
                if (o00Var.d2 != null) {
                    new p5(o00Var.getContext(), ewbVar, o00Var.d2, list).show();
                    o00Var.dismiss();
                    break;
                }
                break;
            case 5:
                p30 p30Var = (p30) this.b;
                ce ceVar2 = (ce) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj;
                if (inputFile == null) {
                    ceVar2.dismiss();
                    break;
                } else {
                    TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                    tL_messages_uploadMedia.peer = li7.s1(p30Var.a).j1(djc.h(p30Var.a).e());
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                    tL_inputMediaUploadedDocument.file = inputFile;
                    tL_inputMediaUploadedDocument.mime_type = document2.mime_type;
                    tL_inputMediaUploadedDocument.attributes.addAll(document2.attributes);
                    ConnectionsManager.getInstance(p30Var.a).sendRequest(tL_messages_uploadMedia, new jm(p30Var, ceVar2, true ? (byte) 1 : (byte) 0));
                    break;
                }
            case 6:
                zw0 zw0Var = (zw0) this.b;
                String str5 = (String) this.c;
                ww0 ww0Var = (ww0) this.d;
                Boolean bool2 = (Boolean) obj;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool2.booleanValue() ? TextUtils.isEmpty(str5) ? "removed" : "updated" : "failed");
                    zw0Var.u(ww0Var, "biometry_token_updated", jSONObject);
                    break;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 7:
                fi1 fi1Var = (fi1) this.b;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) this.c;
                xkc xkcVar = (xkc) this.d;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) obj;
                fi1Var.m = tL_premium_boostsStatus.next_level_boosts <= 0;
                fi1Var.a(tL_premium_myBoosts);
                xkcVar.a(fi1Var);
                break;
            case 8:
                hw1 hw1Var = (hw1) this.b;
                x97 x97Var = (x97) this.c;
                ca7 ca7Var = (ca7) this.d;
                Long l = (Long) obj;
                if (x97Var != null) {
                    ArrayList arrayList2 = x97Var.d;
                    int i5 = 0;
                    while (i5 < arrayList2.size()) {
                        if (!hw1Var.getSendMessagesHelper().j0(l.longValue(), (ca7) arrayList2.get(i5), false)) {
                            z = false;
                        }
                        i5++;
                        z = z;
                    }
                    if (z && hw1Var.g4 == 0) {
                        hw1Var.ea(false);
                        break;
                    }
                } else if (hw1Var.getSendMessagesHelper().j0(l.longValue(), ca7Var, false)) {
                    hw1Var.Jd(false);
                    if (hw1Var.g4 == 0) {
                        hw1Var.ea(false);
                        break;
                    }
                }
                break;
            case 9:
                hw1 hw1Var2 = (hw1) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str6 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (hw1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", px2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str6.startsWith("+")) {
                        TLRPC.User f2 = hw1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            lf4.g(e2, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                k03 k03Var = new k03();
                                k03Var.a = split[2];
                                String str7 = split[0];
                                k03Var.c = str7;
                                k03Var.d = split[1];
                                List list2 = (List) hashMap.get(str7);
                                if (list2 == null) {
                                    String str8 = split[0];
                                    ArrayList arrayList4 = new ArrayList();
                                    hashMap.put(str8, arrayList4);
                                    list2 = arrayList4;
                                }
                                list2.add(k03Var);
                            } else {
                                bufferedReader.close();
                                String str9 = f2.phone;
                                int i6 = 4;
                                while (true) {
                                    if (i6 >= 1) {
                                        List list3 = (List) hashMap.get(str9.substring(0, i6));
                                        if (list3 == null || list3.size() <= 0) {
                                            i6--;
                                        } else {
                                            String str10 = ((k03) list3.get(0)).c;
                                            if (str10.endsWith("0") && str6.startsWith("0")) {
                                                str6 = str6.substring(1);
                                            }
                                            str6 = ah4.y("+", str10, str6);
                                            z2 = true;
                                        }
                                    }
                                }
                                if (!z2) {
                                    Context context = a.b;
                                    String upperCase = context != null ? ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US) : Locale.getDefault().getCountry();
                                    if (upperCase.endsWith("0") && str6.startsWith("0")) {
                                        str6 = str6.substring(1);
                                    }
                                    str6 = ah4.y("+", upperCase, str6);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str6);
                    contentValues.put("data2", (Integer) 2);
                    arrayList3.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList3);
                    hw1Var2.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 10:
                ((hw1) this.b).k9((TLRPC.TL_attachMenuBot) this.d, (TLRPC.User) this.c);
                break;
            case 11:
                rv1 rv1Var = (rv1) this.b;
                ce ceVar3 = (ce) this.c;
                td2 td2Var = (td2) this.d;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                ceVar3.b(200L);
                boolean z3 = rv1Var.a.getMessagesController().n4.l.f && !TextUtils.isEmpty(rv1Var.a.getMessagesController().n4.Z2.f);
                boolean z4 = (contentsettings == null || !contentsettings.sensitive_can_change) && z3;
                boolean[] zArr2 = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(rv1Var.a.getParentActivity());
                if (z3) {
                    zArr2[0] = true;
                } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                    ri2 ri2Var = new ri2(1, rv1Var.a.getResourceProvider(), rv1Var.a.getParentActivity());
                    ri2Var.setBackground(jwb.M0(false));
                    ri2Var.e(jh6.M0(2131748209, null), "", zArr2[0], false, false);
                    ri2Var.setPadding(jh6.a0 ? am.M(16.0f) : am.M(8.0f), 0, jh6.a0 ? am.M(8.0f) : am.M(16.0f), 0);
                    frameLayout.addView(ri2Var, b1f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    ri2Var.setOnClickListener(new we(zArr2, (byte) 9));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rv1Var.a.getResourceProvider(), rv1Var.a.getParentActivity());
                alertDialog$Builder.a.S = jh6.M0(2131748200, null);
                alertDialog$Builder.a.U = jh6.M0(z4 ? 2131748202 : 2131748203, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.H = (byte) 9;
                alertDialog$Builder.g(jh6.M0(z4 ? 2131748201 : 2131752564, null), null);
                if (!z4) {
                    alertDialog$Builder.j(jh6.M0(2131748208, null), new lg(rv1Var, td2Var, zArr2, z3, contentsettings));
                }
                rv1Var.a.showDialog(alertDialog$Builder.a);
                break;
            case 12:
                rv1 rv1Var2 = (rv1) this.b;
                ca7 ca7Var2 = (ca7) this.c;
                bv1 bv1Var = (bv1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    hw1 hw1Var3 = rv1Var2.a;
                    int D0 = ca7Var2.D0();
                    TLRPC.MessageMedia o1 = ca7.o1(ca7Var2.k);
                    if (o1 instanceof TLRPC.TL_messageMediaDice) {
                        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) o1).game_outcome;
                    }
                    y0 y0Var = new y0(rv1Var2, ca7Var2, (byte) 26);
                    int i7 = wya.U1;
                    TLRPC.EmojiGameInfo emojiGameInfo = li7.s1(hw1Var3.getCurrentAccount()).q5;
                    if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                        long j = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).prev_stake;
                        l31 l31Var = new l31(hw1Var3.getContext(), hw1Var3.getResourceProvider());
                        l31Var.a.setScaleX(1.25f);
                        l31Var.a.setScaleY(1.25f);
                        if (D0 == 1) {
                            l31Var.a.setImageResource(R.drawable.dice1);
                        } else if (D0 == 2) {
                            l31Var.a.setImageResource(R.drawable.dice2);
                        } else {
                            ca9 ca9Var = l31Var.a;
                            if (D0 == 3) {
                                ca9Var.setImageResource(R.drawable.dice3);
                            } else if (D0 == 4) {
                                ca9Var.setImageResource(R.drawable.dice4);
                            } else if (D0 == 5) {
                                ca9Var.setImageResource(R.drawable.dice5);
                            } else if (D0 == 6) {
                                ca9Var.setImageResource(R.drawable.dice6);
                            } else {
                                ca9Var.setScaleX(0.8f);
                                l31Var.a.setScaleY(0.8f);
                                l31Var.a.setImageDrawable(ay3.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(jh6.M0(2131744812, null));
                        spannableStringBuilder2.append((CharSequence) t7b.L0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) i61.b(jh6.M0(2131744810, null), new zpa(hw1Var3, y0Var, b), hw1Var3.getResourceProvider(), null));
                        am.E2(l31Var.b);
                        h61 h61Var = new h61(hw1Var3.getContext());
                        l31Var.b = h61Var;
                        h61Var.setSingleLine();
                        l31Var.b.setTypeface(Typeface.SANS_SERIF);
                        l31Var.b.setTextSize(1, 15.0f);
                        l31Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        l31Var.b.setPadding(0, am.M(8.0f), 0, am.M(8.0f));
                        l31Var.addView(l31Var.b, b1f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        l31Var.b.setText(t7b.T0(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        hxb.G(l31Var.b, jwb.vj, hw1Var3.getResourceProvider());
                        l31Var.setTextColor(jwb.w0(jwb.wj, hw1Var3.getResourceProvider()));
                        l31Var.b.setSingleLine(false);
                        l31Var.b.setMaxLines(2);
                        c41 c41Var = new c41(hw1Var3.getResourceProvider(), hw1Var3.getContext(), true);
                        c41Var.e(jh6.M0(2131744811, null));
                        c41Var.b = new tya(y0Var, j, (byte) 0);
                        l31Var.setButton(c41Var);
                        m41.b0(hw1Var3).b(l31Var, 2750).j();
                        break;
                    }
                } else {
                    bv1Var.run();
                    break;
                }
                break;
            case 13:
                v82 v82Var = (v82) this.b;
                hw1 hw1Var4 = (hw1) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                Long l2 = (Long) obj;
                if (hw1Var4.X7()) {
                    ck.J(hw1Var4.getParentActivity(), hw1Var4.a(), new bf((Object) v82Var, (Object) tL_messageMediaToDo, (Object) l2, (byte) 24));
                    break;
                } else {
                    v82Var.v0.c(tL_messageMediaToDo, null, null, null, true, 0, l2.longValue());
                    v82Var.d.W(true);
                    break;
                }
            case 14:
                ((am3) this.b).d4((TLRPC.TL_attachMenuBot) this.c, (LaunchActivity) this.d);
                break;
            case 15:
                am3 am3Var = (am3) this.b;
                ce ceVar4 = (ce) this.c;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                ceVar4.r(150L);
                Boolean bool4 = am3Var.H.bot_participant;
                if (bool4 == null || !bool4.booleanValue()) {
                    runnable.run();
                    break;
                } else {
                    am3Var.getMessagesController().k(l3.longValue(), am3Var.getMessagesController().X1(Long.valueOf(am3Var.I)), null, am3Var, false, runnable, new ne(runnable, (byte) 11));
                    break;
                }
                break;
            case 16:
                x34 x34Var = (x34) this.b;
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
                        TLRPC.TL_messages_stickerSet m0 = rx6.d0(x34Var.a.G.d1).m0(rx6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = m0 != null ? m0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList5.add(new r34(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                break;
            case 17:
                xa4 xa4Var = (xa4) this.b;
                wa4 wa4Var = (wa4) this.c;
                ca7 ca7Var3 = (ca7) this.d;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) obj;
                xa4Var.b.put(wa4Var.b, tL_factCheck);
                ca7Var3.k.factcheck = tL_factCheck;
                break;
            case 18:
                Utilities.d.b(new lp1((hg4) this.b, (String) this.c, (String) this.d, (ydb) obj, (byte) 19));
                break;
            case 19:
                c cVar = (c) this.b;
                qkc qkcVar = (qkc) this.c;
                String str11 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    qkcVar.a(null, null);
                    break;
                } else {
                    TL_wallet.walletUserAddress walletuseraddress = new TL_wallet.walletUserAddress();
                    walletuseraddress.user_id = 0L;
                    walletuseraddress.address = str11;
                    walletuseraddress.public_key = bArr;
                    cVar.P.put(str11, walletuseraddress);
                    qkcVar.a(walletuseraddress, null);
                    break;
                }
            case 20:
                c cVar2 = (c) this.b;
                xkc xkcVar2 = (xkc) this.c;
                Runnable runnable3 = (Runnable) this.d;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, xkcVar2);
                cVar2.r.put(wallettransaction, runnable3);
                break;
            case 21:
                s85 s85Var = (s85) this.b;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) this.c;
                c cVar3 = (c) this.d;
                if (((Boolean) obj).booleanValue()) {
                    s85Var.h(walletstakinginfo);
                } else {
                    s85Var.m();
                    s85Var.g(true);
                }
                cVar3.M();
                break;
            case 22:
                la5 la5Var = (la5) this.b;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                g82 g82Var = (g82) this.d;
                la5Var.getClass();
                am.f3(new lp1(la5Var, tonconnectsession, (String) obj, g82Var, (byte) 27));
                break;
            case 23:
                la5 la5Var2 = (la5) this.b;
                ha5 ha5Var = (ha5) this.c;
                f92 f92Var = (f92) this.d;
                String str12 = (String) obj;
                la5Var2.getClass();
                ha5Var.p = !ha5Var.n && !la5Var2.i(ha5Var) && la5Var2.A(ha5Var) && str12 == null;
                f92Var.a(null, str12);
                break;
            case 24:
                la5 la5Var3 = (la5) this.b;
                ha5 ha5Var2 = (ha5) this.c;
                xkc xkcVar3 = (xkc) this.d;
                String str13 = (String) obj;
                ha5Var2.m = false;
                if (ha5Var2.r == null && la5Var3.g == ha5Var2) {
                    la5Var3.g = null;
                }
                xkcVar3.a(str13);
                break;
            case 25:
                da6 da6Var = (da6) this.b;
                eg6 eg6Var = (eg6) this.c;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) this.d;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj;
                eg6Var.setLoading(false);
                if (tL_premium_boostsStatus2 != null) {
                    da6Var.S1.boosts++;
                    if (da6Var.Y1 == 32 && (N0 = li7.s1(da6Var.a).N0(-da6Var.R1)) != null) {
                        N0.boosts_applied++;
                    }
                    da6Var.f1();
                    da6Var.l1(tL_premium_boostsStatus2, da6Var.V1);
                    fi1 fi1Var2 = da6Var.T1;
                    fi1Var2.m = da6Var.S1.next_level_boosts <= 0;
                    fi1Var2.l = true;
                    fi1Var2.a(tL_premium_myBoosts2);
                    da6Var.h1();
                    break;
                }
                break;
            case 26:
                wb6 wb6Var = (wb6) this.b;
                TLRPC.User[] userArr = (TLRPC.User[]) this.c;
                tb5 tb5Var = (tb5) this.d;
                Long l4 = (Long) obj;
                TLRPC.User X1 = l4 == null ? null : li7.s1(wb6Var.b).X1(l4);
                userArr[0] = X1;
                if (X1 == null) {
                    wb6Var.c();
                    gwb.x(null, 2131747796, wb6.d(), null);
                    break;
                } else {
                    tb5Var.run();
                    break;
                }
            case 27:
                boolean[] zArr3 = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                lw6 lw6Var = (lw6) this.d;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr3[0]) {
                    arrayListArr[0] = arrayList7;
                    lw6Var.run();
                    zArr3[0] = true;
                    break;
                }
                break;
            case 28:
                String str14 = (String) this.b;
                lf0 lf0Var = (lf0) this.c;
                String str15 = (String) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null) {
                    ArrayList j2 = ay3.j(str14, null);
                    for (int i8 = 0; i8 < j2.size(); i8++) {
                        ((yx3) j2.get(i8)).c = ay3.c(((yx3) j2.get(i8)).c.toString());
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
                                yx3 yx3Var = (yx3) obj3;
                                for (0; i < tL_messages_stickerSet.packs.size(); i + 1) {
                                    i = (tL_messages_stickerSet.packs.get(i).documents.contains(Long.valueOf(document.id)) && TextUtils.equals(ay3.c(tL_messages_stickerSet.packs.get(i).emoticon), yx3Var.c)) ? 0 : i + 1;
                                }
                            }
                        } else {
                            document = null;
                        }
                        i9++;
                    }
                    if (document != null) {
                        lf0Var.q(vs5.b(document), str15, ur3.f(document, jwb.m6, 0.2f, null), document);
                        lf0Var.invalidate();
                        break;
                    }
                }
                break;
            default:
                boolean[] zArr4 = (boolean[]) this.b;
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.c;
                ne7 ne7Var = (ne7) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (!zArr4[0]) {
                    if (userFull != null) {
                        botInfoArr[0] = userFull.bot_info;
                    }
                    am.f3(ne7Var);
                    break;
                }
                break;
        }
    }
}
