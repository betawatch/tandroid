// default package

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class qq {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        ny2 ny2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                ny2Var = new my2(clipData, 3);
            } else {
                oy2 oy2Var = new oy2();
                oy2Var.b = clipData;
                oy2Var.c = (byte) 3;
                ny2Var = oy2Var;
            }
            vrc.j(textView, ny2Var.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        ny2 ny2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            ny2Var = new my2(clipData, 3);
        } else {
            oy2 oy2Var = new oy2();
            oy2Var.b = clipData;
            oy2Var.c = (byte) 3;
            ny2Var = oy2Var;
        }
        vrc.j(view, ny2Var.build());
        return true;
    }
}
