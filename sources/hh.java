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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hh implements qmc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ hh(int i, long j, s83 s83Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = s83Var;
    }

    @Override // qmc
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
                s83 s83Var = (s83) obj3;
                Integer num = (Integer) obj;
                TL_account.reportProfilePhoto reportprofilephoto = new TL_account.reportProfilePhoto();
                reportprofilephoto.peer = lj7.s1(i).j1(j);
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
                new m41(x21.a(context), s83Var).E(s83Var).j();
                break;
            case 1:
                Context context2 = (Context) obj4;
                yxb yxbVar = (yxb) obj5;
                v25 v25Var = (v25) obj3;
                a05 a05Var = (a05) obj;
                if (a05Var != null) {
                    int i2 = this.c;
                    dlc.h(i2);
                    long n = si3.n(a05Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        g00 g00Var = new g00(context2, i2, a05Var, j2, v25Var);
                        TLObject X1 = n >= 0 ? lj7.s1(i2).X1(Long.valueOf(n)) : lj7.s1(i2).M0(Long.valueOf(-n));
                        TLObject X12 = j2 >= 0 ? lj7.s1(i2).X1(Long.valueOf(j2)) : lj7.s1(i2).M0(Long.valueOf(-j2));
                        LinearLayout i3 = ps9.i(context2, 1);
                        i3.addView(new r4b(context2, X1, X12), h3f.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        rv7.i(textView);
                        textView.setText(hi6.M0(2131750256, null));
                        int i4 = cyb.d5;
                        zu2.s(textView, i4, yxbVar, 1, 20.0f);
                        textView.setGravity(hi6.a0 ? 5 : 3);
                        i3.addView(textView, h3f.d(-2, -2.0f, (hi6.a0 ? 5 : 3) | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        ezb.X(textView2, i4, yxbVar);
                        textView2.setTextSize(1, 16.0f);
                        ps9.q(null, null, 2131750255, new Object[]{si3.s(n), si3.s(j2)}, textView2);
                        i3.addView(textView2, h3f.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, context2);
                        alertDialog$Builder.n(i3);
                        alertDialog$Builder.j(hi6.M0(2131751730, null), new m0(g00Var, (byte) 23));
                        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                        alertDialog$Builder.a.show();
                        break;
                    } else if (a05Var.e.bid_date > 0 && !a05Var.f()) {
                        e00 e00Var = new e00(context2, yxbVar, null, a05Var);
                        e00Var.e2 = v25Var;
                        e00Var.show();
                        break;
                    } else {
                        new p00(context2, yxbVar, j2, a05Var.d, v25Var).show();
                        break;
                    }
                }
                break;
            case 2:
                eb5 eb5Var = (eb5) obj5;
                xmc xmcVar = (xmc) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null || !(bool instanceof TLRPC.TL_boolTrue)) {
                    xmcVar.a(eb5.z(tL_error, "submitResponse"));
                    break;
                } else {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j3 = this.d;
                    int i5 = this.c;
                    if (!optBoolean) {
                        eb5Var.d(i5, j3, xmcVar);
                        break;
                    } else {
                        TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                        tonconnectclosesession.session_id = j3;
                        eb5Var.f.sendRequestTyped(tonconnectclosesession, new tc(b2), new ta5(eb5Var, xmcVar, j3, i5, (byte) 1));
                        break;
                    }
                }
                break;
            default:
                z89 z89Var = (z89) obj5;
                y89 y89Var = (y89) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (z89Var.x == ((int[]) obj4)[0]) {
                    z89Var.x = 0;
                }
                if (y89Var != null && z89.h(i).get(j) == y89Var) {
                    if (tL_error2 == null) {
                        y89Var.b = SystemClock.elapsedRealtime();
                    } else {
                        z89.h(i).remove(j);
                    }
                }
                if (tL_error2 != null) {
                    bg4.d("QrShare: setShareTheme " + tL_error2.text);
                    if (!z89Var.F) {
                        j99 j99Var = z89Var.b;
                        j99Var.getClass();
                        j99Var.d1(R.drawable.msg_warning, hi6.M0(2131751064, null), null);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ hh(eb5 eb5Var, xmc xmcVar, JSONObject jSONObject, long j, int i) {
        this.e = eb5Var;
        this.b = xmcVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public /* synthetic */ hh(z89 z89Var, int[] iArr, y89 y89Var, int i, long j) {
        this.e = z89Var;
        this.b = iArr;
        this.f = y89Var;
        this.c = i;
        this.d = j;
    }

    public /* synthetic */ hh(Context context, yxb yxbVar, int i, long j, v25 v25Var) {
        this.b = context;
        this.e = yxbVar;
        this.c = i;
        this.d = j;
        this.f = v25Var;
    }
}
