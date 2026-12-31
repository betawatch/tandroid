// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.File;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class s implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [int[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        String str;
        String str2;
        ?? r9;
        String str3;
        int M;
        byte b = this.a;
        int i = -1;
        byte b2 = 6;
        byte b3 = 2;
        byte b4 = 0;
        byte b5 = 1;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                new gq8(42, (wue) obj, ((a1) obj2).getContext()).show();
                break;
            case 1:
                final r0 r0Var = (r0) obj2;
                final wue wueVar = (wue) obj;
                zv3 zv3Var = r0Var.V1;
                zv3 zv3Var2 = r0Var.U1;
                xg2 xg2Var = r0Var.X1;
                k61 k61Var = r0Var.a2;
                if (!k61Var.U) {
                    if (!k61Var.h0) {
                        if (r0Var.b2 == null) {
                            r0Var.U0();
                            break;
                        }
                    } else {
                        k61Var.setLoading(true);
                        if (r0Var.d2 == null) {
                            yzd yzdVar = new yzd();
                            yzdVar.display_author = xg2Var.a.q;
                            yzdVar.emoji_id = r0Var.b2.longValue();
                            yzdVar.title = zv3Var2.getText().toString();
                            yzdVar.prompt = zv3Var.getText().toString();
                            final byte b6 = 1;
                            ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(yzdVar, new mc((byte) 0), new rjf() { // from class: m0
                                @Override // rjf
                                public final void a(Object obj3, Object obj4) {
                                    byte b7 = b6;
                                    wue wueVar2 = wueVar;
                                    r0 r0Var2 = r0Var;
                                    ikb ikbVar = (ikb) obj3;
                                    jxb jxbVar = (jxb) obj4;
                                    switch (b7) {
                                        case 0:
                                            r0Var2.a2.setLoading(false);
                                            if (ikbVar == null) {
                                                if (jxbVar != null) {
                                                    qp8.v(r0Var2.Z1, wueVar2, jxbVar, false);
                                                    break;
                                                }
                                            } else {
                                                g gVar = r0Var2.f2;
                                                if (gVar != null) {
                                                    gVar.a(ikbVar);
                                                }
                                                r0Var2.dismiss();
                                                break;
                                            }
                                            break;
                                        default:
                                            r0Var2.a2.setLoading(false);
                                            if (ikbVar == null) {
                                                if (jxbVar != null) {
                                                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(jxbVar.text);
                                                    FrameLayout frameLayout = r0Var2.Z1;
                                                    if (!equalsIgnoreCase) {
                                                        qp8.v(frameLayout, wueVar2, jxbVar, false);
                                                        break;
                                                    } else {
                                                        a1.n1(new j41(frameLayout, wueVar2), r0Var2.a);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                r0Var2.dismiss();
                                                g gVar2 = r0Var2.e2;
                                                if (gVar2 != null) {
                                                    gVar2.a(ikbVar);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        } else {
                            f0e f0eVar = new f0e();
                            f0eVar.flags |= 1;
                            f0eVar.display_author = xg2Var.a.q;
                            f0eVar.tone = kbi.b(r0Var.d2);
                            f0eVar.flags |= 2;
                            f0eVar.emoji_id = r0Var.b2.longValue();
                            f0eVar.flags |= 4;
                            f0eVar.title = zv3Var2.getText().toString();
                            f0eVar.flags |= 8;
                            f0eVar.prompt = zv3Var.getText().toString();
                            final byte b7 = 0;
                            ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(f0eVar, new mc(b7), new rjf() { // from class: m0
                                @Override // rjf
                                public final void a(Object obj3, Object obj4) {
                                    byte b72 = b7;
                                    wue wueVar2 = wueVar;
                                    r0 r0Var2 = r0Var;
                                    ikb ikbVar = (ikb) obj3;
                                    jxb jxbVar = (jxb) obj4;
                                    switch (b72) {
                                        case 0:
                                            r0Var2.a2.setLoading(false);
                                            if (ikbVar == null) {
                                                if (jxbVar != null) {
                                                    qp8.v(r0Var2.Z1, wueVar2, jxbVar, false);
                                                    break;
                                                }
                                            } else {
                                                g gVar = r0Var2.f2;
                                                if (gVar != null) {
                                                    gVar.a(ikbVar);
                                                }
                                                r0Var2.dismiss();
                                                break;
                                            }
                                            break;
                                        default:
                                            r0Var2.a2.setLoading(false);
                                            if (ikbVar == null) {
                                                if (jxbVar != null) {
                                                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(jxbVar.text);
                                                    FrameLayout frameLayout = r0Var2.Z1;
                                                    if (!equalsIgnoreCase) {
                                                        qp8.v(frameLayout, wueVar2, jxbVar, false);
                                                        break;
                                                    } else {
                                                        a1.n1(new j41(frameLayout, wueVar2), r0Var2.a);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                r0Var2.dismiss();
                                                g gVar2 = r0Var2.e2;
                                                if (gVar2 != null) {
                                                    gVar2.a(ikbVar);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        }
                    }
                }
                break;
            case 2:
                ((yjf) obj2).a((ikb) obj);
                break;
            case 3:
                q5 q5Var = (q5) obj2;
                long n = nth.n(((bxc) obj).peer);
                q5Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null && !iif.C(n)) {
                    Bundle bundle = new Bundle();
                    if (n > 0) {
                        bundle.putLong("user_id", n);
                        if (n == zhf.h(q5Var.a).e()) {
                            z = true;
                            bundle.putBoolean("my_profile", true);
                        } else {
                            z = true;
                        }
                    } else {
                        z = true;
                        bundle.putLong("chat_id", -n);
                    }
                    bundle.putBoolean("open_gifts", z);
                    T.presentFragment(new ProfileActivity(bundle, null));
                    break;
                }
                break;
            case 4:
                t7 t7Var = (t7) obj2;
                s7 s7Var = (s7) obj;
                int indexOf = t7Var.k0.indexOf(s7Var.getFilter());
                if (t7Var.l0 == indexOf) {
                    if (s7Var.getFilter().h) {
                        if (!s7Var.a.f) {
                            s7Var.setSelectedForDelete(true);
                            break;
                        } else {
                            yj4 filter = s7Var.getFilter();
                            t7Var.K(filter);
                            p7 p7Var = t7Var.L;
                            if (p7Var != null) {
                                p7Var.j(filter);
                                t7Var.L.l(t7Var.e);
                                break;
                            }
                        }
                    }
                } else {
                    t7Var.l0 = indexOf;
                    t7Var.F();
                    break;
                }
                break;
            case 5:
                r7 r7Var = (r7) obj2;
                t7 t7Var2 = (t7) obj;
                if (t7Var2.z() && r7Var.f) {
                    if (!t7Var2.a0) {
                        t7Var2.a0 = true;
                        t7Var2.r();
                    }
                }
                t6 t6Var = t7Var2.c;
                if (t6Var == null) {
                    o7 o7Var = t7Var2.T;
                    if (o7Var != null) {
                        o7Var.l(((Integer) view.getTag()).intValue());
                        break;
                    }
                } else {
                    t6Var.n(((Integer) view.getTag()).intValue());
                    break;
                }
                break;
            case 6:
                ib ibVar = (ib) obj2;
                ibVar.b = true;
                ((ru) obj).run();
                ibVar.x.j3.O(true);
                break;
            case 7:
                ((fc) obj2).O0((Context) obj);
                break;
            case 8:
                bf bfVar = (bf) obj2;
                if (!((le) obj).a) {
                    te teVar = bfVar.q0;
                    if (teVar != null) {
                        teVar.q(bfVar, -1);
                    }
                    if (bfVar.n0) {
                        bfVar.dismiss();
                        break;
                    }
                }
                break;
            case 9:
                bf bfVar2 = (bf) obj2;
                if (!((le) obj).a) {
                    te teVar2 = bfVar2.s0;
                    if (teVar2 != null) {
                        teVar2.q(bfVar2, -2);
                    }
                    if (bfVar2.n0) {
                        bfVar2.cancel();
                        break;
                    }
                }
                break;
            case 10:
                bf bfVar3 = (bf) obj2;
                if (!((le) obj).a) {
                    te teVar3 = bfVar3.w0;
                    if (teVar3 != null) {
                        teVar3.q(bfVar3, -2);
                    }
                    if (bfVar3.n0) {
                        bfVar3.dismiss();
                        break;
                    }
                }
                break;
            case 11:
                bf bfVar4 = (bf) obj2;
                if (!((le) obj).a) {
                    wm9 wm9Var = bfVar4.u0;
                    if (wm9Var != null) {
                        wm9Var.q(bfVar4, -2);
                    }
                    if (bfVar4.n0) {
                        bfVar4.cancel();
                        break;
                    }
                }
                break;
            case 12:
                t7 t7Var3 = (t7) obj2;
                pk pkVar = (pk) obj;
                t7Var3.V(null, null);
                t7Var3.P(pkVar.d, false);
                t7Var3.setupPopupRadialSelectors(pkVar.f);
                t7Var3.J(pkVar.e);
                break;
            case 13:
                ((sy0) ((jt2) obj2).b).z0.run();
                ((yjf) obj).a(null);
                break;
            case 14:
                int intValue = ((Integer) view.getTag()).intValue();
                ((AlertDialog$Builder) obj2).a.M0.run();
                ((p73) obj).onClick(null, intValue);
                break;
            case 15:
                boolean[] zArr = (boolean[]) obj2;
                boolean z2 = !zArr[0];
                zArr[0] = z2;
                ((bh2) view).c(z2, true);
                ((gi) obj).run();
                break;
            case 16:
                ((boolean[]) obj2)[0] = true;
                ((fy0) obj).run();
                break;
            case 17:
                l lVar = (l) obj2;
                Activity activity = (Activity) obj;
                wx wxVar = lVar.O;
                if (!lVar.l0.E0) {
                    k kVar = lVar.y0[0];
                    if (!kVar.e()) {
                        if (wxVar == null) {
                            kVar.b.E0(0);
                            break;
                        } else {
                            wqa wqaVar = new wqa(activity);
                            wqaVar.a = 1;
                            wqaVar.s = -pm.M(32.0f);
                            kVar.d.v0(wqaVar);
                            break;
                        }
                    } else if (kVar.getWebView() != null && !lVar.l0.d0) {
                        if (lVar.m0 != null) {
                            sw0 webView = kVar.getWebView();
                            if (webView != null) {
                                str = webView.getTitle();
                                str2 = webView.getUrl();
                            } else {
                                str = null;
                                str2 = null;
                            }
                            String r = ww0.r(str2);
                            ib ibVar2 = lVar.m0;
                            Bitmap favicon = webView != null ? webView.getFavicon() : null;
                            if (TextUtils.isEmpty(str)) {
                                str = rf6.M0(2131742235, null);
                            }
                            String str4 = TextUtils.isEmpty(r) ? "about:blank" : r;
                            ru ruVar = new ru(lVar, r, b4);
                            se7 se7Var = new se7(lVar, kVar, activity, b3);
                            hu huVar = new hu(lVar, b5);
                            hu huVar2 = new hu(lVar, b3);
                            b0 b0Var = new b0(lVar, r, kVar, b2);
                            za zaVar = ibVar2.x;
                            ImageView imageView = ibVar2.f;
                            if (favicon == null) {
                                imageView.setImageResource(R.drawable.msg_language);
                                imageView.setColorFilter(new PorterDuffColorFilter(ibVar2.L, PorterDuff.Mode.SRC_IN));
                                r9 = 0;
                            } else {
                                imageView.setImageDrawable(new BitmapDrawable(ibVar2.getContext().getResources(), favicon));
                                r9 = 0;
                                imageView.setColorFilter((ColorFilter) null);
                            }
                            TextView textView = ibVar2.r;
                            textView.setText(wx3.m(str, textView.getPaint().getFontMetricsInt(), false, r9, 0));
                            try {
                                try {
                                    Uri parse = Uri.parse(str4);
                                    str4 = j4h.x(parse, r9, r9, j4h.a(parse.getHost()), r9);
                                } catch (Exception e) {
                                    qe4.g(e, false);
                                }
                                str3 = URLDecoder.decode(str4.replaceAll("\\+", "%2b"), "UTF-8");
                            } catch (Exception e2) {
                                qe4.g(e2, true);
                                str3 = str4;
                            }
                            TextView textView2 = ibVar2.s;
                            b4 = 0;
                            textView2.setText(wx3.m(str3, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            ibVar2.P = se7Var;
                            ibVar2.Q = huVar;
                            ibVar2.R = huVar2;
                            ibVar2.e.setOnClickListener(new s(ibVar2, ruVar, (byte) 6));
                            ibVar2.n.setOnClickListener(b0Var);
                            ibVar2.b = false;
                            ibVar2.setInput(null);
                            zaVar.j3.O(true);
                            zaVar.B0(0);
                        }
                        gv gvVar = lVar.l0;
                        x0 x0Var = new x0(kVar, activity, (byte) 4);
                        yc ycVar = gvVar.f0;
                        ycVar.setText("");
                        ycVar.setSelection(b4, ycVar.getText().length());
                        ycVar.setScrollX(b4);
                        gvVar.z0 = x0Var;
                        gvVar.k(true);
                        break;
                    }
                }
                break;
            case 18:
                ov ovVar = (ov) obj2;
                gm5 gm5Var = (gm5) obj;
                if (ovVar.h == 0) {
                    ovVar.a(1, true);
                    int i2 = ((l) gm5Var).b0;
                    iqb iqbVar = gm5Var.n;
                    z2e z2eVar = new z2e();
                    z2eVar.channel = gg7.k1(iqbVar);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(z2eVar, new e((Object) ovVar, i2, (Object) z2eVar, (Object) iqbVar, (byte) 2));
                    break;
                }
                break;
            case 19:
                e40 e40Var = (e40) obj2;
                float[] fArr = (float[]) obj;
                float f = MediaController.x().u0;
                int i3 = 0;
                while (true) {
                    if (i3 < 3) {
                        if (f - 0.1f <= fArr[i3]) {
                            i = i3;
                        } else {
                            i3++;
                        }
                    }
                }
                int i4 = i + 1;
                if (i4 >= 3) {
                    i4 = 0;
                }
                MediaController.x().k0(true, fArr[i4]);
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - e40Var.I2 > 300) {
                    int i5 = gg7.h1().getInt("speedhint", 0) + 1;
                    if (i5 > 2) {
                        i5 = -10;
                    }
                    gg7.h1().edit().putInt("speedhint", i5).apply();
                    if (i5 >= 0 && e40Var.b != null) {
                        p30 p30Var = new p30(5, null, e40Var.getContext(), false);
                        e40Var.H2 = p30Var;
                        p30Var.setExtraTranslationY(pm.M(6.0f));
                        e40Var.H2.setText(rf6.M0(2131744687, null));
                        e40Var.w1.addView(e40Var.H2, g2i.d(-2, -2.0f, 48, 0.0f, 0.0f, 6.0f, 0.0f));
                        e40Var.H2.c(e40Var.N1);
                    }
                }
                e40Var.I2 = currentTimeMillis;
                break;
            case 20:
                ((wx5) obj).v();
                ((e40) obj2).E0(6);
                break;
            case 21:
                np6 np6Var = (np6) obj;
                e40 e40Var2 = ((v30) obj2).J;
                int i6 = e40Var2.a;
                LaunchActivity launchActivity = e40Var2.y2;
                ArrayList arrayList = (ArrayList) gg7.w1(i6).w.get(0);
                if ((arrayList != null ? arrayList.size() : 0) > 10 && !TextUtils.isEmpty(np6Var.getText().toString())) {
                    String charSequence = np6Var.getText().toString();
                    if (launchActivity.O().getLastFragment() instanceof jl3) {
                        jl3 jl3Var = (jl3) launchActivity.O().getLastFragment();
                        ArrayList arrayList2 = (ArrayList) jl3Var.getMessagesController().w.get(0);
                        int size = arrayList2 != null ? arrayList2.size() : 0;
                        if (!jl3Var.q2 && (size > 10 || jl3Var.O)) {
                            if (jl3Var.o2) {
                                jl3Var.b0.r.setText(charSequence);
                                jl3Var.b0.r.setSelection(charSequence.length());
                                sk3 sk3Var = jl3Var.G0;
                                if (sk3Var != null && (M = sk3Var.M(3)) >= 0 && jl3Var.G0.getTabsView().getCurrentTabId() != M) {
                                    jl3Var.G0.getTabsView().f(M, M);
                                }
                            } else {
                                jl3Var.y = 3;
                                jl3Var.b0.r.setText(charSequence);
                                jl3Var.b0.r.setSelection(charSequence.length());
                            }
                            e40Var2.dismiss();
                            break;
                        }
                    }
                    jl3 jl3Var2 = new jl3(null);
                    jl3Var2.s2 = charSequence;
                    jl3Var2.y = 3;
                    launchActivity.v0(jl3Var2, false, false);
                    e40Var2.dismiss();
                    break;
                }
                break;
            case 22:
                ld0 ld0Var = (ld0) obj2;
                ((boolean[]) obj)[0] = true;
                ld0Var.M.I1(ld0Var.h0);
                ld0Var.U.dismiss();
                break;
            case 23:
                yd0 yd0Var = (yd0) obj2;
                yd0Var.b(false);
                yd0Var.e.j((zd0) obj);
                break;
            case 24:
                ((gu0) obj2).y0((Context) obj, view);
                break;
            case 25:
                cy0 cy0Var = (cy0) obj2;
                zq0 zq0Var = (zq0) obj;
                if (zq0Var.c()) {
                    zq0Var.a();
                } else {
                    File file = zq0Var.d;
                    if (file != null && file.exists()) {
                        File file2 = zq0Var.d;
                        pm.w2(file2, file2.getName(), null, LaunchActivity.N1, null, true);
                    }
                }
                wx5 wx5Var = cy0Var.S0;
                if (wx5Var != null) {
                    wx5Var.v();
                    cy0Var.S0 = null;
                    break;
                }
                break;
            case 26:
                pm.g(((lnb) obj2).link);
                j41.b0((wu1) obj).k(false).j();
                break;
            case 27:
                ((h81) ((f81) obj2).f).D0((bh2) obj);
                break;
            case 28:
                p81 p81Var = (p81) obj2;
                x81 x81Var = (x81) obj;
                t81 t81Var = p81Var.f.J;
                if (t81Var != null) {
                    t81Var.l(x81Var.c, x81Var.d, true);
                }
                o8 o8Var = p81Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    break;
                }
                break;
            default:
                la1 la1Var = (la1) obj2;
                ia1 ia1Var = (ia1) obj;
                ArrayList arrayList3 = ia1Var.b;
                if (arrayList3.size() != 1) {
                    boolean z3 = ia1Var.e;
                    HashSet hashSet = new HashSet();
                    int size2 = arrayList3.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj3 = arrayList3.get(i7);
                        i7++;
                        hashSet.add(Long.valueOf(((s8d) obj3).id));
                    }
                    e2c e2cVar = new e2c();
                    e2cVar.msg_id = ((fac) ia1Var.c.get(0)).id;
                    bf bfVar5 = new bf(3, null, la1Var.getParentActivity());
                    wje wjeVar = new wje();
                    wjeVar.call = e2cVar;
                    wjeVar.limit = la1Var.getMessagesController().r4.O3.f();
                    bfVar5.setOnCancelListener(new u91(la1Var, la1Var.getConnectionsManager().sendRequest(wjeVar, new t91(la1Var, bfVar5, hashSet, e2cVar, z3, (byte) 1)), b5));
                    bfVar5.r(600L);
                    break;
                } else {
                    s8d s8dVar = (s8d) arrayList3.get(0);
                    t8d c2 = la1Var.getMessagesController().c2(s8dVar.id);
                    la1Var.O = s8dVar;
                    boolean z4 = ia1Var.e;
                    pei.m(s8dVar, z4, z4 || (c2 != null && c2.video_calls_available), la1Var.getParentActivity(), null, la1Var.getAccountInstance());
                    break;
                }
        }
    }
}
