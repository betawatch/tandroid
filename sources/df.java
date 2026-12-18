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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class df implements o7, q48, mm9, jx2, wd, ki8, sm9, za6, ck, nj9, qd0, vo3, i72, mr7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ df(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // ck
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                ((zw1) obj3).B9((pg7) obj2, (ug7) obj, i, i2);
                break;
            case 12:
                zw1 zw1Var = (zw1) obj3;
                zw1Var.getClass();
                zw1Var.Db((TLRPC.BotInlineResult) obj2, z, i, ((Long) obj).longValue());
                break;
            case 13:
                zw1 zw1Var2 = (zw1) obj3;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                ug7 ug7Var = (ug7) obj;
                if (z) {
                    jk m = jk.m(suggestedPost != null ? suggestedPost.price : null);
                    long j = i;
                    TLRPC.SuggestedPost suggestedPost2 = new TLRPC.SuggestedPost();
                    if (m != null && !m.l()) {
                        suggestedPost2.price = m.q();
                    }
                    if (j > 0) {
                        suggestedPost2.schedule_date = (int) j;
                        suggestedPost2.flags |= 1;
                    }
                    if (ug7Var != null && ug7Var.k != null) {
                        zw1Var2.getMessagesController().e(ug7Var, suggestedPost2);
                        break;
                    }
                }
                break;
            case 23:
                k72 k72Var = (k72) obj3;
                k72Var.I0.b((TLRPC.TL_messageMediaGeo) obj2, k72Var.J0, z, i, ((Long) obj).longValue());
                k72Var.d.V(true);
                break;
            default:
                y92 y92Var = (y92) obj3;
                y92Var.y0.a((TLRPC.TL_messageMediaToDo) obj2, null, null, null, z, i, ((Long) obj).longValue());
                y92Var.d.V(true);
                break;
        }
    }

    @Override // vo3
    public final boolean I() {
        return false;
    }

    @Override // za6
    public final void a(String str) {
        zw1 zw1Var = (zw1) this.b;
        ds0 ds0Var = (ds0) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        String language = on6.D0().y.getLanguage();
        if (str == null || ((str.equals(language) && !str.equals("und")) || au9.j0().contains(str))) {
            ds0Var.setClickable(false);
        } else {
            ds0Var.setOnClickListener(new ii(zw1Var, str, language, charSequence, ds0Var, (byte) 4));
        }
    }

    @Override // i72
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        ta2 ta2Var = (ta2) this.b;
        mm0 mm0Var = (mm0) this.c;
        d42 d42Var = (d42) this.d;
        ky9 ky9Var = ta2Var.N;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        xw9 xw9Var = ky9Var.V3;
        if (xw9Var != null) {
            xw9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) mm0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        xw9 xw9Var2 = ky9Var.V3;
        if (xw9Var2 != null) {
            xw9Var2.h();
        }
        ta2Var.r0(true);
        d42Var.V(true);
        ky9Var.post(new ea2(ta2Var, mm0Var, (byte) 0));
    }

    @Override // ki8
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                oy0 oy0Var = (oy0) obj3;
                m98 m98Var = (m98) obj2;
                String str = (String) obj;
                if (i != 3) {
                    m98Var.dismiss();
                }
                oy0Var.d.H.D(str, ny6.B(i).toLowerCase(Locale.ROOT), false);
                break;
            default:
                m98 m98Var2 = (m98) obj3;
                x42 x42Var = (x42) obj2;
                String str2 = (String) obj;
                if (i != 3) {
                    m98Var2.dismiss();
                }
                x42Var.getWebViewContainer().D(str2, ny6.B(i).toLowerCase(Locale.ROOT), false);
                break;
        }
    }

    @Override // jx2
    public final void d(bk0 bk0Var) {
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
        int i = bk0Var.a;
        sb.append(i == 0 ? "OK" : Integer.valueOf(i));
        sb.append(" ");
        le9.s(bk0Var.c, sb);
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // sm9
    public final boolean f(float f, float f2, int i, final View view) {
        String str;
        final k91 k91Var = (k91) this.b;
        bn9 bn9Var = (bn9) this.c;
        e eVar = (e) this.d;
        aa1 aa1Var = k91Var.f;
        l91 l91Var = (l91) bn9Var.getAdapter();
        final t91 t91Var = (t91) l91Var.e.get(i);
        final byte b = 1;
        if (!(view instanceof r91) && !(view instanceof p0b)) {
            p91 p91Var = aa1Var.J;
            if (p91Var != null) {
                p91Var.e(t91Var.c, t91Var.d, true);
            }
            return true;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(aa1Var.getContext(), null);
        if (view instanceof p0b) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_view_file, on6.M0(2131752623, null), false, null).setOnClickListener(new ii(k91Var, t91Var, l91Var, bn9Var, view, (byte) 2));
            str = null;
        } else {
            final byte b2 = 0;
            if (((r91) view).b.getChildAt(0) instanceof fwa) {
                str = null;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_played, on6.M0(2131746826, null), false, null).setOnClickListener(new View.OnClickListener() { // from class: i91
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b2;
                        View view3 = view;
                        t91 t91Var2 = t91Var;
                        k91 k91Var2 = k91Var;
                        switch (b3) {
                            case 0:
                                k91Var2.f.b(t91Var2.d, (r91) view3);
                                o8 o8Var = k91Var2.a;
                                if (o8Var != null) {
                                    o8Var.d(true);
                                    break;
                                }
                                break;
                            default:
                                k91Var2.f.b(t91Var2.d, (r91) view3);
                                o8 o8Var2 = k91Var2.a;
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
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_view_file, on6.M0(2131752623, null), false, null).setOnClickListener(new View.OnClickListener() { // from class: i91
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b;
                        View view3 = view;
                        t91 t91Var2 = t91Var;
                        k91 k91Var2 = k91Var;
                        switch (b3) {
                            case 0:
                                k91Var2.f.b(t91Var2.d, (r91) view3);
                                o8 o8Var = k91Var2.a;
                                if (o8Var != null) {
                                    o8Var.d(true);
                                    break;
                                }
                                break;
                            default:
                                k91Var2.f.b(t91Var2.d, (r91) view3);
                                o8 o8Var2 = k91Var2.a;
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
        f91 f91Var = t91Var.d;
        if (f91Var.b != 0 && f91Var.g != 0) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_viewintopic, on6.M0(2131743071, str), false, null).setOnClickListener(new b0(k91Var, t91Var, eVar, (byte) 12));
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_select, on6.M0(!aa1Var.h.j.contains(t91Var.d) ? 2131745270 : 2131751417, str), false, null).setOnClickListener(new s(k91Var, t91Var, (byte) 28));
        k91Var.a = ek.N(eVar, actionBarPopupWindow$ActionBarPopupWindowLayout, view, (int) f, (int) f2);
        aa1Var.getRootView().dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        return true;
    }

    @Override // o7
    public final void g(int i) {
        ck ckVar = (ck) this.b;
        boolean[] zArr = (boolean[]) this.c;
        sud sudVar = (sud) this.d;
        if (i == 1) {
            ckVar.B(2147483646, 0, zArr[0]);
            ((jz0) sudVar.b).z0.run();
        }
    }

    @Override // q48
    public final void h(s48 s48Var, int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                ek.g(null, null, 0L, 0L, 0, (s48) obj3, (aj) obj2, (cj) obj);
                break;
            default:
                ek.g(null, null, 0L, 0L, 0, (s48) obj3, (jj) obj2, (kj) obj);
                break;
        }
    }

    @Override // qd0
    public final void i(yd0 yd0Var) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        jw1 jw1Var = (jw1) this.b;
        switch (b) {
            case 15:
                bf2 bf2Var = (bf2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                int ordinal = yd0Var.ordinal();
                if (ordinal == 0) {
                    jw1Var.l(user, false);
                    break;
                } else if (ordinal == 3) {
                    jw1Var.h(bf2Var, user);
                    break;
                } else if (ordinal == 4) {
                    jw1Var.c(user);
                    break;
                } else if (ordinal == 5) {
                    jw1Var.a.Ga(user);
                    break;
                }
                break;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                bf2 bf2Var2 = (bf2) obj;
                int ordinal2 = yd0Var.ordinal();
                if (ordinal2 == 0) {
                    jw1Var.j(chat);
                    break;
                } else if (ordinal2 != 1 && ordinal2 != 2) {
                    if (ordinal2 == 4) {
                        jw1Var.a(chat);
                        break;
                    } else if (ordinal2 == 5) {
                        jw1Var.a.Ea(chat);
                        break;
                    }
                } else {
                    jw1Var.g(bf2Var2, chat, 0, false);
                    break;
                }
                break;
        }
    }

    @Override // nj9
    public final void k(pj9 pj9Var, int i) {
        int i2;
        FrameLayout frameLayout = (FrameLayout) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        int[] iArr = (int[]) this.d;
        if (frameLayout != null) {
            int measuredWidth = frameLayout.getMeasuredWidth();
            int measuredHeight = frameLayout.getMeasuredHeight();
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(pj9Var.getMeasuredWidth(), TLObject.FLAG_30), 0);
            i2 = frameLayout.getMeasuredHeight() + cm.M(8.0f);
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_30));
        } else {
            i2 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], le9.w(52.0f, i2, i), true);
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        switch (this.a) {
            case 5:
                Activity activity = (Activity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                vv0 vv0Var = (vv0) this.d;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    activity.startActivity(intent);
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                zArr[0] = true;
                Boolean bool = Boolean.FALSE;
                vv0Var.a(bool, bool);
                break;
            case 6:
                boolean[] zArr2 = (boolean[]) this.c;
                JsPromptResult jsPromptResult = (JsPromptResult) this.b;
                lz3 lz3Var = (lz3) this.d;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    jsPromptResult.confirm(lz3Var.getText().toString());
                    break;
                }
                break;
            case 8:
                boolean[] zArr3 = (boolean[]) this.c;
                yvc yvcVar = (yvc) this.b;
                ee[] eeVarArr = (ee[]) this.d;
                zArr3[0] = true;
                yvcVar.a(Boolean.FALSE);
                eeVarArr[0].dismiss();
                break;
            case 17:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                ug7 ug7Var = (ug7) this.c;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.d;
                float f = ChatActivityEnterView.j9;
                Activity activity2 = chatActivityEnterView.G3;
                if (activity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) {
                    noa.B(chatActivityEnterView.U).n0(ug7Var, keyboardButtonProto);
                    break;
                } else {
                    activity2.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                    chatActivityEnterView.a4 = ug7Var;
                    chatActivityEnterView.b4 = keyboardButtonProto;
                    break;
                }
            case 20:
                d42 d42Var = (d42) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                int i2 = d42Var.Q2;
                if (tL_attachMenuBot == null) {
                    l47.d0(i2).P1(user.id);
                    break;
                } else {
                    TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                    tL_messages_toggleBotInAttachMenu.bot = ep7.s1(i2).q1(user);
                    tL_messages_toggleBotInAttachMenu.enabled = false;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_messages_toggleBotInAttachMenu, new lm(d42Var, tL_attachMenuBot, (byte) 19), 66);
                    break;
                }
            case 22:
                w62 w62Var = (w62) this.b;
                u62 u62Var = (u62) this.c;
                gk2 gk2Var = (gk2) this.d;
                TextView textView = w62Var.m0;
                if (u62Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim = u62Var.getText().toString().trim();
                    w62Var.H0 = TextUtils.isEmpty(trim) ? null : trim;
                    w62Var.I0 = !gk2Var.b();
                    if (TextUtils.isEmpty(w62Var.H0)) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(w62Var.H0);
                        textView.setVisibility(0);
                    }
                    w62Var.y0();
                    eeVar.dismiss();
                    w62Var.m0();
                    break;
                } else {
                    int i3 = -w62Var.K0;
                    w62Var.K0 = i3;
                    cm.D3(i3, u62Var, null);
                    break;
                }
            case 25:
                y92 y92Var = (y92) this.b;
                View view = (View) this.c;
                nx8 nx8Var = (nx8) this.d;
                view.setTag(null);
                y92Var.l0(view, nx8Var, false);
                break;
            case 27:
                uc2 uc2Var = (uc2) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                View view2 = (View) this.d;
                xc2 xc2Var = uc2Var.a.m3;
                if (tL_username.editable) {
                    if (xc2Var.v0 == null) {
                        xc2Var.v0 = Boolean.valueOf(tL_username.active);
                    }
                    tL_username.active = !tL_username.active;
                } else {
                    TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername = new TLRPC.TL_channels_toggleUsername();
                    TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                    TLRPC.Chat chat = xc2Var.b0;
                    tL_inputChannel.channel_id = chat.id;
                    tL_inputChannel.access_hash = chat.access_hash;
                    tL_channels_toggleUsername.channel = tL_inputChannel;
                    tL_channels_toggleUsername.username = tL_username.username;
                    boolean z = tL_username.active;
                    tL_channels_toggleUsername.active = !z;
                    xc2Var.getConnectionsManager().sendRequest(tL_channels_toggleUsername, new al1((Object) uc2Var, (Object) tL_channels_toggleUsername, (Object) tL_username, z, (byte) 2));
                    xc2Var.T.add(tL_username.username);
                    ((yg1) view2).setLoading(true);
                }
                xc2Var.i0();
                break;
            default:
                sd2 sd2Var = (sd2) this.b;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.c;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.d;
                if (chatFull.hidden_prehistory) {
                    sd2Var.getMessagesController().q5(chat2.id, false);
                }
                sd2Var.k0(chat2, null);
                break;
        }
    }

    @Override // mm9
    public final int run() {
        e eVar = (e) this.b;
        String str = (String) this.c;
        bn9 bn9Var = (bn9) this.d;
        int i = -1;
        try {
            Field declaredField = eVar.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            ug6 ug6Var = (ug6) bn9Var.getLayoutManager();
            i = declaredField.getInt(eVar);
            ug6Var.g1(i, cm.M(60.0f));
            declaredField.setAccessible(false);
            return i;
        } catch (Throwable unused) {
            return i;
        }
    }

    @Override // vo3
    public final boolean t(bp3 bp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, lic licVar) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
        ug7 ug7Var = (ug7) this.c;
        TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) this.d;
        float f = ChatActivityEnterView.j9;
        zw1 zw1Var = chatActivityEnterView.H3;
        TLRPC.Message message = ug7Var.k;
        long j = message.from_id.user_id;
        long j2 = message.via_bot_id;
        if (j2 != 0) {
            j = j2;
        }
        TLRPC.User X1 = ep7.s1(chatActivityEnterView.V.a).X1(Long.valueOf(j));
        if (X1 == null) {
            bp3Var.finishFragment();
            return true;
        }
        long j3 = ((rr7) arrayList.get(0)).a;
        l47.d0(chatActivityEnterView.U).U1(j3, 0L, "@" + muc.p(X1) + " " + tL_inlineButtonTypeSwitchInline.query, null, null, null, null, 0L, true, false, null);
        if (j3 == chatActivityEnterView.I3) {
            bp3Var.finishFragment();
            return true;
        }
        if (gl3.B(j3)) {
            bp3Var.finishFragment();
            return true;
        }
        Bundle bundle = new Bundle();
        if (gl3.D(j3)) {
            bundle.putLong("user_id", j3);
        } else {
            bundle.putLong("chat_id", -j3);
        }
        if (ep7.s1(chatActivityEnterView.V.a).C(bundle, bp3Var, null, null)) {
            if (!zw1Var.presentFragment(new zw1(bundle), true)) {
                bp3Var.finishFragment();
                return true;
            }
            if (!cm.R1()) {
                zw1Var.removeSelfFromStack();
            }
        }
        return true;
    }

    @Override // vo3
    public final boolean v(bp3 bp3Var) {
        return false;
    }

    public /* synthetic */ df(boolean[] zArr, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = zArr;
        this.b = obj;
        this.d = obj2;
    }

    @Override // sm9
    public final void e() {
    }

    @Override // sm9
    public final void j(float f) {
    }

    @Override // mr7
    public final void run(long j) {
        ((ah2) this.b).r0((TLRPC.TL_inputCheckPasswordSRP) this.c, (TwoStepVerificationActivity) this.d, j);
    }
}
