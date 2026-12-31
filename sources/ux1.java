// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ux1 extends xv3 {
    public bc1 i2;
    public final /* synthetic */ ChatActivityEnterView j2;
    public boolean k2;
    public float l2;
    public float m2;
    public boolean n2;
    public final /* synthetic */ ChatActivityEnterView o2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ux1(ChatActivityEnterView chatActivityEnterView, Context context, wue wueVar) {
        super(context, wueVar);
        this.o2 = chatActivityEnterView;
        this.j2 = chatActivityEnterView;
        this.k2 = true;
    }

    @Override // xv3
    public final void F() {
        vy1 vy1Var = this.j2.R3;
        if (vy1Var != null) {
            vy1Var.V0();
        }
    }

    @Override // xv3
    public final void G() {
        vy1 vy1Var = this.j2.R3;
        if (vy1Var != null) {
            vy1Var.j();
        }
    }

    public final void K(Uri uri, String str) {
        wu1 wu1Var = this.j2.H3;
        Utilities.e.b(new qo1((Object) this, (Object) uri, (Object) pm.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), wu1Var != null && wu1Var.B()), (byte) 10));
    }

    public final void L(int i, int i2) {
        boolean z = getMeasuredWidth() == 0 && getMeasuredHeight() == 0;
        ChatActivityEnterView chatActivityEnterView = this.j2;
        chatActivityEnterView.W = z;
        super.onMeasure(i, i2);
        if (chatActivityEnterView.W) {
            int lineCount = getLineCount();
            chatActivityEnterView.a0 = lineCount;
            chatActivityEnterView.k2(lineCount > 2 && !TextUtils.isEmpty(getText().toString().trim()));
            chatActivityEnterView.r2(chatActivityEnterView.a0 > 2 && !TextUtils.isEmpty(getText().toString().trim()));
        }
        chatActivityEnterView.W = false;
    }

    public final boolean M(int i) {
        if (i == 16908322) {
            ChatActivityEnterView chatActivityEnterView = this.j2;
            chatActivityEnterView.P2 = true;
            ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("image/*") && chatActivityEnterView.T2 == null) {
                K(primaryClip.getItemAt(0).getUri(), primaryClip.getDescription().getMimeType(0));
            }
        }
        return super.onTextContextMenuItem(i);
    }

    public final boolean N(MotionEvent motionEvent) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        byte b = 0;
        if (!chatActivityEnterView.w4 && chatActivityEnterView.t4 == null) {
            if (!chatActivityEnterView.D0 && !chatActivityEnterView.Z0()) {
                bc1 bc1Var = this.i2;
                if (bc1Var == null) {
                    bc1Var = new bc1(this);
                    this.i2 = bc1Var;
                    bc1Var.h = new sy1(this, b);
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = pm.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                bc1Var.i = false;
                bc1Var.c = 0;
                bc1Var.a(rectF);
                return this.i2.b(motionEvent);
            }
            byte b2 = 1;
            if (chatActivityEnterView.a1() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.J2 != 0) {
                    chatActivityEnterView.g2(0, false);
                    chatActivityEnterView.Y0.r(false);
                    requestFocus();
                }
                chatActivityEnterView.p2(pm.D ? 0 : 2, 0, true, true);
                if (!chatActivityEnterView.r4) {
                    chatActivityEnterView.w1();
                    return true;
                }
                chatActivityEnterView.h2(false, true, false, true);
                chatActivityEnterView.d4 = true;
                pm.i3(new sy1(this, b2), 200L);
                return true;
            }
            try {
                return super.onTouchEvent(motionEvent);
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        return false;
    }

    public final void O(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        wu1 wu1Var = chatActivityEnterView.H3;
        if (wu1Var == null || wu1Var.getParentActivity() == null) {
            return;
        }
        byte b = 0;
        ds6 ds6Var = (ds6) arrayList.get(0);
        if (chatActivityEnterView.r3) {
            pm.x1(this);
            pm.i3(new ty1(this, arrayList, file, b), 100L);
        } else {
            PhotoViewer.q0().U1(null, wu1Var, chatActivityEnterView.N4);
            PhotoViewer.q0().p1(arrayList, 0, 2, false, new uy1(this, ds6Var, file), chatActivityEnterView.H3);
        }
    }

    public final void P(lh3 lh3Var, boolean z, int i, int i2) {
        z77 threadMessage;
        z77 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.j2;
        wu1 wu1Var = chatActivityEnterView.H3;
        w97 w97Var = chatActivityEnterView.P0;
        if (w97Var != null) {
            w97Var.f(true);
            chatActivityEnterView.P0 = null;
        }
        nu1 nu1Var = chatActivityEnterView.N3;
        if (nu1Var != null && wu1Var != null && nu1Var.f) {
            wu1Var.Lc();
            return;
        }
        qt5 qt5Var = (qt5) lh3Var.b;
        boolean hasMimeType = qt5Var.getDescription().hasMimeType("image/gif");
        l5 l5Var = chatActivityEnterView.V;
        if (hasMimeType) {
            Uri a = qt5Var.a();
            long j = chatActivityEnterView.I3;
            z77 z77Var = chatActivityEnterView.L3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            hba.S(l5Var, null, null, a, null, "image/gif", j, z77Var, threadMessage2, null, chatActivityEnterView.N3, z, lh3Var, wu1Var != null ? wu1Var.h7() : null);
        } else {
            Uri a2 = qt5Var.a();
            long j2 = chatActivityEnterView.I3;
            z77 z77Var2 = chatActivityEnterView.L3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            hba.X(l5Var, a2, j2, z77Var2, threadMessage, lh3Var, null, z, 0, wu1Var != null ? wu1Var.h7() : null);
        }
        vy1 vy1Var = chatActivityEnterView.R3;
        if (vy1Var != null) {
            vy1Var.K(null, true, i, i2, 0L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0063 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0076  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i;
        boolean z = false;
        if (this.j2.e0) {
            return false;
        }
        if (keyEvent.getAction() == 0 && keyEvent.isCtrlPressed() && !keyEvent.isAltPressed()) {
            int i2 = 4;
            if (keyEvent.isShiftPressed()) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 41) {
                    if (keyCode != 44) {
                        if (keyCode == 47 || keyCode == 52) {
                            i = 8;
                        }
                        i = 0;
                    } else {
                        i = 256;
                    }
                    if (!z) {
                    }
                    if (z) {
                    }
                }
                i = 4;
                if (!z) {
                }
                if (z) {
                }
            } else {
                int keyCode2 = keyEvent.getKeyCode();
                if (keyCode2 != 30) {
                    if (keyCode2 != 33) {
                        if (keyCode2 == 37) {
                            i = 2;
                        } else if (keyCode2 != 39) {
                            if (keyCode2 == 49) {
                                i = 16;
                            }
                            i = 0;
                        } else {
                            i = 0;
                            z = true;
                        }
                    }
                    i = 4;
                } else {
                    i = 1;
                }
                if ((!z || i != 0) && getSelectionStart() != getSelectionEnd()) {
                    if (z) {
                        E(null);
                        return true;
                    }
                    if (getText() != null) {
                        int selectionStart = getSelectionStart();
                        int selectionEnd = getSelectionEnd();
                        if (selectionStart >= 0 && selectionEnd >= 0) {
                            if (selectionStart > selectionEnd) {
                                selectionEnd = selectionStart;
                                selectionStart = selectionEnd;
                            }
                            if (selectionStart < selectionEnd) {
                                if ((c(selectionStart, selectionEnd) & i) == 0) {
                                    if (i == 4) {
                                        i2 = 49435;
                                    } else if (i == 16384) {
                                        i2 = 32772;
                                    } else if (i == 32768) {
                                        i2 = 16388;
                                    }
                                    b(i2, selectionStart, selectionEnd);
                                    a(i, selectionStart, selectionEnd);
                                    return true;
                                }
                                b(i, selectionStart, selectionEnd);
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final wue getResourcesProvider() {
        return this.j2.N4;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        wu1 wu1Var = chatActivityEnterView.H3;
        if (wu1Var != null) {
            wu1Var.extendActionMode(menu);
        } else {
            chatActivityEnterView.H0(menu);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, bw3, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ChatActivityEnterView chatActivityEnterView = this.o2;
        wu1 wu1Var = chatActivityEnterView.H3;
        View view = chatActivityEnterView.v6;
        if (view != null) {
            setWindowView(view);
        } else if (wu1Var == null || wu1Var.getParentLayout() == null || !((ActionBarLayout) wu1Var.getParentLayout()).b) {
            setWindowView(chatActivityEnterView.G3.getWindow().getDecorView());
        } else {
            setWindowView(wu1Var.getParentLayout().getWindow().getDecorView());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (onCreateInputConnection == null) {
            return null;
        }
        try {
            float f = ChatActivityEnterView.s9;
            if ((chatActivityEnterView.T2 != null) || chatActivityEnterView.o9) {
                yw3.b(editorInfo, null);
            } else {
                yw3.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            }
            return a1i.a(onCreateInputConnection, editorInfo, new xc1((Object) this, (byte) 15));
        } catch (Throwable th) {
            qe4.g(th, true);
            return onCreateInputConnection;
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
    @Override // xv3, org.telegram.ui.Components.EditTextBoldCursor, bw3, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        pp3 pp3Var;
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
        pp3 pp3Var2 = chatActivityEnterView2.B6;
        if (pp3Var2 == null || !pp3Var2.d) {
            xo3 xo3Var = chatActivityEnterView2.m1;
            if (xo3Var == null) {
                pp3Var = null;
                z = pp3Var == null && pp3Var.d && getLayout() != null;
                float totalPaddingLeft = getTotalPaddingLeft();
                float offsetY = getOffsetY() + getTotalPaddingTop();
                if (z) {
                    canvas2 = canvas;
                    i = -1;
                } else {
                    int width = getLayout().getWidth();
                    int height = getLayout().getHeight();
                    pp3Var.getClass();
                    canvas2 = canvas;
                    i = canvas2.saveLayer(totalPaddingLeft - pm.M(8.0f), offsetY - pm.M(40.0f), width + totalPaddingLeft + pm.M(8.0f), pm.M(40.0f) + height + offsetY, null);
                }
                super.onDraw(canvas);
                if (z) {
                    chatActivityEnterView = chatActivityEnterView2;
                } else {
                    int width2 = getLayout().getWidth();
                    int height2 = getLayout().getHeight();
                    LinearGradient linearGradient = pp3Var.r;
                    ux1 ux1Var = pp3Var.b;
                    int[] iArr = pp3Var.A;
                    LinearGradient linearGradient2 = pp3Var.s;
                    float f7 = pp3Var.B;
                    Paint paint = pp3Var.q;
                    LinearGradient linearGradient3 = pp3Var.t;
                    Paint paint2 = pp3Var.p;
                    oya oyaVar = pp3Var.c;
                    int i5 = i;
                    if (pp3Var.I) {
                        i2 = width2;
                    } else {
                        pp3Var.I = true;
                        i2 = width2;
                        if (pp3Var.D) {
                            pp3Var.e = SystemClock.uptimeMillis();
                        }
                        Runnable runnable = pp3Var.H;
                        pp3Var.H = null;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                    float uptimeMillis = (SystemClock.uptimeMillis() - pp3Var.e) / 1000.0f;
                    float d = pp3Var.d(uptimeMillis);
                    float d2 = pp3Var.d(uptimeMillis - pp3Var.F);
                    float f8 = -pm.M(8.0f);
                    float f9 = -pm.M(40.0f);
                    float M = pm.M(8.0f) + i2;
                    float M2 = pm.M(40.0f) + height2;
                    canvas2.save();
                    canvas2.translate(totalPaddingLeft, offsetY);
                    if (pp3Var.C) {
                        float d3 = pp3Var.d(uptimeMillis - 0.28f);
                        f3 = 1.0f;
                        f = M;
                        pp3Var.e(linearGradient3, d3, Math.max(d3 + 1.0f, pp3Var.d(uptimeMillis - 0.12f)));
                        f2 = M2;
                        float f10 = uptimeMillis - (pp3Var.a / 1000.0f);
                        paint.setAlpha(f10 <= 0.0f ? ws7.d4 : (int) (Math.max(0.0f, 1.0f - (f10 / 0.18f)) * 255.0f));
                    } else {
                        f = M;
                        f2 = M2;
                        f3 = 1.0f;
                        pp3Var.e(linearGradient3, d2 - pm.M(48.0f), d2);
                    }
                    paint.setShader(linearGradient3);
                    chatActivityEnterView = chatActivityEnterView2;
                    float f11 = f;
                    float f12 = f2;
                    canvas.drawRect(f8, f9, f11, f12, paint);
                    if (pp3Var.C) {
                        float f13 = pp3Var.E;
                        pp3Var.e(linearGradient2, d - f13, f13 + d);
                    } else {
                        pp3Var.e(linearGradient2, d2 - f7, d2);
                    }
                    paint2.setShader(linearGradient2);
                    canvas.drawRect(f8, f9, f11, f12, paint2);
                    canvas.restore();
                    canvas.restoreToCount(i5);
                    ux1Var.getLocationInWindow(iArr);
                    pp3Var.z = pp3Var.y - ((qp8.B(ux1Var) ? ux1Var.getOffsetY() : 0.0f) + ((ux1Var.getTotalPaddingTop() + iArr[1]) - ux1Var.getScrollY()));
                    canvas.save();
                    canvas.translate(totalPaddingLeft, offsetY + pp3Var.z);
                    if (pp3Var.h != null) {
                        if (d - (pp3Var.C ? pp3Var.E : f7) < pp3Var.g) {
                            int saveLayer = canvas.saveLayer(f8, pp3Var.w - pm.M(2.0f), Math.max(f11, pp3Var.h.getWidth()), pm.M(2.0f) + pp3Var.w + pp3Var.x, null);
                            f4 = 0.0f;
                            canvas.drawBitmap(pp3Var.h, 0.0f, 0.0f, pp3Var.o);
                            if (pp3Var.C) {
                                float f14 = pp3Var.E;
                                pp3Var.e(linearGradient, d - f14, f14 + d);
                            } else {
                                pp3Var.e(linearGradient, d, d + f7);
                            }
                            paint2.setShader(linearGradient);
                            canvas.drawRect(f8, f9, Math.max(f11, pp3Var.h.getWidth()), Math.max(f12, pm.M(40.0f) + pp3Var.h.getHeight()), paint2);
                            canvas.restoreToCount(saveLayer);
                            float f15 = pm.p;
                            float max = Math.max(0.05f, (pp3Var.a - (SystemClock.uptimeMillis() - pp3Var.e)) / 1000.0f);
                            while (true) {
                                i3 = pp3Var.m;
                                if (i3 < pp3Var.k) {
                                    break;
                                }
                                float[] fArr = pp3Var.i;
                                int i6 = i3 * 3;
                                if (fArr[i6 + 2] > d) {
                                    break;
                                }
                                pp3Var.m = i3 + 1;
                                if (!pp3Var.C) {
                                    oyaVar.h(fArr[i6], fArr[i6 + 1], ((oyaVar.d() * 34.0f) + 10.0f) * f15, (-((oyaVar.d() * 20.0f) + 6.0f)) * f15, Math.min(max, (oyaVar.d() * 0.3f) + 0.26f), 0.0f);
                                } else if (oyaVar.d() >= 0.45f) {
                                    float[] fArr2 = pp3Var.i;
                                    oyaVar.h(fArr2[i6], fArr2[i6 + 1], ((oyaVar.d() * 60.0f) + 26.0f) * f15, (-((oyaVar.d() * 44.0f) + 10.0f)) * f15, Math.min(max, (oyaVar.d() * 0.14f) + 0.12f), 0.0f);
                                }
                            }
                            while (true) {
                                i4 = pp3Var.n;
                                if (i4 < pp3Var.l) {
                                    break;
                                }
                                float[] fArr3 = pp3Var.j;
                                int i7 = i4 * 3;
                                if (fArr3[i7 + 2] > d) {
                                    break;
                                }
                                float f16 = fArr3[i7];
                                int i8 = i7 + 1;
                                float f17 = fArr3[i8] - pp3Var.z;
                                pp3Var.n = i4 + 1;
                                float scrollY = ux1Var.getScrollY();
                                if (pp3Var.j[i8] >= scrollY - pm.M(2.0f) && pp3Var.j[i8] <= scrollY + pp3Var.x + pm.M(2.0f)) {
                                    oyaVar.i((((oyaVar.d() * 16.0f) + 6.0f) * f15) + f16, ((oyaVar.d() - 0.5f) * 14.0f * f15) + f17, f16, f17, Math.min(max, (oyaVar.d() * 0.08f) + pp3Var.F + 0.04f));
                                }
                            }
                            oyaVar.b(canvas, f3);
                            canvas.restore();
                            f5 = uptimeMillis * 1000.0f;
                            f6 = pp3Var.a;
                            if (pp3Var.C) {
                                f4 = 180.0f;
                            }
                            if (f5 < f6 + f4) {
                                pp3Var.c();
                            } else {
                                ux1Var.invalidate();
                            }
                        }
                    }
                    f4 = 0.0f;
                    float f152 = pm.p;
                    float max2 = Math.max(0.05f, (pp3Var.a - (SystemClock.uptimeMillis() - pp3Var.e)) / 1000.0f);
                    while (true) {
                        i3 = pp3Var.m;
                        if (i3 < pp3Var.k) {
                        }
                    }
                    while (true) {
                        i4 = pp3Var.n;
                        if (i4 < pp3Var.l) {
                        }
                    }
                    oyaVar.b(canvas, f3);
                    canvas.restore();
                    f5 = uptimeMillis * 1000.0f;
                    f6 = pp3Var.a;
                    if (pp3Var.C) {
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
            pp3Var2 = xo3Var.a;
        }
        pp3Var = pp3Var2;
        if (pp3Var == null) {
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

    @Override // xv3, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        L(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.o2;
        if (chatActivityEnterView.a0 != chatActivityEnterView.I0.getLineCount()) {
            boolean z = false;
            chatActivityEnterView.k2((chatActivityEnterView.I0.getLineCount() <= 2 || chatActivityEnterView.I0.getText() == null || TextUtils.isEmpty(chatActivityEnterView.I0.getText().toString().trim())) ? false : true);
            if (chatActivityEnterView.I0.getLineCount() > 2 && chatActivityEnterView.I0.getText() != null && !TextUtils.isEmpty(chatActivityEnterView.I0.getText().toString().trim())) {
                z = true;
            }
            chatActivityEnterView.r2(z);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        vy1 vy1Var = this.j2.R3;
        if (vy1Var != null) {
            vy1Var.W();
        }
    }

    @Override // bw3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        wx5 wx5Var;
        ux1 ux1Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.j2;
        vy1 vy1Var = chatActivityEnterView.R3;
        if (vy1Var != null) {
            vy1Var.I();
        }
        tw1 tw1Var = chatActivityEnterView.U0;
        if (tw1Var != null) {
            boolean z = (chatActivityEnterView.H3 == null || (ux1Var = chatActivityEnterView.I0) == null || ux1Var.getSelectionEnd() == chatActivityEnterView.I0.getSelectionStart()) ? false : true;
            if (tw1Var.x != z) {
                tw1Var.x = z;
                tw1Var.invalidate();
            }
            if (z || (wx5Var = chatActivityEnterView.Q8) == null) {
                return;
            }
            wx5Var.v();
            chatActivityEnterView.Q8 = null;
        }
    }

    @Override // xv3, android.widget.EditText, android.widget.TextView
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
                            ArrayList z = vm9.z(htmlText, hashMap);
                            if (!z.isEmpty()) {
                                if (tn9.d(z, hashMap)) {
                                    gg7.w1(chatActivityEnterView.U);
                                    boolean z2 = n21.a;
                                    int max = Math.max(0, chatActivityEnterView.I0.getSelectionStart());
                                    int min = Math.min(chatActivityEnterView.I0.getText().length(), chatActivityEnterView.I0.getSelectionEnd());
                                    chatActivityEnterView.y1(chatActivityEnterView.I0.getText().subSequence(0, Math.min(max, min)), chatActivityEnterView.I0.getText().subSequence(Math.max(max, min), chatActivityEnterView.I0.getText().length()), htmlText);
                                    return true;
                                }
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tn9.f(z, false));
                                wx3.m(spannableStringBuilder, chatActivityEnterView.I0.getPaint().getFontMetricsInt(), false, null, 0);
                                pn[] pnVarArr = (pn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pn.class);
                                if (pnVarArr != null) {
                                    for (pn pnVar : pnVarArr) {
                                        pnVar.applyFontMetrics(chatActivityEnterView.I0.getPaint().getFontMetricsInt(), en.f());
                                    }
                                }
                                int max2 = Math.max(0, chatActivityEnterView.I0.getSelectionStart());
                                int min2 = Math.min(chatActivityEnterView.I0.getText().length(), chatActivityEnterView.I0.getSelectionEnd());
                                p69[] p69VarArr = (p69[]) chatActivityEnterView.I0.getText().getSpans(max2, min2, p69.class);
                                if (p69VarArr == null || p69VarArr.length <= 0) {
                                    q69.c(spannableStringBuilder);
                                } else {
                                    p69[] p69VarArr2 = (p69[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), p69.class);
                                    for (int i2 = 0; i2 < p69VarArr2.length; i2++) {
                                        spannableStringBuilder.removeSpan(p69VarArr2[i2]);
                                        spannableStringBuilder.removeSpan(p69VarArr2[i2].a);
                                    }
                                }
                                ux1 ux1Var = chatActivityEnterView.I0;
                                ux1Var.setText(ux1Var.getText().replace(max2, min2, spannableStringBuilder));
                                chatActivityEnterView.I0.setSelection(Math.min(max2 + spannableStringBuilder.length(), chatActivityEnterView.I0.getText().length()));
                                return true;
                            }
                        }
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        }
        return M(i);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ChatActivityEnterView chatActivityEnterView = this.o2;
        if (!chatActivityEnterView.B()) {
            if (motionEvent.getAction() == 0 && chatActivityEnterView.R3 != null) {
                bwe.l(this, 36, ave.gg, chatActivityEnterView.N4);
                chatActivityEnterView.R3.B0();
            }
            return N(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            this.l2 = motionEvent.getX();
            this.m2 = motionEvent.getY();
            this.n2 = true;
        } else if (this.n2 && motionEvent.getAction() == 2) {
            if (Math.abs(motionEvent.getX() - this.l2) > pm.e || Math.abs(motionEvent.getY() - this.m2) > pm.e) {
                this.n2 = false;
            }
        } else if (this.n2) {
            if (chatActivityEnterView.R3 != null) {
                bwe.l(this, 36, ave.gg, chatActivityEnterView.N4);
                chatActivityEnterView.R3.B0();
            }
            ux1 ux1Var = chatActivityEnterView.I0;
            if (ux1Var != null && !pm.J3(ux1Var)) {
                chatActivityEnterView.I0.clearFocus();
                chatActivityEnterView.I0.requestFocus();
            }
        }
        return this.n2;
    }

    @Override // android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        if (chatActivityEnterView.D0 || chatActivityEnterView.Z0()) {
            return super.requestFocus(i, rect);
        }
        return false;
    }

    @Override // android.view.View
    public final boolean requestRectangleOnScreen(Rect rect) {
        rect.bottom = pm.M(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override // bw3
    public final void setOffsetY(float f) {
        super.setOffsetY(f);
        cqa cqaVar = this.j2.e2;
        if (cqaVar.getForeground() != null) {
            cqaVar.invalidateDrawable(cqaVar.getForeground());
        }
        this.o2.q2.invalidate();
    }
}
