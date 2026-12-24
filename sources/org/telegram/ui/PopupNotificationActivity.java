package org.telegram.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.PowerManager;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.PopupNotificationActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class PopupNotificationActivity extends Activity implements f38 {
    public static final /* synthetic */ int f0 = 0;
    public LinearLayout H;
    public b09 I;
    public int O;
    public TLRPC.User Q;
    public TLRPC.Chat R;
    public CharSequence T;
    public org.telegram.ui.ActionBar.a a;
    public ChatActivityEnterView b;
    public yg0 c;
    public TextView d;
    public boolean d0;
    public TextView e;
    public FrameLayout f;
    public TextView h;
    public if6 n;
    public ViewGroup r;
    public ViewGroup s;
    public ViewGroup w;
    public LinearLayout x;
    public LinearLayout y;
    public final ArrayList J = new ArrayList();
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public VelocityTracker M = null;
    public final slb[] N = new slb[5];
    public int P = -1;
    public boolean S = false;
    public fi7 U = null;
    public final fi7[] V = new fi7[3];
    public int W = 0;
    public PowerManager.WakeLock X = null;
    public boolean Y = false;
    public long Z = 0;
    public float a0 = -1.0f;
    public boolean b0 = false;
    public Runnable c0 = null;
    public final ArrayList e0 = new ArrayList();

    public final void a(int i) {
        int M = cn.q.x - cn.M(24.0f);
        ViewGroup viewGroup = this.s;
        if (viewGroup != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
            if (layoutParams.width != M) {
                layoutParams.width = M;
                this.s.setLayoutParams(layoutParams);
            }
            this.s.setTranslationX((-M) + i);
        }
        LinearLayout linearLayout = this.y;
        if (linearLayout != null) {
            linearLayout.setTranslationX((-M) + i);
        }
        ViewGroup viewGroup2 = this.r;
        if (viewGroup2 != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) viewGroup2.getLayoutParams();
            if (layoutParams2.width != M) {
                layoutParams2.width = M;
                this.r.setLayoutParams(layoutParams2);
            }
            this.r.setTranslationX(i);
        }
        LinearLayout linearLayout2 = this.x;
        if (linearLayout2 != null) {
            linearLayout2.setTranslationX(i);
        }
        ViewGroup viewGroup3 = this.w;
        if (viewGroup3 != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) viewGroup3.getLayoutParams();
            if (layoutParams3.width != M) {
                layoutParams3.width = M;
                this.w.setLayoutParams(layoutParams3);
            }
            this.w.setTranslationX(M + i);
        }
        LinearLayout linearLayout3 = this.H;
        if (linearLayout3 != null) {
            linearLayout3.setTranslationX(M + i);
        }
        this.n.invalidate();
    }

    public final void b() {
        TLRPC.User a2;
        fi7 fi7Var = this.U;
        if (fi7Var != null) {
            int i = fi7Var.K1;
            if (this.R != null) {
                TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(this.R.id));
                if (N0 != null) {
                    this.R = N0;
                    if (this.c != null) {
                        this.c.g(N0, new le0(this.R));
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.Q == null || (a2 = pq7.v1(i).a2(Long.valueOf(this.Q.id))) == null) {
                return;
            }
            this.Q = a2;
            if (this.c != null) {
                this.c.g(a2, new le0(0, this.Q));
            }
        }
    }

    public final boolean c() {
        if (this.Y && this.Z < System.currentTimeMillis() - 400) {
            this.Y = false;
            Runnable runnable = this.c0;
            if (runnable != null) {
                runnable.run();
                this.c0 = null;
            }
        }
        return this.Y;
    }

    public final void d() {
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.getViewTreeObserver().addOnPreDrawListener(new d09(this, (byte) 0));
        }
        if6 if6Var = this.n;
        if (if6Var != null) {
            if6Var.getViewTreeObserver().addOnPreDrawListener(new d09(this, (byte) 1));
        }
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        yz8 yz8Var;
        fi7 messageObject;
        yz8 yz8Var2;
        fi7 messageObject2;
        fi7 fi7Var;
        Integer valueOf = Integer.valueOf(j38.W4);
        if (i == j38.J2) {
            if (i2 == this.P) {
                i();
                finish();
                return;
            }
            return;
        }
        int i3 = 0;
        if (i == j38.m4) {
            if (this.d0) {
                return;
            }
            ArrayList arrayList = this.e0;
            arrayList.clear();
            for (int i4 = 0; i4 < 4; i4++) {
                if (hwc.h(i4).o()) {
                    arrayList.addAll(h58.n(i4).w);
                }
            }
            f();
            if (arrayList.isEmpty()) {
                return;
            }
            for (int i5 = 0; i5 < 3; i5++) {
                int i6 = (this.W - 1) + i5;
                if (arrayList.size() != 1 || (i6 >= 0 && i6 < arrayList.size())) {
                    if (i6 == -1) {
                        i6 = arrayList.size() - 1;
                    } else if (i6 == arrayList.size()) {
                        i6 = 0;
                    }
                    fi7Var = (fi7) arrayList.get(i6);
                } else {
                    fi7Var = null;
                }
                if (this.V[i5] != fi7Var) {
                    q(0);
                }
            }
            return;
        }
        if (i == 2) {
            if (this.U == null || i2 != this.P) {
                return;
            }
            int intValue = ((Integer) objArr[0]).intValue();
            int i7 = pq7.A5;
            if ((intValue & 1) != 0 || (intValue & 4) != 0 || (intValue & 16) != 0 || (intValue & 32) != 0) {
                r();
            }
            if ((intValue & 2) != 0 || (intValue & 8) != 0) {
                b();
            }
            if ((intValue & 64) != 0) {
                CharSequence F1 = pq7.v1(this.U.K1).F1(fi7.E0(this.U.k), 0L, false);
                CharSequence charSequence = this.T;
                if (charSequence != null) {
                    if (F1 != null && charSequence.equals(F1)) {
                        return;
                    }
                } else if (F1 == null) {
                    return;
                }
                r();
                return;
            }
            return;
        }
        if (i == j38.h2) {
            Integer num = (Integer) objArr[0];
            if6 if6Var = this.n;
            if (if6Var != null) {
                int childCount = if6Var.getChildCount();
                while (i3 < childCount) {
                    View childAt = this.n.getChildAt(i3);
                    if (((Integer) childAt.getTag()).intValue() == 3 && (messageObject2 = (yz8Var2 = (yz8) childAt.findViewWithTag(valueOf)).getMessageObject()) != null && messageObject2.K1 == i2 && messageObject2.i1() == num.intValue()) {
                        yz8Var2.t();
                        return;
                    }
                    i3++;
                }
                return;
            }
            return;
        }
        if (i == j38.g2) {
            Integer num2 = (Integer) objArr[0];
            if6 if6Var2 = this.n;
            if (if6Var2 != null) {
                int childCount2 = if6Var2.getChildCount();
                while (i3 < childCount2) {
                    View childAt2 = this.n.getChildAt(i3);
                    if (((Integer) childAt2.getTag()).intValue() == 3 && (messageObject = (yz8Var = (yz8) childAt2.findViewWithTag(valueOf)).getMessageObject()) != null && messageObject.K1 == i2 && messageObject.i1() == num2.intValue()) {
                        yz8Var.u();
                        return;
                    }
                    i3++;
                }
                return;
            }
            return;
        }
        if (i != j38.r4) {
            if (i == j38.N && i2 == this.P) {
                r();
                return;
            }
            return;
        }
        if6 if6Var3 = this.n;
        if (if6Var3 != null) {
            int childCount3 = if6Var3.getChildCount();
            while (i3 < childCount3) {
                View childAt3 = this.n.getChildAt(i3);
                if (((Integer) childAt3.getTag()).intValue() == 1 && (textView = (TextView) childAt3.findViewWithTag(Integer.valueOf(j38.X4))) != null) {
                    textView.invalidate();
                }
                i3++;
            }
        }
    }

    public final LinearLayout e(int i, boolean z) {
        int i2;
        ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList;
        int i3 = i;
        ArrayList arrayList2 = this.e0;
        LinearLayout linearLayout = null;
        if (arrayList2.size() == 1 && (i3 < 0 || i3 >= arrayList2.size())) {
            return null;
        }
        int i4 = 0;
        if (i3 == -1) {
            i3 = arrayList2.size() - 1;
        } else if (i3 == arrayList2.size()) {
            i3 = 0;
        }
        fi7 fi7Var = (fi7) arrayList2.get(i3);
        TLRPC.Message message = fi7Var.k;
        TLRPC.ReplyMarkup replyMarkup = message.reply_markup;
        if (fi7.E0(message) == 777000 && (replyMarkup instanceof TLRPC.TL_replyInlineMarkup)) {
            ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList3 = ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows;
            int size = arrayList3.size();
            i2 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                TL_keyboard.KeyboardInlineButtonRow keyboardInlineButtonRow = arrayList3.get(i5);
                int size2 = keyboardInlineButtonRow.buttons.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    if (p1c.c(keyboardInlineButtonRow.buttons.get(i6), TL_keyboard.TL_inlineButtonTypeCallback.class)) {
                        i2++;
                    }
                }
            }
        } else {
            i2 = 0;
        }
        int i7 = fi7Var.K1;
        if (i2 > 0 && (replyMarkup instanceof TLRPC.TL_replyInlineMarkup)) {
            ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList4 = ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows;
            int size3 = arrayList4.size();
            LinearLayout linearLayout2 = null;
            int i8 = 0;
            while (i8 < size3) {
                TL_keyboard.KeyboardInlineButtonRow keyboardInlineButtonRow2 = arrayList4.get(i8);
                int size4 = keyboardInlineButtonRow2.buttons.size();
                int i9 = i4;
                while (i9 < size4) {
                    TL_keyboard.KeyboardInlineButton keyboardInlineButton = keyboardInlineButtonRow2.buttons.get(i9);
                    if (p1c.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class)) {
                        if (linearLayout2 == null) {
                            linearLayout2 = new LinearLayout(this);
                            linearLayout2.setOrientation(i4);
                            arrayList = arrayList4;
                            n9c.h(l8c.X5, null, linearLayout2);
                            linearLayout2.setWeightSum(100.0f);
                            linearLayout2.setTag("b");
                            linearLayout2.setOnTouchListener(new x72((byte) 17));
                        } else {
                            arrayList = arrayList4;
                        }
                        TextView textView = new TextView(this);
                        textView.setTextSize(1, 16.0f);
                        n9c.X(textView, l8c.h6, null);
                        textView.setTypeface(cn.o());
                        textView.setText(keyboardInlineButton.text.toUpperCase());
                        textView.setTag(keyboardInlineButton);
                        textView.setGravity(17);
                        textView.setBackgroundDrawable(l8c.L0(true));
                        linearLayout2.addView(textView, mgf.l(100.0f / i2, -1, -1));
                        textView.setOnClickListener(new v0(i7, fi7Var));
                    } else {
                        arrayList = arrayList4;
                    }
                    i9++;
                    arrayList4 = arrayList;
                    i4 = 0;
                }
                i8++;
                i4 = 0;
            }
            linearLayout = linearLayout2;
        }
        if (linearLayout != null) {
            int M = cn.q.x - cn.M(24.0f);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(12);
            if (z) {
                int i10 = this.W;
                if (i3 == i10) {
                    linearLayout.setTranslationX(0.0f);
                } else if (i3 == i10 - 1) {
                    linearLayout.setTranslationX(-M);
                } else if (i3 == i10 + 1) {
                    linearLayout.setTranslationX(M);
                }
            }
            this.I.addView(linearLayout, layoutParams);
        }
        return linearLayout;
    }

    public final void f() {
        ArrayList arrayList = this.e0;
        if (arrayList.isEmpty()) {
            i();
            finish();
            return;
        }
        if ((this.W != 0 || this.b.O0() || this.b0) && this.U != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                fi7 fi7Var = (fi7) arrayList.get(i);
                if (fi7Var.K1 == this.U.K1 && fi7.E0(fi7Var.k) == fi7.E0(this.U.k) && fi7Var.i1() == this.U.i1()) {
                    this.W = i;
                    if (this.b0) {
                        if (i == arrayList.size() - 1) {
                            l(3);
                        } else if (this.W == 1) {
                            l(4);
                        }
                    }
                    this.h.setText(String.format("%d/%d", Integer.valueOf(this.W + 1), Integer.valueOf(arrayList.size())));
                }
            }
        }
        this.W = 0;
        this.U = (fi7) arrayList.get(0);
        q(0);
        this.h.setText(String.format("%d/%d", Integer.valueOf(this.W + 1), Integer.valueOf(arrayList.size())));
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x016d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ViewGroup g(int i, boolean z) {
        int i2;
        ViewGroup viewGroup;
        float f;
        fi7 fi7Var;
        boolean z2;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        ViewGroup viewGroup4;
        yz8 yz8Var;
        int i3 = i;
        Integer valueOf = Integer.valueOf(j38.X4);
        Integer valueOf2 = Integer.valueOf(j38.W4);
        Integer valueOf3 = Integer.valueOf(j38.i5);
        Integer valueOf4 = Integer.valueOf(j38.h5);
        ArrayList arrayList = this.e0;
        if (arrayList.size() == 1 && (i3 < 0 || i3 >= arrayList.size())) {
            return null;
        }
        final byte b = 0;
        if (i3 == -1) {
            i3 = arrayList.size() - 1;
        } else if (i3 == arrayList.size()) {
            i3 = 0;
        }
        fi7 fi7Var2 = (fi7) arrayList.get(i3);
        int i4 = fi7Var2.D;
        int i5 = fi7Var2.K1;
        if ((i4 == 1 || i4 == 4) && !fi7Var2.w4()) {
            ArrayList arrayList2 = this.K;
            if (arrayList2.size() > 0) {
                ViewGroup viewGroup5 = (ViewGroup) arrayList2.get(0);
                arrayList2.remove(0);
                i2 = 2;
                viewGroup = viewGroup5;
            } else {
                FrameLayout frameLayout = new FrameLayout(this);
                FrameLayout frameLayout2 = new FrameLayout(this);
                i2 = 2;
                frameLayout2.setPadding(cn.M(10.0f), cn.M(10.0f), cn.M(10.0f), cn.M(10.0f));
                frameLayout2.setBackgroundDrawable(l8c.L0(false));
                frameLayout.addView(frameLayout2, mgf.c(-1.0f, -1));
                yg0 yg0Var = new yg0(this);
                yg0Var.setTag(valueOf4);
                frameLayout2.addView(yg0Var, mgf.c(-1.0f, -1));
                TextView textView = new TextView(this);
                n9c.X(textView, l8c.A6, null);
                textView.setTextSize(1, 16.0f);
                textView.setGravity(17);
                textView.setTag(valueOf3);
                frameLayout2.addView(textView, mgf.e(-1, -2, 17));
                frameLayout.setTag(2);
                frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: a09
                    public final /* synthetic */ PopupNotificationActivity b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = b;
                        PopupNotificationActivity popupNotificationActivity = this.b;
                        switch (b2) {
                            case 0:
                                int i6 = PopupNotificationActivity.f0;
                                popupNotificationActivity.k();
                                break;
                            case 1:
                                int i7 = PopupNotificationActivity.f0;
                                popupNotificationActivity.k();
                                break;
                            default:
                                int i8 = PopupNotificationActivity.f0;
                                popupNotificationActivity.k();
                                break;
                        }
                    }
                });
                viewGroup = frameLayout;
            }
            TextView textView2 = (TextView) viewGroup.findViewWithTag(valueOf3);
            yg0 yg0Var2 = (yg0) viewGroup.findViewWithTag(valueOf4);
            yg0Var2.setAspectFit(true);
            int i6 = fi7Var2.D;
            if (i6 == 1) {
                int i7 = 0;
                TLRPC.PhotoSize y = ok4.y(fi7Var2.p0, cn.b1(false), false, null, false);
                TLRPC.PhotoSize y2 = ok4.y(fi7Var2.p0, 100, false, null, false);
                if (y != null) {
                    if (fi7Var2.D == 1) {
                        ok4.I(hwc.w0);
                        if (!ok4.P(fi7Var2.k, false, true).exists()) {
                            z2 = false;
                            if (fi7Var2.A5()) {
                                if (z2 || ix3.q(i5).d(fi7Var2)) {
                                    f = 0.0f;
                                    yg0Var2.j(xz5.f(y, fi7Var2.n0), "100_100", xz5.f(y2, fi7Var2.n0), "100_100_b", y.size, fi7Var2);
                                } else if (y2 != null) {
                                    xz5 f2 = xz5.f(y2, fi7Var2.n0);
                                    f = 0.0f;
                                    yg0Var2.o(f2, "100_100_b", null, null, fi7Var2);
                                } else {
                                    f = 0.0f;
                                    fi7Var = fi7Var2;
                                }
                                yg0Var2.setVisibility(0);
                                textView2.setVisibility(8);
                                viewGroup2 = viewGroup;
                            } else {
                                fi7Var = fi7Var2;
                                f = 0.0f;
                            }
                            i7 = 0;
                        }
                    }
                    z2 = true;
                    if (fi7Var2.A5()) {
                    }
                    i7 = 0;
                } else {
                    fi7Var = fi7Var2;
                    f = 0.0f;
                }
                yg0Var2.setVisibility(8);
                textView2.setVisibility(i7);
                textView2.setTextSize(i2, yxa.S0);
                textView2.setText(fi7Var.v);
                viewGroup2 = viewGroup;
            } else {
                f = 0.0f;
                viewGroup2 = viewGroup;
                if (i6 == 4) {
                    textView2.setVisibility(8);
                    textView2.setText(fi7Var2.v);
                    yg0Var2.setVisibility(0);
                    TLRPC.GeoPoint geoPoint = fi7Var2.k.media.geo;
                    double d = geoPoint.lat;
                    double d2 = geoPoint._long;
                    if (pq7.v1(i5).k3 == 2) {
                        int min = Math.min(2, (int) Math.ceil(cn.p));
                        int i8 = kld.i;
                        yg0Var2.o(xz5.p(kld.a(geoPoint.lat, geoPoint._long, geoPoint.access_hash, 100, 100, 15, min)), null, null, null, fi7Var2);
                        viewGroup2 = viewGroup;
                    } else {
                        yg0Var2.p(cn.f0(fi7Var2.K1, d, d2, 100, 100, true, 15, -1), null, null);
                        viewGroup2 = viewGroup;
                    }
                }
            }
        } else {
            f = 0.0f;
            if (fi7Var2.D == 2) {
                ArrayList arrayList3 = this.L;
                if (arrayList3.size() > 0) {
                    ViewGroup viewGroup6 = (ViewGroup) arrayList3.get(0);
                    arrayList3.remove(0);
                    yz8Var = (yz8) viewGroup6.findViewWithTag(valueOf2);
                    viewGroup4 = viewGroup6;
                } else {
                    FrameLayout frameLayout3 = new FrameLayout(this);
                    FrameLayout frameLayout4 = new FrameLayout(this);
                    frameLayout4.setPadding(cn.M(10.0f), cn.M(10.0f), cn.M(10.0f), cn.M(10.0f));
                    frameLayout4.setBackgroundDrawable(l8c.L0(false));
                    frameLayout3.addView(frameLayout4, mgf.c(-1.0f, -1));
                    FrameLayout frameLayout5 = new FrameLayout(this);
                    frameLayout4.addView(frameLayout5, mgf.d(-1, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
                    yz8 yz8Var2 = new yz8(this);
                    yz8Var2.e = false;
                    yz8Var2.y = (byte) 0;
                    yz8Var2.J = false;
                    yz8Var2.M = 0;
                    TextPaint textPaint = new TextPaint(1);
                    yz8Var2.n = textPaint;
                    textPaint.setTextSize(cn.M(16.0f));
                    yz8Var2.N = ix3.q(yz8Var2.h).k();
                    zga zgaVar = new zga(yz8Var2);
                    yz8Var2.r = zgaVar;
                    zgaVar.h = yz8Var2;
                    nd9 nd9Var = new nd9();
                    nd9Var.c = 0.0f;
                    nd9Var.f = cn.M(2.0f);
                    nd9Var.a = new Paint();
                    nd9Var.b = new Paint();
                    yz8Var2.s = nd9Var;
                    yz8Var2.setTag(valueOf2);
                    frameLayout5.addView(yz8Var2);
                    frameLayout3.setTag(3);
                    final byte b2 = 1;
                    frameLayout3.setOnClickListener(new View.OnClickListener(this) { // from class: a09
                        public final /* synthetic */ PopupNotificationActivity b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b22 = b2;
                            PopupNotificationActivity popupNotificationActivity = this.b;
                            switch (b22) {
                                case 0:
                                    int i62 = PopupNotificationActivity.f0;
                                    popupNotificationActivity.k();
                                    break;
                                case 1:
                                    int i72 = PopupNotificationActivity.f0;
                                    popupNotificationActivity.k();
                                    break;
                                default:
                                    int i82 = PopupNotificationActivity.f0;
                                    popupNotificationActivity.k();
                                    break;
                            }
                        }
                    });
                    viewGroup4 = frameLayout3;
                    yz8Var = yz8Var2;
                }
                yz8Var.setMessageObject(fi7Var2);
                viewGroup2 = viewGroup4;
                if (ix3.q(i5).d(fi7Var2)) {
                    viewGroup2 = viewGroup4;
                    if (yz8Var.y == 2) {
                        ok4.I(yz8Var.h).a0(yz8Var.f.I0(), yz8Var.f, 1, 0);
                        yz8Var.y = (byte) 3;
                        yz8Var.invalidate();
                        viewGroup2 = viewGroup4;
                    }
                }
            } else {
                ArrayList arrayList4 = this.J;
                if (arrayList4.size() > 0) {
                    ViewGroup viewGroup7 = (ViewGroup) arrayList4.get(0);
                    arrayList4.remove(0);
                    viewGroup3 = viewGroup7;
                } else {
                    FrameLayout frameLayout6 = new FrameLayout(this);
                    ScrollView scrollView = new ScrollView(this);
                    scrollView.setFillViewport(true);
                    frameLayout6.addView(scrollView, mgf.c(-1.0f, -1));
                    LinearLayout linearLayout = new LinearLayout(this);
                    linearLayout.setOrientation(0);
                    linearLayout.setBackgroundDrawable(l8c.L0(false));
                    scrollView.addView(linearLayout, mgf.x(-1, -2, 1));
                    linearLayout.setPadding(cn.M(10.0f), cn.M(10.0f), cn.M(10.0f), cn.M(10.0f));
                    final byte b3 = 2;
                    linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: a09
                        public final /* synthetic */ PopupNotificationActivity b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b22 = b3;
                            PopupNotificationActivity popupNotificationActivity = this.b;
                            switch (b22) {
                                case 0:
                                    int i62 = PopupNotificationActivity.f0;
                                    popupNotificationActivity.k();
                                    break;
                                case 1:
                                    int i72 = PopupNotificationActivity.f0;
                                    popupNotificationActivity.k();
                                    break;
                                default:
                                    int i82 = PopupNotificationActivity.f0;
                                    popupNotificationActivity.k();
                                    break;
                            }
                        }
                    });
                    TextView textView3 = new TextView(this);
                    textView3.setTextSize(1, 16.0f);
                    textView3.setTag(valueOf);
                    int i9 = l8c.A6;
                    n9c.X(textView3, i9, null);
                    n9c.G(textView3, i9, null);
                    textView3.setGravity(17);
                    linearLayout.addView(textView3, mgf.r(-1, -2, 17));
                    frameLayout6.setTag(1);
                    viewGroup3 = frameLayout6;
                }
                TextView textView4 = (TextView) viewGroup3.findViewWithTag(valueOf);
                textView4.setTextSize(2, yxa.S0);
                textView4.setText(fi7Var2.v);
                viewGroup2 = viewGroup3;
            }
        }
        if (viewGroup2.getParent() == null) {
            this.n.addView(viewGroup2);
        }
        viewGroup2.setVisibility(0);
        if (z) {
            int M = cn.q.x - cn.M(24.0f);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup2.getLayoutParams();
            layoutParams.gravity = 51;
            layoutParams.height = -1;
            layoutParams.width = M;
            int i10 = this.W;
            if (i3 == i10) {
                viewGroup2.setTranslationX(f);
            } else if (i3 == i10 - 1) {
                viewGroup2.setTranslationX(-M);
            } else if (i3 == i10 + 1) {
                viewGroup2.setTranslationX(M);
            }
            viewGroup2.setLayoutParams(layoutParams);
            viewGroup2.invalidate();
        }
        return viewGroup2;
    }

    public final void h(Intent intent) {
        this.d0 = intent != null && intent.getBooleanExtra("force", false);
        this.e0.clear();
        if (this.d0) {
            int i = hwc.w0;
            if (intent != null) {
                i = intent.getIntExtra("currentAccount", i);
            }
            if (!hwc.q(i)) {
                return;
            } else {
                this.e0.addAll(h58.n(i).x);
            }
        } else {
            for (int i2 = 0; i2 < 4; i2++) {
                if (hwc.h(i2).o()) {
                    this.e0.addAll(h58.n(i2).w);
                }
            }
        }
        if (((KeyguardManager) getSystemService("keyguard")).inKeyguardRestrictedInputMode() || !org.telegram.messenger.a.w) {
            getWindow().addFlags(2623490);
        } else {
            getWindow().addFlags(2623488);
            getWindow().clearFlags(2);
        }
        if (this.U == null) {
            this.W = 0;
        }
        f();
    }

    public final void i() {
        if (this.S) {
            return;
        }
        this.S = true;
        if (this.d0) {
            this.e0.clear();
        }
        for (int i = 0; i < 4; i++) {
            j38.f(i).n(this, j38.J2);
            j38.f(i).n(this, 2);
            j38.f(i).n(this, j38.g2);
            j38.f(i).n(this, j38.h2);
            j38.f(i).n(this, j38.N);
        }
        j38.e().n(this, j38.m4);
        j38.e().n(this, j38.r4);
        ChatActivityEnterView chatActivityEnterView = this.b;
        if (chatActivityEnterView != null) {
            chatActivityEnterView.m1();
        }
        if (this.X.isHeld()) {
            this.X.release();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x007e, code lost:
    
        if (r13.getAction() != 3) goto L90;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j(MotionEvent motionEvent) {
        char c;
        float translationX;
        ViewGroup viewGroup;
        LinearLayout linearLayout;
        ViewGroup viewGroup2;
        LinearLayout linearLayout2;
        if (c()) {
            return false;
        }
        final byte b = 2;
        final byte b2 = 1;
        if (motionEvent != null) {
            if (motionEvent.getAction() == 0) {
                this.a0 = motionEvent.getX();
            } else if (motionEvent.getAction() == 2) {
                float x = motionEvent.getX();
                float f = this.a0;
                int i = (int) (x - f);
                byte b3 = i;
                if (f != -1.0f) {
                    b3 = i;
                    if (!this.b0) {
                        int abs = Math.abs(i);
                        b3 = i;
                        if (abs > cn.M(10.0f)) {
                            this.b0 = true;
                            this.a0 = x;
                            cn.h2(this);
                            VelocityTracker velocityTracker = this.M;
                            if (velocityTracker == null) {
                                this.M = VelocityTracker.obtain();
                            } else {
                                velocityTracker.clear();
                            }
                            b3 = 0;
                        }
                    }
                }
                if (this.b0) {
                    byte b4 = b3;
                    b4 = b3;
                    if (this.s == null && b3 > 0) {
                        b4 = 0;
                    }
                    r1 = (this.w != null || b4 >= 0) ? b4 : (byte) 0;
                    VelocityTracker velocityTracker2 = this.M;
                    if (velocityTracker2 != null) {
                        velocityTracker2.addMovement(motionEvent);
                    }
                    a(r1);
                }
            } else if (motionEvent.getAction() != 1) {
            }
            return this.b0;
        }
        if (motionEvent == null || !this.b0) {
            a(0);
        } else {
            int x2 = (int) (motionEvent.getX() - this.a0);
            int M = cn.q.x - cn.M(24.0f);
            VelocityTracker velocityTracker3 = this.M;
            if (velocityTracker3 != null) {
                velocityTracker3.computeCurrentVelocity(1000);
                if (this.M.getXVelocity() >= 3500.0f) {
                    c = 1;
                } else if (this.M.getXVelocity() <= -3500.0f) {
                    c = 2;
                }
                if ((c != 1 || x2 > M / 3) && this.s != null) {
                    translationX = M - this.r.getTranslationX();
                    viewGroup = this.s;
                    linearLayout = this.y;
                    this.c0 = new Runnable(this) { // from class: zz8
                        public final /* synthetic */ PopupNotificationActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int size;
                            byte b5 = r2;
                            PopupNotificationActivity popupNotificationActivity = this.b;
                            switch (b5) {
                                case 0:
                                    int i2 = PopupNotificationActivity.f0;
                                    popupNotificationActivity.Y = false;
                                    ArrayList arrayList = popupNotificationActivity.e0;
                                    if (arrayList.size() > 1) {
                                        int i3 = popupNotificationActivity.W;
                                        if (i3 > 0) {
                                            size = i3 - 1;
                                            popupNotificationActivity.W = size;
                                        } else {
                                            size = arrayList.size() - 1;
                                            popupNotificationActivity.W = size;
                                        }
                                        popupNotificationActivity.U = (fi7) arrayList.get(size);
                                        popupNotificationActivity.q(1);
                                        popupNotificationActivity.h.setText(String.format("%d/%d", Integer.valueOf(popupNotificationActivity.W + 1), Integer.valueOf(arrayList.size())));
                                    }
                                    cn.O3(popupNotificationActivity);
                                    break;
                                case 1:
                                    int i4 = PopupNotificationActivity.f0;
                                    popupNotificationActivity.Y = false;
                                    popupNotificationActivity.p();
                                    cn.O3(popupNotificationActivity);
                                    break;
                                default:
                                    int i5 = PopupNotificationActivity.f0;
                                    popupNotificationActivity.Y = false;
                                    popupNotificationActivity.a(0);
                                    cn.O3(popupNotificationActivity);
                                    break;
                            }
                        }
                    };
                } else if ((c == 2 || x2 < (-M) / 3) && this.w != null) {
                    translationX = (-M) - this.r.getTranslationX();
                    viewGroup = this.w;
                    linearLayout = this.H;
                    this.c0 = new Runnable(this) { // from class: zz8
                        public final /* synthetic */ PopupNotificationActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int size;
                            byte b5 = b2;
                            PopupNotificationActivity popupNotificationActivity = this.b;
                            switch (b5) {
                                case 0:
                                    int i2 = PopupNotificationActivity.f0;
                                    popupNotificationActivity.Y = false;
                                    ArrayList arrayList = popupNotificationActivity.e0;
                                    if (arrayList.size() > 1) {
                                        int i3 = popupNotificationActivity.W;
                                        if (i3 > 0) {
                                            size = i3 - 1;
                                            popupNotificationActivity.W = size;
                                        } else {
                                            size = arrayList.size() - 1;
                                            popupNotificationActivity.W = size;
                                        }
                                        popupNotificationActivity.U = (fi7) arrayList.get(size);
                                        popupNotificationActivity.q(1);
                                        popupNotificationActivity.h.setText(String.format("%d/%d", Integer.valueOf(popupNotificationActivity.W + 1), Integer.valueOf(arrayList.size())));
                                    }
                                    cn.O3(popupNotificationActivity);
                                    break;
                                case 1:
                                    int i4 = PopupNotificationActivity.f0;
                                    popupNotificationActivity.Y = false;
                                    popupNotificationActivity.p();
                                    cn.O3(popupNotificationActivity);
                                    break;
                                default:
                                    int i5 = PopupNotificationActivity.f0;
                                    popupNotificationActivity.Y = false;
                                    popupNotificationActivity.a(0);
                                    cn.O3(popupNotificationActivity);
                                    break;
                            }
                        }
                    };
                } else if (this.r.getTranslationX() != 0.0f) {
                    float f2 = -this.r.getTranslationX();
                    if (x2 > 0) {
                        viewGroup2 = this.s;
                        linearLayout2 = this.y;
                    } else {
                        viewGroup2 = this.w;
                        linearLayout2 = this.H;
                    }
                    this.c0 = new Runnable(this) { // from class: zz8
                        public final /* synthetic */ PopupNotificationActivity b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int size;
                            byte b5 = b;
                            PopupNotificationActivity popupNotificationActivity = this.b;
                            switch (b5) {
                                case 0:
                                    int i2 = PopupNotificationActivity.f0;
                                    popupNotificationActivity.Y = false;
                                    ArrayList arrayList = popupNotificationActivity.e0;
                                    if (arrayList.size() > 1) {
                                        int i3 = popupNotificationActivity.W;
                                        if (i3 > 0) {
                                            size = i3 - 1;
                                            popupNotificationActivity.W = size;
                                        } else {
                                            size = arrayList.size() - 1;
                                            popupNotificationActivity.W = size;
                                        }
                                        popupNotificationActivity.U = (fi7) arrayList.get(size);
                                        popupNotificationActivity.q(1);
                                        popupNotificationActivity.h.setText(String.format("%d/%d", Integer.valueOf(popupNotificationActivity.W + 1), Integer.valueOf(arrayList.size())));
                                    }
                                    cn.O3(popupNotificationActivity);
                                    break;
                                case 1:
                                    int i4 = PopupNotificationActivity.f0;
                                    popupNotificationActivity.Y = false;
                                    popupNotificationActivity.p();
                                    cn.O3(popupNotificationActivity);
                                    break;
                                default:
                                    int i5 = PopupNotificationActivity.f0;
                                    popupNotificationActivity.Y = false;
                                    popupNotificationActivity.a(0);
                                    cn.O3(popupNotificationActivity);
                                    break;
                            }
                        }
                    };
                    viewGroup = viewGroup2;
                    translationX = f2;
                    linearLayout = linearLayout2;
                } else {
                    viewGroup = null;
                    linearLayout = null;
                    translationX = 0.0f;
                }
                if (translationX != 0.0f) {
                    int abs2 = (int) (Math.abs(translationX / M) * 200.0f);
                    ArrayList arrayList = new ArrayList();
                    ViewGroup viewGroup3 = this.r;
                    arrayList.add(ObjectAnimator.ofFloat(viewGroup3, "translationX", viewGroup3.getTranslationX() + translationX));
                    LinearLayout linearLayout3 = this.x;
                    if (linearLayout3 != null) {
                        arrayList.add(ObjectAnimator.ofFloat(linearLayout3, "translationX", linearLayout3.getTranslationX() + translationX));
                    }
                    if (viewGroup != null) {
                        arrayList.add(ObjectAnimator.ofFloat(viewGroup, "translationX", viewGroup.getTranslationX() + translationX));
                    }
                    if (linearLayout != null) {
                        arrayList.add(ObjectAnimator.ofFloat(linearLayout, "translationX", linearLayout.getTranslationX() + translationX));
                    }
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(arrayList);
                    animatorSet.setDuration(abs2);
                    animatorSet.addListener(new o58(this, (byte) 25));
                    animatorSet.start();
                    this.Y = true;
                    this.Z = System.currentTimeMillis();
                }
            }
            c = 0;
            if (c != 1) {
            }
            translationX = M - this.r.getTranslationX();
            viewGroup = this.s;
            linearLayout = this.y;
            this.c0 = new Runnable(this) { // from class: zz8
                public final /* synthetic */ PopupNotificationActivity b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int size;
                    byte b5 = r2;
                    PopupNotificationActivity popupNotificationActivity = this.b;
                    switch (b5) {
                        case 0:
                            int i2 = PopupNotificationActivity.f0;
                            popupNotificationActivity.Y = false;
                            ArrayList arrayList2 = popupNotificationActivity.e0;
                            if (arrayList2.size() > 1) {
                                int i3 = popupNotificationActivity.W;
                                if (i3 > 0) {
                                    size = i3 - 1;
                                    popupNotificationActivity.W = size;
                                } else {
                                    size = arrayList2.size() - 1;
                                    popupNotificationActivity.W = size;
                                }
                                popupNotificationActivity.U = (fi7) arrayList2.get(size);
                                popupNotificationActivity.q(1);
                                popupNotificationActivity.h.setText(String.format("%d/%d", Integer.valueOf(popupNotificationActivity.W + 1), Integer.valueOf(arrayList2.size())));
                            }
                            cn.O3(popupNotificationActivity);
                            break;
                        case 1:
                            int i4 = PopupNotificationActivity.f0;
                            popupNotificationActivity.Y = false;
                            popupNotificationActivity.p();
                            cn.O3(popupNotificationActivity);
                            break;
                        default:
                            int i5 = PopupNotificationActivity.f0;
                            popupNotificationActivity.Y = false;
                            popupNotificationActivity.a(0);
                            cn.O3(popupNotificationActivity);
                            break;
                    }
                }
            };
            if (translationX != 0.0f) {
            }
        }
        VelocityTracker velocityTracker4 = this.M;
        if (velocityTracker4 != null) {
            velocityTracker4.recycle();
            this.M = null;
        }
        this.b0 = false;
        this.a0 = -1.0f;
        return this.b0;
    }

    public final void k() {
        if (this.U == null) {
            return;
        }
        Intent intent = new Intent(org.telegram.messenger.a.b, (Class<?>) LaunchActivity.class);
        long E0 = fi7.E0(this.U.k);
        if (km3.B(E0)) {
            intent.putExtra("encId", (int) (E0 & 4294967295L));
        } else if (km3.D(E0)) {
            intent.putExtra("userId", E0);
        } else if (km3.y(E0)) {
            intent.putExtra("chatId", -E0);
        }
        intent.putExtra("currentAccount", this.U.K1);
        intent.setAction("com.tmessages.openchat" + Math.random() + ConnectionsManager.DEFAULT_DATACENTER_ID);
        intent.setFlags(32768);
        startActivity(intent);
        i();
        finish();
    }

    public final void l(int i) {
        fi7 fi7Var;
        int M = cn.q.x - cn.M(24.0f);
        if (i == 0) {
            n(this.r);
            n(this.s);
            n(this.w);
            m(this.x);
            m(this.y);
            m(this.H);
            int i2 = this.W - 1;
            while (true) {
                int i3 = this.W;
                if (i2 >= i3 + 2) {
                    break;
                }
                if (i2 == i3 - 1) {
                    this.s = g(i2, true);
                    this.y = e(i2, true);
                } else if (i2 == i3) {
                    this.r = g(i2, true);
                    this.x = e(i2, true);
                } else if (i2 == i3 + 1) {
                    this.w = g(i2, true);
                    this.H = e(i2, true);
                }
                i2++;
            }
        } else if (i == 1) {
            n(this.w);
            m(this.H);
            this.w = this.r;
            this.r = this.s;
            this.s = g(this.W - 1, true);
            this.H = this.x;
            this.x = this.y;
            this.y = e(this.W - 1, true);
        } else if (i == 2) {
            n(this.s);
            m(this.y);
            this.s = this.r;
            this.r = this.w;
            this.w = g(this.W + 1, true);
            this.y = this.x;
            this.x = this.H;
            this.H = e(this.W + 1, true);
        } else if (i == 3) {
            ViewGroup viewGroup = this.w;
            if (viewGroup != null) {
                float translationX = viewGroup.getTranslationX();
                n(this.w);
                ViewGroup g = g(this.W + 1, false);
                this.w = g;
                if (g != null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) g.getLayoutParams();
                    layoutParams.width = M;
                    this.w.setLayoutParams(layoutParams);
                    this.w.setTranslationX(translationX);
                    this.w.invalidate();
                }
            }
            LinearLayout linearLayout = this.H;
            if (linearLayout != null) {
                float translationX2 = linearLayout.getTranslationX();
                m(this.H);
                LinearLayout e = e(this.W + 1, false);
                this.H = e;
                if (e != null) {
                    e.setTranslationX(translationX2);
                }
            }
        } else if (i == 4) {
            ViewGroup viewGroup2 = this.s;
            if (viewGroup2 != null) {
                float translationX3 = viewGroup2.getTranslationX();
                n(this.s);
                ViewGroup g2 = g(0, false);
                this.s = g2;
                if (g2 != null) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) g2.getLayoutParams();
                    layoutParams2.width = M;
                    this.s.setLayoutParams(layoutParams2);
                    this.s.setTranslationX(translationX3);
                    this.s.invalidate();
                }
            }
            LinearLayout linearLayout2 = this.y;
            if (linearLayout2 != null) {
                float translationX4 = linearLayout2.getTranslationX();
                m(this.y);
                LinearLayout e2 = e(0, false);
                this.y = e2;
                if (e2 != null) {
                    e2.setTranslationX(translationX4);
                }
            }
        }
        for (int i4 = 0; i4 < 3; i4++) {
            int i5 = (this.W - 1) + i4;
            ArrayList arrayList = this.e0;
            if (arrayList.size() != 1 || (i5 >= 0 && i5 < arrayList.size())) {
                if (i5 == -1) {
                    i5 = arrayList.size() - 1;
                } else if (i5 == arrayList.size()) {
                    i5 = 0;
                }
                fi7Var = (fi7) arrayList.get(i5);
            } else {
                fi7Var = null;
            }
            this.V[i4] = fi7Var;
        }
    }

    public final void m(LinearLayout linearLayout) {
        if (linearLayout == null) {
            return;
        }
        this.I.removeView(linearLayout);
    }

    public final void n(ViewGroup viewGroup) {
        if (viewGroup != null) {
            int intValue = ((Integer) viewGroup.getTag()).intValue();
            viewGroup.setVisibility(8);
            if (intValue == 1) {
                this.J.add(viewGroup);
            } else if (intValue == 2) {
                this.K.add(viewGroup);
            } else if (intValue == 3) {
                this.L.add(viewGroup);
            }
        }
    }

    public final void o(boolean z) {
        if (this.a != null) {
            int i = 0;
            slb[] slbVarArr = this.N;
            if (!z) {
                this.e.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                this.e.setCompoundDrawablePadding(0);
                while (i < slbVarArr.length) {
                    slbVarArr[i].e();
                    i++;
                }
                return;
            }
            try {
                Integer G1 = pq7.v1(this.U.K1).G1(fi7.E0(this.U.k), 0L);
                this.e.setCompoundDrawablesWithIntrinsicBounds(slbVarArr[G1.intValue()], (Drawable) null, (Drawable) null, (Drawable) null);
                this.e.setCompoundDrawablePadding(cn.M(4.0f));
                while (i < slbVarArr.length) {
                    if (i == G1.intValue()) {
                        slbVarArr[i].d();
                    } else {
                        slbVarArr[i].e();
                    }
                    i++;
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        if (this.b.Z0()) {
            this.b.Q0(true);
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        cn.v(this, configuration);
        cn.v3(getWindow());
        d();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        l8c.Q(this);
        l8c.H(this, false);
        Typeface typeface = cn.a;
        for (int i = 0; i < 4; i++) {
            j38.f(i).b(this, j38.J2);
            j38.f(i).b(this, 2);
            j38.f(i).b(this, j38.g2);
            j38.f(i).b(this, j38.h2);
            j38.f(i).b(this, j38.N);
        }
        j38.e().b(this, j38.m4);
        j38.e().b(this, j38.r4);
        this.O = ConnectionsManager.generateClassGuid();
        this.N[0] = new ftc(false);
        this.N[1] = new xl2(false);
        this.N[2] = new sqa(false);
        this.N[3] = new qx8(null, false);
        this.N[4] = new q4a(false);
        ac1 ac1Var = new ac1((byte) 7, this, this);
        setContentView(ac1Var);
        ac1Var.setBackgroundColor(-1728053248);
        RelativeLayout relativeLayout = new RelativeLayout(this);
        ac1Var.addView(relativeLayout, mgf.c(-1.0f, -1));
        b09 b09Var = new b09(this, this);
        this.I = b09Var;
        n9c.h(l8c.X5, null, b09Var);
        relativeLayout.addView(this.I, mgf.v(12, -1.0f, 12, 240.0f, 13));
        ChatActivityEnterView chatActivityEnterView = this.b;
        if (chatActivityEnterView != null) {
            chatActivityEnterView.m1();
        }
        ChatActivityEnterView chatActivityEnterView2 = new ChatActivityEnterView(this, ac1Var, null, false, null);
        this.b = chatActivityEnterView2;
        chatActivityEnterView2.setId(1000);
        this.I.addView(this.b, mgf.v(0, -1.0f, 0, -2.0f, 12));
        this.b.setDelegate(new c09(this));
        if6 if6Var = new if6((byte) 12, this, this);
        this.n = if6Var;
        this.I.addView(if6Var, 0);
        org.telegram.ui.ActionBar.a aVar = new org.telegram.ui.ActionBar.a(this, null);
        this.a = aVar;
        aVar.setOccupyStatusBar(false);
        this.a.setBackButtonImage(R.drawable.ic_close_white);
        n9c.h(l8c.m8, null, this.a);
        n9c.l(this.a, 3, l8c.n8, null);
        n9c.l(this.a, 1, l8c.p8, null);
        this.I.addView(this.a);
        ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
        layoutParams.width = -1;
        this.a.setLayoutParams(layoutParams);
        t7 f = this.a.y().f(2, 0, cn.M(56.0f));
        TextView textView = new TextView(this);
        this.h = textView;
        int i2 = l8c.v8;
        n9c.X(textView, i2, null);
        this.h.setTextSize(1, 14.0f);
        this.h.setGravity(17);
        f.addView(this.h, mgf.c(-1.0f, 56));
        FrameLayout frameLayout = new FrameLayout(this);
        this.f = frameLayout;
        frameLayout.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
        this.a.addView(this.f);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
        layoutParams2.height = -1;
        layoutParams2.width = -2;
        layoutParams2.rightMargin = cn.M(48.0f);
        layoutParams2.leftMargin = cn.M(60.0f);
        layoutParams2.gravity = 51;
        this.f.setLayoutParams(layoutParams2);
        yg0 yg0Var = new yg0(this);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(21.0f));
        this.f.addView(this.c);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams3.width = cn.M(42.0f);
        layoutParams3.height = cn.M(42.0f);
        layoutParams3.topMargin = cn.M(3.0f);
        this.c.setLayoutParams(layoutParams3);
        TextView textView2 = new TextView(this);
        this.d = textView2;
        n9c.X(textView2, l8c.u8, null);
        this.d.setTextSize(1, 18.0f);
        this.d.setLines(1);
        this.d.setMaxLines(1);
        this.d.setSingleLine(true);
        TextView textView3 = this.d;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView3.setEllipsize(truncateAt);
        this.d.setGravity(3);
        this.d.setTypeface(cn.o());
        this.f.addView(this.d);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams4.width = -2;
        layoutParams4.height = -2;
        layoutParams4.leftMargin = cn.M(54.0f);
        layoutParams4.bottomMargin = cn.M(22.0f);
        layoutParams4.gravity = 80;
        this.d.setLayoutParams(layoutParams4);
        TextView textView4 = new TextView(this);
        this.e = textView4;
        n9c.X(textView4, i2, null);
        this.e.setTextSize(1, 14.0f);
        this.e.setLines(1);
        this.e.setMaxLines(1);
        this.e.setSingleLine(true);
        this.e.setEllipsize(truncateAt);
        this.e.setGravity(3);
        this.f.addView(this.e);
        FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.e.getLayoutParams();
        layoutParams5.width = -2;
        layoutParams5.height = -2;
        layoutParams5.leftMargin = cn.M(54.0f);
        layoutParams5.bottomMargin = cn.M(4.0f);
        layoutParams5.gravity = 80;
        this.e.setLayoutParams(layoutParams5);
        this.a.setActionBarMenuOnItemClick(new b56(this, (byte) 25));
        PowerManager.WakeLock newWakeLock = ((PowerManager) org.telegram.messenger.a.b.getSystemService("power")).newWakeLock(268435462, "screen");
        this.X = newWakeLock;
        newWakeLock.setReferenceCounted(false);
        h(getIntent());
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        i();
        MediaController x = MediaController.x();
        if (x.O0 == this.b) {
            x.O0 = null;
        }
        if (this.X.isHeld()) {
            this.X.release();
        }
        yg0 yg0Var = this.c;
        if (yg0Var != null) {
            yg0Var.setImageDrawable(null);
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        h(intent);
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        overridePendingTransition(0, 0);
        ChatActivityEnterView chatActivityEnterView = this.b;
        if (chatActivityEnterView != null) {
            chatActivityEnterView.Q0(false);
            this.b.setFieldFocused(false);
        }
        int i = this.P;
        if (i >= 0) {
            ConnectionsManager.getInstance(i).setAppPaused(true, false);
        }
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i != 3 || iArr[0] == 0) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        String M0 = xo6.M0(R.string.AppName, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131746873, null);
        alertDialog$Builder.g(xo6.M0(2131746862, null), new xc8(this, (byte) 17));
        alertDialog$Builder.j(xo6.M0(2131747393, null), null);
        alertDialog$Builder.o();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        MediaController x = MediaController.x();
        ChatActivityEnterView chatActivityEnterView = this.b;
        x.O0 = chatActivityEnterView;
        if (chatActivityEnterView != null) {
            chatActivityEnterView.setFieldFocused(true);
        }
        d();
        b();
        this.X.acquire(7000L);
    }

    public final void p() {
        int i;
        ArrayList arrayList = this.e0;
        if (arrayList.size() > 1) {
            if (this.W < arrayList.size() - 1) {
                i = this.W + 1;
                this.W = i;
            } else {
                this.W = 0;
                i = 0;
            }
            this.U = (fi7) arrayList.get(i);
            q(2);
            this.h.setText(String.format("%d/%d", Integer.valueOf(this.W + 1), Integer.valueOf(arrayList.size())));
        }
    }

    public final void q(int i) {
        if (this.a == null) {
            return;
        }
        int i2 = this.P;
        if (i2 != this.U.K1) {
            if (i2 >= 0) {
                ConnectionsManager.getInstance(i2).setAppPaused(true, false);
            }
            int i3 = this.U.K1;
            this.P = i3;
            ConnectionsManager.getInstance(i3).setAppPaused(false, false);
        }
        this.R = null;
        this.Q = null;
        long E0 = fi7.E0(this.U.k);
        this.b.S1(this.U.K1, E0);
        if (km3.B(E0)) {
            this.Q = pq7.v1(this.U.K1).a2(Long.valueOf(pq7.v1(this.U.K1).b1(Integer.valueOf((int) (4294967295L & E0))).user_id));
        } else if (km3.D(E0)) {
            this.Q = pq7.v1(this.U.K1).a2(Long.valueOf(E0));
        } else if (km3.y(E0)) {
            this.R = pq7.v1(this.U.K1).N0(Long.valueOf(-E0));
            if (this.U.B3()) {
                this.Q = pq7.v1(this.U.K1).a2(Long.valueOf(this.U.k.from_id.user_id));
            }
        }
        TLRPC.Chat chat = this.R;
        if (chat != null) {
            this.d.setText(chat.title);
            TLRPC.User user = this.Q;
            TextView textView = this.e;
            if (user != null) {
                textView.setText(uwc.r(user));
            } else {
                textView.setText((CharSequence) null);
            }
            this.d.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.d.setCompoundDrawablePadding(0);
        } else {
            TLRPC.User user2 = this.Q;
            if (user2 != null) {
                this.d.setText(uwc.r(user2));
                boolean B = km3.B(E0);
                TextView textView2 = this.d;
                if (B) {
                    textView2.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_lock_white, 0, 0, 0);
                    this.d.setCompoundDrawablePadding(cn.M(4.0f));
                } else {
                    textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                    this.d.setCompoundDrawablePadding(0);
                }
            }
        }
        l(i);
        r();
        b();
        a(0);
    }

    public final void r() {
        fi7 fi7Var;
        TLRPC.User user;
        if (this.a == null || (fi7Var = this.U) == null || this.R != null || (user = this.Q) == null) {
            return;
        }
        long j = user.id / 1000;
        if (j == 777 || j == 333 || j03.r(fi7Var.K1).j0.get(Long.valueOf(this.Q.id)) != null || (j03.r(this.U.K1).j0.size() == 0 && j03.r(this.U.K1).y())) {
            this.d.setText(uwc.r(this.Q));
        } else {
            String str = this.Q.phone;
            if (str == null || str.length() == 0) {
                this.d.setText(uwc.r(this.Q));
            } else {
                this.d.setText(ao8.g().f("+" + this.Q.phone));
            }
        }
        TLRPC.User user2 = this.Q;
        if (user2 != null) {
            long j2 = user2.id;
            if (j2 == 489000) {
                this.e.setText(xo6.M0(2131743062, null));
                return;
            } else if (j2 == 777000) {
                this.e.setText(xo6.M0(2131745114, null));
                return;
            }
        }
        CharSequence F1 = pq7.v1(this.U.K1).F1(fi7.E0(this.U.k), 0L, false);
        if (F1 != null && F1.length() != 0) {
            this.T = F1;
            this.e.setText(F1);
            o(true);
        } else {
            this.T = null;
            o(false);
            TLRPC.User a2 = pq7.v1(this.U.K1).a2(Long.valueOf(this.Q.id));
            if (a2 != null) {
                this.Q = a2;
            }
            this.e.setText(xo6.d0(this.U.K1, this.Q, null, null));
        }
    }
}
