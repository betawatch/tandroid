// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kz3 extends wx3 {
    public final WeakReference a;

    public kz3(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // wx3
    public final void a() {
        lz3.a((EditText) this.a.get(), 1);
    }
}
