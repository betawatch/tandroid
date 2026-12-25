// default package

import android.content.Context;
import android.os.SystemClock;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tlgen.TLMethod_account_reportProfilePhoto;
import org.telegram.tlgen.TLMethod_wallet_tonConnectCloseSession;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ii implements vwc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ii(int i, long j, ab3 ab3Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = ab3Var;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        String str;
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
                ab3 ab3Var = (ab3) obj3;
                Integer num = (Integer) obj;
                TLMethod_account_reportProfilePhoto tLMethod_account_reportProfilePhoto = new TLMethod_account_reportProfilePhoto();
                tLMethod_account_reportProfilePhoto.peer = cq7.w1(i).n1(j);
                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                tL_inputPhoto.id = photo.id;
                tL_inputPhoto.file_reference = photo.file_reference;
                tL_inputPhoto.access_hash = photo.access_hash;
                tLMethod_account_reportProfilePhoto.photo_id = tL_inputPhoto;
                tLMethod_account_reportProfilePhoto.message = "";
                if (num.intValue() == 0) {
                    tLMethod_account_reportProfilePhoto.reason = new TLRPC.TL_inputReportReasonSpam();
                } else if (num.intValue() == 1) {
                    tLMethod_account_reportProfilePhoto.reason = new TLRPC.TL_inputReportReasonViolence();
                } else if (num.intValue() == 2) {
                    tLMethod_account_reportProfilePhoto.reason = new TLRPC.TL_inputReportReasonChildAbuse();
                } else if (num.intValue() == 5) {
                    tLMethod_account_reportProfilePhoto.reason = new TLRPC.TL_inputReportReasonPornography();
                } else if (num.intValue() == 3) {
                    tLMethod_account_reportProfilePhoto.reason = new TLRPC.TL_inputReportReasonIllegalDrugs();
                } else if (num.intValue() == 4) {
                    tLMethod_account_reportProfilePhoto.reason = new TLRPC.TL_inputReportReasonPersonalDetails();
                }
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_reportProfilePhoto, null);
                new b61(n41.a(context), ab3Var).E(ab3Var).j();
                break;
            case 1:
                Context context2 = (Context) obj4;
                z6c z6cVar = (z6c) obj5;
                g85 g85Var = (g85) obj3;
                g55 g55Var = (g55) obj;
                if (g55Var != null) {
                    int i2 = this.c;
                    yuc.h(i2);
                    long n = im3.n(g55Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        m10 m10Var = new m10(context2, i2, g55Var, j2, g85Var);
                        TLObject b2 = n >= 0 ? cq7.w1(i2).b2(Long.valueOf(n)) : cq7.w1(i2).O0(Long.valueOf(-n));
                        TLObject b22 = j2 >= 0 ? cq7.w1(i2).b2(Long.valueOf(j2)) : cq7.w1(i2).O0(Long.valueOf(-j2));
                        LinearLayout j3 = hd9.j(context2, 1);
                        j3.addView(new mdb(context2, b2, b22), eff.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        v28.i(textView);
                        textView.setText(uo6.M0(2131750185, null));
                        int i3 = d7c.d5;
                        pl4.w(textView, i3, z6cVar, 1, 20.0f);
                        textView.setGravity(uo6.a0 ? 5 : 3);
                        j3.addView(textView, eff.d(-2, -2.0f, (uo6.a0 ? 5 : 3) | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        f8c.X(textView2, i3, z6cVar);
                        textView2.setTextSize(1, 16.0f);
                        hd9.q(null, null, 2131750184, new Object[]{im3.s(n), im3.s(j2)}, textView2);
                        j3.addView(textView2, eff.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context2);
                        alertDialog$Builder.n(j3);
                        alertDialog$Builder.j(uo6.M0(2131751694, null), new l0(m10Var, (byte) 25));
                        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                        alertDialog$Builder.a.show();
                        break;
                    } else if (g55Var.e.bid_date > 0 && !g55Var.f()) {
                        k10 k10Var = new k10(context2, z6cVar, null, g55Var);
                        k10Var.h2 = g85Var;
                        k10Var.show();
                        break;
                    } else {
                        new v10(context2, z6cVar, j2, g55Var.d, g85Var).show();
                        break;
                    }
                }
                break;
            case 2:
                bh5 bh5Var = (bh5) obj5;
                cxc cxcVar = (cxc) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null || !(bool instanceof TLRPC.TL_boolTrue)) {
                    cxcVar.a(bh5.z(tL_error, "submitResponse"));
                    break;
                } else {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j4 = this.d;
                    int i4 = this.c;
                    if (!optBoolean) {
                        bh5Var.d(i4, j4, cxcVar);
                        break;
                    } else {
                        TLMethod_wallet_tonConnectCloseSession tLMethod_wallet_tonConnectCloseSession = new TLMethod_wallet_tonConnectCloseSession();
                        tLMethod_wallet_tonConnectCloseSession.session_id = j4;
                        bh5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectCloseSession, new oc((byte) 0), new qg5(bh5Var, cxcVar, j4, i4, (byte) 1));
                        break;
                    }
                }
                break;
            case 3:
                rg9 rg9Var = (rg9) obj5;
                qg9 qg9Var = (qg9) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (rg9Var.x == ((int[]) obj4)[0]) {
                    rg9Var.x = 0;
                }
                if (qg9Var != null && rg9.h(i).get(j) == qg9Var) {
                    if (tL_error2 == null) {
                        qg9Var.b = SystemClock.elapsedRealtime();
                    } else {
                        rg9.h(i).remove(j);
                    }
                }
                if (tL_error2 != null) {
                    rk4.d("QrShare: setShareTheme " + tL_error2.text);
                    if (!rg9Var.I) {
                        bh9 bh9Var = rg9Var.b;
                        bh9Var.getClass();
                        bh9Var.d1(R.drawable.msg_warning, uo6.M0(2131751028, null), null);
                        break;
                    }
                }
                break;
            default:
                String str2 = (String) obj5;
                String str3 = (String) obj4;
                String str4 = (String) obj3;
                TLObject tLObject = (TLObject) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                HashMap hashMap = gwc.b;
                hashMap.remove(str2);
                int i5 = this.c;
                long e = gwc.e(i5, str3);
                long j5 = this.d;
                if (e == j5) {
                    if (!(tLObject instanceof TL_fragment.TL_assignUsernameResultAssigned)) {
                        if (tL_error3 != null && (str = tL_error3.text) != null && str.startsWith("FLOOD_WAIT_")) {
                            long intValue = Utilities.z(tL_error3.text).intValue() * 1000;
                            hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + intValue));
                            gwc.f(i5, intValue, str3, 0);
                            break;
                        } else if (tL_error3 != null) {
                            gwc.a(i5, str3);
                            fwc.j(fwc.k(), tL_error3.text);
                            break;
                        }
                    } else {
                        gwc.a(i5, str3);
                        String a0 = uo6.a0(null, null, 2131750428, "@" + str3, str4);
                        WeakReference weakReference = fwc.c;
                        a05 a05Var = weakReference == null ? null : (a05) weakReference.get();
                        if (a05Var == null || !a05Var.isShowing() || a05Var.L || !str3.equalsIgnoreCase(fwc.d) || i5 != yuc.w0) {
                            y50.w(a0, fwc.k(), R.raw.contact_check, 36);
                            break;
                        } else {
                            WeakReference weakReference2 = fwc.e;
                            dwc dwcVar = weakReference2 != null ? (dwc) weakReference2.get() : null;
                            if (dwcVar != null && dwcVar.c == a05Var && dwcVar.l) {
                                dwcVar.n.run();
                            }
                            fwc.i(i5, a05Var, str3, j5, a0);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ ii(bh5 bh5Var, cxc cxcVar, JSONObject jSONObject, long j, int i) {
        this.e = bh5Var;
        this.b = cxcVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public /* synthetic */ ii(rg9 rg9Var, int[] iArr, qg9 qg9Var, int i, long j) {
        this.e = rg9Var;
        this.b = iArr;
        this.f = qg9Var;
        this.c = i;
        this.d = j;
    }

    public /* synthetic */ ii(Context context, z6c z6cVar, int i, long j, g85 g85Var) {
        this.b = context;
        this.e = z6cVar;
        this.c = i;
        this.d = j;
        this.f = g85Var;
    }

    public /* synthetic */ ii(String str, int i, String str2, String str3, long j) {
        this.e = str;
        this.c = i;
        this.b = str2;
        this.d = j;
        this.f = str3;
    }
}
