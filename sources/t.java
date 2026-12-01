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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                new np8(42, (ysb) obj, ((b1) obj2).getContext()).show();
                break;
            case 1:
                final s0 s0Var = (s0) obj2;
                final ysb ysbVar = (ysb) obj;
                iv3 iv3Var = s0Var.S1;
                iv3 iv3Var2 = s0Var.R1;
                qh2 qh2Var = s0Var.U1;
                o51 o51Var = s0Var.X1;
                if (!o51Var.R) {
                    if (!o51Var.e0) {
                        if (s0Var.Y1 == null) {
                            s0Var.T0();
                            break;
                        }
                    } else {
                        o51Var.setLoading(true);
                        if (s0Var.a2 == null) {
                            TL_aicompose.createTone createtone = new TL_aicompose.createTone();
                            createtone.display_author = qh2Var.a.q;
                            createtone.emoji_id = s0Var.Y1.longValue();
                            createtone.title = iv3Var2.getText().toString();
                            createtone.prompt = iv3Var.getText().toString();
                            final byte b6 = 1;
                            ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(createtone, new hc((byte) 0), new lhc() { // from class: n0
                                @Override // lhc
                                public final void a(Object obj3, Object obj4) {
                                    byte b7 = b6;
                                    ysb ysbVar2 = ysbVar;
                                    s0 s0Var2 = s0Var;
                                    TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj3;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                                    switch (b7) {
                                        case 0:
                                            s0Var2.X1.setLoading(false);
                                            if (aiComposeTone == null) {
                                                if (tL_error != null) {
                                                    yo8.u(s0Var2.W1, ysbVar2, tL_error, false);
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
                                                        yo8.u(frameLayout, ysbVar2, tL_error, false);
                                                        break;
                                                    } else {
                                                        b1.m1(new p31(frameLayout, ysbVar2), s0Var2.a);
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
                            updatetone.display_author = qh2Var.a.q;
                            updatetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.a2);
                            updatetone.flags |= 2;
                            updatetone.emoji_id = s0Var.Y1.longValue();
                            updatetone.flags |= 4;
                            updatetone.title = iv3Var2.getText().toString();
                            updatetone.flags |= 8;
                            updatetone.prompt = iv3Var.getText().toString();
                            final byte b7 = 0;
                            ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(updatetone, new hc(b7), new lhc() { // from class: n0
                                @Override // lhc
                                public final void a(Object obj3, Object obj4) {
                                    byte b72 = b7;
                                    ysb ysbVar2 = ysbVar;
                                    s0 s0Var2 = s0Var;
                                    TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj3;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                                    switch (b72) {
                                        case 0:
                                            s0Var2.X1.setLoading(false);
                                            if (aiComposeTone == null) {
                                                if (tL_error != null) {
                                                    yo8.u(s0Var2.W1, ysbVar2, tL_error, false);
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
                                                        yo8.u(frameLayout, ysbVar2, tL_error, false);
                                                        break;
                                                    } else {
                                                        b1.m1(new p31(frameLayout, ysbVar2), s0Var2.a);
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
                ((shc) obj2).a((TL_aicompose.AiComposeTone) obj);
                break;
            case 3:
                p5 p5Var = (p5) obj2;
                long n = bh3.n(((TL_stars.TL_StarGiftAuctionAcquiredGift) obj).peer);
                p5Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null && !ogc.C(n)) {
                    Bundle bundle = new Bundle();
                    if (n > 0) {
                        bundle.putLong("user_id", n);
                        if (n == bgc.h(p5Var.a).e()) {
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
                r7 r7Var = (r7) obj2;
                q7 q7Var = (q7) obj;
                int indexOf = r7Var.h0.indexOf(q7Var.getFilter());
                if (r7Var.i0 == indexOf) {
                    if (q7Var.getFilter().h) {
                        if (!q7Var.a.f) {
                            q7Var.setSelectedForDelete(true);
                            break;
                        } else {
                            qj4 filter = q7Var.getFilter();
                            r7Var.J(filter);
                            n7 n7Var = r7Var.I;
                            if (n7Var != null) {
                                n7Var.j(filter);
                                r7Var.I.l(r7Var.e);
                                break;
                            }
                        }
                    }
                } else {
                    r7Var.i0 = indexOf;
                    r7Var.E();
                    break;
                }
                break;
            case 5:
                p7 p7Var = (p7) obj2;
                r7 r7Var2 = (r7) obj;
                if (r7Var2.y() && p7Var.f) {
                    if (!r7Var2.U) {
                        r7Var2.U = true;
                        r7Var2.r();
                    }
                }
                r6 r6Var = r7Var2.c;
                if (r6Var == null) {
                    m7 m7Var = r7Var2.Q;
                    if (m7Var != null) {
                        m7Var.m(((Integer) view.getTag()).intValue());
                        break;
                    }
                } else {
                    r6Var.o(((Integer) view.getTag()).intValue());
                    break;
                }
                break;
            case 6:
                eb ebVar = (eb) obj2;
                ebVar.b = true;
                ((dt) obj).run();
                ebVar.x.g3.O(true);
                break;
            case 7:
                ((bc) obj2).F0((Context) obj);
                break;
            case 8:
                hd hdVar = (hd) obj2;
                if (!((zc) obj).a) {
                    ed edVar = hdVar.n0;
                    if (edVar != null) {
                        edVar.r(hdVar, -1);
                    }
                    if (hdVar.k0) {
                        hdVar.dismiss();
                        break;
                    }
                }
                break;
            case 9:
                hd hdVar2 = (hd) obj2;
                if (!((zc) obj).a) {
                    ed edVar2 = hdVar2.p0;
                    if (edVar2 != null) {
                        edVar2.r(hdVar2, -2);
                    }
                    if (hdVar2.k0) {
                        hdVar2.cancel();
                        break;
                    }
                }
                break;
            case 10:
                hd hdVar3 = (hd) obj2;
                if (!((zc) obj).a) {
                    ed edVar3 = hdVar3.t0;
                    if (edVar3 != null) {
                        edVar3.r(hdVar3, -2);
                    }
                    if (hdVar3.k0) {
                        hdVar3.dismiss();
                        break;
                    }
                }
                break;
            case 11:
                hd hdVar4 = (hd) obj2;
                if (!((zc) obj).a) {
                    pn9 pn9Var = hdVar4.r0;
                    if (pn9Var != null) {
                        pn9Var.r(hdVar4, -2);
                    }
                    if (hdVar4.k0) {
                        hdVar4.cancel();
                        break;
                    }
                }
                break;
            case 12:
                ((yx0) ((red) obj2).a).w0.run();
                ((shc) obj).a(null);
                break;
            case 13:
                r7 r7Var3 = (r7) obj2;
                fj fjVar = (fj) obj;
                r7Var3.U(null, null);
                r7Var3.O(fjVar.d, false);
                r7Var3.setupPopupRadialSelectors(fjVar.f);
                r7Var3.I(fjVar.e);
                break;
            case 14:
                int intValue = ((Integer) view.getTag()).intValue();
                ((AlertDialog$Builder) obj2).a.M0.run();
                ((j83) obj).onClick(null, intValue);
                break;
            case 15:
                boolean[] zArr = (boolean[]) obj2;
                boolean z2 = !zArr[0];
                zArr[0] = z2;
                ((vh2) view).c(z2, true);
                ((kg) obj).run();
                break;
            case 16:
                ((boolean[]) obj2)[0] = true;
                ((lx0) obj).run();
                break;
            case 17:
                o oVar = (o) obj2;
                Activity activity = (Activity) obj;
                rw rwVar = oVar.L;
                if (!oVar.i0.B0) {
                    m mVar = oVar.v0[0];
                    if (!mVar.e()) {
                        if (rwVar == null) {
                            mVar.b.C0(0);
                            break;
                        } else {
                            qsa qsaVar = new qsa(activity);
                            qsaVar.a = 1;
                            qsaVar.s = -gl.M(32.0f);
                            mVar.d.v0(qsaVar);
                            break;
                        }
                    } else if (mVar.getWebView() != null && !oVar.i0.a0) {
                        if (oVar.j0 != null) {
                            yv0 webView = mVar.getWebView();
                            if (webView != null) {
                                str = webView.getTitle();
                                str2 = webView.getUrl();
                            } else {
                                str = null;
                                str2 = null;
                            }
                            String r = cw0.r(str2);
                            eb ebVar2 = oVar.j0;
                            Bitmap favicon = webView != null ? webView.getFavicon() : null;
                            if (TextUtils.isEmpty(str)) {
                                str = ve6.M0(2131742476, null);
                            }
                            String str4 = TextUtils.isEmpty(r) ? "about:blank" : r;
                            dt dtVar = new dt(oVar, r, b4);
                            et etVar = new et(oVar, mVar, activity, b4);
                            ts tsVar = new ts(oVar, b5);
                            ts tsVar2 = new ts(oVar, b3);
                            c0 c0Var = new c0(oVar, r, mVar, b2);
                            va vaVar = ebVar2.x;
                            ImageView imageView = ebVar2.f;
                            if (favicon == null) {
                                imageView.setImageResource(R.drawable.msg_language);
                                imageView.setColorFilter(new PorterDuffColorFilter(ebVar2.I, PorterDuff.Mode.SRC_IN));
                                r8 = 0;
                            } else {
                                imageView.setImageDrawable(new BitmapDrawable(ebVar2.getContext().getResources(), favicon));
                                r8 = 0;
                                imageView.setColorFilter((ColorFilter) null);
                            }
                            TextView textView = ebVar2.r;
                            textView.setText(zw3.m(str, textView.getPaint().getFontMetricsInt(), false, r8, 0));
                            try {
                                try {
                                    Uri parse = Uri.parse(str4);
                                    str4 = y01.x(parse, r8, r8, y01.a(parse.getHost()), r8);
                                } catch (Exception e) {
                                    ae4.g(e, false);
                                }
                                str3 = URLDecoder.decode(str4.replaceAll("\\+", "%2b"), "UTF-8");
                            } catch (Exception e2) {
                                ae4.g(e2, true);
                                str3 = str4;
                            }
                            TextView textView2 = ebVar2.s;
                            b4 = 0;
                            textView2.setText(zw3.m(str3, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            ebVar2.M = etVar;
                            ebVar2.N = tsVar;
                            ebVar2.O = tsVar2;
                            ebVar2.e.setOnClickListener(new t(ebVar2, dtVar, (byte) 6));
                            ebVar2.n.setOnClickListener(c0Var);
                            ebVar2.b = false;
                            ebVar2.setInput(null);
                            vaVar.g3.O(true);
                            vaVar.z0(0);
                        }
                        vt vtVar = oVar.i0;
                        y0 y0Var = new y0(mVar, activity, (byte) 2);
                        jt0 jt0Var = vtVar.c0;
                        jt0Var.setText("");
                        jt0Var.setSelection(b4, jt0Var.getText().length());
                        jt0Var.setScrollX(b4);
                        vtVar.w0 = y0Var;
                        vtVar.k(true);
                        break;
                    }
                }
                break;
            case 18:
                du duVar = (du) obj2;
                yl5 yl5Var = (yl5) obj;
                if (duVar.h == 0) {
                    duVar.a(1, true);
                    int i2 = ((o) yl5Var).Y;
                    TLRPC.Chat chat = yl5Var.n;
                    TLRPC.TL_channels_joinChannel tL_channels_joinChannel = new TLRPC.TL_channels_joinChannel();
                    tL_channels_joinChannel.channel = fg7.i1(chat);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(tL_channels_joinChannel, new f((Object) duVar, i2, (Object) tL_channels_joinChannel, (Object) chat, (byte) 2));
                    break;
                }
                break;
            case 19:
                s20 s20Var = (s20) obj2;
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
                if (currentTimeMillis - s20Var.F2 > 300) {
                    int i5 = fg7.f1().getInt("speedhint", 0) + 1;
                    if (i5 > 2) {
                        i5 = -10;
                    }
                    fg7.f1().edit().putInt("speedhint", i5).apply();
                    if (i5 >= 0 && s20Var.b != null) {
                        d20 d20Var = new d20(5, null, s20Var.getContext(), false);
                        s20Var.E2 = d20Var;
                        d20Var.setExtraTranslationY(gl.M(6.0f));
                        s20Var.E2.setText(ve6.M0(2131744918, null));
                        s20Var.t1.addView(s20Var.E2, uxe.d(-2, -2.0f, 48, 0.0f, 0.0f, 6.0f, 0.0f));
                        s20Var.E2.c(s20Var.K1);
                    }
                }
                s20Var.F2 = currentTimeMillis;
                break;
            case 20:
                ((ix5) obj).v();
                ((s20) obj2).E0(6);
                break;
            case 21:
                no6 no6Var = (no6) obj;
                s20 s20Var2 = (s20) ((j20) obj2).G;
                int i6 = s20Var2.a;
                LaunchActivity launchActivity = s20Var2.v2;
                ArrayList arrayList = (ArrayList) fg7.s1(i6).w.get(0);
                if ((arrayList != null ? arrayList.size() : 0) > 10 && !TextUtils.isEmpty(no6Var.getText().toString())) {
                    String charSequence = no6Var.getText().toString();
                    if (launchActivity.N().getLastFragment() instanceof yk3) {
                        yk3 yk3Var = (yk3) launchActivity.N().getLastFragment();
                        ArrayList arrayList2 = (ArrayList) yk3Var.getMessagesController().w.get(0);
                        int size = arrayList2 != null ? arrayList2.size() : 0;
                        if (!yk3Var.n2 && (size > 10 || yk3Var.L)) {
                            if (yk3Var.l2) {
                                yk3Var.Y.r.setText(charSequence);
                                yk3Var.Y.r.setSelection(charSequence.length());
                                fk3 fk3Var = yk3Var.D0;
                                if (fk3Var != null && (N = fk3Var.N(3)) >= 0 && yk3Var.D0.getTabsView().getCurrentTabId() != N) {
                                    yk3Var.D0.getTabsView().e(N, N);
                                }
                            } else {
                                yk3Var.y = 3;
                                yk3Var.Y.r.setText(charSequence);
                                yk3Var.Y.r.setSelection(charSequence.length());
                            }
                            s20Var2.dismiss();
                            break;
                        }
                    }
                    yk3 yk3Var2 = new yk3(null);
                    yk3Var2.p2 = charSequence;
                    yk3Var2.y = 3;
                    launchActivity.u0(yk3Var2, false, false);
                    s20Var2.dismiss();
                    break;
                }
                break;
            case 22:
                yb0 yb0Var = (yb0) obj2;
                ((boolean[]) obj)[0] = true;
                yb0Var.K.F1(yb0Var.Z);
                yb0Var.T.dismiss();
                break;
            case 23:
                nc0 nc0Var = (nc0) obj2;
                nc0Var.b(false);
                nc0Var.e.j((oc0) obj);
                break;
            case 24:
                ((mt0) obj2).q0((Context) obj, view);
                break;
            case 25:
                ix0 ix0Var = (ix0) obj2;
                wp0 wp0Var = (wp0) obj;
                if (wp0Var.c()) {
                    wp0Var.a();
                } else {
                    File file = wp0Var.d;
                    if (file != null && file.exists()) {
                        File file2 = wp0Var.d;
                        gl.t2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
                    }
                }
                ix5 ix5Var = ix0Var.P0;
                if (ix5Var != null) {
                    ix5Var.v();
                    ix0Var.P0 = null;
                    break;
                }
                break;
            case 26:
                gl.g(((TL_account.TL_businessChatLink) obj2).link);
                p31.b0((ov1) obj).k(false).j();
                break;
            case 27:
                ((l71) ((j71) obj2).f).v0((vh2) obj);
                break;
            case 28:
                t71 t71Var = (t71) obj2;
                b81 b81Var = (b81) obj;
                x71 x71Var = t71Var.f.G;
                if (x71Var != null) {
                    x71Var.m(b81Var.c, b81Var.d, true);
                }
                m8 m8Var = t71Var.a;
                if (m8Var != null) {
                    m8Var.d(true);
                    break;
                }
                break;
            default:
                w91 w91Var = (w91) obj2;
                t91 t91Var = (t91) obj;
                ArrayList arrayList3 = t91Var.b;
                if (arrayList3.size() != 1) {
                    boolean z3 = t91Var.e;
                    HashSet hashSet = new HashSet();
                    int size2 = arrayList3.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj3 = arrayList3.get(i7);
                        i7++;
                        hashSet.add(Long.valueOf(((TLRPC.User) obj3).id));
                    }
                    TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                    tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) t91Var.c.get(0)).id;
                    hd hdVar5 = new hd(3, null, w91Var.getParentActivity());
                    TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                    getgroupcall.call = tL_inputGroupCallInviteMessage;
                    getgroupcall.limit = w91Var.getMessagesController().l4.F3.f();
                    hdVar5.setOnCancelListener(new b91(w91Var, w91Var.getConnectionsManager().sendRequest(getgroupcall, new a91(w91Var, hdVar5, hashSet, tL_inputGroupCallInviteMessage, z3, (byte) 1)), b5));
                    hdVar5.q(600L);
                    break;
                } else {
                    TLRPC.User user = (TLRPC.User) arrayList3.get(0);
                    TLRPC.UserFull Y1 = w91Var.getMessagesController().Y1(user.id);
                    w91Var.L = user;
                    boolean z4 = t91Var.e;
                    dqc.m(user, z4, z4 || (Y1 != null && Y1.video_calls_available), w91Var.getParentActivity(), null, w91Var.getAccountInstance());
                    break;
                }
        }
    }
}
