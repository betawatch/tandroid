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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class r12 extends n04 {
    public wd1 i2;
    public final /* synthetic */ ChatActivityEnterView j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r12(ChatActivityEnterView chatActivityEnterView, Context context, bqd bqdVar) {
        super(context, bqdVar);
        this.j2 = chatActivityEnterView;
    }

    @Override // n04
    public final void F() {
        s12 s12Var = this.j2.R3;
        if (s12Var != null) {
            s12Var.c1();
        }
    }

    @Override // n04
    public final void G() {
        s12 s12Var = this.j2.R3;
        if (s12Var != null) {
            s12Var.c();
        }
    }

    public final void K(Uri uri, String str) {
        qx1 qx1Var = this.j2.H3;
        Utilities.e.b(new cr1(this, uri, an.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), qx1Var != null && qx1Var.B()), (byte) 9));
    }

    public final void L(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        qx1 qx1Var = chatActivityEnterView.H3;
        if (qx1Var == null || qx1Var.getParentActivity() == null) {
            return;
        }
        byte b = 0;
        f17 f17Var = (f17) arrayList.get(0);
        if (chatActivityEnterView.r3) {
            an.x1(this);
            an.i3(new p12(this, arrayList, file, b), 100L);
        } else {
            PhotoViewer.s0().U1(null, qx1Var, chatActivityEnterView.N4);
            PhotoViewer.s0().p1(arrayList, 0, 2, false, new q12(this, f17Var, file), chatActivityEnterView.H3);
        }
    }

    public final void M(gk3 gk3Var, boolean z, int i, int i2) {
        hh7 threadMessage;
        hh7 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.j2;
        qx1 qx1Var = chatActivityEnterView.H3;
        hj7 hj7Var = chatActivityEnterView.P0;
        if (hj7Var != null) {
            hj7Var.f(true);
            chatActivityEnterView.P0 = null;
        }
        fx1 fx1Var = chatActivityEnterView.N3;
        if (fx1Var != null && qx1Var != null && fx1Var.f) {
            qx1Var.Jc();
            return;
        }
        m26 m26Var = (m26) gk3Var.b;
        boolean hasMimeType = m26Var.getDescription().hasMimeType("image/gif");
        k5 k5Var = chatActivityEnterView.V;
        if (hasMimeType) {
            Uri c = m26Var.c();
            long j = chatActivityEnterView.I3;
            hh7 hh7Var = chatActivityEnterView.L3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            xoa.S(k5Var, null, null, c, null, "image/gif", j, hh7Var, threadMessage2, null, chatActivityEnterView.N3, z, gk3Var, qx1Var != null ? qx1Var.h7() : null);
        } else {
            Uri c2 = m26Var.c();
            long j2 = chatActivityEnterView.I3;
            hh7 hh7Var2 = chatActivityEnterView.L3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            xoa.X(k5Var, c2, j2, hh7Var2, threadMessage, gk3Var, null, z, 0, qx1Var != null ? qx1Var.h7() : null);
        }
        s12 s12Var = chatActivityEnterView.R3;
        if (s12Var != null) {
            s12Var.o(null, true, i, i2, 0L);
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
    public final bqd getResourcesProvider() {
        return this.j2.N4;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        qx1 qx1Var = chatActivityEnterView.H3;
        if (qx1Var != null) {
            qx1Var.extendActionMode(menu);
        } else {
            chatActivityEnterView.H0(menu);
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
                p14.b(editorInfo, null);
            } else {
                p14.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            }
            return awg.a(onCreateInputConnection, editorInfo, new te1((Object) this, (byte) 15));
        } catch (Throwable th) {
            lk4.g(th, true);
            return onCreateInputConnection;
        }
    }

    @Override // n04, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        boolean z = getMeasuredWidth() == 0 && getMeasuredHeight() == 0;
        ChatActivityEnterView chatActivityEnterView = this.j2;
        chatActivityEnterView.W = z;
        super.onMeasure(i, i2);
        if (chatActivityEnterView.W) {
            int lineCount = getLineCount();
            chatActivityEnterView.a0 = lineCount;
            chatActivityEnterView.j2(lineCount > 2 && !TextUtils.isEmpty(getText().toString().trim()));
            chatActivityEnterView.q2(chatActivityEnterView.a0 > 2 && !TextUtils.isEmpty(getText().toString().trim()));
        }
        chatActivityEnterView.W = false;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        s12 s12Var = this.j2.R3;
        if (s12Var != null) {
            s12Var.z();
        }
    }

    @Override // r04, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        w66 w66Var;
        o02 o02Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.j2;
        s12 s12Var = chatActivityEnterView.R3;
        if (s12Var != null) {
            s12Var.m();
        }
        nz1 nz1Var = chatActivityEnterView.U0;
        if (nz1Var != null) {
            boolean z = (chatActivityEnterView.H3 == null || (o02Var = chatActivityEnterView.I0) == null || o02Var.getSelectionEnd() == chatActivityEnterView.I0.getSelectionStart()) ? false : true;
            if (nz1Var.x != z) {
                nz1Var.x = z;
                nz1Var.invalidate();
            }
            if (z || (w66Var = chatActivityEnterView.Q8) == null) {
                return;
            }
            w66Var.v();
            chatActivityEnterView.Q8 = null;
        }
    }

    @Override // n04, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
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

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        final byte b = 0;
        if (!chatActivityEnterView.w4 && chatActivityEnterView.t4 == null) {
            if (!chatActivityEnterView.D0 && !chatActivityEnterView.Y0()) {
                wd1 wd1Var = this.i2;
                if (wd1Var == null) {
                    wd1Var = new wd1(this);
                    this.i2 = wd1Var;
                    wd1Var.h = new Runnable(this) { // from class: o12
                        public final /* synthetic */ r12 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            r12 r12Var = this.b;
                            switch (b2) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = r12Var.j2;
                                    float f = ChatActivityEnterView.s9;
                                    chatActivityEnterView2.p2();
                                    break;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = r12Var.j2;
                                    chatActivityEnterView3.d4 = false;
                                    chatActivityEnterView3.v1();
                                    break;
                            }
                        }
                    };
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = an.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                wd1Var.i = false;
                wd1Var.c = 0;
                wd1Var.a(rectF);
                return this.i2.b(motionEvent);
            }
            final byte b2 = 1;
            if (chatActivityEnterView.Z0() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.J2 != 0) {
                    chatActivityEnterView.f2(0, false);
                    chatActivityEnterView.Y0.r(false);
                    requestFocus();
                }
                chatActivityEnterView.o2(an.D ? 0 : 2, 0, true, true);
                if (!chatActivityEnterView.r4) {
                    chatActivityEnterView.v1();
                    return true;
                }
                chatActivityEnterView.g2(false, true, false, true);
                chatActivityEnterView.d4 = true;
                an.i3(new Runnable(this) { // from class: o12
                    public final /* synthetic */ r12 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        r12 r12Var = this.b;
                        switch (b22) {
                            case 0:
                                ChatActivityEnterView chatActivityEnterView2 = r12Var.j2;
                                float f = ChatActivityEnterView.s9;
                                chatActivityEnterView2.p2();
                                break;
                            default:
                                ChatActivityEnterView chatActivityEnterView3 = r12Var.j2;
                                chatActivityEnterView3.d4 = false;
                                chatActivityEnterView3.v1();
                                break;
                        }
                    }
                }, 200L);
                return true;
            }
            try {
                return super.onTouchEvent(motionEvent);
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        if (chatActivityEnterView.D0 || chatActivityEnterView.Y0()) {
            return super.requestFocus(i, rect);
        }
        return false;
    }

    @Override // android.view.View
    public final boolean requestRectangleOnScreen(Rect rect) {
        rect.bottom = an.M(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override // r04
    public void setOffsetY(float f) {
        super.setOffsetY(f);
        c5b c5bVar = this.j2.e2;
        if (c5bVar.getForeground() != null) {
            c5bVar.invalidateDrawable(c5bVar.getForeground());
        }
    }
}
