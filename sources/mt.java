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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mt implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mt(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        cw1 cw1Var;
        final zja zjaVar = (zja) this.b;
        ck3 ck3Var = zjaVar.k1;
        boolean z = zjaVar.Y1;
        Activity activity = zjaVar.X1;
        final byte b = 0;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(zjaVar.getContext());
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        byte b3 = 2;
        if (zjaVar.E1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, zjaVar.H0);
            if (z) {
                uub.h(wtb.Wg, zjaVar.H0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new ija(zjaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new tia(zjaVar, b3));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final a8 a8Var = new a8(1, zjaVar.H0, zjaVar.getContext(), true, false);
            if (z) {
                a8Var.setTextColor(wtb.v0(wtb.eh, zjaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var, sye.o(-1, 48));
            a8Var.j(qf6.M0(2131745043, null), 0, null);
            zjaVar.z2 = true;
            a8Var.setChecked(true);
            final a8 a8Var2 = new a8(1, zjaVar.H0, zjaVar.getContext(), false, true);
            if (z) {
                a8Var2.setTextColor(wtb.v0(wtb.eh, zjaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, sye.o(-1, 48));
            a8Var2.j(qf6.M0(2131749054, null), 0, null);
            a8Var2.setChecked(!zjaVar.z2);
            a8Var.setOnClickListener(new View.OnClickListener() { // from class: wia
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    zja zjaVar2 = zjaVar;
                    switch (b4) {
                        case 0:
                            zjaVar2.z2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!zjaVar2.z2);
                            break;
                        default:
                            zjaVar2.z2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!zjaVar2.z2);
                            break;
                    }
                }
            });
            a8Var2.setOnClickListener(new View.OnClickListener() { // from class: wia
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    zja zjaVar2 = zjaVar;
                    switch (b4) {
                        case 0:
                            zjaVar2.z2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!zjaVar2.z2);
                            break;
                        default:
                            zjaVar2.z2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!zjaVar2.z2);
                            break;
                    }
                }
            });
            zja.L0(actionBarPopupWindow$ActionBarPopupWindowLayout, wtb.I5, zjaVar.H0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, sye.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, zjaVar.H0);
        if (z) {
            uub.h(wtb.Wg, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new ija(zjaVar, (byte) 1));
        byte b4 = 3;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new tia(zjaVar, b4));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        a8 a8Var3 = new a8(0, zjaVar.H0, zjaVar.getContext(), true, true);
        if (z) {
            a8Var3.setTextColor(wtb.v0(wtb.eh, zjaVar.H0));
            a8Var3.setIconColor(wtb.v0(wtb.H6, zjaVar.H0));
        }
        a8Var3.j(qf6.M0(2131745295, null), R.drawable.input_notify_off, null);
        a8Var3.setMinimumWidth(pl.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var3, sye.o(-1, 48));
        a8Var3.setOnClickListener(new sia(zjaVar, b3));
        a8 a8Var4 = new a8(0, zjaVar.H0, zjaVar.getContext(), true, true);
        if (z) {
            a8Var4.setTextColor(wtb.v0(wtb.eh, zjaVar.H0));
            a8Var4.setIconColor(wtb.v0(wtb.H6, zjaVar.H0));
        }
        a8Var4.j(qf6.M0(2131745313, null), R.drawable.msg_send, null);
        a8Var4.setMinimumWidth(pl.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var4, sye.o(-1, 48));
        a8Var4.setOnClickListener(new sia(zjaVar, b4));
        zja.L0(actionBarPopupWindow$ActionBarPopupWindowLayout2, wtb.I5, zjaVar.H0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, sye.o(-1, -2));
        m8 m8Var = new m8(linearLayout, -2, -2);
        zjaVar.A2 = m8Var;
        m8Var.b = false;
        m8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        zjaVar.A2.setOutsideTouchable(true);
        zjaVar.A2.setClippingEnabled(true);
        zjaVar.A2.setInputMethodMode(2);
        zjaVar.A2.setSoftInputMode(0);
        zjaVar.A2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = mka.a;
        SharedPreferences.Editor edit = ah7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
        zjaVar.A2.setFocusable(true);
        int[] iArr = new int[2];
        ck3Var.getLocationInWindow(iArr);
        zjaVar.A2.showAtLocation(ck3Var, 51, pl.M(8.0f) + ((ck3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), (!zjaVar.d || (cw1Var = zjaVar.W1) == null || cw1Var.m1.getMeasuredHeight() <= pl.M(58.0f)) ? (iArr[1] - linearLayout.getMeasuredHeight()) - pl.M(2.0f) : ck3Var.getMeasuredHeight() + iArr[1]);
        zjaVar.A2.b();
        try {
            ck3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:189:0x0438, code lost:
    
        if (((fs6) r8).g == null) goto L191;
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
        dy5 I;
        hi8 hi8Var;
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
                    fx fxVar = oVar.L;
                    dy5 I2 = dy5.I(fxVar != null ? fxVar.c : oVar.g0, null, view);
                    int w0 = mka.r0 ? wtb.w0(null, wtb.Gl, false) : oVar.v0[0].getBackgroundColor();
                    int w02 = mka.r0 ? wtb.w0(null, wtb.G6, false) : pl.B(oVar.v0[0].getBackgroundColor()) >= 0.721f ? -16777216 : -1;
                    int p1 = wtb.p1(0.65f, w02);
                    lw0 webView = oVar.v0[0].getWebView();
                    if (webView != null) {
                        WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
                        int currentIndex = copyBackForwardList.getCurrentIndex();
                        if (copyBackForwardList.getCurrentIndex() > 0) {
                            int i = 0;
                            while (i < currentIndex) {
                                WebHistoryItem itemAtIndex = copyBackForwardList.getItemAtIndex(i);
                                I2.b(r3, itemAtIndex.getTitle(), new ot(currentIndex, i, webView, (byte) r3), r3);
                                a8 B = I2.B();
                                if (B != null) {
                                    B.setSubtext(itemAtIndex.getUrl());
                                    Bitmap bitmap = (Bitmap) webView.Q.get(itemAtIndex.getUrl());
                                    if (bitmap == null) {
                                        bitmap = itemAtIndex.getFavicon();
                                    }
                                    webBackForwardList = copyBackForwardList;
                                    B.j(itemAtIndex.getTitle(), 0, new ku(bitmap, new Paint(3), (byte) 0));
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
                        if (obj2 instanceof mw) {
                            mw mwVar = (mw) obj2;
                            final byte b6 = 0;
                            I2.b(0, mwVar.b(), new Runnable() { // from class: pt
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
                                B2.setSubtext(mwVar.x);
                                Bitmap bitmap2 = webView != null ? (Bitmap) webView.Q.get(mwVar.x) : null;
                                if (bitmap2 == null) {
                                    bitmap2 = mwVar.F;
                                }
                                B2.j(mwVar.b(), 0, new ku(bitmap2, new Paint(3), (byte) 1));
                                B2.setTextColor(w02);
                                B2.setSubtextColor(p1);
                                B2.d(w02, w02);
                            }
                        } else if (obj2 instanceof TLRPC.WebPage) {
                            TLRPC.WebPage webPage = (TLRPC.WebPage) obj2;
                            final byte b7 = 1;
                            I2.b(0, webPage.title, new Runnable() { // from class: pt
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
                                o79 o79Var = B3.c;
                                B3.j(webPage.title, R.drawable.msg_instant, null);
                                B3.setTextColor(w02);
                                if (!TextUtils.isEmpty(webPage.site_name)) {
                                    B3.setSubtext(webPage.site_name);
                                }
                                B3.setSubtextColor(p1);
                                o79Var.getLayoutParams().width = pl.M(24.0f);
                                o79Var.setScaleX(1.45f);
                                o79Var.setScaleY(1.45f);
                                B3.d(w02, w02);
                            }
                        }
                    }
                    I2.Z(wtb.K(pl.M(40.0f), oVar.i0.getBackgroundColor()));
                    I2.S(w0);
                    if (I2.A() > 0) {
                        oVar.j(new qt(oVar, I2, f, (byte) 0));
                        return true;
                    }
                }
                return false;
            case 1:
                h91 h91Var = (h91) obj;
                k91 k91Var = h91Var.y;
                if (h91Var.n != null) {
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
                    if (i3 >= 0 && i2 >= 0) {
                        k91Var.H = true;
                        k91Var.Q = i3;
                        k91Var.R = i2;
                        k91Var.C0();
                        k91Var.t0();
                    }
                }
                return false;
            case 2:
                ot1 ot1Var = (ot1) obj;
                cw1 cw1Var = ot1Var.c;
                if (pl.Q1() || (cw1Var.j8() && !mhc.v(cw1Var.f))) {
                    return false;
                }
                ot1Var.b = ot1Var.a;
                cw1Var.xa(true);
                return true;
            case 3:
                ((t53) obj).c.callOnClick();
                return true;
            case 4:
                final FragmentContextView fragmentContextView = (FragmentContextView) obj;
                float[] fArr = FragmentContextView.W0;
                final float A = MediaController.z().A(fragmentContextView.W);
                fragmentContextView.I.e(false, A);
                v7 v7Var = fragmentContextView.I;
                int i5 = wtb.G8;
                uub.h(i5, fragmentContextView.q0, v7Var);
                v7 v7Var2 = fragmentContextView.I;
                v7Var2.O = fragmentContextView.h instanceof cw1;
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
                fragmentContextView.G.setOnMenuDismiss(new qic() { // from class: hs4
                    @Override // qic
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
                ah7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 5:
                u26 u26Var = (u26) obj;
                int i6 = u26Var.J1;
                if (u26Var.M1 == null) {
                    return true;
                }
                ac8 e = ac8.e(i6);
                e.k = !e.k;
                e.a.edit().putBoolean("fill_shapes", e.k).apply();
                boolean z5 = ac8.e(i6).k;
                for (int i7 = 0; i7 < u26Var.M1.getItemsCount(); i7++) {
                    View childAt = u26Var.M1.M.getChildAt(i7);
                    if (childAt instanceof s26) {
                        t11 t11Var = (t11) t11.c.get(i7);
                        ((s26) childAt).a(z5 ? t11Var.l() : t11Var.d(), z5, true);
                    }
                }
                return true;
            case 6:
                c28 c28Var = (c28) obj;
                int i8 = c28Var.z1;
                if (c28Var.C1 == null) {
                    return true;
                }
                ac8 e2 = ac8.e(i8);
                e2.k = !e2.k;
                e2.a.edit().putBoolean("fill_shapes", e2.k).apply();
                boolean z6 = ac8.e(i8).k;
                for (int i9 = 0; i9 < c28Var.C1.getItemsCount(); i9++) {
                    View childAt2 = c28Var.C1.M.getChildAt(i9);
                    if (childAt2 instanceof a28) {
                        t11 t11Var2 = (t11) t11.c.get(i9);
                        ((a28) childAt2).a(z6 ? t11Var2.l() : t11Var2.d(), z6, true);
                    }
                }
                return true;
            case 7:
                e48 e48Var = (e48) obj;
                e48Var.r.setText("");
                e48Var.s.b(true);
                Drawable drawable = e48Var.a;
                if (drawable instanceof nl7) {
                    ((nl7) drawable).y();
                }
                return true;
            case 8:
                wc8 wc8Var = (wc8) obj;
                cw1 cw1Var2 = wc8Var.I;
                if (cw1Var2 != null && wc8Var.J != 1) {
                    TLRPC.User i10 = cw1Var2.i();
                    if (wc8Var.M == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(wc8Var.getParentActivity(), null);
                        wc8Var.M = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        wc8Var.M.setOnTouchListener(new py1(wc8Var));
                        byte b8 = 2;
                        wc8Var.M.setDispatchKeyEventListener(new sc8(wc8Var, b8));
                        wc8Var.M.setShownFromBottom(false);
                        wc8Var.N = new a8[2];
                        int i11 = 0;
                        while (i11 < b8) {
                            if ((i11 != 0 || cw1Var2.M4()) && (i11 != 1 || !mhc.D(i10))) {
                                wc8Var.N[i11] = new a8(wc8Var.getParentActivity(), i11 == 0, i11 == 1);
                                a8[] a8VarArr = wc8Var.N;
                                if (i11 != 0) {
                                    a8VarArr[i11].j(qf6.M0(2131745295, null), R.drawable.input_notify_off, null);
                                } else if (mhc.D(i10)) {
                                    a8VarArr[i11].j(qf6.M0(2131745226, null), R.drawable.msg_calendar2, null);
                                } else {
                                    a8VarArr[i11].j(qf6.M0(2131745571, null), R.drawable.msg_calendar2, null);
                                }
                                wc8Var.N[i11].setMinimumWidth(pl.M(196.0f));
                                wc8Var.M.a(wc8Var.N[i11], sye.o(-1, 48));
                                wc8Var.N[i11].setOnClickListener(new w0(wc8Var, i11, (byte) 15));
                            }
                            i11++;
                            b8 = 2;
                        }
                        wc8Var.M.setupRadialSelectors(wtb.w0(null, wtb.I5, false));
                        m8 m8Var = new m8(wc8Var.M, -2, -2);
                        wc8Var.L = m8Var;
                        m8Var.b = false;
                        m8Var.setAnimationStyle(R.style.PopupContextAnimation2);
                        z = true;
                        wc8Var.L.setOutsideTouchable(true);
                        wc8Var.L.setClippingEnabled(true);
                        wc8Var.L.setInputMethodMode(2);
                        wc8Var.L.setSoftInputMode(0);
                        wc8Var.L.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z = true;
                    }
                    wc8Var.M.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
                    wc8Var.L.setFocusable(z);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    wc8Var.L.showAtLocation(view, 51, pl.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - wc8Var.M.getMeasuredWidth()), (iArr[1] - wc8Var.M.getMeasuredHeight()) - pl.M(2.0f));
                    wc8Var.L.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                return false;
            case 9:
                ke8 ke8Var = (ke8) obj;
                cw1 cw1Var3 = ke8Var.V;
                if (cw1Var3 != null && ke8Var.I != 1) {
                    TLRPC.User i12 = cw1Var3.i();
                    if (ke8Var.o0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ke8Var.getParentActivity(), null);
                        ke8Var.o0 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
                        ke8Var.o0.setOnTouchListener(new py1(ke8Var));
                        ke8Var.o0.setDispatchKeyEventListener(new de8(ke8Var, (byte) 4));
                        ke8Var.o0.setShownFromBottom(false);
                        ke8Var.p0 = new a8[2];
                        int i13 = 0;
                        for (int i14 = 2; i13 < i14; i14 = 2) {
                            if ((i13 != 0 || cw1Var3.M4()) && !(i13 == 1 && mhc.D(i12))) {
                                ke8Var.p0[i13] = new a8(ke8Var.getParentActivity(), i13 == 0, i13 == 1);
                                a8[] a8VarArr2 = ke8Var.p0;
                                if (i13 != 0) {
                                    a8VarArr2[i13].j(qf6.M0(2131745295, null), R.drawable.input_notify_off, null);
                                } else if (mhc.D(i12)) {
                                    a8VarArr2[i13].j(qf6.M0(2131745226, null), R.drawable.msg_calendar2, null);
                                } else {
                                    a8VarArr2[i13].j(qf6.M0(2131745571, null), R.drawable.msg_calendar2, null);
                                }
                                ke8Var.p0[i13].setMinimumWidth(pl.M(196.0f));
                                ke8Var.o0.a(ke8Var.p0[i13], sye.o(-1, 48));
                                b = b4;
                                ke8Var.p0[i13].setOnClickListener(new w0(ke8Var, i13, b));
                            } else {
                                b = b4;
                            }
                            i13++;
                            b4 = b;
                        }
                        ke8Var.o0.setupRadialSelectors(wtb.w0(null, ke8Var.x0, false));
                        m8 m8Var2 = new m8(ke8Var.o0, -2, -2);
                        ke8Var.n0 = m8Var2;
                        m8Var2.b = false;
                        m8Var2.setAnimationStyle(R.style.PopupContextAnimation2);
                        z2 = true;
                        ke8Var.n0.setOutsideTouchable(true);
                        ke8Var.n0.setClippingEnabled(true);
                        ke8Var.n0.setInputMethodMode(2);
                        ke8Var.n0.setSoftInputMode(0);
                        ke8Var.n0.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z2 = true;
                    }
                    ke8Var.o0.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
                    ke8Var.n0.setFocusable(z2);
                    int[] iArr2 = new int[2];
                    view.getLocationInWindow(iArr2);
                    ke8Var.n0.showAtLocation(view, 51, pl.M(8.0f) + ((view.getMeasuredWidth() + iArr2[0]) - ke8Var.o0.getMeasuredWidth()), (iArr2[1] - ke8Var.o0.getMeasuredHeight()) - pl.M(2.0f));
                    ke8Var.n0.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                }
                return false;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                hi8 hi8Var2 = photoViewer.d;
                if ((hi8Var2 == null || hi8Var2.U()) && photoViewer.d2 != 11) {
                    e eVar = photoViewer.l4;
                    boolean z7 = (eVar == null || eVar.getLastStoryViewer() == null) ? false : true;
                    cw1 cw1Var4 = photoViewer.k4;
                    if ((cw1Var4 == null || !cw1Var4.W7()) && ((photoViewer.k4 != null || z7 || photoViewer.d != null) && !photoViewer.V1.o())) {
                        cw1 cw1Var5 = photoViewer.k4;
                        if (cw1Var5 != null) {
                            X1 = cw1Var5.i();
                            b2 = photoViewer.k4.M4();
                        } else {
                            hi8 hi8Var3 = photoViewer.d;
                            if (hi8Var3 != null) {
                                long a = hi8Var3.a();
                                X1 = a != 0 ? ah7.s1(photoViewer.U).X1(Long.valueOf(a)) : null;
                                b2 = photoViewer.d.b();
                            }
                        }
                        hi8 hi8Var4 = photoViewer.d;
                        boolean z8 = hi8Var4 != null && hi8Var4.o();
                        hi8 hi8Var5 = photoViewer.d;
                        boolean z9 = hi8Var5 != null && hi8Var5.q();
                        boolean D = mhc.D(X1);
                        hi8 hi8Var6 = photoViewer.d;
                        if (hi8Var6 != null && hi8Var6.u() != null) {
                            Iterator it = photoViewer.d.u().entrySet().iterator();
                            while (it.hasNext()) {
                                Object value = ((Map.Entry) it.next()).getValue();
                                if (value instanceof ms6) {
                                    if (((ms6) value).x != 0) {
                                        z3 = true;
                                    }
                                } else if ((value instanceof qs6) && ((qs6) value).x != 0) {
                                    z3 = true;
                                }
                                if (!z8) {
                                    rg8 rg8Var = photoViewer.V1;
                                    if ((!rg8Var.U0 || rg8Var.b1 <= 0) && ((hi8Var = photoViewer.d) == null || hi8Var.H())) {
                                        int i15 = photoViewer.O4;
                                        Object obj3 = (i15 < 0 || i15 >= photoViewer.g7.size()) ? null : photoViewer.g7.get(photoViewer.O4);
                                        if (photoViewer.s1) {
                                            ai8 ai8Var = photoViewer.W4;
                                            if (!photoViewer.r) {
                                                if (photoViewer.u8 <= 0.0f) {
                                                    if (photoViewer.v8 >= 1.0f) {
                                                        if (obj3 instanceof fs6) {
                                                            break;
                                                        }
                                                        if (ai8Var != null) {
                                                            es6 es6Var = ai8Var.c;
                                                            if (es6Var != null) {
                                                                break;
                                                            }
                                                            if (ai8Var.d == null) {
                                                                if (ai8Var.a == null) {
                                                                    ArrayList arrayList2 = ai8Var.e;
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
                                        hi8 hi8Var7 = photoViewer.d;
                                        HashMap u = hi8Var7 != null ? hi8Var7.u() : null;
                                        for (Object obj4 : u != null ? u.values() : photoViewer.g7) {
                                            if (obj4 == obj3 || !(obj4 instanceof fs6) || !((fs6) obj4).b()) {
                                            }
                                        }
                                        z4 = true;
                                        boolean z10 = z8 && b2 && !z3;
                                        boolean z11 = (z8 || !z9) && !D;
                                        hi8 hi8Var8 = photoViewer.d;
                                        boolean z12 = hi8Var8 == null && hi8Var8.G() > 1;
                                        I = dy5.I(photoViewer.f0, new x73(), view);
                                        I.l(R.drawable.msg_sendfile, qf6.M0(z12 ? 2131745347 : 2131745348, null), new ze8(photoViewer, (byte) 28), z4);
                                        I.l(R.drawable.msg_send, qf6.M0(2131745346, null), new ze8(photoViewer, (byte) 29), z9);
                                        I.l(R.drawable.msg_replace, qf6.M0(2131745981, null), new pf8(photoViewer, r3 == true ? (byte) 1 : (byte) 0), z9);
                                        I.l(R.drawable.msg_calendar2, qf6.M0(D ? 2131745226 : 2131745571, null), new pf8(photoViewer, (byte) 1), z10);
                                        I.l(R.drawable.input_notify_off, qf6.M0(2131745295, null), new pf8(photoViewer, (byte) 2), z11);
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
                                hi8 hi8Var82 = photoViewer.d;
                                if (hi8Var82 == null) {
                                }
                                I = dy5.I(photoViewer.f0, new x73(), view);
                                I.l(R.drawable.msg_sendfile, qf6.M0(z12 ? 2131745347 : 2131745348, null), new ze8(photoViewer, (byte) 28), z4);
                                I.l(R.drawable.msg_send, qf6.M0(2131745346, null), new ze8(photoViewer, (byte) 29), z9);
                                I.l(R.drawable.msg_replace, qf6.M0(2131745981, null), new pf8(photoViewer, r3 == true ? (byte) 1 : (byte) 0), z9);
                                I.l(R.drawable.msg_calendar2, qf6.M0(D ? 2131745226 : 2131745571, null), new pf8(photoViewer, (byte) 1), z10);
                                I.l(R.drawable.input_notify_off, qf6.M0(2131745295, null), new pf8(photoViewer, (byte) 2), z11);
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
                        hi8 hi8Var822 = photoViewer.d;
                        if (hi8Var822 == null) {
                        }
                        I = dy5.I(photoViewer.f0, new x73(), view);
                        I.l(R.drawable.msg_sendfile, qf6.M0(z12 ? 2131745347 : 2131745348, null), new ze8(photoViewer, (byte) 28), z4);
                        I.l(R.drawable.msg_send, qf6.M0(2131745346, null), new ze8(photoViewer, (byte) 29), z9);
                        I.l(R.drawable.msg_replace, qf6.M0(2131745981, null), new pf8(photoViewer, r3 == true ? (byte) 1 : (byte) 0), z9);
                        I.l(R.drawable.msg_calendar2, qf6.M0(D ? 2131745226 : 2131745571, null), new pf8(photoViewer, (byte) 1), z10);
                        I.l(R.drawable.input_notify_off, qf6.M0(2131745295, null), new pf8(photoViewer, (byte) 2), z11);
                        if (I.A() != 0) {
                        }
                    }
                }
                return false;
            case 11:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.a7;
                if (profileActivity.K2 == null && !profileActivity.q1) {
                    profileActivity.a3(false);
                }
                return false;
            case 12:
                return ((nl9) obj).length() != 0;
            case 13:
                return ((hm9) obj).p0(view);
            case 14:
                k92 k92Var = ((g92) obj).a;
                co9 co9Var = k92Var.L;
                stb stbVar = k92Var.c;
                x22 x22Var = k92Var.d;
                xn9 xn9Var = k92Var.K;
                int i16 = k92Var.J;
                if (!ygc.h(i16).p()) {
                    new dq8(x22Var.k1, k92Var.getContext(), k92Var.J, 43, true).show();
                    return true;
                }
                if (xn9Var.n3() && !xn9Var.p3()) {
                    if (xn9Var.P3()) {
                        ArrayList<TL_iv.PageBlock> c3 = xn9Var.c3();
                        if (!c3.isEmpty()) {
                            e eVar2 = x22Var.k1;
                            cw1 cw1Var6 = eVar2 instanceof cw1 ? (cw1) eVar2 : null;
                            ua7 ua7Var = k92Var.l0;
                            if (ua7Var != null) {
                                ua7Var.f(false);
                                k92Var.l0 = null;
                            }
                            ua7 ua7Var2 = new ua7(k92Var.getContext(), stbVar);
                            k92Var.l0 = ua7Var2;
                            ua7Var2.setOnDismissListener(new o1(k92Var, (byte) 17));
                            long k0 = x22Var.k0();
                            u87 u87Var = cw1Var6 != null ? cw1Var6.F5 : null;
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.id = 0;
                            tL_message.out = true;
                            tL_message.peer_id = ah7.s1(i16).y1(k0);
                            cw1 cw1Var7 = cw1Var6;
                            tL_message.from_id = ah7.s1(i16).y1(ygc.h(i16).e());
                            tL_message.flags2 |= TLObject.FLAG_13;
                            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                            tL_message.rich_message = richMessage;
                            richMessage.blocks = c3;
                            richMessage.photos = xn9Var.E2();
                            tL_message.rich_message.documents = xn9Var.B2();
                            if (u87Var != null && !u87Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = u87Var.f1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            u87 u87Var2 = new u87(i16, tL_message, false, false);
                            if (u87Var != null && !u87Var.p) {
                                u87Var2.C = u87Var;
                            }
                            u87Var2.B0 = true;
                            u87Var2.W2 = Boolean.TRUE;
                            u87Var2.n0(null);
                            u87Var2.w1 = true;
                            k92Var.l0.r(en4.t(u87Var2));
                            d02 sendButton = co9Var.getSendButton();
                            sendButton.setScaleX(1.0f);
                            sendButton.setScaleY(1.0f);
                            d02 s = k92Var.l0.s(sendButton, true, new s91(k92Var, (byte) 12));
                            if (s != null) {
                                s.setBackground(new gm9(wtb.b0(pl.M(22.0f), wtb.v0(wtb.Fi, stbVar))));
                                ua7 ua7Var3 = k92Var.l0;
                                int M = pl.M(44.0f);
                                ua7Var3.p0 = true;
                                ua7Var3.Y = M;
                            }
                            dy5 I3 = dy5.I(k92Var, stbVar, sendButton);
                            boolean z13 = cw1Var7 != null && mhc.D(cw1Var7.i());
                            if (cw1Var7 != null && cw1Var7.M4()) {
                                I3.b(R.drawable.msg_calendar2, qf6.M0(z13 ? 2131745226 : 2131745571, null), new wt((Object) k92Var, k0, (byte) 8), false);
                                if (!z13 && k0 > 0) {
                                    I3.b(R.drawable.msg_online, qf6.M0(2131745298, null), new a92(k92Var, r3 == true ? (byte) 1 : (byte) 0), false);
                                }
                            }
                            if (!z13) {
                                I3.b(R.drawable.input_notify_off, qf6.M0(2131745295, null), new a92(k92Var, (byte) 1), false);
                            }
                            I3.b0();
                            k92Var.l0.q(I3);
                            k92Var.l0.show();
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
                y6a y6aVar = (y6a) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, y6aVar.getContext());
                String M0 = qf6.M0(2131752027, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = qf6.M0(2131752028, null);
                alertDialog$Builder.j(qf6.M0(2131752058, null), new c5a(y6aVar));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                qdVar.Q0 = false;
                alertDialog$Builder.i(new jf8(y6aVar, (byte) 7));
                alertDialog$Builder.o();
                y6aVar.w(1.0f);
                try {
                    y6aVar.performHapticFeedback(0, 1);
                } catch (Exception unused4) {
                }
                return true;
            case 16:
                return a(view);
            case 17:
                zoa zoaVar = (zoa) obj;
                if (zoaVar.d == null) {
                    return false;
                }
                int intValue = ((Integer) view.getTag()).intValue();
                woa woaVar = zoaVar.d;
                int i17 = zoaVar.c[intValue];
                u87 u87Var3 = zoaVar.b[intValue];
                ap3 ap3Var = (ap3) woaVar;
                uj4 uj4Var = ((sj4) ap3Var.b).d;
                if (!uj4Var.p0.x0()) {
                    uj4Var.f(u87Var3, zoaVar, intValue);
                    return true;
                }
                uj4 uj4Var2 = ((sj4) ap3Var.b).d;
                SpannableStringBuilder[] spannableStringBuilderArr = uj4.t0;
                uj4Var2.e(i17, zoaVar, u87Var3, intValue);
                return true;
            case 18:
                ohb ohbVar = (ohb) obj;
                Activity activity = ohbVar.b;
                tgb tgbVar = ohbVar.C0;
                if (tgbVar == null || !tgbVar.isFrontface()) {
                    return false;
                }
                ohbVar.n();
                ohbVar.F0.setSelected(true);
                ohbVar.s.e(0.85f, 240L, null);
                dy5 I4 = dy5.I(ohbVar.r, ohbVar.a, ohbVar.F0);
                xsa xsaVar = new xsa(activity, 1);
                xsaVar.c(ohbVar.s.o);
                xsaVar.h = new yfb(ohbVar, r3 == true ? (byte) 1 : (byte) 0);
                I4.q(xsaVar);
                I4.o(true);
                xsa xsaVar2 = new xsa(activity, 2);
                xsaVar2.b = 0.65f;
                xsaVar2.c = 1.0f;
                xsaVar2.c(ohbVar.s.p);
                xsaVar2.h = new yfb(ohbVar, b5);
                I4.q(xsaVar2);
                I4.p = new xfb(ohbVar, b5);
                I4.s = (short) 0;
                I4.Y(5);
                I4.d0(pl.M(46.0f), -pl.M(4.0f));
                I4.S(-1155851493);
                I4.c0();
                return true;
            default:
                lambda$show$8 = VideoAds.lambda$show$8((TLRPC.TL_sponsoredMessage) obj, view);
                return lambda$show$8;
        }
    }
}
