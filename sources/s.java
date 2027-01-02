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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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

    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [int[], java.lang.String] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        String str;
        String str2;
        ?? r8;
        String str3;
        int N;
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
                new gn8(42, (ave) obj, ((a1) obj2).getContext()).show();
                break;
            case 1:
                final r0 r0Var = (r0) obj2;
                final ave aveVar = (ave) obj;
                qu3 qu3Var = r0Var.V1;
                qu3 qu3Var2 = r0Var.U1;
                cg2 cg2Var = r0Var.X1;
                e61 e61Var = r0Var.a2;
                if (!e61Var.U) {
                    if (!e61Var.h0) {
                        if (r0Var.b2 == null) {
                            r0Var.U0();
                            break;
                        }
                    } else {
                        e61Var.setLoading(true);
                        if (r0Var.d2 == null) {
                            d0e d0eVar = new d0e();
                            d0eVar.display_author = cg2Var.a.q;
                            d0eVar.emoji_id = r0Var.b2.longValue();
                            d0eVar.title = qu3Var2.getText().toString();
                            d0eVar.prompt = qu3Var.getText().toString();
                            final byte b6 = 1;
                            ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(d0eVar, new mc((byte) 0), new qjf() { // from class: m0
                                @Override // qjf
                                public final void a(Object obj3, Object obj4) {
                                    byte b7 = b6;
                                    ave aveVar2 = aveVar;
                                    r0 r0Var2 = r0Var;
                                    afb afbVar = (afb) obj3;
                                    bvb bvbVar = (bvb) obj4;
                                    switch (b7) {
                                        case 0:
                                            r0Var2.a2.setLoading(false);
                                            if (afbVar == null) {
                                                if (bvbVar != null) {
                                                    qm8.v(r0Var2.Z1, aveVar2, bvbVar, false);
                                                    break;
                                                }
                                            } else {
                                                g gVar = r0Var2.f2;
                                                if (gVar != null) {
                                                    gVar.a(afbVar);
                                                }
                                                r0Var2.dismiss();
                                                break;
                                            }
                                            break;
                                        default:
                                            r0Var2.a2.setLoading(false);
                                            if (afbVar == null) {
                                                if (bvbVar != null) {
                                                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(bvbVar.text);
                                                    FrameLayout frameLayout = r0Var2.Z1;
                                                    if (!equalsIgnoreCase) {
                                                        qm8.v(frameLayout, aveVar2, bvbVar, false);
                                                        break;
                                                    } else {
                                                        a1.n1(new d41(frameLayout, aveVar2), r0Var2.a);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                r0Var2.dismiss();
                                                g gVar2 = r0Var2.e2;
                                                if (gVar2 != null) {
                                                    gVar2.a(afbVar);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        } else {
                            k0e k0eVar = new k0e();
                            k0eVar.flags |= 1;
                            k0eVar.display_author = cg2Var.a.q;
                            k0eVar.tone = hci.b(r0Var.d2);
                            k0eVar.flags |= 2;
                            k0eVar.emoji_id = r0Var.b2.longValue();
                            k0eVar.title = qu3Var2.getText().toString();
                            k0eVar.prompt = qu3Var.getText().toString();
                            final byte b7 = 0;
                            ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(k0eVar, new mc(b7), new qjf() { // from class: m0
                                @Override // qjf
                                public final void a(Object obj3, Object obj4) {
                                    byte b72 = b7;
                                    ave aveVar2 = aveVar;
                                    r0 r0Var2 = r0Var;
                                    afb afbVar = (afb) obj3;
                                    bvb bvbVar = (bvb) obj4;
                                    switch (b72) {
                                        case 0:
                                            r0Var2.a2.setLoading(false);
                                            if (afbVar == null) {
                                                if (bvbVar != null) {
                                                    qm8.v(r0Var2.Z1, aveVar2, bvbVar, false);
                                                    break;
                                                }
                                            } else {
                                                g gVar = r0Var2.f2;
                                                if (gVar != null) {
                                                    gVar.a(afbVar);
                                                }
                                                r0Var2.dismiss();
                                                break;
                                            }
                                            break;
                                        default:
                                            r0Var2.a2.setLoading(false);
                                            if (afbVar == null) {
                                                if (bvbVar != null) {
                                                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(bvbVar.text);
                                                    FrameLayout frameLayout = r0Var2.Z1;
                                                    if (!equalsIgnoreCase) {
                                                        qm8.v(frameLayout, aveVar2, bvbVar, false);
                                                        break;
                                                    } else {
                                                        a1.n1(new d41(frameLayout, aveVar2), r0Var2.a);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                r0Var2.dismiss();
                                                g gVar2 = r0Var2.e2;
                                                if (gVar2 != null) {
                                                    gVar2.a(afbVar);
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
                ((xjf) obj2).a((afb) obj);
                break;
            case 3:
                q5 q5Var = (q5) obj2;
                long n = pth.n(((ywc) obj).peer);
                q5Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null && !hif.C(n)) {
                    Bundle bundle = new Bundle();
                    if (n > 0) {
                        bundle.putLong("user_id", n);
                        if (n == yhf.h(q5Var.a).e()) {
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
                            ei4 filter = s7Var.getFilter();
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
                        o7Var.o(((Integer) view.getTag()).intValue());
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
                        teVar.r(bfVar, -1);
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
                        teVar2.r(bfVar2, -2);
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
                        teVar3.r(bfVar3, -2);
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
                    ui9 ui9Var = bfVar4.u0;
                    if (ui9Var != null) {
                        ui9Var.r(bfVar4, -2);
                    }
                    if (bfVar4.n0) {
                        bfVar4.cancel();
                        break;
                    }
                }
                break;
            case 12:
                ((ny0) ((t25) obj2).a).z0.run();
                ((xjf) obj).a(null);
                break;
            case 13:
                t7 t7Var3 = (t7) obj2;
                pk pkVar = (pk) obj;
                t7Var3.V(null, null);
                t7Var3.P(pkVar.d, false);
                t7Var3.setupPopupRadialSelectors(pkVar.f);
                t7Var3.J(pkVar.e);
                break;
            case 14:
                int intValue = ((Integer) view.getTag()).intValue();
                ((AlertDialog$Builder) obj2).a.M0.run();
                ((l63) obj).onClick(null, intValue);
                break;
            case 15:
                boolean[] zArr = (boolean[]) obj2;
                boolean z2 = !zArr[0];
                zArr[0] = z2;
                ((gg2) view).c(z2, true);
                ((hi) obj).run();
                break;
            case 16:
                ((boolean[]) obj2)[0] = true;
                ((ay0) obj).run();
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
                            ama amaVar = new ama(activity);
                            amaVar.a = 1;
                            amaVar.s = -pm.M(32.0f);
                            kVar.d.v0(amaVar);
                            break;
                        }
                    } else if (kVar.getWebView() != null && !lVar.l0.d0) {
                        if (lVar.m0 != null) {
                            ow0 webView = kVar.getWebView();
                            if (webView != null) {
                                str = webView.getTitle();
                                str2 = webView.getUrl();
                            } else {
                                str = null;
                                str2 = null;
                            }
                            String r = sw0.r(str2);
                            ib ibVar2 = lVar.m0;
                            Bitmap favicon = webView != null ? webView.getFavicon() : null;
                            if (TextUtils.isEmpty(str)) {
                                str = md6.M0(2131742173, null);
                            }
                            String str4 = TextUtils.isEmpty(r) ? "about:blank" : r;
                            ru ruVar = new ru(lVar, r, b4);
                            ec7 ec7Var = new ec7(lVar, kVar, activity, b3);
                            hu huVar = new hu(lVar, b5);
                            hu huVar2 = new hu(lVar, b3);
                            b0 b0Var = new b0(lVar, r, kVar, b2);
                            za zaVar = ibVar2.x;
                            ImageView imageView = ibVar2.f;
                            if (favicon == null) {
                                imageView.setImageResource(R.drawable.msg_language);
                                imageView.setColorFilter(new PorterDuffColorFilter(ibVar2.L, PorterDuff.Mode.SRC_IN));
                                r8 = 0;
                            } else {
                                imageView.setImageDrawable(new BitmapDrawable(ibVar2.getContext().getResources(), favicon));
                                r8 = 0;
                                imageView.setColorFilter((ColorFilter) null);
                            }
                            TextView textView = ibVar2.r;
                            textView.setText(lw3.m(str, textView.getPaint().getFontMetricsInt(), false, r8, 0));
                            try {
                                try {
                                    Uri parse = Uri.parse(str4);
                                    str4 = i4h.x(parse, r8, r8, i4h.a(parse.getHost()), r8);
                                } catch (Exception e) {
                                    xc4.g(e, false);
                                }
                                str3 = URLDecoder.decode(str4.replaceAll("\\+", "%2b"), "UTF-8");
                            } catch (Exception e2) {
                                xc4.g(e2, true);
                                str3 = str4;
                            }
                            TextView textView2 = ibVar2.s;
                            textView2.setText(lw3.m(str3, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            ibVar2.P = ec7Var;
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
                        ycVar.setSelection(0, ycVar.getText().length());
                        ycVar.setScrollX(0);
                        gvVar.z0 = x0Var;
                        gvVar.k(true);
                        break;
                    }
                }
                break;
            case 18:
                ov ovVar = (ov) obj2;
                ik5 ik5Var = (ik5) obj;
                if (ovVar.h == 0) {
                    ovVar.a(1, true);
                    int i2 = ((l) ik5Var).b0;
                    jlb jlbVar = ik5Var.n;
                    e3e e3eVar = new e3e();
                    e3eVar.channel = rd7.k1(jlbVar);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(e3eVar, new e((Object) ovVar, i2, (Object) e3eVar, (Object) jlbVar, (byte) 2));
                    break;
                }
                break;
            case 19:
                d40 d40Var = (d40) obj2;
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
                if (currentTimeMillis - d40Var.I2 > 300) {
                    int i5 = rd7.h1().getInt("speedhint", 0) + 1;
                    if (i5 > 2) {
                        i5 = -10;
                    }
                    rd7.h1().edit().putInt("speedhint", i5).apply();
                    if (i5 >= 0 && d40Var.b != null) {
                        o30 o30Var = new o30(5, null, d40Var.getContext(), false);
                        d40Var.H2 = o30Var;
                        o30Var.setExtraTranslationY(pm.M(6.0f));
                        d40Var.H2.setText(md6.M0(2131744686, null));
                        d40Var.w1.addView(d40Var.H2, f2i.d(-2, -2.0f, 48, 0.0f, 0.0f, 6.0f, 0.0f));
                        d40Var.H2.c(d40Var.N1);
                    }
                }
                d40Var.I2 = currentTimeMillis;
                break;
            case 20:
                ((uv5) obj).v();
                ((d40) obj2).F0(6);
                break;
            case 21:
                hn6 hn6Var = (hn6) obj;
                d40 d40Var2 = ((u30) obj2).J;
                int i6 = d40Var2.a;
                LaunchActivity launchActivity = d40Var2.y2;
                ArrayList arrayList = (ArrayList) rd7.w1(i6).w.get(0);
                if ((arrayList != null ? arrayList.size() : 0) > 10 && !TextUtils.isEmpty(hn6Var.getText().toString())) {
                    String charSequence = hn6Var.getText().toString();
                    if (launchActivity.O().getLastFragment() instanceof dk3) {
                        dk3 dk3Var = (dk3) launchActivity.O().getLastFragment();
                        ArrayList arrayList2 = (ArrayList) dk3Var.getMessagesController().w.get(0);
                        int size = arrayList2 != null ? arrayList2.size() : 0;
                        if (!dk3Var.q2 && (size > 10 || dk3Var.O)) {
                            if (dk3Var.o2) {
                                dk3Var.b0.r.setText(charSequence);
                                dk3Var.b0.r.setSelection(charSequence.length());
                                mj3 mj3Var = dk3Var.G0;
                                if (mj3Var != null && (N = mj3Var.N(3)) >= 0 && dk3Var.G0.getTabsView().getCurrentTabId() != N) {
                                    dk3Var.G0.getTabsView().f(N, N);
                                }
                            } else {
                                dk3Var.y = 3;
                                dk3Var.b0.r.setText(charSequence);
                                dk3Var.b0.r.setSelection(charSequence.length());
                            }
                            d40Var2.dismiss();
                            break;
                        }
                    }
                    dk3 dk3Var2 = new dk3(null);
                    dk3Var2.s2 = charSequence;
                    dk3Var2.y = 3;
                    launchActivity.v0(dk3Var2, false, false);
                    d40Var2.dismiss();
                    break;
                }
                break;
            case 22:
                kd0 kd0Var = (kd0) obj2;
                ((boolean[]) obj)[0] = true;
                kd0Var.M.I1(kd0Var.h0);
                kd0Var.U.dismiss();
                break;
            case 23:
                xd0 xd0Var = (xd0) obj2;
                xd0Var.b(false);
                xd0Var.e.i((yd0) obj);
                break;
            case 24:
                ((du0) obj2).z0((Context) obj, view);
                break;
            case 25:
                xx0 xx0Var = (xx0) obj2;
                wq0 wq0Var = (wq0) obj;
                if (wq0Var.c()) {
                    wq0Var.a();
                } else {
                    File file = wq0Var.d;
                    if (file != null && file.exists()) {
                        File file2 = wq0Var.d;
                        pm.w2(file2, file2.getName(), null, LaunchActivity.N1, null, true);
                    }
                }
                uv5 uv5Var = xx0Var.S0;
                if (uv5Var != null) {
                    uv5Var.v();
                    xx0Var.S0 = null;
                    break;
                }
                break;
            case 26:
                pm.g(((cib) obj2).link);
                d41.b0((ku1) obj).k(false).j();
                break;
            case 27:
                ((b81) ((z71) obj2).f).E0((gg2) obj);
                break;
            case 28:
                j81 j81Var = (j81) obj2;
                r81 r81Var = (r81) obj;
                n81 n81Var = j81Var.f.J;
                if (n81Var != null) {
                    n81Var.r(r81Var.c, r81Var.d, true);
                }
                o8 o8Var = j81Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    break;
                }
                break;
            default:
                fa1 fa1Var = (fa1) obj2;
                ca1 ca1Var = (ca1) obj;
                ArrayList arrayList3 = ca1Var.b;
                if (arrayList3.size() != 1) {
                    boolean z3 = ca1Var.e;
                    HashSet hashSet = new HashSet();
                    int size2 = arrayList3.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj3 = arrayList3.get(i7);
                        i7++;
                        hashSet.add(Long.valueOf(((w8d) obj3).id));
                    }
                    l0c l0cVar = new l0c();
                    l0cVar.msg_id = ((a9c) ca1Var.c.get(0)).id;
                    bf bfVar5 = new bf(3, null, fa1Var.getParentActivity());
                    eke ekeVar = new eke();
                    ekeVar.call = l0cVar;
                    ekeVar.limit = fa1Var.getMessagesController().r4.O3.f();
                    bfVar5.setOnCancelListener(new o91(fa1Var, fa1Var.getConnectionsManager().sendRequest(ekeVar, new n91(fa1Var, bfVar5, hashSet, l0cVar, z3, (byte) 1)), b5));
                    bfVar5.r(600L);
                    break;
                } else {
                    w8d w8dVar = (w8d) arrayList3.get(0);
                    x8d c2 = fa1Var.getMessagesController().c2(w8dVar.id);
                    fa1Var.O = w8dVar;
                    boolean z4 = ca1Var.e;
                    efi.m(w8dVar, z4, z4 || (c2 != null && c2.video_calls_available), fa1Var.getParentActivity(), null, fa1Var.getAccountInstance());
                    break;
                }
        }
    }
}
