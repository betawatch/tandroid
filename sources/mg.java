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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mg implements ohc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ mg(int i, long j, d73 d73Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = d73Var;
    }

    @Override // ohc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.d;
        int i = this.c;
        Object obj3 = this.f;
        Object obj4 = this.b;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                TLRPC.Photo photo = (TLRPC.Photo) obj5;
                Context context = (Context) obj4;
                d73 d73Var = (d73) obj3;
                Integer num = (Integer) obj;
                TL_account.reportProfilePhoto reportprofilephoto = new TL_account.reportProfilePhoto();
                reportprofilephoto.peer = fg7.s1(i).j1(j);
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
                new p31(a21.a(context), d73Var).E(d73Var).j();
                break;
            case 1:
                Context context2 = (Context) obj4;
                atb atbVar = (atb) obj5;
                sz4 sz4Var = (sz4) obj3;
                yx4 yx4Var = (yx4) obj;
                if (yx4Var != null) {
                    int i2 = this.c;
                    dgc.h(i2);
                    long n = bh3.n(yx4Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        hz hzVar = new hz(context2, i2, yx4Var, j2, sz4Var);
                        TLObject X1 = n >= 0 ? fg7.s1(i2).X1(Long.valueOf(n)) : fg7.s1(i2).M0(Long.valueOf(-n));
                        TLObject X12 = j2 >= 0 ? fg7.s1(i2).X1(Long.valueOf(j2)) : fg7.s1(i2).M0(Long.valueOf(-j2));
                        LinearLayout i3 = nm9.i(context2, 1);
                        i3.addView(new wza(context2, X1, X12), vxe.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        or7.i(textView);
                        textView.setText(ue6.M0(2131750258, null));
                        int i4 = etb.j5;
                        nf4.x(textView, i4, atbVar, 1, 20.0f);
                        textView.setGravity(ue6.a0 ? 5 : 3);
                        i3.addView(textView, vxe.d(-2, -2.0f, (ue6.a0 ? 5 : 3) | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        cub.X(textView2, i4, atbVar);
                        textView2.setTextSize(1, 16.0f);
                        nm9.q(null, null, 2131750257, new Object[]{bh3.s(n), bh3.s(j2)}, textView2);
                        i3.addView(textView2, vxe.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context2);
                        alertDialog$Builder.n(i3);
                        alertDialog$Builder.j(ue6.M0(2131751728, null), new m0(hzVar, (byte) 23));
                        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                        alertDialog$Builder.a.show();
                        break;
                    } else if (yx4Var.e.bid_date > 0 && !yx4Var.f()) {
                        fz fzVar = new fz(context2, atbVar, null, yx4Var);
                        fzVar.e2 = sz4Var;
                        fzVar.show();
                        break;
                    } else {
                        new qz(context2, atbVar, j2, yx4Var.d, sz4Var).show();
                        break;
                    }
                }
                break;
            case 2:
                x75 x75Var = (x75) obj5;
                vhc vhcVar = (vhc) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null || !(bool instanceof TLRPC.TL_boolTrue)) {
                    vhcVar.a(x75.z(tL_error, "submitResponse"));
                    break;
                } else {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j3 = this.d;
                    int i5 = this.c;
                    if (!optBoolean) {
                        x75Var.d(i5, j3, vhcVar);
                        break;
                    } else {
                        TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                        tonconnectclosesession.session_id = j3;
                        x75Var.f.sendRequestTyped(tonconnectclosesession, new hc((byte) 0), new m75(x75Var, vhcVar, j3, i5, (byte) 1));
                        break;
                    }
                }
                break;
            default:
                p49 p49Var = (p49) obj5;
                o49 o49Var = (o49) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (p49Var.x == ((int[]) obj4)[0]) {
                    p49Var.x = 0;
                }
                if (o49Var != null && p49.h(i).get(j) == o49Var) {
                    if (tL_error2 == null) {
                        o49Var.b = SystemClock.elapsedRealtime();
                    } else {
                        p49.h(i).remove(j);
                    }
                }
                if (tL_error2 != null) {
                    zd4.d("QrShare: setShareTheme " + tL_error2.text);
                    if (!p49Var.F) {
                        z49 z49Var = p49Var.b;
                        z49Var.getClass();
                        z49Var.d1(R.drawable.msg_warning, ue6.M0(2131751062, null), null);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ mg(x75 x75Var, vhc vhcVar, JSONObject jSONObject, long j, int i) {
        this.e = x75Var;
        this.b = vhcVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public /* synthetic */ mg(p49 p49Var, int[] iArr, o49 o49Var, int i, long j) {
        this.e = p49Var;
        this.b = iArr;
        this.f = o49Var;
        this.c = i;
        this.d = j;
    }

    public /* synthetic */ mg(Context context, atb atbVar, int i, long j, sz4 sz4Var) {
        this.b = context;
        this.e = atbVar;
        this.c = i;
        this.d = j;
        this.f = sz4Var;
    }
}
