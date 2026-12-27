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
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi implements jhe {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ hi(int i, long j, ua3 ua3Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = ua3Var;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        String str;
        byte b = this.a;
        long j = this.d;
        int i = this.c;
        Object obj3 = this.f;
        Object obj4 = this.b;
        Object obj5 = this.e;
        byte b2 = 0;
        switch (b) {
            case 0:
                TLRPC.Photo photo = (TLRPC.Photo) obj5;
                Context context = (Context) obj4;
                ua3 ua3Var = (ua3) obj3;
                Integer num = (Integer) obj;
                ktc ktcVar = new ktc();
                ktcVar.peer = kq7.w1(i).n1(j);
                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                tL_inputPhoto.id = photo.id;
                tL_inputPhoto.file_reference = photo.file_reference;
                tL_inputPhoto.access_hash = photo.access_hash;
                ktcVar.photo_id = tL_inputPhoto;
                ktcVar.message = "";
                if (num.intValue() == 0) {
                    ktcVar.reason = m7c.f;
                } else if (num.intValue() == 1) {
                    ktcVar.reason = m7c.h;
                } else if (num.intValue() == 2) {
                    ktcVar.reason = m7c.a;
                } else if (num.intValue() == 5) {
                    ktcVar.reason = m7c.e;
                } else if (num.intValue() == 3) {
                    ktcVar.reason = m7c.c;
                } else if (num.intValue() == 4) {
                    ktcVar.reason = m7c.d;
                }
                ConnectionsManager.getInstance(i).sendRequest(ktcVar, null);
                new x51(j41.a(context), ua3Var).E(ua3Var).j();
                break;
            case 1:
                Context context2 = (Context) obj4;
                krd krdVar = (krd) obj5;
                d85 d85Var = (d85) obj3;
                d55 d55Var = (d55) obj;
                if (d55Var != null) {
                    int i2 = this.c;
                    mfe.h(i2);
                    long n = dm3.n(d55Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        k10 k10Var = new k10(context2, i2, d55Var, j2, d85Var);
                        TLObject b22 = n >= 0 ? kq7.w1(i2).b2(Long.valueOf(n)) : kq7.w1(i2).O0(Long.valueOf(-n));
                        TLObject b23 = j2 >= 0 ? kq7.w1(i2).b2(Long.valueOf(j2)) : kq7.w1(i2).O0(Long.valueOf(-j2));
                        LinearLayout j3 = de9.j(context2, 1);
                        j3.addView(new feb(context2, b22, b23), tzg.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        e38.i(textView);
                        textView.setText(qo6.M0(2131750185, null));
                        int i3 = ord.d5;
                        kl4.w(textView, i3, krdVar, 1, 20.0f);
                        textView.setGravity(qo6.a0 ? 5 : 3);
                        j3.addView(textView, tzg.d(-2, -2.0f, (qo6.a0 ? 5 : 3) | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        qsd.X(textView2, i3, krdVar);
                        textView2.setTextSize(1, 16.0f);
                        de9.q(null, null, 2131750184, new Object[]{dm3.s(n), dm3.s(j2)}, textView2);
                        j3.addView(textView2, tzg.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context2);
                        alertDialog$Builder.n(j3);
                        alertDialog$Builder.j(qo6.M0(2131751694, null), new l0(k10Var, (byte) 25));
                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                        alertDialog$Builder.a.show();
                        break;
                    } else if (d55Var.e.bid_date > 0 && !d55Var.f()) {
                        i10 i10Var = new i10(context2, krdVar, null, d55Var);
                        i10Var.h2 = d85Var;
                        i10Var.show();
                        break;
                    } else {
                        new t10(context2, krdVar, j2, d55Var.d, d85Var).show();
                        break;
                    }
                }
                break;
            case 2:
                wg5 wg5Var = (wg5) obj5;
                qhe qheVar = (qhe) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null || !(bool instanceof TLRPC.TL_boolTrue)) {
                    qheVar.a(wg5.z(tL_error, "submitResponse"));
                    break;
                } else {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j4 = this.d;
                    int i4 = this.c;
                    if (!optBoolean) {
                        wg5Var.d(i4, j4, qheVar);
                        break;
                    } else {
                        pkd pkdVar = new pkd();
                        pkdVar.session_id = j4;
                        wg5Var.f.sendRequestTyped(pkdVar, new oc(b2), new mg5(wg5Var, qheVar, j4, i4, (byte) 1));
                        break;
                    }
                }
                break;
            case 3:
                lh9 lh9Var = (lh9) obj5;
                kh9 kh9Var = (kh9) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (lh9Var.x == ((int[]) obj4)[0]) {
                    lh9Var.x = 0;
                }
                if (kh9Var != null && lh9.h(i).get(j) == kh9Var) {
                    if (tL_error2 == null) {
                        kh9Var.b = SystemClock.elapsedRealtime();
                    } else {
                        lh9.h(i).remove(j);
                    }
                }
                if (tL_error2 != null) {
                    mk4.d("QrShare: setShareTheme " + tL_error2.text);
                    if (!lh9Var.I) {
                        vh9 vh9Var = lh9Var.b;
                        vh9Var.getClass();
                        vh9Var.d1(R.drawable.msg_warning, qo6.M0(2131751028, null), null);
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
                HashMap hashMap = uge.b;
                hashMap.remove(str2);
                int i5 = this.c;
                long e = uge.e(i5, str3);
                long j5 = this.d;
                if (e == j5) {
                    if (!(tLObject instanceof zjc)) {
                        if (tL_error3 != null && (str = tL_error3.text) != null && str.startsWith("FLOOD_WAIT_")) {
                            long intValue = Utilities.z(tL_error3.text).intValue() * 1000;
                            hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + intValue));
                            uge.f(i5, intValue, str3, 0);
                            break;
                        } else if (tL_error3 != null) {
                            uge.a(i5, str3);
                            tge.j(tge.k(), tL_error3.text);
                            break;
                        }
                    } else {
                        uge.a(i5, str3);
                        String a0 = qo6.a0(null, null, 2131750428, "@" + str3, str4);
                        WeakReference weakReference = tge.c;
                        wz4 wz4Var = weakReference == null ? null : (wz4) weakReference.get();
                        if (wz4Var == null || !wz4Var.isShowing() || wz4Var.L || !str3.equalsIgnoreCase(tge.d) || i5 != mfe.w0) {
                            w50.w(a0, tge.k(), R.raw.contact_check, 36);
                            break;
                        } else {
                            WeakReference weakReference2 = tge.e;
                            rge rgeVar = weakReference2 != null ? (rge) weakReference2.get() : null;
                            if (rgeVar != null && rgeVar.c == wz4Var && rgeVar.l) {
                                rgeVar.n.run();
                            }
                            tge.i(i5, wz4Var, str3, j5, a0);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ hi(wg5 wg5Var, qhe qheVar, JSONObject jSONObject, long j, int i) {
        this.e = wg5Var;
        this.b = qheVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public /* synthetic */ hi(lh9 lh9Var, int[] iArr, kh9 kh9Var, int i, long j) {
        this.e = lh9Var;
        this.b = iArr;
        this.f = kh9Var;
        this.c = i;
        this.d = j;
    }

    public /* synthetic */ hi(Context context, krd krdVar, int i, long j, d85 d85Var) {
        this.b = context;
        this.e = krdVar;
        this.c = i;
        this.d = j;
        this.f = d85Var;
    }

    public /* synthetic */ hi(String str, int i, String str2, String str3, long j) {
        this.e = str;
        this.c = i;
        this.b = str2;
        this.d = j;
        this.f = str3;
    }
}
