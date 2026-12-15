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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hh implements smc {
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

    @Override // smc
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
                reportprofilephoto.peer = mj7.s1(i).j1(j);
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
                ayb aybVar = (ayb) obj5;
                w25 w25Var = (w25) obj3;
                b05 b05Var = (b05) obj;
                if (b05Var != null) {
                    int i2 = this.c;
                    glc.h(i2);
                    long n = si3.n(b05Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        g00 g00Var = new g00(context2, i2, b05Var, j2, w25Var);
                        TLObject X1 = n >= 0 ? mj7.s1(i2).X1(Long.valueOf(n)) : mj7.s1(i2).M0(Long.valueOf(-n));
                        TLObject X12 = j2 >= 0 ? mj7.s1(i2).X1(Long.valueOf(j2)) : mj7.s1(i2).M0(Long.valueOf(-j2));
                        LinearLayout i3 = qs9.i(context2, 1);
                        i3.addView(new s4b(context2, X1, X12), j3f.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        sv7.i(textView);
                        textView.setText(ii6.M0(2131750256, null));
                        int i4 = eyb.d5;
                        zu2.s(textView, i4, aybVar, 1, 20.0f);
                        textView.setGravity(ii6.a0 ? 5 : 3);
                        i3.addView(textView, j3f.d(-2, -2.0f, (ii6.a0 ? 5 : 3) | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        gzb.X(textView2, i4, aybVar);
                        textView2.setTextSize(1, 16.0f);
                        qs9.q(null, null, 2131750255, new Object[]{si3.s(n), si3.s(j2)}, textView2);
                        i3.addView(textView2, j3f.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, context2);
                        alertDialog$Builder.n(i3);
                        alertDialog$Builder.j(ii6.M0(2131751730, null), new m0(g00Var, (byte) 23));
                        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                        alertDialog$Builder.a.show();
                        break;
                    } else if (b05Var.e.bid_date > 0 && !b05Var.f()) {
                        e00 e00Var = new e00(context2, aybVar, null, b05Var);
                        e00Var.e2 = w25Var;
                        e00Var.show();
                        break;
                    } else {
                        new p00(context2, aybVar, j2, b05Var.d, w25Var).show();
                        break;
                    }
                }
                break;
            case 2:
                fb5 fb5Var = (fb5) obj5;
                zmc zmcVar = (zmc) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null || !(bool instanceof TLRPC.TL_boolTrue)) {
                    zmcVar.a(fb5.z(tL_error, "submitResponse"));
                    break;
                } else {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j3 = this.d;
                    int i5 = this.c;
                    if (!optBoolean) {
                        fb5Var.d(i5, j3, zmcVar);
                        break;
                    } else {
                        TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                        tonconnectclosesession.session_id = j3;
                        fb5Var.f.sendRequestTyped(tonconnectclosesession, new tc(b2), new ua5(fb5Var, zmcVar, j3, i5, (byte) 1));
                        break;
                    }
                }
                break;
            default:
                a99 a99Var = (a99) obj5;
                z89 z89Var = (z89) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (a99Var.x == ((int[]) obj4)[0]) {
                    a99Var.x = 0;
                }
                if (z89Var != null && a99.h(i).get(j) == z89Var) {
                    if (tL_error2 == null) {
                        z89Var.b = SystemClock.elapsedRealtime();
                    } else {
                        a99.h(i).remove(j);
                    }
                }
                if (tL_error2 != null) {
                    cg4.d("QrShare: setShareTheme " + tL_error2.text);
                    if (!a99Var.F) {
                        k99 k99Var = a99Var.b;
                        k99Var.getClass();
                        k99Var.d1(R.drawable.msg_warning, ii6.M0(2131751064, null), null);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ hh(fb5 fb5Var, zmc zmcVar, JSONObject jSONObject, long j, int i) {
        this.e = fb5Var;
        this.b = zmcVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public /* synthetic */ hh(a99 a99Var, int[] iArr, z89 z89Var, int i, long j) {
        this.e = a99Var;
        this.b = iArr;
        this.f = z89Var;
        this.c = i;
        this.d = j;
    }

    public /* synthetic */ hh(Context context, ayb aybVar, int i, long j, w25 w25Var) {
        this.b = context;
        this.e = aybVar;
        this.c = i;
        this.d = j;
        this.f = w25Var;
    }
}
