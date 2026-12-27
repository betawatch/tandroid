// default package

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class pr {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        n03 n03Var;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                n03Var = new m03(clipData, 3);
            } else {
                o03 o03Var = new o03();
                o03Var.b = clipData;
                o03Var.c = (byte) 3;
                n03Var = o03Var;
            }
            sne.j(textView, n03Var.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        n03 n03Var;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            n03Var = new m03(clipData, 3);
        } else {
            o03 o03Var = new o03();
            o03Var.b = clipData;
            o03Var.c = (byte) 3;
            n03Var = o03Var;
        }
        sne.j(view, n03Var.build());
        return true;
    }
}
