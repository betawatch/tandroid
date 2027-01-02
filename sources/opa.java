// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class opa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bta b;

    public /* synthetic */ opa(bta btaVar, byte b) {
        this.a = b;
        this.b = btaVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x01bd, code lost:
    
        if (android.text.TextUtils.isEmpty(r3) == false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01aa, code lost:
    
        if (android.text.TextUtils.isEmpty(r3) == false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01bf, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01f0  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        boolean z;
        dsb b;
        boolean z2;
        dva C;
        a9c a9cVar;
        long j;
        int i2;
        long n;
        long j2;
        long j3;
        String str;
        boolean z3;
        ixc ixcVar;
        int i3;
        long j4;
        zsa zsaVar;
        JSONObject u;
        a9c a9cVar2;
        byte b2 = this.a;
        byte b3 = 14;
        byte b4 = 1;
        bta btaVar = this.b;
        switch (b2) {
            case 0:
                btaVar.m1.B0(((bta) btaVar.S2.d).R2.length - 1);
                break;
            case 1:
                new ln2(btaVar.getContext()).show();
                break;
            case 2:
                e T = LaunchActivity.T();
                btaVar.dismiss();
                if (T != null) {
                    T.presentFragment(new epe());
                    break;
                }
                break;
            case 3:
                btaVar.dismiss();
                break;
            case 4:
                if (btaVar.w3 != null) {
                    long j5 = 0;
                    for (int i4 = 0; i4 < btaVar.w3.invoice.prices.size(); i4++) {
                        j5 += btaVar.w3.invoice.prices.get(i4).amount;
                    }
                    Context context = btaVar.getContext();
                    ArrayList arrayList = btaVar.t3;
                    ave aveVar = btaVar.K0;
                    zsa zsaVar2 = new zsa(context, aveVar);
                    zsaVar2.U1 = arrayList;
                    float f = zsaVar2.v0 / pm.p;
                    LimitPreviewView limitPreviewView = new LimitPreviewView(zsaVar2.getContext(), R.drawable.star, 0, 0, aveVar);
                    zsaVar2.V1 = limitPreviewView;
                    float f2 = 14.0f;
                    limitPreviewView.setTranslationY(-pm.M(14.0f));
                    limitPreviewView.setIconScale(1.8f);
                    LinearLayout.LayoutParams s = f2i.s(-1, -2, 17, f, 20.0f, f, 10.0f);
                    LinearLayout linearLayout = zsaVar2.R1;
                    linearLayout.addView(limitPreviewView, s);
                    zsaVar2.U0(j5);
                    int i5 = eve.A6;
                    TextView b5 = wdi.b(context, 20.0f, i5, true, null);
                    s98.o(b5, 17, null, 2131749734);
                    zsaVar2.setTitle(md6.M0(2131749734, null));
                    linearLayout.addView(b5, f2i.t(-1, -2, 17, 32, 0, 32, 0));
                    TextView b6 = wdi.b(context, 14.0f, i5, false, null);
                    s98.o(b6, 17, null, 2131749735);
                    linearLayout.addView(b6, f2i.t(-1, -2, 17, 32, 10, 32, 10));
                    int currentTime = ConnectionsManager.getInstance(zsaVar2.a).getCurrentTime();
                    rqe rqeVar = new rqe(context, aveVar);
                    int i6 = 0;
                    boolean z4 = false;
                    while (true) {
                        float f3 = f2;
                        if (i6 >= arrayList.size()) {
                            if (!z4) {
                                int size = arrayList.size();
                                int i7 = 0;
                                while (i7 < size) {
                                    Object obj = arrayList.get(i7);
                                    i7++;
                                    ixc ixcVar2 = (ixc) obj;
                                    Date date = new Date(ixcVar2.date * 1000);
                                    rqeVar.g(md6.D0().o0().format(date) + ", " + md6.D0().p0().format(date), oxa.j1(false, "⭐️ ".concat(md6.E((int) ixcVar2.upgrade_stars, ',')), 0.8f, null), null, null);
                                    btaVar = btaVar;
                                }
                            }
                            float f4 = f + f3;
                            linearLayout.addView(rqeVar, f2i.s(-1, -2, 7, f4, 16.0f, f4, 15.0f));
                            TextView b7 = wdi.b(context, 12.0f, eve.s6, false, null);
                            s98.o(b7, 17, null, 2131749737);
                            linearLayout.addView(b7, f2i.t(-1, -2, 17, 32, 0, 32, 15));
                            float f5 = zsaVar2.v0 / pm.p;
                            FrameLayout frameLayout = new FrameLayout(zsaVar2.getContext());
                            zsaVar2.S1 = frameLayout;
                            fwe.h(eve.b5, zsaVar2.K0, frameLayout);
                            View view = new View(zsaVar2.getContext());
                            fwe.h(eve.X6, zsaVar2.K0, view);
                            zsaVar2.S1.addView(view, f2i.a(-1.0f, 1.0f / pm.p, 55));
                            e61 e61Var = new e61(zsaVar2.K0, zsaVar2.getContext(), true);
                            zsaVar2.T1 = e61Var;
                            float f6 = f5 + 16.0f;
                            zsaVar2.S1.addView(e61Var, f2i.d(-1, 48.0f, jq7.D1, f6, 16.0f, f6, 16.0f));
                            zsaVar2.b.addView(zsaVar2.S1, f2i.e(-1, -2, 87));
                            a89 a89Var = zsaVar2.m1;
                            a89Var.setPadding(a89Var.getPaddingLeft(), a89Var.getPaddingTop(), a89Var.getPaddingRight(), pm.M(80.0f) + a89Var.getPaddingBottom());
                            zsaVar2.T1.i(bta.l2(md6.M0(2131743239, null)), false, true);
                            zsaVar2.T1.setOnClickListener(new baa(zsaVar2, (byte) 12));
                            btaVar.n2 = zsaVar2;
                            zsaVar2.show();
                            break;
                        } else {
                            if (currentTime <= ((ixc) arrayList.get(i6)).date || ((i = i6 + 1) < arrayList.size() && currentTime <= ((ixc) arrayList.get(i)).date)) {
                                Date date2 = new Date(r9.date * 1000);
                                rqeVar.g(md6.D0().o0().format(date2) + ", " + md6.D0().p0().format(date2), oxa.j1(false, "⭐️ ".concat(md6.E((int) r9.upgrade_stars, ',')), 0.8f, null), null, null);
                                z4 = true;
                            }
                            i6++;
                            f2 = f3;
                        }
                    }
                }
                break;
            case 5:
                btaVar.dismiss();
                break;
            case 6:
                new gn8((e) new sv0(btaVar, b3), 12, false).show();
                break;
            case 7:
                kv8 kv8Var = btaVar.o3;
                if (kv8Var != null) {
                    kv8Var.run();
                }
                btaVar.dismiss();
                break;
            case 8:
                kv8 kv8Var2 = btaVar.o3;
                if (kv8Var2 != null) {
                    kv8Var2.run();
                }
                btaVar.dismiss();
                break;
            case 9:
                kv8 kv8Var3 = btaVar.o3;
                if (kv8Var3 != null) {
                    kv8Var3.run();
                }
                btaVar.dismiss();
                break;
            case 10:
                new ln2(btaVar.getContext()).show();
                break;
            case 11:
                btaVar.e2.setLoading(false);
                btaVar.E2(0, true, null);
                break;
            case 12:
                bta btaVar2 = this.b;
                e61 e61Var2 = btaVar2.e2;
                if (!e61Var2.U) {
                    i4c u1 = btaVar2.u1();
                    n57 n57Var = btaVar2.E2;
                    if (n57Var == null || (a9cVar = n57Var.k) == null) {
                        btc btcVar = btaVar2.C2;
                        if (btcVar != null) {
                            z = !btcVar.unsaved;
                            b = vci.b(btcVar.gift);
                        }
                    } else {
                        b9c b9cVar = a9cVar.action;
                        if (b9cVar instanceof ccc) {
                            ccc cccVar = (ccc) b9cVar;
                            z = cccVar.saved;
                            b = vci.b(cccVar.gift);
                        } else if (b9cVar instanceof gcc) {
                            gcc gccVar = (gcc) b9cVar;
                            z = gccVar.saved;
                            b = vci.b(gccVar.gift);
                        }
                    }
                    dsb dsbVar = b;
                    e61Var2.setLoading(true);
                    bje bjeVar = new bje();
                    bjeVar.unsave = z;
                    bjeVar.stargift = u1;
                    if (btaVar2.C2 == null || (C = nva.v(btaVar2.a, false).C(btaVar2.R1, false)) == null) {
                        z2 = false;
                    } else {
                        C.n(btaVar2.C2, bjeVar.unsave);
                        z2 = true;
                    }
                    ConnectionsManager.getInstance(btaVar2.a).sendRequest(bjeVar, new d27(btaVar2, z2, dsbVar, z, bjeVar));
                    break;
                }
                break;
            case 13:
                final bta btaVar3 = this.b;
                final long e = yhf.h(btaVar3.a).e();
                final i4c u12 = btaVar3.u1();
                if (u12 != null) {
                    n57 n57Var2 = btaVar3.E2;
                    if (n57Var2 != null) {
                        i2 = n57Var2.k.date;
                        boolean c4 = n57Var2.c4();
                        a9c a9cVar3 = btaVar3.E2.k;
                        if (a9cVar3 != null) {
                            b9c b9cVar2 = a9cVar3.action;
                            if (b9cVar2 instanceof ccc) {
                                ccc cccVar2 = (ccc) b9cVar2;
                                ylc ylcVar = cccVar2.peer;
                                j3 = ylcVar != null ? pth.n(ylcVar) : c4 ? n57.E0(a9cVar3) : e;
                                ylc ylcVar2 = cccVar2.from_id;
                                n = ylcVar2 != null ? pth.n(ylcVar2) : c4 ? e : n57.E0(btaVar3.E2.k);
                                j = 2666000;
                                j2 = cccVar2.convert_stars;
                            }
                        }
                    } else {
                        j = 2666000;
                        btc btcVar2 = btaVar3.C2;
                        if (btcVar2 != null) {
                            i2 = btcVar2.date;
                            n = ((btcVar2.flags & 2) == 0 || btcVar2.name_hidden) ? 2666000L : pth.n(btcVar2.from_id);
                            j2 = btaVar3.C2.convert_stars;
                            j3 = btaVar3.R1;
                        }
                    }
                    final long j6 = j2;
                    final long j7 = j3;
                    int max = Math.max(1, (((int) rd7.w1(btaVar3.a).r4.N3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(btaVar3.a).getCurrentTime() - i2)) / 86400);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, btaVar3.K0, btaVar3.getContext());
                    String M0 = md6.M0(2131750104, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = pm.X2(md6.G(max, "Gift2ConvertText2", (hif.C(n) || n == j) ? md6.M0(2131744363, null) : pth.s(n), md6.H(',', "Gift2ConvertStars", (int) j6)));
                    alertDialog$Builder.j(md6.M0(2131750111, null), new te() { // from class: era
                        @Override // te
                        public final void r(bf bfVar2, int i8) {
                            bta btaVar4 = bta.this;
                            i4c i4cVar = u12;
                            long j8 = j7;
                            long j9 = e;
                            long j10 = j6;
                            btaVar4.getClass();
                            bf bfVar3 = new bf(3, null, a.b);
                            bfVar3.r(500L);
                            fhe fheVar = new fhe();
                            fheVar.stargift = i4cVar;
                            ConnectionsManager.getInstance(btaVar4.a).sendRequest(fheVar, new bqa(btaVar4, bfVar3, j8, j9, j10));
                        }
                    });
                    qm8.z(null, 2131752532, alertDialog$Builder, null);
                    break;
                }
                break;
            case 14:
                jm2[] jm2VarArr = btaVar.x3;
                e61 e61Var3 = btaVar.e2;
                if (btaVar.c3.b == 1 && !btaVar.L) {
                    i4c u13 = btaVar.u1();
                    n57 n57Var3 = btaVar.E2;
                    if (n57Var3 != null) {
                        b9c b9cVar3 = n57Var3.k.action;
                        if (b9cVar3 instanceof ccc) {
                            ccc cccVar3 = (ccc) b9cVar3;
                            long j8 = cccVar3.upgrade_stars;
                            str = cccVar3.prepaid_upgrade_hash;
                            if (j8 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    } else {
                        btc btcVar3 = btaVar.C2;
                        if (btcVar3 != null) {
                            long j9 = btcVar3.upgrade_stars;
                            str = btcVar3.prepaid_upgrade_hash;
                            if (j9 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    }
                    int currentTime2 = ConnectionsManager.getInstance(btaVar.a).getCurrentTime();
                    if (btaVar.u3 != null) {
                        for (int i8 = 0; i8 < btaVar.u3.size(); i8++) {
                            ixcVar = (ixc) btaVar.u3.get(i8);
                            if (ixcVar.date >= currentTime2) {
                                i3 = i8;
                                if (btaVar.w3 == null) {
                                    long j10 = 0;
                                    for (int i9 = 0; i9 < btaVar.w3.invoice.prices.size(); i9++) {
                                        j10 += btaVar.w3.invoice.prices.get(i9).amount;
                                    }
                                    j4 = j10;
                                } else {
                                    j4 = 0;
                                }
                                if (i3 > 0 && !btaVar.v3) {
                                    btaVar.v3 = true;
                                    if (btaVar.u3 != null) {
                                        for (int i10 = 0; i10 < i3; i10++) {
                                            btaVar.u3.remove(0);
                                        }
                                    }
                                    whe wheVar = new whe();
                                    if (TextUtils.isEmpty(str)) {
                                        x0c x0cVar = new x0c();
                                        x0cVar.hash = str;
                                        x0cVar.peer = rd7.w1(btaVar.a).n1(btaVar.R1);
                                        wheVar.invoice = x0cVar;
                                    } else {
                                        a1c a1cVar = new a1c();
                                        a1cVar.keep_original_details = btaVar.t2.a.q;
                                        a1cVar.stargift = u13;
                                        wheVar.invoice = a1cVar;
                                    }
                                    u = xx0.u(btaVar.K0, false);
                                    if (u != null) {
                                        vpb vpbVar = new vpb();
                                        wheVar.theme_params = vpbVar;
                                        vpbVar.data = u.toString();
                                    }
                                    ConnectionsManager.getInstance(btaVar.a).sendRequest(wheVar, new gra(btaVar, (byte) 1));
                                }
                                if (z3) {
                                    e61Var3.i(oxa.d1(md6.a0(null, null, 2131749743, Long.valueOf(j4)), 1.13f, jm2VarArr), true, true);
                                } else {
                                    e61Var3.i(oxa.d1(md6.a0(null, null, 2131749944, Long.valueOf(j4)), 1.13f, jm2VarArr), true, true);
                                }
                                zsaVar = btaVar.n2;
                                if (zsaVar != null) {
                                    zsaVar.U0(j4);
                                }
                                if (ixcVar == null) {
                                    int i11 = ixcVar.date - currentTime2;
                                    String h0 = i11 < 86400 ? pm.h0(i11, false, true) : md6.G(Math.round(i11 / 86400.0f), "Days", new Object[0]);
                                    wo woVar = e61Var3.e;
                                    woVar.E = false;
                                    woVar.F = true;
                                    woVar.G = true;
                                    woVar.H = false;
                                    woVar.I = false;
                                    e61Var3.g(md6.a0(null, null, 2131749742, h0), true);
                                    pm.i3(btaVar.y3, 1000L);
                                    break;
                                } else {
                                    e61Var3.g(null, true);
                                    break;
                                }
                            }
                        }
                    }
                    ixcVar = null;
                    i3 = -1;
                    if (btaVar.w3 == null) {
                    }
                    if (i3 > 0) {
                        btaVar.v3 = true;
                        if (btaVar.u3 != null) {
                        }
                        whe wheVar2 = new whe();
                        if (TextUtils.isEmpty(str)) {
                        }
                        u = xx0.u(btaVar.K0, false);
                        if (u != null) {
                        }
                        ConnectionsManager.getInstance(btaVar.a).sendRequest(wheVar2, new gra(btaVar, (byte) 1));
                    }
                    if (z3) {
                    }
                    zsaVar = btaVar.n2;
                    if (zsaVar != null) {
                    }
                    if (ixcVar == null) {
                    }
                }
                break;
            case 15:
                btaVar.onBackPressed();
                break;
            case 16:
                btc btcVar4 = btaVar.C2;
                if (btcVar4.unsaved) {
                    btcVar4.unsaved = false;
                    dva C2 = nva.v(btaVar.a, false).C(btaVar.R1, false);
                    if (C2 != null) {
                        btc btcVar5 = btaVar.C2;
                        C2.n(btcVar5, btcVar5.unsaved);
                    }
                    bje bjeVar2 = new bje();
                    bjeVar2.stargift = btaVar.u1();
                    bjeVar2.unsave = btaVar.C2.unsaved;
                    ConnectionsManager.getInstance(btaVar.a).sendRequest(bjeVar2, null, 64);
                }
                btc btcVar6 = btaVar.C2;
                boolean z5 = btcVar6.pinned_to_top;
                if (((eva) btaVar.D2).r(btcVar6, !z5, false)) {
                    new wv8(btaVar.getContext(), btaVar.R1, btaVar.C2, btaVar.K0, new cqa(btaVar, b4)).show();
                    break;
                } else if (z5) {
                    sr2.u(null, 2131749746, btaVar.j(), R.raw.ic_unpin, 36);
                    break;
                } else {
                    btaVar.j().I(R.raw.ic_pin, md6.M0(2131749953, null), md6.M0(2131749954, null)).j();
                    break;
                }
            case 17:
                btaVar.g2();
                break;
            case 18:
                btaVar.X1();
                break;
            case 19:
                btaVar.W1();
                break;
            case 20:
                btaVar.Y1();
                break;
            case 21:
                long q1 = btaVar.q1();
                if (q1 != 0) {
                    btaVar.Z1(q1);
                    break;
                }
                break;
            case 22:
                bta btaVar4 = this.b;
                i4c u14 = btaVar4.u1();
                if (u14 != null) {
                    long e2 = yhf.h(btaVar4.a).e();
                    n57 n57Var4 = btaVar4.E2;
                    if (n57Var4 != null && (a9cVar2 = n57Var4.k) != null) {
                        b9c b9cVar4 = a9cVar2.action;
                        if (b9cVar4 instanceof ccc) {
                            ylc ylcVar3 = ((ccc) b9cVar4).peer;
                            if (ylcVar3 != null) {
                                e2 = pth.n(ylcVar3);
                            }
                            long j11 = e2;
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, btaVar4.K0, btaVar4.getContext());
                            String M02 = md6.M0(2131750096, null);
                            bf bfVar2 = alertDialog$Builder2.a;
                            bfVar2.V = M02;
                            bfVar2.X = md6.M0(2131750095, null);
                            alertDialog$Builder2.j(md6.M0(2131751521, null), new tt0((Object) btaVar4, (Object) u14, j11, (byte) 9));
                            alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                            alertDialog$Builder2.c(-1);
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                    if (btaVar4.C2 != null) {
                        e2 = btaVar4.R1;
                        long j112 = e2;
                        AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(0, btaVar4.K0, btaVar4.getContext());
                        String M022 = md6.M0(2131750096, null);
                        bf bfVar22 = alertDialog$Builder22.a;
                        bfVar22.V = M022;
                        bfVar22.X = md6.M0(2131750095, null);
                        alertDialog$Builder22.j(md6.M0(2131751521, null), new tt0((Object) btaVar4, (Object) u14, j112, (byte) 9));
                        alertDialog$Builder22.g(md6.M0(2131752532, null), null);
                        alertDialog$Builder22.c(-1);
                        alertDialog$Builder22.o();
                    }
                }
                break;
            case 23:
                btaVar.U1(true);
                break;
            case 24:
                btaVar.R1();
                break;
            case 25:
                btaVar.O1();
                break;
            case 26:
                btaVar.z2();
                break;
            case 27:
                btaVar.x2();
                break;
            case 28:
                btaVar.dismiss();
                e T2 = LaunchActivity.T();
                kxc B1 = btaVar.B1();
                if (T2 != null && B1 != null) {
                    dk3 dk3Var = new dk3(vd4.l(4, "onlySelect", "dialogsType", true));
                    dk3Var.H2 = new k78(btaVar, B1, dk3Var, b3);
                    T2.presentFragment(dk3Var);
                    break;
                }
                break;
            default:
                btaVar.b2();
                break;
        }
    }
}
