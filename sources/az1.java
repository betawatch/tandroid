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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class az1 extends d02 {
    public boolean h2;
    public float i2;
    public float j2;
    public boolean k2;
    public final /* synthetic */ ChatActivityEnterView l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az1(ChatActivityEnterView chatActivityEnterView, Context context, ewb ewbVar) {
        super(chatActivityEnterView, context, ewbVar);
        this.l2 = chatActivityEnterView;
        this.h2 = true;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, mw3, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ChatActivityEnterView chatActivityEnterView = this.l2;
        hw1 hw1Var = chatActivityEnterView.E3;
        View view = chatActivityEnterView.s6;
        if (view != null) {
            setWindowView(view);
        } else if (hw1Var == null || hw1Var.getParentLayout() == null || !((ActionBarLayout) hw1Var.getParentLayout()).b) {
            setWindowView(chatActivityEnterView.D3.getWindow().getDecorView());
        } else {
            setWindowView(hw1Var.getParentLayout().getWindow().getDecorView());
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
    @Override // hw3, org.telegram.ui.Components.EditTextBoldCursor, mw3, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        aq3 aq3Var;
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
        ChatActivityEnterView chatActivityEnterView2 = this.l2;
        aq3 aq3Var2 = chatActivityEnterView2.y6;
        if (aq3Var2 == null || !aq3Var2.d) {
            kp3 kp3Var = chatActivityEnterView2.j1;
            if (kp3Var == null) {
                aq3Var = null;
                z = aq3Var == null && aq3Var.d && getLayout() != null;
                float totalPaddingLeft = getTotalPaddingLeft();
                float offsetY = getOffsetY() + getTotalPaddingTop();
                if (z) {
                    canvas2 = canvas;
                    i = -1;
                } else {
                    int width = getLayout().getWidth();
                    int height = getLayout().getHeight();
                    aq3Var.getClass();
                    canvas2 = canvas;
                    i = canvas2.saveLayer(totalPaddingLeft - am.M(8.0f), offsetY - am.M(40.0f), width + totalPaddingLeft + am.M(8.0f), am.M(40.0f) + height + offsetY, null);
                }
                super.onDraw(canvas);
                if (z) {
                    chatActivityEnterView = chatActivityEnterView2;
                } else {
                    int width2 = getLayout().getWidth();
                    int height2 = getLayout().getHeight();
                    LinearGradient linearGradient = aq3Var.r;
                    az1 az1Var = aq3Var.b;
                    int[] iArr = aq3Var.A;
                    LinearGradient linearGradient2 = aq3Var.s;
                    float f7 = aq3Var.B;
                    Paint paint = aq3Var.q;
                    LinearGradient linearGradient3 = aq3Var.t;
                    Paint paint2 = aq3Var.p;
                    s3b s3bVar = aq3Var.c;
                    int i5 = i;
                    if (aq3Var.I) {
                        i2 = width2;
                    } else {
                        aq3Var.I = true;
                        i2 = width2;
                        if (aq3Var.D) {
                            aq3Var.e = SystemClock.uptimeMillis();
                        }
                        Runnable runnable = aq3Var.H;
                        aq3Var.H = null;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                    float uptimeMillis = (SystemClock.uptimeMillis() - aq3Var.e) / 1000.0f;
                    float d = aq3Var.d(uptimeMillis);
                    float d2 = aq3Var.d(uptimeMillis - aq3Var.F);
                    float f8 = -am.M(8.0f);
                    float f9 = -am.M(40.0f);
                    float M = am.M(8.0f) + i2;
                    float M2 = am.M(40.0f) + height2;
                    canvas2.save();
                    canvas2.translate(totalPaddingLeft, offsetY);
                    if (aq3Var.C) {
                        float d3 = aq3Var.d(uptimeMillis - 0.28f);
                        f3 = 1.0f;
                        f = M;
                        aq3Var.e(linearGradient3, d3, Math.max(d3 + 1.0f, aq3Var.d(uptimeMillis - 0.12f)));
                        f2 = M2;
                        float f10 = uptimeMillis - (aq3Var.a / 1000.0f);
                        paint.setAlpha(f10 <= 0.0f ? ru7.d4 : (int) (Math.max(0.0f, 1.0f - (f10 / 0.18f)) * 255.0f));
                    } else {
                        f = M;
                        f2 = M2;
                        f3 = 1.0f;
                        aq3Var.e(linearGradient3, d2 - am.M(48.0f), d2);
                    }
                    paint.setShader(linearGradient3);
                    chatActivityEnterView = chatActivityEnterView2;
                    float f11 = f;
                    float f12 = f2;
                    canvas.drawRect(f8, f9, f11, f12, paint);
                    if (aq3Var.C) {
                        float f13 = aq3Var.E;
                        aq3Var.e(linearGradient2, d - f13, f13 + d);
                    } else {
                        aq3Var.e(linearGradient2, d2 - f7, d2);
                    }
                    paint2.setShader(linearGradient2);
                    canvas.drawRect(f8, f9, f11, f12, paint2);
                    canvas.restore();
                    canvas.restoreToCount(i5);
                    az1Var.getLocationInWindow(iArr);
                    aq3Var.z = aq3Var.y - ((zr8.A(az1Var) ? az1Var.getOffsetY() : 0.0f) + ((az1Var.getTotalPaddingTop() + iArr[1]) - az1Var.getScrollY()));
                    canvas.save();
                    canvas.translate(totalPaddingLeft, offsetY + aq3Var.z);
                    if (aq3Var.h != null) {
                        if (d - (aq3Var.C ? aq3Var.E : f7) < aq3Var.g) {
                            int saveLayer = canvas.saveLayer(f8, aq3Var.w - am.M(2.0f), Math.max(f11, aq3Var.h.getWidth()), am.M(2.0f) + aq3Var.w + aq3Var.x, null);
                            f4 = 0.0f;
                            canvas.drawBitmap(aq3Var.h, 0.0f, 0.0f, aq3Var.o);
                            if (aq3Var.C) {
                                float f14 = aq3Var.E;
                                aq3Var.e(linearGradient, d - f14, f14 + d);
                            } else {
                                aq3Var.e(linearGradient, d, d + f7);
                            }
                            paint2.setShader(linearGradient);
                            canvas.drawRect(f8, f9, Math.max(f11, aq3Var.h.getWidth()), Math.max(f12, am.M(40.0f) + aq3Var.h.getHeight()), paint2);
                            canvas.restoreToCount(saveLayer);
                            float f15 = am.p;
                            float max = Math.max(0.05f, (aq3Var.a - (SystemClock.uptimeMillis() - aq3Var.e)) / 1000.0f);
                            while (true) {
                                i3 = aq3Var.m;
                                if (i3 < aq3Var.k) {
                                    break;
                                }
                                float[] fArr = aq3Var.i;
                                int i6 = i3 * 3;
                                if (fArr[i6 + 2] > d) {
                                    break;
                                }
                                aq3Var.m = i3 + 1;
                                if (!aq3Var.C) {
                                    s3bVar.h(fArr[i6], fArr[i6 + 1], ((s3bVar.d() * 34.0f) + 10.0f) * f15, (-((s3bVar.d() * 20.0f) + 6.0f)) * f15, Math.min(max, (s3bVar.d() * 0.3f) + 0.26f), 0.0f);
                                } else if (s3bVar.d() >= 0.45f) {
                                    float[] fArr2 = aq3Var.i;
                                    s3bVar.h(fArr2[i6], fArr2[i6 + 1], ((s3bVar.d() * 60.0f) + 26.0f) * f15, (-((s3bVar.d() * 44.0f) + 10.0f)) * f15, Math.min(max, (s3bVar.d() * 0.14f) + 0.12f), 0.0f);
                                }
                            }
                            while (true) {
                                i4 = aq3Var.n;
                                if (i4 < aq3Var.l) {
                                    break;
                                }
                                float[] fArr3 = aq3Var.j;
                                int i7 = i4 * 3;
                                if (fArr3[i7 + 2] > d) {
                                    break;
                                }
                                float f16 = fArr3[i7];
                                int i8 = i7 + 1;
                                float f17 = fArr3[i8] - aq3Var.z;
                                aq3Var.n = i4 + 1;
                                float scrollY = az1Var.getScrollY();
                                if (aq3Var.j[i8] >= scrollY - am.M(2.0f) && aq3Var.j[i8] <= scrollY + aq3Var.x + am.M(2.0f)) {
                                    s3bVar.i((((s3bVar.d() * 16.0f) + 6.0f) * f15) + f16, ((s3bVar.d() - 0.5f) * 14.0f * f15) + f17, f16, f17, Math.min(max, (s3bVar.d() * 0.08f) + aq3Var.F + 0.04f));
                                }
                            }
                            s3bVar.b(canvas, f3);
                            canvas.restore();
                            f5 = uptimeMillis * 1000.0f;
                            f6 = aq3Var.a;
                            if (aq3Var.C) {
                                f4 = 180.0f;
                            }
                            if (f5 < f6 + f4) {
                                aq3Var.c();
                            } else {
                                az1Var.invalidate();
                            }
                        }
                    }
                    f4 = 0.0f;
                    float f152 = am.p;
                    float max2 = Math.max(0.05f, (aq3Var.a - (SystemClock.uptimeMillis() - aq3Var.e)) / 1000.0f);
                    while (true) {
                        i3 = aq3Var.m;
                        if (i3 < aq3Var.k) {
                        }
                    }
                    while (true) {
                        i4 = aq3Var.n;
                        if (i4 < aq3Var.l) {
                        }
                    }
                    s3bVar.b(canvas, f3);
                    canvas.restore();
                    f5 = uptimeMillis * 1000.0f;
                    f6 = aq3Var.a;
                    if (aq3Var.C) {
                    }
                    if (f5 < f6 + f4) {
                    }
                }
                if (getLayout() == null && this.h2) {
                    this.h2 = false;
                    chatActivityEnterView.Q(true);
                    return;
                }
            }
            aq3Var2 = kp3Var.a;
        }
        aq3Var = aq3Var2;
        if (aq3Var == null) {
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

    @Override // d02, hw3, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.l2;
        if (chatActivityEnterView.U != chatActivityEnterView.F0.getLineCount()) {
            boolean z = false;
            chatActivityEnterView.c2((chatActivityEnterView.F0.getLineCount() <= 2 || chatActivityEnterView.F0.getText() == null || TextUtils.isEmpty(chatActivityEnterView.F0.getText().toString().trim())) ? false : true);
            if (chatActivityEnterView.F0.getLineCount() > 2 && chatActivityEnterView.F0.getText() != null && !TextUtils.isEmpty(chatActivityEnterView.F0.getText().toString().trim())) {
                z = true;
            }
            chatActivityEnterView.j2(z);
        }
    }

    @Override // d02, hw3, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            int i2 = ChatActivityEnterView.W7;
            ChatActivityEnterView chatActivityEnterView = this.l2;
            if (chatActivityEnterView.F0 != null) {
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) chatActivityEnterView.getContext().getSystemService("clipboard");
                    ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() >= 1 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                        String htmlText = primaryClip.getItemAt(0).getHtmlText();
                        if (!TextUtils.isEmpty(htmlText)) {
                            HashMap hashMap = new HashMap();
                            ArrayList z = jq9.z(htmlText, hashMap);
                            if (!z.isEmpty()) {
                                if (hr9.d(z, hashMap)) {
                                    li7.s1(chatActivityEnterView.R);
                                    boolean z2 = o21.a;
                                    int max = Math.max(0, chatActivityEnterView.F0.getSelectionStart());
                                    int min = Math.min(chatActivityEnterView.F0.getText().length(), chatActivityEnterView.F0.getSelectionEnd());
                                    chatActivityEnterView.q1(chatActivityEnterView.F0.getText().subSequence(0, Math.min(max, min)), chatActivityEnterView.F0.getText().subSequence(Math.max(max, min), chatActivityEnterView.F0.getText().length()), htmlText);
                                    return true;
                                }
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hr9.f(z, false));
                                ay3.m(spannableStringBuilder, chatActivityEnterView.F0.getPaint().getFontMetricsInt(), false, null, 0);
                                an[] anVarArr = (an[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), an.class);
                                if (anVarArr != null) {
                                    for (an anVar : anVarArr) {
                                        anVar.applyFontMetrics(chatActivityEnterView.F0.getPaint().getFontMetricsInt(), pm.f());
                                    }
                                }
                                int max2 = Math.max(0, chatActivityEnterView.F0.getSelectionStart());
                                int min2 = Math.min(chatActivityEnterView.F0.getText().length(), chatActivityEnterView.F0.getSelectionEnd());
                                o99[] o99VarArr = (o99[]) chatActivityEnterView.F0.getText().getSpans(max2, min2, o99.class);
                                if (o99VarArr == null || o99VarArr.length <= 0) {
                                    p99.c(spannableStringBuilder);
                                } else {
                                    o99[] o99VarArr2 = (o99[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), o99.class);
                                    for (int i3 = 0; i3 < o99VarArr2.length; i3++) {
                                        spannableStringBuilder.removeSpan(o99VarArr2[i3]);
                                        spannableStringBuilder.removeSpan(o99VarArr2[i3].a);
                                    }
                                }
                                az1 az1Var = chatActivityEnterView.F0;
                                az1Var.setText(az1Var.getText().replace(max2, min2, spannableStringBuilder));
                                chatActivityEnterView.F0.setSelection(Math.min(max2 + spannableStringBuilder.length(), chatActivityEnterView.F0.getText().length()));
                                return true;
                            }
                        }
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // d02, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ChatActivityEnterView chatActivityEnterView = this.l2;
        if (!chatActivityEnterView.A()) {
            if (motionEvent.getAction() == 0 && chatActivityEnterView.O3 != null) {
                hxb.l(this, 36, jwb.mg, chatActivityEnterView.K4);
                chatActivityEnterView.O3.a1();
            }
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            this.i2 = motionEvent.getX();
            this.j2 = motionEvent.getY();
            this.k2 = true;
        } else if (this.k2 && motionEvent.getAction() == 2) {
            if (Math.abs(motionEvent.getX() - this.i2) > am.e || Math.abs(motionEvent.getY() - this.j2) > am.e) {
                this.k2 = false;
            }
        } else if (this.k2) {
            if (chatActivityEnterView.O3 != null) {
                hxb.l(this, 36, jwb.mg, chatActivityEnterView.K4);
                chatActivityEnterView.O3.a1();
            }
            az1 az1Var = chatActivityEnterView.F0;
            if (az1Var != null && !am.H3(az1Var)) {
                chatActivityEnterView.F0.clearFocus();
                chatActivityEnterView.F0.requestFocus();
            }
        }
        return this.k2;
    }

    @Override // d02, mw3
    public final void setOffsetY(float f) {
        super.setOffsetY(f);
        this.l2.n2.invalidate();
    }
}
