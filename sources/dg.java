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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dg implements o7, a68, zn9, ey2, ve, sj8, fo9, zb6, bl, bl9, oe0, tp3, y72, us7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dg(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                ((rx1) obj3).I9((qh7) obj2, (vh7) obj, i, i2);
                break;
            case 12:
                rx1 rx1Var = (rx1) obj3;
                rx1Var.getClass();
                rx1Var.Kb((TLRPC.BotInlineResult) obj2, z, i, ((Long) obj).longValue());
                break;
            case 13:
                rx1 rx1Var2 = (rx1) obj3;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                vh7 vh7Var = (vh7) obj;
                if (z) {
                    hl m = hl.m(suggestedPost != null ? suggestedPost.price : null);
                    long j = i;
                    TLRPC.SuggestedPost suggestedPost2 = new TLRPC.SuggestedPost();
                    if (m != null && !m.l()) {
                        suggestedPost2.price = m.q();
                    }
                    if (j > 0) {
                        suggestedPost2.schedule_date = (int) j;
                        suggestedPost2.flags |= 1;
                    }
                    if (vh7Var != null && vh7Var.k != null) {
                        rx1Var2.getMessagesController().e(vh7Var, suggestedPost2);
                        break;
                    }
                }
                break;
            case 23:
                a82 a82Var = (a82) obj3;
                a82Var.I0.b((TLRPC.TL_messageMediaGeo) obj2, a82Var.J0, z, i, ((Long) obj).longValue());
                a82Var.d.V(true);
                break;
            default:
                oa2 oa2Var = (oa2) obj3;
                oa2Var.y0.h((TLRPC.TL_messageMediaToDo) obj2, null, null, null, z, i, ((Long) obj).longValue());
                oa2Var.d.V(true);
                break;
        }
    }

    @Override // tp3
    public final boolean I() {
        return false;
    }

    @Override // zb6
    public final void a(String str) {
        rx1 rx1Var = (rx1) this.b;
        ys0 ys0Var = (ys0) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        String language = qo6.D0().y.getLanguage();
        if (str == null || ((str.equals(language) && !str.equals("und")) || mv9.k0().contains(str))) {
            ys0Var.setClickable(false);
        } else {
            ys0Var.setOnClickListener(new hj(rx1Var, str, language, charSequence, ys0Var, (byte) 4));
        }
    }

    @Override // y72
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        ib2 ib2Var = (ib2) this.b;
        jn0 jn0Var = (jn0) this.c;
        t42 t42Var = (t42) this.d;
        uz9 uz9Var = ib2Var.N;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        iy9 iy9Var = uz9Var.U3;
        if (iy9Var != null) {
            iy9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) jn0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        iy9 iy9Var2 = uz9Var.U3;
        if (iy9Var2 != null) {
            iy9Var2.h();
        }
        ib2Var.s0(true);
        t42Var.V(true);
        uz9Var.post(new ua2(ib2Var, jn0Var, (byte) 0));
    }

    @Override // sj8
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                iz0 iz0Var = (iz0) obj3;
                xa8 xa8Var = (xa8) obj2;
                String str = (String) obj;
                if (i != 3) {
                    xa8Var.dismiss();
                }
                iz0Var.d.H.D(str, qz6.B(i).toLowerCase(Locale.ROOT), false);
                break;
            default:
                xa8 xa8Var2 = (xa8) obj3;
                n52 n52Var = (n52) obj2;
                String str2 = (String) obj;
                if (i != 3) {
                    xa8Var2.dismiss();
                }
                n52Var.getWebViewContainer().D(str2, qz6.B(i).toLowerCase(Locale.ROOT), false);
                break;
        }
    }

    @Override // fo9
    public final boolean d(float f, float f2, int i, final View view) {
        String str;
        final fa1 fa1Var = (fa1) this.b;
        oo9 oo9Var = (oo9) this.c;
        e eVar = (e) this.d;
        ua1 ua1Var = fa1Var.f;
        ga1 ga1Var = (ga1) oo9Var.getAdapter();
        final na1 na1Var = (na1) ga1Var.e.get(i);
        final byte b = 1;
        if (!(view instanceof la1) && !(view instanceof v1b)) {
            ja1 ja1Var = ua1Var.J;
            if (ja1Var != null) {
                ja1Var.f(na1Var.c, na1Var.d, true);
            }
            return true;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ua1Var.getContext(), null);
        if (view instanceof v1b) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_view_file, qo6.M0(2131752591, null), false, null).setOnClickListener(new hj(fa1Var, na1Var, ga1Var, oo9Var, view, (byte) 2));
            str = null;
        } else {
            final byte b2 = 0;
            if (((la1) view).b.getChildAt(0) instanceof nxa) {
                str = null;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_played, qo6.M0(2131746784, null), false, null).setOnClickListener(new View.OnClickListener() { // from class: da1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b2;
                        View view3 = view;
                        na1 na1Var2 = na1Var;
                        fa1 fa1Var2 = fa1Var;
                        switch (b3) {
                            case 0:
                                fa1Var2.f.b(na1Var2.d, (la1) view3);
                                o8 o8Var = fa1Var2.a;
                                if (o8Var != null) {
                                    o8Var.d(true);
                                    break;
                                }
                                break;
                            default:
                                fa1Var2.f.b(na1Var2.d, (la1) view3);
                                o8 o8Var2 = fa1Var2.a;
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
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_view_file, qo6.M0(2131752591, null), false, null).setOnClickListener(new View.OnClickListener() { // from class: da1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b;
                        View view3 = view;
                        na1 na1Var2 = na1Var;
                        fa1 fa1Var2 = fa1Var;
                        switch (b3) {
                            case 0:
                                fa1Var2.f.b(na1Var2.d, (la1) view3);
                                o8 o8Var = fa1Var2.a;
                                if (o8Var != null) {
                                    o8Var.d(true);
                                    break;
                                }
                                break;
                            default:
                                fa1Var2.f.b(na1Var2.d, (la1) view3);
                                o8 o8Var2 = fa1Var2.a;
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
        aa1 aa1Var = na1Var.d;
        if (aa1Var.b != 0 && aa1Var.g != 0) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_viewintopic, qo6.M0(2131742998, str), false, null).setOnClickListener(new b0(fa1Var, na1Var, eVar, (byte) 12));
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_select, qo6.M0(!ua1Var.h.j.contains(na1Var.d) ? 2131745228 : 2131751381, str), false, null).setOnClickListener(new s(fa1Var, na1Var, (byte) 28));
        fa1Var.a = dl.N(eVar, actionBarPopupWindow$ActionBarPopupWindowLayout, view, (int) f, (int) f2);
        ua1Var.getRootView().dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        return true;
    }

    @Override // ey2
    public final void e(yk0 yk0Var) {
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
        int i = yk0Var.a;
        sb.append(i == 0 ? "OK" : Integer.valueOf(i));
        sb.append(" ");
        de9.r(yk0Var.c, sb);
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // a68
    public final void f(c68 c68Var, int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                dl.g(null, null, 0L, 0L, 0, (c68) obj3, (zj) obj2, (bk) obj);
                break;
            default:
                dl.g(null, null, 0L, 0L, 0, (c68) obj3, (ik) obj2, (jk) obj);
                break;
        }
    }

    @Override // oe0
    public final void h(we0 we0Var) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        bx1 bx1Var = (bx1) this.b;
        switch (b) {
            case 15:
                wf2 wf2Var = (wf2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                int ordinal = we0Var.ordinal();
                if (ordinal == 0) {
                    bx1Var.l(user, false);
                    break;
                } else if (ordinal == 3) {
                    bx1Var.h(wf2Var, user);
                    break;
                } else if (ordinal == 4) {
                    bx1Var.c(user);
                    break;
                } else if (ordinal == 5) {
                    bx1Var.a.Na(user);
                    break;
                }
                break;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                wf2 wf2Var2 = (wf2) obj;
                int ordinal2 = we0Var.ordinal();
                if (ordinal2 == 0) {
                    bx1Var.k(chat);
                    break;
                } else if (ordinal2 != 1 && ordinal2 != 2) {
                    if (ordinal2 == 4) {
                        bx1Var.a(chat);
                        break;
                    } else if (ordinal2 == 5) {
                        bx1Var.a.La(chat);
                        break;
                    }
                } else {
                    bx1Var.g(wf2Var2, chat, 0, false);
                    break;
                }
                break;
        }
    }

    @Override // bl9
    public final void i(dl9 dl9Var, int i) {
        int i2;
        FrameLayout frameLayout = (FrameLayout) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        int[] iArr = (int[]) this.d;
        if (frameLayout != null) {
            int measuredWidth = frameLayout.getMeasuredWidth();
            int measuredHeight = frameLayout.getMeasuredHeight();
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(dl9Var.getMeasuredWidth(), TLObject.FLAG_30), 0);
            i2 = frameLayout.getMeasuredHeight() + an.M(8.0f);
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_30));
        } else {
            i2 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], de9.v(52.0f, i2, i), true);
    }

    @Override // o7
    public final void l(int i) {
        bl blVar = (bl) this.b;
        boolean[] zArr = (boolean[]) this.c;
        mgf mgfVar = (mgf) this.d;
        if (i == 1) {
            blVar.D(2147483646, 0, zArr[0]);
            ((d01) mgfVar.b).z0.run();
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        switch (this.a) {
            case 5:
                Activity activity = (Activity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                pw0 pw0Var = (pw0) this.d;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    activity.startActivity(intent);
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                zArr[0] = true;
                Boolean bool = Boolean.FALSE;
                pw0Var.a(bool, bool);
                break;
            case 6:
                boolean[] zArr2 = (boolean[]) this.c;
                JsPromptResult jsPromptResult = (JsPromptResult) this.b;
                o04 o04Var = (o04) this.d;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    jsPromptResult.confirm(o04Var.getText().toString());
                    break;
                }
                break;
            case 8:
                boolean[] zArr3 = (boolean[]) this.c;
                qhe qheVar = (qhe) this.b;
                df[] dfVarArr = (df[]) this.d;
                zArr3[0] = true;
                qheVar.a(Boolean.FALSE);
                dfVarArr[0].dismiss();
                break;
            case 17:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                vh7 vh7Var = (vh7) this.c;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.d;
                float f = ChatActivityEnterView.s9;
                Activity activity2 = chatActivityEnterView.G3;
                if (activity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) {
                    wpa.B(chatActivityEnterView.U).n0(vh7Var, keyboardButtonProto);
                    break;
                } else {
                    activity2.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                    chatActivityEnterView.a4 = vh7Var;
                    chatActivityEnterView.b4 = keyboardButtonProto;
                    break;
                }
            case 20:
                t42 t42Var = (t42) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                int i2 = t42Var.Q2;
                if (tL_attachMenuBot == null) {
                    q57.e0(i2).Q1(user.id);
                    break;
                } else {
                    tbd tbdVar = new tbd();
                    tbdVar.bot = kq7.w1(i2).u1(user);
                    tbdVar.enabled = false;
                    ConnectionsManager.getInstance(i2).sendRequest(tbdVar, new jn(t42Var, tL_attachMenuBot, (byte) 19), 66);
                    break;
                }
            case 22:
                m72 m72Var = (m72) this.b;
                k72 k72Var = (k72) this.c;
                al2 al2Var = (al2) this.d;
                TextView textView = m72Var.m0;
                if (k72Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim = k72Var.getText().toString().trim();
                    m72Var.H0 = TextUtils.isEmpty(trim) ? null : trim;
                    m72Var.I0 = !al2Var.b();
                    if (TextUtils.isEmpty(m72Var.H0)) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(m72Var.H0);
                        textView.setVisibility(0);
                    }
                    m72Var.z0();
                    dfVar.dismiss();
                    m72Var.n0();
                    break;
                } else {
                    int i3 = -m72Var.K0;
                    m72Var.K0 = i3;
                    an.F3(i3, k72Var, null);
                    break;
                }
            case 25:
                oa2 oa2Var = (oa2) this.b;
                View view = (View) this.c;
                vy8 vy8Var = (vy8) this.d;
                view.setTag(null);
                oa2Var.m0(view, vy8Var, false);
                break;
            case 27:
                od2 od2Var = (od2) this.b;
                cgc cgcVar = (cgc) this.c;
                View view2 = (View) this.d;
                qd2 qd2Var = od2Var.a.l3;
                if (cgcVar.editable) {
                    if (qd2Var.w0 == null) {
                        qd2Var.w0 = Boolean.valueOf(cgcVar.active);
                    }
                    cgcVar.active = !cgcVar.active;
                } else {
                    wzc wzcVar = new wzc();
                    TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                    TLRPC.Chat chat = qd2Var.b0;
                    tL_inputChannel.channel_id = chat.id;
                    tL_inputChannel.access_hash = chat.access_hash;
                    wzcVar.channel = tL_inputChannel;
                    wzcVar.username = cgcVar.username;
                    boolean z = cgcVar.active;
                    wzcVar.active = !z;
                    qd2Var.getConnectionsManager().sendRequest(wzcVar, new tl1((Object) od2Var, (Object) wzcVar, (Object) cgcVar, z, (byte) 2));
                    qd2Var.T.add(cgcVar.username);
                    ((qh1) view2).setLoading(true);
                }
                qd2Var.j0();
                break;
            default:
                le2 le2Var = (le2) this.b;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.c;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.d;
                if (chatFull.hidden_prehistory) {
                    le2Var.getMessagesController().w5(chat2.id, false);
                }
                le2Var.l0(chat2, null);
                break;
        }
    }

    @Override // zn9
    public final int run() {
        e eVar = (e) this.b;
        String str = (String) this.c;
        oo9 oo9Var = (oo9) this.d;
        int i = -1;
        try {
            Field declaredField = eVar.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            xh6 xh6Var = (xh6) oo9Var.getLayoutManager();
            i = declaredField.getInt(eVar);
            xh6Var.g1(i, an.M(60.0f));
            declaredField.setAccessible(false);
            return i;
        } catch (Throwable unused) {
            return i;
        }
    }

    @Override // tp3
    public final boolean s(zp3 zp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u3e u3eVar) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
        vh7 vh7Var = (vh7) this.c;
        TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) this.d;
        float f = ChatActivityEnterView.s9;
        rx1 rx1Var = chatActivityEnterView.H3;
        TLRPC.Message message = vh7Var.k;
        long j = message.from_id.user_id;
        long j2 = message.via_bot_id;
        if (j2 != 0) {
            j = j2;
        }
        TLRPC.User b2 = kq7.w1(chatActivityEnterView.V.a).b2(Long.valueOf(j));
        if (b2 == null) {
            zp3Var.finishFragment();
            return true;
        }
        long j3 = ((zs7) arrayList.get(0)).a;
        q57.e0(chatActivityEnterView.U).V1(j3, 0L, "@" + zfe.p(b2) + " " + tL_inlineButtonTypeSwitchInline.query, null, null, null, null, 0L, true, false, null);
        if (j3 == chatActivityEnterView.I3) {
            zp3Var.finishFragment();
            return true;
        }
        if (dm3.B(j3)) {
            zp3Var.finishFragment();
            return true;
        }
        Bundle bundle = new Bundle();
        if (dm3.D(j3)) {
            bundle.putLong("user_id", j3);
        } else {
            bundle.putLong("chat_id", -j3);
        }
        if (kq7.w1(chatActivityEnterView.V.a).C(bundle, zp3Var, null, null)) {
            if (!rx1Var.presentFragment(new rx1(bundle), true)) {
                zp3Var.finishFragment();
                return true;
            }
            if (!an.S1()) {
                rx1Var.removeSelfFromStack();
            }
        }
        return true;
    }

    @Override // tp3
    public final boolean w(zp3 zp3Var) {
        return false;
    }

    public /* synthetic */ dg(boolean[] zArr, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = zArr;
        this.b = obj;
        this.d = obj2;
    }

    @Override // fo9
    public final void g() {
    }

    @Override // fo9
    public final void j(float f) {
    }

    @Override // us7
    public final void run(long j) {
        ((uh2) this.b).s0((d4c) this.c, (TwoStepVerificationActivity) this.d, j);
    }
}
