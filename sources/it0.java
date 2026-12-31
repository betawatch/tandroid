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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class it0 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ it0(int i, jxb jxbVar, xt0 xt0Var, t0c t0cVar, TwoStepVerificationActivity twoStepVerificationActivity, t00 t00Var, e eVar, long j) {
        this.d = i;
        this.b = jxbVar;
        this.e = xt0Var;
        this.f = t0cVar;
        this.h = twoStepVerificationActivity;
        this.n = t00Var;
        this.r = eVar;
        this.c = j;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02aa, code lost:
    
        if (r0.equals("STARS_REVENUE_ONLY_TON") == false) goto L123;
     */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.String, wue] */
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
        j41 Y;
        int i2;
        ?? r3;
        j41 b0;
        int i3;
        jl3 jl3Var;
        byte b = this.a;
        char c = 4;
        boolean[] zArr = q65.a;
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
                wue wueVar = (wue) obj3;
                hv0 hv0Var = (hv0) obj2;
                p pVar = (p) obj;
                if (tLObject instanceof aod) {
                    aod aodVar = (aod) tLObject;
                    amb ambVar = aodVar.result.send_message;
                    boolean z2 = ambVar instanceof lmb;
                    int i5 = this.d;
                    long j = this.c;
                    if (z2) {
                        lmb lmbVar = (lmb) ambVar;
                        if (!TextUtils.isEmpty(lmbVar.url)) {
                            String str2 = lmbVar.url;
                            jt0 jt0Var = new jt0(bfVar, context, i5, j, aodVar, wueVar, hv0Var, pVar);
                            int[] iArr = new int[1];
                            ss7[] ss7VarArr = new ss7[1];
                            pce pceVar = new pce();
                            pceVar.message = str2;
                            iArr[0] = ConnectionsManager.getInstance(i5).sendRequestTyped(pceVar, new mc((byte) 0), new e(iArr, jt0Var, ss7VarArr, i5, (byte) 3));
                            bfVar.setOnCancelListener(new kt0(new rg7(iArr, i5, ss7VarArr, (byte) 7), (byte) 0));
                            break;
                        }
                    }
                    File[] fileArr = new File[1];
                    lt0 lt0Var = new lt0(bfVar, context, i5, j, aodVar, fileArr, wueVar, hv0Var, pVar);
                    ocd ocdVar = aodVar.result.content;
                    if (ocdVar != null && !TextUtils.isEmpty(ocdVar.url)) {
                        pmb pmbVar = aodVar.result;
                        amb ambVar2 = pmbVar.send_message;
                        if ((ambVar2 instanceof bmb) || (ambVar2 instanceof lmb)) {
                            String str3 = pmbVar.content.url;
                            String x = sq5.x(str3, null);
                            String E = TextUtils.isEmpty(x) ? le4.E(aodVar.result.content.mime_type) : c50.i(".", x);
                            File file = new File(le4.B(4), Utilities.a(str3) + E);
                            if (file.exists()) {
                                lt0Var.run();
                                break;
                            } else {
                                HttpGetFileTask httpGetFileTask = new HttpGetFileTask(new x0(fileArr, lt0Var, (byte) 8), null);
                                httpGetFileTask.setDestFile(file);
                                httpGetFileTask.setMaxSize(8388608L);
                                httpGetFileTask.execute(str3);
                                bfVar.setOnCancelListener(new kt0(httpGetFileTask, (byte) 1));
                                break;
                            }
                        }
                    }
                    lt0Var.run();
                    break;
                } else {
                    pVar.a("MESSAGE_EXPIRED", null);
                    break;
                }
                break;
            case 1:
                jxb jxbVar = (jxb) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj4;
                e eVar = (e) obj3;
                xt0 xt0Var = (xt0) obj2;
                t00 t00Var = (t00) obj;
                if (jxbVar == null) {
                    led ledVar = (led) tLObject2;
                    twoStepVerificationActivity.H = ledVar;
                    TwoStepVerificationActivity.m0(ledVar);
                    q65.b(eVar, this.c, twoStepVerificationActivity.l0(), twoStepVerificationActivity, xt0Var, t00Var);
                    break;
                } else {
                    zArr[i4] = false;
                    twoStepVerificationActivity.A0();
                    j41.c0(jxbVar);
                    break;
                }
            case 2:
                jxb jxbVar2 = (jxb) obj5;
                xt0 xt0Var2 = (xt0) obj6;
                t0c t0cVar = (t0c) obj4;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) obj3;
                t00 t00Var2 = (t00) obj2;
                e eVar2 = (e) obj;
                zArr[i4] = false;
                if (jxbVar2 == null || ((!"API_WITHDRAWAL_FEATURE_DISABLED".equals(jxbVar2.text) && !"FEATURE_DISABLED".equals(jxbVar2.text)) || xt0Var2 == null)) {
                    twoStepVerificationActivity2.A0();
                    if (!q65.h(jxbVar2, twoStepVerificationActivity2)) {
                        twoStepVerificationActivity2.finishFragment();
                        if (jxbVar2 != null) {
                            String str4 = jxbVar2.text;
                            if (str4 == null || !str4.startsWith("FLOOD_WAIT")) {
                                str = null;
                                String str5 = jxbVar2.text;
                                if (str5 == null || !str5.startsWith("TMP_PASSWORD")) {
                                    String str6 = jxbVar2.text;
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
                                        os2.v(null, i, t00Var2 != null ? j41.Y() : j41.b0(eVar2), R.raw.error, 36);
                                        break;
                                    } else {
                                        j41.c0(jxbVar2);
                                        break;
                                    }
                                } else {
                                    Y = j41.Y();
                                    i2 = 2131749155;
                                }
                            } else {
                                Y = j41.Y();
                                i2 = 2131750605;
                                str = null;
                            }
                            os2.v(str, i2, Y, R.raw.error, 36);
                            break;
                        } else {
                            if (t00Var2 != null) {
                                t00Var2.run();
                                z = true;
                            } else {
                                int currentAccount = eVar2.getCurrentAccount();
                                p65 p65Var = new p65(currentAccount, this.c, eVar2);
                                q65.b[currentAccount] = p65Var;
                                ws7.f(currentAccount).k(ws7.F3, new Object[0]);
                                pm.i3(new n65(p65Var, (byte) 0), 1000L);
                                z = true;
                                if (xt0Var2 != null) {
                                    l0b.v(i4, true).Q(true);
                                }
                            }
                            l0b.v(i4, z).L();
                            qu0.g(i4).l(zhf.h(i4).e());
                            qu0.g(i4).j(zhf.h(i4).e(), z);
                            c.F(i4).O();
                            break;
                        }
                    }
                } else {
                    xt0Var2.a(t0cVar, twoStepVerificationActivity2);
                    break;
                }
                break;
            case 3:
                pe peVar = (pe) obj5;
                String str7 = (String) obj6;
                peVar.getClass();
                pm.h3(new jg(this.d, str7, (k1c) obj4, (f1c) obj3, (byte[]) obj2, (byte[]) obj, this.c));
                ((sq5) peVar.c).u.remove(str7);
                break;
            default:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                TLObject tLObject3 = (TLObject) obj5;
                String str8 = (String) obj4;
                String str9 = (String) obj3;
                s8d s8dVar = (s8d) obj2;
                String str10 = (String) obj;
                String str11 = LaunchActivity.I1;
                ArrayList arrayList = launchActivity.j0;
                ArrayList arrayList2 = launchActivity.h0;
                ArrayList arrayList3 = launchActivity.G0;
                if (tLObject3 instanceof tkb) {
                    tkb tkbVar = (tkb) tLObject3;
                    int i6 = this.d;
                    gg7.w1(i6).o4(tkbVar.users, false);
                    mkb mkbVar = tkbVar.bot;
                    if (str8 != null) {
                        LaunchActivity.H0(launchActivity, launchActivity.S, mkbVar, str8, false);
                        break;
                    } else {
                        e eVar3 = (e) c50.g(1, arrayList2);
                        if (pm.S1() && !(eVar3 instanceof wu1) && !arrayList.isEmpty()) {
                            eVar3 = (e) c50.g(1, arrayList);
                        }
                        ArrayList arrayList4 = new ArrayList();
                        if (!TextUtils.isEmpty(str9)) {
                            String[] split = str9.split(" ");
                            int length = split.length;
                            int i7 = 0;
                            while (i7 < length) {
                                int i8 = i7;
                                String str12 = split[i8];
                                Pattern pattern = cw6.X1;
                                String[] strArr = split;
                                ArrayList<wkb> arrayList5 = mkbVar.peer_types;
                                int i9 = length;
                                int size = arrayList5.size();
                                int i10 = 0;
                                while (i10 < size) {
                                    wkb wkbVar = arrayList5.get(i10);
                                    int i11 = i10 + 1;
                                    wkb wkbVar2 = wkbVar;
                                    ArrayList<wkb> arrayList6 = arrayList5;
                                    if (((wkbVar2 == wkb.e || wkbVar2 == wkb.a) && str12.equals("bots")) || ((wkbVar2 == wkb.b && str12.equals("channels")) || ((wkbVar2 == wkb.c && str12.equals("groups")) || (wkbVar2 == wkb.d && str12.equals("users"))))) {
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
                            jl3Var = null;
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
                            jl3Var = new jl3(bundle);
                            jl3Var.H2 = new n36(launchActivity, s8dVar, str10, i6);
                        }
                        if (mkbVar.inactive) {
                            gz gzVar = new gz(launchActivity);
                            gzVar.setColor(ave.v0(null, ave.ca, false));
                            bwe.h(ave.F5, null, gzVar);
                            gzVar.setAttachBot(mkbVar);
                            qqf.c(launchActivity, new wf(launchActivity, i6, this.c, jl3Var, eVar3, s8dVar, str10), null);
                            break;
                        } else if (jl3Var != null) {
                            if (eVar3 != null) {
                                eVar3.dismissCurrentDialog();
                            }
                            for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                                if (((Dialog) arrayList3.get(i12)).isShowing()) {
                                    ((Dialog) arrayList3.get(i12)).dismiss();
                                }
                            }
                            arrayList3.clear();
                            launchActivity.u0(jl3Var);
                            break;
                        } else {
                            i3 = 2131753095;
                            if (eVar3 instanceof wu1) {
                                wu1 wu1Var = (wu1) eVar3;
                                if (cw6.w(mkbVar, wu1Var.h() != null ? wu1Var.h() : wu1Var.e)) {
                                    wu1Var.wa(s8dVar.id, str10, false);
                                    break;
                                } else {
                                    b0 = j41.b0(eVar3);
                                    r3 = 0;
                                }
                            } else {
                                r3 = 0;
                                b0 = j41.b0(eVar3);
                            }
                        }
                    }
                } else {
                    r3 = 0;
                    b0 = j41.b0((e) c50.g(1, arrayList2));
                    i3 = 2131753064;
                }
                loa.v(r3, i3, b0, r3);
                break;
        }
    }

    public /* synthetic */ it0(pe peVar, int i, String str, k1c k1cVar, f1c f1cVar, byte[] bArr, byte[] bArr2, long j) {
        this.b = peVar;
        this.d = i;
        this.e = str;
        this.f = k1cVar;
        this.h = f1cVar;
        this.n = bArr;
        this.r = bArr2;
        this.c = j;
    }

    public /* synthetic */ it0(jxb jxbVar, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, xt0 xt0Var, t00 t00Var, int i) {
        this.e = jxbVar;
        this.b = tLObject;
        this.f = twoStepVerificationActivity;
        this.h = eVar;
        this.c = j;
        this.n = xt0Var;
        this.r = t00Var;
        this.d = i;
    }

    public /* synthetic */ it0(TLObject tLObject, int i, bf bfVar, Context context, long j, wue wueVar, hv0 hv0Var, p pVar) {
        this.b = tLObject;
        this.d = i;
        this.e = bfVar;
        this.f = context;
        this.c = j;
        this.h = wueVar;
        this.n = hv0Var;
        this.r = pVar;
    }

    public /* synthetic */ it0(LaunchActivity launchActivity, TLObject tLObject, int i, String str, String str2, s8d s8dVar, String str3, long j) {
        this.e = launchActivity;
        this.b = tLObject;
        this.d = i;
        this.f = str;
        this.h = str2;
        this.n = s8dVar;
        this.r = str3;
        this.c = j;
    }
}
