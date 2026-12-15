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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                new ot8(42, (rxb) obj, ((b1) obj2).getContext()).show();
                break;
            case 1:
                final s0 s0Var = (s0) obj2;
                final rxb rxbVar = (rxb) obj;
                xw3 xw3Var = s0Var.S1;
                xw3 xw3Var2 = s0Var.R1;
                yi2 yi2Var = s0Var.U1;
                o61 o61Var = s0Var.X1;
                if (!o61Var.R) {
                    if (!o61Var.e0) {
                        if (s0Var.Y1 == null) {
                            s0Var.T0();
                            break;
                        }
                    } else {
                        o61Var.setLoading(true);
                        if (s0Var.a2 == null) {
                            TL_aicompose.createTone createtone = new TL_aicompose.createTone();
                            createtone.display_author = yi2Var.a.q;
                            createtone.emoji_id = s0Var.Y1.longValue();
                            createtone.title = xw3Var2.getText().toString();
                            createtone.prompt = xw3Var.getText().toString();
                            final byte b6 = 1;
                            ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(createtone, new tc((byte) 0), new jmc() { // from class: n0
                                @Override // jmc
                                public final void a(Object obj3, Object obj4) {
                                    byte b7 = b6;
                                    rxb rxbVar2 = rxbVar;
                                    s0 s0Var2 = s0Var;
                                    TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj3;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                                    switch (b7) {
                                        case 0:
                                            s0Var2.X1.setLoading(false);
                                            if (aiComposeTone == null) {
                                                if (tL_error != null) {
                                                    zs8.v(s0Var2.W1, rxbVar2, tL_error, false);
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
                                                        zs8.v(frameLayout, rxbVar2, tL_error, false);
                                                        break;
                                                    } else {
                                                        b1.m1(new m41(frameLayout, rxbVar2), s0Var2.a);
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
                            updatetone.display_author = yi2Var.a.q;
                            updatetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.a2);
                            updatetone.flags |= 2;
                            updatetone.emoji_id = s0Var.Y1.longValue();
                            updatetone.flags |= 4;
                            updatetone.title = xw3Var2.getText().toString();
                            updatetone.flags |= 8;
                            updatetone.prompt = xw3Var.getText().toString();
                            final byte b7 = 0;
                            ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(updatetone, new tc(b7), new jmc() { // from class: n0
                                @Override // jmc
                                public final void a(Object obj3, Object obj4) {
                                    byte b72 = b7;
                                    rxb rxbVar2 = rxbVar;
                                    s0 s0Var2 = s0Var;
                                    TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj3;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                                    switch (b72) {
                                        case 0:
                                            s0Var2.X1.setLoading(false);
                                            if (aiComposeTone == null) {
                                                if (tL_error != null) {
                                                    zs8.v(s0Var2.W1, rxbVar2, tL_error, false);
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
                                                        zs8.v(frameLayout, rxbVar2, tL_error, false);
                                                        break;
                                                    } else {
                                                        b1.m1(new m41(frameLayout, rxbVar2), s0Var2.a);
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
                ((qmc) obj2).a((TL_aicompose.AiComposeTone) obj);
                break;
            case 3:
                p5 p5Var = (p5) obj2;
                long n = ri3.n(((TL_stars.TL_StarGiftAuctionAcquiredGift) obj).peer);
                p5Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null && !klc.C(n)) {
                    Bundle bundle = new Bundle();
                    if (n > 0) {
                        bundle.putLong("user_id", n);
                        if (n == wkc.h(p5Var.a).e()) {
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
                            nl4 filter = s7Var.getFilter();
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
                ((eu) obj).run();
                ibVar.x.h3.O(true);
                break;
            case 7:
                ((fc) obj2).H0((Context) obj);
                break;
            case 8:
                de deVar = (de) obj2;
                if (!((ld) obj).a) {
                    vd vdVar = deVar.n0;
                    if (vdVar != null) {
                        vdVar.o(deVar, -1);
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
                        vdVar2.o(deVar2, -2);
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
                        vdVar3.o(deVar3, -2);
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
                    or9 or9Var = deVar4.r0;
                    if (or9Var != null) {
                        or9Var.o(deVar4, -2);
                    }
                    if (deVar4.k0) {
                        deVar4.cancel();
                        break;
                    }
                }
                break;
            case 12:
                ((vy0) ((rjd) obj2).a).w0.run();
                ((qmc) obj).a(null);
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
                ((y93) obj).onClick(null, intValue);
                break;
            case 15:
                boolean[] zArr = (boolean[]) obj2;
                boolean z2 = !zArr[0];
                zArr[0] = z2;
                ((dj2) view).c(z2, true);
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
                            mVar.b.D0(0);
                            break;
                        } else {
                            exa exaVar = new exa(activity);
                            exaVar.a = 1;
                            exaVar.s = -bm.M(32.0f);
                            mVar.d.v0(exaVar);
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
                            ib ibVar2 = oVar.j0;
                            Bitmap favicon = webView != null ? webView.getFavicon() : null;
                            if (TextUtils.isEmpty(str)) {
                                str = fi6.M0(2131742383, null);
                            }
                            String str4 = TextUtils.isEmpty(r) ? "about:blank" : r;
                            eu euVar = new eu(oVar, r, b4);
                            rd rdVar = new rd(oVar, mVar, activity, b5);
                            ut utVar = new ut(oVar, b5);
                            ut utVar2 = new ut(oVar, b2);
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
                            textView.setText(oy3.m(str, textView.getPaint().getFontMetricsInt(), false, r8, 0));
                            try {
                                try {
                                    Uri parse = Uri.parse(str4);
                                    str4 = v11.x(parse, r8, r8, v11.a(parse.getHost()), r8);
                                } catch (Exception e) {
                                    zf4.g(e, false);
                                }
                                str3 = URLDecoder.decode(str4.replaceAll("\\+", "%2b"), "UTF-8");
                            } catch (Exception e2) {
                                zf4.g(e2, true);
                                str3 = str4;
                            }
                            TextView textView2 = ibVar2.s;
                            b4 = 0;
                            textView2.setText(oy3.m(str3, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            ibVar2.M = rdVar;
                            ibVar2.N = utVar;
                            ibVar2.O = utVar2;
                            ibVar2.e.setOnClickListener(new t(ibVar2, euVar, (byte) 6));
                            ibVar2.n.setOnClickListener(c0Var);
                            ibVar2.b = false;
                            ibVar2.setInput(null);
                            zaVar.h3.O(true);
                            zaVar.A0(0);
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
                ep5 ep5Var = (ep5) obj;
                if (bvVar.h == 0) {
                    bvVar.a(1, true);
                    int i2 = ((o) ep5Var).Y;
                    TLRPC.Chat chat = ep5Var.n;
                    TLRPC.TL_channels_joinChannel tL_channels_joinChannel = new TLRPC.TL_channels_joinChannel();
                    tL_channels_joinChannel.channel = ij7.i1(chat);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(tL_channels_joinChannel, new f((Object) bvVar, i2, (Object) tL_channels_joinChannel, (Object) chat, (byte) 2));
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
                MediaController.y().k0(true, fArr[i4]);
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - p30Var.F2 > 300) {
                    int i5 = ij7.f1().getInt("speedhint", 0) + 1;
                    if (i5 > 2) {
                        i5 = -10;
                    }
                    ij7.f1().edit().putInt("speedhint", i5).apply();
                    if (i5 >= 0 && p30Var.b != null) {
                        a30 a30Var = new a30(5, null, p30Var.getContext(), false);
                        p30Var.E2 = a30Var;
                        a30Var.setExtraTranslationY(bm.M(6.0f));
                        p30Var.E2.setText(fi6.M0(2131744829, null));
                        p30Var.t1.addView(p30Var.E2, x2f.d(-2, -2.0f, 48, 0.0f, 0.0f, 6.0f, 0.0f));
                        p30Var.E2.c(p30Var.K1);
                    }
                }
                p30Var.F2 = currentTimeMillis;
                break;
            case 20:
                ((q06) obj).v();
                ((p30) obj2).E0(6);
                break;
            case 21:
                xr6 xr6Var = (xr6) obj;
                p30 p30Var2 = (p30) ((g30) obj2).G;
                int i6 = p30Var2.a;
                LaunchActivity launchActivity = p30Var2.v2;
                ArrayList arrayList = (ArrayList) ij7.s1(i6).w.get(0);
                if ((arrayList != null ? arrayList.size() : 0) > 10 && !TextUtils.isEmpty(xr6Var.getText().toString())) {
                    String charSequence = xr6Var.getText().toString();
                    if (launchActivity.N().getLastFragment() instanceof nm3) {
                        nm3 nm3Var = (nm3) launchActivity.N().getLastFragment();
                        ArrayList arrayList2 = (ArrayList) nm3Var.getMessagesController().w.get(0);
                        int size = arrayList2 != null ? arrayList2.size() : 0;
                        if (!nm3Var.n2 && (size > 10 || nm3Var.L)) {
                            if (nm3Var.l2) {
                                nm3Var.Y.r.setText(charSequence);
                                nm3Var.Y.r.setSelection(charSequence.length());
                                ul3 ul3Var = nm3Var.D0;
                                if (ul3Var != null && (N = ul3Var.N(3)) >= 0 && nm3Var.D0.getTabsView().getCurrentTabId() != N) {
                                    nm3Var.D0.getTabsView().f(N, N);
                                }
                            } else {
                                nm3Var.y = 3;
                                nm3Var.Y.r.setText(charSequence);
                                nm3Var.Y.r.setSelection(charSequence.length());
                            }
                            p30Var2.dismiss();
                            break;
                        }
                    }
                    nm3 nm3Var2 = new nm3(null);
                    nm3Var2.p2 = charSequence;
                    nm3Var2.y = 3;
                    launchActivity.u0(nm3Var2, false, false);
                    p30Var2.dismiss();
                    break;
                }
                break;
            case 22:
                xc0 xc0Var = (xc0) obj2;
                ((boolean[]) obj)[0] = true;
                xc0Var.J.G1(xc0Var.e0);
                xc0Var.R.dismiss();
                break;
            case 23:
                md0 md0Var = (md0) obj2;
                md0Var.b(false);
                md0Var.e.i((nd0) obj);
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
                        bm.v2(file2, file2.getName(), null, LaunchActivity.I1, null, true);
                    }
                }
                q06 q06Var = fy0Var.P0;
                if (q06Var != null) {
                    q06Var.v();
                    fy0Var.P0 = null;
                    break;
                }
                break;
            case 26:
                bm.g(((TL_account.TL_businessChatLink) obj2).link);
                m41.b0((gw1) obj).k(false).j();
                break;
            case 27:
                ((l81) ((j81) obj2).f).x0((dj2) obj);
                break;
            case 28:
                t81 t81Var = (t81) obj2;
                c91 c91Var = (c91) obj;
                y81 y81Var = t81Var.f.G;
                if (y81Var != null) {
                    y81Var.c(c91Var.c, c91Var.d, true);
                }
                o8 o8Var = t81Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    break;
                }
                break;
            default:
                wa1 wa1Var = (wa1) obj2;
                ta1 ta1Var = (ta1) obj;
                ArrayList arrayList3 = ta1Var.b;
                if (arrayList3.size() != 1) {
                    boolean z3 = ta1Var.e;
                    HashSet hashSet = new HashSet();
                    int size2 = arrayList3.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj3 = arrayList3.get(i7);
                        i7++;
                        hashSet.add(Long.valueOf(((TLRPC.User) obj3).id));
                    }
                    TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                    tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) ta1Var.c.get(0)).id;
                    de deVar5 = new de(3, null, wa1Var.getParentActivity());
                    TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                    getgroupcall.call = tL_inputGroupCallInviteMessage;
                    getgroupcall.limit = wa1Var.getMessagesController().n4.F3.f();
                    deVar5.setOnCancelListener(new ca1(wa1Var, wa1Var.getConnectionsManager().sendRequest(getgroupcall, new ba1(wa1Var, deVar5, hashSet, tL_inputGroupCallInviteMessage, z3, (byte) 1)), b5));
                    deVar5.r(600L);
                    break;
                } else {
                    TLRPC.User user = (TLRPC.User) arrayList3.get(0);
                    TLRPC.UserFull Y1 = wa1Var.getMessagesController().Y1(user.id);
                    wa1Var.L = user;
                    boolean z4 = ta1Var.e;
                    zuc.m(user, z4, z4 || (Y1 != null && Y1.video_calls_available), wa1Var.getParentActivity(), null, wa1Var.getAccountInstance());
                    break;
                }
        }
    }
}
