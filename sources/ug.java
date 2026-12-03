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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ug implements iic {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ug(int i, long j, w73 w73Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = w73Var;
    }

    @Override // iic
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
                w73 w73Var = (w73) obj3;
                Integer num = (Integer) obj;
                TL_account.reportProfilePhoto reportprofilephoto = new TL_account.reportProfilePhoto();
                reportprofilephoto.peer = yg7.s1(i).j1(j);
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
                new b41(m21.a(context), w73Var).E(w73Var).j();
                break;
            case 1:
                Context context2 = (Context) obj4;
                rtb rtbVar = (rtb) obj5;
                m05 m05Var = (m05) obj3;
                sy4 sy4Var = (sy4) obj;
                if (sy4Var != null) {
                    int i2 = this.c;
                    xgc.h(i2);
                    long n = uh3.n(sy4Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        uz uzVar = new uz(context2, i2, sy4Var, j2, m05Var);
                        TLObject X1 = n >= 0 ? yg7.s1(i2).X1(Long.valueOf(n)) : yg7.s1(i2).M0(Long.valueOf(-n));
                        TLObject X12 = j2 >= 0 ? yg7.s1(i2).X1(Long.valueOf(j2)) : yg7.s1(i2).M0(Long.valueOf(-j2));
                        LinearLayout j3 = cn9.j(context2, 1);
                        j3.addView(new o0b(context2, X1, X12), sye.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        ds7.i(textView);
                        textView.setText(of6.M0(2131750258, null));
                        int i3 = wtb.j5;
                        ig4.w(textView, i3, rtbVar, 1, 20.0f);
                        textView.setGravity(of6.a0 ? 5 : 3);
                        j3.addView(textView, sye.d(-2, -2.0f, (of6.a0 ? 5 : 3) | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        uub.X(textView2, i3, rtbVar);
                        textView2.setTextSize(1, 16.0f);
                        cn9.r(null, null, 2131750257, new Object[]{uh3.s(n), uh3.s(j2)}, textView2);
                        j3.addView(textView2, sye.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context2);
                        alertDialog$Builder.n(j3);
                        alertDialog$Builder.j(of6.M0(2131751728, null), new m0(uzVar, (byte) 23));
                        alertDialog$Builder.g(of6.M0(2131752562, null), null);
                        alertDialog$Builder.a.show();
                        break;
                    } else if (sy4Var.e.bid_date > 0 && !sy4Var.f()) {
                        sz szVar = new sz(context2, rtbVar, null, sy4Var);
                        szVar.e2 = m05Var;
                        szVar.show();
                        break;
                    } else {
                        new d00(context2, rtbVar, j2, sy4Var.d, m05Var).show();
                        break;
                    }
                }
                break;
            case 2:
                r85 r85Var = (r85) obj5;
                pic picVar = (pic) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null || !(bool instanceof TLRPC.TL_boolTrue)) {
                    picVar.a(r85.z(tL_error, "submitResponse"));
                    break;
                } else {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j4 = this.d;
                    int i4 = this.c;
                    if (!optBoolean) {
                        r85Var.d(i4, j4, picVar);
                        break;
                    } else {
                        TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                        tonconnectclosesession.session_id = j4;
                        r85Var.f.sendRequestTyped(tonconnectclosesession, new pc(b2), new g85(r85Var, picVar, j4, i4, (byte) 1));
                        break;
                    }
                }
                break;
            default:
                f59 f59Var = (f59) obj5;
                e59 e59Var = (e59) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (f59Var.x == ((int[]) obj4)[0]) {
                    f59Var.x = 0;
                }
                if (e59Var != null && f59.h(i).get(j) == e59Var) {
                    if (tL_error2 == null) {
                        e59Var.b = SystemClock.elapsedRealtime();
                    } else {
                        f59.h(i).remove(j);
                    }
                }
                if (tL_error2 != null) {
                    ue4.d("QrShare: setShareTheme " + tL_error2.text);
                    if (!f59Var.F) {
                        p59 p59Var = f59Var.b;
                        p59Var.getClass();
                        p59Var.d1(R.drawable.msg_warning, of6.M0(2131751062, null), null);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ug(r85 r85Var, pic picVar, JSONObject jSONObject, long j, int i) {
        this.e = r85Var;
        this.b = picVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public /* synthetic */ ug(f59 f59Var, int[] iArr, e59 e59Var, int i, long j) {
        this.e = f59Var;
        this.b = iArr;
        this.f = e59Var;
        this.c = i;
        this.d = j;
    }

    public /* synthetic */ ug(Context context, rtb rtbVar, int i, long j, m05 m05Var) {
        this.b = context;
        this.e = rtbVar;
        this.c = i;
        this.d = j;
        this.f = m05Var;
    }
}
