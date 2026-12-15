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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jt0 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ jt0(int i, TLRPC.TL_error tL_error, zt0 zt0Var, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, g00 g00Var, e eVar, long j) {
        this.d = i;
        this.b = tL_error;
        this.e = zt0Var;
        this.f = tL_inputCheckPasswordSRP;
        this.h = twoStepVerificationActivity;
        this.n = g00Var;
        this.r = eVar;
        this.c = j;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02a8, code lost:
    
        if (r0.equals("STARS_REVENUE_ONLY_TON") == false) goto L123;
     */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16, types: [ayb, java.lang.String] */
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
        m41 Y;
        int i2;
        ?? r3;
        m41 b0;
        int i3;
        om3 om3Var;
        byte b = this.a;
        char c = 4;
        boolean[] zArr = v75.a;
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
                de deVar = (de) obj6;
                Context context = (Context) obj4;
                ayb aybVar = (ayb) obj3;
                kv0 kv0Var = (kv0) obj2;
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
                            kt0 kt0Var = new kt0(deVar, context, i5, j, tL_messages_preparedInlineMessage, aybVar, kv0Var, pVar);
                            int[] iArr = new int[1];
                            ov7[] ov7VarArr = new ov7[1];
                            TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                            getwebpagepreview.message = str2;
                            iArr[0] = ConnectionsManager.getInstance(i5).sendRequestTyped(getwebpagepreview, new tc((byte) 0), new f(iArr, kt0Var, ov7VarArr, i5, (byte) 3));
                            deVar.setOnCancelListener(new lt0(new ql7(iArr, i5, ov7VarArr, (byte) 7), (byte) 0));
                            break;
                        }
                    }
                    File[] fileArr = new File[1];
                    mt0 mt0Var = new mt0(deVar, context, i5, j, tL_messages_preparedInlineMessage, fileArr, aybVar, kv0Var, pVar);
                    TLRPC.WebDocument webDocument = tL_messages_preparedInlineMessage.result.content;
                    if (webDocument != null && !TextUtils.isEmpty(webDocument.url)) {
                        TLRPC.BotInlineResult botInlineResult = tL_messages_preparedInlineMessage.result;
                        TLRPC.BotInlineMessage botInlineMessage2 = botInlineResult.send_message;
                        if ((botInlineMessage2 instanceof TLRPC.TL_botInlineMessageMediaAuto) || (botInlineMessage2 instanceof TLRPC.TL_botInlineMessageMediaWebPage)) {
                            String str3 = botInlineResult.content.url;
                            String x = st5.x(str3, null);
                            String D = TextUtils.isEmpty(x) ? xf4.D(tL_messages_preparedInlineMessage.result.content.mime_type) : o40.j(".", x);
                            File file = new File(xf4.A(4), Utilities.a(str3) + D);
                            if (file.exists()) {
                                mt0Var.run();
                                break;
                            } else {
                                HttpGetFileTask httpGetFileTask = new HttpGetFileTask(new y0(fileArr, mt0Var, (byte) 7), null);
                                httpGetFileTask.setDestFile(file);
                                httpGetFileTask.setMaxSize(8388608L);
                                httpGetFileTask.execute(str3);
                                deVar.setOnCancelListener(new lt0(httpGetFileTask, (byte) 1));
                                break;
                            }
                        }
                    }
                    mt0Var.run();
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
                zt0 zt0Var = (zt0) obj2;
                g00 g00Var = (g00) obj;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    twoStepVerificationActivity.E = password;
                    TwoStepVerificationActivity.g0(password);
                    v75.b(eVar, this.c, twoStepVerificationActivity.f0(), twoStepVerificationActivity, zt0Var, g00Var);
                    break;
                } else {
                    zArr[i4] = false;
                    twoStepVerificationActivity.u0();
                    m41.e0(tL_error);
                    break;
                }
            case 2:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                zt0 zt0Var2 = (zt0) obj6;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj4;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) obj3;
                g00 g00Var2 = (g00) obj2;
                e eVar2 = (e) obj;
                zArr[i4] = false;
                if (tL_error2 == null || ((!"API_WITHDRAWAL_FEATURE_DISABLED".equals(tL_error2.text) && !"FEATURE_DISABLED".equals(tL_error2.text)) || zt0Var2 == null)) {
                    twoStepVerificationActivity2.u0();
                    if (!v75.h(tL_error2, twoStepVerificationActivity2)) {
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
                                            i = 2131749240;
                                            break;
                                        case 1:
                                        case 3:
                                            i = 2131749233;
                                            break;
                                        case 2:
                                            i = 2131749554;
                                            break;
                                        case 4:
                                            i = 2131749239;
                                            break;
                                        case 5:
                                            i = 2131749552;
                                            break;
                                        default:
                                            i = 0;
                                            break;
                                    }
                                    if (i != 0) {
                                        zu2.u(null, i, g00Var2 != null ? m41.Y() : m41.b0(eVar2), R.raw.error, 36);
                                        break;
                                    } else {
                                        m41.e0(tL_error2);
                                        break;
                                    }
                                } else {
                                    Y = m41.Y();
                                    i2 = 2131749234;
                                }
                            } else {
                                Y = m41.Y();
                                i2 = 2131750641;
                                str = null;
                            }
                            zu2.u(str, i2, Y, R.raw.error, 36);
                            break;
                        } else {
                            if (g00Var2 != null) {
                                g00Var2.run();
                                z = true;
                            } else {
                                int currentAccount = eVar2.getCurrentAccount();
                                u75 u75Var = new u75(currentAccount, this.c, eVar2);
                                v75.b[currentAccount] = u75Var;
                                sv7.f(currentAccount).k(sv7.C3, new Object[0]);
                                bm.g3(new q75(u75Var, (byte) 0), 1000L);
                                z = true;
                                if (zt0Var2 != null) {
                                    e7b.v(i4, true).Q(true);
                                }
                            }
                            e7b.v(i4, z).L();
                            tu0.g(i4).l(glc.h(i4).e());
                            tu0.g(i4).j(glc.h(i4).e(), z);
                            c.D(i4).M();
                            break;
                        }
                    }
                } else {
                    zt0Var2.a(tL_inputCheckPasswordSRP, twoStepVerificationActivity2);
                    break;
                }
                break;
            case 3:
                ct5 ct5Var = (ct5) obj5;
                String str7 = (String) obj6;
                ct5Var.getClass();
                bm.f3(new lf(this.d, str7, (TLRPC.InputFile) obj4, (TLRPC.InputEncryptedFile) obj3, (byte[]) obj2, (byte[]) obj, this.c));
                ct5Var.b.u.remove(str7);
                break;
            default:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                TLObject tLObject3 = (TLObject) obj5;
                String str8 = (String) obj4;
                String str9 = (String) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                String str10 = (String) obj;
                String str11 = LaunchActivity.D1;
                ArrayList arrayList = launchActivity.g0;
                ArrayList arrayList2 = launchActivity.e0;
                ArrayList arrayList3 = launchActivity.D0;
                if (tLObject3 instanceof TLRPC.TL_attachMenuBotsBot) {
                    TLRPC.TL_attachMenuBotsBot tL_attachMenuBotsBot = (TLRPC.TL_attachMenuBotsBot) tLObject3;
                    int i6 = this.d;
                    mj7.s1(i6).k4(tL_attachMenuBotsBot.users, false);
                    TLRPC.TL_attachMenuBot tL_attachMenuBot = tL_attachMenuBotsBot.bot;
                    if (str8 != null) {
                        LaunchActivity.G0(launchActivity, launchActivity.P, tL_attachMenuBot, str8, false);
                        break;
                    } else {
                        e eVar3 = (e) o40.h(1, arrayList2);
                        if (bm.R1() && !(eVar3 instanceof gw1) && !arrayList.isEmpty()) {
                            eVar3 = (e) o40.h(1, arrayList);
                        }
                        ArrayList arrayList4 = new ArrayList();
                        if (!TextUtils.isEmpty(str9)) {
                            String[] split = str9.split(" ");
                            int length = split.length;
                            int i7 = 0;
                            while (i7 < length) {
                                int i8 = i7;
                                String str12 = split[i8];
                                Pattern pattern = qy6.U1;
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
                            om3Var = null;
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
                            om3Var = new om3(bundle);
                            om3Var.E2 = new h66(launchActivity, user, str10, i6);
                        }
                        if (tL_attachMenuBot.inactive) {
                            vy vyVar = new vy(launchActivity);
                            vyVar.setColor(eyb.v0(null, eyb.ca, false));
                            gzb.h(eyb.F5, null, vyVar);
                            vyVar.setAttachBot(tL_attachMenuBot);
                            h8d.a(launchActivity, new ff(launchActivity, i6, this.c, om3Var, eVar3, user, str10), null);
                            break;
                        } else if (om3Var != null) {
                            if (eVar3 != null) {
                                eVar3.dismissCurrentDialog();
                            }
                            for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                                if (((Dialog) arrayList3.get(i12)).isShowing()) {
                                    ((Dialog) arrayList3.get(i12)).dismiss();
                                }
                            }
                            arrayList3.clear();
                            launchActivity.t0(om3Var);
                            break;
                        } else {
                            i3 = 2131753127;
                            if (eVar3 instanceof gw1) {
                                gw1 gw1Var = (gw1) eVar3;
                                if (qy6.v(tL_attachMenuBot, gw1Var.h() != null ? gw1Var.h() : gw1Var.e)) {
                                    gw1Var.ia(user.id, str10, false);
                                    break;
                                } else {
                                    b0 = m41.b0(eVar3);
                                    r3 = 0;
                                }
                            } else {
                                r3 = 0;
                                b0 = m41.b0(eVar3);
                            }
                        }
                    }
                } else {
                    r3 = 0;
                    b0 = m41.b0((e) o40.h(1, arrayList2));
                    i3 = 2131753096;
                }
                l4c.x(r3, i3, b0, r3);
                break;
        }
    }

    public /* synthetic */ jt0(ct5 ct5Var, int i, String str, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, long j) {
        this.b = ct5Var;
        this.d = i;
        this.e = str;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.c = j;
    }

    public /* synthetic */ jt0(TLObject tLObject, int i, de deVar, Context context, long j, ayb aybVar, kv0 kv0Var, p pVar) {
        this.b = tLObject;
        this.d = i;
        this.e = deVar;
        this.f = context;
        this.c = j;
        this.h = aybVar;
        this.n = kv0Var;
        this.r = pVar;
    }

    public /* synthetic */ jt0(TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, zt0 zt0Var, g00 g00Var, int i) {
        this.e = tL_error;
        this.b = tLObject;
        this.f = twoStepVerificationActivity;
        this.h = eVar;
        this.c = j;
        this.n = zt0Var;
        this.r = g00Var;
        this.d = i;
    }

    public /* synthetic */ jt0(LaunchActivity launchActivity, TLObject tLObject, int i, String str, String str2, TLRPC.User user, String str3, long j) {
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
