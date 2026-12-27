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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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

    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [int[], java.lang.String] */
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
                new w19(42, (krd) obj, ((a1) obj2).getContext()).show();
                break;
            case 1:
                final r0 r0Var = (r0) obj2;
                final krd krdVar = (krd) obj;
                q04 q04Var = r0Var.V1;
                q04 q04Var2 = r0Var.U1;
                wk2 wk2Var = r0Var.X1;
                z71 z71Var = r0Var.a2;
                if (!z71Var.U) {
                    if (!z71Var.h0) {
                        if (r0Var.b2 == null) {
                            r0Var.U0();
                            break;
                        }
                    } else {
                        z71Var.setLoading(true);
                        if (r0Var.d2 == null) {
                            xvc xvcVar = new xvc();
                            xvcVar.display_author = wk2Var.a.q;
                            xvcVar.emoji_id = r0Var.b2.longValue();
                            xvcVar.title = q04Var2.getText().toString();
                            xvcVar.prompt = q04Var.getText().toString();
                            final byte b6 = 1;
                            ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(xvcVar, new oc((byte) 0), new jhe() { // from class: m0
                                @Override // jhe
                                public final void a(Object obj3, Object obj4) {
                                    byte b7 = b6;
                                    krd krdVar2 = krdVar;
                                    r0 r0Var2 = r0Var;
                                    TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj3;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                                    switch (b7) {
                                        case 0:
                                            r0Var2.a2.setLoading(false);
                                            if (aiComposeTone == null) {
                                                if (tL_error != null) {
                                                    g19.v(r0Var2.Z1, krdVar2, tL_error, false);
                                                    break;
                                                }
                                            } else {
                                                g gVar = r0Var2.f2;
                                                if (gVar != null) {
                                                    gVar.a(aiComposeTone);
                                                }
                                                r0Var2.dismiss();
                                                break;
                                            }
                                            break;
                                        default:
                                            r0Var2.a2.setLoading(false);
                                            if (aiComposeTone == null) {
                                                if (tL_error != null) {
                                                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                                                    FrameLayout frameLayout = r0Var2.Z1;
                                                    if (!equalsIgnoreCase) {
                                                        g19.v(frameLayout, krdVar2, tL_error, false);
                                                        break;
                                                    } else {
                                                        a1.n1(new x51(frameLayout, krdVar2), r0Var2.a);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                r0Var2.dismiss();
                                                g gVar2 = r0Var2.e2;
                                                if (gVar2 != null) {
                                                    gVar2.a(aiComposeTone);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                            break;
                        } else {
                            ewc ewcVar = new ewc();
                            ewcVar.flags |= 1;
                            ewcVar.display_author = wk2Var.a.q;
                            ewcVar.tone = TL_aicompose.InputAiComposeTone.from(r0Var.d2);
                            ewcVar.flags |= 2;
                            ewcVar.emoji_id = r0Var.b2.longValue();
                            ewcVar.flags |= 4;
                            ewcVar.title = q04Var2.getText().toString();
                            ewcVar.flags |= 8;
                            ewcVar.prompt = q04Var.getText().toString();
                            final byte b7 = 0;
                            ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(ewcVar, new oc(b7), new jhe() { // from class: m0
                                @Override // jhe
                                public final void a(Object obj3, Object obj4) {
                                    byte b72 = b7;
                                    krd krdVar2 = krdVar;
                                    r0 r0Var2 = r0Var;
                                    TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj3;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                                    switch (b72) {
                                        case 0:
                                            r0Var2.a2.setLoading(false);
                                            if (aiComposeTone == null) {
                                                if (tL_error != null) {
                                                    g19.v(r0Var2.Z1, krdVar2, tL_error, false);
                                                    break;
                                                }
                                            } else {
                                                g gVar = r0Var2.f2;
                                                if (gVar != null) {
                                                    gVar.a(aiComposeTone);
                                                }
                                                r0Var2.dismiss();
                                                break;
                                            }
                                            break;
                                        default:
                                            r0Var2.a2.setLoading(false);
                                            if (aiComposeTone == null) {
                                                if (tL_error != null) {
                                                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                                                    FrameLayout frameLayout = r0Var2.Z1;
                                                    if (!equalsIgnoreCase) {
                                                        g19.v(frameLayout, krdVar2, tL_error, false);
                                                        break;
                                                    } else {
                                                        a1.n1(new x51(frameLayout, krdVar2), r0Var2.a);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                r0Var2.dismiss();
                                                g gVar2 = r0Var2.e2;
                                                if (gVar2 != null) {
                                                    gVar2.a(aiComposeTone);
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
                ((qhe) obj2).a((TL_aicompose.AiComposeTone) obj);
                break;
            case 3:
                p5 p5Var = (p5) obj2;
                long n = dm3.n(((TL_stars.TL_StarGiftAuctionAcquiredGift) obj).peer);
                p5Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null && !zfe.C(n)) {
                    Bundle bundle = new Bundle();
                    if (n > 0) {
                        bundle.putLong("user_id", n);
                        if (n == mfe.h(p5Var.a).e()) {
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
                            eq4 filter = s7Var.getFilter();
                            t7Var.J(filter);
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
                    t7Var.E();
                    break;
                }
                break;
            case 5:
                r7 r7Var = (r7) obj2;
                t7 t7Var2 = (t7) obj;
                if (t7Var2.y() && r7Var.f) {
                    if (!t7Var2.a0) {
                        t7Var2.a0 = true;
                        t7Var2.r();
                    }
                }
                s6 s6Var = t7Var2.c;
                if (s6Var == null) {
                    o7 o7Var = t7Var2.T;
                    if (o7Var != null) {
                        o7Var.l(((Integer) view.getTag()).intValue());
                        break;
                    }
                } else {
                    s6Var.n(((Integer) view.getTag()).intValue());
                    break;
                }
                break;
            case 6:
                ib ibVar = (ib) obj2;
                ibVar.b = true;
                ((ev) obj).run();
                ibVar.x.j3.O(true);
                break;
            case 7:
                ((fc) obj2).O0((Context) obj);
                break;
            case 8:
                df dfVar = (df) obj2;
                if (!((ne) obj).a) {
                    ve veVar = dfVar.q0;
                    if (veVar != null) {
                        veVar.o(dfVar, -1);
                    }
                    if (dfVar.n0) {
                        dfVar.dismiss();
                        break;
                    }
                }
                break;
            case 9:
                df dfVar2 = (df) obj2;
                if (!((ne) obj).a) {
                    ve veVar2 = dfVar2.s0;
                    if (veVar2 != null) {
                        veVar2.o(dfVar2, -2);
                    }
                    if (dfVar2.n0) {
                        dfVar2.cancel();
                        break;
                    }
                }
                break;
            case 10:
                df dfVar3 = (df) obj2;
                if (!((ne) obj).a) {
                    ve veVar3 = dfVar3.w0;
                    if (veVar3 != null) {
                        veVar3.o(dfVar3, -2);
                    }
                    if (dfVar3.n0) {
                        dfVar3.dismiss();
                        break;
                    }
                }
                break;
            case 11:
                df dfVar4 = (df) obj2;
                if (!((ne) obj).a) {
                    c0a c0aVar = dfVar4.u0;
                    if (c0aVar != null) {
                        c0aVar.o(dfVar4, -2);
                    }
                    if (dfVar4.n0) {
                        dfVar4.cancel();
                        break;
                    }
                }
                break;
            case 12:
                ((d01) ((mgf) obj2).b).z0.run();
                ((qhe) obj).a(null);
                break;
            case 13:
                t7 t7Var3 = (t7) obj2;
                al alVar = (al) obj;
                t7Var3.U(null, null);
                t7Var3.O(alVar.d, false);
                t7Var3.setupPopupRadialSelectors(alVar.f);
                t7Var3.I(alVar.e);
                break;
            case 14:
                int intValue = ((Integer) view.getTag()).intValue();
                ((AlertDialog$Builder) obj2).a.M0.run();
                ((ac3) obj).onClick(null, intValue);
                break;
            case 15:
                boolean[] zArr = (boolean[]) obj2;
                boolean z2 = !zArr[0];
                zArr[0] = z2;
                ((al2) view).c(z2, true);
                ((fi) obj).run();
                break;
            case 16:
                ((boolean[]) obj2)[0] = true;
                ((qz0) obj).run();
                break;
            case 17:
                o oVar = (o) obj2;
                Activity activity = (Activity) obj;
                qy qyVar = oVar.O;
                if (!oVar.l0.E0) {
                    m mVar = oVar.y0[0];
                    if (!mVar.e()) {
                        if (qyVar == null) {
                            mVar.b.E0(0);
                            break;
                        } else {
                            v6b v6bVar = new v6b(activity);
                            v6bVar.a = 1;
                            v6bVar.s = -an.M(32.0f);
                            mVar.d.v0(v6bVar);
                            break;
                        }
                    } else if (mVar.getWebView() != null && !oVar.l0.d0) {
                        if (oVar.m0 != null) {
                            cy0 webView = mVar.getWebView();
                            if (webView != null) {
                                str = webView.getTitle();
                                str2 = webView.getUrl();
                            } else {
                                str = null;
                                str2 = null;
                            }
                            String r = hy0.r(str2);
                            ib ibVar2 = oVar.m0;
                            Bitmap favicon = webView != null ? webView.getFavicon() : null;
                            if (TextUtils.isEmpty(str)) {
                                str = qo6.M0(2131742272, null);
                            }
                            String str4 = TextUtils.isEmpty(r) ? "about:blank" : r;
                            ev evVar = new ev(oVar, r, b4);
                            vo7 vo7Var = new vo7(oVar, mVar, activity, b3);
                            uu uuVar = new uu(oVar, b5);
                            uu uuVar2 = new uu(oVar, b3);
                            b0 b0Var = new b0(oVar, r, mVar, b2);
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
                            textView.setText(p24.m(str, textView.getPaint().getFontMetricsInt(), false, r9, 0));
                            try {
                                try {
                                    Uri parse = Uri.parse(str4);
                                    str4 = g31.x(parse, r9, r9, g31.a(parse.getHost()), r9);
                                } catch (Exception e) {
                                    mk4.g(e, false);
                                }
                                str3 = URLDecoder.decode(str4.replaceAll("\\+", "%2b"), "UTF-8");
                            } catch (Exception e2) {
                                mk4.g(e2, true);
                                str3 = str4;
                            }
                            TextView textView2 = ibVar2.s;
                            b4 = 0;
                            textView2.setText(p24.m(str3, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            ibVar2.P = vo7Var;
                            ibVar2.Q = uuVar;
                            ibVar2.R = uuVar2;
                            ibVar2.e.setOnClickListener(new s(ibVar2, evVar, (byte) 6));
                            ibVar2.n.setOnClickListener(b0Var);
                            ibVar2.b = false;
                            ibVar2.setInput(null);
                            zaVar.j3.O(true);
                            zaVar.B0(0);
                        }
                        tv tvVar = oVar.l0;
                        x0 x0Var = new x0(mVar, activity, (byte) 4);
                        ad adVar = tvVar.f0;
                        adVar.setText("");
                        adVar.setSelection(b4, adVar.getText().length());
                        adVar.setScrollX(b4);
                        tvVar.z0 = x0Var;
                        tvVar.k(true);
                        break;
                    }
                }
                break;
            case 18:
                bw bwVar = (bw) obj2;
                zu5 zu5Var = (zu5) obj;
                if (bwVar.h == 0) {
                    bwVar.a(1, true);
                    int i2 = ((o) zu5Var).b0;
                    TLRPC.Chat chat = zu5Var.n;
                    zyc zycVar = new zyc();
                    zycVar.channel = kq7.k1(chat);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(zycVar, new e((Object) bwVar, i2, (Object) zycVar, (Object) chat, (byte) 2));
                    break;
                }
                break;
            case 19:
                y40 y40Var = (y40) obj2;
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
                if (currentTimeMillis - y40Var.I2 > 300) {
                    int i5 = kq7.h1().getInt("speedhint", 0) + 1;
                    if (i5 > 2) {
                        i5 = -10;
                    }
                    kq7.h1().edit().putInt("speedhint", i5).apply();
                    if (i5 >= 0 && y40Var.b != null) {
                        j40 j40Var = new j40(5, null, y40Var.getContext(), false);
                        y40Var.H2 = j40Var;
                        j40Var.setExtraTranslationY(an.M(6.0f));
                        y40Var.H2.setText(qo6.M0(2131744722, null));
                        y40Var.w1.addView(y40Var.H2, tzg.d(-2, -2.0f, 48, 0.0f, 0.0f, 6.0f, 0.0f));
                        y40Var.H2.c(y40Var.N1);
                    }
                }
                y40Var.I2 = currentTimeMillis;
                break;
            case 20:
                ((y66) obj).v();
                ((y40) obj2).F0(6);
                break;
            case 21:
                zy6 zy6Var = (zy6) obj;
                y40 y40Var2 = (y40) ((p40) obj2).J;
                int i6 = y40Var2.a;
                LaunchActivity launchActivity = y40Var2.y2;
                ArrayList arrayList = (ArrayList) kq7.w1(i6).w.get(0);
                if ((arrayList != null ? arrayList.size() : 0) > 10 && !TextUtils.isEmpty(zy6Var.getText().toString())) {
                    String charSequence = zy6Var.getText().toString();
                    if (launchActivity.O().getLastFragment() instanceof zp3) {
                        zp3 zp3Var = (zp3) launchActivity.O().getLastFragment();
                        ArrayList arrayList2 = (ArrayList) zp3Var.getMessagesController().w.get(0);
                        int size = arrayList2 != null ? arrayList2.size() : 0;
                        if (!zp3Var.q2 && (size > 10 || zp3Var.O)) {
                            if (zp3Var.o2) {
                                zp3Var.b0.r.setText(charSequence);
                                zp3Var.b0.r.setSelection(charSequence.length());
                                gp3 gp3Var = zp3Var.G0;
                                if (gp3Var != null && (N = gp3Var.N(3)) >= 0 && zp3Var.G0.getTabsView().getCurrentTabId() != N) {
                                    zp3Var.G0.getTabsView().f(N, N);
                                }
                            } else {
                                zp3Var.y = 3;
                                zp3Var.b0.r.setText(charSequence);
                                zp3Var.b0.r.setSelection(charSequence.length());
                            }
                            y40Var2.dismiss();
                            break;
                        }
                    }
                    zp3 zp3Var2 = new zp3(null);
                    zp3Var2.s2 = charSequence;
                    zp3Var2.y = 3;
                    launchActivity.v0(zp3Var2, false, false);
                    y40Var2.dismiss();
                    break;
                }
                break;
            case 22:
                ge0 ge0Var = (ge0) obj2;
                ((boolean[]) obj)[0] = true;
                ge0Var.M.I1(ge0Var.h0);
                ge0Var.U.dismiss();
                break;
            case 23:
                ve0 ve0Var = (ve0) obj2;
                ve0Var.b(false);
                ve0Var.e.h((we0) obj);
                break;
            case 24:
                ((rv0) obj2).z0((Context) obj, view);
                break;
            case 25:
                nz0 nz0Var = (nz0) obj2;
                fs0 fs0Var = (fs0) obj;
                if (fs0Var.c()) {
                    fs0Var.a();
                } else {
                    File file = fs0Var.d;
                    if (file != null && file.exists()) {
                        File file2 = fs0Var.d;
                        an.w2(file2, file2.getName(), null, LaunchActivity.N1, null, true);
                    }
                }
                y66 y66Var = nz0Var.S0;
                if (y66Var != null) {
                    y66Var.v();
                    nz0Var.S0 = null;
                    break;
                }
                break;
            case 26:
                an.g(((TL_account.TL_businessChatLink) obj2).link);
                x51.b0((rx1) obj).k(false).j();
                break;
            case 27:
                ((x91) ((v91) obj2).f).E0((al2) obj);
                break;
            case 28:
                fa1 fa1Var = (fa1) obj2;
                na1 na1Var = (na1) obj;
                ja1 ja1Var = fa1Var.f.J;
                if (ja1Var != null) {
                    ja1Var.f(na1Var.c, na1Var.d, true);
                }
                o8 o8Var = fa1Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    break;
                }
                break;
            default:
                gc1 gc1Var = (gc1) obj2;
                dc1 dc1Var = (dc1) obj;
                ArrayList arrayList3 = dc1Var.b;
                if (arrayList3.size() != 1) {
                    boolean z3 = dc1Var.e;
                    HashSet hashSet = new HashSet();
                    int size2 = arrayList3.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj3 = arrayList3.get(i7);
                        i7++;
                        hashSet.add(Long.valueOf(((TLRPC.User) obj3).id));
                    }
                    TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                    tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) dc1Var.c.get(0)).id;
                    df dfVar5 = new df(3, null, gc1Var.getParentActivity());
                    agd agdVar = new agd();
                    agdVar.call = tL_inputGroupCallInviteMessage;
                    agdVar.limit = gc1Var.getMessagesController().r4.N3.f();
                    dfVar5.setOnCancelListener(new mb1(gc1Var, gc1Var.getConnectionsManager().sendRequest(agdVar, new lb1(gc1Var, dfVar5, hashSet, tL_inputGroupCallInviteMessage, z3, (byte) 1)), b5));
                    dfVar5.r(600L);
                    break;
                } else {
                    TLRPC.User user = (TLRPC.User) arrayList3.get(0);
                    TLRPC.UserFull c2 = gc1Var.getMessagesController().c2(user.id);
                    gc1Var.O = user;
                    boolean z4 = dc1Var.e;
                    lre.m(user, z4, z4 || (c2 != null && c2.video_calls_available), gc1Var.getParentActivity(), null, gc1Var.getAccountInstance());
                    break;
                }
        }
    }
}
