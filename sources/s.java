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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                new dv8(42, (ule) obj, ((a1) obj2).getContext()).show();
                break;
            case 1:
                final r0 r0Var = (r0) obj2;
                final ule uleVar = (ule) obj;
                qx3 qx3Var = r0Var.V1;
                qx3 qx3Var2 = r0Var.U1;
                ki2 ki2Var = r0Var.X1;
                w61 w61Var = r0Var.a2;
                if (!w61Var.U) {
                    if (!w61Var.h0) {
                        if (r0Var.b2 == null) {
                            r0Var.U0();
                            break;
                        }
                    } else {
                        w61Var.setLoading(true);
                        if (r0Var.d2 == null) {
                            wqd wqdVar = new wqd();
                            wqdVar.display_author = ki2Var.a.q;
                            wqdVar.emoji_id = r0Var.b2.longValue();
                            wqdVar.title = qx3Var2.getText().toString();
                            wqdVar.prompt = qx3Var.getText().toString();
                            final byte b6 = 1;
                            ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(wqdVar, new lc((byte) 0), new nbf() { // from class: m0
                                @Override // nbf
                                public final void a(Object obj3, Object obj4) {
                                    byte b7 = b6;
                                    ule uleVar2 = uleVar;
                                    r0 r0Var2 = r0Var;
                                    srb srbVar = (srb) obj3;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                                    switch (b7) {
                                        case 0:
                                            r0Var2.a2.setLoading(false);
                                            if (srbVar == null) {
                                                if (tL_error != null) {
                                                    nu8.v(r0Var2.Z1, uleVar2, tL_error, false);
                                                    break;
                                                }
                                            } else {
                                                g gVar = r0Var2.f2;
                                                if (gVar != null) {
                                                    gVar.a(srbVar);
                                                }
                                                r0Var2.dismiss();
                                                break;
                                            }
                                            break;
                                        default:
                                            r0Var2.a2.setLoading(false);
                                            if (srbVar == null) {
                                                if (tL_error != null) {
                                                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                                                    FrameLayout frameLayout = r0Var2.Z1;
                                                    if (!equalsIgnoreCase) {
                                                        nu8.v(frameLayout, uleVar2, tL_error, false);
                                                        break;
                                                    } else {
                                                        a1.n1(new v41(frameLayout, uleVar2), r0Var2.a);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                r0Var2.dismiss();
                                                g gVar2 = r0Var2.e2;
                                                if (gVar2 != null) {
                                                    gVar2.a(srbVar);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        } else {
                            drd drdVar = new drd();
                            drdVar.flags |= 1;
                            drdVar.display_author = ki2Var.a.q;
                            drdVar.tone = e3i.b(r0Var.d2);
                            drdVar.flags |= 2;
                            drdVar.emoji_id = r0Var.b2.longValue();
                            drdVar.flags |= 4;
                            drdVar.title = qx3Var2.getText().toString();
                            drdVar.flags |= 8;
                            drdVar.prompt = qx3Var.getText().toString();
                            final byte b7 = 0;
                            ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(drdVar, new lc(b7), new nbf() { // from class: m0
                                @Override // nbf
                                public final void a(Object obj3, Object obj4) {
                                    byte b72 = b7;
                                    ule uleVar2 = uleVar;
                                    r0 r0Var2 = r0Var;
                                    srb srbVar = (srb) obj3;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                                    switch (b72) {
                                        case 0:
                                            r0Var2.a2.setLoading(false);
                                            if (srbVar == null) {
                                                if (tL_error != null) {
                                                    nu8.v(r0Var2.Z1, uleVar2, tL_error, false);
                                                    break;
                                                }
                                            } else {
                                                g gVar = r0Var2.f2;
                                                if (gVar != null) {
                                                    gVar.a(srbVar);
                                                }
                                                r0Var2.dismiss();
                                                break;
                                            }
                                            break;
                                        default:
                                            r0Var2.a2.setLoading(false);
                                            if (srbVar == null) {
                                                if (tL_error != null) {
                                                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                                                    FrameLayout frameLayout = r0Var2.Z1;
                                                    if (!equalsIgnoreCase) {
                                                        nu8.v(frameLayout, uleVar2, tL_error, false);
                                                        break;
                                                    } else {
                                                        a1.n1(new v41(frameLayout, uleVar2), r0Var2.a);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                r0Var2.dismiss();
                                                g gVar2 = r0Var2.e2;
                                                if (gVar2 != null) {
                                                    gVar2.a(srbVar);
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
                ((ubf) obj2).a((srb) obj);
                break;
            case 3:
                o5 o5Var = (o5) obj2;
                long n = gj3.n(((rsc) obj).peer);
                o5Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null && !faf.C(n)) {
                    Bundle bundle = new Bundle();
                    if (n > 0) {
                        bundle.putLong("user_id", n);
                        if (n == t9f.h(o5Var.a).e()) {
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
                            lm4 filter = q7Var.getFilter();
                            r7Var.K(filter);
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
                    r7Var.F();
                    break;
                }
                break;
            case 5:
                p7 p7Var = (p7) obj2;
                r7 r7Var2 = (r7) obj;
                if (r7Var2.z() && p7Var.f) {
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
                    ns9 ns9Var = zeVar4.u0;
                    if (ns9Var != null) {
                        ns9Var.u(zeVar4, -2);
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
                r7Var3.V(null, null);
                r7Var3.P(nkVar.d, false);
                r7Var3.setupPopupRadialSelectors(nkVar.f);
                r7Var3.J(nkVar.e);
                break;
            case 13:
                ((dz0) ((j75) obj2).b).z0.run();
                ((ubf) obj).a(null);
                break;
            case 14:
                int intValue = ((Integer) view.getTag()).intValue();
                ((AlertDialog$Builder) obj2).a.M0.run();
                ((e93) obj).onClick(null, intValue);
                break;
            case 15:
                boolean[] zArr = (boolean[]) obj2;
                boolean z2 = !zArr[0];
                zArr[0] = z2;
                ((oi2) view).c(z2, true);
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
                            oxa oxaVar = new oxa(activity);
                            oxaVar.a = 1;
                            oxaVar.s = -nm.M(32.0f);
                            kVar.d.v0(oxaVar);
                            break;
                        }
                    } else if (kVar.getWebView() != null && !lVar.l0.d0) {
                        if (lVar.m0 != null) {
                            dx0 webView = kVar.getWebView();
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
                                str = fj6.M0(2131742237, null);
                            }
                            String str4 = TextUtils.isEmpty(r) ? "about:blank" : r;
                            pu puVar = new pu(lVar, r, b4);
                            xi7 xi7Var = new xi7(lVar, kVar, activity, b3);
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
                            textView.setText(oz3.m(str, textView.getPaint().getFontMetricsInt(), false, r9, 0));
                            try {
                                try {
                                    Uri parse = Uri.parse(str4);
                                    str4 = f21.x(parse, r9, r9, f21.a(parse.getHost()), r9);
                                } catch (Exception e) {
                                    ug4.g(e, false);
                                }
                                str3 = URLDecoder.decode(str4.replaceAll("\\+", "%2b"), "UTF-8");
                            } catch (Exception e2) {
                                ug4.g(e2, true);
                                str3 = str4;
                            }
                            TextView textView2 = gbVar2.s;
                            b4 = 0;
                            textView2.setText(oz3.m(str3, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            gbVar2.P = xi7Var;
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
                mp5 mp5Var = (mp5) obj;
                if (nvVar.h == 0) {
                    nvVar.a(1, true);
                    int i2 = ((l) mp5Var).b0;
                    bxb bxbVar = mp5Var.n;
                    xtd xtdVar = new xtd();
                    xtdVar.channel = mk7.k1(bxbVar);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(xtdVar, new e((Object) nvVar, i2, (Object) xtdVar, (Object) bxbVar, (byte) 2));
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
                    int i5 = mk7.h1().getInt("speedhint", 0) + 1;
                    if (i5 > 2) {
                        i5 = -10;
                    }
                    mk7.h1().edit().putInt("speedhint", i5).apply();
                    if (i5 >= 0 && j40Var.b != null) {
                        u30 u30Var = new u30(5, null, j40Var.getContext(), false);
                        j40Var.H2 = u30Var;
                        u30Var.setExtraTranslationY(nm.M(6.0f));
                        j40Var.H2.setText(fj6.M0(2131744689, null));
                        j40Var.w1.addView(j40Var.H2, euh.d(-2, -2.0f, 48, 0.0f, 0.0f, 6.0f, 0.0f));
                        j40Var.H2.c(j40Var.N1);
                    }
                }
                j40Var.I2 = currentTimeMillis;
                break;
            case 20:
                ((h16) obj).v();
                ((j40) obj2).F0(6);
                break;
            case 21:
                it6 it6Var = (it6) obj;
                j40 j40Var2 = ((a40) obj2).J;
                int i6 = j40Var2.a;
                LaunchActivity launchActivity = j40Var2.y2;
                ArrayList arrayList = (ArrayList) mk7.w1(i6).w.get(0);
                if ((arrayList != null ? arrayList.size() : 0) > 10 && !TextUtils.isEmpty(it6Var.getText().toString())) {
                    String charSequence = it6Var.getText().toString();
                    if (launchActivity.O().getLastFragment() instanceof an3) {
                        an3 an3Var = (an3) launchActivity.O().getLastFragment();
                        ArrayList arrayList2 = (ArrayList) an3Var.getMessagesController().w.get(0);
                        int size = arrayList2 != null ? arrayList2.size() : 0;
                        if (!an3Var.q2 && (size > 10 || an3Var.O)) {
                            if (an3Var.o2) {
                                an3Var.b0.r.setText(charSequence);
                                an3Var.b0.r.setSelection(charSequence.length());
                                im3 im3Var = an3Var.G0;
                                if (im3Var != null && (N = im3Var.N(3)) >= 0 && an3Var.G0.getTabsView().getCurrentTabId() != N) {
                                    an3Var.G0.getTabsView().f(N, N);
                                }
                            } else {
                                an3Var.y = 3;
                                an3Var.b0.r.setText(charSequence);
                                an3Var.b0.r.setSelection(charSequence.length());
                            }
                            j40Var2.dismiss();
                            break;
                        }
                    }
                    an3 an3Var2 = new an3(null);
                    an3Var2.s2 = charSequence;
                    an3Var2.y = 3;
                    launchActivity.v0(an3Var2, false, false);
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
                h16 h16Var = ny0Var.S0;
                if (h16Var != null) {
                    h16Var.v();
                    ny0Var.S0 = null;
                    break;
                }
                break;
            case 26:
                nm.g(((eub) obj2).link);
                v41.b0((yv1) obj).k(false).j();
                break;
            case 27:
                ((t81) ((r81) obj2).f).E0((oi2) obj);
                break;
            case 28:
                b91 b91Var = (b91) obj2;
                j91 j91Var = (j91) obj;
                f91 f91Var = b91Var.f.J;
                if (f91Var != null) {
                    f91Var.a(j91Var.c, j91Var.d, true);
                }
                m8 m8Var = b91Var.a;
                if (m8Var != null) {
                    m8Var.d(true);
                    break;
                }
                break;
            default:
                ab1 ab1Var = (ab1) obj2;
                xa1 xa1Var = (xa1) obj;
                ArrayList arrayList3 = xa1Var.b;
                if (arrayList3.size() != 1) {
                    boolean z3 = xa1Var.e;
                    HashSet hashSet = new HashSet();
                    int size2 = arrayList3.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj3 = arrayList3.get(i7);
                        i7++;
                        hashSet.add(Long.valueOf(((k2d) obj3).id));
                    }
                    a7c a7cVar = new a7c();
                    a7cVar.msg_id = ((TLRPC.Message) xa1Var.c.get(0)).id;
                    ze zeVar5 = new ze(3, null, ab1Var.getParentActivity());
                    vae vaeVar = new vae();
                    vaeVar.call = a7cVar;
                    vaeVar.limit = ab1Var.getMessagesController().r4.O3.f();
                    zeVar5.setOnCancelListener(new ia1(ab1Var, ab1Var.getConnectionsManager().sendRequest(vaeVar, new ha1(ab1Var, zeVar5, hashSet, a7cVar, z3, (byte) 1)), b5));
                    zeVar5.r(600L);
                    break;
                } else {
                    k2d k2dVar = (k2d) arrayList3.get(0);
                    l2d c2 = ab1Var.getMessagesController().c2(k2dVar.id);
                    ab1Var.O = k2dVar;
                    boolean z4 = xa1Var.e;
                    ulf.m(k2dVar, z4, z4 || (c2 != null && c2.video_calls_available), ab1Var.getParentActivity(), null, ab1Var.getAccountInstance());
                    break;
                }
        }
    }
}
