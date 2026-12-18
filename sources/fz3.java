// default package

import android.graphics.Rect;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Field;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fz3 extends ActionMode.Callback2 {
    public final /* synthetic */ byte a;
    public final ActionMode.Callback b;
    public final /* synthetic */ Object c;

    public fz3(EditTextBoldCursor editTextBoldCursor, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = editTextBoldCursor;
        this.b = callback;
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        byte b = this.a;
        ActionMode.Callback callback = this.b;
        switch (b) {
            case 0:
                return callback.onActionItemClicked(actionMode, menuItem);
            case 1:
                return ((iz3) this.c).onActionItemClicked(actionMode, menuItem);
            default:
                ((iz3) callback).onActionItemClicked(actionMode, menuItem);
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        byte b = this.a;
        ActionMode.Callback callback = this.b;
        switch (b) {
            case 0:
                return callback.onCreateActionMode(actionMode, menu);
            case 1:
                return ((iz3) this.c).onCreateActionMode(actionMode, menu);
            default:
                ((iz3) callback).onCreateActionMode(actionMode, menu);
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                this.b.onDestroyActionMode(actionMode);
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                Field field = EditTextBoldCursor.I1;
                editTextBoldCursor.m();
                editTextBoldCursor.c1 = null;
                break;
            case 1:
                ((iz3) obj).onDestroyActionMode(actionMode);
                break;
        }
    }

    @Override // android.view.ActionMode.Callback2
    public final void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
        int i;
        byte b = this.a;
        ActionMode.Callback callback = this.b;
        switch (b) {
            case 0:
                if (!(callback instanceof ActionMode.Callback2)) {
                    super.onGetContentRect(actionMode, view, rect);
                    break;
                } else {
                    ((ActionMode.Callback2) callback).onGetContentRect(actionMode, view, rect);
                    break;
                }
            case 1:
                if (!(callback instanceof ActionMode.Callback2)) {
                    super.onGetContentRect(actionMode, view, rect);
                    break;
                } else {
                    ((ActionMode.Callback2) callback).onGetContentRect(actionMode, view, rect);
                    break;
                }
            default:
                w4c w4cVar = (w4c) this.c;
                if (w4cVar.w()) {
                    w4cVar.N();
                    int[] k = w4cVar.k();
                    int i2 = 1;
                    if (w4cVar.W != null) {
                        int i3 = -w4cVar.l();
                        int[] A = w4cVar.A(w4cVar.u);
                        i = A[0] + w4cVar.a;
                        int M = ((i3 / 2) + ((A[1] + w4cVar.b) + k[1])) - cm.M(4.0f);
                        if (M >= 1) {
                            i2 = M;
                        }
                    } else {
                        i = 0;
                    }
                    int width = w4cVar.F.getWidth();
                    w4cVar.M();
                    if (w4cVar.W != null) {
                        width = w4cVar.A(w4cVar.v)[0] + w4cVar.a;
                    }
                    rect.set(Math.min(i, width), i2, Math.max(i, width), i2 + 1);
                    break;
                }
                break;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        byte b = this.a;
        ActionMode.Callback callback = this.b;
        switch (b) {
            case 0:
                return callback.onPrepareActionMode(actionMode, menu);
            case 1:
                return ((ActionMode.Callback) ((iz3) this.c).b).onPrepareActionMode(actionMode, menu);
            default:
                ((iz3) callback).onPrepareActionMode(actionMode, menu);
                return true;
        }
    }

    public /* synthetic */ fz3(Object obj, ActionMode.Callback callback, byte b) {
        this.a = b;
        this.c = obj;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
