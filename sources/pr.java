// default package

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class pr {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        m03 m03Var;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                m03Var = new l03(clipData, 3);
            } else {
                n03 n03Var = new n03();
                n03Var.b = clipData;
                n03Var.c = (byte) 3;
                m03Var = n03Var;
            }
            dme.j(textView, m03Var.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        m03 m03Var;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            m03Var = new l03(clipData, 3);
        } else {
            n03 n03Var = new n03();
            n03Var.b = clipData;
            n03Var.c = (byte) 3;
            m03Var = n03Var;
        }
        dme.j(view, m03Var.build());
        return true;
    }
}
