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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pe implements m7, dv7, xb9, jv2, md, a88, dc9, b36, oj, w89, tc0, ll3, a62, jj7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pe(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // ll3
    public final boolean F() {
        return false;
    }

    @Override // b36
    public final void a(String str) {
        bw1 bw1Var = (bw1) this.b;
        br0 br0Var = (br0) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        String language = pf6.D0().y.getLanguage();
        if (str == null || ((str.equals(language) && !str.equals("und")) || pj9.c0().contains(str))) {
            br0Var.setClickable(false);
        } else {
            br0Var.setOnClickListener(new uh(bw1Var, str, language, charSequence, br0Var, (byte) 4));
        }
    }

    @Override // a62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        j92 j92Var = (j92) this.b;
        jl0 jl0Var = (jl0) this.c;
        w22 w22Var = (w22) this.d;
        yn9 yn9Var = j92Var.K;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        lm9 lm9Var = yn9Var.R3;
        if (lm9Var != null) {
            lm9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) jl0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        lm9 lm9Var2 = yn9Var.R3;
        if (lm9Var2 != null) {
            lm9Var2.h();
        }
        j92Var.r0(true);
        w22Var.W(true);
        yn9Var.post(new u82(j92Var, jl0Var, (byte) 0));
    }

    @Override // a88
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                px0 px0Var = (px0) obj3;
                jz7 jz7Var = (jz7) obj2;
                String str = (String) obj;
                if (i != 3) {
                    jz7Var.dismiss();
                }
                px0Var.d.E.D(str, ny6.C(i).toLowerCase(Locale.ROOT), false);
                break;
            default:
                jz7 jz7Var2 = (jz7) obj3;
                r32 r32Var = (r32) obj2;
                String str2 = (String) obj;
                if (i != 3) {
                    jz7Var2.dismiss();
                }
                r32Var.getWebViewContainer().D(str2, ny6.C(i).toLowerCase(Locale.ROOT), false);
                break;
        }
    }

    @Override // jv2
    public final void d(ej0 ej0Var) {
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
        int i = ej0Var.a;
        sb.append(i == 0 ? "OK" : Integer.valueOf(i));
        sb.append(" ");
        dn9.s(ej0Var.c, sb);
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // dv7
    public final void e(fv7 fv7Var, int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                qj.g(null, null, 0L, 0L, 0, (fv7) obj3, (mi) obj2, (oi) obj);
                break;
            default:
                qj.g(null, null, 0L, 0L, 0, (fv7) obj3, (vi) obj2, (wi) obj);
                break;
        }
    }

    @Override // w89
    public final void f(y89 y89Var, int i) {
        int i2;
        FrameLayout frameLayout = (FrameLayout) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        int[] iArr = (int[]) this.d;
        if (frameLayout != null) {
            int measuredWidth = frameLayout.getMeasuredWidth();
            int measuredHeight = frameLayout.getMeasuredHeight();
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(y89Var.getMeasuredWidth(), TLObject.FLAG_30), 0);
            i2 = frameLayout.getMeasuredHeight() + ol.M(8.0f);
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_30));
        } else {
            i2 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], dn9.w(52.0f, i2, i), true);
    }

    @Override // dc9
    public final boolean h(float f, float f2, int i, final View view) {
        String str;
        final f81 f81Var = (f81) this.b;
        mc9 mc9Var = (mc9) this.c;
        e eVar = (e) this.d;
        u81 u81Var = f81Var.f;
        g81 g81Var = (g81) mc9Var.getAdapter();
        final n81 n81Var = (n81) g81Var.e.get(i);
        final byte b = 1;
        if (!(view instanceof l81) && !(view instanceof yoa)) {
            j81 j81Var = u81Var.G;
            if (j81Var != null) {
                j81Var.h(n81Var.c, n81Var.d, true);
            }
            return true;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(u81Var.getContext(), null);
        if (view instanceof yoa) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_view_file, pf6.M0(2131752621, null), false, null).setOnClickListener(new uh(f81Var, n81Var, g81Var, mc9Var, view, (byte) 2));
            str = null;
        } else {
            final byte b2 = 0;
            if (((l81) view).b.getChildAt(0) instanceof kka) {
                str = null;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_played, pf6.M0(2131746934, null), false, null).setOnClickListener(new View.OnClickListener() { // from class: d81
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b2;
                        View view3 = view;
                        n81 n81Var2 = n81Var;
                        f81 f81Var2 = f81Var;
                        switch (b3) {
                            case 0:
                                f81Var2.f.b(n81Var2.d, (l81) view3);
                                m8 m8Var = f81Var2.a;
                                if (m8Var != null) {
                                    m8Var.d(true);
                                    break;
                                }
                                break;
                            default:
                                f81Var2.f.b(n81Var2.d, (l81) view3);
                                m8 m8Var2 = f81Var2.a;
                                if (m8Var2 != null) {
                                    m8Var2.d(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
            } else {
                str = null;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_view_file, pf6.M0(2131752621, null), false, null).setOnClickListener(new View.OnClickListener() { // from class: d81
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b;
                        View view3 = view;
                        n81 n81Var2 = n81Var;
                        f81 f81Var2 = f81Var;
                        switch (b3) {
                            case 0:
                                f81Var2.f.b(n81Var2.d, (l81) view3);
                                m8 m8Var = f81Var2.a;
                                if (m8Var != null) {
                                    m8Var.d(true);
                                    break;
                                }
                                break;
                            default:
                                f81Var2.f.b(n81Var2.d, (l81) view3);
                                m8 m8Var2 = f81Var2.a;
                                if (m8Var2 != null) {
                                    m8Var2.d(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
        }
        a81 a81Var = n81Var.d;
        if (a81Var.b != 0 && a81Var.g != 0) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_viewintopic, pf6.M0(2131743190, str), false, null).setOnClickListener(new c0(f81Var, n81Var, eVar, (byte) 12));
        }
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_select, pf6.M0(!u81Var.h.j.contains(n81Var.d) ? 2131745387 : 2131751415, str), false, null).setOnClickListener(new t(f81Var, n81Var, (byte) 28));
        f81Var.a = qj.N(eVar, actionBarPopupWindow$ActionBarPopupWindowLayout, view, (int) f, (int) f2);
        u81Var.getRootView().dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        return true;
    }

    @Override // tc0
    public final void j(bd0 bd0Var) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        lv1 lv1Var = (lv1) this.b;
        switch (b) {
            case 15:
                ld2 ld2Var = (ld2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                int ordinal = bd0Var.ordinal();
                if (ordinal == 0) {
                    lv1Var.n(user, false);
                    break;
                } else if (ordinal == 3) {
                    lv1Var.k(ld2Var, user);
                    break;
                } else if (ordinal == 4) {
                    lv1Var.c(user);
                    break;
                } else if (ordinal == 5) {
                    lv1Var.a.Ca(user);
                    break;
                }
                break;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                ld2 ld2Var2 = (ld2) obj;
                int ordinal2 = bd0Var.ordinal();
                if (ordinal2 == 0) {
                    lv1Var.m(chat);
                    break;
                } else if (ordinal2 != 1 && ordinal2 != 2) {
                    if (ordinal2 == 4) {
                        lv1Var.a(chat);
                        break;
                    } else if (ordinal2 == 5) {
                        lv1Var.a.Aa(chat);
                        break;
                    }
                } else {
                    lv1Var.j(ld2Var2, chat, 0, false);
                    break;
                }
                break;
        }
    }

    @Override // m7
    public final void k(int i) {
        oj ojVar = (oj) this.b;
        boolean[] zArr = (boolean[]) this.c;
        sfd sfdVar = (sfd) this.d;
        if (i == 1) {
            ojVar.y(2147483646, 0, zArr[0]);
            ((ky0) sfdVar.a).w0.run();
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        switch (this.a) {
            case 5:
                Activity activity = (Activity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                wu0 wu0Var = (wu0) this.d;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    activity.startActivity(intent);
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                zArr[0] = true;
                Boolean bool = Boolean.FALSE;
                wu0Var.a(bool, bool);
                break;
            case 6:
                boolean[] zArr2 = (boolean[]) this.c;
                JsPromptResult jsPromptResult = (JsPromptResult) this.b;
                zv3 zv3Var = (zv3) this.d;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    jsPromptResult.confirm(zv3Var.getText().toString());
                    break;
                }
                break;
            case 8:
                boolean[] zArr3 = (boolean[]) this.c;
                qic qicVar = (qic) this.b;
                pd[] pdVarArr = (pd[]) this.d;
                zArr3[0] = true;
                qicVar.a(Boolean.FALSE);
                pdVarArr[0].dismiss();
                break;
            case 17:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                t87 t87Var = (t87) this.c;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.d;
                int i2 = ChatActivityEnterView.Y7;
                Activity activity2 = chatActivityEnterView.D3;
                if (activity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) {
                    dda.B(chatActivityEnterView.R).n0(t87Var, keyboardButtonProto);
                    break;
                } else {
                    activity2.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                    chatActivityEnterView.X3 = t87Var;
                    chatActivityEnterView.Y3 = keyboardButtonProto;
                    break;
                }
            case 20:
                w22 w22Var = (w22) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                int i3 = w22Var.N2;
                if (tL_attachMenuBot == null) {
                    hw6.d0(i3).P1(user.id);
                    break;
                } else {
                    TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                    tL_messages_toggleBotInAttachMenu.bot = zg7.s1(i3).q1(user);
                    tL_messages_toggleBotInAttachMenu.enabled = false;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_toggleBotInAttachMenu, new xl(w22Var, tL_attachMenuBot, (byte) 19), 66);
                    break;
                }
            case 22:
                p52 p52Var = (p52) this.b;
                n52 n52Var = (n52) this.c;
                ii2 ii2Var = (ii2) this.d;
                TextView textView = p52Var.j0;
                if (n52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim = n52Var.getText().toString().trim();
                    p52Var.E0 = TextUtils.isEmpty(trim) ? null : trim;
                    p52Var.F0 = !ii2Var.b();
                    if (TextUtils.isEmpty(p52Var.E0)) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(p52Var.E0);
                        textView.setVisibility(0);
                    }
                    p52Var.y0();
                    pdVar.dismiss();
                    p52Var.m0();
                    break;
                } else {
                    int i4 = -p52Var.H0;
                    p52Var.H0 = i4;
                    ol.B3(i4, n52Var, null);
                    break;
                }
            case 25:
                o82 o82Var = (o82) this.b;
                View view = (View) this.c;
                fn8 fn8Var = (fn8) this.d;
                view.setTag(null);
                o82Var.l0(view, fn8Var, false);
                break;
            case 27:
                gb2 gb2Var = (gb2) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                View view2 = (View) this.d;
                jb2 jb2Var = gb2Var.a.i3;
                if (tL_username.editable) {
                    if (jb2Var.s0 == null) {
                        jb2Var.s0 = Boolean.valueOf(tL_username.active);
                    }
                    tL_username.active = !tL_username.active;
                } else {
                    TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername = new TLRPC.TL_channels_toggleUsername();
                    TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                    TLRPC.Chat chat = jb2Var.Y;
                    tL_inputChannel.channel_id = chat.id;
                    tL_inputChannel.access_hash = chat.access_hash;
                    tL_channels_toggleUsername.channel = tL_inputChannel;
                    tL_channels_toggleUsername.username = tL_username.username;
                    boolean z = tL_username.active;
                    tL_channels_toggleUsername.active = !z;
                    jb2Var.getConnectionsManager().sendRequest(tL_channels_toggleUsername, new tj1((Object) gb2Var, (Object) tL_channels_toggleUsername, (Object) tL_username, z, (byte) 2));
                    jb2Var.Q.add(tL_username.username);
                    ((sf1) view2).setLoading(true);
                }
                jb2Var.b0();
                break;
            default:
                cc2 cc2Var = (cc2) this.b;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.c;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.d;
                if (chatFull.hidden_prehistory) {
                    cc2Var.getMessagesController().o5(chat2.id, false);
                }
                cc2Var.d0(chat2, null);
                break;
        }
    }

    @Override // ll3
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r5c r5cVar) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
        t87 t87Var = (t87) this.c;
        TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) this.d;
        int i3 = ChatActivityEnterView.Y7;
        bw1 bw1Var = chatActivityEnterView.E3;
        TLRPC.Message message = t87Var.k;
        long j = message.from_id.user_id;
        long j2 = message.via_bot_id;
        if (j2 != 0) {
            j = j2;
        }
        TLRPC.User X1 = zg7.s1(chatActivityEnterView.S.a).X1(Long.valueOf(j));
        if (X1 == null) {
            rl3Var.finishFragment();
            return true;
        }
        long j3 = ((oj7) arrayList.get(0)).a;
        hw6.d0(chatActivityEnterView.R).U1(j3, 0L, "@" + mhc.p(X1) + " " + tL_inlineButtonTypeSwitchInline.query, null, null, null, null, 0L, true, false, null);
        if (j3 == chatActivityEnterView.F3) {
            rl3Var.finishFragment();
            return true;
        }
        if (uh3.B(j3)) {
            rl3Var.finishFragment();
            return true;
        }
        Bundle bundle = new Bundle();
        if (uh3.D(j3)) {
            bundle.putLong("user_id", j3);
        } else {
            bundle.putLong("chat_id", -j3);
        }
        if (zg7.s1(chatActivityEnterView.S.a).C(bundle, rl3Var, null, null)) {
            if (!bw1Var.presentFragment(new bw1(bundle), true)) {
                rl3Var.finishFragment();
                return true;
            }
            if (!ol.P1()) {
                bw1Var.removeSelfFromStack();
            }
        }
        return true;
    }

    @Override // xb9
    public final int run() {
        e eVar = (e) this.b;
        String str = (String) this.c;
        mc9 mc9Var = (mc9) this.d;
        int i = -1;
        try {
            Field declaredField = eVar.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            v86 v86Var = (v86) mc9Var.getLayoutManager();
            i = declaredField.getInt(eVar);
            v86Var.g1(i, ol.M(60.0f));
            declaredField.setAccessible(false);
            return i;
        } catch (Throwable unused) {
            return i;
        }
    }

    @Override // ll3
    public final boolean t(rl3 rl3Var) {
        return false;
    }

    @Override // oj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                ((bw1) obj3).x9((o87) obj2, (t87) obj, i, i2);
                break;
            case 12:
                bw1 bw1Var = (bw1) obj3;
                bw1Var.getClass();
                bw1Var.zb((TLRPC.BotInlineResult) obj2, z, i, ((Long) obj).longValue());
                break;
            case 13:
                bw1 bw1Var2 = (bw1) obj3;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                t87 t87Var = (t87) obj;
                if (z) {
                    vj m = vj.m(suggestedPost != null ? suggestedPost.price : null);
                    long j = i;
                    TLRPC.SuggestedPost suggestedPost2 = new TLRPC.SuggestedPost();
                    if (m != null && !m.l()) {
                        suggestedPost2.price = m.q();
                    }
                    if (j > 0) {
                        suggestedPost2.schedule_date = (int) j;
                        suggestedPost2.flags |= 1;
                    }
                    if (t87Var != null && t87Var.k != null) {
                        bw1Var2.getMessagesController().e(t87Var, suggestedPost2);
                        break;
                    }
                }
                break;
            case 23:
                c62 c62Var = (c62) obj3;
                c62Var.F0.b((TLRPC.TL_messageMediaGeo) obj2, c62Var.G0, z, i, ((Long) obj).longValue());
                c62Var.d.W(true);
                break;
            default:
                o82 o82Var = (o82) obj3;
                o82Var.v0.a((TLRPC.TL_messageMediaToDo) obj2, null, null, null, z, i, ((Long) obj).longValue());
                o82Var.d.W(true);
                break;
        }
    }

    public /* synthetic */ pe(boolean[] zArr, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = zArr;
        this.b = obj;
        this.d = obj2;
    }

    @Override // dc9
    public final void g() {
    }

    @Override // dc9
    public final void l(float f) {
    }

    @Override // jj7
    public final void run(long j) {
        ((gf2) this.b).k0((TLRPC.TL_inputCheckPasswordSRP) this.c, (TwoStepVerificationActivity) this.d, j);
    }
}
