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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rd implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rd(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // glc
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
                sd sdVar = (sd) this.b;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) this.c;
                Window window = (Window) this.d;
                Float f = (Float) obj;
                if (sdVar.l == valueAnimatorArr[0]) {
                    window.setDimAmount(f.floatValue());
                    de deVar = sdVar.o;
                    qm0 qm0Var = deVar.E0;
                    if (qm0Var != null) {
                        qm0Var.updateColors();
                        deVar.Y0.invalidate();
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
                    bm.c(spannableStringBuilder, 1, false, true);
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
                        ib.b(activity, str);
                        vw0 webView = mVar.getWebView();
                        String str2 = z3a.a().b;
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
                xi7.s1(oVar2.Y).m(str3, true);
                if (!TextUtils.isEmpty(str4) && !TextUtils.equals(str4, str3)) {
                    xi7.s1(oVar2.Y).m(str4, true);
                }
                if (bool.booleanValue()) {
                    LaunchActivity.J1 = new wt(oVar2, b);
                    break;
                } else {
                    oVar2.a0();
                    break;
                }
                break;
            case 3:
                e00 e00Var = (e00) this.b;
                ((boolean[]) this.c)[0] = false;
                new p5(e00Var.getContext(), (iwb) this.d, e00Var.c2, (List) obj).show();
                break;
            case 4:
                p00 p00Var = (p00) this.b;
                boolean[] zArr = (boolean[]) this.c;
                iwb iwbVar = (iwb) this.d;
                List list = (List) obj;
                zArr[0] = false;
                if (p00Var.d2 != null) {
                    new p5(p00Var.getContext(), iwbVar, p00Var.d2, list).show();
                    p00Var.dismiss();
                    break;
                }
                break;
            case 5:
                q30 q30Var = (q30) this.b;
                de deVar2 = (de) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj;
                if (inputFile == null) {
                    deVar2.dismiss();
                    break;
                } else {
                    TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                    tL_messages_uploadMedia.peer = xi7.s1(q30Var.a).j1(njc.h(q30Var.a).e());
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                    tL_inputMediaUploadedDocument.file = inputFile;
                    tL_inputMediaUploadedDocument.mime_type = document2.mime_type;
                    tL_inputMediaUploadedDocument.attributes.addAll(document2.attributes);
                    ConnectionsManager.getInstance(q30Var.a).sendRequest(tL_messages_uploadMedia, new km(q30Var, deVar2, true ? (byte) 1 : (byte) 0));
                    break;
                }
            case 6:
                zw0 zw0Var = (zw0) this.b;
                String str5 = (String) this.c;
                xw0 xw0Var = (xw0) this.d;
                Boolean bool2 = (Boolean) obj;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool2.booleanValue() ? TextUtils.isEmpty(str5) ? "removed" : "updated" : "failed");
                    zw0Var.u(xw0Var, "biometry_token_updated", jSONObject);
                    break;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 7:
                hi1 hi1Var = (hi1) this.b;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) this.c;
                glc glcVar = (glc) this.d;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) obj;
                hi1Var.m = tL_premium_boostsStatus.next_level_boosts <= 0;
                hi1Var.a(tL_premium_myBoosts);
                glcVar.a(hi1Var);
                break;
            case 8:
                kw1 kw1Var = (kw1) this.b;
                ka7 ka7Var = (ka7) this.c;
                pa7 pa7Var = (pa7) this.d;
                Long l = (Long) obj;
                if (ka7Var != null) {
                    ArrayList arrayList2 = ka7Var.d;
                    int i5 = 0;
                    while (i5 < arrayList2.size()) {
                        if (!kw1Var.getSendMessagesHelper().j0(l.longValue(), (pa7) arrayList2.get(i5), false)) {
                            z = false;
                        }
                        i5++;
                        z = z;
                    }
                    if (z && kw1Var.g4 == 0) {
                        kw1Var.da(false);
                        break;
                    }
                } else if (kw1Var.getSendMessagesHelper().j0(l.longValue(), pa7Var, false)) {
                    kw1Var.Id(false);
                    if (kw1Var.g4 == 0) {
                        kw1Var.da(false);
                        break;
                    }
                }
                break;
            case 9:
                kw1 kw1Var2 = (kw1) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str6 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (kw1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", sx2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str6.startsWith("+")) {
                        TLRPC.User f2 = kw1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            mf4.g(e2, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                n03 n03Var = new n03();
                                n03Var.a = split[2];
                                String str7 = split[0];
                                n03Var.c = str7;
                                n03Var.d = split[1];
                                List list2 = (List) hashMap.get(str7);
                                if (list2 == null) {
                                    String str8 = split[0];
                                    ArrayList arrayList4 = new ArrayList();
                                    hashMap.put(str8, arrayList4);
                                    list2 = arrayList4;
                                }
                                list2.add(n03Var);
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
                                            String str10 = ((n03) list3.get(0)).c;
                                            if (str10.endsWith("0") && str6.startsWith("0")) {
                                                str6 = str6.substring(1);
                                            }
                                            str6 = bh4.y("+", str10, str6);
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
                                    str6 = bh4.y("+", upperCase, str6);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str6);
                    contentValues.put("data2", (Integer) 2);
                    arrayList3.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList3);
                    kw1Var2.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 10:
                ((kw1) this.b).j9((TLRPC.TL_attachMenuBot) this.d, (TLRPC.User) this.c);
                break;
            case 11:
                uv1 uv1Var = (uv1) this.b;
                de deVar3 = (de) this.c;
                vd2 vd2Var = (vd2) this.d;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                deVar3.b(200L);
                boolean z2 = uv1Var.a.getMessagesController().n4.l.f && !TextUtils.isEmpty(uv1Var.a.getMessagesController().n4.a3.f);
                boolean z3 = (contentsettings == null || !contentsettings.sensitive_can_change) && z2;
                boolean[] zArr2 = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(uv1Var.a.getParentActivity());
                byte b3 = 9;
                if (z2) {
                    zArr2[0] = true;
                } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                    ri2 ri2Var = new ri2(1, uv1Var.a.getResourceProvider(), uv1Var.a.getParentActivity());
                    ri2Var.setBackground(nwb.M0(false));
                    ri2Var.e(kh6.M0(2131748217, null), "", zArr2[0], false, false);
                    ri2Var.setPadding(kh6.a0 ? bm.M(16.0f) : bm.M(8.0f), 0, kh6.a0 ? bm.M(8.0f) : bm.M(16.0f), 0);
                    frameLayout.addView(ri2Var, k1f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    ri2Var.setOnClickListener(new xe(zArr2, b3));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uv1Var.a.getResourceProvider(), uv1Var.a.getParentActivity());
                alertDialog$Builder.a.S = kh6.M0(2131748208, null);
                alertDialog$Builder.a.U = kh6.M0(z3 ? 2131748210 : 2131748211, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.H = (byte) 9;
                alertDialog$Builder.g(kh6.M0(z3 ? 2131748209 : 2131752563, null), null);
                if (!z3) {
                    alertDialog$Builder.j(kh6.M0(2131748216, null), new mg(uv1Var, vd2Var, zArr2, z2, contentsettings));
                }
                uv1Var.a.showDialog(alertDialog$Builder.a);
                break;
            case 12:
                uv1 uv1Var2 = (uv1) this.b;
                pa7 pa7Var2 = (pa7) this.c;
                ev1 ev1Var = (ev1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    kw1 kw1Var3 = uv1Var2.a;
                    int D0 = pa7Var2.D0();
                    TLRPC.MessageMedia o1 = pa7.o1(pa7Var2.k);
                    if (o1 instanceof TLRPC.TL_messageMediaDice) {
                        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) o1).game_outcome;
                    }
                    y0 y0Var = new y0(uv1Var2, pa7Var2, (byte) 26);
                    int i7 = cza.U1;
                    TLRPC.EmojiGameInfo emojiGameInfo = xi7.s1(kw1Var3.getCurrentAccount()).q5;
                    if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                        long j = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).prev_stake;
                        l31 l31Var = new l31(kw1Var3.getContext(), kw1Var3.getResourceProvider());
                        l31Var.a.setScaleX(1.25f);
                        l31Var.a.setScaleY(1.25f);
                        if (D0 == 1) {
                            l31Var.a.setImageResource(R.drawable.dice1);
                        } else if (D0 == 2) {
                            l31Var.a.setImageResource(R.drawable.dice2);
                        } else {
                            la9 la9Var = l31Var.a;
                            if (D0 == 3) {
                                la9Var.setImageResource(R.drawable.dice3);
                            } else if (D0 == 4) {
                                la9Var.setImageResource(R.drawable.dice4);
                            } else if (D0 == 5) {
                                la9Var.setImageResource(R.drawable.dice5);
                            } else if (D0 == 6) {
                                la9Var.setImageResource(R.drawable.dice6);
                            } else {
                                la9Var.setScaleX(0.8f);
                                l31Var.a.setScaleY(0.8f);
                                l31Var.a.setImageDrawable(dy3.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(kh6.M0(2131744826, null));
                        spannableStringBuilder2.append((CharSequence) y7b.K0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) i61.b(kh6.M0(2131744824, null), new fqa(kw1Var3, y0Var, b), kw1Var3.getResourceProvider(), null));
                        bm.E2(l31Var.b);
                        h61 h61Var = new h61(kw1Var3.getContext());
                        l31Var.b = h61Var;
                        h61Var.setSingleLine();
                        l31Var.b.setTypeface(Typeface.SANS_SERIF);
                        l31Var.b.setTextSize(1, 15.0f);
                        l31Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        l31Var.b.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
                        l31Var.addView(l31Var.b, k1f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        l31Var.b.setText(y7b.S0(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        lxb.G(l31Var.b, nwb.vj, kw1Var3.getResourceProvider());
                        l31Var.setTextColor(nwb.w0(nwb.wj, kw1Var3.getResourceProvider()));
                        l31Var.b.setSingleLine(false);
                        l31Var.b.setMaxLines(2);
                        c41 c41Var = new c41(kw1Var3.getResourceProvider(), kw1Var3.getContext(), true);
                        c41Var.e(kh6.M0(2131744825, null));
                        c41Var.b = new zya(y0Var, j, b2);
                        l31Var.setButton(c41Var);
                        m41.b0(kw1Var3).b(l31Var, 2750).j();
                        break;
                    }
                } else {
                    ev1Var.run();
                    break;
                }
                break;
            case 13:
                x82 x82Var = (x82) this.b;
                kw1 kw1Var4 = (kw1) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                Long l2 = (Long) obj;
                if (kw1Var4.W7()) {
                    dk.J(kw1Var4.getParentActivity(), kw1Var4.a(), new cf((Object) x82Var, (Object) tL_messageMediaToDo, (Object) l2, (byte) 24));
                    break;
                } else {
                    x82Var.v0.c(tL_messageMediaToDo, null, null, null, true, 0, l2.longValue());
                    x82Var.d.W(true);
                    break;
                }
            case 14:
                ((bm3) this.b).c4((TLRPC.TL_attachMenuBot) this.c, (LaunchActivity) this.d);
                break;
            case 15:
                bm3 bm3Var = (bm3) this.b;
                de deVar4 = (de) this.c;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                deVar4.r(150L);
                Boolean bool4 = bm3Var.H.bot_participant;
                if (bool4 == null || !bool4.booleanValue()) {
                    runnable.run();
                    break;
                } else {
                    bm3Var.getMessagesController().k(l3.longValue(), bm3Var.getMessagesController().X1(Long.valueOf(bm3Var.I)), null, bm3Var, false, runnable, new oe(runnable, (byte) 11));
                    break;
                }
            case 16:
                z34 z34Var = (z34) this.b;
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
                        TLRPC.TL_messages_stickerSet m0 = dy6.d0(z34Var.a.G.d1).m0(dy6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        arrayList = m0 != null ? m0.documents : null;
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList5.add(new t34(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                break;
            case 17:
                ya4 ya4Var = (ya4) this.b;
                xa4 xa4Var = (xa4) this.c;
                pa7 pa7Var3 = (pa7) this.d;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) obj;
                ya4Var.b.put(xa4Var.b, tL_factCheck);
                pa7Var3.k.factcheck = tL_factCheck;
                break;
            case 18:
                Utilities.d.b(new np1((ig4) this.b, (String) this.c, (String) this.d, (deb) obj, (byte) 19));
                break;
            case 19:
                c cVar = (c) this.b;
                zkc zkcVar = (zkc) this.c;
                String str11 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    zkcVar.a(null, null);
                    break;
                } else {
                    TL_wallet.walletUserAddress walletuseraddress = new TL_wallet.walletUserAddress();
                    walletuseraddress.user_id = 0L;
                    walletuseraddress.address = str11;
                    walletuseraddress.public_key = bArr;
                    cVar.P.put(str11, walletuseraddress);
                    zkcVar.a(walletuseraddress, null);
                    break;
                }
            case 20:
                c cVar2 = (c) this.b;
                glc glcVar2 = (glc) this.c;
                Runnable runnable3 = (Runnable) this.d;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, glcVar2);
                cVar2.r.put(wallettransaction, runnable3);
                break;
            case 21:
                t85 t85Var = (t85) this.b;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) this.c;
                c cVar3 = (c) this.d;
                if (((Boolean) obj).booleanValue()) {
                    t85Var.h(walletstakinginfo);
                } else {
                    t85Var.m();
                    t85Var.g(true);
                }
                cVar3.M();
                break;
            case 22:
                ma5 ma5Var = (ma5) this.b;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.c;
                j82 j82Var = (j82) this.d;
                ma5Var.getClass();
                bm.f3(new np1(ma5Var, tonconnectsession, (String) obj, j82Var, (byte) 27));
                break;
            case 23:
                ma5 ma5Var2 = (ma5) this.b;
                ia5 ia5Var = (ia5) this.c;
                h92 h92Var = (h92) this.d;
                String str12 = (String) obj;
                ma5Var2.getClass();
                ia5Var.p = !ia5Var.n && !ma5Var2.i(ia5Var) && ma5Var2.A(ia5Var) && str12 == null;
                h92Var.a(null, str12);
                break;
            case 24:
                ma5 ma5Var3 = (ma5) this.b;
                ia5 ia5Var2 = (ia5) this.c;
                glc glcVar3 = (glc) this.d;
                String str13 = (String) obj;
                ia5Var2.m = false;
                if (ia5Var2.r == null && ma5Var3.g == ia5Var2) {
                    ma5Var3.g = null;
                }
                glcVar3.a(str13);
                break;
            case 25:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                u11 u11Var = (u11) this.c;
                int[] iArr = (int[]) this.d;
                Long l4 = (Long) obj;
                String str14 = LaunchActivity.C1;
                if (u11Var != null) {
                    u11Var.b();
                }
                if ((l4 != null ? xi7.s1(launchActivity.P).b2(l4.longValue()) : null) != null) {
                    new a35(launchActivity, iArr[0], l4.longValue(), null, null).show();
                    break;
                } else {
                    e Q = LaunchActivity.Q();
                    if (Q != null && (Q instanceof kw1)) {
                        ((kw1) Q).Rb();
                        break;
                    }
                }
                break;
            case 26:
                fa6 fa6Var = (fa6) this.b;
                fg6 fg6Var = (fg6) this.c;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) this.d;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj;
                fg6Var.setLoading(false);
                if (tL_premium_boostsStatus2 != null) {
                    fa6Var.S1.boosts++;
                    if (fa6Var.Y1 == 32 && (N0 = xi7.s1(fa6Var.a).N0(-fa6Var.R1)) != null) {
                        N0.boosts_applied++;
                    }
                    fa6Var.f1();
                    fa6Var.l1(tL_premium_boostsStatus2, fa6Var.V1);
                    hi1 hi1Var2 = fa6Var.T1;
                    hi1Var2.m = fa6Var.S1.next_level_boosts <= 0;
                    hi1Var2.l = true;
                    hi1Var2.a(tL_premium_myBoosts2);
                    fa6Var.h1();
                    break;
                }
                break;
            case 27:
                xb6 xb6Var = (xb6) this.b;
                TLRPC.User[] userArr = (TLRPC.User[]) this.c;
                tb5 tb5Var = (tb5) this.d;
                Long l5 = (Long) obj;
                TLRPC.User X1 = l5 == null ? null : xi7.s1(xb6Var.b).X1(l5);
                userArr[0] = X1;
                if (X1 == null) {
                    xb6Var.c();
                    kwb.x(null, 2131747804, xb6.d(), null);
                    break;
                } else {
                    tb5Var.run();
                    break;
                }
            case 28:
                boolean[] zArr3 = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                xw6 xw6Var = (xw6) this.d;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr3[0]) {
                    arrayListArr[0] = arrayList7;
                    xw6Var.run();
                    zArr3[0] = true;
                    break;
                }
                break;
            default:
                String str15 = (String) this.b;
                lf0 lf0Var = (lf0) this.c;
                String str16 = (String) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null) {
                    ArrayList j2 = dy3.j(str15, null);
                    for (int i8 = 0; i8 < j2.size(); i8++) {
                        ((by3) j2.get(i8)).c = dy3.c(((by3) j2.get(i8)).c.toString());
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
                                by3 by3Var = (by3) obj3;
                                for (0; i < tL_messages_stickerSet.packs.size(); i + 1) {
                                    i = (tL_messages_stickerSet.packs.get(i).documents.contains(Long.valueOf(document.id)) && TextUtils.equals(dy3.c(tL_messages_stickerSet.packs.get(i).emoticon), by3Var.c)) ? 0 : i + 1;
                                }
                            }
                        } else {
                            document = null;
                        }
                        i9++;
                    }
                    if (document != null) {
                        lf0Var.q(ws5.b(document), str16, vr3.f(document, nwb.m6, 0.2f, null), document);
                        lf0Var.invalidate();
                        break;
                    }
                }
                break;
        }
    }
}
