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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ii implements rjf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ii(int i, long j, j63 j63Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = j63Var;
    }

    @Override // rjf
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
                j63 j63Var = (j63) obj3;
                Integer num = (Integer) obj;
                mxd mxdVar = new mxd();
                mxdVar.peer = gg7.w1(i).n1(j);
                x4c x4cVar = new x4c((byte) 0);
                x4cVar.id = photo.id;
                x4cVar.file_reference = photo.file_reference;
                x4cVar.access_hash = photo.access_hash;
                mxdVar.photo_id = x4cVar;
                mxdVar.message = "";
                if (num.intValue() == 0) {
                    mxdVar.reason = irc.f;
                } else if (num.intValue() == 1) {
                    mxdVar.reason = irc.h;
                } else if (num.intValue() == 2) {
                    mxdVar.reason = irc.a;
                } else if (num.intValue() == 5) {
                    mxdVar.reason = irc.e;
                } else if (num.intValue() == 3) {
                    mxdVar.reason = irc.c;
                } else if (num.intValue() == 4) {
                    mxdVar.reason = irc.d;
                }
                ConnectionsManager.getInstance(i).sendRequest(mxdVar, null);
                new j41(w21.a(context), j63Var).E(j63Var).j();
                break;
            case 1:
                Context context2 = (Context) obj4;
                wue wueVar = (wue) obj5;
                k15 k15Var = (k15) obj3;
                ny4 ny4Var = (ny4) obj;
                if (ny4Var != null) {
                    int i2 = this.c;
                    zhf.h(i2);
                    long n = nth.n(ny4Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        t00 t00Var = new t00(context2, i2, ny4Var, j2, k15Var);
                        TLObject b22 = n >= 0 ? gg7.w1(i2).b2(Long.valueOf(n)) : gg7.w1(i2).O0(Long.valueOf(-n));
                        TLObject b23 = j2 >= 0 ? gg7.w1(i2).b2(Long.valueOf(j2)) : gg7.w1(i2).O0(Long.valueOf(-j2));
                        LinearLayout j3 = dd8.j(context2, 1);
                        j3.addView(new yxa(context2, b22, b23), g2i.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        ws7.i(textView);
                        textView.setText(rf6.M0(2131750185, null));
                        int i3 = ave.d5;
                        of4.x(textView, i3, wueVar, 1, 20.0f);
                        textView.setGravity(rf6.a0 ? 5 : 3);
                        j3.addView(textView, g2i.d(-2, -2.0f, (rf6.a0 ? 5 : 3) | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        bwe.X(textView2, i3, wueVar);
                        textView2.setTextSize(1, 16.0f);
                        dd8.p(null, null, 2131750184, new Object[]{nth.s(n), nth.s(j2)}, textView2);
                        j3.addView(textView2, g2i.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context2);
                        alertDialog$Builder.n(j3);
                        alertDialog$Builder.j(rf6.M0(2131751694, null), new l0(t00Var, (byte) 25));
                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                        alertDialog$Builder.a.show();
                        break;
                    } else if (ny4Var.e.bid_date > 0 && !ny4Var.f()) {
                        p00 p00Var = new p00(context2, wueVar, null, ny4Var);
                        p00Var.h2 = k15Var;
                        p00Var.show();
                        break;
                    } else {
                        new a10(context2, wueVar, j2, ny4Var.d, k15Var).show();
                        break;
                    }
                }
                break;
            case 2:
                aa5 aa5Var = (aa5) obj5;
                yjf yjfVar = (yjf) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                jxb jxbVar = (jxb) obj2;
                if (jxbVar != null || !loa.d(flb.b, tLEnumObject)) {
                    yjfVar.a(aa5.z(jxbVar, "submitResponse"));
                    break;
                } else {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j4 = this.d;
                    int i4 = this.c;
                    if (!optBoolean) {
                        aa5Var.d(i4, j4, yjfVar);
                        break;
                    } else {
                        goe goeVar = new goe();
                        goeVar.session_id = j4;
                        aa5Var.f.sendRequestTyped(goeVar, new mc(b2), new p95(aa5Var, yjfVar, j4, i4, (byte) 1));
                        break;
                    }
                }
                break;
            case 3:
                x49 x49Var = (x49) obj5;
                w49 w49Var = (w49) obj3;
                jxb jxbVar2 = (jxb) obj2;
                if (x49Var.x == ((int[]) obj4)[0]) {
                    x49Var.x = 0;
                }
                if (w49Var != null && x49.h(i).get(j) == w49Var) {
                    if (jxbVar2 == null) {
                        w49Var.b = SystemClock.elapsedRealtime();
                    } else {
                        x49.h(i).remove(j);
                    }
                }
                if (jxbVar2 != null) {
                    qe4.d("QrShare: setShareTheme " + jxbVar2.text);
                    if (!x49Var.I) {
                        h59 h59Var = x49Var.b;
                        h59Var.getClass();
                        h59Var.d1(R.drawable.msg_warning, rf6.M0(2131751028, null), null);
                        break;
                    }
                }
                break;
            default:
                String str2 = (String) obj5;
                String str3 = (String) obj4;
                String str4 = (String) obj3;
                TLObject tLObject = (TLObject) obj;
                jxb jxbVar3 = (jxb) obj2;
                HashMap hashMap = cjf.b;
                hashMap.remove(str2);
                int i5 = this.c;
                long e = cjf.e(i5, str3);
                long j5 = this.d;
                if (e == j5) {
                    if (!(tLObject instanceof ejd)) {
                        if (jxbVar3 != null && (str = jxbVar3.text) != null && str.startsWith("FLOOD_WAIT_")) {
                            long intValue = Utilities.A(jxbVar3.text).intValue() * 1000;
                            hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + intValue));
                            cjf.f(i5, intValue, str3, 0);
                            break;
                        } else if (jxbVar3 != null) {
                            cjf.a(i5, str3);
                            bjf.j(bjf.k(), jxbVar3.text);
                            break;
                        }
                    } else {
                        cjf.a(i5, str3);
                        String a0 = rf6.a0(null, null, 2131750428, "@" + str3, str4);
                        WeakReference weakReference = bjf.c;
                        jt4 jt4Var = weakReference == null ? null : (jt4) weakReference.get();
                        if (jt4Var == null || !jt4Var.isShowing() || jt4Var.L || !str3.equalsIgnoreCase(bjf.d) || i5 != zhf.w0) {
                            c50.w(a0, bjf.k(), R.raw.contact_check, 36);
                            break;
                        } else {
                            WeakReference weakReference2 = bjf.e;
                            zif zifVar = weakReference2 != null ? (zif) weakReference2.get() : null;
                            if (zifVar != null && zifVar.c == jt4Var && zifVar.l) {
                                zifVar.n.run();
                            }
                            bjf.i(i5, jt4Var, str3, j5, a0);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ ii(aa5 aa5Var, yjf yjfVar, JSONObject jSONObject, long j, int i) {
        this.e = aa5Var;
        this.b = yjfVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public /* synthetic */ ii(x49 x49Var, int[] iArr, w49 w49Var, int i, long j) {
        this.e = x49Var;
        this.b = iArr;
        this.f = w49Var;
        this.c = i;
        this.d = j;
    }

    public /* synthetic */ ii(Context context, wue wueVar, int i, long j, k15 k15Var) {
        this.b = context;
        this.e = wueVar;
        this.c = i;
        this.d = j;
        this.f = k15Var;
    }

    public /* synthetic */ ii(String str, int i, String str2, String str3, long j) {
        this.e = str;
        this.c = i;
        this.b = str2;
        this.d = j;
        this.f = str3;
    }
}
