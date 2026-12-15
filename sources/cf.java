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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf implements o7, jy7, lf9, dw2, vd, nb8, rf9, p56, bk, lc9, fd0, hm3, g62, ql7 {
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

    @Override // hm3
    public final boolean G() {
        return false;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                ((gw1) obj3).u9((sa7) obj2, (xa7) obj, i, i2);
                break;
            case 12:
                gw1 gw1Var = (gw1) obj3;
                gw1Var.getClass();
                gw1Var.wb((TLRPC.BotInlineResult) obj2, z, i, ((Long) obj).longValue());
                break;
            case 13:
                gw1 gw1Var2 = (gw1) obj3;
                TLRPC.SuggestedPost suggestedPost = (TLRPC.SuggestedPost) obj2;
                xa7 xa7Var = (xa7) obj;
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
                    if (xa7Var != null && xa7Var.k != null) {
                        gw1Var2.getMessagesController().e(xa7Var, suggestedPost2);
                        break;
                    }
                }
                break;
            case 23:
                i62 i62Var = (i62) obj3;
                i62Var.F0.b((TLRPC.TL_messageMediaGeo) obj2, i62Var.G0, z, i, ((Long) obj).longValue());
                i62Var.d.W(true);
                break;
            default:
                v82 v82Var = (v82) obj3;
                v82Var.v0.a((TLRPC.TL_messageMediaToDo) obj2, null, null, null, z, i, ((Long) obj).longValue());
                v82Var.d.W(true);
                break;
        }
    }

    @Override // p56
    public final void a(String str) {
        gw1 gw1Var = (gw1) this.b;
        nr0 nr0Var = (nr0) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        String language = fi6.D0().y.getLanguage();
        if (str == null || ((str.equals(language) && !str.equals("und")) || vm9.d0().contains(str))) {
            nr0Var.setClickable(false);
        } else {
            nr0Var.setOnClickListener(new hi(gw1Var, str, language, charSequence, nr0Var, (byte) 4));
        }
    }

    @Override // g62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        q92 q92Var = (q92) this.b;
        wl0 wl0Var = (wl0) this.c;
        b32 b32Var = (b32) this.d;
        gr9 gr9Var = q92Var.K;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        tp9 tp9Var = gr9Var.S3;
        if (tp9Var != null) {
            tp9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) wl0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        tp9 tp9Var2 = gr9Var.S3;
        if (tp9Var2 != null) {
            tp9Var2.h();
        }
        q92Var.s0(true);
        b32Var.W(true);
        gr9Var.post(new b92(q92Var, wl0Var, (byte) 0));
    }

    @Override // nb8
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                ay0 ay0Var = (ay0) obj3;
                u28 u28Var = (u28) obj2;
                String str = (String) obj;
                if (i != 3) {
                    u28Var.dismiss();
                }
                ay0Var.d.E.D(str, a37.C(i).toLowerCase(Locale.ROOT), false);
                break;
            default:
                u28 u28Var2 = (u28) obj3;
                w32 w32Var = (w32) obj2;
                String str2 = (String) obj;
                if (i != 3) {
                    u28Var2.dismiss();
                }
                w32Var.getWebViewContainer().D(str2, a37.C(i).toLowerCase(Locale.ROOT), false);
                break;
        }
    }

    @Override // dw2
    public final void d(qj0 qj0Var) {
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
        int i = qj0Var.a;
        sb.append(i == 0 ? "OK" : Integer.valueOf(i));
        sb.append(" ");
        ms9.r(qj0Var.c, sb);
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // lc9
    public final void f(nc9 nc9Var, int i) {
        int i2;
        FrameLayout frameLayout = (FrameLayout) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        int[] iArr = (int[]) this.d;
        if (frameLayout != null) {
            int measuredWidth = frameLayout.getMeasuredWidth();
            int measuredHeight = frameLayout.getMeasuredHeight();
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(nc9Var.getMeasuredWidth(), TLObject.FLAG_30), 0);
            i2 = frameLayout.getMeasuredHeight() + bm.M(8.0f);
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_30));
        } else {
            i2 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], ms9.v(52.0f, i2, i), true);
    }

    @Override // rf9
    public final boolean g(float f, float f2, int i, final View view) {
        String str;
        final t81 t81Var = (t81) this.b;
        ag9 ag9Var = (ag9) this.c;
        e eVar = (e) this.d;
        j91 j91Var = t81Var.f;
        u81 u81Var = (u81) ag9Var.getAdapter();
        final c91 c91Var = (c91) u81Var.e.get(i);
        final byte b = 1;
        if (!(view instanceof a91) && !(view instanceof qsa)) {
            y81 y81Var = j91Var.G;
            if (y81Var != null) {
                y81Var.c(c91Var.c, c91Var.d, true);
            }
            return true;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(j91Var.getContext(), null);
        if (view instanceof qsa) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_view_file, fi6.M0(2131752623, null), false, null).setOnClickListener(new hi(t81Var, c91Var, u81Var, ag9Var, view, (byte) 2));
            str = null;
        } else {
            final byte b2 = 0;
            if (((a91) view).b.getChildAt(0) instanceof boa) {
                str = null;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_played, fi6.M0(2131746862, null), false, null).setOnClickListener(new View.OnClickListener() { // from class: r81
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b2;
                        View view3 = view;
                        c91 c91Var2 = c91Var;
                        t81 t81Var2 = t81Var;
                        switch (b3) {
                            case 0:
                                t81Var2.f.b(c91Var2.d, (a91) view3);
                                o8 o8Var = t81Var2.a;
                                if (o8Var != null) {
                                    o8Var.d(true);
                                    break;
                                }
                                break;
                            default:
                                t81Var2.f.b(c91Var2.d, (a91) view3);
                                o8 o8Var2 = t81Var2.a;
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
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_view_file, fi6.M0(2131752623, null), false, null).setOnClickListener(new View.OnClickListener() { // from class: r81
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b;
                        View view3 = view;
                        c91 c91Var2 = c91Var;
                        t81 t81Var2 = t81Var;
                        switch (b3) {
                            case 0:
                                t81Var2.f.b(c91Var2.d, (a91) view3);
                                o8 o8Var = t81Var2.a;
                                if (o8Var != null) {
                                    o8Var.d(true);
                                    break;
                                }
                                break;
                            default:
                                t81Var2.f.b(c91Var2.d, (a91) view3);
                                o8 o8Var2 = t81Var2.a;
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
        o81 o81Var = c91Var.d;
        if (o81Var.b != 0 && o81Var.g != 0) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_viewintopic, fi6.M0(2131743107, str), false, null).setOnClickListener(new c0(t81Var, c91Var, eVar, (byte) 12));
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_select, fi6.M0(!j91Var.h.j.contains(c91Var.d) ? 2131745306 : 2131751417, str), false, null).setOnClickListener(new t(t81Var, c91Var, (byte) 28));
        t81Var.a = dk.N(eVar, actionBarPopupWindow$ActionBarPopupWindowLayout, view, (int) f, (int) f2);
        j91Var.getRootView().dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        return true;
    }

    @Override // fd0
    public final void i(nd0 nd0Var) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        qv1 qv1Var = (qv1) this.b;
        switch (b) {
            case 15:
                yd2 yd2Var = (yd2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                int ordinal = nd0Var.ordinal();
                if (ordinal == 0) {
                    qv1Var.j(user, false);
                    break;
                } else if (ordinal == 3) {
                    qv1Var.h(yd2Var, user);
                    break;
                } else if (ordinal == 4) {
                    qv1Var.c(user);
                    break;
                } else if (ordinal == 5) {
                    qv1Var.a.za(user);
                    break;
                }
                break;
            default:
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                yd2 yd2Var2 = (yd2) obj;
                int ordinal2 = nd0Var.ordinal();
                if (ordinal2 == 0) {
                    qv1Var.i(chat);
                    break;
                } else if (ordinal2 != 1 && ordinal2 != 2) {
                    if (ordinal2 == 4) {
                        qv1Var.a(chat);
                        break;
                    } else if (ordinal2 == 5) {
                        qv1Var.a.xa(chat);
                        break;
                    }
                } else {
                    qv1Var.g(yd2Var2, chat, 0, false);
                    break;
                }
                break;
        }
    }

    @Override // jy7
    public final void k(ly7 ly7Var, int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                dk.g(null, null, 0L, 0L, 0, (ly7) obj3, (zi) obj2, (bj) obj);
                break;
            default:
                dk.g(null, null, 0L, 0L, 0, (ly7) obj3, (ij) obj2, (jj) obj);
                break;
        }
    }

    @Override // o7
    public final void l(int i) {
        bk bkVar = (bk) this.b;
        boolean[] zArr = (boolean[]) this.c;
        rjd rjdVar = (rjd) this.d;
        if (i == 1) {
            bkVar.H(2147483646, 0, zArr[0]);
            ((vy0) rjdVar.a).w0.run();
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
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
                    zf4.g(e, true);
                }
                zArr[0] = true;
                Boolean bool = Boolean.FALSE;
                hv0Var.a(bool, bool);
                break;
            case 6:
                boolean[] zArr2 = (boolean[]) this.c;
                JsPromptResult jsPromptResult = (JsPromptResult) this.b;
                vw3 vw3Var = (vw3) this.d;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    jsPromptResult.confirm(vw3Var.getText().toString());
                    break;
                }
                break;
            case 8:
                boolean[] zArr3 = (boolean[]) this.c;
                qmc qmcVar = (qmc) this.b;
                de[] deVarArr = (de[]) this.d;
                zArr3[0] = true;
                qmcVar.a(Boolean.FALSE);
                deVarArr[0].dismiss();
                break;
            case 17:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                xa7 xa7Var = (xa7) this.c;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.d;
                int i2 = ChatActivityEnterView.U7;
                Activity activity2 = chatActivityEnterView.D3;
                if (activity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) {
                    nga.B(chatActivityEnterView.R).n0(xa7Var, keyboardButtonProto);
                    break;
                } else {
                    activity2.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                    chatActivityEnterView.X3 = xa7Var;
                    chatActivityEnterView.Y3 = keyboardButtonProto;
                    break;
                }
            case 20:
                b32 b32Var = (b32) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                int i3 = b32Var.N2;
                if (tL_attachMenuBot == null) {
                    my6.d0(i3).P1(user.id);
                    break;
                } else {
                    TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                    tL_messages_toggleBotInAttachMenu.bot = ij7.s1(i3).q1(user);
                    tL_messages_toggleBotInAttachMenu.enabled = false;
                    ConnectionsManager.getInstance(i3).sendRequest(tL_messages_toggleBotInAttachMenu, new km(b32Var, tL_attachMenuBot, (byte) 19), 66);
                    break;
                }
            case 22:
                u52 u52Var = (u52) this.b;
                s52 s52Var = (s52) this.c;
                dj2 dj2Var = (dj2) this.d;
                TextView textView = u52Var.j0;
                if (s52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim = s52Var.getText().toString().trim();
                    u52Var.E0 = TextUtils.isEmpty(trim) ? null : trim;
                    u52Var.F0 = !dj2Var.b();
                    if (TextUtils.isEmpty(u52Var.E0)) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(u52Var.E0);
                        textView.setVisibility(0);
                    }
                    u52Var.z0();
                    deVar.dismiss();
                    u52Var.n0();
                    break;
                } else {
                    int i4 = -u52Var.H0;
                    u52Var.H0 = i4;
                    bm.D3(i4, s52Var, null);
                    break;
                }
            case 25:
                v82 v82Var = (v82) this.b;
                View view = (View) this.c;
                qq8 qq8Var = (qq8) this.d;
                view.setTag(null);
                v82Var.m0(view, qq8Var, false);
                break;
            case 27:
                rb2 rb2Var = (rb2) this.b;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.c;
                View view2 = (View) this.d;
                ub2 ub2Var = rb2Var.a.j3;
                if (tL_username.editable) {
                    if (ub2Var.s0 == null) {
                        ub2Var.s0 = Boolean.valueOf(tL_username.active);
                    }
                    tL_username.active = !tL_username.active;
                } else {
                    TLRPC.TL_channels_toggleUsername tL_channels_toggleUsername = new TLRPC.TL_channels_toggleUsername();
                    TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                    TLRPC.Chat chat = ub2Var.Y;
                    tL_inputChannel.channel_id = chat.id;
                    tL_inputChannel.access_hash = chat.access_hash;
                    tL_channels_toggleUsername.channel = tL_inputChannel;
                    tL_channels_toggleUsername.username = tL_username.username;
                    boolean z = tL_username.active;
                    tL_channels_toggleUsername.active = !z;
                    ub2Var.getConnectionsManager().sendRequest(tL_channels_toggleUsername, new ek1((Object) rb2Var, (Object) tL_channels_toggleUsername, (Object) tL_username, z, (byte) 2));
                    ub2Var.Q.add(tL_username.username);
                    ((eg1) view2).setLoading(true);
                }
                ub2Var.c0();
                break;
            default:
                pc2 pc2Var = (pc2) this.b;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) this.c;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.d;
                if (chatFull.hidden_prehistory) {
                    pc2Var.getMessagesController().q5(chat2.id, false);
                }
                pc2Var.e0(chat2, null);
                break;
        }
    }

    @Override // hm3
    public final boolean r(nm3 nm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, s9c s9cVar) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
        xa7 xa7Var = (xa7) this.c;
        TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) this.d;
        int i3 = ChatActivityEnterView.U7;
        gw1 gw1Var = chatActivityEnterView.E3;
        TLRPC.Message message = xa7Var.k;
        long j = message.from_id.user_id;
        long j2 = message.via_bot_id;
        if (j2 != 0) {
            j = j2;
        }
        TLRPC.User X1 = ij7.s1(chatActivityEnterView.S.a).X1(Long.valueOf(j));
        if (X1 == null) {
            nm3Var.finishFragment();
            return true;
        }
        long j3 = ((vl7) arrayList.get(0)).a;
        my6.d0(chatActivityEnterView.R).U1(j3, 0L, "@" + klc.p(X1) + " " + tL_inlineButtonTypeSwitchInline.query, null, null, null, null, 0L, true, false, null);
        if (j3 == chatActivityEnterView.F3) {
            nm3Var.finishFragment();
            return true;
        }
        if (ri3.B(j3)) {
            nm3Var.finishFragment();
            return true;
        }
        Bundle bundle = new Bundle();
        if (ri3.D(j3)) {
            bundle.putLong("user_id", j3);
        } else {
            bundle.putLong("chat_id", -j3);
        }
        if (ij7.s1(chatActivityEnterView.S.a).C(bundle, nm3Var, null, null)) {
            if (!gw1Var.presentFragment(new gw1(bundle), true)) {
                nm3Var.finishFragment();
                return true;
            }
            if (!bm.R1()) {
                gw1Var.removeSelfFromStack();
            }
        }
        return true;
    }

    @Override // lf9
    public final int run() {
        e eVar = (e) this.b;
        String str = (String) this.c;
        ag9 ag9Var = (ag9) this.d;
        int i = -1;
        try {
            Field declaredField = eVar.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            lb6 lb6Var = (lb6) ag9Var.getLayoutManager();
            i = declaredField.getInt(eVar);
            lb6Var.g1(i, bm.M(60.0f));
            declaredField.setAccessible(false);
            return i;
        } catch (Throwable unused) {
            return i;
        }
    }

    @Override // hm3
    public final boolean u(nm3 nm3Var) {
        return false;
    }

    public /* synthetic */ cf(boolean[] zArr, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = zArr;
        this.b = obj;
        this.d = obj2;
    }

    @Override // rf9
    public final void e() {
    }

    @Override // rf9
    public final void h(float f) {
    }

    @Override // ql7
    public final void run(long j) {
        ((xf2) this.b).l0((TLRPC.TL_inputCheckPasswordSRP) this.c, (TwoStepVerificationActivity) this.d, j);
    }
}
