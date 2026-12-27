// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class o02 extends r12 {
    public boolean k2;
    public float l2;
    public float m2;
    public boolean n2;
    public final /* synthetic */ ChatActivityEnterView o2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o02(ChatActivityEnterView chatActivityEnterView, Context context, bqd bqdVar) {
        super(chatActivityEnterView, context, bqdVar);
        this.o2 = chatActivityEnterView;
        this.k2 = true;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, r04, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ChatActivityEnterView chatActivityEnterView = this.o2;
        qx1 qx1Var = chatActivityEnterView.H3;
        View view = chatActivityEnterView.v6;
        if (view != null) {
            setWindowView(view);
        } else if (qx1Var == null || qx1Var.getParentLayout() == null || !((ActionBarLayout) qx1Var.getParentLayout()).b) {
            setWindowView(chatActivityEnterView.G3.getWindow().getDecorView());
        } else {
            setWindowView(qx1Var.getParentLayout().getWindow().getDecorView());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0375 A[EDGE_INSN: B:100:0x0375->B:84:0x0375 BREAK  A[LOOP:1: B:68:0x0300->B:80:0x0300], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02fe A[EDGE_INSN: B:101:0x02fe->B:67:0x02fe BREAK  A[LOOP:0: B:49:0x026c->B:58:0x026c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0394  */
    @Override // n04, org.telegram.ui.Components.EditTextBoldCursor, r04, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        eu3 eu3Var;
        boolean z;
        Canvas canvas2;
        int i;
        ChatActivityEnterView chatActivityEnterView;
        int i2;
        float f;
        float f2;
        float f3;
        float f4;
        int i3;
        int i4;
        float f5;
        float f6;
        ChatActivityEnterView chatActivityEnterView2 = this.o2;
        eu3 eu3Var2 = chatActivityEnterView2.B6;
        if (eu3Var2 == null || !eu3Var2.d) {
            mt3 mt3Var = chatActivityEnterView2.m1;
            if (mt3Var == null) {
                eu3Var = null;
                z = eu3Var == null && eu3Var.d && getLayout() != null;
                float totalPaddingLeft = getTotalPaddingLeft();
                float offsetY = getOffsetY() + getTotalPaddingTop();
                if (z) {
                    canvas2 = canvas;
                    i = -1;
                } else {
                    int width = getLayout().getWidth();
                    int height = getLayout().getHeight();
                    eu3Var.getClass();
                    canvas2 = canvas;
                    i = canvas2.saveLayer(totalPaddingLeft - an.M(8.0f), offsetY - an.M(40.0f), width + totalPaddingLeft + an.M(8.0f), an.M(40.0f) + height + offsetY, null);
                }
                super.onDraw(canvas);
                if (z) {
                    chatActivityEnterView = chatActivityEnterView2;
                } else {
                    int width2 = getLayout().getWidth();
                    int height2 = getLayout().getHeight();
                    LinearGradient linearGradient = eu3Var.r;
                    o02 o02Var = eu3Var.b;
                    int[] iArr = eu3Var.A;
                    LinearGradient linearGradient2 = eu3Var.s;
                    float f7 = eu3Var.B;
                    Paint paint = eu3Var.q;
                    LinearGradient linearGradient3 = eu3Var.t;
                    Paint paint2 = eu3Var.p;
                    wdb wdbVar = eu3Var.c;
                    int i5 = i;
                    if (eu3Var.I) {
                        i2 = width2;
                    } else {
                        eu3Var.I = true;
                        i2 = width2;
                        if (eu3Var.D) {
                            eu3Var.e = SystemClock.uptimeMillis();
                        }
                        Runnable runnable = eu3Var.H;
                        eu3Var.H = null;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                    float uptimeMillis = (SystemClock.uptimeMillis() - eu3Var.e) / 1000.0f;
                    float d = eu3Var.d(uptimeMillis);
                    float d2 = eu3Var.d(uptimeMillis - eu3Var.F);
                    float f8 = -an.M(8.0f);
                    float f9 = -an.M(40.0f);
                    float M = an.M(8.0f) + i2;
                    float M2 = an.M(40.0f) + height2;
                    canvas2.save();
                    canvas2.translate(totalPaddingLeft, offsetY);
                    if (eu3Var.C) {
                        float d3 = eu3Var.d(uptimeMillis - 0.28f);
                        f3 = 1.0f;
                        f = M;
                        eu3Var.e(linearGradient3, d3, Math.max(d3 + 1.0f, eu3Var.d(uptimeMillis - 0.12f)));
                        f2 = M2;
                        float f10 = uptimeMillis - (eu3Var.a / 1000.0f);
                        paint.setAlpha(f10 <= 0.0f ? q28.d4 : (int) (Math.max(0.0f, 1.0f - (f10 / 0.18f)) * 255.0f));
                    } else {
                        f = M;
                        f2 = M2;
                        f3 = 1.0f;
                        eu3Var.e(linearGradient3, d2 - an.M(48.0f), d2);
                    }
                    paint.setShader(linearGradient3);
                    chatActivityEnterView = chatActivityEnterView2;
                    float f11 = f;
                    float f12 = f2;
                    canvas.drawRect(f8, f9, f11, f12, paint);
                    if (eu3Var.C) {
                        float f13 = eu3Var.E;
                        eu3Var.e(linearGradient2, d - f13, f13 + d);
                    } else {
                        eu3Var.e(linearGradient2, d2 - f7, d2);
                    }
                    paint2.setShader(linearGradient2);
                    canvas.drawRect(f8, f9, f11, f12, paint2);
                    canvas.restore();
                    canvas.restoreToCount(i5);
                    o02Var.getLocationInWindow(iArr);
                    eu3Var.z = eu3Var.y - ((g09.B(o02Var) ? o02Var.getOffsetY() : 0.0f) + ((o02Var.getTotalPaddingTop() + iArr[1]) - o02Var.getScrollY()));
                    canvas.save();
                    canvas.translate(totalPaddingLeft, offsetY + eu3Var.z);
                    if (eu3Var.h != null) {
                        if (d - (eu3Var.C ? eu3Var.E : f7) < eu3Var.g) {
                            int saveLayer = canvas.saveLayer(f8, eu3Var.w - an.M(2.0f), Math.max(f11, eu3Var.h.getWidth()), an.M(2.0f) + eu3Var.w + eu3Var.x, null);
                            f4 = 0.0f;
                            canvas.drawBitmap(eu3Var.h, 0.0f, 0.0f, eu3Var.o);
                            if (eu3Var.C) {
                                float f14 = eu3Var.E;
                                eu3Var.e(linearGradient, d - f14, f14 + d);
                            } else {
                                eu3Var.e(linearGradient, d, d + f7);
                            }
                            paint2.setShader(linearGradient);
                            canvas.drawRect(f8, f9, Math.max(f11, eu3Var.h.getWidth()), Math.max(f12, an.M(40.0f) + eu3Var.h.getHeight()), paint2);
                            canvas.restoreToCount(saveLayer);
                            float f15 = an.p;
                            float max = Math.max(0.05f, (eu3Var.a - (SystemClock.uptimeMillis() - eu3Var.e)) / 1000.0f);
                            while (true) {
                                i3 = eu3Var.m;
                                if (i3 < eu3Var.k) {
                                    break;
                                }
                                float[] fArr = eu3Var.i;
                                int i6 = i3 * 3;
                                if (fArr[i6 + 2] > d) {
                                    break;
                                }
                                eu3Var.m = i3 + 1;
                                if (!eu3Var.C) {
                                    wdbVar.h(fArr[i6], fArr[i6 + 1], ((wdbVar.d() * 34.0f) + 10.0f) * f15, (-((wdbVar.d() * 20.0f) + 6.0f)) * f15, Math.min(max, (wdbVar.d() * 0.3f) + 0.26f), 0.0f);
                                } else if (wdbVar.d() >= 0.45f) {
                                    float[] fArr2 = eu3Var.i;
                                    wdbVar.h(fArr2[i6], fArr2[i6 + 1], ((wdbVar.d() * 60.0f) + 26.0f) * f15, (-((wdbVar.d() * 44.0f) + 10.0f)) * f15, Math.min(max, (wdbVar.d() * 0.14f) + 0.12f), 0.0f);
                                }
                            }
                            while (true) {
                                i4 = eu3Var.n;
                                if (i4 < eu3Var.l) {
                                    break;
                                }
                                float[] fArr3 = eu3Var.j;
                                int i7 = i4 * 3;
                                if (fArr3[i7 + 2] > d) {
                                    break;
                                }
                                float f16 = fArr3[i7];
                                int i8 = i7 + 1;
                                float f17 = fArr3[i8] - eu3Var.z;
                                eu3Var.n = i4 + 1;
                                float scrollY = o02Var.getScrollY();
                                if (eu3Var.j[i8] >= scrollY - an.M(2.0f) && eu3Var.j[i8] <= scrollY + eu3Var.x + an.M(2.0f)) {
                                    wdbVar.i((((wdbVar.d() * 16.0f) + 6.0f) * f15) + f16, ((wdbVar.d() - 0.5f) * 14.0f * f15) + f17, f16, f17, Math.min(max, (wdbVar.d() * 0.08f) + eu3Var.F + 0.04f));
                                }
                            }
                            wdbVar.b(canvas, f3);
                            canvas.restore();
                            f5 = uptimeMillis * 1000.0f;
                            f6 = eu3Var.a;
                            if (eu3Var.C) {
                                f4 = 180.0f;
                            }
                            if (f5 < f6 + f4) {
                                eu3Var.c();
                            } else {
                                o02Var.invalidate();
                            }
                        }
                    }
                    f4 = 0.0f;
                    float f152 = an.p;
                    float max2 = Math.max(0.05f, (eu3Var.a - (SystemClock.uptimeMillis() - eu3Var.e)) / 1000.0f);
                    while (true) {
                        i3 = eu3Var.m;
                        if (i3 < eu3Var.k) {
                        }
                    }
                    while (true) {
                        i4 = eu3Var.n;
                        if (i4 < eu3Var.l) {
                        }
                    }
                    wdbVar.b(canvas, f3);
                    canvas.restore();
                    f5 = uptimeMillis * 1000.0f;
                    f6 = eu3Var.a;
                    if (eu3Var.C) {
                    }
                    if (f5 < f6 + f4) {
                    }
                }
                if (getLayout() == null && this.k2) {
                    this.k2 = false;
                    chatActivityEnterView.R(true);
                    return;
                }
            }
            eu3Var2 = mt3Var.a;
        }
        eu3Var = eu3Var2;
        if (eu3Var == null) {
        }
        float totalPaddingLeft2 = getTotalPaddingLeft();
        float offsetY2 = getOffsetY() + getTotalPaddingTop();
        if (z) {
        }
        super.onDraw(canvas);
        if (z) {
        }
        if (getLayout() == null) {
        }
    }

    @Override // r12, n04, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.o2;
        if (chatActivityEnterView.a0 != chatActivityEnterView.I0.getLineCount()) {
            boolean z = false;
            chatActivityEnterView.j2((chatActivityEnterView.I0.getLineCount() <= 2 || chatActivityEnterView.I0.getText() == null || TextUtils.isEmpty(chatActivityEnterView.I0.getText().toString().trim())) ? false : true);
            if (chatActivityEnterView.I0.getLineCount() > 2 && chatActivityEnterView.I0.getText() != null && !TextUtils.isEmpty(chatActivityEnterView.I0.getText().toString().trim())) {
                z = true;
            }
            chatActivityEnterView.q2(z);
        }
    }

    @Override // r12, n04, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            float f = ChatActivityEnterView.s9;
            ChatActivityEnterView chatActivityEnterView = this.o2;
            if (chatActivityEnterView.I0 != null) {
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) chatActivityEnterView.getContext().getSystemService("clipboard");
                    ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() >= 1 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                        String htmlText = primaryClip.getItemAt(0).getHtmlText();
                        if (!TextUtils.isEmpty(htmlText)) {
                            HashMap hashMap = new HashMap();
                            ArrayList z = bz9.z(htmlText, hashMap);
                            if (!z.isEmpty()) {
                                if (a0a.d(z, hashMap)) {
                                    wp7.w1(chatActivityEnterView.U);
                                    boolean z2 = z31.a;
                                    int max = Math.max(0, chatActivityEnterView.I0.getSelectionStart());
                                    int min = Math.min(chatActivityEnterView.I0.getText().length(), chatActivityEnterView.I0.getSelectionEnd());
                                    chatActivityEnterView.x1(chatActivityEnterView.I0.getText().subSequence(0, Math.min(max, min)), chatActivityEnterView.I0.getText().subSequence(Math.max(max, min), chatActivityEnterView.I0.getText().length()), htmlText);
                                    return true;
                                }
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0a.f(z, false));
                                o24.m(spannableStringBuilder, chatActivityEnterView.I0.getPaint().getFontMetricsInt(), false, null, 0);
                                ao[] aoVarArr = (ao[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ao.class);
                                if (aoVarArr != null) {
                                    for (ao aoVar : aoVarArr) {
                                        aoVar.applyFontMetrics(chatActivityEnterView.I0.getPaint().getFontMetricsInt(), pn.f());
                                    }
                                }
                                int max2 = Math.max(0, chatActivityEnterView.I0.getSelectionStart());
                                int min2 = Math.min(chatActivityEnterView.I0.getText().length(), chatActivityEnterView.I0.getSelectionEnd());
                                fi9[] fi9VarArr = (fi9[]) chatActivityEnterView.I0.getText().getSpans(max2, min2, fi9.class);
                                if (fi9VarArr == null || fi9VarArr.length <= 0) {
                                    gi9.c(spannableStringBuilder);
                                } else {
                                    fi9[] fi9VarArr2 = (fi9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), fi9.class);
                                    for (int i2 = 0; i2 < fi9VarArr2.length; i2++) {
                                        spannableStringBuilder.removeSpan(fi9VarArr2[i2]);
                                        spannableStringBuilder.removeSpan(fi9VarArr2[i2].a);
                                    }
                                }
                                o02 o02Var = chatActivityEnterView.I0;
                                o02Var.setText(o02Var.getText().replace(max2, min2, spannableStringBuilder));
                                chatActivityEnterView.I0.setSelection(Math.min(max2 + spannableStringBuilder.length(), chatActivityEnterView.I0.getText().length()));
                                return true;
                            }
                        }
                    }
                } catch (Exception e) {
                    lk4.g(e, true);
                }
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // r12, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ChatActivityEnterView chatActivityEnterView = this.o2;
        if (!chatActivityEnterView.B()) {
            if (motionEvent.getAction() == 0 && chatActivityEnterView.R3 != null) {
                hrd.l(this, 36, fqd.gg, chatActivityEnterView.N4);
                chatActivityEnterView.R3.F0();
            }
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            this.l2 = motionEvent.getX();
            this.m2 = motionEvent.getY();
            this.n2 = true;
        } else if (this.n2 && motionEvent.getAction() == 2) {
            if (Math.abs(motionEvent.getX() - this.l2) > an.e || Math.abs(motionEvent.getY() - this.m2) > an.e) {
                this.n2 = false;
            }
        } else if (this.n2) {
            if (chatActivityEnterView.R3 != null) {
                hrd.l(this, 36, fqd.gg, chatActivityEnterView.N4);
                chatActivityEnterView.R3.F0();
            }
            o02 o02Var = chatActivityEnterView.I0;
            if (o02Var != null && !an.J3(o02Var)) {
                chatActivityEnterView.I0.clearFocus();
                chatActivityEnterView.I0.requestFocus();
            }
        }
        return this.n2;
    }

    @Override // r12, r04
    public final void setOffsetY(float f) {
        super.setOffsetY(f);
        this.o2.q2.invalidate();
    }
}
