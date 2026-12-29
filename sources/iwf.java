// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.io.File;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class iwf implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ iwf(Object obj, int i, byte b) {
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
                jwf jwfVar = (jwf) obj;
                EditText editText = jwfVar.a;
                TextView[] textViewArr = jwfVar.R;
                TextView textView = textViewArr[i];
                if (textView != null && !TextUtils.isEmpty(textView.getText())) {
                    String charSequence = textViewArr[i].getText().toString();
                    editText.setText(charSequence);
                    editText.setSelection(charSequence.length());
                    jwfVar.a();
                    jwfVar.a();
                    Runnable runnable = jwfVar.r;
                    if (runnable != null) {
                        editText.post(runnable);
                        break;
                    }
                }
                break;
            default:
                h9f h9fVar = (h9f) obj;
                int i2 = h9fVar.b.i.q;
                if (i2 != 2) {
                    if (i2 != 3) {
                        File g = a.a.g();
                        if (g != null) {
                            nm.w2(g, "Telegram.apk", "application/vnd.android.package-archive", h9fVar.d, null, false);
                            break;
                        }
                    } else {
                        ((ApplicationLoaderImpl) a.a).getClass();
                        oj0 e = oj0.e();
                        if (e.j) {
                            HttpGetFileTask httpGetFileTask = e.l;
                            if (httpGetFileTask != null) {
                                httpGetFileTask.cancel(false);
                            }
                            e.j = false;
                            ex7.e().k(ex7.Z4, new Object[0]);
                        }
                        h9fVar.updateAppUpdateViews(i, true);
                        break;
                    }
                } else {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    oj0.e().b(false);
                    h9fVar.updateAppUpdateViews(i, true);
                    break;
                }
                break;
        }
    }
}
