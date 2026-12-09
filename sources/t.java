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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
        byte b2 = 2;
        byte b3 = 6;
        byte b4 = 0;
        byte b5 = 1;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                new ys8(42, (iwb) obj, ((b1) obj2).getContext()).show();
                break;
            case 1:
                final s0 s0Var = (s0) obj2;
                final iwb iwbVar = (iwb) obj;
                lw3 lw3Var = s0Var.S1;
                lw3 lw3Var2 = s0Var.R1;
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
                            createtone.title = lw3Var2.getText().toString();
                            createtone.prompt = lw3Var.getText().toString();
                            final byte b6 = 1;
                            ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(createtone, new tc((byte) 0), new zkc() { // from class: n0
                                @Override // zkc
                                public final void a(Object obj3, Object obj4) {
                                    byte b7 = b6;
                                    iwb iwbVar2 = iwbVar;
                                    s0 s0Var2 = s0Var;
                                    TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj3;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                                    switch (b7) {
                                        case 0:
                                            s0Var2.X1.setLoading(false);
                                            if (aiComposeTone == null) {
                                                if (tL_error != null) {
                                                    js8.u(s0Var2.W1, iwbVar2, tL_error, false);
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
                                                        js8.u(frameLayout, iwbVar2, tL_error, false);
                                                        break;
                                                    } else {
                                                        b1.m1(new m41(frameLayout, iwbVar2), s0Var2.a);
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
                            updatetone.title = lw3Var2.getText().toString();
                            updatetone.flags |= 8;
                            updatetone.prompt = lw3Var.getText().toString();
                            final byte b7 = 0;
                            ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(updatetone, new tc(b7), new zkc() { // from class: n0
                                @Override // zkc
                                public final void a(Object obj3, Object obj4) {
                                    byte b72 = b7;
                                    iwb iwbVar2 = iwbVar;
                                    s0 s0Var2 = s0Var;
                                    TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj3;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                                    switch (b72) {
                                        case 0:
                                            s0Var2.X1.setLoading(false);
                                            if (aiComposeTone == null) {
                                                if (tL_error != null) {
                                                    js8.u(s0Var2.W1, iwbVar2, tL_error, false);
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
                                                        js8.u(frameLayout, iwbVar2, tL_error, false);
                                                        break;
                                                    } else {
                                                        b1.m1(new m41(frameLayout, iwbVar2), s0Var2.a);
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
                ((glc) obj2).a((TL_aicompose.AiComposeTone) obj);
                break;
            case 3:
                p5 p5Var = (p5) obj2;
                long n = gi3.n(((TL_stars.TL_StarGiftAuctionAcquiredGift) obj).peer);
                p5Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null && !bkc.C(n)) {
                    Bundle bundle = new Bundle();
                    if (n > 0) {
                        bundle.putLong("user_id", n);
                        if (n == njc.h(p5Var.a).e()) {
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
                        o7Var.k(((Integer) view.getTag()).intValue());
                        break;
                    }
                } else {
                    s6Var.o(((Integer) view.getTag()).intValue());
                    break;
                }
                break;
            case 6:
                ib ibVar = (ib) obj2;
                ibVar.b = true;
                ((du) obj).run();
                ibVar.x.h3.O(true);
                break;
            case 7:
                ((fc) obj2).G0((Context) obj);
                break;
            case 8:
                de deVar = (de) obj2;
                if (!((ld) obj).a) {
                    vd vdVar = deVar.n0;
                    if (vdVar != null) {
                        vdVar.m(deVar, -1);
                    }
                    if (deVar.k0) {
                        deVar.dismiss();
                        break;
                    }
                }
                break;
            case 9:
                de deVar2 = (de) obj2;
                if (!((ld) obj).a) {
                    vd vdVar2 = deVar2.p0;
                    if (vdVar2 != null) {
                        vdVar2.m(deVar2, -2);
                    }
                    if (deVar2.k0) {
                        deVar2.cancel();
                        break;
                    }
                }
                break;
            case 10:
                de deVar3 = (de) obj2;
                if (!((ld) obj).a) {
                    vd vdVar3 = deVar3.t0;
                    if (vdVar3 != null) {
                        vdVar3.m(deVar3, -2);
                    }
                    if (deVar3.k0) {
                        deVar3.dismiss();
                        break;
                    }
                }
                break;
            case 11:
                de deVar4 = (de) obj2;
                if (!((ld) obj).a) {
                    rq9 rq9Var = deVar4.r0;
                    if (rq9Var != null) {
                        rq9Var.m(deVar4, -2);
                    }
                    if (deVar4.k0) {
                        deVar4.cancel();
                        break;
                    }
                }
                break;
            case 12:
                ((vy0) ((oo6) obj2).a).w0.run();
                ((glc) obj).a(null);
                break;
            case 13:
                t7 t7Var3 = (t7) obj2;
                ak akVar = (ak) obj;
                t7Var3.U(null, null);
                t7Var3.O(akVar.d, false);
                t7Var3.setupPopupRadialSelectors(akVar.f);
                t7Var3.I(akVar.e);
                break;
            case 14:
                int intValue = ((Integer) view.getTag()).intValue();
                ((AlertDialog$Builder) obj2).a.J0.run();
                ((m93) obj).onClick(null, intValue);
                break;
            case 15:
                boolean[] zArr = (boolean[]) obj2;
                boolean z2 = !zArr[0];
                zArr[0] = z2;
                ((ri2) view).c(z2, true);
                ((fh) obj).run();
                break;
            case 16:
                ((boolean[]) obj2)[0] = true;
                ((iy0) obj).run();
                break;
            case 17:
                o oVar = (o) obj2;
                Activity activity = (Activity) obj;
                px pxVar = oVar.L;
                if (!oVar.i0.B0) {
                    m mVar = oVar.v0[0];
                    if (!mVar.e()) {
                        if (pxVar == null) {
                            mVar.b.C0(0);
                            break;
                        } else {
                            bwa bwaVar = new bwa(activity);
                            bwaVar.a = 1;
                            bwaVar.s = -bm.M(32.0f);
                            mVar.d.v0(bwaVar);
                            break;
                        }
                    } else if (mVar.getWebView() != null && !oVar.i0.a0) {
                        if (oVar.j0 != null) {
                            vw0 webView = mVar.getWebView();
                            if (webView != null) {
                                str = webView.getTitle();
                                str2 = webView.getUrl();
                            } else {
                                str = null;
                                str2 = null;
                            }
                            String r = zw0.r(str2);
                            ib ibVar2 = oVar.j0;
                            Bitmap favicon = webView != null ? webView.getFavicon() : null;
                            if (TextUtils.isEmpty(str)) {
                                str = kh6.M0(2131742417, null);
                            }
                            String str4 = TextUtils.isEmpty(r) ? "about:blank" : r;
                            du duVar = new du(oVar, r, b4);
                            rd rdVar = new rd(oVar, mVar, activity, b5);
                            tt ttVar = new tt(oVar, b5);
                            tt ttVar2 = new tt(oVar, b2);
                            c0 c0Var = new c0(oVar, r, mVar, b3);
                            za zaVar = ibVar2.x;
                            ImageView imageView = ibVar2.f;
                            if (favicon == null) {
                                imageView.setImageResource(R.drawable.msg_language);
                                imageView.setColorFilter(new PorterDuffColorFilter(ibVar2.I, PorterDuff.Mode.SRC_IN));
                                r8 = 0;
                            } else {
                                imageView.setImageDrawable(new BitmapDrawable(ibVar2.getContext().getResources(), favicon));
                                r8 = 0;
                                imageView.setColorFilter((ColorFilter) null);
                            }
                            TextView textView = ibVar2.r;
                            textView.setText(dy3.m(str, textView.getPaint().getFontMetricsInt(), false, r8, 0));
                            try {
                                try {
                                    Uri parse = Uri.parse(str4);
                                    str4 = v11.x(parse, r8, r8, v11.a(parse.getHost()), r8);
                                } catch (Exception e) {
                                    mf4.g(e, false);
                                }
                                str3 = URLDecoder.decode(str4.replaceAll("\\+", "%2b"), "UTF-8");
                            } catch (Exception e2) {
                                mf4.g(e2, true);
                                str3 = str4;
                            }
                            TextView textView2 = ibVar2.s;
                            b4 = 0;
                            textView2.setText(dy3.m(str3, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            ibVar2.M = rdVar;
                            ibVar2.N = ttVar;
                            ibVar2.O = ttVar2;
                            ibVar2.e.setOnClickListener(new t(ibVar2, duVar, (byte) 6));
                            ibVar2.n.setOnClickListener(c0Var);
                            ibVar2.b = false;
                            ibVar2.setInput(null);
                            zaVar.h3.O(true);
                            zaVar.z0(0);
                        }
                        tu tuVar = oVar.i0;
                        y0 y0Var = new y0(mVar, activity, (byte) 3);
                        gu0 gu0Var = tuVar.c0;
                        gu0Var.setText("");
                        gu0Var.setSelection(b4, gu0Var.getText().length());
                        gu0Var.setScrollX(b4);
                        tuVar.w0 = y0Var;
                        tuVar.k(true);
                        break;
                    }
                }
                break;
            case 18:
                bv bvVar = (bv) obj2;
                ko5 ko5Var = (ko5) obj;
                if (bvVar.h == 0) {
                    bvVar.a(1, true);
                    int i2 = ((o) ko5Var).Y;
                    TLRPC.Chat chat = ko5Var.n;
                    TLRPC.TL_channels_joinChannel tL_channels_joinChannel = new TLRPC.TL_channels_joinChannel();
                    tL_channels_joinChannel.channel = xi7.i1(chat);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(tL_channels_joinChannel, new f((Object) bvVar, i2, (Object) tL_channels_joinChannel, (Object) chat, (byte) 2));
                    break;
                }
                break;
            case 19:
                q30 q30Var = (q30) obj2;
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
                if (currentTimeMillis - q30Var.F2 > 300) {
                    int i5 = xi7.f1().getInt("speedhint", 0) + 1;
                    if (i5 > 2) {
                        i5 = -10;
                    }
                    xi7.f1().edit().putInt("speedhint", i5).apply();
                    if (i5 >= 0 && q30Var.b != null) {
                        b30 b30Var = new b30(5, null, q30Var.getContext(), false);
                        q30Var.E2 = b30Var;
                        b30Var.setExtraTranslationY(bm.M(6.0f));
                        q30Var.E2.setText(kh6.M0(2131744859, null));
                        q30Var.t1.addView(q30Var.E2, k1f.d(-2, -2.0f, 48, 0.0f, 0.0f, 6.0f, 0.0f));
                        q30Var.E2.c(q30Var.K1);
                    }
                }
                q30Var.F2 = currentTimeMillis;
                break;
            case 20:
                ((wz5) obj).v();
                ((q30) obj2).E0(6);
                break;
            case 21:
                er6 er6Var = (er6) obj;
                q30 q30Var2 = (q30) ((h30) obj2).G;
                int i6 = q30Var2.a;
                LaunchActivity launchActivity = q30Var2.v2;
                ArrayList arrayList = (ArrayList) xi7.s1(i6).w.get(0);
                if ((arrayList != null ? arrayList.size() : 0) > 10 && !TextUtils.isEmpty(er6Var.getText().toString())) {
                    String charSequence = er6Var.getText().toString();
                    if (launchActivity.N().getLastFragment() instanceof bm3) {
                        bm3 bm3Var = (bm3) launchActivity.N().getLastFragment();
                        ArrayList arrayList2 = (ArrayList) bm3Var.getMessagesController().w.get(0);
                        int size = arrayList2 != null ? arrayList2.size() : 0;
                        if (!bm3Var.n2 && (size > 10 || bm3Var.L)) {
                            if (bm3Var.l2) {
                                bm3Var.Y.r.setText(charSequence);
                                bm3Var.Y.r.setSelection(charSequence.length());
                                il3 il3Var = bm3Var.D0;
                                if (il3Var != null && (N = il3Var.N(3)) >= 0 && bm3Var.D0.getTabsView().getCurrentTabId() != N) {
                                    bm3Var.D0.getTabsView().e(N, N);
                                }
                            } else {
                                bm3Var.y = 3;
                                bm3Var.Y.r.setText(charSequence);
                                bm3Var.Y.r.setSelection(charSequence.length());
                            }
                            q30Var2.dismiss();
                            break;
                        }
                    }
                    bm3 bm3Var2 = new bm3(null);
                    bm3Var2.p2 = charSequence;
                    bm3Var2.y = 3;
                    launchActivity.u0(bm3Var2, false, false);
                    q30Var2.dismiss();
                    break;
                }
                break;
            case 22:
                wc0 wc0Var = (wc0) obj2;
                ((boolean[]) obj)[0] = true;
                wc0Var.K.G1(wc0Var.Z);
                wc0Var.T.dismiss();
                break;
            case 23:
                ld0 ld0Var = (ld0) obj2;
                ld0Var.b(false);
                ld0Var.e.h((md0) obj);
                break;
            case 24:
                ((ju0) obj2).r0((Context) obj, view);
                break;
            case 25:
                fy0 fy0Var = (fy0) obj2;
                tq0 tq0Var = (tq0) obj;
                if (tq0Var.c()) {
                    tq0Var.a();
                } else {
                    File file = tq0Var.d;
                    if (file != null && file.exists()) {
                        File file2 = tq0Var.d;
                        bm.v2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
                    }
                }
                wz5 wz5Var = fy0Var.P0;
                if (wz5Var != null) {
                    wz5Var.v();
                    fy0Var.P0 = null;
                    break;
                }
                break;
            case 26:
                bm.g(((TL_account.TL_businessChatLink) obj2).link);
                m41.b0((kw1) obj).k(false).j();
                break;
            case 27:
                ((i81) ((g81) obj2).f).w0((ri2) obj);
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
                    de deVar5 = new de(3, null, ta1Var.getParentActivity());
                    TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                    getgroupcall.call = tL_inputGroupCallInviteMessage;
                    getgroupcall.limit = ta1Var.getMessagesController().n4.H3.f();
                    deVar5.setOnCancelListener(new z91(ta1Var, ta1Var.getConnectionsManager().sendRequest(getgroupcall, new y91(ta1Var, deVar5, hashSet, tL_inputGroupCallInviteMessage, z3, (byte) 1)), b5));
                    deVar5.r(600L);
                    break;
                } else {
                    TLRPC.User user = (TLRPC.User) arrayList3.get(0);
                    TLRPC.UserFull Y1 = ta1Var.getMessagesController().Y1(user.id);
                    ta1Var.L = user;
                    boolean z4 = qa1Var.e;
                    ptc.m(user, z4, z4 || (Y1 != null && Y1.video_calls_available), ta1Var.getParentActivity(), null, ta1Var.getAccountInstance());
                    break;
                }
        }
    }
}
