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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
        final noa noaVar = (noa) this.b;
        ml3 ml3Var = noaVar.n1;
        boolean z = noaVar.b2;
        Activity activity = noaVar.a2;
        final byte b = 0;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(noaVar.getContext());
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        byte b3 = 2;
        if (noaVar.H1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, noaVar.K0);
            if (z) {
                ane.h(yle.Og, noaVar.K0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new wna(noaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new ina(noaVar, b3));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final a8 a8Var = new a8(1, noaVar.K0, noaVar.getContext(), true, false);
            if (z) {
                a8Var.setTextColor(yle.u0(yle.Wg, noaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var, euh.o(-1, 48));
            a8Var.k(fj6.M0(2131744854, null), 0, null);
            noaVar.C2 = true;
            a8Var.setChecked(true);
            final a8 a8Var2 = new a8(1, noaVar.K0, noaVar.getContext(), false, true);
            if (z) {
                a8Var2.setTextColor(yle.u0(yle.Wg, noaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, euh.o(-1, 48));
            a8Var2.k(fj6.M0(2131748950, null), 0, null);
            a8Var2.setChecked(!noaVar.C2);
            a8Var.setOnClickListener(new View.OnClickListener() { // from class: lna
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    noa noaVar2 = noaVar;
                    switch (b4) {
                        case 0:
                            noaVar2.C2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!noaVar2.C2);
                            break;
                        default:
                            noaVar2.C2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!noaVar2.C2);
                            break;
                    }
                }
            });
            a8Var2.setOnClickListener(new View.OnClickListener() { // from class: lna
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    noa noaVar2 = noaVar;
                    switch (b4) {
                        case 0:
                            noaVar2.C2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!noaVar2.C2);
                            break;
                        default:
                            noaVar2.C2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!noaVar2.C2);
                            break;
                    }
                }
            });
            noa.M0(actionBarPopupWindow$ActionBarPopupWindowLayout, yle.C5, noaVar.K0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, euh.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, noaVar.K0);
        if (z) {
            ane.h(yle.Og, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new wna(noaVar, (byte) 1));
        byte b4 = 3;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new ina(noaVar, b4));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        a8 a8Var3 = new a8(0, noaVar.K0, noaVar.getContext(), true, true);
        if (z) {
            a8Var3.setTextColor(yle.u0(yle.Wg, noaVar.K0));
            a8Var3.setIconColor(yle.u0(yle.B6, noaVar.K0));
        }
        a8Var3.k(fj6.M0(2131745106, null), R.drawable.input_notify_off, null);
        a8Var3.setMinimumWidth(nm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var3, euh.o(-1, 48));
        a8Var3.setOnClickListener(new hna(noaVar, b3));
        a8 a8Var4 = new a8(0, noaVar.K0, noaVar.getContext(), true, true);
        if (z) {
            a8Var4.setTextColor(yle.u0(yle.Wg, noaVar.K0));
            a8Var4.setIconColor(yle.u0(yle.B6, noaVar.K0));
        }
        a8Var4.k(fj6.M0(2131745124, null), R.drawable.msg_send, null);
        a8Var4.setMinimumWidth(nm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var4, euh.o(-1, 48));
        a8Var4.setOnClickListener(new hna(noaVar, b4));
        noa.M0(actionBarPopupWindow$ActionBarPopupWindowLayout2, yle.C5, noaVar.K0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, euh.o(-1, -2));
        m8 m8Var = new m8(linearLayout, -2, -2);
        noaVar.D2 = m8Var;
        m8Var.b = false;
        m8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        noaVar.D2.setOutsideTouchable(true);
        noaVar.D2.setClippingEnabled(true);
        noaVar.D2.setInputMethodMode(2);
        noaVar.D2.setSoftInputMode(0);
        noaVar.D2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = apa.a;
        SharedPreferences.Editor edit = mk7.g1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
        noaVar.D2.setFocusable(true);
        int[] iArr = new int[2];
        ml3Var.getLocationInWindow(iArr);
        noaVar.D2.showAtLocation(ml3Var, 51, nm.M(8.0f) + ((ml3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), (!noaVar.d || (yv1Var = noaVar.Z1) == null || yv1Var.q1.getMeasuredHeight() <= nm.M(58.0f)) ? (iArr[1] - linearLayout.getMeasuredHeight()) - nm.M(2.0f) : ml3Var.getMeasuredHeight() + iArr[1]);
        noaVar.D2.b();
        try {
            ml3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:191:0x043b, code lost:
    
        if (((uv6) r6).g == null) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0449, code lost:
    
        if (r8.b() != false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0461, code lost:
    
        if (r7.isEmpty() != false) goto L205;
     */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0498 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x04a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x04c7  */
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
        hz9 hz9Var;
        bz9 bz9Var;
        byte b;
        k2d b2;
        boolean b3;
        boolean z;
        boolean z2;
        h16 I;
        fn8 fn8Var;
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
                    ay ayVar = lVar.O;
                    h16 I2 = h16.I(ayVar != null ? ayVar.c : lVar.j0, null, view);
                    if (apa.q0) {
                        r6 = 0;
                        backgroundColor = yle.v0(null, yle.yl, false);
                    } else {
                        r6 = 0;
                        backgroundColor = lVar.y0[0].getBackgroundColor();
                    }
                    int v0 = apa.q0 ? yle.v0(null, yle.A6, r6) : nm.B(lVar.y0[r6].getBackgroundColor()) >= 0.721f ? -16777216 : -1;
                    int q1 = yle.q1(0.65f, v0);
                    dx0 webView = lVar.y0[r6].getWebView();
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
                            final byte b10 = 0;
                            I2.b(0, ixVar.b(), new Runnable() { // from class: nu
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
                        } else if (obj2 instanceof d5d) {
                            d5d d5dVar = (d5d) obj2;
                            final byte b11 = 1;
                            I2.b(0, d5dVar.title, new Runnable() { // from class: nu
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
                            a8 B3 = I2.B();
                            if (B3 != null) {
                                lc9 lc9Var = B3.c;
                                B3.k(d5dVar.title, R.drawable.msg_instant, null);
                                B3.setTextColor(v0);
                                if (!TextUtils.isEmpty(d5dVar.site_name)) {
                                    B3.setSubtext(d5dVar.site_name);
                                }
                                B3.setSubtextColor(q1);
                                lc9Var.getLayoutParams().width = nm.M(24.0f);
                                lc9Var.setScaleX(1.45f);
                                lc9Var.setScaleY(1.45f);
                                B3.d(v0, v0);
                            }
                        }
                    }
                    I2.Z(yle.I(nm.M(40.0f), lVar.l0.getBackgroundColor()));
                    I2.S(backgroundColor);
                    if (I2.A() > 0) {
                        lVar.j(new ou(lVar, I2, f, (byte) 0));
                        return true;
                    }
                }
                return false;
            case 1:
                ba1 ba1Var = (ba1) obj;
                ea1 ea1Var = ba1Var.y;
                if (ba1Var.n == null) {
                    return false;
                }
                int i2 = -1;
                int i3 = -1;
                for (int i4 = 0; i4 < ba1Var.d; i4++) {
                    ca1 ca1Var = (ca1) ba1Var.n.get(i4, null);
                    if (ca1Var != null) {
                        if (i3 == -1) {
                            i3 = ca1Var.h;
                        }
                        i2 = ca1Var.h;
                    }
                }
                if (i3 < 0 || i2 < 0) {
                    return false;
                }
                ea1Var.K = true;
                ea1Var.T = i3;
                ea1Var.U = i2;
                ea1Var.K0();
                ea1Var.B0();
                return false;
            case 2:
                qt1 qt1Var = (qt1) obj;
                yv1 yv1Var = qt1Var.c;
                if (nm.S1() || (yv1Var.u8() && !faf.v(yv1Var.f))) {
                    return false;
                }
                qt1Var.b = qt1Var.a;
                yv1Var.Ia(true);
                return true;
            case 3:
                ((r53) obj).c.callOnClick();
                return true;
            case 4:
                FragmentContextView fragmentContextView = (FragmentContextView) obj;
                float[] fArr = FragmentContextView.Z0;
                float y = MediaController.x().y(fragmentContextView.c0);
                fragmentContextView.L.e(false, y);
                v7 v7Var = fragmentContextView.L;
                int i5 = yle.A8;
                ane.h(i5, fragmentContextView.t0, v7Var);
                v7 v7Var2 = fragmentContextView.L;
                v7Var2.R = fragmentContextView.h instanceof yv1;
                v7Var2.J.setShader(null);
                v7Var2.h = null;
                Bitmap bitmap3 = v7Var2.f;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    v7Var2.f = null;
                }
                fragmentContextView.J.J(yle.v0(null, i5, false));
                fragmentContextView.J.W();
                fragmentContextView.q(false);
                fragmentContextView.J.setDimMenu(0.3f);
                fragmentContextView.J.V(fragmentContextView.L, null);
                fragmentContextView.J.setOnMenuDismiss(new hu4(fragmentContextView, y, (byte) 0));
                mk7.h1().edit().putInt("speedhint", -15).apply();
                return true;
            case 5:
                s sVar = (s) obj;
                if (sVar.W == null || (hz9Var = sVar.b0) == null || !hz9Var.a() || (bz9Var = sVar.c0) == null || bz9Var.c == 1) {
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
                    rx5 rx5Var = new rx5(sVar, sVar.getContext());
                    sVar.G2 = rx5Var;
                    sVar.addView(rx5Var, euh.e(-1, -1, ex7.D1));
                }
                sVar.i(1.0f);
                return true;
            case 6:
                u56 u56Var = (u56) obj;
                int i6 = u56Var.u1;
                if (u56Var.x1 != null) {
                    fh8 e = fh8.e(i6);
                    e.k = !e.k;
                    e.a.edit().putBoolean("fill_shapes", e.k).apply();
                    boolean z4 = fh8.e(i6).k;
                    for (int i7 = 0; i7 < u56Var.x1.getItemsCount(); i7++) {
                        View childAt = u56Var.x1.P.getChildAt(i7);
                        if (childAt instanceof s56) {
                            n21 n21Var = (n21) n21.c.get(i7);
                            ((s56) childAt).a(z4 ? n21Var.l() : n21Var.d(), z4, true);
                        }
                    }
                }
                return true;
            case 7:
                q78 q78Var = (q78) obj;
                int i8 = q78Var.l1;
                if (q78Var.o1 != null) {
                    fh8 e2 = fh8.e(i8);
                    e2.k = !e2.k;
                    e2.a.edit().putBoolean("fill_shapes", e2.k).apply();
                    boolean z5 = fh8.e(i8).k;
                    for (int i9 = 0; i9 < q78Var.o1.getItemsCount(); i9++) {
                        View childAt2 = q78Var.o1.P.getChildAt(i9);
                        if (childAt2 instanceof o78) {
                            n21 n21Var2 = (n21) n21.c.get(i9);
                            ((o78) childAt2).a(z5 ? n21Var2.l() : n21Var2.d(), z5, true);
                        }
                    }
                }
                return true;
            case 8:
                r98 r98Var = (r98) obj;
                r98Var.r.setText("");
                r98Var.s.b(true);
                Drawable drawable = r98Var.a;
                if (drawable instanceof bp7) {
                    ((bp7) drawable).z();
                }
                return true;
            case 9:
                wh8 wh8Var = (wh8) obj;
                yv1 yv1Var2 = wh8Var.L;
                if (yv1Var2 == null || wh8Var.M == 1) {
                    return false;
                }
                k2d i10 = yv1Var2.i();
                if (wh8Var.P == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(wh8Var.getParentActivity(), null);
                    wh8Var.P = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                    wh8Var.P.setOnTouchListener(new py1(wh8Var));
                    byte b12 = 2;
                    wh8Var.P.setDispatchKeyEventListener(new sh8(wh8Var, b12));
                    wh8Var.P.setShownFromBottom(false);
                    wh8Var.Q = new a8[2];
                    int i11 = 0;
                    while (i11 < b12) {
                        if ((i11 != 0 || yv1Var2.T4()) && !(i11 == 1 && faf.D(i10))) {
                            wh8Var.Q[i11] = new a8(wh8Var.getParentActivity(), i11 == 0, i11 == 1);
                            a8[] a8VarArr = wh8Var.Q;
                            if (i11 != 0) {
                                a8VarArr[i11].k(fj6.M0(2131745106, null), R.drawable.input_notify_off, null);
                            } else if (faf.D(i10)) {
                                a8VarArr[i11].k(fj6.M0(2131745037, null), R.drawable.msg_calendar2, null);
                            } else {
                                a8VarArr[i11].k(fj6.M0(2131745388, null), R.drawable.msg_calendar2, null);
                            }
                            wh8Var.Q[i11].setMinimumWidth(nm.M(196.0f));
                            wh8Var.P.a(wh8Var.Q[i11], euh.o(-1, 48));
                            b = b7;
                            wh8Var.Q[i11].setOnClickListener(new v0(wh8Var, i11, b));
                        } else {
                            b = b7;
                        }
                        i11++;
                        b7 = b;
                        b12 = 2;
                    }
                    wh8Var.P.setupRadialSelectors(yle.v0(null, yle.C5, false));
                    m8 m8Var = new m8(wh8Var.P, -2, -2);
                    wh8Var.O = m8Var;
                    m8Var.b = false;
                    m8Var.setAnimationStyle(R.style.PopupContextAnimation2);
                    wh8Var.O.setOutsideTouchable(true);
                    wh8Var.O.setClippingEnabled(true);
                    wh8Var.O.setInputMethodMode(2);
                    wh8Var.O.setSoftInputMode(0);
                    wh8Var.O.getContentView().setFocusableInTouchMode(true);
                }
                wh8Var.P.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
                wh8Var.O.setFocusable(true);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                wh8Var.O.showAtLocation(view, 51, nm.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - wh8Var.P.getMeasuredWidth()), (iArr[1] - wh8Var.P.getMeasuredHeight()) - nm.M(2.0f));
                wh8Var.O.b();
                try {
                    view.performHapticFeedback(3, 2);
                    return false;
                } catch (Exception unused2) {
                    return false;
                }
            case 10:
                kj8 kj8Var = (kj8) obj;
                yv1 yv1Var3 = kj8Var.Y;
                if (yv1Var3 == null || kj8Var.L == 1) {
                    return false;
                }
                k2d i12 = yv1Var3.i();
                if (kj8Var.r0 == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(kj8Var.getParentActivity(), null);
                    kj8Var.r0 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
                    kj8Var.r0.setOnTouchListener(new py1(kj8Var));
                    kj8Var.r0.setDispatchKeyEventListener(new dj8(kj8Var, (byte) 4));
                    kj8Var.r0.setShownFromBottom(false);
                    kj8Var.s0 = new a8[2];
                    int i13 = 0;
                    for (int i14 = 2; i13 < i14; i14 = 2) {
                        if ((i13 != 0 || yv1Var3.T4()) && (i13 != 1 || !faf.D(i12))) {
                            kj8Var.s0[i13] = new a8(kj8Var.getParentActivity(), i13 == 0, i13 == 1);
                            a8[] a8VarArr2 = kj8Var.s0;
                            if (i13 != 0) {
                                a8VarArr2[i13].k(fj6.M0(2131745106, null), R.drawable.input_notify_off, null);
                            } else if (faf.D(i12)) {
                                a8VarArr2[i13].k(fj6.M0(2131745037, null), R.drawable.msg_calendar2, null);
                            } else {
                                a8VarArr2[i13].k(fj6.M0(2131745388, null), R.drawable.msg_calendar2, null);
                            }
                            kj8Var.s0[i13].setMinimumWidth(nm.M(196.0f));
                            kj8Var.r0.a(kj8Var.s0[i13], euh.o(-1, 48));
                            kj8Var.s0[i13].setOnClickListener(new v0(kj8Var, i13, b5));
                        }
                        i13++;
                    }
                    kj8Var.r0.setupRadialSelectors(yle.v0(null, kj8Var.A0, false));
                    m8 m8Var2 = new m8(kj8Var.r0, -2, -2);
                    kj8Var.q0 = m8Var2;
                    m8Var2.b = false;
                    m8Var2.setAnimationStyle(R.style.PopupContextAnimation2);
                    kj8Var.q0.setOutsideTouchable(true);
                    kj8Var.q0.setClippingEnabled(true);
                    kj8Var.q0.setInputMethodMode(2);
                    kj8Var.q0.setSoftInputMode(0);
                    kj8Var.q0.getContentView().setFocusableInTouchMode(true);
                }
                kj8Var.r0.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
                kj8Var.q0.setFocusable(true);
                int[] iArr2 = new int[2];
                view.getLocationInWindow(iArr2);
                kj8Var.q0.showAtLocation(view, 51, nm.M(8.0f) + ((view.getMeasuredWidth() + iArr2[0]) - kj8Var.r0.getMeasuredWidth()), (iArr2[1] - kj8Var.r0.getMeasuredHeight()) - nm.M(2.0f));
                kj8Var.q0.b();
                try {
                    view.performHapticFeedback(3, 2);
                    return false;
                } catch (Exception unused3) {
                    return false;
                }
            case 11:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                fn8 fn8Var2 = photoViewer.d;
                if ((fn8Var2 == null || fn8Var2.U()) && photoViewer.g2 != 11) {
                    e eVar = photoViewer.o4;
                    boolean z6 = (eVar == null || eVar.getLastStoryViewer() == null) ? false : true;
                    yv1 yv1Var4 = photoViewer.n4;
                    if ((yv1Var4 == null || !yv1Var4.f8()) && ((photoViewer.n4 != null || z6 || photoViewer.d != null) && !photoViewer.Y1.o())) {
                        yv1 yv1Var5 = photoViewer.n4;
                        if (yv1Var5 != null) {
                            b2 = yv1Var5.i();
                            b3 = photoViewer.n4.T4();
                        } else {
                            fn8 fn8Var3 = photoViewer.d;
                            if (fn8Var3 != null) {
                                long a = fn8Var3.a();
                                b2 = a != 0 ? mk7.w1(photoViewer.X).b2(Long.valueOf(a)) : null;
                                b3 = photoViewer.d.b();
                            }
                        }
                        fn8 fn8Var4 = photoViewer.d;
                        boolean z7 = fn8Var4 != null && fn8Var4.o();
                        fn8 fn8Var5 = photoViewer.d;
                        boolean z8 = fn8Var5 != null && fn8Var5.q();
                        boolean D = faf.D(b2);
                        fn8 fn8Var6 = photoViewer.d;
                        if (fn8Var6 != null && fn8Var6.u() != null) {
                            Iterator it = photoViewer.d.u().entrySet().iterator();
                            while (it.hasNext()) {
                                Object value = ((Map.Entry) it.next()).getValue();
                                if (!(value instanceof bw6)) {
                                    z = (value instanceof fw6) && ((fw6) value).x != 0;
                                } else if (((bw6) value).x != 0) {
                                }
                                if (!z7) {
                                    ql8 ql8Var = photoViewer.Y1;
                                    if ((!ql8Var.X0 || ql8Var.e1 <= 0) && ((fn8Var = photoViewer.d) == null || fn8Var.H())) {
                                        int i15 = photoViewer.R4;
                                        Object obj3 = (i15 < 0 || i15 >= photoViewer.j7.size()) ? null : photoViewer.j7.get(photoViewer.R4);
                                        if (photoViewer.v1) {
                                            bg2 bg2Var = photoViewer.Z4;
                                            if (!photoViewer.r) {
                                                if (photoViewer.C8 <= 0.0f) {
                                                    if (photoViewer.D8 >= 1.0f) {
                                                        if (obj3 instanceof uv6) {
                                                            break;
                                                        }
                                                        if (bg2Var != null) {
                                                            tv6 tv6Var = (tv6) bg2Var.d;
                                                            if (tv6Var != null) {
                                                                break;
                                                            }
                                                            if (((dw6) bg2Var.e) == null) {
                                                                if (((String) bg2Var.b) == null) {
                                                                    ArrayList arrayList2 = (ArrayList) bg2Var.f;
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
                                        fn8 fn8Var7 = photoViewer.d;
                                        HashMap u = fn8Var7 != null ? fn8Var7.u() : null;
                                        for (Object obj4 : u != null ? u.values() : photoViewer.j7) {
                                            if (obj4 == obj3 || !(obj4 instanceof uv6) || !((uv6) obj4).b()) {
                                            }
                                        }
                                        z2 = true;
                                        boolean z9 = z7 && b3 && !z;
                                        boolean z10 = (z7 || !z8) && !D;
                                        fn8 fn8Var8 = photoViewer.d;
                                        boolean z11 = fn8Var8 == null && fn8Var8.G() > 1;
                                        I = h16.I(photoViewer.i0, new y73(), view);
                                        I.l(R.drawable.msg_sendfile, fj6.M0(z11 ? 2131745158 : 2131745159, null), new zj8(photoViewer, (byte) 2), z2);
                                        I.l(R.drawable.msg_send, fj6.M0(2131745157, null), new zj8(photoViewer, (byte) 3), z8);
                                        I.l(R.drawable.msg_replace, fj6.M0(2131745798, null), new zj8(photoViewer, (byte) 4), z8);
                                        I.l(R.drawable.msg_calendar2, fj6.M0(D ? 2131745037 : 2131745388, null), new zj8(photoViewer, b6), z9);
                                        I.l(R.drawable.input_notify_off, fj6.M0(2131745106, null), new zj8(photoViewer, (byte) 6), z10);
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
                                fn8 fn8Var82 = photoViewer.d;
                                if (fn8Var82 == null) {
                                }
                                I = h16.I(photoViewer.i0, new y73(), view);
                                I.l(R.drawable.msg_sendfile, fj6.M0(z11 ? 2131745158 : 2131745159, null), new zj8(photoViewer, (byte) 2), z2);
                                I.l(R.drawable.msg_send, fj6.M0(2131745157, null), new zj8(photoViewer, (byte) 3), z8);
                                I.l(R.drawable.msg_replace, fj6.M0(2131745798, null), new zj8(photoViewer, (byte) 4), z8);
                                I.l(R.drawable.msg_calendar2, fj6.M0(D ? 2131745037 : 2131745388, null), new zj8(photoViewer, b6), z9);
                                I.l(R.drawable.input_notify_off, fj6.M0(2131745106, null), new zj8(photoViewer, (byte) 6), z10);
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
                        fn8 fn8Var822 = photoViewer.d;
                        if (fn8Var822 == null) {
                        }
                        I = h16.I(photoViewer.i0, new y73(), view);
                        I.l(R.drawable.msg_sendfile, fj6.M0(z11 ? 2131745158 : 2131745159, null), new zj8(photoViewer, (byte) 2), z2);
                        I.l(R.drawable.msg_send, fj6.M0(2131745157, null), new zj8(photoViewer, (byte) 3), z8);
                        I.l(R.drawable.msg_replace, fj6.M0(2131745798, null), new zj8(photoViewer, (byte) 4), z8);
                        I.l(R.drawable.msg_calendar2, fj6.M0(D ? 2131745037 : 2131745388, null), new zj8(photoViewer, b6), z9);
                        I.l(R.drawable.input_notify_off, fj6.M0(2131745106, null), new zj8(photoViewer, (byte) 6), z10);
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
                return ((wp9) obj).length() != 0;
            case 14:
                return ((qq9) obj).x0(view);
            case 15:
                i92 i92Var = (i92) ((kq6) obj).b;
                ks9 ks9Var = i92Var.O;
                ule uleVar = i92Var.c;
                w22 w22Var = i92Var.d;
                fs9 fs9Var = i92Var.N;
                int i16 = i92Var.M;
                if (!t9f.h(i16).p()) {
                    new dv8(w22Var.n1, i92Var.getContext(), i92Var.M, 43, true).show();
                    return true;
                }
                if (fs9Var.p3() && !fs9Var.r3()) {
                    if (fs9Var.R3()) {
                        ArrayList<TL_iv.PageBlock> e3 = fs9Var.e3();
                        if (!e3.isEmpty()) {
                            e eVar2 = w22Var.n1;
                            yv1 yv1Var6 = eVar2 instanceof yv1 ? (yv1) eVar2 : null;
                            be7 be7Var = i92Var.o0;
                            if (be7Var != null) {
                                be7Var.f(false);
                                i92Var.o0 = null;
                            }
                            be7 be7Var2 = new be7(i92Var.getContext(), uleVar);
                            i92Var.o0 = be7Var2;
                            be7Var2.setOnDismissListener(new n1(i92Var, b5));
                            long k0 = w22Var.k0();
                            dc7 dc7Var = yv1Var6 != null ? yv1Var6.K5 : null;
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.id = 0;
                            tL_message.out = true;
                            tL_message.peer_id = mk7.w1(i16).C1(k0);
                            tL_message.from_id = mk7.w1(i16).C1(t9f.h(i16).e());
                            tL_message.flags2 |= TLObject.FLAG_13;
                            qoc qocVar = new qoc();
                            tL_message.rich_message = qocVar;
                            qocVar.blocks = e3;
                            qocVar.photos = fs9Var.G2();
                            tL_message.rich_message.documents = fs9Var.D2();
                            if (dc7Var != null && !dc7Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = dc7Var.j1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            dc7 dc7Var2 = new dc7(i16, tL_message, false, false);
                            if (dc7Var != null && !dc7Var.p) {
                                dc7Var2.C = dc7Var;
                            }
                            dc7Var2.B0 = true;
                            dc7Var2.d3 = Boolean.TRUE;
                            dc7Var2.o0(null);
                            dc7Var2.w1 = true;
                            i92Var.o0.r(zt6.t(dc7Var2));
                            f02 sendButton = ks9Var.getSendButton();
                            sendButton.setScaleX(1.0f);
                            sendButton.setScaleY(1.0f);
                            f02 s = i92Var.o0.s(sendButton, true, new p81(i92Var, (byte) 14));
                            if (s != null) {
                                s.setBackground(new pq9(yle.Z(nm.M(22.0f), yle.u0(yle.xi, uleVar))));
                                be7 be7Var3 = i92Var.o0;
                                int M = nm.M(44.0f);
                                be7Var3.s0 = true;
                                be7Var3.b0 = M;
                            }
                            h16 I3 = h16.I(i92Var, uleVar, sendButton);
                            boolean z12 = yv1Var6 != null && faf.D(yv1Var6.i());
                            if (yv1Var6 == null || !yv1Var6.T4()) {
                                z3 = false;
                            } else {
                                z3 = false;
                                z3 = false;
                                z3 = false;
                                I3.b(R.drawable.msg_calendar2, fj6.M0(z12 ? 2131745037 : 2131745388, null), new tu((Object) i92Var, k0, (byte) 8), false);
                                if (!z12 && k0 > 0) {
                                    I3.b(R.drawable.msg_online, fj6.M0(2131745109, null), new a92(i92Var, z3 ? (byte) 1 : (byte) 0), false);
                                }
                            }
                            if (!z12) {
                                I3.b(R.drawable.input_notify_off, fj6.M0(2131745106, null), new a92(i92Var, b8), z3);
                            }
                            I3.b0();
                            i92Var.o0.q(I3);
                            i92Var.o0.show();
                            try {
                                view.performHapticFeedback(3, 2);
                                return true;
                            } catch (Exception unused4) {
                                return true;
                            }
                        }
                    } else if (ks9Var != null) {
                        ks9Var.setSendEnabled(fs9Var.R3());
                    }
                }
                return false;
            case 16:
                qba qbaVar = (qba) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, qbaVar.getContext());
                String M0 = fj6.M0(2131751993, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131751994, null);
                alertDialog$Builder.j(fj6.M0(2131752024, null), new u9a(qbaVar));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                zeVar.Q0 = false;
                alertDialog$Builder.i(new jk8(qbaVar, (byte) 7));
                alertDialog$Builder.o();
                qbaVar.v(1.0f);
                try {
                    qbaVar.performHapticFeedback(0, 1);
                } catch (Exception unused5) {
                }
                return true;
            case 17:
                return a(view);
            case 18:
                rsa rsaVar = (rsa) obj;
                if (rsaVar.d == null) {
                    return false;
                }
                int intValue = ((Integer) view.getTag()).intValue();
                psa psaVar = rsaVar.d;
                int i17 = rsaVar.c[intValue];
                dc7 dc7Var3 = rsaVar.b[intValue];
                nk4 nk4Var = (nk4) psaVar;
                vl4 vl4Var = ((tl4) nk4Var.a).d;
                if (!vl4Var.s0.q()) {
                    vl4Var.f(dc7Var3, rsaVar, intValue);
                    return true;
                }
                vl4 vl4Var2 = ((tl4) nk4Var.a).d;
                SpannableStringBuilder[] spannableStringBuilderArr = vl4.w0;
                vl4Var2.e(i17, rsaVar, dc7Var3, intValue);
                return true;
            case 19:
                rlb rlbVar = (rlb) obj;
                Activity activity = rlbVar.b;
                xkb xkbVar = rlbVar.F0;
                if (xkbVar == null || !xkbVar.isFrontface()) {
                    return false;
                }
                rlbVar.n();
                rlbVar.I0.setSelected(true);
                rlbVar.s.e(0.85f, 240L, null);
                h16 I4 = h16.I(rlbVar.r, rlbVar.a, rlbVar.I0);
                cxa cxaVar = new cxa(activity, 1);
                cxaVar.c(rlbVar.s.o);
                cxaVar.h = new dkb(rlbVar, b9);
                I4.q(cxaVar);
                I4.o(true);
                cxa cxaVar2 = new cxa(activity, 2);
                cxaVar2.b = 0.65f;
                cxaVar2.c = 1.0f;
                cxaVar2.c(rlbVar.s.p);
                cxaVar2.h = new dkb(rlbVar, b8);
                I4.q(cxaVar2);
                I4.p = new bkb(rlbVar, b8);
                I4.s = (short) 0;
                I4.Y(5);
                I4.d0(nm.M(46.0f), -nm.M(4.0f));
                I4.S(-1155851493);
                I4.c0();
                return true;
            default:
                lambda$show$8 = VideoAds.lambda$show$8((trc) obj, view);
                return lambda$show$8;
        }
    }
}
