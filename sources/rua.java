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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class rua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zxa b;

    public /* synthetic */ rua(zxa zxaVar, byte b) {
        this.a = b;
        this.b = zxaVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:148:0x01c1, code lost:
    
        if (android.text.TextUtils.isEmpty(r3) == false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01ae, code lost:
    
        if (android.text.TextUtils.isEmpty(r3) == false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01c3, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01f4  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        boolean z;
        TLRPC.Document b;
        boolean z2;
        b0b C;
        fac facVar;
        long j;
        int i2;
        long n;
        long j2;
        long j3;
        String str;
        boolean z3;
        lxc lxcVar;
        int i3;
        long j4;
        xxa xxaVar;
        JSONObject u;
        fac facVar2;
        byte b2 = this.a;
        byte b3 = 14;
        byte b4 = 1;
        zxa zxaVar = this.b;
        switch (b2) {
            case 0:
                new ho2(zxaVar.getContext()).show();
                break;
            case 1:
                e T = LaunchActivity.T();
                zxaVar.dismiss();
                if (T != null) {
                    T.presentFragment(new zoe());
                    break;
                }
                break;
            case 2:
                zxaVar.dismiss();
                break;
            case 3:
                if (zxaVar.w3 != null) {
                    long j5 = 0;
                    for (int i4 = 0; i4 < zxaVar.w3.invoice.prices.size(); i4++) {
                        j5 += zxaVar.w3.invoice.prices.get(i4).amount;
                    }
                    Context context = zxaVar.getContext();
                    ArrayList arrayList = zxaVar.t3;
                    wue wueVar = zxaVar.K0;
                    xxa xxaVar2 = new xxa(context, wueVar);
                    xxaVar2.U1 = arrayList;
                    float f = xxaVar2.v0 / pm.p;
                    LimitPreviewView limitPreviewView = new LimitPreviewView(xxaVar2.getContext(), R.drawable.star, 0, 0, wueVar);
                    xxaVar2.V1 = limitPreviewView;
                    float f2 = 14.0f;
                    limitPreviewView.setTranslationY(-pm.M(14.0f));
                    limitPreviewView.setIconScale(1.8f);
                    LinearLayout.LayoutParams s = g2i.s(-1, -2, 17, f, 20.0f, f, 10.0f);
                    LinearLayout linearLayout = xxaVar2.R1;
                    linearLayout.addView(limitPreviewView, s);
                    xxaVar2.U0(j5);
                    int i5 = ave.A6;
                    TextView b5 = nci.b(context, 20.0f, i5, true, null);
                    dd8.o(b5, 17, null, 2131749734);
                    xxaVar2.setTitle(rf6.M0(2131749734, null));
                    linearLayout.addView(b5, g2i.t(-1, -2, 17, 32, 0, 32, 0));
                    TextView b6 = nci.b(context, 14.0f, i5, false, null);
                    dd8.o(b6, 17, null, 2131749735);
                    linearLayout.addView(b6, g2i.t(-1, -2, 17, 32, 10, 32, 10));
                    int currentTime = ConnectionsManager.getInstance(xxaVar2.a).getCurrentTime();
                    mqe mqeVar = new mqe(context, wueVar);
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
                                    lxc lxcVar2 = (lxc) obj;
                                    Date date = new Date(lxcVar2.date * 1000);
                                    mqeVar.g(rf6.D0().o0().format(date) + ", " + rf6.D0().p0().format(date), n2b.j1(false, "⭐️ ".concat(rf6.E((int) lxcVar2.upgrade_stars, ',')), 0.8f, null), null, null);
                                    zxaVar = zxaVar;
                                }
                            }
                            float f4 = f + f3;
                            linearLayout.addView(mqeVar, g2i.s(-1, -2, 7, f4, 16.0f, f4, 15.0f));
                            TextView b7 = nci.b(context, 12.0f, ave.s6, false, null);
                            dd8.o(b7, 17, null, 2131749737);
                            linearLayout.addView(b7, g2i.t(-1, -2, 17, 32, 0, 32, 15));
                            float f5 = xxaVar2.v0 / pm.p;
                            FrameLayout frameLayout = new FrameLayout(xxaVar2.getContext());
                            xxaVar2.S1 = frameLayout;
                            bwe.h(ave.b5, xxaVar2.K0, frameLayout);
                            View view = new View(xxaVar2.getContext());
                            bwe.h(ave.X6, xxaVar2.K0, view);
                            xxaVar2.S1.addView(view, g2i.a(-1.0f, 1.0f / pm.p, 55));
                            k61 k61Var = new k61(xxaVar2.K0, xxaVar2.getContext(), true);
                            xxaVar2.T1 = k61Var;
                            float f6 = f5 + 16.0f;
                            xxaVar2.S1.addView(k61Var, g2i.d(-1, 48.0f, ws7.D1, f6, 16.0f, f6, 16.0f));
                            xxaVar2.b.addView(xxaVar2.S1, g2i.e(-1, -2, 87));
                            rb9 rb9Var = xxaVar2.m1;
                            rb9Var.setPadding(rb9Var.getPaddingLeft(), rb9Var.getPaddingTop(), rb9Var.getPaddingRight(), pm.M(80.0f) + rb9Var.getPaddingBottom());
                            xxaVar2.T1.i(zxa.l2(rf6.M0(2131743301, null)), false, true);
                            xxaVar2.T1.setOnClickListener(new nea(xxaVar2, (byte) 12));
                            zxaVar.n2 = xxaVar2;
                            xxaVar2.show();
                            break;
                        } else {
                            if (currentTime <= ((lxc) arrayList.get(i6)).date || ((i = i6 + 1) < arrayList.size() && currentTime <= ((lxc) arrayList.get(i)).date)) {
                                Date date2 = new Date(r9.date * 1000);
                                mqeVar.g(rf6.D0().o0().format(date2) + ", " + rf6.D0().p0().format(date2), n2b.j1(false, "⭐️ ".concat(rf6.E((int) r9.upgrade_stars, ',')), 0.8f, null), null, null);
                                z4 = true;
                            }
                            i6++;
                            f2 = f3;
                        }
                    }
                }
                break;
            case 4:
                zxaVar.dismiss();
                break;
            case 5:
                new gq8((e) new wv0(zxaVar, (byte) 14), 12, false).show();
                break;
            case 6:
                sy8 sy8Var = zxaVar.o3;
                if (sy8Var != null) {
                    sy8Var.run();
                }
                zxaVar.dismiss();
                break;
            case 7:
                sy8 sy8Var2 = zxaVar.o3;
                if (sy8Var2 != null) {
                    sy8Var2.run();
                }
                zxaVar.dismiss();
                break;
            case 8:
                sy8 sy8Var3 = zxaVar.o3;
                if (sy8Var3 != null) {
                    sy8Var3.run();
                }
                zxaVar.dismiss();
                break;
            case 9:
                new ho2(zxaVar.getContext()).show();
                break;
            case 10:
                zxaVar.e2.setLoading(false);
                zxaVar.E2(0, true, null);
                break;
            case 11:
                zxa zxaVar2 = this.b;
                k61 k61Var2 = zxaVar2.e2;
                if (!k61Var2.U) {
                    y5c u1 = zxaVar2.u1();
                    z77 z77Var = zxaVar2.E2;
                    if (z77Var == null || (facVar = z77Var.k) == null) {
                        etc etcVar = zxaVar2.C2;
                        if (etcVar != null) {
                            z = !etcVar.unsaved;
                            b = roe.b(etcVar.gift);
                        }
                    } else {
                        gac gacVar = facVar.action;
                        if (gacVar instanceof hdc) {
                            hdc hdcVar = (hdc) gacVar;
                            z = hdcVar.saved;
                            b = roe.b(hdcVar.gift);
                        } else if (gacVar instanceof ldc) {
                            ldc ldcVar = (ldc) gacVar;
                            z = ldcVar.saved;
                            b = roe.b(ldcVar.gift);
                        }
                    }
                    TLRPC.Document document = b;
                    k61Var2.setLoading(true);
                    tie tieVar = new tie();
                    tieVar.unsave = z;
                    tieVar.stargift = u1;
                    if (zxaVar2.C2 == null || (C = l0b.v(zxaVar2.a, false).C(zxaVar2.R1, false)) == null) {
                        z2 = false;
                    } else {
                        C.n(zxaVar2.C2, tieVar.unsave);
                        z2 = true;
                    }
                    ConnectionsManager.getInstance(zxaVar2.a).sendRequest(tieVar, new l47(zxaVar2, z2, document, z, tieVar));
                    break;
                }
                break;
            case 12:
                final zxa zxaVar3 = this.b;
                final long e = zhf.h(zxaVar3.a).e();
                final y5c u12 = zxaVar3.u1();
                if (u12 != null) {
                    z77 z77Var2 = zxaVar3.E2;
                    if (z77Var2 != null) {
                        i2 = z77Var2.k.date;
                        boolean c4 = z77Var2.c4();
                        fac facVar3 = zxaVar3.E2.k;
                        if (facVar3 != null) {
                            gac gacVar2 = facVar3.action;
                            if (gacVar2 instanceof hdc) {
                                hdc hdcVar2 = (hdc) gacVar2;
                                bnc bncVar = hdcVar2.peer;
                                j3 = bncVar != null ? nth.n(bncVar) : c4 ? z77.E0(facVar3) : e;
                                bnc bncVar2 = hdcVar2.from_id;
                                n = bncVar2 != null ? nth.n(bncVar2) : c4 ? e : z77.E0(zxaVar3.E2.k);
                                j = 2666000;
                                j2 = hdcVar2.convert_stars;
                            }
                        }
                    } else {
                        j = 2666000;
                        etc etcVar2 = zxaVar3.C2;
                        if (etcVar2 != null) {
                            i2 = etcVar2.date;
                            n = ((etcVar2.flags & 2) == 0 || etcVar2.name_hidden) ? 2666000L : nth.n(etcVar2.from_id);
                            j2 = zxaVar3.C2.convert_stars;
                            j3 = zxaVar3.R1;
                        }
                    }
                    final long j6 = j2;
                    final long j7 = j3;
                    int max = Math.max(1, (((int) gg7.w1(zxaVar3.a).r4.N3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(zxaVar3.a).getCurrentTime() - i2)) / 86400);
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zxaVar3.K0, zxaVar3.getContext());
                    String M0 = rf6.M0(2131750104, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = pm.X2(rf6.G(max, "Gift2ConvertText2", (iif.C(n) || n == j) ? rf6.M0(2131744367, null) : nth.s(n), rf6.H(',', "Gift2ConvertStars", (int) j6)));
                    alertDialog$Builder.j(rf6.M0(2131750111, null), new te() { // from class: awa
                        @Override // te
                        public final void q(bf bfVar2, int i8) {
                            zxa zxaVar4 = zxa.this;
                            y5c y5cVar = u12;
                            long j8 = j7;
                            long j9 = e;
                            long j10 = j6;
                            zxaVar4.getClass();
                            bf bfVar3 = new bf(3, null, a.b);
                            bfVar3.r(500L);
                            xge xgeVar = new xge();
                            xgeVar.stargift = y5cVar;
                            ConnectionsManager.getInstance(zxaVar4.a).sendRequest(xgeVar, new xua(zxaVar4, bfVar3, j8, j9, j10));
                        }
                    });
                    qp8.z(null, 2131752532, alertDialog$Builder, null);
                    break;
                }
                break;
            case 13:
                fn2[] fn2VarArr = zxaVar.x3;
                k61 k61Var3 = zxaVar.e2;
                if (zxaVar.c3.b == 1 && !zxaVar.L) {
                    y5c u13 = zxaVar.u1();
                    z77 z77Var3 = zxaVar.E2;
                    if (z77Var3 != null) {
                        gac gacVar3 = z77Var3.k.action;
                        if (gacVar3 instanceof hdc) {
                            hdc hdcVar3 = (hdc) gacVar3;
                            long j8 = hdcVar3.upgrade_stars;
                            str = hdcVar3.prepaid_upgrade_hash;
                            if (j8 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    } else {
                        etc etcVar3 = zxaVar.C2;
                        if (etcVar3 != null) {
                            long j9 = etcVar3.upgrade_stars;
                            str = etcVar3.prepaid_upgrade_hash;
                            if (j9 <= 0) {
                                break;
                            }
                            z3 = false;
                        }
                    }
                    int currentTime2 = ConnectionsManager.getInstance(zxaVar.a).getCurrentTime();
                    if (zxaVar.u3 != null) {
                        for (int i8 = 0; i8 < zxaVar.u3.size(); i8++) {
                            lxcVar = (lxc) zxaVar.u3.get(i8);
                            if (lxcVar.date >= currentTime2) {
                                i3 = i8;
                                if (zxaVar.w3 == null) {
                                    long j10 = 0;
                                    for (int i9 = 0; i9 < zxaVar.w3.invoice.prices.size(); i9++) {
                                        j10 += zxaVar.w3.invoice.prices.get(i9).amount;
                                    }
                                    j4 = j10;
                                } else {
                                    j4 = 0;
                                }
                                if (i3 > 0 && !zxaVar.v3) {
                                    zxaVar.v3 = true;
                                    if (zxaVar.u3 != null) {
                                        for (int i10 = 0; i10 < i3; i10++) {
                                            zxaVar.u3.remove(0);
                                        }
                                    }
                                    ohe oheVar = new ohe();
                                    if (TextUtils.isEmpty(str)) {
                                        q2c q2cVar = new q2c();
                                        q2cVar.hash = str;
                                        q2cVar.peer = gg7.w1(zxaVar.a).n1(zxaVar.R1);
                                        oheVar.invoice = q2cVar;
                                    } else {
                                        t2c t2cVar = new t2c();
                                        t2cVar.keep_original_details = zxaVar.t2.a.q;
                                        t2cVar.stargift = u13;
                                        oheVar.invoice = t2cVar;
                                    }
                                    u = cy0.u(zxaVar.K0, false);
                                    if (u != null) {
                                        nub nubVar = new nub();
                                        oheVar.theme_params = nubVar;
                                        nubVar.data = u.toString();
                                    }
                                    ConnectionsManager.getInstance(zxaVar.a).sendRequest(oheVar, new cwa(zxaVar, (byte) 1));
                                }
                                if (z3) {
                                    k61Var3.i(n2b.d1(rf6.a0(null, null, 2131749743, Long.valueOf(j4)), 1.13f, fn2VarArr), true, true);
                                } else {
                                    k61Var3.i(n2b.d1(rf6.a0(null, null, 2131749944, Long.valueOf(j4)), 1.13f, fn2VarArr), true, true);
                                }
                                xxaVar = zxaVar.n2;
                                if (xxaVar != null) {
                                    xxaVar.U0(j4);
                                }
                                if (lxcVar == null) {
                                    int i11 = lxcVar.date - currentTime2;
                                    String h0 = i11 < 86400 ? pm.h0(i11, false, true) : rf6.G(Math.round(i11 / 86400.0f), "Days", new Object[0]);
                                    wo woVar = k61Var3.e;
                                    woVar.E = false;
                                    woVar.F = true;
                                    woVar.G = true;
                                    woVar.H = false;
                                    woVar.I = false;
                                    k61Var3.g(rf6.a0(null, null, 2131749742, h0), true);
                                    pm.i3(zxaVar.y3, 1000L);
                                    break;
                                } else {
                                    k61Var3.g(null, true);
                                    break;
                                }
                            }
                        }
                    }
                    lxcVar = null;
                    i3 = -1;
                    if (zxaVar.w3 == null) {
                    }
                    if (i3 > 0) {
                        zxaVar.v3 = true;
                        if (zxaVar.u3 != null) {
                        }
                        ohe oheVar2 = new ohe();
                        if (TextUtils.isEmpty(str)) {
                        }
                        u = cy0.u(zxaVar.K0, false);
                        if (u != null) {
                        }
                        ConnectionsManager.getInstance(zxaVar.a).sendRequest(oheVar2, new cwa(zxaVar, (byte) 1));
                    }
                    if (z3) {
                    }
                    xxaVar = zxaVar.n2;
                    if (xxaVar != null) {
                    }
                    if (lxcVar == null) {
                    }
                }
                break;
            case 14:
                zxaVar.onBackPressed();
                break;
            case 15:
                etc etcVar4 = zxaVar.C2;
                if (etcVar4.unsaved) {
                    etcVar4.unsaved = false;
                    b0b C2 = l0b.v(zxaVar.a, false).C(zxaVar.R1, false);
                    if (C2 != null) {
                        etc etcVar5 = zxaVar.C2;
                        C2.n(etcVar5, etcVar5.unsaved);
                    }
                    tie tieVar2 = new tie();
                    tieVar2.stargift = zxaVar.u1();
                    tieVar2.unsave = zxaVar.C2.unsaved;
                    ConnectionsManager.getInstance(zxaVar.a).sendRequest(tieVar2, null, 64);
                }
                etc etcVar6 = zxaVar.C2;
                boolean z5 = etcVar6.pinned_to_top;
                if (((c0b) zxaVar.D2).r(etcVar6, !z5, false)) {
                    new ez8(zxaVar.getContext(), zxaVar.R1, zxaVar.C2, zxaVar.K0, new yua(zxaVar, b4)).show();
                    break;
                } else if (z5) {
                    os2.v(null, 2131749746, zxaVar.j(), R.raw.ic_unpin, 36);
                    break;
                } else {
                    zxaVar.j().I(R.raw.ic_pin, rf6.M0(2131749953, null), rf6.M0(2131749954, null)).j();
                    break;
                }
            case 16:
                zxaVar.g2();
                break;
            case 17:
                zxaVar.X1();
                break;
            case 18:
                zxaVar.W1();
                break;
            case 19:
                zxaVar.Y1();
                break;
            case 20:
                long q1 = zxaVar.q1();
                if (q1 != 0) {
                    zxaVar.Z1(q1);
                    break;
                }
                break;
            case 21:
                zxa zxaVar4 = this.b;
                y5c u14 = zxaVar4.u1();
                if (u14 != null) {
                    long e2 = zhf.h(zxaVar4.a).e();
                    z77 z77Var4 = zxaVar4.E2;
                    if (z77Var4 != null && (facVar2 = z77Var4.k) != null) {
                        gac gacVar4 = facVar2.action;
                        if (gacVar4 instanceof hdc) {
                            bnc bncVar3 = ((hdc) gacVar4).peer;
                            if (bncVar3 != null) {
                                e2 = nth.n(bncVar3);
                            }
                            long j11 = e2;
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, zxaVar4.K0, zxaVar4.getContext());
                            String M02 = rf6.M0(2131750096, null);
                            bf bfVar2 = alertDialog$Builder2.a;
                            bfVar2.V = M02;
                            bfVar2.X = rf6.M0(2131750095, null);
                            alertDialog$Builder2.j(rf6.M0(2131751521, null), new wt0((Object) zxaVar4, (Object) u14, j11, (byte) 9));
                            alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
                            alertDialog$Builder2.c(-1);
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                    if (zxaVar4.C2 != null) {
                        e2 = zxaVar4.R1;
                        long j112 = e2;
                        AlertDialog$Builder alertDialog$Builder22 = new AlertDialog$Builder(0, zxaVar4.K0, zxaVar4.getContext());
                        String M022 = rf6.M0(2131750096, null);
                        bf bfVar22 = alertDialog$Builder22.a;
                        bfVar22.V = M022;
                        bfVar22.X = rf6.M0(2131750095, null);
                        alertDialog$Builder22.j(rf6.M0(2131751521, null), new wt0((Object) zxaVar4, (Object) u14, j112, (byte) 9));
                        alertDialog$Builder22.g(rf6.M0(2131752532, null), null);
                        alertDialog$Builder22.c(-1);
                        alertDialog$Builder22.o();
                    }
                }
                break;
            case 22:
                zxaVar.U1(true);
                break;
            case 23:
                zxaVar.R1();
                break;
            case 24:
                zxaVar.O1();
                break;
            case 25:
                zxaVar.z2();
                break;
            case 26:
                zxaVar.x2();
                break;
            case 27:
                zxaVar.dismiss();
                e T2 = LaunchActivity.T();
                nxc B1 = zxaVar.B1();
                if (T2 != null && B1 != null) {
                    jl3 jl3Var = new jl3(of4.l(4, "onlySelect", "dialogsType", true));
                    jl3Var.H2 = new da8(zxaVar, B1, jl3Var, b3);
                    T2.presentFragment(jl3Var);
                    break;
                }
                break;
            case 28:
                zxaVar.b2();
                break;
            default:
                zxaVar.onBackPressed();
                break;
        }
    }
}
