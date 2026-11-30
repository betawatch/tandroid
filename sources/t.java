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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
        int O;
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
                new an8(42, (kqb) obj, ((b1) obj2).getContext()).show();
                break;
            case 1:
                final s0 s0Var = (s0) obj2;
                final kqb kqbVar = (kqb) obj;
                ju3 ju3Var = s0Var.W1;
                ju3 ju3Var2 = s0Var.V1;
                xg2 xg2Var = s0Var.Y1;
                d51 d51Var = s0Var.b2;
                if (!d51Var.R) {
                    if (!d51Var.e0) {
                        if (s0Var.c2 == null) {
                            s0Var.Z0();
                            break;
                        }
                    } else {
                        d51Var.setLoading(true);
                        if (s0Var.e2 == null) {
                            TL_aicompose.createTone createtone = new TL_aicompose.createTone();
                            createtone.display_author = xg2Var.a.q;
                            createtone.emoji_id = s0Var.c2.longValue();
                            createtone.title = ju3Var2.getText().toString();
                            createtone.prompt = ju3Var.getText().toString();
                            final byte b6 = 1;
                            ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(createtone, new hc((byte) 0), new zec() { // from class: n0
                                @Override // zec
                                public final void a(Object obj3, Object obj4) {
                                    byte b7 = b6;
                                    kqb kqbVar2 = kqbVar;
                                    s0 s0Var2 = s0Var;
                                    TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj3;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                                    switch (b7) {
                                        case 0:
                                            s0Var2.b2.setLoading(false);
                                            if (aiComposeTone == null) {
                                                if (tL_error != null) {
                                                    km8.u(s0Var2.a2, kqbVar2, tL_error, false);
                                                    break;
                                                }
                                            } else {
                                                h hVar = s0Var2.g2;
                                                if (hVar != null) {
                                                    hVar.a(aiComposeTone);
                                                }
                                                s0Var2.dismiss();
                                                break;
                                            }
                                            break;
                                        default:
                                            s0Var2.b2.setLoading(false);
                                            if (aiComposeTone == null) {
                                                if (tL_error != null) {
                                                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                                                    FrameLayout frameLayout = s0Var2.a2;
                                                    if (!equalsIgnoreCase) {
                                                        km8.u(frameLayout, kqbVar2, tL_error, false);
                                                        break;
                                                    } else {
                                                        b1.s1(new e31(frameLayout, kqbVar2), s0Var2.a);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                s0Var2.dismiss();
                                                h hVar2 = s0Var2.f2;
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
                            updatetone.display_author = xg2Var.a.q;
                            updatetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.e2);
                            updatetone.flags |= 2;
                            updatetone.emoji_id = s0Var.c2.longValue();
                            updatetone.flags |= 4;
                            updatetone.title = ju3Var2.getText().toString();
                            updatetone.flags |= 8;
                            updatetone.prompt = ju3Var.getText().toString();
                            final byte b7 = 0;
                            ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(updatetone, new hc(b7), new zec() { // from class: n0
                                @Override // zec
                                public final void a(Object obj3, Object obj4) {
                                    byte b72 = b7;
                                    kqb kqbVar2 = kqbVar;
                                    s0 s0Var2 = s0Var;
                                    TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj3;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                                    switch (b72) {
                                        case 0:
                                            s0Var2.b2.setLoading(false);
                                            if (aiComposeTone == null) {
                                                if (tL_error != null) {
                                                    km8.u(s0Var2.a2, kqbVar2, tL_error, false);
                                                    break;
                                                }
                                            } else {
                                                h hVar = s0Var2.g2;
                                                if (hVar != null) {
                                                    hVar.a(aiComposeTone);
                                                }
                                                s0Var2.dismiss();
                                                break;
                                            }
                                            break;
                                        default:
                                            s0Var2.b2.setLoading(false);
                                            if (aiComposeTone == null) {
                                                if (tL_error != null) {
                                                    boolean equalsIgnoreCase = "TONES_SAVED_TOO_MANY".equalsIgnoreCase(tL_error.text);
                                                    FrameLayout frameLayout = s0Var2.a2;
                                                    if (!equalsIgnoreCase) {
                                                        km8.u(frameLayout, kqbVar2, tL_error, false);
                                                        break;
                                                    } else {
                                                        b1.s1(new e31(frameLayout, kqbVar2), s0Var2.a);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                s0Var2.dismiss();
                                                h hVar2 = s0Var2.f2;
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
                ((gfc) obj2).a((TL_aicompose.AiComposeTone) obj);
                break;
            case 3:
                p5 p5Var = (p5) obj2;
                long n = fg3.n(((TL_stars.TL_StarGiftAuctionAcquiredGift) obj).peer);
                p5Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null && !cec.C(n)) {
                    Bundle bundle = new Bundle();
                    if (n > 0) {
                        bundle.putLong("user_id", n);
                        if (n == pdc.h(p5Var.a).e()) {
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
                            mi4 filter = q7Var.getFilter();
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
                        m7Var.g(((Integer) view.getTag()).intValue());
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
                ((et) obj).run();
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
                        edVar.w(hdVar, -1);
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
                        edVar2.w(hdVar2, -2);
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
                        edVar3.w(hdVar3, -2);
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
                    fl9 fl9Var = hdVar4.r0;
                    if (fl9Var != null) {
                        fl9Var.w(hdVar4, -2);
                    }
                    if (hdVar4.k0) {
                        hdVar4.cancel();
                        break;
                    }
                }
                break;
            case 12:
                ((nx0) ((wbd) obj2).b).y0.run();
                ((gfc) obj).a(null);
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
                ((m73) obj).onClick(null, intValue);
                break;
            case 15:
                boolean[] zArr = (boolean[]) obj2;
                boolean z2 = !zArr[0];
                zArr[0] = z2;
                ((bh2) view).c(z2, true);
                ((kg) obj).run();
                break;
            case 16:
                ((boolean[]) obj2)[0] = true;
                ((ax0) obj).run();
                break;
            case 17:
                o oVar = (o) obj2;
                Activity activity = (Activity) obj;
                sw swVar = oVar.L;
                if (!oVar.i0.B0) {
                    m mVar = oVar.v0[0];
                    if (!mVar.e()) {
                        if (swVar == null) {
                            mVar.b.B0(0);
                            break;
                        } else {
                            eqa eqaVar = new eqa(activity);
                            eqaVar.a = 1;
                            eqaVar.s = -gl.M(32.0f);
                            mVar.d.v0(eqaVar);
                            break;
                        }
                    } else if (mVar.getWebView() != null && !oVar.i0.a0) {
                        if (oVar.j0 != null) {
                            nv0 webView = mVar.getWebView();
                            if (webView != null) {
                                str = webView.getTitle();
                                str2 = webView.getUrl();
                            } else {
                                str = null;
                                str2 = null;
                            }
                            String r = rv0.r(str2);
                            eb ebVar2 = oVar.j0;
                            Bitmap favicon = webView != null ? webView.getFavicon() : null;
                            if (TextUtils.isEmpty(str)) {
                                str = sc6.M0(2131742549, null);
                            }
                            String str4 = TextUtils.isEmpty(r) ? "about:blank" : r;
                            et etVar = new et(oVar, r, b4);
                            ft ftVar = new ft(oVar, mVar, activity, b4);
                            us usVar = new us(oVar, b5);
                            us usVar2 = new us(oVar, b3);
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
                            textView.setText(yv3.m(str, textView.getPaint().getFontMetricsInt(), false, r8, 0));
                            try {
                                try {
                                    Uri parse = Uri.parse(str4);
                                    str4 = n01.x(parse, r8, r8, n01.a(parse.getHost()), r8);
                                } catch (Exception e) {
                                    yc4.g(e, false);
                                }
                                str3 = URLDecoder.decode(str4.replaceAll("\\+", "%2b"), "UTF-8");
                            } catch (Exception e2) {
                                yc4.g(e2, true);
                                str3 = str4;
                            }
                            TextView textView2 = ebVar2.s;
                            b4 = 0;
                            textView2.setText(yv3.m(str3, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            ebVar2.M = ftVar;
                            ebVar2.N = usVar;
                            ebVar2.O = usVar2;
                            ebVar2.e.setOnClickListener(new t(ebVar2, etVar, (byte) 6));
                            ebVar2.n.setOnClickListener(c0Var);
                            ebVar2.b = false;
                            ebVar2.setInput(null);
                            vaVar.g3.O(true);
                            vaVar.y0(0);
                        }
                        wt wtVar = oVar.i0;
                        y0 y0Var = new y0(mVar, activity, (byte) 2);
                        xs0 xs0Var = wtVar.c0;
                        xs0Var.setText("");
                        xs0Var.setSelection(b4, xs0Var.getText().length());
                        xs0Var.setScrollX(b4);
                        wtVar.w0 = y0Var;
                        wtVar.k(true);
                        break;
                    }
                }
                break;
            case 18:
                eu euVar = (eu) obj2;
                wj5 wj5Var = (wj5) obj;
                if (euVar.h == 0) {
                    euVar.a(1, true);
                    int i2 = ((o) wj5Var).Y;
                    TLRPC.Chat chat = wj5Var.n;
                    TLRPC.TL_channels_joinChannel tL_channels_joinChannel = new TLRPC.TL_channels_joinChannel();
                    tL_channels_joinChannel.channel = ce7.i1(chat);
                    ConnectionsManager.getInstance(i2).sendRequestTyped(tL_channels_joinChannel, new f((Object) euVar, i2, (Object) tL_channels_joinChannel, (Object) chat, (byte) 2));
                    break;
                }
                break;
            case 19:
                i20 i20Var = (i20) obj2;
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
                MediaController.z().p0(true, fArr[i4]);
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - i20Var.J2 > 300) {
                    int i5 = ce7.f1().getInt("speedhint", 0) + 1;
                    if (i5 > 2) {
                        i5 = -10;
                    }
                    ce7.f1().edit().putInt("speedhint", i5).apply();
                    if (i5 >= 0 && i20Var.b != null) {
                        t10 t10Var = new t10(5, null, i20Var.getContext(), false);
                        i20Var.I2 = t10Var;
                        t10Var.setExtraTranslationY(gl.M(6.0f));
                        i20Var.I2.setText(sc6.M0(2131744918, null));
                        i20Var.x1.addView(i20Var.I2, que.d(-2, -2.0f, 48, 0.0f, 0.0f, 6.0f, 0.0f));
                        i20Var.I2.c(i20Var.O1);
                    }
                }
                i20Var.J2 = currentTimeMillis;
                break;
            case 20:
                ((gv5) obj).v();
                ((i20) obj2).K0(6);
                break;
            case 21:
                mm6 mm6Var = (mm6) obj;
                i20 i20Var2 = (i20) ((z10) obj2).G;
                int i6 = i20Var2.a;
                LaunchActivity launchActivity = i20Var2.z2;
                ArrayList arrayList = (ArrayList) ce7.s1(i6).w.get(0);
                if ((arrayList != null ? arrayList.size() : 0) > 10 && !TextUtils.isEmpty(mm6Var.getText().toString())) {
                    String charSequence = mm6Var.getText().toString();
                    if (launchActivity.N().getLastFragment() instanceof dk3) {
                        dk3 dk3Var = (dk3) launchActivity.N().getLastFragment();
                        ArrayList arrayList2 = (ArrayList) dk3Var.getMessagesController().w.get(0);
                        int size = arrayList2 != null ? arrayList2.size() : 0;
                        if (!dk3Var.n2 && (size > 10 || dk3Var.L)) {
                            if (dk3Var.l2) {
                                dk3Var.Y.r.setText(charSequence);
                                dk3Var.Y.r.setSelection(charSequence.length());
                                kj3 kj3Var = dk3Var.D0;
                                if (kj3Var != null && (O = kj3Var.O(3)) >= 0 && dk3Var.D0.getTabsView().getCurrentTabId() != O) {
                                    dk3Var.D0.getTabsView().e(O, O);
                                }
                            } else {
                                dk3Var.y = 3;
                                dk3Var.Y.r.setText(charSequence);
                                dk3Var.Y.r.setSelection(charSequence.length());
                            }
                            i20Var2.dismiss();
                            break;
                        }
                    }
                    dk3 dk3Var2 = new dk3(null);
                    dk3Var2.p2 = charSequence;
                    dk3Var2.y = 3;
                    launchActivity.u0(dk3Var2, false, false);
                    i20Var2.dismiss();
                    break;
                }
                break;
            case 22:
                ob0 ob0Var = (ob0) obj2;
                ((boolean[]) obj)[0] = true;
                ob0Var.K.C1(ob0Var.Z);
                ob0Var.T.dismiss();
                break;
            case 23:
                dc0 dc0Var = (dc0) obj2;
                dc0Var.b(false);
                dc0Var.e.j((ec0) obj);
                break;
            case 24:
                ((at0) obj2).p0((Context) obj, view);
                break;
            case 25:
                xw0 xw0Var = (xw0) obj2;
                lp0 lp0Var = (lp0) obj;
                if (lp0Var.c()) {
                    lp0Var.a();
                } else {
                    File file = lp0Var.d;
                    if (file != null && file.exists()) {
                        File file2 = lp0Var.d;
                        gl.t2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
                    }
                }
                gv5 gv5Var = xw0Var.P0;
                if (gv5Var != null) {
                    gv5Var.v();
                    xw0Var.P0 = null;
                    break;
                }
                break;
            case 26:
                gl.g(((TL_account.TL_businessChatLink) obj2).link);
                e31.b0((cv1) obj).k(false).j();
                break;
            case 27:
                ((a71) ((y61) obj2).f).u0((bh2) obj);
                break;
            case 28:
                i71 i71Var = (i71) obj2;
                q71 q71Var = (q71) obj;
                m71 m71Var = i71Var.f.G;
                if (m71Var != null) {
                    m71Var.g(q71Var.c, q71Var.d, true);
                }
                m8 m8Var = i71Var.a;
                if (m8Var != null) {
                    m8Var.d(true);
                    break;
                }
                break;
            default:
                k91 k91Var = (k91) obj2;
                h91 h91Var = (h91) obj;
                ArrayList arrayList3 = h91Var.b;
                if (arrayList3.size() != 1) {
                    boolean z3 = h91Var.e;
                    HashSet hashSet = new HashSet();
                    int size2 = arrayList3.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj3 = arrayList3.get(i7);
                        i7++;
                        hashSet.add(Long.valueOf(((TLRPC.User) obj3).id));
                    }
                    TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
                    tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) h91Var.c.get(0)).id;
                    hd hdVar5 = new hd(3, null, k91Var.getParentActivity());
                    TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                    getgroupcall.call = tL_inputGroupCallInviteMessage;
                    getgroupcall.limit = k91Var.getMessagesController().l4.E3.f();
                    hdVar5.setOnCancelListener(new p81(k91Var, k91Var.getConnectionsManager().sendRequest(getgroupcall, new o81(k91Var, hdVar5, hashSet, tL_inputGroupCallInviteMessage, z3, (byte) 1)), b5));
                    hdVar5.q(600L);
                    break;
                } else {
                    TLRPC.User user = (TLRPC.User) arrayList3.get(0);
                    TLRPC.UserFull Y1 = k91Var.getMessagesController().Y1(user.id);
                    k91Var.L = user;
                    boolean z4 = h91Var.e;
                    pnc.m(user, z4, z4 || (Y1 != null && Y1.video_calls_available), k91Var.getParentActivity(), null, k91Var.getAccountInstance());
                    break;
                }
        }
    }
}
