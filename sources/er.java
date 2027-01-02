// default package

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class er {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        iv2 iv2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                iv2Var = new hv2(clipData, 3);
            } else {
                jv2 jv2Var = new jv2();
                jv2Var.b = clipData;
                jv2Var.c = (byte) 3;
                iv2Var = jv2Var;
            }
            eqf.j(textView, iv2Var.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        iv2 iv2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            iv2Var = new hv2(clipData, 3);
        } else {
            jv2 jv2Var = new jv2();
            jv2Var.b = clipData;
            jv2Var.c = (byte) 3;
            iv2Var = jv2Var;
        }
        eqf.j(view, iv2Var.build());
        return true;
    }
}
