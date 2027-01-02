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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ji implements qjf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ji(int i, long j, e53 e53Var, Context context, TLRPC.Photo photo) {
        this.c = i;
        this.d = j;
        this.e = photo;
        this.b = context;
        this.f = e53Var;
    }

    @Override // qjf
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
                e53 e53Var = (e53) obj3;
                Integer num = (Integer) obj;
                rxd rxdVar = new rxd();
                rxdVar.peer = rd7.w1(i).n1(j);
                h3c h3cVar = new h3c((byte) 0);
                h3cVar.id = photo.id;
                h3cVar.file_reference = photo.file_reference;
                h3cVar.access_hash = photo.access_hash;
                rxdVar.photo_id = h3cVar;
                rxdVar.message = "";
                if (num.intValue() == 0) {
                    rxdVar.reason = zqc.f;
                } else if (num.intValue() == 1) {
                    rxdVar.reason = zqc.h;
                } else if (num.intValue() == 2) {
                    rxdVar.reason = zqc.a;
                } else if (num.intValue() == 5) {
                    rxdVar.reason = zqc.e;
                } else if (num.intValue() == 3) {
                    rxdVar.reason = zqc.c;
                } else if (num.intValue() == 4) {
                    rxdVar.reason = zqc.d;
                }
                ConnectionsManager.getInstance(i).sendRequest(rxdVar, null);
                new d41(r21.a(context), e53Var).E(e53Var).j();
                break;
            case 1:
                Context context2 = (Context) obj4;
                ave aveVar = (ave) obj5;
                oz4 oz4Var = (oz4) obj3;
                tw4 tw4Var = (tw4) obj;
                if (tw4Var != null) {
                    int i2 = this.c;
                    yhf.h(i2);
                    long n = pth.n(tw4Var.e.peer);
                    long j2 = this.d;
                    if (j2 != n && j2 != 0 && n != 0) {
                        s00 s00Var = new s00(context2, i2, tw4Var, j2, oz4Var);
                        TLObject b22 = n >= 0 ? rd7.w1(i2).b2(Long.valueOf(n)) : rd7.w1(i2).O0(Long.valueOf(-n));
                        TLObject b23 = j2 >= 0 ? rd7.w1(i2).b2(Long.valueOf(j2)) : rd7.w1(i2).O0(Long.valueOf(-j2));
                        LinearLayout j3 = s98.j(context2, 1);
                        j3.addView(new ata(context2, b22, b23), f2i.t(-1, -2, 48, 0, -4, 0, 0));
                        TextView textView = new TextView(context2);
                        jq7.i(textView);
                        textView.setText(md6.M0(2131750185, null));
                        int i3 = eve.d5;
                        vd4.x(textView, i3, aveVar, 1, 20.0f);
                        textView.setGravity(md6.a0 ? 5 : 3);
                        j3.addView(textView, f2i.d(-2, -2.0f, (md6.a0 ? 5 : 3) | 48, 24.0f, 19.0f, 24.0f, 2.0f));
                        TextView textView2 = new TextView(context2);
                        fwe.X(textView2, i3, aveVar);
                        textView2.setTextSize(1, 16.0f);
                        s98.p(null, null, 2131750184, new Object[]{pth.s(n), pth.s(j2)}, textView2);
                        j3.addView(textView2, f2i.t(-1, -2, 48, 24, 4, 24, 4));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context2);
                        alertDialog$Builder.n(j3);
                        alertDialog$Builder.j(md6.M0(2131751694, null), new l0(s00Var, (byte) 25));
                        alertDialog$Builder.g(md6.M0(2131752532, null), null);
                        alertDialog$Builder.a.show();
                        break;
                    } else if (tw4Var.e.bid_date > 0 && !tw4Var.f()) {
                        o00 o00Var = new o00(context2, aveVar, null, tw4Var);
                        o00Var.h2 = oz4Var;
                        o00Var.show();
                        break;
                    } else {
                        new z00(context2, aveVar, j2, tw4Var.d, oz4Var).show();
                        break;
                    }
                }
                break;
            case 2:
                e85 e85Var = (e85) obj5;
                xjf xjfVar = (xjf) obj4;
                JSONObject jSONObject = (JSONObject) obj3;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                bvb bvbVar = (bvb) obj2;
                if (bvbVar != null || !dja.b(xfb.b, tLEnumObject)) {
                    xjfVar.a(e85.z(bvbVar, "submitResponse"));
                    break;
                } else {
                    boolean optBoolean = jSONObject.optBoolean("disconnect");
                    long j4 = this.d;
                    int i4 = this.c;
                    if (!optBoolean) {
                        e85Var.d(i4, j4, xjfVar);
                        break;
                    } else {
                        noe noeVar = new noe();
                        noeVar.session_id = j4;
                        e85Var.f.sendRequestTyped(noeVar, new mc(b2), new t75(e85Var, xjfVar, j4, i4, (byte) 1));
                        break;
                    }
                }
                break;
            case 3:
                l19 l19Var = (l19) obj5;
                k19 k19Var = (k19) obj3;
                bvb bvbVar2 = (bvb) obj2;
                if (l19Var.x == ((int[]) obj4)[0]) {
                    l19Var.x = 0;
                }
                if (k19Var != null && l19.h(i).get(j) == k19Var) {
                    if (bvbVar2 == null) {
                        k19Var.b = SystemClock.elapsedRealtime();
                    } else {
                        l19.h(i).remove(j);
                    }
                }
                if (bvbVar2 != null) {
                    xc4.d("QrShare: setShareTheme " + bvbVar2.text);
                    if (!l19Var.I) {
                        v19 v19Var = l19Var.b;
                        v19Var.getClass();
                        v19Var.d1(R.drawable.msg_warning, md6.M0(2131751028, null), null);
                        break;
                    }
                }
                break;
            default:
                String str2 = (String) obj5;
                String str3 = (String) obj4;
                String str4 = (String) obj3;
                TLObject tLObject = (TLObject) obj;
                bvb bvbVar3 = (bvb) obj2;
                HashMap hashMap = bjf.b;
                hashMap.remove(str2);
                int i5 = this.c;
                long e = bjf.e(i5, str3);
                long j5 = this.d;
                if (e == j5) {
                    if (!(tLObject instanceof ijd)) {
                        if (bvbVar3 != null && (str = bvbVar3.text) != null && str.startsWith("FLOOD_WAIT_")) {
                            long intValue = Utilities.A(bvbVar3.text).intValue() * 1000;
                            hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + intValue));
                            bjf.f(i5, intValue, str3, 0);
                            break;
                        } else if (bvbVar3 != null) {
                            bjf.a(i5, str3);
                            ajf.j(ajf.k(), bvbVar3.text);
                            break;
                        }
                    } else {
                        bjf.a(i5, str3);
                        String a0 = md6.a0(null, null, 2131750428, "@" + str3, str4);
                        WeakReference weakReference = ajf.c;
                        pr4 pr4Var = weakReference == null ? null : (pr4) weakReference.get();
                        if (pr4Var == null || !pr4Var.isShowing() || pr4Var.L || !str3.equalsIgnoreCase(ajf.d) || i5 != yhf.w0) {
                            b50.w(a0, ajf.k(), R.raw.contact_check, 36);
                            break;
                        } else {
                            WeakReference weakReference2 = ajf.e;
                            yif yifVar = weakReference2 != null ? (yif) weakReference2.get() : null;
                            if (yifVar != null && yifVar.c == pr4Var && yifVar.l) {
                                yifVar.n.run();
                            }
                            ajf.i(i5, pr4Var, str3, j5, a0);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ ji(e85 e85Var, xjf xjfVar, JSONObject jSONObject, long j, int i) {
        this.e = e85Var;
        this.b = xjfVar;
        this.f = jSONObject;
        this.d = j;
        this.c = i;
    }

    public /* synthetic */ ji(l19 l19Var, int[] iArr, k19 k19Var, int i, long j) {
        this.e = l19Var;
        this.b = iArr;
        this.f = k19Var;
        this.c = i;
        this.d = j;
    }

    public /* synthetic */ ji(Context context, ave aveVar, int i, long j, oz4 oz4Var) {
        this.b = context;
        this.e = aveVar;
        this.c = i;
        this.d = j;
        this.f = oz4Var;
    }

    public /* synthetic */ ji(String str, int i, String str2, String str3, long j) {
        this.e = str;
        this.c = i;
        this.b = str2;
        this.d = j;
        this.f = str3;
    }
}
