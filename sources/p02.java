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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class p02 extends s12 {
    public boolean k2;
    public float l2;
    public float m2;
    public boolean n2;
    public final /* synthetic */ ChatActivityEnterView o2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p02(ChatActivityEnterView chatActivityEnterView, Context context, krd krdVar) {
        super(chatActivityEnterView, context, krdVar);
        this.o2 = chatActivityEnterView;
        this.k2 = true;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, s04, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ChatActivityEnterView chatActivityEnterView = this.o2;
        rx1 rx1Var = chatActivityEnterView.H3;
        View view = chatActivityEnterView.v6;
        if (view != null) {
            setWindowView(view);
        } else if (rx1Var == null || rx1Var.getParentLayout() == null || !((ActionBarLayout) rx1Var.getParentLayout()).b) {
            setWindowView(chatActivityEnterView.G3.getWindow().getDecorView());
        } else {
            setWindowView(rx1Var.getParentLayout().getWindow().getDecorView());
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
    @Override // o04, org.telegram.ui.Components.EditTextBoldCursor, s04, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        fu3 fu3Var;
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
        fu3 fu3Var2 = chatActivityEnterView2.B6;
        if (fu3Var2 == null || !fu3Var2.d) {
            nt3 nt3Var = chatActivityEnterView2.m1;
            if (nt3Var == null) {
                fu3Var = null;
                z = fu3Var == null && fu3Var.d && getLayout() != null;
                float totalPaddingLeft = getTotalPaddingLeft();
                float offsetY = getOffsetY() + getTotalPaddingTop();
                if (z) {
                    canvas2 = canvas;
                    i = -1;
                } else {
                    int width = getLayout().getWidth();
                    int height = getLayout().getHeight();
                    fu3Var.getClass();
                    canvas2 = canvas;
                    i = canvas2.saveLayer(totalPaddingLeft - an.M(8.0f), offsetY - an.M(40.0f), width + totalPaddingLeft + an.M(8.0f), an.M(40.0f) + height + offsetY, null);
                }
                super.onDraw(canvas);
                if (z) {
                    chatActivityEnterView = chatActivityEnterView2;
                } else {
                    int width2 = getLayout().getWidth();
                    int height2 = getLayout().getHeight();
                    LinearGradient linearGradient = fu3Var.r;
                    p02 p02Var = fu3Var.b;
                    int[] iArr = fu3Var.A;
                    LinearGradient linearGradient2 = fu3Var.s;
                    float f7 = fu3Var.B;
                    Paint paint = fu3Var.q;
                    LinearGradient linearGradient3 = fu3Var.t;
                    Paint paint2 = fu3Var.p;
                    veb vebVar = fu3Var.c;
                    int i5 = i;
                    if (fu3Var.I) {
                        i2 = width2;
                    } else {
                        fu3Var.I = true;
                        i2 = width2;
                        if (fu3Var.D) {
                            fu3Var.e = SystemClock.uptimeMillis();
                        }
                        Runnable runnable = fu3Var.H;
                        fu3Var.H = null;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                    float uptimeMillis = (SystemClock.uptimeMillis() - fu3Var.e) / 1000.0f;
                    float d = fu3Var.d(uptimeMillis);
                    float d2 = fu3Var.d(uptimeMillis - fu3Var.F);
                    float f8 = -an.M(8.0f);
                    float f9 = -an.M(40.0f);
                    float M = an.M(8.0f) + i2;
                    float M2 = an.M(40.0f) + height2;
                    canvas2.save();
                    canvas2.translate(totalPaddingLeft, offsetY);
                    if (fu3Var.C) {
                        float d3 = fu3Var.d(uptimeMillis - 0.28f);
                        f3 = 1.0f;
                        f = M;
                        fu3Var.e(linearGradient3, d3, Math.max(d3 + 1.0f, fu3Var.d(uptimeMillis - 0.12f)));
                        f2 = M2;
                        float f10 = uptimeMillis - (fu3Var.a / 1000.0f);
                        paint.setAlpha(f10 <= 0.0f ? e38.d4 : (int) (Math.max(0.0f, 1.0f - (f10 / 0.18f)) * 255.0f));
                    } else {
                        f = M;
                        f2 = M2;
                        f3 = 1.0f;
                        fu3Var.e(linearGradient3, d2 - an.M(48.0f), d2);
                    }
                    paint.setShader(linearGradient3);
                    chatActivityEnterView = chatActivityEnterView2;
                    float f11 = f;
                    float f12 = f2;
                    canvas.drawRect(f8, f9, f11, f12, paint);
                    if (fu3Var.C) {
                        float f13 = fu3Var.E;
                        fu3Var.e(linearGradient2, d - f13, f13 + d);
                    } else {
                        fu3Var.e(linearGradient2, d2 - f7, d2);
                    }
                    paint2.setShader(linearGradient2);
                    canvas.drawRect(f8, f9, f11, f12, paint2);
                    canvas.restore();
                    canvas.restoreToCount(i5);
                    p02Var.getLocationInWindow(iArr);
                    fu3Var.z = fu3Var.y - ((g19.B(p02Var) ? p02Var.getOffsetY() : 0.0f) + ((p02Var.getTotalPaddingTop() + iArr[1]) - p02Var.getScrollY()));
                    canvas.save();
                    canvas.translate(totalPaddingLeft, offsetY + fu3Var.z);
                    if (fu3Var.h != null) {
                        if (d - (fu3Var.C ? fu3Var.E : f7) < fu3Var.g) {
                            int saveLayer = canvas.saveLayer(f8, fu3Var.w - an.M(2.0f), Math.max(f11, fu3Var.h.getWidth()), an.M(2.0f) + fu3Var.w + fu3Var.x, null);
                            f4 = 0.0f;
                            canvas.drawBitmap(fu3Var.h, 0.0f, 0.0f, fu3Var.o);
                            if (fu3Var.C) {
                                float f14 = fu3Var.E;
                                fu3Var.e(linearGradient, d - f14, f14 + d);
                            } else {
                                fu3Var.e(linearGradient, d, d + f7);
                            }
                            paint2.setShader(linearGradient);
                            canvas.drawRect(f8, f9, Math.max(f11, fu3Var.h.getWidth()), Math.max(f12, an.M(40.0f) + fu3Var.h.getHeight()), paint2);
                            canvas.restoreToCount(saveLayer);
                            float f15 = an.p;
                            float max = Math.max(0.05f, (fu3Var.a - (SystemClock.uptimeMillis() - fu3Var.e)) / 1000.0f);
                            while (true) {
                                i3 = fu3Var.m;
                                if (i3 < fu3Var.k) {
                                    break;
                                }
                                float[] fArr = fu3Var.i;
                                int i6 = i3 * 3;
                                if (fArr[i6 + 2] > d) {
                                    break;
                                }
                                fu3Var.m = i3 + 1;
                                if (!fu3Var.C) {
                                    vebVar.h(fArr[i6], fArr[i6 + 1], ((vebVar.d() * 34.0f) + 10.0f) * f15, (-((vebVar.d() * 20.0f) + 6.0f)) * f15, Math.min(max, (vebVar.d() * 0.3f) + 0.26f), 0.0f);
                                } else if (vebVar.d() >= 0.45f) {
                                    float[] fArr2 = fu3Var.i;
                                    vebVar.h(fArr2[i6], fArr2[i6 + 1], ((vebVar.d() * 60.0f) + 26.0f) * f15, (-((vebVar.d() * 44.0f) + 10.0f)) * f15, Math.min(max, (vebVar.d() * 0.14f) + 0.12f), 0.0f);
                                }
                            }
                            while (true) {
                                i4 = fu3Var.n;
                                if (i4 < fu3Var.l) {
                                    break;
                                }
                                float[] fArr3 = fu3Var.j;
                                int i7 = i4 * 3;
                                if (fArr3[i7 + 2] > d) {
                                    break;
                                }
                                float f16 = fArr3[i7];
                                int i8 = i7 + 1;
                                float f17 = fArr3[i8] - fu3Var.z;
                                fu3Var.n = i4 + 1;
                                float scrollY = p02Var.getScrollY();
                                if (fu3Var.j[i8] >= scrollY - an.M(2.0f) && fu3Var.j[i8] <= scrollY + fu3Var.x + an.M(2.0f)) {
                                    vebVar.i((((vebVar.d() * 16.0f) + 6.0f) * f15) + f16, ((vebVar.d() - 0.5f) * 14.0f * f15) + f17, f16, f17, Math.min(max, (vebVar.d() * 0.08f) + fu3Var.F + 0.04f));
                                }
                            }
                            vebVar.b(canvas, f3);
                            canvas.restore();
                            f5 = uptimeMillis * 1000.0f;
                            f6 = fu3Var.a;
                            if (fu3Var.C) {
                                f4 = 180.0f;
                            }
                            if (f5 < f6 + f4) {
                                fu3Var.c();
                            } else {
                                p02Var.invalidate();
                            }
                        }
                    }
                    f4 = 0.0f;
                    float f152 = an.p;
                    float max2 = Math.max(0.05f, (fu3Var.a - (SystemClock.uptimeMillis() - fu3Var.e)) / 1000.0f);
                    while (true) {
                        i3 = fu3Var.m;
                        if (i3 < fu3Var.k) {
                        }
                    }
                    while (true) {
                        i4 = fu3Var.n;
                        if (i4 < fu3Var.l) {
                        }
                    }
                    vebVar.b(canvas, f3);
                    canvas.restore();
                    f5 = uptimeMillis * 1000.0f;
                    f6 = fu3Var.a;
                    if (fu3Var.C) {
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
            fu3Var2 = nt3Var.a;
        }
        fu3Var = fu3Var2;
        if (fu3Var == null) {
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

    @Override // s12, o04, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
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

    @Override // s12, o04, android.widget.EditText, android.widget.TextView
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
                            ArrayList z = b0a.z(htmlText, hashMap);
                            if (!z.isEmpty()) {
                                if (z0a.d(z, hashMap)) {
                                    kq7.w1(chatActivityEnterView.U);
                                    boolean z2 = a41.a;
                                    int max = Math.max(0, chatActivityEnterView.I0.getSelectionStart());
                                    int min = Math.min(chatActivityEnterView.I0.getText().length(), chatActivityEnterView.I0.getSelectionEnd());
                                    chatActivityEnterView.x1(chatActivityEnterView.I0.getText().subSequence(0, Math.min(max, min)), chatActivityEnterView.I0.getText().subSequence(Math.max(max, min), chatActivityEnterView.I0.getText().length()), htmlText);
                                    return true;
                                }
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z0a.f(z, false));
                                p24.m(spannableStringBuilder, chatActivityEnterView.I0.getPaint().getFontMetricsInt(), false, null, 0);
                                ao[] aoVarArr = (ao[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ao.class);
                                if (aoVarArr != null) {
                                    for (ao aoVar : aoVarArr) {
                                        aoVar.applyFontMetrics(chatActivityEnterView.I0.getPaint().getFontMetricsInt(), pn.f());
                                    }
                                }
                                int max2 = Math.max(0, chatActivityEnterView.I0.getSelectionStart());
                                int min2 = Math.min(chatActivityEnterView.I0.getText().length(), chatActivityEnterView.I0.getSelectionEnd());
                                fj9[] fj9VarArr = (fj9[]) chatActivityEnterView.I0.getText().getSpans(max2, min2, fj9.class);
                                if (fj9VarArr == null || fj9VarArr.length <= 0) {
                                    gj9.c(spannableStringBuilder);
                                } else {
                                    fj9[] fj9VarArr2 = (fj9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), fj9.class);
                                    for (int i2 = 0; i2 < fj9VarArr2.length; i2++) {
                                        spannableStringBuilder.removeSpan(fj9VarArr2[i2]);
                                        spannableStringBuilder.removeSpan(fj9VarArr2[i2].a);
                                    }
                                }
                                p02 p02Var = chatActivityEnterView.I0;
                                p02Var.setText(p02Var.getText().replace(max2, min2, spannableStringBuilder));
                                chatActivityEnterView.I0.setSelection(Math.min(max2 + spannableStringBuilder.length(), chatActivityEnterView.I0.getText().length()));
                                return true;
                            }
                        }
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // s12, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ChatActivityEnterView chatActivityEnterView = this.o2;
        if (!chatActivityEnterView.B()) {
            if (motionEvent.getAction() == 0 && chatActivityEnterView.R3 != null) {
                qsd.l(this, 36, ord.gg, chatActivityEnterView.N4);
                chatActivityEnterView.R3.G0();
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
                qsd.l(this, 36, ord.gg, chatActivityEnterView.N4);
                chatActivityEnterView.R3.G0();
            }
            p02 p02Var = chatActivityEnterView.I0;
            if (p02Var != null && !an.J3(p02Var)) {
                chatActivityEnterView.I0.clearFocus();
                chatActivityEnterView.I0.requestFocus();
            }
        }
        return this.n2;
    }

    @Override // s12, s04
    public final void setOffsetY(float f) {
        super.setOffsetY(f);
        this.o2.q2.invalidate();
    }
}
