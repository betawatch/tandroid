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
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fi implements w7f {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ fi(int i, long j, x73 x73Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = x73Var;
    }

    @Override // w7f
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
                x73 x73Var = (x73) obj3;
                Integer num = (Integer) obj;
                pld pldVar = new pld();
                pldVar.peer = gj7.w1(i).n1(j);
                f6c f6cVar = new f6c((byte) 0);
                f6cVar.id = photo.id;
                f6cVar.file_reference = photo.file_reference;
                f6cVar.access_hash = photo.access_hash;
                pldVar.photo_id = f6cVar;
                pldVar.message = "";
                if (num.intValue() == 0) {
                    pldVar.reason = nlc.f;
                } else if (num.intValue() == 1) {
                    pldVar.reason = nlc.h;
                } else if (num.intValue() == 2) {
                    pldVar.reason = nlc.a;
                } else if (num.intValue() == 5) {
                    pldVar.reason = nlc.e;
                } else if (num.intValue() == 3) {
                    pldVar.reason = nlc.c;
                } else if (num.intValue() == 4) {
                    pldVar.reason = nlc.d;
                }
                ConnectionsManager.getInstance(i).sendRequest(pldVar, null);
                new u41(h31.a(context), x73Var).E(x73Var).j();
                break;
            case 1:
                Context context2 = (Context) obj4;
                wie wieVar = (wie) obj5;
                b45 b45Var = (b45) obj3;
                c15 c15Var = (c15) obj;
                if (c15Var != null) {
                    int i2 = this.c;
                    b6f.h(i2);
                    long n = fj3.n(c15Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        v00 v00Var = new v00(context2, i2, c15Var, j2, b45Var);
                        TLObject b2 = n >= 0 ? gj7.w1(i2).b2(Long.valueOf(n)) : gj7.w1(i2).O0(Long.valueOf(-n));
                        TLObject b22 = j2 >= 0 ? gj7.w1(i2).b2(Long.valueOf(j2)) : gj7.w1(i2).O0(Long.valueOf(-j2));
                        LinearLayout j3 = g59.j(context2, 1);
                        j3.addView(new b3b(context2, b2, b22), nqh.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        yv7.i(textView);
                        textView.setText(ki6.M0(2131750185, null));
                        int i3 = aje.d5;
                        rh4.w(textView, i3, wieVar, 1, 20.0f);
                        textView.setGravity(ki6.a0 ? 5 : 3);
                        j3.addView(textView, nqh.d(-2, -2.0f, (ki6.a0 ? 5 : 3) | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        cke.X(textView2, i3, wieVar);
                        textView2.setTextSize(1, 16.0f);
                        g59.q(null, null, 2131750184, new Object[]{fj3.s(n), fj3.s(j2)}, textView2);
                        j3.addView(textView2, nqh.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context2);
                        alertDialog$Builder.n(j3);
                        alertDialog$Builder.j(ki6.M0(2131751694, null), new l0(v00Var, (byte) 25));
                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                        alertDialog$Builder.a.show();
                        break;
                    } else if (c15Var.e.bid_date > 0 && !c15Var.f()) {
                        t00 t00Var = new t00(context2, wieVar, null, c15Var);
                        t00Var.h2 = b45Var;
                        t00Var.show();
                        break;
                    } else {
                        new e10(context2, wieVar, j2, c15Var.d, b45Var).show();
                        break;
                    }
                }
                break;
            case 2:
                sc5 sc5Var = (sc5) obj5;
                d8f d8fVar = (d8f) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null || !emb.d(hqb.b, tLEnumObject)) {
                    d8fVar.a(sc5.z(tL_error, "submitResponse"));
                    break;
                } else {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j4 = this.d;
                    int i4 = this.c;
                    if (!optBoolean) {
                        sc5Var.d(i4, j4, d8fVar);
                        break;
                    } else {
                        jce jceVar = new jce();
                        jceVar.session_id = j4;
                        sc5Var.f.sendRequestTyped(jceVar, new lc((byte) 0), new hc5(sc5Var, d8fVar, j4, i4, (byte) 1));
                        break;
                    }
                }
                break;
            case 3:
                m89 m89Var = (m89) obj5;
                l89 l89Var = (l89) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (m89Var.x == ((int[]) obj4)[0]) {
                    m89Var.x = 0;
                }
                if (l89Var != null && m89.h(i).get(j) == l89Var) {
                    if (tL_error2 == null) {
                        l89Var.b = SystemClock.elapsedRealtime();
                    } else {
                        m89.h(i).remove(j);
                    }
                }
                if (tL_error2 != null) {
                    tg4.d("QrShare: setShareTheme " + tL_error2.text);
                    if (!m89Var.I) {
                        w89 w89Var = m89Var.b;
                        w89Var.getClass();
                        w89Var.d1(R.drawable.msg_warning, ki6.M0(2131751028, null), null);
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
                HashMap hashMap = h7f.b;
                hashMap.remove(str2);
                int i5 = this.c;
                long e = h7f.e(i5, str3);
                long j5 = this.d;
                if (e == j5) {
                    if (!(tLObject instanceof h8d)) {
                        if (tL_error3 != null && (str = tL_error3.text) != null && str.startsWith("FLOOD_WAIT_")) {
                            long intValue = Utilities.A(tL_error3.text).intValue() * 1000;
                            hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + intValue));
                            h7f.f(i5, intValue, str3, 0);
                            break;
                        } else if (tL_error3 != null) {
                            h7f.a(i5, str3);
                            f7f.j(f7f.k(), tL_error3.text);
                            break;
                        }
                    } else {
                        h7f.a(i5, str3);
                        String a0 = ki6.a0(null, null, 2131750428, "@" + str3, str4);
                        WeakReference weakReference = f7f.c;
                        wv4 wv4Var = weakReference == null ? null : (wv4) weakReference.get();
                        if (wv4Var == null || !wv4Var.isShowing() || wv4Var.L || !str3.equalsIgnoreCase(f7f.d) || i5 != b6f.w0) {
                            h50.w(a0, f7f.k(), R.raw.contact_check, 36);
                            break;
                        } else {
                            WeakReference weakReference2 = f7f.e;
                            d7f d7fVar = weakReference2 != null ? (d7f) weakReference2.get() : null;
                            if (d7fVar != null && d7fVar.c == wv4Var && d7fVar.l) {
                                d7fVar.n.run();
                            }
                            f7f.i(i5, wv4Var, str3, j5, a0);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ fi(sc5 sc5Var, d8f d8fVar, JSONObject jSONObject, long j, int i) {
        this.e = sc5Var;
        this.b = d8fVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public /* synthetic */ fi(m89 m89Var, int[] iArr, l89 l89Var, int i, long j) {
        this.e = m89Var;
        this.b = iArr;
        this.f = l89Var;
        this.c = i;
        this.d = j;
    }

    public /* synthetic */ fi(Context context, wie wieVar, int i, long j, b45 b45Var) {
        this.b = context;
        this.e = wieVar;
        this.c = i;
        this.d = j;
        this.f = b45Var;
    }

    public /* synthetic */ fi(String str, int i, String str2, String str3, long j) {
        this.e = str;
        this.c = i;
        this.b = str2;
        this.d = j;
        this.f = str3;
    }
}
