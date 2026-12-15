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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class az1 extends d02 {
    public boolean h2;
    public float i2;
    public float j2;
    public boolean k2;
    public final /* synthetic */ ChatActivityEnterView l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az1(ChatActivityEnterView chatActivityEnterView, Context context, yxb yxbVar) {
        super(chatActivityEnterView, context, yxbVar);
        this.l2 = chatActivityEnterView;
        this.h2 = true;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, bx3, android.widget.TextView, android.view.View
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
    @Override // xw3, org.telegram.ui.Components.EditTextBoldCursor, bx3, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        pq3 pq3Var;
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
        pq3 pq3Var2 = chatActivityEnterView2.y6;
        if (pq3Var2 == null || !pq3Var2.d) {
            zp3 zp3Var = chatActivityEnterView2.j1;
            if (zp3Var == null) {
                pq3Var = null;
                z = pq3Var == null && pq3Var.d && getLayout() != null;
                float totalPaddingLeft = getTotalPaddingLeft();
                float offsetY = getOffsetY() + getTotalPaddingTop();
                if (z) {
                    canvas2 = canvas;
                    i = -1;
                } else {
                    int width = getLayout().getWidth();
                    int height = getLayout().getHeight();
                    pq3Var.getClass();
                    canvas2 = canvas;
                    i = canvas2.saveLayer(totalPaddingLeft - bm.M(8.0f), offsetY - bm.M(40.0f), width + totalPaddingLeft + bm.M(8.0f), bm.M(40.0f) + height + offsetY, null);
                }
                super.onDraw(canvas);
                if (z) {
                    chatActivityEnterView = chatActivityEnterView2;
                } else {
                    int width2 = getLayout().getWidth();
                    int height2 = getLayout().getHeight();
                    LinearGradient linearGradient = pq3Var.r;
                    az1 az1Var = pq3Var.b;
                    int[] iArr = pq3Var.A;
                    LinearGradient linearGradient2 = pq3Var.s;
                    float f7 = pq3Var.B;
                    Paint paint = pq3Var.q;
                    LinearGradient linearGradient3 = pq3Var.t;
                    Paint paint2 = pq3Var.p;
                    h5b h5bVar = pq3Var.c;
                    int i5 = i;
                    if (pq3Var.I) {
                        i2 = width2;
                    } else {
                        pq3Var.I = true;
                        i2 = width2;
                        if (pq3Var.D) {
                            pq3Var.e = SystemClock.uptimeMillis();
                        }
                        Runnable runnable = pq3Var.H;
                        pq3Var.H = null;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                    float uptimeMillis = (SystemClock.uptimeMillis() - pq3Var.e) / 1000.0f;
                    float d = pq3Var.d(uptimeMillis);
                    float d2 = pq3Var.d(uptimeMillis - pq3Var.F);
                    float f8 = -bm.M(8.0f);
                    float f9 = -bm.M(40.0f);
                    float M = bm.M(8.0f) + i2;
                    float M2 = bm.M(40.0f) + height2;
                    canvas2.save();
                    canvas2.translate(totalPaddingLeft, offsetY);
                    if (pq3Var.C) {
                        float d3 = pq3Var.d(uptimeMillis - 0.28f);
                        f3 = 1.0f;
                        f = M;
                        pq3Var.e(linearGradient3, d3, Math.max(d3 + 1.0f, pq3Var.d(uptimeMillis - 0.12f)));
                        f2 = M2;
                        float f10 = uptimeMillis - (pq3Var.a / 1000.0f);
                        paint.setAlpha(f10 <= 0.0f ? rv7.d4 : (int) (Math.max(0.0f, 1.0f - (f10 / 0.18f)) * 255.0f));
                    } else {
                        f = M;
                        f2 = M2;
                        f3 = 1.0f;
                        pq3Var.e(linearGradient3, d2 - bm.M(48.0f), d2);
                    }
                    paint.setShader(linearGradient3);
                    chatActivityEnterView = chatActivityEnterView2;
                    float f11 = f;
                    float f12 = f2;
                    canvas.drawRect(f8, f9, f11, f12, paint);
                    if (pq3Var.C) {
                        float f13 = pq3Var.E;
                        pq3Var.e(linearGradient2, d - f13, f13 + d);
                    } else {
                        pq3Var.e(linearGradient2, d2 - f7, d2);
                    }
                    paint2.setShader(linearGradient2);
                    canvas.drawRect(f8, f9, f11, f12, paint2);
                    canvas.restore();
                    canvas.restoreToCount(i5);
                    az1Var.getLocationInWindow(iArr);
                    pq3Var.z = pq3Var.y - ((ct8.B(az1Var) ? az1Var.getOffsetY() : 0.0f) + ((az1Var.getTotalPaddingTop() + iArr[1]) - az1Var.getScrollY()));
                    canvas.save();
                    canvas.translate(totalPaddingLeft, offsetY + pq3Var.z);
                    if (pq3Var.h != null) {
                        if (d - (pq3Var.C ? pq3Var.E : f7) < pq3Var.g) {
                            int saveLayer = canvas.saveLayer(f8, pq3Var.w - bm.M(2.0f), Math.max(f11, pq3Var.h.getWidth()), bm.M(2.0f) + pq3Var.w + pq3Var.x, null);
                            f4 = 0.0f;
                            canvas.drawBitmap(pq3Var.h, 0.0f, 0.0f, pq3Var.o);
                            if (pq3Var.C) {
                                float f14 = pq3Var.E;
                                pq3Var.e(linearGradient, d - f14, f14 + d);
                            } else {
                                pq3Var.e(linearGradient, d, d + f7);
                            }
                            paint2.setShader(linearGradient);
                            canvas.drawRect(f8, f9, Math.max(f11, pq3Var.h.getWidth()), Math.max(f12, bm.M(40.0f) + pq3Var.h.getHeight()), paint2);
                            canvas.restoreToCount(saveLayer);
                            float f15 = bm.p;
                            float max = Math.max(0.05f, (pq3Var.a - (SystemClock.uptimeMillis() - pq3Var.e)) / 1000.0f);
                            while (true) {
                                i3 = pq3Var.m;
                                if (i3 < pq3Var.k) {
                                    break;
                                }
                                float[] fArr = pq3Var.i;
                                int i6 = i3 * 3;
                                if (fArr[i6 + 2] > d) {
                                    break;
                                }
                                pq3Var.m = i3 + 1;
                                if (!pq3Var.C) {
                                    h5bVar.h(fArr[i6], fArr[i6 + 1], ((h5bVar.d() * 34.0f) + 10.0f) * f15, (-((h5bVar.d() * 20.0f) + 6.0f)) * f15, Math.min(max, (h5bVar.d() * 0.3f) + 0.26f), 0.0f);
                                } else if (h5bVar.d() >= 0.45f) {
                                    float[] fArr2 = pq3Var.i;
                                    h5bVar.h(fArr2[i6], fArr2[i6 + 1], ((h5bVar.d() * 60.0f) + 26.0f) * f15, (-((h5bVar.d() * 44.0f) + 10.0f)) * f15, Math.min(max, (h5bVar.d() * 0.14f) + 0.12f), 0.0f);
                                }
                            }
                            while (true) {
                                i4 = pq3Var.n;
                                if (i4 < pq3Var.l) {
                                    break;
                                }
                                float[] fArr3 = pq3Var.j;
                                int i7 = i4 * 3;
                                if (fArr3[i7 + 2] > d) {
                                    break;
                                }
                                float f16 = fArr3[i7];
                                int i8 = i7 + 1;
                                float f17 = fArr3[i8] - pq3Var.z;
                                pq3Var.n = i4 + 1;
                                float scrollY = az1Var.getScrollY();
                                if (pq3Var.j[i8] >= scrollY - bm.M(2.0f) && pq3Var.j[i8] <= scrollY + pq3Var.x + bm.M(2.0f)) {
                                    h5bVar.i((((h5bVar.d() * 16.0f) + 6.0f) * f15) + f16, ((h5bVar.d() - 0.5f) * 14.0f * f15) + f17, f16, f17, Math.min(max, (h5bVar.d() * 0.08f) + pq3Var.F + 0.04f));
                                }
                            }
                            h5bVar.b(canvas, f3);
                            canvas.restore();
                            f5 = uptimeMillis * 1000.0f;
                            f6 = pq3Var.a;
                            if (pq3Var.C) {
                                f4 = 180.0f;
                            }
                            if (f5 < f6 + f4) {
                                pq3Var.c();
                            } else {
                                az1Var.invalidate();
                            }
                        }
                    }
                    f4 = 0.0f;
                    float f152 = bm.p;
                    float max2 = Math.max(0.05f, (pq3Var.a - (SystemClock.uptimeMillis() - pq3Var.e)) / 1000.0f);
                    while (true) {
                        i3 = pq3Var.m;
                        if (i3 < pq3Var.k) {
                        }
                    }
                    while (true) {
                        i4 = pq3Var.n;
                        if (i4 < pq3Var.l) {
                        }
                    }
                    h5bVar.b(canvas, f3);
                    canvas.restore();
                    f5 = uptimeMillis * 1000.0f;
                    f6 = pq3Var.a;
                    if (pq3Var.C) {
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
            pq3Var2 = zp3Var.a;
        }
        pq3Var = pq3Var2;
        if (pq3Var == null) {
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

    @Override // d02, xw3, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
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

    @Override // d02, xw3, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            int i2 = ChatActivityEnterView.U7;
            ChatActivityEnterView chatActivityEnterView = this.l2;
            if (chatActivityEnterView.F0 != null) {
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) chatActivityEnterView.getContext().getSystemService("clipboard");
                    ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() >= 1 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                        String htmlText = primaryClip.getItemAt(0).getHtmlText();
                        if (!TextUtils.isEmpty(htmlText)) {
                            HashMap hashMap = new HashMap();
                            ArrayList z = qr9.z(htmlText, hashMap);
                            if (!z.isEmpty()) {
                                if (os9.d(z, hashMap)) {
                                    lj7.s1(chatActivityEnterView.R);
                                    boolean z2 = o21.a;
                                    int max = Math.max(0, chatActivityEnterView.F0.getSelectionStart());
                                    int min = Math.min(chatActivityEnterView.F0.getText().length(), chatActivityEnterView.F0.getSelectionEnd());
                                    chatActivityEnterView.q1(chatActivityEnterView.F0.getText().subSequence(0, Math.min(max, min)), chatActivityEnterView.F0.getText().subSequence(Math.max(max, min), chatActivityEnterView.F0.getText().length()), htmlText);
                                    return true;
                                }
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(os9.f(z, false));
                                qy3.m(spannableStringBuilder, chatActivityEnterView.F0.getPaint().getFontMetricsInt(), false, null, 0);
                                bn[] bnVarArr = (bn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bn.class);
                                if (bnVarArr != null) {
                                    for (bn bnVar : bnVarArr) {
                                        bnVar.applyFontMetrics(chatActivityEnterView.F0.getPaint().getFontMetricsInt(), qm.f());
                                    }
                                }
                                int max2 = Math.max(0, chatActivityEnterView.F0.getSelectionStart());
                                int min2 = Math.min(chatActivityEnterView.F0.getText().length(), chatActivityEnterView.F0.getSelectionEnd());
                                sa9[] sa9VarArr = (sa9[]) chatActivityEnterView.F0.getText().getSpans(max2, min2, sa9.class);
                                if (sa9VarArr == null || sa9VarArr.length <= 0) {
                                    ta9.c(spannableStringBuilder);
                                } else {
                                    sa9[] sa9VarArr2 = (sa9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), sa9.class);
                                    for (int i3 = 0; i3 < sa9VarArr2.length; i3++) {
                                        spannableStringBuilder.removeSpan(sa9VarArr2[i3]);
                                        spannableStringBuilder.removeSpan(sa9VarArr2[i3].a);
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
                    bg4.g(e, true);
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
                ezb.l(this, 36, cyb.gg, chatActivityEnterView.K4);
                chatActivityEnterView.O3.O0();
            }
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            this.i2 = motionEvent.getX();
            this.j2 = motionEvent.getY();
            this.k2 = true;
        } else if (this.k2 && motionEvent.getAction() == 2) {
            if (Math.abs(motionEvent.getX() - this.i2) > bm.e || Math.abs(motionEvent.getY() - this.j2) > bm.e) {
                this.k2 = false;
            }
        } else if (this.k2) {
            if (chatActivityEnterView.O3 != null) {
                ezb.l(this, 36, cyb.gg, chatActivityEnterView.K4);
                chatActivityEnterView.O3.O0();
            }
            az1 az1Var = chatActivityEnterView.F0;
            if (az1Var != null && !bm.H3(az1Var)) {
                chatActivityEnterView.F0.clearFocus();
                chatActivityEnterView.F0.requestFocus();
            }
        }
        return this.k2;
    }

    @Override // d02, bx3
    public final void setOffsetY(float f) {
        super.setOffsetY(f);
        this.l2.n2.invalidate();
    }
}
