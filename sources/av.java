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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class av implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ av(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        yx1 yx1Var;
        final jxa jxaVar = (jxa) this.b;
        qo3 qo3Var = jxaVar.n1;
        boolean z = jxaVar.b2;
        Activity activity = jxaVar.a2;
        final byte b = 0;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(jxaVar.getContext());
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        byte b3 = 2;
        if (jxaVar.H1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, jxaVar.K0);
            if (z) {
                n9c.h(l8c.Og, jxaVar.K0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new swa(jxaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new ewa(jxaVar, b3));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final c8 c8Var = new c8(1, jxaVar.K0, jxaVar.getContext(), true, false);
            if (z) {
                c8Var.setTextColor(l8c.u0(l8c.Wg, jxaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, mgf.o(-1, 48));
            c8Var.k(xo6.M0(2131744884, null), 0, null);
            jxaVar.C2 = true;
            c8Var.setChecked(true);
            final c8 c8Var2 = new c8(1, jxaVar.K0, jxaVar.getContext(), false, true);
            if (z) {
                c8Var2.setTextColor(l8c.u0(l8c.Wg, jxaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, mgf.o(-1, 48));
            c8Var2.k(xo6.M0(2131748947, null), 0, null);
            c8Var2.setChecked(!jxaVar.C2);
            c8Var.setOnClickListener(new View.OnClickListener() { // from class: hwa
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    jxa jxaVar2 = jxaVar;
                    switch (b4) {
                        case 0:
                            jxaVar2.C2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!jxaVar2.C2);
                            break;
                        default:
                            jxaVar2.C2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!jxaVar2.C2);
                            break;
                    }
                }
            });
            c8Var2.setOnClickListener(new View.OnClickListener() { // from class: hwa
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    jxa jxaVar2 = jxaVar;
                    switch (b4) {
                        case 0:
                            jxaVar2.C2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!jxaVar2.C2);
                            break;
                        default:
                            jxaVar2.C2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!jxaVar2.C2);
                            break;
                    }
                }
            });
            jxa.M0(actionBarPopupWindow$ActionBarPopupWindowLayout, l8c.C5, jxaVar.K0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, mgf.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, jxaVar.K0);
        if (z) {
            n9c.h(l8c.Og, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new swa(jxaVar, (byte) 1));
        byte b4 = 3;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new ewa(jxaVar, b4));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        c8 c8Var3 = new c8(0, jxaVar.K0, jxaVar.getContext(), true, true);
        if (z) {
            c8Var3.setTextColor(l8c.u0(l8c.Wg, jxaVar.K0));
            c8Var3.setIconColor(l8c.u0(l8c.B6, jxaVar.K0));
        }
        c8Var3.k(xo6.M0(2131745136, null), R.drawable.input_notify_off, null);
        c8Var3.setMinimumWidth(cn.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var3, mgf.o(-1, 48));
        c8Var3.setOnClickListener(new dwa(jxaVar, b3));
        c8 c8Var4 = new c8(0, jxaVar.K0, jxaVar.getContext(), true, true);
        if (z) {
            c8Var4.setTextColor(l8c.u0(l8c.Wg, jxaVar.K0));
            c8Var4.setIconColor(l8c.u0(l8c.B6, jxaVar.K0));
        }
        c8Var4.k(xo6.M0(2131745154, null), R.drawable.msg_send, null);
        c8Var4.setMinimumWidth(cn.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var4, mgf.o(-1, 48));
        c8Var4.setOnClickListener(new dwa(jxaVar, b4));
        jxa.M0(actionBarPopupWindow$ActionBarPopupWindowLayout2, l8c.C5, jxaVar.K0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, mgf.o(-1, -2));
        o8 o8Var = new o8(linearLayout, -2, -2);
        jxaVar.D2 = o8Var;
        o8Var.b = false;
        o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        jxaVar.D2.setOutsideTouchable(true);
        jxaVar.D2.setClippingEnabled(true);
        jxaVar.D2.setInputMethodMode(2);
        jxaVar.D2.setSoftInputMode(0);
        jxaVar.D2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = yxa.a;
        SharedPreferences.Editor edit = pq7.f1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
        jxaVar.D2.setFocusable(true);
        int[] iArr = new int[2];
        qo3Var.getLocationInWindow(iArr);
        jxaVar.D2.showAtLocation(qo3Var, 51, cn.M(8.0f) + ((qo3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), (!jxaVar.d || (yx1Var = jxaVar.Z1) == null || yx1Var.q1.getMeasuredHeight() <= cn.M(58.0f)) ? (iArr[1] - linearLayout.getMeasuredHeight()) - cn.M(2.0f) : qo3Var.getMeasuredHeight() + iArr[1]);
        jxaVar.D2.b();
        try {
            qo3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:191:0x0439, code lost:
    
        if (((t17) r6).g == null) goto L192;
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
        e7a e7aVar;
        x6a x6aVar;
        byte b;
        TLRPC.User a2;
        boolean b2;
        boolean z;
        boolean z2;
        g76 I;
        cu8 cu8Var;
        boolean z3;
        boolean lambda$show$8;
        byte b3 = this.a;
        byte b4 = 17;
        byte b5 = 16;
        Object obj = this.b;
        byte b6 = 1;
        byte b7 = 0;
        switch (b3) {
            case 0:
                final o oVar = (o) obj;
                ArrayList arrayList = oVar.h0;
                if (oVar.y0[0] != null) {
                    float f = oVar.l0.Q.d;
                    sy syVar = oVar.O;
                    g76 I2 = g76.I(syVar != null ? syVar.c : oVar.j0, null, view);
                    if (yxa.q0) {
                        r8 = 0;
                        backgroundColor = l8c.v0(null, l8c.yl, false);
                    } else {
                        r8 = 0;
                        backgroundColor = oVar.y0[0].getBackgroundColor();
                    }
                    int v0 = yxa.q0 ? l8c.v0(null, l8c.A6, r8) : cn.B(oVar.y0[r8].getBackgroundColor()) >= 0.721f ? -16777216 : -1;
                    int q1 = l8c.q1(0.65f, v0);
                    hy0 webView = oVar.y0[r8].getWebView();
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
                            final byte b8 = 0;
                            I2.b(0, yxVar.b(), new Runnable() { // from class: dv
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b9 = b8;
                                    int i2 = size;
                                    o oVar2 = oVar;
                                    switch (b9) {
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
                            final byte b9 = 1;
                            I2.b(0, webPage.title, new Runnable() { // from class: dv
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b92 = b9;
                                    int i2 = size;
                                    o oVar2 = oVar;
                                    switch (b92) {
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
                                yj9 yj9Var = B3.c;
                                B3.k(webPage.title, R.drawable.msg_instant, null);
                                B3.setTextColor(v0);
                                if (!TextUtils.isEmpty(webPage.site_name)) {
                                    B3.setSubtext(webPage.site_name);
                                }
                                B3.setSubtextColor(q1);
                                yj9Var.getLayoutParams().width = cn.M(24.0f);
                                yj9Var.setScaleX(1.45f);
                                yj9Var.setScaleY(1.45f);
                                B3.d(v0, v0);
                            }
                        }
                    }
                    I2.Z(l8c.I(cn.M(40.0f), oVar.l0.getBackgroundColor()));
                    I2.S(backgroundColor);
                    if (I2.A() > 0) {
                        oVar.j(new ev(oVar, I2, f, (byte) 0));
                        return true;
                    }
                }
                return false;
            case 1:
                lb1 lb1Var = (lb1) obj;
                ob1 ob1Var = lb1Var.y;
                if (lb1Var.n == null) {
                    return false;
                }
                int i2 = -1;
                int i3 = -1;
                for (int i4 = 0; i4 < lb1Var.d; i4++) {
                    mb1 mb1Var = (mb1) lb1Var.n.get(i4, null);
                    if (mb1Var != null) {
                        if (i3 == -1) {
                            i3 = mb1Var.h;
                        }
                        i2 = mb1Var.h;
                    }
                }
                if (i3 < 0 || i2 < 0) {
                    return false;
                }
                ob1Var.K = true;
                ob1Var.T = i3;
                ob1Var.U = i2;
                ob1Var.K0();
                ob1Var.B0();
                return false;
            case 2:
                jv1 jv1Var = (jv1) obj;
                yx1 yx1Var = jv1Var.c;
                if (cn.S1() || (yx1Var.q8() && !uwc.v(yx1Var.f))) {
                    return false;
                }
                jv1Var.b = jv1Var.a;
                yx1Var.Ea(true);
                return true;
            case 3:
                ((v83) obj).c.callOnClick();
                return true;
            case 4:
                FragmentContextView fragmentContextView = (FragmentContextView) obj;
                float[] fArr = FragmentContextView.Z0;
                float y = MediaController.x().y(fragmentContextView.c0);
                fragmentContextView.L.e(false, y);
                x7 x7Var = fragmentContextView.L;
                int i5 = l8c.A8;
                n9c.h(i5, fragmentContextView.t0, x7Var);
                x7 x7Var2 = fragmentContextView.L;
                x7Var2.R = fragmentContextView.h instanceof yx1;
                x7Var2.J.setShader(null);
                x7Var2.h = null;
                Bitmap bitmap3 = x7Var2.f;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    x7Var2.f = null;
                }
                fragmentContextView.J.I(l8c.v0(null, i5, false));
                fragmentContextView.J.V();
                fragmentContextView.q(false);
                fragmentContextView.J.setDimMenu(0.3f);
                fragmentContextView.J.U(fragmentContextView.L, null);
                fragmentContextView.J.setOnMenuDismiss(new ly4(fragmentContextView, y, (byte) 0));
                pq7.g1().edit().putInt("speedhint", -15).apply();
                return true;
            case 5:
                s sVar = (s) obj;
                if (sVar.V == null || (e7aVar = sVar.a0) == null || !e7aVar.a() || (x6aVar = sVar.b0) == null || x6aVar.c == 1) {
                    return false;
                }
                if (!sVar.a0.g) {
                    sVar.V();
                }
                sVar.O1.setOpen(false);
                sVar.A2 = true;
                sVar.F2 = Math.round(sVar.B2 * 10.0f);
                try {
                    sVar.M.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                if (sVar.z2 == null) {
                    o36 o36Var = new o36(sVar, sVar.getContext());
                    sVar.z2 = o36Var;
                    sVar.addView(o36Var, mgf.e(-1, -1, j38.D1));
                }
                sVar.i(1.0f);
                return true;
            case 6:
                zb6 zb6Var = (zb6) obj;
                int i6 = zb6Var.u1;
                if (zb6Var.x1 != null) {
                    vn8 e = vn8.e(i6);
                    e.k = !e.k;
                    e.a.edit().putBoolean("fill_shapes", e.k).apply();
                    boolean z4 = vn8.e(i6).k;
                    for (int i7 = 0; i7 < zb6Var.x1.getItemsCount(); i7++) {
                        View childAt = zb6Var.x1.P.getChildAt(i7);
                        if (childAt instanceof xb6) {
                            u31 u31Var = (u31) u31.c.get(i7);
                            ((xb6) childAt).a(z4 ? u31Var.l() : u31Var.d(), z4, true);
                        }
                    }
                }
                return true;
            case 7:
                xd8 xd8Var = (xd8) obj;
                int i8 = xd8Var.l1;
                if (xd8Var.o1 != null) {
                    vn8 e2 = vn8.e(i8);
                    e2.k = !e2.k;
                    e2.a.edit().putBoolean("fill_shapes", e2.k).apply();
                    boolean z5 = vn8.e(i8).k;
                    for (int i9 = 0; i9 < xd8Var.o1.getItemsCount(); i9++) {
                        View childAt2 = xd8Var.o1.P.getChildAt(i9);
                        if (childAt2 instanceof vd8) {
                            u31 u31Var2 = (u31) u31.c.get(i9);
                            ((vd8) childAt2).a(z5 ? u31Var2.l() : u31Var2.d(), z5, true);
                        }
                    }
                }
                return true;
            case 8:
                ag8 ag8Var = (ag8) obj;
                ag8Var.r.setText("");
                ag8Var.s.b(true);
                Drawable drawable = ag8Var.a;
                if (drawable instanceof dv7) {
                    ((dv7) drawable).z();
                }
                return true;
            case 9:
                ro8 ro8Var = (ro8) obj;
                yx1 yx1Var2 = ro8Var.L;
                if (yx1Var2 == null || ro8Var.M == 1) {
                    return false;
                }
                TLRPC.User j = yx1Var2.j();
                if (ro8Var.P == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ro8Var.getParentActivity(), null);
                    ro8Var.P = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                    ro8Var.P.setOnTouchListener(new q02(ro8Var));
                    byte b10 = 2;
                    ro8Var.P.setDispatchKeyEventListener(new no8(ro8Var, b10));
                    ro8Var.P.setShownFromBottom(false);
                    ro8Var.Q = new c8[2];
                    int i10 = 0;
                    while (i10 < b10) {
                        if ((i10 != 0 || yx1Var2.S4()) && !(i10 == 1 && uwc.D(j))) {
                            ro8Var.Q[i10] = new c8(ro8Var.getParentActivity(), i10 == 0, i10 == 1);
                            c8[] c8VarArr = ro8Var.Q;
                            if (i10 != 0) {
                                c8VarArr[i10].k(xo6.M0(2131745136, null), R.drawable.input_notify_off, null);
                            } else if (uwc.D(j)) {
                                c8VarArr[i10].k(xo6.M0(2131745067, null), R.drawable.msg_calendar2, null);
                            } else {
                                c8VarArr[i10].k(xo6.M0(2131745418, null), R.drawable.msg_calendar2, null);
                            }
                            ro8Var.Q[i10].setMinimumWidth(cn.M(196.0f));
                            ro8Var.P.a(ro8Var.Q[i10], mgf.o(-1, 48));
                            b = b5;
                            ro8Var.Q[i10].setOnClickListener(new v0(ro8Var, i10, b));
                        } else {
                            b = b5;
                        }
                        i10++;
                        b5 = b;
                        b10 = 2;
                    }
                    ro8Var.P.setupRadialSelectors(l8c.v0(null, l8c.C5, false));
                    o8 o8Var = new o8(ro8Var.P, -2, -2);
                    ro8Var.O = o8Var;
                    o8Var.b = false;
                    o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
                    ro8Var.O.setOutsideTouchable(true);
                    ro8Var.O.setClippingEnabled(true);
                    ro8Var.O.setInputMethodMode(2);
                    ro8Var.O.setSoftInputMode(0);
                    ro8Var.O.getContentView().setFocusableInTouchMode(true);
                }
                ro8Var.P.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
                ro8Var.O.setFocusable(true);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                ro8Var.O.showAtLocation(view, 51, cn.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - ro8Var.P.getMeasuredWidth()), (iArr[1] - ro8Var.P.getMeasuredHeight()) - cn.M(2.0f));
                ro8Var.O.b();
                try {
                    view.performHapticFeedback(3, 2);
                    return false;
                } catch (Exception unused2) {
                    return false;
                }
            case 10:
                gq8 gq8Var = (gq8) obj;
                yx1 yx1Var3 = gq8Var.Y;
                if (yx1Var3 == null || gq8Var.L == 1) {
                    return false;
                }
                TLRPC.User j2 = yx1Var3.j();
                if (gq8Var.r0 == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(gq8Var.getParentActivity(), null);
                    gq8Var.r0 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
                    gq8Var.r0.setOnTouchListener(new q02(gq8Var));
                    gq8Var.r0.setDispatchKeyEventListener(new xp8(gq8Var, (byte) 4));
                    gq8Var.r0.setShownFromBottom(false);
                    gq8Var.s0 = new c8[2];
                    int i11 = 0;
                    for (int i12 = 2; i11 < i12; i12 = 2) {
                        if ((i11 != 0 || yx1Var3.S4()) && (i11 != 1 || !uwc.D(j2))) {
                            gq8Var.s0[i11] = new c8(gq8Var.getParentActivity(), i11 == 0, i11 == 1);
                            c8[] c8VarArr2 = gq8Var.s0;
                            if (i11 != 0) {
                                c8VarArr2[i11].k(xo6.M0(2131745136, null), R.drawable.input_notify_off, null);
                            } else if (uwc.D(j2)) {
                                c8VarArr2[i11].k(xo6.M0(2131745067, null), R.drawable.msg_calendar2, null);
                            } else {
                                c8VarArr2[i11].k(xo6.M0(2131745418, null), R.drawable.msg_calendar2, null);
                            }
                            gq8Var.s0[i11].setMinimumWidth(cn.M(196.0f));
                            gq8Var.r0.a(gq8Var.s0[i11], mgf.o(-1, 48));
                            gq8Var.s0[i11].setOnClickListener(new v0(gq8Var, i11, b4));
                        }
                        i11++;
                    }
                    gq8Var.r0.setupRadialSelectors(l8c.v0(null, gq8Var.A0, false));
                    o8 o8Var2 = new o8(gq8Var.r0, -2, -2);
                    gq8Var.q0 = o8Var2;
                    o8Var2.b = false;
                    o8Var2.setAnimationStyle(R.style.PopupContextAnimation2);
                    gq8Var.q0.setOutsideTouchable(true);
                    gq8Var.q0.setClippingEnabled(true);
                    gq8Var.q0.setInputMethodMode(2);
                    gq8Var.q0.setSoftInputMode(0);
                    gq8Var.q0.getContentView().setFocusableInTouchMode(true);
                }
                gq8Var.r0.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
                gq8Var.q0.setFocusable(true);
                int[] iArr2 = new int[2];
                view.getLocationInWindow(iArr2);
                gq8Var.q0.showAtLocation(view, 51, cn.M(8.0f) + ((view.getMeasuredWidth() + iArr2[0]) - gq8Var.r0.getMeasuredWidth()), (iArr2[1] - gq8Var.r0.getMeasuredHeight()) - cn.M(2.0f));
                gq8Var.q0.b();
                try {
                    view.performHapticFeedback(3, 2);
                    return false;
                } catch (Exception unused3) {
                    return false;
                }
            case 11:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                cu8 cu8Var2 = photoViewer.d;
                if ((cu8Var2 == null || cu8Var2.U()) && photoViewer.g2 != 11) {
                    e eVar = photoViewer.o4;
                    boolean z6 = (eVar == null || eVar.getLastStoryViewer() == null) ? false : true;
                    yx1 yx1Var4 = photoViewer.n4;
                    if ((yx1Var4 == null || !yx1Var4.b8()) && ((photoViewer.n4 != null || z6 || photoViewer.d != null) && !photoViewer.Y1.o())) {
                        yx1 yx1Var5 = photoViewer.n4;
                        if (yx1Var5 != null) {
                            a2 = yx1Var5.j();
                            b2 = photoViewer.n4.S4();
                        } else {
                            cu8 cu8Var3 = photoViewer.d;
                            if (cu8Var3 != null) {
                                long a = cu8Var3.a();
                                a2 = a != 0 ? pq7.v1(photoViewer.X).a2(Long.valueOf(a)) : null;
                                b2 = photoViewer.d.b();
                            }
                        }
                        cu8 cu8Var4 = photoViewer.d;
                        boolean z7 = cu8Var4 != null && cu8Var4.o();
                        cu8 cu8Var5 = photoViewer.d;
                        boolean z8 = cu8Var5 != null && cu8Var5.q();
                        boolean D = uwc.D(a2);
                        cu8 cu8Var6 = photoViewer.d;
                        if (cu8Var6 != null && cu8Var6.u() != null) {
                            Iterator it = photoViewer.d.u().entrySet().iterator();
                            while (it.hasNext()) {
                                Object value = ((Map.Entry) it.next()).getValue();
                                if (!(value instanceof a27)) {
                                    z = (value instanceof e27) && ((e27) value).x != 0;
                                } else if (((a27) value).x != 0) {
                                }
                                if (!z7) {
                                    ms8 ms8Var = photoViewer.Y1;
                                    if ((!ms8Var.X0 || ms8Var.e1 <= 0) && ((cu8Var = photoViewer.d) == null || cu8Var.H())) {
                                        int i13 = photoViewer.R4;
                                        Object obj3 = (i13 < 0 || i13 >= photoViewer.j7.size()) ? null : photoViewer.j7.get(photoViewer.R4);
                                        if (photoViewer.v1) {
                                            vt8 vt8Var = photoViewer.Z4;
                                            if (!photoViewer.r) {
                                                if (photoViewer.y8 <= 0.0f) {
                                                    if (photoViewer.z8 >= 1.0f) {
                                                        if (obj3 instanceof t17) {
                                                            break;
                                                        }
                                                        if (vt8Var != null) {
                                                            s17 s17Var = vt8Var.c;
                                                            if (s17Var != null) {
                                                                break;
                                                            }
                                                            if (vt8Var.d == null) {
                                                                if (vt8Var.a == null) {
                                                                    ArrayList arrayList2 = vt8Var.e;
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
                                        cu8 cu8Var7 = photoViewer.d;
                                        HashMap u = cu8Var7 != null ? cu8Var7.u() : null;
                                        for (Object obj4 : u != null ? u.values() : photoViewer.j7) {
                                            if (obj4 == obj3 || !(obj4 instanceof t17) || !((t17) obj4).b()) {
                                            }
                                        }
                                        z2 = true;
                                        boolean z9 = z7 && b2 && !z;
                                        boolean z10 = (z7 || !z8) && !D;
                                        cu8 cu8Var8 = photoViewer.d;
                                        boolean z11 = cu8Var8 == null && cu8Var8.G() > 1;
                                        I = g76.I(photoViewer.i0, new cb3(), view);
                                        I.l(R.drawable.msg_sendfile, xo6.M0(z11 ? 2131745188 : 2131745189, null), new vq8(photoViewer, (byte) 28), z2);
                                        I.l(R.drawable.msg_send, xo6.M0(2131745187, null), new vq8(photoViewer, (byte) 29), z8);
                                        I.l(R.drawable.msg_replace, xo6.M0(2131745828, null), new lr8(photoViewer, (byte) 0), z8);
                                        I.l(R.drawable.msg_calendar2, xo6.M0(D ? 2131745067 : 2131745418, null), new lr8(photoViewer, b6), z9);
                                        I.l(R.drawable.input_notify_off, xo6.M0(2131745136, null), new lr8(photoViewer, (byte) 2), z10);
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
                                cu8 cu8Var82 = photoViewer.d;
                                if (cu8Var82 == null) {
                                }
                                I = g76.I(photoViewer.i0, new cb3(), view);
                                I.l(R.drawable.msg_sendfile, xo6.M0(z11 ? 2131745188 : 2131745189, null), new vq8(photoViewer, (byte) 28), z2);
                                I.l(R.drawable.msg_send, xo6.M0(2131745187, null), new vq8(photoViewer, (byte) 29), z8);
                                I.l(R.drawable.msg_replace, xo6.M0(2131745828, null), new lr8(photoViewer, (byte) 0), z8);
                                I.l(R.drawable.msg_calendar2, xo6.M0(D ? 2131745067 : 2131745418, null), new lr8(photoViewer, b6), z9);
                                I.l(R.drawable.input_notify_off, xo6.M0(2131745136, null), new lr8(photoViewer, (byte) 2), z10);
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
                        cu8 cu8Var822 = photoViewer.d;
                        if (cu8Var822 == null) {
                        }
                        I = g76.I(photoViewer.i0, new cb3(), view);
                        I.l(R.drawable.msg_sendfile, xo6.M0(z11 ? 2131745188 : 2131745189, null), new vq8(photoViewer, (byte) 28), z2);
                        I.l(R.drawable.msg_send, xo6.M0(2131745187, null), new vq8(photoViewer, (byte) 29), z8);
                        I.l(R.drawable.msg_replace, xo6.M0(2131745828, null), new lr8(photoViewer, (byte) 0), z8);
                        I.l(R.drawable.msg_calendar2, xo6.M0(D ? 2131745067 : 2131745418, null), new lr8(photoViewer, b6), z9);
                        I.l(R.drawable.input_notify_off, xo6.M0(2131745136, null), new lr8(photoViewer, (byte) 2), z10);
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
                return ((px9) obj).length() != 0;
            case 14:
                return ((ly9) obj).x0(view);
            case 15:
                qb2 qb2Var = ((mb2) obj).a;
                g0a g0aVar = qb2Var.O;
                h8c h8cVar = qb2Var.c;
                a52 a52Var = qb2Var.d;
                b0a b0aVar = qb2Var.N;
                int i14 = qb2Var.M;
                if (!hwc.h(i14).p()) {
                    new z19(a52Var.n1, qb2Var.getContext(), qb2Var.M, 43, true).show();
                    return true;
                }
                if (b0aVar.o3() && !b0aVar.q3()) {
                    if (b0aVar.Q3()) {
                        ArrayList<TL_iv.PageBlock> d3 = b0aVar.d3();
                        if (!d3.isEmpty()) {
                            e eVar2 = a52Var.n1;
                            yx1 yx1Var6 = eVar2 instanceof yx1 ? (yx1) eVar2 : null;
                            fk7 fk7Var = qb2Var.o0;
                            if (fk7Var != null) {
                                fk7Var.f(false);
                                qb2Var.o0 = null;
                            }
                            fk7 fk7Var2 = new fk7(qb2Var.getContext(), h8cVar);
                            qb2Var.o0 = fk7Var2;
                            fk7Var2.setOnDismissListener(new n1(qb2Var, b4));
                            long j0 = a52Var.j0();
                            fi7 fi7Var = yx1Var6 != null ? yx1Var6.J5 : null;
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.id = 0;
                            tL_message.out = true;
                            tL_message.peer_id = pq7.v1(i14).B1(j0);
                            tL_message.from_id = pq7.v1(i14).B1(hwc.h(i14).e());
                            tL_message.flags2 |= TLObject.FLAG_13;
                            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                            tL_message.rich_message = richMessage;
                            richMessage.blocks = d3;
                            richMessage.photos = b0aVar.F2();
                            tL_message.rich_message.documents = b0aVar.C2();
                            if (fi7Var != null && !fi7Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = fi7Var.i1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            fi7 fi7Var2 = new fi7(i14, tL_message, false, false);
                            if (fi7Var != null && !fi7Var.p) {
                                fi7Var2.C = fi7Var;
                            }
                            fi7Var2.B0 = true;
                            fi7Var2.c3 = Boolean.TRUE;
                            fi7Var2.o0(null);
                            fi7Var2.w1 = true;
                            qb2Var.o0.r(yz6.r(fi7Var2));
                            g22 sendButton = g0aVar.getSendButton();
                            sendButton.setScaleX(1.0f);
                            sendButton.setScaleY(1.0f);
                            g22 s = qb2Var.o0.s(sendButton, true, new z91(qb2Var, (byte) 14));
                            if (s != null) {
                                s.setBackground(new ky9(l8c.Z(cn.M(22.0f), l8c.u0(l8c.xi, h8cVar))));
                                fk7 fk7Var3 = qb2Var.o0;
                                int M = cn.M(44.0f);
                                fk7Var3.s0 = true;
                                fk7Var3.b0 = M;
                            }
                            g76 I3 = g76.I(qb2Var, h8cVar, sendButton);
                            boolean z12 = yx1Var6 != null && uwc.D(yx1Var6.j());
                            if (yx1Var6 == null || !yx1Var6.S4()) {
                                z3 = false;
                            } else {
                                z3 = false;
                                z3 = false;
                                z3 = false;
                                I3.b(R.drawable.msg_calendar2, xo6.M0(z12 ? 2131745067 : 2131745418, null), new jv((Object) qb2Var, j0, (byte) 8), false);
                                if (!z12 && j0 > 0) {
                                    I3.b(R.drawable.msg_online, xo6.M0(2131745139, null), new gb2(qb2Var, z3 ? (byte) 1 : (byte) 0), false);
                                }
                            }
                            if (!z12) {
                                I3.b(R.drawable.input_notify_off, xo6.M0(2131745136, null), new gb2(qb2Var, b6), z3);
                            }
                            I3.b0();
                            qb2Var.o0.q(I3);
                            qb2Var.o0.show();
                            try {
                                view.performHapticFeedback(3, 2);
                                return true;
                            } catch (Exception unused4) {
                                return true;
                            }
                        }
                    } else if (g0aVar != null) {
                        g0aVar.setSendEnabled(b0aVar.Q3());
                    }
                }
                return false;
            case 16:
                xja xjaVar = (xja) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, xjaVar.getContext());
                String M0 = xo6.M0(2131751993, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = xo6.M0(2131751994, null);
                alertDialog$Builder.j(xo6.M0(2131752024, null), new bia(xjaVar));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                efVar.Q0 = false;
                alertDialog$Builder.i(new fr8(xjaVar, (byte) 7));
                alertDialog$Builder.o();
                xjaVar.v(1.0f);
                try {
                    xjaVar.performHapticFeedback(0, 1);
                } catch (Exception unused5) {
                }
                return true;
            case 17:
                return a(view);
            case 18:
                e2b e2bVar = (e2b) obj;
                if (e2bVar.d == null) {
                    return false;
                }
                int intValue = ((Integer) view.getTag()).intValue();
                c2b c2bVar = e2bVar.d;
                int i15 = e2bVar.c[intValue];
                fi7 fi7Var3 = e2bVar.b[intValue];
                up4 up4Var = (up4) c2bVar;
                xp4 xp4Var = ((vp4) up4Var.b).d;
                if (!xp4Var.s0.r()) {
                    xp4Var.f(fi7Var3, e2bVar, intValue);
                    return true;
                }
                xp4 xp4Var2 = ((vp4) up4Var.b).d;
                SpannableStringBuilder[] spannableStringBuilderArr = xp4.w0;
                xp4Var2.e(i15, e2bVar, fi7Var3, intValue);
                return true;
            case 19:
                svb svbVar = (svb) obj;
                Activity activity = svbVar.b;
                yub yubVar = svbVar.F0;
                if (yubVar == null || !yubVar.isFrontface()) {
                    return false;
                }
                svbVar.n();
                svbVar.I0.setSelected(true);
                svbVar.s.e(0.85f, 240L, null);
                g76 I4 = g76.I(svbVar.r, svbVar.a, svbVar.I0);
                q6b q6bVar = new q6b(activity, 1);
                q6bVar.c(svbVar.s.o);
                q6bVar.h = new dub(svbVar, b7);
                I4.q(q6bVar);
                I4.o(true);
                q6b q6bVar2 = new q6b(activity, 2);
                q6bVar2.b = 0.65f;
                q6bVar2.c = 1.0f;
                q6bVar2.c(svbVar.s.p);
                q6bVar2.h = new dub(svbVar, b6);
                I4.q(q6bVar2);
                I4.p = new bub(svbVar, b6);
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
