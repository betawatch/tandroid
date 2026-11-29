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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ty1 extends wz1 {
    public boolean h2;
    public float i2;
    public float j2;
    public boolean k2;
    public final /* synthetic */ ChatActivityEnterView l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ty1(ChatActivityEnterView chatActivityEnterView, Context context, wqb wqbVar) {
        super(chatActivityEnterView, context, wqbVar);
        this.l2 = chatActivityEnterView;
        this.h2 = true;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, kv3, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ChatActivityEnterView chatActivityEnterView = this.l2;
        zv1 zv1Var = chatActivityEnterView.E3;
        View view = chatActivityEnterView.t6;
        if (view != null) {
            setWindowView(view);
        } else if (zv1Var == null || zv1Var.getParentLayout() == null || !((ActionBarLayout) zv1Var.getParentLayout()).b) {
            setWindowView(chatActivityEnterView.D3.getWindow().getDecorView());
        } else {
            setWindowView(zv1Var.getParentLayout().getWindow().getDecorView());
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
    @Override // gv3, org.telegram.ui.Components.EditTextBoldCursor, kv3, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        zo3 zo3Var;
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
        zo3 zo3Var2 = chatActivityEnterView2.z6;
        if (zo3Var2 == null || !zo3Var2.d) {
            io3 io3Var = chatActivityEnterView2.j1;
            if (io3Var == null) {
                zo3Var = null;
                z = zo3Var == null && zo3Var.d && getLayout() != null;
                float totalPaddingLeft = getTotalPaddingLeft();
                float offsetY = getOffsetY() + getTotalPaddingTop();
                if (z) {
                    canvas2 = canvas;
                    i = -1;
                } else {
                    int width = getLayout().getWidth();
                    int height = getLayout().getHeight();
                    zo3Var.getClass();
                    canvas2 = canvas;
                    i = canvas2.saveLayer(totalPaddingLeft - hm.L(8.0f), offsetY - hm.L(40.0f), width + totalPaddingLeft + hm.L(8.0f), hm.L(40.0f) + height + offsetY, null);
                }
                super.onDraw(canvas);
                if (z) {
                    chatActivityEnterView = chatActivityEnterView2;
                } else {
                    int width2 = getLayout().getWidth();
                    int height2 = getLayout().getHeight();
                    LinearGradient linearGradient = zo3Var.r;
                    ty1 ty1Var = zo3Var.b;
                    int[] iArr = zo3Var.A;
                    LinearGradient linearGradient2 = zo3Var.s;
                    float f7 = zo3Var.B;
                    Paint paint = zo3Var.q;
                    LinearGradient linearGradient3 = zo3Var.t;
                    Paint paint2 = zo3Var.p;
                    hya hyaVar = zo3Var.c;
                    int i5 = i;
                    if (zo3Var.I) {
                        i2 = width2;
                    } else {
                        zo3Var.I = true;
                        i2 = width2;
                        if (zo3Var.D) {
                            zo3Var.e = SystemClock.uptimeMillis();
                        }
                        Runnable runnable = zo3Var.H;
                        zo3Var.H = null;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                    float uptimeMillis = (SystemClock.uptimeMillis() - zo3Var.e) / 1000.0f;
                    float d = zo3Var.d(uptimeMillis);
                    float d2 = zo3Var.d(uptimeMillis - zo3Var.F);
                    float f8 = -hm.L(8.0f);
                    float f9 = -hm.L(40.0f);
                    float L = hm.L(8.0f) + i2;
                    float L2 = hm.L(40.0f) + height2;
                    canvas2.save();
                    canvas2.translate(totalPaddingLeft, offsetY);
                    if (zo3Var.C) {
                        float d3 = zo3Var.d(uptimeMillis - 0.28f);
                        f3 = 1.0f;
                        f = L;
                        zo3Var.e(linearGradient3, d3, Math.max(d3 + 1.0f, zo3Var.d(uptimeMillis - 0.12f)));
                        f2 = L2;
                        float f10 = uptimeMillis - (zo3Var.a / 1000.0f);
                        paint.setAlpha(f10 <= 0.0f ? op7.d4 : (int) (Math.max(0.0f, 1.0f - (f10 / 0.18f)) * 255.0f));
                    } else {
                        f = L;
                        f2 = L2;
                        f3 = 1.0f;
                        zo3Var.e(linearGradient3, d2 - hm.L(48.0f), d2);
                    }
                    paint.setShader(linearGradient3);
                    chatActivityEnterView = chatActivityEnterView2;
                    float f11 = f;
                    float f12 = f2;
                    canvas.drawRect(f8, f9, f11, f12, paint);
                    if (zo3Var.C) {
                        float f13 = zo3Var.E;
                        zo3Var.e(linearGradient2, d - f13, f13 + d);
                    } else {
                        zo3Var.e(linearGradient2, d2 - f7, d2);
                    }
                    paint2.setShader(linearGradient2);
                    canvas.drawRect(f8, f9, f11, f12, paint2);
                    canvas.restore();
                    canvas.restoreToCount(i5);
                    ty1Var.getLocationInWindow(iArr);
                    zo3Var.z = zo3Var.y - ((um8.A(ty1Var) ? ty1Var.getOffsetY() : 0.0f) + ((ty1Var.getTotalPaddingTop() + iArr[1]) - ty1Var.getScrollY()));
                    canvas.save();
                    canvas.translate(totalPaddingLeft, offsetY + zo3Var.z);
                    if (zo3Var.h != null) {
                        if (d - (zo3Var.C ? zo3Var.E : f7) < zo3Var.g) {
                            int saveLayer = canvas.saveLayer(f8, zo3Var.w - hm.L(2.0f), Math.max(f11, zo3Var.h.getWidth()), hm.L(2.0f) + zo3Var.w + zo3Var.x, null);
                            f4 = 0.0f;
                            canvas.drawBitmap(zo3Var.h, 0.0f, 0.0f, zo3Var.o);
                            if (zo3Var.C) {
                                float f14 = zo3Var.E;
                                zo3Var.e(linearGradient, d - f14, f14 + d);
                            } else {
                                zo3Var.e(linearGradient, d, d + f7);
                            }
                            paint2.setShader(linearGradient);
                            canvas.drawRect(f8, f9, Math.max(f11, zo3Var.h.getWidth()), Math.max(f12, hm.L(40.0f) + zo3Var.h.getHeight()), paint2);
                            canvas.restoreToCount(saveLayer);
                            float f15 = hm.p;
                            float max = Math.max(0.05f, (zo3Var.a - (SystemClock.uptimeMillis() - zo3Var.e)) / 1000.0f);
                            while (true) {
                                i3 = zo3Var.m;
                                if (i3 < zo3Var.k) {
                                    break;
                                }
                                float[] fArr = zo3Var.i;
                                int i6 = i3 * 3;
                                if (fArr[i6 + 2] > d) {
                                    break;
                                }
                                zo3Var.m = i3 + 1;
                                if (!zo3Var.C) {
                                    hyaVar.h(fArr[i6], fArr[i6 + 1], ((hyaVar.d() * 34.0f) + 10.0f) * f15, (-((hyaVar.d() * 20.0f) + 6.0f)) * f15, Math.min(max, (hyaVar.d() * 0.3f) + 0.26f), 0.0f);
                                } else if (hyaVar.d() >= 0.45f) {
                                    float[] fArr2 = zo3Var.i;
                                    hyaVar.h(fArr2[i6], fArr2[i6 + 1], ((hyaVar.d() * 60.0f) + 26.0f) * f15, (-((hyaVar.d() * 44.0f) + 10.0f)) * f15, Math.min(max, (hyaVar.d() * 0.14f) + 0.12f), 0.0f);
                                }
                            }
                            while (true) {
                                i4 = zo3Var.n;
                                if (i4 < zo3Var.l) {
                                    break;
                                }
                                float[] fArr3 = zo3Var.j;
                                int i7 = i4 * 3;
                                if (fArr3[i7 + 2] > d) {
                                    break;
                                }
                                float f16 = fArr3[i7];
                                int i8 = i7 + 1;
                                float f17 = fArr3[i8] - zo3Var.z;
                                zo3Var.n = i4 + 1;
                                float scrollY = ty1Var.getScrollY();
                                if (zo3Var.j[i8] >= scrollY - hm.L(2.0f) && zo3Var.j[i8] <= scrollY + zo3Var.x + hm.L(2.0f)) {
                                    hyaVar.i((((hyaVar.d() * 16.0f) + 6.0f) * f15) + f16, ((hyaVar.d() - 0.5f) * 14.0f * f15) + f17, f16, f17, Math.min(max, (hyaVar.d() * 0.08f) + zo3Var.F + 0.04f));
                                }
                            }
                            hyaVar.b(canvas, f3);
                            canvas.restore();
                            f5 = uptimeMillis * 1000.0f;
                            f6 = zo3Var.a;
                            if (zo3Var.C) {
                                f4 = 180.0f;
                            }
                            if (f5 < f6 + f4) {
                                zo3Var.c();
                            } else {
                                ty1Var.invalidate();
                            }
                        }
                    }
                    f4 = 0.0f;
                    float f152 = hm.p;
                    float max2 = Math.max(0.05f, (zo3Var.a - (SystemClock.uptimeMillis() - zo3Var.e)) / 1000.0f);
                    while (true) {
                        i3 = zo3Var.m;
                        if (i3 < zo3Var.k) {
                        }
                    }
                    while (true) {
                        i4 = zo3Var.n;
                        if (i4 < zo3Var.l) {
                        }
                    }
                    hyaVar.b(canvas, f3);
                    canvas.restore();
                    f5 = uptimeMillis * 1000.0f;
                    f6 = zo3Var.a;
                    if (zo3Var.C) {
                    }
                    if (f5 < f6 + f4) {
                    }
                }
                if (getLayout() == null && this.h2) {
                    this.h2 = false;
                    chatActivityEnterView.P(true);
                    return;
                }
            }
            zo3Var2 = io3Var.a;
        }
        zo3Var = zo3Var2;
        if (zo3Var == null) {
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

    @Override // wz1, gv3, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.l2;
        if (chatActivityEnterView.U != chatActivityEnterView.F0.getLineCount()) {
            boolean z = false;
            chatActivityEnterView.f2((chatActivityEnterView.F0.getLineCount() <= 2 || chatActivityEnterView.F0.getText() == null || TextUtils.isEmpty(chatActivityEnterView.F0.getText().toString().trim())) ? false : true);
            if (chatActivityEnterView.F0.getLineCount() > 2 && chatActivityEnterView.F0.getText() != null && !TextUtils.isEmpty(chatActivityEnterView.F0.getText().toString().trim())) {
                z = true;
            }
            chatActivityEnterView.m2(z);
        }
    }

    @Override // wz1, gv3, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            int i2 = ChatActivityEnterView.f8;
            ChatActivityEnterView chatActivityEnterView = this.l2;
            if (chatActivityEnterView.F0 != null) {
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) chatActivityEnterView.getContext().getSystemService("clipboard");
                    ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() >= 1 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                        String htmlText = primaryClip.getItemAt(0).getHtmlText();
                        if (!TextUtils.isEmpty(htmlText)) {
                            HashMap hashMap = new HashMap();
                            ArrayList z = ol9.z(htmlText, hashMap);
                            if (!z.isEmpty()) {
                                if (mm9.d(z, hashMap)) {
                                    ye7.t1(chatActivityEnterView.R);
                                    boolean z2 = f21.a;
                                    int max = Math.max(0, chatActivityEnterView.F0.getSelectionStart());
                                    int min = Math.min(chatActivityEnterView.F0.getText().length(), chatActivityEnterView.F0.getSelectionEnd());
                                    chatActivityEnterView.t1(chatActivityEnterView.F0.getText().subSequence(0, Math.min(max, min)), chatActivityEnterView.F0.getText().subSequence(Math.max(max, min), chatActivityEnterView.F0.getText().length()), htmlText);
                                    return true;
                                }
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(mm9.f(z, false));
                                uw3.m(spannableStringBuilder, chatActivityEnterView.F0.getPaint().getFontMetricsInt(), false, null, 0);
                                hn[] hnVarArr = (hn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), hn.class);
                                if (hnVarArr != null) {
                                    for (hn hnVar : hnVarArr) {
                                        hnVar.applyFontMetrics(chatActivityEnterView.F0.getPaint().getFontMetricsInt(), wm.f());
                                    }
                                }
                                int max2 = Math.max(0, chatActivityEnterView.F0.getSelectionStart());
                                int min2 = Math.min(chatActivityEnterView.F0.getText().length(), chatActivityEnterView.F0.getSelectionEnd());
                                f49[] f49VarArr = (f49[]) chatActivityEnterView.F0.getText().getSpans(max2, min2, f49.class);
                                if (f49VarArr == null || f49VarArr.length <= 0) {
                                    g49.c(spannableStringBuilder);
                                } else {
                                    f49[] f49VarArr2 = (f49[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), f49.class);
                                    for (int i3 = 0; i3 < f49VarArr2.length; i3++) {
                                        spannableStringBuilder.removeSpan(f49VarArr2[i3]);
                                        spannableStringBuilder.removeSpan(f49VarArr2[i3].a);
                                    }
                                }
                                ty1 ty1Var = chatActivityEnterView.F0;
                                ty1Var.setText(ty1Var.getText().replace(max2, min2, spannableStringBuilder));
                                chatActivityEnterView.F0.setSelection(Math.min(max2 + spannableStringBuilder.length(), chatActivityEnterView.F0.getText().length()));
                                return true;
                            }
                        }
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // wz1, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ChatActivityEnterView chatActivityEnterView = this.l2;
        if (!chatActivityEnterView.z()) {
            if (motionEvent.getAction() == 0 && chatActivityEnterView.O3 != null) {
                asb.l(this, 36, brb.mg, chatActivityEnterView.K4);
                chatActivityEnterView.O3.W0();
            }
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            this.i2 = motionEvent.getX();
            this.j2 = motionEvent.getY();
            this.k2 = true;
        } else if (this.k2 && motionEvent.getAction() == 2) {
            if (Math.abs(motionEvent.getX() - this.i2) > hm.e || Math.abs(motionEvent.getY() - this.j2) > hm.e) {
                this.k2 = false;
            }
        } else if (this.k2) {
            if (chatActivityEnterView.O3 != null) {
                asb.l(this, 36, brb.mg, chatActivityEnterView.K4);
                chatActivityEnterView.O3.W0();
            }
            ty1 ty1Var = chatActivityEnterView.F0;
            if (ty1Var != null && !hm.E3(ty1Var)) {
                chatActivityEnterView.F0.clearFocus();
                chatActivityEnterView.F0.requestFocus();
            }
        }
        return this.k2;
    }

    @Override // wz1, kv3
    public final void setOffsetY(float f) {
        super.setOffsetY(f);
        this.l2.n2.invalidate();
    }
}
