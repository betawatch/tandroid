// default package

import android.content.Context;
import android.os.SystemClock;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hh implements zkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ hh(int i, long j, g83 g83Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = g83Var;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.d;
        int i = this.c;
        byte b2 = 0;
        Object obj3 = this.f;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                TLRPC.Photo photo = (TLRPC.Photo) obj5;
                Context context = (Context) obj4;
                g83 g83Var = (g83) obj3;
                Integer num = (Integer) obj;
                TL_account.reportProfilePhoto reportprofilephoto = new TL_account.reportProfilePhoto();
                reportprofilephoto.peer = xi7.s1(i).j1(j);
                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                tL_inputPhoto.id = photo.id;
                tL_inputPhoto.file_reference = photo.file_reference;
                tL_inputPhoto.access_hash = photo.access_hash;
                reportprofilephoto.photo_id = tL_inputPhoto;
                reportprofilephoto.message = "";
                if (num.intValue() == 0) {
                    reportprofilephoto.reason = new TLRPC.TL_inputReportReasonSpam();
                } else if (num.intValue() == 1) {
                    reportprofilephoto.reason = new TLRPC.TL_inputReportReasonViolence();
                } else if (num.intValue() == 2) {
                    reportprofilephoto.reason = new TLRPC.TL_inputReportReasonChildAbuse();
                } else if (num.intValue() == 5) {
                    reportprofilephoto.reason = new TLRPC.TL_inputReportReasonPornography();
                } else if (num.intValue() == 3) {
                    reportprofilephoto.reason = new TLRPC.TL_inputReportReasonIllegalDrugs();
                } else if (num.intValue() == 4) {
                    reportprofilephoto.reason = new TLRPC.TL_inputReportReasonPersonalDetails();
                }
                ConnectionsManager.getInstance(i).sendRequest(reportprofilephoto, null);
                new m41(x21.a(context), g83Var).E(g83Var).j();
                break;
            case 1:
                Context context2 = (Context) obj4;
                iwb iwbVar = (iwb) obj5;
                g25 g25Var = (g25) obj3;
                mz4 mz4Var = (mz4) obj;
                if (mz4Var != null) {
                    int i2 = this.c;
                    njc.h(i2);
                    long n = gi3.n(mz4Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        g00 g00Var = new g00(context2, i2, mz4Var, j2, g25Var);
                        TLObject X1 = n >= 0 ? xi7.s1(i2).X1(Long.valueOf(n)) : xi7.s1(i2).M0(Long.valueOf(-n));
                        TLObject X12 = j2 >= 0 ? xi7.s1(i2).X1(Long.valueOf(j2)) : xi7.s1(i2).M0(Long.valueOf(-j2));
                        LinearLayout j3 = op9.j(context2, 1);
                        j3.addView(new g3b(context2, X1, X12), k1f.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        dv7.i(textView);
                        textView.setText(kh6.M0(2131750259, null));
                        int i3 = nwb.j5;
                        bh4.w(textView, i3, iwbVar, 1, 20.0f);
                        textView.setGravity(kh6.a0 ? 5 : 3);
                        j3.addView(textView, k1f.d(-2, -2.0f, (kh6.a0 ? 5 : 3) | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        lxb.X(textView2, i3, iwbVar);
                        textView2.setTextSize(1, 16.0f);
                        op9.r(null, null, 2131750258, new Object[]{gi3.s(n), gi3.s(j2)}, textView2);
                        j3.addView(textView2, k1f.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context2);
                        alertDialog$Builder.n(j3);
                        alertDialog$Builder.j(kh6.M0(2131751729, null), new m0(g00Var, (byte) 23));
                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                        alertDialog$Builder.a.show();
                        break;
                    } else if (mz4Var.e.bid_date > 0 && !mz4Var.f()) {
                        e00 e00Var = new e00(context2, iwbVar, null, mz4Var);
                        e00Var.e2 = g25Var;
                        e00Var.show();
                        break;
                    } else {
                        new p00(context2, iwbVar, j2, mz4Var.d, g25Var).show();
                        break;
                    }
                }
                break;
            case 2:
                ma5 ma5Var = (ma5) obj5;
                glc glcVar = (glc) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null || !(bool instanceof TLRPC.TL_boolTrue)) {
                    glcVar.a(ma5.z(tL_error, "submitResponse"));
                    break;
                } else {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j4 = this.d;
                    int i4 = this.c;
                    if (!optBoolean) {
                        ma5Var.d(i4, j4, glcVar);
                        break;
                    } else {
                        TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                        tonconnectclosesession.session_id = j4;
                        ma5Var.f.sendRequestTyped(tonconnectclosesession, new tc(b2), new ba5(ma5Var, glcVar, j4, i4, (byte) 1));
                        break;
                    }
                }
                break;
            default:
                e89 e89Var = (e89) obj5;
                d89 d89Var = (d89) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (e89Var.x == ((int[]) obj4)[0]) {
                    e89Var.x = 0;
                }
                if (d89Var != null && e89.h(i).get(j) == d89Var) {
                    if (tL_error2 == null) {
                        d89Var.b = SystemClock.elapsedRealtime();
                    } else {
                        e89.h(i).remove(j);
                    }
                }
                if (tL_error2 != null) {
                    mf4.d("QrShare: setShareTheme " + tL_error2.text);
                    if (!e89Var.F) {
                        o89 o89Var = e89Var.b;
                        o89Var.getClass();
                        o89Var.d1(R.drawable.msg_warning, kh6.M0(2131751063, null), null);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ hh(ma5 ma5Var, glc glcVar, JSONObject jSONObject, long j, int i) {
        this.e = ma5Var;
        this.b = glcVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public /* synthetic */ hh(e89 e89Var, int[] iArr, d89 d89Var, int i, long j) {
        this.e = e89Var;
        this.b = iArr;
        this.f = d89Var;
        this.c = i;
        this.d = j;
    }

    public /* synthetic */ hh(Context context, iwb iwbVar, int i, long j, g25 g25Var) {
        this.b = context;
        this.e = iwbVar;
        this.c = i;
        this.d = j;
        this.f = g25Var;
    }
}
