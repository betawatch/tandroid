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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lt implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lt(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        bw1 bw1Var;
        final yja yjaVar = (yja) this.b;
        bk3 bk3Var = yjaVar.k1;
        boolean z = yjaVar.Y1;
        Activity activity = yjaVar.X1;
        final byte b = 0;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(yjaVar.getContext());
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        byte b3 = 2;
        if (yjaVar.E1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, yjaVar.H0);
            if (z) {
                uub.h(wtb.Wg, yjaVar.H0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new hja(yjaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new sia(yjaVar, b3));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final a8 a8Var = new a8(1, yjaVar.H0, yjaVar.getContext(), true, false);
            if (z) {
                a8Var.setTextColor(wtb.v0(wtb.eh, yjaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var, sye.o(-1, 48));
            a8Var.j(of6.M0(2131745046, null), 0, null);
            yjaVar.z2 = true;
            a8Var.setChecked(true);
            final a8 a8Var2 = new a8(1, yjaVar.H0, yjaVar.getContext(), false, true);
            if (z) {
                a8Var2.setTextColor(wtb.v0(wtb.eh, yjaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, sye.o(-1, 48));
            a8Var2.j(of6.M0(2131749054, null), 0, null);
            a8Var2.setChecked(!yjaVar.z2);
            a8Var.setOnClickListener(new View.OnClickListener() { // from class: via
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    yja yjaVar2 = yjaVar;
                    switch (b4) {
                        case 0:
                            yjaVar2.z2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!yjaVar2.z2);
                            break;
                        default:
                            yjaVar2.z2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!yjaVar2.z2);
                            break;
                    }
                }
            });
            a8Var2.setOnClickListener(new View.OnClickListener() { // from class: via
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    yja yjaVar2 = yjaVar;
                    switch (b4) {
                        case 0:
                            yjaVar2.z2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!yjaVar2.z2);
                            break;
                        default:
                            yjaVar2.z2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!yjaVar2.z2);
                            break;
                    }
                }
            });
            yja.L0(actionBarPopupWindow$ActionBarPopupWindowLayout, wtb.I5, yjaVar.H0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, sye.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, yjaVar.H0);
        if (z) {
            uub.h(wtb.Wg, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new hja(yjaVar, (byte) 1));
        byte b4 = 3;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new sia(yjaVar, b4));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        a8 a8Var3 = new a8(0, yjaVar.H0, yjaVar.getContext(), true, true);
        if (z) {
            a8Var3.setTextColor(wtb.v0(wtb.eh, yjaVar.H0));
            a8Var3.setIconColor(wtb.v0(wtb.H6, yjaVar.H0));
        }
        a8Var3.j(of6.M0(2131745298, null), R.drawable.input_notify_off, null);
        a8Var3.setMinimumWidth(ol.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var3, sye.o(-1, 48));
        a8Var3.setOnClickListener(new ria(yjaVar, b3));
        a8 a8Var4 = new a8(0, yjaVar.H0, yjaVar.getContext(), true, true);
        if (z) {
            a8Var4.setTextColor(wtb.v0(wtb.eh, yjaVar.H0));
            a8Var4.setIconColor(wtb.v0(wtb.H6, yjaVar.H0));
        }
        a8Var4.j(of6.M0(2131745316, null), R.drawable.msg_send, null);
        a8Var4.setMinimumWidth(ol.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var4, sye.o(-1, 48));
        a8Var4.setOnClickListener(new ria(yjaVar, b4));
        yja.L0(actionBarPopupWindow$ActionBarPopupWindowLayout2, wtb.I5, yjaVar.H0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, sye.o(-1, -2));
        m8 m8Var = new m8(linearLayout, -2, -2);
        yjaVar.A2 = m8Var;
        m8Var.b = false;
        m8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        yjaVar.A2.setOutsideTouchable(true);
        yjaVar.A2.setClippingEnabled(true);
        yjaVar.A2.setInputMethodMode(2);
        yjaVar.A2.setSoftInputMode(0);
        yjaVar.A2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = lka.a;
        SharedPreferences.Editor edit = yg7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), TLObject.FLAG_31));
        yjaVar.A2.setFocusable(true);
        int[] iArr = new int[2];
        bk3Var.getLocationInWindow(iArr);
        yjaVar.A2.showAtLocation(bk3Var, 51, ol.M(8.0f) + ((bk3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), (!yjaVar.d || (bw1Var = yjaVar.W1) == null || bw1Var.m1.getMeasuredHeight() <= ol.M(58.0f)) ? (iArr[1] - linearLayout.getMeasuredHeight()) - ol.M(2.0f) : bk3Var.getMeasuredHeight() + iArr[1]);
        yjaVar.A2.b();
        try {
            bk3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:189:0x0438, code lost:
    
        if (((ds6) r8).g == null) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0444, code lost:
    
        if (r12.b() != false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0456, code lost:
    
        if (r11.isEmpty() != false) goto L204;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x048d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0496 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x04bc  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v7, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // android.view.View.OnLongClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onLongClick(View view) {
        WebBackForwardList webBackForwardList;
        boolean z;
        boolean z2;
        byte b;
        TLRPC.User X1;
        boolean b2;
        boolean z3;
        boolean z4;
        by5 I;
        gi8 gi8Var;
        boolean lambda$show$8;
        byte b3 = this.a;
        byte b4 = 16;
        Object obj = this.b;
        byte b5 = 1;
        ?? r3 = 0;
        switch (b3) {
            case 0:
                final o oVar = (o) obj;
                ArrayList arrayList = oVar.e0;
                if (oVar.v0[0] != null) {
                    float f = oVar.i0.N.d;
                    ex exVar = oVar.L;
                    by5 I2 = by5.I(exVar != null ? exVar.c : oVar.g0, null, view);
                    int w0 = lka.r0 ? wtb.w0(null, wtb.Gl, false) : oVar.v0[0].getBackgroundColor();
                    int w02 = lka.r0 ? wtb.w0(null, wtb.G6, false) : ol.B(oVar.v0[0].getBackgroundColor()) >= 0.721f ? -16777216 : -1;
                    int p1 = wtb.p1(0.65f, w02);
                    kw0 webView = oVar.v0[0].getWebView();
                    if (webView != null) {
                        WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
                        int currentIndex = copyBackForwardList.getCurrentIndex();
                        if (copyBackForwardList.getCurrentIndex() > 0) {
                            int i = 0;
                            while (i < currentIndex) {
                                WebHistoryItem itemAtIndex = copyBackForwardList.getItemAtIndex(i);
                                I2.b(r3, itemAtIndex.getTitle(), new nt(currentIndex, i, webView, (byte) r3), r3);
                                a8 B = I2.B();
                                if (B != null) {
                                    B.setSubtext(itemAtIndex.getUrl());
                                    Bitmap bitmap = (Bitmap) webView.Q.get(itemAtIndex.getUrl());
                                    if (bitmap == null) {
                                        bitmap = itemAtIndex.getFavicon();
                                    }
                                    webBackForwardList = copyBackForwardList;
                                    B.j(itemAtIndex.getTitle(), 0, new ju(bitmap, new Paint(3), (byte) 0));
                                    B.setTextColor(w02);
                                    B.setSubtextColor(p1);
                                } else {
                                    webBackForwardList = copyBackForwardList;
                                }
                                i++;
                                copyBackForwardList = webBackForwardList;
                                r3 = 0;
                            }
                        }
                    }
                    for (final int size = arrayList.size() - 2; size >= 0; size--) {
                        Object obj2 = arrayList.get(size);
                        if (obj2 instanceof lw) {
                            lw lwVar = (lw) obj2;
                            final byte b6 = 0;
                            I2.b(0, lwVar.b(), new Runnable() { // from class: ot
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b7 = b6;
                                    int i2 = size;
                                    o oVar2 = oVar;
                                    switch (b7) {
                                        case 0:
                                            oVar2.E(i2);
                                            break;
                                        default:
                                            oVar2.E(i2);
                                            break;
                                    }
                                }
                            }, false);
                            a8 B2 = I2.B();
                            if (B2 != null) {
                                B2.setSubtext(lwVar.x);
                                Bitmap bitmap2 = webView != null ? (Bitmap) webView.Q.get(lwVar.x) : null;
                                if (bitmap2 == null) {
                                    bitmap2 = lwVar.F;
                                }
                                B2.j(lwVar.b(), 0, new ju(bitmap2, new Paint(3), (byte) 1));
                                B2.setTextColor(w02);
                                B2.setSubtextColor(p1);
                                B2.d(w02, w02);
                            }
                        } else if (obj2 instanceof TLRPC.WebPage) {
                            TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                            final byte b7 = 1;
                            I2.b(0, webPage.title, new Runnable() { // from class: ot
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b72 = b7;
                                    int i2 = size;
                                    o oVar2 = oVar;
                                    switch (b72) {
                                        case 0:
                                            oVar2.E(i2);
                                            break;
                                        default:
                                            oVar2.E(i2);
                                            break;
                                    }
                                }
                            }, false);
                            a8 B3 = I2.B();
                            if (B3 != null) {
                                n79 n79Var = B3.c;
                                B3.j(webPage.title, R.drawable.msg_instant, null);
                                B3.setTextColor(w02);
                                if (!TextUtils.isEmpty(webPage.site_name)) {
                                    B3.setSubtext(webPage.site_name);
                                }
                                B3.setSubtextColor(p1);
                                n79Var.getLayoutParams().width = ol.M(24.0f);
                                n79Var.setScaleX(1.45f);
                                n79Var.setScaleY(1.45f);
                                B3.d(w02, w02);
                            }
                        }
                    }
                    I2.Z(wtb.K(ol.M(40.0f), oVar.i0.getBackgroundColor()));
                    I2.S(w0);
                    if (I2.A() > 0) {
                        oVar.j(new pt(oVar, I2, f, (byte) 0));
                        return true;
                    }
                }
                return false;
            case 1:
                g91 g91Var = (g91) obj;
                j91 j91Var = g91Var.y;
                if (g91Var.n != null) {
                    int i2 = -1;
                    int i3 = -1;
                    for (int i4 = 0; i4 < g91Var.d; i4++) {
                        h91 h91Var = (h91) g91Var.n.get(i4, null);
                        if (h91Var != null) {
                            if (i3 == -1) {
                                i3 = h91Var.h;
                            }
                            i2 = h91Var.h;
                        }
                    }
                    if (i3 >= 0 && i2 >= 0) {
                        j91Var.H = true;
                        j91Var.Q = i3;
                        j91Var.R = i2;
                        j91Var.C0();
                        j91Var.t0();
                    }
                }
                return false;
            case 2:
                nt1 nt1Var = (nt1) obj;
                bw1 bw1Var = nt1Var.c;
                if (ol.P1() || (bw1Var.j8() && !lhc.v(bw1Var.f))) {
                    return false;
                }
                nt1Var.b = nt1Var.a;
                bw1Var.xa(true);
                return true;
            case 3:
                ((s53) obj).c.callOnClick();
                return true;
            case 4:
                final FragmentContextView fragmentContextView = (FragmentContextView) obj;
                float[] fArr = FragmentContextView.W0;
                final float z5 = MediaController.y().z(fragmentContextView.W);
                fragmentContextView.I.e(false, z5);
                v7 v7Var = fragmentContextView.I;
                int i5 = wtb.G8;
                uub.h(i5, fragmentContextView.q0, v7Var);
                v7 v7Var2 = fragmentContextView.I;
                v7Var2.O = fragmentContextView.h instanceof bw1;
                v7Var2.G.setShader(null);
                v7Var2.h = null;
                Bitmap bitmap3 = v7Var2.f;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    v7Var2.f = null;
                }
                fragmentContextView.G.I(wtb.w0(null, i5, false));
                fragmentContextView.G.V();
                fragmentContextView.q(false);
                fragmentContextView.G.setDimMenu(0.3f);
                fragmentContextView.G.U(fragmentContextView.I, null);
                fragmentContextView.G.setOnMenuDismiss(new pic() { // from class: fs4
                    @Override // pic
                    public final void a(Object obj3) {
                        float[] fArr2 = FragmentContextView.W0;
                        if (((Boolean) obj3).booleanValue()) {
                            return;
                        }
                        MediaController y = MediaController.y();
                        FragmentContextView fragmentContextView2 = FragmentContextView.this;
                        fragmentContextView2.l(z5, y.z(fragmentContextView2.W), false);
                    }
                });
                yg7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 5:
                s26 s26Var = (s26) obj;
                int i6 = s26Var.J1;
                if (s26Var.M1 == null) {
                    return true;
                }
                zb8 e = zb8.e(i6);
                e.k = !e.k;
                e.a.edit().putBoolean("fill_shapes", e.k).apply();
                boolean z6 = zb8.e(i6).k;
                for (int i7 = 0; i7 < s26Var.M1.getItemsCount(); i7++) {
                    View childAt = s26Var.M1.M.getChildAt(i7);
                    if (childAt instanceof q26) {
                        s11 s11Var = (s11) s11.c.get(i7);
                        ((q26) childAt).a(z6 ? s11Var.l() : s11Var.d(), z6, true);
                    }
                }
                return true;
            case 6:
                b28 b28Var = (b28) obj;
                int i8 = b28Var.z1;
                if (b28Var.C1 == null) {
                    return true;
                }
                zb8 e2 = zb8.e(i8);
                e2.k = !e2.k;
                e2.a.edit().putBoolean("fill_shapes", e2.k).apply();
                boolean z7 = zb8.e(i8).k;
                for (int i9 = 0; i9 < b28Var.C1.getItemsCount(); i9++) {
                    View childAt2 = b28Var.C1.M.getChildAt(i9);
                    if (childAt2 instanceof z18) {
                        s11 s11Var2 = (s11) s11.c.get(i9);
                        ((z18) childAt2).a(z7 ? s11Var2.l() : s11Var2.d(), z7, true);
                    }
                }
                return true;
            case 7:
                d48 d48Var = (d48) obj;
                d48Var.r.setText("");
                d48Var.s.b(true);
                Drawable drawable = d48Var.a;
                if (drawable instanceof ml7) {
                    ((ml7) drawable).y();
                }
                return true;
            case 8:
                vc8 vc8Var = (vc8) obj;
                bw1 bw1Var2 = vc8Var.I;
                if (bw1Var2 != null && vc8Var.J != 1) {
                    TLRPC.User i10 = bw1Var2.i();
                    if (vc8Var.M == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(vc8Var.getParentActivity(), null);
                        vc8Var.M = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        vc8Var.M.setOnTouchListener(new oy1(vc8Var));
                        byte b8 = 2;
                        vc8Var.M.setDispatchKeyEventListener(new rc8(vc8Var, b8));
                        vc8Var.M.setShownFromBottom(false);
                        vc8Var.N = new a8[2];
                        int i11 = 0;
                        while (i11 < b8) {
                            if ((i11 != 0 || bw1Var2.M4()) && (i11 != 1 || !lhc.D(i10))) {
                                vc8Var.N[i11] = new a8(vc8Var.getParentActivity(), i11 == 0, i11 == 1);
                                a8[] a8VarArr = vc8Var.N;
                                if (i11 != 0) {
                                    a8VarArr[i11].j(of6.M0(2131745298, null), R.drawable.input_notify_off, null);
                                } else if (lhc.D(i10)) {
                                    a8VarArr[i11].j(of6.M0(2131745229, null), R.drawable.msg_calendar2, null);
                                } else {
                                    a8VarArr[i11].j(of6.M0(2131745574, null), R.drawable.msg_calendar2, null);
                                }
                                vc8Var.N[i11].setMinimumWidth(ol.M(196.0f));
                                vc8Var.M.a(vc8Var.N[i11], sye.o(-1, 48));
                                vc8Var.N[i11].setOnClickListener(new w0(vc8Var, i11, (byte) 15));
                            }
                            i11++;
                            b8 = 2;
                        }
                        vc8Var.M.setupRadialSelectors(wtb.w0(null, wtb.I5, false));
                        m8 m8Var = new m8(vc8Var.M, -2, -2);
                        vc8Var.L = m8Var;
                        m8Var.b = false;
                        m8Var.setAnimationStyle(R.style.PopupContextAnimation2);
                        z = true;
                        vc8Var.L.setOutsideTouchable(true);
                        vc8Var.L.setClippingEnabled(true);
                        vc8Var.L.setInputMethodMode(2);
                        vc8Var.L.setSoftInputMode(0);
                        vc8Var.L.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z = true;
                    }
                    vc8Var.M.measure(View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), TLObject.FLAG_31));
                    vc8Var.L.setFocusable(z);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    vc8Var.L.showAtLocation(view, 51, ol.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - vc8Var.M.getMeasuredWidth()), (iArr[1] - vc8Var.M.getMeasuredHeight()) - ol.M(2.0f));
                    vc8Var.L.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                return false;
            case 9:
                je8 je8Var = (je8) obj;
                bw1 bw1Var3 = je8Var.V;
                if (bw1Var3 != null && je8Var.I != 1) {
                    TLRPC.User i12 = bw1Var3.i();
                    if (je8Var.o0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(je8Var.getParentActivity(), null);
                        je8Var.o0 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
                        je8Var.o0.setOnTouchListener(new oy1(je8Var));
                        je8Var.o0.setDispatchKeyEventListener(new ce8(je8Var, (byte) 4));
                        je8Var.o0.setShownFromBottom(false);
                        je8Var.p0 = new a8[2];
                        int i13 = 0;
                        for (int i14 = 2; i13 < i14; i14 = 2) {
                            if ((i13 != 0 || bw1Var3.M4()) && !(i13 == 1 && lhc.D(i12))) {
                                je8Var.p0[i13] = new a8(je8Var.getParentActivity(), i13 == 0, i13 == 1);
                                a8[] a8VarArr2 = je8Var.p0;
                                if (i13 != 0) {
                                    a8VarArr2[i13].j(of6.M0(2131745298, null), R.drawable.input_notify_off, null);
                                } else if (lhc.D(i12)) {
                                    a8VarArr2[i13].j(of6.M0(2131745229, null), R.drawable.msg_calendar2, null);
                                } else {
                                    a8VarArr2[i13].j(of6.M0(2131745574, null), R.drawable.msg_calendar2, null);
                                }
                                je8Var.p0[i13].setMinimumWidth(ol.M(196.0f));
                                je8Var.o0.a(je8Var.p0[i13], sye.o(-1, 48));
                                b = b4;
                                je8Var.p0[i13].setOnClickListener(new w0(je8Var, i13, b));
                            } else {
                                b = b4;
                            }
                            i13++;
                            b4 = b;
                        }
                        je8Var.o0.setupRadialSelectors(wtb.w0(null, je8Var.x0, false));
                        m8 m8Var2 = new m8(je8Var.o0, -2, -2);
                        je8Var.n0 = m8Var2;
                        m8Var2.b = false;
                        m8Var2.setAnimationStyle(R.style.PopupContextAnimation2);
                        z2 = true;
                        je8Var.n0.setOutsideTouchable(true);
                        je8Var.n0.setClippingEnabled(true);
                        je8Var.n0.setInputMethodMode(2);
                        je8Var.n0.setSoftInputMode(0);
                        je8Var.n0.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z2 = true;
                    }
                    je8Var.o0.measure(View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(1000.0f), TLObject.FLAG_31));
                    je8Var.n0.setFocusable(z2);
                    int[] iArr2 = new int[2];
                    view.getLocationInWindow(iArr2);
                    je8Var.n0.showAtLocation(view, 51, ol.M(8.0f) + ((view.getMeasuredWidth() + iArr2[0]) - je8Var.o0.getMeasuredWidth()), (iArr2[1] - je8Var.o0.getMeasuredHeight()) - ol.M(2.0f));
                    je8Var.n0.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                }
                return false;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                gi8 gi8Var2 = photoViewer.d;
                if ((gi8Var2 == null || gi8Var2.U()) && photoViewer.d2 != 11) {
                    e eVar = photoViewer.l4;
                    boolean z8 = (eVar == null || eVar.getLastStoryViewer() == null) ? false : true;
                    bw1 bw1Var4 = photoViewer.k4;
                    if ((bw1Var4 == null || !bw1Var4.W7()) && ((photoViewer.k4 != null || z8 || photoViewer.d != null) && !photoViewer.V1.o())) {
                        bw1 bw1Var5 = photoViewer.k4;
                        if (bw1Var5 != null) {
                            X1 = bw1Var5.i();
                            b2 = photoViewer.k4.M4();
                        } else {
                            gi8 gi8Var3 = photoViewer.d;
                            if (gi8Var3 != null) {
                                long a = gi8Var3.a();
                                X1 = a != 0 ? yg7.s1(photoViewer.U).X1(Long.valueOf(a)) : null;
                                b2 = photoViewer.d.b();
                            }
                        }
                        gi8 gi8Var4 = photoViewer.d;
                        boolean z9 = gi8Var4 != null && gi8Var4.o();
                        gi8 gi8Var5 = photoViewer.d;
                        boolean z10 = gi8Var5 != null && gi8Var5.q();
                        boolean D = lhc.D(X1);
                        gi8 gi8Var6 = photoViewer.d;
                        if (gi8Var6 != null && gi8Var6.u() != null) {
                            Iterator it = photoViewer.d.u().entrySet().iterator();
                            while (it.hasNext()) {
                                Object value = ((Map.Entry) it.next()).getValue();
                                if (value instanceof ks6) {
                                    if (((ks6) value).x != 0) {
                                        z3 = true;
                                    }
                                } else if ((value instanceof os6) && ((os6) value).x != 0) {
                                    z3 = true;
                                }
                                if (!z9) {
                                    qg8 qg8Var = photoViewer.V1;
                                    if ((!qg8Var.U0 || qg8Var.b1 <= 0) && ((gi8Var = photoViewer.d) == null || gi8Var.H())) {
                                        int i15 = photoViewer.O4;
                                        Object obj3 = (i15 < 0 || i15 >= photoViewer.g7.size()) ? null : photoViewer.g7.get(photoViewer.O4);
                                        if (photoViewer.s1) {
                                            zh8 zh8Var = photoViewer.W4;
                                            if (!photoViewer.r) {
                                                if (photoViewer.u8 <= 0.0f) {
                                                    if (photoViewer.v8 >= 1.0f) {
                                                        if (obj3 instanceof ds6) {
                                                            break;
                                                        }
                                                        if (zh8Var != null) {
                                                            cs6 cs6Var = zh8Var.c;
                                                            if (cs6Var != null) {
                                                                break;
                                                            }
                                                            if (zh8Var.d == null) {
                                                                if (zh8Var.a == null) {
                                                                    ArrayList arrayList2 = zh8Var.e;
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
                                        gi8 gi8Var7 = photoViewer.d;
                                        HashMap u = gi8Var7 != null ? gi8Var7.u() : null;
                                        for (Object obj4 : u != null ? u.values() : photoViewer.g7) {
                                            if (obj4 == obj3 || !(obj4 instanceof ds6) || !((ds6) obj4).b()) {
                                            }
                                        }
                                        z4 = true;
                                        boolean z11 = z9 && b2 && !z3;
                                        boolean z12 = (z9 || !z10) && !D;
                                        gi8 gi8Var8 = photoViewer.d;
                                        boolean z13 = gi8Var8 == null && gi8Var8.G() > 1;
                                        I = by5.I(photoViewer.f0, new w73(), view);
                                        I.l(R.drawable.msg_sendfile, of6.M0(z13 ? 2131745350 : 2131745351, null), new ye8(photoViewer, (byte) 28), z4);
                                        I.l(R.drawable.msg_send, of6.M0(2131745349, null), new ye8(photoViewer, (byte) 29), z10);
                                        I.l(R.drawable.msg_replace, of6.M0(2131745983, null), new of8(photoViewer, r3 == true ? (byte) 1 : (byte) 0), z10);
                                        I.l(R.drawable.msg_calendar2, of6.M0(D ? 2131745229 : 2131745574, null), new of8(photoViewer, (byte) 1), z11);
                                        I.l(R.drawable.input_notify_off, of6.M0(2131745298, null), new of8(photoViewer, (byte) 2), z12);
                                        if (I.A() != 0) {
                                            I.Y(5);
                                            I.c0();
                                            return true;
                                        }
                                    }
                                }
                                z4 = false;
                                if (z9) {
                                }
                                if (z9) {
                                }
                                gi8 gi8Var82 = photoViewer.d;
                                if (gi8Var82 == null) {
                                }
                                I = by5.I(photoViewer.f0, new w73(), view);
                                I.l(R.drawable.msg_sendfile, of6.M0(z13 ? 2131745350 : 2131745351, null), new ye8(photoViewer, (byte) 28), z4);
                                I.l(R.drawable.msg_send, of6.M0(2131745349, null), new ye8(photoViewer, (byte) 29), z10);
                                I.l(R.drawable.msg_replace, of6.M0(2131745983, null), new of8(photoViewer, r3 == true ? (byte) 1 : (byte) 0), z10);
                                I.l(R.drawable.msg_calendar2, of6.M0(D ? 2131745229 : 2131745574, null), new of8(photoViewer, (byte) 1), z11);
                                I.l(R.drawable.input_notify_off, of6.M0(2131745298, null), new of8(photoViewer, (byte) 2), z12);
                                if (I.A() != 0) {
                                }
                            }
                        }
                        z3 = false;
                        if (!z9) {
                        }
                        z4 = false;
                        if (z9) {
                        }
                        if (z9) {
                        }
                        gi8 gi8Var822 = photoViewer.d;
                        if (gi8Var822 == null) {
                        }
                        I = by5.I(photoViewer.f0, new w73(), view);
                        I.l(R.drawable.msg_sendfile, of6.M0(z13 ? 2131745350 : 2131745351, null), new ye8(photoViewer, (byte) 28), z4);
                        I.l(R.drawable.msg_send, of6.M0(2131745349, null), new ye8(photoViewer, (byte) 29), z10);
                        I.l(R.drawable.msg_replace, of6.M0(2131745983, null), new of8(photoViewer, r3 == true ? (byte) 1 : (byte) 0), z10);
                        I.l(R.drawable.msg_calendar2, of6.M0(D ? 2131745229 : 2131745574, null), new of8(photoViewer, (byte) 1), z11);
                        I.l(R.drawable.input_notify_off, of6.M0(2131745298, null), new of8(photoViewer, (byte) 2), z12);
                        if (I.A() != 0) {
                        }
                    }
                }
                return false;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.Z6;
                if (profileActivity.K2 == null && !profileActivity.q1) {
                    profileActivity.a3(false);
                }
                return false;
            case 12:
                return ((ml9) obj).length() != 0;
            case 13:
                return ((gm9) obj).p0(view);
            case 14:
                j92 j92Var = ((f92) obj).a;
                co9 co9Var = j92Var.L;
                rtb rtbVar = j92Var.c;
                w22 w22Var = j92Var.d;
                xn9 xn9Var = j92Var.K;
                int i16 = j92Var.J;
                if (!xgc.h(i16).p()) {
                    new cq8(w22Var.k1, j92Var.getContext(), j92Var.J, 43, true).show();
                    return true;
                }
                if (xn9Var.n3() && !xn9Var.p3()) {
                    if (xn9Var.P3()) {
                        ArrayList<TL_iv.PageBlock> c3 = xn9Var.c3();
                        if (!c3.isEmpty()) {
                            e eVar2 = w22Var.k1;
                            bw1 bw1Var6 = eVar2 instanceof bw1 ? (bw1) eVar2 : null;
                            sa7 sa7Var = j92Var.l0;
                            if (sa7Var != null) {
                                sa7Var.f(false);
                                j92Var.l0 = null;
                            }
                            sa7 sa7Var2 = new sa7(j92Var.getContext(), rtbVar);
                            j92Var.l0 = sa7Var2;
                            sa7Var2.setOnDismissListener(new o1(j92Var, (byte) 17));
                            long k0 = w22Var.k0();
                            s87 s87Var = bw1Var6 != null ? bw1Var6.F5 : null;
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.id = 0;
                            tL_message.out = true;
                            tL_message.peer_id = yg7.s1(i16).y1(k0);
                            bw1 bw1Var7 = bw1Var6;
                            tL_message.from_id = yg7.s1(i16).y1(xgc.h(i16).e());
                            tL_message.flags2 |= TLObject.FLAG_13;
                            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                            tL_message.rich_message = richMessage;
                            richMessage.blocks = c3;
                            richMessage.photos = xn9Var.E2();
                            tL_message.rich_message.documents = xn9Var.B2();
                            if (s87Var != null && !s87Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = s87Var.e1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            s87 s87Var2 = new s87(i16, tL_message, false, false);
                            if (s87Var != null && !s87Var.p) {
                                s87Var2.C = s87Var;
                            }
                            s87Var2.B0 = true;
                            s87Var2.W2 = Boolean.TRUE;
                            s87Var2.n0(null);
                            s87Var2.w1 = true;
                            j92Var.l0.r(ig4.t(s87Var2));
                            c02 sendButton = co9Var.getSendButton();
                            sendButton.setScaleX(1.0f);
                            sendButton.setScaleY(1.0f);
                            c02 s = j92Var.l0.s(sendButton, true, new r91(j92Var, (byte) 12));
                            if (s != null) {
                                s.setBackground(new fm9(wtb.b0(ol.M(22.0f), wtb.v0(wtb.Fi, rtbVar))));
                                sa7 sa7Var3 = j92Var.l0;
                                int M = ol.M(44.0f);
                                sa7Var3.p0 = true;
                                sa7Var3.Y = M;
                            }
                            by5 I3 = by5.I(j92Var, rtbVar, sendButton);
                            boolean z14 = bw1Var7 != null && lhc.D(bw1Var7.i());
                            if (bw1Var7 != null && bw1Var7.M4()) {
                                I3.b(R.drawable.msg_calendar2, of6.M0(z14 ? 2131745229 : 2131745574, null), new vt((Object) j92Var, k0, (byte) 8), false);
                                if (!z14 && k0 > 0) {
                                    I3.b(R.drawable.msg_online, of6.M0(2131745301, null), new z82(j92Var, r3 == true ? (byte) 1 : (byte) 0), false);
                                }
                            }
                            if (!z14) {
                                I3.b(R.drawable.input_notify_off, of6.M0(2131745298, null), new z82(j92Var, (byte) 1), false);
                            }
                            I3.b0();
                            j92Var.l0.q(I3);
                            j92Var.l0.show();
                            try {
                                view.performHapticFeedback(3, 2);
                            } catch (Exception unused3) {
                            }
                            return true;
                        }
                    } else if (co9Var != null) {
                        co9Var.setSendEnabled(xn9Var.P3());
                    }
                }
                return false;
            case 15:
                x6a x6aVar = (x6a) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, x6aVar.getContext());
                String M0 = of6.M0(2131752027, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = of6.M0(2131752028, null);
                alertDialog$Builder.j(of6.M0(2131752058, null), new b5a(x6aVar));
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                pdVar.Q0 = false;
                alertDialog$Builder.i(new if8(x6aVar, (byte) 7));
                alertDialog$Builder.o();
                x6aVar.w(1.0f);
                try {
                    x6aVar.performHapticFeedback(0, 1);
                } catch (Exception unused4) {
                }
                return true;
            case 16:
                return a(view);
            case 17:
                yoa yoaVar = (yoa) obj;
                if (yoaVar.d == null) {
                    return false;
                }
                int intValue = ((Integer) view.getTag()).intValue();
                voa voaVar = yoaVar.d;
                int i17 = yoaVar.c[intValue];
                s87 s87Var3 = yoaVar.b[intValue];
                zo3 zo3Var = (zo3) voaVar;
                tj4 tj4Var = ((rj4) zo3Var.b).d;
                if (!tj4Var.p0.x0()) {
                    tj4Var.f(s87Var3, yoaVar, intValue);
                    return true;
                }
                tj4 tj4Var2 = ((rj4) zo3Var.b).d;
                SpannableStringBuilder[] spannableStringBuilderArr = tj4.t0;
                tj4Var2.e(i17, yoaVar, s87Var3, intValue);
                return true;
            case 18:
                nhb nhbVar = (nhb) obj;
                Activity activity = nhbVar.b;
                sgb sgbVar = nhbVar.C0;
                if (sgbVar == null || !sgbVar.isFrontface()) {
                    return false;
                }
                nhbVar.n();
                nhbVar.F0.setSelected(true);
                nhbVar.s.e(0.85f, 240L, null);
                by5 I4 = by5.I(nhbVar.r, nhbVar.a, nhbVar.F0);
                wsa wsaVar = new wsa(activity, 1);
                wsaVar.c(nhbVar.s.o);
                wsaVar.h = new yfb(nhbVar, r3 == true ? (byte) 1 : (byte) 0);
                I4.q(wsaVar);
                I4.o(true);
                wsa wsaVar2 = new wsa(activity, 2);
                wsaVar2.b = 0.65f;
                wsaVar2.c = 1.0f;
                wsaVar2.c(nhbVar.s.p);
                wsaVar2.h = new yfb(nhbVar, b5);
                I4.q(wsaVar2);
                I4.p = new wfb(nhbVar, b5);
                I4.s = (short) 0;
                I4.Y(5);
                I4.d0(ol.M(46.0f), -ol.M(4.0f));
                I4.S(-1155851493);
                I4.c0();
                return true;
            default:
                lambda$show$8 = VideoAds.lambda$show$8((TLRPC.TL_sponsoredMessage) obj, view);
                return lambda$show$8;
        }
    }
}
