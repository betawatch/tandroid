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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sh7 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sh7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d8f
    public final void a(Object obj) {
        Uri uri;
        Intent intent;
        BufferedReader bufferedReader;
        ArrayList<TLRPC.Document> arrayList;
        vub P0;
        TLRPC.Document document;
        int i;
        byte b = 5;
        byte b2 = 24;
        r10 = false;
        r10 = false;
        r10 = false;
        boolean z = false;
        int i2 = 0;
        Object[] objArr = null;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                gj7 gj7Var = (gj7) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ph7 ph7Var = (ph7) this.d;
                rcd rcdVar = (rcd) obj;
                ArrayList arrayList3 = new ArrayList();
                if (!rcdVar.messages.isEmpty()) {
                    xo6 xo6Var = new xo6();
                    xo6 xo6Var2 = new xo6();
                    for (int i3 = 0; i3 < rcdVar.users.size(); i3++) {
                        xo6Var.k(rcdVar.users.get(i3).id, rcdVar.users.get(i3));
                    }
                    for (int i4 = 0; i4 < rcdVar.chats.size(); i4++) {
                        xo6Var2.k(rcdVar.chats.get(i4).id, rcdVar.chats.get(i4));
                    }
                    for (int i5 = 0; i5 < rcdVar.messages.size(); i5++) {
                        xa7 xa7Var = new xa7(gj7Var.currentAccount, rcdVar.messages.get(i5), xo6Var, xo6Var2, true, false);
                        xa7Var.R();
                        arrayList3.add(xa7Var);
                    }
                    gj7Var.getFileLoader().m(arrayList3);
                }
                nm.h3(new i35((Object) gj7Var, (Object) rcdVar, (Object) arrayList2, (Object) arrayList3, (Object) ph7Var, (byte) 26));
                break;
            case 1:
                oe oeVar = (oe) this.b;
                ValueAnimator[] valueAnimatorArr = (ValueAnimator[]) this.c;
                Window window = (Window) this.d;
                Float f = (Float) obj;
                if (oeVar.l == valueAnimatorArr[0]) {
                    window.setDimAmount(f.floatValue());
                    ze zeVar = oeVar.o;
                    in0 in0Var = zeVar.H0;
                    if (in0Var != null) {
                        in0Var.updateColors();
                        zeVar.b1.invalidate();
                        break;
                    }
                }
                break;
            case 2:
                l lVar = (l) this.b;
                k kVar = (k) this.c;
                Activity activity = (Activity) this.d;
                String str = (String) obj;
                if (!TextUtils.isEmpty(str) && kVar.getWebView() != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str.trim());
                    nm.c(spannableStringBuilder, 1, false, true);
                    URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
                    int length = spannableStringBuilder.length();
                    int i6 = 0;
                    for (int i7 = 0; i7 < uRLSpanArr.length; i7++) {
                        length = Math.min(spannableStringBuilder.getSpanStart(uRLSpanArr[i7]), length);
                        i6 = Math.max(spannableStringBuilder.getSpanEnd(uRLSpanArr[i7]), i6);
                    }
                    lVar.l0.k(false);
                    Pattern pattern = Utilities.a;
                    try {
                        uri = Uri.parse(str);
                    } catch (Exception unused) {
                        uri = null;
                    }
                    if ((uRLSpanArr.length <= 0 || length != 0 || i6 <= 0) && (uri == null || uri.getScheme() == null)) {
                        gb.b(activity, str);
                        cx0 webView = kVar.getWebView();
                        String str2 = f4a.a().b;
                        webView.loadUrl(str2 != null ? str2 + URLEncoder.encode(str) : null);
                        break;
                    } else {
                        if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                            str = e21.x(uri, "https", null, uri.getEncodedPath(), "/");
                        }
                        kVar.getWebView().loadUrl(str);
                        break;
                    }
                }
                break;
            case 3:
                l lVar2 = (l) this.b;
                String str3 = (String) this.c;
                String str4 = (String) this.d;
                Boolean bool = (Boolean) obj;
                gj7.w1(lVar2.b0).m(str3, true);
                if (!TextUtils.isEmpty(str4) && !TextUtils.equals(str4, str3)) {
                    gj7.w1(lVar2.b0).m(str4, true);
                }
                if (bool.booleanValue()) {
                    LaunchActivity.P1 = new ju(lVar2, b);
                    break;
                } else {
                    lVar2.a0();
                    break;
                }
                break;
            case 4:
                t00 t00Var = (t00) this.b;
                ((boolean[]) this.c)[0] = false;
                new o5(t00Var.getContext(), (wie) this.d, t00Var.f2, (List) obj).show();
                break;
            case 5:
                e10 e10Var = (e10) this.b;
                boolean[] zArr = (boolean[]) this.c;
                wie wieVar = (wie) this.d;
                List list = (List) obj;
                zArr[0] = false;
                if (e10Var.g2 != null) {
                    new o5(e10Var.getContext(), wieVar, e10Var.g2, list).show();
                    e10Var.dismiss();
                    break;
                }
                break;
            case 6:
                j40 j40Var = (j40) this.b;
                ze zeVar2 = (ze) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.d;
                p3c p3cVar = (p3c) obj;
                if (p3cVar == null) {
                    zeVar2.dismiss();
                    break;
                } else {
                    l4e l4eVar = new l4e();
                    l4eVar.peer = gj7.w1(j40Var.a).n1(b6f.h(j40Var.a).e());
                    TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                    l4eVar.media = tL_inputMediaUploadedDocument;
                    tL_inputMediaUploadedDocument.file = p3cVar;
                    tL_inputMediaUploadedDocument.mime_type = document2.mime_type;
                    tL_inputMediaUploadedDocument.attributes.addAll(document2.attributes);
                    ConnectionsManager.getInstance(j40Var.a).sendRequest(l4eVar, new wm(j40Var, zeVar2, b3));
                    break;
                }
            case 7:
                hx0 hx0Var = (hx0) this.b;
                String str5 = (String) this.c;
                ex0 ex0Var = (ex0) this.d;
                Boolean bool2 = (Boolean) obj;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", bool2.booleanValue() ? TextUtils.isEmpty(str5) ? "removed" : "updated" : "failed");
                    hx0Var.u(ex0Var, "biometry_token_updated", jSONObject);
                    break;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 8:
                ji1 ji1Var = (ji1) this.b;
                ahd ahdVar = (ahd) this.c;
                d8f d8fVar = (d8f) this.d;
                bhd bhdVar = (bhd) obj;
                ji1Var.m = ahdVar.next_level_boosts <= 0;
                ji1Var.a(bhdVar);
                d8fVar.a(ji1Var);
                break;
            case 9:
                yv1 yv1Var = (yv1) this.b;
                ra7 ra7Var = (ra7) this.c;
                xa7 xa7Var2 = (xa7) this.d;
                Long l = (Long) obj;
                if (ra7Var != null) {
                    ArrayList arrayList4 = ra7Var.d;
                    for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                        if (!yv1Var.getSendMessagesHelper().j0(l.longValue(), (xa7) arrayList4.get(i8), false)) {
                            b3 = 0;
                        }
                    }
                    if (b3 != 0 && yv1Var.k4 == 0) {
                        yv1Var.oa(false);
                        break;
                    }
                } else if (yv1Var.getSendMessagesHelper().j0(l.longValue(), xa7Var2, false)) {
                    yv1Var.Zd(false);
                    if (yv1Var.k4 == 0) {
                        yv1Var.oa(false);
                        break;
                    }
                }
                break;
            case 10:
                yv1 yv1Var2 = (yv1) this.b;
                qzc qzcVar = (qzc) this.c;
                String str6 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (yv1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (qzcVar != null) {
                        intent2.putExtra("name", hx2.m(0, qzcVar.first_name, qzcVar.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList5 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str6.startsWith("+")) {
                        qzc f2 = yv1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            tg4.g(e2, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                b03 b03Var = new b03();
                                b03Var.a = split[2];
                                String str7 = split[0];
                                b03Var.c = str7;
                                b03Var.d = split[1];
                                List list2 = (List) hashMap.get(str7);
                                if (list2 == null) {
                                    String str8 = split[0];
                                    ArrayList arrayList6 = new ArrayList();
                                    hashMap.put(str8, arrayList6);
                                    list2 = arrayList6;
                                }
                                list2.add(b03Var);
                            } else {
                                bufferedReader.close();
                                String str9 = f2.phone;
                                int i9 = 4;
                                while (true) {
                                    if (i9 >= 1) {
                                        List list3 = (List) hashMap.get(str9.substring(0, i9));
                                        if (list3 == null || list3.size() <= 0) {
                                            i9--;
                                        } else {
                                            String str10 = ((b03) list3.get(0)).c;
                                            if (str10.endsWith("0") && str6.startsWith("0")) {
                                                str6 = str6.substring(1);
                                            }
                                            str6 = ss6.o("+", str10, str6);
                                            objArr = 1;
                                        }
                                    }
                                }
                                if (objArr == null) {
                                    Context context = a.b;
                                    String upperCase = context != null ? ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US) : Locale.getDefault().getCountry();
                                    if (upperCase.endsWith("0") && str6.startsWith("0")) {
                                        str6 = str6.substring(1);
                                    }
                                    str6 = ss6.o("+", upperCase, str6);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str6);
                    contentValues.put("data2", (Integer) 2);
                    arrayList5.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList5);
                    yv1Var2.getParentActivity().startActivity(intent2);
                    break;
                }
                break;
            case 11:
                ((yv1) this.b).u9((ppb) this.d, (qzc) this.c);
                break;
            case 12:
                kv1 kv1Var = (kv1) this.b;
                ze zeVar3 = (ze) this.c;
                od2 od2Var = (od2) this.d;
                f3d f3dVar = (f3d) obj;
                zeVar3.b(200L);
                boolean z2 = kv1Var.a.getMessagesController().r4.l.f && !TextUtils.isEmpty((String) kv1Var.a.getMessagesController().r4.f3.g);
                Object[] objArr2 = (f3dVar == null || !f3dVar.sensitive_can_change) && z2;
                boolean[] zArr2 = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(kv1Var.a.getParentActivity());
                if (z2) {
                    zArr2[0] = true;
                } else if (f3dVar != null && f3dVar.sensitive_can_change) {
                    ni2 ni2Var = new ni2(1, kv1Var.a.getResourceProvider(), kv1Var.a.getParentActivity());
                    ni2Var.setBackground(aje.L0(false));
                    ni2Var.e(ki6.M0(2131748121, null), "", zArr2[0], false, false);
                    ni2Var.setPadding(ki6.a0 ? nm.M(16.0f) : nm.M(8.0f), 0, ki6.a0 ? nm.M(8.0f) : nm.M(16.0f), 0);
                    frameLayout.addView(ni2Var, nqh.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    ni2Var.setOnClickListener(new kf(zArr2, (byte) 9));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kv1Var.a.getResourceProvider(), kv1Var.a.getParentActivity());
                alertDialog$Builder.a.V = ki6.M0(2131748112, null);
                alertDialog$Builder.a.X = ki6.M0(objArr2 != false ? 2131748114 : 2131748115, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.K = (byte) 9;
                alertDialog$Builder.g(ki6.M0(objArr2 != false ? 2131748113 : 2131752532, null), null);
                if (objArr2 == false) {
                    alertDialog$Builder.j(ki6.M0(2131748120, null), new kh(kv1Var, od2Var, zArr2, z2, f3dVar));
                }
                kv1Var.a.showDialog(alertDialog$Builder.a);
                break;
            case 13:
                kv1 kv1Var2 = (kv1) this.b;
                xa7 xa7Var3 = (xa7) this.c;
                xu1 xu1Var = (xu1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    yv1 yv1Var3 = kv1Var2.a;
                    int G0 = xa7Var3.G0();
                    TLRPC.MessageMedia s1 = xa7.s1(xa7Var3.k);
                    if (s1 instanceof TLRPC.TL_messageMediaDice) {
                        mbd mbdVar = ((TLRPC.TL_messageMediaDice) s1).game_outcome;
                    }
                    x0 x0Var = new x0(kv1Var2, xa7Var3, (byte) 27);
                    int i10 = sya.X1;
                    jbd jbdVar = gj7.w1(yv1Var3.getCurrentAccount()).u5;
                    if (jbdVar instanceof kbd) {
                        long j = ((kbd) jbdVar).prev_stake;
                        u31 u31Var = new u31(yv1Var3.getContext(), yv1Var3.getResourceProvider());
                        u31Var.a.setScaleX(1.25f);
                        u31Var.a.setScaleY(1.25f);
                        if (G0 == 1) {
                            u31Var.a.setImageResource(R.drawable.dice1);
                        } else if (G0 == 2) {
                            u31Var.a.setImageResource(R.drawable.dice2);
                        } else {
                            sa9 sa9Var = u31Var.a;
                            if (G0 == 3) {
                                sa9Var.setImageResource(R.drawable.dice3);
                            } else if (G0 == 4) {
                                sa9Var.setImageResource(R.drawable.dice4);
                            } else if (G0 == 5) {
                                sa9Var.setImageResource(R.drawable.dice5);
                            } else if (G0 == 6) {
                                sa9Var.setImageResource(R.drawable.dice6);
                            } else {
                                sa9Var.setScaleX(0.8f);
                                u31Var.a.setScaleY(0.8f);
                                u31Var.a.setImageDrawable(nz3.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ki6.M0(2131744689, null));
                        spannableStringBuilder2.append((CharSequence) s7b.S0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) s61.b(ki6.M0(2131744687, null), new mda(yv1Var3, x0Var, b2), yv1Var3.getResourceProvider(), null));
                        nm.F2(u31Var.b);
                        r61 r61Var = new r61(yv1Var3.getContext());
                        u31Var.b = r61Var;
                        r61Var.setSingleLine();
                        u31Var.b.setTypeface(Typeface.SANS_SERIF);
                        u31Var.b.setTextSize(1, 15.0f);
                        u31Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        u31Var.b.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
                        u31Var.addView(u31Var.b, nqh.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        u31Var.b.setText(s7b.a1(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        cke.G(u31Var.b, aje.pj, yv1Var3.getResourceProvider());
                        u31Var.setTextColor(aje.u0(aje.qj, yv1Var3.getResourceProvider()));
                        u31Var.b.setSingleLine(false);
                        u31Var.b.setMaxLines(2);
                        l41 l41Var = new l41(yv1Var3.getResourceProvider(), yv1Var3.getContext(), true);
                        l41Var.e(ki6.M0(2131744688, null));
                        l41Var.b = new vx9(x0Var, j, (byte) 3);
                        u31Var.setButton(l41Var);
                        u41.b0(yv1Var3).b(u31Var, 2750).j();
                        break;
                    }
                } else {
                    xu1Var.run();
                    break;
                }
                break;
            case 14:
                o82 o82Var = (o82) this.b;
                yv1 yv1Var4 = (yv1) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                Long l2 = (Long) obj;
                if (yv1Var4.f8()) {
                    qk.J(yv1Var4.getParentActivity(), yv1Var4.a(), new ag(o82Var, tL_messageMediaToDo, l2, b2));
                    break;
                } else {
                    o82Var.y0.a(tL_messageMediaToDo, null, null, null, true, 0, l2.longValue());
                    o82Var.d.V(true);
                    break;
                }
            case 15:
                ((zm3) this.b).k4((ppb) this.c, (LaunchActivity) this.d);
                break;
            case 16:
                zm3 zm3Var = (zm3) this.b;
                ze zeVar4 = (ze) this.c;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                zeVar4.r(150L);
                Boolean bool4 = zm3Var.K.bot_participant;
                if (bool4 == null || !bool4.booleanValue()) {
                    runnable.run();
                    break;
                } else {
                    zm3Var.getMessagesController().k(l3.longValue(), zm3Var.getMessagesController().b2(Long.valueOf(zm3Var.L)), null, zm3Var, false, runnable, new cg(runnable, (byte) 11));
                    break;
                }
                break;
            case 17:
                t44 t44Var = (t44) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ArrayList arrayList8 = (ArrayList) obj;
                int size = arrayList8.size();
                while (i2 < size) {
                    Object obj2 = arrayList8.get(i2);
                    i2++;
                    rrc rrcVar = (rrc) obj2;
                    if (rrcVar instanceof trc) {
                        arrayList = ((trc) rrcVar).documents;
                    } else if (rrcVar instanceof vrc) {
                        TLRPC.TL_messages_stickerSet n0 = sy6.e0(t44Var.a.J.g1).n0(sy6.c0(rrcVar.set), Integer.valueOf(rrcVar.set.hash), true, false, null);
                        arrayList = n0 != null ? n0.documents : null;
                    } else {
                        arrayList = rrcVar.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList7.add(new n44(rrcVar, arrayList));
                    }
                }
                runnable2.run();
                break;
            case 18:
                ic4 ic4Var = (ic4) this.b;
                hc4 hc4Var = (hc4) this.c;
                xa7 xa7Var4 = (xa7) this.d;
                g0c g0cVar = (g0c) obj;
                ic4Var.b.put(hc4Var.b, g0cVar);
                xa7Var4.k.factcheck = g0cVar;
                break;
            case 19:
                Utilities.d.b(new mp1((qh4) this.b, (String) this.c, (String) this.d, (odb) obj, (byte) 17));
                break;
            case 20:
                c cVar = (c) this.b;
                w7f w7fVar = (w7f) this.c;
                String str11 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    w7fVar.a(null, null);
                    break;
                } else {
                    d2d d2dVar = new d2d();
                    d2dVar.user_id = 0L;
                    d2dVar.address = str11;
                    d2dVar.public_key = bArr;
                    cVar.Q.put(str11, d2dVar);
                    w7fVar.a(d2dVar, null);
                    break;
                }
            case 21:
                c cVar2 = (c) this.b;
                d8f d8fVar2 = (d8f) this.c;
                Runnable runnable3 = (Runnable) this.d;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, d8fVar2);
                cVar2.r.put(wallettransaction, runnable3);
                break;
            case 22:
                za5 za5Var = (za5) this.b;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) this.c;
                c cVar3 = (c) this.d;
                if (((Boolean) obj).booleanValue()) {
                    za5Var.l(walletstakinginfo);
                } else {
                    za5Var.q(0L);
                    za5Var.k(true);
                }
                cVar3.O();
                break;
            case 23:
                sc5 sc5Var = (sc5) this.b;
                ssc sscVar = (ssc) this.c;
                z72 z72Var = (z72) this.d;
                sc5Var.getClass();
                nm.h3(new mp1(sc5Var, sscVar, (String) obj, z72Var, (byte) 26));
                break;
            case 24:
                sc5 sc5Var2 = (sc5) this.b;
                pc5 pc5Var = (pc5) this.c;
                y82 y82Var = (y82) this.d;
                String str12 = (String) obj;
                sc5Var2.getClass();
                if (!pc5Var.n && !sc5Var2.i(pc5Var) && sc5Var2.A(pc5Var) && str12 == null) {
                    z = true;
                }
                pc5Var.p = z;
                y82Var.a(null, str12);
                break;
            case 25:
                sc5 sc5Var3 = (sc5) this.b;
                pc5 pc5Var2 = (pc5) this.c;
                d8f d8fVar3 = (d8f) this.d;
                String str13 = (String) obj;
                pc5Var2.m = false;
                if (pc5Var2.r == null && sc5Var3.g == pc5Var2) {
                    sc5Var3.g = null;
                }
                d8fVar3.a(str13);
                break;
            case 26:
                gb6 gb6Var = (gb6) this.b;
                fh6 fh6Var = (fh6) this.c;
                bhd bhdVar2 = (bhd) this.d;
                ahd ahdVar2 = (ahd) obj;
                fh6Var.setLoading(false);
                if (ahdVar2 != null) {
                    gb6Var.V1.boosts++;
                    if (gb6Var.b2 == 32 && (P0 = gj7.w1(gb6Var.a).P0(-gb6Var.U1)) != null) {
                        P0.boosts_applied++;
                    }
                    gb6Var.g1();
                    gb6Var.m1(ahdVar2, gb6Var.Y1);
                    ji1 ji1Var2 = gb6Var.W1;
                    ji1Var2.m = gb6Var.V1.next_level_boosts <= 0;
                    ji1Var2.l = true;
                    ji1Var2.a(bhdVar2);
                    gb6Var.i1();
                    break;
                }
                break;
            case 27:
                zc6 zc6Var = (zc6) this.b;
                qzc[] qzcVarArr = (qzc[]) this.c;
                ke5 ke5Var = (ke5) this.d;
                Long l4 = (Long) obj;
                qzc b22 = l4 == null ? null : gj7.w1(zc6Var.b).b2(l4);
                qzcVarArr[0] = b22;
                if (b22 == null) {
                    zc6Var.c();
                    emb.w(null, 2131747703, zc6.d(), null);
                    break;
                } else {
                    ke5Var.run();
                    break;
                }
            case 28:
                boolean[] zArr3 = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                lx6 lx6Var = (lx6) this.d;
                ArrayList arrayList9 = (ArrayList) obj;
                if (!zArr3[0]) {
                    arrayListArr[0] = arrayList9;
                    lx6Var.run();
                    zArr3[0] = true;
                    break;
                }
                break;
            default:
                String str14 = (String) this.b;
                cg0 cg0Var = (cg0) this.c;
                String str15 = (String) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null) {
                    ArrayList j2 = nz3.j(str14, null);
                    for (int i11 = 0; i11 < j2.size(); i11++) {
                        ((lz3) j2.get(i11)).c = nz3.c(((lz3) j2.get(i11)).c.toString());
                    }
                    int i12 = 0;
                    while (true) {
                        if (i12 < tL_messages_stickerSet.documents.size()) {
                            document = tL_messages_stickerSet.documents.get(i12);
                            int size2 = j2.size();
                            int i13 = 0;
                            while (i13 < size2) {
                                Object obj3 = j2.get(i13);
                                i13++;
                                lz3 lz3Var = (lz3) obj3;
                                for (0; i < tL_messages_stickerSet.packs.size(); i + 1) {
                                    i = (tL_messages_stickerSet.packs.get(i).documents.contains(Long.valueOf(document.id)) && TextUtils.equals(nz3.c(tL_messages_stickerSet.packs.get(i).emoticon), lz3Var.c)) ? 0 : i + 1;
                                }
                            }
                        } else {
                            document = null;
                        }
                        i12++;
                    }
                    if (document != null) {
                        cg0Var.q(yt5.b(document), str15, at3.f(document, aje.g6, 0.2f, null), document);
                        cg0Var.invalidate();
                        break;
                    }
                }
                break;
        }
    }
}
