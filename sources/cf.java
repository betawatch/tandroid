// default package

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.JsPromptResult;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.android.billingclient.api.Purchase;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tlgen.TLMethod_channels_toggleUsername;
import org.telegram.tlgen.TLMethod_messages_toggleBotInAttachMenu;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf implements o7, sz7, mh9, bw2, vd, id8, sh9, g66, bk, ne9, fd0, im3, a62, ym7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cf(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // bk
    public final void F(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                ((zv1) obj3).w9((ac7) obj2, (fc7) obj, i, i2);
                break;
            case 12:
                zv1 zv1Var = (zv1) obj3;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                fc7 fc7Var = (fc7) obj;
                if (z) {
                    ik m = ik.m(suggestedPost != null ? suggestedPost.price : null);
                    long j = i;
                    TLRPC.SuggestedPost suggestedPost2 = new TLRPC.SuggestedPost();
                    if (m != null && !m.l()) {
                        suggestedPost2.price = m.q();
                    }
                    if (j > 0) {
                        suggestedPost2.schedule_date = (int) j;
                        suggestedPost2.flags |= 1;
                    }
                    if (fc7Var != null && fc7Var.k != null) {
                        zv1Var.getMessagesController().e(fc7Var, suggestedPost2);
                        break;
                    }
                }
                break;
            case 13:
                zv1 zv1Var2 = (zv1) obj3;
                zv1Var2.getClass();
                zv1Var2.yb((TLRPC.BotInlineResult) obj2, z, i, ((Long) obj).longValue());
                break;
            case 23:
                c62 c62Var = (c62) obj3;
                c62Var.F0.b((TLRPC.TL_messageMediaGeo) obj2, c62Var.G0, z, i, ((Long) obj).longValue());
                c62Var.d.V(true);
                break;
            default:
                q82 q82Var = (q82) obj3;
                q82Var.v0.c((TLRPC.TL_messageMediaToDo) obj2, null, null, null, z, i, ((Long) obj).longValue());
                q82Var.d.V(true);
                break;
        }
    }

    @Override // im3
    public final boolean H() {
        return false;
    }

    @Override // g66
    public final void a(String str) {
        zv1 zv1Var = (zv1) this.b;
        lr0 lr0Var = (lr0) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        String language = wi6.D0().y.getLanguage();
        if (str == null || ((str.equals(language) && !str.equals("und")) || yo9.c0().contains(str))) {
            lr0Var.setClickable(false);
        } else {
            lr0Var.setOnClickListener(new hi(zv1Var, str, language, charSequence, lr0Var, (byte) 4));
        }
    }

    @Override // a62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        l92 l92Var = (l92) this.b;
        vl0 vl0Var = (vl0) this.c;
        u22 u22Var = (u22) this.d;
        ht9 ht9Var = l92Var.K;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        wr9 wr9Var = ht9Var.R3;
        if (wr9Var != null) {
            wr9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) vl0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        wr9 wr9Var2 = ht9Var.R3;
        if (wr9Var2 != null) {
            wr9Var2.h();
        }
        l92Var.s0(true);
        u22Var.V(true);
        ht9Var.post(new w82(l92Var, vl0Var, (byte) 0));
    }

    @Override // id8
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                wx0 wx0Var = (wx0) obj3;
                o48 o48Var = (o48) obj2;
                String str = (String) obj;
                if (i != 3) {
                    o48Var.dismiss();
                }
                wx0Var.d.E.D(str, j47.C(i).toLowerCase(Locale.ROOT), false);
                break;
            default:
                o48 o48Var2 = (o48) obj3;
                p32 p32Var = (p32) obj2;
                String str2 = (String) obj;
                if (i != 3) {
                    o48Var2.dismiss();
                }
                p32Var.getWebViewContainer().D(str2, j47.C(i).toLowerCase(Locale.ROOT), false);
                break;
        }
    }

    @Override // bw2
    public final void d(pj0 pj0Var) {
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose = (TLRPC.InputStorePaymentPurpose) this.b;
        Purchase purchase = (Purchase) this.c;
        Runnable runnable = (Runnable) this.d;
        StringBuilder sb = new StringBuilder("BillingController consumeGiftPurchase ");
        sb.append(inputStorePaymentPurpose);
        sb.append(" ");
        sb.append(purchase.a());
        sb.append(" ");
        sb.append(purchase.b());
        sb.append(" done: ");
        int i = pj0Var.a;
        sb.append(i == 0 ? "OK" : Integer.valueOf(i));
        sb.append(" ");
        nu9.s(pj0Var.c, sb);
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // sz7
    public final void e(uz7 uz7Var, int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                dk.g(null, null, 0L, 0L, 0, (uz7) obj3, (zi) obj2, (bj) obj);
                break;
            default:
                dk.g(null, null, 0L, 0L, 0, (uz7) obj3, (ij) obj2, (jj) obj);
                break;
        }
    }

    @Override // sh9
    public final boolean f(float f, float f2, int i, final View view) {
        String str;
        final q81 q81Var = (q81) this.b;
        bi9 bi9Var = (bi9) this.c;
        e eVar = (e) this.d;
        g91 g91Var = q81Var.f;
        r81 r81Var = (r81) bi9Var.getAdapter();
        final z81 z81Var = (z81) r81Var.e.get(i);
        final byte b = 1;
        if (!(view instanceof x81) && !(view instanceof nua)) {
            v81 v81Var = g91Var.G;
            if (v81Var != null) {
                v81Var.d(z81Var.c, z81Var.d, true);
            }
            return true;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(g91Var.getContext(), null);
        if (view instanceof nua) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_view_file, wi6.M0(2131752623, null), false, null).setOnClickListener(new hi(q81Var, z81Var, r81Var, bi9Var, view, (byte) 2));
            str = null;
        } else {
            final byte b2 = 0;
            if (((x81) view).b.getChildAt(0) instanceof fqa) {
                str = null;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_played, wi6.M0(2131746812, null), false, null).setOnClickListener(new View.OnClickListener() { // from class: o81
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b2;
                        View view3 = view;
                        z81 z81Var2 = z81Var;
                        q81 q81Var2 = q81Var;
                        switch (b3) {
                            case 0:
                                q81Var2.f.b(z81Var2.d, (x81) view3);
                                o8 o8Var = q81Var2.a;
                                if (o8Var != null) {
                                    o8Var.d(true);
                                    break;
                                }
                                break;
                            default:
                                q81Var2.f.b(z81Var2.d, (x81) view3);
                                o8 o8Var2 = q81Var2.a;
                                if (o8Var2 != null) {
                                    o8Var2.d(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
            } else {
                str = null;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_view_file, wi6.M0(2131752623, null), false, null).setOnClickListener(new View.OnClickListener() { // from class: o81
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b;
                        View view3 = view;
                        z81 z81Var2 = z81Var;
                        q81 q81Var2 = q81Var;
                        switch (b3) {
                            case 0:
                                q81Var2.f.b(z81Var2.d, (x81) view3);
                                o8 o8Var = q81Var2.a;
                                if (o8Var != null) {
                                    o8Var.d(true);
                                    break;
                                }
                                break;
                            default:
                                q81Var2.f.b(z81Var2.d, (x81) view3);
                                o8 o8Var2 = q81Var2.a;
                                if (o8Var2 != null) {
                                    o8Var2.d(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
        }
        l81 l81Var = z81Var.d;
        if (l81Var.b != 0 && l81Var.g != 0) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_viewintopic, wi6.M0(2131743026, str), false, null).setOnClickListener(new c0(q81Var, z81Var, eVar, (byte) 12));
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_select, wi6.M0(!g91Var.h.j.contains(z81Var.d) ? 2131745256 : 2131751414, str), false, null).setOnClickListener(new t(q81Var, z81Var, (byte) 28));
        q81Var.a = dk.N(eVar, actionBarPopupWindow$ActionBarPopupWindowLayout, view, (int) f, (int) f2);
        g91Var.getRootView().dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        return true;
    }

    @Override // fd0
    public final void h(nd0 nd0Var) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        jv1 jv1Var = (jv1) this.b;
        switch (b) {
            case 15:
                yd2 yd2Var = (yd2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                int ordinal = nd0Var.ordinal();
                if (ordinal == 0) {
                    jv1Var.l(user, false);
                    break;
                } else if (ordinal == 3) {
                    jv1Var.h(yd2Var, user);
                    break;
                } else if (ordinal == 4) {
                    jv1Var.c(user);
                    break;
                } else if (ordinal == 5) {
                    jv1Var.a.Ba(user);
                    break;
                }
                break;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                yd2 yd2Var2 = (yd2) obj;
                int ordinal2 = nd0Var.ordinal();
                if (ordinal2 == 0) {
                    jv1Var.j(chat);
                    break;
                } else if (ordinal2 != 1 && ordinal2 != 2) {
                    if (ordinal2 == 4) {
                        jv1Var.a(chat);
                        break;
                    } else if (ordinal2 == 5) {
                        jv1Var.a.za(chat);
                        break;
                    }
                } else {
                    jv1Var.g(yd2Var2, chat, 0, false);
                    break;
                }
                break;
        }
    }

    @Override // ne9
    public final void i(pe9 pe9Var, int i) {
        int i2;
        FrameLayout frameLayout = (FrameLayout) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        int[] iArr = (int[]) this.d;
        if (frameLayout != null) {
            int measuredWidth = frameLayout.getMeasuredWidth();
            int measuredHeight = frameLayout.getMeasuredHeight();
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(pe9Var.getMeasuredWidth(), TLObject.FLAG_30), 0);
            i2 = frameLayout.getMeasuredHeight() + bm.M(8.0f);
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_30));
        } else {
            i2 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], nu9.w(52.0f, i2, i), true);
    }

    @Override // o7
    public final void k(int i) {
        bk bkVar = (bk) this.b;
        boolean[] zArr = (boolean[]) this.c;
        mnd mndVar = (mnd) this.d;
        if (i == 1) {
            bkVar.F(2147483646, 0, zArr[0]);
            ((ry0) mndVar.b).w0.run();
        }
    }

    @Override // im3
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, scc sccVar) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
        fc7 fc7Var = (fc7) this.c;
        TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) this.d;
        int i3 = ChatActivityEnterView.V7;
        zv1 zv1Var = chatActivityEnterView.E3;
        TLRPC.Message message = fc7Var.k;
        long j = message.from_id.user_id;
        long j2 = message.via_bot_id;
        if (j2 != 0) {
            j = j2;
        }
        TLRPC.User Z1 = pk7.u1(chatActivityEnterView.S.a).Z1(Long.valueOf(j));
        if (Z1 == null) {
            om3Var.finishFragment();
            return true;
        }
        long j3 = ((dn7) arrayList.get(0)).a;
        uz6.e0(chatActivityEnterView.R).V1(j3, 0L, "@" + moc.p(Z1) + " " + tL_inlineButtonTypeSwitchInline.query, null, null, null, null, 0L, true, false, null);
        if (j3 == chatActivityEnterView.F3) {
            om3Var.finishFragment();
            return true;
        }
        if (qi3.B(j3)) {
            om3Var.finishFragment();
            return true;
        }
        Bundle bundle = new Bundle();
        if (qi3.D(j3)) {
            bundle.putLong("user_id", j3);
        } else {
            bundle.putLong("chat_id", -j3);
        }
        if (pk7.u1(chatActivityEnterView.S.a).C(bundle, om3Var, null, null)) {
            if (!zv1Var.presentFragment(new zv1(bundle), true)) {
                om3Var.finishFragment();
                return true;
            }
            if (!bm.S1()) {
                zv1Var.removeSelfFromStack();
            }
        }
        return true;
    }

    @Override // mh9
    public final int run() {
        e eVar = (e) this.b;
        String str = (String) this.c;
        bi9 bi9Var = (bi9) this.d;
        int i = -1;
        try {
            Field declaredField = eVar.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            cc6 cc6Var = (cc6) bi9Var.getLayoutManager();
            i = declaredField.getInt(eVar);
            cc6Var.g1(i, bm.M(60.0f));
            declaredField.setAccessible(false);
            return i;
        } catch (Throwable unused) {
            return i;
        }
    }

    @Override // im3
    public final boolean t(om3 om3Var) {
        return false;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        switch (this.a) {
            case 5:
                Activity activity = (Activity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                dv0 dv0Var = (dv0) this.d;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    activity.startActivity(intent);
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                zArr[0] = true;
                Boolean bool = Boolean.FALSE;
                dv0Var.a(bool, bool);
                break;
            case 6:
                boolean[] zArr2 = (boolean[]) this.c;
                JsPromptResult jsPromptResult = (JsPromptResult) this.b;
                zw3 zw3Var = (zw3) this.d;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    jsPromptResult.confirm(zw3Var.getText().toString());
                    break;
                }
                break;
            case 8:
                boolean[] zArr3 = (boolean[]) this.c;
                cqc cqcVar = (cqc) this.b;
                de[] deVarArr = (de[]) this.d;
                zArr3[0] = true;
                cqcVar.a(Boolean.FALSE);
                deVarArr[0].dismiss();
                break;
            case 17:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                fc7 fc7Var = (fc7) this.c;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.d;
                int i2 = ChatActivityEnterView.V7;
                Activity activity2 = chatActivityEnterView.D3;
                if (activity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) {
                    pia.B(chatActivityEnterView.R).n0(fc7Var, keyboardButtonProto);
                    break;
                } else {
                    activity2.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                    chatActivityEnterView.X3 = fc7Var;
                    chatActivityEnterView.Y3 = keyboardButtonProto;
                    break;
                }
            case 20:
                u22 u22Var = (u22) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                int i3 = u22Var.N2;
                if (tL_attachMenuBot == null) {
                    uz6.e0(i3).Q1(user.id);
                    break;
                } else {
                    TLMethod_messages_toggleBotInAttachMenu tLMethod_messages_toggleBotInAttachMenu = new TLMethod_messages_toggleBotInAttachMenu();
                    tLMethod_messages_toggleBotInAttachMenu.bot = pk7.u1(i3).s1(user);
                    tLMethod_messages_toggleBotInAttachMenu.enabled = false;
                    ConnectionsManager.getInstance(i3).sendRequest(tLMethod_messages_toggleBotInAttachMenu, new km(u22Var, tL_attachMenuBot, (byte) 19), 66);
                    break;
                }
            case 22:
                o52 o52Var = (o52) this.b;
                m52 m52Var = (m52) this.c;
                dj2 dj2Var = (dj2) this.d;
                TextView textView = o52Var.j0;
                if (m52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim = m52Var.getText().toString().trim();
                    o52Var.E0 = TextUtils.isEmpty(trim) ? null : trim;
                    o52Var.F0 = !dj2Var.b();
                    if (TextUtils.isEmpty(o52Var.E0)) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(o52Var.E0);
                        textView.setVisibility(0);
                    }
                    o52Var.z0();
                    deVar.dismiss();
                    o52Var.m0();
                    break;
                } else {
                    int i4 = -o52Var.H0;
                    o52Var.H0 = i4;
                    bm.E3(i4, m52Var, null);
                    break;
                }
            case 25:
                q82 q82Var = (q82) this.b;
                View view = (View) this.c;
                ms8 ms8Var = (ms8) this.d;
                view.setTag(null);
                q82Var.l0(view, ms8Var, false);
                break;
            case 27:
                qb2 qb2Var = (qb2) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                View view2 = (View) this.d;
                tb2 tb2Var = qb2Var.a.i3;
                if (tL_username.editable) {
                    if (tb2Var.t0 == null) {
                        tb2Var.t0 = Boolean.valueOf(tL_username.active);
                    }
                    tL_username.active = !tL_username.active;
                } else {
                    TLMethod_channels_toggleUsername tLMethod_channels_toggleUsername = new TLMethod_channels_toggleUsername();
                    TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                    TLRPC.Chat chat = tb2Var.Y;
                    tL_inputChannel.channel_id = chat.id;
                    tL_inputChannel.access_hash = chat.access_hash;
                    tLMethod_channels_toggleUsername.channel = tL_inputChannel;
                    tLMethod_channels_toggleUsername.username = tL_username.username;
                    boolean z = tL_username.active;
                    tLMethod_channels_toggleUsername.active = !z;
                    tb2Var.getConnectionsManager().sendRequest(tLMethod_channels_toggleUsername, new bk1((Object) qb2Var, (Object) tLMethod_channels_toggleUsername, (Object) tL_username, z, (byte) 2));
                    tb2Var.Q.add(tL_username.username);
                    ((bg1) view2).setLoading(true);
                }
                tb2Var.b0();
                break;
            default:
                oc2 oc2Var = (oc2) this.b;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.c;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.d;
                if (chatFull.hidden_prehistory) {
                    oc2Var.getMessagesController().s5(chat2.id, false);
                }
                oc2Var.d0(chat2, null);
                break;
        }
    }

    public /* synthetic */ cf(boolean[] zArr, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = zArr;
        this.b = obj;
        this.d = obj2;
    }

    @Override // sh9
    public final void g() {
    }

    @Override // sh9
    public final void m(float f) {
    }

    @Override // ym7
    public final void run(long j) {
        ((xf2) this.b).k0((TLRPC.TL_inputCheckPasswordSRP) this.c, (TwoStepVerificationActivity) this.d, j);
    }
}
