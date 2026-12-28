// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.io.File;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class osf implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ osf(Object obj, int i, byte b) {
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
                psf psfVar = (psf) obj;
                EditText editText = psfVar.a;
                TextView[] textViewArr = psfVar.R;
                TextView textView = textViewArr[i];
                if (textView != null && !TextUtils.isEmpty(textView.getText())) {
                    String charSequence = textViewArr[i].getText().toString();
                    editText.setText(charSequence);
                    editText.setSelection(charSequence.length());
                    psfVar.a();
                    psfVar.a();
                    Runnable runnable = psfVar.r;
                    if (runnable != null) {
                        editText.post(runnable);
                        break;
                    }
                }
                break;
            default:
                p5f p5fVar = (p5f) obj;
                int i2 = p5fVar.b.i.q;
                if (i2 != 2) {
                    if (i2 != 3) {
                        File g = a.a.g();
                        if (g != null) {
                            nm.w2(g, "Telegram.apk", "application/vnd.android.package-archive", p5fVar.d, null, false);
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
                            yv7.e().k(yv7.Z4, new Object[0]);
                        }
                        p5fVar.updateAppUpdateViews(i, true);
                        break;
                    }
                } else {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    oj0.e().b(false);
                    p5fVar.updateAppUpdateViews(i, true);
                    break;
                }
                break;
        }
    }
}
