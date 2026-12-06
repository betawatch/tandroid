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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class t implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ t(Object obj, Object obj2, byte b) {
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
                new tr8(42, (nvb) obj, ((b1) obj2).getContext()).show();
                break;
            case 1:
                final s0 s0Var = (s0) obj2;
                final nvb nvbVar = (nvb) obj;
                hw3 hw3Var = s0Var.S1;
                hw3 hw3Var2 = s0Var.R1;
                ii2 ii2Var = s0Var.U1;
                g61 g61Var = s0Var.X1;
                if (!g61Var.R) {
                    if (!g61Var.e0) {
                        if (s0Var.Y1 == null) {
                            s0Var.T0();
                            break;
                        }
                    } else {
                        g61Var.setLoading(true);
                        if (s0Var.a2 == null) {
                            TL_aicompose.createTone createtone = new TL_aicompose.createTone();
                            createtone.display_author = ii2Var.a.q;
                            createtone.emoji_id = s0Var.Y1.longValue();
                            createtone.title = hw3Var2.getText().toString();
                            createtone.prompt = hw3Var.getText().toString();
                            final byte b6 = 1;
                            ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(createtone, new sc((byte) 0), new fkc() { // from class: n0
                                @Override // fkc
                                public final void a(Object obj3, Object obj4) {
                                    byte b7 = b6;
                                    nvb nvbVar2 = nvbVar;
                                    s0 s0Var2 = s0Var;
                                    TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj3;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                                    switch (b7) {
                                        case 0:
                                            s0Var2.X1.setLoading(false);
                                            if (aiComposeTone == null) {
                                                if (tL_error != null) {
                                                    er8.u(s0Var2.W1, nvbVar2, tL_error, false);
                                                    break;
                                                }
                                            } else {
                                                h hVar = s0Var2.c2;
                                                if (hVar != null) {
                                                    hVar.a(aiComposeTone);
                                                }
                                                s0Var2.dismiss();
                                                break;
                                            }
                                            break;
                                        default:
                                            s0Var2.X1.setLoading(false);
                                            if (aiComposeTone == null) {
                                                if (tL_error != null) {
                                                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                                                    FrameLayout frameLayout = s0Var2.W1;
                                                    if (!equalsIgnoreCase) {
                                                        er8.u(frameLayout, nvbVar2, tL_error, false);
                                                        break;
                                                    } else {
                                                        b1.m1(new h41(frameLayout, nvbVar2), s0Var2.a);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                s0Var2.dismiss();
                                                h hVar2 = s0Var2.b2;
                                                if (hVar2 != null) {
                                                    hVar2.a(aiComposeTone);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        } else {
                            TL_aicompose.updateTone updatetone = new TL_aicompose.updateTone();
                            updatetone.flags |= 1;
                            updatetone.display_author = ii2Var.a.q;
                            updatetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.a2);
                            updatetone.flags |= 2;
                            updatetone.emoji_id = s0Var.Y1.longValue();
                            updatetone.flags |= 4;
                            updatetone.title = hw3Var2.getText().toString();
                            updatetone.flags |= 8;
                            updatetone.prompt = hw3Var.getText().toString();
                            final byte b7 = 0;
                            ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(updatetone, new sc(b7), new fkc() { // from class: n0
                                @Override // fkc
                                public final void a(Object obj3, Object obj4) {
                                    byte b72 = b7;
                                    nvb nvbVar2 = nvbVar;
                                    s0 s0Var2 = s0Var;
                                    TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj3;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                                    switch (b72) {
                                        case 0:
                                            s0Var2.X1.setLoading(false);
                                            if (aiComposeTone == null) {
                                                if (tL_error != null) {
                                                    er8.u(s0Var2.W1, nvbVar2, tL_error, false);
                                                    break;
                                                }
                                            } else {
                                                h hVar = s0Var2.c2;
                                                if (hVar != null) {
                                                    hVar.a(aiComposeTone);
                                                }
                                                s0Var2.dismiss();
                                                break;
                                            }
                                            break;
                                        default:
                                            s0Var2.X1.setLoading(false);
                                            if (aiComposeTone == null) {
                                                if (tL_error != null) {
                                                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                                                    FrameLayout frameLayout = s0Var2.W1;
                                                    if (!equalsIgnoreCase) {
                                                        er8.u(frameLayout, nvbVar2, tL_error, false);
                                                        break;
                                                    } else {
                                                        b1.m1(new h41(frameLayout, nvbVar2), s0Var2.a);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                s0Var2.dismiss();
                                                h hVar2 = s0Var2.b2;
                                                if (hVar2 != null) {
                                                    hVar2.a(aiComposeTone);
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
                ((mkc) obj2).a((TL_aicompose.AiComposeTone) obj);
                break;
            case 3:
                p5 p5Var = (p5) obj2;
                long n = ai3.n(((TL_stars.TL_StarGiftAuctionAcquiredGift) obj).peer);
                p5Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null && !ijc.C(n)) {
                    Bundle bundle = new Bundle();
                    if (n > 0) {
                        bundle.putLong("user_id", n);
                        if (n == uic.h(p5Var.a).e()) {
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
                    S.presentFragment(new ProfileActivity(bundle, null));
                    break;
                }
                break;
            case 4:
                t7 t7Var = (t7) obj2;
                s7 s7Var = (s7) obj;
                int indexOf = t7Var.h0.indexOf(s7Var.getFilter());
                if (t7Var.i0 == indexOf) {
                    if (s7Var.getFilter().h) {
                        if (!s7Var.a.f) {
                            s7Var.setSelectedForDelete(true);
                            break;
                        } else {
                            xk4 filter = s7Var.getFilter();
                            t7Var.J(filter);
                            p7 p7Var = t7Var.I;
                            if (p7Var != null) {
                                p7Var.j(filter);
                                t7Var.I.l(t7Var.e);
                                break;
                            }
                        }
                    }
                } else {
                    t7Var.i0 = indexOf;
                    t7Var.E();
                    break;
                }
                break;
            case 5:
                r7 r7Var = (r7) obj2;
                t7 t7Var2 = (t7) obj;
                if (t7Var2.y() && r7Var.f) {
                    if (!t7Var2.U) {
                        t7Var2.U = true;
                        t7Var2.r();
                    }
                }
                s6 s6Var = t7Var2.c;
                if (s6Var == null) {
                    o7 o7Var = t7Var2.Q;
                    if (o7Var != null) {
                        o7Var.g(((Integer) view.getTag()).intValue());
                        break;
                    }
                } else {
                    s6Var.o(((Integer) view.getTag()).intValue());
                    break;
                }
                break;
            case 6:
                hb hbVar = (hb) obj2;
                hbVar.b = true;
                ((xt) obj).run();
                hbVar.x.h3.O(true);
                break;
            case 7:
                ((ec) obj2).G0((Context) obj);
                break;
            case 8:
                wd wdVar = (wd) obj2;
                if (!((md) obj).a) {
                    td tdVar = wdVar.n0;
                    if (tdVar != null) {
                        tdVar.r(wdVar, -1);
                    }
                    if (wdVar.k0) {
                        wdVar.dismiss();
                        break;
                    }
                }
                break;
            case 9:
                wd wdVar2 = (wd) obj2;
                if (!((md) obj).a) {
                    td tdVar2 = wdVar2.p0;
                    if (tdVar2 != null) {
                        tdVar2.r(wdVar2, -2);
                    }
                    if (wdVar2.k0) {
                        wdVar2.cancel();
                        break;
                    }
                }
                break;
            case 10:
                wd wdVar3 = (wd) obj2;
                if (!((md) obj).a) {
                    td tdVar3 = wdVar3.t0;
                    if (tdVar3 != null) {
                        tdVar3.r(wdVar3, -2);
                    }
                    if (wdVar3.k0) {
                        wdVar3.dismiss();
                        break;
                    }
                }
                break;
            case 11:
                wd wdVar4 = (wd) obj2;
                if (!((md) obj).a) {
                    wp9 wp9Var = wdVar4.r0;
                    if (wp9Var != null) {
                        wp9Var.r(wdVar4, -2);
                    }
                    if (wdVar4.k0) {
                        wdVar4.cancel();
                        break;
                    }
                }
                break;
            case 12:
                ((qy0) ((in6) obj2).a).w0.run();
                ((mkc) obj).a(null);
                break;
            case 13:
                t7 t7Var3 = (t7) obj2;
                uj ujVar = (uj) obj;
                t7Var3.U(null, null);
                t7Var3.O(ujVar.d, false);
                t7Var3.setupPopupRadialSelectors(ujVar.f);
                t7Var3.I(ujVar.e);
                break;
            case 14:
                int intValue = ((Integer) view.getTag()).intValue();
                ((AlertDialog$Builder) obj2).a.J0.run();
                ((h93) obj).onClick(null, intValue);
                break;
            case 15:
                boolean[] zArr = (boolean[]) obj2;
                boolean z2 = !zArr[0];
                zArr[0] = z2;
                ((ni2) view).c(z2, true);
                ((zg) obj).run();
                break;
            case 16:
                ((boolean[]) obj2)[0] = true;
                ((dy0) obj).run();
                break;
            case 17:
                o oVar = (o) obj2;
                Activity activity = (Activity) obj;
                kx kxVar = oVar.L;
                if (!oVar.i0.B0) {
                    m mVar = oVar.v0[0];
                    if (!mVar.e()) {
                        if (kxVar == null) {
                            mVar.b.C0(0);
                            break;
                        } else {
                            fva fvaVar = new fva(activity);
                            fvaVar.a = 1;
                            fvaVar.s = -ul.M(32.0f);
                            mVar.d.v0(fvaVar);
                            break;
                        }
                    } else if (mVar.getWebView() != null && !oVar.i0.a0) {
                        if (oVar.j0 != null) {
                            qw0 webView = mVar.getWebView();
                            if (webView != null) {
                                str = webView.getTitle();
                                str2 = webView.getUrl();
                            } else {
                                str = null;
                                str2 = null;
                            }
                            String r = uw0.r(str2);
                            hb hbVar2 = oVar.j0;
                            Bitmap favicon = webView != null ? webView.getFavicon() : null;
                            if (TextUtils.isEmpty(str)) {
                                str = fg6.M0(2131742426, null);
                            }
                            String str4 = TextUtils.isEmpty(r) ? "about:blank" : r;
                            xt xtVar = new xt(oVar, r, b4);
                            yt ytVar = new yt(oVar, mVar, activity, b4);
                            nt ntVar = new nt(oVar, b5);
                            nt ntVar2 = new nt(oVar, b3);
                            c0 c0Var = new c0(oVar, r, mVar, b2);
                            ya yaVar = hbVar2.x;
                            ImageView imageView = hbVar2.f;
                            if (favicon == null) {
                                imageView.setImageResource(R.drawable.msg_language);
                                imageView.setColorFilter(new PorterDuffColorFilter(hbVar2.I, PorterDuff.Mode.SRC_IN));
                                r8 = 0;
                            } else {
                                imageView.setImageDrawable(new BitmapDrawable(hbVar2.getContext().getResources(), favicon));
                                r8 = 0;
                                imageView.setColorFilter((ColorFilter) null);
                            }
                            TextView textView = hbVar2.r;
                            textView.setText(yx3.m(str, textView.getPaint().getFontMetricsInt(), false, r8, 0));
                            try {
                                try {
                                    Uri parse = Uri.parse(str4);
                                    str4 = q11.x(parse, r8, r8, q11.a(parse.getHost()), r8);
                                } catch (Exception e) {
                                    if4.g(e, false);
                                }
                                str3 = URLDecoder.decode(str4.replaceAll("\\+", "%2b"), "UTF-8");
                            } catch (Exception e2) {
                                if4.g(e2, true);
                                str3 = str4;
                            }
                            TextView textView2 = hbVar2.s;
                            b4 = 0;
                            textView2.setText(yx3.m(str3, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            hbVar2.M = ytVar;
                            hbVar2.N = ntVar;
                            hbVar2.O = ntVar2;
                            hbVar2.e.setOnClickListener(new t(hbVar2, xtVar, (byte) 6));
                            hbVar2.n.setOnClickListener(c0Var);
                            hbVar2.b = false;
                            hbVar2.setInput(null);
                            yaVar.h3.O(true);
                            yaVar.z0(0);
                        }
                        ou ouVar = oVar.i0;
                        y0 y0Var = new y0(mVar, activity, (byte) 2);
                        bu0 bu0Var = ouVar.c0;
                        bu0Var.setText("");
                        bu0Var.setSelection(b4, bu0Var.getText().length());
                        bu0Var.setScrollX(b4);
                        ouVar.w0 = y0Var;
                        ouVar.k(true);
                        break;
                    }
                }
                break;
            case 18:
                wu wuVar = (wu) obj2;
                gn5 gn5Var = (gn5) obj;
                if (wuVar.h == 0) {
                    wuVar.a(1, true);
                    int i2 = ((o) gn5Var).Y;
                    TLRPC.Chat chat = gn5Var.n;
                    TLRPC.TL_channels_joinChannel tL_channels_joinChannel = new TLRPC.TL_channels_joinChannel();
                    tL_channels_joinChannel.channel = qh7.i1(chat);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(tL_channels_joinChannel, new f((Object) wuVar, i2, (Object) tL_channels_joinChannel, (Object) chat, (byte) 2));
                    break;
                }
                break;
            case 19:
                l30 l30Var = (l30) obj2;
                float[] fArr = (float[]) obj;
                float f = MediaController.z().r0;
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
                MediaController.z().o0(true, fArr[i4]);
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - l30Var.F2 > 300) {
                    int i5 = qh7.f1().getInt("speedhint", 0) + 1;
                    if (i5 > 2) {
                        i5 = -10;
                    }
                    qh7.f1().edit().putInt("speedhint", i5).apply();
                    if (i5 >= 0 && l30Var.b != null) {
                        w20 w20Var = new w20(5, null, l30Var.getContext(), false);
                        l30Var.E2 = w20Var;
                        w20Var.setExtraTranslationY(ul.M(6.0f));
                        l30Var.E2.setText(fg6.M0(2131744868, null));
                        l30Var.t1.addView(l30Var.E2, n0f.d(-2, -2.0f, 48, 0.0f, 0.0f, 6.0f, 0.0f));
                        l30Var.E2.c(l30Var.K1);
                    }
                }
                l30Var.F2 = currentTimeMillis;
                break;
            case 20:
                ((sy5) obj).v();
                ((l30) obj2).E0(6);
                break;
            case 21:
                xp6 xp6Var = (xp6) obj;
                l30 l30Var2 = (l30) ((c30) obj2).G;
                int i6 = l30Var2.a;
                LaunchActivity launchActivity = l30Var2.v2;
                ArrayList arrayList = (ArrayList) qh7.s1(i6).w.get(0);
                if ((arrayList != null ? arrayList.size() : 0) > 10 && !TextUtils.isEmpty(xp6Var.getText().toString())) {
                    String charSequence = xp6Var.getText().toString();
                    if (launchActivity.N().getLastFragment() instanceof xl3) {
                        xl3 xl3Var = (xl3) launchActivity.N().getLastFragment();
                        ArrayList arrayList2 = (ArrayList) xl3Var.getMessagesController().w.get(0);
                        int size = arrayList2 != null ? arrayList2.size() : 0;
                        if (!xl3Var.n2 && (size > 10 || xl3Var.L)) {
                            if (xl3Var.l2) {
                                xl3Var.Y.r.setText(charSequence);
                                xl3Var.Y.r.setSelection(charSequence.length());
                                el3 el3Var = xl3Var.D0;
                                if (el3Var != null && (N = el3Var.N(3)) >= 0 && xl3Var.D0.getTabsView().getCurrentTabId() != N) {
                                    xl3Var.D0.getTabsView().e(N, N);
                                }
                            } else {
                                xl3Var.y = 3;
                                xl3Var.Y.r.setText(charSequence);
                                xl3Var.Y.r.setSelection(charSequence.length());
                            }
                            l30Var2.dismiss();
                            break;
                        }
                    }
                    xl3 xl3Var2 = new xl3(null);
                    xl3Var2.p2 = charSequence;
                    xl3Var2.y = 3;
                    launchActivity.u0(xl3Var2, false, false);
                    l30Var2.dismiss();
                    break;
                }
                break;
            case 22:
                rc0 rc0Var = (rc0) obj2;
                ((boolean[]) obj)[0] = true;
                rc0Var.K.G1(rc0Var.Z);
                rc0Var.T.dismiss();
                break;
            case 23:
                gd0 gd0Var = (gd0) obj2;
                gd0Var.b(false);
                gd0Var.e.k((hd0) obj);
                break;
            case 24:
                ((eu0) obj2).r0((Context) obj, view);
                break;
            case 25:
                ay0 ay0Var = (ay0) obj2;
                oq0 oq0Var = (oq0) obj;
                if (oq0Var.c()) {
                    oq0Var.a();
                } else {
                    File file = oq0Var.d;
                    if (file != null && file.exists()) {
                        File file2 = oq0Var.d;
                        ul.u2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
                    }
                }
                sy5 sy5Var = ay0Var.P0;
                if (sy5Var != null) {
                    sy5Var.v();
                    ay0Var.P0 = null;
                    break;
                }
                break;
            case 26:
                ul.g(((TL_account.TL_businessChatLink) obj2).link);
                h41.b0((gw1) obj).k(false).j();
                break;
            case 27:
                ((d81) ((b81) obj2).f).w0((ni2) obj);
                break;
            case 28:
                l81 l81Var = (l81) obj2;
                t81 t81Var = (t81) obj;
                p81 p81Var = l81Var.f.G;
                if (p81Var != null) {
                    p81Var.g(t81Var.c, t81Var.d, true);
                }
                o8 o8Var = l81Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    break;
                }
                break;
            default:
                oa1 oa1Var = (oa1) obj2;
                la1 la1Var = (la1) obj;
                ArrayList arrayList3 = la1Var.b;
                if (arrayList3.size() != 1) {
                    boolean z3 = la1Var.e;
                    HashSet hashSet = new HashSet();
                    int size2 = arrayList3.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj3 = arrayList3.get(i7);
                        i7++;
                        hashSet.add(Long.valueOf(((TLRPC.User) obj3).id));
                    }
                    TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                    tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) la1Var.c.get(0)).id;
                    wd wdVar5 = new wd(3, null, oa1Var.getParentActivity());
                    TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                    getgroupcall.call = tL_inputGroupCallInviteMessage;
                    getgroupcall.limit = oa1Var.getMessagesController().n4.H3.f();
                    wdVar5.setOnCancelListener(new t91(oa1Var, oa1Var.getConnectionsManager().sendRequest(getgroupcall, new s91(oa1Var, wdVar5, hashSet, tL_inputGroupCallInviteMessage, z3, (byte) 1)), b5));
                    wdVar5.t(600L);
                    break;
                } else {
                    TLRPC.User user = (TLRPC.User) arrayList3.get(0);
                    TLRPC.UserFull Y1 = oa1Var.getMessagesController().Y1(user.id);
                    oa1Var.L = user;
                    boolean z4 = la1Var.e;
                    xsc.m(user, z4, z4 || (Y1 != null && Y1.video_calls_available), oa1Var.getParentActivity(), null, oa1Var.getAccountInstance());
                    break;
                }
        }
    }
}
