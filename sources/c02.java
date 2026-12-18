// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.NumberTextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class c02 implements TextWatcher {
    public boolean a;
    public boolean b;
    public String c;
    public boolean d;
    public boolean e;
    public final /* synthetic */ ChatActivityEnterView f;

    public c02(ChatActivityEnterView chatActivityEnterView) {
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
        wz1 wz1Var;
        gz1 gz1Var;
        float f = ChatActivityEnterView.j9;
        ChatActivityEnterView chatActivityEnterView = this.f;
        chatActivityEnterView.K();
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
                chatActivityEnterView.G1();
                this.b = false;
            }
            if (this.a) {
                for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                    editable.removeSpan(imageSpan);
                }
                m14.m(editable, chatActivityEnterView.I0.getPaint().getFontMetricsInt(), false, null, 0);
                this.a = false;
            }
        }
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        chatActivityEnterView.h0 = codePointCount;
        int i = chatActivityEnterView.g0;
        if (i > 0) {
            int i2 = i - codePointCount;
            if (i2 <= (chatActivityEnterView.f9 ? 5 : 100)) {
                if (i2 < -9999) {
                    i2 = -9999;
                }
                chatActivityEnterView.Y();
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
                    numberTextView2.setTextColor(chatActivityEnterView.L0(j6c.s6));
                    z = true;
                    if (chatActivityEnterView.i4 != z) {
                        chatActivityEnterView.i4 = z;
                        gz1Var.invalidate();
                    }
                    wz1Var = chatActivityEnterView.q0;
                    if (wz1Var != null) {
                    }
                    chatActivityEnterView.I();
                    if (chatActivityEnterView.S2) {
                        chatActivityEnterView.s0 = true;
                        if (this.e) {
                        }
                    }
                    chatActivityEnterView.f2(chatActivityEnterView.a0 <= 2 && !TextUtils.isEmpty(editable.toString().trim()));
                    chatActivityEnterView.M(true);
                    chatActivityEnterView.m2(chatActivityEnterView.a0 <= 2 && !TextUtils.isEmpty(editable.toString().trim()));
                }
                numberTextView2.setTextColor(chatActivityEnterView.L0(j6c.j7));
                z = false;
                if (chatActivityEnterView.i4 != z && (gz1Var = chatActivityEnterView.x2) != null) {
                    chatActivityEnterView.i4 = z;
                    gz1Var.invalidate();
                }
                wz1Var = chatActivityEnterView.q0;
                if (wz1Var != null) {
                    wz1Var.c();
                }
                chatActivityEnterView.I();
                if (chatActivityEnterView.S2 && !chatActivityEnterView.s0 && !ep7.s1(chatActivityEnterView.U).N3() && !ztc.h(chatActivityEnterView.U).p() && chatActivityEnterView.h0 > ep7.s1(chatActivityEnterView.U).q4.q1.f() && chatActivityEnterView.h0 < ep7.s1(chatActivityEnterView.U).q4.r1.f()) {
                    chatActivityEnterView.s0 = true;
                    if (this.e) {
                        chatActivityEnterView.h2();
                    } else {
                        cm.g3(new fq1(this, (byte) 15), 300L);
                    }
                }
                chatActivityEnterView.f2(chatActivityEnterView.a0 <= 2 && !TextUtils.isEmpty(editable.toString().trim()));
                chatActivityEnterView.M(true);
                chatActivityEnterView.m2(chatActivityEnterView.a0 <= 2 && !TextUtils.isEmpty(editable.toString().trim()));
            }
        }
        NumberTextView numberTextView3 = chatActivityEnterView.f0;
        if (numberTextView3 != null) {
            numberTextView3.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new fa1(this, (byte) 12));
        }
        z = true;
        if (chatActivityEnterView.i4 != z) {
        }
        wz1Var = chatActivityEnterView.q0;
        if (wz1Var != null) {
        }
        chatActivityEnterView.I();
        if (chatActivityEnterView.S2) {
        }
        chatActivityEnterView.f2(chatActivityEnterView.a0 <= 2 && !TextUtils.isEmpty(editable.toString().trim()));
        chatActivityEnterView.M(true);
        chatActivityEnterView.m2(chatActivityEnterView.a0 <= 2 && !TextUtils.isEmpty(editable.toString().trim()));
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ns3 ns3Var;
        if (this.d) {
            return;
        }
        ChatActivityEnterView chatActivityEnterView = this.f;
        if (chatActivityEnterView.x3) {
            if (chatActivityEnterView.o1 && (ns3Var = chatActivityEnterView.m1) != null && ns3Var.r()) {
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
        s02 s02Var = chatActivityEnterView.Y0;
        boolean z = (s02Var == null ? ep7.d1().getInt("selected_page", 0) : s02Var.getCurrentPage()) != 0 && (chatActivityEnterView.B3 || chatActivityEnterView.C3);
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        if (i2 != 0 ? isEmpty : !isEmpty) {
            if (z) {
                chatActivityEnterView.Q1(false, true);
            }
        }
        if (chatActivityEnterView.a0 != chatActivityEnterView.I0.getLineCount()) {
            this.e = (chatActivityEnterView.I0.getLineCount() >= 4) != (chatActivityEnterView.a0 >= 4);
            if (!chatActivityEnterView.W && chatActivityEnterView.I0.getMeasuredWidth() > 0) {
                chatActivityEnterView.j1(chatActivityEnterView.a0, chatActivityEnterView.I0.getLineCount());
            }
            int lineCount = chatActivityEnterView.I0.getLineCount();
            chatActivityEnterView.a0 = lineCount;
            chatActivityEnterView.f2((lineCount <= 2 || charSequence == null || TextUtils.isEmpty(charSequence.toString().trim())) ? false : true);
            chatActivityEnterView.m2((chatActivityEnterView.a0 <= 2 || charSequence == null || TextUtils.isEmpty(charSequence.toString().trim())) ? false : true);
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
        chatActivityEnterView.P(true);
        CharSequence p1 = cm.p1(charSequence.toString());
        if (chatActivityEnterView.R3 != null && !chatActivityEnterView.J3) {
            int i4 = i3 + 1;
            if (i2 > i4 || i3 - i2 > 2 || TextUtils.isEmpty(charSequence)) {
                chatActivityEnterView.Q3 = true;
            }
            chatActivityEnterView.R3.C0(charSequence, i2 > i4 || i3 - i2 > 2, false);
        }
        if (chatActivityEnterView.K3 != 2 && i3 - i2 > 1) {
            this.a = true;
        }
        if (chatActivityEnterView.R2 == null && !chatActivityEnterView.Z2 && p1.length() != 0 && chatActivityEnterView.u3 < System.currentTimeMillis() - 5000 && !chatActivityEnterView.J3) {
            chatActivityEnterView.u3 = System.currentTimeMillis();
            c12 c12Var = chatActivityEnterView.R3;
            if (c12Var != null) {
                c12Var.c1();
            }
        }
        chatActivityEnterView.K2();
    }
}
