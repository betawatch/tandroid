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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ft0 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ ft0(int i, bvb bvbVar, ut0 ut0Var, yyb yybVar, TwoStepVerificationActivity twoStepVerificationActivity, s00 s00Var, e eVar, long j) {
        this.d = i;
        this.b = bvbVar;
        this.e = ut0Var;
        this.f = yybVar;
        this.h = twoStepVerificationActivity;
        this.n = s00Var;
        this.r = eVar;
        this.c = j;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02aa, code lost:
    
        if (r0.equals("STARS_REVENUE_ONLY_TON") == false) goto L123;
     */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [ave, java.lang.String] */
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
        d41 Y;
        int i2;
        ?? r3;
        d41 b0;
        int i3;
        dk3 dk3Var;
        byte b = this.a;
        char c = 4;
        boolean[] zArr = u45.a;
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
                bf bfVar = (bf) obj6;
                Context context = (Context) obj4;
                ave aveVar = (ave) obj3;
                dv0 dv0Var = (dv0) obj2;
                p pVar = (p) obj;
                if (tLObject instanceof fod) {
                    fod fodVar = (fod) tLObject;
                    sgb sgbVar = fodVar.result.send_message;
                    boolean z2 = sgbVar instanceof chb;
                    int i5 = this.d;
                    long j = this.c;
                    if (z2) {
                        chb chbVar = (chb) sgbVar;
                        if (!TextUtils.isEmpty(chbVar.url)) {
                            String str2 = chbVar.url;
                            gt0 gt0Var = new gt0(bfVar, context, i5, j, fodVar, aveVar, dv0Var, pVar);
                            int[] iArr = new int[1];
                            fq7[] fq7VarArr = new fq7[1];
                            vce vceVar = new vce();
                            vceVar.message = str2;
                            iArr[0] = ConnectionsManager.getInstance(i5).sendRequestTyped(vceVar, new mc((byte) 0), new e(iArr, gt0Var, fq7VarArr, i5, (byte) 3));
                            bfVar.setOnCancelListener(new ht0(new ce7(iArr, i5, fq7VarArr, (byte) 7), (byte) 0));
                            break;
                        }
                    }
                    File[] fileArr = new File[1];
                    it0 it0Var = new it0(bfVar, context, i5, j, fodVar, fileArr, aveVar, dv0Var, pVar);
                    scd scdVar = fodVar.result.content;
                    if (scdVar != null && !TextUtils.isEmpty(scdVar.url)) {
                        ghb ghbVar = fodVar.result;
                        sgb sgbVar2 = ghbVar.send_message;
                        if ((sgbVar2 instanceof tgb) || (sgbVar2 instanceof chb)) {
                            String str3 = ghbVar.content.url;
                            String x = uo5.x(str3, null);
                            String E = TextUtils.isEmpty(x) ? sc4.E(fodVar.result.content.mime_type) : b50.i(".", x);
                            File file = new File(sc4.B(4), Utilities.a(str3) + E);
                            if (file.exists()) {
                                it0Var.run();
                                break;
                            } else {
                                HttpGetFileTask httpGetFileTask = new HttpGetFileTask(new x0(fileArr, it0Var, (byte) 8), null);
                                httpGetFileTask.setDestFile(file);
                                httpGetFileTask.setMaxSize(8388608L);
                                httpGetFileTask.execute(str3);
                                bfVar.setOnCancelListener(new ht0(httpGetFileTask, (byte) 1));
                                break;
                            }
                        }
                    }
                    it0Var.run();
                    break;
                } else {
                    pVar.a("MESSAGE_EXPIRED", null);
                    break;
                }
                break;
            case 1:
                bvb bvbVar = (bvb) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj4;
                e eVar = (e) obj3;
                ut0 ut0Var = (ut0) obj2;
                s00 s00Var = (s00) obj;
                if (bvbVar == null) {
                    oed oedVar = (oed) tLObject2;
                    twoStepVerificationActivity.H = oedVar;
                    TwoStepVerificationActivity.l0(oedVar);
                    u45.b(eVar, this.c, twoStepVerificationActivity.k0(), twoStepVerificationActivity, ut0Var, s00Var);
                    break;
                } else {
                    zArr[i4] = false;
                    twoStepVerificationActivity.B0();
                    d41.c0(bvbVar);
                    break;
                }
            case 2:
                bvb bvbVar2 = (bvb) obj5;
                ut0 ut0Var2 = (ut0) obj6;
                yyb yybVar = (yyb) obj4;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) obj3;
                s00 s00Var2 = (s00) obj2;
                e eVar2 = (e) obj;
                zArr[i4] = false;
                if (bvbVar2 == null || ((!"API_WITHDRAWAL_FEATURE_DISABLED".equals(bvbVar2.text) && !"FEATURE_DISABLED".equals(bvbVar2.text)) || ut0Var2 == null)) {
                    twoStepVerificationActivity2.B0();
                    if (!u45.h(bvbVar2, twoStepVerificationActivity2)) {
                        twoStepVerificationActivity2.finishFragment();
                        if (bvbVar2 != null) {
                            String str4 = bvbVar2.text;
                            if (str4 == null || !str4.startsWith("FLOOD_WAIT")) {
                                str = null;
                                String str5 = bvbVar2.text;
                                if (str5 == null || !str5.startsWith("TMP_PASSWORD")) {
                                    String str6 = bvbVar2.text;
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
                                        sr2.u(null, i, s00Var2 != null ? d41.Y() : d41.b0(eVar2), R.raw.error, 36);
                                        break;
                                    } else {
                                        d41.c0(bvbVar2);
                                        break;
                                    }
                                } else {
                                    Y = d41.Y();
                                    i2 = 2131749155;
                                }
                            } else {
                                Y = d41.Y();
                                i2 = 2131750605;
                                str = null;
                            }
                            sr2.u(str, i2, Y, R.raw.error, 36);
                            break;
                        } else {
                            if (s00Var2 != null) {
                                s00Var2.run();
                                z = true;
                            } else {
                                int currentAccount = eVar2.getCurrentAccount();
                                t45 t45Var = new t45(currentAccount, this.c, eVar2);
                                u45.b[currentAccount] = t45Var;
                                jq7.f(currentAccount).k(jq7.F3, new Object[0]);
                                pm.i3(new r45(t45Var, (byte) 0), 1000L);
                                z = true;
                                if (ut0Var2 != null) {
                                    nva.v(i4, true).Q(true);
                                }
                            }
                            nva.v(i4, z).L();
                            nu0.g(i4).l(yhf.h(i4).e());
                            nu0.g(i4).j(yhf.h(i4).e(), z);
                            c.F(i4).O();
                            break;
                        }
                    }
                } else {
                    ut0Var2.a(yybVar, twoStepVerificationActivity2);
                    break;
                }
                break;
            case 3:
                pe peVar = (pe) obj5;
                String str7 = (String) obj6;
                peVar.getClass();
                pm.h3(new mg(this.d, str7, (qzb) obj4, (kzb) obj3, (byte[]) obj2, (byte[]) obj, this.c));
                ((uo5) peVar.c).u.remove(str7);
                break;
            default:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                TLObject tLObject3 = (TLObject) obj5;
                String str8 = (String) obj4;
                String str9 = (String) obj3;
                w8d w8dVar = (w8d) obj2;
                String str10 = (String) obj;
                String str11 = LaunchActivity.I1;
                ArrayList arrayList = launchActivity.j0;
                ArrayList arrayList2 = launchActivity.h0;
                ArrayList arrayList3 = launchActivity.G0;
                if (tLObject3 instanceof lfb) {
                    lfb lfbVar = (lfb) tLObject3;
                    int i6 = this.d;
                    rd7.w1(i6).o4(lfbVar.users, false);
                    efb efbVar = lfbVar.bot;
                    if (str8 != null) {
                        LaunchActivity.H0(launchActivity, launchActivity.S, efbVar, str8, false);
                        break;
                    } else {
                        e eVar3 = (e) b50.g(1, arrayList2);
                        if (pm.S1() && !(eVar3 instanceof ku1) && !arrayList.isEmpty()) {
                            eVar3 = (e) b50.g(1, arrayList);
                        }
                        ArrayList arrayList4 = new ArrayList();
                        if (!TextUtils.isEmpty(str9)) {
                            String[] split = str9.split(" ");
                            int length = split.length;
                            int i7 = 0;
                            while (i7 < length) {
                                int i8 = i7;
                                String str12 = split[i8];
                                Pattern pattern = ut6.X1;
                                String[] strArr = split;
                                ArrayList<ofb> arrayList5 = efbVar.peer_types;
                                int i9 = length;
                                int size = arrayList5.size();
                                int i10 = 0;
                                while (i10 < size) {
                                    ofb ofbVar = arrayList5.get(i10);
                                    int i11 = i10 + 1;
                                    ofb ofbVar2 = ofbVar;
                                    ArrayList<ofb> arrayList6 = arrayList5;
                                    if (((ofbVar2 == ofb.e || ofbVar2 == ofb.a) && str12.equals("bots")) || ((ofbVar2 == ofb.b && str12.equals("channels")) || ((ofbVar2 == ofb.c && str12.equals("groups")) || (ofbVar2 == ofb.d && str12.equals("users"))))) {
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
                            dk3Var = null;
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
                            dk3Var = new dk3(bundle);
                            dk3Var.H2 = new j16(launchActivity, w8dVar, str10, i6);
                        }
                        if (efbVar.inactive) {
                            fz fzVar = new fz(launchActivity);
                            fzVar.setColor(eve.v0(null, eve.ca, false));
                            fwe.h(eve.F5, null, fzVar);
                            fzVar.setAttachBot(efbVar);
                            mlf.f(launchActivity, new wf(launchActivity, i6, this.c, dk3Var, eVar3, w8dVar, str10), null);
                            break;
                        } else if (dk3Var != null) {
                            if (eVar3 != null) {
                                eVar3.dismissCurrentDialog();
                            }
                            for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                                if (((Dialog) arrayList3.get(i12)).isShowing()) {
                                    ((Dialog) arrayList3.get(i12)).dismiss();
                                }
                            }
                            arrayList3.clear();
                            launchActivity.u0(dk3Var);
                            break;
                        } else {
                            i3 = 2131753095;
                            if (eVar3 instanceof ku1) {
                                ku1 ku1Var = (ku1) eVar3;
                                if (ut6.w(efbVar, ku1Var.l() != null ? ku1Var.l() : ku1Var.e)) {
                                    ku1Var.wa(w8dVar.id, str10, false);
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
                    b0 = d41.b0((e) b50.g(1, arrayList2));
                    i3 = 2131753064;
                }
                dja.u(r3, i3, b0, r3);
                break;
        }
    }

    public /* synthetic */ ft0(pe peVar, int i, String str, qzb qzbVar, kzb kzbVar, byte[] bArr, byte[] bArr2, long j) {
        this.b = peVar;
        this.d = i;
        this.e = str;
        this.f = qzbVar;
        this.h = kzbVar;
        this.n = bArr;
        this.r = bArr2;
        this.c = j;
    }

    public /* synthetic */ ft0(bvb bvbVar, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, ut0 ut0Var, s00 s00Var, int i) {
        this.e = bvbVar;
        this.b = tLObject;
        this.f = twoStepVerificationActivity;
        this.h = eVar;
        this.c = j;
        this.n = ut0Var;
        this.r = s00Var;
        this.d = i;
    }

    public /* synthetic */ ft0(TLObject tLObject, int i, bf bfVar, Context context, long j, ave aveVar, dv0 dv0Var, p pVar) {
        this.b = tLObject;
        this.d = i;
        this.e = bfVar;
        this.f = context;
        this.c = j;
        this.h = aveVar;
        this.n = dv0Var;
        this.r = pVar;
    }

    public /* synthetic */ ft0(LaunchActivity launchActivity, TLObject tLObject, int i, String str, String str2, w8d w8dVar, String str3, long j) {
        this.e = launchActivity;
        this.b = tLObject;
        this.d = i;
        this.f = str;
        this.h = str2;
        this.n = w8dVar;
        this.r = str3;
        this.c = j;
    }
}
