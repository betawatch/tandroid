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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ug implements jic {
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

    @Override // jic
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
                reportprofilephoto.peer = zg7.s1(i).j1(j);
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
                stb stbVar = (stb) obj5;
                n05 n05Var = (n05) obj3;
                ty4 ty4Var = (ty4) obj;
                if (ty4Var != null) {
                    int i2 = this.c;
                    ygc.h(i2);
                    long n = uh3.n(ty4Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        uz uzVar = new uz(context2, i2, ty4Var, j2, n05Var);
                        TLObject X1 = n >= 0 ? zg7.s1(i2).X1(Long.valueOf(n)) : zg7.s1(i2).M0(Long.valueOf(-n));
                        TLObject X12 = j2 >= 0 ? zg7.s1(i2).X1(Long.valueOf(j2)) : zg7.s1(i2).M0(Long.valueOf(-j2));
                        LinearLayout j3 = dn9.j(context2, 1);
                        j3.addView(new p0b(context2, X1, X12), tye.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        es7.i(textView);
                        textView.setText(pf6.M0(2131750258, null));
                        int i3 = xtb.j5;
                        jg4.w(textView, i3, stbVar, 1, 20.0f);
                        textView.setGravity(pf6.a0 ? 5 : 3);
                        j3.addView(textView, tye.d(-2, -2.0f, (pf6.a0 ? 5 : 3) | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        vub.X(textView2, i3, stbVar);
                        textView2.setTextSize(1, 16.0f);
                        dn9.r(null, null, 2131750257, new Object[]{uh3.s(n), uh3.s(j2)}, textView2);
                        j3.addView(textView2, tye.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context2);
                        alertDialog$Builder.n(j3);
                        alertDialog$Builder.j(pf6.M0(2131751728, null), new m0(uzVar, (byte) 23));
                        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                        alertDialog$Builder.a.show();
                        break;
                    } else if (ty4Var.e.bid_date > 0 && !ty4Var.f()) {
                        sz szVar = new sz(context2, stbVar, null, ty4Var);
                        szVar.e2 = n05Var;
                        szVar.show();
                        break;
                    } else {
                        new d00(context2, stbVar, j2, ty4Var.d, n05Var).show();
                        break;
                    }
                }
                break;
            case 2:
                s85 s85Var = (s85) obj5;
                qic qicVar = (qic) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null || !(bool instanceof TLRPC.TL_boolTrue)) {
                    qicVar.a(s85.z(tL_error, "submitResponse"));
                    break;
                } else {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j4 = this.d;
                    int i4 = this.c;
                    if (!optBoolean) {
                        s85Var.d(i4, j4, qicVar);
                        break;
                    } else {
                        TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                        tonconnectclosesession.session_id = j4;
                        s85Var.f.sendRequestTyped(tonconnectclosesession, new pc(b2), new h85(s85Var, qicVar, j4, i4, (byte) 1));
                        break;
                    }
                }
                break;
            default:
                g59 g59Var = (g59) obj5;
                f59 f59Var = (f59) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (g59Var.x == ((int[]) obj4)[0]) {
                    g59Var.x = 0;
                }
                if (f59Var != null && g59.h(i).get(j) == f59Var) {
                    if (tL_error2 == null) {
                        f59Var.b = SystemClock.elapsedRealtime();
                    } else {
                        g59.h(i).remove(j);
                    }
                }
                if (tL_error2 != null) {
                    ve4.d("QrShare: setShareTheme " + tL_error2.text);
                    if (!g59Var.F) {
                        q59 q59Var = g59Var.b;
                        q59Var.getClass();
                        q59Var.d1(R.drawable.msg_warning, pf6.M0(2131751062, null), null);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ug(s85 s85Var, qic qicVar, JSONObject jSONObject, long j, int i) {
        this.e = s85Var;
        this.b = qicVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public /* synthetic */ ug(g59 g59Var, int[] iArr, f59 f59Var, int i, long j) {
        this.e = g59Var;
        this.b = iArr;
        this.f = f59Var;
        this.c = i;
        this.d = j;
    }

    public /* synthetic */ ug(Context context, stb stbVar, int i, long j, n05 n05Var) {
        this.b = context;
        this.e = stbVar;
        this.c = i;
        this.d = j;
        this.f = n05Var;
    }
}
