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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class b12 extends lz3 {
    public ed1 i2;
    public final /* synthetic */ ChatActivityEnterView j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b12(ChatActivityEnterView chatActivityEnterView, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.j2 = chatActivityEnterView;
    }

    @Override // lz3
    public final void F() {
        c12 c12Var = this.j2.R3;
        if (c12Var != null) {
            c12Var.d1();
        }
    }

    @Override // lz3
    public final void G() {
        c12 c12Var = this.j2.R3;
        if (c12Var != null) {
            c12Var.c();
        }
    }

    public final void K(Uri uri, String str) {
        zw1 zw1Var = this.j2.H3;
        Utilities.e.b(new hq1(this, uri, cm.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), zw1Var != null && zw1Var.B()), (byte) 9));
    }

    public final void L(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        zw1 zw1Var = chatActivityEnterView.H3;
        if (zw1Var == null || zw1Var.getParentActivity() == null) {
            return;
        }
        byte b = 0;
        p07 p07Var = (p07) arrayList.get(0);
        if (chatActivityEnterView.r3) {
            cm.w1(this);
            cm.g3(new z02(this, arrayList, file, b), 100L);
        } else {
            PhotoViewer.q0().T1(null, zw1Var, chatActivityEnterView.N4);
            PhotoViewer.q0().o1(arrayList, 0, 2, false, new a12(this, p07Var, file), chatActivityEnterView.H3);
        }
    }

    public final void M(kn4 kn4Var, boolean z, int i, int i2) {
        ug7 threadMessage;
        ug7 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.j2;
        zw1 zw1Var = chatActivityEnterView.H3;
        ui7 ui7Var = chatActivityEnterView.P0;
        if (ui7Var != null) {
            ui7Var.f(true);
            chatActivityEnterView.P0 = null;
        }
        ow1 ow1Var = chatActivityEnterView.N3;
        if (ow1Var != null && zw1Var != null && ow1Var.f) {
            zw1Var.Ac();
            return;
        }
        p16 p16Var = (p16) kn4Var.a;
        boolean hasMimeType = p16Var.getDescription().hasMimeType("image/gif");
        k5 k5Var = chatActivityEnterView.V;
        if (hasMimeType) {
            Uri d = p16Var.d();
            long j = chatActivityEnterView.I3;
            ug7 ug7Var = chatActivityEnterView.L3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            noa.S(k5Var, null, null, d, null, "image/gif", j, ug7Var, threadMessage2, null, chatActivityEnterView.N3, z, kn4Var, zw1Var != null ? zw1Var.d7() : null);
        } else {
            Uri d2 = p16Var.d();
            long j2 = chatActivityEnterView.I3;
            ug7 ug7Var2 = chatActivityEnterView.L3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            noa.X(k5Var, d2, j2, ug7Var2, threadMessage, kn4Var, null, z, 0, zw1Var != null ? zw1Var.d7() : null);
        }
        c12 c12Var = chatActivityEnterView.R3;
        if (c12Var != null) {
            c12Var.o(null, true, i, i2, 0L);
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
    public final f6c getResourcesProvider() {
        return this.j2.N4;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        zw1 zw1Var = chatActivityEnterView.H3;
        if (zw1Var != null) {
            zw1Var.extendActionMode(menu);
        } else {
            chatActivityEnterView.G0(menu);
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
            float f = ChatActivityEnterView.j9;
            if ((chatActivityEnterView.T2 != null) || chatActivityEnterView.f9) {
                o04.b(editorInfo, null);
            } else {
                o04.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            }
            return rbf.a(onCreateInputConnection, editorInfo, new wf1((Object) this, (byte) 13));
        } catch (Throwable th) {
            pj4.g(th, true);
            return onCreateInputConnection;
        }
    }

    @Override // lz3, org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        boolean z = getMeasuredWidth() == 0 && getMeasuredHeight() == 0;
        ChatActivityEnterView chatActivityEnterView = this.j2;
        chatActivityEnterView.W = z;
        super.onMeasure(i, i2);
        if (chatActivityEnterView.W) {
            int lineCount = getLineCount();
            chatActivityEnterView.a0 = lineCount;
            chatActivityEnterView.f2(lineCount > 2 && !TextUtils.isEmpty(getText().toString().trim()));
            chatActivityEnterView.m2(chatActivityEnterView.a0 > 2 && !TextUtils.isEmpty(getText().toString().trim()));
        }
        chatActivityEnterView.W = false;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        c12 c12Var = this.j2.R3;
        if (c12Var != null) {
            c12Var.C();
        }
    }

    @Override // pz3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        y56 y56Var;
        yz1 yz1Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.j2;
        c12 c12Var = chatActivityEnterView.R3;
        if (c12Var != null) {
            c12Var.n();
        }
        xy1 xy1Var = chatActivityEnterView.U0;
        if (xy1Var != null) {
            boolean z = (chatActivityEnterView.H3 == null || (yz1Var = chatActivityEnterView.I0) == null || yz1Var.getSelectionEnd() == chatActivityEnterView.I0.getSelectionStart()) ? false : true;
            if (xy1Var.x != z) {
                xy1Var.x = z;
                xy1Var.invalidate();
            }
            if (z || (y56Var = chatActivityEnterView.H8) == null) {
                return;
            }
            y56Var.v();
            chatActivityEnterView.H8 = null;
        }
    }

    @Override // lz3, android.widget.EditText, android.widget.TextView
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
            if (!chatActivityEnterView.D0 && !chatActivityEnterView.V0()) {
                ed1 ed1Var = this.i2;
                if (ed1Var == null) {
                    ed1Var = new ed1(this);
                    this.i2 = ed1Var;
                    ed1Var.h = new Runnable(this) { // from class: y02
                        public final /* synthetic */ b12 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            b12 b12Var = this.b;
                            switch (b2) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = b12Var.j2;
                                    float f = ChatActivityEnterView.j9;
                                    chatActivityEnterView2.l2();
                                    break;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = b12Var.j2;
                                    chatActivityEnterView3.d4 = false;
                                    chatActivityEnterView3.r1();
                                    break;
                            }
                        }
                    };
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = cm.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                ed1Var.i = false;
                ed1Var.c = 0;
                ed1Var.a(rectF);
                return this.i2.b(motionEvent);
            }
            final byte b2 = 1;
            if (chatActivityEnterView.W0() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.J2 != 0) {
                    chatActivityEnterView.b2(0, false);
                    chatActivityEnterView.Y0.r(false);
                    requestFocus();
                }
                chatActivityEnterView.k2(cm.D ? 0 : 2, 0, true, true);
                if (!chatActivityEnterView.r4) {
                    chatActivityEnterView.r1();
                    return true;
                }
                chatActivityEnterView.c2(false, true, false, true);
                chatActivityEnterView.d4 = true;
                cm.g3(new Runnable(this) { // from class: y02
                    public final /* synthetic */ b12 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        b12 b12Var = this.b;
                        switch (b22) {
                            case 0:
                                ChatActivityEnterView chatActivityEnterView2 = b12Var.j2;
                                float f = ChatActivityEnterView.j9;
                                chatActivityEnterView2.l2();
                                break;
                            default:
                                ChatActivityEnterView chatActivityEnterView3 = b12Var.j2;
                                chatActivityEnterView3.d4 = false;
                                chatActivityEnterView3.r1();
                                break;
                        }
                    }
                }, 200L);
                return true;
            }
            try {
                return super.onTouchEvent(motionEvent);
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        if (chatActivityEnterView.D0 || chatActivityEnterView.V0()) {
            return super.requestFocus(i, rect);
        }
        return false;
    }

    @Override // android.view.View
    public final boolean requestRectangleOnScreen(Rect rect) {
        rect.bottom = cm.M(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override // pz3
    public void setOffsetY(float f) {
        super.setOffsetY(f);
        l4b l4bVar = this.j2.e2;
        if (l4bVar.getForeground() != null) {
            l4bVar.invalidateDrawable(l4bVar.getForeground());
        }
    }
}
