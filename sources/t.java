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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
        int M;
        byte b = this.a;
        int i = -1;
        byte b2 = 2;
        byte b3 = 6;
        byte b4 = 0;
        byte b5 = 1;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                new os8(42, (ewb) obj, ((b1) obj2).getContext()).show();
                break;
            case 1:
                final s0 s0Var = (s0) obj2;
                final ewb ewbVar = (ewb) obj;
                jw3 jw3Var = s0Var.S1;
                jw3 jw3Var2 = s0Var.R1;
                mi2 mi2Var = s0Var.U1;
                l61 l61Var = s0Var.X1;
                if (!l61Var.R) {
                    if (!l61Var.e0) {
                        if (s0Var.Y1 == null) {
                            s0Var.T0();
                            break;
                        }
                    } else {
                        l61Var.setLoading(true);
                        if (s0Var.a2 == null) {
                            TL_aicompose.createTone createtone = new TL_aicompose.createTone();
                            createtone.display_author = mi2Var.a.q;
                            createtone.emoji_id = s0Var.Y1.longValue();
                            createtone.title = jw3Var2.getText().toString();
                            createtone.prompt = jw3Var.getText().toString();
                            final byte b6 = 1;
                            ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(createtone, new sc((byte) 0), new qkc() { // from class: n0
                                @Override // qkc
                                public final void a(Object obj3, Object obj4) {
                                    byte b7 = b6;
                                    ewb ewbVar2 = ewbVar;
                                    s0 s0Var2 = s0Var;
                                    TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj3;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                                    switch (b7) {
                                        case 0:
                                            s0Var2.X1.setLoading(false);
                                            if (aiComposeTone == null) {
                                                if (tL_error != null) {
                                                    zr8.u(s0Var2.W1, ewbVar2, tL_error, false);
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
                                                        zr8.u(frameLayout, ewbVar2, tL_error, false);
                                                        break;
                                                    } else {
                                                        b1.m1(new m41(frameLayout, ewbVar2), s0Var2.a);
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
                            updatetone.display_author = mi2Var.a.q;
                            updatetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.a2);
                            updatetone.flags |= 2;
                            updatetone.emoji_id = s0Var.Y1.longValue();
                            updatetone.flags |= 4;
                            updatetone.title = jw3Var2.getText().toString();
                            updatetone.flags |= 8;
                            updatetone.prompt = jw3Var.getText().toString();
                            final byte b7 = 0;
                            ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(updatetone, new sc(b7), new qkc() { // from class: n0
                                @Override // qkc
                                public final void a(Object obj3, Object obj4) {
                                    byte b72 = b7;
                                    ewb ewbVar2 = ewbVar;
                                    s0 s0Var2 = s0Var;
                                    TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj3;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                                    switch (b72) {
                                        case 0:
                                            s0Var2.X1.setLoading(false);
                                            if (aiComposeTone == null) {
                                                if (tL_error != null) {
                                                    zr8.u(s0Var2.W1, ewbVar2, tL_error, false);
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
                                                        zr8.u(frameLayout, ewbVar2, tL_error, false);
                                                        break;
                                                    } else {
                                                        b1.m1(new m41(frameLayout, ewbVar2), s0Var2.a);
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
                ((xkc) obj2).a((TL_aicompose.AiComposeTone) obj);
                break;
            case 3:
                p5 p5Var = (p5) obj2;
                long n = fi3.n(((TL_stars.TL_StarGiftAuctionAcquiredGift) obj).peer);
                p5Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null && !rjc.C(n)) {
                    Bundle bundle = new Bundle();
                    if (n > 0) {
                        bundle.putLong("user_id", n);
                        if (n == djc.h(p5Var.a).e()) {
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
                            bl4 filter = s7Var.getFilter();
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
                        o7Var.j(((Integer) view.getTag()).intValue());
                        break;
                    }
                } else {
                    s6Var.n(((Integer) view.getTag()).intValue());
                    break;
                }
                break;
            case 6:
                hb hbVar = (hb) obj2;
                hbVar.b = true;
                ((du) obj).run();
                hbVar.x.h3.O(true);
                break;
            case 7:
                ((ec) obj2).H0((Context) obj);
                break;
            case 8:
                ce ceVar = (ce) obj2;
                if (!((kd) obj).a) {
                    ud udVar = ceVar.n0;
                    if (udVar != null) {
                        udVar.p(ceVar, -1);
                    }
                    if (ceVar.k0) {
                        ceVar.dismiss();
                        break;
                    }
                }
                break;
            case 9:
                ce ceVar2 = (ce) obj2;
                if (!((kd) obj).a) {
                    ud udVar2 = ceVar2.p0;
                    if (udVar2 != null) {
                        udVar2.p(ceVar2, -2);
                    }
                    if (ceVar2.k0) {
                        ceVar2.cancel();
                        break;
                    }
                }
                break;
            case 10:
                ce ceVar3 = (ce) obj2;
                if (!((kd) obj).a) {
                    ud udVar3 = ceVar3.t0;
                    if (udVar3 != null) {
                        udVar3.p(ceVar3, -2);
                    }
                    if (ceVar3.k0) {
                        ceVar3.dismiss();
                        break;
                    }
                }
                break;
            case 11:
                ce ceVar4 = (ce) obj2;
                if (!((kd) obj).a) {
                    kq9 kq9Var = ceVar4.r0;
                    if (kq9Var != null) {
                        kq9Var.p(ceVar4, -2);
                    }
                    if (ceVar4.k0) {
                        ceVar4.cancel();
                        break;
                    }
                }
                break;
            case 12:
                ((vy0) ((xhd) obj2).a).w0.run();
                ((xkc) obj).a(null);
                break;
            case 13:
                t7 t7Var3 = (t7) obj2;
                zj zjVar = (zj) obj;
                t7Var3.U(null, null);
                t7Var3.O(zjVar.d, false);
                t7Var3.setupPopupRadialSelectors(zjVar.f);
                t7Var3.I(zjVar.e);
                break;
            case 14:
                int intValue = ((Integer) view.getTag()).intValue();
                ((AlertDialog$Builder) obj2).a.J0.run();
                ((k93) obj).onClick(null, intValue);
                break;
            case 15:
                boolean[] zArr = (boolean[]) obj2;
                boolean z2 = !zArr[0];
                zArr[0] = z2;
                ((ri2) view).c(z2, true);
                ((eh) obj).run();
                break;
            case 16:
                ((boolean[]) obj2)[0] = true;
                ((iy0) obj).run();
                break;
            case 17:
                o oVar = (o) obj2;
                Activity activity = (Activity) obj;
                ox oxVar = oVar.L;
                if (!oVar.i0.B0) {
                    m mVar = oVar.v0[0];
                    if (!mVar.e()) {
                        if (oxVar == null) {
                            mVar.b.C0(0);
                            break;
                        } else {
                            vva vvaVar = new vva(activity);
                            vvaVar.a = 1;
                            vvaVar.s = -am.M(32.0f);
                            mVar.d.v0(vvaVar);
                            break;
                        }
                    } else if (mVar.getWebView() != null && !oVar.i0.a0) {
                        if (oVar.j0 != null) {
                            uw0 webView = mVar.getWebView();
                            if (webView != null) {
                                str = webView.getTitle();
                                str2 = webView.getUrl();
                            } else {
                                str = null;
                                str2 = null;
                            }
                            String r = zw0.r(str2);
                            hb hbVar2 = oVar.j0;
                            Bitmap favicon = webView != null ? webView.getFavicon() : null;
                            if (TextUtils.isEmpty(str)) {
                                str = jh6.M0(2131742403, null);
                            }
                            String str4 = TextUtils.isEmpty(r) ? "about:blank" : r;
                            du duVar = new du(oVar, r, b4);
                            qd qdVar = new qd(oVar, mVar, activity, b5);
                            tt ttVar = new tt(oVar, b5);
                            tt ttVar2 = new tt(oVar, b2);
                            c0 c0Var = new c0(oVar, r, mVar, b3);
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
                            textView.setText(ay3.m(str, textView.getPaint().getFontMetricsInt(), false, r8, 0));
                            try {
                                try {
                                    Uri parse = Uri.parse(str4);
                                    str4 = v11.x(parse, r8, r8, v11.a(parse.getHost()), r8);
                                } catch (Exception e) {
                                    lf4.g(e, false);
                                }
                                str3 = URLDecoder.decode(str4.replaceAll("\\+", "%2b"), "UTF-8");
                            } catch (Exception e2) {
                                lf4.g(e2, true);
                                str3 = str4;
                            }
                            TextView textView2 = hbVar2.s;
                            b4 = 0;
                            textView2.setText(ay3.m(str3, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            hbVar2.M = qdVar;
                            hbVar2.N = ttVar;
                            hbVar2.O = ttVar2;
                            hbVar2.e.setOnClickListener(new t(hbVar2, duVar, (byte) 6));
                            hbVar2.n.setOnClickListener(c0Var);
                            hbVar2.b = false;
                            hbVar2.setInput(null);
                            yaVar.h3.O(true);
                            yaVar.z0(0);
                        }
                        su suVar = oVar.i0;
                        y0 y0Var = new y0(mVar, activity, (byte) 3);
                        gu0 gu0Var = suVar.c0;
                        gu0Var.setText("");
                        gu0Var.setSelection(b4, gu0Var.getText().length());
                        gu0Var.setScrollX(b4);
                        suVar.w0 = y0Var;
                        suVar.k(true);
                        break;
                    }
                }
                break;
            case 18:
                av avVar = (av) obj2;
                jo5 jo5Var = (jo5) obj;
                if (avVar.h == 0) {
                    avVar.a(1, true);
                    int i2 = ((o) jo5Var).Y;
                    TLRPC.Chat chat = jo5Var.n;
                    TLRPC.TL_channels_joinChannel tL_channels_joinChannel = new TLRPC.TL_channels_joinChannel();
                    tL_channels_joinChannel.channel = li7.i1(chat);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(tL_channels_joinChannel, new f((Object) avVar, i2, (Object) tL_channels_joinChannel, (Object) chat, (byte) 2));
                    break;
                }
                break;
            case 19:
                p30 p30Var = (p30) obj2;
                float[] fArr = (float[]) obj;
                float f = MediaController.y().r0;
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
                MediaController.y().l0(true, fArr[i4]);
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - p30Var.F2 > 300) {
                    int i5 = li7.f1().getInt("speedhint", 0) + 1;
                    if (i5 > 2) {
                        i5 = -10;
                    }
                    li7.f1().edit().putInt("speedhint", i5).apply();
                    if (i5 >= 0 && p30Var.b != null) {
                        a30 a30Var = new a30(5, null, p30Var.getContext(), false);
                        p30Var.E2 = a30Var;
                        a30Var.setExtraTranslationY(am.M(6.0f));
                        p30Var.E2.setText(jh6.M0(2131744845, null));
                        p30Var.t1.addView(p30Var.E2, b1f.d(-2, -2.0f, 48, 0.0f, 0.0f, 6.0f, 0.0f));
                        p30Var.E2.c(p30Var.K1);
                    }
                }
                p30Var.F2 = currentTimeMillis;
                break;
            case 20:
                ((uz5) obj).v();
                ((p30) obj2).E0(6);
                break;
            case 21:
                dr6 dr6Var = (dr6) obj;
                p30 p30Var2 = (p30) ((g30) obj2).G;
                int i6 = p30Var2.a;
                LaunchActivity launchActivity = p30Var2.v2;
                ArrayList arrayList = (ArrayList) li7.s1(i6).w.get(0);
                if ((arrayList != null ? arrayList.size() : 0) > 10 && !TextUtils.isEmpty(dr6Var.getText().toString())) {
                    String charSequence = dr6Var.getText().toString();
                    if (launchActivity.N().getLastFragment() instanceof am3) {
                        am3 am3Var = (am3) launchActivity.N().getLastFragment();
                        ArrayList arrayList2 = (ArrayList) am3Var.getMessagesController().w.get(0);
                        int size = arrayList2 != null ? arrayList2.size() : 0;
                        if (!am3Var.n2 && (size > 10 || am3Var.L)) {
                            if (am3Var.l2) {
                                am3Var.Y.r.setText(charSequence);
                                am3Var.Y.r.setSelection(charSequence.length());
                                hl3 hl3Var = am3Var.D0;
                                if (hl3Var != null && (M = hl3Var.M(3)) >= 0 && am3Var.D0.getTabsView().getCurrentTabId() != M) {
                                    am3Var.D0.getTabsView().f(M, M);
                                }
                            } else {
                                am3Var.y = 3;
                                am3Var.Y.r.setText(charSequence);
                                am3Var.Y.r.setSelection(charSequence.length());
                            }
                            p30Var2.dismiss();
                            break;
                        }
                    }
                    am3 am3Var2 = new am3(null);
                    am3Var2.p2 = charSequence;
                    am3Var2.y = 3;
                    launchActivity.u0(am3Var2, false, false);
                    p30Var2.dismiss();
                    break;
                }
                break;
            case 22:
                wc0 wc0Var = (wc0) obj2;
                ((boolean[]) obj)[0] = true;
                wc0Var.J.G1(wc0Var.e0);
                wc0Var.R.dismiss();
                break;
            case 23:
                ld0 ld0Var = (ld0) obj2;
                ld0Var.b(false);
                ld0Var.e.h((md0) obj);
                break;
            case 24:
                ((ju0) obj2).s0((Context) obj, view);
                break;
            case 25:
                fy0 fy0Var = (fy0) obj2;
                uq0 uq0Var = (uq0) obj;
                if (uq0Var.c()) {
                    uq0Var.a();
                } else {
                    File file = uq0Var.d;
                    if (file != null && file.exists()) {
                        File file2 = uq0Var.d;
                        am.v2(file2, file2.getName(), null, LaunchActivity.I1, null, true);
                    }
                }
                uz5 uz5Var = fy0Var.P0;
                if (uz5Var != null) {
                    uz5Var.v();
                    fy0Var.P0 = null;
                    break;
                }
                break;
            case 26:
                am.g(((TL_account.TL_businessChatLink) obj2).link);
                m41.b0((hw1) obj).k(false).j();
                break;
            case 27:
                ((i81) ((g81) obj2).f).x0((ri2) obj);
                break;
            case 28:
                q81 q81Var = (q81) obj2;
                z81 z81Var = (z81) obj;
                v81 v81Var = q81Var.f.G;
                if (v81Var != null) {
                    v81Var.k(z81Var.c, z81Var.d, true);
                }
                o8 o8Var = q81Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    break;
                }
                break;
            default:
                ta1 ta1Var = (ta1) obj2;
                qa1 qa1Var = (qa1) obj;
                ArrayList arrayList3 = qa1Var.b;
                if (arrayList3.size() != 1) {
                    boolean z3 = qa1Var.e;
                    HashSet hashSet = new HashSet();
                    int size2 = arrayList3.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj3 = arrayList3.get(i7);
                        i7++;
                        hashSet.add(Long.valueOf(((TLRPC.User) obj3).id));
                    }
                    TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                    tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) qa1Var.c.get(0)).id;
                    ce ceVar5 = new ce(3, null, ta1Var.getParentActivity());
                    TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                    getgroupcall.call = tL_inputGroupCallInviteMessage;
                    getgroupcall.limit = ta1Var.getMessagesController().n4.G3.f();
                    ceVar5.setOnCancelListener(new z91(ta1Var, ta1Var.getConnectionsManager().sendRequest(getgroupcall, new y91(ta1Var, ceVar5, hashSet, tL_inputGroupCallInviteMessage, z3, (byte) 1)), b5));
                    ceVar5.r(600L);
                    break;
                } else {
                    TLRPC.User user = (TLRPC.User) arrayList3.get(0);
                    TLRPC.UserFull Y1 = ta1Var.getMessagesController().Y1(user.id);
                    ta1Var.L = user;
                    boolean z4 = qa1Var.e;
                    gtc.m(user, z4, z4 || (Y1 != null && Y1.video_calls_available), ta1Var.getParentActivity(), null, ta1Var.getAccountInstance());
                    break;
                }
        }
    }
}
