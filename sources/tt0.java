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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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

    public /* synthetic */ tt0(int i, TLRPC.TL_error tL_error, iu0 iu0Var, y2c y2cVar, TwoStepVerificationActivity twoStepVerificationActivity, v00 v00Var, e eVar, long j) {
        this.b = i;
        this.d = tL_error;
        this.e = iu0Var;
        this.f = y2cVar;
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
    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.String, wie] */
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
        u41 Y;
        int i2;
        ?? r3;
        u41 b0;
        int i3;
        zm3 zm3Var;
        byte b = this.a;
        char c = 4;
        boolean[] zArr = k95.a;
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
                wie wieVar = (wie) obj3;
                sv0 sv0Var = (sv0) obj2;
                p pVar = (p) obj;
                if (tLObject instanceof xcd) {
                    xcd xcdVar = (xcd) tLObject;
                    tqb tqbVar = xcdVar.result.send_message;
                    boolean z2 = tqbVar instanceof brb;
                    int i5 = this.b;
                    long j = this.c;
                    if (z2) {
                        brb brbVar = (brb) tqbVar;
                        if (!TextUtils.isEmpty(brbVar.url)) {
                            String str2 = brbVar.url;
                            ut0 ut0Var = new ut0(zeVar, context, i5, j, xcdVar, wieVar, sv0Var, pVar);
                            int[] iArr = new int[1];
                            uv7[] uv7VarArr = new uv7[1];
                            r0e r0eVar = new r0e();
                            r0eVar.message = str2;
                            iArr[0] = ConnectionsManager.getInstance(i5).sendRequestTyped(r0eVar, new lc((byte) 0), new e(iArr, ut0Var, uv7VarArr, i5, (byte) 3));
                            zeVar.setOnCancelListener(new vt0(new ll7(iArr, i5, uv7VarArr, (byte) 7), (byte) 0));
                            break;
                        }
                    }
                    File[] fileArr = new File[1];
                    wt0 wt0Var = new wt0(zeVar, context, i5, j, xcdVar, fileArr, wieVar, sv0Var, pVar);
                    f2d f2dVar = xcdVar.result.content;
                    if (f2dVar != null && !TextUtils.isEmpty(f2dVar.url)) {
                        frb frbVar = xcdVar.result;
                        tqb tqbVar2 = frbVar.send_message;
                        if ((tqbVar2 instanceof uqb) || (tqbVar2 instanceof brb)) {
                            String str3 = frbVar.content.url;
                            String x = xt5.x(str3, null);
                            String E = TextUtils.isEmpty(x) ? og4.E(xcdVar.result.content.mime_type) : h50.i(".", x);
                            File file = new File(og4.B(4), Utilities.a(str3) + E);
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
                y2c y2cVar = (y2c) obj4;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj3;
                v00 v00Var = (v00) obj2;
                e eVar = (e) obj;
                zArr[i4] = false;
                if (tL_error == null || ((!"API_WITHDRAWAL_FEATURE_DISABLED".equals(tL_error.text) && !"FEATURE_DISABLED".equals(tL_error.text)) || iu0Var == null)) {
                    twoStepVerificationActivity.B0();
                    if (!k95.h(tL_error, twoStepVerificationActivity)) {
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
                                        du2.v(null, i, v00Var != null ? u41.Y() : u41.b0(eVar), R.raw.error, 36);
                                        break;
                                    } else {
                                        u41.e0(tL_error);
                                        break;
                                    }
                                } else {
                                    Y = u41.Y();
                                    i2 = 2131749155;
                                }
                            } else {
                                Y = u41.Y();
                                i2 = 2131750605;
                                str = null;
                            }
                            du2.v(str, i2, Y, R.raw.error, 36);
                            break;
                        } else {
                            if (v00Var != null) {
                                v00Var.run();
                                z = true;
                            } else {
                                int currentAccount = eVar.getCurrentAccount();
                                j95 j95Var = new j95(currentAccount, this.c, eVar);
                                k95.b[currentAccount] = j95Var;
                                yv7.f(currentAccount).k(yv7.F3, new Object[0]);
                                nm.i3(new h95(j95Var, (byte) 0), 1000L);
                                z = true;
                                if (iu0Var != null) {
                                    o5b.v(i4, true).Q(true);
                                }
                            }
                            o5b.v(i4, z).L();
                            bv0.g(i4).l(b6f.h(i4).e());
                            bv0.g(i4).j(b6f.h(i4).e(), z);
                            c.F(i4).O();
                            break;
                        }
                    }
                } else {
                    iu0Var.a(y2cVar, twoStepVerificationActivity);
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
                    p3d p3dVar = (p3d) tLObject2;
                    twoStepVerificationActivity2.H = p3dVar;
                    TwoStepVerificationActivity.n0(p3dVar);
                    k95.b(eVar2, this.c, twoStepVerificationActivity2.m0(), twoStepVerificationActivity2, iu0Var2, v00Var2);
                    break;
                } else {
                    zArr[i4] = false;
                    twoStepVerificationActivity2.B0();
                    u41.e0(tL_error2);
                    break;
                }
            case 3:
                ne neVar = (ne) obj5;
                String str7 = (String) obj6;
                neVar.getClass();
                nm.h3(new ig(this.b, str7, (p3c) obj4, (k3c) obj3, (byte[]) obj2, (byte[]) obj, this.c));
                ((xt5) neVar.c).u.remove(str7);
                break;
            default:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                TLObject tLObject3 = (TLObject) obj5;
                String str8 = (String) obj4;
                String str9 = (String) obj3;
                qzc qzcVar = (qzc) obj2;
                String str10 = (String) obj;
                String str11 = LaunchActivity.I1;
                ArrayList arrayList = launchActivity.j0;
                ArrayList arrayList2 = launchActivity.h0;
                ArrayList arrayList3 = launchActivity.G0;
                if (tLObject3 instanceof vpb) {
                    vpb vpbVar = (vpb) tLObject3;
                    int i6 = this.b;
                    gj7.w1(i6).q4(vpbVar.users, false);
                    ppb ppbVar = vpbVar.bot;
                    if (str8 != null) {
                        LaunchActivity.H0(launchActivity, launchActivity.S, ppbVar, str8, false);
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
                                Pattern pattern = sy6.X1;
                                String[] strArr = split;
                                ArrayList<ypb> arrayList5 = ppbVar.peer_types;
                                int i9 = length;
                                int size = arrayList5.size();
                                int i10 = 0;
                                while (i10 < size) {
                                    ypb ypbVar = arrayList5.get(i10);
                                    int i11 = i10 + 1;
                                    ypb ypbVar2 = ypbVar;
                                    ArrayList<ypb> arrayList6 = arrayList5;
                                    if (((ypbVar2 == ypb.e || ypbVar2 == ypb.a) && str12.equals("bots")) || ((ypbVar2 == ypb.b && str12.equals("channels")) || ((ypbVar2 == ypb.c && str12.equals("groups")) || (ypbVar2 == ypb.d && str12.equals("users"))))) {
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
                            zm3Var = null;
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
                            zm3Var = new zm3(bundle);
                            zm3Var.H2 = new t66(launchActivity, qzcVar, str10, i6);
                        }
                        if (ppbVar.inactive) {
                            kz kzVar = new kz(launchActivity);
                            kzVar.setColor(aje.v0(null, aje.ca, false));
                            cke.h(aje.F5, null, kzVar);
                            kzVar.setAttachBot(ppbVar);
                            wa7.U(launchActivity, new uf(launchActivity, i6, this.c, zm3Var, eVar3, qzcVar, str10), null);
                            break;
                        } else if (zm3Var != null) {
                            if (eVar3 != null) {
                                eVar3.dismissCurrentDialog();
                            }
                            for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                                if (((Dialog) arrayList3.get(i12)).isShowing()) {
                                    ((Dialog) arrayList3.get(i12)).dismiss();
                                }
                            }
                            arrayList3.clear();
                            launchActivity.u0(zm3Var);
                            break;
                        } else {
                            i3 = 2131753095;
                            if (eVar3 instanceof yv1) {
                                yv1 yv1Var = (yv1) eVar3;
                                if (sy6.w(ppbVar, yv1Var.i() != null ? yv1Var.i() : yv1Var.e)) {
                                    yv1Var.wa(qzcVar.id, str10, false);
                                    break;
                                } else {
                                    b0 = u41.b0(eVar3);
                                    r3 = 0;
                                }
                            } else {
                                r3 = 0;
                                b0 = u41.b0(eVar3);
                            }
                        }
                    }
                } else {
                    r3 = 0;
                    b0 = u41.b0((e) h50.g(1, arrayList2));
                    i3 = 2131753064;
                }
                emb.w(r3, i3, b0, r3);
                break;
        }
    }

    public /* synthetic */ tt0(ne neVar, int i, String str, p3c p3cVar, k3c k3cVar, byte[] bArr, byte[] bArr2, long j) {
        this.d = neVar;
        this.b = i;
        this.e = str;
        this.f = p3cVar;
        this.h = k3cVar;
        this.n = bArr;
        this.r = bArr2;
        this.c = j;
    }

    public /* synthetic */ tt0(TLObject tLObject, int i, ze zeVar, Context context, long j, wie wieVar, sv0 sv0Var, p pVar) {
        this.d = tLObject;
        this.b = i;
        this.e = zeVar;
        this.f = context;
        this.c = j;
        this.h = wieVar;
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

    public /* synthetic */ tt0(LaunchActivity launchActivity, TLObject tLObject, int i, String str, String str2, qzc qzcVar, String str3, long j) {
        this.e = launchActivity;
        this.d = tLObject;
        this.b = i;
        this.f = str;
        this.h = str2;
        this.n = qzcVar;
        this.r = str3;
        this.c = j;
    }
}
