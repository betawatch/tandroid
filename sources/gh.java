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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gh implements qkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ gh(int i, long j, e83 e83Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = e83Var;
    }

    @Override // qkc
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
                e83 e83Var = (e83) obj3;
                Integer num = (Integer) obj;
                TL_account.reportProfilePhoto reportprofilephoto = new TL_account.reportProfilePhoto();
                reportprofilephoto.peer = li7.s1(i).j1(j);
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
                new m41(x21.a(context), e83Var).E(e83Var).j();
                break;
            case 1:
                Context context2 = (Context) obj4;
                ewb ewbVar = (ewb) obj5;
                g25 g25Var = (g25) obj3;
                kz4 kz4Var = (kz4) obj;
                if (kz4Var != null) {
                    int i2 = this.c;
                    djc.h(i2);
                    long n = fi3.n(kz4Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        f00 f00Var = new f00(context2, i2, kz4Var, j2, g25Var);
                        TLObject X1 = n >= 0 ? li7.s1(i2).X1(Long.valueOf(n)) : li7.s1(i2).M0(Long.valueOf(-n));
                        TLObject X12 = j2 >= 0 ? li7.s1(i2).X1(Long.valueOf(j2)) : li7.s1(i2).M0(Long.valueOf(-j2));
                        LinearLayout j3 = gp9.j(context2, 1);
                        j3.addView(new c3b(context2, X1, X12), b1f.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        ru7.i(textView);
                        textView.setText(jh6.M0(2131750260, null));
                        int i3 = jwb.j5;
                        ah4.w(textView, i3, ewbVar, 1, 20.0f);
                        textView.setGravity(jh6.a0 ? 5 : 3);
                        j3.addView(textView, b1f.d(-2, -2.0f, (jh6.a0 ? 5 : 3) | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        hxb.X(textView2, i3, ewbVar);
                        textView2.setTextSize(1, 16.0f);
                        gp9.r(null, null, 2131750259, new Object[]{fi3.s(n), fi3.s(j2)}, textView2);
                        j3.addView(textView2, b1f.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context2);
                        alertDialog$Builder.n(j3);
                        alertDialog$Builder.j(jh6.M0(2131751730, null), new m0(f00Var, (byte) 23));
                        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                        alertDialog$Builder.a.show();
                        break;
                    } else if (kz4Var.e.bid_date > 0 && !kz4Var.f()) {
                        d00 d00Var = new d00(context2, ewbVar, null, kz4Var);
                        d00Var.e2 = g25Var;
                        d00Var.show();
                        break;
                    } else {
                        new o00(context2, ewbVar, j2, kz4Var.d, g25Var).show();
                        break;
                    }
                }
                break;
            case 2:
                la5 la5Var = (la5) obj5;
                xkc xkcVar = (xkc) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null || !(bool instanceof TLRPC.TL_boolTrue)) {
                    xkcVar.a(la5.z(tL_error, "submitResponse"));
                    break;
                } else {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j4 = this.d;
                    int i4 = this.c;
                    if (!optBoolean) {
                        la5Var.d(i4, j4, xkcVar);
                        break;
                    } else {
                        TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                        tonconnectclosesession.session_id = j4;
                        la5Var.f.sendRequestTyped(tonconnectclosesession, new sc(b2), new aa5(la5Var, xkcVar, j4, i4, (byte) 1));
                        break;
                    }
                }
                break;
            default:
                v79 v79Var = (v79) obj5;
                u79 u79Var = (u79) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (v79Var.x == ((int[]) obj4)[0]) {
                    v79Var.x = 0;
                }
                if (u79Var != null && v79.h(i).get(j) == u79Var) {
                    if (tL_error2 == null) {
                        u79Var.b = SystemClock.elapsedRealtime();
                    } else {
                        v79.h(i).remove(j);
                    }
                }
                if (tL_error2 != null) {
                    lf4.d("QrShare: setShareTheme " + tL_error2.text);
                    if (!v79Var.F) {
                        f89 f89Var = v79Var.b;
                        f89Var.getClass();
                        f89Var.d1(R.drawable.msg_warning, jh6.M0(2131751064, null), null);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ gh(la5 la5Var, xkc xkcVar, JSONObject jSONObject, long j, int i) {
        this.e = la5Var;
        this.b = xkcVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public /* synthetic */ gh(v79 v79Var, int[] iArr, u79 u79Var, int i, long j) {
        this.e = v79Var;
        this.b = iArr;
        this.f = u79Var;
        this.c = i;
        this.d = j;
    }

    public /* synthetic */ gh(Context context, ewb ewbVar, int i, long j, g25 g25Var) {
        this.b = context;
        this.e = ewbVar;
        this.c = i;
        this.d = j;
        this.f = g25Var;
    }
}
