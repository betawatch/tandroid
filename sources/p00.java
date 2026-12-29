// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class p00 extends ox3 {
    public final /* synthetic */ byte i2;
    public final /* synthetic */ Object j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p00(Context context, ule uleVar, Drawable drawable) {
        super(context, uleVar);
        this.i2 = (byte) 0;
        this.j2 = drawable;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.i2) {
            case 0:
                super.dispatchDraw(canvas);
                Drawable drawable = (Drawable) this.j2;
                drawable.setBounds(0, nm.M(8.0f), nm.M(20.0f), nm.M(28.0f));
                drawable.draw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // sx3
    public final int e() {
        switch (this.i2) {
            case 1:
            case 2:
                return 3;
            default:
                return super.e();
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.i2) {
            case 3:
                if (!gp5.b) {
                    super.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        switch (this.i2) {
            case 1:
                InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
                editorInfo.imeOptions &= -1073741825;
                return onCreateInputConnection;
            case 2:
                InputConnection onCreateInputConnection2 = super.onCreateInputConnection(editorInfo);
                if (((ds8) this.j2).s) {
                    editorInfo.imeOptions &= -1073741825;
                }
                return onCreateInputConnection2;
            default:
                return super.onCreateInputConnection(editorInfo);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.i2;
        Object obj = this.j2;
        switch (b) {
            case 2:
                super.onFocusChanged(z, i, rect);
                ((ds8) obj).j(z);
                break;
            case 3:
                if (z) {
                    ((iaa) obj).J.o();
                    nm.i3(new eba(this, (byte) 0), 200L);
                }
                super.onFocusChanged(z, i, rect);
                break;
            default:
                super.onFocusChanged(z, i, rect);
                break;
        }
    }

    @Override // sx3, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.i2) {
            case 1:
                super.onSizeChanged(i, i2, i3, i4);
                postOnAnimation(new aq1(this, (byte) 1));
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // ox3, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        ClipData primaryClip;
        switch (this.i2) {
            case 2:
                if (i == 16908322 && (primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip()) != null && primaryClip.getItemCount() == 1 && nm.t(primaryClip.getItemAt(0).getText(), "\n") > 0) {
                    CharSequence text = primaryClip.getItemAt(0).getText();
                    ArrayList arrayList = new ArrayList();
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < text.length(); i2++) {
                        char charAt = text.charAt(i2);
                        if (charAt == '\n') {
                            arrayList.add(sb.toString());
                            sb.setLength(0);
                        } else {
                            sb.append(charAt);
                        }
                    }
                    if (!TextUtils.isEmpty(sb)) {
                        arrayList.add(sb);
                    }
                    if (((ds8) this.j2).m(arrayList)) {
                    }
                }
                break;
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.i2;
        Object obj = this.j2;
        byte b2 = 1;
        switch (b) {
            case 2:
                if (isEnabled()) {
                    if (motionEvent.getAction() == 1) {
                        ((ds8) obj).l(this);
                    }
                    break;
                }
                break;
            case 3:
                if (motionEvent.getAction() != 1 || !((iaa) obj).J.s()) {
                    break;
                } else {
                    nm.i3(new eba(this, b2), 200L);
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // ox3, org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public final ActionMode startActionMode(ActionMode.Callback callback, int i) {
        switch (this.i2) {
            case 2:
                ActionMode startActionMode = super.startActionMode(callback, i);
                ((ds8) this.j2).h(this, startActionMode);
                return startActionMode;
            default:
                return super.startActionMode(callback, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p00(FrameLayout frameLayout, Context context, ule uleVar, byte b) {
        super(context, uleVar);
        this.i2 = b;
        this.j2 = frameLayout;
    }

    @Override // ox3, org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public final ActionMode startActionMode(ActionMode.Callback callback) {
        switch (this.i2) {
            case 2:
                ActionMode startActionMode = super.startActionMode(callback);
                ((ds8) this.j2).h(this, startActionMode);
                return startActionMode;
            default:
                return super.startActionMode(callback);
        }
    }
}
