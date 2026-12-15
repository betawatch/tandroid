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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class PopupNotificationActivity extends Activity implements qv7 {
    public static final /* synthetic */ int c0 = 0;
    public LinearLayout E;
    public xr8 F;
    public int L;
    public TLRPC.User N;
    public TLRPC.Chat O;
    public CharSequence Q;
    public org.telegram.ui.ActionBar.a a;
    public boolean a0;
    public ChatActivityEnterView b;
    public mf0 c;
    public TextView d;
    public TextView e;
    public FrameLayout f;
    public TextView h;
    public v86 n;
    public ViewGroup r;
    public ViewGroup s;
    public ViewGroup w;
    public LinearLayout x;
    public LinearLayout y;
    public final ArrayList G = new ArrayList();
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public VelocityTracker J = null;
    public final ccb[] K = new ccb[5];
    public int M = -1;
    public boolean P = false;
    public db7 R = null;
    public final db7[] S = new db7[3];
    public int T = 0;
    public PowerManager.WakeLock U = null;
    public boolean V = false;
    public long W = 0;
    public float X = -1.0f;
    public boolean Y = false;
    public Runnable Z = null;
    public final ArrayList b0 = new ArrayList();

    public final void a(int i) {
        int M = bm.q.x - bm.M(24.0f);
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
        LinearLayout linearLayout3 = this.E;
        if (linearLayout3 != null) {
            linearLayout3.setTranslationX(M + i);
        }
        this.n.invalidate();
    }

    public final void b() {
        TLRPC.User X1;
        db7 db7Var = this.R;
        if (db7Var != null) {
            int i = db7Var.K1;
            if (this.O != null) {
                TLRPC.Chat M0 = oj7.s1(i).M0(Long.valueOf(this.O.id));
                if (M0 != null) {
                    this.O = M0;
                    if (this.c != null) {
                        this.c.g(M0, new ad0(this.O));
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.N == null || (X1 = oj7.s1(i).X1(Long.valueOf(this.N.id))) == null) {
                return;
            }
            this.N = X1;
            if (this.c != null) {
                this.c.g(X1, new ad0(0, this.N));
            }
        }
    }

    public final boolean c() {
        if (this.V && this.W < System.currentTimeMillis() - 400) {
            this.V = false;
            Runnable runnable = this.Z;
            if (runnable != null) {
                runnable.run();
                this.Z = null;
            }
        }
        return this.V;
    }

    public final void d() {
        FrameLayout frameLayout = this.f;
        if (frameLayout != null) {
            frameLayout.getViewTreeObserver().addOnPreDrawListener(new zr8(this, (byte) 0));
        }
        v86 v86Var = this.n;
        if (v86Var != null) {
            v86Var.getViewTreeObserver().addOnPreDrawListener(new zr8(this, (byte) 1));
        }
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TextView textView;
        ur8 ur8Var;
        db7 messageObject;
        ur8 ur8Var2;
        db7 messageObject2;
        db7 db7Var;
        Integer valueOf = Integer.valueOf(uv7.W4);
        if (i == uv7.J2) {
            if (i2 == this.M) {
                i();
                finish();
                return;
            }
            return;
        }
        int i3 = 0;
        if (i == uv7.i4) {
            if (this.a0) {
                return;
            }
            ArrayList arrayList = this.b0;
            arrayList.clear();
            for (int i4 = 0; i4 < 4; i4++) {
                if (ilc.h(i4).o()) {
                    arrayList.addAll(sx7.n(i4).w);
                }
            }
            f();
            if (arrayList.isEmpty()) {
                return;
            }
            for (int i5 = 0; i5 < 3; i5++) {
                int i6 = (this.T - 1) + i5;
                if (arrayList.size() != 1 || (i6 >= 0 && i6 < arrayList.size())) {
                    if (i6 == -1) {
                        i6 = arrayList.size() - 1;
                    } else if (i6 == arrayList.size()) {
                        i6 = 0;
                    }
                    db7Var = (db7) arrayList.get(i6);
                } else {
                    db7Var = null;
                }
                if (this.S[i5] != db7Var) {
                    q(0);
                }
            }
            return;
        }
        if (i == 2) {
            if (this.R == null || i2 != this.M) {
                return;
            }
            int intValue = ((Integer) objArr[0]).intValue();
            int i7 = oj7.w5;
            if ((intValue & 1) != 0 || (intValue & 4) != 0 || (intValue & 16) != 0 || (intValue & 32) != 0) {
                r();
            }
            if ((intValue & 2) != 0 || (intValue & 8) != 0) {
                b();
            }
            if ((intValue & 64) != 0) {
                CharSequence C1 = oj7.s1(this.R.K1).C1(db7.B0(this.R.k), 0L, false);
                CharSequence charSequence = this.Q;
                if (charSequence != null) {
                    if (C1 != null && charSequence.equals(C1)) {
                        return;
                    }
                } else if (C1 == null) {
                    return;
                }
                r();
                return;
            }
            return;
        }
        if (i == uv7.h2) {
            Integer num = (Integer) objArr[0];
            v86 v86Var = this.n;
            if (v86Var != null) {
                int childCount = v86Var.getChildCount();
                while (i3 < childCount) {
                    View childAt = this.n.getChildAt(i3);
                    if (((Integer) childAt.getTag()).intValue() == 3 && (messageObject2 = (ur8Var2 = (ur8) childAt.findViewWithTag(valueOf)).getMessageObject()) != null && messageObject2.K1 == i2 && messageObject2.f1() == num.intValue()) {
                        ur8Var2.w();
                        return;
                    }
                    i3++;
                }
                return;
            }
            return;
        }
        if (i == uv7.g2) {
            Integer num2 = (Integer) objArr[0];
            v86 v86Var2 = this.n;
            if (v86Var2 != null) {
                int childCount2 = v86Var2.getChildCount();
                while (i3 < childCount2) {
                    View childAt2 = this.n.getChildAt(i3);
                    if (((Integer) childAt2.getTag()).intValue() == 3 && (messageObject = (ur8Var = (ur8) childAt2.findViewWithTag(valueOf)).getMessageObject()) != null && messageObject.K1 == i2 && messageObject.f1() == num2.intValue()) {
                        ur8Var.y();
                        return;
                    }
                    i3++;
                }
                return;
            }
            return;
        }
        if (i != uv7.n4) {
            if (i == uv7.N && i2 == this.M) {
                r();
                return;
            }
            return;
        }
        v86 v86Var3 = this.n;
        if (v86Var3 != null) {
            int childCount3 = v86Var3.getChildCount();
            while (i3 < childCount3) {
                View childAt3 = this.n.getChildAt(i3);
                if (((Integer) childAt3.getTag()).intValue() == 1 && (textView = (TextView) childAt3.findViewWithTag(Integer.valueOf(uv7.X4))) != null) {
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
        ArrayList arrayList2 = this.b0;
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
        db7 db7Var = (db7) arrayList2.get(i3);
        TLRPC.Message message = db7Var.k;
        TLRPC.ReplyMarkup replyMarkup = message.reply_markup;
        if (db7.B0(message) == 777000 && (replyMarkup instanceof TLRPC.TL_replyInlineMarkup)) {
            ArrayList<TL_keyboard.KeyboardInlineButtonRow> arrayList3 = ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows;
            int size = arrayList3.size();
            i2 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                TL_keyboard.KeyboardInlineButtonRow keyboardInlineButtonRow = arrayList3.get(i5);
                int size2 = keyboardInlineButtonRow.buttons.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    if (lrb.c(keyboardInlineButtonRow.buttons.get(i6), TL_keyboard.TL_inlineButtonTypeCallback.class)) {
                        i2++;
                    }
                }
            }
        } else {
            i2 = 0;
        }
        int i7 = db7Var.K1;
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
                    if (lrb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class)) {
                        if (linearLayout2 == null) {
                            linearLayout2 = new LinearLayout(this);
                            linearLayout2.setOrientation(i4);
                            arrayList = arrayList4;
                            izb.h(gyb.X5, null, linearLayout2);
                            linearLayout2.setWeightSum(100.0f);
                            linearLayout2.setTag("b");
                            linearLayout2.setOnTouchListener(new y52((byte) 17));
                        } else {
                            arrayList = arrayList4;
                        }
                        TextView textView = new TextView(this);
                        textView.setTextSize(1, 16.0f);
                        izb.X(textView, gyb.h6, null);
                        textView.setTypeface(bm.o());
                        textView.setText(keyboardInlineButton.text.toUpperCase());
                        textView.setTag(keyboardInlineButton);
                        textView.setGravity(17);
                        textView.setBackgroundDrawable(gyb.K0(true));
                        linearLayout2.addView(textView, l3f.l(100.0f / i2, -1, -1));
                        textView.setOnClickListener(new w0(i7, db7Var));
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
            int M = bm.q.x - bm.M(24.0f);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(12);
            if (z) {
                int i10 = this.T;
                if (i3 == i10) {
                    linearLayout.setTranslationX(0.0f);
                } else if (i3 == i10 - 1) {
                    linearLayout.setTranslationX(-M);
                } else if (i3 == i10 + 1) {
                    linearLayout.setTranslationX(M);
                }
            }
            this.F.addView(linearLayout, layoutParams);
        }
        return linearLayout;
    }

    public final void f() {
        ArrayList arrayList = this.b0;
        if (arrayList.isEmpty()) {
            i();
            finish();
            return;
        }
        if ((this.T != 0 || this.b.K0() || this.Y) && this.R != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                db7 db7Var = (db7) arrayList.get(i);
                if (db7Var.K1 == this.R.K1 && db7.B0(db7Var.k) == db7.B0(this.R.k) && db7Var.f1() == this.R.f1()) {
                    this.T = i;
                    if (this.Y) {
                        if (i == arrayList.size() - 1) {
                            l(3);
                        } else if (this.T == 1) {
                            l(4);
                        }
                    }
                    this.h.setText(String.format("%d/%d", Integer.valueOf(this.T + 1), Integer.valueOf(arrayList.size())));
                }
            }
        }
        this.T = 0;
        this.R = (db7) arrayList.get(0);
        q(0);
        this.h.setText(String.format("%d/%d", Integer.valueOf(this.T + 1), Integer.valueOf(arrayList.size())));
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
        db7 db7Var;
        boolean z2;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        ViewGroup viewGroup4;
        ur8 ur8Var;
        int i3 = i;
        Integer valueOf = Integer.valueOf(uv7.X4);
        Integer valueOf2 = Integer.valueOf(uv7.W4);
        Integer valueOf3 = Integer.valueOf(uv7.i5);
        Integer valueOf4 = Integer.valueOf(uv7.h5);
        ArrayList arrayList = this.b0;
        if (arrayList.size() == 1 && (i3 < 0 || i3 >= arrayList.size())) {
            return null;
        }
        final byte b = 0;
        if (i3 == -1) {
            i3 = arrayList.size() - 1;
        } else if (i3 == arrayList.size()) {
            i3 = 0;
        }
        db7 db7Var2 = (db7) arrayList.get(i3);
        int i4 = db7Var2.D;
        int i5 = db7Var2.K1;
        if ((i4 == 1 || i4 == 4) && !db7Var2.m4()) {
            ArrayList arrayList2 = this.H;
            if (arrayList2.size() > 0) {
                ViewGroup viewGroup5 = (ViewGroup) arrayList2.get(0);
                arrayList2.remove(0);
                i2 = 2;
                viewGroup = viewGroup5;
            } else {
                FrameLayout frameLayout = new FrameLayout(this);
                FrameLayout frameLayout2 = new FrameLayout(this);
                i2 = 2;
                frameLayout2.setPadding(bm.M(10.0f), bm.M(10.0f), bm.M(10.0f), bm.M(10.0f));
                frameLayout2.setBackgroundDrawable(gyb.K0(false));
                frameLayout.addView(frameLayout2, l3f.c(-1.0f, -1));
                mf0 mf0Var = new mf0(this);
                mf0Var.setTag(valueOf4);
                frameLayout2.addView(mf0Var, l3f.c(-1.0f, -1));
                TextView textView = new TextView(this);
                izb.X(textView, gyb.A6, null);
                textView.setTextSize(1, 16.0f);
                textView.setGravity(17);
                textView.setTag(valueOf3);
                frameLayout2.addView(textView, l3f.e(-1, -2, 17));
                frameLayout.setTag(2);
                frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: wr8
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
                                int i6 = PopupNotificationActivity.c0;
                                popupNotificationActivity.k();
                                break;
                            case 1:
                                int i7 = PopupNotificationActivity.c0;
                                popupNotificationActivity.k();
                                break;
                            default:
                                int i8 = PopupNotificationActivity.c0;
                                popupNotificationActivity.k();
                                break;
                        }
                    }
                });
                viewGroup = frameLayout;
            }
            TextView textView2 = (TextView) viewGroup.findViewWithTag(valueOf3);
            mf0 mf0Var2 = (mf0) viewGroup.findViewWithTag(valueOf4);
            mf0Var2.setAspectFit(true);
            int i6 = db7Var2.D;
            if (i6 == 1) {
                int i7 = 0;
                TLRPC.PhotoSize x = xf4.x(db7Var2.p0, bm.a1(false), false, null, false);
                TLRPC.PhotoSize x2 = xf4.x(db7Var2.p0, 100, false, null, false);
                if (x != null) {
                    if (db7Var2.D == 1) {
                        xf4.H(ilc.t0);
                        if (!xf4.O(db7Var2.k, false, true).exists()) {
                            z2 = false;
                            if (db7Var2.q5()) {
                                if (z2 || lt3.q(i5).d(db7Var2)) {
                                    f = 0.0f;
                                    mf0Var2.j(vt5.f(x, db7Var2.n0), "100_100", vt5.f(x2, db7Var2.n0), "100_100_b", x.size, db7Var2);
                                } else if (x2 != null) {
                                    vt5 f2 = vt5.f(x2, db7Var2.n0);
                                    f = 0.0f;
                                    mf0Var2.o(f2, "100_100_b", null, null, db7Var2);
                                } else {
                                    f = 0.0f;
                                    db7Var = db7Var2;
                                }
                                mf0Var2.setVisibility(0);
                                textView2.setVisibility(8);
                                viewGroup2 = viewGroup;
                            } else {
                                db7Var = db7Var2;
                                f = 0.0f;
                            }
                            i7 = 0;
                        }
                    }
                    z2 = true;
                    if (db7Var2.q5()) {
                    }
                    i7 = 0;
                } else {
                    db7Var = db7Var2;
                    f = 0.0f;
                }
                mf0Var2.setVisibility(8);
                textView2.setVisibility(i7);
                textView2.setTextSize(i2, joa.S0);
                textView2.setText(db7Var.v);
                viewGroup2 = viewGroup;
            } else {
                f = 0.0f;
                viewGroup2 = viewGroup;
                if (i6 == 4) {
                    textView2.setVisibility(8);
                    textView2.setText(db7Var2.v);
                    mf0Var2.setVisibility(0);
                    TLRPC.GeoPoint geoPoint = db7Var2.k.media.geo;
                    double d = geoPoint.lat;
                    double d2 = geoPoint._long;
                    if (oj7.s1(i5).h3 == 2) {
                        int min = Math.min(2, (int) Math.ceil(bm.p));
                        int i8 = p8d.i;
                        mf0Var2.o(vt5.p(p8d.a(geoPoint.lat, geoPoint._long, geoPoint.access_hash, 100, 100, 15, min)), null, null, null, db7Var2);
                        viewGroup2 = viewGroup;
                    } else {
                        mf0Var2.p(bm.f0(db7Var2.K1, d, d2, 100, 100, true, 15, -1), null, null);
                        viewGroup2 = viewGroup;
                    }
                }
            }
        } else {
            f = 0.0f;
            if (db7Var2.D == 2) {
                ArrayList arrayList3 = this.I;
                if (arrayList3.size() > 0) {
                    ViewGroup viewGroup6 = (ViewGroup) arrayList3.get(0);
                    arrayList3.remove(0);
                    ur8Var = (ur8) viewGroup6.findViewWithTag(valueOf2);
                    viewGroup4 = viewGroup6;
                } else {
                    FrameLayout frameLayout3 = new FrameLayout(this);
                    FrameLayout frameLayout4 = new FrameLayout(this);
                    frameLayout4.setPadding(bm.M(10.0f), bm.M(10.0f), bm.M(10.0f), bm.M(10.0f));
                    frameLayout4.setBackgroundDrawable(gyb.K0(false));
                    frameLayout3.addView(frameLayout4, l3f.c(-1.0f, -1));
                    FrameLayout frameLayout5 = new FrameLayout(this);
                    frameLayout4.addView(frameLayout5, l3f.d(-1, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
                    ur8 ur8Var2 = new ur8(this);
                    ur8Var2.e = false;
                    ur8Var2.y = (byte) 0;
                    ur8Var2.G = false;
                    ur8Var2.J = 0;
                    TextPaint textPaint = new TextPaint(1);
                    ur8Var2.n = textPaint;
                    textPaint.setTextSize(bm.M(16.0f));
                    ur8Var2.K = lt3.q(ur8Var2.h).k();
                    s7a s7aVar = new s7a(ur8Var2);
                    ur8Var2.r = s7aVar;
                    s7aVar.h = ur8Var2;
                    d59 d59Var = new d59();
                    d59Var.c = 0.0f;
                    d59Var.f = bm.M(2.0f);
                    d59Var.a = new Paint();
                    d59Var.b = new Paint();
                    ur8Var2.s = d59Var;
                    ur8Var2.setTag(valueOf2);
                    frameLayout5.addView(ur8Var2);
                    frameLayout3.setTag(3);
                    final byte b2 = 1;
                    frameLayout3.setOnClickListener(new View.OnClickListener(this) { // from class: wr8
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
                                    int i62 = PopupNotificationActivity.c0;
                                    popupNotificationActivity.k();
                                    break;
                                case 1:
                                    int i72 = PopupNotificationActivity.c0;
                                    popupNotificationActivity.k();
                                    break;
                                default:
                                    int i82 = PopupNotificationActivity.c0;
                                    popupNotificationActivity.k();
                                    break;
                            }
                        }
                    });
                    viewGroup4 = frameLayout3;
                    ur8Var = ur8Var2;
                }
                ur8Var.setMessageObject(db7Var2);
                viewGroup2 = viewGroup4;
                if (lt3.q(i5).d(db7Var2)) {
                    viewGroup2 = viewGroup4;
                    if (ur8Var.y == 2) {
                        xf4.H(ur8Var.h).Z(ur8Var.f.F0(), ur8Var.f, 1, 0);
                        ur8Var.y = (byte) 3;
                        ur8Var.invalidate();
                        viewGroup2 = viewGroup4;
                    }
                }
            } else {
                ArrayList arrayList4 = this.G;
                if (arrayList4.size() > 0) {
                    ViewGroup viewGroup7 = (ViewGroup) arrayList4.get(0);
                    arrayList4.remove(0);
                    viewGroup3 = viewGroup7;
                } else {
                    FrameLayout frameLayout6 = new FrameLayout(this);
                    ScrollView scrollView = new ScrollView(this);
                    scrollView.setFillViewport(true);
                    frameLayout6.addView(scrollView, l3f.c(-1.0f, -1));
                    LinearLayout linearLayout = new LinearLayout(this);
                    linearLayout.setOrientation(0);
                    linearLayout.setBackgroundDrawable(gyb.K0(false));
                    scrollView.addView(linearLayout, l3f.x(-1, -2, 1));
                    linearLayout.setPadding(bm.M(10.0f), bm.M(10.0f), bm.M(10.0f), bm.M(10.0f));
                    final byte b3 = 2;
                    linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: wr8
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
                                    int i62 = PopupNotificationActivity.c0;
                                    popupNotificationActivity.k();
                                    break;
                                case 1:
                                    int i72 = PopupNotificationActivity.c0;
                                    popupNotificationActivity.k();
                                    break;
                                default:
                                    int i82 = PopupNotificationActivity.c0;
                                    popupNotificationActivity.k();
                                    break;
                            }
                        }
                    });
                    TextView textView3 = new TextView(this);
                    textView3.setTextSize(1, 16.0f);
                    textView3.setTag(valueOf);
                    int i9 = gyb.A6;
                    izb.X(textView3, i9, null);
                    izb.G(textView3, i9, null);
                    textView3.setGravity(17);
                    linearLayout.addView(textView3, l3f.r(-1, -2, 17));
                    frameLayout6.setTag(1);
                    viewGroup3 = frameLayout6;
                }
                TextView textView4 = (TextView) viewGroup3.findViewWithTag(valueOf);
                textView4.setTextSize(2, joa.S0);
                textView4.setText(db7Var2.v);
                viewGroup2 = viewGroup3;
            }
        }
        if (viewGroup2.getParent() == null) {
            this.n.addView(viewGroup2);
        }
        viewGroup2.setVisibility(0);
        if (z) {
            int M = bm.q.x - bm.M(24.0f);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup2.getLayoutParams();
            layoutParams.gravity = 51;
            layoutParams.height = -1;
            layoutParams.width = M;
            int i10 = this.T;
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
        this.a0 = intent != null && intent.getBooleanExtra("force", false);
        this.b0.clear();
        if (this.a0) {
            int i = ilc.t0;
            if (intent != null) {
                i = intent.getIntExtra("currentAccount", i);
            }
            if (!ilc.q(i)) {
                return;
            } else {
                this.b0.addAll(sx7.n(i).x);
            }
        } else {
            for (int i2 = 0; i2 < 4; i2++) {
                if (ilc.h(i2).o()) {
                    this.b0.addAll(sx7.n(i2).w);
                }
            }
        }
        if (((KeyguardManager) getSystemService("keyguard")).inKeyguardRestrictedInputMode() || !org.telegram.messenger.a.w) {
            getWindow().addFlags(2623490);
        } else {
            getWindow().addFlags(2623488);
            getWindow().clearFlags(2);
        }
        if (this.R == null) {
            this.T = 0;
        }
        f();
    }

    public final void i() {
        if (this.P) {
            return;
        }
        this.P = true;
        if (this.a0) {
            this.b0.clear();
        }
        for (int i = 0; i < 4; i++) {
            uv7.f(i).n(this, uv7.J2);
            uv7.f(i).n(this, 2);
            uv7.f(i).n(this, uv7.g2);
            uv7.f(i).n(this, uv7.h2);
            uv7.f(i).n(this, uv7.N);
        }
        uv7.e().n(this, uv7.i4);
        uv7.e().n(this, uv7.n4);
        ChatActivityEnterView chatActivityEnterView = this.b;
        if (chatActivityEnterView != null) {
            chatActivityEnterView.f1();
        }
        if (this.U.isHeld()) {
            this.U.release();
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
                this.X = motionEvent.getX();
            } else if (motionEvent.getAction() == 2) {
                float x = motionEvent.getX();
                float f = this.X;
                int i = (int) (x - f);
                byte b3 = i;
                if (f != -1.0f) {
                    b3 = i;
                    if (!this.Y) {
                        int abs = Math.abs(i);
                        b3 = i;
                        if (abs > bm.M(10.0f)) {
                            this.Y = true;
                            this.X = x;
                            bm.g2(this);
                            VelocityTracker velocityTracker = this.J;
                            if (velocityTracker == null) {
                                this.J = VelocityTracker.obtain();
                            } else {
                                velocityTracker.clear();
                            }
                            b3 = 0;
                        }
                    }
                }
                if (this.Y) {
                    byte b4 = b3;
                    b4 = b3;
                    if (this.s == null && b3 > 0) {
                        b4 = 0;
                    }
                    r1 = (this.w != null || b4 >= 0) ? b4 : (byte) 0;
                    VelocityTracker velocityTracker2 = this.J;
                    if (velocityTracker2 != null) {
                        velocityTracker2.addMovement(motionEvent);
                    }
                    a(r1);
                }
            } else if (motionEvent.getAction() != 1) {
            }
            return this.Y;
        }
        if (motionEvent == null || !this.Y) {
            a(0);
        } else {
            int x2 = (int) (motionEvent.getX() - this.X);
            int M = bm.q.x - bm.M(24.0f);
            VelocityTracker velocityTracker3 = this.J;
            if (velocityTracker3 != null) {
                velocityTracker3.computeCurrentVelocity(1000);
                if (this.J.getXVelocity() >= 3500.0f) {
                    c = 1;
                } else if (this.J.getXVelocity() <= -3500.0f) {
                    c = 2;
                }
                if ((c != 1 || x2 > M / 3) && this.s != null) {
                    translationX = M - this.r.getTranslationX();
                    viewGroup = this.s;
                    linearLayout = this.y;
                    this.Z = new Runnable(this) { // from class: vr8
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
                                    int i2 = PopupNotificationActivity.c0;
                                    popupNotificationActivity.V = false;
                                    ArrayList arrayList = popupNotificationActivity.b0;
                                    if (arrayList.size() > 1) {
                                        int i3 = popupNotificationActivity.T;
                                        if (i3 > 0) {
                                            size = i3 - 1;
                                            popupNotificationActivity.T = size;
                                        } else {
                                            size = arrayList.size() - 1;
                                            popupNotificationActivity.T = size;
                                        }
                                        popupNotificationActivity.R = (db7) arrayList.get(size);
                                        popupNotificationActivity.q(1);
                                        popupNotificationActivity.h.setText(String.format("%d/%d", Integer.valueOf(popupNotificationActivity.T + 1), Integer.valueOf(arrayList.size())));
                                    }
                                    bm.N3(popupNotificationActivity);
                                    break;
                                case 1:
                                    int i4 = PopupNotificationActivity.c0;
                                    popupNotificationActivity.V = false;
                                    popupNotificationActivity.p();
                                    bm.N3(popupNotificationActivity);
                                    break;
                                default:
                                    int i5 = PopupNotificationActivity.c0;
                                    popupNotificationActivity.V = false;
                                    popupNotificationActivity.a(0);
                                    bm.N3(popupNotificationActivity);
                                    break;
                            }
                        }
                    };
                } else if ((c == 2 || x2 < (-M) / 3) && this.w != null) {
                    translationX = (-M) - this.r.getTranslationX();
                    viewGroup = this.w;
                    linearLayout = this.E;
                    this.Z = new Runnable(this) { // from class: vr8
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
                                    int i2 = PopupNotificationActivity.c0;
                                    popupNotificationActivity.V = false;
                                    ArrayList arrayList = popupNotificationActivity.b0;
                                    if (arrayList.size() > 1) {
                                        int i3 = popupNotificationActivity.T;
                                        if (i3 > 0) {
                                            size = i3 - 1;
                                            popupNotificationActivity.T = size;
                                        } else {
                                            size = arrayList.size() - 1;
                                            popupNotificationActivity.T = size;
                                        }
                                        popupNotificationActivity.R = (db7) arrayList.get(size);
                                        popupNotificationActivity.q(1);
                                        popupNotificationActivity.h.setText(String.format("%d/%d", Integer.valueOf(popupNotificationActivity.T + 1), Integer.valueOf(arrayList.size())));
                                    }
                                    bm.N3(popupNotificationActivity);
                                    break;
                                case 1:
                                    int i4 = PopupNotificationActivity.c0;
                                    popupNotificationActivity.V = false;
                                    popupNotificationActivity.p();
                                    bm.N3(popupNotificationActivity);
                                    break;
                                default:
                                    int i5 = PopupNotificationActivity.c0;
                                    popupNotificationActivity.V = false;
                                    popupNotificationActivity.a(0);
                                    bm.N3(popupNotificationActivity);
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
                        linearLayout2 = this.E;
                    }
                    this.Z = new Runnable(this) { // from class: vr8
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
                                    int i2 = PopupNotificationActivity.c0;
                                    popupNotificationActivity.V = false;
                                    ArrayList arrayList = popupNotificationActivity.b0;
                                    if (arrayList.size() > 1) {
                                        int i3 = popupNotificationActivity.T;
                                        if (i3 > 0) {
                                            size = i3 - 1;
                                            popupNotificationActivity.T = size;
                                        } else {
                                            size = arrayList.size() - 1;
                                            popupNotificationActivity.T = size;
                                        }
                                        popupNotificationActivity.R = (db7) arrayList.get(size);
                                        popupNotificationActivity.q(1);
                                        popupNotificationActivity.h.setText(String.format("%d/%d", Integer.valueOf(popupNotificationActivity.T + 1), Integer.valueOf(arrayList.size())));
                                    }
                                    bm.N3(popupNotificationActivity);
                                    break;
                                case 1:
                                    int i4 = PopupNotificationActivity.c0;
                                    popupNotificationActivity.V = false;
                                    popupNotificationActivity.p();
                                    bm.N3(popupNotificationActivity);
                                    break;
                                default:
                                    int i5 = PopupNotificationActivity.c0;
                                    popupNotificationActivity.V = false;
                                    popupNotificationActivity.a(0);
                                    bm.N3(popupNotificationActivity);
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
                    animatorSet.addListener(new e48(this, (byte) 23));
                    animatorSet.start();
                    this.V = true;
                    this.W = System.currentTimeMillis();
                }
            }
            c = 0;
            if (c != 1) {
            }
            translationX = M - this.r.getTranslationX();
            viewGroup = this.s;
            linearLayout = this.y;
            this.Z = new Runnable(this) { // from class: vr8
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
                            int i2 = PopupNotificationActivity.c0;
                            popupNotificationActivity.V = false;
                            ArrayList arrayList2 = popupNotificationActivity.b0;
                            if (arrayList2.size() > 1) {
                                int i3 = popupNotificationActivity.T;
                                if (i3 > 0) {
                                    size = i3 - 1;
                                    popupNotificationActivity.T = size;
                                } else {
                                    size = arrayList2.size() - 1;
                                    popupNotificationActivity.T = size;
                                }
                                popupNotificationActivity.R = (db7) arrayList2.get(size);
                                popupNotificationActivity.q(1);
                                popupNotificationActivity.h.setText(String.format("%d/%d", Integer.valueOf(popupNotificationActivity.T + 1), Integer.valueOf(arrayList2.size())));
                            }
                            bm.N3(popupNotificationActivity);
                            break;
                        case 1:
                            int i4 = PopupNotificationActivity.c0;
                            popupNotificationActivity.V = false;
                            popupNotificationActivity.p();
                            bm.N3(popupNotificationActivity);
                            break;
                        default:
                            int i5 = PopupNotificationActivity.c0;
                            popupNotificationActivity.V = false;
                            popupNotificationActivity.a(0);
                            bm.N3(popupNotificationActivity);
                            break;
                    }
                }
            };
            if (translationX != 0.0f) {
            }
        }
        VelocityTracker velocityTracker4 = this.J;
        if (velocityTracker4 != null) {
            velocityTracker4.recycle();
            this.J = null;
        }
        this.Y = false;
        this.X = -1.0f;
        return this.Y;
    }

    public final void k() {
        if (this.R == null) {
            return;
        }
        Intent intent = new Intent(org.telegram.messenger.a.b, (Class<?>) LaunchActivity.class);
        long B0 = db7.B0(this.R.k);
        if (si3.B(B0)) {
            intent.putExtra("encId", (int) (B0 & 4294967295L));
        } else if (si3.D(B0)) {
            intent.putExtra("userId", B0);
        } else if (si3.y(B0)) {
            intent.putExtra("chatId", -B0);
        }
        intent.putExtra("currentAccount", this.R.K1);
        intent.setAction("com.tmessages.openchat" + Math.random() + ConnectionsManager.DEFAULT_DATACENTER_ID);
        intent.setFlags(32768);
        startActivity(intent);
        i();
        finish();
    }

    public final void l(int i) {
        db7 db7Var;
        int M = bm.q.x - bm.M(24.0f);
        if (i == 0) {
            n(this.r);
            n(this.s);
            n(this.w);
            m(this.x);
            m(this.y);
            m(this.E);
            int i2 = this.T - 1;
            while (true) {
                int i3 = this.T;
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
                    this.E = e(i2, true);
                }
                i2++;
            }
        } else if (i == 1) {
            n(this.w);
            m(this.E);
            this.w = this.r;
            this.r = this.s;
            this.s = g(this.T - 1, true);
            this.E = this.x;
            this.x = this.y;
            this.y = e(this.T - 1, true);
        } else if (i == 2) {
            n(this.s);
            m(this.y);
            this.s = this.r;
            this.r = this.w;
            this.w = g(this.T + 1, true);
            this.y = this.x;
            this.x = this.E;
            this.E = e(this.T + 1, true);
        } else if (i == 3) {
            ViewGroup viewGroup = this.w;
            if (viewGroup != null) {
                float translationX = viewGroup.getTranslationX();
                n(this.w);
                ViewGroup g = g(this.T + 1, false);
                this.w = g;
                if (g != null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) g.getLayoutParams();
                    layoutParams.width = M;
                    this.w.setLayoutParams(layoutParams);
                    this.w.setTranslationX(translationX);
                    this.w.invalidate();
                }
            }
            LinearLayout linearLayout = this.E;
            if (linearLayout != null) {
                float translationX2 = linearLayout.getTranslationX();
                m(this.E);
                LinearLayout e = e(this.T + 1, false);
                this.E = e;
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
            int i5 = (this.T - 1) + i4;
            ArrayList arrayList = this.b0;
            if (arrayList.size() != 1 || (i5 >= 0 && i5 < arrayList.size())) {
                if (i5 == -1) {
                    i5 = arrayList.size() - 1;
                } else if (i5 == arrayList.size()) {
                    i5 = 0;
                }
                db7Var = (db7) arrayList.get(i5);
            } else {
                db7Var = null;
            }
            this.S[i4] = db7Var;
        }
    }

    public final void m(LinearLayout linearLayout) {
        if (linearLayout == null) {
            return;
        }
        this.F.removeView(linearLayout);
    }

    public final void n(ViewGroup viewGroup) {
        if (viewGroup != null) {
            int intValue = ((Integer) viewGroup.getTag()).intValue();
            viewGroup.setVisibility(8);
            if (intValue == 1) {
                this.G.add(viewGroup);
            } else if (intValue == 2) {
                this.H.add(viewGroup);
            } else if (intValue == 3) {
                this.I.add(viewGroup);
            }
        }
    }

    public final void o(boolean z) {
        if (this.a != null) {
            int i = 0;
            ccb[] ccbVarArr = this.K;
            if (!z) {
                this.e.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                this.e.setCompoundDrawablePadding(0);
                while (i < ccbVarArr.length) {
                    ccbVarArr[i].e();
                    i++;
                }
                return;
            }
            try {
                Integer D1 = oj7.s1(this.R.K1).D1(db7.B0(this.R.k), 0L);
                this.e.setCompoundDrawablesWithIntrinsicBounds(ccbVarArr[D1.intValue()], (Drawable) null, (Drawable) null, (Drawable) null);
                this.e.setCompoundDrawablePadding(bm.M(4.0f));
                while (i < ccbVarArr.length) {
                    if (i == D1.intValue()) {
                        ccbVarArr[i].d();
                    } else {
                        ccbVarArr[i].e();
                    }
                    i++;
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        if (this.b.T0()) {
            this.b.M0(true);
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        bm.v(this, configuration);
        bm.u3(getWindow());
        d();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        gyb.P(this);
        gyb.G(this, false);
        Typeface typeface = bm.a;
        for (int i = 0; i < 4; i++) {
            uv7.f(i).b(this, uv7.J2);
            uv7.f(i).b(this, 2);
            uv7.f(i).b(this, uv7.g2);
            uv7.f(i).b(this, uv7.h2);
            uv7.f(i).b(this, uv7.N);
        }
        uv7.e().b(this, uv7.i4);
        uv7.e().b(this, uv7.n4);
        this.L = ConnectionsManager.generateClassGuid();
        this.K[0] = new iic(false);
        this.K[1] = new rj2(false);
        this.K[2] = new hha(false);
        this.K[3] = new mp8(null, false);
        this.K[4] = new ew9(false);
        ka1 ka1Var = new ka1((byte) 7, this, this);
        setContentView(ka1Var);
        ka1Var.setBackgroundColor(-1728053248);
        RelativeLayout relativeLayout = new RelativeLayout(this);
        ka1Var.addView(relativeLayout, l3f.c(-1.0f, -1));
        xr8 xr8Var = new xr8(this, this);
        this.F = xr8Var;
        izb.h(gyb.X5, null, xr8Var);
        relativeLayout.addView(this.F, l3f.v(12, -1.0f, 12, 240.0f, 13));
        ChatActivityEnterView chatActivityEnterView = this.b;
        if (chatActivityEnterView != null) {
            chatActivityEnterView.f1();
        }
        ChatActivityEnterView chatActivityEnterView2 = new ChatActivityEnterView(this, ka1Var, null, false, null);
        this.b = chatActivityEnterView2;
        chatActivityEnterView2.setId(1000);
        this.F.addView(this.b, l3f.v(0, -1.0f, 0, -2.0f, 12));
        this.b.setDelegate(new yr8(this));
        v86 v86Var = new v86((byte) 12, this, this);
        this.n = v86Var;
        this.F.addView(v86Var, 0);
        org.telegram.ui.ActionBar.a aVar = new org.telegram.ui.ActionBar.a(this, null);
        this.a = aVar;
        aVar.setOccupyStatusBar(false);
        this.a.setBackButtonImage(R.drawable.ic_close_white);
        izb.h(gyb.m8, null, this.a);
        izb.l(this.a, 3, gyb.n8, null);
        izb.l(this.a, 1, gyb.p8, null);
        this.F.addView(this.a);
        ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
        layoutParams.width = -1;
        this.a.setLayoutParams(layoutParams);
        t7 f = this.a.x().f(2, 0, bm.M(56.0f));
        TextView textView = new TextView(this);
        this.h = textView;
        int i2 = gyb.v8;
        izb.X(textView, i2, null);
        this.h.setTextSize(1, 14.0f);
        this.h.setGravity(17);
        f.addView(this.h, l3f.c(-1.0f, 56));
        FrameLayout frameLayout = new FrameLayout(this);
        this.f = frameLayout;
        frameLayout.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        this.a.addView(this.f);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f.getLayoutParams();
        layoutParams2.height = -1;
        layoutParams2.width = -2;
        layoutParams2.rightMargin = bm.M(48.0f);
        layoutParams2.leftMargin = bm.M(60.0f);
        layoutParams2.gravity = 51;
        this.f.setLayoutParams(layoutParams2);
        mf0 mf0Var = new mf0(this);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(21.0f));
        this.f.addView(this.c);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams3.width = bm.M(42.0f);
        layoutParams3.height = bm.M(42.0f);
        layoutParams3.topMargin = bm.M(3.0f);
        this.c.setLayoutParams(layoutParams3);
        TextView textView2 = new TextView(this);
        this.d = textView2;
        izb.X(textView2, gyb.u8, null);
        this.d.setTextSize(1, 18.0f);
        this.d.setLines(1);
        this.d.setMaxLines(1);
        this.d.setSingleLine(true);
        TextView textView3 = this.d;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView3.setEllipsize(truncateAt);
        this.d.setGravity(3);
        this.d.setTypeface(bm.o());
        this.f.addView(this.d);
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams4.width = -2;
        layoutParams4.height = -2;
        layoutParams4.leftMargin = bm.M(54.0f);
        layoutParams4.bottomMargin = bm.M(22.0f);
        layoutParams4.gravity = 80;
        this.d.setLayoutParams(layoutParams4);
        TextView textView4 = new TextView(this);
        this.e = textView4;
        izb.X(textView4, i2, null);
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
        layoutParams5.leftMargin = bm.M(54.0f);
        layoutParams5.bottomMargin = bm.M(4.0f);
        layoutParams5.gravity = 80;
        this.e.setLayoutParams(layoutParams5);
        this.a.setActionBarMenuOnItemClick(new qy5(this, (byte) 24));
        PowerManager.WakeLock newWakeLock = ((PowerManager) org.telegram.messenger.a.b.getSystemService("power")).newWakeLock(268435462, "screen");
        this.U = newWakeLock;
        newWakeLock.setReferenceCounted(false);
        h(getIntent());
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        i();
        MediaController y = MediaController.y();
        if (y.L0 == this.b) {
            y.L0 = null;
        }
        if (this.U.isHeld()) {
            this.U.release();
        }
        mf0 mf0Var = this.c;
        if (mf0Var != null) {
            mf0Var.setImageDrawable(null);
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
            chatActivityEnterView.M0(false);
            this.b.setFieldFocused(false);
        }
        int i = this.M;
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
        String M0 = ki6.M0(R.string.AppName, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ki6.M0(2131746953, null);
        alertDialog$Builder.g(ki6.M0(2131746942, null), new a88(this, (byte) 12));
        alertDialog$Builder.j(ki6.M0(2131747473, null), null);
        alertDialog$Builder.o();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        MediaController y = MediaController.y();
        ChatActivityEnterView chatActivityEnterView = this.b;
        y.L0 = chatActivityEnterView;
        if (chatActivityEnterView != null) {
            chatActivityEnterView.setFieldFocused(true);
        }
        d();
        b();
        this.U.acquire(7000L);
    }

    public final void p() {
        int i;
        ArrayList arrayList = this.b0;
        if (arrayList.size() > 1) {
            if (this.T < arrayList.size() - 1) {
                i = this.T + 1;
                this.T = i;
            } else {
                this.T = 0;
                i = 0;
            }
            this.R = (db7) arrayList.get(i);
            q(2);
            this.h.setText(String.format("%d/%d", Integer.valueOf(this.T + 1), Integer.valueOf(arrayList.size())));
        }
    }

    public final void q(int i) {
        if (this.a == null) {
            return;
        }
        int i2 = this.M;
        if (i2 != this.R.K1) {
            if (i2 >= 0) {
                ConnectionsManager.getInstance(i2).setAppPaused(true, false);
            }
            int i3 = this.R.K1;
            this.M = i3;
            ConnectionsManager.getInstance(i3).setAppPaused(false, false);
        }
        this.O = null;
        this.N = null;
        long B0 = db7.B0(this.R.k);
        this.b.L1(this.R.K1, B0);
        if (si3.B(B0)) {
            this.N = oj7.s1(this.R.K1).X1(Long.valueOf(oj7.s1(this.R.K1).a1(Integer.valueOf((int) (4294967295L & B0))).user_id));
        } else if (si3.D(B0)) {
            this.N = oj7.s1(this.R.K1).X1(Long.valueOf(B0));
        } else if (si3.y(B0)) {
            this.O = oj7.s1(this.R.K1).M0(Long.valueOf(-B0));
            if (this.R.r3()) {
                this.N = oj7.s1(this.R.K1).X1(Long.valueOf(this.R.k.from_id.user_id));
            }
        }
        TLRPC.Chat chat = this.O;
        if (chat != null) {
            this.d.setText(chat.title);
            TLRPC.User user = this.N;
            TextView textView = this.e;
            if (user != null) {
                textView.setText(wlc.r(user));
            } else {
                textView.setText((CharSequence) null);
            }
            this.d.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.d.setCompoundDrawablePadding(0);
        } else {
            TLRPC.User user2 = this.N;
            if (user2 != null) {
                this.d.setText(wlc.r(user2));
                boolean B = si3.B(B0);
                TextView textView2 = this.d;
                if (B) {
                    textView2.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_lock_white, 0, 0, 0);
                    this.d.setCompoundDrawablePadding(bm.M(4.0f));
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
        db7 db7Var;
        TLRPC.User user;
        if (this.a == null || (db7Var = this.R) == null || this.O != null || (user = this.N) == null) {
            return;
        }
        long j = user.id / 1000;
        if (j == 777 || j == 333 || by2.r(db7Var.K1).g0.get(Long.valueOf(this.N.id)) != null || (by2.r(this.R.K1).g0.size() == 0 && by2.r(this.R.K1).y())) {
            this.d.setText(wlc.r(this.N));
        } else {
            String str = this.N.phone;
            if (str == null || str.length() == 0) {
                this.d.setText(wlc.r(this.N));
            } else {
                this.d.setText(yf8.g().f("+" + this.N.phone));
            }
        }
        TLRPC.User user2 = this.N;
        if (user2 != null) {
            long j2 = user2.id;
            if (j2 == 489000) {
                this.e.setText(ki6.M0(2131743174, null));
                return;
            } else if (j2 == 777000) {
                this.e.setText(ki6.M0(2131745195, null));
                return;
            }
        }
        CharSequence C1 = oj7.s1(this.R.K1).C1(db7.B0(this.R.k), 0L, false);
        if (C1 != null && C1.length() != 0) {
            this.Q = C1;
            this.e.setText(C1);
            o(true);
        } else {
            this.Q = null;
            o(false);
            TLRPC.User X1 = oj7.s1(this.R.K1).X1(Long.valueOf(this.N.id));
            if (X1 != null) {
                this.N = X1;
            }
            this.e.setText(ki6.d0(this.R.K1, this.N, null, null));
        }
    }
}
