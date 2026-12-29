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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fi implements nbf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ fi(int i, long j, y73 y73Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = y73Var;
    }

    @Override // nbf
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
                y73 y73Var = (y73) obj3;
                Integer num = (Integer) obj;
                kod kodVar = new kod();
                kodVar.peer = mk7.w1(i).n1(j);
                w8c w8cVar = new w8c((byte) 0);
                w8cVar.id = photo.id;
                w8cVar.file_reference = photo.file_reference;
                w8cVar.access_hash = photo.access_hash;
                kodVar.photo_id = w8cVar;
                kodVar.message = "";
                if (num.intValue() == 0) {
                    kodVar.reason = foc.f;
                } else if (num.intValue() == 1) {
                    kodVar.reason = foc.h;
                } else if (num.intValue() == 2) {
                    kodVar.reason = foc.a;
                } else if (num.intValue() == 5) {
                    kodVar.reason = foc.e;
                } else if (num.intValue() == 3) {
                    kodVar.reason = foc.c;
                } else if (num.intValue() == 4) {
                    kodVar.reason = foc.d;
                }
                ConnectionsManager.getInstance(i).sendRequest(kodVar, null);
                new v41(i31.a(context), y73Var).E(y73Var).j();
                break;
            case 1:
                Context context2 = (Context) obj4;
                ule uleVar = (ule) obj5;
                c45 c45Var = (c45) obj3;
                d15 d15Var = (d15) obj;
                if (d15Var != null) {
                    int i2 = this.c;
                    t9f.h(i2);
                    long n = gj3.n(d15Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        v00 v00Var = new v00(context2, i2, d15Var, j2, c45Var);
                        TLObject b2 = n >= 0 ? mk7.w1(i2).b2(Long.valueOf(n)) : mk7.w1(i2).O0(Long.valueOf(-n));
                        TLObject b22 = j2 >= 0 ? mk7.w1(i2).b2(Long.valueOf(j2)) : mk7.w1(i2).O0(Long.valueOf(-j2));
                        LinearLayout j3 = y69.j(context2, 1);
                        j3.addView(new u4b(context2, b2, b22), euh.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        ex7.i(textView);
                        textView.setText(fj6.M0(2131750185, null));
                        int i3 = yle.d5;
                        sh4.w(textView, i3, uleVar, 1, 20.0f);
                        textView.setGravity(fj6.a0 ? 5 : 3);
                        j3.addView(textView, euh.d(-2, -2.0f, (fj6.a0 ? 5 : 3) | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        ane.X(textView2, i3, uleVar);
                        textView2.setTextSize(1, 16.0f);
                        y69.q(null, null, 2131750184, new Object[]{gj3.s(n), gj3.s(j2)}, textView2);
                        j3.addView(textView2, euh.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context2);
                        alertDialog$Builder.n(j3);
                        alertDialog$Builder.j(fj6.M0(2131751694, null), new l0(v00Var, (byte) 25));
                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                        alertDialog$Builder.a.show();
                        break;
                    } else if (d15Var.e.bid_date > 0 && !d15Var.f()) {
                        t00 t00Var = new t00(context2, uleVar, null, d15Var);
                        t00Var.h2 = c45Var;
                        t00Var.show();
                        break;
                    } else {
                        new e10(context2, uleVar, j2, d15Var.d, c45Var).show();
                        break;
                    }
                }
                break;
            case 2:
                uc5 uc5Var = (uc5) obj5;
                ubf ubfVar = (ubf) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null || !mob.d(psb.b, tLEnumObject)) {
                    ubfVar.a(uc5.z(tL_error, "submitResponse"));
                    break;
                } else {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j4 = this.d;
                    int i4 = this.c;
                    if (!optBoolean) {
                        uc5Var.d(i4, j4, ubfVar);
                        break;
                    } else {
                        ffe ffeVar = new ffe();
                        ffeVar.session_id = j4;
                        uc5Var.f.sendRequestTyped(ffeVar, new lc((byte) 0), new jc5(uc5Var, ubfVar, j4, i4, (byte) 1));
                        break;
                    }
                }
                break;
            case 3:
                fa9 fa9Var = (fa9) obj5;
                ea9 ea9Var = (ea9) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (fa9Var.x == ((int[]) obj4)[0]) {
                    fa9Var.x = 0;
                }
                if (ea9Var != null && fa9.h(i).get(j) == ea9Var) {
                    if (tL_error2 == null) {
                        ea9Var.b = SystemClock.elapsedRealtime();
                    } else {
                        fa9.h(i).remove(j);
                    }
                }
                if (tL_error2 != null) {
                    ug4.d("QrShare: setShareTheme " + tL_error2.text);
                    if (!fa9Var.I) {
                        pa9 pa9Var = fa9Var.b;
                        pa9Var.getClass();
                        pa9Var.d1(R.drawable.msg_warning, fj6.M0(2131751028, null), null);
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
                HashMap hashMap = zaf.b;
                hashMap.remove(str2);
                int i5 = this.c;
                long e = zaf.e(i5, str3);
                long j5 = this.d;
                if (e == j5) {
                    if (!(tLObject instanceof bbd)) {
                        if (tL_error3 != null && (str = tL_error3.text) != null && str.startsWith("FLOOD_WAIT_")) {
                            long intValue = Utilities.A(tL_error3.text).intValue() * 1000;
                            hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + intValue));
                            zaf.f(i5, intValue, str3, 0);
                            break;
                        } else if (tL_error3 != null) {
                            zaf.a(i5, str3);
                            yaf.j(yaf.k(), tL_error3.text);
                            break;
                        }
                    } else {
                        zaf.a(i5, str3);
                        String a0 = fj6.a0(null, null, 2131750428, "@" + str3, str4);
                        WeakReference weakReference = yaf.c;
                        xv4 xv4Var = weakReference == null ? null : (xv4) weakReference.get();
                        if (xv4Var == null || !xv4Var.isShowing() || xv4Var.L || !str3.equalsIgnoreCase(yaf.d) || i5 != t9f.w0) {
                            h50.w(a0, yaf.k(), R.raw.contact_check, 36);
                            break;
                        } else {
                            WeakReference weakReference2 = yaf.e;
                            waf wafVar = weakReference2 != null ? (waf) weakReference2.get() : null;
                            if (wafVar != null && wafVar.c == xv4Var && wafVar.l) {
                                wafVar.n.run();
                            }
                            yaf.i(i5, xv4Var, str3, j5, a0);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ fi(uc5 uc5Var, ubf ubfVar, JSONObject jSONObject, long j, int i) {
        this.e = uc5Var;
        this.b = ubfVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public /* synthetic */ fi(fa9 fa9Var, int[] iArr, ea9 ea9Var, int i, long j) {
        this.e = fa9Var;
        this.b = iArr;
        this.f = ea9Var;
        this.c = i;
        this.d = j;
    }

    public /* synthetic */ fi(Context context, ule uleVar, int i, long j, c45 c45Var) {
        this.b = context;
        this.e = uleVar;
        this.c = i;
        this.d = j;
        this.f = c45Var;
    }

    public /* synthetic */ fi(String str, int i, String str2, String str3, long j) {
        this.e = str;
        this.c = i;
        this.b = str2;
        this.d = j;
        this.f = str3;
    }
}
