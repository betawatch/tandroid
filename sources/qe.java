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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qe implements n7, nw7, ed9, jv2, nd, i98, kd9, l36, pj, ea9, uc0, ll3, a62, uj7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qe(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // ll3
    public final boolean F() {
        return false;
    }

    @Override // l36
    public final void a(String str) {
        bw1 bw1Var = (bw1) this.b;
        cr0 cr0Var = (cr0) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        String language = ag6.D0().y.getLanguage();
        if (str == null || ((str.equals(language) && !str.equals("und")) || vk9.c0().contains(str))) {
            cr0Var.setClickable(false);
        } else {
            cr0Var.setOnClickListener(new vh(bw1Var, str, language, charSequence, cr0Var, (byte) 4));
        }
    }

    @Override // a62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        j92 j92Var = (j92) this.b;
        kl0 kl0Var = (kl0) this.c;
        w22 w22Var = (w22) this.d;
        dp9 dp9Var = j92Var.K;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        rn9 rn9Var = dp9Var.R3;
        if (rn9Var != null) {
            rn9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) kl0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        rn9 rn9Var2 = dp9Var.R3;
        if (rn9Var2 != null) {
            rn9Var2.h();
        }
        j92Var.r0(true);
        w22Var.W(true);
        dp9Var.post(new u82(j92Var, kl0Var, (byte) 0));
    }

    @Override // i98
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                qx0 qx0Var = (qx0) obj3;
                r08 r08Var = (r08) obj2;
                String str = (String) obj;
                if (i != 3) {
                    r08Var.dismiss();
                }
                qx0Var.d.E.D(str, wx6.C(i).toLowerCase(Locale.ROOT), false);
                break;
            default:
                r08 r08Var2 = (r08) obj3;
                r32 r32Var = (r32) obj2;
                String str2 = (String) obj;
                if (i != 3) {
                    r08Var2.dismiss();
                }
                r32Var.getWebViewContainer().D(str2, wx6.C(i).toLowerCase(Locale.ROOT), false);
                break;
        }
    }

    @Override // jv2
    public final void d(fj0 fj0Var) {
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
        int i = fj0Var.a;
        sb.append(i == 0 ? "OK" : Integer.valueOf(i));
        sb.append(" ");
        io9.r(fj0Var.c, sb);
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // ea9
    public final void e(ga9 ga9Var, int i) {
        int i2;
        FrameLayout frameLayout = (FrameLayout) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        int[] iArr = (int[]) this.d;
        if (frameLayout != null) {
            int measuredWidth = frameLayout.getMeasuredWidth();
            int measuredHeight = frameLayout.getMeasuredHeight();
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(ga9Var.getMeasuredWidth(), TLObject.FLAG_30), 0);
            i2 = frameLayout.getMeasuredHeight() + pl.M(8.0f);
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_30));
        } else {
            i2 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], io9.v(52.0f, i2, i), true);
    }

    @Override // kd9
    public final boolean f(float f, float f2, int i, final View view) {
        String str;
        final g81 g81Var = (g81) this.b;
        td9 td9Var = (td9) this.c;
        e eVar = (e) this.d;
        v81 v81Var = g81Var.f;
        h81 h81Var = (h81) td9Var.getAdapter();
        final o81 o81Var = (o81) h81Var.e.get(i);
        final byte b = 1;
        if (!(view instanceof m81) && !(view instanceof fqa)) {
            k81 k81Var = v81Var.G;
            if (k81Var != null) {
                k81Var.i(o81Var.c, o81Var.d, true);
            }
            return true;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(v81Var.getContext(), null);
        if (view instanceof fqa) {
            s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_view_file, ag6.M0(2131752621, null), false, null).setOnClickListener(new vh(g81Var, o81Var, h81Var, td9Var, view, (byte) 2));
            str = null;
        } else {
            final byte b2 = 0;
            if (((m81) view).b.getChildAt(0) instanceof qla) {
                str = null;
                s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_played, ag6.M0(2131746894, null), false, null).setOnClickListener(new View.OnClickListener() { // from class: e81
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b2;
                        View view3 = view;
                        o81 o81Var2 = o81Var;
                        g81 g81Var2 = g81Var;
                        switch (b3) {
                            case 0:
                                g81Var2.f.b(o81Var2.d, (m81) view3);
                                n8 n8Var = g81Var2.a;
                                if (n8Var != null) {
                                    n8Var.d(true);
                                    break;
                                }
                                break;
                            default:
                                g81Var2.f.b(o81Var2.d, (m81) view3);
                                n8 n8Var2 = g81Var2.a;
                                if (n8Var2 != null) {
                                    n8Var2.d(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
            } else {
                str = null;
                s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_view_file, ag6.M0(2131752621, null), false, null).setOnClickListener(new View.OnClickListener() { // from class: e81
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b;
                        View view3 = view;
                        o81 o81Var2 = o81Var;
                        g81 g81Var2 = g81Var;
                        switch (b3) {
                            case 0:
                                g81Var2.f.b(o81Var2.d, (m81) view3);
                                n8 n8Var = g81Var2.a;
                                if (n8Var != null) {
                                    n8Var.d(true);
                                    break;
                                }
                                break;
                            default:
                                g81Var2.f.b(o81Var2.d, (m81) view3);
                                n8 n8Var2 = g81Var2.a;
                                if (n8Var2 != null) {
                                    n8Var2.d(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
        }
        b81 b81Var = o81Var.d;
        if (b81Var.b != 0 && b81Var.g != 0) {
            s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_viewintopic, ag6.M0(2131743145, str), false, null).setOnClickListener(new c0(g81Var, o81Var, eVar, (byte) 12));
        }
        s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_select, ag6.M0(!v81Var.h.j.contains(o81Var.d) ? 2131745344 : 2131751415, str), false, null).setOnClickListener(new t(g81Var, o81Var, (byte) 28));
        g81Var.a = rj.N(eVar, actionBarPopupWindow$ActionBarPopupWindowLayout, view, (int) f, (int) f2);
        v81Var.getRootView().dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        return true;
    }

    @Override // n7
    public final void h(int i) {
        pj pjVar = (pj) this.b;
        boolean[] zArr = (boolean[]) this.c;
        ghd ghdVar = (ghd) this.d;
        if (i == 1) {
            pjVar.y(2147483646, 0, zArr[0]);
            ((ly0) ghdVar.a).w0.run();
        }
    }

    @Override // nw7
    public final void i(pw7 pw7Var, int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                rj.g(null, null, 0L, 0L, 0, (pw7) obj3, (ni) obj2, (pi) obj);
                break;
            default:
                rj.g(null, null, 0L, 0L, 0, (pw7) obj3, (wi) obj2, (xi) obj);
                break;
        }
    }

    @Override // uc0
    public final void j(cd0 cd0Var) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        lv1 lv1Var = (lv1) this.b;
        switch (b) {
            case 15:
                ld2 ld2Var = (ld2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                int ordinal = cd0Var.ordinal();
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
                int ordinal2 = cd0Var.ordinal();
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

    @Override // nd
    public final void n(qd qdVar, int i) {
        switch (this.a) {
            case 5:
                Activity activity = (Activity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                xu0 xu0Var = (xu0) this.d;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    activity.startActivity(intent);
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                zArr[0] = true;
                Boolean bool = Boolean.FALSE;
                xu0Var.a(bool, bool);
                break;
            case 6:
                boolean[] zArr2 = (boolean[]) this.c;
                JsPromptResult jsPromptResult = (JsPromptResult) this.b;
                bw3 bw3Var = (bw3) this.d;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    jsPromptResult.confirm(bw3Var.getText().toString());
                    break;
                }
                break;
            case 8:
                boolean[] zArr3 = (boolean[]) this.c;
                fkc fkcVar = (fkc) this.b;
                qd[] qdVarArr = (qd[]) this.d;
                zArr3[0] = true;
                fkcVar.a(Boolean.FALSE);
                qdVarArr[0].dismiss();
                break;
            case 17:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                e97 e97Var = (e97) this.c;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.d;
                int i2 = ChatActivityEnterView.Y7;
                Activity activity2 = chatActivityEnterView.D3;
                if (activity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) {
                    kea.B(chatActivityEnterView.R).n0(e97Var, keyboardButtonProto);
                    break;
                } else {
                    activity2.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                    chatActivityEnterView.X3 = e97Var;
                    chatActivityEnterView.Y3 = keyboardButtonProto;
                    break;
                }
            case 20:
                w22 w22Var = (w22) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                int i3 = w22Var.N2;
                if (tL_attachMenuBot == null) {
                    sw6.d0(i3).P1(user.id);
                    break;
                } else {
                    TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                    tL_messages_toggleBotInAttachMenu.bot = kh7.s1(i3).q1(user);
                    tL_messages_toggleBotInAttachMenu.enabled = false;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_toggleBotInAttachMenu, new yl(w22Var, tL_attachMenuBot, (byte) 19), 66);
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
                    qdVar.dismiss();
                    p52Var.m0();
                    break;
                } else {
                    int i4 = -p52Var.H0;
                    p52Var.H0 = i4;
                    pl.C3(i4, n52Var, null);
                    break;
                }
            case 25:
                o82 o82Var = (o82) this.b;
                View view = (View) this.c;
                mo8 mo8Var = (mo8) this.d;
                view.setTag(null);
                o82Var.l0(view, mo8Var, false);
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
                    cc2Var.getMessagesController().q5(chat2.id, false);
                }
                cc2Var.d0(chat2, null);
                break;
        }
    }

    @Override // ll3
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f7c f7cVar) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
        e97 e97Var = (e97) this.c;
        TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) this.d;
        int i3 = ChatActivityEnterView.Y7;
        bw1 bw1Var = chatActivityEnterView.E3;
        TLRPC.Message message = e97Var.k;
        long j = message.from_id.user_id;
        long j2 = message.via_bot_id;
        if (j2 != 0) {
            j = j2;
        }
        TLRPC.User X1 = kh7.s1(chatActivityEnterView.S.a).X1(Long.valueOf(j));
        if (X1 == null) {
            rl3Var.finishFragment();
            return true;
        }
        long j3 = ((zj7) arrayList.get(0)).a;
        sw6.d0(chatActivityEnterView.R).U1(j3, 0L, "@" + bjc.p(X1) + " " + tL_inlineButtonTypeSwitchInline.query, null, null, null, null, 0L, true, false, null);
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
        if (kh7.s1(chatActivityEnterView.S.a).C(bundle, rl3Var, null, null)) {
            if (!bw1Var.presentFragment(new bw1(bundle), true)) {
                rl3Var.finishFragment();
                return true;
            }
            if (!pl.Q1()) {
                bw1Var.removeSelfFromStack();
            }
        }
        return true;
    }

    @Override // ed9
    public final int run() {
        e eVar = (e) this.b;
        String str = (String) this.c;
        td9 td9Var = (td9) this.d;
        int i = -1;
        try {
            Field declaredField = eVar.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            g96 g96Var = (g96) td9Var.getLayoutManager();
            i = declaredField.getInt(eVar);
            g96Var.g1(i, pl.M(60.0f));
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

    @Override // pj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                ((bw1) obj3).x9((z87) obj2, (e97) obj, i, i2);
                break;
            case 12:
                bw1 bw1Var = (bw1) obj3;
                bw1Var.getClass();
                bw1Var.zb((TLRPC.BotInlineResult) obj2, z, i, ((Long) obj).longValue());
                break;
            case 13:
                bw1 bw1Var2 = (bw1) obj3;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                e97 e97Var = (e97) obj;
                if (z) {
                    wj m = wj.m(suggestedPost != null ? suggestedPost.price : null);
                    long j = i;
                    TLRPC.SuggestedPost suggestedPost2 = new TLRPC.SuggestedPost();
                    if (m != null && !m.l()) {
                        suggestedPost2.price = m.q();
                    }
                    if (j > 0) {
                        suggestedPost2.schedule_date = (int) j;
                        suggestedPost2.flags |= 1;
                    }
                    if (e97Var != null && e97Var.k != null) {
                        bw1Var2.getMessagesController().e(e97Var, suggestedPost2);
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

    public /* synthetic */ qe(boolean[] zArr, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = zArr;
        this.b = obj;
        this.d = obj2;
    }

    @Override // kd9
    public final void k() {
    }

    @Override // kd9
    public final void l(float f) {
    }

    @Override // uj7
    public final void run(long j) {
        ((gf2) this.b).k0((TLRPC.TL_inputCheckPasswordSRP) this.c, (TwoStepVerificationActivity) this.d, j);
    }
}
