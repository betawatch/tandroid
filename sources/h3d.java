// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.io.File;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class h3d implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h3d(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                i3d i3dVar = (i3d) obj;
                EditText editText = i3dVar.a;
                TextView[] textViewArr = i3dVar.O;
                TextView textView = textViewArr[i];
                if (textView != null && !TextUtils.isEmpty(textView.getText())) {
                    String charSequence = textViewArr[i].getText().toString();
                    editText.setText(charSequence);
                    editText.setSelection(charSequence.length());
                    i3dVar.a();
                    i3dVar.a();
                    Runnable runnable = i3dVar.r;
                    if (runnable != null) {
                        editText.post(runnable);
                        break;
                    }
                }
                break;
            default:
                gic gicVar = (gic) obj;
                int i2 = gicVar.b.i.q;
                if (i2 != 2) {
                    if (i2 != 3) {
                        File g = a.a.g();
                        if (g != null) {
                            ul.u2(g, "Telegram.apk", "application/vnd.android.package-archive", gicVar.d, null, false);
                            break;
                        }
                    } else {
                        ((ApplicationLoaderImpl) a.a).getClass();
                        si0 e = si0.e();
                        if (e.j) {
                            HttpGetFileTask httpGetFileTask = e.l;
                            if (httpGetFileTask != null) {
                                httpGetFileTask.cancel(false);
                            }
                            e.j = false;
                            yt7.e().k(yt7.V4, new Object[0]);
                        }
                        gicVar.updateAppUpdateViews(i, true);
                        break;
                    }
                } else {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    si0.e().b(false);
                    gicVar.updateAppUpdateViews(i, true);
                    break;
                }
                break;
        }
    }
}
