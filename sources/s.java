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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                new w09(42, (bqd) obj, ((a1) obj2).getContext()).show();
                break;
            case 1:
                final r0 r0Var = (r0) obj2;
                final bqd bqdVar = (bqd) obj;
                p04 p04Var = r0Var.V1;
                p04 p04Var2 = r0Var.U1;
                vk2 vk2Var = r0Var.X1;
                y71 y71Var = r0Var.a2;
                if (!y71Var.U) {
                    if (!y71Var.h0) {
                        if (r0Var.b2 == null) {
                            r0Var.U0();
                            break;
                        }
                    } else {
                        y71Var.setLoading(true);
                        if (r0Var.d2 == null) {
                            puc pucVar = new puc();
                            pucVar.display_author = vk2Var.a.q;
                            pucVar.emoji_id = r0Var.b2.longValue();
                            pucVar.title = p04Var2.getText().toString();
                            pucVar.prompt = p04Var.getText().toString();
                            final byte b6 = 1;
                            ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(pucVar, new oc((byte) 0), new xfe() { // from class: m0
                                @Override // xfe
                                public final void a(Object obj3, Object obj4) {
                                    byte b7 = b6;
                                    bqd bqdVar2 = bqdVar;
                                    r0 r0Var2 = r0Var;
                                    TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj3;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                                    switch (b7) {
                                        case 0:
                                            r0Var2.a2.setLoading(false);
                                            if (aiComposeTone == null) {
                                                if (tL_error != null) {
                                                    g09.v(r0Var2.Z1, bqdVar2, tL_error, false);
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
                                                        g09.v(frameLayout, bqdVar2, tL_error, false);
                                                        break;
                                                    } else {
                                                        a1.n1(new w51(frameLayout, bqdVar2), r0Var2.a);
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
                            wuc wucVar = new wuc();
                            wucVar.flags |= 1;
                            wucVar.display_author = vk2Var.a.q;
                            wucVar.tone = TL_aicompose.InputAiComposeTone.from(r0Var.d2);
                            wucVar.flags |= 2;
                            wucVar.emoji_id = r0Var.b2.longValue();
                            wucVar.flags |= 4;
                            wucVar.title = p04Var2.getText().toString();
                            wucVar.flags |= 8;
                            wucVar.prompt = p04Var.getText().toString();
                            final byte b7 = 0;
                            ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(wucVar, new oc(b7), new xfe() { // from class: m0
                                @Override // xfe
                                public final void a(Object obj3, Object obj4) {
                                    byte b72 = b7;
                                    bqd bqdVar2 = bqdVar;
                                    r0 r0Var2 = r0Var;
                                    TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj3;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                                    switch (b72) {
                                        case 0:
                                            r0Var2.a2.setLoading(false);
                                            if (aiComposeTone == null) {
                                                if (tL_error != null) {
                                                    g09.v(r0Var2.Z1, bqdVar2, tL_error, false);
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
                                                        g09.v(frameLayout, bqdVar2, tL_error, false);
                                                        break;
                                                    } else {
                                                        a1.n1(new w51(frameLayout, bqdVar2), r0Var2.a);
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
                ((ege) obj2).a((TL_aicompose.AiComposeTone) obj);
                break;
            case 3:
                p5 p5Var = (p5) obj2;
                long n = cm3.n(((TL_stars.TL_StarGiftAuctionAcquiredGift) obj).peer);
                p5Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null && !nee.C(n)) {
                    Bundle bundle = new Bundle();
                    if (n > 0) {
                        bundle.putLong("user_id", n);
                        if (n == aee.h(p5Var.a).e()) {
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
                            dq4 filter = s7Var.getFilter();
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
                    cz9 cz9Var = dfVar4.u0;
                    if (cz9Var != null) {
                        cz9Var.o(dfVar4, -2);
                    }
                    if (dfVar4.n0) {
                        dfVar4.cancel();
                        break;
                    }
                }
                break;
            case 12:
                ((d01) ((xef) obj2).b).z0.run();
                ((ege) obj).a(null);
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
                ((zb3) obj).onClick(null, intValue);
                break;
            case 15:
                boolean[] zArr = (boolean[]) obj2;
                boolean z2 = !zArr[0];
                zArr[0] = z2;
                ((zk2) view).c(z2, true);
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
                            w5b w5bVar = new w5b(activity);
                            w5bVar.a = 1;
                            w5bVar.s = -an.M(32.0f);
                            mVar.d.v0(w5bVar);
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
                                str = oo6.M0(2131742272, null);
                            }
                            String str4 = TextUtils.isEmpty(r) ? "about:blank" : r;
                            ev evVar = new ev(oVar, r, b4);
                            ho7 ho7Var = new ho7(oVar, mVar, activity, b3);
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
                            textView.setText(o24.m(str, textView.getPaint().getFontMetricsInt(), false, r9, 0));
                            try {
                                try {
                                    Uri parse = Uri.parse(str4);
                                    str4 = f31.x(parse, r9, r9, f31.a(parse.getHost()), r9);
                                } catch (Exception e) {
                                    lk4.g(e, false);
                                }
                                str3 = URLDecoder.decode(str4.replaceAll("\\+", "%2b"), "UTF-8");
                            } catch (Exception e2) {
                                lk4.g(e2, true);
                                str3 = str4;
                            }
                            TextView textView2 = ibVar2.s;
                            b4 = 0;
                            textView2.setText(o24.m(str3, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            ibVar2.P = ho7Var;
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
                xu5 xu5Var = (xu5) obj;
                if (bwVar.h == 0) {
                    bwVar.a(1, true);
                    int i2 = ((o) xu5Var).b0;
                    TLRPC.Chat chat = xu5Var.n;
                    rxc rxcVar = new rxc();
                    rxcVar.channel = wp7.k1(chat);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(rxcVar, new e((Object) bwVar, i2, (Object) rxcVar, (Object) chat, (byte) 2));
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
                    int i5 = wp7.h1().getInt("speedhint", 0) + 1;
                    if (i5 > 2) {
                        i5 = -10;
                    }
                    wp7.h1().edit().putInt("speedhint", i5).apply();
                    if (i5 >= 0 && y40Var.b != null) {
                        j40 j40Var = new j40(5, null, y40Var.getContext(), false);
                        y40Var.H2 = j40Var;
                        j40Var.setExtraTranslationY(an.M(6.0f));
                        y40Var.H2.setText(oo6.M0(2131744722, null));
                        y40Var.w1.addView(y40Var.H2, hyg.d(-2, -2.0f, 48, 0.0f, 0.0f, 6.0f, 0.0f));
                        y40Var.H2.c(y40Var.N1);
                    }
                }
                y40Var.I2 = currentTimeMillis;
                break;
            case 20:
                ((w66) obj).v();
                ((y40) obj2).F0(6);
                break;
            case 21:
                ly6 ly6Var = (ly6) obj;
                y40 y40Var2 = (y40) ((p40) obj2).J;
                int i6 = y40Var2.a;
                LaunchActivity launchActivity = y40Var2.y2;
                ArrayList arrayList = (ArrayList) wp7.w1(i6).w.get(0);
                if ((arrayList != null ? arrayList.size() : 0) > 10 && !TextUtils.isEmpty(ly6Var.getText().toString())) {
                    String charSequence = ly6Var.getText().toString();
                    if (launchActivity.O().getLastFragment() instanceof yp3) {
                        yp3 yp3Var = (yp3) launchActivity.O().getLastFragment();
                        ArrayList arrayList2 = (ArrayList) yp3Var.getMessagesController().w.get(0);
                        int size = arrayList2 != null ? arrayList2.size() : 0;
                        if (!yp3Var.q2 && (size > 10 || yp3Var.O)) {
                            if (yp3Var.o2) {
                                yp3Var.b0.r.setText(charSequence);
                                yp3Var.b0.r.setSelection(charSequence.length());
                                fp3 fp3Var = yp3Var.G0;
                                if (fp3Var != null && (N = fp3Var.N(3)) >= 0 && yp3Var.G0.getTabsView().getCurrentTabId() != N) {
                                    yp3Var.G0.getTabsView().f(N, N);
                                }
                            } else {
                                yp3Var.y = 3;
                                yp3Var.b0.r.setText(charSequence);
                                yp3Var.b0.r.setSelection(charSequence.length());
                            }
                            y40Var2.dismiss();
                            break;
                        }
                    }
                    yp3 yp3Var2 = new yp3(null);
                    yp3Var2.s2 = charSequence;
                    yp3Var2.y = 3;
                    launchActivity.v0(yp3Var2, false, false);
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
                w66 w66Var = nz0Var.S0;
                if (w66Var != null) {
                    w66Var.v();
                    nz0Var.S0 = null;
                    break;
                }
                break;
            case 26:
                an.g(((TL_account.TL_businessChatLink) obj2).link);
                w51.b0((qx1) obj).k(false).j();
                break;
            case 27:
                ((w91) ((u91) obj2).f).E0((zk2) obj);
                break;
            case 28:
                ea1 ea1Var = (ea1) obj2;
                ma1 ma1Var = (ma1) obj;
                ia1 ia1Var = ea1Var.f.J;
                if (ia1Var != null) {
                    ia1Var.f(ma1Var.c, ma1Var.d, true);
                }
                o8 o8Var = ea1Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    break;
                }
                break;
            default:
                fc1 fc1Var = (fc1) obj2;
                cc1 cc1Var = (cc1) obj;
                ArrayList arrayList3 = cc1Var.b;
                if (arrayList3.size() != 1) {
                    boolean z3 = cc1Var.e;
                    HashSet hashSet = new HashSet();
                    int size2 = arrayList3.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj3 = arrayList3.get(i7);
                        i7++;
                        hashSet.add(Long.valueOf(((TLRPC.User) obj3).id));
                    }
                    TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                    tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) cc1Var.c.get(0)).id;
                    df dfVar5 = new df(3, null, fc1Var.getParentActivity());
                    qed qedVar = new qed();
                    qedVar.call = tL_inputGroupCallInviteMessage;
                    qedVar.limit = fc1Var.getMessagesController().r4.M3.f();
                    dfVar5.setOnCancelListener(new lb1(fc1Var, fc1Var.getConnectionsManager().sendRequest(qedVar, new kb1(fc1Var, dfVar5, hashSet, tL_inputGroupCallInviteMessage, z3, (byte) 1)), b5));
                    dfVar5.r(600L);
                    break;
                } else {
                    TLRPC.User user = (TLRPC.User) arrayList3.get(0);
                    TLRPC.UserFull c2 = fc1Var.getMessagesController().c2(user.id);
                    fc1Var.O = user;
                    boolean z4 = cc1Var.e;
                    wpe.m(user, z4, z4 || (c2 != null && c2.video_calls_available), fc1Var.getParentActivity(), null, fc1Var.getAccountInstance());
                    break;
                }
        }
    }
}
