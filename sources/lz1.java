// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public abstract class lz1 extends fv3 {
    public nb1 f2;
    public final /* synthetic */ ChatActivityEnterView g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz1(ChatActivityEnterView chatActivityEnterView, Context context, atb atbVar) {
        super(context, atbVar);
        this.g2 = chatActivityEnterView;
    }

    @Override // fv3
    public final void E() {
        mz1 mz1Var = this.g2.O3;
        if (mz1Var != null) {
            mz1Var.s1();
        }
    }

    @Override // fv3
    public final void F() {
        mz1 mz1Var = this.g2.O3;
        if (mz1Var != null) {
            mz1Var.e();
        }
    }

    public final void J(Uri uri, String str) {
        ov1 ov1Var = this.g2.E3;
        Utilities.e.c(new co1(this, uri, gl.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), ov1Var != null && ov1Var.y()), (byte) 12));
    }

    public final void K(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        ov1 ov1Var = chatActivityEnterView.E3;
        if (ov1Var == null || ov1Var.getParentActivity() == null) {
            return;
        }
        byte b = 0;
        rr6 rr6Var = (rr6) arrayList.get(0);
        if (chatActivityEnterView.o3) {
            gl.u1(this);
            gl.e3(new jz1(this, arrayList, file, b), 100L);
        } else {
            PhotoViewer.r0().T1(null, ov1Var, chatActivityEnterView.K4);
            PhotoViewer.r0().o1(arrayList, 0, 2, false, new kz1(this, rr6Var, file), chatActivityEnterView.E3);
        }
    }

    public final void L(th4 th4Var, boolean z, int i, int i2) {
        z77 threadMessage;
        z77 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        ov1 ov1Var = chatActivityEnterView.E3;
        z97 z97Var = chatActivityEnterView.M0;
        if (z97Var != null) {
            z97Var.f(true);
            chatActivityEnterView.M0 = null;
        }
        dv1 dv1Var = chatActivityEnterView.K3;
        if (dv1Var != null && ov1Var != null && dv1Var.f) {
            ov1Var.tc();
            return;
        }
        ht5 ht5Var = (ht5) th4Var.b;
        boolean hasMimeType = ht5Var.getDescription().hasMimeType("image/gif");
        k5 k5Var = chatActivityEnterView.S;
        if (hasMimeType) {
            Uri f = ht5Var.f();
            long j = chatActivityEnterView.F3;
            z77 z77Var = chatActivityEnterView.I3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            oca.S(k5Var, null, null, f, null, "image/gif", j, z77Var, threadMessage2, null, chatActivityEnterView.K3, z, th4Var, ov1Var != null ? ov1Var.X6() : null);
        } else {
            Uri f2 = ht5Var.f();
            long j2 = chatActivityEnterView.F3;
            z77 z77Var2 = chatActivityEnterView.I3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            oca.X(k5Var, f2, j2, z77Var2, threadMessage, th4Var, null, z, 0, ov1Var != null ? ov1Var.X6() : null);
        }
        mz1 mz1Var = chatActivityEnterView.O3;
        if (mz1Var != null) {
            mz1Var.w(null, true, i, i2, 0L);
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
        if (this.g2.b0) {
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
                        D(null);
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
    public final atb getResourcesProvider() {
        return this.g2.K4;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        ov1 ov1Var = chatActivityEnterView.E3;
        if (ov1Var != null) {
            ov1Var.extendActionMode(menu);
        } else {
            chatActivityEnterView.F0(menu);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (onCreateInputConnection == null) {
            return null;
        }
        try {
            int i = ChatActivityEnterView.X7;
            if ((chatActivityEnterView.Q2 != null) || chatActivityEnterView.T7) {
                cw3.b(editorInfo, null);
            } else {
                cw3.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            }
            return rve.a(onCreateInputConnection, editorInfo, new fe1((Object) this, (byte) 14));
        } catch (Throwable th) {
            zd4.g(th, true);
            return onCreateInputConnection;
        }
    }

    @Override // fv3, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        boolean z = getMeasuredWidth() == 0 && getMeasuredHeight() == 0;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        chatActivityEnterView.T = z;
        super.onMeasure(i, i2);
        if (chatActivityEnterView.T) {
            int lineCount = getLineCount();
            chatActivityEnterView.U = lineCount;
            chatActivityEnterView.e2(lineCount > 2 && !TextUtils.isEmpty(getText().toString().trim()));
            chatActivityEnterView.l2(chatActivityEnterView.U > 2 && !TextUtils.isEmpty(getText().toString().trim()));
        }
        chatActivityEnterView.T = false;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        mz1 mz1Var = this.g2.O3;
        if (mz1Var != null) {
            mz1Var.I();
        }
    }

    @Override // jv3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        hx5 hx5Var;
        iy1 iy1Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.g2;
        mz1 mz1Var = chatActivityEnterView.O3;
        if (mz1Var != null) {
            mz1Var.v();
        }
        ix1 ix1Var = chatActivityEnterView.R0;
        if (ix1Var != null) {
            boolean z = (chatActivityEnterView.E3 == null || (iy1Var = chatActivityEnterView.F0) == null || iy1Var.getSelectionEnd() == chatActivityEnterView.F0.getSelectionStart()) ? false : true;
            if (ix1Var.x != z) {
                ix1Var.x = z;
                ix1Var.invalidate();
            }
            if (z || (hx5Var = chatActivityEnterView.x7) == null) {
                return;
            }
            hx5Var.v();
            chatActivityEnterView.x7 = null;
        }
    }

    @Override // fv3, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            ChatActivityEnterView chatActivityEnterView = this.g2;
            chatActivityEnterView.M2 = true;
            ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("image/*") && chatActivityEnterView.Q2 == null) {
                J(primaryClip.getItemAt(0).getUri(), primaryClip.getDescription().getMimeType(0));
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        final byte b = 0;
        if (!chatActivityEnterView.t4 && chatActivityEnterView.q4 == null) {
            if (!chatActivityEnterView.A0 && !chatActivityEnterView.T0()) {
                nb1 nb1Var = this.f2;
                if (nb1Var == null) {
                    nb1Var = new nb1(this);
                    this.f2 = nb1Var;
                    nb1Var.h = new Runnable(this) { // from class: iz1
                        public final /* synthetic */ lz1 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            lz1 lz1Var = this.b;
                            switch (b2) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = lz1Var.g2;
                                    int i = ChatActivityEnterView.X7;
                                    chatActivityEnterView2.k2();
                                    break;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = lz1Var.g2;
                                    chatActivityEnterView3.a4 = false;
                                    chatActivityEnterView3.p1();
                                    break;
                            }
                        }
                    };
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = gl.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                nb1Var.i = false;
                nb1Var.c = 0;
                nb1Var.a(rectF);
                return this.f2.b(motionEvent);
            }
            final byte b2 = 1;
            if (chatActivityEnterView.U0() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Z1(0, false);
                    chatActivityEnterView.V0.r(false);
                    requestFocus();
                }
                chatActivityEnterView.j2(gl.D ? 0 : 2, 0, true, true);
                if (!chatActivityEnterView.o4) {
                    chatActivityEnterView.p1();
                    return true;
                }
                chatActivityEnterView.b2(false, true, false, true);
                chatActivityEnterView.a4 = true;
                gl.e3(new Runnable(this) { // from class: iz1
                    public final /* synthetic */ lz1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        lz1 lz1Var = this.b;
                        switch (b22) {
                            case 0:
                                ChatActivityEnterView chatActivityEnterView2 = lz1Var.g2;
                                int i = ChatActivityEnterView.X7;
                                chatActivityEnterView2.k2();
                                break;
                            default:
                                ChatActivityEnterView chatActivityEnterView3 = lz1Var.g2;
                                chatActivityEnterView3.a4 = false;
                                chatActivityEnterView3.p1();
                                break;
                        }
                    }
                }, 200L);
                return true;
            }
            try {
                return super.onTouchEvent(motionEvent);
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        if (chatActivityEnterView.A0 || chatActivityEnterView.T0()) {
            return super.requestFocus(i, rect);
        }
        return false;
    }

    @Override // android.view.View
    public final boolean requestRectangleOnScreen(Rect rect) {
        rect.bottom = gl.M(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override // jv3
    public void setOffsetY(float f) {
        super.setOffsetY(f);
        wra wraVar = this.g2.b2;
        if (wraVar.getForeground() != null) {
            wraVar.invalidateDrawable(wraVar.getForeground());
        }
    }
}
