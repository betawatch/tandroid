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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class h02 extends jw3 {
    public kc1 f2;
    public final /* synthetic */ ChatActivityEnterView g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h02(ChatActivityEnterView chatActivityEnterView, Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.g2 = chatActivityEnterView;
    }

    @Override // jw3
    public final void F() {
        i02 i02Var = this.g2.O3;
        if (i02Var != null) {
            i02Var.D1();
        }
    }

    @Override // jw3
    public final void G() {
        i02 i02Var = this.g2.O3;
        if (i02Var != null) {
            i02Var.d();
        }
    }

    public final void K(Uri uri, String str) {
        kw1 kw1Var = this.g2.E3;
        Utilities.e.b(new yo1(this, uri, bm.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), kw1Var != null && kw1Var.z()), (byte) 12));
    }

    public final void L(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        kw1 kw1Var = chatActivityEnterView.E3;
        if (kw1Var == null || kw1Var.getParentActivity() == null) {
            return;
        }
        byte b = 0;
        hu6 hu6Var = (hu6) arrayList.get(0);
        if (chatActivityEnterView.o3) {
            bm.w1(this);
            bm.g3(new f02(this, arrayList, file, b), 100L);
        } else {
            PhotoViewer.r0().T1(null, kw1Var, chatActivityEnterView.K4);
            PhotoViewer.r0().o1(arrayList, 0, 2, false, new g02(this, hu6Var, file), chatActivityEnterView.E3);
        }
    }

    public final void M(wr3 wr3Var, boolean z, int i, int i2) {
        pa7 threadMessage;
        pa7 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        kw1 kw1Var = chatActivityEnterView.E3;
        pc7 pc7Var = chatActivityEnterView.M0;
        if (pc7Var != null) {
            pc7Var.f(true);
            chatActivityEnterView.M0 = null;
        }
        zv1 zv1Var = chatActivityEnterView.K3;
        if (zv1Var != null && kw1Var != null && zv1Var.f) {
            kw1Var.vc();
            return;
        }
        vv5 vv5Var = (vv5) wr3Var.b;
        boolean hasMimeType = vv5Var.getDescription().hasMimeType("image/gif");
        k5 k5Var = chatActivityEnterView.S;
        if (hasMimeType) {
            Uri e = vv5Var.e();
            long j = chatActivityEnterView.F3;
            pa7 pa7Var = chatActivityEnterView.I3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            qfa.S(k5Var, null, null, e, null, "image/gif", j, pa7Var, threadMessage2, null, chatActivityEnterView.K3, z, wr3Var, kw1Var != null ? kw1Var.X6() : null);
        } else {
            Uri e2 = vv5Var.e();
            long j2 = chatActivityEnterView.F3;
            pa7 pa7Var2 = chatActivityEnterView.I3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            qfa.X(k5Var, e2, j2, pa7Var2, threadMessage, wr3Var, null, z, 0, kw1Var != null ? kw1Var.X6() : null);
        }
        i02 i02Var = chatActivityEnterView.O3;
        if (i02Var != null) {
            i02Var.v(null, true, i, i2, 0L);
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
    public final iwb getResourcesProvider() {
        return this.g2.K4;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        kw1 kw1Var = chatActivityEnterView.E3;
        if (kw1Var != null) {
            kw1Var.extendActionMode(menu);
        } else {
            chatActivityEnterView.E0(menu);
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
            int i = ChatActivityEnterView.W7;
            if ((chatActivityEnterView.Q2 != null) || chatActivityEnterView.S7) {
                gx3.b(editorInfo, null);
            } else {
                gx3.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            }
            return eze.a(onCreateInputConnection, editorInfo, new cf1((Object) this, (byte) 14));
        } catch (Throwable th) {
            mf4.g(th, true);
            return onCreateInputConnection;
        }
    }

    @Override // jw3, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        boolean z = getMeasuredWidth() == 0 && getMeasuredHeight() == 0;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        chatActivityEnterView.T = z;
        super.onMeasure(i, i2);
        if (chatActivityEnterView.T) {
            int lineCount = getLineCount();
            chatActivityEnterView.U = lineCount;
            chatActivityEnterView.c2(lineCount > 2 && !TextUtils.isEmpty(getText().toString().trim()));
            chatActivityEnterView.j2(chatActivityEnterView.U > 2 && !TextUtils.isEmpty(getText().toString().trim()));
        }
        chatActivityEnterView.T = false;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        i02 i02Var = this.g2.O3;
        if (i02Var != null) {
            i02Var.H();
        }
    }

    @Override // ow3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        wz5 wz5Var;
        ez1 ez1Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.g2;
        i02 i02Var = chatActivityEnterView.O3;
        if (i02Var != null) {
            i02Var.s();
        }
        fy1 fy1Var = chatActivityEnterView.R0;
        if (fy1Var != null) {
            boolean z = (chatActivityEnterView.E3 == null || (ez1Var = chatActivityEnterView.F0) == null || ez1Var.getSelectionEnd() == chatActivityEnterView.F0.getSelectionStart()) ? false : true;
            if (fy1Var.x != z) {
                fy1Var.x = z;
                fy1Var.invalidate();
            }
            if (z || (wz5Var = chatActivityEnterView.w7) == null) {
                return;
            }
            wz5Var.v();
            chatActivityEnterView.w7 = null;
        }
    }

    @Override // jw3, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            ChatActivityEnterView chatActivityEnterView = this.g2;
            chatActivityEnterView.M2 = true;
            ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("image/*") && chatActivityEnterView.Q2 == null) {
                K(primaryClip.getItemAt(0).getUri(), primaryClip.getDescription().getMimeType(0));
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        final byte b = 0;
        if (!chatActivityEnterView.t4 && chatActivityEnterView.q4 == null) {
            if (!chatActivityEnterView.A0 && !chatActivityEnterView.S0()) {
                kc1 kc1Var = this.f2;
                if (kc1Var == null) {
                    kc1Var = new kc1(this);
                    this.f2 = kc1Var;
                    kc1Var.h = new Runnable(this) { // from class: e02
                        public final /* synthetic */ h02 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            h02 h02Var = this.b;
                            switch (b2) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = h02Var.g2;
                                    int i = ChatActivityEnterView.W7;
                                    chatActivityEnterView2.i2();
                                    break;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = h02Var.g2;
                                    chatActivityEnterView3.a4 = false;
                                    chatActivityEnterView3.o1();
                                    break;
                            }
                        }
                    };
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                kc1Var.i = false;
                kc1Var.c = 0;
                kc1Var.a(rectF);
                return this.f2.b(motionEvent);
            }
            final byte b2 = 1;
            if (chatActivityEnterView.T0() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Y1(0, false);
                    chatActivityEnterView.V0.r(false);
                    requestFocus();
                }
                chatActivityEnterView.h2(bm.D ? 0 : 2, 0, true, true);
                if (!chatActivityEnterView.o4) {
                    chatActivityEnterView.o1();
                    return true;
                }
                chatActivityEnterView.Z1(false, true, false, true);
                chatActivityEnterView.a4 = true;
                bm.g3(new Runnable(this) { // from class: e02
                    public final /* synthetic */ h02 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        h02 h02Var = this.b;
                        switch (b22) {
                            case 0:
                                ChatActivityEnterView chatActivityEnterView2 = h02Var.g2;
                                int i = ChatActivityEnterView.W7;
                                chatActivityEnterView2.i2();
                                break;
                            default:
                                ChatActivityEnterView chatActivityEnterView3 = h02Var.g2;
                                chatActivityEnterView3.a4 = false;
                                chatActivityEnterView3.o1();
                                break;
                        }
                    }
                }, 200L);
                return true;
            }
            try {
                return super.onTouchEvent(motionEvent);
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        if (chatActivityEnterView.A0 || chatActivityEnterView.S0()) {
            return super.requestFocus(i, rect);
        }
        return false;
    }

    @Override // android.view.View
    public final boolean requestRectangleOnScreen(Rect rect) {
        rect.bottom = bm.M(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override // ow3
    public void setOffsetY(float f) {
        super.setOffsetY(f);
        hva hvaVar = this.g2.b2;
        if (hvaVar.getForeground() != null) {
            hvaVar.invalidateDrawable(hvaVar.getForeground());
        }
    }
}
