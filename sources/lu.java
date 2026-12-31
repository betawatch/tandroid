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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.Components.s;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class lu implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lu(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        wu1 wu1Var;
        final bia biaVar = (bia) this.b;
        wj3 wj3Var = biaVar.n1;
        boolean z = biaVar.b2;
        Activity activity = biaVar.a2;
        final byte b = 0;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(biaVar.getContext());
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        byte b3 = 2;
        if (biaVar.H1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, biaVar.K0);
            if (z) {
                bwe.h(ave.Og, biaVar.K0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new lha(biaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new xga(biaVar, b3));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final c8 c8Var = new c8(1, biaVar.K0, biaVar.getContext(), true, false);
            if (z) {
                c8Var.setTextColor(ave.u0(ave.Wg, biaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, g2i.o(-1, 48));
            c8Var.k(rf6.M0(2131744854, null), 0, null);
            biaVar.C2 = true;
            c8Var.setChecked(true);
            final c8 c8Var2 = new c8(1, biaVar.K0, biaVar.getContext(), false, true);
            if (z) {
                c8Var2.setTextColor(ave.u0(ave.Wg, biaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, g2i.o(-1, 48));
            c8Var2.k(rf6.M0(2131748950, null), 0, null);
            c8Var2.setChecked(!biaVar.C2);
            c8Var.setOnClickListener(new View.OnClickListener() { // from class: aha
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    bia biaVar2 = biaVar;
                    switch (b4) {
                        case 0:
                            biaVar2.C2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!biaVar2.C2);
                            break;
                        default:
                            biaVar2.C2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!biaVar2.C2);
                            break;
                    }
                }
            });
            c8Var2.setOnClickListener(new View.OnClickListener() { // from class: aha
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    bia biaVar2 = biaVar;
                    switch (b4) {
                        case 0:
                            biaVar2.C2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!biaVar2.C2);
                            break;
                        default:
                            biaVar2.C2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!biaVar2.C2);
                            break;
                    }
                }
            });
            bia.M0(actionBarPopupWindow$ActionBarPopupWindowLayout, ave.C5, biaVar.K0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, g2i.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, biaVar.K0);
        if (z) {
            bwe.h(ave.Og, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new lha(biaVar, (byte) 1));
        byte b4 = 3;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new xga(biaVar, b4));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        c8 c8Var3 = new c8(0, biaVar.K0, biaVar.getContext(), true, true);
        if (z) {
            c8Var3.setTextColor(ave.u0(ave.Wg, biaVar.K0));
            c8Var3.setIconColor(ave.u0(ave.B6, biaVar.K0));
        }
        c8Var3.k(rf6.M0(2131745106, null), R.drawable.input_notify_off, null);
        c8Var3.setMinimumWidth(pm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var3, g2i.o(-1, 48));
        c8Var3.setOnClickListener(new wga(biaVar, b3));
        c8 c8Var4 = new c8(0, biaVar.K0, biaVar.getContext(), true, true);
        if (z) {
            c8Var4.setTextColor(ave.u0(ave.Wg, biaVar.K0));
            c8Var4.setIconColor(ave.u0(ave.B6, biaVar.K0));
        }
        c8Var4.k(rf6.M0(2131745124, null), R.drawable.msg_send, null);
        c8Var4.setMinimumWidth(pm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var4, g2i.o(-1, 48));
        c8Var4.setOnClickListener(new wga(biaVar, b4));
        bia.M0(actionBarPopupWindow$ActionBarPopupWindowLayout2, ave.C5, biaVar.K0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, g2i.o(-1, -2));
        o8 o8Var = new o8(linearLayout, -2, -2);
        biaVar.D2 = o8Var;
        o8Var.b = false;
        o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        biaVar.D2.setOutsideTouchable(true);
        biaVar.D2.setClippingEnabled(true);
        biaVar.D2.setInputMethodMode(2);
        biaVar.D2.setSoftInputMode(0);
        biaVar.D2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = oia.a;
        SharedPreferences.Editor edit = gg7.g1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
        biaVar.D2.setFocusable(true);
        int[] iArr = new int[2];
        wj3Var.getLocationInWindow(iArr);
        biaVar.D2.showAtLocation(wj3Var, 51, pm.M(8.0f) + ((wj3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), (!biaVar.d || (wu1Var = biaVar.Z1) == null || wu1Var.q1.getMeasuredHeight() <= pm.M(58.0f)) ? (iArr[1] - linearLayout.getMeasuredHeight()) - pm.M(2.0f) : wj3Var.getMeasuredHeight() + iArr[1]);
        biaVar.D2.b();
        try {
            wj3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:191:0x043f, code lost:
    
        if (((xr6) r6).g == null) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x044d, code lost:
    
        if (r8.b() != false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0465, code lost:
    
        if (r7.isEmpty() != false) goto L205;
     */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x049c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x04a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x04cb  */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // android.view.View.OnLongClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onLongClick(View view) {
        ?? r6;
        int backgroundColor;
        WebBackForwardList webBackForwardList;
        jt9 jt9Var;
        dt9 dt9Var;
        byte b;
        s8d b2;
        boolean b3;
        boolean z;
        boolean z2;
        wx5 I;
        ki8 ki8Var;
        boolean z3;
        boolean lambda$show$8;
        byte b4 = this.a;
        byte b5 = 17;
        byte b6 = 5;
        byte b7 = 16;
        Object obj = this.b;
        byte b8 = 1;
        byte b9 = 0;
        switch (b4) {
            case 0:
                final l lVar = (l) obj;
                ArrayList arrayList = lVar.h0;
                if (lVar.y0[0] != null) {
                    float f = lVar.l0.Q.d;
                    wx wxVar = lVar.O;
                    wx5 I2 = wx5.I(wxVar != null ? wxVar.c : lVar.j0, null, view);
                    if (oia.q0) {
                        r6 = 0;
                        backgroundColor = ave.v0(null, ave.yl, false);
                    } else {
                        r6 = 0;
                        backgroundColor = lVar.y0[0].getBackgroundColor();
                    }
                    int v0 = oia.q0 ? ave.v0(null, ave.A6, r6) : pm.B(lVar.y0[r6].getBackgroundColor()) >= 0.721f ? -16777216 : -1;
                    int q1 = ave.q1(0.65f, v0);
                    sw0 webView = lVar.y0[r6].getWebView();
                    if (webView != null) {
                        WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
                        int currentIndex = copyBackForwardList.getCurrentIndex();
                        if (copyBackForwardList.getCurrentIndex() > 0) {
                            int i = 0;
                            while (i < currentIndex) {
                                WebHistoryItem itemAtIndex = copyBackForwardList.getItemAtIndex(i);
                                I2.b(0, itemAtIndex.getTitle(), new nu(currentIndex, i, (Object) webView, (byte) 0), false);
                                c8 B = I2.B();
                                if (B != null) {
                                    B.setSubtext(itemAtIndex.getUrl());
                                    Bitmap bitmap = (Bitmap) webView.T.get(itemAtIndex.getUrl());
                                    if (bitmap == null) {
                                        bitmap = itemAtIndex.getFavicon();
                                    }
                                    webBackForwardList = copyBackForwardList;
                                    B.k(itemAtIndex.getTitle(), 0, new hv(bitmap, new Paint(3), (byte) 0));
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
                        if (obj2 instanceof ex) {
                            ex exVar = (ex) obj2;
                            final byte b10 = 0;
                            I2.b(0, exVar.b(), new Runnable() { // from class: ou
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b11 = b10;
                                    int i2 = size;
                                    l lVar2 = lVar;
                                    switch (b11) {
                                        case 0:
                                            lVar2.E(i2);
                                            break;
                                        default:
                                            lVar2.E(i2);
                                            break;
                                    }
                                }
                            }, false);
                            c8 B2 = I2.B();
                            if (B2 != null) {
                                B2.setSubtext(exVar.x);
                                Bitmap bitmap2 = webView != null ? (Bitmap) webView.T.get(exVar.x) : null;
                                if (bitmap2 == null) {
                                    bitmap2 = exVar.F;
                                }
                                B2.k(exVar.b(), 0, new hv(bitmap2, new Paint(3), (byte) 1));
                                B2.setTextColor(v0);
                                B2.setSubtextColor(q1);
                                B2.d(v0, v0);
                            }
                        } else if (obj2 instanceof tcd) {
                            tcd tcdVar = (tcd) obj2;
                            final byte b11 = 1;
                            I2.b(0, tcdVar.title, new Runnable() { // from class: ou
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b112 = b11;
                                    int i2 = size;
                                    l lVar2 = lVar;
                                    switch (b112) {
                                        case 0:
                                            lVar2.E(i2);
                                            break;
                                        default:
                                            lVar2.E(i2);
                                            break;
                                    }
                                }
                            }, false);
                            c8 B3 = I2.B();
                            if (B3 != null) {
                                d79 d79Var = B3.c;
                                B3.k(tcdVar.title, R.drawable.msg_instant, null);
                                B3.setTextColor(v0);
                                if (!TextUtils.isEmpty(tcdVar.site_name)) {
                                    B3.setSubtext(tcdVar.site_name);
                                }
                                B3.setSubtextColor(q1);
                                d79Var.getLayoutParams().width = pm.M(24.0f);
                                d79Var.setScaleX(1.45f);
                                d79Var.setScaleY(1.45f);
                                B3.d(v0, v0);
                            }
                        }
                    }
                    I2.Z(ave.I(pm.M(40.0f), lVar.l0.getBackgroundColor()));
                    I2.S(backgroundColor);
                    if (I2.A() > 0) {
                        lVar.j(new pu(lVar, I2, f, (byte) 0));
                        return true;
                    }
                }
                return false;
            case 1:
                n91 n91Var = (n91) obj;
                q91 q91Var = n91Var.y;
                if (n91Var.n == null) {
                    return false;
                }
                int i2 = -1;
                int i3 = -1;
                for (int i4 = 0; i4 < n91Var.d; i4++) {
                    o91 o91Var = (o91) n91Var.n.get(i4, null);
                    if (o91Var != null) {
                        if (i3 == -1) {
                            i3 = o91Var.h;
                        }
                        i2 = o91Var.h;
                    }
                }
                if (i3 < 0 || i2 < 0) {
                    return false;
                }
                q91Var.K = true;
                q91Var.T = i3;
                q91Var.U = i2;
                q91Var.K0();
                q91Var.A0();
                return false;
            case 2:
                ss1 ss1Var = (ss1) obj;
                wu1 wu1Var = ss1Var.c;
                if (pm.S1() || (wu1Var.u8() && !iif.v(wu1Var.f))) {
                    return false;
                }
                ss1Var.b = ss1Var.a;
                wu1Var.Ia(true);
                return true;
            case 3:
                ((c43) obj).c.callOnClick();
                return true;
            case 4:
                FragmentContextView fragmentContextView = (FragmentContextView) obj;
                float[] fArr = FragmentContextView.Z0;
                float y = MediaController.x().y(fragmentContextView.c0);
                fragmentContextView.L.e(false, y);
                x7 x7Var = fragmentContextView.L;
                int i5 = ave.A8;
                bwe.h(i5, fragmentContextView.t0, x7Var);
                x7 x7Var2 = fragmentContextView.L;
                x7Var2.R = fragmentContextView.h instanceof wu1;
                x7Var2.J.setShader(null);
                x7Var2.h = null;
                Bitmap bitmap3 = x7Var2.f;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    x7Var2.f = null;
                }
                fragmentContextView.J.J(ave.v0(null, i5, false));
                fragmentContextView.J.W();
                fragmentContextView.q(false);
                fragmentContextView.J.setDimMenu(0.3f);
                fragmentContextView.J.V(fragmentContextView.L, null);
                fragmentContextView.J.setOnMenuDismiss(new tr4(fragmentContextView, y, (byte) 0));
                gg7.h1().edit().putInt("speedhint", -15).apply();
                return true;
            case 5:
                s sVar = (s) obj;
                if (sVar.W == null || (jt9Var = sVar.b0) == null || !jt9Var.a() || (dt9Var = sVar.c0) == null || dt9Var.c == 1) {
                    return false;
                }
                if (!sVar.b0.g) {
                    sVar.Y();
                }
                sVar.S1.setOpen(false);
                sVar.H2 = true;
                sVar.M2 = Math.round(sVar.I2 * 10.0f);
                try {
                    sVar.N.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                if (sVar.G2 == null) {
                    hu5 hu5Var = new hu5(sVar, sVar.getContext());
                    sVar.G2 = hu5Var;
                    sVar.addView(hu5Var, g2i.e(-1, -1, ws7.D1));
                }
                sVar.i(1.0f);
                return true;
            case 6:
                j26 j26Var = (j26) obj;
                int i6 = j26Var.u1;
                if (j26Var.x1 != null) {
                    jc8 e = jc8.e(i6);
                    e.k = !e.k;
                    e.a.edit().putBoolean("fill_shapes", e.k).apply();
                    boolean z4 = jc8.e(i6).k;
                    for (int i7 = 0; i7 < j26Var.x1.getItemsCount(); i7++) {
                        View childAt = j26Var.x1.P.getChildAt(i7);
                        if (childAt instanceof h26) {
                            b21 b21Var = (b21) b21.c.get(i7);
                            ((h26) childAt).a(z4 ? b21Var.l() : b21Var.d(), z4, true);
                        }
                    }
                }
                return true;
            case 7:
                g38 g38Var = (g38) obj;
                int i8 = g38Var.l1;
                if (g38Var.o1 != null) {
                    jc8 e2 = jc8.e(i8);
                    e2.k = !e2.k;
                    e2.a.edit().putBoolean("fill_shapes", e2.k).apply();
                    boolean z5 = jc8.e(i8).k;
                    for (int i9 = 0; i9 < g38Var.o1.getItemsCount(); i9++) {
                        View childAt2 = g38Var.o1.P.getChildAt(i9);
                        if (childAt2 instanceof e38) {
                            b21 b21Var2 = (b21) b21.c.get(i9);
                            ((e38) childAt2).a(z5 ? b21Var2.l() : b21Var2.d(), z5, true);
                        }
                    }
                }
                return true;
            case 8:
                g58 g58Var = (g58) obj;
                g58Var.r.setText("");
                g58Var.s.c(true);
                Drawable drawable = g58Var.a;
                if (drawable instanceof vk7) {
                    ((vk7) drawable).z();
                }
                return true;
            case 9:
                ad8 ad8Var = (ad8) obj;
                wu1 wu1Var2 = ad8Var.L;
                if (wu1Var2 == null || ad8Var.M == 1) {
                    return false;
                }
                s8d h = wu1Var2.h();
                if (ad8Var.P == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ad8Var.getParentActivity(), null);
                    ad8Var.P = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                    ad8Var.P.setOnTouchListener(new ox1(ad8Var));
                    byte b12 = 2;
                    ad8Var.P.setDispatchKeyEventListener(new wc8(ad8Var, b12));
                    ad8Var.P.setShownFromBottom(false);
                    ad8Var.Q = new c8[2];
                    int i10 = 0;
                    while (i10 < b12) {
                        if ((i10 != 0 || wu1Var2.T4()) && !(i10 == 1 && iif.D(h))) {
                            ad8Var.Q[i10] = new c8(ad8Var.getParentActivity(), i10 == 0, i10 == 1);
                            c8[] c8VarArr = ad8Var.Q;
                            if (i10 != 0) {
                                c8VarArr[i10].k(rf6.M0(2131745106, null), R.drawable.input_notify_off, null);
                            } else if (iif.D(h)) {
                                c8VarArr[i10].k(rf6.M0(2131745037, null), R.drawable.msg_calendar2, null);
                            } else {
                                c8VarArr[i10].k(rf6.M0(2131745388, null), R.drawable.msg_calendar2, null);
                            }
                            ad8Var.Q[i10].setMinimumWidth(pm.M(196.0f));
                            ad8Var.P.a(ad8Var.Q[i10], g2i.o(-1, 48));
                            b = b7;
                            ad8Var.Q[i10].setOnClickListener(new v0(ad8Var, i10, b));
                        } else {
                            b = b7;
                        }
                        i10++;
                        b7 = b;
                        b12 = 2;
                    }
                    ad8Var.P.setupRadialSelectors(ave.v0(null, ave.C5, false));
                    o8 o8Var = new o8(ad8Var.P, -2, -2);
                    ad8Var.O = o8Var;
                    o8Var.b = false;
                    o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
                    ad8Var.O.setOutsideTouchable(true);
                    ad8Var.O.setClippingEnabled(true);
                    ad8Var.O.setInputMethodMode(2);
                    ad8Var.O.setSoftInputMode(0);
                    ad8Var.O.getContentView().setFocusableInTouchMode(true);
                }
                ad8Var.P.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
                ad8Var.O.setFocusable(true);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                ad8Var.O.showAtLocation(view, 51, pm.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - ad8Var.P.getMeasuredWidth()), (iArr[1] - ad8Var.P.getMeasuredHeight()) - pm.M(2.0f));
                ad8Var.O.b();
                try {
                    view.performHapticFeedback(3, 2);
                    return false;
                } catch (Exception unused2) {
                    return false;
                }
            case 10:
                pe8 pe8Var = (pe8) obj;
                wu1 wu1Var3 = pe8Var.Y;
                if (wu1Var3 == null || pe8Var.L == 1) {
                    return false;
                }
                s8d h2 = wu1Var3.h();
                if (pe8Var.r0 == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(pe8Var.getParentActivity(), null);
                    pe8Var.r0 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
                    pe8Var.r0.setOnTouchListener(new ox1(pe8Var));
                    pe8Var.r0.setDispatchKeyEventListener(new he8(pe8Var, (byte) 4));
                    pe8Var.r0.setShownFromBottom(false);
                    pe8Var.s0 = new c8[2];
                    int i11 = 0;
                    for (int i12 = 2; i11 < i12; i12 = 2) {
                        if ((i11 != 0 || wu1Var3.T4()) && (i11 != 1 || !iif.D(h2))) {
                            pe8Var.s0[i11] = new c8(pe8Var.getParentActivity(), i11 == 0, i11 == 1);
                            c8[] c8VarArr2 = pe8Var.s0;
                            if (i11 != 0) {
                                c8VarArr2[i11].k(rf6.M0(2131745106, null), R.drawable.input_notify_off, null);
                            } else if (iif.D(h2)) {
                                c8VarArr2[i11].k(rf6.M0(2131745037, null), R.drawable.msg_calendar2, null);
                            } else {
                                c8VarArr2[i11].k(rf6.M0(2131745388, null), R.drawable.msg_calendar2, null);
                            }
                            pe8Var.s0[i11].setMinimumWidth(pm.M(196.0f));
                            pe8Var.r0.a(pe8Var.s0[i11], g2i.o(-1, 48));
                            pe8Var.s0[i11].setOnClickListener(new v0(pe8Var, i11, b5));
                        }
                        i11++;
                    }
                    pe8Var.r0.setupRadialSelectors(ave.v0(null, pe8Var.A0, false));
                    o8 o8Var2 = new o8(pe8Var.r0, -2, -2);
                    pe8Var.q0 = o8Var2;
                    o8Var2.b = false;
                    o8Var2.setAnimationStyle(R.style.PopupContextAnimation2);
                    pe8Var.q0.setOutsideTouchable(true);
                    pe8Var.q0.setClippingEnabled(true);
                    pe8Var.q0.setInputMethodMode(2);
                    pe8Var.q0.setSoftInputMode(0);
                    pe8Var.q0.getContentView().setFocusableInTouchMode(true);
                }
                pe8Var.r0.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
                pe8Var.q0.setFocusable(true);
                int[] iArr2 = new int[2];
                view.getLocationInWindow(iArr2);
                pe8Var.q0.showAtLocation(view, 51, pm.M(8.0f) + ((view.getMeasuredWidth() + iArr2[0]) - pe8Var.r0.getMeasuredWidth()), (iArr2[1] - pe8Var.r0.getMeasuredHeight()) - pm.M(2.0f));
                pe8Var.q0.b();
                try {
                    view.performHapticFeedback(3, 2);
                    return false;
                } catch (Exception unused3) {
                    return false;
                }
            case 11:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                ki8 ki8Var2 = photoViewer.d;
                if ((ki8Var2 == null || ki8Var2.U()) && photoViewer.g2 != 11) {
                    e eVar = photoViewer.o4;
                    boolean z6 = (eVar == null || eVar.getLastStoryViewer() == null) ? false : true;
                    wu1 wu1Var4 = photoViewer.n4;
                    if ((wu1Var4 == null || !wu1Var4.f8()) && ((photoViewer.n4 != null || z6 || photoViewer.d != null) && !photoViewer.Y1.o())) {
                        wu1 wu1Var5 = photoViewer.n4;
                        if (wu1Var5 != null) {
                            b2 = wu1Var5.h();
                            b3 = photoViewer.n4.T4();
                        } else {
                            ki8 ki8Var3 = photoViewer.d;
                            if (ki8Var3 != null) {
                                long a = ki8Var3.a();
                                b2 = a != 0 ? gg7.w1(photoViewer.X).b2(Long.valueOf(a)) : null;
                                b3 = photoViewer.d.b();
                            }
                        }
                        ki8 ki8Var4 = photoViewer.d;
                        boolean z7 = ki8Var4 != null && ki8Var4.o();
                        ki8 ki8Var5 = photoViewer.d;
                        boolean z8 = ki8Var5 != null && ki8Var5.q();
                        boolean D = iif.D(b2);
                        ki8 ki8Var6 = photoViewer.d;
                        if (ki8Var6 != null && ki8Var6.u() != null) {
                            Iterator it = photoViewer.d.u().entrySet().iterator();
                            while (it.hasNext()) {
                                Object value = ((Map.Entry) it.next()).getValue();
                                if (!(value instanceof ds6)) {
                                    z = (value instanceof hs6) && ((hs6) value).x != 0;
                                } else if (((ds6) value).x != 0) {
                                }
                                if (!z7) {
                                    vg8 vg8Var = photoViewer.Y1;
                                    if ((!vg8Var.X0 || vg8Var.e1 <= 0) && ((ki8Var = photoViewer.d) == null || ki8Var.H())) {
                                        int i13 = photoViewer.R4;
                                        Object obj3 = (i13 < 0 || i13 >= photoViewer.j7.size()) ? null : photoViewer.j7.get(photoViewer.R4);
                                        if (photoViewer.v1) {
                                            re2 re2Var = photoViewer.Z4;
                                            if (!photoViewer.r) {
                                                if (photoViewer.C8 <= 0.0f) {
                                                    if (photoViewer.D8 >= 1.0f) {
                                                        if (obj3 instanceof xr6) {
                                                            break;
                                                        }
                                                        if (re2Var != null) {
                                                            wr6 wr6Var = (wr6) re2Var.d;
                                                            if (wr6Var != null) {
                                                                break;
                                                            }
                                                            if (((fs6) re2Var.e) == null) {
                                                                if (((String) re2Var.b) == null) {
                                                                    ArrayList arrayList2 = (ArrayList) re2Var.f;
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
                                        ki8 ki8Var7 = photoViewer.d;
                                        HashMap u = ki8Var7 != null ? ki8Var7.u() : null;
                                        for (Object obj4 : u != null ? u.values() : photoViewer.j7) {
                                            if (obj4 == obj3 || !(obj4 instanceof xr6) || !((xr6) obj4).b()) {
                                            }
                                        }
                                        z2 = true;
                                        boolean z9 = z7 && b3 && !z;
                                        boolean z10 = (z7 || !z8) && !D;
                                        ki8 ki8Var8 = photoViewer.d;
                                        boolean z11 = ki8Var8 == null && ki8Var8.G() > 1;
                                        I = wx5.I(photoViewer.i0, new j63(), view);
                                        I.l(R.drawable.msg_sendfile, rf6.M0(z11 ? 2131745158 : 2131745159, null), new ef8(photoViewer, (byte) 2), z2);
                                        I.l(R.drawable.msg_send, rf6.M0(2131745157, null), new ef8(photoViewer, (byte) 3), z8);
                                        I.l(R.drawable.msg_replace, rf6.M0(2131745798, null), new ef8(photoViewer, (byte) 4), z8);
                                        I.l(R.drawable.msg_calendar2, rf6.M0(D ? 2131745037 : 2131745388, null), new ef8(photoViewer, b6), z9);
                                        I.l(R.drawable.input_notify_off, rf6.M0(2131745106, null), new ef8(photoViewer, (byte) 6), z10);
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
                                ki8 ki8Var82 = photoViewer.d;
                                if (ki8Var82 == null) {
                                }
                                I = wx5.I(photoViewer.i0, new j63(), view);
                                I.l(R.drawable.msg_sendfile, rf6.M0(z11 ? 2131745158 : 2131745159, null), new ef8(photoViewer, (byte) 2), z2);
                                I.l(R.drawable.msg_send, rf6.M0(2131745157, null), new ef8(photoViewer, (byte) 3), z8);
                                I.l(R.drawable.msg_replace, rf6.M0(2131745798, null), new ef8(photoViewer, (byte) 4), z8);
                                I.l(R.drawable.msg_calendar2, rf6.M0(D ? 2131745037 : 2131745388, null), new ef8(photoViewer, b6), z9);
                                I.l(R.drawable.input_notify_off, rf6.M0(2131745106, null), new ef8(photoViewer, (byte) 6), z10);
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
                        ki8 ki8Var822 = photoViewer.d;
                        if (ki8Var822 == null) {
                        }
                        I = wx5.I(photoViewer.i0, new j63(), view);
                        I.l(R.drawable.msg_sendfile, rf6.M0(z11 ? 2131745158 : 2131745159, null), new ef8(photoViewer, (byte) 2), z2);
                        I.l(R.drawable.msg_send, rf6.M0(2131745157, null), new ef8(photoViewer, (byte) 3), z8);
                        I.l(R.drawable.msg_replace, rf6.M0(2131745798, null), new ef8(photoViewer, (byte) 4), z8);
                        I.l(R.drawable.msg_calendar2, rf6.M0(D ? 2131745037 : 2131745388, null), new ef8(photoViewer, b6), z9);
                        I.l(R.drawable.input_notify_off, rf6.M0(2131745106, null), new ef8(photoViewer, (byte) 6), z10);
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
                return ((gk9) obj).length() != 0;
            case 14:
                return ((zk9) obj).w0(view);
            case 15:
                b82 b82Var = (b82) ((jt2) obj).b;
                tm9 tm9Var = b82Var.O;
                wue wueVar = b82Var.c;
                s12 s12Var = b82Var.d;
                om9 om9Var = b82Var.N;
                int i14 = b82Var.M;
                if (!zhf.h(i14).p()) {
                    new gq8(s12Var.n1, b82Var.getContext(), b82Var.M, 43, true).show();
                    return true;
                }
                if (om9Var.p3() && !om9Var.r3()) {
                    if (om9Var.R3()) {
                        ArrayList<wjc> e3 = om9Var.e3();
                        if (!e3.isEmpty()) {
                            e eVar2 = s12Var.n1;
                            wu1 wu1Var6 = eVar2 instanceof wu1 ? (wu1) eVar2 : null;
                            w97 w97Var = b82Var.o0;
                            if (w97Var != null) {
                                w97Var.f(false);
                                b82Var.o0 = null;
                            }
                            w97 w97Var2 = new w97(b82Var.getContext(), wueVar);
                            b82Var.o0 = w97Var2;
                            w97Var2.setOnDismissListener(new n1(b82Var, b5));
                            long j0 = s12Var.j0();
                            z77 z77Var = wu1Var6 != null ? wu1Var6.K5 : null;
                            thc thcVar = new thc();
                            thcVar.id = 0;
                            thcVar.out = true;
                            thcVar.peer_id = gg7.w1(i14).C1(j0);
                            thcVar.from_id = gg7.w1(i14).C1(zhf.h(i14).e());
                            thcVar.flags2 |= TLObject.FLAG_13;
                            trc trcVar = new trc();
                            thcVar.rich_message = trcVar;
                            trcVar.blocks = e3;
                            trcVar.photos = om9Var.G2();
                            thcVar.rich_message.documents = om9Var.D2();
                            if (z77Var != null && !z77Var.p) {
                                jhc jhcVar = new jhc();
                                jhcVar.flags |= 16;
                                jhcVar.reply_to_msg_id = z77Var.j1();
                                thcVar.reply_to = jhcVar;
                            }
                            z77 z77Var2 = new z77(i14, thcVar, false, false);
                            if (z77Var != null && !z77Var.p) {
                                z77Var2.C = z77Var;
                            }
                            z77Var2.B0 = true;
                            z77Var2.d3 = Boolean.TRUE;
                            z77Var2.o0(null);
                            z77Var2.w1 = true;
                            b82Var.o0.r(zo6.t(z77Var2));
                            bz1 sendButton = tm9Var.getSendButton();
                            sendButton.setScaleX(1.0f);
                            sendButton.setScaleY(1.0f);
                            bz1 s = b82Var.o0.s(sendButton, true, new d81(b82Var, (byte) 14));
                            if (s != null) {
                                s.setBackground(new yk9(ave.Z(pm.M(22.0f), ave.u0(ave.xi, wueVar))));
                                w97 w97Var3 = b82Var.o0;
                                int M = pm.M(44.0f);
                                w97Var3.s0 = true;
                                w97Var3.b0 = M;
                            }
                            wx5 I3 = wx5.I(b82Var, wueVar, sendButton);
                            boolean z12 = wu1Var6 != null && iif.D(wu1Var6.h());
                            if (wu1Var6 == null || !wu1Var6.T4()) {
                                z3 = false;
                            } else {
                                z3 = false;
                                z3 = false;
                                z3 = false;
                                I3.b(R.drawable.msg_calendar2, rf6.M0(z12 ? 2131745037 : 2131745388, null), new uu((Object) b82Var, j0, (byte) 8), false);
                                if (!z12 && j0 > 0) {
                                    I3.b(R.drawable.msg_online, rf6.M0(2131745109, null), new t72(b82Var, z3 ? (byte) 1 : (byte) 0), false);
                                }
                            }
                            if (!z12) {
                                I3.b(R.drawable.input_notify_off, rf6.M0(2131745106, null), new t72(b82Var, b8), z3);
                            }
                            I3.b0();
                            b82Var.o0.q(I3);
                            b82Var.o0.show();
                            try {
                                view.performHapticFeedback(3, 2);
                                return true;
                            } catch (Exception unused4) {
                                return true;
                            }
                        }
                    } else if (tm9Var != null) {
                        tm9Var.setSendEnabled(om9Var.R3());
                    }
                }
                return false;
            case 16:
                q5a q5aVar = (q5a) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, q5aVar.getContext());
                String M0 = rf6.M0(2131751993, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131751994, null);
                alertDialog$Builder.j(rf6.M0(2131752024, null), new t3a(q5aVar));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                bfVar.Q0 = false;
                alertDialog$Builder.i(new of8(q5aVar, (byte) 7));
                alertDialog$Builder.o();
                q5aVar.v(1.0f);
                try {
                    q5aVar.performHapticFeedback(0, 1);
                } catch (Exception unused5) {
                }
                return true;
            case 17:
                return a(view);
            case 18:
                xla xlaVar = (xla) obj;
                if (xlaVar.d == null) {
                    return false;
                }
                int intValue = ((Integer) view.getTag()).intValue();
                vla vlaVar = xlaVar.d;
                int i15 = xlaVar.c[intValue];
                z77 z77Var3 = xlaVar.b[intValue];
                bn3 bn3Var = (bn3) vlaVar;
                hj4 hj4Var = (hj4) ((st) bn3Var.b).e;
                if (!hj4Var.s0.R()) {
                    hj4Var.f(z77Var3, xlaVar, intValue);
                    return true;
                }
                hj4 hj4Var2 = (hj4) ((st) bn3Var.b).e;
                SpannableStringBuilder[] spannableStringBuilderArr = hj4.w0;
                hj4Var2.e(i15, xlaVar, z77Var3, intValue);
                return true;
            case 19:
                neb nebVar = (neb) obj;
                Activity activity = nebVar.b;
                tdb tdbVar = nebVar.F0;
                if (tdbVar == null || !tdbVar.isFrontface()) {
                    return false;
                }
                nebVar.n();
                nebVar.I0.setSelected(true);
                nebVar.s.e(0.85f, 240L, null);
                wx5 I4 = wx5.I(nebVar.r, nebVar.a, nebVar.I0);
                kqa kqaVar = new kqa(activity, 1);
                kqaVar.c(nebVar.s.o);
                kqaVar.h = new ycb(nebVar, b9);
                I4.q(kqaVar);
                I4.o(true);
                kqa kqaVar2 = new kqa(activity, 2);
                kqaVar2.b = 0.65f;
                kqaVar2.c = 1.0f;
                kqaVar2.c(nebVar.s.p);
                kqaVar2.h = new ycb(nebVar, b8);
                I4.q(kqaVar2);
                I4.p = new xcb(nebVar, b8);
                I4.s = (short) 0;
                I4.Y(5);
                I4.d0(pm.M(46.0f), -pm.M(4.0f));
                I4.S(-1155851493);
                I4.c0();
                return true;
            default:
                lambda$show$8 = VideoAds.lambda$show$8((cwc) obj, view);
                return lambda$show$8;
        }
    }
}
