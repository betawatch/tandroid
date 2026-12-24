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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hh implements vpc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ hh(int i, long j, n83 n83Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = n83Var;
    }

    @Override // vpc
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
                n83 n83Var = (n83) obj3;
                Integer num = (Integer) obj;
                TLMethod_account_reportProfilePhoto tLMethod_account_reportProfilePhoto = new TLMethod_account_reportProfilePhoto();
                tLMethod_account_reportProfilePhoto.peer = pk7.u1(i).l1(j);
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
                new j41(u21.a(context), n83Var).E(n83Var).j();
                break;
            case 1:
                Context context2 = (Context) obj4;
                k0c k0cVar = (k0c) obj5;
                g35 g35Var = (g35) obj3;
                h05 h05Var = (h05) obj;
                if (h05Var != null) {
                    int i2 = this.c;
                    znc.h(i2);
                    long n = qi3.n(h05Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        h00 h00Var = new h00(context2, i2, h05Var, j2, g35Var);
                        TLObject Z1 = n >= 0 ? pk7.u1(i2).Z1(Long.valueOf(n)) : pk7.u1(i2).M0(Long.valueOf(-n));
                        TLObject Z12 = j2 >= 0 ? pk7.u1(i2).Z1(Long.valueOf(j2)) : pk7.u1(i2).M0(Long.valueOf(-j2));
                        LinearLayout i3 = nu9.i(context2, 1);
                        i3.addView(new n6b(context2, Z1, Z12), o6f.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        xw7.i(textView);
                        textView.setText(wi6.M0(2131750219, null));
                        int i4 = p0c.d5;
                        xu2.s(textView, i4, k0cVar, 1, 20.0f);
                        textView.setGravity(wi6.a0 ? 5 : 3);
                        i3.addView(textView, o6f.d(-2, -2.0f, (wi6.a0 ? 5 : 3) | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        r1c.X(textView2, i4, k0cVar);
                        textView2.setTextSize(1, 16.0f);
                        nu9.r(null, null, 2131750218, new Object[]{qi3.s(n), qi3.s(j2)}, textView2);
                        i3.addView(textView2, o6f.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, context2);
                        alertDialog$Builder.n(i3);
                        alertDialog$Builder.j(wi6.M0(2131751727, null), new m0(h00Var, (byte) 23));
                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                        alertDialog$Builder.a.show();
                        break;
                    } else if (h05Var.e.bid_date > 0 && !h05Var.f()) {
                        f00 f00Var = new f00(context2, k0cVar, null, h05Var);
                        f00Var.e2 = g35Var;
                        f00Var.show();
                        break;
                    } else {
                        new q00(context2, k0cVar, j2, h05Var.d, g35Var).show();
                        break;
                    }
                }
                break;
            case 2:
                pb5 pb5Var = (pb5) obj5;
                cqc cqcVar = (cqc) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null || !(bool instanceof TLRPC.TL_boolTrue)) {
                    cqcVar.a(pb5.z(tL_error, "submitResponse"));
                    break;
                } else {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j3 = this.d;
                    int i5 = this.c;
                    if (!optBoolean) {
                        pb5Var.d(i5, j3, cqcVar);
                        break;
                    } else {
                        TLMethod_wallet_tonConnectCloseSession tLMethod_wallet_tonConnectCloseSession = new TLMethod_wallet_tonConnectCloseSession();
                        tLMethod_wallet_tonConnectCloseSession.session_id = j3;
                        pb5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectCloseSession, new tc((byte) 0), new eb5(pb5Var, cqcVar, j3, i5, (byte) 1));
                        break;
                    }
                }
                break;
            case 3:
                wa9 wa9Var = (wa9) obj5;
                va9 va9Var = (va9) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (wa9Var.x == ((int[]) obj4)[0]) {
                    wa9Var.x = 0;
                }
                if (va9Var != null && wa9.h(i).get(j) == va9Var) {
                    if (tL_error2 == null) {
                        va9Var.b = SystemClock.elapsedRealtime();
                    } else {
                        wa9.h(i).remove(j);
                    }
                }
                if (tL_error2 != null) {
                    zf4.d("QrShare: setShareTheme " + tL_error2.text);
                    if (!wa9Var.F) {
                        hb9 hb9Var = wa9Var.b;
                        hb9Var.getClass();
                        hb9Var.d1(R.drawable.msg_warning, wi6.M0(2131751061, null), null);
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
                HashMap hashMap = fpc.b;
                hashMap.remove(str2);
                int i6 = this.c;
                long e = fpc.e(i6, str3);
                long j4 = this.d;
                if (e == j4) {
                    if (!(tLObject instanceof TL_fragment.TL_assignUsernameResultAssigned)) {
                        if (tL_error3 != null && (str = tL_error3.text) != null && str.startsWith("FLOOD_WAIT_")) {
                            long intValue = Utilities.z(tL_error3.text).intValue() * 1000;
                            hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + intValue));
                            fpc.f(i6, intValue, str3, 0);
                            break;
                        } else if (tL_error3 != null) {
                            fpc.a(i6, str3);
                            epc.j(epc.k(), tL_error3.text);
                            break;
                        }
                    } else {
                        fpc.a(i6, str3);
                        String a0 = wi6.a0(null, null, 2131750461, "@" + str3, str4);
                        WeakReference weakReference = epc.c;
                        cv4 cv4Var = weakReference == null ? null : (cv4) weakReference.get();
                        if (cv4Var == null || !cv4Var.isShowing() || cv4Var.I || !str3.equalsIgnoreCase(epc.d) || i6 != znc.t0) {
                            o40.w(a0, epc.k(), R.raw.contact_check, 36);
                            break;
                        } else {
                            WeakReference weakReference2 = epc.e;
                            cpc cpcVar = weakReference2 != null ? (cpc) weakReference2.get() : null;
                            if (cpcVar != null && cpcVar.c == cv4Var && cpcVar.l) {
                                cpcVar.n.run();
                            }
                            epc.i(i6, cv4Var, str3, j4, a0);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ hh(pb5 pb5Var, cqc cqcVar, JSONObject jSONObject, long j, int i) {
        this.e = pb5Var;
        this.b = cqcVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public /* synthetic */ hh(wa9 wa9Var, int[] iArr, va9 va9Var, int i, long j) {
        this.e = wa9Var;
        this.b = iArr;
        this.f = va9Var;
        this.c = i;
        this.d = j;
    }

    public /* synthetic */ hh(Context context, k0c k0cVar, int i, long j, g35 g35Var) {
        this.b = context;
        this.e = k0cVar;
        this.c = i;
        this.d = j;
        this.f = g35Var;
    }

    public /* synthetic */ hh(String str, int i, String str2, String str3, long j) {
        this.e = str;
        this.c = i;
        this.b = str2;
        this.d = j;
        this.f = str3;
    }
}
