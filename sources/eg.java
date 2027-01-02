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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class eg implements o7, et7, l79, bt2, te, b68, r79, p06, qk, u49, rd0, xj3, i42, bg7 {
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

    @Override // xj3
    public final boolean I() {
        return false;
    }

    @Override // p06
    public final void a(String str) {
        ku1 ku1Var = (ku1) this.b;
        pr0 pr0Var = (pr0) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        String language = md6.D0().y.getLanguage();
        if (str == null || ((str.equals(language) && !str.equals("und")) || re9.i0().contains(str))) {
            pr0Var.setClickable(false);
        } else {
            pr0Var.setOnClickListener(new aj(ku1Var, str, language, charSequence, pr0Var, (byte) 4));
        }
    }

    @Override // bt2
    public final void b(yj0 yj0Var) {
        r5c r5cVar = (r5c) this.b;
        Purchase purchase = (Purchase) this.c;
        Runnable runnable = (Runnable) this.d;
        StringBuilder sb = new StringBuilder("BillingController consumeGiftPurchase ");
        sb.append(r5cVar);
        sb.append(" ");
        sb.append(purchase.a());
        sb.append(" ");
        sb.append(purchase.b());
        sb.append(" done: ");
        int i = yj0Var.a;
        sb.append(i == 0 ? "OK" : Integer.valueOf(i));
        sb.append(" ");
        s98.q(yj0Var.c, sb);
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // b68
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                mi4 mi4Var = (mi4) obj3;
                xx7 xx7Var = (xx7) obj2;
                String str = (String) obj;
                if (i != 3) {
                    xx7Var.dismiss();
                }
                ((xx0) mi4Var.e).H.D(str, tm6.C(i).toLowerCase(Locale.ROOT), false);
                break;
            default:
                xx7 xx7Var2 = (xx7) obj3;
                z12 z12Var = (z12) obj2;
                String str2 = (String) obj;
                if (i != 3) {
                    xx7Var2.dismiss();
                }
                z12Var.getWebViewContainer().D(str2, tm6.C(i).toLowerCase(Locale.ROOT), false);
                break;
        }
    }

    @Override // i42
    public final void d(fec fecVar, int i, boolean z, int i2, long j) {
        k72 k72Var = (k72) this.b;
        em0 em0Var = (em0) this.c;
        f12 f12Var = (f12) this.d;
        ni9 ni9Var = k72Var.N;
        if (fecVar == null || fecVar.geo == null) {
            return;
        }
        gh9 gh9Var = ni9Var.U3;
        if (gh9Var != null) {
            gh9Var.d();
        }
        wjc wjcVar = (wjc) em0Var.b;
        wjcVar.geo = fecVar.geo;
        wjcVar.zoom = 15;
        if (wjcVar.w <= 0 || wjcVar.h <= 0) {
            wjcVar.w = 600;
            wjcVar.h = 400;
        }
        gh9 gh9Var2 = ni9Var.U3;
        if (gh9Var2 != null) {
            gh9Var2.h();
        }
        k72Var.s0(true);
        f12Var.V(true);
        ni9Var.post(new y62(k72Var, em0Var, (byte) 0));
    }

    @Override // u49
    public final void e(w49 w49Var, int i) {
        int i2;
        FrameLayout frameLayout = (FrameLayout) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        int[] iArr = (int[]) this.d;
        if (frameLayout != null) {
            int measuredWidth = frameLayout.getMeasuredWidth();
            int measuredHeight = frameLayout.getMeasuredHeight();
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(w49Var.getMeasuredWidth(), TLObject.FLAG_30), 0);
            i2 = frameLayout.getMeasuredHeight() + pm.M(8.0f);
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_30));
        } else {
            i2 = 0;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], s98.u(52.0f, i2, i), true);
    }

    @Override // et7
    public final void f(gt7 gt7Var, int i) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                sk.g(null, null, 0L, 0L, 0, (gt7) obj3, (sj) obj2, (uj) obj);
                break;
            default:
                sk.g(null, null, 0L, 0L, 0, (gt7) obj3, (ak) obj2, (bk) obj);
                break;
        }
    }

    @Override // r79
    public final boolean g(float f, float f2, int i, final View view) {
        String str;
        final j81 j81Var = (j81) this.b;
        a89 a89Var = (a89) this.c;
        e eVar = (e) this.d;
        y81 y81Var = j81Var.f;
        k81 k81Var = (k81) a89Var.getAdapter();
        final r81 r81Var = (r81) k81Var.e.get(i);
        final byte b = 1;
        if (!(view instanceof p81) && !(view instanceof bha)) {
            n81 n81Var = y81Var.J;
            if (n81Var != null) {
                n81Var.r(r81Var.c, r81Var.d, true);
            }
            return true;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(y81Var.getContext(), null);
        if (view instanceof bha) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_view_file, md6.M0(2131752591, null), false, null).setOnClickListener(new aj(j81Var, r81Var, k81Var, a89Var, view, (byte) 2));
            str = null;
        } else {
            final byte b2 = 0;
            if (((p81) view).b.getChildAt(0) instanceof wda) {
                str = null;
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_played, md6.M0(2131746751, null), false, null).setOnClickListener(new View.OnClickListener() { // from class: h81
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b2;
                        View view3 = view;
                        r81 r81Var2 = r81Var;
                        j81 j81Var2 = j81Var;
                        switch (b3) {
                            case 0:
                                j81Var2.f.b(r81Var2.d, (p81) view3);
                                o8 o8Var = j81Var2.a;
                                if (o8Var != null) {
                                    o8Var.d(true);
                                    break;
                                }
                                break;
                            default:
                                j81Var2.f.b(r81Var2.d, (p81) view3);
                                o8 o8Var2 = j81Var2.a;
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
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_view_file, md6.M0(2131752591, null), false, null).setOnClickListener(new View.OnClickListener() { // from class: h81
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b3 = b;
                        View view3 = view;
                        r81 r81Var2 = r81Var;
                        j81 j81Var2 = j81Var;
                        switch (b3) {
                            case 0:
                                j81Var2.f.b(r81Var2.d, (p81) view3);
                                o8 o8Var = j81Var2.a;
                                if (o8Var != null) {
                                    o8Var.d(true);
                                    break;
                                }
                                break;
                            default:
                                j81Var2.f.b(r81Var2.d, (p81) view3);
                                o8 o8Var2 = j81Var2.a;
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
        e81 e81Var = r81Var.d;
        if (e81Var.b != 0 && e81Var.g != 0) {
            t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_viewintopic, md6.M0(2131742899, str), false, null).setOnClickListener(new b0(j81Var, r81Var, eVar, (byte) 12));
        }
        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_select, md6.M0(!y81Var.h.j.contains(r81Var.d) ? 2131745195 : 2131751381, str), false, null).setOnClickListener(new s(j81Var, r81Var, (byte) 28));
        j81Var.a = sk.N(eVar, actionBarPopupWindow$ActionBarPopupWindowLayout, view, (int) f, (int) f2);
        y81Var.getRootView().dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
        return true;
    }

    @Override // rd0
    public final void i(yd0 yd0Var) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        wt1 wt1Var = (wt1) this.b;
        switch (b) {
            case 15:
                nb2 nb2Var = (nb2) obj2;
                w8d w8dVar = (w8d) obj;
                int ordinal = yd0Var.ordinal();
                if (ordinal == 0) {
                    wt1Var.j(w8dVar, false);
                    break;
                } else if (ordinal == 3) {
                    wt1Var.h(nb2Var, w8dVar);
                    break;
                } else if (ordinal == 4) {
                    wt1Var.b(w8dVar);
                    break;
                } else if (ordinal == 5) {
                    wt1Var.a.Na(w8dVar);
                    break;
                }
                break;
            default:
                jlb jlbVar = (jlb) obj2;
                nb2 nb2Var2 = (nb2) obj;
                int ordinal2 = yd0Var.ordinal();
                if (ordinal2 == 0) {
                    wt1Var.i(jlbVar);
                    break;
                } else if (ordinal2 != 1 && ordinal2 != 2) {
                    if (ordinal2 == 4) {
                        wt1Var.a(jlbVar);
                        break;
                    } else if (ordinal2 == 5) {
                        wt1Var.a.La(jlbVar);
                        break;
                    }
                } else {
                    wt1Var.g(nb2Var2, jlbVar, 0, false);
                    break;
                }
                break;
        }
    }

    @Override // o7
    public final void o(int i) {
        qk qkVar = (qk) this.b;
        boolean[] zArr = (boolean[]) this.c;
        t25 t25Var = (t25) this.d;
        if (i == 1) {
            qkVar.y(2147483646, 0, zArr[0]);
            ((ny0) t25Var.a).z0.run();
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        switch (this.a) {
            case 5:
                Activity activity = (Activity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                av0 av0Var = (av0) this.d;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    activity.startActivity(intent);
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                zArr[0] = true;
                Boolean bool = Boolean.FALSE;
                av0Var.a(bool, bool);
                break;
            case 6:
                boolean[] zArr2 = (boolean[]) this.c;
                JsPromptResult jsPromptResult = (JsPromptResult) this.b;
                ou3 ou3Var = (ou3) this.d;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    jsPromptResult.confirm(ou3Var.getText().toString());
                    break;
                }
                break;
            case 8:
                boolean[] zArr3 = (boolean[]) this.c;
                xjf xjfVar = (xjf) this.b;
                bf[] bfVarArr = (bf[]) this.d;
                zArr3[0] = true;
                xjfVar.a(Boolean.FALSE);
                bfVarArr[0].dismiss();
                break;
            case 17:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                n57 n57Var = (n57) this.c;
                q7c q7cVar = (q7c) this.d;
                float f = ChatActivityEnterView.s9;
                Activity activity2 = chatActivityEnterView.G3;
                if (activity2.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) {
                    u6a.B(chatActivityEnterView.U).n0(n57Var, q7cVar);
                    break;
                } else {
                    activity2.requestPermissions(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 2);
                    chatActivityEnterView.a4 = n57Var;
                    chatActivityEnterView.b4 = q7cVar;
                    break;
                }
            case 20:
                f12 f12Var = (f12) this.b;
                efb efbVar = (efb) this.c;
                w8d w8dVar = (w8d) this.d;
                int i2 = f12Var.Q2;
                if (efbVar == null) {
                    ut6.e0(i2).Q1(w8dVar.id);
                    break;
                } else {
                    xfe xfeVar = new xfe();
                    xfeVar.bot = rd7.w1(i2).u1(w8dVar);
                    xfeVar.enabled = false;
                    ConnectionsManager.getInstance(i2).sendRequest(xfeVar, new ym(f12Var, efbVar, (byte) 19), 66);
                    break;
                }
            case 22:
                w32 w32Var = (w32) this.b;
                u32 u32Var = (u32) this.c;
                gg2 gg2Var = (gg2) this.d;
                TextView textView = w32Var.m0;
                if (u32Var.getText().toString().getBytes(StandardCharsets.UTF_8).length <= 960) {
                    String trim = u32Var.getText().toString().trim();
                    w32Var.H0 = TextUtils.isEmpty(trim) ? null : trim;
                    w32Var.I0 = !gg2Var.b();
                    if (TextUtils.isEmpty(w32Var.H0)) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(w32Var.H0);
                        textView.setVisibility(0);
                    }
                    w32Var.z0();
                    bfVar.dismiss();
                    w32Var.n0();
                    break;
                } else {
                    int i3 = -w32Var.K0;
                    w32Var.K0 = i3;
                    pm.F3(i3, u32Var, null);
                    break;
                }
            case 25:
                s62 s62Var = (s62) this.b;
                View view = (View) this.c;
                jk8 jk8Var = (jk8) this.d;
                view.setTag(null);
                s62Var.m0(view, jk8Var, false);
                break;
            case 27:
                kf1 kf1Var = (kf1) this.b;
                wad wadVar = (wad) this.c;
                View view2 = (View) this.d;
                m92 m92Var = ((l92) kf1Var.b).l3;
                if (wadVar.editable) {
                    if (m92Var.w0 == null) {
                        m92Var.w0 = Boolean.valueOf(wadVar.active);
                    }
                    wadVar.active = !wadVar.active;
                } else {
                    b4e b4eVar = new b4e();
                    iyb iybVar = new iyb();
                    jlb jlbVar = m92Var.b0;
                    iybVar.channel_id = jlbVar.id;
                    iybVar.access_hash = jlbVar.access_hash;
                    b4eVar.channel = iybVar;
                    b4eVar.username = wadVar.username;
                    boolean z = wadVar.active;
                    b4eVar.active = !z;
                    m92Var.getConnectionsManager().sendRequest(b4eVar, new mj1((Object) kf1Var, (Object) b4eVar, (Object) wadVar, z, (byte) 2));
                    m92Var.T.add(wadVar.username);
                    ((of1) view2).setLoading(true);
                }
                m92Var.h0();
                break;
            default:
                ba2 ba2Var = (ba2) this.b;
                nlb nlbVar = (nlb) this.c;
                jlb jlbVar2 = (jlb) this.d;
                if (nlbVar.hidden_prehistory) {
                    ba2Var.getMessagesController().u5(jlbVar2.id, false);
                }
                ba2Var.j0(jlbVar2, null);
                break;
        }
    }

    @Override // l79
    public final int run() {
        e eVar = (e) this.b;
        String str = (String) this.c;
        a89 a89Var = (a89) this.d;
        int i = -1;
        try {
            Field declaredField = eVar.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            h66 h66Var = (h66) a89Var.getLayoutManager();
            i = declaredField.getInt(eVar);
            h66Var.g1(i, pm.M(60.0f));
            declaredField.setAccessible(false);
            return i;
        } catch (Throwable unused) {
            return i;
        }
    }

    @Override // xj3
    public final boolean s(dk3 dk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, n6f n6fVar) {
        ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
        n57 n57Var = (n57) this.c;
        hxb hxbVar = (hxb) this.d;
        float f = ChatActivityEnterView.s9;
        ku1 ku1Var = chatActivityEnterView.H3;
        a9c a9cVar = n57Var.k;
        long j = a9cVar.from_id.user_id;
        long j2 = a9cVar.via_bot_id;
        if (j2 != 0) {
            j = j2;
        }
        w8d b2 = rd7.w1(chatActivityEnterView.V.a).b2(Long.valueOf(j));
        if (b2 == null) {
            dk3Var.finishFragment();
            return true;
        }
        long j3 = ((gg7) arrayList.get(0)).a;
        ut6.e0(chatActivityEnterView.U).W1(j3, 0L, "@" + hif.p(b2) + " " + hxbVar.query, null, null, null, null, 0L, true, false, null);
        if (j3 == chatActivityEnterView.I3) {
            dk3Var.finishFragment();
            return true;
        }
        if (pth.B(j3)) {
            dk3Var.finishFragment();
            return true;
        }
        Bundle bundle = new Bundle();
        if (pth.D(j3)) {
            bundle.putLong("user_id", j3);
        } else {
            bundle.putLong("chat_id", -j3);
        }
        if (rd7.w1(chatActivityEnterView.V.a).C(bundle, dk3Var, null, null)) {
            if (!ku1Var.presentFragment(new ku1(bundle), true)) {
                dk3Var.finishFragment();
                return true;
            }
            if (!pm.S1()) {
                ku1Var.removeSelfFromStack();
            }
        }
        return true;
    }

    @Override // xj3
    public final boolean w(dk3 dk3Var) {
        return false;
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                ((ku1) obj3).I9((i57) obj2, (n57) obj, i, i2);
                break;
            case 12:
                ku1 ku1Var = (ku1) obj3;
                ku1Var.getClass();
                ku1Var.Kb((ghb) obj2, z, i, ((Long) obj).longValue());
                break;
            case 13:
                ku1 ku1Var2 = (ku1) obj3;
                g1d g1dVar = (g1d) obj2;
                n57 n57Var = (n57) obj;
                if (z) {
                    wk m = wk.m(g1dVar != null ? g1dVar.price : null);
                    long j = i;
                    g1d g1dVar2 = new g1d();
                    if (m != null && !m.l()) {
                        g1dVar2.price = m.q();
                    }
                    if (j > 0) {
                        g1dVar2.schedule_date = (int) j;
                        g1dVar2.flags |= 1;
                    }
                    if (n57Var != null && n57Var.k != null) {
                        ku1Var2.getMessagesController().e(n57Var, g1dVar2);
                        break;
                    }
                }
                break;
            case 23:
                k42 k42Var = (k42) obj3;
                k42Var.I0.d((pec) obj2, k42Var.J0, z, i, ((Long) obj).longValue());
                k42Var.d.V(true);
                break;
            default:
                s62 s62Var = (s62) obj3;
                s62Var.y0.a((efc) obj2, null, null, null, z, i, ((Long) obj).longValue());
                s62Var.d.V(true);
                break;
        }
    }

    public /* synthetic */ eg(boolean[] zArr, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = zArr;
        this.b = obj;
        this.d = obj2;
    }

    @Override // r79
    public final void h() {
    }

    @Override // r79
    public final void m(float f) {
    }

    @Override // bg7
    public final void run(long j) {
        ((hd2) this.b).s0((yyb) this.c, (TwoStepVerificationActivity) this.d, j);
    }
}
