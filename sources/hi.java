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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi implements xfe {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ hi(int i, long j, ta3 ta3Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = ta3Var;
    }

    @Override // xfe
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
                ta3 ta3Var = (ta3) obj3;
                Integer num = (Integer) obj;
                csc cscVar = new csc();
                cscVar.peer = wp7.w1(i).n1(j);
                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                tL_inputPhoto.id = photo.id;
                tL_inputPhoto.file_reference = photo.file_reference;
                tL_inputPhoto.access_hash = photo.access_hash;
                cscVar.photo_id = tL_inputPhoto;
                cscVar.message = "";
                if (num.intValue() == 0) {
                    cscVar.reason = e6c.f;
                } else if (num.intValue() == 1) {
                    cscVar.reason = e6c.h;
                } else if (num.intValue() == 2) {
                    cscVar.reason = e6c.a;
                } else if (num.intValue() == 5) {
                    cscVar.reason = e6c.e;
                } else if (num.intValue() == 3) {
                    cscVar.reason = e6c.c;
                } else if (num.intValue() == 4) {
                    cscVar.reason = e6c.d;
                }
                ConnectionsManager.getInstance(i).sendRequest(cscVar, null);
                new w51(i41.a(context), ta3Var).E(ta3Var).j();
                break;
            case 1:
                Context context2 = (Context) obj4;
                bqd bqdVar = (bqd) obj5;
                c85 c85Var = (c85) obj3;
                c55 c55Var = (c55) obj;
                if (c55Var != null) {
                    int i2 = this.c;
                    aee.h(i2);
                    long n = cm3.n(c55Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        k10 k10Var = new k10(context2, i2, c55Var, j2, c85Var);
                        TLObject b22 = n >= 0 ? wp7.w1(i2).b2(Long.valueOf(n)) : wp7.w1(i2).O0(Long.valueOf(-n));
                        TLObject b23 = j2 >= 0 ? wp7.w1(i2).b2(Long.valueOf(j2)) : wp7.w1(i2).O0(Long.valueOf(-j2));
                        LinearLayout j3 = dd9.j(context2, 1);
                        j3.addView(new gdb(context2, b22, b23), hyg.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        q28.i(textView);
                        textView.setText(oo6.M0(2131750185, null));
                        int i3 = fqd.d5;
                        jl4.w(textView, i3, bqdVar, 1, 20.0f);
                        textView.setGravity(oo6.a0 ? 5 : 3);
                        j3.addView(textView, hyg.d(-2, -2.0f, (oo6.a0 ? 5 : 3) | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        hrd.X(textView2, i3, bqdVar);
                        textView2.setTextSize(1, 16.0f);
                        dd9.q(null, null, 2131750184, new Object[]{cm3.s(n), cm3.s(j2)}, textView2);
                        j3.addView(textView2, hyg.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar, context2);
                        alertDialog$Builder.n(j3);
                        alertDialog$Builder.j(oo6.M0(2131751694, null), new l0(k10Var, (byte) 25));
                        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                        alertDialog$Builder.a.show();
                        break;
                    } else if (c55Var.e.bid_date > 0 && !c55Var.f()) {
                        i10 i10Var = new i10(context2, bqdVar, null, c55Var);
                        i10Var.h2 = c85Var;
                        i10Var.show();
                        break;
                    } else {
                        new t10(context2, bqdVar, j2, c55Var.d, c85Var).show();
                        break;
                    }
                }
                break;
            case 2:
                ug5 ug5Var = (ug5) obj5;
                ege egeVar = (ege) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null || !(bool instanceof TLRPC.TL_boolTrue)) {
                    egeVar.a(ug5.z(tL_error, "submitResponse"));
                    break;
                } else {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j4 = this.d;
                    int i4 = this.c;
                    if (!optBoolean) {
                        ug5Var.d(i4, j4, egeVar);
                        break;
                    } else {
                        fjd fjdVar = new fjd();
                        fjdVar.session_id = j4;
                        ug5Var.f.sendRequestTyped(fjdVar, new oc(b2), new kg5(ug5Var, egeVar, j4, i4, (byte) 1));
                        break;
                    }
                }
                break;
            case 3:
                mg9 mg9Var = (mg9) obj5;
                lg9 lg9Var = (lg9) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (mg9Var.x == ((int[]) obj4)[0]) {
                    mg9Var.x = 0;
                }
                if (lg9Var != null && mg9.h(i).get(j) == lg9Var) {
                    if (tL_error2 == null) {
                        lg9Var.b = SystemClock.elapsedRealtime();
                    } else {
                        mg9.h(i).remove(j);
                    }
                }
                if (tL_error2 != null) {
                    lk4.d("QrShare: setShareTheme " + tL_error2.text);
                    if (!mg9Var.I) {
                        wg9 wg9Var = mg9Var.b;
                        wg9Var.getClass();
                        wg9Var.d1(R.drawable.msg_warning, oo6.M0(2131751028, null), null);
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
                HashMap hashMap = ife.b;
                hashMap.remove(str2);
                int i5 = this.c;
                long e = ife.e(i5, str3);
                long j5 = this.d;
                if (e == j5) {
                    if (!(tLObject instanceof ric)) {
                        if (tL_error3 != null && (str = tL_error3.text) != null && str.startsWith("FLOOD_WAIT_")) {
                            long intValue = Utilities.z(tL_error3.text).intValue() * 1000;
                            hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + intValue));
                            ife.f(i5, intValue, str3, 0);
                            break;
                        } else if (tL_error3 != null) {
                            ife.a(i5, str3);
                            gfe.j(gfe.k(), tL_error3.text);
                            break;
                        }
                    } else {
                        ife.a(i5, str3);
                        String a0 = oo6.a0(null, null, 2131750428, "@" + str3, str4);
                        WeakReference weakReference = gfe.c;
                        vz4 vz4Var = weakReference == null ? null : (vz4) weakReference.get();
                        if (vz4Var == null || !vz4Var.isShowing() || vz4Var.L || !str3.equalsIgnoreCase(gfe.d) || i5 != aee.w0) {
                            w50.w(a0, gfe.k(), R.raw.contact_check, 36);
                            break;
                        } else {
                            WeakReference weakReference2 = gfe.e;
                            efe efeVar = weakReference2 != null ? (efe) weakReference2.get() : null;
                            if (efeVar != null && efeVar.c == vz4Var && efeVar.l) {
                                efeVar.n.run();
                            }
                            gfe.i(i5, vz4Var, str3, j5, a0);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ hi(ug5 ug5Var, ege egeVar, JSONObject jSONObject, long j, int i) {
        this.e = ug5Var;
        this.b = egeVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public /* synthetic */ hi(mg9 mg9Var, int[] iArr, lg9 lg9Var, int i, long j) {
        this.e = mg9Var;
        this.b = iArr;
        this.f = lg9Var;
        this.c = i;
        this.d = j;
    }

    public /* synthetic */ hi(Context context, bqd bqdVar, int i, long j, c85 c85Var) {
        this.b = context;
        this.e = bqdVar;
        this.c = i;
        this.d = j;
        this.f = c85Var;
    }

    public /* synthetic */ hi(String str, int i, String str2, String str3, long j) {
        this.e = str;
        this.c = i;
        this.b = str2;
        this.d = j;
        this.f = str3;
    }
}
