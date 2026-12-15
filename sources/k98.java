// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.Timer;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class k98 extends pwa implements kv7, oxb {
    public int E;
    public int F;
    public double G;
    public double H;
    public boolean I;
    public boolean J;
    public boolean K;
    public String L;
    public final int M;
    public int N;
    public String O;
    public int P;
    public int Q;
    public final /* synthetic */ o98 R;
    public String a;
    public String b;
    public final LinearLayout c;
    public EditTextBoldCursor[] d;
    public final TextView e;
    public final TextView f;
    public final ImageView h;
    public final ac n;
    public final ac r;
    public final l98 s;
    public Timer w;
    public Timer x;
    public final Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k98(o98 o98Var, Context context, int i) {
        super(context);
        float f;
        this.R = o98Var;
        this.y = new Object();
        this.E = 60000;
        this.F = 15000;
        this.L = "";
        this.O = "*";
        this.M = i;
        setOrientation(1);
        TextView textView = new TextView(context);
        this.e = textView;
        int i2 = vxb.x6;
        xyb.X(textView, i2, null);
        textView.setTextSize(1, 14.0f);
        textView.setLineSpacing(bm.M(2.0f), 1.0f);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        int i3 = vxb.A6;
        zu2.s(textView2, i3, null, 1, 18.0f);
        textView2.setGravity(fi6.a0 ? 5 : 3);
        textView2.setLineSpacing(bm.M(2.0f), 1.0f);
        textView2.setGravity(49);
        if (i == 3) {
            textView.setGravity((fi6.a0 ? 5 : 3) | 48);
            FrameLayout frameLayout = new FrameLayout(context);
            addView(frameLayout, x2f.r(-2, -2, fi6.a0 ? 5 : 3));
            ImageView k = go4.k(context, R.drawable.phone_activate);
            boolean z = fi6.a0;
            if (z) {
                f = 2.0f;
                frameLayout.addView(k, x2f.d(64, 76.0f, 19, 2.0f, 2.0f, 0.0f, 0.0f));
                frameLayout.addView(textView, x2f.d(-1, -2.0f, fi6.a0 ? 5 : 3, 82.0f, 0.0f, 0.0f, 0.0f));
            } else {
                f = 2.0f;
                frameLayout.addView(textView, x2f.d(-1, -2.0f, z ? 5 : 3, 0.0f, 0.0f, 82.0f, 0.0f));
                frameLayout.addView(k, x2f.d(64, 76.0f, 21, 0.0f, 2.0f, 0.0f, 2.0f));
            }
        } else {
            f = 2.0f;
            textView.setGravity(49);
            FrameLayout frameLayout2 = new FrameLayout(context);
            addView(frameLayout2, x2f.r(-2, -2, 49));
            if (i == 1) {
                ImageView k2 = go4.k(context, R.drawable.sms_devices);
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                xyb.s(k2, i3, null, mode);
                frameLayout2.addView(k2, x2f.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                this.h = imageView;
                imageView.setImageResource(R.drawable.sms_bubble);
                xyb.s(imageView, vxb.J9, null, mode);
                frameLayout2.addView(imageView, x2f.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(fi6.M0(2131745206, null));
            } else {
                ImageView imageView2 = new ImageView(context);
                this.h = imageView2;
                imageView2.setImageResource(R.drawable.sms_code);
                xyb.s(imageView2, vxb.J9, null, PorterDuff.Mode.MULTIPLY);
                frameLayout2.addView(imageView2, x2f.d(-2, -2.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                textView2.setText(fi6.M0(2131745200, null));
            }
            addView(textView2, x2f.t(-2, -2, 49, 0, 18, 0, 0));
            addView(textView, x2f.t(-2, -2, 49, 0, 17, 0, 0));
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, x2f.r(-2, 36, 1));
        if (i == 3) {
            linearLayout.setVisibility(8);
        }
        ac acVar = new ac(context, (byte) 27);
        this.n = acVar;
        xyb.X(acVar, i2, null);
        acVar.setLineSpacing(bm.M(f), 1.0f);
        if (i == 3) {
            acVar.setTextSize(1, 14.0f);
            addView(acVar, x2f.r(-2, -2, fi6.a0 ? 5 : 3));
            l98 l98Var = new l98(context);
            Paint paint = new Paint();
            l98Var.a = paint;
            Paint paint2 = new Paint();
            l98Var.b = paint2;
            paint.setColor(vxb.v0(null, vxb.Pi, false));
            paint2.setColor(vxb.v0(null, vxb.Qi, false));
            this.s = l98Var;
            acVar.setGravity(fi6.a0 ? 5 : 3);
            addView(l98Var, x2f.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 3));
        } else {
            acVar.setPadding(0, bm.M(f), 0, bm.M(10.0f));
            acVar.setTextSize(1, 15.0f);
            acVar.setGravity(49);
            addView(acVar, x2f.r(-2, -2, 49));
        }
        ac acVar2 = new ac(context, (byte) 28);
        this.r = acVar2;
        xyb.X(acVar2, vxb.k6, null);
        acVar2.setLineSpacing(bm.M(f), 1.0f);
        acVar2.setPadding(0, bm.M(f), 0, bm.M(10.0f));
        acVar2.setTextSize(1, 15.0f);
        acVar2.setGravity(49);
        if (i == 1) {
            acVar2.setText(fi6.M0(2131751402, null));
        } else {
            acVar2.setText(fi6.M0(2131751408, null));
        }
        addView(acVar2, x2f.r(-2, -2, 49));
        acVar2.setOnClickListener(new zb7(this, (byte) 11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getCode() {
        if (this.d == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.d;
            if (i >= editTextBoldCursorArr.length) {
                return sb.toString();
            }
            sb.append(sf8.i(editTextBoldCursorArr[i].getText().toString(), false));
            i++;
        }
    }

    @Override // pwa
    public final boolean b() {
        return true;
    }

    @Override // pwa
    public final boolean c(boolean z) {
        int i;
        o98 o98Var = this.R;
        byte b = 0;
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(o98Var.getParentActivity());
            String M0 = fi6.M0(R.string.AppName, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = fi6.M0(2131744383, null);
            alertDialog$Builder.j(fi6.M0(2131751730, null), null);
            alertDialog$Builder.g(fi6.M0(2131744401, null), new g98(this, b));
            o98Var.showDialog(deVar);
            return false;
        }
        TLRPC.TL_auth_cancelCode tL_auth_cancelCode = new TLRPC.TL_auth_cancelCode();
        tL_auth_cancelCode.phone_number = this.a;
        tL_auth_cancelCode.phone_code_hash = this.b;
        i = ((e) o98Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_cancelCode, new eh2(b), 2);
        r();
        q();
        int i2 = this.M;
        if (i2 == 2) {
            bm.B3(false);
            ov7.e().n(this, ov7.l4);
        } else if (i2 == 3) {
            bm.A3(false);
            ov7.e().n(this, ov7.m4);
        }
        this.J = false;
        return true;
    }

    @Override // pwa
    public final void d() {
        this.K = false;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        if (!this.J || (editTextBoldCursorArr = this.d) == null) {
            return;
        }
        if (i == ov7.l4) {
            editTextBoldCursorArr[0].setText(String.valueOf(objArr[0]));
            h(null);
        } else if (i == ov7.m4) {
            String valueOf = String.valueOf(objArr[0]);
            if (bm.x(this.O, valueOf)) {
                this.I = true;
                this.d[0].setText(valueOf);
                this.I = false;
                h(null);
            }
        }
    }

    @Override // pwa
    public final void f() {
        int i = this.M;
        if (i == 2) {
            bm.B3(false);
            ov7.e().n(this, ov7.l4);
        } else if (i == 3) {
            bm.A3(false);
            ov7.e().n(this, ov7.m4);
        }
        this.J = false;
        r();
        q();
    }

    @Override // pwa
    public final void h(String str) {
        int i;
        if (this.K) {
            return;
        }
        String code = getCode();
        if (TextUtils.isEmpty(code)) {
            bm.C3(this.c);
            return;
        }
        this.K = true;
        byte b = 3;
        int i2 = this.M;
        if (i2 == 2) {
            bm.B3(false);
            ov7.e().n(this, ov7.l4);
        } else if (i2 == 3) {
            bm.A3(false);
            ov7.e().n(this, ov7.m4);
        }
        this.J = false;
        o98 o98Var = this.R;
        o98Var.R1(true, true);
        TL_account.verifyPhone verifyphone = new TL_account.verifyPhone();
        verifyphone.phone_number = this.a;
        verifyphone.phone_code = code;
        verifyphone.phone_code_hash = this.b;
        r();
        o98Var.C1();
        i = ((e) o98Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(verifyphone, new zr7(this, verifyphone, b), 2);
    }

    @Override // pwa
    public final void j() {
        LinearLayout linearLayout = this.c;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            return;
        }
        for (int length = this.d.length - 1; length >= 0; length--) {
            if (length == 0 || this.d[length].length() != 0) {
                this.d[length].requestFocus();
                EditTextBoldCursor editTextBoldCursor = this.d[length];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                bm.H3(this.d[length]);
                return;
            }
        }
    }

    @Override // pwa
    public final void m(Bundle bundle, boolean z) {
        int i;
        int i2;
        if (bundle != null) {
            this.J = true;
            int i3 = this.M;
            if (i3 == 2) {
                bm.B3(true);
                ov7.e().a(this, ov7.l4);
            } else if (i3 == 3) {
                bm.A3(true);
                ov7.e().a(this, ov7.m4);
            }
            this.a = bundle.getString("phone");
            this.b = bundle.getString("phoneHash");
            int i4 = bundle.getInt("timeout");
            this.E = i4;
            this.Q = i4;
            this.N = bundle.getInt("nextType");
            this.O = bundle.getString("pattern");
            int i5 = bundle.getInt("length");
            this.P = i5;
            if (i5 == 0) {
                i5 = 5;
                this.P = 5;
            }
            EditTextBoldCursor[] editTextBoldCursorArr = this.d;
            CharSequence charSequence = "";
            if (editTextBoldCursorArr != null && editTextBoldCursorArr.length == i5) {
                int i6 = 0;
                while (true) {
                    EditTextBoldCursor[] editTextBoldCursorArr2 = this.d;
                    if (i6 >= editTextBoldCursorArr2.length) {
                        break;
                    }
                    editTextBoldCursorArr2[i6].setText("");
                    i6++;
                }
            } else {
                this.d = new EditTextBoldCursor[i5];
                final int i7 = 0;
                while (i7 < this.P) {
                    this.d[i7] = new EditTextBoldCursor(getContext());
                    EditTextBoldCursor editTextBoldCursor = this.d[i7];
                    int i8 = vxb.A6;
                    xyb.X(editTextBoldCursor, i8, null);
                    xyb.v(this.d[i7], i8, null);
                    this.d[i7].setCursorSize(bm.M(20.0f));
                    this.d[i7].setCursorWidth(1.5f);
                    Drawable mutate = getResources().getDrawable(R.drawable.search_dark_activated).mutate();
                    xyb.x(this, mutate, vxb.f6, null, PorterDuff.Mode.MULTIPLY);
                    this.d[i7].setBackgroundDrawable(mutate);
                    this.d[i7].setImeOptions(268435461);
                    this.d[i7].setTextSize(1, 20.0f);
                    this.d[i7].setMaxLines(1);
                    this.d[i7].setTypeface(bm.o());
                    this.d[i7].setPadding(0, 0, 0, 0);
                    this.d[i7].setGravity(49);
                    EditTextBoldCursor[] editTextBoldCursorArr3 = this.d;
                    if (i3 == 3) {
                        editTextBoldCursorArr3[i7].setEnabled(false);
                        this.d[i7].setInputType(0);
                        this.d[i7].setVisibility(8);
                    } else {
                        editTextBoldCursorArr3[i7].setInputType(3);
                    }
                    this.c.addView(this.d[i7], x2f.t(34, 36, 1, 0, 0, i7 != this.P - 1 ? 7 : 0, 0));
                    this.d[i7].addTextChangedListener(new i98(this, i7));
                    this.d[i7].setOnKeyListener(new View.OnKeyListener() { // from class: h98
                        @Override // android.view.View.OnKeyListener
                        public final boolean onKey(View view, int i9, KeyEvent keyEvent) {
                            if (i9 != 67) {
                                return false;
                            }
                            k98 k98Var = k98.this;
                            EditTextBoldCursor[] editTextBoldCursorArr4 = k98Var.d;
                            int i10 = i7;
                            if (editTextBoldCursorArr4[i10].length() != 0 || i10 <= 0) {
                                return false;
                            }
                            int i11 = i10 - 1;
                            EditTextBoldCursor editTextBoldCursor2 = k98Var.d[i11];
                            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                            k98Var.d[i11].requestFocus();
                            k98Var.d[i11].dispatchKeyEvent(keyEvent);
                            return true;
                        }
                    });
                    this.d[i7].setOnEditorActionListener(new t6(this, (byte) 19));
                    i7++;
                }
            }
            l98 l98Var = this.s;
            if (l98Var != null) {
                l98Var.setVisibility(this.N != 0 ? 0 : 8);
            }
            if (this.a == null) {
                return;
            }
            String k = c4c.k(new StringBuilder("+"), this.a, sf8.g());
            if (i3 == 2) {
                charSequence = bm.V2(fi6.a0("SentSmsCode", null, 2131745201, fi6.a(k)));
            } else if (i3 == 3) {
                charSequence = bm.V2(fi6.a0("SentCallCode", null, 2131745204, fi6.a(k)));
            } else if (i3 == 4) {
                charSequence = bm.V2(fi6.a0("SentCallOnly", null, 2131745203, fi6.a(k)));
            }
            this.e.setText(charSequence);
            EditTextBoldCursor[] editTextBoldCursorArr4 = this.d;
            if (i3 != 3) {
                bm.H3(editTextBoldCursorArr4[0]);
                this.d[0].requestFocus();
            } else {
                bm.w1(editTextBoldCursorArr4[0]);
            }
            r();
            q();
            this.G = System.currentTimeMillis();
            ac acVar = this.r;
            ac acVar2 = this.n;
            if (i3 == 3) {
                int i9 = this.N;
                i = 2;
                if (i9 == 4 || i9 == 2) {
                    acVar.setVisibility(8);
                    acVar2.setVisibility(0);
                    int i10 = this.N;
                    if (i10 == 4) {
                        acVar2.setText(fi6.a0("CallText", null, 2131752576, 1, 0));
                    } else if (i10 == 2) {
                        acVar2.setText(fi6.a0("SmsText", null, 2131744929, 1, 0));
                    }
                    p();
                    return;
                }
            } else {
                i = 2;
            }
            if (i3 == i) {
                int i11 = this.N;
                i2 = 0;
                if (i11 == 4 || i11 == 3) {
                    Object[] objArr = new Object[i];
                    objArr[0] = 2;
                    objArr[1] = 0;
                    acVar2.setText(fi6.a0("CallText", null, 2131752576, objArr));
                    acVar.setVisibility(this.E < 1000 ? 0 : 8);
                    acVar2.setVisibility(this.E < 1000 ? 8 : 0);
                    p();
                    return;
                }
            } else {
                i2 = 0;
            }
            if (i3 != 4 || this.N != 2) {
                acVar2.setVisibility(8);
                acVar.setVisibility(8);
                o();
                return;
            }
            Object[] objArr2 = new Object[2];
            objArr2[i2] = 2;
            objArr2[1] = 0;
            acVar2.setText(fi6.a0("SmsText", null, 2131744929, objArr2));
            acVar.setVisibility(this.E < 1000 ? i2 : 8);
            acVar2.setVisibility(this.E < 1000 ? 8 : i2);
            p();
        }
    }

    public final void o() {
        if (this.x != null) {
            return;
        }
        this.F = 15000;
        this.x = new Timer();
        this.H = System.currentTimeMillis();
        this.x.schedule(new uz3(this, (byte) 2), 0L, 1000L);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if (this.M == 3 || this.h == null) {
            return;
        }
        int bottom = this.e.getBottom();
        int measuredHeight = getMeasuredHeight() - bottom;
        ac acVar = this.r;
        if (acVar.getVisibility() == 0) {
            int measuredHeight2 = acVar.getMeasuredHeight();
            i5 = (measuredHeight + bottom) - measuredHeight2;
            acVar.layout(acVar.getLeft(), i5, acVar.getRight(), measuredHeight2 + i5);
        } else {
            ac acVar2 = this.n;
            if (acVar2.getVisibility() == 0) {
                int measuredHeight3 = acVar2.getMeasuredHeight();
                i5 = (measuredHeight + bottom) - measuredHeight3;
                acVar2.layout(acVar2.getLeft(), i5, acVar2.getRight(), measuredHeight3 + i5);
            } else {
                i5 = measuredHeight + bottom;
            }
        }
        LinearLayout linearLayout = this.c;
        int measuredHeight4 = linearLayout.getMeasuredHeight();
        int g = zs8.g(i5 - bottom, measuredHeight4, 2, bottom);
        linearLayout.layout(linearLayout.getLeft(), g, linearLayout.getRight(), measuredHeight4 + g);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ImageView imageView;
        super.onMeasure(i, i2);
        if (this.M == 3 || (imageView = this.h) == null) {
            return;
        }
        int M = bm.M(35.0f) + this.e.getMeasuredHeight() + this.f.getMeasuredHeight() + imageView.getMeasuredHeight();
        int M2 = bm.M(80.0f);
        int M3 = bm.M(291.0f);
        o98 o98Var = this.R;
        if (o98Var.t0 - M < M2) {
            setMeasuredDimension(getMeasuredWidth(), M + M2);
        } else {
            setMeasuredDimension(getMeasuredWidth(), Math.min(o98Var.t0, M3));
        }
    }

    public final void p() {
        if (this.w != null) {
            return;
        }
        Timer timer = new Timer();
        this.w = timer;
        timer.schedule(new j98(this), 0L, 1000L);
    }

    public final void q() {
        try {
            synchronized (this.y) {
                Timer timer = this.x;
                if (timer != null) {
                    timer.cancel();
                    this.x = null;
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void r() {
        try {
            synchronized (this.y) {
                Timer timer = this.w;
                if (timer != null) {
                    timer.cancel();
                    this.w = null;
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void s() {
        int i;
        Bundle bundle = new Bundle();
        bundle.putString("phone", this.a);
        this.K = true;
        o98 o98Var = this.R;
        o98Var.C1();
        TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
        tL_auth_resendCode.phone_number = this.a;
        tL_auth_resendCode.phone_code_hash = this.b;
        i = ((e) o98Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new uc5(this, bundle, tL_auth_resendCode, (byte) 25), 2);
    }

    @Override // pwa
    public final void updateColors() {
        try {
            if (this.d == null) {
                return;
            }
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.d;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.setCursorColor(vxb.v0(null, vxb.A6, false));
                }
                i++;
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
