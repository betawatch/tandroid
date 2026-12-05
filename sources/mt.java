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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mt implements View.OnLongClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mt(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        bw1 bw1Var;
        final fla flaVar = (fla) this.b;
        bk3 bk3Var = flaVar.k1;
        boolean z = flaVar.Y1;
        Activity activity = flaVar.X1;
        final byte b = 0;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(flaVar.getContext());
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        byte b3 = 2;
        if (flaVar.E1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, flaVar.H0);
            if (z) {
                jwb.h(lvb.Wg, flaVar.H0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new oka(flaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new aka(flaVar, b3));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final b8 b8Var = new b8(1, flaVar.H0, flaVar.getContext(), true, false);
            if (z) {
                b8Var.setTextColor(lvb.v0(lvb.eh, flaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(b8Var, j0f.o(-1, 48));
            b8Var.j(ag6.M0(2131745003, null), 0, null);
            flaVar.z2 = true;
            b8Var.setChecked(true);
            final b8 b8Var2 = new b8(1, flaVar.H0, flaVar.getContext(), false, true);
            if (z) {
                b8Var2.setTextColor(lvb.v0(lvb.eh, flaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(b8Var2, j0f.o(-1, 48));
            b8Var2.j(ag6.M0(2131749054, null), 0, null);
            b8Var2.setChecked(!flaVar.z2);
            b8Var.setOnClickListener(new View.OnClickListener() { // from class: dka
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    b8 b8Var3 = b8Var2;
                    b8 b8Var4 = b8Var;
                    fla flaVar2 = flaVar;
                    switch (b4) {
                        case 0:
                            flaVar2.z2 = true;
                            b8Var4.setChecked(true);
                            b8Var3.setChecked(!flaVar2.z2);
                            break;
                        default:
                            flaVar2.z2 = false;
                            b8Var4.setChecked(false);
                            b8Var3.setChecked(!flaVar2.z2);
                            break;
                    }
                }
            });
            b8Var2.setOnClickListener(new View.OnClickListener() { // from class: dka
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    b8 b8Var3 = b8Var2;
                    b8 b8Var4 = b8Var;
                    fla flaVar2 = flaVar;
                    switch (b4) {
                        case 0:
                            flaVar2.z2 = true;
                            b8Var4.setChecked(true);
                            b8Var3.setChecked(!flaVar2.z2);
                            break;
                        default:
                            flaVar2.z2 = false;
                            b8Var4.setChecked(false);
                            b8Var3.setChecked(!flaVar2.z2);
                            break;
                    }
                }
            });
            fla.L0(actionBarPopupWindow$ActionBarPopupWindowLayout, lvb.I5, flaVar.H0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, j0f.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, flaVar.H0);
        if (z) {
            jwb.h(lvb.Wg, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new oka(flaVar, (byte) 1));
        byte b4 = 3;
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new aka(flaVar, b4));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        b8 b8Var3 = new b8(0, flaVar.H0, flaVar.getContext(), true, true);
        if (z) {
            b8Var3.setTextColor(lvb.v0(lvb.eh, flaVar.H0));
            b8Var3.setIconColor(lvb.v0(lvb.H6, flaVar.H0));
        }
        b8Var3.j(ag6.M0(2131745255, null), R.drawable.input_notify_off, null);
        b8Var3.setMinimumWidth(pl.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(b8Var3, j0f.o(-1, 48));
        b8Var3.setOnClickListener(new zja(flaVar, b3));
        b8 b8Var4 = new b8(0, flaVar.H0, flaVar.getContext(), true, true);
        if (z) {
            b8Var4.setTextColor(lvb.v0(lvb.eh, flaVar.H0));
            b8Var4.setIconColor(lvb.v0(lvb.H6, flaVar.H0));
        }
        b8Var4.j(ag6.M0(2131745273, null), R.drawable.msg_send, null);
        b8Var4.setMinimumWidth(pl.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(b8Var4, j0f.o(-1, 48));
        b8Var4.setOnClickListener(new zja(flaVar, b4));
        fla.L0(actionBarPopupWindow$ActionBarPopupWindowLayout2, lvb.I5, flaVar.H0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, j0f.o(-1, -2));
        n8 n8Var = new n8(linearLayout, -2, -2);
        flaVar.A2 = n8Var;
        n8Var.b = false;
        n8Var.setAnimationStyle(R.style.PopupContextAnimation2);
        flaVar.A2.setOutsideTouchable(true);
        flaVar.A2.setClippingEnabled(true);
        flaVar.A2.setInputMethodMode(2);
        flaVar.A2.setSoftInputMode(0);
        flaVar.A2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = tla.a;
        SharedPreferences.Editor edit = kh7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
        flaVar.A2.setFocusable(true);
        int[] iArr = new int[2];
        bk3Var.getLocationInWindow(iArr);
        flaVar.A2.showAtLocation(bk3Var, 51, pl.M(8.0f) + ((bk3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), (!flaVar.d || (bw1Var = flaVar.W1) == null || bw1Var.m1.getMeasuredHeight() <= pl.M(58.0f)) ? (iArr[1] - linearLayout.getMeasuredHeight()) - pl.M(2.0f) : bk3Var.getMeasuredHeight() + iArr[1]);
        flaVar.A2.b();
        try {
            bk3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:190:0x0438, code lost:
    
        if (((ps6) r8).g == null) goto L192;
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
        ny5 I;
        oj8 oj8Var;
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
                    fx fxVar = oVar.L;
                    ny5 I2 = ny5.I(fxVar != null ? fxVar.c : oVar.g0, null, view);
                    int w0 = tla.r0 ? lvb.w0(null, lvb.Gl, false) : oVar.v0[0].getBackgroundColor();
                    int w02 = tla.r0 ? lvb.w0(null, lvb.G6, false) : pl.B(oVar.v0[0].getBackgroundColor()) >= 0.721f ? -16777216 : -1;
                    int p1 = lvb.p1(0.65f, w02);
                    lw0 webView = oVar.v0[0].getWebView();
                    if (webView != null) {
                        WebBackForwardList copyBackForwardList = webView.copyBackForwardList();
                        int currentIndex = copyBackForwardList.getCurrentIndex();
                        if (copyBackForwardList.getCurrentIndex() > 0) {
                            int i = 0;
                            while (i < currentIndex) {
                                WebHistoryItem itemAtIndex = copyBackForwardList.getItemAtIndex(i);
                                I2.b(r6, itemAtIndex.getTitle(), new ot(currentIndex, i, webView, (byte) r6), r6);
                                b8 B = I2.B();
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
                                r6 = 0;
                            }
                        }
                    }
                    for (final int size = arrayList.size() - 2; size >= 0; size--) {
                        Object obj2 = arrayList.get(size);
                        if (obj2 instanceof mw) {
                            mw mwVar = (mw) obj2;
                            final byte b7 = 0;
                            I2.b(0, mwVar.b(), new Runnable() { // from class: pt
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
                            b8 B2 = I2.B();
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
                            final byte b8 = 1;
                            I2.b(0, webPage.title, new Runnable() { // from class: pt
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
                            b8 B3 = I2.B();
                            if (B3 != null) {
                                x89 x89Var = B3.c;
                                B3.j(webPage.title, R.drawable.msg_instant, null);
                                B3.setTextColor(w02);
                                if (!TextUtils.isEmpty(webPage.site_name)) {
                                    B3.setSubtext(webPage.site_name);
                                }
                                B3.setSubtextColor(p1);
                                x89Var.getLayoutParams().width = pl.M(24.0f);
                                x89Var.setScaleX(1.45f);
                                x89Var.setScaleY(1.45f);
                                B3.d(w02, w02);
                            }
                        }
                    }
                    I2.Z(lvb.K(pl.M(40.0f), oVar.i0.getBackgroundColor()));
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
                nt1 nt1Var = (nt1) obj;
                bw1 bw1Var = nt1Var.c;
                if (pl.Q1() || (bw1Var.j8() && !bjc.v(bw1Var.f))) {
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
                final float A = MediaController.z().A(fragmentContextView.W);
                fragmentContextView.I.e(false, A);
                w7 w7Var = fragmentContextView.I;
                int i5 = lvb.G8;
                jwb.h(i5, fragmentContextView.q0, w7Var);
                w7 w7Var2 = fragmentContextView.I;
                w7Var2.O = fragmentContextView.h instanceof bw1;
                w7Var2.G.setShader(null);
                w7Var2.h = null;
                Bitmap bitmap3 = w7Var2.f;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    w7Var2.f = null;
                }
                fragmentContextView.G.I(lvb.w0(null, i5, false));
                fragmentContextView.G.V();
                fragmentContextView.q(false);
                fragmentContextView.G.setDimMenu(0.3f);
                fragmentContextView.G.U(fragmentContextView.I, null);
                fragmentContextView.G.setOnMenuDismiss(new fkc() { // from class: ps4
                    @Override // fkc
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
                kh7.f1().edit().putInt("speedhint", -15).apply();
                return true;
            case 5:
                d36 d36Var = (d36) obj;
                int i6 = d36Var.J1;
                if (d36Var.M1 == null) {
                    return true;
                }
                id8 e = id8.e(i6);
                e.k = !e.k;
                e.a.edit().putBoolean("fill_shapes", e.k).apply();
                boolean z5 = id8.e(i6).k;
                for (int i7 = 0; i7 < d36Var.M1.getItemsCount(); i7++) {
                    View childAt = d36Var.M1.M.getChildAt(i7);
                    if (childAt instanceof b36) {
                        t11 t11Var = (t11) t11.c.get(i7);
                        ((b36) childAt).a(z5 ? t11Var.l() : t11Var.d(), z5, true);
                    }
                }
                return true;
            case 6:
                j38 j38Var = (j38) obj;
                int i8 = j38Var.z1;
                if (j38Var.C1 == null) {
                    return true;
                }
                id8 e2 = id8.e(i8);
                e2.k = !e2.k;
                e2.a.edit().putBoolean("fill_shapes", e2.k).apply();
                boolean z6 = id8.e(i8).k;
                for (int i9 = 0; i9 < j38Var.C1.getItemsCount(); i9++) {
                    View childAt2 = j38Var.C1.M.getChildAt(i9);
                    if (childAt2 instanceof h38) {
                        t11 t11Var2 = (t11) t11.c.get(i9);
                        ((h38) childAt2).a(z6 ? t11Var2.l() : t11Var2.d(), z6, true);
                    }
                }
                return true;
            case 7:
                n58 n58Var = (n58) obj;
                n58Var.r.setText("");
                n58Var.s.b(true);
                Drawable drawable = n58Var.a;
                if (drawable instanceof yl7) {
                    ((yl7) drawable).y();
                }
                return true;
            case 8:
                ee8 ee8Var = (ee8) obj;
                bw1 bw1Var2 = ee8Var.I;
                if (bw1Var2 != null && ee8Var.J != 1) {
                    TLRPC.User h = bw1Var2.h();
                    if (ee8Var.M == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ee8Var.getParentActivity(), null);
                        ee8Var.M = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
                        ee8Var.M.setOnTouchListener(new oy1(ee8Var));
                        byte b9 = 2;
                        ee8Var.M.setDispatchKeyEventListener(new ae8(ee8Var, b9));
                        ee8Var.M.setShownFromBottom(false);
                        ee8Var.N = new b8[2];
                        int i10 = 0;
                        while (i10 < b9) {
                            if ((i10 != 0 || bw1Var2.M4()) && !(i10 == 1 && bjc.D(h))) {
                                ee8Var.N[i10] = new b8(ee8Var.getParentActivity(), i10 == 0, i10 == 1);
                                b8[] b8VarArr = ee8Var.N;
                                if (i10 != 0) {
                                    b8VarArr[i10].j(ag6.M0(2131745255, null), R.drawable.input_notify_off, null);
                                } else if (bjc.D(h)) {
                                    b8VarArr[i10].j(ag6.M0(2131745186, null), R.drawable.msg_calendar2, null);
                                } else {
                                    b8VarArr[i10].j(ag6.M0(2131745531, null), R.drawable.msg_calendar2, null);
                                }
                                ee8Var.N[i10].setMinimumWidth(pl.M(196.0f));
                                ee8Var.M.a(ee8Var.N[i10], j0f.o(-1, 48));
                                b = b5;
                                ee8Var.N[i10].setOnClickListener(new w0(ee8Var, i10, b));
                            } else {
                                b = b5;
                            }
                            i10++;
                            b5 = b;
                            b9 = 2;
                        }
                        ee8Var.M.setupRadialSelectors(lvb.w0(null, lvb.I5, false));
                        n8 n8Var = new n8(ee8Var.M, -2, -2);
                        ee8Var.L = n8Var;
                        n8Var.b = false;
                        n8Var.setAnimationStyle(R.style.PopupContextAnimation2);
                        z = true;
                        ee8Var.L.setOutsideTouchable(true);
                        ee8Var.L.setClippingEnabled(true);
                        ee8Var.L.setInputMethodMode(2);
                        ee8Var.L.setSoftInputMode(0);
                        ee8Var.L.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z = true;
                    }
                    ee8Var.M.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
                    ee8Var.L.setFocusable(z);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    ee8Var.L.showAtLocation(view, 51, pl.M(8.0f) + ((view.getMeasuredWidth() + iArr[0]) - ee8Var.M.getMeasuredWidth()), (iArr[1] - ee8Var.M.getMeasuredHeight()) - pl.M(2.0f));
                    ee8Var.L.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                return false;
            case 9:
                sf8 sf8Var = (sf8) obj;
                bw1 bw1Var3 = sf8Var.V;
                if (bw1Var3 != null && sf8Var.I != 1) {
                    TLRPC.User h2 = bw1Var3.h();
                    if (sf8Var.o0 == null) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(sf8Var.getParentActivity(), null);
                        sf8Var.o0 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
                        sf8Var.o0.setOnTouchListener(new oy1(sf8Var));
                        sf8Var.o0.setDispatchKeyEventListener(new lf8(sf8Var, (byte) 4));
                        sf8Var.o0.setShownFromBottom(false);
                        sf8Var.p0 = new b8[2];
                        int i11 = 0;
                        for (int i12 = 2; i11 < i12; i12 = 2) {
                            if ((i11 != 0 || bw1Var3.M4()) && (i11 != 1 || !bjc.D(h2))) {
                                sf8Var.p0[i11] = new b8(sf8Var.getParentActivity(), i11 == 0, i11 == 1);
                                b8[] b8VarArr2 = sf8Var.p0;
                                if (i11 != 0) {
                                    b8VarArr2[i11].j(ag6.M0(2131745255, null), R.drawable.input_notify_off, null);
                                } else if (bjc.D(h2)) {
                                    b8VarArr2[i11].j(ag6.M0(2131745186, null), R.drawable.msg_calendar2, null);
                                } else {
                                    b8VarArr2[i11].j(ag6.M0(2131745531, null), R.drawable.msg_calendar2, null);
                                }
                                sf8Var.p0[i11].setMinimumWidth(pl.M(196.0f));
                                sf8Var.o0.a(sf8Var.p0[i11], j0f.o(-1, 48));
                                sf8Var.p0[i11].setOnClickListener(new w0(sf8Var, i11, b4));
                            }
                            i11++;
                        }
                        sf8Var.o0.setupRadialSelectors(lvb.w0(null, sf8Var.x0, false));
                        n8 n8Var2 = new n8(sf8Var.o0, -2, -2);
                        sf8Var.n0 = n8Var2;
                        n8Var2.b = false;
                        n8Var2.setAnimationStyle(R.style.PopupContextAnimation2);
                        z2 = true;
                        sf8Var.n0.setOutsideTouchable(true);
                        sf8Var.n0.setClippingEnabled(true);
                        sf8Var.n0.setInputMethodMode(2);
                        sf8Var.n0.setSoftInputMode(0);
                        sf8Var.n0.getContentView().setFocusableInTouchMode(true);
                    } else {
                        z2 = true;
                    }
                    sf8Var.o0.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
                    sf8Var.n0.setFocusable(z2);
                    int[] iArr2 = new int[2];
                    view.getLocationInWindow(iArr2);
                    sf8Var.n0.showAtLocation(view, 51, pl.M(8.0f) + ((view.getMeasuredWidth() + iArr2[0]) - sf8Var.o0.getMeasuredWidth()), (iArr2[1] - sf8Var.o0.getMeasuredHeight()) - pl.M(2.0f));
                    sf8Var.n0.b();
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                }
                return false;
            case 10:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                oj8 oj8Var2 = photoViewer.d;
                if ((oj8Var2 == null || oj8Var2.U()) && photoViewer.d2 != 11) {
                    e eVar = photoViewer.l4;
                    boolean z7 = (eVar == null || eVar.getLastStoryViewer() == null) ? false : true;
                    bw1 bw1Var4 = photoViewer.k4;
                    if ((bw1Var4 == null || !bw1Var4.W7()) && ((photoViewer.k4 != null || z7 || photoViewer.d != null) && !photoViewer.V1.o())) {
                        bw1 bw1Var5 = photoViewer.k4;
                        if (bw1Var5 != null) {
                            X1 = bw1Var5.h();
                            b2 = photoViewer.k4.M4();
                        } else {
                            oj8 oj8Var3 = photoViewer.d;
                            if (oj8Var3 != null) {
                                long a = oj8Var3.a();
                                X1 = a != 0 ? kh7.s1(photoViewer.U).X1(Long.valueOf(a)) : null;
                                b2 = photoViewer.d.b();
                            }
                        }
                        oj8 oj8Var4 = photoViewer.d;
                        boolean z8 = oj8Var4 != null && oj8Var4.o();
                        oj8 oj8Var5 = photoViewer.d;
                        boolean z9 = oj8Var5 != null && oj8Var5.q();
                        boolean D = bjc.D(X1);
                        oj8 oj8Var6 = photoViewer.d;
                        if (oj8Var6 != null && oj8Var6.u() != null) {
                            Iterator it = photoViewer.d.u().entrySet().iterator();
                            while (it.hasNext()) {
                                Object value = ((Map.Entry) it.next()).getValue();
                                if (value instanceof ws6) {
                                    if (((ws6) value).x != 0) {
                                        z3 = true;
                                    }
                                } else if ((value instanceof at6) && ((at6) value).x != 0) {
                                    z3 = true;
                                }
                                if (!z8) {
                                    yh8 yh8Var = photoViewer.V1;
                                    if ((!yh8Var.U0 || yh8Var.b1 <= 0) && ((oj8Var = photoViewer.d) == null || oj8Var.H())) {
                                        int i13 = photoViewer.O4;
                                        Object obj3 = (i13 < 0 || i13 >= photoViewer.g7.size()) ? null : photoViewer.g7.get(photoViewer.O4);
                                        if (photoViewer.s1) {
                                            hj8 hj8Var = photoViewer.W4;
                                            if (!photoViewer.r) {
                                                if (photoViewer.u8 <= 0.0f) {
                                                    if (photoViewer.v8 >= 1.0f) {
                                                        if (obj3 instanceof ps6) {
                                                            break;
                                                        }
                                                        if (hj8Var != null) {
                                                            os6 os6Var = hj8Var.c;
                                                            if (os6Var != null) {
                                                                break;
                                                            }
                                                            if (hj8Var.d == null) {
                                                                if (hj8Var.a == null) {
                                                                    ArrayList arrayList2 = hj8Var.e;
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
                                        oj8 oj8Var7 = photoViewer.d;
                                        HashMap u = oj8Var7 != null ? oj8Var7.u() : null;
                                        for (Object obj4 : u != null ? u.values() : photoViewer.g7) {
                                            if (obj4 == obj3 || !(obj4 instanceof ps6) || !((ps6) obj4).b()) {
                                            }
                                        }
                                        z4 = true;
                                        boolean z10 = z8 && b2 && !z3;
                                        boolean z11 = (z8 || !z9) && !D;
                                        oj8 oj8Var8 = photoViewer.d;
                                        boolean z12 = oj8Var8 == null && oj8Var8.G() > 1;
                                        I = ny5.I(photoViewer.f0, new w73(), view);
                                        I.l(R.drawable.msg_sendfile, ag6.M0(z12 ? 2131745307 : 2131745308, null), new hg8(photoViewer, (byte) 28), z4);
                                        I.l(R.drawable.msg_send, ag6.M0(2131745306, null), new hg8(photoViewer, (byte) 29), z9);
                                        I.l(R.drawable.msg_replace, ag6.M0(2131745941, null), new xg8(photoViewer, r6 == true ? (byte) 1 : (byte) 0), z9);
                                        I.l(R.drawable.msg_calendar2, ag6.M0(D ? 2131745186 : 2131745531, null), new xg8(photoViewer, (byte) 1), z10);
                                        I.l(R.drawable.input_notify_off, ag6.M0(2131745255, null), new xg8(photoViewer, (byte) 2), z11);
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
                                oj8 oj8Var82 = photoViewer.d;
                                if (oj8Var82 == null) {
                                }
                                I = ny5.I(photoViewer.f0, new w73(), view);
                                I.l(R.drawable.msg_sendfile, ag6.M0(z12 ? 2131745307 : 2131745308, null), new hg8(photoViewer, (byte) 28), z4);
                                I.l(R.drawable.msg_send, ag6.M0(2131745306, null), new hg8(photoViewer, (byte) 29), z9);
                                I.l(R.drawable.msg_replace, ag6.M0(2131745941, null), new xg8(photoViewer, r6 == true ? (byte) 1 : (byte) 0), z9);
                                I.l(R.drawable.msg_calendar2, ag6.M0(D ? 2131745186 : 2131745531, null), new xg8(photoViewer, (byte) 1), z10);
                                I.l(R.drawable.input_notify_off, ag6.M0(2131745255, null), new xg8(photoViewer, (byte) 2), z11);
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
                        oj8 oj8Var822 = photoViewer.d;
                        if (oj8Var822 == null) {
                        }
                        I = ny5.I(photoViewer.f0, new w73(), view);
                        I.l(R.drawable.msg_sendfile, ag6.M0(z12 ? 2131745307 : 2131745308, null), new hg8(photoViewer, (byte) 28), z4);
                        I.l(R.drawable.msg_send, ag6.M0(2131745306, null), new hg8(photoViewer, (byte) 29), z9);
                        I.l(R.drawable.msg_replace, ag6.M0(2131745941, null), new xg8(photoViewer, r6 == true ? (byte) 1 : (byte) 0), z9);
                        I.l(R.drawable.msg_calendar2, ag6.M0(D ? 2131745186 : 2131745531, null), new xg8(photoViewer, (byte) 1), z10);
                        I.l(R.drawable.input_notify_off, ag6.M0(2131745255, null), new xg8(photoViewer, (byte) 2), z11);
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
                return ((tm9) obj).length() != 0;
            case 13:
                return ((nn9) obj).p0(view);
            case 14:
                j92 j92Var = ((f92) obj).a;
                ip9 ip9Var = j92Var.L;
                hvb hvbVar = j92Var.c;
                w22 w22Var = j92Var.d;
                dp9 dp9Var = j92Var.K;
                int i14 = j92Var.J;
                if (!nic.h(i14).p()) {
                    new mr8(w22Var.k1, j92Var.getContext(), j92Var.J, 43, true).show();
                    return true;
                }
                if (dp9Var.m3() && !dp9Var.o3()) {
                    if (dp9Var.O3()) {
                        ArrayList<TL_iv.PageBlock> b32 = dp9Var.b3();
                        if (!b32.isEmpty()) {
                            e eVar2 = w22Var.k1;
                            bw1 bw1Var6 = eVar2 instanceof bw1 ? (bw1) eVar2 : null;
                            eb7 eb7Var = j92Var.l0;
                            if (eb7Var != null) {
                                eb7Var.f(false);
                                j92Var.l0 = null;
                            }
                            eb7 eb7Var2 = new eb7(j92Var.getContext(), hvbVar);
                            j92Var.l0 = eb7Var2;
                            eb7Var2.setOnDismissListener(new o1(j92Var, b4));
                            long k0 = w22Var.k0();
                            e97 e97Var = bw1Var6 != null ? bw1Var6.F5 : null;
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.id = 0;
                            tL_message.out = true;
                            tL_message.peer_id = kh7.s1(i14).y1(k0);
                            tL_message.from_id = kh7.s1(i14).y1(nic.h(i14).e());
                            tL_message.flags2 |= TLObject.FLAG_13;
                            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
                            tL_message.rich_message = richMessage;
                            richMessage.blocks = b32;
                            richMessage.photos = dp9Var.D2();
                            tL_message.rich_message.documents = dp9Var.A2();
                            if (e97Var != null && !e97Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = e97Var.f1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            e97 e97Var2 = new e97(i14, tL_message, false, false);
                            if (e97Var != null && !e97Var.p) {
                                e97Var2.C = e97Var;
                            }
                            e97Var2.B0 = true;
                            e97Var2.W2 = Boolean.TRUE;
                            e97Var2.n0(null);
                            e97Var2.w1 = true;
                            j92Var.l0.r(tg4.u(e97Var2));
                            c02 sendButton = ip9Var.getSendButton();
                            sendButton.setScaleX(1.0f);
                            sendButton.setScaleY(1.0f);
                            c02 s = j92Var.l0.s(sendButton, true, new s91(j92Var, (byte) 12));
                            if (s != null) {
                                s.setBackground(new mn9(lvb.b0(pl.M(22.0f), lvb.v0(lvb.Fi, hvbVar))));
                                eb7 eb7Var3 = j92Var.l0;
                                int M = pl.M(44.0f);
                                eb7Var3.p0 = true;
                                eb7Var3.Y = M;
                            }
                            ny5 I3 = ny5.I(j92Var, hvbVar, sendButton);
                            boolean z13 = bw1Var6 != null && bjc.D(bw1Var6.h());
                            if (bw1Var6 != null && bw1Var6.M4()) {
                                I3.b(R.drawable.msg_calendar2, ag6.M0(z13 ? 2131745186 : 2131745531, null), new wt((Object) j92Var, k0, (byte) 8), false);
                                if (!z13 && k0 > 0) {
                                    I3.b(R.drawable.msg_online, ag6.M0(2131745258, null), new z82(j92Var, r6 == true ? (byte) 1 : (byte) 0), false);
                                }
                            }
                            if (!z13) {
                                I3.b(R.drawable.input_notify_off, ag6.M0(2131745255, null), new z82(j92Var, (byte) 1), false);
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
                    } else if (ip9Var != null) {
                        ip9Var.setSendEnabled(dp9Var.O3());
                    }
                }
                return false;
            case 15:
                g8a g8aVar = (g8a) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, null, g8aVar.getContext());
                String M0 = ag6.M0(2131752027, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = ag6.M0(2131752028, null);
                alertDialog$Builder.j(ag6.M0(2131752058, null), new k6a(g8aVar));
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                qdVar.Q0 = false;
                alertDialog$Builder.i(new rg8(g8aVar, (byte) 7));
                alertDialog$Builder.o();
                g8aVar.w(1.0f);
                try {
                    g8aVar.performHapticFeedback(0, 1);
                } catch (Exception unused4) {
                }
                return true;
            case 16:
                return a(view);
            case 17:
                gqa gqaVar = (gqa) obj;
                if (gqaVar.d == null) {
                    return false;
                }
                int intValue = ((Integer) view.getTag()).intValue();
                dqa dqaVar = gqaVar.d;
                int i15 = gqaVar.c[intValue];
                e97 e97Var3 = gqaVar.b[intValue];
                ap3 ap3Var = (ap3) dqaVar;
                ek4 ek4Var = ((ck4) ap3Var.a).d;
                if (!ek4Var.p0.A0()) {
                    ek4Var.f(e97Var3, gqaVar, intValue);
                    return true;
                }
                ek4 ek4Var2 = ((ck4) ap3Var.a).d;
                SpannableStringBuilder[] spannableStringBuilderArr = ek4.t0;
                ek4Var2.e(i15, gqaVar, e97Var3, intValue);
                return true;
            case 18:
                bjb bjbVar = (bjb) obj;
                Activity activity = bjbVar.b;
                gib gibVar = bjbVar.C0;
                if (gibVar == null || !gibVar.isFrontface()) {
                    return false;
                }
                bjbVar.n();
                bjbVar.F0.setSelected(true);
                bjbVar.s.e(0.85f, 240L, null);
                ny5 I4 = ny5.I(bjbVar.r, bjbVar.a, bjbVar.F0);
                jua juaVar = new jua(activity, 1);
                juaVar.c(bjbVar.s.o);
                juaVar.h = new lhb(bjbVar, r6 == true ? (byte) 1 : (byte) 0);
                I4.q(juaVar);
                I4.o(true);
                jua juaVar2 = new jua(activity, 2);
                juaVar2.b = 0.65f;
                juaVar2.c = 1.0f;
                juaVar2.c(bjbVar.s.p);
                juaVar2.h = new lhb(bjbVar, b6);
                I4.q(juaVar2);
                I4.p = new khb(bjbVar, b6);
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
