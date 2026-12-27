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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ru0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ ru0(int i, TLRPC.TL_error tL_error, iv0 iv0Var, w2c w2cVar, TwoStepVerificationActivity twoStepVerificationActivity, k10 k10Var, e eVar, long j) {
        this.b = i;
        this.d = tL_error;
        this.e = iv0Var;
        this.f = w2cVar;
        this.h = twoStepVerificationActivity;
        this.n = k10Var;
        this.r = eVar;
        this.c = j;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02de, code lost:
    
        if (r0.equals("STARS_REVENUE_ONLY_TON") == false) goto L128;
     */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [bqd, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v22 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        String str;
        int i;
        w51 Y;
        int i2;
        ?? r3;
        w51 b0;
        int i3;
        yp3 yp3Var;
        byte b = this.a;
        char c = 4;
        boolean[] zArr = md5.a;
        int i4 = this.b;
        Object obj = this.r;
        Object obj2 = this.n;
        Object obj3 = this.h;
        Object obj4 = this.f;
        Object obj5 = this.d;
        Object obj6 = this.e;
        switch (b) {
            case 0:
                TLObject tLObject = (TLObject) obj5;
                df dfVar = (df) obj6;
                Context context = (Context) obj4;
                bqd bqdVar = (bqd) obj3;
                sw0 sw0Var = (sw0) obj2;
                o oVar = (o) obj;
                if (tLObject instanceof hlc) {
                    hlc hlcVar = (hlc) tLObject;
                    TLRPC.BotInlineMessage botInlineMessage = hlcVar.result.send_message;
                    boolean z2 = botInlineMessage instanceof TLRPC.TL_botInlineMessageMediaWebPage;
                    int i5 = this.b;
                    long j = this.c;
                    if (z2) {
                        TLRPC.TL_botInlineMessageMediaWebPage tL_botInlineMessageMediaWebPage = (TLRPC.TL_botInlineMessageMediaWebPage) botInlineMessage;
                        if (!TextUtils.isEmpty(tL_botInlineMessageMediaWebPage.url)) {
                            String str2 = tL_botInlineMessageMediaWebPage.url;
                            su0 su0Var = new su0(dfVar, context, i5, j, hlcVar, bqdVar, sw0Var, oVar);
                            int[] iArr = new int[1];
                            m28[] m28VarArr = new m28[1];
                            j7d j7dVar = new j7d();
                            j7dVar.message = str2;
                            iArr[0] = ConnectionsManager.getInstance(i5).sendRequestTyped(j7dVar, new oc((byte) 0), new e(iArr, su0Var, m28VarArr, i5, (byte) 3));
                            dfVar.setOnCancelListener(new tu0(new bs7(iArr, i5, m28VarArr, (byte) 7), (byte) 0));
                            break;
                        }
                    }
                    File[] fileArr = new File[1];
                    uu0 uu0Var = new uu0(dfVar, context, i5, j, hlcVar, fileArr, bqdVar, sw0Var, oVar);
                    TLRPC.WebDocument webDocument = hlcVar.result.content;
                    if (webDocument != null && !TextUtils.isEmpty(webDocument.url)) {
                        TLRPC.BotInlineResult botInlineResult = hlcVar.result;
                        TLRPC.BotInlineMessage botInlineMessage2 = botInlineResult.send_message;
                        if ((botInlineMessage2 instanceof TLRPC.TL_botInlineMessageMediaAuto) || (botInlineMessage2 instanceof TLRPC.TL_botInlineMessageMediaWebPage)) {
                            String str3 = botInlineResult.content.url;
                            String x = lz5.x(str3, null);
                            String E = TextUtils.isEmpty(x) ? gk4.E(hlcVar.result.content.mime_type) : w50.i(".", x);
                            File file = new File(gk4.B(4), Utilities.a(str3) + E);
                            if (file.exists()) {
                                uu0Var.run();
                                break;
                            } else {
                                HttpGetFileTask httpGetFileTask = new HttpGetFileTask(new x0(fileArr, uu0Var, (byte) 8), null);
                                httpGetFileTask.setDestFile(file);
                                httpGetFileTask.setMaxSize(8388608L);
                                httpGetFileTask.execute(str3);
                                dfVar.setOnCancelListener(new tu0(httpGetFileTask, (byte) 1));
                                break;
                            }
                        }
                    }
                    uu0Var.run();
                    break;
                } else {
                    oVar.a("MESSAGE_EXPIRED", null);
                    break;
                }
                break;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                iv0 iv0Var = (iv0) obj6;
                w2c w2cVar = (w2c) obj4;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj3;
                k10 k10Var = (k10) obj2;
                e eVar = (e) obj;
                zArr[i4] = false;
                if (tL_error == null || ((!"API_WITHDRAWAL_FEATURE_DISABLED".equals(tL_error.text) && !"FEATURE_DISABLED".equals(tL_error.text)) || iv0Var == null)) {
                    twoStepVerificationActivity.B0();
                    if (!md5.h(tL_error, twoStepVerificationActivity)) {
                        twoStepVerificationActivity.finishFragment();
                        if (tL_error != null) {
                            String str4 = tL_error.text;
                            if (str4 == null || !str4.startsWith("FLOOD_WAIT")) {
                                str = null;
                                String str5 = tL_error.text;
                                if (str5 == null || !str5.startsWith("TMP_PASSWORD")) {
                                    String str6 = tL_error.text;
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
                                            i = 2131749161;
                                            break;
                                        case 1:
                                        case 3:
                                            i = 2131749154;
                                            break;
                                        case 2:
                                            i = 2131749487;
                                            break;
                                        case 4:
                                            i = 2131749160;
                                            break;
                                        case 5:
                                            i = 2131749485;
                                            break;
                                        default:
                                            i = 0;
                                            break;
                                    }
                                    if (i != 0) {
                                        rw2.v(null, i, k10Var != null ? w51.Y() : w51.b0(eVar), R.raw.error, 36);
                                        break;
                                    } else {
                                        w51.e0(tL_error);
                                        break;
                                    }
                                } else {
                                    Y = w51.Y();
                                    i2 = 2131749155;
                                }
                            } else {
                                Y = w51.Y();
                                i2 = 2131750605;
                                str = null;
                            }
                            rw2.v(str, i2, Y, R.raw.error, 36);
                            break;
                        } else {
                            if (k10Var != null) {
                                k10Var.run();
                                z = true;
                            } else {
                                int currentAccount = eVar.getCurrentAccount();
                                ld5 ld5Var = new ld5(currentAccount, this.c, eVar);
                                md5.b[currentAccount] = ld5Var;
                                q28.f(currentAccount).k(q28.F3, new Object[0]);
                                an.i3(new jd5(ld5Var, (byte) 0), 1000L);
                                z = true;
                                if (iv0Var != null) {
                                    tfb.v(i4, true).Q(true);
                                }
                            }
                            tfb.v(i4, z).L();
                            bw0.g(i4).l(aee.h(i4).e());
                            bw0.g(i4).j(aee.h(i4).e(), z);
                            c.F(i4).O();
                            break;
                        }
                    }
                } else {
                    iv0Var.a(w2cVar, twoStepVerificationActivity);
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) obj4;
                e eVar2 = (e) obj3;
                iv0 iv0Var2 = (iv0) obj2;
                k10 k10Var2 = (k10) obj;
                if (tL_error2 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    twoStepVerificationActivity2.H = password;
                    TwoStepVerificationActivity.n0(password);
                    md5.b(eVar2, this.c, twoStepVerificationActivity2.m0(), twoStepVerificationActivity2, iv0Var2, k10Var2);
                    break;
                } else {
                    zArr[i4] = false;
                    twoStepVerificationActivity2.B0();
                    w51.e0(tL_error2);
                    break;
                }
            case 3:
                vy5 vy5Var = (vy5) obj5;
                String str7 = (String) obj6;
                vy5Var.getClass();
                an.h3(new lg(this.b, str7, (TLRPC.InputFile) obj4, (TLRPC.InputEncryptedFile) obj3, (byte[]) obj2, (byte[]) obj, this.c));
                vy5Var.b.u.remove(str7);
                break;
            default:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                TLObject tLObject3 = (TLObject) obj5;
                String str8 = (String) obj4;
                String str9 = (String) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                String str10 = (String) obj;
                String str11 = LaunchActivity.I1;
                ArrayList arrayList = launchActivity.j0;
                ArrayList arrayList2 = launchActivity.h0;
                ArrayList arrayList3 = launchActivity.G0;
                if (tLObject3 instanceof e0c) {
                    e0c e0cVar = (e0c) tLObject3;
                    int i6 = this.b;
                    wp7.w1(i6).q4(e0cVar.users, false);
                    TLRPC.TL_attachMenuBot tL_attachMenuBot = e0cVar.bot;
                    if (str8 != null) {
                        LaunchActivity.H0(launchActivity, launchActivity.S, tL_attachMenuBot, str8, false);
                        break;
                    } else {
                        e eVar3 = (e) w50.g(1, arrayList2);
                        if (an.S1() && !(eVar3 instanceof qx1) && !arrayList.isEmpty()) {
                            eVar3 = (e) w50.g(1, arrayList);
                        }
                        ArrayList arrayList4 = new ArrayList();
                        if (!TextUtils.isEmpty(str9)) {
                            String[] split = str9.split(" ");
                            int length = split.length;
                            int i7 = 0;
                            while (i7 < length) {
                                int i8 = i7;
                                String str12 = split[i8];
                                Pattern pattern = c57.X1;
                                String[] strArr = split;
                                ArrayList<f0c> arrayList5 = tL_attachMenuBot.peer_types;
                                int i9 = length;
                                int size = arrayList5.size();
                                int i10 = 0;
                                while (i10 < size) {
                                    f0c f0cVar = arrayList5.get(i10);
                                    int i11 = i10 + 1;
                                    f0c f0cVar2 = f0cVar;
                                    ArrayList<f0c> arrayList6 = arrayList5;
                                    if (((f0cVar2 == f0c.e || f0cVar2 == f0c.a) && str12.equals("bots")) || ((f0cVar2 == f0c.b && str12.equals("channels")) || ((f0cVar2 == f0c.c && str12.equals("groups")) || (f0cVar2 == f0c.d && str12.equals("users"))))) {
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
                            yp3Var = null;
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
                            yp3Var = new yp3(bundle);
                            yp3Var.H2 = new oc6(launchActivity, user, str10, i6);
                        }
                        if (tL_attachMenuBot.inactive) {
                            zz zzVar = new zz(launchActivity);
                            zzVar.setColor(fqd.v0(null, fqd.ca, false));
                            hrd.h(fqd.F5, null, zzVar);
                            zzVar.setAttachBot(tL_attachMenuBot);
                            w2f.a(launchActivity, new gg(launchActivity, i6, this.c, yp3Var, eVar3, user, str10), null);
                            break;
                        } else if (yp3Var != null) {
                            if (eVar3 != null) {
                                eVar3.dismissCurrentDialog();
                            }
                            for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                                if (((Dialog) arrayList3.get(i12)).isShowing()) {
                                    ((Dialog) arrayList3.get(i12)).dismiss();
                                }
                            }
                            arrayList3.clear();
                            launchActivity.u0(yp3Var);
                            break;
                        } else {
                            i3 = 2131753095;
                            if (eVar3 instanceof qx1) {
                                qx1 qx1Var = (qx1) eVar3;
                                if (c57.w(tL_attachMenuBot, qx1Var.j() != null ? qx1Var.j() : qx1Var.e)) {
                                    qx1Var.wa(user.id, str10, false);
                                    break;
                                } else {
                                    b0 = w51.b0(eVar3);
                                    r3 = 0;
                                }
                            } else {
                                r3 = 0;
                                b0 = w51.b0(eVar3);
                            }
                        }
                    }
                } else {
                    r3 = 0;
                    b0 = w51.b0((e) w50.g(1, arrayList2));
                    i3 = 2131753064;
                }
                uwb.v(r3, i3, b0, r3);
                break;
        }
    }

    public /* synthetic */ ru0(vy5 vy5Var, int i, String str, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, long j) {
        this.d = vy5Var;
        this.b = i;
        this.e = str;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.c = j;
    }

    public /* synthetic */ ru0(TLObject tLObject, int i, df dfVar, Context context, long j, bqd bqdVar, sw0 sw0Var, o oVar) {
        this.d = tLObject;
        this.b = i;
        this.e = dfVar;
        this.f = context;
        this.c = j;
        this.h = bqdVar;
        this.n = sw0Var;
        this.r = oVar;
    }

    public /* synthetic */ ru0(TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, iv0 iv0Var, k10 k10Var, int i) {
        this.e = tL_error;
        this.d = tLObject;
        this.f = twoStepVerificationActivity;
        this.h = eVar;
        this.c = j;
        this.n = iv0Var;
        this.r = k10Var;
        this.b = i;
    }

    public /* synthetic */ ru0(LaunchActivity launchActivity, TLObject tLObject, int i, String str, String str2, TLRPC.User user, String str3, long j) {
        this.e = launchActivity;
        this.d = tLObject;
        this.b = i;
        this.f = str;
        this.h = str2;
        this.n = user;
        this.r = str3;
        this.c = j;
    }
}
