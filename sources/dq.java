// default package

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class dq {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        ux2 ux2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                ux2Var = new tx2(clipData, 3);
            } else {
                vx2 vx2Var = new vx2();
                vx2Var.b = clipData;
                vx2Var.c = (byte) 3;
                ux2Var = vx2Var;
            }
            zoc.j(textView, ux2Var.build());
            textView.endBatchEdit();
            return true;
        } catch (Throwable th) {
            textView.endBatchEdit();
            throw th;
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        ux2 ux2Var;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            ux2Var = new tx2(clipData, 3);
        } else {
            vx2 vx2Var = new vx2();
            vx2Var.b = clipData;
            vx2Var.c = (byte) 3;
            ux2Var = vx2Var;
        }
        zoc.j(view, ux2Var.build());
        return true;
    }
}
