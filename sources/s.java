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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
                new lt8(42, (wie) obj, ((a1) obj2).getContext()).show();
                break;
            case 1:
                final r0 r0Var = (r0) obj2;
                final wie wieVar = (wie) obj;
                px3 px3Var = r0Var.V1;
                px3 px3Var2 = r0Var.U1;
                ji2 ji2Var = r0Var.X1;
                v61 v61Var = r0Var.a2;
                if (!v61Var.U) {
                    if (!v61Var.h0) {
                        if (r0Var.b2 == null) {
                            r0Var.U0();
                            break;
                        }
                    } else {
                        v61Var.setLoading(true);
                        if (r0Var.d2 == null) {
                            bod bodVar = new bod();
                            bodVar.display_author = ji2Var.a.q;
                            bodVar.emoji_id = r0Var.b2.longValue();
                            bodVar.title = px3Var2.getText().toString();
                            bodVar.prompt = px3Var.getText().toString();
                            final byte b6 = 1;
                            ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(bodVar, new lc((byte) 0), new w7f() { // from class: m0
                                @Override // w7f
                                public final void a(Object obj3, Object obj4) {
                                    byte b7 = b6;
                                    wie wieVar2 = wieVar;
                                    r0 r0Var2 = r0Var;
                                    lpb lpbVar = (lpb) obj3;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                                    switch (b7) {
                                        case 0:
                                            r0Var2.a2.setLoading(false);
                                            if (lpbVar == null) {
                                                if (tL_error != null) {
                                                    vs8.v(r0Var2.Z1, wieVar2, tL_error, false);
                                                    break;
                                                }
                                            } else {
                                                g gVar = r0Var2.f2;
                                                if (gVar != null) {
                                                    gVar.a(lpbVar);
                                                }
                                                r0Var2.dismiss();
                                                break;
                                            }
                                            break;
                                        default:
                                            r0Var2.a2.setLoading(false);
                                            if (lpbVar == null) {
                                                if (tL_error != null) {
                                                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                                                    FrameLayout frameLayout = r0Var2.Z1;
                                                    if (!equalsIgnoreCase) {
                                                        vs8.v(frameLayout, wieVar2, tL_error, false);
                                                        break;
                                                    } else {
                                                        a1.n1(new u41(frameLayout, wieVar2), r0Var2.a);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                r0Var2.dismiss();
                                                g gVar2 = r0Var2.e2;
                                                if (gVar2 != null) {
                                                    gVar2.a(lpbVar);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        } else {
                            iod iodVar = new iod();
                            iodVar.flags |= 1;
                            iodVar.display_author = ji2Var.a.q;
                            iodVar.tone = ozh.b(r0Var.d2);
                            iodVar.flags |= 2;
                            iodVar.emoji_id = r0Var.b2.longValue();
                            iodVar.flags |= 4;
                            iodVar.title = px3Var2.getText().toString();
                            iodVar.flags |= 8;
                            iodVar.prompt = px3Var.getText().toString();
                            final byte b7 = 0;
                            ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(iodVar, new lc(b7), new w7f() { // from class: m0
                                @Override // w7f
                                public final void a(Object obj3, Object obj4) {
                                    byte b72 = b7;
                                    wie wieVar2 = wieVar;
                                    r0 r0Var2 = r0Var;
                                    lpb lpbVar = (lpb) obj3;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                                    switch (b72) {
                                        case 0:
                                            r0Var2.a2.setLoading(false);
                                            if (lpbVar == null) {
                                                if (tL_error != null) {
                                                    vs8.v(r0Var2.Z1, wieVar2, tL_error, false);
                                                    break;
                                                }
                                            } else {
                                                g gVar = r0Var2.f2;
                                                if (gVar != null) {
                                                    gVar.a(lpbVar);
                                                }
                                                r0Var2.dismiss();
                                                break;
                                            }
                                            break;
                                        default:
                                            r0Var2.a2.setLoading(false);
                                            if (lpbVar == null) {
                                                if (tL_error != null) {
                                                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                                                    FrameLayout frameLayout = r0Var2.Z1;
                                                    if (!equalsIgnoreCase) {
                                                        vs8.v(frameLayout, wieVar2, tL_error, false);
                                                        break;
                                                    } else {
                                                        a1.n1(new u41(frameLayout, wieVar2), r0Var2.a);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                r0Var2.dismiss();
                                                g gVar2 = r0Var2.e2;
                                                if (gVar2 != null) {
                                                    gVar2.a(lpbVar);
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
                ((d8f) obj2).a((lpb) obj);
                break;
            case 3:
                o5 o5Var = (o5) obj2;
                long n = fj3.n(((zpc) obj).peer);
                o5Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null && !n6f.C(n)) {
                    Bundle bundle = new Bundle();
                    if (n > 0) {
                        bundle.putLong("user_id", n);
                        if (n == b6f.h(o5Var.a).e()) {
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
                r7 r7Var = (r7) obj2;
                q7 q7Var = (q7) obj;
                int indexOf = r7Var.k0.indexOf(q7Var.getFilter());
                if (r7Var.l0 == indexOf) {
                    if (q7Var.getFilter().h) {
                        if (!q7Var.a.f) {
                            q7Var.setSelectedForDelete(true);
                            break;
                        } else {
                            km4 filter = q7Var.getFilter();
                            r7Var.J(filter);
                            n7 n7Var = r7Var.L;
                            if (n7Var != null) {
                                n7Var.j(filter);
                                r7Var.L.l(r7Var.e);
                                break;
                            }
                        }
                    }
                } else {
                    r7Var.l0 = indexOf;
                    r7Var.E();
                    break;
                }
                break;
            case 5:
                p7 p7Var = (p7) obj2;
                r7 r7Var2 = (r7) obj;
                if (r7Var2.y() && p7Var.f) {
                    if (!r7Var2.a0) {
                        r7Var2.a0 = true;
                        r7Var2.r();
                    }
                }
                r6 r6Var = r7Var2.c;
                if (r6Var == null) {
                    m7 m7Var = r7Var2.T;
                    if (m7Var != null) {
                        m7Var.h(((Integer) view.getTag()).intValue());
                        break;
                    }
                } else {
                    r6Var.n(((Integer) view.getTag()).intValue());
                    break;
                }
                break;
            case 6:
                gb gbVar = (gb) obj2;
                gbVar.b = true;
                ((pu) obj).run();
                gbVar.x.j3.O(true);
                break;
            case 7:
                ((dc) obj2).O0((Context) obj);
                break;
            case 8:
                ze zeVar = (ze) obj2;
                if (!((je) obj).a) {
                    re reVar = zeVar.q0;
                    if (reVar != null) {
                        reVar.u(zeVar, -1);
                    }
                    if (zeVar.n0) {
                        zeVar.dismiss();
                        break;
                    }
                }
                break;
            case 9:
                ze zeVar2 = (ze) obj2;
                if (!((je) obj).a) {
                    re reVar2 = zeVar2.s0;
                    if (reVar2 != null) {
                        reVar2.u(zeVar2, -2);
                    }
                    if (zeVar2.n0) {
                        zeVar2.cancel();
                        break;
                    }
                }
                break;
            case 10:
                ze zeVar3 = (ze) obj2;
                if (!((je) obj).a) {
                    re reVar3 = zeVar3.w0;
                    if (reVar3 != null) {
                        reVar3.u(zeVar3, -2);
                    }
                    if (zeVar3.n0) {
                        zeVar3.dismiss();
                        break;
                    }
                }
                break;
            case 11:
                ze zeVar4 = (ze) obj2;
                if (!((je) obj).a) {
                    uq9 uq9Var = zeVar4.u0;
                    if (uq9Var != null) {
                        uq9Var.u(zeVar4, -2);
                    }
                    if (zeVar4.n0) {
                        zeVar4.cancel();
                        break;
                    }
                }
                break;
            case 12:
                r7 r7Var3 = (r7) obj2;
                nk nkVar = (nk) obj;
                r7Var3.U(null, null);
                r7Var3.O(nkVar.d, false);
                r7Var3.setupPopupRadialSelectors(nkVar.f);
                r7Var3.I(nkVar.e);
                break;
            case 13:
                ((dz0) ((i75) obj2).b).z0.run();
                ((d8f) obj).a(null);
                break;
            case 14:
                int intValue = ((Integer) view.getTag()).intValue();
                ((AlertDialog$Builder) obj2).a.M0.run();
                ((d93) obj).onClick(null, intValue);
                break;
            case 15:
                boolean[] zArr = (boolean[]) obj2;
                boolean z2 = !zArr[0];
                zArr[0] = z2;
                ((ni2) view).c(z2, true);
                ((di) obj).run();
                break;
            case 16:
                ((boolean[]) obj2)[0] = true;
                ((qy0) obj).run();
                break;
            case 17:
                l lVar = (l) obj2;
                Activity activity = (Activity) obj;
                ay ayVar = lVar.O;
                if (!lVar.l0.E0) {
                    k kVar = lVar.y0[0];
                    if (!kVar.e()) {
                        if (ayVar == null) {
                            kVar.b.E0(0);
                            break;
                        } else {
                            tva tvaVar = new tva(activity);
                            tvaVar.a = 1;
                            tvaVar.s = -nm.M(32.0f);
                            kVar.d.v0(tvaVar);
                            break;
                        }
                    } else if (kVar.getWebView() != null && !lVar.l0.d0) {
                        if (lVar.m0 != null) {
                            cx0 webView = kVar.getWebView();
                            if (webView != null) {
                                str = webView.getTitle();
                                str2 = webView.getUrl();
                            } else {
                                str = null;
                                str2 = null;
                            }
                            String r = hx0.r(str2);
                            gb gbVar2 = lVar.m0;
                            Bitmap favicon = webView != null ? webView.getFavicon() : null;
                            if (TextUtils.isEmpty(str)) {
                                str = ki6.M0(2131742272, null);
                            }
                            String str4 = TextUtils.isEmpty(r) ? "about:blank" : r;
                            pu puVar = new pu(lVar, r, b4);
                            sh7 sh7Var = new sh7(lVar, kVar, activity, b3);
                            gu guVar = new gu(lVar, b5);
                            gu guVar2 = new gu(lVar, b3);
                            b0 b0Var = new b0(lVar, r, kVar, b2);
                            xa xaVar = gbVar2.x;
                            ImageView imageView = gbVar2.f;
                            if (favicon == null) {
                                imageView.setImageResource(R.drawable.msg_language);
                                imageView.setColorFilter(new PorterDuffColorFilter(gbVar2.L, PorterDuff.Mode.SRC_IN));
                                r9 = 0;
                            } else {
                                imageView.setImageDrawable(new BitmapDrawable(gbVar2.getContext().getResources(), favicon));
                                r9 = 0;
                                imageView.setColorFilter((ColorFilter) null);
                            }
                            TextView textView = gbVar2.r;
                            textView.setText(nz3.m(str, textView.getPaint().getFontMetricsInt(), false, r9, 0));
                            try {
                                try {
                                    Uri parse = Uri.parse(str4);
                                    str4 = e21.x(parse, r9, r9, e21.a(parse.getHost()), r9);
                                } catch (Exception e) {
                                    tg4.g(e, false);
                                }
                                str3 = URLDecoder.decode(str4.replaceAll("\\+", "%2b"), "UTF-8");
                            } catch (Exception e2) {
                                tg4.g(e2, true);
                                str3 = str4;
                            }
                            TextView textView2 = gbVar2.s;
                            b4 = 0;
                            textView2.setText(nz3.m(str3, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            gbVar2.P = sh7Var;
                            gbVar2.Q = guVar;
                            gbVar2.R = guVar2;
                            gbVar2.e.setOnClickListener(new s(gbVar2, puVar, (byte) 6));
                            gbVar2.n.setOnClickListener(b0Var);
                            gbVar2.b = false;
                            gbVar2.setInput(null);
                            xaVar.j3.O(true);
                            xaVar.B0(0);
                        }
                        fv fvVar = lVar.l0;
                        x0 x0Var = new x0(kVar, activity, (byte) 4);
                        wc wcVar = fvVar.f0;
                        wcVar.setText("");
                        wcVar.setSelection(b4, wcVar.getText().length());
                        wcVar.setScrollX(b4);
                        fvVar.z0 = x0Var;
                        fvVar.k(true);
                        break;
                    }
                }
                break;
            case 18:
                nv nvVar = (nv) obj2;
                kp5 kp5Var = (kp5) obj;
                if (nvVar.h == 0) {
                    nvVar.a(1, true);
                    int i2 = ((l) kp5Var).b0;
                    tub tubVar = kp5Var.n;
                    crd crdVar = new crd();
                    crdVar.channel = gj7.k1(tubVar);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(crdVar, new e((Object) nvVar, i2, (Object) crdVar, (Object) tubVar, (byte) 2));
                    break;
                }
                break;
            case 19:
                j40 j40Var = (j40) obj2;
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
                if (currentTimeMillis - j40Var.I2 > 300) {
                    int i5 = gj7.h1().getInt("speedhint", 0) + 1;
                    if (i5 > 2) {
                        i5 = -10;
                    }
                    gj7.h1().edit().putInt("speedhint", i5).apply();
                    if (i5 >= 0 && j40Var.b != null) {
                        u30 u30Var = new u30(5, null, j40Var.getContext(), false);
                        j40Var.H2 = u30Var;
                        u30Var.setExtraTranslationY(nm.M(6.0f));
                        j40Var.H2.setText(ki6.M0(2131744722, null));
                        j40Var.w1.addView(j40Var.H2, nqh.d(-2, -2.0f, 48, 0.0f, 0.0f, 6.0f, 0.0f));
                        j40Var.H2.c(j40Var.N1);
                    }
                }
                j40Var.I2 = currentTimeMillis;
                break;
            case 20:
                ((g16) obj).v();
                ((j40) obj2).F0(6);
                break;
            case 21:
                bs6 bs6Var = (bs6) obj;
                j40 j40Var2 = ((a40) obj2).J;
                int i6 = j40Var2.a;
                LaunchActivity launchActivity = j40Var2.y2;
                ArrayList arrayList = (ArrayList) gj7.w1(i6).w.get(0);
                if ((arrayList != null ? arrayList.size() : 0) > 10 && !TextUtils.isEmpty(bs6Var.getText().toString())) {
                    String charSequence = bs6Var.getText().toString();
                    if (launchActivity.O().getLastFragment() instanceof zm3) {
                        zm3 zm3Var = (zm3) launchActivity.O().getLastFragment();
                        ArrayList arrayList2 = (ArrayList) zm3Var.getMessagesController().w.get(0);
                        int size = arrayList2 != null ? arrayList2.size() : 0;
                        if (!zm3Var.q2 && (size > 10 || zm3Var.O)) {
                            if (zm3Var.o2) {
                                zm3Var.b0.r.setText(charSequence);
                                zm3Var.b0.r.setSelection(charSequence.length());
                                hm3 hm3Var = zm3Var.G0;
                                if (hm3Var != null && (N = hm3Var.N(3)) >= 0 && zm3Var.G0.getTabsView().getCurrentTabId() != N) {
                                    zm3Var.G0.getTabsView().f(N, N);
                                }
                            } else {
                                zm3Var.y = 3;
                                zm3Var.b0.r.setText(charSequence);
                                zm3Var.b0.r.setSelection(charSequence.length());
                            }
                            j40Var2.dismiss();
                            break;
                        }
                    }
                    zm3 zm3Var2 = new zm3(null);
                    zm3Var2.s2 = charSequence;
                    zm3Var2.y = 3;
                    launchActivity.v0(zm3Var2, false, false);
                    j40Var2.dismiss();
                    break;
                }
                break;
            case 22:
                qd0 qd0Var = (qd0) obj2;
                ((boolean[]) obj)[0] = true;
                qd0Var.M.I1(qd0Var.h0);
                qd0Var.U.dismiss();
                break;
            case 23:
                de0 de0Var = (de0) obj2;
                de0Var.b(false);
                de0Var.e.g((ee0) obj);
                break;
            case 24:
                ((ru0) obj2).z0((Context) obj, view);
                break;
            case 25:
                ny0 ny0Var = (ny0) obj2;
                hr0 hr0Var = (hr0) obj;
                if (hr0Var.c()) {
                    hr0Var.a();
                } else {
                    File file = hr0Var.d;
                    if (file != null && file.exists()) {
                        File file2 = hr0Var.d;
                        nm.w2(file2, file2.getName(), null, LaunchActivity.N1, null, true);
                    }
                }
                g16 g16Var = ny0Var.S0;
                if (g16Var != null) {
                    g16Var.v();
                    ny0Var.S0 = null;
                    break;
                }
                break;
            case 26:
                nm.g(((wrb) obj2).link);
                u41.b0((yv1) obj).k(false).j();
                break;
            case 27:
                ((s81) ((q81) obj2).f).E0((ni2) obj);
                break;
            case 28:
                a91 a91Var = (a91) obj2;
                i91 i91Var = (i91) obj;
                e91 e91Var = a91Var.f.J;
                if (e91Var != null) {
                    e91Var.a(i91Var.c, i91Var.d, true);
                }
                m8 m8Var = a91Var.a;
                if (m8Var != null) {
                    m8Var.d(true);
                    break;
                }
                break;
            default:
                za1 za1Var = (za1) obj2;
                wa1 wa1Var = (wa1) obj;
                ArrayList arrayList3 = wa1Var.b;
                if (arrayList3.size() != 1) {
                    boolean z3 = wa1Var.e;
                    HashSet hashSet = new HashSet();
                    int size2 = arrayList3.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj3 = arrayList3.get(i7);
                        i7++;
                        hashSet.add(Long.valueOf(((qzc) obj3).id));
                    }
                    j4c j4cVar = new j4c();
                    j4cVar.msg_id = ((TLRPC.Message) wa1Var.c.get(0)).id;
                    ze zeVar5 = new ze(3, null, za1Var.getParentActivity());
                    y7e y7eVar = new y7e();
                    y7eVar.call = j4cVar;
                    y7eVar.limit = za1Var.getMessagesController().r4.M3.f();
                    zeVar5.setOnCancelListener(new ha1(za1Var, za1Var.getConnectionsManager().sendRequest(y7eVar, new ga1(za1Var, zeVar5, hashSet, j4cVar, z3, (byte) 1)), b5));
                    zeVar5.r(600L);
                    break;
                } else {
                    qzc qzcVar = (qzc) arrayList3.get(0);
                    rzc c2 = za1Var.getMessagesController().c2(qzcVar.id);
                    za1Var.O = qzcVar;
                    boolean z4 = wa1Var.e;
                    yhf.m(qzcVar, z4, z4 || (c2 != null && c2.video_calls_available), za1Var.getParentActivity(), null, za1Var.getAccountInstance());
                    break;
                }
        }
    }
}
