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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dg implements o7, m58, an9, dy2, ve, qi8, gn9, xb6, bl, ck9, oe0, sp3, x72, gs7 {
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
                ((qx1) obj3).I9((ch7) obj2, (hh7) obj, i, i2);
                break;
            case 12:
                qx1 qx1Var = (qx1) obj3;
                qx1Var.getClass();
                qx1Var.Kb((TLRPC.BotInlineResult) obj2, z, i, ((Long) obj).longValue());
                break;
            case 13:
                qx1 qx1Var2 = (qx1) obj3;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                hh7 hh7Var = (hh7) obj;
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
                    if (hh7Var != null && hh7Var.k != null) {
                        qx1Var2.getMessagesController().e(hh7Var, suggestedPost2);
                        break;
                    }
                }
                break;
            case 23:
                z72 z72Var = (z72) obj3;
                z72Var.I0.b((TLRPC.TL_messageMediaGeo) obj2, z72Var.J0, z, i, ((Long) obj).longValue());
                z72Var.d.V(true);
                break;
            default:
                na2 na2Var = (na2) obj3;
                na2Var.y0.c((TLRPC.TL_messageMediaToDo) obj2, null, null, null, z, i, ((Long) obj).longValue());
                na2Var.d.V(true);
                break;
        }
    }

    @Override // sp3
    public final boolean I() {
        return false;
    }

    @Override // xb6
    public final void a(String str) {
        qx1 qx1Var = (qx1) this.b;
        ys0 ys0Var = (ys0) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        String language = oo6.D0().y.getLanguage();
        if (str == null || ((str.equals(language) && !str.equals("und")) || nu9.k0().contains(str))) {
            ys0Var.setClickable(false);
        } else {
            ys0Var.setOnClickListener(new hj(qx1Var, str, language, charSequence, ys0Var, (byte) 4));
        }
    }

    @Override // x72
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        hb2 hb2Var = (hb2) this.b;
        jn0 jn0Var = (jn0) this.c;
        s42 s42Var = (s42) this.d;
        uy9 uy9Var = hb2Var.N;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        jx9 jx9Var = uy9Var.U3;
        if (jx9Var != null) {
            jx9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) jn0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        jx9 jx9Var2 = uy9Var.U3;
        if (jx9Var2 != null) {
            jx9Var2.h();
        }
        hb2Var.s0(true);
        s42Var.V(true);
        uy9Var.post(new ta2(hb2Var, jn0Var, (byte) 0));
    }

    @Override // qi8
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                iz0 iz0Var = (iz0) obj3;
                z98 z98Var = (z98) obj2;
                String str = (String) obj;
                if (i != 3) {
                    z98Var.dismiss();
                }
                iz0Var.d.H.D(str, cz6.B(i).toLowerCase(Locale.ROOT), false);
                break;
            default:
                z98 z98Var2 = (z98) obj3;
                m52 m52Var = (m52) obj2;
                String str2 = (String) obj;
                if (i != 3) {
                    z98Var2.dismiss();
                }
                m52Var.getWebViewContainer().D(str2, cz6.B(i).toLowerCase(Locale.ROOT), false);
                break;
        }
    }

    @Override // gn9
    public final boolean d(float f, float f2, int i, final View view) {
        String str;
        final ea1 ea1Var = (ea1) this.b;
        pn9 pn9Var = (pn9) this.c;
        e eVar = (e) this.d;
        ta1 ta1Var = ea1Var.f;
        fa1 fa1Var = (fa1) pn9Var.getAdapter();
        final ma1 ma1Var = (ma1) fa1Var.e.get(i);
        final byte b = 1;
        if (!(view instanceof ka1) && !(view instanceof w0b)) {
            ia1 ia1Var = ta1Var.J;
            if (ia1Var != null) {
                ia1Var.f(ma1Var.c, ma1Var.d, true);
            }
            return true;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ta1Var.getContext(), null);
        if (view instanceof w0b) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_view_file, oo6.M0(2131752591, null), false, null).setOnClickListener(new hj(ea1Var, ma1Var, fa1Var, pn9Var, view, (byte) 2));
            str = null;
        } else {
            final byte b2 = 0;
            if (((ka1) view).b.getChildAt(0) instanceof nwa) {
                str = null;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_played, oo6.M0(2131746784, null), false, null).setOnClickListener(new View.OnClickListener() { // from class: ca1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b2;
                        View view3 = view;
                        ma1 ma1Var2 = ma1Var;
                        ea1 ea1Var2 = ea1Var;
                        switch (b3) {
                            case 0:
                                ea1Var2.f.b(ma1Var2.d, (ka1) view3);
                                o8 o8Var = ea1Var2.a;
                                if (o8Var != null) {
                                    o8Var.d(true);
                                    break;
                                }
                                break;
                            default:
                                ea1Var2.f.b(ma1Var2.d, (ka1) view3);
                                o8 o8Var2 = ea1Var2.a;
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
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_view_file, oo6.M0(2131752591, null), false, null).setOnClickListener(new View.OnClickListener() { // from class: ca1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b;
                        View view3 = view;
                        ma1 ma1Var2 = ma1Var;
                        ea1 ea1Var2 = ea1Var;
                        switch (b3) {
                            case 0:
                                ea1Var2.f.b(ma1Var2.d, (ka1) view3);
                                o8 o8Var = ea1Var2.a;
                                if (o8Var != null) {
                                    o8Var.d(true);
                                    break;
                                }
                                break;
                            default:
                                ea1Var2.f.b(ma1Var2.d, (ka1) view3);
                                o8 o8Var2 = ea1Var2.a;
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
        z91 z91Var = ma1Var.d;
        if (z91Var.b != 0 && z91Var.g != 0) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_viewintopic, oo6.M0(2131742998, str), false, null).setOnClickListener(new b0(ea1Var, ma1Var, eVar, (byte) 12));
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_select, oo6.M0(!ta1Var.h.j.contains(ma1Var.d) ? 2131745228 : 2131751381, str), false, null).setOnClickListener(new s(ea1Var, ma1Var, (byte) 28));
        ea1Var.a = dl.N(eVar, actionBarPopupWindow$ActionBarPopupWindowLayout, view, (int) f, (int) f2);
        ta1Var.getRootView().dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        return true;
    }

    @Override // dy2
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
        dd9.r(yk0Var.c, sb);
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // m58
    public final void f(o58 o58Var, int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                dl.g(null, null, 0L, 0L, 0, (o58) obj3, (zj) obj2, (bk) obj);
                break;
            default:
                dl.g(null, null, 0L, 0L, 0, (o58) obj3, (ik) obj2, (jk) obj);
                break;
        }
    }

    @Override // oe0
    public final void h(we0 we0Var) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        ax1 ax1Var = (ax1) this.b;
        switch (b) {
            case 15:
                vf2 vf2Var = (vf2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                int ordinal = we0Var.ordinal();
                if (ordinal == 0) {
                    ax1Var.l(user, false);
                    break;
                } else if (ordinal == 3) {
                    ax1Var.h(vf2Var, user);
                    break;
                } else if (ordinal == 4) {
                    ax1Var.c(user);
                    break;
                } else if (ordinal == 5) {
                    ax1Var.a.Na(user);
                    break;
                }
                break;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                vf2 vf2Var2 = (vf2) obj;
                int ordinal2 = we0Var.ordinal();
                if (ordinal2 == 0) {
                    ax1Var.k(chat);
                    break;
                } else if (ordinal2 != 1 && ordinal2 != 2) {
                    if (ordinal2 == 4) {
                        ax1Var.a(chat);
                        break;
                    } else if (ordinal2 == 5) {
                        ax1Var.a.La(chat);
                        break;
                    }
                } else {
                    ax1Var.g(vf2Var2, chat, 0, false);
                    break;
                }
                break;
        }
    }

    @Override // ck9
    public final void i(ek9 ek9Var, int i) {
        int i2;
        FrameLayout frameLayout = (FrameLayout) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        int[] iArr = (int[]) this.d;
        if (frameLayout != null) {
            int measuredWidth = frameLayout.getMeasuredWidth();
            int measuredHeight = frameLayout.getMeasuredHeight();
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(ek9Var.getMeasuredWidth(), TLObject.FLAG_30), 0);
            i2 = frameLayout.getMeasuredHeight() + an.M(8.0f);
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_30));
        } else {
            i2 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], dd9.v(52.0f, i2, i), true);
    }

    @Override // o7
    public final void l(int i) {
        bl blVar = (bl) this.b;
        boolean[] zArr = (boolean[]) this.c;
        xef xefVar = (xef) this.d;
        if (i == 1) {
            blVar.D(2147483646, 0, zArr[0]);
            ((d01) xefVar.b).z0.run();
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
                    lk4.g(e, true);
                }
                zArr[0] = true;
                Boolean bool = Boolean.FALSE;
                pw0Var.a(bool, bool);
                break;
            case 6:
                boolean[] zArr2 = (boolean[]) this.c;
                JsPromptResult jsPromptResult = (JsPromptResult) this.b;
                n04 n04Var = (n04) this.d;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    jsPromptResult.confirm(n04Var.getText().toString());
                    break;
                }
                break;
            case 8:
                boolean[] zArr3 = (boolean[]) this.c;
                ege egeVar = (ege) this.b;
                df[] dfVarArr = (df[]) this.d;
                zArr3[0] = true;
                egeVar.a(Boolean.FALSE);
                dfVarArr[0].dismiss();
                break;
            case 17:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                hh7 hh7Var = (hh7) this.c;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.d;
                float f = ChatActivityEnterView.s9;
                Activity activity2 = chatActivityEnterView.G3;
                if (activity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) {
                    xoa.B(chatActivityEnterView.U).n0(hh7Var, keyboardButtonProto);
                    break;
                } else {
                    activity2.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                    chatActivityEnterView.a4 = hh7Var;
                    chatActivityEnterView.b4 = keyboardButtonProto;
                    break;
                }
            case 20:
                s42 s42Var = (s42) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                int i2 = s42Var.Q2;
                if (tL_attachMenuBot == null) {
                    c57.e0(i2).Q1(user.id);
                    break;
                } else {
                    jad jadVar = new jad();
                    jadVar.bot = wp7.w1(i2).u1(user);
                    jadVar.enabled = false;
                    ConnectionsManager.getInstance(i2).sendRequest(jadVar, new jn(s42Var, tL_attachMenuBot, (byte) 19), 66);
                    break;
                }
            case 22:
                l72 l72Var = (l72) this.b;
                j72 j72Var = (j72) this.c;
                zk2 zk2Var = (zk2) this.d;
                TextView textView = l72Var.m0;
                if (j72Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim = j72Var.getText().toString().trim();
                    l72Var.H0 = TextUtils.isEmpty(trim) ? null : trim;
                    l72Var.I0 = !zk2Var.b();
                    if (TextUtils.isEmpty(l72Var.H0)) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(l72Var.H0);
                        textView.setVisibility(0);
                    }
                    l72Var.z0();
                    dfVar.dismiss();
                    l72Var.n0();
                    break;
                } else {
                    int i3 = -l72Var.K0;
                    l72Var.K0 = i3;
                    an.F3(i3, j72Var, null);
                    break;
                }
            case 25:
                na2 na2Var = (na2) this.b;
                View view = (View) this.c;
                vx8 vx8Var = (vx8) this.d;
                view.setTag(null);
                na2Var.m0(view, vx8Var, false);
                break;
            case 27:
                nd2 nd2Var = (nd2) this.b;
                uec uecVar = (uec) this.c;
                View view2 = (View) this.d;
                pd2 pd2Var = nd2Var.a.l3;
                if (uecVar.editable) {
                    if (pd2Var.w0 == null) {
                        pd2Var.w0 = Boolean.valueOf(uecVar.active);
                    }
                    uecVar.active = !uecVar.active;
                } else {
                    oyc oycVar = new oyc();
                    TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                    TLRPC.Chat chat = pd2Var.b0;
                    tL_inputChannel.channel_id = chat.id;
                    tL_inputChannel.access_hash = chat.access_hash;
                    oycVar.channel = tL_inputChannel;
                    oycVar.username = uecVar.username;
                    boolean z = uecVar.active;
                    oycVar.active = !z;
                    pd2Var.getConnectionsManager().sendRequest(oycVar, new sl1((Object) nd2Var, (Object) oycVar, (Object) uecVar, z, (byte) 2));
                    pd2Var.T.add(uecVar.username);
                    ((ph1) view2).setLoading(true);
                }
                pd2Var.j0();
                break;
            default:
                ke2 ke2Var = (ke2) this.b;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.c;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.d;
                if (chatFull.hidden_prehistory) {
                    ke2Var.getMessagesController().w5(chat2.id, false);
                }
                ke2Var.l0(chat2, null);
                break;
        }
    }

    @Override // an9
    public final int run() {
        e eVar = (e) this.b;
        String str = (String) this.c;
        pn9 pn9Var = (pn9) this.d;
        int i = -1;
        try {
            Field declaredField = eVar.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            vh6 vh6Var = (vh6) pn9Var.getLayoutManager();
            i = declaredField.getInt(eVar);
            vh6Var.g1(i, an.M(60.0f));
            declaredField.setAccessible(false);
            return i;
        } catch (Throwable unused) {
            return i;
        }
    }

    @Override // sp3
    public final boolean s(yp3 yp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, h2e h2eVar) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
        hh7 hh7Var = (hh7) this.c;
        TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) this.d;
        float f = ChatActivityEnterView.s9;
        qx1 qx1Var = chatActivityEnterView.H3;
        TLRPC.Message message = hh7Var.k;
        long j = message.from_id.user_id;
        long j2 = message.via_bot_id;
        if (j2 != 0) {
            j = j2;
        }
        TLRPC.User b2 = wp7.w1(chatActivityEnterView.V.a).b2(Long.valueOf(j));
        if (b2 == null) {
            yp3Var.finishFragment();
            return true;
        }
        long j3 = ((ls7) arrayList.get(0)).a;
        c57.e0(chatActivityEnterView.U).V1(j3, 0L, "@" + nee.p(b2) + " " + tL_inlineButtonTypeSwitchInline.query, null, null, null, null, 0L, true, false, null);
        if (j3 == chatActivityEnterView.I3) {
            yp3Var.finishFragment();
            return true;
        }
        if (cm3.B(j3)) {
            yp3Var.finishFragment();
            return true;
        }
        Bundle bundle = new Bundle();
        if (cm3.D(j3)) {
            bundle.putLong("user_id", j3);
        } else {
            bundle.putLong("chat_id", -j3);
        }
        if (wp7.w1(chatActivityEnterView.V.a).C(bundle, yp3Var, null, null)) {
            if (!qx1Var.presentFragment(new qx1(bundle), true)) {
                yp3Var.finishFragment();
                return true;
            }
            if (!an.S1()) {
                qx1Var.removeSelfFromStack();
            }
        }
        return true;
    }

    @Override // sp3
    public final boolean w(yp3 yp3Var) {
        return false;
    }

    public /* synthetic */ dg(boolean[] zArr, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = zArr;
        this.b = obj;
        this.d = obj2;
    }

    @Override // gn9
    public final void g() {
    }

    @Override // gn9
    public final void j(float f) {
    }

    @Override // gs7
    public final void run(long j) {
        ((th2) this.b).s0((w2c) this.c, (TwoStepVerificationActivity) this.d, j);
    }
}
