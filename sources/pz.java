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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pz extends gv3 {
    public final /* synthetic */ byte f2;
    public final /* synthetic */ Object g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz(Context context, wqb wqbVar, Drawable drawable) {
        super(context, wqbVar);
        this.f2 = (byte) 0;
        this.g2 = drawable;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.f2) {
            case 0:
                super.dispatchDraw(canvas);
                Drawable drawable = (Drawable) this.g2;
                drawable.setBounds(0, hm.L(8.0f), hm.L(20.0f), hm.L(28.0f));
                drawable.draw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // kv3
    public final int e() {
        switch (this.f2) {
            case 1:
            case 2:
                return 3;
            default:
                return super.e();
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.f2) {
            case 3:
                if (!lk5.b) {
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
        switch (this.f2) {
            case 1:
                InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
                editorInfo.imeOptions &= -1073741825;
                return onCreateInputConnection;
            case 2:
                InputConnection onCreateInputConnection2 = super.onCreateInputConnection(editorInfo);
                if (((lk8) this.g2).s) {
                    editorInfo.imeOptions &= -1073741825;
                }
                return onCreateInputConnection2;
            default:
                return super.onCreateInputConnection(editorInfo);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.f2;
        Object obj = this.g2;
        switch (b) {
            case 2:
                super.onFocusChanged(z, i, rect);
                ((lk8) obj).j(z);
                break;
            case 3:
                if (z) {
                    ((x2a) obj).G.p();
                    hm.d3(new t3a(this, (byte) 0), 200L);
                }
                super.onFocusChanged(z, i, rect);
                break;
            default:
                super.onFocusChanged(z, i, rect);
                break;
        }
    }

    @Override // kv3, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.f2) {
            case 1:
                super.onSizeChanged(i, i2, i3, i4);
                postOnAnimation(new lp1(this, (byte) 1));
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // gv3, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        ClipData primaryClip;
        switch (this.f2) {
            case 2:
                if (i == 16908322 && (primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip()) != null && primaryClip.getItemCount() == 1 && hm.t(primaryClip.getItemAt(0).getText(), "\n") > 0) {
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
                    if (((lk8) this.g2).m(arrayList)) {
                    }
                }
                break;
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b = this.f2;
        Object obj = this.g2;
        byte b2 = 1;
        switch (b) {
            case 2:
                if (isEnabled()) {
                    if (motionEvent.getAction() == 1) {
                        ((lk8) obj).l(this);
                    }
                    break;
                }
                break;
            case 3:
                if (motionEvent.getAction() != 1 || !((x2a) obj).G.t()) {
                    break;
                } else {
                    hm.d3(new t3a(this, b2), 200L);
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // gv3, org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public final ActionMode startActionMode(ActionMode.Callback callback, int i) {
        switch (this.f2) {
            case 2:
                ActionMode startActionMode = super.startActionMode(callback, i);
                ((lk8) this.g2).h(this, startActionMode);
                return startActionMode;
            default:
                return super.startActionMode(callback, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pz(FrameLayout frameLayout, Context context, wqb wqbVar, byte b) {
        super(context, wqbVar);
        this.f2 = b;
        this.g2 = frameLayout;
    }

    @Override // gv3, org.telegram.ui.Components.EditTextBoldCursor, android.view.View
    public final ActionMode startActionMode(ActionMode.Callback callback) {
        switch (this.f2) {
            case 2:
                ActionMode startActionMode = super.startActionMode(callback);
                ((lk8) this.g2).h(this, startActionMode);
                return startActionMode;
            default:
                return super.startActionMode(callback);
        }
    }
}
