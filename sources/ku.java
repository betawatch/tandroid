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
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ku implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ku(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        yv1 yv1Var;
        final rma rmaVar = (rma) this.b;
        ll3 ll3Var = rmaVar.n1;
        boolean z = rmaVar.b2;
        Activity activity = rmaVar.a2;
        final byte b = 0;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(rmaVar.getContext());
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        byte b3 = 2;
        if (rmaVar.H1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, rmaVar.K0);
            if (z) {
                cke.h(aje.Og, rmaVar.K0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new ama(rmaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new mla(rmaVar, b3));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final a8 a8Var = new a8(1, rmaVar.K0, rmaVar.getContext(), true, false);
            if (z) {
                a8Var.setTextColor(aje.u0(aje.Wg, rmaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var, nqh.o(-1, 48));
            a8Var.k(ki6.M0(2131744887, null), 0, null);
            rmaVar.C2 = true;
            a8Var.setChecked(true);
            final a8 a8Var2 = new a8(1, rmaVar.K0, rmaVar.getContext(), false, true);
            if (z) {
                a8Var2.setTextColor(aje.u0(aje.Wg, rmaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, nqh.o(-1, 48));
            a8Var2.k(ki6.M0(2131748950, null), 0, null);
            a8Var2.setChecked(!rmaVar.C2);
            a8Var.setOnClickListener(new View.OnClickListener() { // from class: pla
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    rma rmaVar2 = rmaVar;
                    switch (b4) {
                        case 0:
                            rmaVar2.C2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!rmaVar2.C2);
                            break;
                        default:
                            rmaVar2.C2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!rmaVar2.C2);
                            break;
                    }
                }
            });
            a8Var2.setOnClickListener(new View.OnClickListener() { // from class: pla
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    rma rmaVar2 = rmaVar;
                    switch (b4) {
                        case 0:
                            rmaVar2.C2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!rmaVar2.C2);
                            break;
                        default:
                            rmaVar2.C2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!rmaVar2.C2);
                            break;
                    }
                }
            });
            rma.M0(actionBarPopupWindow$ActionBarPopupWindowLayout, aje.C5, rmaVar.K0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, nqh.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, rmaVar.K0);
        if (z) {
            cke.h(aje.Og, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new ama(rmaVar, (byte) 1));
        byte b4 = 3;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new mla(rmaVar, b4));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        a8 a8Var3 = new a8(0, rmaVar.K0, rmaVar.getContext(), true, true);
        if (z) {
            a8Var3.setTextColor(aje.u0(aje.Wg, rmaVar.K0));
            a8Var3.setIconColor(aje.u0(aje.B6, rmaVar.K0));
        }
        a8Var3.k(ki6.M0(2131745139, null), R.drawable.input_notify_off, null);
        a8Var3.setMinimumWidth(nm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var3, nqh.o(-1, 48));
        a8Var3.setOnClickListener(new lla(rmaVar, b3));
        a8 a8Var4 = new a8(0, rmaVar.K0, rmaVar.getContext(), true, true);
        if (z) {
            a8Var4.setTextColor(aje.u0(aje.Wg, rmaVar.K0));
            a8Var4.setIconColor(aje.u0(aje.B6, rmaVar.K0));
        }
        a8Var4.k(ki6.M0(2131745157, null), R.drawable.msg_send, null);
        a8Var4.setMinimumWidth(nm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var4, nqh.o(-1, 48));
        a8Var4.setOnClickListener(new lla(rmaVar, b4));
        rma.M0(actionBarPopupWindow$ActionBarPopupWindowLayout2, aje.C5, rmaVar.K0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, nqh.o(-1, -2));
        m8 m8Var = new m8(linearLayout, -2, -2);
        rmaVar.D2 = m8Var;
        m8Var.b = false;
        m8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        rmaVar.D2.setOutsideTouchable(true);
        rmaVar.D2.setClippingEnabled(true);
        rmaVar.D2.setInputMethodMode(2);
        rmaVar.D2.setSoftInputMode(0);
        rmaVar.D2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = fna.a;
        SharedPreferences.Editor edit = gj7.g1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
        rmaVar.D2.setFocusable(true);
        int[] iArr = new int[2];
        ll3Var.getLocationInWindow(iArr);
        rmaVar.D2.showAtLocation(ll3Var, 51, nm.M(8.0f) + ((ll3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), (!rmaVar.d || (yv1Var = rmaVar.Z1) == null || yv1Var.q1.getMeasuredHeight() <= nm.M(58.0f)) ? (iArr[1] - linearLayout.getMeasuredHeight()) - nm.M(2.0f) : ll3Var.getMeasuredHeight() + iArr[1]);
        rmaVar.D2.b();
        try {
            ll3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:191:0x043b, code lost:
    
        if (((ou6) r6).g == null) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0449, code lost:
    
        if (r9.b() != false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0461, code lost:
    
        if (r8.isEmpty() != false) goto L205;
     */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0498 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x04a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x04c7  */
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
        nx9 nx9Var;
        hx9 hx9Var;
        byte b;
        qzc b2;
        boolean b3;
        boolean z;
        boolean z2;
        g16 I;
        nl8 nl8Var;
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
                final l lVar = (l) obj;
                ArrayList arrayList = lVar.h0;
                if (lVar.y0[0] != null) {
                    float f = lVar.l0.Q.d;
                    ay ayVar = lVar.O;
                    g16 I2 = g16.I(ayVar != null ? ayVar.c : lVar.j0, null, view);
                    if (fna.q0) {
                        r8 = 0;
                        backgroundColor = aje.v0(null, aje.yl, false);
                    } else {
                        r8 = 0;
                        backgroundColor = lVar.y0[0].getBackgroundColor();
                    }
                    int v0 = fna.q0 ? aje.v0(null, aje.A6, r8) : nm.B(lVar.y0[r8].getBackgroundColor()) >= 0.721f ? -16777216 : -1;
                    int q1 = aje.q1(0.65f, v0);
                    cx0 webView = lVar.y0[r8].getWebView();
                    if (webView != null) {
                        WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
                        int currentIndex = copyBackForwardList.getCurrentIndex();
                        if (copyBackForwardList.getCurrentIndex() > 0) {
                            int i = 0;
                            while (i < currentIndex) {
                                WebHistoryItem itemAtIndex = copyBackForwardList.getItemAtIndex(i);
                                I2.b(0, itemAtIndex.getTitle(), new mu(currentIndex, i, (Object) webView, (byte) 0), false);
                                a8 B = I2.B();
                                if (B != null) {
                                    B.setSubtext(itemAtIndex.getUrl());
                                    Bitmap bitmap = (Bitmap) webView.T.get(itemAtIndex.getUrl());
                                    if (bitmap == null) {
                                        bitmap = itemAtIndex.getFavicon();
                                    }
                                    webBackForwardList = copyBackForwardList;
                                    B.k(itemAtIndex.getTitle(), 0, new gv(bitmap, new Paint(3), (byte) 0));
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
                        if (obj2 instanceof ix) {
                            ix ixVar = (ix) obj2;
                            final byte b9 = 0;
                            I2.b(0, ixVar.b(), new Runnable() { // from class: nu
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b10 = b9;
                                    int i2 = size;
                                    l lVar2 = lVar;
                                    switch (b10) {
                                        case 0:
                                            lVar2.E(i2);
                                            break;
                                        default:
                                            lVar2.E(i2);
                                            break;
                                    }
                                }
                            }, false);
                            a8 B2 = I2.B();
                            if (B2 != null) {
                                B2.setSubtext(ixVar.x);
                                Bitmap bitmap2 = webView != null ? (Bitmap) webView.T.get(ixVar.x) : null;
                                if (bitmap2 == null) {
                                    bitmap2 = ixVar.F;
                                }
                                B2.k(ixVar.b(), 0, new gv(bitmap2, new Paint(3), (byte) 1));
                                B2.setTextColor(v0);
                                B2.setSubtextColor(q1);
                                B2.d(v0, v0);
                            }
                        } else if (obj2 instanceof j2d) {
                            j2d j2dVar = (j2d) obj2;
                            final byte b10 = 1;
                            I2.b(0, j2dVar.title, new Runnable() { // from class: nu
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b102 = b10;
                                    int i2 = size;
                                    l lVar2 = lVar;
                                    switch (b102) {
                                        case 0:
                                            lVar2.E(i2);
                                            break;
                                        default:
                                            lVar2.E(i2);
                                            break;
                                    }
                                }
                            }, false);
                            a8 B3 = I2.B();
                            if (B3 != null) {
                                sa9 sa9Var = B3.c;
                                B3.k(j2dVar.title, R.drawable.msg_instant, null);
                                B3.setTextColor(v0);
                                if (!TextUtils.isEmpty(j2dVar.site_name)) {
                                    B3.setSubtext(j2dVar.site_name);
                                }
                                B3.setSubtextColor(q1);
                                sa9Var.getLayoutParams().width = nm.M(24.0f);
                                sa9Var.setScaleX(1.45f);
                                sa9Var.setScaleY(1.45f);
                                B3.d(v0, v0);
                            }
                        }
                    }
                    I2.Z(aje.I(nm.M(40.0f), lVar.l0.getBackgroundColor()));
                    I2.S(backgroundColor);
                    if (I2.A() > 0) {
                        lVar.j(new ou(lVar, I2, f, (byte) 0));
                        return true;
                    }
                }
                return false;
            case 1:
                aa1 aa1Var = (aa1) obj;
                da1 da1Var = aa1Var.y;
                if (aa1Var.n == null) {
                    return false;
                }
                int i2 = -1;
                int i3 = -1;
                for (int i4 = 0; i4 < aa1Var.d; i4++) {
                    ba1 ba1Var = (ba1) aa1Var.n.get(i4, null);
                    if (ba1Var != null) {
                        if (i3 == -1) {
                            i3 = ba1Var.h;
                        }
                        i2 = ba1Var.h;
                    }
                }
                if (i3 < 0 || i2 < 0) {
                    return false;
                }
                da1Var.K = true;
                da1Var.T = i3;
                da1Var.U = i2;
                da1Var.K0();
                da1Var.B0();
                return false;
            case 2:
                ot1 ot1Var = (ot1) obj;
                yv1 yv1Var = ot1Var.c;
                if (nm.S1() || (yv1Var.u8() && !n6f.v(yv1Var.f))) {
                    return false;
                }
                ot1Var.b = ot1Var.a;
                yv1Var.Ia(true);
                return true;
            case 3:
                ((q53) obj).c.callOnClick();
                return true;
            case 4:
                FragmentContextView fragmentContextView = (FragmentContextView) obj;
                float[] fArr = FragmentContextView.Z0;
                float y = MediaController.x().y(fragmentContextView.c0);
                fragmentContextView.L.e(false, y);
                v7 v7Var = fragmentContextView.L;
                int i5 = aje.A8;
                cke.h(i5, fragmentContextView.t0, v7Var);
                v7 v7Var2 = fragmentContextView.L;
                v7Var2.R = fragmentContextView.h instanceof yv1;
                v7Var2.J.setShader(null);
                v7Var2.h = null;
                Bitmap bitmap3 = v7Var2.f;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    v7Var2.f = null;
                }
                fragmentContextView.J.I(aje.v0(null, i5, false));
                fragmentContextView.J.V();
                fragmentContextView.q(false);
                fragmentContextView.J.setDimMenu(0.3f);
                fragmentContextView.J.U(fragmentContextView.L, null);
                fragmentContextView.J.setOnMenuDismiss(new gu4(fragmentContextView, y, (byte) 0));
                gj7.h1().edit().putInt("speedhint", -15).apply();
                return true;
            case 5:
                s sVar = (s) obj;
                if (sVar.V == null || (nx9Var = sVar.a0) == null || !nx9Var.a() || (hx9Var = sVar.b0) == null || hx9Var.c == 1) {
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
                    qx5 qx5Var = new qx5(sVar, sVar.getContext());
                    sVar.F2 = qx5Var;
                    sVar.addView(qx5Var, nqh.e(-1, -1, yv7.D1));
                }
                sVar.i(1.0f);
                return true;
            case 6:
                t56 t56Var = (t56) obj;
                int i6 = t56Var.u1;
                if (t56Var.x1 != null) {
                    nf8 e = nf8.e(i6);
                    e.k = !e.k;
                    e.a.edit().putBoolean("fill_shapes", e.k).apply();
                    boolean z4 = nf8.e(i6).k;
                    for (int i7 = 0; i7 < t56Var.x1.getItemsCount(); i7++) {
                        View childAt = t56Var.x1.P.getChildAt(i7);
                        if (childAt instanceof r56) {
                            m21 m21Var = (m21) m21.c.get(i7);
                            ((r56) childAt).a(z4 ? m21Var.l() : m21Var.d(), z4, true);
                        }
                    }
                }
                return true;
            case 7:
                y58 y58Var = (y58) obj;
                int i8 = y58Var.l1;
                if (y58Var.o1 != null) {
                    nf8 e2 = nf8.e(i8);
                    e2.k = !e2.k;
                    e2.a.edit().putBoolean("fill_shapes", e2.k).apply();
                    boolean z5 = nf8.e(i8).k;
                    for (int i9 = 0; i9 < y58Var.o1.getItemsCount(); i9++) {
                        View childAt2 = y58Var.o1.P.getChildAt(i9);
                        if (childAt2 instanceof w58) {
                            m21 m21Var2 = (m21) m21.c.get(i9);
                            ((w58) childAt2).a(z5 ? m21Var2.l() : m21Var2.d(), z5, true);
                        }
                    }
                }
                return true;
            case 8:
                a88 a88Var = (a88) obj;
                a88Var.r.setText("");
                a88Var.s.b(true);
                Drawable drawable = a88Var.a;
                if (drawable instanceof wn7) {
                    ((wn7) drawable).z();
                }
                return true;
            case 9:
                eg8 eg8Var = (eg8) obj;
                yv1 yv1Var2 = eg8Var.L;
                if (yv1Var2 == null || eg8Var.M == 1) {
                    return false;
                }
                qzc i10 = yv1Var2.i();
                if (eg8Var.P == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(eg8Var.getParentActivity(), null);
                    eg8Var.P = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                    eg8Var.P.setOnTouchListener(new oy1(eg8Var));
                    byte b11 = 2;
                    eg8Var.P.setDispatchKeyEventListener(new ag8(eg8Var, b11));
                    eg8Var.P.setShownFromBottom(false);
                    eg8Var.Q = new a8[2];
                    int i11 = 0;
                    while (i11 < b11) {
                        if ((i11 != 0 || yv1Var2.T4()) && !(i11 == 1 && n6f.D(i10))) {
                            eg8Var.Q[i11] = new a8(eg8Var.getParentActivity(), i11 == 0, i11 == 1);
                            a8[] a8VarArr = eg8Var.Q;
                            if (i11 != 0) {
                                a8VarArr[i11].k(ki6.M0(2131745139, null), R.drawable.input_notify_off, null);
                            } else if (n6f.D(i10)) {
                                a8VarArr[i11].k(ki6.M0(2131745070, null), R.drawable.msg_calendar2, null);
                            } else {
                                a8VarArr[i11].k(ki6.M0(2131745421, null), R.drawable.msg_calendar2, null);
                            }
                            eg8Var.Q[i11].setMinimumWidth(nm.M(196.0f));
                            eg8Var.P.a(eg8Var.Q[i11], nqh.o(-1, 48));
                            b = b6;
                            eg8Var.Q[i11].setOnClickListener(new v0(eg8Var, i11, b));
                        } else {
                            b = b6;
                        }
                        i11++;
                        b6 = b;
                        b11 = 2;
                    }
                    eg8Var.P.setupRadialSelectors(aje.v0(null, aje.C5, false));
                    m8 m8Var = new m8(eg8Var.P, -2, -2);
                    eg8Var.O = m8Var;
                    m8Var.b = false;
                    m8Var.setAnimationStyle(R.style.PopupContextAnimation2);
                    eg8Var.O.setOutsideTouchable(true);
                    eg8Var.O.setClippingEnabled(true);
                    eg8Var.O.setInputMethodMode(2);
                    eg8Var.O.setSoftInputMode(0);
                    eg8Var.O.getContentView().setFocusableInTouchMode(true);
                }
                eg8Var.P.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
                eg8Var.O.setFocusable(true);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                eg8Var.O.showAtLocation(view, 51, nm.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - eg8Var.P.getMeasuredWidth()), (iArr[1] - eg8Var.P.getMeasuredHeight()) - nm.M(2.0f));
                eg8Var.O.b();
                try {
                    view.performHapticFeedback(3, 2);
                    return false;
                } catch (Exception unused2) {
                    return false;
                }
            case 10:
                sh8 sh8Var = (sh8) obj;
                yv1 yv1Var3 = sh8Var.Y;
                if (yv1Var3 == null || sh8Var.L == 1) {
                    return false;
                }
                qzc i12 = yv1Var3.i();
                if (sh8Var.r0 == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(sh8Var.getParentActivity(), null);
                    sh8Var.r0 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
                    sh8Var.r0.setOnTouchListener(new oy1(sh8Var));
                    sh8Var.r0.setDispatchKeyEventListener(new lh8(sh8Var, (byte) 4));
                    sh8Var.r0.setShownFromBottom(false);
                    sh8Var.s0 = new a8[2];
                    int i13 = 0;
                    for (int i14 = 2; i13 < i14; i14 = 2) {
                        if ((i13 != 0 || yv1Var3.T4()) && (i13 != 1 || !n6f.D(i12))) {
                            sh8Var.s0[i13] = new a8(sh8Var.getParentActivity(), i13 == 0, i13 == 1);
                            a8[] a8VarArr2 = sh8Var.s0;
                            if (i13 != 0) {
                                a8VarArr2[i13].k(ki6.M0(2131745139, null), R.drawable.input_notify_off, null);
                            } else if (n6f.D(i12)) {
                                a8VarArr2[i13].k(ki6.M0(2131745070, null), R.drawable.msg_calendar2, null);
                            } else {
                                a8VarArr2[i13].k(ki6.M0(2131745421, null), R.drawable.msg_calendar2, null);
                            }
                            sh8Var.s0[i13].setMinimumWidth(nm.M(196.0f));
                            sh8Var.r0.a(sh8Var.s0[i13], nqh.o(-1, 48));
                            sh8Var.s0[i13].setOnClickListener(new v0(sh8Var, i13, b5));
                        }
                        i13++;
                    }
                    sh8Var.r0.setupRadialSelectors(aje.v0(null, sh8Var.A0, false));
                    m8 m8Var2 = new m8(sh8Var.r0, -2, -2);
                    sh8Var.q0 = m8Var2;
                    m8Var2.b = false;
                    m8Var2.setAnimationStyle(R.style.PopupContextAnimation2);
                    sh8Var.q0.setOutsideTouchable(true);
                    sh8Var.q0.setClippingEnabled(true);
                    sh8Var.q0.setInputMethodMode(2);
                    sh8Var.q0.setSoftInputMode(0);
                    sh8Var.q0.getContentView().setFocusableInTouchMode(true);
                }
                sh8Var.r0.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
                sh8Var.q0.setFocusable(true);
                int[] iArr2 = new int[2];
                view.getLocationInWindow(iArr2);
                sh8Var.q0.showAtLocation(view, 51, nm.M(8.0f) + ((view.getMeasuredWidth() + iArr2[0]) - sh8Var.r0.getMeasuredWidth()), (iArr2[1] - sh8Var.r0.getMeasuredHeight()) - nm.M(2.0f));
                sh8Var.q0.b();
                try {
                    view.performHapticFeedback(3, 2);
                    return false;
                } catch (Exception unused3) {
                    return false;
                }
            case 11:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                nl8 nl8Var2 = photoViewer.d;
                if ((nl8Var2 == null || nl8Var2.U()) && photoViewer.g2 != 11) {
                    e eVar = photoViewer.o4;
                    boolean z6 = (eVar == null || eVar.getLastStoryViewer() == null) ? false : true;
                    yv1 yv1Var4 = photoViewer.n4;
                    if ((yv1Var4 == null || !yv1Var4.f8()) && ((photoViewer.n4 != null || z6 || photoViewer.d != null) && !photoViewer.Y1.o())) {
                        yv1 yv1Var5 = photoViewer.n4;
                        if (yv1Var5 != null) {
                            b2 = yv1Var5.i();
                            b3 = photoViewer.n4.T4();
                        } else {
                            nl8 nl8Var3 = photoViewer.d;
                            if (nl8Var3 != null) {
                                long a = nl8Var3.a();
                                b2 = a != 0 ? gj7.w1(photoViewer.X).b2(Long.valueOf(a)) : null;
                                b3 = photoViewer.d.b();
                            }
                        }
                        nl8 nl8Var4 = photoViewer.d;
                        boolean z7 = nl8Var4 != null && nl8Var4.o();
                        nl8 nl8Var5 = photoViewer.d;
                        boolean z8 = nl8Var5 != null && nl8Var5.q();
                        boolean D = n6f.D(b2);
                        nl8 nl8Var6 = photoViewer.d;
                        if (nl8Var6 != null && nl8Var6.u() != null) {
                            Iterator it = photoViewer.d.u().entrySet().iterator();
                            while (it.hasNext()) {
                                Object value = ((Map.Entry) it.next()).getValue();
                                if (!(value instanceof uu6)) {
                                    z = (value instanceof yu6) && ((yu6) value).x != 0;
                                } else if (((uu6) value).x != 0) {
                                }
                                if (!z7) {
                                    yj8 yj8Var = photoViewer.Y1;
                                    if ((!yj8Var.X0 || yj8Var.e1 <= 0) && ((nl8Var = photoViewer.d) == null || nl8Var.H())) {
                                        int i15 = photoViewer.R4;
                                        Object obj3 = (i15 < 0 || i15 >= photoViewer.j7.size()) ? null : photoViewer.j7.get(photoViewer.R4);
                                        if (photoViewer.v1) {
                                            ag2 ag2Var = photoViewer.Z4;
                                            if (!photoViewer.r) {
                                                if (photoViewer.y8 <= 0.0f) {
                                                    if (photoViewer.z8 >= 1.0f) {
                                                        if (obj3 instanceof ou6) {
                                                            break;
                                                        }
                                                        if (ag2Var != null) {
                                                            nu6 nu6Var = (nu6) ag2Var.d;
                                                            if (nu6Var != null) {
                                                                break;
                                                            }
                                                            if (((wu6) ag2Var.e) == null) {
                                                                if (((String) ag2Var.b) == null) {
                                                                    ArrayList arrayList2 = (ArrayList) ag2Var.f;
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
                                        nl8 nl8Var7 = photoViewer.d;
                                        HashMap u = nl8Var7 != null ? nl8Var7.u() : null;
                                        for (Object obj4 : u != null ? u.values() : photoViewer.j7) {
                                            if (obj4 == obj3 || !(obj4 instanceof ou6) || !((ou6) obj4).b()) {
                                            }
                                        }
                                        z2 = true;
                                        boolean z9 = z7 && b3 && !z;
                                        boolean z10 = (z7 || !z8) && !D;
                                        nl8 nl8Var8 = photoViewer.d;
                                        boolean z11 = nl8Var8 == null && nl8Var8.G() > 1;
                                        I = g16.I(photoViewer.i0, new x73(), view);
                                        I.l(R.drawable.msg_sendfile, ki6.M0(z11 ? 2131745191 : 2131745192, null), new hi8(photoViewer, (byte) 28), z2);
                                        I.l(R.drawable.msg_send, ki6.M0(2131745190, null), new hi8(photoViewer, (byte) 29), z8);
                                        I.l(R.drawable.msg_replace, ki6.M0(2131745831, null), new xi8(photoViewer, (byte) 0), z8);
                                        I.l(R.drawable.msg_calendar2, ki6.M0(D ? 2131745070 : 2131745421, null), new xi8(photoViewer, b7), z9);
                                        I.l(R.drawable.input_notify_off, ki6.M0(2131745139, null), new xi8(photoViewer, (byte) 2), z10);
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
                                nl8 nl8Var82 = photoViewer.d;
                                if (nl8Var82 == null) {
                                }
                                I = g16.I(photoViewer.i0, new x73(), view);
                                I.l(R.drawable.msg_sendfile, ki6.M0(z11 ? 2131745191 : 2131745192, null), new hi8(photoViewer, (byte) 28), z2);
                                I.l(R.drawable.msg_send, ki6.M0(2131745190, null), new hi8(photoViewer, (byte) 29), z8);
                                I.l(R.drawable.msg_replace, ki6.M0(2131745831, null), new xi8(photoViewer, (byte) 0), z8);
                                I.l(R.drawable.msg_calendar2, ki6.M0(D ? 2131745070 : 2131745421, null), new xi8(photoViewer, b7), z9);
                                I.l(R.drawable.input_notify_off, ki6.M0(2131745139, null), new xi8(photoViewer, (byte) 2), z10);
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
                        nl8 nl8Var822 = photoViewer.d;
                        if (nl8Var822 == null) {
                        }
                        I = g16.I(photoViewer.i0, new x73(), view);
                        I.l(R.drawable.msg_sendfile, ki6.M0(z11 ? 2131745191 : 2131745192, null), new hi8(photoViewer, (byte) 28), z2);
                        I.l(R.drawable.msg_send, ki6.M0(2131745190, null), new hi8(photoViewer, (byte) 29), z8);
                        I.l(R.drawable.msg_replace, ki6.M0(2131745831, null), new xi8(photoViewer, (byte) 0), z8);
                        I.l(R.drawable.msg_calendar2, ki6.M0(D ? 2131745070 : 2131745421, null), new xi8(photoViewer, b7), z9);
                        I.l(R.drawable.input_notify_off, ki6.M0(2131745139, null), new xi8(photoViewer, (byte) 2), z10);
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
                return ((do9) obj).length() != 0;
            case 14:
                return ((xo9) obj).x0(view);
            case 15:
                h92 h92Var = (h92) ((pp6) obj).b;
                rq9 rq9Var = h92Var.O;
                wie wieVar = h92Var.c;
                v22 v22Var = h92Var.d;
                mq9 mq9Var = h92Var.N;
                int i16 = h92Var.M;
                if (!b6f.h(i16).p()) {
                    new lt8(v22Var.n1, h92Var.getContext(), h92Var.M, 43, true).show();
                    return true;
                }
                if (mq9Var.p3() && !mq9Var.r3()) {
                    if (mq9Var.R3()) {
                        ArrayList<TL_iv.PageBlock> e3 = mq9Var.e3();
                        if (!e3.isEmpty()) {
                            e eVar2 = v22Var.n1;
                            yv1 yv1Var6 = eVar2 instanceof yv1 ? (yv1) eVar2 : null;
                            vc7 vc7Var = h92Var.o0;
                            if (vc7Var != null) {
                                vc7Var.f(false);
                                h92Var.o0 = null;
                            }
                            vc7 vc7Var2 = new vc7(h92Var.getContext(), wieVar);
                            h92Var.o0 = vc7Var2;
                            vc7Var2.setOnDismissListener(new n1(h92Var, b5));
                            long k0 = v22Var.k0();
                            xa7 xa7Var = yv1Var6 != null ? yv1Var6.K5 : null;
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.id = 0;
                            tL_message.out = true;
                            tL_message.peer_id = gj7.w1(i16).C1(k0);
                            tL_message.from_id = gj7.w1(i16).C1(b6f.h(i16).e());
                            tL_message.flags2 |= TLObject.FLAG_13;
                            ylc ylcVar = new ylc();
                            tL_message.rich_message = ylcVar;
                            ylcVar.blocks = e3;
                            ylcVar.photos = mq9Var.G2();
                            tL_message.rich_message.documents = mq9Var.D2();
                            if (xa7Var != null && !xa7Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = xa7Var.j1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            xa7 xa7Var2 = new xa7(i16, tL_message, false, false);
                            if (xa7Var != null && !xa7Var.p) {
                                xa7Var2.C = xa7Var;
                            }
                            xa7Var2.B0 = true;
                            xa7Var2.c3 = Boolean.TRUE;
                            xa7Var2.o0(null);
                            xa7Var2.w1 = true;
                            h92Var.o0.r(ss6.t(xa7Var2));
                            e02 sendButton = rq9Var.getSendButton();
                            sendButton.setScaleX(1.0f);
                            sendButton.setScaleY(1.0f);
                            e02 s = h92Var.o0.s(sendButton, true, new o81(h92Var, (byte) 14));
                            if (s != null) {
                                s.setBackground(new wo9(aje.Z(nm.M(22.0f), aje.u0(aje.xi, wieVar))));
                                vc7 vc7Var3 = h92Var.o0;
                                int M = nm.M(44.0f);
                                vc7Var3.s0 = true;
                                vc7Var3.b0 = M;
                            }
                            g16 I3 = g16.I(h92Var, wieVar, sendButton);
                            boolean z12 = yv1Var6 != null && n6f.D(yv1Var6.i());
                            if (yv1Var6 == null || !yv1Var6.T4()) {
                                z3 = false;
                            } else {
                                z3 = false;
                                z3 = false;
                                z3 = false;
                                I3.b(R.drawable.msg_calendar2, ki6.M0(z12 ? 2131745070 : 2131745421, null), new tu((Object) h92Var, k0, (byte) 8), false);
                                if (!z12 && k0 > 0) {
                                    I3.b(R.drawable.msg_online, ki6.M0(2131745142, null), new z82(h92Var, z3 ? (byte) 1 : (byte) 0), false);
                                }
                            }
                            if (!z12) {
                                I3.b(R.drawable.input_notify_off, ki6.M0(2131745139, null), new z82(h92Var, b7), z3);
                            }
                            I3.b0();
                            h92Var.o0.q(I3);
                            h92Var.o0.show();
                            try {
                                view.performHapticFeedback(3, 2);
                                return true;
                            } catch (Exception unused4) {
                                return true;
                            }
                        }
                    } else if (rq9Var != null) {
                        rq9Var.setSendEnabled(mq9Var.R3());
                    }
                }
                return false;
            case 16:
                v9a v9aVar = (v9a) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, v9aVar.getContext());
                String M0 = ki6.M0(2131751993, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(2131751994, null);
                alertDialog$Builder.j(ki6.M0(2131752024, null), new z7a(v9aVar));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                zeVar.Q0 = false;
                alertDialog$Builder.i(new ri8(v9aVar, (byte) 7));
                alertDialog$Builder.o();
                v9aVar.v(1.0f);
                try {
                    v9aVar.performHapticFeedback(0, 1);
                } catch (Exception unused5) {
                }
                return true;
            case 17:
                return a(view);
            case 18:
                yqa yqaVar = (yqa) obj;
                if (yqaVar.d == null) {
                    return false;
                }
                int intValue = ((Integer) view.getTag()).intValue();
                wqa wqaVar = yqaVar.d;
                int i17 = yqaVar.c[intValue];
                xa7 xa7Var3 = yqaVar.b[intValue];
                mk4 mk4Var = (mk4) wqaVar;
                ul4 ul4Var = ((sl4) mk4Var.a).d;
                if (!ul4Var.s0.q()) {
                    ul4Var.f(xa7Var3, yqaVar, intValue);
                    return true;
                }
                ul4 ul4Var2 = ((sl4) mk4Var.a).d;
                SpannableStringBuilder[] spannableStringBuilderArr = ul4.w0;
                ul4Var2.e(i17, yqaVar, xa7Var3, intValue);
                return true;
            case 19:
                xjb xjbVar = (xjb) obj;
                Activity activity = xjbVar.b;
                cjb cjbVar = xjbVar.F0;
                if (cjbVar == null || !cjbVar.isFrontface()) {
                    return false;
                }
                xjbVar.n();
                xjbVar.I0.setSelected(true);
                xjbVar.s.e(0.85f, 240L, null);
                g16 I4 = g16.I(xjbVar.r, xjbVar.a, xjbVar.I0);
                hva hvaVar = new hva(activity, 1);
                hvaVar.c(xjbVar.s.o);
                hvaVar.h = new iib(xjbVar, b8);
                I4.q(hvaVar);
                I4.o(true);
                hva hvaVar2 = new hva(activity, 2);
                hvaVar2.b = 0.65f;
                hvaVar2.c = 1.0f;
                hvaVar2.c(xjbVar.s.p);
                hvaVar2.h = new iib(xjbVar, b7);
                I4.q(hvaVar2);
                I4.p = new gib(xjbVar, b7);
                I4.s = (short) 0;
                I4.Y(5);
                I4.d0(nm.M(46.0f), -nm.M(4.0f));
                I4.S(-1155851493);
                I4.c0();
                return true;
            default:
                lambda$show$8 = VideoAds.lambda$show$8((bpc) obj, view);
                return lambda$show$8;
        }
    }
}
