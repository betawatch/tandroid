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
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class rt implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rt(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        gw1 gw1Var;
        final qla qlaVar = (qla) this.b;
        hk3 hk3Var = qlaVar.k1;
        boolean z = qlaVar.Y1;
        Activity activity = qlaVar.X1;
        final byte b = 0;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(qlaVar.getContext());
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        byte b3 = 2;
        if (qlaVar.E1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, qlaVar.H0);
            if (z) {
                qwb.h(svb.Ug, qlaVar.H0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new zka(qlaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new lka(qlaVar, b3));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final c8 c8Var = new c8(1, qlaVar.H0, qlaVar.getContext(), true, false);
            if (z) {
                c8Var.setTextColor(svb.w0(svb.ch, qlaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, n0f.o(-1, 48));
            c8Var.k(fg6.M0(2131745004, null), 0, null);
            qlaVar.z2 = true;
            c8Var.setChecked(true);
            final c8 c8Var2 = new c8(1, qlaVar.H0, qlaVar.getContext(), false, true);
            if (z) {
                c8Var2.setTextColor(svb.w0(svb.ch, qlaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, n0f.o(-1, 48));
            c8Var2.k(fg6.M0(2131749055, null), 0, null);
            c8Var2.setChecked(!qlaVar.z2);
            c8Var.setOnClickListener(new View.OnClickListener() { // from class: oka
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    qla qlaVar2 = qlaVar;
                    switch (b4) {
                        case 0:
                            qlaVar2.z2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!qlaVar2.z2);
                            break;
                        default:
                            qlaVar2.z2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!qlaVar2.z2);
                            break;
                    }
                }
            });
            c8Var2.setOnClickListener(new View.OnClickListener() { // from class: oka
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    qla qlaVar2 = qlaVar;
                    switch (b4) {
                        case 0:
                            qlaVar2.z2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!qlaVar2.z2);
                            break;
                        default:
                            qlaVar2.z2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!qlaVar2.z2);
                            break;
                    }
                }
            });
            qla.L0(actionBarPopupWindow$ActionBarPopupWindowLayout, svb.I5, qlaVar.H0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, n0f.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, qlaVar.H0);
        if (z) {
            qwb.h(svb.Ug, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new zka(qlaVar, (byte) 1));
        byte b4 = 3;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new lka(qlaVar, b4));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        c8 c8Var3 = new c8(0, qlaVar.H0, qlaVar.getContext(), true, true);
        if (z) {
            c8Var3.setTextColor(svb.w0(svb.ch, qlaVar.H0));
            c8Var3.setIconColor(svb.w0(svb.H6, qlaVar.H0));
        }
        c8Var3.k(fg6.M0(2131745256, null), R.drawable.input_notify_off, null);
        c8Var3.setMinimumWidth(ul.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var3, n0f.o(-1, 48));
        c8Var3.setOnClickListener(new kka(qlaVar, b3));
        c8 c8Var4 = new c8(0, qlaVar.H0, qlaVar.getContext(), true, true);
        if (z) {
            c8Var4.setTextColor(svb.w0(svb.ch, qlaVar.H0));
            c8Var4.setIconColor(svb.w0(svb.H6, qlaVar.H0));
        }
        c8Var4.k(fg6.M0(2131745274, null), R.drawable.msg_send, null);
        c8Var4.setMinimumWidth(ul.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var4, n0f.o(-1, 48));
        c8Var4.setOnClickListener(new kka(qlaVar, b4));
        qla.L0(actionBarPopupWindow$ActionBarPopupWindowLayout2, svb.I5, qlaVar.H0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, n0f.o(-1, -2));
        o8 o8Var = new o8(linearLayout, -2, -2);
        qlaVar.A2 = o8Var;
        o8Var.b = false;
        o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        qlaVar.A2.setOutsideTouchable(true);
        qlaVar.A2.setClippingEnabled(true);
        qlaVar.A2.setInputMethodMode(2);
        qlaVar.A2.setSoftInputMode(0);
        qlaVar.A2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = fma.a;
        SharedPreferences.Editor edit = qh7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31));
        qlaVar.A2.setFocusable(true);
        int[] iArr = new int[2];
        hk3Var.getLocationInWindow(iArr);
        qlaVar.A2.showAtLocation(hk3Var, 51, ul.M(8.0f) + ((hk3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), (!qlaVar.d || (gw1Var = qlaVar.W1) == null || gw1Var.m1.getMeasuredHeight() <= ul.M(58.0f)) ? (iArr[1] - linearLayout.getMeasuredHeight()) - ul.M(2.0f) : hk3Var.getMeasuredHeight() + iArr[1]);
        qlaVar.A2.b();
        try {
            hk3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:190:0x0438, code lost:
    
        if (((vs6) r8).g == null) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0444, code lost:
    
        if (r7.b() != false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x0456, code lost:
    
        if (r7.isEmpty() != false) goto L205;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x048d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0496 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x04bd  */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v5, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // android.view.View.OnLongClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onLongClick(View view) {
        WebBackForwardList webBackForwardList;
        boolean z;
        byte b;
        boolean z2;
        TLRPC.User X1;
        boolean b2;
        boolean z3;
        boolean z4;
        sy5 I;
        wj8 wj8Var;
        boolean lambda$show$8;
        byte b3 = this.a;
        byte b4 = 17;
        byte b5 = 16;
        Object obj = this.b;
        byte b6 = 1;
        ?? r6 = 0;
        switch (b3) {
            case 0:
                final o oVar = (o) obj;
                ArrayList arrayList = oVar.e0;
                if (oVar.v0[0] != null) {
                    float f = oVar.i0.N.d;
                    kx kxVar = oVar.L;
                    sy5 I2 = sy5.I(kxVar != null ? kxVar.c : oVar.g0, null, view);
                    int x0 = fma.r0 ? svb.x0(null, svb.El, false) : oVar.v0[0].getBackgroundColor();
                    int x02 = fma.r0 ? svb.x0(null, svb.G6, false) : ul.B(oVar.v0[0].getBackgroundColor()) >= 0.721f ? -16777216 : -1;
                    int r1 = svb.r1(0.65f, x02);
                    qw0 webView = oVar.v0[0].getWebView();
                    if (webView != null) {
                        WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
                        int currentIndex = copyBackForwardList.getCurrentIndex();
                        if (copyBackForwardList.getCurrentIndex() > 0) {
                            int i = 0;
                            while (i < currentIndex) {
                                WebHistoryItem itemAtIndex = copyBackForwardList.getItemAtIndex(i);
                                I2.b(r6, itemAtIndex.getTitle(), new tt(currentIndex, i, webView, (byte) r6), r6);
                                c8 B = I2.B();
                                if (B != null) {
                                    B.setSubtext(itemAtIndex.getUrl());
                                    Bitmap bitmap = (Bitmap) webView.Q.get(itemAtIndex.getUrl());
                                    if (bitmap == null) {
                                        bitmap = itemAtIndex.getFavicon();
                                    }
                                    webBackForwardList = copyBackForwardList;
                                    B.k(itemAtIndex.getTitle(), 0, new pu(bitmap, new Paint(3), (byte) 0));
                                    B.setTextColor(x02);
                                    B.setSubtextColor(r1);
                                } else {
                                    webBackForwardList = copyBackForwardList;
                                }
                                i++;
                                copyBackForwardList = webBackForwardList;
                                r6 = 0;
                            }
                        }
                    }
                    for (final int size = arrayList.size() - 2; size >= 0; size--) {
                        Object obj2 = arrayList.get(size);
                        if (obj2 instanceof rw) {
                            rw rwVar = (rw) obj2;
                            final byte b7 = 0;
                            I2.b(0, rwVar.b(), new Runnable() { // from class: ut
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b8 = b7;
                                    int i2 = size;
                                    o oVar2 = oVar;
                                    switch (b8) {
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
                                B2.setSubtext(rwVar.x);
                                Bitmap bitmap2 = webView != null ? (Bitmap) webView.Q.get(rwVar.x) : null;
                                if (bitmap2 == null) {
                                    bitmap2 = rwVar.F;
                                }
                                B2.k(rwVar.b(), 0, new pu(bitmap2, new Paint(3), (byte) 1));
                                B2.setTextColor(x02);
                                B2.setSubtextColor(r1);
                                B2.d(x02, x02);
                            }
                        } else if (obj2 instanceof TLRPC.WebPage) {
                            TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                            final byte b8 = 1;
                            I2.b(0, webPage.title, new Runnable() { // from class: ut
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b82 = b8;
                                    int i2 = size;
                                    o oVar2 = oVar;
                                    switch (b82) {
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
                                g99 g99Var = B3.c;
                                B3.k(webPage.title, R.drawable.msg_instant, null);
                                B3.setTextColor(x02);
                                if (!TextUtils.isEmpty(webPage.site_name)) {
                                    B3.setSubtext(webPage.site_name);
                                }
                                B3.setSubtextColor(r1);
                                g99Var.getLayoutParams().width = ul.M(24.0f);
                                g99Var.setScaleX(1.45f);
                                g99Var.setScaleY(1.45f);
                                B3.d(x02, x02);
                            }
                        }
                    }
                    I2.Z(svb.K(ul.M(40.0f), oVar.i0.getBackgroundColor()));
                    I2.S(x0);
                    if (I2.A() > 0) {
                        oVar.j(new vt(oVar, I2, f, (byte) 0));
                        return true;
                    }
                }
                return false;
            case 1:
                m91 m91Var = (m91) obj;
                p91 p91Var = m91Var.y;
                if (m91Var.n != null) {
                    int i2 = -1;
                    int i3 = -1;
                    for (int i4 = 0; i4 < m91Var.d; i4++) {
                        n91 n91Var = (n91) m91Var.n.get(i4, null);
                        if (n91Var != null) {
                            if (i3 == -1) {
                                i3 = n91Var.h;
                            }
                            i2 = n91Var.h;
                        }
                    }
                    if (i3 >= 0 && i2 >= 0) {
                        p91Var.H = true;
                        p91Var.Q = i3;
                        p91Var.R = i2;
                        p91Var.C0();
                        p91Var.t0();
                    }
                }
                return false;
            case 2:
                st1 st1Var = (st1) obj;
                gw1 gw1Var = st1Var.c;
                if (ul.Q1() || (gw1Var.j8() && !ijc.v(gw1Var.f))) {
                    return false;
                }
                st1Var.b = st1Var.a;
                gw1Var.xa(true);
                return true;
            case 3:
                ((w53) obj).c.callOnClick();
                return true;
            case 4:
                final FragmentContextView fragmentContextView = (FragmentContextView) obj;
                float[] fArr = FragmentContextView.W0;
                final float A = MediaController.z().A(fragmentContextView.W);
                fragmentContextView.I.e(false, A);
                x7 x7Var = fragmentContextView.I;
                int i5 = svb.G8;
                qwb.h(i5, fragmentContextView.q0, x7Var);
                x7 x7Var2 = fragmentContextView.I;
                x7Var2.O = fragmentContextView.h instanceof gw1;
                x7Var2.G.setShader(null);
                x7Var2.h = null;
                Bitmap bitmap3 = x7Var2.f;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    x7Var2.f = null;
                }
                fragmentContextView.G.I(svb.x0(null, i5, false));
                fragmentContextView.G.V();
                fragmentContextView.q(false);
                fragmentContextView.G.setDimMenu(0.3f);
                fragmentContextView.G.U(fragmentContextView.I, null);
                fragmentContextView.G.setOnMenuDismiss(new mkc() { // from class: rs4
                    @Override // mkc
                    public final void a(Object obj3) {
                        float[] fArr2 = FragmentContextView.W0;
                        if (((Boolean) obj3).booleanValue()) {
                            return;
                        }
                        MediaController z5 = MediaController.z();
                        FragmentContextView fragmentContextView2 = FragmentContextView.this;
                        fragmentContextView2.l(A, z5.A(fragmentContextView2.W), false);
                    }
                });
                qh7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 5:
                i36 i36Var = (i36) obj;
                int i6 = i36Var.p1;
                if (i36Var.s1 == null) {
                    return true;
                }
                pd8 e = pd8.e(i6);
                e.k = !e.k;
                e.a.edit().putBoolean("fill_shapes", e.k).apply();
                boolean z5 = pd8.e(i6).k;
                for (int i7 = 0; i7 < i36Var.s1.getItemsCount(); i7++) {
                    View childAt = i36Var.s1.M.getChildAt(i7);
                    if (childAt instanceof g36) {
                        y11 y11Var = (y11) y11.c.get(i7);
                        ((g36) childAt).a(z5 ? y11Var.l() : y11Var.d(), z5, true);
                    }
                }
                return true;
            case 6:
                q38 q38Var = (q38) obj;
                int i8 = q38Var.f1;
                if (q38Var.i1 == null) {
                    return true;
                }
                pd8 e2 = pd8.e(i8);
                e2.k = !e2.k;
                e2.a.edit().putBoolean("fill_shapes", e2.k).apply();
                boolean z6 = pd8.e(i8).k;
                for (int i9 = 0; i9 < q38Var.i1.getItemsCount(); i9++) {
                    View childAt2 = q38Var.i1.M.getChildAt(i9);
                    if (childAt2 instanceof o38) {
                        y11 y11Var2 = (y11) y11.c.get(i9);
                        ((o38) childAt2).a(z6 ? y11Var2.l() : y11Var2.d(), z6, true);
                    }
                }
                return true;
            case 7:
                v58 v58Var = (v58) obj;
                v58Var.r.setText("");
                v58Var.s.b(true);
                Drawable drawable = v58Var.a;
                if (drawable instanceof em7) {
                    ((em7) drawable).y();
                }
                return true;
            case 8:
                le8 le8Var = (le8) obj;
                gw1 gw1Var2 = le8Var.I;
                if (gw1Var2 != null && le8Var.J != 1) {
                    TLRPC.User i10 = gw1Var2.i();
                    if (le8Var.M == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(le8Var.getParentActivity(), null);
                        le8Var.M = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        le8Var.M.setOnTouchListener(new ty1(le8Var));
                        byte b9 = 2;
                        le8Var.M.setDispatchKeyEventListener(new he8(le8Var, b9));
                        le8Var.M.setShownFromBottom(false);
                        le8Var.N = new c8[2];
                        int i11 = 0;
                        while (i11 < b9) {
                            if ((i11 != 0 || gw1Var2.M4()) && !(i11 == 1 && ijc.D(i10))) {
                                le8Var.N[i11] = new c8(le8Var.getParentActivity(), i11 == 0, i11 == 1);
                                c8[] c8VarArr = le8Var.N;
                                if (i11 != 0) {
                                    c8VarArr[i11].k(fg6.M0(2131745256, null), R.drawable.input_notify_off, null);
                                } else if (ijc.D(i10)) {
                                    c8VarArr[i11].k(fg6.M0(2131745187, null), R.drawable.msg_calendar2, null);
                                } else {
                                    c8VarArr[i11].k(fg6.M0(2131745532, null), R.drawable.msg_calendar2, null);
                                }
                                le8Var.N[i11].setMinimumWidth(ul.M(196.0f));
                                le8Var.M.a(le8Var.N[i11], n0f.o(-1, 48));
                                b = b5;
                                le8Var.N[i11].setOnClickListener(new w0(le8Var, i11, b));
                            } else {
                                b = b5;
                            }
                            i11++;
                            b5 = b;
                            b9 = 2;
                        }
                        le8Var.M.setupRadialSelectors(svb.x0(null, svb.I5, false));
                        o8 o8Var = new o8(le8Var.M, -2, -2);
                        le8Var.L = o8Var;
                        o8Var.b = false;
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
                        z = true;
                        le8Var.L.setOutsideTouchable(true);
                        le8Var.L.setClippingEnabled(true);
                        le8Var.L.setInputMethodMode(2);
                        le8Var.L.setSoftInputMode(0);
                        le8Var.L.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z = true;
                    }
                    le8Var.M.measure(View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31));
                    le8Var.L.setFocusable(z);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    le8Var.L.showAtLocation(view, 51, ul.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - le8Var.M.getMeasuredWidth()), (iArr[1] - le8Var.M.getMeasuredHeight()) - ul.M(2.0f));
                    le8Var.L.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                return false;
            case 9:
                zf8 zf8Var = (zf8) obj;
                gw1 gw1Var3 = zf8Var.V;
                if (gw1Var3 != null && zf8Var.I != 1) {
                    TLRPC.User i12 = gw1Var3.i();
                    if (zf8Var.o0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(zf8Var.getParentActivity(), null);
                        zf8Var.o0 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
                        zf8Var.o0.setOnTouchListener(new ty1(zf8Var));
                        zf8Var.o0.setDispatchKeyEventListener(new sf8(zf8Var, (byte) 4));
                        zf8Var.o0.setShownFromBottom(false);
                        zf8Var.p0 = new c8[2];
                        int i13 = 0;
                        for (int i14 = 2; i13 < i14; i14 = 2) {
                            if ((i13 != 0 || gw1Var3.M4()) && (i13 != 1 || !ijc.D(i12))) {
                                zf8Var.p0[i13] = new c8(zf8Var.getParentActivity(), i13 == 0, i13 == 1);
                                c8[] c8VarArr2 = zf8Var.p0;
                                if (i13 != 0) {
                                    c8VarArr2[i13].k(fg6.M0(2131745256, null), R.drawable.input_notify_off, null);
                                } else if (ijc.D(i12)) {
                                    c8VarArr2[i13].k(fg6.M0(2131745187, null), R.drawable.msg_calendar2, null);
                                } else {
                                    c8VarArr2[i13].k(fg6.M0(2131745532, null), R.drawable.msg_calendar2, null);
                                }
                                zf8Var.p0[i13].setMinimumWidth(ul.M(196.0f));
                                zf8Var.o0.a(zf8Var.p0[i13], n0f.o(-1, 48));
                                zf8Var.p0[i13].setOnClickListener(new w0(zf8Var, i13, b4));
                            }
                            i13++;
                        }
                        zf8Var.o0.setupRadialSelectors(svb.x0(null, zf8Var.x0, false));
                        o8 o8Var2 = new o8(zf8Var.o0, -2, -2);
                        zf8Var.n0 = o8Var2;
                        o8Var2.b = false;
                        o8Var2.setAnimationStyle(R.style.PopupContextAnimation2);
                        z2 = true;
                        zf8Var.n0.setOutsideTouchable(true);
                        zf8Var.n0.setClippingEnabled(true);
                        zf8Var.n0.setInputMethodMode(2);
                        zf8Var.n0.setSoftInputMode(0);
                        zf8Var.n0.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z2 = true;
                    }
                    zf8Var.o0.measure(View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31));
                    zf8Var.n0.setFocusable(z2);
                    int[] iArr2 = new int[2];
                    view.getLocationInWindow(iArr2);
                    zf8Var.n0.showAtLocation(view, 51, ul.M(8.0f) + ((view.getMeasuredWidth() + iArr2[0]) - zf8Var.o0.getMeasuredWidth()), (iArr2[1] - zf8Var.o0.getMeasuredHeight()) - ul.M(2.0f));
                    zf8Var.n0.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                }
                return false;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                wj8 wj8Var2 = photoViewer.d;
                if ((wj8Var2 == null || wj8Var2.U()) && photoViewer.d2 != 11) {
                    e eVar = photoViewer.l4;
                    boolean z7 = (eVar == null || eVar.getLastStoryViewer() == null) ? false : true;
                    gw1 gw1Var4 = photoViewer.k4;
                    if ((gw1Var4 == null || !gw1Var4.W7()) && ((photoViewer.k4 != null || z7 || photoViewer.d != null) && !photoViewer.V1.o())) {
                        gw1 gw1Var5 = photoViewer.k4;
                        if (gw1Var5 != null) {
                            X1 = gw1Var5.i();
                            b2 = photoViewer.k4.M4();
                        } else {
                            wj8 wj8Var3 = photoViewer.d;
                            if (wj8Var3 != null) {
                                long a = wj8Var3.a();
                                X1 = a != 0 ? qh7.s1(photoViewer.U).X1(Long.valueOf(a)) : null;
                                b2 = photoViewer.d.b();
                            }
                        }
                        wj8 wj8Var4 = photoViewer.d;
                        boolean z8 = wj8Var4 != null && wj8Var4.o();
                        wj8 wj8Var5 = photoViewer.d;
                        boolean z9 = wj8Var5 != null && wj8Var5.q();
                        boolean D = ijc.D(X1);
                        wj8 wj8Var6 = photoViewer.d;
                        if (wj8Var6 != null && wj8Var6.u() != null) {
                            Iterator it = photoViewer.d.u().entrySet().iterator();
                            while (it.hasNext()) {
                                Object value = ((Map.Entry) it.next()).getValue();
                                if (value instanceof ct6) {
                                    if (((ct6) value).x != 0) {
                                        z3 = true;
                                    }
                                } else if ((value instanceof gt6) && ((gt6) value).x != 0) {
                                    z3 = true;
                                }
                                if (!z8) {
                                    fi8 fi8Var = photoViewer.V1;
                                    if ((!fi8Var.U0 || fi8Var.b1 <= 0) && ((wj8Var = photoViewer.d) == null || wj8Var.H())) {
                                        int i15 = photoViewer.O4;
                                        Object obj3 = (i15 < 0 || i15 >= photoViewer.g7.size()) ? null : photoViewer.g7.get(photoViewer.O4);
                                        if (photoViewer.s1) {
                                            pj8 pj8Var = photoViewer.W4;
                                            if (!photoViewer.r) {
                                                if (photoViewer.u8 <= 0.0f) {
                                                    if (photoViewer.v8 >= 1.0f) {
                                                        if (obj3 instanceof vs6) {
                                                            break;
                                                        }
                                                        if (pj8Var != null) {
                                                            us6 us6Var = pj8Var.c;
                                                            if (us6Var != null) {
                                                                break;
                                                            }
                                                            if (pj8Var.d == null) {
                                                                if (pj8Var.a == null) {
                                                                    ArrayList arrayList2 = pj8Var.e;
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
                                        wj8 wj8Var7 = photoViewer.d;
                                        HashMap u = wj8Var7 != null ? wj8Var7.u() : null;
                                        for (Object obj4 : u != null ? u.values() : photoViewer.g7) {
                                            if (obj4 == obj3 || !(obj4 instanceof vs6) || !((vs6) obj4).b()) {
                                            }
                                        }
                                        z4 = true;
                                        boolean z10 = z8 && b2 && !z3;
                                        boolean z11 = (z8 || !z9) && !D;
                                        wj8 wj8Var8 = photoViewer.d;
                                        boolean z12 = wj8Var8 == null && wj8Var8.G() > 1;
                                        I = sy5.I(photoViewer.f0, new b83(), view);
                                        I.l(R.drawable.msg_sendfile, fg6.M0(z12 ? 2131745308 : 2131745309, null), new og8(photoViewer, (byte) 28), z4);
                                        I.l(R.drawable.msg_send, fg6.M0(2131745307, null), new og8(photoViewer, (byte) 29), z9);
                                        I.l(R.drawable.msg_replace, fg6.M0(2131745942, null), new eh8(photoViewer, r6 == true ? (byte) 1 : (byte) 0), z9);
                                        I.l(R.drawable.msg_calendar2, fg6.M0(D ? 2131745187 : 2131745532, null), new eh8(photoViewer, (byte) 1), z10);
                                        I.l(R.drawable.input_notify_off, fg6.M0(2131745256, null), new eh8(photoViewer, (byte) 2), z11);
                                        if (I.A() != 0) {
                                            I.Y(5);
                                            I.c0();
                                            return true;
                                        }
                                    }
                                }
                                z4 = false;
                                if (z8) {
                                }
                                if (z8) {
                                }
                                wj8 wj8Var82 = photoViewer.d;
                                if (wj8Var82 == null) {
                                }
                                I = sy5.I(photoViewer.f0, new b83(), view);
                                I.l(R.drawable.msg_sendfile, fg6.M0(z12 ? 2131745308 : 2131745309, null), new og8(photoViewer, (byte) 28), z4);
                                I.l(R.drawable.msg_send, fg6.M0(2131745307, null), new og8(photoViewer, (byte) 29), z9);
                                I.l(R.drawable.msg_replace, fg6.M0(2131745942, null), new eh8(photoViewer, r6 == true ? (byte) 1 : (byte) 0), z9);
                                I.l(R.drawable.msg_calendar2, fg6.M0(D ? 2131745187 : 2131745532, null), new eh8(photoViewer, (byte) 1), z10);
                                I.l(R.drawable.input_notify_off, fg6.M0(2131745256, null), new eh8(photoViewer, (byte) 2), z11);
                                if (I.A() != 0) {
                                }
                            }
                        }
                        z3 = false;
                        if (!z8) {
                        }
                        z4 = false;
                        if (z8) {
                        }
                        if (z8) {
                        }
                        wj8 wj8Var822 = photoViewer.d;
                        if (wj8Var822 == null) {
                        }
                        I = sy5.I(photoViewer.f0, new b83(), view);
                        I.l(R.drawable.msg_sendfile, fg6.M0(z12 ? 2131745308 : 2131745309, null), new og8(photoViewer, (byte) 28), z4);
                        I.l(R.drawable.msg_send, fg6.M0(2131745307, null), new og8(photoViewer, (byte) 29), z9);
                        I.l(R.drawable.msg_replace, fg6.M0(2131745942, null), new eh8(photoViewer, r6 == true ? (byte) 1 : (byte) 0), z9);
                        I.l(R.drawable.msg_calendar2, fg6.M0(D ? 2131745187 : 2131745532, null), new eh8(photoViewer, (byte) 1), z10);
                        I.l(R.drawable.input_notify_off, fg6.M0(2131745256, null), new eh8(photoViewer, (byte) 2), z11);
                        if (I.A() != 0) {
                        }
                    }
                }
                return false;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
                if (profileActivity.K2 == null && !profileActivity.q1) {
                    profileActivity.k3(false);
                }
                return false;
            case 12:
                return ((en9) obj).length() != 0;
            case 13:
                return ((yn9) obj).p0(view);
            case 14:
                o92 o92Var = ((k92) obj).a;
                tp9 tp9Var = o92Var.L;
                nvb nvbVar = o92Var.c;
                b32 b32Var = o92Var.d;
                op9 op9Var = o92Var.K;
                int i16 = o92Var.J;
                if (!uic.h(i16).p()) {
                    new tr8(b32Var.k1, o92Var.getContext(), o92Var.J, 43, true).show();
                    return true;
                }
                if (op9Var.n3() && !op9Var.p3()) {
                    if (op9Var.P3()) {
                        ArrayList<TL_iv.PageBlock> c3 = op9Var.c3();
                        if (!c3.isEmpty()) {
                            e eVar2 = b32Var.k1;
                            gw1 gw1Var6 = eVar2 instanceof gw1 ? (gw1) eVar2 : null;
                            kb7 kb7Var = o92Var.l0;
                            if (kb7Var != null) {
                                kb7Var.f(false);
                                o92Var.l0 = null;
                            }
                            kb7 kb7Var2 = new kb7(o92Var.getContext(), nvbVar);
                            o92Var.l0 = kb7Var2;
                            kb7Var2.setOnDismissListener(new o1(o92Var, b4));
                            long k0 = b32Var.k0();
                            k97 k97Var = gw1Var6 != null ? gw1Var6.F5 : null;
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.id = 0;
                            tL_message.out = true;
                            tL_message.peer_id = qh7.s1(i16).y1(k0);
                            tL_message.from_id = qh7.s1(i16).y1(uic.h(i16).e());
                            tL_message.flags2 |= TLObject.FLAG_13;
                            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                            tL_message.rich_message = richMessage;
                            richMessage.blocks = c3;
                            richMessage.photos = op9Var.E2();
                            tL_message.rich_message.documents = op9Var.B2();
                            if (k97Var != null && !k97Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = k97Var.f1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            k97 k97Var2 = new k97(i16, tL_message, false, false);
                            if (k97Var != null && !k97Var.p) {
                                k97Var2.C = k97Var;
                            }
                            k97Var2.B0 = true;
                            k97Var2.W2 = Boolean.TRUE;
                            k97Var2.n0(null);
                            k97Var2.w1 = true;
                            o92Var.l0.r(xg4.t(k97Var2));
                            h02 sendButton = tp9Var.getSendButton();
                            sendButton.setScaleX(1.0f);
                            sendButton.setScaleY(1.0f);
                            h02 s = o92Var.l0.s(sendButton, true, new x91(o92Var, (byte) 12));
                            if (s != null) {
                                s.setBackground(new xn9(svb.b0(ul.M(22.0f), svb.w0(svb.Di, nvbVar))));
                                kb7 kb7Var3 = o92Var.l0;
                                int M = ul.M(44.0f);
                                kb7Var3.p0 = true;
                                kb7Var3.Y = M;
                            }
                            sy5 I3 = sy5.I(o92Var, nvbVar, sendButton);
                            boolean z13 = gw1Var6 != null && ijc.D(gw1Var6.i());
                            if (gw1Var6 != null && gw1Var6.M4()) {
                                I3.b(R.drawable.msg_calendar2, fg6.M0(z13 ? 2131745187 : 2131745532, null), new bu((Object) o92Var, k0, (byte) 8), false);
                                if (!z13 && k0 > 0) {
                                    I3.b(R.drawable.msg_online, fg6.M0(2131745259, null), new e92(o92Var, r6 == true ? (byte) 1 : (byte) 0), false);
                                }
                            }
                            if (!z13) {
                                I3.b(R.drawable.input_notify_off, fg6.M0(2131745256, null), new e92(o92Var, (byte) 1), false);
                            }
                            I3.b0();
                            o92Var.l0.q(I3);
                            o92Var.l0.show();
                            try {
                                view.performHapticFeedback(3, 2);
                            } catch (Exception unused3) {
                            }
                            return true;
                        }
                    } else if (tp9Var != null) {
                        tp9Var.setSendEnabled(op9Var.P3());
                    }
                }
                return false;
            case 15:
                r8a r8aVar = (r8a) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, r8aVar.getContext());
                String M0 = fg6.M0(2131752028, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.M0(2131752029, null);
                alertDialog$Builder.j(fg6.M0(2131752059, null), new u6a(r8aVar));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                wdVar.N0 = false;
                alertDialog$Builder.i(new yg8(r8aVar, (byte) 7));
                alertDialog$Builder.o();
                r8aVar.w(1.0f);
                try {
                    r8aVar.performHapticFeedback(0, 1);
                } catch (Exception unused4) {
                }
                return true;
            case 16:
                return a(view);
            case 17:
                tqa tqaVar = (tqa) obj;
                if (tqaVar.d == null) {
                    return false;
                }
                int intValue = ((Integer) view.getTag()).intValue();
                qqa qqaVar = tqaVar.d;
                int i17 = tqaVar.c[intValue];
                k97 k97Var3 = tqaVar.b[intValue];
                in6 in6Var = (in6) qqaVar;
                gk4 gk4Var = ((ek4) in6Var.a).d;
                if (!gk4Var.p0.v()) {
                    gk4Var.f(k97Var3, tqaVar, intValue);
                    return true;
                }
                gk4 gk4Var2 = ((ek4) in6Var.a).d;
                SpannableStringBuilder[] spannableStringBuilderArr = gk4.t0;
                gk4Var2.e(i17, tqaVar, k97Var3, intValue);
                return true;
            case 18:
                kjb kjbVar = (kjb) obj;
                Activity activity = kjbVar.b;
                pib pibVar = kjbVar.C0;
                if (pibVar == null || !pibVar.isFrontface()) {
                    return false;
                }
                kjbVar.n();
                kjbVar.F0.setSelected(true);
                kjbVar.s.e(0.85f, 240L, null);
                sy5 I4 = sy5.I(kjbVar.r, kjbVar.a, kjbVar.F0);
                sua suaVar = new sua(activity, 1);
                suaVar.c(kjbVar.s.o);
                suaVar.h = new vhb(kjbVar, r6 == true ? (byte) 1 : (byte) 0);
                I4.q(suaVar);
                I4.o(true);
                sua suaVar2 = new sua(activity, 2);
                suaVar2.b = 0.65f;
                suaVar2.c = 1.0f;
                suaVar2.c(kjbVar.s.p);
                suaVar2.h = new vhb(kjbVar, b6);
                I4.q(suaVar2);
                I4.p = new thb(kjbVar, b6);
                I4.s = (short) 0;
                I4.Y(5);
                I4.d0(ul.M(46.0f), -ul.M(4.0f));
                I4.S(-1155851493);
                I4.c0();
                return true;
            default:
                lambda$show$8 = VideoAds.lambda$show$8((TLRPC.TL_sponsoredMessage) obj, view);
                return lambda$show$8;
        }
    }
}
