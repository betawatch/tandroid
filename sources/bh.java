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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class bh implements fkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ bh(int i, long j, b83 b83Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = b83Var;
    }

    @Override // fkc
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
                b83 b83Var = (b83) obj3;
                Integer num = (Integer) obj;
                TL_account.reportProfilePhoto reportprofilephoto = new TL_account.reportProfilePhoto();
                reportprofilephoto.peer = qh7.s1(i).j1(j);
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
                new h41(s21.a(context), b83Var).E(b83Var).j();
                break;
            case 1:
                Context context2 = (Context) obj4;
                nvb nvbVar = (nvb) obj5;
                c15 c15Var = (c15) obj3;
                iz4 iz4Var = (iz4) obj;
                if (iz4Var != null) {
                    int i2 = this.c;
                    uic.h(i2);
                    long n = ai3.n(iz4Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        a00 a00Var = new a00(context2, i2, iz4Var, j2, c15Var);
                        TLObject X1 = n >= 0 ? qh7.s1(i2).X1(Long.valueOf(n)) : qh7.s1(i2).M0(Long.valueOf(-n));
                        TLObject X12 = j2 >= 0 ? qh7.s1(i2).X1(Long.valueOf(j2)) : qh7.s1(i2).M0(Long.valueOf(-j2));
                        LinearLayout j3 = to9.j(context2, 1);
                        j3.addView(new l2b(context2, X1, X12), n0f.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        yt7.i(textView);
                        textView.setText(fg6.M0(2131750259, null));
                        int i3 = svb.j5;
                        xg4.w(textView, i3, nvbVar, 1, 20.0f);
                        textView.setGravity(fg6.a0 ? 5 : 3);
                        j3.addView(textView, n0f.d(-2, -2.0f, (fg6.a0 ? 5 : 3) | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        qwb.X(textView2, i3, nvbVar);
                        textView2.setTextSize(1, 16.0f);
                        to9.r(null, null, 2131750258, new Object[]{ai3.s(n), ai3.s(j2)}, textView2);
                        j3.addView(textView2, n0f.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context2);
                        alertDialog$Builder.n(j3);
                        alertDialog$Builder.j(fg6.M0(2131751729, null), new m0(a00Var, (byte) 22));
                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                        alertDialog$Builder.a.show();
                        break;
                    } else if (iz4Var.e.bid_date > 0 && !iz4Var.f()) {
                        yz yzVar = new yz(context2, nvbVar, null, iz4Var);
                        yzVar.e2 = c15Var;
                        yzVar.show();
                        break;
                    } else {
                        new j00(context2, nvbVar, j2, iz4Var.d, c15Var).show();
                        break;
                    }
                }
                break;
            case 2:
                h95 h95Var = (h95) obj5;
                mkc mkcVar = (mkc) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null || !(bool instanceof TLRPC.TL_boolTrue)) {
                    mkcVar.a(h95.z(tL_error, "submitResponse"));
                    break;
                } else {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j4 = this.d;
                    int i4 = this.c;
                    if (!optBoolean) {
                        h95Var.d(i4, j4, mkcVar);
                        break;
                    } else {
                        TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                        tonconnectclosesession.session_id = j4;
                        h95Var.f.sendRequestTyped(tonconnectclosesession, new sc(b2), new w85(h95Var, mkcVar, j4, i4, (byte) 1));
                        break;
                    }
                }
                break;
            default:
                y69 y69Var = (y69) obj5;
                x69 x69Var = (x69) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (y69Var.x == ((int[]) obj4)[0]) {
                    y69Var.x = 0;
                }
                if (x69Var != null && y69.h(i).get(j) == x69Var) {
                    if (tL_error2 == null) {
                        x69Var.b = SystemClock.elapsedRealtime();
                    } else {
                        y69.h(i).remove(j);
                    }
                }
                if (tL_error2 != null) {
                    if4.d("QrShare: setShareTheme " + tL_error2.text);
                    if (!y69Var.F) {
                        i79 i79Var = y69Var.b;
                        i79Var.getClass();
                        i79Var.d1(R.drawable.msg_warning, fg6.M0(2131751063, null), null);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ bh(h95 h95Var, mkc mkcVar, JSONObject jSONObject, long j, int i) {
        this.e = h95Var;
        this.b = mkcVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public /* synthetic */ bh(y69 y69Var, int[] iArr, x69 x69Var, int i, long j) {
        this.e = y69Var;
        this.b = iArr;
        this.f = x69Var;
        this.c = i;
        this.d = j;
    }

    public /* synthetic */ bh(Context context, nvb nvbVar, int i, long j, c15 c15Var) {
        this.b = context;
        this.e = nvbVar;
        this.c = i;
        this.d = j;
        this.f = c15Var;
    }
}
