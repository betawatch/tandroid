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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag implements m7, uy7, ve9, mv2, re, mb8, bf9, b66, ok, bc9, xd0, tm3, y52, rl7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ag(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                ((yv1) obj3).I9((ra7) obj2, (xa7) obj, i, i2);
                break;
            case 12:
                yv1 yv1Var = (yv1) obj3;
                yv1Var.getClass();
                yv1Var.Kb((frb) obj2, z, i, ((Long) obj).longValue());
                break;
            case 13:
                yv1 yv1Var2 = (yv1) obj3;
                gsc gscVar = (gsc) obj2;
                xa7 xa7Var = (xa7) obj;
                if (z) {
                    uk m = uk.m(gscVar != null ? gscVar.price : null);
                    long j = i;
                    gsc gscVar2 = new gsc();
                    if (m != null && !m.l()) {
                        gscVar2.price = m.q();
                    }
                    if (j > 0) {
                        gscVar2.schedule_date = (int) j;
                        gscVar2.flags |= 1;
                    }
                    if (xa7Var != null && xa7Var.k != null) {
                        yv1Var2.getMessagesController().e(xa7Var, gscVar2);
                        break;
                    }
                }
                break;
            case 23:
                a62 a62Var = (a62) obj3;
                a62Var.I0.c((TLRPC.TL_messageMediaGeo) obj2, a62Var.J0, z, i, ((Long) obj).longValue());
                a62Var.d.V(true);
                break;
            default:
                o82 o82Var = (o82) obj3;
                o82Var.y0.a((TLRPC.TL_messageMediaToDo) obj2, null, null, null, z, i, ((Long) obj).longValue());
                o82Var.d.V(true);
                break;
        }
    }

    @Override // tm3
    public final boolean K() {
        return false;
    }

    @Override // b66
    public final void a(String str) {
        yv1 yv1Var = (yv1) this.b;
        as0 as0Var = (as0) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        String language = ki6.D0().y.getLanguage();
        if (str == null || ((str.equals(language) && !str.equals("und")) || gm9.k0().contains(str))) {
            as0Var.setClickable(false);
        } else {
            as0Var.setOnClickListener(new yi(yv1Var, str, language, charSequence, as0Var, (byte) 4));
        }
    }

    @Override // mv2
    public final void b(fk0 fk0Var) {
        m8c m8cVar = (m8c) this.b;
        Purchase purchase = (Purchase) this.c;
        Runnable runnable = (Runnable) this.d;
        StringBuilder sb = new StringBuilder("BillingController consumeGiftPurchase ");
        sb.append(m8cVar);
        sb.append(" ");
        sb.append(purchase.a());
        sb.append(" ");
        sb.append(purchase.b());
        sb.append(" done: ");
        int i = fk0Var.a;
        sb.append(i == 0 ? "OK" : Integer.valueOf(i));
        sb.append(" ");
        g59.r(fk0Var.c, sb);
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // y52
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        h92 h92Var = (h92) this.b;
        nm0 nm0Var = (nm0) this.c;
        v22 v22Var = (v22) this.d;
        mq9 mq9Var = h92Var.N;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        bp9 bp9Var = mq9Var.U3;
        if (bp9Var != null) {
            bp9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) nm0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        bp9 bp9Var2 = mq9Var.U3;
        if (bp9Var2 != null) {
            bp9Var2.h();
        }
        h92Var.s0(true);
        v22Var.V(true);
        mq9Var.post(new u82(h92Var, nm0Var, (byte) 0));
    }

    @Override // mb8
    public final void d(int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                iy0 iy0Var = (iy0) obj3;
                g38 g38Var = (g38) obj2;
                String str = (String) obj;
                if (i != 3) {
                    g38Var.dismiss();
                }
                iy0Var.d.H.D(str, ss6.C(i).toLowerCase(Locale.ROOT), false);
                break;
            default:
                g38 g38Var2 = (g38) obj3;
                p32 p32Var = (p32) obj2;
                String str2 = (String) obj;
                if (i != 3) {
                    g38Var2.dismiss();
                }
                p32Var.getWebViewContainer().D(str2, ss6.C(i).toLowerCase(Locale.ROOT), false);
                break;
        }
    }

    @Override // bf9
    public final boolean e(float f, float f2, int i, final View view) {
        String str;
        final a91 a91Var = (a91) this.b;
        kf9 kf9Var = (kf9) this.c;
        e eVar = (e) this.d;
        p91 p91Var = a91Var.f;
        b91 b91Var = (b91) kf9Var.getAdapter();
        final i91 i91Var = (i91) b91Var.e.get(i);
        final byte b = 1;
        if (!(view instanceof g91) && !(view instanceof xqa)) {
            e91 e91Var = p91Var.J;
            if (e91Var != null) {
                e91Var.a(i91Var.c, i91Var.d, true);
            }
            return true;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(p91Var.getContext(), null);
        if (view instanceof xqa) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_view_file, ki6.M0(2131752591, null), false, null).setOnClickListener(new yi(a91Var, i91Var, b91Var, kf9Var, view, (byte) 2));
            str = null;
        } else {
            final byte b2 = 0;
            if (((g91) view).b.getChildAt(0) instanceof dna) {
                str = null;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_played, ki6.M0(2131746784, null), false, null).setOnClickListener(new View.OnClickListener() { // from class: y81
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b2;
                        View view3 = view;
                        i91 i91Var2 = i91Var;
                        a91 a91Var2 = a91Var;
                        switch (b3) {
                            case 0:
                                a91Var2.f.b(i91Var2.d, (g91) view3);
                                m8 m8Var = a91Var2.a;
                                if (m8Var != null) {
                                    m8Var.d(true);
                                    break;
                                }
                                break;
                            default:
                                a91Var2.f.b(i91Var2.d, (g91) view3);
                                m8 m8Var2 = a91Var2.a;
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
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_view_file, ki6.M0(2131752591, null), false, null).setOnClickListener(new View.OnClickListener() { // from class: y81
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b;
                        View view3 = view;
                        i91 i91Var2 = i91Var;
                        a91 a91Var2 = a91Var;
                        switch (b3) {
                            case 0:
                                a91Var2.f.b(i91Var2.d, (g91) view3);
                                m8 m8Var = a91Var2.a;
                                if (m8Var != null) {
                                    m8Var.d(true);
                                    break;
                                }
                                break;
                            default:
                                a91Var2.f.b(i91Var2.d, (g91) view3);
                                m8 m8Var2 = a91Var2.a;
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
        v81 v81Var = i91Var.d;
        if (v81Var.b != 0 && v81Var.g != 0) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_viewintopic, ki6.M0(2131742998, str), false, null).setOnClickListener(new b0(a91Var, i91Var, eVar, (byte) 12));
        }
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_select, ki6.M0(!p91Var.h.j.contains(i91Var.d) ? 2131745228 : 2131751381, str), false, null).setOnClickListener(new s(a91Var, i91Var, (byte) 28));
        a91Var.a = qk.N(eVar, actionBarPopupWindow$ActionBarPopupWindowLayout, view, (int) f, (int) f2);
        p91Var.getRootView().dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        return true;
    }

    @Override // uy7
    public final void f(wy7 wy7Var, int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                qk.g(null, null, 0L, 0L, 0, (wy7) obj3, (qj) obj2, (sj) obj);
                break;
            default:
                qk.g(null, null, 0L, 0L, 0, (wy7) obj3, (yj) obj2, (zj) obj);
                break;
        }
    }

    @Override // xd0
    public final void g(ee0 ee0Var) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        kv1 kv1Var = (kv1) this.b;
        switch (b) {
            case 15:
                od2 od2Var = (od2) obj2;
                qzc qzcVar = (qzc) obj;
                int ordinal = ee0Var.ordinal();
                if (ordinal == 0) {
                    kv1Var.k(qzcVar, false);
                    break;
                } else if (ordinal == 3) {
                    kv1Var.h(od2Var, qzcVar);
                    break;
                } else if (ordinal == 4) {
                    kv1Var.b(qzcVar);
                    break;
                } else if (ordinal == 5) {
                    kv1Var.a.Na(qzcVar);
                    break;
                }
                break;
            default:
                tub tubVar = (tub) obj2;
                od2 od2Var2 = (od2) obj;
                int ordinal2 = ee0Var.ordinal();
                if (ordinal2 == 0) {
                    kv1Var.i(tubVar);
                    break;
                } else if (ordinal2 != 1 && ordinal2 != 2) {
                    if (ordinal2 == 4) {
                        kv1Var.a(tubVar);
                        break;
                    } else if (ordinal2 == 5) {
                        kv1Var.a.La(tubVar);
                        break;
                    }
                } else {
                    kv1Var.g(od2Var2, tubVar, 0, false);
                    break;
                }
                break;
        }
    }

    @Override // m7
    public final void h(int i) {
        ok okVar = (ok) this.b;
        boolean[] zArr = (boolean[]) this.c;
        i75 i75Var = (i75) this.d;
        if (i == 1) {
            okVar.C(2147483646, 0, zArr[0]);
            ((dz0) i75Var.b).z0.run();
        }
    }

    @Override // bc9
    public final void i(dc9 dc9Var, int i) {
        int i2;
        FrameLayout frameLayout = (FrameLayout) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        int[] iArr = (int[]) this.d;
        if (frameLayout != null) {
            int measuredWidth = frameLayout.getMeasuredWidth();
            int measuredHeight = frameLayout.getMeasuredHeight();
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(dc9Var.getMeasuredWidth(), TLObject.FLAG_30), 0);
            i2 = frameLayout.getMeasuredHeight() + nm.M(8.0f);
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_30));
        } else {
            i2 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], g59.v(52.0f, i2, i), true);
    }

    @Override // ve9
    public final int run() {
        e eVar = (e) this.b;
        String str = (String) this.c;
        kf9 kf9Var = (kf9) this.d;
        int i = -1;
        try {
            Field declaredField = eVar.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            tb6 tb6Var = (tb6) kf9Var.getLayoutManager();
            i = declaredField.getInt(eVar);
            tb6Var.g1(i, nm.M(60.0f));
            declaredField.setAccessible(false);
            return i;
        } catch (Throwable unused) {
            return i;
        }
    }

    @Override // tm3
    public final boolean t(zm3 zm3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, uue uueVar) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
        xa7 xa7Var = (xa7) this.c;
        TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) this.d;
        float f = ChatActivityEnterView.s9;
        yv1 yv1Var = chatActivityEnterView.H3;
        TLRPC.Message message = xa7Var.k;
        long j = message.from_id.user_id;
        long j2 = message.via_bot_id;
        if (j2 != 0) {
            j = j2;
        }
        qzc b2 = gj7.w1(chatActivityEnterView.V.a).b2(Long.valueOf(j));
        if (b2 == null) {
            zm3Var.finishFragment();
            return true;
        }
        long j3 = ((wl7) arrayList.get(0)).a;
        sy6.e0(chatActivityEnterView.U).W1(j3, 0L, "@" + n6f.p(b2) + " " + tL_inlineButtonTypeSwitchInline.query, null, null, null, null, 0L, true, false, null);
        if (j3 == chatActivityEnterView.I3) {
            zm3Var.finishFragment();
            return true;
        }
        if (fj3.B(j3)) {
            zm3Var.finishFragment();
            return true;
        }
        Bundle bundle = new Bundle();
        if (fj3.D(j3)) {
            bundle.putLong("user_id", j3);
        } else {
            bundle.putLong("chat_id", -j3);
        }
        if (gj7.w1(chatActivityEnterView.V.a).C(bundle, zm3Var, null, null)) {
            if (!yv1Var.presentFragment(new yv1(bundle), true)) {
                zm3Var.finishFragment();
                return true;
            }
            if (!nm.S1()) {
                yv1Var.removeSelfFromStack();
            }
        }
        return true;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 5:
                Activity activity = (Activity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                pv0 pv0Var = (pv0) this.d;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    activity.startActivity(intent);
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                zArr[0] = true;
                Boolean bool = Boolean.FALSE;
                pv0Var.a(bool, bool);
                break;
            case 6:
                boolean[] zArr2 = (boolean[]) this.c;
                JsPromptResult jsPromptResult = (JsPromptResult) this.b;
                nx3 nx3Var = (nx3) this.d;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    jsPromptResult.confirm(nx3Var.getText().toString());
                    break;
                }
                break;
            case 8:
                boolean[] zArr3 = (boolean[]) this.c;
                d8f d8fVar = (d8f) this.b;
                ze[] zeVarArr = (ze[]) this.d;
                zArr3[0] = true;
                d8fVar.a(Boolean.FALSE);
                zeVarArr[0].dismiss();
                break;
            case 17:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                xa7 xa7Var = (xa7) this.c;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.d;
                float f = ChatActivityEnterView.s9;
                Activity activity2 = chatActivityEnterView.G3;
                if (activity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) {
                    vfa.B(chatActivityEnterView.U).n0(xa7Var, keyboardButtonProto);
                    break;
                } else {
                    activity2.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                    chatActivityEnterView.a4 = xa7Var;
                    chatActivityEnterView.b4 = keyboardButtonProto;
                    break;
                }
            case 20:
                v22 v22Var = (v22) this.b;
                ppb ppbVar = (ppb) this.c;
                qzc qzcVar = (qzc) this.d;
                int i2 = v22Var.Q2;
                if (ppbVar == null) {
                    sy6.e0(i2).Q1(qzcVar.id);
                    break;
                } else {
                    r3e r3eVar = new r3e();
                    r3eVar.bot = gj7.w1(i2).u1(qzcVar);
                    r3eVar.enabled = false;
                    ConnectionsManager.getInstance(i2).sendRequest(r3eVar, new wm(v22Var, ppbVar, (byte) 19), 66);
                    break;
                }
            case 22:
                m52 m52Var = (m52) this.b;
                k52 k52Var = (k52) this.c;
                ni2 ni2Var = (ni2) this.d;
                TextView textView = m52Var.m0;
                if (k52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim = k52Var.getText().toString().trim();
                    m52Var.H0 = TextUtils.isEmpty(trim) ? null : trim;
                    m52Var.I0 = !ni2Var.b();
                    if (TextUtils.isEmpty(m52Var.H0)) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(m52Var.H0);
                        textView.setVisibility(0);
                    }
                    m52Var.z0();
                    zeVar.dismiss();
                    m52Var.n0();
                    break;
                } else {
                    int i3 = -m52Var.K0;
                    m52Var.K0 = i3;
                    nm.F3(i3, k52Var, null);
                    break;
                }
            case 25:
                o82 o82Var = (o82) this.b;
                View view = (View) this.c;
                lq8 lq8Var = (lq8) this.d;
                view.setTag(null);
                o82Var.m0(view, lq8Var, false);
                break;
            case 27:
                lb2 lb2Var = (lb2) this.b;
                g1d g1dVar = (g1d) this.c;
                View view2 = (View) this.d;
                nb2 nb2Var = lb2Var.a.l3;
                if (g1dVar.editable) {
                    if (nb2Var.w0 == null) {
                        nb2Var.w0 = Boolean.valueOf(g1dVar.active);
                    }
                    g1dVar.active = !g1dVar.active;
                } else {
                    zrd zrdVar = new zrd();
                    i2c i2cVar = new i2c();
                    tub tubVar = nb2Var.b0;
                    i2cVar.channel_id = tubVar.id;
                    i2cVar.access_hash = tubVar.access_hash;
                    zrdVar.channel = i2cVar;
                    zrdVar.username = g1dVar.username;
                    boolean z = g1dVar.active;
                    zrdVar.active = !z;
                    nb2Var.getConnectionsManager().sendRequest(zrdVar, new ik1((Object) lb2Var, (Object) zrdVar, (Object) g1dVar, z, (byte) 2));
                    nb2Var.T.add(g1dVar.username);
                    ((ig1) view2).setLoading(true);
                }
                nb2Var.j0();
                break;
            default:
                dc2 dc2Var = (dc2) this.b;
                vub vubVar = (vub) this.c;
                tub tubVar2 = (tub) this.d;
                if (vubVar.hidden_prehistory) {
                    dc2Var.getMessagesController().w5(tubVar2.id, false);
                }
                dc2Var.l0(tubVar2, null);
                break;
        }
    }

    @Override // tm3
    public final boolean w(zm3 zm3Var) {
        return false;
    }

    public /* synthetic */ ag(boolean[] zArr, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = zArr;
        this.b = obj;
        this.d = obj2;
    }

    @Override // bf9
    public final void j() {
    }

    @Override // bf9
    public final void p(float f) {
    }

    @Override // rl7
    public final void run(long j) {
        ((lf2) this.b).s0((y2c) this.c, (TwoStepVerificationActivity) this.d, j);
    }
}
