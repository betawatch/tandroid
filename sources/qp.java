// default package

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class qp {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        iw2 iw2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                iw2Var = new hw2(clipData, 3);
            } else {
                jw2 jw2Var = new jw2();
                jw2Var.b = clipData;
                jw2Var.c = (byte) 3;
                iw2Var = jw2Var;
            }
            hlc.j(textView, iw2Var.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        iw2 iw2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            iw2Var = new hw2(clipData, 3);
        } else {
            jw2 jw2Var = new jw2();
            jw2Var.b = clipData;
            jw2Var.c = (byte) 3;
            iw2Var = jw2Var;
        }
        hlc.j(view, iw2Var.build());
        return true;
    }
}
