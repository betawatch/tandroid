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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class eg implements o7, r58, fn9, ky2, we, vi8, ln9, ec6, cl, hk9, qe0, yp3, d82, ks7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ eg(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                ((wx1) obj3).F9((lh7) obj2, (qh7) obj, i, i2);
                break;
            case 12:
                wx1 wx1Var = (wx1) obj3;
                wx1Var.getClass();
                wx1Var.Hb((TLRPC.BotInlineResult) obj2, z, i, ((Long) obj).longValue());
                break;
            case 13:
                wx1 wx1Var2 = (wx1) obj3;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                qh7 qh7Var = (qh7) obj;
                if (z) {
                    jl m = jl.m(suggestedPost != null ? suggestedPost.price : null);
                    long j = i;
                    TLRPC.SuggestedPost suggestedPost2 = new TLRPC.SuggestedPost();
                    if (m != null && !m.l()) {
                        suggestedPost2.price = m.q();
                    }
                    if (j > 0) {
                        suggestedPost2.schedule_date = (int) j;
                        suggestedPost2.flags |= 1;
                    }
                    if (qh7Var != null && qh7Var.k != null) {
                        wx1Var2.getMessagesController().e(qh7Var, suggestedPost2);
                        break;
                    }
                }
                break;
            case 23:
                f82 f82Var = (f82) obj3;
                f82Var.I0.b((TLRPC.TL_messageMediaGeo) obj2, f82Var.J0, z, i, ((Long) obj).longValue());
                f82Var.d.V(true);
                break;
            default:
                ta2 ta2Var = (ta2) obj3;
                ta2Var.y0.a((TLRPC.TL_messageMediaToDo) obj2, null, null, null, z, i, ((Long) obj).longValue());
                ta2Var.d.V(true);
                break;
        }
    }

    @Override // yp3
    public final boolean J() {
        return false;
    }

    @Override // ec6
    public final void a(String str) {
        wx1 wx1Var = (wx1) this.b;
        ct0 ct0Var = (ct0) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        String language = uo6.D0().y.getLanguage();
        if (str == null || ((str.equals(language) && !str.equals("und")) || ru9.j0().contains(str))) {
            ct0Var.setClickable(false);
        } else {
            ct0Var.setOnClickListener(new ij(wx1Var, str, language, charSequence, ct0Var, (byte) 4));
        }
    }

    @Override // d82
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        ob2 ob2Var = (ob2) this.b;
        mn0 mn0Var = (mn0) this.c;
        y42 y42Var = (y42) this.d;
        az9 az9Var = ob2Var.N;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        ox9 ox9Var = az9Var.U3;
        if (ox9Var != null) {
            ox9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) mn0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        ox9 ox9Var2 = az9Var.U3;
        if (ox9Var2 != null) {
            ox9Var2.h();
        }
        ob2Var.r0(true);
        y42Var.V(true);
        az9Var.post(new za2(ob2Var, mn0Var, (byte) 0));
    }

    @Override // vi8
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                mz0 mz0Var = (mz0) obj3;
                ea8 ea8Var = (ea8) obj2;
                String str = (String) obj;
                if (i != 3) {
                    ea8Var.dismiss();
                }
                mz0Var.d.H.D(str, jz6.B(i).toLowerCase(Locale.ROOT), false);
                break;
            default:
                ea8 ea8Var2 = (ea8) obj3;
                s52 s52Var = (s52) obj2;
                String str2 = (String) obj;
                if (i != 3) {
                    ea8Var2.dismiss();
                }
                s52Var.getWebViewContainer().D(str2, jz6.B(i).toLowerCase(Locale.ROOT), false);
                break;
        }
    }

    @Override // ky2
    public final void d(bl0 bl0Var) {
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
        int i = bl0Var.a;
        sb.append(i == 0 ? "OK" : Integer.valueOf(i));
        sb.append(" ");
        hd9.r(bl0Var.c, sb);
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // ln9
    public final boolean f(float f, float f2, int i, final View view) {
        String str;
        final ja1 ja1Var = (ja1) this.b;
        un9 un9Var = (un9) this.c;
        e eVar = (e) this.d;
        ya1 ya1Var = ja1Var.f;
        ka1 ka1Var = (ka1) un9Var.getAdapter();
        final ra1 ra1Var = (ra1) ka1Var.e.get(i);
        final byte b = 1;
        if (!(view instanceof pa1) && !(view instanceof d1b)) {
            na1 na1Var = ya1Var.J;
            if (na1Var != null) {
                na1Var.h(ra1Var.c, ra1Var.d, true);
            }
            return true;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ya1Var.getContext(), null);
        if (view instanceof d1b) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_view_file, uo6.M0(2131752591, null), false, null).setOnClickListener(new ij(ja1Var, ra1Var, ka1Var, un9Var, view, (byte) 2));
            str = null;
        } else {
            final byte b2 = 0;
            if (((pa1) view).b.getChildAt(0) instanceof vwa) {
                str = null;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_played, uo6.M0(2131746784, null), false, null).setOnClickListener(new View.OnClickListener() { // from class: ha1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b2;
                        View view3 = view;
                        ra1 ra1Var2 = ra1Var;
                        ja1 ja1Var2 = ja1Var;
                        switch (b3) {
                            case 0:
                                ja1Var2.f.b(ra1Var2.d, (pa1) view3);
                                o8 o8Var = ja1Var2.a;
                                if (o8Var != null) {
                                    o8Var.d(true);
                                    break;
                                }
                                break;
                            default:
                                ja1Var2.f.b(ra1Var2.d, (pa1) view3);
                                o8 o8Var2 = ja1Var2.a;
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
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_view_file, uo6.M0(2131752591, null), false, null).setOnClickListener(new View.OnClickListener() { // from class: ha1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b;
                        View view3 = view;
                        ra1 ra1Var2 = ra1Var;
                        ja1 ja1Var2 = ja1Var;
                        switch (b3) {
                            case 0:
                                ja1Var2.f.b(ra1Var2.d, (pa1) view3);
                                o8 o8Var = ja1Var2.a;
                                if (o8Var != null) {
                                    o8Var.d(true);
                                    break;
                                }
                                break;
                            default:
                                ja1Var2.f.b(ra1Var2.d, (pa1) view3);
                                o8 o8Var2 = ja1Var2.a;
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
        ea1 ea1Var = ra1Var.d;
        if (ea1Var.b != 0 && ea1Var.g != 0) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_viewintopic, uo6.M0(2131742998, str), false, null).setOnClickListener(new b0(ja1Var, ra1Var, eVar, (byte) 12));
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_select, uo6.M0(!ya1Var.h.j.contains(ra1Var.d) ? 2131745228 : 2131751381, str), false, null).setOnClickListener(new s(ja1Var, ra1Var, (byte) 28));
        ja1Var.a = el.N(eVar, actionBarPopupWindow$ActionBarPopupWindowLayout, view, (int) f, (int) f2);
        ya1Var.getRootView().dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        return true;
    }

    @Override // r58
    public final void g(t58 t58Var, int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                el.g(null, null, 0L, 0L, 0, (t58) obj3, (ak) obj2, (ck) obj);
                break;
            default:
                el.g(null, null, 0L, 0L, 0, (t58) obj3, (jk) obj2, (kk) obj);
                break;
        }
    }

    @Override // o7
    public final void h(int i) {
        cl clVar = (cl) this.b;
        boolean[] zArr = (boolean[]) this.c;
        wvd wvdVar = (wvd) this.d;
        if (i == 1) {
            clVar.B(2147483646, 0, zArr[0]);
            ((h01) wvdVar.b).z0.run();
        }
    }

    @Override // qe0
    public final void i(ye0 ye0Var) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        gx1 gx1Var = (gx1) this.b;
        switch (b) {
            case 15:
                dg2 dg2Var = (dg2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                int ordinal = ye0Var.ordinal();
                if (ordinal == 0) {
                    gx1Var.m(user, false);
                    break;
                } else if (ordinal == 3) {
                    gx1Var.i(dg2Var, user);
                    break;
                } else if (ordinal == 4) {
                    gx1Var.c(user);
                    break;
                } else if (ordinal == 5) {
                    gx1Var.a.Ka(user);
                    break;
                }
                break;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                dg2 dg2Var2 = (dg2) obj;
                int ordinal2 = ye0Var.ordinal();
                if (ordinal2 == 0) {
                    gx1Var.l(chat);
                    break;
                } else if (ordinal2 != 1 && ordinal2 != 2) {
                    if (ordinal2 == 4) {
                        gx1Var.a(chat);
                        break;
                    } else if (ordinal2 == 5) {
                        gx1Var.a.Ia(chat);
                        break;
                    }
                } else {
                    gx1Var.h(dg2Var2, chat, 0, false);
                    break;
                }
                break;
        }
    }

    @Override // hk9
    public final void k(jk9 jk9Var, int i) {
        int i2;
        FrameLayout frameLayout = (FrameLayout) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        int[] iArr = (int[]) this.d;
        if (frameLayout != null) {
            int measuredWidth = frameLayout.getMeasuredWidth();
            int measuredHeight = frameLayout.getMeasuredHeight();
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(jk9Var.getMeasuredWidth(), TLObject.FLAG_30), 0);
            i2 = frameLayout.getMeasuredHeight() + cn.M(8.0f);
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_30));
        } else {
            i2 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], hd9.v(52.0f, i2, i), true);
    }

    @Override // fn9
    public final int run() {
        e eVar = (e) this.b;
        String str = (String) this.c;
        un9 un9Var = (un9) this.d;
        int i = -1;
        try {
            Field declaredField = eVar.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            bi6 bi6Var = (bi6) un9Var.getLayoutManager();
            i = declaredField.getInt(eVar);
            bi6Var.g1(i, cn.M(60.0f));
            declaredField.setAccessible(false);
            return i;
        } catch (Throwable unused) {
            return i;
        }
    }

    @Override // yp3
    public final boolean t(eq3 eq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, gjc gjcVar) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
        qh7 qh7Var = (qh7) this.c;
        TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) this.d;
        float f = ChatActivityEnterView.s9;
        wx1 wx1Var = chatActivityEnterView.H3;
        TLRPC.Message message = qh7Var.k;
        long j = message.from_id.user_id;
        long j2 = message.via_bot_id;
        if (j2 != 0) {
            j = j2;
        }
        TLRPC.User b2 = cq7.w1(chatActivityEnterView.V.a).b2(Long.valueOf(j));
        if (b2 == null) {
            eq3Var.finishFragment();
            return true;
        }
        long j3 = ((ps7) arrayList.get(0)).a;
        i57.e0(chatActivityEnterView.U).V1(j3, 0L, "@" + lvc.p(b2) + " " + tL_inlineButtonTypeSwitchInline.query, null, null, null, null, 0L, true, false, null);
        if (j3 == chatActivityEnterView.I3) {
            eq3Var.finishFragment();
            return true;
        }
        if (im3.B(j3)) {
            eq3Var.finishFragment();
            return true;
        }
        Bundle bundle = new Bundle();
        if (im3.D(j3)) {
            bundle.putLong("user_id", j3);
        } else {
            bundle.putLong("chat_id", -j3);
        }
        if (cq7.w1(chatActivityEnterView.V.a).C(bundle, eq3Var, null, null)) {
            if (!wx1Var.presentFragment(new wx1(bundle), true)) {
                eq3Var.finishFragment();
                return true;
            }
            if (!cn.S1()) {
                wx1Var.removeSelfFromStack();
            }
        }
        return true;
    }

    @Override // yp3
    public final boolean v(eq3 eq3Var) {
        return false;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        switch (this.a) {
            case 5:
                Activity activity = (Activity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                tw0 tw0Var = (tw0) this.d;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    activity.startActivity(intent);
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                zArr[0] = true;
                Boolean bool = Boolean.FALSE;
                tw0Var.a(bool, bool);
                break;
            case 6:
                boolean[] zArr2 = (boolean[]) this.c;
                JsPromptResult jsPromptResult = (JsPromptResult) this.b;
                r04 r04Var = (r04) this.d;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    jsPromptResult.confirm(r04Var.getText().toString());
                    break;
                }
                break;
            case 8:
                boolean[] zArr3 = (boolean[]) this.c;
                cxc cxcVar = (cxc) this.b;
                ef[] efVarArr = (ef[]) this.d;
                zArr3[0] = true;
                cxcVar.a(Boolean.FALSE);
                efVarArr[0].dismiss();
                break;
            case 17:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                qh7 qh7Var = (qh7) this.c;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.d;
                float f = ChatActivityEnterView.s9;
                Activity activity2 = chatActivityEnterView.G3;
                if (activity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) {
                    epa.B(chatActivityEnterView.U).n0(qh7Var, keyboardButtonProto);
                    break;
                } else {
                    activity2.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                    chatActivityEnterView.a4 = qh7Var;
                    chatActivityEnterView.b4 = keyboardButtonProto;
                    break;
                }
            case 20:
                y42 y42Var = (y42) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                int i2 = y42Var.Q2;
                if (tL_attachMenuBot == null) {
                    i57.e0(i2).Q1(user.id);
                    break;
                } else {
                    TLMethod_messages_toggleBotInAttachMenu tLMethod_messages_toggleBotInAttachMenu = new TLMethod_messages_toggleBotInAttachMenu();
                    tLMethod_messages_toggleBotInAttachMenu.bot = cq7.w1(i2).u1(user);
                    tLMethod_messages_toggleBotInAttachMenu.enabled = false;
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_toggleBotInAttachMenu, new ln(y42Var, tL_attachMenuBot, (byte) 19), 66);
                    break;
                }
            case 22:
                r72 r72Var = (r72) this.b;
                p72 p72Var = (p72) this.c;
                hl2 hl2Var = (hl2) this.d;
                TextView textView = r72Var.m0;
                if (p72Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim = p72Var.getText().toString().trim();
                    r72Var.H0 = TextUtils.isEmpty(trim) ? null : trim;
                    r72Var.I0 = !hl2Var.b();
                    if (TextUtils.isEmpty(r72Var.H0)) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(r72Var.H0);
                        textView.setVisibility(0);
                    }
                    r72Var.z0();
                    efVar.dismiss();
                    r72Var.m0();
                    break;
                } else {
                    int i3 = -r72Var.K0;
                    r72Var.K0 = i3;
                    cn.E3(i3, p72Var, null);
                    break;
                }
            case 25:
                ta2 ta2Var = (ta2) this.b;
                View view = (View) this.c;
                ay8 ay8Var = (ay8) this.d;
                view.setTag(null);
                ta2Var.l0(view, ay8Var, false);
                break;
            case 27:
                ud2 ud2Var = (ud2) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                View view2 = (View) this.d;
                xd2 xd2Var = ud2Var.a.l3;
                if (tL_username.editable) {
                    if (xd2Var.w0 == null) {
                        xd2Var.w0 = Boolean.valueOf(tL_username.active);
                    }
                    tL_username.active = !tL_username.active;
                } else {
                    TLMethod_channels_toggleUsername tLMethod_channels_toggleUsername = new TLMethod_channels_toggleUsername();
                    TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                    TLRPC.Chat chat = xd2Var.b0;
                    tL_inputChannel.channel_id = chat.id;
                    tL_inputChannel.access_hash = chat.access_hash;
                    tLMethod_channels_toggleUsername.channel = tL_inputChannel;
                    tLMethod_channels_toggleUsername.username = tL_username.username;
                    boolean z = tL_username.active;
                    tLMethod_channels_toggleUsername.active = !z;
                    xd2Var.getConnectionsManager().sendRequest(tLMethod_channels_toggleUsername, new xl1((Object) ud2Var, (Object) tLMethod_channels_toggleUsername, (Object) tL_username, z, (byte) 2));
                    xd2Var.T.add(tL_username.username);
                    ((uh1) view2).setLoading(true);
                }
                xd2Var.i0();
                break;
            default:
                se2 se2Var = (se2) this.b;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.c;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.d;
                if (chatFull.hidden_prehistory) {
                    se2Var.getMessagesController().v5(chat2.id, false);
                }
                se2Var.k0(chat2, null);
                break;
        }
    }

    public /* synthetic */ eg(boolean[] zArr, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = zArr;
        this.b = obj;
        this.d = obj2;
    }

    @Override // ln9
    public final void e() {
    }

    @Override // ln9
    public final void j(float f) {
    }

    @Override // ks7
    public final void run(long j) {
        ((bi2) this.b).r0((TLRPC.TL_inputCheckPasswordSRP) this.c, (TwoStepVerificationActivity) this.d, j);
    }
}
