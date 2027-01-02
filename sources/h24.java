// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class h24 extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        gla glaVar = new gla(context, null);
        this.fragmentView = glaVar;
        return glaVar;
    }
}
