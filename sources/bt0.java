// default package

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bt0 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ bt0(int i, TLRPC.TL_error tL_error, rt0 rt0Var, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, vz vzVar, e eVar, long j) {
        this.d = i;
        this.b = tL_error;
        this.e = rt0Var;
        this.f = tL_inputCheckPasswordSRP;
        this.h = twoStepVerificationActivity;
        this.n = vzVar;
        this.r = eVar;
        this.c = j;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02a8, code lost:
    
        if (r0.equals("STARS_REVENUE_ONLY_TON") == false) goto L123;
     */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.String, wqb] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v23 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        String str;
        int i;
        d41 Y;
        int i2;
        ?? r3;
        d41 b0;
        int i3;
        bl3 bl3Var;
        byte b = this.a;
        char c = 4;
        boolean[] zArr = r35.a;
        int i4 = this.d;
        Object obj = this.r;
        Object obj2 = this.n;
        Object obj3 = this.h;
        Object obj4 = this.f;
        Object obj5 = this.b;
        Object obj6 = this.e;
        switch (b) {
            case 0:
                TLObject tLObject = (TLObject) obj5;
                ie ieVar = (ie) obj6;
                Context context = (Context) obj4;
                wqb wqbVar = (wqb) obj3;
                bv0 bv0Var = (bv0) obj2;
                p pVar = (p) obj;
                if (tLObject instanceof TLRPC.TL_messages_preparedInlineMessage) {
                    TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage = (TLRPC.TL_messages_preparedInlineMessage) tLObject;
                    TLRPC.BotInlineMessage botInlineMessage = tL_messages_preparedInlineMessage.result.send_message;
                    boolean z2 = botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaWebPage;
                    int i5 = this.d;
                    long j = this.c;
                    if (z2) {
                        TLRPC.TL_botInlineMessageMediaWebPage tL_botInlineMessageMediaWebPage = (TLRPC.TL_botInlineMessageMediaWebPage) botInlineMessage;
                        if (!TextUtils.isEmpty(tL_botInlineMessageMediaWebPage.url)) {
                            String str2 = tL_botInlineMessageMediaWebPage.url;
                            ct0 ct0Var = new ct0(ieVar, context, i5, j, tL_messages_preparedInlineMessage, wqbVar, bv0Var, pVar);
                            int[] iArr = new int[1];
                            kp7[] kp7VarArr = new kp7[1];
                            TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                            getwebpagepreview.message = str2;
                            iArr[0] = ConnectionsManager.getInstance(i5).sendRequestTyped(getwebpagepreview, new lc((byte) 0), new f(iArr, ct0Var, kp7VarArr, i5, (byte) 3));
                            ieVar.setOnCancelListener(new dt0(new eh7(iArr, i5, kp7VarArr, (byte) 7), (byte) 0));
                            break;
                        }
                    }
                    File[] fileArr = new File[1];
                    et0 et0Var = new et0(ieVar, context, i5, j, tL_messages_preparedInlineMessage, fileArr, wqbVar, bv0Var, pVar);
                    TLRPC.WebDocument webDocument = tL_messages_preparedInlineMessage.result.content;
                    if (webDocument != null && !TextUtils.isEmpty(webDocument.url)) {
                        TLRPC.BotInlineResult botInlineResult = tL_messages_preparedInlineMessage.result;
                        TLRPC.BotInlineMessage botInlineMessage2 = botInlineResult.send_message;
                        if ((botInlineMessage2 instanceof TLRPC.TL_botInlineMessageMediaAuto) || (botInlineMessage2 instanceof TLRPC.TL_botInlineMessageMediaWebPage)) {
                            String str3 = botInlineResult.content.url;
                            String x = dp5.x(str3, null);
                            String C = TextUtils.isEmpty(x) ? ad4.C(tL_messages_preparedInlineMessage.result.content.mime_type) : b10.i(".", x);
                            File file = new File(ad4.z(4), Utilities.a(str3) + C);
                            if (file.exists()) {
                                et0Var.run();
                                break;
                            } else {
                                HttpGetFileTask httpGetFileTask = new HttpGetFileTask(new y0(fileArr, et0Var, (byte) 7), null);
                                httpGetFileTask.setDestFile(file);
                                httpGetFileTask.setMaxSize(8388608L);
                                httpGetFileTask.execute(str3);
                                ieVar.setOnCancelListener(new dt0(httpGetFileTask, (byte) 1));
                                break;
                            }
                        }
                    }
                    et0Var.run();
                    break;
                } else {
                    pVar.a("MESSAGE_EXPIRED", null);
                    break;
                }
                break;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj4;
                e eVar = (e) obj3;
                rt0 rt0Var = (rt0) obj2;
                vz vzVar = (vz) obj;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    r35.b(eVar, this.c, twoStepVerificationActivity.e0(), twoStepVerificationActivity, rt0Var, vzVar);
                    break;
                } else {
                    zArr[i4] = false;
                    twoStepVerificationActivity.t0();
                    d41.e0(tL_error);
                    break;
                }
            case 2:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                rt0 rt0Var2 = (rt0) obj6;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj4;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) obj3;
                vz vzVar2 = (vz) obj2;
                e eVar2 = (e) obj;
                zArr[i4] = false;
                if (tL_error2 == null || ((!"API_WITHDRAWAL_FEATURE_DISABLED".equals(tL_error2.text) && !"FEATURE_DISABLED".equals(tL_error2.text)) || rt0Var2 == null)) {
                    twoStepVerificationActivity2.t0();
                    if (!r35.h(tL_error2, twoStepVerificationActivity2)) {
                        twoStepVerificationActivity2.finishFragment();
                        if (tL_error2 != null) {
                            String str4 = tL_error2.text;
                            if (str4 == null || !str4.startsWith("FLOOD_WAIT")) {
                                str = null;
                                String str5 = tL_error2.text;
                                if (str5 == null || !str5.startsWith("TMP_PASSWORD")) {
                                    String str6 = tL_error2.text;
                                    str6.getClass();
                                    switch (str6.hashCode()) {
                                        case -1154072843:
                                            if (str6.equals("AMOUNT_TOO_SMALL")) {
                                                c = 0;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case -577854011:
                                            if (str6.equals("FEATURE_DISABLED")) {
                                                c = 1;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case -456249281:
                                            if (str6.equals("WALLET_CREATING")) {
                                                c = 2;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 54255434:
                                            if (str6.equals("API_WITHDRAWAL_FEATURE_DISABLED")) {
                                                c = 3;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 367129409:
                                            break;
                                        case 1149363434:
                                            if (str6.equals("WALLET_UNAVAILABLE")) {
                                                c = 5;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        case 1810617411:
                                            if (str6.equals("AVAILABLE_BALANCE_TOO_SMALL")) {
                                                c = 6;
                                                break;
                                            }
                                            c = 65535;
                                            break;
                                        default:
                                            c = 65535;
                                            break;
                                    }
                                    switch (c) {
                                        case 0:
                                        case 6:
                                            i = 2131749241;
                                            break;
                                        case 1:
                                        case 3:
                                            i = 2131749234;
                                            break;
                                        case 2:
                                            i = 2131749552;
                                            break;
                                        case 4:
                                            i = 2131749240;
                                            break;
                                        case 5:
                                            i = 2131749550;
                                            break;
                                        default:
                                            i = 0;
                                            break;
                                    }
                                    if (i != 0) {
                                        ht2.v(null, i, vzVar2 != null ? d41.Y() : d41.b0(eVar2), R.raw.error, 36);
                                        break;
                                    } else {
                                        d41.e0(tL_error2);
                                        break;
                                    }
                                } else {
                                    Y = d41.Y();
                                    i2 = 2131749235;
                                }
                            } else {
                                Y = d41.Y();
                                i2 = 2131750615;
                                str = null;
                            }
                            ht2.v(str, i2, Y, R.raw.error, 36);
                            break;
                        } else {
                            if (vzVar2 != null) {
                                vzVar2.run();
                                z = true;
                            } else {
                                int currentAccount = eVar2.getCurrentAccount();
                                q35 q35Var = new q35(currentAccount, this.c, eVar2);
                                r35.b[currentAccount] = q35Var;
                                op7.f(currentAccount).k(op7.A3, new Object[0]);
                                hm.d3(new m35(q35Var, (byte) 0), 1000L);
                                z = true;
                                if (rt0Var2 != null) {
                                    e0b.v(i4, true).Q(true);
                                }
                            }
                            e0b.v(i4, z).L();
                            ku0.g(i4).l(aec.h(i4).e());
                            ku0.g(i4).j(aec.h(i4).e(), z);
                            c.C(i4).J();
                            break;
                        }
                    }
                } else {
                    rt0Var2.a(tL_inputCheckPasswordSRP, twoStepVerificationActivity2);
                    break;
                }
                break;
            case 3:
                mo5 mo5Var = (mo5) obj5;
                String str7 = (String) obj6;
                mo5Var.getClass();
                hm.c3(new rf(this.d, str7, (TLRPC.InputFile) obj4, (TLRPC.InputEncryptedFile) obj3, (byte[]) obj2, (byte[]) obj, this.c));
                mo5Var.b.u.remove(str7);
                break;
            default:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                TLObject tLObject3 = (TLObject) obj5;
                String str8 = (String) obj4;
                String str9 = (String) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                String str10 = (String) obj;
                String str11 = LaunchActivity.C1;
                ArrayList arrayList = launchActivity.g0;
                ArrayList arrayList2 = launchActivity.e0;
                ArrayList arrayList3 = launchActivity.D0;
                if (tLObject3 instanceof TLRPC.TL_attachMenuBotsBot) {
                    TLRPC.TL_attachMenuBotsBot tL_attachMenuBotsBot = (TLRPC.TL_attachMenuBotsBot) tLObject3;
                    int i6 = this.d;
                    ye7.t1(i6).k4(tL_attachMenuBotsBot.users, false);
                    TLRPC.TL_attachMenuBot tL_attachMenuBot = tL_attachMenuBotsBot.bot;
                    if (str8 != null) {
                        LaunchActivity.G0(launchActivity, launchActivity.P, tL_attachMenuBot, str8, false);
                        break;
                    } else {
                        e eVar3 = (e) b10.g(1, arrayList2);
                        if (hm.O1() && !(eVar3 instanceof zv1) && !arrayList.isEmpty()) {
                            eVar3 = (e) b10.g(1, arrayList);
                        }
                        ArrayList arrayList4 = new ArrayList();
                        if (!TextUtils.isEmpty(str9)) {
                            String[] split = str9.split(" ");
                            int length = split.length;
                            int i7 = 0;
                            while (i7 < length) {
                                int i8 = i7;
                                String str12 = split[i8];
                                Pattern pattern = iu6.U1;
                                String[] strArr = split;
                                ArrayList<TLRPC.AttachMenuPeerType> arrayList5 = tL_attachMenuBot.peer_types;
                                int i9 = length;
                                int size = arrayList5.size();
                                int i10 = 0;
                                while (i10 < size) {
                                    TLRPC.AttachMenuPeerType attachMenuPeerType = arrayList5.get(i10);
                                    int i11 = i10 + 1;
                                    TLRPC.AttachMenuPeerType attachMenuPeerType2 = attachMenuPeerType;
                                    ArrayList<TLRPC.AttachMenuPeerType> arrayList6 = arrayList5;
                                    if ((((attachMenuPeerType2 instanceof TLRPC.TL_attachMenuPeerTypeSameBotPM) || (attachMenuPeerType2 instanceof TLRPC.TL_attachMenuPeerTypeBotPM)) && str12.equals("bots")) || (((attachMenuPeerType2 instanceof TLRPC.TL_attachMenuPeerTypeBroadcast) && str12.equals("channels")) || (((attachMenuPeerType2 instanceof TLRPC.TL_attachMenuPeerTypeChat) && str12.equals("groups")) || ((attachMenuPeerType2 instanceof TLRPC.TL_attachMenuPeerTypePM) && str12.equals("users"))))) {
                                        arrayList4.add(str12);
                                        i7 = i8 + 1;
                                        split = strArr;
                                        length = i9;
                                    } else {
                                        arrayList5 = arrayList6;
                                        i10 = i11;
                                    }
                                }
                                i7 = i8 + 1;
                                split = strArr;
                                length = i9;
                            }
                        }
                        if (arrayList4.isEmpty()) {
                            bl3Var = null;
                        } else {
                            Bundle bundle = new Bundle();
                            bundle.putInt("dialogsType", 14);
                            bundle.putBoolean("onlySelect", true);
                            bundle.putBoolean("allowGroups", arrayList4.contains("groups"));
                            bundle.putBoolean("allowMegagroups", arrayList4.contains("groups"));
                            bundle.putBoolean("allowLegacyGroups", arrayList4.contains("groups"));
                            bundle.putBoolean("allowUsers", arrayList4.contains("users"));
                            bundle.putBoolean("allowChannels", arrayList4.contains("channels"));
                            bundle.putBoolean("allowBots", arrayList4.contains("bots"));
                            bl3Var = new bl3(bundle);
                            bl3Var.E2 = new v16(launchActivity, user, str10, i6);
                        }
                        if (tL_attachMenuBot.inactive) {
                            yy yyVar = new yy(launchActivity);
                            yyVar.setColor(brb.w0(null, brb.ia, false));
                            asb.h(brb.L5, null, yyVar);
                            yyVar.setAttachBot(tL_attachMenuBot);
                            m0d.a(launchActivity, new mf(launchActivity, i6, this.c, bl3Var, eVar3, user, str10), null);
                            break;
                        } else if (bl3Var != null) {
                            if (eVar3 != null) {
                                eVar3.dismissCurrentDialog();
                            }
                            for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                                if (((Dialog) arrayList3.get(i12)).isShowing()) {
                                    ((Dialog) arrayList3.get(i12)).dismiss();
                                }
                            }
                            arrayList3.clear();
                            launchActivity.t0(bl3Var);
                            break;
                        } else {
                            i3 = 2131753101;
                            if (eVar3 instanceof zv1) {
                                zv1 zv1Var = (zv1) eVar3;
                                if (iu6.v(tL_attachMenuBot, zv1Var.i() != null ? zv1Var.i() : zv1Var.e)) {
                                    zv1Var.ma(user.id, str10, false);
                                    break;
                                } else {
                                    b0 = d41.b0(eVar3);
                                    r3 = 0;
                                }
                            } else {
                                r3 = 0;
                                b0 = d41.b0(eVar3);
                            }
                        }
                    }
                } else {
                    r3 = 0;
                    b0 = d41.b0((e) b10.g(1, arrayList2));
                    i3 = 2131753070;
                }
                yqb.x(r3, i3, b0, r3);
                break;
        }
    }

    public /* synthetic */ bt0(mo5 mo5Var, int i, String str, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, long j) {
        this.b = mo5Var;
        this.d = i;
        this.e = str;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.c = j;
    }

    public /* synthetic */ bt0(TLObject tLObject, int i, ie ieVar, Context context, long j, wqb wqbVar, bv0 bv0Var, p pVar) {
        this.b = tLObject;
        this.d = i;
        this.e = ieVar;
        this.f = context;
        this.c = j;
        this.h = wqbVar;
        this.n = bv0Var;
        this.r = pVar;
    }

    public /* synthetic */ bt0(TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, rt0 rt0Var, vz vzVar, int i) {
        this.e = tL_error;
        this.b = tLObject;
        this.f = twoStepVerificationActivity;
        this.h = eVar;
        this.c = j;
        this.n = rt0Var;
        this.r = vzVar;
        this.d = i;
    }

    public /* synthetic */ bt0(LaunchActivity launchActivity, TLObject tLObject, int i, String str, String str2, TLRPC.User user, String str3, long j) {
        this.e = launchActivity;
        this.b = tLObject;
        this.d = i;
        this.f = str;
        this.h = str2;
        this.n = user;
        this.r = str3;
        this.c = j;
    }
}
