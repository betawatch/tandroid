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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ii implements dyc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ii(int i, long j, cb3 cb3Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = cb3Var;
    }

    @Override // dyc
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
                cb3 cb3Var = (cb3) obj3;
                Integer num = (Integer) obj;
                TLMethod_account_reportProfilePhoto tLMethod_account_reportProfilePhoto = new TLMethod_account_reportProfilePhoto();
                tLMethod_account_reportProfilePhoto.peer = pq7.v1(i).m1(j);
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
                new d61(p41.a(context), cb3Var).E(cb3Var).j();
                break;
            case 1:
                Context context2 = (Context) obj4;
                h8c h8cVar = (h8c) obj5;
                i85 i85Var = (i85) obj3;
                i55 i55Var = (i55) obj;
                if (i55Var != null) {
                    int i2 = this.c;
                    hwc.h(i2);
                    long n = km3.n(i55Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        m10 m10Var = new m10(context2, i2, i55Var, j2, i85Var);
                        TLObject a2 = n >= 0 ? pq7.v1(i2).a2(Long.valueOf(n)) : pq7.v1(i2).N0(Long.valueOf(-n));
                        TLObject a22 = j2 >= 0 ? pq7.v1(i2).a2(Long.valueOf(j2)) : pq7.v1(i2).N0(Long.valueOf(-j2));
                        LinearLayout j3 = dg9.j(context2, 1);
                        j3.addView(new leb(context2, a2, a22), mgf.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        j38.i(textView);
                        textView.setText(xo6.M0(2131750186, null));
                        int i3 = l8c.d5;
                        rl4.w(textView, i3, h8cVar, 1, 20.0f);
                        textView.setGravity(xo6.a0 ? 5 : 3);
                        j3.addView(textView, mgf.d(-2, -2.0f, (xo6.a0 ? 5 : 3) | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        n9c.X(textView2, i3, h8cVar);
                        textView2.setTextSize(1, 16.0f);
                        dg9.r(null, null, 2131750185, new Object[]{km3.s(n), km3.s(j2)}, textView2);
                        j3.addView(textView2, mgf.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context2);
                        alertDialog$Builder.n(j3);
                        alertDialog$Builder.j(xo6.M0(2131751694, null), new l0(m10Var, (byte) 25));
                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                        alertDialog$Builder.a.show();
                        break;
                    } else if (i55Var.e.bid_date > 0 && !i55Var.f()) {
                        k10 k10Var = new k10(context2, h8cVar, null, i55Var);
                        k10Var.h2 = i85Var;
                        k10Var.show();
                        break;
                    } else {
                        new v10(context2, h8cVar, j2, i55Var.d, i85Var).show();
                        break;
                    }
                }
                break;
            case 2:
                fh5 fh5Var = (fh5) obj5;
                kyc kycVar = (kyc) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null || !(bool instanceof TLRPC.TL_boolTrue)) {
                    kycVar.a(fh5.z(tL_error, "submitResponse"));
                    break;
                } else {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j4 = this.d;
                    int i4 = this.c;
                    if (!optBoolean) {
                        fh5Var.d(i4, j4, kycVar);
                        break;
                    } else {
                        TLMethod_wallet_tonConnectCloseSession tLMethod_wallet_tonConnectCloseSession = new TLMethod_wallet_tonConnectCloseSession();
                        tLMethod_wallet_tonConnectCloseSession.session_id = j4;
                        fh5Var.f.sendRequestTyped(tLMethod_wallet_tonConnectCloseSession, new oc((byte) 0), new ug5(fh5Var, kycVar, j4, i4, (byte) 1));
                        break;
                    }
                }
                break;
            case 3:
                qh9 qh9Var = (qh9) obj5;
                ph9 ph9Var = (ph9) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (qh9Var.x == ((int[]) obj4)[0]) {
                    qh9Var.x = 0;
                }
                if (ph9Var != null && qh9.h(i).get(j) == ph9Var) {
                    if (tL_error2 == null) {
                        ph9Var.b = SystemClock.elapsedRealtime();
                    } else {
                        qh9.h(i).remove(j);
                    }
                }
                if (tL_error2 != null) {
                    tk4.d("QrShare: setShareTheme " + tL_error2.text);
                    if (!qh9Var.I) {
                        bi9 bi9Var = qh9Var.b;
                        bi9Var.getClass();
                        bi9Var.d1(R.drawable.msg_warning, xo6.M0(2131751028, null), null);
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
                HashMap hashMap = oxc.b;
                hashMap.remove(str2);
                int i5 = this.c;
                long e = oxc.e(i5, str3);
                long j5 = this.d;
                if (e == j5) {
                    if (!(tLObject instanceof TL_fragment.TL_assignUsernameResultAssigned)) {
                        if (tL_error3 != null && (str = tL_error3.text) != null && str.startsWith("FLOOD_WAIT_")) {
                            long intValue = Utilities.z(tL_error3.text).intValue() * 1000;
                            hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + intValue));
                            oxc.f(i5, intValue, str3, 0);
                            break;
                        } else if (tL_error3 != null) {
                            oxc.a(i5, str3);
                            nxc.j(nxc.k(), tL_error3.text);
                            break;
                        }
                    } else {
                        oxc.a(i5, str3);
                        String a0 = xo6.a0(null, null, 2131750428, "@" + str3, str4);
                        WeakReference weakReference = nxc.c;
                        c05 c05Var = weakReference == null ? null : (c05) weakReference.get();
                        if (c05Var == null || !c05Var.isShowing() || c05Var.L || !str3.equalsIgnoreCase(nxc.d) || i5 != hwc.w0) {
                            y50.w(a0, nxc.k(), R.raw.contact_check, 36);
                            break;
                        } else {
                            WeakReference weakReference2 = nxc.e;
                            lxc lxcVar = weakReference2 != null ? (lxc) weakReference2.get() : null;
                            if (lxcVar != null && lxcVar.c == c05Var && lxcVar.l) {
                                lxcVar.n.run();
                            }
                            nxc.i(i5, c05Var, str3, j5, a0);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ ii(fh5 fh5Var, kyc kycVar, JSONObject jSONObject, long j, int i) {
        this.e = fh5Var;
        this.b = kycVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public /* synthetic */ ii(qh9 qh9Var, int[] iArr, ph9 ph9Var, int i, long j) {
        this.e = qh9Var;
        this.b = iArr;
        this.f = ph9Var;
        this.c = i;
        this.d = j;
    }

    public /* synthetic */ ii(Context context, h8c h8cVar, int i, long j, i85 i85Var) {
        this.b = context;
        this.e = h8cVar;
        this.c = i;
        this.d = j;
        this.f = i85Var;
    }

    public /* synthetic */ ii(String str, int i, String str2, String str3, long j) {
        this.e = str;
        this.c = i;
        this.b = str2;
        this.d = j;
        this.f = str3;
    }
}
