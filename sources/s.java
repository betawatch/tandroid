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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
        byte b2 = 2;
        byte b3 = 6;
        byte b4 = 0;
        byte b5 = 1;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                new m09(42, (f6c) obj, ((a1) obj2).getContext()).show();
                break;
            case 1:
                final r0 r0Var = (r0) obj2;
                final f6c f6cVar = (f6c) obj;
                nz3 nz3Var = r0Var.V1;
                nz3 nz3Var2 = r0Var.U1;
                ck2 ck2Var = r0Var.X1;
                f71 f71Var = r0Var.a2;
                if (!f71Var.U) {
                    if (!f71Var.h0) {
                        if (r0Var.b2 == null) {
                            r0Var.T0();
                            break;
                        }
                    } else {
                        f71Var.setLoading(true);
                        if (r0Var.d2 == null) {
                            TL_aicompose.createTone createtone = new TL_aicompose.createTone();
                            createtone.display_author = ck2Var.a.q;
                            createtone.emoji_id = r0Var.b2.longValue();
                            createtone.title = nz3Var2.getText().toString();
                            createtone.prompt = nz3Var.getText().toString();
                            final byte b6 = 1;
                            ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(createtone, new tc((byte) 0), new rvc() { // from class: m0
                                @Override // rvc
                                public final void a(Object obj3, Object obj4) {
                                    byte b7 = b6;
                                    f6c f6cVar2 = f6cVar;
                                    r0 r0Var2 = r0Var;
                                    TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj3;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                                    switch (b7) {
                                        case 0:
                                            r0Var2.a2.setLoading(false);
                                            if (aiComposeTone == null) {
                                                if (tL_error != null) {
                                                    wz8.v(r0Var2.Z1, f6cVar2, tL_error, false);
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
                                                        wz8.v(frameLayout, f6cVar2, tL_error, false);
                                                        break;
                                                    } else {
                                                        a1.m1(new d51(frameLayout, f6cVar2), r0Var2.a);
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
                            TL_aicompose.updateTone updatetone = new TL_aicompose.updateTone();
                            updatetone.flags |= 1;
                            updatetone.display_author = ck2Var.a.q;
                            updatetone.tone = TL_aicompose.InputAiComposeTone.from(r0Var.d2);
                            updatetone.flags |= 2;
                            updatetone.emoji_id = r0Var.b2.longValue();
                            updatetone.flags |= 4;
                            updatetone.title = nz3Var2.getText().toString();
                            updatetone.flags |= 8;
                            updatetone.prompt = nz3Var.getText().toString();
                            final byte b7 = 0;
                            ConnectionsManager.getInstance(r0Var.a).sendRequestTyped(updatetone, new tc(b7), new rvc() { // from class: m0
                                @Override // rvc
                                public final void a(Object obj3, Object obj4) {
                                    byte b72 = b7;
                                    f6c f6cVar2 = f6cVar;
                                    r0 r0Var2 = r0Var;
                                    TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj3;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                                    switch (b72) {
                                        case 0:
                                            r0Var2.a2.setLoading(false);
                                            if (aiComposeTone == null) {
                                                if (tL_error != null) {
                                                    wz8.v(r0Var2.Z1, f6cVar2, tL_error, false);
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
                                                        wz8.v(frameLayout, f6cVar2, tL_error, false);
                                                        break;
                                                    } else {
                                                        a1.m1(new d51(frameLayout, f6cVar2), r0Var2.a);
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
                ((yvc) obj2).a((TL_aicompose.AiComposeTone) obj);
                break;
            case 3:
                p5 p5Var = (p5) obj2;
                long n = gl3.n(((TL_stars.TL_StarGiftAuctionAcquiredGift) obj).peer);
                p5Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null && !muc.C(n)) {
                    Bundle bundle = new Bundle();
                    if (n > 0) {
                        bundle.putLong("user_id", n);
                        if (n == ztc.h(p5Var.a).e()) {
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
                int indexOf = t7Var.k0.indexOf(s7Var.getFilter());
                if (t7Var.l0 == indexOf) {
                    if (s7Var.getFilter().h) {
                        if (!s7Var.a.f) {
                            s7Var.setSelectedForDelete(true);
                            break;
                        } else {
                            hp4 filter = s7Var.getFilter();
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
                        o7Var.g(((Integer) view.getTag()).intValue());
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
                ((gu) obj).run();
                ibVar.x.k3.O(true);
                break;
            case 7:
                ((fc) obj2).O0((Context) obj);
                break;
            case 8:
                ee eeVar = (ee) obj2;
                if (!((md) obj).a) {
                    wd wdVar = eeVar.q0;
                    if (wdVar != null) {
                        wdVar.p(eeVar, -1);
                    }
                    if (eeVar.n0) {
                        eeVar.dismiss();
                        break;
                    }
                }
                break;
            case 9:
                ee eeVar2 = (ee) obj2;
                if (!((md) obj).a) {
                    wd wdVar2 = eeVar2.s0;
                    if (wdVar2 != null) {
                        wdVar2.p(eeVar2, -2);
                    }
                    if (eeVar2.n0) {
                        eeVar2.cancel();
                        break;
                    }
                }
                break;
            case 10:
                ee eeVar3 = (ee) obj2;
                if (!((md) obj).a) {
                    wd wdVar3 = eeVar3.w0;
                    if (wdVar3 != null) {
                        wdVar3.p(eeVar3, -2);
                    }
                    if (eeVar3.n0) {
                        eeVar3.dismiss();
                        break;
                    }
                }
                break;
            case 11:
                ee eeVar4 = (ee) obj2;
                if (!((md) obj).a) {
                    sy9 sy9Var = eeVar4.u0;
                    if (sy9Var != null) {
                        sy9Var.p(eeVar4, -2);
                    }
                    if (eeVar4.n0) {
                        eeVar4.cancel();
                        break;
                    }
                }
                break;
            case 12:
                ((jz0) ((sud) obj2).b).z0.run();
                ((yvc) obj).a(null);
                break;
            case 13:
                t7 t7Var3 = (t7) obj2;
                bk bkVar = (bk) obj;
                t7Var3.U(null, null);
                t7Var3.O(bkVar.d, false);
                t7Var3.setupPopupRadialSelectors(bkVar.f);
                t7Var3.I(bkVar.e);
                break;
            case 14:
                int intValue = ((Integer) view.getTag()).intValue();
                ((AlertDialog$Builder) obj2).a.M0.run();
                ((eb3) obj).onClick(null, intValue);
                break;
            case 15:
                boolean[] zArr = (boolean[]) obj2;
                boolean z2 = !zArr[0];
                zArr[0] = z2;
                ((gk2) view).c(z2, true);
                ((gh) obj).run();
                break;
            case 16:
                ((boolean[]) obj2)[0] = true;
                ((wy0) obj).run();
                break;
            case 17:
                o oVar = (o) obj2;
                Activity activity = (Activity) obj;
                rx rxVar = oVar.O;
                if (!oVar.l0.E0) {
                    m mVar = oVar.y0[0];
                    if (!mVar.e()) {
                        if (rxVar == null) {
                            mVar.b.E0(0);
                            break;
                        } else {
                            g5b g5bVar = new g5b(activity);
                            g5bVar.a = 1;
                            g5bVar.s = -cm.M(32.0f);
                            mVar.d.v0(g5bVar);
                            break;
                        }
                    } else if (mVar.getWebView() != null && !oVar.l0.d0) {
                        if (oVar.m0 != null) {
                            ix0 webView = mVar.getWebView();
                            if (webView != null) {
                                str = webView.getTitle();
                                str2 = webView.getUrl();
                            } else {
                                str = null;
                                str2 = null;
                            }
                            String r = nx0.r(str2);
                            ib ibVar2 = oVar.m0;
                            Bitmap favicon = webView != null ? webView.getFavicon() : null;
                            if (TextUtils.isEmpty(str)) {
                                str = on6.M0(2131742345, null);
                            }
                            String str4 = TextUtils.isEmpty(r) ? "about:blank" : r;
                            gu guVar = new gu(oVar, r, b4);
                            sd sdVar = new sd(oVar, mVar, activity, b5);
                            wt wtVar = new wt(oVar, b5);
                            wt wtVar2 = new wt(oVar, b2);
                            b0 b0Var = new b0(oVar, r, mVar, b3);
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
                            textView.setText(m14.m(str, textView.getPaint().getFontMetricsInt(), false, r8, 0));
                            try {
                                try {
                                    Uri parse = Uri.parse(str4);
                                    str4 = l21.x(parse, r8, r8, l21.a(parse.getHost()), r8);
                                } catch (Exception e) {
                                    pj4.g(e, false);
                                }
                                str3 = URLDecoder.decode(str4.replaceAll("\\+", "%2b"), "UTF-8");
                            } catch (Exception e2) {
                                pj4.g(e2, true);
                                str3 = str4;
                            }
                            TextView textView2 = ibVar2.s;
                            b4 = 0;
                            textView2.setText(m14.m(str3, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            ibVar2.P = sdVar;
                            ibVar2.Q = wtVar;
                            ibVar2.R = wtVar2;
                            ibVar2.e.setOnClickListener(new s(ibVar2, guVar, (byte) 6));
                            ibVar2.n.setOnClickListener(b0Var);
                            ibVar2.b = false;
                            ibVar2.setInput(null);
                            zaVar.k3.O(true);
                            zaVar.B0(0);
                        }
                        vu vuVar = oVar.l0;
                        x0 x0Var = new x0(mVar, activity, (byte) 3);
                        uu0 uu0Var = vuVar.f0;
                        uu0Var.setText("");
                        uu0Var.setSelection(b4, uu0Var.getText().length());
                        uu0Var.setScrollX(b4);
                        vuVar.z0 = x0Var;
                        vuVar.k(true);
                        break;
                    }
                }
                break;
            case 18:
                dv dvVar = (dv) obj2;
                bu5 bu5Var = (bu5) obj;
                if (dvVar.h == 0) {
                    dvVar.a(1, true);
                    int i2 = ((o) bu5Var).b0;
                    TLRPC.Chat chat = bu5Var.n;
                    TLRPC.TL_channels_joinChannel tL_channels_joinChannel = new TLRPC.TL_channels_joinChannel();
                    tL_channels_joinChannel.channel = ep7.i1(chat);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(tL_channels_joinChannel, new e((Object) dvVar, i2, (Object) tL_channels_joinChannel, (Object) chat, (byte) 2));
                    break;
                }
                break;
            case 19:
                z30 z30Var = (z30) obj2;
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
                if (currentTimeMillis - z30Var.I2 > 300) {
                    int i5 = ep7.f1().getInt("speedhint", 0) + 1;
                    if (i5 > 2) {
                        i5 = -10;
                    }
                    ep7.f1().edit().putInt("speedhint", i5).apply();
                    if (i5 >= 0 && z30Var.b != null) {
                        k30 k30Var = new k30(5, null, z30Var.getContext(), false);
                        z30Var.H2 = k30Var;
                        k30Var.setExtraTranslationY(cm.M(6.0f));
                        z30Var.H2.setText(on6.M0(2131744793, null));
                        z30Var.w1.addView(z30Var.H2, zdf.d(-2, -2.0f, 48, 0.0f, 0.0f, 6.0f, 0.0f));
                        z30Var.H2.c(z30Var.N1);
                    }
                }
                z30Var.I2 = currentTimeMillis;
                break;
            case 20:
                ((y56) obj).v();
                ((z30) obj2).E0(6);
                break;
            case 21:
                wx6 wx6Var = (wx6) obj;
                z30 z30Var2 = (z30) ((q30) obj2).J;
                int i6 = z30Var2.a;
                LaunchActivity launchActivity = z30Var2.y2;
                ArrayList arrayList = (ArrayList) ep7.s1(i6).w.get(0);
                if ((arrayList != null ? arrayList.size() : 0) > 10 && !TextUtils.isEmpty(wx6Var.getText().toString())) {
                    String charSequence = wx6Var.getText().toString();
                    if (launchActivity.N().getLastFragment() instanceof bp3) {
                        bp3 bp3Var = (bp3) launchActivity.N().getLastFragment();
                        ArrayList arrayList2 = (ArrayList) bp3Var.getMessagesController().w.get(0);
                        int size = arrayList2 != null ? arrayList2.size() : 0;
                        if (!bp3Var.q2 && (size > 10 || bp3Var.O)) {
                            if (bp3Var.o2) {
                                bp3Var.b0.r.setText(charSequence);
                                bp3Var.b0.r.setSelection(charSequence.length());
                                io3 io3Var = bp3Var.G0;
                                if (io3Var != null && (N = io3Var.N(3)) >= 0 && bp3Var.G0.getTabsView().getCurrentTabId() != N) {
                                    bp3Var.G0.getTabsView().f(N, N);
                                }
                            } else {
                                bp3Var.y = 3;
                                bp3Var.b0.r.setText(charSequence);
                                bp3Var.b0.r.setSelection(charSequence.length());
                            }
                            z30Var2.dismiss();
                            break;
                        }
                    }
                    bp3 bp3Var2 = new bp3(null);
                    bp3Var2.s2 = charSequence;
                    bp3Var2.y = 3;
                    launchActivity.u0(bp3Var2, false, false);
                    z30Var2.dismiss();
                    break;
                }
                break;
            case 22:
                id0 id0Var = (id0) obj2;
                ((boolean[]) obj)[0] = true;
                id0Var.M.G1(id0Var.h0);
                id0Var.U.dismiss();
                break;
            case 23:
                xd0 xd0Var = (xd0) obj2;
                xd0Var.b(false);
                xd0Var.e.i((yd0) obj);
                break;
            case 24:
                ((xu0) obj2).y0((Context) obj, view);
                break;
            case 25:
                ty0 ty0Var = (ty0) obj2;
                kr0 kr0Var = (kr0) obj;
                if (kr0Var.c()) {
                    kr0Var.a();
                } else {
                    File file = kr0Var.d;
                    if (file != null && file.exists()) {
                        File file2 = kr0Var.d;
                        cm.v2(file2, file2.getName(), null, LaunchActivity.L1, null, true);
                    }
                }
                y56 y56Var = ty0Var.S0;
                if (y56Var != null) {
                    y56Var.v();
                    ty0Var.S0 = null;
                    break;
                }
                break;
            case 26:
                cm.g(((TL_account.TL_businessChatLink) obj2).link);
                d51.b0((zw1) obj).k(false).j();
                break;
            case 27:
                ((c91) ((a91) obj2).f).E0((gk2) obj);
                break;
            case 28:
                k91 k91Var = (k91) obj2;
                t91 t91Var = (t91) obj;
                p91 p91Var = k91Var.f.J;
                if (p91Var != null) {
                    p91Var.e(t91Var.c, t91Var.d, true);
                }
                o8 o8Var = k91Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    break;
                }
                break;
            default:
                nb1 nb1Var = (nb1) obj2;
                kb1 kb1Var = (kb1) obj;
                ArrayList arrayList3 = kb1Var.b;
                if (arrayList3.size() != 1) {
                    boolean z3 = kb1Var.e;
                    HashSet hashSet = new HashSet();
                    int size2 = arrayList3.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj3 = arrayList3.get(i7);
                        i7++;
                        hashSet.add(Long.valueOf(((TLRPC.User) obj3).id));
                    }
                    TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                    tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) kb1Var.c.get(0)).id;
                    ee eeVar5 = new ee(3, null, nb1Var.getParentActivity());
                    TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                    getgroupcall.call = tL_inputGroupCallInviteMessage;
                    getgroupcall.limit = nb1Var.getMessagesController().q4.G3.f();
                    eeVar5.setOnCancelListener(new ta1(nb1Var, nb1Var.getConnectionsManager().sendRequest(getgroupcall, new sa1(nb1Var, eeVar5, hashSet, tL_inputGroupCallInviteMessage, z3, (byte) 1)), b5));
                    eeVar5.r(600L);
                    break;
                } else {
                    TLRPC.User user = (TLRPC.User) arrayList3.get(0);
                    TLRPC.UserFull Y1 = nb1Var.getMessagesController().Y1(user.id);
                    nb1Var.O = user;
                    boolean z4 = kb1Var.e;
                    u5d.m(user, z4, z4 || (Y1 != null && Y1.video_calls_available), nb1Var.getParentActivity(), null, nb1Var.getAccountInstance());
                    break;
                }
        }
    }
}
