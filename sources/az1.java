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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class az1 extends d02 {
    public boolean h2;
    public float i2;
    public float j2;
    public boolean k2;
    public final /* synthetic */ ChatActivityEnterView l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az1(ChatActivityEnterView chatActivityEnterView, Context context, nvb nvbVar) {
        super(chatActivityEnterView, context, nvbVar);
        this.l2 = chatActivityEnterView;
        this.h2 = true;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, jw3, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ChatActivityEnterView chatActivityEnterView = this.l2;
        gw1 gw1Var = chatActivityEnterView.E3;
        View view = chatActivityEnterView.s6;
        if (view != null) {
            setWindowView(view);
        } else if (gw1Var == null || gw1Var.getParentLayout() == null || !((ActionBarLayout) gw1Var.getParentLayout()).b) {
            setWindowView(chatActivityEnterView.D3.getWindow().getDecorView());
        } else {
            setWindowView(gw1Var.getParentLayout().getWindow().getDecorView());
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
    @Override // fw3, org.telegram.ui.Components.EditTextBoldCursor, jw3, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        yp3 yp3Var;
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
        yp3 yp3Var2 = chatActivityEnterView2.y6;
        if (yp3Var2 == null || !yp3Var2.d) {
            ip3 ip3Var = chatActivityEnterView2.j1;
            if (ip3Var == null) {
                yp3Var = null;
                z = yp3Var == null && yp3Var.d && getLayout() != null;
                float totalPaddingLeft = getTotalPaddingLeft();
                float offsetY = getOffsetY() + getTotalPaddingTop();
                if (z) {
                    canvas2 = canvas;
                    i = -1;
                } else {
                    int width = getLayout().getWidth();
                    int height = getLayout().getHeight();
                    yp3Var.getClass();
                    canvas2 = canvas;
                    i = canvas2.saveLayer(totalPaddingLeft - ul.M(8.0f), offsetY - ul.M(40.0f), width + totalPaddingLeft + ul.M(8.0f), ul.M(40.0f) + height + offsetY, null);
                }
                super.onDraw(canvas);
                if (z) {
                    chatActivityEnterView = chatActivityEnterView2;
                } else {
                    int width2 = getLayout().getWidth();
                    int height2 = getLayout().getHeight();
                    LinearGradient linearGradient = yp3Var.r;
                    az1 az1Var = yp3Var.b;
                    int[] iArr = yp3Var.A;
                    LinearGradient linearGradient2 = yp3Var.s;
                    float f7 = yp3Var.B;
                    Paint paint = yp3Var.q;
                    LinearGradient linearGradient3 = yp3Var.t;
                    Paint paint2 = yp3Var.p;
                    b3b b3bVar = yp3Var.c;
                    int i5 = i;
                    if (yp3Var.I) {
                        i2 = width2;
                    } else {
                        yp3Var.I = true;
                        i2 = width2;
                        if (yp3Var.D) {
                            yp3Var.e = SystemClock.uptimeMillis();
                        }
                        Runnable runnable = yp3Var.H;
                        yp3Var.H = null;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                    float uptimeMillis = (SystemClock.uptimeMillis() - yp3Var.e) / 1000.0f;
                    float d = yp3Var.d(uptimeMillis);
                    float d2 = yp3Var.d(uptimeMillis - yp3Var.F);
                    float f8 = -ul.M(8.0f);
                    float f9 = -ul.M(40.0f);
                    float M = ul.M(8.0f) + i2;
                    float M2 = ul.M(40.0f) + height2;
                    canvas2.save();
                    canvas2.translate(totalPaddingLeft, offsetY);
                    if (yp3Var.C) {
                        float d3 = yp3Var.d(uptimeMillis - 0.28f);
                        f3 = 1.0f;
                        f = M;
                        yp3Var.e(linearGradient3, d3, Math.max(d3 + 1.0f, yp3Var.d(uptimeMillis - 0.12f)));
                        f2 = M2;
                        float f10 = uptimeMillis - (yp3Var.a / 1000.0f);
                        paint.setAlpha(f10 <= 0.0f ? yt7.d4 : (int) (Math.max(0.0f, 1.0f - (f10 / 0.18f)) * 255.0f));
                    } else {
                        f = M;
                        f2 = M2;
                        f3 = 1.0f;
                        yp3Var.e(linearGradient3, d2 - ul.M(48.0f), d2);
                    }
                    paint.setShader(linearGradient3);
                    chatActivityEnterView = chatActivityEnterView2;
                    float f11 = f;
                    float f12 = f2;
                    canvas.drawRect(f8, f9, f11, f12, paint);
                    if (yp3Var.C) {
                        float f13 = yp3Var.E;
                        yp3Var.e(linearGradient2, d - f13, f13 + d);
                    } else {
                        yp3Var.e(linearGradient2, d2 - f7, d2);
                    }
                    paint2.setShader(linearGradient2);
                    canvas.drawRect(f8, f9, f11, f12, paint2);
                    canvas.restore();
                    canvas.restoreToCount(i5);
                    az1Var.getLocationInWindow(iArr);
                    yp3Var.z = yp3Var.y - ((er8.A(az1Var) ? az1Var.getOffsetY() : 0.0f) + ((az1Var.getTotalPaddingTop() + iArr[1]) - az1Var.getScrollY()));
                    canvas.save();
                    canvas.translate(totalPaddingLeft, offsetY + yp3Var.z);
                    if (yp3Var.h != null) {
                        if (d - (yp3Var.C ? yp3Var.E : f7) < yp3Var.g) {
                            int saveLayer = canvas.saveLayer(f8, yp3Var.w - ul.M(2.0f), Math.max(f11, yp3Var.h.getWidth()), ul.M(2.0f) + yp3Var.w + yp3Var.x, null);
                            f4 = 0.0f;
                            canvas.drawBitmap(yp3Var.h, 0.0f, 0.0f, yp3Var.o);
                            if (yp3Var.C) {
                                float f14 = yp3Var.E;
                                yp3Var.e(linearGradient, d - f14, f14 + d);
                            } else {
                                yp3Var.e(linearGradient, d, d + f7);
                            }
                            paint2.setShader(linearGradient);
                            canvas.drawRect(f8, f9, Math.max(f11, yp3Var.h.getWidth()), Math.max(f12, ul.M(40.0f) + yp3Var.h.getHeight()), paint2);
                            canvas.restoreToCount(saveLayer);
                            float f15 = ul.p;
                            float max = Math.max(0.05f, (yp3Var.a - (SystemClock.uptimeMillis() - yp3Var.e)) / 1000.0f);
                            while (true) {
                                i3 = yp3Var.m;
                                if (i3 < yp3Var.k) {
                                    break;
                                }
                                float[] fArr = yp3Var.i;
                                int i6 = i3 * 3;
                                if (fArr[i6 + 2] > d) {
                                    break;
                                }
                                yp3Var.m = i3 + 1;
                                if (!yp3Var.C) {
                                    b3bVar.h(fArr[i6], fArr[i6 + 1], ((b3bVar.d() * 34.0f) + 10.0f) * f15, (-((b3bVar.d() * 20.0f) + 6.0f)) * f15, Math.min(max, (b3bVar.d() * 0.3f) + 0.26f), 0.0f);
                                } else if (b3bVar.d() >= 0.45f) {
                                    float[] fArr2 = yp3Var.i;
                                    b3bVar.h(fArr2[i6], fArr2[i6 + 1], ((b3bVar.d() * 60.0f) + 26.0f) * f15, (-((b3bVar.d() * 44.0f) + 10.0f)) * f15, Math.min(max, (b3bVar.d() * 0.14f) + 0.12f), 0.0f);
                                }
                            }
                            while (true) {
                                i4 = yp3Var.n;
                                if (i4 < yp3Var.l) {
                                    break;
                                }
                                float[] fArr3 = yp3Var.j;
                                int i7 = i4 * 3;
                                if (fArr3[i7 + 2] > d) {
                                    break;
                                }
                                float f16 = fArr3[i7];
                                int i8 = i7 + 1;
                                float f17 = fArr3[i8] - yp3Var.z;
                                yp3Var.n = i4 + 1;
                                float scrollY = az1Var.getScrollY();
                                if (yp3Var.j[i8] >= scrollY - ul.M(2.0f) && yp3Var.j[i8] <= scrollY + yp3Var.x + ul.M(2.0f)) {
                                    b3bVar.i((((b3bVar.d() * 16.0f) + 6.0f) * f15) + f16, ((b3bVar.d() - 0.5f) * 14.0f * f15) + f17, f16, f17, Math.min(max, (b3bVar.d() * 0.08f) + yp3Var.F + 0.04f));
                                }
                            }
                            b3bVar.b(canvas, f3);
                            canvas.restore();
                            f5 = uptimeMillis * 1000.0f;
                            f6 = yp3Var.a;
                            if (yp3Var.C) {
                                f4 = 180.0f;
                            }
                            if (f5 < f6 + f4) {
                                yp3Var.c();
                            } else {
                                az1Var.invalidate();
                            }
                        }
                    }
                    f4 = 0.0f;
                    float f152 = ul.p;
                    float max2 = Math.max(0.05f, (yp3Var.a - (SystemClock.uptimeMillis() - yp3Var.e)) / 1000.0f);
                    while (true) {
                        i3 = yp3Var.m;
                        if (i3 < yp3Var.k) {
                        }
                    }
                    while (true) {
                        i4 = yp3Var.n;
                        if (i4 < yp3Var.l) {
                        }
                    }
                    b3bVar.b(canvas, f3);
                    canvas.restore();
                    f5 = uptimeMillis * 1000.0f;
                    f6 = yp3Var.a;
                    if (yp3Var.C) {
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
            yp3Var2 = ip3Var.a;
        }
        yp3Var = yp3Var2;
        if (yp3Var == null) {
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

    @Override // d02, fw3, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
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

    @Override // d02, fw3, android.widget.EditText, android.widget.TextView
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
                            ArrayList z = vp9.z(htmlText, hashMap);
                            if (!z.isEmpty()) {
                                if (tq9.d(z, hashMap)) {
                                    qh7.s1(chatActivityEnterView.R);
                                    boolean z2 = j21.a;
                                    int max = Math.max(0, chatActivityEnterView.F0.getSelectionStart());
                                    int min = Math.min(chatActivityEnterView.F0.getText().length(), chatActivityEnterView.F0.getSelectionEnd());
                                    chatActivityEnterView.q1(chatActivityEnterView.F0.getText().subSequence(0, Math.min(max, min)), chatActivityEnterView.F0.getText().subSequence(Math.max(max, min), chatActivityEnterView.F0.getText().length()), htmlText);
                                    return true;
                                }
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tq9.f(z, false));
                                yx3.m(spannableStringBuilder, chatActivityEnterView.F0.getPaint().getFontMetricsInt(), false, null, 0);
                                um[] umVarArr = (um[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), um.class);
                                if (umVarArr != null) {
                                    for (um umVar : umVarArr) {
                                        umVar.applyFontMetrics(chatActivityEnterView.F0.getPaint().getFontMetricsInt(), jm.f());
                                    }
                                }
                                int max2 = Math.max(0, chatActivityEnterView.F0.getSelectionStart());
                                int min2 = Math.min(chatActivityEnterView.F0.getText().length(), chatActivityEnterView.F0.getSelectionEnd());
                                s89[] s89VarArr = (s89[]) chatActivityEnterView.F0.getText().getSpans(max2, min2, s89.class);
                                if (s89VarArr == null || s89VarArr.length <= 0) {
                                    t89.c(spannableStringBuilder);
                                } else {
                                    s89[] s89VarArr2 = (s89[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), s89.class);
                                    for (int i3 = 0; i3 < s89VarArr2.length; i3++) {
                                        spannableStringBuilder.removeSpan(s89VarArr2[i3]);
                                        spannableStringBuilder.removeSpan(s89VarArr2[i3].a);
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
                    if4.g(e, true);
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
                qwb.l(this, 36, svb.mg, chatActivityEnterView.K4);
                chatActivityEnterView.O3.Z0();
            }
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            this.i2 = motionEvent.getX();
            this.j2 = motionEvent.getY();
            this.k2 = true;
        } else if (this.k2 && motionEvent.getAction() == 2) {
            if (Math.abs(motionEvent.getX() - this.i2) > ul.e || Math.abs(motionEvent.getY() - this.j2) > ul.e) {
                this.k2 = false;
            }
        } else if (this.k2) {
            if (chatActivityEnterView.O3 != null) {
                qwb.l(this, 36, svb.mg, chatActivityEnterView.K4);
                chatActivityEnterView.O3.Z0();
            }
            az1 az1Var = chatActivityEnterView.F0;
            if (az1Var != null && !ul.G3(az1Var)) {
                chatActivityEnterView.F0.clearFocus();
                chatActivityEnterView.F0.requestFocus();
            }
        }
        return this.k2;
    }

    @Override // d02, jw3
    public final void setOffsetY(float f) {
        super.setOffsetY(f);
        this.l2.n2.invalidate();
    }
}
