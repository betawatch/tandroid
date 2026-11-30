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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                new io8(42, (trb) obj, ((b1) obj2).getContext()).show();
                break;
            case 1:
                final s0 s0Var = (s0) obj2;
                final trb trbVar = (trb) obj;
                nu3 nu3Var = s0Var.W1;
                nu3 nu3Var2 = s0Var.V1;
                yg2 yg2Var = s0Var.Y1;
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
                            createtone.display_author = yg2Var.a.q;
                            createtone.emoji_id = s0Var.c2.longValue();
                            createtone.title = nu3Var2.getText().toString();
                            createtone.prompt = nu3Var.getText().toString();
                            final byte b6 = 1;
                            ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(createtone, new ic((byte) 0), new ggc() { // from class: n0
                                @Override // ggc
                                public final void a(Object obj3, Object obj4) {
                                    byte b7 = b6;
                                    trb trbVar2 = trbVar;
                                    s0 s0Var2 = s0Var;
                                    TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj3;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                                    switch (b7) {
                                        case 0:
                                            s0Var2.b2.setLoading(false);
                                            if (aiComposeTone == null) {
                                                if (tL_error != null) {
                                                    tn8.u(s0Var2.a2, trbVar2, tL_error, false);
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
                                                        tn8.u(frameLayout, trbVar2, tL_error, false);
                                                        break;
                                                    } else {
                                                        b1.s1(new e31(frameLayout, trbVar2), s0Var2.a);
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
                            updatetone.display_author = yg2Var.a.q;
                            updatetone.tone = TL_aicompose.InputAiComposeTone.from(s0Var.e2);
                            updatetone.flags |= 2;
                            updatetone.emoji_id = s0Var.c2.longValue();
                            updatetone.flags |= 4;
                            updatetone.title = nu3Var2.getText().toString();
                            updatetone.flags |= 8;
                            updatetone.prompt = nu3Var.getText().toString();
                            final byte b7 = 0;
                            ConnectionsManager.getInstance(s0Var.a).sendRequestTyped(updatetone, new ic(b7), new ggc() { // from class: n0
                                @Override // ggc
                                public final void a(Object obj3, Object obj4) {
                                    byte b72 = b7;
                                    trb trbVar2 = trbVar;
                                    s0 s0Var2 = s0Var;
                                    TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj3;
                                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                                    switch (b72) {
                                        case 0:
                                            s0Var2.b2.setLoading(false);
                                            if (aiComposeTone == null) {
                                                if (tL_error != null) {
                                                    tn8.u(s0Var2.a2, trbVar2, tL_error, false);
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
                                                        tn8.u(frameLayout, trbVar2, tL_error, false);
                                                        break;
                                                    } else {
                                                        b1.s1(new e31(frameLayout, trbVar2), s0Var2.a);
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
                ((ngc) obj2).a((TL_aicompose.AiComposeTone) obj);
                break;
            case 3:
                p5 p5Var = (p5) obj2;
                long n = ig3.n(((TL_stars.TL_StarGiftAuctionAcquiredGift) obj).peer);
                p5Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null && !jfc.C(n)) {
                    Bundle bundle = new Bundle();
                    if (n > 0) {
                        bundle.putLong("user_id", n);
                        if (n == wec.h(p5Var.a).e()) {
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
                            ti4 filter = q7Var.getFilter();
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
                fb fbVar = (fb) obj2;
                fbVar.b = true;
                ((et) obj).run();
                fbVar.x.g3.O(true);
                break;
            case 7:
                ((cc) obj2).F0((Context) obj);
                break;
            case 8:
                id idVar = (id) obj2;
                if (!((ad) obj).a) {
                    fd fdVar = idVar.n0;
                    if (fdVar != null) {
                        fdVar.u(idVar, -1);
                    }
                    if (idVar.k0) {
                        idVar.dismiss();
                        break;
                    }
                }
                break;
            case 9:
                id idVar2 = (id) obj2;
                if (!((ad) obj).a) {
                    fd fdVar2 = idVar2.p0;
                    if (fdVar2 != null) {
                        fdVar2.u(idVar2, -2);
                    }
                    if (idVar2.k0) {
                        idVar2.cancel();
                        break;
                    }
                }
                break;
            case 10:
                id idVar3 = (id) obj2;
                if (!((ad) obj).a) {
                    fd fdVar3 = idVar3.t0;
                    if (fdVar3 != null) {
                        fdVar3.u(idVar3, -2);
                    }
                    if (idVar3.k0) {
                        idVar3.dismiss();
                        break;
                    }
                }
                break;
            case 11:
                id idVar4 = (id) obj2;
                if (!((ad) obj).a) {
                    mm9 mm9Var = idVar4.r0;
                    if (mm9Var != null) {
                        mm9Var.u(idVar4, -2);
                    }
                    if (idVar4.k0) {
                        idVar4.cancel();
                        break;
                    }
                }
                break;
            case 12:
                ((nx0) ((pdd) obj2).b).y0.run();
                ((ngc) obj).a(null);
                break;
            case 13:
                r7 r7Var3 = (r7) obj2;
                gj gjVar = (gj) obj;
                r7Var3.U(null, null);
                r7Var3.O(gjVar.d, false);
                r7Var3.setupPopupRadialSelectors(gjVar.f);
                r7Var3.I(gjVar.e);
                break;
            case 14:
                int intValue = ((Integer) view.getTag()).intValue();
                ((AlertDialog$Builder) obj2).a.M0.run();
                ((p73) obj).onClick(null, intValue);
                break;
            case 15:
                boolean[] zArr = (boolean[]) obj2;
                boolean z2 = !zArr[0];
                zArr[0] = z2;
                ((ch2) view).c(z2, true);
                ((lg) obj).run();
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
                            mra mraVar = new mra(activity);
                            mraVar.a = 1;
                            mraVar.s = -hl.M(32.0f);
                            mVar.d.v0(mraVar);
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
                            fb fbVar2 = oVar.j0;
                            Bitmap favicon = webView != null ? webView.getFavicon() : null;
                            if (TextUtils.isEmpty(str)) {
                                str = xd6.M0(2131742476, null);
                            }
                            String str4 = TextUtils.isEmpty(r) ? "about:blank" : r;
                            et etVar = new et(oVar, r, b4);
                            ft ftVar = new ft(oVar, mVar, activity, b4);
                            us usVar = new us(oVar, b5);
                            us usVar2 = new us(oVar, b3);
                            c0 c0Var = new c0(oVar, r, mVar, b2);
                            wa waVar = fbVar2.x;
                            ImageView imageView = fbVar2.f;
                            if (favicon == null) {
                                imageView.setImageResource(R.drawable.msg_language);
                                imageView.setColorFilter(new PorterDuffColorFilter(fbVar2.I, PorterDuff.Mode.SRC_IN));
                                r8 = 0;
                            } else {
                                imageView.setImageDrawable(new BitmapDrawable(fbVar2.getContext().getResources(), favicon));
                                r8 = 0;
                                imageView.setColorFilter((ColorFilter) null);
                            }
                            TextView textView = fbVar2.r;
                            textView.setText(bw3.m(str, textView.getPaint().getFontMetricsInt(), false, r8, 0));
                            try {
                                try {
                                    Uri parse = Uri.parse(str4);
                                    str4 = n01.x(parse, r8, r8, n01.a(parse.getHost()), r8);
                                } catch (Exception e) {
                                    ed4.g(e, false);
                                }
                                str3 = URLDecoder.decode(str4.replaceAll("\\+", "%2b"), "UTF-8");
                            } catch (Exception e2) {
                                ed4.g(e2, true);
                                str3 = str4;
                            }
                            TextView textView2 = fbVar2.s;
                            b4 = 0;
                            textView2.setText(bw3.m(str3, textView2.getPaint().getFontMetricsInt(), false, null, 0));
                            fbVar2.M = ftVar;
                            fbVar2.N = usVar;
                            fbVar2.O = usVar2;
                            fbVar2.e.setOnClickListener(new t(fbVar2, etVar, (byte) 6));
                            fbVar2.n.setOnClickListener(c0Var);
                            fbVar2.b = false;
                            fbVar2.setInput(null);
                            waVar.g3.O(true);
                            waVar.y0(0);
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
                al5 al5Var = (al5) obj;
                if (euVar.h == 0) {
                    euVar.a(1, true);
                    int i2 = ((o) al5Var).Y;
                    TLRPC.Chat chat = al5Var.n;
                    TLRPC.TL_channels_joinChannel tL_channels_joinChannel = new TLRPC.TL_channels_joinChannel();
                    tL_channels_joinChannel.channel = ef7.i1(chat);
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
                MediaController.z().o0(true, fArr[i4]);
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - i20Var.J2 > 300) {
                    int i5 = ef7.f1().getInt("speedhint", 0) + 1;
                    if (i5 > 2) {
                        i5 = -10;
                    }
                    ef7.f1().edit().putInt("speedhint", i5).apply();
                    if (i5 >= 0 && i20Var.b != null) {
                        t10 t10Var = new t10(5, null, i20Var.getContext(), false);
                        i20Var.I2 = t10Var;
                        t10Var.setExtraTranslationY(hl.M(6.0f));
                        i20Var.I2.setText(xd6.M0(2131744918, null));
                        i20Var.x1.addView(i20Var.I2, rwe.d(-2, -2.0f, 48, 0.0f, 0.0f, 6.0f, 0.0f));
                        i20Var.I2.c(i20Var.O1);
                    }
                }
                i20Var.J2 = currentTimeMillis;
                break;
            case 20:
                ((jw5) obj).v();
                ((i20) obj2).K0(6);
                break;
            case 21:
                pn6 pn6Var = (pn6) obj;
                i20 i20Var2 = (i20) ((z10) obj2).G;
                int i6 = i20Var2.a;
                LaunchActivity launchActivity = i20Var2.z2;
                ArrayList arrayList = (ArrayList) ef7.s1(i6).w.get(0);
                if ((arrayList != null ? arrayList.size() : 0) > 10 && !TextUtils.isEmpty(pn6Var.getText().toString())) {
                    String charSequence = pn6Var.getText().toString();
                    if (launchActivity.N().getLastFragment() instanceof gk3) {
                        gk3 gk3Var = (gk3) launchActivity.N().getLastFragment();
                        ArrayList arrayList2 = (ArrayList) gk3Var.getMessagesController().w.get(0);
                        int size = arrayList2 != null ? arrayList2.size() : 0;
                        if (!gk3Var.n2 && (size > 10 || gk3Var.L)) {
                            if (gk3Var.l2) {
                                gk3Var.Y.r.setText(charSequence);
                                gk3Var.Y.r.setSelection(charSequence.length());
                                mj3 mj3Var = gk3Var.D0;
                                if (mj3Var != null && (O = mj3Var.O(3)) >= 0 && gk3Var.D0.getTabsView().getCurrentTabId() != O) {
                                    gk3Var.D0.getTabsView().e(O, O);
                                }
                            } else {
                                gk3Var.y = 3;
                                gk3Var.Y.r.setText(charSequence);
                                gk3Var.Y.r.setSelection(charSequence.length());
                            }
                            i20Var2.dismiss();
                            break;
                        }
                    }
                    gk3 gk3Var2 = new gk3(null);
                    gk3Var2.p2 = charSequence;
                    gk3Var2.y = 3;
                    launchActivity.u0(gk3Var2, false, false);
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
                ((at0) obj2).q0((Context) obj, view);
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
                        hl.t2(file2, file2.getName(), null, LaunchActivity.H1, null, true);
                    }
                }
                jw5 jw5Var = xw0Var.P0;
                if (jw5Var != null) {
                    jw5Var.v();
                    xw0Var.P0 = null;
                    break;
                }
                break;
            case 26:
                hl.g(((TL_account.TL_businessChatLink) obj2).link);
                e31.b0((cv1) obj).k(false).j();
                break;
            case 27:
                ((a71) ((y61) obj2).f).v0((ch2) obj);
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
                    id idVar5 = new id(3, null, k91Var.getParentActivity());
                    TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
                    getgroupcall.call = tL_inputGroupCallInviteMessage;
                    getgroupcall.limit = k91Var.getMessagesController().l4.F3.f();
                    idVar5.setOnCancelListener(new p81(k91Var, k91Var.getConnectionsManager().sendRequest(getgroupcall, new o81(k91Var, idVar5, hashSet, tL_inputGroupCallInviteMessage, z3, (byte) 1)), b5));
                    idVar5.q(600L);
                    break;
                } else {
                    TLRPC.User user = (TLRPC.User) arrayList3.get(0);
                    TLRPC.UserFull Y1 = k91Var.getMessagesController().Y1(user.id);
                    k91Var.L = user;
                    boolean z4 = h91Var.e;
                    yoc.m(user, z4, z4 || (Y1 != null && Y1.video_calls_available), k91Var.getParentActivity(), null, k91Var.getAccountInstance());
                    break;
                }
        }
    }
}
