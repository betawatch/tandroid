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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class au implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ au(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        zw1 zw1Var;
        final tva tvaVar = (tva) this.b;
        ln3 ln3Var = tvaVar.n1;
        boolean z = tvaVar.b2;
        Activity activity = tvaVar.a2;
        final byte b = 0;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(tvaVar.getContext());
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        byte b3 = 2;
        if (tvaVar.H1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, tvaVar.K0);
            if (z) {
                m7c.h(j6c.Og, tvaVar.K0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new cva(tvaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new oua(tvaVar, b3));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final c8 c8Var = new c8(1, tvaVar.K0, tvaVar.getContext(), true, false);
            if (z) {
                c8Var.setTextColor(j6c.u0(j6c.Wg, tvaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, zdf.o(-1, 48));
            c8Var.k(on6.M0(2131744929, null), 0, null);
            tvaVar.C2 = true;
            c8Var.setChecked(true);
            final c8 c8Var2 = new c8(1, tvaVar.K0, tvaVar.getContext(), false, true);
            if (z) {
                c8Var2.setTextColor(j6c.u0(j6c.Wg, tvaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, zdf.o(-1, 48));
            c8Var2.k(on6.M0(2131748993, null), 0, null);
            c8Var2.setChecked(!tvaVar.C2);
            c8Var.setOnClickListener(new View.OnClickListener() { // from class: rua
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    tva tvaVar2 = tvaVar;
                    switch (b4) {
                        case 0:
                            tvaVar2.C2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!tvaVar2.C2);
                            break;
                        default:
                            tvaVar2.C2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!tvaVar2.C2);
                            break;
                    }
                }
            });
            c8Var2.setOnClickListener(new View.OnClickListener() { // from class: rua
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    tva tvaVar2 = tvaVar;
                    switch (b4) {
                        case 0:
                            tvaVar2.C2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!tvaVar2.C2);
                            break;
                        default:
                            tvaVar2.C2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!tvaVar2.C2);
                            break;
                    }
                }
            });
            tva.L0(actionBarPopupWindow$ActionBarPopupWindowLayout, j6c.C5, tvaVar.K0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, zdf.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, tvaVar.K0);
        if (z) {
            m7c.h(j6c.Og, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new cva(tvaVar, (byte) 1));
        byte b4 = 3;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new oua(tvaVar, b4));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        c8 c8Var3 = new c8(0, tvaVar.K0, tvaVar.getContext(), true, true);
        if (z) {
            c8Var3.setTextColor(j6c.u0(j6c.Wg, tvaVar.K0));
            c8Var3.setIconColor(j6c.u0(j6c.B6, tvaVar.K0));
        }
        c8Var3.k(on6.M0(2131745181, null), R.drawable.input_notify_off, null);
        c8Var3.setMinimumWidth(cm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var3, zdf.o(-1, 48));
        c8Var3.setOnClickListener(new nua(tvaVar, b3));
        c8 c8Var4 = new c8(0, tvaVar.K0, tvaVar.getContext(), true, true);
        if (z) {
            c8Var4.setTextColor(j6c.u0(j6c.Wg, tvaVar.K0));
            c8Var4.setIconColor(j6c.u0(j6c.B6, tvaVar.K0));
        }
        c8Var4.k(on6.M0(2131745199, null), R.drawable.msg_send, null);
        c8Var4.setMinimumWidth(cm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var4, zdf.o(-1, 48));
        c8Var4.setOnClickListener(new nua(tvaVar, b4));
        tva.L0(actionBarPopupWindow$ActionBarPopupWindowLayout2, j6c.C5, tvaVar.K0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, zdf.o(-1, -2));
        o8 o8Var = new o8(linearLayout, -2, -2);
        tvaVar.D2 = o8Var;
        o8Var.b = false;
        o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        tvaVar.D2.setOutsideTouchable(true);
        tvaVar.D2.setClippingEnabled(true);
        tvaVar.D2.setInputMethodMode(2);
        tvaVar.D2.setSoftInputMode(0);
        tvaVar.D2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = hwa.a;
        SharedPreferences.Editor edit = ep7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31));
        tvaVar.D2.setFocusable(true);
        int[] iArr = new int[2];
        ln3Var.getLocationInWindow(iArr);
        tvaVar.D2.showAtLocation(ln3Var, 51, cm.M(8.0f) + ((ln3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), (!tvaVar.d || (zw1Var = tvaVar.Z1) == null || zw1Var.p1.getMeasuredHeight() <= cm.M(58.0f)) ? (iArr[1] - linearLayout.getMeasuredHeight()) - cm.M(2.0f) : ln3Var.getMeasuredHeight() + iArr[1]);
        tvaVar.D2.b();
        try {
            ln3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:191:0x0439, code lost:
    
        if (((i07) r6).g == null) goto L192;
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
        q5a q5aVar;
        j5a j5aVar;
        byte b;
        TLRPC.User X1;
        boolean b2;
        boolean z;
        boolean z2;
        y56 I;
        ps8 ps8Var;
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
                    rx rxVar = oVar.O;
                    y56 I2 = y56.I(rxVar != null ? rxVar.c : oVar.j0, null, view);
                    if (hwa.r0) {
                        r8 = 0;
                        backgroundColor = j6c.v0(null, j6c.yl, false);
                    } else {
                        r8 = 0;
                        backgroundColor = oVar.y0[0].getBackgroundColor();
                    }
                    int v0 = hwa.r0 ? j6c.v0(null, j6c.A6, r8) : cm.B(oVar.y0[r8].getBackgroundColor()) >= 0.721f ? -16777216 : -1;
                    int p1 = j6c.p1(0.65f, v0);
                    ix0 webView = oVar.y0[r8].getWebView();
                    if (webView != null) {
                        WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
                        int currentIndex = copyBackForwardList.getCurrentIndex();
                        if (copyBackForwardList.getCurrentIndex() > 0) {
                            int i = 0;
                            while (i < currentIndex) {
                                WebHistoryItem itemAtIndex = copyBackForwardList.getItemAtIndex(i);
                                I2.b(0, itemAtIndex.getTitle(), new cu(currentIndex, i, (Object) webView, (byte) 0), false);
                                c8 B = I2.B();
                                if (B != null) {
                                    B.setSubtext(itemAtIndex.getUrl());
                                    Bitmap bitmap = (Bitmap) webView.T.get(itemAtIndex.getUrl());
                                    if (bitmap == null) {
                                        bitmap = itemAtIndex.getFavicon();
                                    }
                                    webBackForwardList = copyBackForwardList;
                                    B.k(itemAtIndex.getTitle(), 0, new wu(bitmap, new Paint(3), (byte) 0));
                                    B.setTextColor(v0);
                                    B.setSubtextColor(p1);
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
                        if (obj2 instanceof yw) {
                            yw ywVar = (yw) obj2;
                            final byte b8 = 0;
                            I2.b(0, ywVar.b(), new Runnable() { // from class: du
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
                                B2.setSubtext(ywVar.x);
                                Bitmap bitmap2 = webView != null ? (Bitmap) webView.T.get(ywVar.x) : null;
                                if (bitmap2 == null) {
                                    bitmap2 = ywVar.F;
                                }
                                B2.k(ywVar.b(), 0, new wu(bitmap2, new Paint(3), (byte) 1));
                                B2.setTextColor(v0);
                                B2.setSubtextColor(p1);
                                B2.d(v0, v0);
                            }
                        } else if (obj2 instanceof TLRPC.WebPage) {
                            TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                            final byte b9 = 1;
                            I2.b(0, webPage.title, new Runnable() { // from class: du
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
                                ei9 ei9Var = B3.c;
                                B3.k(webPage.title, R.drawable.msg_instant, null);
                                B3.setTextColor(v0);
                                if (!TextUtils.isEmpty(webPage.site_name)) {
                                    B3.setSubtext(webPage.site_name);
                                }
                                B3.setSubtextColor(p1);
                                ei9Var.getLayoutParams().width = cm.M(24.0f);
                                ei9Var.setScaleX(1.45f);
                                ei9Var.setScaleY(1.45f);
                                B3.d(v0, v0);
                            }
                        }
                    }
                    I2.Z(j6c.H(cm.M(40.0f), oVar.l0.getBackgroundColor()));
                    I2.S(backgroundColor);
                    if (I2.A() > 0) {
                        oVar.j(new eu(oVar, I2, f, (byte) 0));
                        return true;
                    }
                }
                return false;
            case 1:
                ma1 ma1Var = (ma1) obj;
                pa1 pa1Var = ma1Var.y;
                if (ma1Var.n == null) {
                    return false;
                }
                int i2 = -1;
                int i3 = -1;
                for (int i4 = 0; i4 < ma1Var.d; i4++) {
                    na1 na1Var = (na1) ma1Var.n.get(i4, null);
                    if (na1Var != null) {
                        if (i3 == -1) {
                            i3 = na1Var.h;
                        }
                        i2 = na1Var.h;
                    }
                }
                if (i3 < 0 || i2 < 0) {
                    return false;
                }
                pa1Var.K = true;
                pa1Var.T = i3;
                pa1Var.U = i2;
                pa1Var.K0();
                pa1Var.B0();
                return false;
            case 2:
                lu1 lu1Var = (lu1) obj;
                zw1 zw1Var = lu1Var.c;
                if (cm.R1() || (zw1Var.n8() && !muc.v(zw1Var.f))) {
                    return false;
                }
                lu1Var.b = lu1Var.a;
                zw1Var.Ba(true);
                return true;
            case 3:
                ((r73) obj).c.callOnClick();
                return true;
            case 4:
                FragmentContextView fragmentContextView = (FragmentContextView) obj;
                float[] fArr = FragmentContextView.Z0;
                float y = MediaController.x().y(fragmentContextView.c0);
                fragmentContextView.L.e(false, y);
                x7 x7Var = fragmentContextView.L;
                int i5 = j6c.A8;
                m7c.h(i5, fragmentContextView.t0, x7Var);
                x7 x7Var2 = fragmentContextView.L;
                x7Var2.R = fragmentContextView.h instanceof zw1;
                x7Var2.J.setShader(null);
                x7Var2.h = null;
                Bitmap bitmap3 = x7Var2.f;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    x7Var2.f = null;
                }
                fragmentContextView.J.I(j6c.v0(null, i5, false));
                fragmentContextView.J.V();
                fragmentContextView.q(false);
                fragmentContextView.J.setDimMenu(0.3f);
                fragmentContextView.J.U(fragmentContextView.L, null);
                fragmentContextView.J.setOnMenuDismiss(new hx4(fragmentContextView, y, (byte) 0));
                ep7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 5:
                s sVar = (s) obj;
                if (sVar.V == null || (q5aVar = sVar.a0) == null || !q5aVar.a() || (j5aVar = sVar.b0) == null || j5aVar.c == 1) {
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
                    h26 h26Var = new h26(sVar, sVar.getContext());
                    sVar.z2 = h26Var;
                    sVar.addView(h26Var, zdf.e(-1, -1, v18.D1));
                }
                sVar.i(1.0f);
                return true;
            case 6:
                ra6 ra6Var = (ra6) obj;
                int i6 = ra6Var.t1;
                if (ra6Var.w1 != null) {
                    jm8 e = jm8.e(i6);
                    e.k = !e.k;
                    e.a.edit().putBoolean("fill_shapes", e.k).apply();
                    boolean z4 = jm8.e(i6).k;
                    for (int i7 = 0; i7 < ra6Var.w1.getItemsCount(); i7++) {
                        View childAt = ra6Var.w1.P.getChildAt(i7);
                        if (childAt instanceof pa6) {
                            u21 u21Var = (u21) u21.c.get(i7);
                            ((pa6) childAt).a(z4 ? u21Var.l() : u21Var.d(), z4, true);
                        }
                    }
                }
                return true;
            case 7:
                ic8 ic8Var = (ic8) obj;
                int i8 = ic8Var.j1;
                if (ic8Var.m1 != null) {
                    jm8 e2 = jm8.e(i8);
                    e2.k = !e2.k;
                    e2.a.edit().putBoolean("fill_shapes", e2.k).apply();
                    boolean z5 = jm8.e(i8).k;
                    for (int i9 = 0; i9 < ic8Var.m1.getItemsCount(); i9++) {
                        View childAt2 = ic8Var.m1.P.getChildAt(i9);
                        if (childAt2 instanceof gc8) {
                            u21 u21Var2 = (u21) u21.c.get(i9);
                            ((gc8) childAt2).a(z5 ? u21Var2.l() : u21Var2.d(), z5, true);
                        }
                    }
                }
                return true;
            case 8:
                me8 me8Var = (me8) obj;
                me8Var.r.setText("");
                me8Var.s.b(true);
                Drawable drawable = me8Var.a;
                if (drawable instanceof rt7) {
                    ((rt7) drawable).z();
                }
                return true;
            case 9:
                fn8 fn8Var = (fn8) obj;
                zw1 zw1Var2 = fn8Var.L;
                if (zw1Var2 == null || fn8Var.M == 1) {
                    return false;
                }
                TLRPC.User j = zw1Var2.j();
                if (fn8Var.P == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(fn8Var.getParentActivity(), null);
                    fn8Var.P = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                    fn8Var.P.setOnTouchListener(new sz1(fn8Var));
                    byte b10 = 2;
                    fn8Var.P.setDispatchKeyEventListener(new bn8(fn8Var, b10));
                    fn8Var.P.setShownFromBottom(false);
                    fn8Var.Q = new c8[2];
                    int i10 = 0;
                    while (i10 < b10) {
                        if ((i10 != 0 || zw1Var2.S4()) && !(i10 == 1 && muc.D(j))) {
                            fn8Var.Q[i10] = new c8(fn8Var.getParentActivity(), i10 == 0, i10 == 1);
                            c8[] c8VarArr = fn8Var.Q;
                            if (i10 != 0) {
                                c8VarArr[i10].k(on6.M0(2131745181, null), R.drawable.input_notify_off, null);
                            } else if (muc.D(j)) {
                                c8VarArr[i10].k(on6.M0(2131745112, null), R.drawable.msg_calendar2, null);
                            } else {
                                c8VarArr[i10].k(on6.M0(2131745463, null), R.drawable.msg_calendar2, null);
                            }
                            fn8Var.Q[i10].setMinimumWidth(cm.M(196.0f));
                            fn8Var.P.a(fn8Var.Q[i10], zdf.o(-1, 48));
                            b = b5;
                            fn8Var.Q[i10].setOnClickListener(new v0(fn8Var, i10, b));
                        } else {
                            b = b5;
                        }
                        i10++;
                        b5 = b;
                        b10 = 2;
                    }
                    fn8Var.P.setupRadialSelectors(j6c.v0(null, j6c.C5, false));
                    o8 o8Var = new o8(fn8Var.P, -2, -2);
                    fn8Var.O = o8Var;
                    o8Var.b = false;
                    o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
                    fn8Var.O.setOutsideTouchable(true);
                    fn8Var.O.setClippingEnabled(true);
                    fn8Var.O.setInputMethodMode(2);
                    fn8Var.O.setSoftInputMode(0);
                    fn8Var.O.getContentView().setFocusableInTouchMode(true);
                }
                fn8Var.P.measure(View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31));
                fn8Var.O.setFocusable(true);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                fn8Var.O.showAtLocation(view, 51, cm.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - fn8Var.P.getMeasuredWidth()), (iArr[1] - fn8Var.P.getMeasuredHeight()) - cm.M(2.0f));
                fn8Var.O.b();
                try {
                    view.performHapticFeedback(3, 2);
                    return false;
                } catch (Exception unused2) {
                    return false;
                }
            case 10:
                so8 so8Var = (so8) obj;
                zw1 zw1Var3 = so8Var.Y;
                if (zw1Var3 == null || so8Var.L == 1) {
                    return false;
                }
                TLRPC.User j2 = zw1Var3.j();
                if (so8Var.r0 == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(so8Var.getParentActivity(), null);
                    so8Var.r0 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
                    so8Var.r0.setOnTouchListener(new sz1(so8Var));
                    so8Var.r0.setDispatchKeyEventListener(new lo8(so8Var, (byte) 4));
                    so8Var.r0.setShownFromBottom(false);
                    so8Var.s0 = new c8[2];
                    int i11 = 0;
                    for (int i12 = 2; i11 < i12; i12 = 2) {
                        if ((i11 != 0 || zw1Var3.S4()) && (i11 != 1 || !muc.D(j2))) {
                            so8Var.s0[i11] = new c8(so8Var.getParentActivity(), i11 == 0, i11 == 1);
                            c8[] c8VarArr2 = so8Var.s0;
                            if (i11 != 0) {
                                c8VarArr2[i11].k(on6.M0(2131745181, null), R.drawable.input_notify_off, null);
                            } else if (muc.D(j2)) {
                                c8VarArr2[i11].k(on6.M0(2131745112, null), R.drawable.msg_calendar2, null);
                            } else {
                                c8VarArr2[i11].k(on6.M0(2131745463, null), R.drawable.msg_calendar2, null);
                            }
                            so8Var.s0[i11].setMinimumWidth(cm.M(196.0f));
                            so8Var.r0.a(so8Var.s0[i11], zdf.o(-1, 48));
                            so8Var.s0[i11].setOnClickListener(new v0(so8Var, i11, b4));
                        }
                        i11++;
                    }
                    so8Var.r0.setupRadialSelectors(j6c.v0(null, so8Var.A0, false));
                    o8 o8Var2 = new o8(so8Var.r0, -2, -2);
                    so8Var.q0 = o8Var2;
                    o8Var2.b = false;
                    o8Var2.setAnimationStyle(R.style.PopupContextAnimation2);
                    so8Var.q0.setOutsideTouchable(true);
                    so8Var.q0.setClippingEnabled(true);
                    so8Var.q0.setInputMethodMode(2);
                    so8Var.q0.setSoftInputMode(0);
                    so8Var.q0.getContentView().setFocusableInTouchMode(true);
                }
                so8Var.r0.measure(View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31));
                so8Var.q0.setFocusable(true);
                int[] iArr2 = new int[2];
                view.getLocationInWindow(iArr2);
                so8Var.q0.showAtLocation(view, 51, cm.M(8.0f) + ((view.getMeasuredWidth() + iArr2[0]) - so8Var.r0.getMeasuredWidth()), (iArr2[1] - so8Var.r0.getMeasuredHeight()) - cm.M(2.0f));
                so8Var.q0.b();
                try {
                    view.performHapticFeedback(3, 2);
                    return false;
                } catch (Exception unused3) {
                    return false;
                }
            case 11:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                ps8 ps8Var2 = photoViewer.d;
                if ((ps8Var2 == null || ps8Var2.U()) && photoViewer.g2 != 11) {
                    e eVar = photoViewer.o4;
                    boolean z6 = (eVar == null || eVar.getLastStoryViewer() == null) ? false : true;
                    zw1 zw1Var4 = photoViewer.n4;
                    if ((zw1Var4 == null || !zw1Var4.a8()) && ((photoViewer.n4 != null || z6 || photoViewer.d != null) && !photoViewer.Y1.o())) {
                        zw1 zw1Var5 = photoViewer.n4;
                        if (zw1Var5 != null) {
                            X1 = zw1Var5.j();
                            b2 = photoViewer.n4.S4();
                        } else {
                            ps8 ps8Var3 = photoViewer.d;
                            if (ps8Var3 != null) {
                                long a = ps8Var3.a();
                                X1 = a != 0 ? ep7.s1(photoViewer.X).X1(Long.valueOf(a)) : null;
                                b2 = photoViewer.d.b();
                            }
                        }
                        ps8 ps8Var4 = photoViewer.d;
                        boolean z7 = ps8Var4 != null && ps8Var4.o();
                        ps8 ps8Var5 = photoViewer.d;
                        boolean z8 = ps8Var5 != null && ps8Var5.q();
                        boolean D = muc.D(X1);
                        ps8 ps8Var6 = photoViewer.d;
                        if (ps8Var6 != null && ps8Var6.u() != null) {
                            Iterator it = photoViewer.d.u().entrySet().iterator();
                            while (it.hasNext()) {
                                Object value = ((Map.Entry) it.next()).getValue();
                                if (!(value instanceof p07)) {
                                    z = (value instanceof t07) && ((t07) value).x != 0;
                                } else if (((p07) value).x != 0) {
                                }
                                if (!z7) {
                                    yq8 yq8Var = photoViewer.Y1;
                                    if ((!yq8Var.X0 || yq8Var.e1 <= 0) && ((ps8Var = photoViewer.d) == null || ps8Var.H())) {
                                        int i13 = photoViewer.R4;
                                        Object obj3 = (i13 < 0 || i13 >= photoViewer.j7.size()) ? null : photoViewer.j7.get(photoViewer.R4);
                                        if (photoViewer.v1) {
                                            is8 is8Var = photoViewer.Z4;
                                            if (!photoViewer.r) {
                                                if (photoViewer.y8 <= 0.0f) {
                                                    if (photoViewer.z8 >= 1.0f) {
                                                        if (obj3 instanceof i07) {
                                                            break;
                                                        }
                                                        if (is8Var != null) {
                                                            h07 h07Var = is8Var.c;
                                                            if (h07Var != null) {
                                                                break;
                                                            }
                                                            if (is8Var.d == null) {
                                                                if (is8Var.a == null) {
                                                                    ArrayList arrayList2 = is8Var.e;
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
                                        ps8 ps8Var7 = photoViewer.d;
                                        HashMap u = ps8Var7 != null ? ps8Var7.u() : null;
                                        for (Object obj4 : u != null ? u.values() : photoViewer.j7) {
                                            if (obj4 == obj3 || !(obj4 instanceof i07) || !((i07) obj4).b()) {
                                            }
                                        }
                                        z2 = true;
                                        boolean z9 = z7 && b2 && !z;
                                        boolean z10 = (z7 || !z8) && !D;
                                        ps8 ps8Var8 = photoViewer.d;
                                        boolean z11 = ps8Var8 == null && ps8Var8.G() > 1;
                                        I = y56.I(photoViewer.i0, new y93(), view);
                                        I.l(R.drawable.msg_sendfile, on6.M0(z11 ? 2131745233 : 2131745234, null), new hp8(photoViewer, (byte) 28), z2);
                                        I.l(R.drawable.msg_send, on6.M0(2131745232, null), new hp8(photoViewer, (byte) 29), z8);
                                        I.l(R.drawable.msg_replace, on6.M0(2131745873, null), new xp8(photoViewer, (byte) 0), z8);
                                        I.l(R.drawable.msg_calendar2, on6.M0(D ? 2131745112 : 2131745463, null), new xp8(photoViewer, b6), z9);
                                        I.l(R.drawable.input_notify_off, on6.M0(2131745181, null), new xp8(photoViewer, (byte) 2), z10);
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
                                ps8 ps8Var82 = photoViewer.d;
                                if (ps8Var82 == null) {
                                }
                                I = y56.I(photoViewer.i0, new y93(), view);
                                I.l(R.drawable.msg_sendfile, on6.M0(z11 ? 2131745233 : 2131745234, null), new hp8(photoViewer, (byte) 28), z2);
                                I.l(R.drawable.msg_send, on6.M0(2131745232, null), new hp8(photoViewer, (byte) 29), z8);
                                I.l(R.drawable.msg_replace, on6.M0(2131745873, null), new xp8(photoViewer, (byte) 0), z8);
                                I.l(R.drawable.msg_calendar2, on6.M0(D ? 2131745112 : 2131745463, null), new xp8(photoViewer, b6), z9);
                                I.l(R.drawable.input_notify_off, on6.M0(2131745181, null), new xp8(photoViewer, (byte) 2), z10);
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
                        ps8 ps8Var822 = photoViewer.d;
                        if (ps8Var822 == null) {
                        }
                        I = y56.I(photoViewer.i0, new y93(), view);
                        I.l(R.drawable.msg_sendfile, on6.M0(z11 ? 2131745233 : 2131745234, null), new hp8(photoViewer, (byte) 28), z2);
                        I.l(R.drawable.msg_send, on6.M0(2131745232, null), new hp8(photoViewer, (byte) 29), z8);
                        I.l(R.drawable.msg_replace, on6.M0(2131745873, null), new xp8(photoViewer, (byte) 0), z8);
                        I.l(R.drawable.msg_calendar2, on6.M0(D ? 2131745112 : 2131745463, null), new xp8(photoViewer, b6), z9);
                        I.l(R.drawable.input_notify_off, on6.M0(2131745181, null), new xp8(photoViewer, (byte) 2), z10);
                        if (I.A() != 0) {
                        }
                    }
                }
                return false;
            case 12:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.v7;
                if (profileActivity.N2 != null || profileActivity.t1) {
                    return false;
                }
                profileActivity.s3(false);
                return false;
            case 13:
                return ((yv9) obj).length() != 0;
            case 14:
                return ((tw9) obj).w0(view);
            case 15:
                ta2 ta2Var = ((pa2) obj).a;
                py9 py9Var = ta2Var.O;
                f6c f6cVar = ta2Var.c;
                d42 d42Var = ta2Var.d;
                ky9 ky9Var = ta2Var.N;
                int i14 = ta2Var.M;
                if (!ztc.h(i14).p()) {
                    new m09(d42Var.n1, ta2Var.getContext(), ta2Var.M, 43, true).show();
                    return true;
                }
                if (ky9Var.n3() && !ky9Var.p3()) {
                    if (ky9Var.P3()) {
                        ArrayList<TL_iv.PageBlock> c3 = ky9Var.c3();
                        if (!c3.isEmpty()) {
                            e eVar2 = d42Var.n1;
                            zw1 zw1Var6 = eVar2 instanceof zw1 ? (zw1) eVar2 : null;
                            ui7 ui7Var = ta2Var.o0;
                            if (ui7Var != null) {
                                ui7Var.f(false);
                                ta2Var.o0 = null;
                            }
                            ui7 ui7Var2 = new ui7(ta2Var.getContext(), f6cVar);
                            ta2Var.o0 = ui7Var2;
                            ui7Var2.setOnDismissListener(new n1(ta2Var, b4));
                            long j0 = d42Var.j0();
                            ug7 ug7Var = zw1Var6 != null ? zw1Var6.I5 : null;
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.id = 0;
                            tL_message.out = true;
                            tL_message.peer_id = ep7.s1(i14).y1(j0);
                            tL_message.from_id = ep7.s1(i14).y1(ztc.h(i14).e());
                            tL_message.flags2 |= TLObject.FLAG_13;
                            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                            tL_message.rich_message = richMessage;
                            richMessage.blocks = c3;
                            richMessage.photos = ky9Var.E2();
                            tL_message.rich_message.documents = ky9Var.B2();
                            if (ug7Var != null && !ug7Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = ug7Var.f1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            ug7 ug7Var2 = new ug7(i14, tL_message, false, false);
                            if (ug7Var != null && !ug7Var.p) {
                                ug7Var2.C = ug7Var;
                            }
                            ug7Var2.B0 = true;
                            ug7Var2.X2 = Boolean.TRUE;
                            ug7Var2.n0(null);
                            ug7Var2.w1 = true;
                            ta2Var.o0.r(ny6.r(ug7Var2));
                            j12 sendButton = py9Var.getSendButton();
                            sendButton.setScaleX(1.0f);
                            sendButton.setScaleY(1.0f);
                            j12 s = ta2Var.o0.s(sendButton, true, new o91(ta2Var, (byte) 13));
                            if (s != null) {
                                s.setBackground(new sw9(j6c.Y(cm.M(22.0f), j6c.u0(j6c.xi, f6cVar))));
                                ui7 ui7Var3 = ta2Var.o0;
                                int M = cm.M(44.0f);
                                ui7Var3.s0 = true;
                                ui7Var3.b0 = M;
                            }
                            y56 I3 = y56.I(ta2Var, f6cVar, sendButton);
                            boolean z12 = zw1Var6 != null && muc.D(zw1Var6.j());
                            if (zw1Var6 == null || !zw1Var6.S4()) {
                                z3 = false;
                            } else {
                                z3 = false;
                                z3 = false;
                                z3 = false;
                                I3.b(R.drawable.msg_calendar2, on6.M0(z12 ? 2131745112 : 2131745463, null), new ju((Object) ta2Var, j0, (byte) 8), false);
                                if (!z12 && j0 > 0) {
                                    I3.b(R.drawable.msg_online, on6.M0(2131745184, null), new ja2(ta2Var, z3 ? (byte) 1 : (byte) 0), false);
                                }
                            }
                            if (!z12) {
                                I3.b(R.drawable.input_notify_off, on6.M0(2131745181, null), new ja2(ta2Var, b6), z3);
                            }
                            I3.b0();
                            ta2Var.o0.q(I3);
                            ta2Var.o0.show();
                            try {
                                view.performHapticFeedback(3, 2);
                                return true;
                            } catch (Exception unused4) {
                                return true;
                            }
                        }
                    } else if (py9Var != null) {
                        py9Var.setSendEnabled(ky9Var.P3());
                    }
                }
                return false;
            case 16:
                iia iiaVar = (iia) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, iiaVar.getContext());
                String M0 = on6.M0(2131752029, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.M0(2131752030, null);
                alertDialog$Builder.j(on6.M0(2131752060, null), new mga(iiaVar));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                eeVar.Q0 = false;
                alertDialog$Builder.i(new rp8(iiaVar, (byte) 7));
                alertDialog$Builder.o();
                iiaVar.v(1.0f);
                try {
                    iiaVar.performHapticFeedback(0, 1);
                } catch (Exception unused5) {
                }
                return true;
            case 17:
                return a(view);
            case 18:
                q0b q0bVar = (q0b) obj;
                if (q0bVar.d == null) {
                    return false;
                }
                int intValue = ((Integer) view.getTag()).intValue();
                o0b o0bVar = q0bVar.d;
                int i15 = q0bVar.c[intValue];
                ug7 ug7Var3 = q0bVar.b[intValue];
                ha5 ha5Var = (ha5) o0bVar;
                po4 po4Var = ((no4) ha5Var.a).d;
                if (!po4Var.s0.k()) {
                    po4Var.f(ug7Var3, q0bVar, intValue);
                    return true;
                }
                po4 po4Var2 = ((no4) ha5Var.a).d;
                SpannableStringBuilder[] spannableStringBuilderArr = po4.w0;
                po4Var2.e(i15, q0bVar, ug7Var3, intValue);
                return true;
            case 19:
                qtb qtbVar = (qtb) obj;
                Activity activity = qtbVar.b;
                wsb wsbVar = qtbVar.F0;
                if (wsbVar == null || !wsbVar.isFrontface()) {
                    return false;
                }
                qtbVar.n();
                qtbVar.I0.setSelected(true);
                qtbVar.s.e(0.85f, 240L, null);
                y56 I4 = y56.I(qtbVar.r, qtbVar.a, qtbVar.I0);
                t4b t4bVar = new t4b(activity, 1);
                t4bVar.c(qtbVar.s.o);
                t4bVar.h = new asb(qtbVar, b7);
                I4.q(t4bVar);
                I4.o(true);
                t4b t4bVar2 = new t4b(activity, 2);
                t4bVar2.b = 0.65f;
                t4bVar2.c = 1.0f;
                t4bVar2.c(qtbVar.s.p);
                t4bVar2.h = new asb(qtbVar, b6);
                I4.q(t4bVar2);
                I4.p = new zrb(qtbVar, b6);
                I4.s = (short) 0;
                I4.Y(5);
                I4.d0(cm.M(46.0f), -cm.M(4.0f));
                I4.S(-1155851493);
                I4.c0();
                return true;
            default:
                lambda$show$8 = VideoAds.lambda$show$8((TLRPC.TL_sponsoredMessage) obj, view);
                return lambda$show$8;
        }
    }
}
