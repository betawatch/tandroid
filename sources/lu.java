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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lu implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lu(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        ku1 ku1Var;
        final lda ldaVar = (lda) this.b;
        si3 si3Var = ldaVar.n1;
        boolean z = ldaVar.b2;
        Activity activity = ldaVar.a2;
        final byte b = 0;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(ldaVar.getContext());
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        byte b3 = 2;
        if (ldaVar.H1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, ldaVar.K0);
            if (z) {
                fwe.h(eve.Og, ldaVar.K0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new vca(ldaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new jca(ldaVar, b3));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final c8 c8Var = new c8(1, ldaVar.K0, ldaVar.getContext(), true, false);
            if (z) {
                c8Var.setTextColor(eve.u0(eve.Wg, ldaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, f2i.o(-1, 48));
            c8Var.k(md6.M0(2131744854, null), 0, null);
            ldaVar.C2 = true;
            c8Var.setChecked(true);
            final c8 c8Var2 = new c8(1, ldaVar.K0, ldaVar.getContext(), false, true);
            if (z) {
                c8Var2.setTextColor(eve.u0(eve.Wg, ldaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, f2i.o(-1, 48));
            c8Var2.k(md6.M0(2131748950, null), 0, null);
            c8Var2.setChecked(!ldaVar.C2);
            c8Var.setOnClickListener(new View.OnClickListener() { // from class: mca
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    lda ldaVar2 = ldaVar;
                    switch (b4) {
                        case 0:
                            ldaVar2.C2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!ldaVar2.C2);
                            break;
                        default:
                            ldaVar2.C2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!ldaVar2.C2);
                            break;
                    }
                }
            });
            c8Var2.setOnClickListener(new View.OnClickListener() { // from class: mca
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    lda ldaVar2 = ldaVar;
                    switch (b4) {
                        case 0:
                            ldaVar2.C2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!ldaVar2.C2);
                            break;
                        default:
                            ldaVar2.C2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!ldaVar2.C2);
                            break;
                    }
                }
            });
            lda.M0(actionBarPopupWindow$ActionBarPopupWindowLayout, eve.C5, ldaVar.K0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, f2i.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, ldaVar.K0);
        if (z) {
            fwe.h(eve.Og, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new vca(ldaVar, (byte) 1));
        byte b4 = 3;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new jca(ldaVar, b4));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        c8 c8Var3 = new c8(0, ldaVar.K0, ldaVar.getContext(), true, true);
        if (z) {
            c8Var3.setTextColor(eve.u0(eve.Wg, ldaVar.K0));
            c8Var3.setIconColor(eve.u0(eve.B6, ldaVar.K0));
        }
        c8Var3.k(md6.M0(2131745106, null), R.drawable.input_notify_off, null);
        c8Var3.setMinimumWidth(pm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var3, f2i.o(-1, 48));
        c8Var3.setOnClickListener(new ica(ldaVar, b3));
        c8 c8Var4 = new c8(0, ldaVar.K0, ldaVar.getContext(), true, true);
        if (z) {
            c8Var4.setTextColor(eve.u0(eve.Wg, ldaVar.K0));
            c8Var4.setIconColor(eve.u0(eve.B6, ldaVar.K0));
        }
        c8Var4.k(md6.M0(2131745124, null), R.drawable.msg_send, null);
        c8Var4.setMinimumWidth(pm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var4, f2i.o(-1, 48));
        c8Var4.setOnClickListener(new ica(ldaVar, b4));
        lda.M0(actionBarPopupWindow$ActionBarPopupWindowLayout2, eve.C5, ldaVar.K0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, f2i.o(-1, -2));
        o8 o8Var = new o8(linearLayout, -2, -2);
        ldaVar.D2 = o8Var;
        o8Var.b = false;
        o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        ldaVar.D2.setOutsideTouchable(true);
        ldaVar.D2.setClippingEnabled(true);
        ldaVar.D2.setInputMethodMode(2);
        ldaVar.D2.setSoftInputMode(0);
        ldaVar.D2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = yda.a;
        SharedPreferences.Editor edit = rd7.g1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
        ldaVar.D2.setFocusable(true);
        int[] iArr = new int[2];
        si3Var.getLocationInWindow(iArr);
        ldaVar.D2.showAtLocation(si3Var, 51, pm.M(8.0f) + ((si3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), (!ldaVar.d || (ku1Var = ldaVar.Z1) == null || ku1Var.q1.getMeasuredHeight() <= pm.M(58.0f)) ? (iArr[1] - linearLayout.getMeasuredHeight()) - pm.M(2.0f) : si3Var.getMeasuredHeight() + iArr[1]);
        ldaVar.D2.b();
        try {
            si3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:191:0x043f, code lost:
    
        if (((pp6) r6).g == null) goto L192;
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
        ap9 ap9Var;
        uo9 uo9Var;
        byte b;
        w8d b2;
        boolean b3;
        boolean z;
        boolean z2;
        uv5 I;
        qf8 qf8Var;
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
                    uv5 I2 = uv5.I(wxVar != null ? wxVar.c : lVar.j0, null, view);
                    if (yda.q0) {
                        r6 = 0;
                        backgroundColor = eve.v0(null, eve.yl, false);
                    } else {
                        r6 = 0;
                        backgroundColor = lVar.y0[0].getBackgroundColor();
                    }
                    int v0 = yda.q0 ? eve.v0(null, eve.A6, r6) : pm.B(lVar.y0[r6].getBackgroundColor()) >= 0.721f ? -16777216 : -1;
                    int q1 = eve.q1(0.65f, v0);
                    ow0 webView = lVar.y0[r6].getWebView();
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
                        } else if (obj2 instanceof xcd) {
                            xcd xcdVar = (xcd) obj2;
                            final byte b11 = 1;
                            I2.b(0, xcdVar.title, new Runnable() { // from class: ou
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
                                p39 p39Var = B3.c;
                                B3.k(xcdVar.title, R.drawable.msg_instant, null);
                                B3.setTextColor(v0);
                                if (!TextUtils.isEmpty(xcdVar.site_name)) {
                                    B3.setSubtext(xcdVar.site_name);
                                }
                                B3.setSubtextColor(q1);
                                p39Var.getLayoutParams().width = pm.M(24.0f);
                                p39Var.setScaleX(1.45f);
                                p39Var.setScaleY(1.45f);
                                B3.d(v0, v0);
                            }
                        }
                    }
                    I2.Z(eve.I(pm.M(40.0f), lVar.l0.getBackgroundColor()));
                    I2.S(backgroundColor);
                    if (I2.A() > 0) {
                        lVar.j(new pu(lVar, I2, f, (byte) 0));
                        return true;
                    }
                }
                return false;
            case 1:
                h91 h91Var = (h91) obj;
                k91 k91Var = h91Var.y;
                if (h91Var.n == null) {
                    return false;
                }
                int i2 = -1;
                int i3 = -1;
                for (int i4 = 0; i4 < h91Var.d; i4++) {
                    i91 i91Var = (i91) h91Var.n.get(i4, null);
                    if (i91Var != null) {
                        if (i3 == -1) {
                            i3 = i91Var.h;
                        }
                        i2 = i91Var.h;
                    }
                }
                if (i3 < 0 || i2 < 0) {
                    return false;
                }
                k91Var.K = true;
                k91Var.T = i3;
                k91Var.U = i2;
                k91Var.K0();
                k91Var.B0();
                return false;
            case 2:
                js1 js1Var = (js1) obj;
                ku1 ku1Var = js1Var.c;
                if (pm.S1() || (ku1Var.u8() && !hif.v(ku1Var.f))) {
                    return false;
                }
                js1Var.b = js1Var.a;
                ku1Var.Ia(true);
                return true;
            case 3:
                ((z23) obj).c.callOnClick();
                return true;
            case 4:
                FragmentContextView fragmentContextView = (FragmentContextView) obj;
                float[] fArr = FragmentContextView.Z0;
                float y = MediaController.x().y(fragmentContextView.c0);
                fragmentContextView.L.e(false, y);
                x7 x7Var = fragmentContextView.L;
                int i5 = eve.A8;
                fwe.h(i5, fragmentContextView.t0, x7Var);
                x7 x7Var2 = fragmentContextView.L;
                x7Var2.R = fragmentContextView.h instanceof ku1;
                x7Var2.J.setShader(null);
                x7Var2.h = null;
                Bitmap bitmap3 = x7Var2.f;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    x7Var2.f = null;
                }
                fragmentContextView.J.J(eve.v0(null, i5, false));
                fragmentContextView.J.W();
                fragmentContextView.q(false);
                fragmentContextView.J.setDimMenu(0.3f);
                fragmentContextView.J.V(fragmentContextView.L, null);
                fragmentContextView.J.setOnMenuDismiss(new zp4(fragmentContextView, y, (byte) 0));
                rd7.h1().edit().putInt("speedhint", -15).apply();
                return true;
            case 5:
                s sVar = (s) obj;
                if (sVar.W == null || (ap9Var = sVar.b0) == null || !ap9Var.a() || (uo9Var = sVar.c0) == null || uo9Var.c == 1) {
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
                    is5 is5Var = new is5(sVar, sVar.getContext());
                    sVar.G2 = is5Var;
                    sVar.addView(is5Var, f2i.e(-1, -1, jq7.D1));
                }
                sVar.i(1.0f);
                return true;
            case 6:
                g06 g06Var = (g06) obj;
                int i6 = g06Var.u1;
                if (g06Var.x1 != null) {
                    r98 e = r98.e(i6);
                    e.k = !e.k;
                    e.a.edit().putBoolean("fill_shapes", e.k).apply();
                    boolean z4 = r98.e(i6).k;
                    for (int i7 = 0; i7 < g06Var.x1.getItemsCount(); i7++) {
                        View childAt = g06Var.x1.P.getChildAt(i7);
                        if (childAt instanceof e06) {
                            w11 w11Var = (w11) w11.c.get(i7);
                            ((e06) childAt).a(z4 ? w11Var.l() : w11Var.d(), z4, true);
                        }
                    }
                }
                return true;
            case 7:
                q08 q08Var = (q08) obj;
                int i8 = q08Var.l1;
                if (q08Var.o1 != null) {
                    r98 e2 = r98.e(i8);
                    e2.k = !e2.k;
                    e2.a.edit().putBoolean("fill_shapes", e2.k).apply();
                    boolean z5 = r98.e(i8).k;
                    for (int i9 = 0; i9 < q08Var.o1.getItemsCount(); i9++) {
                        View childAt2 = q08Var.o1.P.getChildAt(i9);
                        if (childAt2 instanceof o08) {
                            w11 w11Var2 = (w11) w11.c.get(i9);
                            ((o08) childAt2).a(z5 ? w11Var2.l() : w11Var2.d(), z5, true);
                        }
                    }
                }
                return true;
            case 8:
                q28 q28Var = (q28) obj;
                q28Var.r.setText("");
                q28Var.s.c(true);
                Drawable drawable = q28Var.a;
                if (drawable instanceof gi7) {
                    ((gi7) drawable).z();
                }
                return true;
            case 9:
                ja8 ja8Var = (ja8) obj;
                ku1 ku1Var2 = ja8Var.L;
                if (ku1Var2 == null || ja8Var.M == 1) {
                    return false;
                }
                w8d l = ku1Var2.l();
                if (ja8Var.P == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ja8Var.getParentActivity(), null);
                    ja8Var.P = actionBarPopupWindow$ActionBarPopupWindowLayout;
                    actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                    ja8Var.P.setOnTouchListener(new cx1(ja8Var));
                    byte b12 = 2;
                    ja8Var.P.setDispatchKeyEventListener(new fa8(ja8Var, b12));
                    ja8Var.P.setShownFromBottom(false);
                    ja8Var.Q = new c8[2];
                    int i10 = 0;
                    while (i10 < b12) {
                        if ((i10 != 0 || ku1Var2.T4()) && !(i10 == 1 && hif.D(l))) {
                            ja8Var.Q[i10] = new c8(ja8Var.getParentActivity(), i10 == 0, i10 == 1);
                            c8[] c8VarArr = ja8Var.Q;
                            if (i10 != 0) {
                                c8VarArr[i10].k(md6.M0(2131745106, null), R.drawable.input_notify_off, null);
                            } else if (hif.D(l)) {
                                c8VarArr[i10].k(md6.M0(2131745037, null), R.drawable.msg_calendar2, null);
                            } else {
                                c8VarArr[i10].k(md6.M0(2131745388, null), R.drawable.msg_calendar2, null);
                            }
                            ja8Var.Q[i10].setMinimumWidth(pm.M(196.0f));
                            ja8Var.P.a(ja8Var.Q[i10], f2i.o(-1, 48));
                            b = b7;
                            ja8Var.Q[i10].setOnClickListener(new v0(ja8Var, i10, b));
                        } else {
                            b = b7;
                        }
                        i10++;
                        b7 = b;
                        b12 = 2;
                    }
                    ja8Var.P.setupRadialSelectors(eve.v0(null, eve.C5, false));
                    o8 o8Var = new o8(ja8Var.P, -2, -2);
                    ja8Var.O = o8Var;
                    o8Var.b = false;
                    o8Var.setAnimationStyle(R.style.PopupContextAnimation2);
                    ja8Var.O.setOutsideTouchable(true);
                    ja8Var.O.setClippingEnabled(true);
                    ja8Var.O.setInputMethodMode(2);
                    ja8Var.O.setSoftInputMode(0);
                    ja8Var.O.getContentView().setFocusableInTouchMode(true);
                }
                ja8Var.P.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
                ja8Var.O.setFocusable(true);
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                ja8Var.O.showAtLocation(view, 51, pm.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - ja8Var.P.getMeasuredWidth()), (iArr[1] - ja8Var.P.getMeasuredHeight()) - pm.M(2.0f));
                ja8Var.O.b();
                try {
                    view.performHapticFeedback(3, 2);
                    return false;
                } catch (Exception unused2) {
                    return false;
                }
            case 10:
                wb8 wb8Var = (wb8) obj;
                ku1 ku1Var3 = wb8Var.Y;
                if (ku1Var3 == null || wb8Var.L == 1) {
                    return false;
                }
                w8d l2 = ku1Var3.l();
                if (wb8Var.r0 == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(wb8Var.getParentActivity(), null);
                    wb8Var.r0 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
                    wb8Var.r0.setOnTouchListener(new cx1(wb8Var));
                    wb8Var.r0.setDispatchKeyEventListener(new pb8(wb8Var, (byte) 4));
                    wb8Var.r0.setShownFromBottom(false);
                    wb8Var.s0 = new c8[2];
                    int i11 = 0;
                    for (int i12 = 2; i11 < i12; i12 = 2) {
                        if ((i11 != 0 || ku1Var3.T4()) && (i11 != 1 || !hif.D(l2))) {
                            wb8Var.s0[i11] = new c8(wb8Var.getParentActivity(), i11 == 0, i11 == 1);
                            c8[] c8VarArr2 = wb8Var.s0;
                            if (i11 != 0) {
                                c8VarArr2[i11].k(md6.M0(2131745106, null), R.drawable.input_notify_off, null);
                            } else if (hif.D(l2)) {
                                c8VarArr2[i11].k(md6.M0(2131745037, null), R.drawable.msg_calendar2, null);
                            } else {
                                c8VarArr2[i11].k(md6.M0(2131745388, null), R.drawable.msg_calendar2, null);
                            }
                            wb8Var.s0[i11].setMinimumWidth(pm.M(196.0f));
                            wb8Var.r0.a(wb8Var.s0[i11], f2i.o(-1, 48));
                            wb8Var.s0[i11].setOnClickListener(new v0(wb8Var, i11, b5));
                        }
                        i11++;
                    }
                    wb8Var.r0.setupRadialSelectors(eve.v0(null, wb8Var.A0, false));
                    o8 o8Var2 = new o8(wb8Var.r0, -2, -2);
                    wb8Var.q0 = o8Var2;
                    o8Var2.b = false;
                    o8Var2.setAnimationStyle(R.style.PopupContextAnimation2);
                    wb8Var.q0.setOutsideTouchable(true);
                    wb8Var.q0.setClippingEnabled(true);
                    wb8Var.q0.setInputMethodMode(2);
                    wb8Var.q0.setSoftInputMode(0);
                    wb8Var.q0.getContentView().setFocusableInTouchMode(true);
                }
                wb8Var.r0.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
                wb8Var.q0.setFocusable(true);
                int[] iArr2 = new int[2];
                view.getLocationInWindow(iArr2);
                wb8Var.q0.showAtLocation(view, 51, pm.M(8.0f) + ((view.getMeasuredWidth() + iArr2[0]) - wb8Var.r0.getMeasuredWidth()), (iArr2[1] - wb8Var.r0.getMeasuredHeight()) - pm.M(2.0f));
                wb8Var.q0.b();
                try {
                    view.performHapticFeedback(3, 2);
                    return false;
                } catch (Exception unused3) {
                    return false;
                }
            case 11:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                qf8 qf8Var2 = photoViewer.d;
                if ((qf8Var2 == null || qf8Var2.U()) && photoViewer.g2 != 11) {
                    e eVar = photoViewer.o4;
                    boolean z6 = (eVar == null || eVar.getLastStoryViewer() == null) ? false : true;
                    ku1 ku1Var4 = photoViewer.n4;
                    if ((ku1Var4 == null || !ku1Var4.f8()) && ((photoViewer.n4 != null || z6 || photoViewer.d != null) && !photoViewer.Y1.o())) {
                        ku1 ku1Var5 = photoViewer.n4;
                        if (ku1Var5 != null) {
                            b2 = ku1Var5.l();
                            b3 = photoViewer.n4.T4();
                        } else {
                            qf8 qf8Var3 = photoViewer.d;
                            if (qf8Var3 != null) {
                                long a = qf8Var3.a();
                                b2 = a != 0 ? rd7.w1(photoViewer.X).b2(Long.valueOf(a)) : null;
                                b3 = photoViewer.d.b();
                            }
                        }
                        qf8 qf8Var4 = photoViewer.d;
                        boolean z7 = qf8Var4 != null && qf8Var4.o();
                        qf8 qf8Var5 = photoViewer.d;
                        boolean z8 = qf8Var5 != null && qf8Var5.q();
                        boolean D = hif.D(b2);
                        qf8 qf8Var6 = photoViewer.d;
                        if (qf8Var6 != null && qf8Var6.u() != null) {
                            Iterator it = photoViewer.d.u().entrySet().iterator();
                            while (it.hasNext()) {
                                Object value = ((Map.Entry) it.next()).getValue();
                                if (!(value instanceof vp6)) {
                                    z = (value instanceof zp6) && ((zp6) value).x != 0;
                                } else if (((vp6) value).x != 0) {
                                }
                                if (!z7) {
                                    be8 be8Var = photoViewer.Y1;
                                    if ((!be8Var.X0 || be8Var.e1 <= 0) && ((qf8Var = photoViewer.d) == null || qf8Var.H())) {
                                        int i13 = photoViewer.R4;
                                        Object obj3 = (i13 < 0 || i13 >= photoViewer.j7.size()) ? null : photoViewer.j7.get(photoViewer.R4);
                                        if (photoViewer.v1) {
                                            wd2 wd2Var = photoViewer.Z4;
                                            if (!photoViewer.r) {
                                                if (photoViewer.C8 <= 0.0f) {
                                                    if (photoViewer.D8 >= 1.0f) {
                                                        if (obj3 instanceof pp6) {
                                                            break;
                                                        }
                                                        if (wd2Var != null) {
                                                            op6 op6Var = (op6) wd2Var.d;
                                                            if (op6Var != null) {
                                                                break;
                                                            }
                                                            if (((xp6) wd2Var.e) == null) {
                                                                if (((String) wd2Var.b) == null) {
                                                                    ArrayList arrayList2 = (ArrayList) wd2Var.f;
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
                                        qf8 qf8Var7 = photoViewer.d;
                                        HashMap u = qf8Var7 != null ? qf8Var7.u() : null;
                                        for (Object obj4 : u != null ? u.values() : photoViewer.j7) {
                                            if (obj4 == obj3 || !(obj4 instanceof pp6) || !((pp6) obj4).b()) {
                                            }
                                        }
                                        z2 = true;
                                        boolean z9 = z7 && b3 && !z;
                                        boolean z10 = (z7 || !z8) && !D;
                                        qf8 qf8Var8 = photoViewer.d;
                                        boolean z11 = qf8Var8 == null && qf8Var8.G() > 1;
                                        I = uv5.I(photoViewer.i0, new e53(), view);
                                        I.l(R.drawable.msg_sendfile, md6.M0(z11 ? 2131745158 : 2131745159, null), new lc8(photoViewer, (byte) 2), z2);
                                        I.l(R.drawable.msg_send, md6.M0(2131745157, null), new lc8(photoViewer, (byte) 3), z8);
                                        I.l(R.drawable.msg_replace, md6.M0(2131745798, null), new lc8(photoViewer, (byte) 4), z8);
                                        I.l(R.drawable.msg_calendar2, md6.M0(D ? 2131745037 : 2131745388, null), new lc8(photoViewer, b6), z9);
                                        I.l(R.drawable.input_notify_off, md6.M0(2131745106, null), new lc8(photoViewer, (byte) 6), z10);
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
                                qf8 qf8Var82 = photoViewer.d;
                                if (qf8Var82 == null) {
                                }
                                I = uv5.I(photoViewer.i0, new e53(), view);
                                I.l(R.drawable.msg_sendfile, md6.M0(z11 ? 2131745158 : 2131745159, null), new lc8(photoViewer, (byte) 2), z2);
                                I.l(R.drawable.msg_send, md6.M0(2131745157, null), new lc8(photoViewer, (byte) 3), z8);
                                I.l(R.drawable.msg_replace, md6.M0(2131745798, null), new lc8(photoViewer, (byte) 4), z8);
                                I.l(R.drawable.msg_calendar2, md6.M0(D ? 2131745037 : 2131745388, null), new lc8(photoViewer, b6), z9);
                                I.l(R.drawable.input_notify_off, md6.M0(2131745106, null), new lc8(photoViewer, (byte) 6), z10);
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
                        qf8 qf8Var822 = photoViewer.d;
                        if (qf8Var822 == null) {
                        }
                        I = uv5.I(photoViewer.i0, new e53(), view);
                        I.l(R.drawable.msg_sendfile, md6.M0(z11 ? 2131745158 : 2131745159, null), new lc8(photoViewer, (byte) 2), z2);
                        I.l(R.drawable.msg_send, md6.M0(2131745157, null), new lc8(photoViewer, (byte) 3), z8);
                        I.l(R.drawable.msg_replace, md6.M0(2131745798, null), new lc8(photoViewer, (byte) 4), z8);
                        I.l(R.drawable.msg_calendar2, md6.M0(D ? 2131745037 : 2131745388, null), new lc8(photoViewer, b6), z9);
                        I.l(R.drawable.input_notify_off, md6.M0(2131745106, null), new lc8(photoViewer, (byte) 6), z10);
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
                return ((kg9) obj).length() != 0;
            case 14:
                return ((ch9) obj).x0(view);
            case 15:
                k72 k72Var = (k72) ((t25) obj).a;
                si9 si9Var = k72Var.O;
                ave aveVar = k72Var.c;
                f12 f12Var = k72Var.d;
                ni9 ni9Var = k72Var.N;
                int i14 = k72Var.M;
                if (!yhf.h(i14).p()) {
                    new gn8(f12Var.n1, k72Var.getContext(), k72Var.M, 43, true).show();
                    return true;
                }
                if (ni9Var.p3() && !ni9Var.r3()) {
                    if (ni9Var.R3()) {
                        ArrayList<oic> e3 = ni9Var.e3();
                        if (!e3.isEmpty()) {
                            e eVar2 = f12Var.n1;
                            ku1 ku1Var6 = eVar2 instanceof ku1 ? (ku1) eVar2 : null;
                            h77 h77Var = k72Var.o0;
                            if (h77Var != null) {
                                h77Var.f(false);
                                k72Var.o0 = null;
                            }
                            h77 h77Var2 = new h77(k72Var.getContext(), aveVar);
                            k72Var.o0 = h77Var2;
                            h77Var2.setOnDismissListener(new n1(k72Var, b5));
                            long k0 = f12Var.k0();
                            n57 n57Var = ku1Var6 != null ? ku1Var6.K5 : null;
                            lgc lgcVar = new lgc();
                            lgcVar.id = 0;
                            lgcVar.out = true;
                            lgcVar.peer_id = rd7.w1(i14).C1(k0);
                            lgcVar.from_id = rd7.w1(i14).C1(yhf.h(i14).e());
                            lgcVar.flags2 |= TLObject.FLAG_13;
                            prc prcVar = new prc();
                            lgcVar.rich_message = prcVar;
                            prcVar.blocks = e3;
                            prcVar.photos = ni9Var.G2();
                            lgcVar.rich_message.documents = ni9Var.D2();
                            if (n57Var != null && !n57Var.p) {
                                bgc bgcVar = new bgc();
                                bgcVar.flags |= 16;
                                bgcVar.reply_to_msg_id = n57Var.j1();
                                lgcVar.reply_to = bgcVar;
                            }
                            n57 n57Var2 = new n57(i14, lgcVar, false, false);
                            if (n57Var != null && !n57Var.p) {
                                n57Var2.C = n57Var;
                            }
                            n57Var2.B0 = true;
                            n57Var2.d3 = Boolean.TRUE;
                            n57Var2.o0(null);
                            n57Var2.w1 = true;
                            k72Var.o0.r(tm6.u(n57Var2));
                            oy1 sendButton = si9Var.getSendButton();
                            sendButton.setScaleX(1.0f);
                            sendButton.setScaleY(1.0f);
                            oy1 s = k72Var.o0.s(sendButton, true, new x71(k72Var, (byte) 14));
                            if (s != null) {
                                s.setBackground(new bh9(eve.Z(pm.M(22.0f), eve.u0(eve.xi, aveVar))));
                                h77 h77Var3 = k72Var.o0;
                                int M = pm.M(44.0f);
                                h77Var3.s0 = true;
                                h77Var3.b0 = M;
                            }
                            uv5 I3 = uv5.I(k72Var, aveVar, sendButton);
                            boolean z12 = ku1Var6 != null && hif.D(ku1Var6.l());
                            if (ku1Var6 == null || !ku1Var6.T4()) {
                                z3 = false;
                            } else {
                                z3 = false;
                                z3 = false;
                                z3 = false;
                                I3.b(R.drawable.msg_calendar2, md6.M0(z12 ? 2131745037 : 2131745388, null), new uu((Object) k72Var, k0, (byte) 8), false);
                                if (!z12 && k0 > 0) {
                                    I3.b(R.drawable.msg_online, md6.M0(2131745109, null), new d72(k72Var, z3 ? (byte) 1 : (byte) 0), false);
                                }
                            }
                            if (!z12) {
                                I3.b(R.drawable.input_notify_off, md6.M0(2131745106, null), new d72(k72Var, b8), z3);
                            }
                            I3.b0();
                            k72Var.o0.q(I3);
                            k72Var.o0.show();
                            try {
                                view.performHapticFeedback(3, 2);
                                return true;
                            } catch (Exception unused4) {
                                return true;
                            }
                        }
                    } else if (si9Var != null) {
                        si9Var.setSendEnabled(ni9Var.R3());
                    }
                }
                return false;
            case 16:
                d1a d1aVar = (d1a) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, d1aVar.getContext());
                String M0 = md6.M0(2131751993, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = md6.M0(2131751994, null);
                alertDialog$Builder.j(md6.M0(2131752024, null), new jz9(d1aVar));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                bfVar.Q0 = false;
                alertDialog$Builder.i(new vc8(d1aVar, (byte) 7));
                alertDialog$Builder.o();
                d1aVar.v(1.0f);
                try {
                    d1aVar.performHapticFeedback(0, 1);
                } catch (Exception unused5) {
                }
                return true;
            case 17:
                return a(view);
            case 18:
                cha chaVar = (cha) obj;
                if (chaVar.d == null) {
                    return false;
                }
                int intValue = ((Integer) view.getTag()).intValue();
                aha ahaVar = chaVar.d;
                int i15 = chaVar.c[intValue];
                n57 n57Var3 = chaVar.b[intValue];
                kg4 kg4Var = (kg4) ahaVar;
                oh4 oh4Var = (oh4) ((st) kg4Var.a).e;
                if (!oh4Var.s0.r()) {
                    oh4Var.f(n57Var3, chaVar, intValue);
                    return true;
                }
                oh4 oh4Var2 = (oh4) ((st) kg4Var.a).e;
                SpannableStringBuilder[] spannableStringBuilderArr = oh4.w0;
                oh4Var2.e(i15, chaVar, n57Var3, intValue);
                return true;
            case 19:
                e9b e9bVar = (e9b) obj;
                Activity activity = e9bVar.b;
                k8b k8bVar = e9bVar.F0;
                if (k8bVar == null || !k8bVar.isFrontface()) {
                    return false;
                }
                e9bVar.n();
                e9bVar.I0.setSelected(true);
                e9bVar.s.e(0.85f, 240L, null);
                uv5 I4 = uv5.I(e9bVar.r, e9bVar.a, e9bVar.I0);
                ola olaVar = new ola(activity, 1);
                olaVar.c(e9bVar.s.o);
                olaVar.h = new o7b(e9bVar, b9);
                I4.q(olaVar);
                I4.o(true);
                ola olaVar2 = new ola(activity, 2);
                olaVar2.b = 0.65f;
                olaVar2.c = 1.0f;
                olaVar2.c(e9bVar.s.p);
                olaVar2.h = new o7b(e9bVar, b8);
                I4.q(olaVar2);
                I4.p = new n7b(e9bVar, b8);
                I4.s = (short) 0;
                I4.Y(5);
                I4.d0(pm.M(46.0f), -pm.M(4.0f));
                I4.S(-1155851493);
                I4.c0();
                return true;
            default:
                lambda$show$8 = VideoAds.lambda$show$8((zvc) obj, view);
                return lambda$show$8;
        }
    }
}
