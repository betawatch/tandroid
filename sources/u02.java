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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class u02 extends x12 {
    public boolean k2;
    public float l2;
    public float m2;
    public boolean n2;
    public final /* synthetic */ ChatActivityEnterView o2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u02(ChatActivityEnterView chatActivityEnterView, Context context, z6c z6cVar) {
        super(chatActivityEnterView, context, z6cVar);
        this.o2 = chatActivityEnterView;
        this.k2 = true;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, v04, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ChatActivityEnterView chatActivityEnterView = this.o2;
        wx1 wx1Var = chatActivityEnterView.H3;
        View view = chatActivityEnterView.v6;
        if (view != null) {
            setWindowView(view);
        } else if (wx1Var == null || wx1Var.getParentLayout() == null || !((ActionBarLayout) wx1Var.getParentLayout()).b) {
            setWindowView(chatActivityEnterView.G3.getWindow().getDecorView());
        } else {
            setWindowView(wx1Var.getParentLayout().getWindow().getDecorView());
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
    @Override // r04, org.telegram.ui.Components.EditTextBoldCursor, v04, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        ju3 ju3Var;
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
        ju3 ju3Var2 = chatActivityEnterView2.B6;
        if (ju3Var2 == null || !ju3Var2.d) {
            st3 st3Var = chatActivityEnterView2.m1;
            if (st3Var == null) {
                ju3Var = null;
                z = ju3Var == null && ju3Var.d && getLayout() != null;
                float totalPaddingLeft = getTotalPaddingLeft();
                float offsetY = getOffsetY() + getTotalPaddingTop();
                if (z) {
                    canvas2 = canvas;
                    i = -1;
                } else {
                    int width = getLayout().getWidth();
                    int height = getLayout().getHeight();
                    ju3Var.getClass();
                    canvas2 = canvas;
                    i = canvas2.saveLayer(totalPaddingLeft - cn.M(8.0f), offsetY - cn.M(40.0f), width + totalPaddingLeft + cn.M(8.0f), cn.M(40.0f) + height + offsetY, null);
                }
                super.onDraw(canvas);
                if (z) {
                    chatActivityEnterView = chatActivityEnterView2;
                } else {
                    int width2 = getLayout().getWidth();
                    int height2 = getLayout().getHeight();
                    LinearGradient linearGradient = ju3Var.r;
                    u02 u02Var = ju3Var.b;
                    int[] iArr = ju3Var.A;
                    LinearGradient linearGradient2 = ju3Var.s;
                    float f7 = ju3Var.B;
                    Paint paint = ju3Var.q;
                    LinearGradient linearGradient3 = ju3Var.t;
                    Paint paint2 = ju3Var.p;
                    ceb cebVar = ju3Var.c;
                    int i5 = i;
                    if (ju3Var.I) {
                        i2 = width2;
                    } else {
                        ju3Var.I = true;
                        i2 = width2;
                        if (ju3Var.D) {
                            ju3Var.e = SystemClock.uptimeMillis();
                        }
                        Runnable runnable = ju3Var.H;
                        ju3Var.H = null;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                    float uptimeMillis = (SystemClock.uptimeMillis() - ju3Var.e) / 1000.0f;
                    float d = ju3Var.d(uptimeMillis);
                    float d2 = ju3Var.d(uptimeMillis - ju3Var.F);
                    float f8 = -cn.M(8.0f);
                    float f9 = -cn.M(40.0f);
                    float M = cn.M(8.0f) + i2;
                    float M2 = cn.M(40.0f) + height2;
                    canvas2.save();
                    canvas2.translate(totalPaddingLeft, offsetY);
                    if (ju3Var.C) {
                        float d3 = ju3Var.d(uptimeMillis - 0.28f);
                        f3 = 1.0f;
                        f = M;
                        ju3Var.e(linearGradient3, d3, Math.max(d3 + 1.0f, ju3Var.d(uptimeMillis - 0.12f)));
                        f2 = M2;
                        float f10 = uptimeMillis - (ju3Var.a / 1000.0f);
                        paint.setAlpha(f10 <= 0.0f ? v28.d4 : (int) (Math.max(0.0f, 1.0f - (f10 / 0.18f)) * 255.0f));
                    } else {
                        f = M;
                        f2 = M2;
                        f3 = 1.0f;
                        ju3Var.e(linearGradient3, d2 - cn.M(48.0f), d2);
                    }
                    paint.setShader(linearGradient3);
                    chatActivityEnterView = chatActivityEnterView2;
                    float f11 = f;
                    float f12 = f2;
                    canvas.drawRect(f8, f9, f11, f12, paint);
                    if (ju3Var.C) {
                        float f13 = ju3Var.E;
                        ju3Var.e(linearGradient2, d - f13, f13 + d);
                    } else {
                        ju3Var.e(linearGradient2, d2 - f7, d2);
                    }
                    paint2.setShader(linearGradient2);
                    canvas.drawRect(f8, f9, f11, f12, paint2);
                    canvas.restore();
                    canvas.restoreToCount(i5);
                    u02Var.getLocationInWindow(iArr);
                    ju3Var.z = ju3Var.y - ((k09.B(u02Var) ? u02Var.getOffsetY() : 0.0f) + ((u02Var.getTotalPaddingTop() + iArr[1]) - u02Var.getScrollY()));
                    canvas.save();
                    canvas.translate(totalPaddingLeft, offsetY + ju3Var.z);
                    if (ju3Var.h != null) {
                        if (d - (ju3Var.C ? ju3Var.E : f7) < ju3Var.g) {
                            int saveLayer = canvas.saveLayer(f8, ju3Var.w - cn.M(2.0f), Math.max(f11, ju3Var.h.getWidth()), cn.M(2.0f) + ju3Var.w + ju3Var.x, null);
                            f4 = 0.0f;
                            canvas.drawBitmap(ju3Var.h, 0.0f, 0.0f, ju3Var.o);
                            if (ju3Var.C) {
                                float f14 = ju3Var.E;
                                ju3Var.e(linearGradient, d - f14, f14 + d);
                            } else {
                                ju3Var.e(linearGradient, d, d + f7);
                            }
                            paint2.setShader(linearGradient);
                            canvas.drawRect(f8, f9, Math.max(f11, ju3Var.h.getWidth()), Math.max(f12, cn.M(40.0f) + ju3Var.h.getHeight()), paint2);
                            canvas.restoreToCount(saveLayer);
                            float f15 = cn.p;
                            float max = Math.max(0.05f, (ju3Var.a - (SystemClock.uptimeMillis() - ju3Var.e)) / 1000.0f);
                            while (true) {
                                i3 = ju3Var.m;
                                if (i3 < ju3Var.k) {
                                    break;
                                }
                                float[] fArr = ju3Var.i;
                                int i6 = i3 * 3;
                                if (fArr[i6 + 2] > d) {
                                    break;
                                }
                                ju3Var.m = i3 + 1;
                                if (!ju3Var.C) {
                                    cebVar.h(fArr[i6], fArr[i6 + 1], ((cebVar.d() * 34.0f) + 10.0f) * f15, (-((cebVar.d() * 20.0f) + 6.0f)) * f15, Math.min(max, (cebVar.d() * 0.3f) + 0.26f), 0.0f);
                                } else if (cebVar.d() >= 0.45f) {
                                    float[] fArr2 = ju3Var.i;
                                    cebVar.h(fArr2[i6], fArr2[i6 + 1], ((cebVar.d() * 60.0f) + 26.0f) * f15, (-((cebVar.d() * 44.0f) + 10.0f)) * f15, Math.min(max, (cebVar.d() * 0.14f) + 0.12f), 0.0f);
                                }
                            }
                            while (true) {
                                i4 = ju3Var.n;
                                if (i4 < ju3Var.l) {
                                    break;
                                }
                                float[] fArr3 = ju3Var.j;
                                int i7 = i4 * 3;
                                if (fArr3[i7 + 2] > d) {
                                    break;
                                }
                                float f16 = fArr3[i7];
                                int i8 = i7 + 1;
                                float f17 = fArr3[i8] - ju3Var.z;
                                ju3Var.n = i4 + 1;
                                float scrollY = u02Var.getScrollY();
                                if (ju3Var.j[i8] >= scrollY - cn.M(2.0f) && ju3Var.j[i8] <= scrollY + ju3Var.x + cn.M(2.0f)) {
                                    cebVar.i((((cebVar.d() * 16.0f) + 6.0f) * f15) + f16, ((cebVar.d() - 0.5f) * 14.0f * f15) + f17, f16, f17, Math.min(max, (cebVar.d() * 0.08f) + ju3Var.F + 0.04f));
                                }
                            }
                            cebVar.b(canvas, f3);
                            canvas.restore();
                            f5 = uptimeMillis * 1000.0f;
                            f6 = ju3Var.a;
                            if (ju3Var.C) {
                                f4 = 180.0f;
                            }
                            if (f5 < f6 + f4) {
                                ju3Var.c();
                            } else {
                                u02Var.invalidate();
                            }
                        }
                    }
                    f4 = 0.0f;
                    float f152 = cn.p;
                    float max2 = Math.max(0.05f, (ju3Var.a - (SystemClock.uptimeMillis() - ju3Var.e)) / 1000.0f);
                    while (true) {
                        i3 = ju3Var.m;
                        if (i3 < ju3Var.k) {
                        }
                    }
                    while (true) {
                        i4 = ju3Var.n;
                        if (i4 < ju3Var.l) {
                        }
                    }
                    cebVar.b(canvas, f3);
                    canvas.restore();
                    f5 = uptimeMillis * 1000.0f;
                    f6 = ju3Var.a;
                    if (ju3Var.C) {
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
            ju3Var2 = st3Var.a;
        }
        ju3Var = ju3Var2;
        if (ju3Var == null) {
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

    @Override // x12, r04, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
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

    @Override // x12, r04, android.widget.EditText, android.widget.TextView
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
                            ArrayList z = hz9.z(htmlText, hashMap);
                            if (!z.isEmpty()) {
                                if (f0a.d(z, hashMap)) {
                                    cq7.w1(chatActivityEnterView.U);
                                    boolean z2 = e41.a;
                                    int max = Math.max(0, chatActivityEnterView.I0.getSelectionStart());
                                    int min = Math.min(chatActivityEnterView.I0.getText().length(), chatActivityEnterView.I0.getSelectionEnd());
                                    chatActivityEnterView.x1(chatActivityEnterView.I0.getText().subSequence(0, Math.min(max, min)), chatActivityEnterView.I0.getText().subSequence(Math.max(max, min), chatActivityEnterView.I0.getText().length()), htmlText);
                                    return true;
                                }
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(f0a.f(z, false));
                                s24.m(spannableStringBuilder, chatActivityEnterView.I0.getPaint().getFontMetricsInt(), false, null, 0);
                                co[] coVarArr = (co[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), co.class);
                                if (coVarArr != null) {
                                    for (co coVar : coVarArr) {
                                        coVar.applyFontMetrics(chatActivityEnterView.I0.getPaint().getFontMetricsInt(), rn.f());
                                    }
                                }
                                int max2 = Math.max(0, chatActivityEnterView.I0.getSelectionStart());
                                int min2 = Math.min(chatActivityEnterView.I0.getText().length(), chatActivityEnterView.I0.getSelectionEnd());
                                ki9[] ki9VarArr = (ki9[]) chatActivityEnterView.I0.getText().getSpans(max2, min2, ki9.class);
                                if (ki9VarArr == null || ki9VarArr.length <= 0) {
                                    li9.c(spannableStringBuilder);
                                } else {
                                    ki9[] ki9VarArr2 = (ki9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ki9.class);
                                    for (int i2 = 0; i2 < ki9VarArr2.length; i2++) {
                                        spannableStringBuilder.removeSpan(ki9VarArr2[i2]);
                                        spannableStringBuilder.removeSpan(ki9VarArr2[i2].a);
                                    }
                                }
                                u02 u02Var = chatActivityEnterView.I0;
                                u02Var.setText(u02Var.getText().replace(max2, min2, spannableStringBuilder));
                                chatActivityEnterView.I0.setSelection(Math.min(max2 + spannableStringBuilder.length(), chatActivityEnterView.I0.getText().length()));
                                return true;
                            }
                        }
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // x12, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ChatActivityEnterView chatActivityEnterView = this.o2;
        if (!chatActivityEnterView.C()) {
            if (motionEvent.getAction() == 0 && chatActivityEnterView.R3 != null) {
                f8c.l(this, 36, d7c.gg, chatActivityEnterView.N4);
                chatActivityEnterView.R3.I0();
            }
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            this.l2 = motionEvent.getX();
            this.m2 = motionEvent.getY();
            this.n2 = true;
        } else if (this.n2 && motionEvent.getAction() == 2) {
            if (Math.abs(motionEvent.getX() - this.l2) > cn.e || Math.abs(motionEvent.getY() - this.m2) > cn.e) {
                this.n2 = false;
            }
        } else if (this.n2) {
            if (chatActivityEnterView.R3 != null) {
                f8c.l(this, 36, d7c.gg, chatActivityEnterView.N4);
                chatActivityEnterView.R3.I0();
            }
            u02 u02Var = chatActivityEnterView.I0;
            if (u02Var != null && !cn.I3(u02Var)) {
                chatActivityEnterView.I0.clearFocus();
                chatActivityEnterView.I0.requestFocus();
            }
        }
        return this.n2;
    }

    @Override // x12, v04
    public final void setOffsetY(float f) {
        super.setOffsetY(f);
        this.o2.q2.invalidate();
    }
}
