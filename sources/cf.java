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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf implements o7, zx7, se9, tv2, vd, ua8, ye9, w46, bk, tb9, ed0, vl3, j62, gl7 {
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
    public final void A(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                ((kw1) obj3).x9((ka7) obj2, (pa7) obj, i, i2);
                break;
            case 12:
                kw1 kw1Var = (kw1) obj3;
                kw1Var.getClass();
                kw1Var.zb((TLRPC.BotInlineResult) obj2, z, i, ((Long) obj).longValue());
                break;
            case 13:
                kw1 kw1Var2 = (kw1) obj3;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                pa7 pa7Var = (pa7) obj;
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
                    if (pa7Var != null && pa7Var.k != null) {
                        kw1Var2.getMessagesController().e(pa7Var, suggestedPost2);
                        break;
                    }
                }
                break;
            case 23:
                l62 l62Var = (l62) obj3;
                l62Var.F0.b((TLRPC.TL_messageMediaGeo) obj2, l62Var.G0, z, i, ((Long) obj).longValue());
                l62Var.d.W(true);
                break;
            default:
                x82 x82Var = (x82) obj3;
                x82Var.v0.c((TLRPC.TL_messageMediaToDo) obj2, null, null, null, z, i, ((Long) obj).longValue());
                x82Var.d.W(true);
                break;
        }
    }

    @Override // vl3
    public final boolean G() {
        return false;
    }

    @Override // w46
    public final void a(String str) {
        kw1 kw1Var = (kw1) this.b;
        mr0 mr0Var = (mr0) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        String language = kh6.D0().y.getLanguage();
        if (str == null || ((str.equals(language) && !str.equals("und")) || am9.c0().contains(str))) {
            mr0Var.setClickable(false);
        } else {
            mr0Var.setOnClickListener(new hi(kw1Var, str, language, charSequence, mr0Var, (byte) 4));
        }
    }

    @Override // j62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        s92 s92Var = (s92) this.b;
        vl0 vl0Var = (vl0) this.c;
        f32 f32Var = (f32) this.d;
        jq9 jq9Var = s92Var.K;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        wo9 wo9Var = jq9Var.S3;
        if (wo9Var != null) {
            wo9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) vl0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        wo9 wo9Var2 = jq9Var.S3;
        if (wo9Var2 != null) {
            wo9Var2.h();
        }
        s92Var.r0(true);
        f32Var.W(true);
        jq9Var.post(new d92(s92Var, vl0Var, (byte) 0));
    }

    @Override // ye9
    public final boolean c(float f, float f2, int i, final View view) {
        String str;
        final q81 q81Var = (q81) this.b;
        hf9 hf9Var = (hf9) this.c;
        e eVar = (e) this.d;
        g91 g91Var = q81Var.f;
        r81 r81Var = (r81) hf9Var.getAdapter();
        final z81 z81Var = (z81) r81Var.e.get(i);
        final byte b = 1;
        if (!(view instanceof x81) && !(view instanceof ora)) {
            v81 v81Var = g91Var.G;
            if (v81Var != null) {
                v81Var.k(z81Var.c, z81Var.d, true);
            }
            return true;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(g91Var.getContext(), null);
        if (view instanceof ora) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_view_file, kh6.M0(2131752622, null), false, null).setOnClickListener(new hi(q81Var, z81Var, r81Var, hf9Var, view, (byte) 2));
            str = null;
        } else {
            final byte b2 = 0;
            if (((x81) view).b.getChildAt(0) instanceof yma) {
                str = null;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_played, kh6.M0(2131746886, null), false, null).setOnClickListener(new View.OnClickListener() { // from class: o81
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
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_view_file, kh6.M0(2131752622, null), false, null).setOnClickListener(new View.OnClickListener() { // from class: o81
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
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_viewintopic, kh6.M0(2131743137, str), false, null).setOnClickListener(new c0(q81Var, z81Var, eVar, (byte) 12));
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_select, kh6.M0(!g91Var.h.j.contains(z81Var.d) ? 2131745336 : 2131751416, str), false, null).setOnClickListener(new t(q81Var, z81Var, (byte) 28));
        q81Var.a = dk.N(eVar, actionBarPopupWindow$ActionBarPopupWindowLayout, view, (int) f, (int) f2);
        g91Var.getRootView().dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        return true;
    }

    @Override // ua8
    public final void d(int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                ay0 ay0Var = (ay0) obj3;
                d28 d28Var = (d28) obj2;
                String str = (String) obj;
                if (i != 3) {
                    d28Var.dismiss();
                }
                ay0Var.d.E.D(str, j07.C(i).toLowerCase(Locale.ROOT), false);
                break;
            default:
                d28 d28Var2 = (d28) obj3;
                a42 a42Var = (a42) obj2;
                String str2 = (String) obj;
                if (i != 3) {
                    d28Var2.dismiss();
                }
                a42Var.getWebViewContainer().D(str2, j07.C(i).toLowerCase(Locale.ROOT), false);
                break;
        }
    }

    @Override // tv2
    public final void e(pj0 pj0Var) {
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
        op9.s(pj0Var.c, sb);
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // tb9
    public final void f(vb9 vb9Var, int i) {
        int i2;
        FrameLayout frameLayout = (FrameLayout) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        int[] iArr = (int[]) this.d;
        if (frameLayout != null) {
            int measuredWidth = frameLayout.getMeasuredWidth();
            int measuredHeight = frameLayout.getMeasuredHeight();
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(vb9Var.getMeasuredWidth(), TLObject.FLAG_30), 0);
            i2 = frameLayout.getMeasuredHeight() + bm.M(8.0f);
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_30));
        } else {
            i2 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], op9.w(52.0f, i2, i), true);
    }

    @Override // ed0
    public final void h(md0 md0Var) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        uv1 uv1Var = (uv1) this.b;
        switch (b) {
            case 15:
                vd2 vd2Var = (vd2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                int ordinal = md0Var.ordinal();
                if (ordinal == 0) {
                    uv1Var.n(user, false);
                    break;
                } else if (ordinal == 3) {
                    uv1Var.j(vd2Var, user);
                    break;
                } else if (ordinal == 4) {
                    uv1Var.c(user);
                    break;
                } else if (ordinal == 5) {
                    uv1Var.a.Ca(user);
                    break;
                }
                break;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                vd2 vd2Var2 = (vd2) obj;
                int ordinal2 = md0Var.ordinal();
                if (ordinal2 == 0) {
                    uv1Var.l(chat);
                    break;
                } else if (ordinal2 != 1 && ordinal2 != 2) {
                    if (ordinal2 == 4) {
                        uv1Var.a(chat);
                        break;
                    } else if (ordinal2 == 5) {
                        uv1Var.a.Aa(chat);
                        break;
                    }
                } else {
                    uv1Var.i(vd2Var2, chat, 0, false);
                    break;
                }
                break;
        }
    }

    @Override // zx7
    public final void i(by7 by7Var, int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                dk.g(null, null, 0L, 0L, 0, (by7) obj3, (zi) obj2, (bj) obj);
                break;
            default:
                dk.g(null, null, 0L, 0L, 0, (by7) obj3, (ij) obj2, (jj) obj);
                break;
        }
    }

    @Override // o7
    public final void k(int i) {
        bk bkVar = (bk) this.b;
        boolean[] zArr = (boolean[]) this.c;
        oo6 oo6Var = (oo6) this.d;
        if (i == 1) {
            bkVar.A(2147483646, 0, zArr[0]);
            ((vy0) oo6Var.a).w0.run();
        }
    }

    @Override // vd
    public final void m(de deVar, int i) {
        switch (this.a) {
            case 5:
                Activity activity = (Activity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                hv0 hv0Var = (hv0) this.d;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    activity.startActivity(intent);
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                zArr[0] = true;
                Boolean bool = Boolean.FALSE;
                hv0Var.a(bool, bool);
                break;
            case 6:
                boolean[] zArr2 = (boolean[]) this.c;
                JsPromptResult jsPromptResult = (JsPromptResult) this.b;
                jw3 jw3Var = (jw3) this.d;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    jsPromptResult.confirm(jw3Var.getText().toString());
                    break;
                }
                break;
            case 8:
                boolean[] zArr3 = (boolean[]) this.c;
                glc glcVar = (glc) this.b;
                de[] deVarArr = (de[]) this.d;
                zArr3[0] = true;
                glcVar.a(Boolean.FALSE);
                deVarArr[0].dismiss();
                break;
            case 17:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                pa7 pa7Var = (pa7) this.c;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.d;
                int i2 = ChatActivityEnterView.W7;
                Activity activity2 = chatActivityEnterView.D3;
                if (activity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) {
                    qfa.B(chatActivityEnterView.R).n0(pa7Var, keyboardButtonProto);
                    break;
                } else {
                    activity2.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                    chatActivityEnterView.X3 = pa7Var;
                    chatActivityEnterView.Y3 = keyboardButtonProto;
                    break;
                }
            case 20:
                f32 f32Var = (f32) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                int i3 = f32Var.N2;
                if (tL_attachMenuBot == null) {
                    dy6.d0(i3).P1(user.id);
                    break;
                } else {
                    TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                    tL_messages_toggleBotInAttachMenu.bot = xi7.s1(i3).q1(user);
                    tL_messages_toggleBotInAttachMenu.enabled = false;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_toggleBotInAttachMenu, new km(f32Var, tL_attachMenuBot, (byte) 19), 66);
                    break;
                }
            case 22:
                y52 y52Var = (y52) this.b;
                w52 w52Var = (w52) this.c;
                ri2 ri2Var = (ri2) this.d;
                TextView textView = y52Var.j0;
                if (w52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim = w52Var.getText().toString().trim();
                    y52Var.E0 = TextUtils.isEmpty(trim) ? null : trim;
                    y52Var.F0 = !ri2Var.b();
                    if (TextUtils.isEmpty(y52Var.E0)) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(y52Var.E0);
                        textView.setVisibility(0);
                    }
                    y52Var.y0();
                    deVar.dismiss();
                    y52Var.m0();
                    break;
                } else {
                    int i4 = -y52Var.H0;
                    y52Var.H0 = i4;
                    bm.D3(i4, w52Var, null);
                    break;
                }
            case 25:
                x82 x82Var = (x82) this.b;
                View view = (View) this.c;
                aq8 aq8Var = (aq8) this.d;
                view.setTag(null);
                x82Var.l0(view, aq8Var, false);
                break;
            case 27:
                qb2 qb2Var = (qb2) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                View view2 = (View) this.d;
                tb2 tb2Var = qb2Var.a.j3;
                if (tL_username.editable) {
                    if (tb2Var.s0 == null) {
                        tb2Var.s0 = Boolean.valueOf(tL_username.active);
                    }
                    tL_username.active = !tL_username.active;
                } else {
                    TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername = new TLRPC.TL_channels_toggleUsername();
                    TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                    TLRPC.Chat chat = tb2Var.Y;
                    tL_inputChannel.channel_id = chat.id;
                    tL_inputChannel.access_hash = chat.access_hash;
                    tL_channels_toggleUsername.channel = tL_inputChannel;
                    tL_channels_toggleUsername.username = tL_username.username;
                    boolean z = tL_username.active;
                    tL_channels_toggleUsername.active = !z;
                    tb2Var.getConnectionsManager().sendRequest(tL_channels_toggleUsername, new ek1((Object) qb2Var, (Object) tL_channels_toggleUsername, (Object) tL_username, z, (byte) 2));
                    tb2Var.Q.add(tL_username.username);
                    ((cg1) view2).setLoading(true);
                }
                tb2Var.b0();
                break;
            default:
                mc2 mc2Var = (mc2) this.b;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.c;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.d;
                if (chatFull.hidden_prehistory) {
                    mc2Var.getMessagesController().q5(chat2.id, false);
                }
                mc2Var.d0(chat2, null);
                break;
        }
    }

    @Override // vl3
    public final boolean r(bm3 bm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, f8c f8cVar) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
        pa7 pa7Var = (pa7) this.c;
        TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) this.d;
        int i3 = ChatActivityEnterView.W7;
        kw1 kw1Var = chatActivityEnterView.E3;
        TLRPC.Message message = pa7Var.k;
        long j = message.from_id.user_id;
        long j2 = message.via_bot_id;
        if (j2 != 0) {
            j = j2;
        }
        TLRPC.User X1 = xi7.s1(chatActivityEnterView.S.a).X1(Long.valueOf(j));
        if (X1 == null) {
            bm3Var.finishFragment();
            return true;
        }
        long j3 = ((ll7) arrayList.get(0)).a;
        dy6.d0(chatActivityEnterView.R).U1(j3, 0L, "@" + bkc.p(X1) + " " + tL_inlineButtonTypeSwitchInline.query, null, null, null, null, 0L, true, false, null);
        if (j3 == chatActivityEnterView.F3) {
            bm3Var.finishFragment();
            return true;
        }
        if (gi3.B(j3)) {
            bm3Var.finishFragment();
            return true;
        }
        Bundle bundle = new Bundle();
        if (gi3.D(j3)) {
            bundle.putLong("user_id", j3);
        } else {
            bundle.putLong("chat_id", -j3);
        }
        if (xi7.s1(chatActivityEnterView.S.a).C(bundle, bm3Var, null, null)) {
            if (!kw1Var.presentFragment(new kw1(bundle), true)) {
                bm3Var.finishFragment();
                return true;
            }
            if (!bm.R1()) {
                kw1Var.removeSelfFromStack();
            }
        }
        return true;
    }

    @Override // se9
    public final int run() {
        e eVar = (e) this.b;
        String str = (String) this.c;
        hf9 hf9Var = (hf9) this.d;
        int i = -1;
        try {
            Field declaredField = eVar.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            ra6 ra6Var = (ra6) hf9Var.getLayoutManager();
            i = declaredField.getInt(eVar);
            ra6Var.g1(i, bm.M(60.0f));
            declaredField.setAccessible(false);
            return i;
        } catch (Throwable unused) {
            return i;
        }
    }

    @Override // vl3
    public final boolean u(bm3 bm3Var) {
        return false;
    }

    public /* synthetic */ cf(boolean[] zArr, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = zArr;
        this.b = obj;
        this.d = obj2;
    }

    @Override // ye9
    public final void j() {
    }

    @Override // ye9
    public final void o(float f) {
    }

    @Override // gl7
    public final void run(long j) {
        ((pf2) this.b).k0((TLRPC.TL_inputCheckPasswordSRP) this.c, (TwoStepVerificationActivity) this.d, j);
    }
}
