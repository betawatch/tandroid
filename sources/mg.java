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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mg implements zec {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ mg(int i, long j, g63 g63Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = g63Var;
    }

    @Override // zec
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
                g63 g63Var = (g63) obj3;
                Integer num = (Integer) obj;
                TL_account.reportProfilePhoto reportprofilephoto = new TL_account.reportProfilePhoto();
                reportprofilephoto.peer = ce7.s1(i).j1(j);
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
                new e31(p11.a(context), g63Var).E(g63Var).j();
                break;
            case 1:
                Context context2 = (Context) obj4;
                kqb kqbVar = (kqb) obj5;
                by4 by4Var = (by4) obj3;
                hw4 hw4Var = (hw4) obj;
                if (hw4Var != null) {
                    int i2 = this.c;
                    pdc.h(i2);
                    long n = fg3.n(hw4Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        vy vyVar = new vy(context2, i2, hw4Var, j2, by4Var);
                        TLObject X1 = n >= 0 ? ce7.s1(i2).X1(Long.valueOf(n)) : ce7.s1(i2).M0(Long.valueOf(-n));
                        TLObject X12 = j2 >= 0 ? ce7.s1(i2).X1(Long.valueOf(j2)) : ce7.s1(i2).M0(Long.valueOf(-j2));
                        LinearLayout j3 = ck9.j(context2, 1);
                        j3.addView(new jxa(context2, X1, X12), que.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        ep7.i(textView);
                        textView.setText(sc6.M0(2131750258, null));
                        int i3 = pqb.j5;
                        me4.w(textView, i3, kqbVar, 1, 20.0f);
                        textView.setGravity(sc6.a0 ? 5 : 3);
                        j3.addView(textView, que.d(-2, -2.0f, (sc6.a0 ? 5 : 3) | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        nrb.X(textView2, i3, kqbVar);
                        textView2.setTextSize(1, 16.0f);
                        ck9.r(null, null, 2131750257, new Object[]{fg3.s(n), fg3.s(j2)}, textView2);
                        j3.addView(textView2, que.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context2);
                        alertDialog$Builder.n(j3);
                        alertDialog$Builder.j(sc6.M0(2131751728, null), new m0(vyVar, (byte) 22));
                        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                        alertDialog$Builder.a.show();
                        break;
                    } else if (hw4Var.e.bid_date > 0 && !hw4Var.f()) {
                        ty tyVar = new ty(context2, kqbVar, null, hw4Var);
                        tyVar.i2 = by4Var;
                        tyVar.show();
                        break;
                    } else {
                        new ez(context2, kqbVar, j2, hw4Var.d, by4Var).show();
                        break;
                    }
                }
                break;
            case 2:
                x55 x55Var = (x55) obj5;
                gfc gfcVar = (gfc) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null || !(bool instanceof TLRPC.TL_boolTrue)) {
                    gfcVar.a(x55.z(tL_error, "submitResponse"));
                    break;
                } else {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j4 = this.d;
                    int i4 = this.c;
                    if (!optBoolean) {
                        x55Var.d(i4, j4, gfcVar);
                        break;
                    } else {
                        TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                        tonconnectclosesession.session_id = j4;
                        x55Var.f.sendRequestTyped(tonconnectclosesession, new hc((byte) 0), new m55(x55Var, gfcVar, j4, i4, (byte) 1));
                        break;
                    }
                }
                break;
            default:
                d29 d29Var = (d29) obj5;
                c29 c29Var = (c29) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (d29Var.x == ((int[]) obj4)[0]) {
                    d29Var.x = 0;
                }
                if (c29Var != null && d29.h(i).get(j) == c29Var) {
                    if (tL_error2 == null) {
                        c29Var.b = SystemClock.elapsedRealtime();
                    } else {
                        d29.h(i).remove(j);
                    }
                }
                if (tL_error2 != null) {
                    yc4.d("QrShare: setShareTheme " + tL_error2.text);
                    if (!d29Var.F) {
                        n29 n29Var = d29Var.b;
                        n29Var.getClass();
                        n29Var.d1(R.drawable.msg_warning, sc6.M0(2131751062, null), null);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ mg(x55 x55Var, gfc gfcVar, JSONObject jSONObject, long j, int i) {
        this.e = x55Var;
        this.b = gfcVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public /* synthetic */ mg(d29 d29Var, int[] iArr, c29 c29Var, int i, long j) {
        this.e = d29Var;
        this.b = iArr;
        this.f = c29Var;
        this.c = i;
        this.d = j;
    }

    public /* synthetic */ mg(Context context, kqb kqbVar, int i, long j, by4 by4Var) {
        this.b = context;
        this.e = kqbVar;
        this.c = i;
        this.d = j;
        this.f = by4Var;
    }
}
