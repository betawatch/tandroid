// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.Components.s;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.o;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class av implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ av(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        wx1 wx1Var;
        final jwa jwaVar = (jwa) this.b;
        oo3 oo3Var = jwaVar.n1;
        boolean z = jwaVar.b2;
        Activity activity = jwaVar.a2;
        final byte b = 0;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(jwaVar.getContext());
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        byte b3 = 2;
        if (jwaVar.H1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, jwaVar.K0);
            if (z) {
                f8c.h(d7c.Og, jwaVar.K0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new sva(jwaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new eva(jwaVar, b3));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final c8 c8Var = new c8(1, jwaVar.K0, jwaVar.getContext(), true, false);
            if (z) {
                c8Var.setTextColor(d7c.u0(d7c.Wg, jwaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, eff.o(-1, 48));
            c8Var.k(uo6.M0(2131744887, null), 0, null);
            jwaVar.C2 = true;
            c8Var.setChecked(true);
            final c8 c8Var2 = new c8(1, jwaVar.K0, jwaVar.getContext(), false, true);
            if (z) {
                c8Var2.setTextColor(d7c.u0(d7c.Wg, jwaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, eff.o(-1, 48));
            c8Var2.k(uo6.M0(2131748950, null), 0, null);
            c8Var2.setChecked(!jwaVar.C2);
            c8Var.setOnClickListener(new View.OnClickListener() { // from class: hva
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    jwa jwaVar2 = jwaVar;
                    switch (b4) {
                        case 0:
                            jwaVar2.C2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!jwaVar2.C2);
                            break;
                        default:
                            jwaVar2.C2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!jwaVar2.C2);
                            break;
                    }
                }
            });
            c8Var2.setOnClickListener(new View.OnClickListener() { // from class: hva
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    jwa jwaVar2 = jwaVar;
                    switch (b4) {
                        case 0:
                            jwaVar2.C2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!jwaVar2.C2);
                            break;
                        default:
                            jwaVar2.C2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!jwaVar2.C2);
                            break;
                    }
                }
            });
            jwa.M0(actionBarPopupWindow$ActionBarPopupWindowLayout, d7c.C5, jwaVar.K0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, eff.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, jwaVar.K0);
        if (z) {
            f8c.h(d7c.Og, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new sva(jwaVar, (byte) 1));
        byte b4 = 3;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new eva(jwaVar, b4));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        c8 c8Var3 = new c8(0, jwaVar.K0, jwaVar.getContext(), true, true);
        if (z) {
            c8Var3.setTextColor(d7c.u0(d7c.Wg, jwaVar.K0));
            c8Var3.setIconColor(d7c.u0(d7c.B6, jwaVar.K0));
        }
        c8Var3.k(uo6.M0(2131745139, null), R.drawable.input_notify_off, null);
        c8Var3.setMinimumWidth(cn.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var3, eff.o(-1, 48));
        c8Var3.setOnClickListener(new dva(jwaVar, b3));
        c8 c8Var4 = new c8(0, jwaVar.K0, jwaVar.getContext(), true, true);
        if (z) {
            c8Var4.setTextColor(d7c.u0(d7c.Wg, jwaVar.K0));
            c8Var4.setIconColor(d7c.u0(d7c.B6, jwaVar.K0));
        }
        c8Var4.k(uo6.M0(2131745157, null), R.drawable.msg_send, null);
        c8Var4.setMinimumWidth(cn.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var4, eff.o(-1, 48));
        c8Var4.setOnClickListener(new dva(jwaVar, b4));
        jwa.M0(actionBarPopupWindow$ActionBarPopupWindowLayout2, d7c.C5, jwaVar.K0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, eff.o(-1, -2));
        o8 o8Var = new o8(linearLayout, -2, -2);
        jwaVar.D2 = o8Var;
        o8Var.b = false;
        o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        jwaVar.D2.setOutsideTouchable(true);
        jwaVar.D2.setClippingEnabled(true);
        jwaVar.D2.setInputMethodMode(2);
        jwaVar.D2.setSoftInputMode(0);
        jwaVar.D2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = xwa.a;
        SharedPreferences.Editor edit = cq7.g1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
        jwaVar.D2.setFocusable(true);
        int[] iArr = new int[2];
        oo3Var.getLocationInWindow(iArr);
        jwaVar.D2.showAtLocation(oo3Var, 51, cn.M(8.0f) + ((oo3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), (!jwaVar.d || (wx1Var = jwaVar.Z1) == null || wx1Var.q1.getMeasuredHeight() <= cn.M(58.0f)) ? (iArr[1] - linearLayout.getMeasuredHeight()) - cn.M(2.0f) : oo3Var.getMeasuredHeight() + iArr[1]);
        jwaVar.D2.b();
        try {
            oo3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:191:0x0439, code lost:
    
        if (((e17) r6).g == null) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0445, code lost:
    
        if (r9.b() != false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0457, code lost:
    
        if (r8.isEmpty() != false) goto L205;
     */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x048e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0497 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x04bd  */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean] */
    @Override // android.view.View.OnLongClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onLongClick(View view) {
        ?? r8;
        int backgroundColor;
        WebBackForwardList webBackForwardList;
        e6a e6aVar;
        x5a x5aVar;
        byte b;
        TLRPC.User b2;
        boolean b3;
        boolean z;
        boolean z2;
        d76 I;
        ct8 ct8Var;
        boolean z3;
        boolean lambda$show$8;
        byte b4 = this.a;
        byte b5 = 17;
        byte b6 = 16;
        Object obj = this.b;
        byte b7 = 1;
        byte b8 = 0;
        switch (b4) {
            case 0:
                final o oVar = (o) obj;
                ArrayList arrayList = oVar.h0;
                if (oVar.y0[0] != null) {
                    float f = oVar.l0.Q.d;
                    sy syVar = oVar.O;
                    d76 I2 = d76.I(syVar != null ? syVar.c : oVar.j0, null, view);
                    if (xwa.q0) {
                        r8 = 0;
                        backgroundColor = d7c.v0(null, d7c.yl, false);
                    } else {
                        r8 = 0;
                        backgroundColor = oVar.y0[0].getBackgroundColor();
                    }
                    int v0 = xwa.q0 ? d7c.v0(null, d7c.A6, r8) : cn.B(oVar.y0[r8].getBackgroundColor()) >= 0.721f ? -16777216 : -1;
                    int q1 = d7c.q1(0.65f, v0);
                    gy0 webView = oVar.y0[r8].getWebView();
                    if (webView != null) {
                        WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
                        int currentIndex = copyBackForwardList.getCurrentIndex();
                        if (copyBackForwardList.getCurrentIndex() > 0) {
                            int i = 0;
                            while (i < currentIndex) {
                                WebHistoryItem itemAtIndex = copyBackForwardList.getItemAtIndex(i);
                                I2.b(0, itemAtIndex.getTitle(), new cv(currentIndex, i, (Object) webView, (byte) 0), false);
                                c8 B = I2.B();
                                if (B != null) {
                                    B.setSubtext(itemAtIndex.getUrl());
                                    Bitmap bitmap = (Bitmap) webView.T.get(itemAtIndex.getUrl());
                                    if (bitmap == null) {
                                        bitmap = itemAtIndex.getFavicon();
                                    }
                                    webBackForwardList = copyBackForwardList;
                                    B.k(itemAtIndex.getTitle(), 0, new wv(bitmap, new Paint(3), (byte) 0));
                                    B.setTextColor(v0);
                                    B.setSubtextColor(q1);
                                } else {
                                    webBackForwardList = copyBackForwardList;
                                }
                                i++;
                                copyBackForwardList = webBackForwardList;
                            }
                        }
                    }
                    for (final int size = arrayList.size() - 2; size >= 0; size--) {
                        Object obj2 = arrayList.get(size);
                        if (obj2 instanceof yx) {
                            yx yxVar = (yx) obj2;
                            final byte b9 = 0;
                            I2.b(0, yxVar.b(), new Runnable() { // from class: dv
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b10 = b9;
                                    int i2 = size;
                                    o oVar2 = oVar;
                                    switch (b10) {
                                        case 0:
                                            oVar2.E(i2);
                                            break;
                                        default:
                                            oVar2.E(i2);
                                            break;
                                    }
                                }
                            }, false);
                            c8 B2 = I2.B();
                            if (B2 != null) {
                                B2.setSubtext(yxVar.x);
                                Bitmap bitmap2 = webView != null ? (Bitmap) webView.T.get(yxVar.x) : null;
                                if (bitmap2 == null) {
                                    bitmap2 = yxVar.F;
                                }
                                B2.k(yxVar.b(), 0, new wv(bitmap2, new Paint(3), (byte) 1));
                                B2.setTextColor(v0);
                                B2.setSubtextColor(q1);
                                B2.d(v0, v0);
                            }
                        } else if (obj2 instanceof TLRPC.WebPage) {
                            TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                            final byte b10 = 1;
                            I2.b(0, webPage.title, new Runnable() { // from class: dv
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b102 = b10;
                                    int i2 = size;
                                    o oVar2 = oVar;
                                    switch (b102) {
                                        case 0:
                                            oVar2.E(i2);
                                            break;
                                        default:
                                            oVar2.E(i2);
                                            break;
                                    }
                                }
                            }, false);
                            c8 B3 = I2.B();
                            if (B3 != null) {
                                yi9 yi9Var = B3.c;
                                B3.k(webPage.title, R.drawable.msg_instant, null);
                                B3.setTextColor(v0);
                                if (!TextUtils.isEmpty(webPage.site_name)) {
                                    B3.setSubtext(webPage.site_name);
                                }
                                B3.setSubtextColor(q1);
                                yi9Var.getLayoutParams().width = cn.M(24.0f);
                                yi9Var.setScaleX(1.45f);
                                yi9Var.setScaleY(1.45f);
                                B3.d(v0, v0);
                            }
                        }
                    }
                    I2.Z(d7c.I(cn.M(40.0f), oVar.l0.getBackgroundColor()));
                    I2.S(backgroundColor);
                    if (I2.A() > 0) {
                        oVar.j(new ev(oVar, I2, f, (byte) 0));
                        return true;
                    }
                }
                return false;
            case 1:
                jb1 jb1Var = (jb1) obj;
                mb1 mb1Var = jb1Var.y;
                if (jb1Var.n == null) {
                    return false;
                }
                int i2 = -1;
                int i3 = -1;
                for (int i4 = 0; i4 < jb1Var.d; i4++) {
                    kb1 kb1Var = (kb1) jb1Var.n.get(i4, null);
                    if (kb1Var != null) {
                        if (i3 == -1) {
                            i3 = kb1Var.h;
                        }
                        i2 = kb1Var.h;
                    }
                }
                if (i3 < 0 || i2 < 0) {
                    return false;
                }
                mb1Var.K = true;
                mb1Var.T = i3;
                mb1Var.U = i2;
                mb1Var.K0();
                mb1Var.B0();
                return false;
            case 2:
                hv1 hv1Var = (hv1) obj;
                wx1 wx1Var = hv1Var.c;
                if (cn.S1() || (wx1Var.r8() && !lvc.v(wx1Var.f))) {
                    return false;
                }
                hv1Var.b = hv1Var.a;
                wx1Var.Fa(true);
                return true;
            case 3:
                ((t83) obj).c.callOnClick();
                return true;
            case 4:
                FragmentContextView fragmentContextView = (FragmentContextView) obj;
                float[] fArr = FragmentContextView.Z0;
                float y = MediaController.x().y(fragmentContextView.c0);
                fragmentContextView.L.e(false, y);
                x7 x7Var = fragmentContextView.L;
                int i5 = d7c.A8;
                f8c.h(i5, fragmentContextView.t0, x7Var);
                x7 x7Var2 = fragmentContextView.L;
                x7Var2.R = fragmentContextView.h instanceof wx1;
                x7Var2.J.setShader(null);
                x7Var2.h = null;
                Bitmap bitmap3 = x7Var2.f;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    x7Var2.f = null;
                }
                fragmentContextView.J.I(d7c.v0(null, i5, false));
                fragmentContextView.J.V();
                fragmentContextView.q(false);
                fragmentContextView.J.setDimMenu(0.3f);
                fragmentContextView.J.U(fragmentContextView.L, null);
                fragmentContextView.J.setOnMenuDismiss(new jy4(fragmentContextView, y, (byte) 0));
                cq7.h1().edit().putInt("speedhint", -15).apply();
                return true;
            case 5:
                s sVar = (s) obj;
                if (sVar.V == null || (e6aVar = sVar.a0) == null || !e6aVar.a() || (x5aVar = sVar.b0) == null || x5aVar.c == 1) {
                    return false;
                }
                if (!sVar.a0.g) {
                    sVar.Y();
                }
                sVar.R1.setOpen(false);
                sVar.G2 = true;
                sVar.L2 = Math.round(sVar.H2 * 10.0f);
                try {
                    sVar.M.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                if (sVar.F2 == null) {
                    k36 k36Var = new k36(sVar, sVar.getContext());
                    sVar.F2 = k36Var;
                    sVar.addView(k36Var, eff.e(-1, -1, v28.D1));
                }
                sVar.i(1.0f);
                return true;
            case 6:
                wb6 wb6Var = (wb6) obj;
                int i6 = wb6Var.u1;
                if (wb6Var.x1 != null) {
                    vm8 e = vm8.e(i6);
                    e.k = !e.k;
                    e.a.edit().putBoolean("fill_shapes", e.k).apply();
                    boolean z4 = vm8.e(i6).k;
                    for (int i7 = 0; i7 < wb6Var.x1.getItemsCount(); i7++) {
                        View childAt = wb6Var.x1.P.getChildAt(i7);
                        if (childAt instanceof ub6) {
                            s31 s31Var = (s31) s31.c.get(i7);
                            ((ub6) childAt).a(z4 ? s31Var.l() : s31Var.d(), z4, true);
                        }
                    }
                }
                return true;
            case 7:
                xc8 xc8Var = (xc8) obj;
                int i8 = xc8Var.l1;
                if (xc8Var.o1 != null) {
                    vm8 e2 = vm8.e(i8);
                    e2.k = !e2.k;
                    e2.a.edit().putBoolean("fill_shapes", e2.k).apply();
                    boolean z5 = vm8.e(i8).k;
                    for (int i9 = 0; i9 < xc8Var.o1.getItemsCount(); i9++) {
                        View childAt2 = xc8Var.o1.P.getChildAt(i9);
                        if (childAt2 instanceof vc8) {
                            s31 s31Var2 = (s31) s31.c.get(i9);
                            ((vc8) childAt2).a(z5 ? s31Var2.l() : s31Var2.d(), z5, true);
                        }
                    }
                }
                return true;
            case 8:
                af8 af8Var = (af8) obj;
                af8Var.r.setText("");
                af8Var.s.b(true);
                Drawable drawable = af8Var.a;
                if (drawable instanceof pu7) {
                    ((pu7) drawable).z();
                }
                return true;
            case 9:
                rn8 rn8Var = (rn8) obj;
                wx1 wx1Var2 = rn8Var.L;
                if (wx1Var2 == null || rn8Var.M == 1) {
                    return false;
                }
                TLRPC.User j = wx1Var2.j();
                if (rn8Var.P == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(rn8Var.getParentActivity(), null);
                    rn8Var.P = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                    rn8Var.P.setOnTouchListener(new o02(rn8Var));
                    byte b11 = 2;
                    rn8Var.P.setDispatchKeyEventListener(new nn8(rn8Var, b11));
                    rn8Var.P.setShownFromBottom(false);
                    rn8Var.Q = new c8[2];
                    int i10 = 0;
                    while (i10 < b11) {
                        if ((i10 != 0 || wx1Var2.S4()) && !(i10 == 1 && lvc.D(j))) {
                            rn8Var.Q[i10] = new c8(rn8Var.getParentActivity(), i10 == 0, i10 == 1);
                            c8[] c8VarArr = rn8Var.Q;
                            if (i10 != 0) {
                                c8VarArr[i10].k(uo6.M0(2131745139, null), R.drawable.input_notify_off, null);
                            } else if (lvc.D(j)) {
                                c8VarArr[i10].k(uo6.M0(2131745070, null), R.drawable.msg_calendar2, null);
                            } else {
                                c8VarArr[i10].k(uo6.M0(2131745421, null), R.drawable.msg_calendar2, null);
                            }
                            rn8Var.Q[i10].setMinimumWidth(cn.M(196.0f));
                            rn8Var.P.a(rn8Var.Q[i10], eff.o(-1, 48));
                            b = b6;
                            rn8Var.Q[i10].setOnClickListener(new v0(rn8Var, i10, b));
                        } else {
                            b = b6;
                        }
                        i10++;
                        b6 = b;
                        b11 = 2;
                    }
                    rn8Var.P.setupRadialSelectors(d7c.v0(null, d7c.C5, false));
                    o8 o8Var = new o8(rn8Var.P, -2, -2);
                    rn8Var.O = o8Var;
                    o8Var.b = false;
                    o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
                    rn8Var.O.setOutsideTouchable(true);
                    rn8Var.O.setClippingEnabled(true);
                    rn8Var.O.setInputMethodMode(2);
                    rn8Var.O.setSoftInputMode(0);
                    rn8Var.O.getContentView().setFocusableInTouchMode(true);
                }
                rn8Var.P.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
                rn8Var.O.setFocusable(true);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                rn8Var.O.showAtLocation(view, 51, cn.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - rn8Var.P.getMeasuredWidth()), (iArr[1] - rn8Var.P.getMeasuredHeight()) - cn.M(2.0f));
                rn8Var.O.b();
                try {
                    view.performHapticFeedback(3, 2);
                    return false;
                } catch (Exception unused2) {
                    return false;
                }
            case 10:
                gp8 gp8Var = (gp8) obj;
                wx1 wx1Var3 = gp8Var.Y;
                if (wx1Var3 == null || gp8Var.L == 1) {
                    return false;
                }
                TLRPC.User j2 = wx1Var3.j();
                if (gp8Var.r0 == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(gp8Var.getParentActivity(), null);
                    gp8Var.r0 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
                    gp8Var.r0.setOnTouchListener(new o02(gp8Var));
                    gp8Var.r0.setDispatchKeyEventListener(new yo8(gp8Var, (byte) 4));
                    gp8Var.r0.setShownFromBottom(false);
                    gp8Var.s0 = new c8[2];
                    int i11 = 0;
                    for (int i12 = 2; i11 < i12; i12 = 2) {
                        if ((i11 != 0 || wx1Var3.S4()) && (i11 != 1 || !lvc.D(j2))) {
                            gp8Var.s0[i11] = new c8(gp8Var.getParentActivity(), i11 == 0, i11 == 1);
                            c8[] c8VarArr2 = gp8Var.s0;
                            if (i11 != 0) {
                                c8VarArr2[i11].k(uo6.M0(2131745139, null), R.drawable.input_notify_off, null);
                            } else if (lvc.D(j2)) {
                                c8VarArr2[i11].k(uo6.M0(2131745070, null), R.drawable.msg_calendar2, null);
                            } else {
                                c8VarArr2[i11].k(uo6.M0(2131745421, null), R.drawable.msg_calendar2, null);
                            }
                            gp8Var.s0[i11].setMinimumWidth(cn.M(196.0f));
                            gp8Var.r0.a(gp8Var.s0[i11], eff.o(-1, 48));
                            gp8Var.s0[i11].setOnClickListener(new v0(gp8Var, i11, b5));
                        }
                        i11++;
                    }
                    gp8Var.r0.setupRadialSelectors(d7c.v0(null, gp8Var.A0, false));
                    o8 o8Var2 = new o8(gp8Var.r0, -2, -2);
                    gp8Var.q0 = o8Var2;
                    o8Var2.b = false;
                    o8Var2.setAnimationStyle(R.style.PopupContextAnimation2);
                    gp8Var.q0.setOutsideTouchable(true);
                    gp8Var.q0.setClippingEnabled(true);
                    gp8Var.q0.setInputMethodMode(2);
                    gp8Var.q0.setSoftInputMode(0);
                    gp8Var.q0.getContentView().setFocusableInTouchMode(true);
                }
                gp8Var.r0.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
                gp8Var.q0.setFocusable(true);
                int[] iArr2 = new int[2];
                view.getLocationInWindow(iArr2);
                gp8Var.q0.showAtLocation(view, 51, cn.M(8.0f) + ((view.getMeasuredWidth() + iArr2[0]) - gp8Var.r0.getMeasuredWidth()), (iArr2[1] - gp8Var.r0.getMeasuredHeight()) - cn.M(2.0f));
                gp8Var.q0.b();
                try {
                    view.performHapticFeedback(3, 2);
                    return false;
                } catch (Exception unused3) {
                    return false;
                }
            case 11:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                ct8 ct8Var2 = photoViewer.d;
                if ((ct8Var2 == null || ct8Var2.U()) && photoViewer.g2 != 11) {
                    e eVar = photoViewer.o4;
                    boolean z6 = (eVar == null || eVar.getLastStoryViewer() == null) ? false : true;
                    wx1 wx1Var4 = photoViewer.n4;
                    if ((wx1Var4 == null || !wx1Var4.c8()) && ((photoViewer.n4 != null || z6 || photoViewer.d != null) && !photoViewer.Y1.o())) {
                        wx1 wx1Var5 = photoViewer.n4;
                        if (wx1Var5 != null) {
                            b2 = wx1Var5.j();
                            b3 = photoViewer.n4.S4();
                        } else {
                            ct8 ct8Var3 = photoViewer.d;
                            if (ct8Var3 != null) {
                                long a = ct8Var3.a();
                                b2 = a != 0 ? cq7.w1(photoViewer.X).b2(Long.valueOf(a)) : null;
                                b3 = photoViewer.d.b();
                            }
                        }
                        ct8 ct8Var4 = photoViewer.d;
                        boolean z7 = ct8Var4 != null && ct8Var4.o();
                        ct8 ct8Var5 = photoViewer.d;
                        boolean z8 = ct8Var5 != null && ct8Var5.q();
                        boolean D = lvc.D(b2);
                        ct8 ct8Var6 = photoViewer.d;
                        if (ct8Var6 != null && ct8Var6.u() != null) {
                            Iterator it = photoViewer.d.u().entrySet().iterator();
                            while (it.hasNext()) {
                                Object value = ((Map.Entry) it.next()).getValue();
                                if (!(value instanceof l17)) {
                                    z = (value instanceof p17) && ((p17) value).x != 0;
                                } else if (((l17) value).x != 0) {
                                }
                                if (!z7) {
                                    mr8 mr8Var = photoViewer.Y1;
                                    if ((!mr8Var.X0 || mr8Var.e1 <= 0) && ((ct8Var = photoViewer.d) == null || ct8Var.H())) {
                                        int i13 = photoViewer.R4;
                                        Object obj3 = (i13 < 0 || i13 >= photoViewer.j7.size()) ? null : photoViewer.j7.get(photoViewer.R4);
                                        if (photoViewer.v1) {
                                            vs8 vs8Var = photoViewer.Z4;
                                            if (!photoViewer.r) {
                                                if (photoViewer.y8 <= 0.0f) {
                                                    if (photoViewer.z8 >= 1.0f) {
                                                        if (obj3 instanceof e17) {
                                                            break;
                                                        }
                                                        if (vs8Var != null) {
                                                            d17 d17Var = vs8Var.c;
                                                            if (d17Var != null) {
                                                                break;
                                                            }
                                                            if (vs8Var.d == null) {
                                                                if (vs8Var.a == null) {
                                                                    ArrayList arrayList2 = vs8Var.e;
                                                                    if (arrayList2 != null) {
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        ct8 ct8Var7 = photoViewer.d;
                                        HashMap u = ct8Var7 != null ? ct8Var7.u() : null;
                                        for (Object obj4 : u != null ? u.values() : photoViewer.j7) {
                                            if (obj4 == obj3 || !(obj4 instanceof e17) || !((e17) obj4).b()) {
                                            }
                                        }
                                        z2 = true;
                                        boolean z9 = z7 && b3 && !z;
                                        boolean z10 = (z7 || !z8) && !D;
                                        ct8 ct8Var8 = photoViewer.d;
                                        boolean z11 = ct8Var8 == null && ct8Var8.G() > 1;
                                        I = d76.I(photoViewer.i0, new ab3(), view);
                                        I.l(R.drawable.msg_sendfile, uo6.M0(z11 ? 2131745191 : 2131745192, null), new vp8(photoViewer, (byte) 28), z2);
                                        I.l(R.drawable.msg_send, uo6.M0(2131745190, null), new vp8(photoViewer, (byte) 29), z8);
                                        I.l(R.drawable.msg_replace, uo6.M0(2131745831, null), new lq8(photoViewer, (byte) 0), z8);
                                        I.l(R.drawable.msg_calendar2, uo6.M0(D ? 2131745070 : 2131745421, null), new lq8(photoViewer, b7), z9);
                                        I.l(R.drawable.input_notify_off, uo6.M0(2131745139, null), new lq8(photoViewer, (byte) 2), z10);
                                        if (I.A() != 0) {
                                            I.Y(5);
                                            I.c0();
                                            return true;
                                        }
                                    }
                                }
                                z2 = false;
                                if (z7) {
                                }
                                if (z7) {
                                }
                                ct8 ct8Var82 = photoViewer.d;
                                if (ct8Var82 == null) {
                                }
                                I = d76.I(photoViewer.i0, new ab3(), view);
                                I.l(R.drawable.msg_sendfile, uo6.M0(z11 ? 2131745191 : 2131745192, null), new vp8(photoViewer, (byte) 28), z2);
                                I.l(R.drawable.msg_send, uo6.M0(2131745190, null), new vp8(photoViewer, (byte) 29), z8);
                                I.l(R.drawable.msg_replace, uo6.M0(2131745831, null), new lq8(photoViewer, (byte) 0), z8);
                                I.l(R.drawable.msg_calendar2, uo6.M0(D ? 2131745070 : 2131745421, null), new lq8(photoViewer, b7), z9);
                                I.l(R.drawable.input_notify_off, uo6.M0(2131745139, null), new lq8(photoViewer, (byte) 2), z10);
                                if (I.A() != 0) {
                                }
                            }
                        }
                        if (!z7) {
                        }
                        z2 = false;
                        if (z7) {
                        }
                        if (z7) {
                        }
                        ct8 ct8Var822 = photoViewer.d;
                        if (ct8Var822 == null) {
                        }
                        I = d76.I(photoViewer.i0, new ab3(), view);
                        I.l(R.drawable.msg_sendfile, uo6.M0(z11 ? 2131745191 : 2131745192, null), new vp8(photoViewer, (byte) 28), z2);
                        I.l(R.drawable.msg_send, uo6.M0(2131745190, null), new vp8(photoViewer, (byte) 29), z8);
                        I.l(R.drawable.msg_replace, uo6.M0(2131745831, null), new lq8(photoViewer, (byte) 0), z8);
                        I.l(R.drawable.msg_calendar2, uo6.M0(D ? 2131745070 : 2131745421, null), new lq8(photoViewer, b7), z9);
                        I.l(R.drawable.input_notify_off, uo6.M0(2131745139, null), new lq8(photoViewer, (byte) 2), z10);
                        if (I.A() != 0) {
                        }
                    }
                }
                return false;
            case 12:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                if (profileActivity.N2 != null || profileActivity.t1) {
                    return false;
                }
                profileActivity.x3(false);
                return false;
            case 13:
                return ((pw9) obj).length() != 0;
            case 14:
                return ((kx9) obj).x0(view);
            case 15:
                ob2 ob2Var = ((kb2) obj).a;
                fz9 fz9Var = ob2Var.O;
                z6c z6cVar = ob2Var.c;
                y42 y42Var = ob2Var.d;
                az9 az9Var = ob2Var.N;
                int i14 = ob2Var.M;
                if (!yuc.h(i14).p()) {
                    new a19(y42Var.n1, ob2Var.getContext(), ob2Var.M, 43, true).show();
                    return true;
                }
                if (az9Var.p3() && !az9Var.r3()) {
                    if (az9Var.R3()) {
                        ArrayList<TL_iv.PageBlock> e3 = az9Var.e3();
                        if (!e3.isEmpty()) {
                            e eVar2 = y42Var.n1;
                            wx1 wx1Var6 = eVar2 instanceof wx1 ? (wx1) eVar2 : null;
                            qj7 qj7Var = ob2Var.o0;
                            if (qj7Var != null) {
                                qj7Var.f(false);
                                ob2Var.o0 = null;
                            }
                            qj7 qj7Var2 = new qj7(ob2Var.getContext(), z6cVar);
                            ob2Var.o0 = qj7Var2;
                            qj7Var2.setOnDismissListener(new n1(ob2Var, b5));
                            long j0 = y42Var.j0();
                            qh7 qh7Var = wx1Var6 != null ? wx1Var6.J5 : null;
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.id = 0;
                            tL_message.out = true;
                            tL_message.peer_id = cq7.w1(i14).C1(j0);
                            tL_message.from_id = cq7.w1(i14).C1(yuc.h(i14).e());
                            tL_message.flags2 |= TLObject.FLAG_13;
                            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                            tL_message.rich_message = richMessage;
                            richMessage.blocks = e3;
                            richMessage.photos = az9Var.G2();
                            tL_message.rich_message.documents = az9Var.D2();
                            if (qh7Var != null && !qh7Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = qh7Var.i1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            qh7 qh7Var2 = new qh7(i14, tL_message, false, false);
                            if (qh7Var != null && !qh7Var.p) {
                                qh7Var2.C = qh7Var;
                            }
                            qh7Var2.B0 = true;
                            qh7Var2.c3 = Boolean.TRUE;
                            qh7Var2.o0(null);
                            qh7Var2.w1 = true;
                            ob2Var.o0.r(jz6.s(qh7Var2));
                            e22 sendButton = fz9Var.getSendButton();
                            sendButton.setScaleX(1.0f);
                            sendButton.setScaleY(1.0f);
                            e22 s = ob2Var.o0.s(sendButton, true, new x91(ob2Var, (byte) 14));
                            if (s != null) {
                                s.setBackground(new jx9(d7c.Z(cn.M(22.0f), d7c.u0(d7c.xi, z6cVar))));
                                qj7 qj7Var3 = ob2Var.o0;
                                int M = cn.M(44.0f);
                                qj7Var3.s0 = true;
                                qj7Var3.b0 = M;
                            }
                            d76 I3 = d76.I(ob2Var, z6cVar, sendButton);
                            boolean z12 = wx1Var6 != null && lvc.D(wx1Var6.j());
                            if (wx1Var6 == null || !wx1Var6.S4()) {
                                z3 = false;
                            } else {
                                z3 = false;
                                z3 = false;
                                z3 = false;
                                I3.b(R.drawable.msg_calendar2, uo6.M0(z12 ? 2131745070 : 2131745421, null), new jv((Object) ob2Var, j0, (byte) 8), false);
                                if (!z12 && j0 > 0) {
                                    I3.b(R.drawable.msg_online, uo6.M0(2131745142, null), new eb2(ob2Var, z3 ? (byte) 1 : (byte) 0), false);
                                }
                            }
                            if (!z12) {
                                I3.b(R.drawable.input_notify_off, uo6.M0(2131745139, null), new eb2(ob2Var, b7), z3);
                            }
                            I3.b0();
                            ob2Var.o0.q(I3);
                            ob2Var.o0.show();
                            try {
                                view.performHapticFeedback(3, 2);
                                return true;
                            } catch (Exception unused4) {
                                return true;
                            }
                        }
                    } else if (fz9Var != null) {
                        fz9Var.setSendEnabled(az9Var.R3());
                    }
                }
                return false;
            case 16:
                xia xiaVar = (xia) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, xiaVar.getContext());
                String M0 = uo6.M0(2131751993, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.M0(2131751994, null);
                alertDialog$Builder.j(uo6.M0(2131752024, null), new bha(xiaVar));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                efVar.Q0 = false;
                alertDialog$Builder.i(new fq8(xiaVar, (byte) 7));
                alertDialog$Builder.o();
                xiaVar.v(1.0f);
                try {
                    xiaVar.performHapticFeedback(0, 1);
                } catch (Exception unused5) {
                }
                return true;
            case 17:
                return a(view);
            case 18:
                e1b e1bVar = (e1b) obj;
                if (e1bVar.d == null) {
                    return false;
                }
                int intValue = ((Integer) view.getTag()).intValue();
                c1b c1bVar = e1bVar.d;
                int i15 = e1bVar.c[intValue];
                qh7 qh7Var3 = e1bVar.b[intValue];
                sp4 sp4Var = (sp4) c1bVar;
                vp4 vp4Var = ((tp4) sp4Var.b).d;
                if (!vp4Var.s0.r()) {
                    vp4Var.f(qh7Var3, e1bVar, intValue);
                    return true;
                }
                vp4 vp4Var2 = ((tp4) sp4Var.b).d;
                SpannableStringBuilder[] spannableStringBuilderArr = vp4.w0;
                vp4Var2.e(i15, e1bVar, qh7Var3, intValue);
                return true;
            case 19:
                uub uubVar = (uub) obj;
                Activity activity = uubVar.b;
                ztb ztbVar = uubVar.F0;
                if (ztbVar == null || !ztbVar.isFrontface()) {
                    return false;
                }
                uubVar.n();
                uubVar.I0.setSelected(true);
                uubVar.s.e(0.85f, 240L, null);
                d76 I4 = d76.I(uubVar.r, uubVar.a, uubVar.I0);
                r5b r5bVar = new r5b(activity, 1);
                r5bVar.c(uubVar.s.o);
                r5bVar.h = new ftb(uubVar, b8);
                I4.q(r5bVar);
                I4.o(true);
                r5b r5bVar2 = new r5b(activity, 2);
                r5bVar2.b = 0.65f;
                r5bVar2.c = 1.0f;
                r5bVar2.c(uubVar.s.p);
                r5bVar2.h = new ftb(uubVar, b7);
                I4.q(r5bVar2);
                I4.p = new dtb(uubVar, b7);
                I4.s = (short) 0;
                I4.Y(5);
                I4.d0(cn.M(46.0f), -cn.M(4.0f));
                I4.S(-1155851493);
                I4.c0();
                return true;
            default:
                lambda$show$8 = VideoAds.lambda$show$8((TLRPC.TL_sponsoredMessage) obj, view);
                return lambda$show$8;
        }
    }
}
