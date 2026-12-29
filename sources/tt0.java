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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class tt0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ tt0(int i, TLRPC.TL_error tL_error, iu0 iu0Var, p5c p5cVar, TwoStepVerificationActivity twoStepVerificationActivity, v00 v00Var, e eVar, long j) {
        this.b = i;
        this.d = tL_error;
        this.e = iu0Var;
        this.f = p5cVar;
        this.h = twoStepVerificationActivity;
        this.n = v00Var;
        this.r = eVar;
        this.c = j;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02e0, code lost:
    
        if (r0.equals("STARS_REVENUE_ONLY_TON") == false) goto L128;
     */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.String, ule] */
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
        v41 Y;
        int i2;
        ?? r3;
        v41 b0;
        int i3;
        an3 an3Var;
        byte b = this.a;
        char c = 4;
        boolean[] zArr = l95.a;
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
                ze zeVar = (ze) obj6;
                Context context = (Context) obj4;
                ule uleVar = (ule) obj3;
                sv0 sv0Var = (sv0) obj2;
                p pVar = (p) obj;
                if (tLObject instanceof qfd) {
                    qfd qfdVar = (qfd) tLObject;
                    btb btbVar = qfdVar.result.send_message;
                    boolean z2 = btbVar instanceof jtb;
                    int i5 = this.b;
                    long j = this.c;
                    if (z2) {
                        jtb jtbVar = (jtb) btbVar;
                        if (!TextUtils.isEmpty(jtbVar.url)) {
                            String str2 = jtbVar.url;
                            ut0 ut0Var = new ut0(zeVar, context, i5, j, qfdVar, uleVar, sv0Var, pVar);
                            int[] iArr = new int[1];
                            ax7[] ax7VarArr = new ax7[1];
                            o3e o3eVar = new o3e();
                            o3eVar.message = str2;
                            iArr[0] = ConnectionsManager.getInstance(i5).sendRequestTyped(o3eVar, new lc((byte) 0), new e(iArr, ut0Var, ax7VarArr, i5, (byte) 3));
                            zeVar.setOnCancelListener(new vt0(new qm7(iArr, i5, ax7VarArr, (byte) 7), (byte) 0));
                            break;
                        }
                    }
                    File[] fileArr = new File[1];
                    wt0 wt0Var = new wt0(zeVar, context, i5, j, qfdVar, fileArr, uleVar, sv0Var, pVar);
                    z4d z4dVar = qfdVar.result.content;
                    if (z4dVar != null && !TextUtils.isEmpty(z4dVar.url)) {
                        ntb ntbVar = qfdVar.result;
                        btb btbVar2 = ntbVar.send_message;
                        if ((btbVar2 instanceof ctb) || (btbVar2 instanceof jtb)) {
                            String str3 = ntbVar.content.url;
                            String x = zt5.x(str3, null);
                            String E = TextUtils.isEmpty(x) ? pg4.E(qfdVar.result.content.mime_type) : h50.i(".", x);
                            File file = new File(pg4.B(4), Utilities.a(str3) + E);
                            if (file.exists()) {
                                wt0Var.run();
                                break;
                            } else {
                                HttpGetFileTask httpGetFileTask = new HttpGetFileTask(new x0(fileArr, wt0Var, (byte) 8), null);
                                httpGetFileTask.setDestFile(file);
                                httpGetFileTask.setMaxSize(8388608L);
                                httpGetFileTask.execute(str3);
                                zeVar.setOnCancelListener(new vt0(httpGetFileTask, (byte) 1));
                                break;
                            }
                        }
                    }
                    wt0Var.run();
                    break;
                } else {
                    pVar.a("MESSAGE_EXPIRED", null);
                    break;
                }
                break;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                iu0 iu0Var = (iu0) obj6;
                p5c p5cVar = (p5c) obj4;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj3;
                v00 v00Var = (v00) obj2;
                e eVar = (e) obj;
                zArr[i4] = false;
                if (tL_error == null || ((!"API_WITHDRAWAL_FEATURE_DISABLED".equals(tL_error.text) && !"FEATURE_DISABLED".equals(tL_error.text)) || iu0Var == null)) {
                    twoStepVerificationActivity.B0();
                    if (!l95.h(tL_error, twoStepVerificationActivity)) {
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
                                        eu2.v(null, i, v00Var != null ? v41.Y() : v41.b0(eVar), R.raw.error, 36);
                                        break;
                                    } else {
                                        v41.e0(tL_error);
                                        break;
                                    }
                                } else {
                                    Y = v41.Y();
                                    i2 = 2131749155;
                                }
                            } else {
                                Y = v41.Y();
                                i2 = 2131750605;
                                str = null;
                            }
                            eu2.v(str, i2, Y, R.raw.error, 36);
                            break;
                        } else {
                            if (v00Var != null) {
                                v00Var.run();
                                z = true;
                            } else {
                                int currentAccount = eVar.getCurrentAccount();
                                k95 k95Var = new k95(currentAccount, this.c, eVar);
                                l95.b[currentAccount] = k95Var;
                                ex7.f(currentAccount).k(ex7.F3, new Object[0]);
                                nm.i3(new i95(k95Var, (byte) 0), 1000L);
                                z = true;
                                if (iu0Var != null) {
                                    h7b.v(i4, true).Q(true);
                                }
                            }
                            h7b.v(i4, z).L();
                            bv0.g(i4).l(t9f.h(i4).e());
                            bv0.g(i4).j(t9f.h(i4).e(), z);
                            c.F(i4).O();
                            break;
                        }
                    }
                } else {
                    iu0Var.a(p5cVar, twoStepVerificationActivity);
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                TwoStepVerificationActivity twoStepVerificationActivity2 = (TwoStepVerificationActivity) obj4;
                e eVar2 = (e) obj3;
                iu0 iu0Var2 = (iu0) obj2;
                v00 v00Var2 = (v00) obj;
                if (tL_error2 == null) {
                    j6d j6dVar = (j6d) tLObject2;
                    twoStepVerificationActivity2.H = j6dVar;
                    TwoStepVerificationActivity.n0(j6dVar);
                    l95.b(eVar2, this.c, twoStepVerificationActivity2.m0(), twoStepVerificationActivity2, iu0Var2, v00Var2);
                    break;
                } else {
                    zArr[i4] = false;
                    twoStepVerificationActivity2.B0();
                    v41.e0(tL_error2);
                    break;
                }
            case 3:
                ne neVar = (ne) obj5;
                String str7 = (String) obj6;
                neVar.getClass();
                nm.h3(new ig(this.b, str7, (g6c) obj4, (b6c) obj3, (byte[]) obj2, (byte[]) obj, this.c));
                ((zt5) neVar.c).u.remove(str7);
                break;
            default:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                TLObject tLObject3 = (TLObject) obj5;
                String str8 = (String) obj4;
                String str9 = (String) obj3;
                k2d k2dVar = (k2d) obj2;
                String str10 = (String) obj;
                String str11 = LaunchActivity.I1;
                ArrayList arrayList = launchActivity.j0;
                ArrayList arrayList2 = launchActivity.h0;
                ArrayList arrayList3 = launchActivity.G0;
                if (tLObject3 instanceof dsb) {
                    dsb dsbVar = (dsb) tLObject3;
                    int i6 = this.b;
                    mk7.w1(i6).o4(dsbVar.users, false);
                    wrb wrbVar = dsbVar.bot;
                    if (str8 != null) {
                        LaunchActivity.H0(launchActivity, launchActivity.S, wrbVar, str8, false);
                        break;
                    } else {
                        e eVar3 = (e) h50.g(1, arrayList2);
                        if (nm.S1() && !(eVar3 instanceof yv1) && !arrayList.isEmpty()) {
                            eVar3 = (e) h50.g(1, arrayList);
                        }
                        ArrayList arrayList4 = new ArrayList();
                        if (!TextUtils.isEmpty(str9)) {
                            String[] split = str9.split(" ");
                            int length = split.length;
                            int i7 = 0;
                            while (i7 < length) {
                                int i8 = i7;
                                String str12 = split[i8];
                                Pattern pattern = zz6.X1;
                                String[] strArr = split;
                                ArrayList<gsb> arrayList5 = wrbVar.peer_types;
                                int i9 = length;
                                int size = arrayList5.size();
                                int i10 = 0;
                                while (i10 < size) {
                                    gsb gsbVar = arrayList5.get(i10);
                                    int i11 = i10 + 1;
                                    gsb gsbVar2 = gsbVar;
                                    ArrayList<gsb> arrayList6 = arrayList5;
                                    if (((gsbVar2 == gsb.e || gsbVar2 == gsb.a) && str12.equals("bots")) || ((gsbVar2 == gsb.b && str12.equals("channels")) || ((gsbVar2 == gsb.c && str12.equals("groups")) || (gsbVar2 == gsb.d && str12.equals("users"))))) {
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
                            an3Var = null;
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
                            an3Var = new an3(bundle);
                            an3Var.H2 = new w66(launchActivity, k2dVar, str10, i6);
                        }
                        if (wrbVar.inactive) {
                            kz kzVar = new kz(launchActivity);
                            kzVar.setColor(yle.v0(null, yle.ca, false));
                            ane.h(yle.F5, null, kzVar);
                            kzVar.setAttachBot(wrbVar);
                            cc7.S(launchActivity, new uf(launchActivity, i6, this.c, an3Var, eVar3, k2dVar, str10), null);
                            break;
                        } else if (an3Var != null) {
                            if (eVar3 != null) {
                                eVar3.dismissCurrentDialog();
                            }
                            for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                                if (((Dialog) arrayList3.get(i12)).isShowing()) {
                                    ((Dialog) arrayList3.get(i12)).dismiss();
                                }
                            }
                            arrayList3.clear();
                            launchActivity.u0(an3Var);
                            break;
                        } else {
                            i3 = 2131753095;
                            if (eVar3 instanceof yv1) {
                                yv1 yv1Var = (yv1) eVar3;
                                if (zz6.w(wrbVar, yv1Var.i() != null ? yv1Var.i() : yv1Var.e)) {
                                    yv1Var.wa(k2dVar.id, str10, false);
                                    break;
                                } else {
                                    b0 = v41.b0(eVar3);
                                    r3 = 0;
                                }
                            } else {
                                r3 = 0;
                                b0 = v41.b0(eVar3);
                            }
                        }
                    }
                } else {
                    r3 = 0;
                    b0 = v41.b0((e) h50.g(1, arrayList2));
                    i3 = 2131753064;
                }
                mob.w(r3, i3, b0, r3);
                break;
        }
    }

    public /* synthetic */ tt0(ne neVar, int i, String str, g6c g6cVar, b6c b6cVar, byte[] bArr, byte[] bArr2, long j) {
        this.d = neVar;
        this.b = i;
        this.e = str;
        this.f = g6cVar;
        this.h = b6cVar;
        this.n = bArr;
        this.r = bArr2;
        this.c = j;
    }

    public /* synthetic */ tt0(TLObject tLObject, int i, ze zeVar, Context context, long j, ule uleVar, sv0 sv0Var, p pVar) {
        this.d = tLObject;
        this.b = i;
        this.e = zeVar;
        this.f = context;
        this.c = j;
        this.h = uleVar;
        this.n = sv0Var;
        this.r = pVar;
    }

    public /* synthetic */ tt0(TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, iu0 iu0Var, v00 v00Var, int i) {
        this.e = tL_error;
        this.d = tLObject;
        this.f = twoStepVerificationActivity;
        this.h = eVar;
        this.c = j;
        this.n = iu0Var;
        this.r = v00Var;
        this.b = i;
    }

    public /* synthetic */ tt0(LaunchActivity launchActivity, TLObject tLObject, int i, String str, String str2, k2d k2dVar, String str3, long j) {
        this.e = launchActivity;
        this.d = tLObject;
        this.b = i;
        this.f = str;
        this.h = str2;
        this.n = k2dVar;
        this.r = str3;
        this.c = j;
    }
}
