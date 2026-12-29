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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag implements m7, a08, ng9, nv2, re, gd8, tg9, d66, ok, td9, xd0, um3, z52, wm7 {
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
                ((yv1) obj3).I9((xb7) obj2, (dc7) obj, i, i2);
                break;
            case 12:
                yv1 yv1Var = (yv1) obj3;
                yv1Var.getClass();
                yv1Var.Kb((ntb) obj2, z, i, ((Long) obj).longValue());
                break;
            case 13:
                yv1 yv1Var2 = (yv1) obj3;
                zuc zucVar = (zuc) obj2;
                dc7 dc7Var = (dc7) obj;
                if (z) {
                    uk m = uk.m(zucVar != null ? zucVar.price : null);
                    long j = i;
                    zuc zucVar2 = new zuc();
                    if (m != null && !m.l()) {
                        zucVar2.price = m.q();
                    }
                    if (j > 0) {
                        zucVar2.schedule_date = (int) j;
                        zucVar2.flags |= 1;
                    }
                    if (dc7Var != null && dc7Var.k != null) {
                        yv1Var2.getMessagesController().e(dc7Var, zucVar2);
                        break;
                    }
                }
                break;
            case 23:
                b62 b62Var = (b62) obj3;
                b62Var.I0.c((TLRPC.TL_messageMediaGeo) obj2, b62Var.J0, z, i, ((Long) obj).longValue());
                b62Var.d.W(true);
                break;
            default:
                p82 p82Var = (p82) obj3;
                p82Var.y0.a((TLRPC.TL_messageMediaToDo) obj2, null, null, null, z, i, ((Long) obj).longValue());
                p82Var.d.W(true);
                break;
        }
    }

    @Override // um3
    public final boolean K() {
        return false;
    }

    @Override // d66
    public final void a(String str) {
        yv1 yv1Var = (yv1) this.b;
        as0 as0Var = (as0) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        String language = fj6.D0().y.getLanguage();
        if (str == null || ((str.equals(language) && !str.equals("und")) || zn9.k0().contains(str))) {
            as0Var.setClickable(false);
        } else {
            as0Var.setOnClickListener(new yi(yv1Var, str, language, charSequence, as0Var, (byte) 4));
        }
    }

    @Override // nv2
    public final void b(fk0 fk0Var) {
        dbc dbcVar = (dbc) this.b;
        Purchase purchase = (Purchase) this.c;
        Runnable runnable = (Runnable) this.d;
        StringBuilder sb = new StringBuilder("BillingController consumeGiftPurchase ");
        sb.append(dbcVar);
        sb.append(" ");
        sb.append(purchase.a());
        sb.append(" ");
        sb.append(purchase.b());
        sb.append(" done: ");
        int i = fk0Var.a;
        sb.append(i == 0 ? "OK" : Integer.valueOf(i));
        sb.append(" ");
        y69.r(fk0Var.c, sb);
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // z52
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        i92 i92Var = (i92) this.b;
        nm0 nm0Var = (nm0) this.c;
        w22 w22Var = (w22) this.d;
        fs9 fs9Var = i92Var.N;
        if (messageMedia == null || messageMedia.geo == null) {
            return;
        }
        uq9 uq9Var = fs9Var.U3;
        if (uq9Var != null) {
            uq9Var.d();
        }
        TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) nm0Var.b;
        pageblockmap.geo = messageMedia.geo;
        pageblockmap.zoom = 15;
        if (pageblockmap.w <= 0 || pageblockmap.h <= 0) {
            pageblockmap.w = 600;
            pageblockmap.h = 400;
        }
        uq9 uq9Var2 = fs9Var.U3;
        if (uq9Var2 != null) {
            uq9Var2.h();
        }
        i92Var.s0(true);
        w22Var.W(true);
        fs9Var.post(new v82(i92Var, nm0Var, (byte) 0));
    }

    @Override // gd8
    public final void d(int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                iy0 iy0Var = (iy0) obj3;
                x48 x48Var = (x48) obj2;
                String str = (String) obj;
                if (i != 3) {
                    x48Var.dismiss();
                }
                iy0Var.d.H.D(str, zt6.C(i).toLowerCase(Locale.ROOT), false);
                break;
            default:
                x48 x48Var2 = (x48) obj3;
                q32 q32Var = (q32) obj2;
                String str2 = (String) obj;
                if (i != 3) {
                    x48Var2.dismiss();
                }
                q32Var.getWebViewContainer().D(str2, zt6.C(i).toLowerCase(Locale.ROOT), false);
                break;
        }
    }

    @Override // tg9
    public final boolean e(float f, float f2, int i, final View view) {
        String str;
        final b91 b91Var = (b91) this.b;
        ch9 ch9Var = (ch9) this.c;
        e eVar = (e) this.d;
        q91 q91Var = b91Var.f;
        c91 c91Var = (c91) ch9Var.getAdapter();
        final j91 j91Var = (j91) c91Var.e.get(i);
        final byte b = 1;
        if (!(view instanceof h91) && !(view instanceof qsa)) {
            f91 f91Var = q91Var.J;
            if (f91Var != null) {
                f91Var.a(j91Var.c, j91Var.d, true);
            }
            return true;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(q91Var.getContext(), null);
        if (view instanceof qsa) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_view_file, fj6.M0(2131752591, null), false, null).setOnClickListener(new yi(b91Var, j91Var, c91Var, ch9Var, view, (byte) 2));
            str = null;
        } else {
            final byte b2 = 0;
            if (((h91) view).b.getChildAt(0) instanceof yoa) {
                str = null;
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_played, fj6.M0(2131746751, null), false, null).setOnClickListener(new View.OnClickListener() { // from class: z81
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b2;
                        View view3 = view;
                        j91 j91Var2 = j91Var;
                        b91 b91Var2 = b91Var;
                        switch (b3) {
                            case 0:
                                b91Var2.f.b(j91Var2.d, (h91) view3);
                                m8 m8Var = b91Var2.a;
                                if (m8Var != null) {
                                    m8Var.d(true);
                                    break;
                                }
                                break;
                            default:
                                b91Var2.f.b(j91Var2.d, (h91) view3);
                                m8 m8Var2 = b91Var2.a;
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
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_view_file, fj6.M0(2131752591, null), false, null).setOnClickListener(new View.OnClickListener() { // from class: z81
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b;
                        View view3 = view;
                        j91 j91Var2 = j91Var;
                        b91 b91Var2 = b91Var;
                        switch (b3) {
                            case 0:
                                b91Var2.f.b(j91Var2.d, (h91) view3);
                                m8 m8Var = b91Var2.a;
                                if (m8Var != null) {
                                    m8Var.d(true);
                                    break;
                                }
                                break;
                            default:
                                b91Var2.f.b(j91Var2.d, (h91) view3);
                                m8 m8Var2 = b91Var2.a;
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
        w81 w81Var = j91Var.d;
        if (w81Var.b != 0 && w81Var.g != 0) {
            r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_viewintopic, fj6.M0(2131742963, str), false, null).setOnClickListener(new b0(b91Var, j91Var, eVar, (byte) 12));
        }
        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_select, fj6.M0(!q91Var.h.j.contains(j91Var.d) ? 2131745195 : 2131751381, str), false, null).setOnClickListener(new s(b91Var, j91Var, (byte) 28));
        b91Var.a = qk.N(eVar, actionBarPopupWindow$ActionBarPopupWindowLayout, view, (int) f, (int) f2);
        q91Var.getRootView().dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        return true;
    }

    @Override // a08
    public final void f(c08 c08Var, int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                qk.g(null, null, 0L, 0L, 0, (c08) obj3, (qj) obj2, (sj) obj);
                break;
            default:
                qk.g(null, null, 0L, 0L, 0, (c08) obj3, (yj) obj2, (zj) obj);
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
                pd2 pd2Var = (pd2) obj2;
                k2d k2dVar = (k2d) obj;
                int ordinal = ee0Var.ordinal();
                if (ordinal == 0) {
                    kv1Var.k(k2dVar, false);
                    break;
                } else if (ordinal == 3) {
                    kv1Var.h(pd2Var, k2dVar);
                    break;
                } else if (ordinal == 4) {
                    kv1Var.b(k2dVar);
                    break;
                } else if (ordinal == 5) {
                    kv1Var.a.Na(k2dVar);
                    break;
                }
                break;
            default:
                bxb bxbVar = (bxb) obj2;
                pd2 pd2Var2 = (pd2) obj;
                int ordinal2 = ee0Var.ordinal();
                if (ordinal2 == 0) {
                    kv1Var.i(bxbVar);
                    break;
                } else if (ordinal2 != 1 && ordinal2 != 2) {
                    if (ordinal2 == 4) {
                        kv1Var.a(bxbVar);
                        break;
                    } else if (ordinal2 == 5) {
                        kv1Var.a.La(bxbVar);
                        break;
                    }
                } else {
                    kv1Var.g(pd2Var2, bxbVar, 0, false);
                    break;
                }
                break;
        }
    }

    @Override // m7
    public final void h(int i) {
        ok okVar = (ok) this.b;
        boolean[] zArr = (boolean[]) this.c;
        j75 j75Var = (j75) this.d;
        if (i == 1) {
            okVar.C(2147483646, 0, zArr[0]);
            ((dz0) j75Var.b).z0.run();
        }
    }

    @Override // td9
    public final void i(vd9 vd9Var, int i) {
        int i2;
        FrameLayout frameLayout = (FrameLayout) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        int[] iArr = (int[]) this.d;
        if (frameLayout != null) {
            int measuredWidth = frameLayout.getMeasuredWidth();
            int measuredHeight = frameLayout.getMeasuredHeight();
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(vd9Var.getMeasuredWidth(), TLObject.FLAG_30), 0);
            i2 = frameLayout.getMeasuredHeight() + nm.M(8.0f);
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_30));
        } else {
            i2 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], y69.v(52.0f, i2, i), true);
    }

    @Override // ng9
    public final int run() {
        e eVar = (e) this.b;
        String str = (String) this.c;
        ch9 ch9Var = (ch9) this.d;
        int i = -1;
        try {
            Field declaredField = eVar.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            xb6 xb6Var = (xb6) ch9Var.getLayoutManager();
            i = declaredField.getInt(eVar);
            xb6Var.g1(i, nm.M(60.0f));
            declaredField.setAccessible(false);
            return i;
        } catch (Throwable unused) {
            return i;
        }
    }

    @Override // um3
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
        dc7 dc7Var = (dc7) this.c;
        TL_keyboard.TL_inlineButtonTypeSwitchInline tL_inlineButtonTypeSwitchInline = (TL_keyboard.TL_inlineButtonTypeSwitchInline) this.d;
        float f = ChatActivityEnterView.s9;
        yv1 yv1Var = chatActivityEnterView.H3;
        TLRPC.Message message = dc7Var.k;
        long j = message.from_id.user_id;
        long j2 = message.via_bot_id;
        if (j2 != 0) {
            j = j2;
        }
        k2d b2 = mk7.w1(chatActivityEnterView.V.a).b2(Long.valueOf(j));
        if (b2 == null) {
            an3Var.finishFragment();
            return true;
        }
        long j3 = ((bn7) arrayList.get(0)).a;
        zz6.e0(chatActivityEnterView.U).W1(j3, 0L, "@" + faf.p(b2) + " " + tL_inlineButtonTypeSwitchInline.query, null, null, null, null, 0L, true, false, null);
        if (j3 == chatActivityEnterView.I3) {
            an3Var.finishFragment();
            return true;
        }
        if (gj3.B(j3)) {
            an3Var.finishFragment();
            return true;
        }
        Bundle bundle = new Bundle();
        if (gj3.D(j3)) {
            bundle.putLong("user_id", j3);
        } else {
            bundle.putLong("chat_id", -j3);
        }
        if (mk7.w1(chatActivityEnterView.V.a).C(bundle, an3Var, null, null)) {
            if (!yv1Var.presentFragment(new yv1(bundle), true)) {
                an3Var.finishFragment();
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
                    ug4.g(e, true);
                }
                zArr[0] = true;
                Boolean bool = Boolean.FALSE;
                pv0Var.a(bool, bool);
                break;
            case 6:
                boolean[] zArr2 = (boolean[]) this.c;
                JsPromptResult jsPromptResult = (JsPromptResult) this.b;
                ox3 ox3Var = (ox3) this.d;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    jsPromptResult.confirm(ox3Var.getText().toString());
                    break;
                }
                break;
            case 8:
                boolean[] zArr3 = (boolean[]) this.c;
                ubf ubfVar = (ubf) this.b;
                ze[] zeVarArr = (ze[]) this.d;
                zArr3[0] = true;
                ubfVar.a(Boolean.FALSE);
                zeVarArr[0].dismiss();
                break;
            case 17:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                dc7 dc7Var = (dc7) this.c;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) this.d;
                float f = ChatActivityEnterView.s9;
                Activity activity2 = chatActivityEnterView.G3;
                if (activity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) {
                    oha.B(chatActivityEnterView.U).n0(dc7Var, keyboardButtonProto);
                    break;
                } else {
                    activity2.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                    chatActivityEnterView.a4 = dc7Var;
                    chatActivityEnterView.b4 = keyboardButtonProto;
                    break;
                }
            case 20:
                w22 w22Var = (w22) this.b;
                wrb wrbVar = (wrb) this.c;
                k2d k2dVar = (k2d) this.d;
                int i2 = w22Var.Q2;
                if (wrbVar == null) {
                    zz6.e0(i2).Q1(k2dVar.id);
                    break;
                } else {
                    o6e o6eVar = new o6e();
                    o6eVar.bot = mk7.w1(i2).u1(k2dVar);
                    o6eVar.enabled = false;
                    ConnectionsManager.getInstance(i2).sendRequest(o6eVar, new wm(w22Var, wrbVar, (byte) 19), 66);
                    break;
                }
            case 22:
                n52 n52Var = (n52) this.b;
                l52 l52Var = (l52) this.c;
                oi2 oi2Var = (oi2) this.d;
                TextView textView = n52Var.m0;
                if (l52Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim = l52Var.getText().toString().trim();
                    n52Var.H0 = TextUtils.isEmpty(trim) ? null : trim;
                    n52Var.I0 = !oi2Var.b();
                    if (TextUtils.isEmpty(n52Var.H0)) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(n52Var.H0);
                        textView.setVisibility(0);
                    }
                    n52Var.z0();
                    zeVar.dismiss();
                    n52Var.n0();
                    break;
                } else {
                    int i3 = -n52Var.K0;
                    n52Var.K0 = i3;
                    nm.F3(i3, l52Var, null);
                    break;
                }
            case 25:
                p82 p82Var = (p82) this.b;
                View view = (View) this.c;
                ds8 ds8Var = (ds8) this.d;
                view.setTag(null);
                p82Var.m0(view, ds8Var, false);
                break;
            case 27:
                mb2 mb2Var = (mb2) this.b;
                a4d a4dVar = (a4d) this.c;
                View view2 = (View) this.d;
                ob2 ob2Var = mb2Var.a.l3;
                if (a4dVar.editable) {
                    if (ob2Var.w0 == null) {
                        ob2Var.w0 = Boolean.valueOf(a4dVar.active);
                    }
                    a4dVar.active = !a4dVar.active;
                } else {
                    uud uudVar = new uud();
                    z4c z4cVar = new z4c();
                    bxb bxbVar = ob2Var.b0;
                    z4cVar.channel_id = bxbVar.id;
                    z4cVar.access_hash = bxbVar.access_hash;
                    uudVar.channel = z4cVar;
                    uudVar.username = a4dVar.username;
                    boolean z = a4dVar.active;
                    uudVar.active = !z;
                    ob2Var.getConnectionsManager().sendRequest(uudVar, new jk1((Object) mb2Var, (Object) uudVar, (Object) a4dVar, z, (byte) 2));
                    ob2Var.T.add(a4dVar.username);
                    ((jg1) view2).setLoading(true);
                }
                ob2Var.j0();
                break;
            default:
                ec2 ec2Var = (ec2) this.b;
                dxb dxbVar = (dxb) this.c;
                bxb bxbVar2 = (bxb) this.d;
                if (dxbVar.hidden_prehistory) {
                    ec2Var.getMessagesController().u5(bxbVar2.id, false);
                }
                ec2Var.l0(bxbVar2, null);
                break;
        }
    }

    @Override // um3
    public final boolean w(an3 an3Var) {
        return false;
    }

    public /* synthetic */ ag(boolean[] zArr, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = zArr;
        this.b = obj;
        this.d = obj2;
    }

    @Override // tg9
    public final void j() {
    }

    @Override // tg9
    public final void p(float f) {
    }

    @Override // wm7
    public final void run(long j) {
        ((mf2) this.b).s0((p5c) this.c, (TwoStepVerificationActivity) this.d, j);
    }
}
