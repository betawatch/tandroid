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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class d02 extends fw3 {
    public fc1 f2;
    public final /* synthetic */ ChatActivityEnterView g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d02(ChatActivityEnterView chatActivityEnterView, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.g2 = chatActivityEnterView;
    }

    @Override // fw3
    public final void F() {
        e02 e02Var = this.g2.O3;
        if (e02Var != null) {
            e02Var.G1();
        }
    }

    @Override // fw3
    public final void G() {
        e02 e02Var = this.g2.O3;
        if (e02Var != null) {
            e02Var.d();
        }
    }

    public final void K(Uri uri, String str) {
        gw1 gw1Var = this.g2.E3;
        Utilities.e.b(new to1(this, uri, ul.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), gw1Var != null && gw1Var.z()), (byte) 12));
    }

    public final void L(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        gw1 gw1Var = chatActivityEnterView.E3;
        if (gw1Var == null || gw1Var.getParentActivity() == null) {
            return;
        }
        byte b = 0;
        ct6 ct6Var = (ct6) arrayList.get(0);
        if (chatActivityEnterView.o3) {
            ul.v1(this);
            ul.f3(new b02(this, arrayList, file, b), 100L);
        } else {
            PhotoViewer.r0().T1(null, gw1Var, chatActivityEnterView.K4);
            PhotoViewer.r0().o1(arrayList, 0, 2, false, new c02(this, ct6Var, file), chatActivityEnterView.E3);
        }
    }

    public final void M(kt4 kt4Var, boolean z, int i, int i2) {
        k97 threadMessage;
        k97 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        gw1 gw1Var = chatActivityEnterView.E3;
        kb7 kb7Var = chatActivityEnterView.M0;
        if (kb7Var != null) {
            kb7Var.f(true);
            chatActivityEnterView.M0 = null;
        }
        vv1 vv1Var = chatActivityEnterView.K3;
        if (vv1Var != null && gw1Var != null && vv1Var.f) {
            gw1Var.vc();
            return;
        }
        ru5 ru5Var = (ru5) kt4Var.b;
        boolean hasMimeType = ru5Var.getDescription().hasMimeType("image/gif");
        k5 k5Var = chatActivityEnterView.S;
        if (hasMimeType) {
            Uri e = ru5Var.e();
            long j = chatActivityEnterView.F3;
            k97 k97Var = chatActivityEnterView.I3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            vea.S(k5Var, null, null, e, null, "image/gif", j, k97Var, threadMessage2, null, chatActivityEnterView.K3, z, kt4Var, gw1Var != null ? gw1Var.X6() : null);
        } else {
            Uri e2 = ru5Var.e();
            long j2 = chatActivityEnterView.F3;
            k97 k97Var2 = chatActivityEnterView.I3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            vea.X(k5Var, e2, j2, k97Var2, threadMessage, kt4Var, null, z, 0, gw1Var != null ? gw1Var.X6() : null);
        }
        e02 e02Var = chatActivityEnterView.O3;
        if (e02Var != null) {
            e02Var.v(null, true, i, i2, 0L);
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
    public final nvb getResourcesProvider() {
        return this.g2.K4;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        gw1 gw1Var = chatActivityEnterView.E3;
        if (gw1Var != null) {
            gw1Var.extendActionMode(menu);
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
                cx3.b(editorInfo, null);
            } else {
                cx3.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            }
            return jye.a(onCreateInputConnection, editorInfo, new gf1((Object) this, (byte) 13));
        } catch (Throwable th) {
            if4.g(th, true);
            return onCreateInputConnection;
        }
    }

    @Override // fw3, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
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
        e02 e02Var = this.g2.O3;
        if (e02Var != null) {
            e02Var.C();
        }
    }

    @Override // jw3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        sy5 sy5Var;
        az1 az1Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.g2;
        e02 e02Var = chatActivityEnterView.O3;
        if (e02Var != null) {
            e02Var.s();
        }
        ay1 ay1Var = chatActivityEnterView.R0;
        if (ay1Var != null) {
            boolean z = (chatActivityEnterView.E3 == null || (az1Var = chatActivityEnterView.F0) == null || az1Var.getSelectionEnd() == chatActivityEnterView.F0.getSelectionStart()) ? false : true;
            if (ay1Var.x != z) {
                ay1Var.x = z;
                ay1Var.invalidate();
            }
            if (z || (sy5Var = chatActivityEnterView.w7) == null) {
                return;
            }
            sy5Var.v();
            chatActivityEnterView.w7 = null;
        }
    }

    @Override // fw3, android.widget.EditText, android.widget.TextView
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
                fc1 fc1Var = this.f2;
                if (fc1Var == null) {
                    fc1Var = new fc1(this);
                    this.f2 = fc1Var;
                    fc1Var.h = new Runnable(this) { // from class: a02
                        public final /* synthetic */ d02 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            d02 d02Var = this.b;
                            switch (b2) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = d02Var.g2;
                                    int i = ChatActivityEnterView.W7;
                                    chatActivityEnterView2.i2();
                                    break;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = d02Var.g2;
                                    chatActivityEnterView3.a4 = false;
                                    chatActivityEnterView3.o1();
                                    break;
                            }
                        }
                    };
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = ul.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                fc1Var.i = false;
                fc1Var.c = 0;
                fc1Var.a(rectF);
                return this.f2.b(motionEvent);
            }
            final byte b2 = 1;
            if (chatActivityEnterView.T0() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Y1(0, false);
                    chatActivityEnterView.V0.s(false);
                    requestFocus();
                }
                chatActivityEnterView.h2(ul.D ? 0 : 2, 0, true, true);
                if (!chatActivityEnterView.o4) {
                    chatActivityEnterView.o1();
                    return true;
                }
                chatActivityEnterView.Z1(false, true, false, true);
                chatActivityEnterView.a4 = true;
                ul.f3(new Runnable(this) { // from class: a02
                    public final /* synthetic */ d02 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        d02 d02Var = this.b;
                        switch (b22) {
                            case 0:
                                ChatActivityEnterView chatActivityEnterView2 = d02Var.g2;
                                int i = ChatActivityEnterView.W7;
                                chatActivityEnterView2.i2();
                                break;
                            default:
                                ChatActivityEnterView chatActivityEnterView3 = d02Var.g2;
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
                if4.g(e, true);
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
        rect.bottom = ul.M(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override // jw3
    public void setOffsetY(float f) {
        super.setOffsetY(f);
        kua kuaVar = this.g2.b2;
        if (kuaVar.getForeground() != null) {
            kuaVar.invalidateDrawable(kuaVar.getForeground());
        }
    }
}
