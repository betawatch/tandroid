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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class he implements m7, mu7, eb9, qu2, ed, j78, kb9, h26, gj, d89, gc0, sk3, n52, qi7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ he(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // sk3
    public final boolean F() {
        return false;
    }

    @Override // h26
    public final void a(String str) {
        ov1 ov1Var = (ov1) this.b;
        pq0 pq0Var = (pq0) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        String language = ve6.D0().y.getLanguage();
        if (str == null || ((str.equals(language) && !str.equals("und")) || zi9.b0().contains(str))) {
            pq0Var.setClickable(false);
        } else {
            pq0Var.setOnClickListener(new mh(ov1Var, str, language, charSequence, pq0Var, (byte) 4));
        }
    }

    @Override // n52
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        w82 w82Var = (w82) this.b;
        xk0 xk0Var = (xk0) this.c;
        j22 j22Var = (j22) this.d;
        hn9 hn9Var = w82Var.K;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        ul9 ul9Var = hn9Var.R3;
        if (ul9Var != null) {
            ul9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) xk0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        ul9 ul9Var2 = hn9Var.R3;
        if (ul9Var2 != null) {
            ul9Var2.h();
        }
        w82Var.r0(true);
        j22Var.W(true);
        hn9Var.post(new h82(w82Var, xk0Var, (byte) 0));
    }

    @Override // j78
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                dx0 dx0Var = (dx0) obj3;
                sy7 sy7Var = (sy7) obj2;
                String str = (String) obj;
                if (i != 3) {
                    sy7Var.dismiss();
                }
                dx0Var.d.E.D(str, sw6.C(i).toLowerCase(Locale.ROOT), false);
                break;
            default:
                sy7 sy7Var2 = (sy7) obj3;
                e32 e32Var = (e32) obj2;
                String str2 = (String) obj;
                if (i != 3) {
                    sy7Var2.dismiss();
                }
                e32Var.getWebViewContainer().D(str2, sw6.C(i).toLowerCase(Locale.ROOT), false);
                break;
        }
    }

    @Override // qu2
    public final void d(ri0 ri0Var) {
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
        int i = ri0Var.a;
        sb.append(i == 0 ? "OK" : Integer.valueOf(i));
        sb.append(" ");
        mm9.r(ri0Var.c, sb);
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // mu7
    public final void e(ou7 ou7Var, int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                ij.g(null, null, 0L, 0L, 0, (ou7) obj3, (ei) obj2, (gi) obj);
                break;
            default:
                ij.g(null, null, 0L, 0L, 0, (ou7) obj3, (ni) obj2, (oi) obj);
                break;
        }
    }

    @Override // d89
    public final void f(f89 f89Var, int i) {
        int i2;
        FrameLayout frameLayout = (FrameLayout) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        int[] iArr = (int[]) this.d;
        if (frameLayout != null) {
            int measuredWidth = frameLayout.getMeasuredWidth();
            int measuredHeight = frameLayout.getMeasuredHeight();
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(f89Var.getMeasuredWidth(), TLObject.FLAG_30), 0);
            i2 = frameLayout.getMeasuredHeight() + gl.M(8.0f);
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_30));
        } else {
            i2 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], mm9.v(52.0f, i2, i), true);
    }

    @Override // kb9
    public final boolean h(float f, float f2, int i, final View view) {
        String str;
        final t71 t71Var = (t71) this.b;
        tb9 tb9Var = (tb9) this.c;
        e eVar = (e) this.d;
        i81 i81Var = t71Var.f;
        u71 u71Var = (u71) tb9Var.getAdapter();
        final b81 b81Var = (b81) u71Var.e.get(i);
        final byte b = 1;
        if (!(view instanceof z71) && !(view instanceof ioa)) {
            x71 x71Var = i81Var.G;
            if (x71Var != null) {
                x71Var.m(b81Var.c, b81Var.d, true);
            }
            return true;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(i81Var.getContext(), null);
        if (view instanceof ioa) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_view_file, ve6.M0(2131752621, null), false, null).setOnClickListener(new mh(t71Var, b81Var, u71Var, tb9Var, view, (byte) 2));
            str = null;
        } else {
            final byte b2 = 0;
            if (((z71) view).b.getChildAt(0) instanceof tja) {
                str = null;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_played, ve6.M0(2131746939, null), false, null).setOnClickListener(new View.OnClickListener() { // from class: r71
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b2;
                        View view3 = view;
                        b81 b81Var2 = b81Var;
                        t71 t71Var2 = t71Var;
                        switch (b3) {
                            case 0:
                                t71Var2.f.b(b81Var2.d, (z71) view3);
                                m8 m8Var = t71Var2.a;
                                if (m8Var != null) {
                                    m8Var.d(true);
                                    break;
                                }
                                break;
                            default:
                                t71Var2.f.b(b81Var2.d, (z71) view3);
                                m8 m8Var2 = t71Var2.a;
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
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_view_file, ve6.M0(2131752621, null), false, null).setOnClickListener(new View.OnClickListener() { // from class: r71
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b;
                        View view3 = view;
                        b81 b81Var2 = b81Var;
                        t71 t71Var2 = t71Var;
                        switch (b3) {
                            case 0:
                                t71Var2.f.b(b81Var2.d, (z71) view3);
                                m8 m8Var = t71Var2.a;
                                if (m8Var != null) {
                                    m8Var.d(true);
                                    break;
                                }
                                break;
                            default:
                                t71Var2.f.b(b81Var2.d, (z71) view3);
                                m8 m8Var2 = t71Var2.a;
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
        o71 o71Var = b81Var.d;
        if (o71Var.b != 0 && o71Var.g != 0) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_viewintopic, ve6.M0(2131743196, str), false, null).setOnClickListener(new c0(t71Var, b81Var, eVar, (byte) 12));
        }
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_select, ve6.M0(!i81Var.h.j.contains(b81Var.d) ? 2131745392 : 2131751415, str), false, null).setOnClickListener(new t(t71Var, b81Var, (byte) 28));
        t71Var.a = ij.N(eVar, actionBarPopupWindow$ActionBarPopupWindowLayout, view, (int) f, (int) f2);
        i81Var.getRootView().dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        return true;
    }

    @Override // gc0
    public final void j(oc0 oc0Var) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        yu1 yu1Var = (yu1) this.b;
        switch (b) {
            case 15:
                yc2 yc2Var = (yc2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                int ordinal = oc0Var.ordinal();
                if (ordinal == 0) {
                    yu1Var.o(user, false);
                    break;
                } else if (ordinal == 3) {
                    yu1Var.k(yc2Var, user);
                    break;
                } else if (ordinal == 4) {
                    yu1Var.c(user);
                    break;
                } else if (ordinal == 5) {
                    yu1Var.a.Ba(user);
                    break;
                }
                break;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                yc2 yc2Var2 = (yc2) obj;
                int ordinal2 = oc0Var.ordinal();
                if (ordinal2 == 0) {
                    yu1Var.n(chat);
                    break;
                } else if (ordinal2 != 1 && ordinal2 != 2) {
                    if (ordinal2 == 4) {
                        yu1Var.a(chat);
                        break;
                    } else if (ordinal2 == 5) {
                        yu1Var.a.za(chat);
                        break;
                    }
                } else {
                    yu1Var.j(yc2Var2, chat, 0, false);
                    break;
                }
                break;
        }
    }

    @Override // m7
    public final void m(int i) {
        gj gjVar = (gj) this.b;
        boolean[] zArr = (boolean[]) this.c;
        red redVar = (red) this.d;
        if (i == 1) {
            gjVar.y(2147483646, 0, zArr[0]);
            ((yx0) redVar.a).w0.run();
        }
    }

    @Override // sk3
    public final boolean q(yk3 yk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, w4c w4cVar) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
        a87 a87Var = (a87) this.c;
        TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) this.d;
        int i3 = ChatActivityEnterView.X7;
        ov1 ov1Var = chatActivityEnterView.E3;
        TLRPC.Message message = a87Var.k;
        long j = message.from_id.user_id;
        long j2 = message.via_bot_id;
        if (j2 != 0) {
            j = j2;
        }
        TLRPC.User X1 = fg7.s1(chatActivityEnterView.S.a).X1(Long.valueOf(j));
        if (X1 == null) {
            yk3Var.finishFragment();
            return true;
        }
        long j3 = ((ui7) arrayList.get(0)).a;
        ov6.d0(chatActivityEnterView.R).U1(j3, 0L, "@" + ogc.p(X1) + " " + tL_inlineButtonTypeSwitchInline.query, null, null, null, null, 0L, true, false, null);
        if (j3 == chatActivityEnterView.F3) {
            yk3Var.finishFragment();
            return true;
        }
        if (bh3.B(j3)) {
            yk3Var.finishFragment();
            return true;
        }
        Bundle bundle = new Bundle();
        if (bh3.D(j3)) {
            bundle.putLong("user_id", j3);
        } else {
            bundle.putLong("chat_id", -j3);
        }
        if (fg7.s1(chatActivityEnterView.S.a).C(bundle, yk3Var, null, null)) {
            if (!ov1Var.presentFragment(new ov1(bundle), true)) {
                yk3Var.finishFragment();
                return true;
            }
            if (!gl.P1()) {
                ov1Var.removeSelfFromStack();
            }
        }
        return true;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        switch (this.a) {
            case 5:
                Activity activity = (Activity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ku0 ku0Var = (ku0) this.d;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    activity.startActivity(intent);
                } catch (Exception e) {
                    ae4.g(e, true);
                }
                zArr[0] = true;
                Boolean bool = Boolean.FALSE;
                ku0Var.a(bool, bool);
                break;
            case 6:
                boolean[] zArr2 = (boolean[]) this.c;
                JsPromptResult jsPromptResult = (JsPromptResult) this.b;
                gv3 gv3Var = (gv3) this.d;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    jsPromptResult.confirm(gv3Var.getText().toString());
                    break;
                }
                break;
            case 8:
                boolean[] zArr3 = (boolean[]) this.c;
                shc shcVar = (shc) this.b;
                hd[] hdVarArr = (hd[]) this.d;
                zArr3[0] = true;
                shcVar.a(Boolean.FALSE);
                hdVarArr[0].dismiss();
                break;
            case 17:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                a87 a87Var = (a87) this.c;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.d;
                int i2 = ChatActivityEnterView.X7;
                Activity activity2 = chatActivityEnterView.D3;
                if (activity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) {
                    nca.B(chatActivityEnterView.R).n0(a87Var, keyboardButtonProto);
                    break;
                } else {
                    activity2.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                    chatActivityEnterView.X3 = a87Var;
                    chatActivityEnterView.Y3 = keyboardButtonProto;
                    break;
                }
            case 20:
                j22 j22Var = (j22) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                int i3 = j22Var.N2;
                if (tL_attachMenuBot == null) {
                    ov6.d0(i3).P1(user.id);
                    break;
                } else {
                    TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                    tL_messages_toggleBotInAttachMenu.bot = fg7.s1(i3).q1(user);
                    tL_messages_toggleBotInAttachMenu.enabled = false;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_toggleBotInAttachMenu, new pl(j22Var, tL_attachMenuBot, (byte) 19), 66);
                    break;
                }
            case 22:
                c52 c52Var = (c52) this.b;
                a52 a52Var = (a52) this.c;
                vh2 vh2Var = (vh2) this.d;
                TextView textView = c52Var.j0;
                if (a52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim = a52Var.getText().toString().trim();
                    c52Var.E0 = TextUtils.isEmpty(trim) ? null : trim;
                    c52Var.F0 = !vh2Var.b();
                    if (TextUtils.isEmpty(c52Var.E0)) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(c52Var.E0);
                        textView.setVisibility(0);
                    }
                    c52Var.y0();
                    hdVar.dismiss();
                    c52Var.m0();
                    break;
                } else {
                    int i4 = -c52Var.H0;
                    c52Var.H0 = i4;
                    gl.B3(i4, a52Var, null);
                    break;
                }
            case 25:
                b82 b82Var = (b82) this.b;
                View view = (View) this.c;
                om8 om8Var = (om8) this.d;
                view.setTag(null);
                b82Var.l0(view, om8Var, false);
                break;
            case 27:
                ta2 ta2Var = (ta2) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                View view2 = (View) this.d;
                wa2 wa2Var = ta2Var.a.i3;
                if (tL_username.editable) {
                    if (wa2Var.s0 == null) {
                        wa2Var.s0 = Boolean.valueOf(tL_username.active);
                    }
                    tL_username.active = !tL_username.active;
                } else {
                    TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername = new TLRPC.TL_channels_toggleUsername();
                    TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                    TLRPC.Chat chat = wa2Var.Y;
                    tL_inputChannel.channel_id = chat.id;
                    tL_inputChannel.access_hash = chat.access_hash;
                    tL_channels_toggleUsername.channel = tL_inputChannel;
                    tL_channels_toggleUsername.username = tL_username.username;
                    boolean z = tL_username.active;
                    tL_channels_toggleUsername.active = !z;
                    wa2Var.getConnectionsManager().sendRequest(tL_channels_toggleUsername, new gj1((Object) ta2Var, (Object) tL_channels_toggleUsername, (Object) tL_username, z, (byte) 2));
                    wa2Var.Q.add(tL_username.username);
                    ((ff1) view2).setLoading(true);
                }
                wa2Var.a0();
                break;
            default:
                pb2 pb2Var = (pb2) this.b;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.c;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.d;
                if (chatFull.hidden_prehistory) {
                    pb2Var.getMessagesController().p5(chat2.id, false);
                }
                pb2Var.c0(chat2, null);
                break;
        }
    }

    @Override // eb9
    public final int run() {
        e eVar = (e) this.b;
        String str = (String) this.c;
        tb9 tb9Var = (tb9) this.d;
        int i = -1;
        try {
            Field declaredField = eVar.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            b86 b86Var = (b86) tb9Var.getLayoutManager();
            i = declaredField.getInt(eVar);
            b86Var.g1(i, gl.M(60.0f));
            declaredField.setAccessible(false);
            return i;
        } catch (Throwable unused) {
            return i;
        }
    }

    @Override // sk3
    public final boolean s(yk3 yk3Var) {
        return false;
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                ((ov1) obj3).w9((v77) obj2, (a87) obj, i, i2);
                break;
            case 12:
                ov1 ov1Var = (ov1) obj3;
                ov1Var.getClass();
                ov1Var.yb((TLRPC.BotInlineResult) obj2, z, i, ((Long) obj).longValue());
                break;
            case 13:
                ov1 ov1Var2 = (ov1) obj3;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                a87 a87Var = (a87) obj;
                if (z) {
                    nj m = nj.m(suggestedPost != null ? suggestedPost.price : null);
                    long j = i;
                    TLRPC.SuggestedPost suggestedPost2 = new TLRPC.SuggestedPost();
                    if (m != null && !m.l()) {
                        suggestedPost2.price = m.q();
                    }
                    if (j > 0) {
                        suggestedPost2.schedule_date = (int) j;
                        suggestedPost2.flags |= 1;
                    }
                    if (a87Var != null && a87Var.k != null) {
                        ov1Var2.getMessagesController().e(a87Var, suggestedPost2);
                        break;
                    }
                }
                break;
            case 23:
                p52 p52Var = (p52) obj3;
                p52Var.F0.b((TLRPC.TL_messageMediaGeo) obj2, p52Var.G0, z, i, ((Long) obj).longValue());
                p52Var.d.W(true);
                break;
            default:
                b82 b82Var = (b82) obj3;
                b82Var.v0.a((TLRPC.TL_messageMediaToDo) obj2, null, null, null, z, i, ((Long) obj).longValue());
                b82Var.d.W(true);
                break;
        }
    }

    public /* synthetic */ he(boolean[] zArr, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = zArr;
        this.b = obj;
        this.d = obj2;
    }

    @Override // kb9
    public final void g() {
    }

    @Override // kb9
    public final void l(float f) {
    }

    @Override // qi7
    public final void run(long j) {
        ((te2) this.b).j0((TLRPC.TL_inputCheckPasswordSRP) this.c, (TwoStepVerificationActivity) this.d, j);
    }
}
