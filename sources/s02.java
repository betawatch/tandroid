// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class s02 implements TextWatcher {
    public boolean a;
    public boolean b;
    public String c;
    public boolean d;
    public boolean e;
    public final /* synthetic */ ChatActivityEnterView f;

    public s02(ChatActivityEnterView chatActivityEnterView) {
        this.f = chatActivityEnterView;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a0  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void afterTextChanged(Editable editable) {
        boolean z;
        m02 m02Var;
        wz1 wz1Var;
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.f;
        chatActivityEnterView.L();
        if (this.d) {
            return;
        }
        if (this.c != null) {
            this.d = true;
            editable.replace(0, editable.length(), this.c);
            this.c = null;
            this.d = false;
            return;
        }
        if (chatActivityEnterView.K3 == 0) {
            if (this.b) {
                chatActivityEnterView.K1();
                this.b = false;
            }
            if (this.a) {
                for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                    editable.removeSpan(imageSpan);
                }
                o24.m(editable, chatActivityEnterView.I0.getPaint().getFontMetricsInt(), false, null, 0);
                this.a = false;
            }
        }
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        chatActivityEnterView.h0 = codePointCount;
        int i = chatActivityEnterView.g0;
        if (i > 0) {
            int i2 = i - codePointCount;
            if (i2 <= (chatActivityEnterView.o9 ? 5 : 100)) {
                if (i2 < -9999) {
                    i2 = -9999;
                }
                chatActivityEnterView.Z();
                NumberTextView numberTextView = chatActivityEnterView.f0;
                numberTextView.a(i2, numberTextView.getVisibility() == 0);
                if (chatActivityEnterView.f0.getVisibility() != 0) {
                    chatActivityEnterView.f0.setVisibility(0);
                    chatActivityEnterView.f0.setAlpha(0.0f);
                    chatActivityEnterView.f0.setScaleX(0.5f);
                    chatActivityEnterView.f0.setScaleY(0.5f);
                }
                chatActivityEnterView.f0.animate().setListener(null).cancel();
                chatActivityEnterView.f0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                NumberTextView numberTextView2 = chatActivityEnterView.f0;
                if (i2 >= 0) {
                    numberTextView2.setTextColor(chatActivityEnterView.M0(fqd.s6));
                    z = true;
                    if (chatActivityEnterView.i4 != z) {
                        chatActivityEnterView.i4 = z;
                        wz1Var.invalidate();
                    }
                    m02Var = chatActivityEnterView.q0;
                    if (m02Var != null) {
                    }
                    chatActivityEnterView.J();
                    if (chatActivityEnterView.S2) {
                        chatActivityEnterView.s0 = true;
                        if (this.e) {
                        }
                    }
                    chatActivityEnterView.j2(chatActivityEnterView.a0 <= 2 && !TextUtils.isEmpty(editable.toString().trim()));
                    chatActivityEnterView.M(true);
                    chatActivityEnterView.q2(chatActivityEnterView.a0 <= 2 && !TextUtils.isEmpty(editable.toString().trim()));
                }
                numberTextView2.setTextColor(chatActivityEnterView.M0(fqd.j7));
                z = false;
                if (chatActivityEnterView.i4 != z && (wz1Var = chatActivityEnterView.x2) != null) {
                    chatActivityEnterView.i4 = z;
                    wz1Var.invalidate();
                }
                m02Var = chatActivityEnterView.q0;
                if (m02Var != null) {
                    m02Var.c();
                }
                chatActivityEnterView.J();
                if (chatActivityEnterView.S2 && !chatActivityEnterView.s0 && !wp7.w1(chatActivityEnterView.U).T3() && !aee.h(chatActivityEnterView.U).p() && chatActivityEnterView.h0 > wp7.w1(chatActivityEnterView.U).r4.w1.f() && chatActivityEnterView.h0 < wp7.w1(chatActivityEnterView.U).r4.x1.f()) {
                    chatActivityEnterView.s0 = true;
                    if (this.e) {
                        chatActivityEnterView.l2();
                    } else {
                        an.i3(new sq1(this, (byte) 17), 300L);
                    }
                }
                chatActivityEnterView.j2(chatActivityEnterView.a0 <= 2 && !TextUtils.isEmpty(editable.toString().trim()));
                chatActivityEnterView.M(true);
                chatActivityEnterView.q2(chatActivityEnterView.a0 <= 2 && !TextUtils.isEmpty(editable.toString().trim()));
            }
        }
        NumberTextView numberTextView3 = chatActivityEnterView.f0;
        if (numberTextView3 != null) {
            numberTextView3.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new k01(this, (byte) 14));
        }
        z = true;
        if (chatActivityEnterView.i4 != z) {
        }
        m02Var = chatActivityEnterView.q0;
        if (m02Var != null) {
        }
        chatActivityEnterView.J();
        if (chatActivityEnterView.S2) {
        }
        chatActivityEnterView.j2(chatActivityEnterView.a0 <= 2 && !TextUtils.isEmpty(editable.toString().trim()));
        chatActivityEnterView.M(true);
        chatActivityEnterView.q2(chatActivityEnterView.a0 <= 2 && !TextUtils.isEmpty(editable.toString().trim()));
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        mt3 mt3Var;
        if (this.d) {
            return;
        }
        ChatActivityEnterView chatActivityEnterView = this.f;
        if (chatActivityEnterView.x3) {
            if (chatActivityEnterView.o1 && (mt3Var = chatActivityEnterView.m1) != null && mt3Var.r()) {
                return;
            }
            this.c = charSequence.toString();
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (this.d) {
            return;
        }
        ChatActivityEnterView chatActivityEnterView = this.f;
        i12 i12Var = chatActivityEnterView.Y0;
        boolean z = (i12Var == null ? wp7.f1().getInt("selected_page", 0) : i12Var.getCurrentPage()) != 0 && (chatActivityEnterView.B3 || chatActivityEnterView.C3);
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        if (i2 != 0 ? isEmpty : !isEmpty) {
            if (z) {
                chatActivityEnterView.U1(false, true);
            }
        }
        if (chatActivityEnterView.a0 != chatActivityEnterView.I0.getLineCount()) {
            this.e = (chatActivityEnterView.I0.getLineCount() >= 4) != (chatActivityEnterView.a0 >= 4);
            if (!chatActivityEnterView.W && chatActivityEnterView.I0.getMeasuredWidth() > 0) {
                chatActivityEnterView.n1(chatActivityEnterView.a0, chatActivityEnterView.I0.getLineCount());
            }
            int lineCount = chatActivityEnterView.I0.getLineCount();
            chatActivityEnterView.a0 = lineCount;
            chatActivityEnterView.j2((lineCount <= 2 || charSequence == null || TextUtils.isEmpty(charSequence.toString().trim())) ? false : true);
            chatActivityEnterView.q2((chatActivityEnterView.a0 <= 2 || charSequence == null || TextUtils.isEmpty(charSequence.toString().trim())) ? false : true);
        } else {
            this.e = false;
        }
        if (chatActivityEnterView.K3 == 1) {
            return;
        }
        if (chatActivityEnterView.t3 && !chatActivityEnterView.G0 && !chatActivityEnterView.H0 && !chatActivityEnterView.J3 && !chatActivityEnterView.P2 && chatActivityEnterView.R2 == null && i3 > i2 && charSequence.length() > 0 && charSequence.length() == i + i3 && charSequence.charAt(charSequence.length() - 1) == '\n') {
            this.b = true;
        }
        chatActivityEnterView.P2 = false;
        chatActivityEnterView.R(true);
        CharSequence q1 = an.q1(charSequence.toString());
        if (chatActivityEnterView.R3 != null && !chatActivityEnterView.J3) {
            int i4 = i3 + 1;
            if (i2 > i4 || i3 - i2 > 2 || TextUtils.isEmpty(charSequence)) {
                chatActivityEnterView.Q3 = true;
            }
            chatActivityEnterView.R3.z0(charSequence, i2 > i4 || i3 - i2 > 2, false);
        }
        if (chatActivityEnterView.K3 != 2 && i3 - i2 > 1) {
            this.a = true;
        }
        if (chatActivityEnterView.R2 == null && !chatActivityEnterView.Z2 && q1.length() != 0 && chatActivityEnterView.u3 < System.currentTimeMillis() - 5000 && !chatActivityEnterView.J3) {
            chatActivityEnterView.u3 = System.currentTimeMillis();
            s12 s12Var = chatActivityEnterView.R3;
            if (s12Var != null) {
                s12Var.Z0();
            }
        }
        chatActivityEnterView.Q2();
    }
}
