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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class uy1 extends xz1 {
    public boolean k2;
    public float l2;
    public float m2;
    public boolean n2;
    public final /* synthetic */ ChatActivityEnterView o2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uy1(ChatActivityEnterView chatActivityEnterView, Context context, wie wieVar) {
        super(chatActivityEnterView, context, wieVar);
        this.o2 = chatActivityEnterView;
        this.k2 = true;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, rx3, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ChatActivityEnterView chatActivityEnterView = this.o2;
        yv1 yv1Var = chatActivityEnterView.H3;
        View view = chatActivityEnterView.v6;
        if (view != null) {
            setWindowView(view);
        } else if (yv1Var == null || yv1Var.getParentLayout() == null || !((ActionBarLayout) yv1Var.getParentLayout()).b) {
            setWindowView(chatActivityEnterView.G3.getWindow().getDecorView());
        } else {
            setWindowView(yv1Var.getParentLayout().getWindow().getDecorView());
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
    @Override // nx3, org.telegram.ui.Components.EditTextBoldCursor, rx3, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        er3 er3Var;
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
        er3 er3Var2 = chatActivityEnterView2.B6;
        if (er3Var2 == null || !er3Var2.d) {
            mq3 mq3Var = chatActivityEnterView2.m1;
            if (mq3Var == null) {
                er3Var = null;
                z = er3Var == null && er3Var.d && getLayout() != null;
                float totalPaddingLeft = getTotalPaddingLeft();
                float offsetY = getOffsetY() + getTotalPaddingTop();
                if (z) {
                    canvas2 = canvas;
                    i = -1;
                } else {
                    int width = getLayout().getWidth();
                    int height = getLayout().getHeight();
                    er3Var.getClass();
                    canvas2 = canvas;
                    i = canvas2.saveLayer(totalPaddingLeft - nm.M(8.0f), offsetY - nm.M(40.0f), width + totalPaddingLeft + nm.M(8.0f), nm.M(40.0f) + height + offsetY, null);
                }
                super.onDraw(canvas);
                if (z) {
                    chatActivityEnterView = chatActivityEnterView2;
                } else {
                    int width2 = getLayout().getWidth();
                    int height2 = getLayout().getHeight();
                    LinearGradient linearGradient = er3Var.r;
                    uy1 uy1Var = er3Var.b;
                    int[] iArr = er3Var.A;
                    LinearGradient linearGradient2 = er3Var.s;
                    float f7 = er3Var.B;
                    Paint paint = er3Var.q;
                    LinearGradient linearGradient3 = er3Var.t;
                    Paint paint2 = er3Var.p;
                    r3b r3bVar = er3Var.c;
                    int i5 = i;
                    if (er3Var.I) {
                        i2 = width2;
                    } else {
                        er3Var.I = true;
                        i2 = width2;
                        if (er3Var.D) {
                            er3Var.e = SystemClock.uptimeMillis();
                        }
                        Runnable runnable = er3Var.H;
                        er3Var.H = null;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                    float uptimeMillis = (SystemClock.uptimeMillis() - er3Var.e) / 1000.0f;
                    float d = er3Var.d(uptimeMillis);
                    float d2 = er3Var.d(uptimeMillis - er3Var.F);
                    float f8 = -nm.M(8.0f);
                    float f9 = -nm.M(40.0f);
                    float M = nm.M(8.0f) + i2;
                    float M2 = nm.M(40.0f) + height2;
                    canvas2.save();
                    canvas2.translate(totalPaddingLeft, offsetY);
                    if (er3Var.C) {
                        float d3 = er3Var.d(uptimeMillis - 0.28f);
                        f3 = 1.0f;
                        f = M;
                        er3Var.e(linearGradient3, d3, Math.max(d3 + 1.0f, er3Var.d(uptimeMillis - 0.12f)));
                        f2 = M2;
                        float f10 = uptimeMillis - (er3Var.a / 1000.0f);
                        paint.setAlpha(f10 <= 0.0f ? yv7.d4 : (int) (Math.max(0.0f, 1.0f - (f10 / 0.18f)) * 255.0f));
                    } else {
                        f = M;
                        f2 = M2;
                        f3 = 1.0f;
                        er3Var.e(linearGradient3, d2 - nm.M(48.0f), d2);
                    }
                    paint.setShader(linearGradient3);
                    chatActivityEnterView = chatActivityEnterView2;
                    float f11 = f;
                    float f12 = f2;
                    canvas.drawRect(f8, f9, f11, f12, paint);
                    if (er3Var.C) {
                        float f13 = er3Var.E;
                        er3Var.e(linearGradient2, d - f13, f13 + d);
                    } else {
                        er3Var.e(linearGradient2, d2 - f7, d2);
                    }
                    paint2.setShader(linearGradient2);
                    canvas.drawRect(f8, f9, f11, f12, paint2);
                    canvas.restore();
                    canvas.restoreToCount(i5);
                    uy1Var.getLocationInWindow(iArr);
                    er3Var.z = er3Var.y - ((vs8.B(uy1Var) ? uy1Var.getOffsetY() : 0.0f) + ((uy1Var.getTotalPaddingTop() + iArr[1]) - uy1Var.getScrollY()));
                    canvas.save();
                    canvas.translate(totalPaddingLeft, offsetY + er3Var.z);
                    if (er3Var.h != null) {
                        if (d - (er3Var.C ? er3Var.E : f7) < er3Var.g) {
                            int saveLayer = canvas.saveLayer(f8, er3Var.w - nm.M(2.0f), Math.max(f11, er3Var.h.getWidth()), nm.M(2.0f) + er3Var.w + er3Var.x, null);
                            f4 = 0.0f;
                            canvas.drawBitmap(er3Var.h, 0.0f, 0.0f, er3Var.o);
                            if (er3Var.C) {
                                float f14 = er3Var.E;
                                er3Var.e(linearGradient, d - f14, f14 + d);
                            } else {
                                er3Var.e(linearGradient, d, d + f7);
                            }
                            paint2.setShader(linearGradient);
                            canvas.drawRect(f8, f9, Math.max(f11, er3Var.h.getWidth()), Math.max(f12, nm.M(40.0f) + er3Var.h.getHeight()), paint2);
                            canvas.restoreToCount(saveLayer);
                            float f15 = nm.p;
                            float max = Math.max(0.05f, (er3Var.a - (SystemClock.uptimeMillis() - er3Var.e)) / 1000.0f);
                            while (true) {
                                i3 = er3Var.m;
                                if (i3 < er3Var.k) {
                                    break;
                                }
                                float[] fArr = er3Var.i;
                                int i6 = i3 * 3;
                                if (fArr[i6 + 2] > d) {
                                    break;
                                }
                                er3Var.m = i3 + 1;
                                if (!er3Var.C) {
                                    r3bVar.h(fArr[i6], fArr[i6 + 1], ((r3bVar.d() * 34.0f) + 10.0f) * f15, (-((r3bVar.d() * 20.0f) + 6.0f)) * f15, Math.min(max, (r3bVar.d() * 0.3f) + 0.26f), 0.0f);
                                } else if (r3bVar.d() >= 0.45f) {
                                    float[] fArr2 = er3Var.i;
                                    r3bVar.h(fArr2[i6], fArr2[i6 + 1], ((r3bVar.d() * 60.0f) + 26.0f) * f15, (-((r3bVar.d() * 44.0f) + 10.0f)) * f15, Math.min(max, (r3bVar.d() * 0.14f) + 0.12f), 0.0f);
                                }
                            }
                            while (true) {
                                i4 = er3Var.n;
                                if (i4 < er3Var.l) {
                                    break;
                                }
                                float[] fArr3 = er3Var.j;
                                int i7 = i4 * 3;
                                if (fArr3[i7 + 2] > d) {
                                    break;
                                }
                                float f16 = fArr3[i7];
                                int i8 = i7 + 1;
                                float f17 = fArr3[i8] - er3Var.z;
                                er3Var.n = i4 + 1;
                                float scrollY = uy1Var.getScrollY();
                                if (er3Var.j[i8] >= scrollY - nm.M(2.0f) && er3Var.j[i8] <= scrollY + er3Var.x + nm.M(2.0f)) {
                                    r3bVar.i((((r3bVar.d() * 16.0f) + 6.0f) * f15) + f16, ((r3bVar.d() - 0.5f) * 14.0f * f15) + f17, f16, f17, Math.min(max, (r3bVar.d() * 0.08f) + er3Var.F + 0.04f));
                                }
                            }
                            r3bVar.b(canvas, f3);
                            canvas.restore();
                            f5 = uptimeMillis * 1000.0f;
                            f6 = er3Var.a;
                            if (er3Var.C) {
                                f4 = 180.0f;
                            }
                            if (f5 < f6 + f4) {
                                er3Var.c();
                            } else {
                                uy1Var.invalidate();
                            }
                        }
                    }
                    f4 = 0.0f;
                    float f152 = nm.p;
                    float max2 = Math.max(0.05f, (er3Var.a - (SystemClock.uptimeMillis() - er3Var.e)) / 1000.0f);
                    while (true) {
                        i3 = er3Var.m;
                        if (i3 < er3Var.k) {
                        }
                    }
                    while (true) {
                        i4 = er3Var.n;
                        if (i4 < er3Var.l) {
                        }
                    }
                    r3bVar.b(canvas, f3);
                    canvas.restore();
                    f5 = uptimeMillis * 1000.0f;
                    f6 = er3Var.a;
                    if (er3Var.C) {
                    }
                    if (f5 < f6 + f4) {
                    }
                }
                if (getLayout() == null && this.k2) {
                    this.k2 = false;
                    chatActivityEnterView.Q(true);
                    return;
                }
            }
            er3Var2 = mq3Var.a;
        }
        er3Var = er3Var2;
        if (er3Var == null) {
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

    @Override // xz1, nx3, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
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

    @Override // xz1, nx3, android.widget.EditText, android.widget.TextView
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
                            ArrayList z = tq9.z(htmlText, hashMap);
                            if (!z.isEmpty()) {
                                if (sr9.d(z, hashMap)) {
                                    gj7.w1(chatActivityEnterView.U);
                                    boolean z2 = y21.a;
                                    int max = Math.max(0, chatActivityEnterView.I0.getSelectionStart());
                                    int min = Math.min(chatActivityEnterView.I0.getText().length(), chatActivityEnterView.I0.getSelectionEnd());
                                    chatActivityEnterView.x1(chatActivityEnterView.I0.getText().subSequence(0, Math.min(max, min)), chatActivityEnterView.I0.getText().subSequence(Math.max(max, min), chatActivityEnterView.I0.getText().length()), htmlText);
                                    return true;
                                }
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sr9.f(z, false));
                                nz3.m(spannableStringBuilder, chatActivityEnterView.I0.getPaint().getFontMetricsInt(), false, null, 0);
                                nn[] nnVarArr = (nn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), nn.class);
                                if (nnVarArr != null) {
                                    for (nn nnVar : nnVarArr) {
                                        nnVar.applyFontMetrics(chatActivityEnterView.I0.getPaint().getFontMetricsInt(), cn.f());
                                    }
                                }
                                int max2 = Math.max(0, chatActivityEnterView.I0.getSelectionStart());
                                int min2 = Math.min(chatActivityEnterView.I0.getText().length(), chatActivityEnterView.I0.getSelectionEnd());
                                ea9[] ea9VarArr = (ea9[]) chatActivityEnterView.I0.getText().getSpans(max2, min2, ea9.class);
                                if (ea9VarArr == null || ea9VarArr.length <= 0) {
                                    fa9.c(spannableStringBuilder);
                                } else {
                                    ea9[] ea9VarArr2 = (ea9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ea9.class);
                                    for (int i2 = 0; i2 < ea9VarArr2.length; i2++) {
                                        spannableStringBuilder.removeSpan(ea9VarArr2[i2]);
                                        spannableStringBuilder.removeSpan(ea9VarArr2[i2].a);
                                    }
                                }
                                uy1 uy1Var = chatActivityEnterView.I0;
                                uy1Var.setText(uy1Var.getText().replace(max2, min2, spannableStringBuilder));
                                chatActivityEnterView.I0.setSelection(Math.min(max2 + spannableStringBuilder.length(), chatActivityEnterView.I0.getText().length()));
                                return true;
                            }
                        }
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // xz1, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ChatActivityEnterView chatActivityEnterView = this.o2;
        if (!chatActivityEnterView.B()) {
            if (motionEvent.getAction() == 0 && chatActivityEnterView.R3 != null) {
                cke.l(this, 36, aje.gg, chatActivityEnterView.N4);
                chatActivityEnterView.R3.A0();
            }
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            this.l2 = motionEvent.getX();
            this.m2 = motionEvent.getY();
            this.n2 = true;
        } else if (this.n2 && motionEvent.getAction() == 2) {
            if (Math.abs(motionEvent.getX() - this.l2) > nm.e || Math.abs(motionEvent.getY() - this.m2) > nm.e) {
                this.n2 = false;
            }
        } else if (this.n2) {
            if (chatActivityEnterView.R3 != null) {
                cke.l(this, 36, aje.gg, chatActivityEnterView.N4);
                chatActivityEnterView.R3.A0();
            }
            uy1 uy1Var = chatActivityEnterView.I0;
            if (uy1Var != null && !nm.J3(uy1Var)) {
                chatActivityEnterView.I0.clearFocus();
                chatActivityEnterView.I0.requestFocus();
            }
        }
        return this.n2;
    }

    @Override // xz1, rx3
    public final void setOffsetY(float f) {
        super.setOffsetY(f);
        this.o2.q2.invalidate();
    }
}
