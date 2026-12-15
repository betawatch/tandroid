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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hh implements jmc {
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

    @Override // jmc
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
                reportprofilephoto.peer = ij7.s1(i).j1(j);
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
                rxb rxbVar = (rxb) obj5;
                t25 t25Var = (t25) obj3;
                yz4 yz4Var = (yz4) obj;
                if (yz4Var != null) {
                    int i2 = this.c;
                    wkc.h(i2);
                    long n = ri3.n(yz4Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        g00 g00Var = new g00(context2, i2, yz4Var, j2, t25Var);
                        TLObject X1 = n >= 0 ? ij7.s1(i2).X1(Long.valueOf(n)) : ij7.s1(i2).M0(Long.valueOf(-n));
                        TLObject X12 = j2 >= 0 ? ij7.s1(i2).X1(Long.valueOf(j2)) : ij7.s1(i2).M0(Long.valueOf(-j2));
                        LinearLayout i3 = ms9.i(context2, 1);
                        i3.addView(new o4b(context2, X1, X12), x2f.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        ov7.i(textView);
                        textView.setText(fi6.M0(2131750256, null));
                        int i4 = vxb.d5;
                        zu2.s(textView, i4, rxbVar, 1, 20.0f);
                        textView.setGravity(fi6.a0 ? 5 : 3);
                        i3.addView(textView, x2f.d(-2, -2.0f, (fi6.a0 ? 5 : 3) | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        xyb.X(textView2, i4, rxbVar);
                        textView2.setTextSize(1, 16.0f);
                        ms9.q(null, null, 2131750255, new Object[]{ri3.s(n), ri3.s(j2)}, textView2);
                        i3.addView(textView2, x2f.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context2);
                        alertDialog$Builder.n(i3);
                        alertDialog$Builder.j(fi6.M0(2131751730, null), new m0(g00Var, (byte) 23));
                        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                        alertDialog$Builder.a.show();
                        break;
                    } else if (yz4Var.e.bid_date > 0 && !yz4Var.f()) {
                        e00 e00Var = new e00(context2, rxbVar, null, yz4Var);
                        e00Var.e2 = t25Var;
                        e00Var.show();
                        break;
                    } else {
                        new p00(context2, rxbVar, j2, yz4Var.d, t25Var).show();
                        break;
                    }
                }
                break;
            case 2:
                cb5 cb5Var = (cb5) obj5;
                qmc qmcVar = (qmc) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null || !(bool instanceof TLRPC.TL_boolTrue)) {
                    qmcVar.a(cb5.z(tL_error, "submitResponse"));
                    break;
                } else {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j3 = this.d;
                    int i5 = this.c;
                    if (!optBoolean) {
                        cb5Var.d(i5, j3, qmcVar);
                        break;
                    } else {
                        TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                        tonconnectclosesession.session_id = j3;
                        cb5Var.f.sendRequestTyped(tonconnectclosesession, new tc(b2), new ra5(cb5Var, qmcVar, j3, i5, (byte) 1));
                        break;
                    }
                }
                break;
            default:
                w89 w89Var = (w89) obj5;
                v89 v89Var = (v89) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (w89Var.x == ((int[]) obj4)[0]) {
                    w89Var.x = 0;
                }
                if (v89Var != null && w89.h(i).get(j) == v89Var) {
                    if (tL_error2 == null) {
                        v89Var.b = SystemClock.elapsedRealtime();
                    } else {
                        w89.h(i).remove(j);
                    }
                }
                if (tL_error2 != null) {
                    zf4.d("QrShare: setShareTheme " + tL_error2.text);
                    if (!w89Var.F) {
                        g99 g99Var = w89Var.b;
                        g99Var.getClass();
                        g99Var.d1(R.drawable.msg_warning, fi6.M0(2131751064, null), null);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ hh(cb5 cb5Var, qmc qmcVar, JSONObject jSONObject, long j, int i) {
        this.e = cb5Var;
        this.b = qmcVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public /* synthetic */ hh(w89 w89Var, int[] iArr, v89 v89Var, int i, long j) {
        this.e = w89Var;
        this.b = iArr;
        this.f = v89Var;
        this.c = i;
        this.d = j;
    }

    public /* synthetic */ hh(Context context, rxb rxbVar, int i, long j, t25 t25Var) {
        this.b = context;
        this.e = rxbVar;
        this.c = i;
        this.d = j;
        this.f = t25Var;
    }
}
